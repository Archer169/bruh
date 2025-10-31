package Compiler1;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tokenizer {
    public ArrayList<String> Tokenize (String data)
    {
        Pattern pattern = Pattern.compile("[^\\s;\"]+|;|\"");
        Matcher matcher = pattern.matcher(data);

        ArrayList<String> tokens = new ArrayList<>();

        while (matcher.find()) {
            tokens.add(matcher.group());
        }

        return tokens;
    }
}
