package ast;

public class SemanticException extends RuntimeException
{
	public final int line;

	public SemanticException(int line)
	{
		this.line = line;
	}
}