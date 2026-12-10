package ast;
import types.*;
import symboltable.*;

/* stmt ::= varDec  (a local variable declaration inside a function) */
public class AstStmtVarDec extends AstStmt
{
	public AstVarDec varDec;

	public AstStmtVarDec(AstVarDec varDec, int line)
	{
		super(line);
		this.varDec = varDec;
	}

	public void printMe()
	{
		logNode("STMT\nVAR DEC");
		printChild(varDec);
	}

	public Type semantMe()
	{
		varDec.semantMe();
		return null;
	}
}
