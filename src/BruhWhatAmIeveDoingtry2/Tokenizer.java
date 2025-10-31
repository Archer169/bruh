package BruhWhatAmIeveDoingtry2;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tokenizer
{
    public ArrayList<String> tokenize (String data, String regex)
    {
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(data);

		ArrayList<String> tokens = new ArrayList<>();

		while (matcher.find()) {
			tokens.add(matcher.group());
		}

		return tokens;
    }
}
