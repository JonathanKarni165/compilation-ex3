package ast;
import types.Type;
/* program ::= dec program | dec */
public class AstProgram extends AstNode
{
	public AstDec head;
	public AstProgram tail;

	public AstProgram(AstDec head, AstProgram tail, int line)
	{
		super(line);
		this.head = head;
		this.tail = tail;
	}

	public void printMe()
	{
		logNode("PROGRAM");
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
