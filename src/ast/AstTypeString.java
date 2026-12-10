package ast;
import types.*;
import symboltable.*;

/* type ::= TYPE_STRING */
public class AstTypeString extends AstType
{
	public AstTypeString(int line)
	{
		super(line);
	}

	public void printMe()
	{
		logNode("TYPE\nstring");
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
