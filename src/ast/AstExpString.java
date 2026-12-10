package ast;
import types.*;
import symboltable.*;

/* exp ::= STRING                                                    */
/* value is the token text as the lexer returns it, quotes included. */
public class AstExpString extends AstExp
{
	public String value;

	public AstExpString(String value, int line)
	{
		super(line);
		this.value = value;
	}

	public void printMe()
	{
		/* Drop the quotes: a raw " would break the graphviz label */
		logNode("STRING(" + value.replace("\"", "") + ")");
	}

	public Type semantMe()
	{
		// TODO
		return TypeString.getInstance();
	}
}
