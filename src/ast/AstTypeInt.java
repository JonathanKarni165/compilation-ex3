package ast;
import types.*;
import symboltable.*;

/* type ::= TYPE_INT */
public class AstTypeInt extends AstType
{
	public AstTypeInt(int line)
	{
		super(line);
	}

	public void printMe()
	{
		logNode("TYPE\nint");
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
