package ast;
import types.*;
import symboltable.*;

/* cFieldList ::= cField cFieldList | cField */
/* Each field is an AstVarDec or an AstFuncDec. */
public class AstClassFieldList extends AstNode
{
	public AstDec head;
	public AstClassFieldList tail;

	public AstClassFieldList(AstDec head, AstClassFieldList tail, int line)
	{
		super(line);
		this.head = head;
		this.tail = tail;
	}

	public void printMe()
	{
		logNode("FIELD\nLIST");
		printChild(head);
		printChild(tail);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
