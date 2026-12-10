package ast;
import types.*;
import symboltable.*;

/* arrayTypedef ::= ARRAY ID EQ type LBRACK RBRACK SEMICOLON */
public class AstArrayTypedef extends AstDec
{
	public String name;
	public AstType elemType;

	public AstArrayTypedef(String name, AstType elemType, int line)
	{
		super(line);
		this.name = name;
		this.elemType = elemType;
	}

	public void printMe()
	{
		logNode("ARRAY TYPEDEF\n" + name);
		printChild(elemType);
	}

	public Type semantMe()
	{
		SymbolTable table = SymbolTable.getInstance();

		/* The name must not already be declared in the (global) scope: */
		/* no other type, variable, function, or PrintInt/PrintString.  */
		if (table.findInCurrentScope(name))
			throw new SemanticException(line);

		/* Resolve the element type (throws if it is not a declared type) */
		Type elemT = elemType.semantMe();

		/* Arrays cannot be defined over void */
		if (elemT == TypeVoid.getInstance())
			throw new SemanticException(line);

		/* Create the one TypeArray object for this declaration and push it */
		/* to the symbol table, so later uses of the name resolve to it.    */
		TypeArray arrayType = new TypeArray(name, elemT);
		/* Enter the new type in the symbol table */
		table.enter(name, arrayType);
		return arrayType;
	}
}
