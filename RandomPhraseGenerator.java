package comprehensive;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

public class RandomPhraseGenerator {
	private Stack<String> phraseStack;
	private HashMap<String, String[]> nonterminalHashMap;
	
	public RandomPhraseGenerator(String filename, int numberOfPhrases) {
		phraseStack = new Stack<String>();
		nonterminalHashMap = constructHashMap(filename);
	}
	
	
	private HashMap<String, String[]> constructHashMap(String filename) {
		try {
			Scanner scanner = new Scanner(filename);
			while (scanner.hasNext()) {
				
			}
		} catch (Exception e) {
			
		}
		
	}
	
	private String generatePhrase() {
		String constructedSentence = "";
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
