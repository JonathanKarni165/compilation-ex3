package ast;
import types.*;
import symboltable.*;

/* funcDec ::= type ID LPAREN [ paramList ] RPAREN LBRACE stmtList RBRACE */
/* params is null when the function has no parameters.                   */
public class AstFuncDec extends AstDec
{
	public AstType returnType;
	public String name;
	public AstParamList params;
	public AstStmtList body;

	public AstFuncDec(AstType returnType, String name, AstParamList params, AstStmtList body, int line)
	{
		super(line);
		this.returnType = returnType;
		this.name = name;
		this.params = params;
		this.body = body;
	}

	public void printMe()
	{
		logNode("FUNC DEC\n" + name);
		printChild(returnType);
		printChild(params);
		printChild(body);
	}

	public Type semantMe()
	{
		SymbolTable table = SymbolTable.getInstance();

		/* [1] Resolve the return type (void is allowed here) and the parameter types. */
		/*     getTypes() rejects void parameters.                                     */
		Type retType = returnType.semantMe();
		TypeList paramTypes = (params == null) ? null : params.getTypes();
		TypeFunction func = new TypeFunction(retType, name, paramTypes);

		/* [2] Check that the name may be declared. */
		TypeClass cls = table.currentClass;
		if (cls == null)
		{
			/* Global function: one namespace, so no other global name (type, variable, */
			/* function, PrintInt/PrintString) may use it.                              */
			if (table.findInCurrentScope(name))
				throw new SemanticException(line);
		}
		else
		{
			/* Method: no overloading, no shadowing of a field, and an override */
			/* must have exactly the signature of the inherited method.         */
			if (!cls.canDeclareMethod(name, func))
				throw new SemanticException(line);

			/* Record it in the class now, so it is visible to later members */
			/* and to v.name(...) calls after the class scope is closed.     */
			cls.addMember(name, func);
		}

		/* [3] Enter the function BEFORE opening its scope, so that it stays */
		/*     visible after the function ends, and inside its own body      */
		/*     (recursion).                                                  */
		table.enter(name, func);

		/* [4] Open the function scope. The parameters and the body's top-level */
		/*     declarations share this single scope (Table 10 #3).              */
		table.beginScope();

		/* Declare the parameters (checks for duplicate parameter names) */
		if (params != null)
			params.semantMe();

		/* [5] Check the body. 'return' statements read this to know what to return. */
		table.currentFunctionReturnType = retType;
		body.semantMe();
		table.currentFunctionReturnType = null;

		/* [6] Close the scope: parameters and locals disappear. */
		table.endScope();
		return null;
	}
}
