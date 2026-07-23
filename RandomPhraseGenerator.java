package comprehensive;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

public class RandomPhraseGenerator {
	private HashMap<String, ArrayList<ArrayList<String>>> nonterminalHashMap;
	private int rand = 0;
	private static final int[] LIST_OF_PRIMES = { 2, 3, 5, 7, 11, 13, 17 };

	public RandomPhraseGenerator(String filename) {
		nonterminalHashMap = new HashMap<String, ArrayList<ArrayList<String>>>();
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
			scanner.close();
		} catch (Exception e) {
			System.out.println("file not found");
		}

	}

	private void constructNonTerminal(Scanner scanner) {
		String key = scanner.next();
		String nextLine = "";
		ArrayList<ArrayList<String>> mapValue = new ArrayList<ArrayList<String>>();
		while (scanner.hasNext()) {
			nextLine = scanner.nextLine();
			if (nextLine.equals("}")) {
				break;
			}

			if (nextLine != "") {
				mapValue.add(parseMapValue(nextLine));
			}
		}

		nonterminalHashMap.put(key, mapValue);
	}

	private ArrayList<String> parseMapValue(String line) {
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

		return chunks;

	}

	// Takes the value from the hashmap and pushes it onto the stack
	public void pushLineToStack(ArrayList<String> chunks, Stack<String> phraseStack) {
		for (int i = chunks.size() - 1; i >= 0; i--) { 
			String token = chunks.get(i);
			if (token != "") {
				phraseStack.push(token);
			}
		}
	}

	private String generatePhrase() {
		Stack<String> phraseStack = new Stack<String>();
		StringBuilder constructedSentence = new StringBuilder();

		phraseStack.push("<start>");

		while (!phraseStack.isEmpty()) {
			String nextToken = phraseStack.pop();
			if (nextToken.charAt(0) == '<') {
				ArrayList<ArrayList<String>> options = nonterminalHashMap.get(nextToken);

				ArrayList<String> randOption = options.get((LIST_OF_PRIMES[rand++ % 7]) % options.size());
				pushLineToStack(randOption, phraseStack);

			} else {
				constructedSentence.append(nextToken);
				}

		}
		return constructedSentence.toString();
	}

	public static void main(String[] args) {
	    RandomPhraseGenerator g = new RandomPhraseGenerator(args[0]);
	    int total = Integer.parseInt(args[1]);

	    StringBuilder allPhrases = new StringBuilder();
	    for (int i = 0; i < total; i++) {
	        allPhrases.append(g.generatePhrase()).append('\n');
	    }
	    System.out.print(allPhrases);
	}

}
