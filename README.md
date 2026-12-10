# Ex3 – Semantic Analysis (L language)

Work in progress. This file lists what is done and, in particular, **every known gap**.
Nothing here has been compiled or run yet (no JDK/jflex on the dev machine) - the first
build on nova will probably show errors.

Design: each AST node has `semantMe()`. It checks its own rule, recurses into its
children, returns its `Type` (or `null` for statements/lists), and throws
`SemanticException(line)` on the first error. `Main` prints `OK`, `ERROR` (lexical) or
`ERROR(line)`.

## 0. Build breakers (fix first)

- `src/ast/AstStmtReturn.java`: `semantMe()` contains `Type returnType = ` with nothing
  after `=`. It does not compile.

## 1. Done

| Node / file | Notes |
|---|---|
| `AstProgram`, `AstStmtList`, `AstStmtVarDec`, `AstExpInt`, `AstVarSimple` | simple walks / lookups |
| `AstExpBinop` | all operator rules, `=` via `isComparable`, division by constant 0 |
| `AstCallExp`, `AstStmtCall` | functions and `v.f(...)` methods, argument count and types |
| `AstArrayTypedef` | name must be free, element type not void, enters a new `TypeArray` |
| `AstFuncDec`, `AstParamList` | function entered before its scope, params + body share one scope, void/duplicate params rejected, return type tracked |
| `AstStmtWhile`, `AstStmtAssign` | int condition + scope; assignment via `TypeUtils.isAssignable` |
| `TypeUtils` | `isSubclass`, `isAssignable` (nil, subclass, never void), `isComparable`, `sameSignature` |
| `TypeClass` | named members, `findMember/findMethod/findField`, `canDeclareField`, `canDeclareMethod` |
| `TypeArray`, `TypeNil` | `TypeNil` is now a real nil type |
| `SymbolTable` | `findInCurrentScope`, `void`, `PrintString`, `currentFunctionReturnType`, `currentClass` |

## 2. Still `// TODO` (return `null`, so everything depending on them is wrong)

| Node | What it must do |
|---|---|
| `AstTypeInt`, `AstTypeString`, `AstTypeVoid` | return the matching singleton type. **Until done, every `int x`, parameter and array element type is `null`.** |
| `AstExpString` | works (returns string) but still has a stale `// TODO` comment |
| `AstExpNil` | return `TypeNil.getInstance()` |
| `AstExpVar` | return `var.semantMe()` |
| `AstStmtIf` | `int` condition; `if` body and `else` body each in their own scope (`elseBody` may be `null`) |
| `AstStmtReturn` | currently does not compile. Void function: `return;` only. Otherwise the expression must be `TypeUtils.isAssignable(currentFunctionReturnType, expType)`. Do not require every path to return |
| `AstNewExp` | `new C`: C must be a class. `new T[e]`: T a declared non-void type, `e` is `int`, constant `e` > 0. Return the class type or an array type over T |
| `AstStmtAssignNew` | `x := new T[e]`: x must be an array whose element type is exactly `T`. `x := new C`: C assignable to x's class type |
| `AstVarField` | `v` must be a class; `f` found through `TypeClass.findField` (inherited too) |
| `AstClassDec` | see section 3 |
| `AstClassFieldList` | loop over the members (`AstVarDec` / `AstFuncDec`) |
| `AstArgList` | intentionally unused (`AstCallExp` walks the arguments); just return `null` with a comment |

## 3. `AstClassDec` (the hardest part, nothing written yet)

- Parent class (if any) must already be declared and must be a class.
- Create `new TypeClass(father, name)` and enter it in the symbol table **before** the body (a class may refer to itself).
- Set `table.currentClass` for the body and clear it at the end.
- Open a class scope; enter the inherited members into it (farthest ancestor first) so methods can use inherited names. Close it at the end.
- Member checks: fields via `canDeclareField`, methods via `canDeclareMethod` (already in `AstFuncDec`).
- A member may only be used after it has been declared.
- Name must be unique among global names.

## 4. Known bugs / gaps in code that is already written

- `AstVarDec`
  - initializer check uses `t != initExp.semantMe()` - rejects `Father f := new Son;` and `f := nil;`. Use `TypeUtils.isAssignable(t, expType)`.
  - `initNew` (`T x := new ...;`) is never checked.
  - class fields are not handled: must use `currentClass.canDeclareField(name)` and `addMember(name, t)`. It must tell a class field from a local variable inside a method (e.g. `currentFunctionReturnType == null` means "class level").
  - `printMe` no longer prints `initExp` (only matters for the graphviz output).
- `AstVarSubscript`: missing "constant index must be >= 0"; will throw `NullPointerException` if the array expression type is `null`.
- `AstTypeName`: does not check that the name is a *type*. A variable or function name (`Father f; f x;`) is accepted as a type. Needs a type-name flag in `SymbolTableEntry` + `enterType`/`findType` in `SymbolTable`.
- `AstVarSimple`: should reject names that are types or functions used as variables (e.g. `foo := 5;`).
- Constant checks still missing: array size `> 0` in `new T[e]`, subscript `>= 0`.
- `Main`: an unexpected exception (e.g. `NullPointerException` from an unfinished node) prints a stack trace and writes **no** output file. Write something to the output in that branch too.
- `TypeClassVarDecList` is no longer used and can be deleted.
- `TypeList` does not extend `Type` (not needed with `AstParamList.getTypes()`).

## 5. Not verified at all

- The project has never been built or run. Build on nova: `make` must produce the runnable jar `SEMANT`.
- None of the tests in `input/` have been compared with `expected_output/`.
- Makefile: skeleton's `all` target starts with `clear` and calls `jflex`; check that it works on nova and has no hard-coded paths.
- Remaining Tables 1-10 of the assignment PDF have not been tried as test inputs.

## 6. Before submitting

- Run the provided `self-check.py` on nova (`self-check-ex3.zip` from Moodle).
- Zip layout: `ids.txt` (one ID per line) and the `ex3/` folder with `ex3/Makefile` producing `ex3/SEMANT`.
- Due 17/12/2026, 23:59.

## Suggested order

1. Fix `AstStmtReturn` (build breaker) and the three `AstType*` + `AstExpNil` / `AstExpVar` one-liners.
2. `AstStmtIf`, `AstNewExp`, `AstStmtAssignNew`, `AstVarField`.
3. Fix `AstVarDec`, add the type-name flag.
4. `AstClassDec` + `AstClassFieldList`.
5. Build on nova, run all `input/` tests, then the self-check.
