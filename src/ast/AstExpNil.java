package ast;
import types.*;
import symboltable.*;

/* exp ::= NIL */
public class AstExpNil extends AstExp
{
	public AstExpNil(int line)
	{
		super(line);
	}

	public void printMe()
	{
		logNode("NIL");
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
