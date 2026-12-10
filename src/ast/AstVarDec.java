package ast;
import types.*;
import symboltable.*;

/* varDec ::= type ID [ ASSIGN exp | ASSIGN newExp ] SEMICOLON */
/* At most one of initExp / initNew is non-null.               */
public class AstVarDec extends AstDec
{
	public AstType type;
	public String name;
	public AstExp initExp;
	public AstNewExp initNew;

	public AstVarDec(AstType type, String name, AstExp initExp, AstNewExp initNew, int line)
	{
		super(line);
		this.type = type;
		this.name = name;
		this.initExp = initExp;
		this.initNew = initNew;
	}

	public void printMe()
	{
		logNode("VAR DEC\n" + name);
		printChild(type);
		

	
		printChild(initNew);
	}

	public Type semantMe()
	{
		SymbolTable table = SymbolTable.getInstance();
		Type t = type.semantMe();
		if (table.findInCurrentScope(name) || t == TypeVoid.getInstance())
			throw new SemanticException(line);
		if(initExp != null && t != initExp.semantMe())
			throw new SemanticException(line);
		table.enter(name, t);
		return t;
	}
}
