package ast;
import types.*;
import symboltable.*;

/* stmt ::= var ASSIGN newExp SEMICOLON */
public class AstStmtAssignNew extends AstStmt
{
	public AstVar var;
	public AstNewExp exp;

	public AstStmtAssignNew(AstVar var, AstNewExp exp, int line)
	{
		super(line);
		this.var = var;
		this.exp = exp;
	}

	public void printMe()
	{
		logNode("ASSIGN NEW\nleft := new ...");
		printChild(var);
		printChild(exp);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
