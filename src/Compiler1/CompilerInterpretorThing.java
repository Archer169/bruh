package Compiler1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CompilerInterpretorThing {
    public static void Compile(ArrayList<String> tokens, Map<String, Integer> intVariables, Map<String, Character> charVariables) {
        for (int i = 0; i < tokens.size(); i++) {
            String token = tokens.get(i);

            switch (token) {
                case "int" -> {
                    if (tokens.get(i + 2).equals("=") &&
                            tokens.get(i + 4).equals(";")) {
                        String variableName = tokens.get(i + 1);

                        i += 3;

                        intVariables.put(variableName, Integer.parseInt(tokens.get(i)));
                        i++;
                    }
                    else throw new IllegalStateException("illegal int variable definition.");
                }
                case "char" -> {
                    if (tokens.get(i + 2).equals("=") &&
                            tokens.get(i + 3).equals("\"") &&
                            tokens.get(i + 5).equals("\"") &&
                            tokens.get(i + 4).length() == 1 &&
                            tokens.get(i + 6).equals(";")) {
                        String variableName = tokens.get(i + 1);

                        i += 4;

                        charVariables.put(variableName, tokens.get(i).charAt(0));
                        i += 2;
                    }
                    else throw new IllegalStateException("illegal char variable definition.");
                }
                case "=" -> {
                    if (intVariables.containsKey(tokens.get(i - 1)) && tokens.get(i + 2).equals(";")) {
                        if (intVariables.containsKey(tokens.get(i += 1))) {
                            intVariables.put(tokens.get(i - 2), intVariables.get(tokens.get(i)));
                        }
                        else intVariables.put(tokens.get(i - 2), Integer.parseInt(tokens.get(i)));
                        i++;
                    }
                    else if
					(
						charVariables.containsKey(tokens.get(i - 1)) &&
						tokens.get(i + 1).equals("\"") &&
						tokens.get(i + 2).length() == 1 &&
						tokens.get(i + 3).equals("\"") &&
						tokens.get(i + 4).equals(";")
					)
					{
                        charVariables.put(tokens.get(i - 1), tokens.get(i += 2).charAt(0));
                        i += 2;
                    } else if (charVariables.containsKey(tokens.get(i - 1)) &&
                            charVariables.containsKey(tokens.get(i + 1)) &&
                            tokens.get(i + 2).equals(";")) {
                        charVariables.put(tokens.get(i - 1), charVariables.get(tokens.get(i += 1)));
                    }
                    else {
                        throw new IllegalStateException("Invalid variable setting.");
                    }
                }
                default -> {
                    if (!tokens.contains(token)) throw new IllegalStateException("illegal int variable definition.");
                }
            }
        }

        System.out.println(intVariables);
        System.out.println(charVariables);
    }
    
    public static void main(String[] args) throws IOException {
        String data = Files.readString(Path.of(args[0]));

        Tokenizer tokenizer = new Tokenizer();
        ArrayList<String> tokens = tokenizer.Tokenize(data);

        Map<String, Integer> intVariables = new HashMap<>();
        Map<String, Character> charVariables = new HashMap<>();

        for (String token : tokens)
        {
            System.out.println(token);
        }

        Compile(tokens, intVariables, charVariables);
    }
}