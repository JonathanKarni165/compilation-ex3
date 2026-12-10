package ast;
import types.*;
import symboltable.*;

/* stmt ::= WHILE LPAREN exp RPAREN LBRACE stmtList RBRACE */
public class AstStmtWhile extends AstStmt
{
	public AstExp cond;
	public AstStmtList body;

	public AstStmtWhile(AstExp cond, AstStmtList body, int line)
	{
		super(line);
		this.cond = cond;
		this.body = body;
	}

	public void printMe()
	{
		logNode("WHILE");
		printChild(cond);
		printChild(body);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
