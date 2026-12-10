package ast;
import types.*;
import symboltable.*;

/* var ::= ID */
public class AstVarSimple extends AstVar
{
	public String name;

	public AstVarSimple(String name, int line)
	{
		super(line);
		this.name = name;
	}

	public void printMe()
	{
		logNode("SIMPLE\nVAR\n(" + name + ")");
	}

	public Type semantMe()
	{
		Type t = SymbolTable.getInstance().find(name);
		if (t == null)
			throw new SemanticException(line);
		return t;
	}
}
