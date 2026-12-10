package ast;
import types.*;

public abstract class AstNode
{
	/* Unique id, used only for the graphviz dot file */
	public int serialNumber;

	/* Source line (1-based) of the construct this node represents */
	public int line;

	protected AstNode(int line)
	{
		this.serialNumber = AstNodeSerialNumber.getFresh();
		this.line = line;
	}

	/* Print this subtree to the AST graphviz dot file */
	public abstract void printMe();

	/* Log this node with the given label */
	protected void logNode(String label)
	{
		AstGraphviz.getInstance().logNode(serialNumber, label);
	}

	/* Print a child subtree and draw an edge to it (does nothing for null) */
	protected void printChild(AstNode child)
	{
		if (child == null) return;
		child.printMe();
		AstGraphviz.getInstance().logEdge(serialNumber, child.serialNumber);
	}

	public abstract Type semantMe();
}
