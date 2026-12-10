package ast;
import types.*;
import symboltable.*;

/* newExp ::= NEW type | NEW type LBRACK exp RBRACK                        */
/* size is null for "new T" (an object), non-null for "new T[n]" (array). */
public class AstNewExp extends AstNode
{
	public AstType type;
	public AstExp size;

	public AstNewExp(AstType type, AstExp size, int line)
	{
		super(line);
		this.type = type;
		this.size = size;
	}

	public void printMe()
	{
		logNode(size == null ? "NEW" : "NEW\nARRAY");
		printChild(type);
		printChild(size);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
