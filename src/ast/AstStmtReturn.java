package ast;
import types.*;
import symboltable.*;

/* stmt ::= RETURN [ exp ] SEMICOLON */
/* exp is null for a bare "return;"  */
public class AstStmtReturn extends AstStmt
{
	public AstExp exp;

	public AstStmtReturn(AstExp exp, int line)
	{
		super(line);
		this.exp = exp;
	}

	public void printMe()
	{
		logNode("RETURN");
		printChild(exp);
	}

	public Type semantMe()
	{
		Type returnType = 
		return null;
	}
}
