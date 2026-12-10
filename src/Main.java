import java.io.*;
import ast.*;

public class Main {
	static public void main(String argv[]) {
		String inputFileName = argv[0];
		String outputFileName = argv[1];
		String result;

		try {
			Lexer l = new Lexer(new FileReader(inputFileName));
			Parser p = new Parser(l);
			AstProgram ast = (AstProgram) p.parse().value;
			ast.semantMe();
			result = "OK";
		} catch (Lexer.LexicalException e) {
			result = "ERROR";
		} catch (Parser.SyntaxError e) {
			result = "ERROR(" + e.line + ")";
		} catch (SemanticException e) {
			result = "ERROR(" + e.line + ")";
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}

		try (PrintWriter writer = new PrintWriter(outputFileName)) {
			writer.print(result);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
