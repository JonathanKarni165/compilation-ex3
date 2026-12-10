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
		// TODO
		return null;
	}
}
