package ast;
import types.*;
import symboltable.*;

/* var ::= var LBRACK exp RBRACK */
public class AstVarSubscript extends AstVar
{
	public AstVar var;
	public AstExp subscript;

	public AstVarSubscript(AstVar var, AstExp subscript, int line)
	{
		super(line);
		this.var = var;
		this.subscript = subscript;
	}

	public void printMe()
	{
		logNode("SUBSCRIPT\nVAR\n...[...]");
		printChild(var);
		printChild(subscript);
	}

	public Type semantMe()
	{
		Type t1 = var.semantMe();
		Type t2 = subscript.semantMe();
		if (t2 != TypeInt.getInstance() || !t1.isArray())
			throw new SemanticException(line);
		return ((TypeArray)t1).elemType;
	}
}
