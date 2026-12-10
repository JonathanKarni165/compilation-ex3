package ast;
import types.*;
import symboltable.*;

/* type ::= ID  (a class or array type name) */
public class AstTypeName extends AstType
{
	public String name;

	public AstTypeName(String name, int line)
	{
		super(line);
		this.name = name;
	}

	public void printMe()
	{
		logNode("TYPE\n" + name);
	}

	public Type semantMe()
	{
		Type t = SymbolTable.getInstance().find(name);
		if (t == null)
			throw new SemanticException(line);
		return t;
	}
}
