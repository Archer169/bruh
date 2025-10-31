package BruhWhatAmIeveDoingtry2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Compiler
{
	public void LexerOrSomething () {

	}

	public static void main(String[] args) throws IOException
	{
		String data = Files.readString(Path.of(args[0]));
		String regex = "[^\\s;\"]+|;|\"";

		ArrayList<String> tokens = new Tokenizer().tokenize(data, regex);

		for (String token : tokens)
		{
			System.out.println(token);
		}
	}
}
