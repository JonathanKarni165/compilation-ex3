package ast;
import types.*;
import symboltable.*;

/* argList ::= exp COMMA argList | exp */
public class AstArgList extends AstNode
{
	public AstExp head;
	public AstArgList tail;

	public AstArgList(AstExp head, AstArgList tail, int line)
	{
		super(line);
		this.head = head;
		this.tail = tail;
	}

	public void printMe()
	{
		logNode("ARG\nLIST");
		printChild(head);
		printChild(tail);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
