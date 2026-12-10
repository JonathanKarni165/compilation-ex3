package ast;
import types.*;
import symboltable.*;

/* var ::= var DOT ID */
public class AstVarField extends AstVar
{
	public AstVar var;
	public String fieldName;

	public AstVarField(AstVar var, String fieldName, int line)
	{
		super(line);
		this.var = var;
		this.fieldName = fieldName;
	}

	public void printMe()
	{
		logNode("FIELD\nVAR\n..." + fieldName);
		printChild(var);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
