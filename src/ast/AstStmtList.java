package ast;
import types.Type;
/* stmtList ::= stmt stmtList | stmt */
public class AstStmtList extends AstNode
{
	public AstStmt head;
	public AstStmtList tail;

	public AstStmtList(AstStmt head, AstStmtList tail, int line)
	{
		super(line);
		this.head = head;
		this.tail = tail;
	}

	public void printMe()
	{
		logNode("STMT\nLIST");
		printChild(head);
		printChild(tail);
	}
	
	public Type semantMe()
	{
		head.semantMe();
		if (tail != null)
			tail.semantMe();
		return null;
	}
}
