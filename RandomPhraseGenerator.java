package comprehensive;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

public class RandomPhraseGenerator {
	private HashMap<String, ArrayList<String>> nonterminalHashMap;

	public RandomPhraseGenerator(String filename, int numberOfPhrases) {
		Stack phraseStack = new Stack<String>();
		constructHashMap(filename);
	}

	private void constructHashMap(String filename) {
		try {
			Scanner scanner = new Scanner(filename);
			while (scanner.hasNext()) {
				if (scanner.next().equals("{")) {
					constructNonTerminal(scanner);
				}

			}
		} catch (Exception e) {

		}

	}

	private void constructNonTerminal(Scanner scanner) {
		String key = scanner.next();
		String nextLine = "";
		ArrayList<String> mapValue = new ArrayList<String>();
		while (scanner.hasNext()) {
			nextLine = scanner.nextLine();
			if (nextLine.equals("}")) {
				break;
			}

			Scanner lineScanner = new Scanner(nextLine);
			while (lineScanner.hasNext()) {
				String nextToken = lineScanner.next();
				if (nextToken.charAt(0) == '<') {

				}
			}

		}
		nonterminalHashMap.put(key, mapValue);

	}

	private String generatePhrase() {
		Stack<String> phraseStack = new Stack<String>();

		String constructedSentence = "";

		phraseStack.push("<start>");

		while (!phraseStack.isEmpty()) {
			String nextToken = phraseStack.pop();
			if (nextToken.charAt(0) == '<') {

			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
