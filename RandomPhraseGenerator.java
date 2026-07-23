package comprehensive;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;
import java.util.Stack;

public class RandomPhraseGenerator {
	private HashMap<String, ArrayList<String>> nonterminalHashMap;
	private Stack<String> phraseStack;
	private int rand = 0;
	private static final int[] LIST_OF_PRIMES = { 2, 3, 5, 7, 11, 13, 17 };

	public RandomPhraseGenerator(String filename) {
		Stack phraseStack = new Stack<String>();
		phraseStack = new Stack<String>();
		nonterminalHashMap = new HashMap<String, ArrayList<String>>();
		constructHashMap(filename);

	}

	private void constructHashMap(String filename) {
		try {
			File file = new File(filename);
			Scanner scanner = new Scanner(file);
			while (scanner.hasNext()) {
				if (scanner.next().equals("{")) {
					constructNonTerminal(scanner);
				}

			}
		} catch (Exception e) {
			System.out.println("file not found");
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

			if (nextLine != "") {
				mapValue.add(nextLine);
			}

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
			if (line.charAt(i) == '<') {
				chunks.add(chunk);
				chunk = "";
				chunk += line.charAt(i);
			} else if (line.charAt(i) == '>') {
				chunk += line.charAt(i);
				chunks.add(chunk);
				chunk = "";
			} else {
				chunk += line.charAt(i);
			}
		}
		chunks.add(chunk);

		for (String token : chunks) {
			if (token != "") {
				phraseStack.push(token);
			}
		}
	}

	private String generatePhrase() {
		phraseStack = new Stack<String>();
		StringBuilder constructedSentence = new StringBuilder();

		phraseStack.push("<start>");

		while (!phraseStack.isEmpty()) {
			String nextToken = phraseStack.pop();
			if (nextToken.charAt(0) == '<') {
				ArrayList<String> options = nonterminalHashMap.get(nextToken);

				String randOption = options.get((LIST_OF_PRIMES[rand++ % 7]) % options.size());
				parseMapValue(randOption);

			} else {
				constructedSentence.insert(0, nextToken);
			}

		}
		return constructedSentence.toString();
	}

	public static void main(String[] args) {
		RandomPhraseGenerator phraseGenerator = new RandomPhraseGenerator(args[0]);

		for (int i = 0; i < Integer.parseInt(args[1]); i++) {
			System.out.println(phraseGenerator.generatePhrase());
		}
	}

}
