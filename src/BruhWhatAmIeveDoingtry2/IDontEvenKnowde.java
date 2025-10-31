package BruhWhatAmIeveDoingtry2;

import java.util.ArrayList;

public class IDontEvenKnowde
{
	String type;           // e.g. "Statement", "Variable", "Value", "Operator"
	String value;          // e.g. "int", "x", "=", "5"
	ArrayList<IDontEvenKnowde> children;   // sub-IDontEvenKnowdes

	IDontEvenKnowde(String type, String value) {
		this.type = type;
		this.value = value;
		this.children = new ArrayList<>();
	}

	void add(IDontEvenKnowde child) {
		children.add(child);
	}

	// Print the tree with indentation
	void print(String indent) {
		System.out.println(indent + type + (value != null ? " (" + value + ")" : ""));
		for (IDontEvenKnowde c : children) {
			c.print(indent + "  ");
		}
	}
}