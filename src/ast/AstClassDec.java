package ast;
import types.*;
import symboltable.*;

/* classDec ::= CLASS ID [ EXTENDS ID ] LBRACE cFieldList RBRACE */
/* parentName is null when there is no EXTENDS.                  */
public class AstClassDec extends AstDec
{
	public String name;
	public String parentName;
	public AstClassFieldList fields;

	public AstClassDec(String name, String parentName, AstClassFieldList fields, int line)
	{
		super(line);
		this.name = name;
		this.parentName = parentName;
		this.fields = fields;
	}

	public void printMe()
	{
		String label = "CLASS\n" + name;
		if (parentName != null) label += "\nextends " + parentName;
		logNode(label);
		printChild(fields);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
