package ast;
import types.*;
import symboltable.*;

/* stmt ::= callExp SEMICOLON */
public class AstStmtCall extends AstStmt
{
	public AstCallExp call;

	public AstStmtCall(AstCallExp call, int line)
	{
		super(line);
		this.call = call;
	}

	public void printMe()
	{
		logNode("STMT\nCALL");
		printChild(call);
	}

	public Type semantMe()
	{
		/* A call used as a statement: check it, and discard its return type */
		call.semantMe();
		return null;
	}
}
