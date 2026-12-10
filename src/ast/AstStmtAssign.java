package ast;
import types.*;
import symboltable.*;

/* stmt ::= var ASSIGN exp SEMICOLON */
public class AstStmtAssign extends AstStmt
{
	public AstVar var;
	public AstExp exp;

	public AstStmtAssign(AstVar var, AstExp exp, int line)
	{
		super(line);
		this.var = var;
		this.exp = exp;
	}

	public void printMe()
	{
		logNode("ASSIGN\nleft := right");
		printChild(var);
		printChild(exp);
	}

	public Type semantMe()
	{
		Type varType = var.semantMe();
		Type expType = exp.semantMe();

		boolean isAssignable = TypeUtils.isAssignable(varType, expType);

		if (!isAssignable)
			throw new SemanticException(line);

		
		return null;
	}
}
