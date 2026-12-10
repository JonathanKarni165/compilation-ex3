package ast;
import types.*;
import symboltable.*;

/* stmt ::= IF LPAREN exp RPAREN LBRACE stmtList RBRACE [ ELSE LBRACE stmtList RBRACE ] */
/* elseBody is null when there is no ELSE.                                              */
public class AstStmtIf extends AstStmt
{
	public AstExp cond;
	public AstStmtList body;
	public AstStmtList elseBody;

	public AstStmtIf(AstExp cond, AstStmtList body, AstStmtList elseBody, int line)
	{
		super(line);
		this.cond = cond;
		this.body = body;
		this.elseBody = elseBody;
	}

	public void printMe()
	{
		logNode(elseBody == null ? "IF" : "IF\nELSE");
		printChild(cond);
		printChild(body);
		printChild(elseBody);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
