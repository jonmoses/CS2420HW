package comprehensive;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Generates random phrases from a context-free grammar. The grammar is read
 * from an input file and stored in a HashMap for efficient lookup during phrase
 * generation.
 *
 * @author Jaron Burton & Jon Moses
 * @version 7.28.2026
 */
public class RandomPhraseGenerator {

	private HashMap<String, ArrayList<ArrayList<String>>> nonterminalHashMap;

	/**
	 * Creates a random phrase generator using the specified grammar file.
	 *
	 * @param filename the grammar file to load
	 */
	public RandomPhraseGenerator(String filename) {
		nonterminalHashMap = new HashMap<>();
		constructHashMap(filename);
	}

	/**
	 * Reads the grammar file and stores each non-terminal and its production rules
	 * in the HashMap.
	 *
	 * @param filename the grammar file to parse
	 */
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

	/**
	 * Reads a single non-terminal definition from the grammar file and stores all
	 * of its production rules.
	 *
	 * @param scanner the scanner reading the grammar file
	 */
	private void constructNonTerminal(Scanner scanner) {
		String key = scanner.next();
		String nextLine = "";

		ArrayList<ArrayList<String>> mapValue = new ArrayList<>();

		while (scanner.hasNext()) {

			nextLine = scanner.nextLine();

			if (nextLine.equals("}")) {
				break;
			}

			if (!nextLine.isEmpty()) {
				mapValue.add(parseMapValue(nextLine));
			}
		}

		nonterminalHashMap.put(key, mapValue);
	}

	/**
	 * Splits a production rule into individual tokens. Tokens are either literal
	 * text or non-terminals enclosed in angle brackets.
	 *
	 * @param line a production rule from the grammar
	 * @return a list containing each token in the production rule
	 */
	private ArrayList<String> parseMapValue(String line) {
		ArrayList<String> chunks = new ArrayList<>();
		String chunk = "";

		for (int i = 0; i < line.length(); i++) {

			if (line.charAt(i) == '<') {

				if (!chunk.isEmpty()) {
					chunks.add(chunk);
				}

				chunk = "<";

			} else if (line.charAt(i) == '>') {

				chunk += ">";
				chunks.add(chunk);
				chunk = "";

			} else {
				chunk += line.charAt(i);
			}
		}

		if (!chunk.isEmpty()) {
			chunks.add(chunk);
		}

		return chunks;
	}

	/**
	 * Pushes every token in a production rule onto the stack in reverse order so
	 * the rule is processed correctly.
	 *
	 * @param chunks      the production rule to push
	 * @param phraseStack the stack used during phrase generation
	 */
	public void pushLineToStack(ArrayList<String> chunks, Stack<String> phraseStack) {
		for (int i = chunks.size() - 1; i >= 0; i--) {

			String token = chunks.get(i);

			if (!token.isEmpty()) {
				phraseStack.push(token);
			}
		}
	}

	/**
	 * Generates a single random phrase by expanding grammar rules beginning with
	 * the <start> non-terminal.
	 *
	 * @return a randomly generated phrase
	 */
	private String generatePhrase() {
		Stack<String> phraseStack = new Stack<>();
		StringBuilder constructedSentence = new StringBuilder();

		phraseStack.push("<start>");

		while (!phraseStack.isEmpty()) {

			String nextToken = phraseStack.pop();

			if (nextToken.charAt(0) == '<') {

				ArrayList<ArrayList<String>> options = nonterminalHashMap.get(nextToken);

				if (options == null) {
					throw new IllegalArgumentException("Unknown non-terminal: " + nextToken);
				}

				int randomIndex = ThreadLocalRandom.current().nextInt(options.size());

				pushLineToStack(options.get(randomIndex), phraseStack);

			} else {
				constructedSentence.append(nextToken);
			}
		}

		return constructedSentence.toString();
	}

	/**
	 * Generates and prints the requested number of random phrases.
	 *
	 * @param args command-line arguments: args[0] = grammar filename args[1] =
	 *             number of phrases to generate
	 */
	public static void main(String[] args) {
		RandomPhraseGenerator phraseGenerator = new RandomPhraseGenerator(args[0]);

		for (int i = 0; i < Integer.parseInt(args[1]); i++) {
			System.out.println(phraseGenerator.generatePhrase());
		}

	}
}