package ast;
import types.*;

/* exp ::= [ MINUS ] INT  (for MINUS INT, pass the negated value) */
public class AstExpInt extends AstExp
{
	public int value;

	public AstExpInt(int value, int line)
	{
		super(line);
		this.value = value;
	}

	public void printMe()
	{
		logNode("INT(" + value + ")");
	}

	public Type semantMe()
	{
		return TypeInt.getInstance();
	}
}
