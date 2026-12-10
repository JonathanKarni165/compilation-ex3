package ast;
import types.*;
import symboltable.*;

/* type ::= TYPE_VOID */
public class AstTypeVoid extends AstType
{
	public AstTypeVoid(int line)
	{
		super(line);
	}

	public void printMe()
	{
		logNode("TYPE\nvoid");
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
