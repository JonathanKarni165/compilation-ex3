package ast;
import types.*;
import symboltable.*;

/* exp ::= var */
public class AstExpVar extends AstExp
{
	public AstVar var;

	public AstExpVar(AstVar var, int line)
	{
		super(line);
		this.var = var;
	}

	public void printMe()
	{
		logNode("EXP\nVAR");
		printChild(var);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
