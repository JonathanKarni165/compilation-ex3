package ast;
import types.*;
import symboltable.*;

/* callExp ::= [ var DOT ] ID LPAREN [ argList ] RPAREN */
/* obj is null for a plain call f(...).                  */
/* args is null when there are no arguments.             */
public class AstCallExp extends AstExp
{
	public AstVar obj;
	public String funcName;
	public AstArgList args;

	public AstCallExp(AstVar obj, String funcName, AstArgList args, int line)
	{
		super(line);
		this.obj = obj;
		this.funcName = funcName;
		this.args = args;
	}

	public void printMe()
	{
		logNode("CALL\n" + (obj != null ? "..." : "") + funcName + "(...)");
		printChild(obj);
		printChild(args);
	}

	public Type semantMe()
	{
		TypeFunction func;

		/* Find the function / method being called */
		if (obj == null)
		{
			/* Plain call foo(...): resolve through the symbol table, innermost */
			/* scope outward. Inside a class this finds the class's own methods */
			Type t = SymbolTable.getInstance().find(funcName);

			/* Undeclared, or the name is a variable/type rather than a function */
			if (!(t instanceof TypeFunction))
				throw new SemanticException(line);
			func = (TypeFunction) t;
		}
		else
		{
			/* Method call v.foo(...): v must have a class type (not int/string, */
			/* not an array, not nil).                                            */
			Type objType = obj.semantMe();
			if (!(objType instanceof TypeClass))
				throw new SemanticException(line);

			/* Look foo up in v's class and then up its superclass chain. We use */
			/* the TypeClass and not the symbol table, because the class scope   */
			/* was closed after the class declaration ended.                     */
			func = ((TypeClass) objType).findMethod(funcName);

			/* Not a member, or the member is a field and not a method */
			if (func == null)
				throw new SemanticException(line);
		}

		/* Check the arguments against the parameters */
		/* Walk both lists together: params is a TypeList, args an AstArgList. */
		TypeList params = func.params;
		AstArgList arg = args;
		while (params != null && arg != null)
		{
			/* Each argument must be assignable to its parameter: same type,   */
			/* a subclass for a class parameter, or nil for a class/array one. */
			Type argType = arg.head.semantMe();
			if (!TypeUtils.isAssignable(params.head, argType))
				throw new SemanticException(line);

			params = params.tail;
			arg = arg.tail;
		}

		/* One list ended before the other: wrong number of arguments */
		if (params != null || arg != null)
			throw new SemanticException(line);

		/*The call's type is the function's return type */
		return func.returnType;
	}
}
