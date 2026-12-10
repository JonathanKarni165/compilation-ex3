package ast;
import types.*;
import symboltable.*;

/* exp ::= exp (PLUS | MINUS | TIMES | DIVIDE | LT | GT | EQ | AND | OR) exp */
public class AstExpBinop extends AstExp
{
	/* Operator codes: pass one of these as the op argument */
	public static final int PLUS   = 0;
	public static final int MINUS  = 1;
	public static final int TIMES  = 2;
	public static final int DIVIDE = 3;
	public static final int LT     = 4;
	public static final int GT     = 5;
	public static final int EQ     = 6;
	public static final int AND    = 7;
	public static final int OR     = 8;

	private static final String[] OP_NAMES = {"+", "-", "*", "/", "<", ">", "=", "and", "or"};

	public AstExp left;
	public AstExp right;
	public int op;

	public AstExpBinop(AstExp left, AstExp right, int op, int line)
	{
		super(line);
		this.left = left;
		this.right = right;
		this.op = op;
	}

	public void printMe()
	{
		logNode("BINOP(" + OP_NAMES[op] + ")");
		printChild(left);
		printChild(right);
	}

	public Type semantMe() {

		Type l = left.semantMe();   // if left has an error, it throws; we never get past here
		Type r = right.semantMe();
		TypeInt INT = TypeInt.getInstance();
		TypeString STR = TypeString.getInstance();

		// is equal - return 0/1
		if (op == EQ) {
			if (!TypeUtils.isComparable(l, r)) 
				throw new SemanticException(line);
				
			return INT;
		}

		if (op == PLUS && l == STR && r == STR)
			return STR;

		// rest of the operators are only for integers
		if (l != INT || r != INT) 
			throw new SemanticException(line);

		// devide by zero
		if (op == DIVIDE && right instanceof AstExpInt && ((AstExpInt) right).value == 0)
			throw new SemanticException(line);
		return INT;
	}
}
