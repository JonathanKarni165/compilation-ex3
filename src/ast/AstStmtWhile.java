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
		SymbolTable.getInstance().beginScope();
		Type condType = cond.semantMe();
		if (condType != TypeInt.getInstance())
			throw new SemanticException(line);

		body.semantMe();
		SymbolTable.getInstance().endScope();

		return null;
	}
}
