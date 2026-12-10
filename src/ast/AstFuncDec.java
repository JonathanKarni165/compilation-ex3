package ast;
import types.*;
import symboltable.*;

/* funcDec ::= type ID LPAREN [ paramList ] RPAREN LBRACE stmtList RBRACE */
/* params is null when the function has no parameters.                   */
public class AstFuncDec extends AstDec
{
	public AstType returnType;
	public String name;
	public AstParamList params;
	public AstStmtList body;

	public AstFuncDec(AstType returnType, String name, AstParamList params, AstStmtList body, int line)
	{
		super(line);
		this.returnType = returnType;
		this.name = name;
		this.params = params;
		this.body = body;
	}

	public void printMe()
	{
		logNode("FUNC DEC\n" + name);
		printChild(returnType);
		printChild(params);
		printChild(body);
	}

	public Type semantMe()
	{
		// TODO
		return null;
	}
}
