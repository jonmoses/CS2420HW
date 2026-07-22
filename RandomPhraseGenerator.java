package comprehensive;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

public class RandomPhraseGenerator {
	private HashMap<String, ArrayList<String>> nonterminalHashMap;
	Stack<String> phraseStack;

	public RandomPhraseGenerator(String filename, int numberOfPhrases) {
		Stack phraseStack = new Stack<String>();
		phraseStack = new Stack<String>();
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
			mapValue.add(nextLine);

			/*
			 * while (lineScanner.hasNext()) { String nextToken = lineScanner.next(); if
			 * (nextToken.charAt(0) == '<') { Integer terminalEndIndex = null; for (int i =
			 * 0; i < nextToken.length(); i++) { if (nextToken.charAt(i) == '>') {
			 * terminalEndIndex = i; } }
			 * 
			 * } }
			 */

		}
		nonterminalHashMap.put(key, mapValue);

	}

	private void parseMapValue(String line) {
		ArrayList<String> chunks = new ArrayList<String>();
		String chunk = "";
		for (int i = 0; i < line.length(); i++) {
			if (line.charAt(i) == '<' || line.charAt(i) == '>') {
				chunk += line.charAt(i);
				chunks.add(chunk);
				chunk = "";
			} else {
				chunk += line.charAt(i);
			}
		}
		chunks.add(chunk);

		for (String token : chunks) {
			phraseStack.push(token);
		}
	}

	private String generatePhrase() {
		phraseStack = new Stack<String>();
		String constructedSentence = "";

		phraseStack.push("<start>");

		while (!phraseStack.isEmpty()) {
			String nextToken = phraseStack.pop();
			if (nextToken.charAt(0) == '<') {
				constructedSentence = nextToken + constructedSentence;
			} else {
				parseMapValue(nextToken);
			}

		}
		return constructedSentence;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
