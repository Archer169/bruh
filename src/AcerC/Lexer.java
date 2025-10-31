package AcerC;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static AcerC.TokenType.*;

public class Lexer
{
	public static ArrayList<String> Split
	(
		String data,
		String regex
	)
	{
		Pattern pattern = Pattern.compile
			(
				regex
			);
		Matcher matcher = pattern.matcher
			(
				data
			);

		ArrayList<String> tokens = new ArrayList<>();

		while
		(
			matcher.find()
		)
		{
			tokens.add
				(
					matcher.group()
				);
		}

		return tokens;
	}

	public static ArrayList<Token> Lex
	(
		ArrayList<String> splited
	)
	{
		ArrayList<Token> tokens = new ArrayList<>();

		for
		(
			String split : splited
		)
		{
			if
			(
				split.matches
					(
						"[A-Za-z]+"
					)
			)
			{
				tokens.add
					(
						new Token
							(
								IDENTIFIER,
								split
							)
					);
			}
			else if
			(
				split.matches
					(
						"[0-9]+"
					)
			)
			{
				tokens.add
					(
						new Token
							(
								NUMBER,
								split
							)
					);
			}
			else if
			(
				split.equals("=")
			)
			{
				tokens.add
					(
						new Token
							(
								EQUAL
							)
					);
			}
			else if
			(
				split.matches("'.'")
			)
			{
				String charLiteral = "" + split.charAt(1);

				tokens.add
					(
						new Token
							(
								CHAR,
								charLiteral
							)
					);
			}
			else if
			(
				split.equals(";")
			)
			{
				tokens.add
					(
						new Token
							(
								SEMICOLON
							)
					);
			}
			else if
			(
				split.equals("+")
			)
			{
				tokens.add
					(
						new Token
							(
								PLUS
							)
					);
			}
			else if
			(
				split.equals("-")
			)
			{
				tokens.add
					(
						new Token
							(
								MINUS
							)
					);
			}
			else if
			(
				split.equals("*")
			)
			{
				tokens.add
					(
						new Token
							(
								MULT
							)
					);
			}
			else if
			(
				split.equals("/")
			)
			{
				tokens.add
					(
						new Token
							(
								DIV
							)
					);
			}
			else if
			(
				split.equals(":")
			)
			{
				tokens.add
					(
						new Token
							(
								COLON
							)
					);
			}
			else if
			(
				split.equals(",")
			)
			{
				tokens.add
					(
						new Token
							(
								COMMA
							)
					);
			}
		}

		return tokens;
	}

	public static void main
	(
		String[] args
	) throws IOException
	{
		String data = Files.readString
			(
				Path.of
					(
						args
							[
								0
							]
					)
			);

		ArrayList<String> splitedData = Split
			(
				data,
				"[^\\s;,]+|;|,"
			);

		ArrayList<Token> tokens = Lex
			(
				splitedData
			);

		for
		(
			Token token : tokens
		)
		{
			System.out.println
				(
					token.Print()
				);
		}
	}
}
