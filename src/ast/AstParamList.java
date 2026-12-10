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

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
