package ast;
import types.*;
import symboltable.*;

/* paramList ::= type ID COMMA paramList | type ID */
public class AstParamList extends AstNode
{
	public AstType type;
	public String name;
	public AstParamList tail;

	public AstParamList(AstType type, String name, AstParamList tail, int line)
	{
		super(line);
		this.type = type;
		this.name = name;
		this.tail = tail;
	}

	public void printMe()
	{
		logNode("PARAM\n" + name);
		printChild(type);
		printChild(tail);
	}

	/* Declares the parameters in the current (function) scope.         */
	/* Must be called right after the function's beginScope().          */
	public Type semantMe()
	{
		SymbolTable table = SymbolTable.getInstance();

		/* duplicate parameter name */
		if (table.findInCurrentScope(name))
			throw new SemanticException(line);

		/* The type was already checked (and void rejected) by getTypes(). */
		table.enter(name, type.semantMe());

		if (tail != null)
			tail.semantMe();
		return null;
	}

	public TypeList getTypes()
	{
		Type t = type.semantMe();
		if (t == TypeVoid.getInstance())
			throw new SemanticException(line);

		TypeList rest = (tail == null) ? null : tail.getTypes();
		return new TypeList(t, rest);
	}
}
