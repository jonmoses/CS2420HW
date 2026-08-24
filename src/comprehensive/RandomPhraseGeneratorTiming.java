package comprehensive;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

/**
 * Timing experiments for {@link RandomPhraseGenerator}.
 *
 * WHAT THE GENERATOR ACTUALLY DOES
 * --------------------------------
 * There are two distinct phases, and they are timed separately here:
 *
 *   1. CONSTRUCTION -- the constructor scans the grammar file once, splitting
 *      every production rule into tokens and storing them in a HashMap keyed by
 *      non-terminal. This is O(F), linear in the number of characters F in the
 *      grammar file, and it happens exactly once no matter how many phrases are
 *      later generated.
 *
 *   2. GENERATION -- generatePhrase() pushes <start> onto a stack and repeatedly
 *      pops. A non-terminal is replaced by a randomly chosen production (a HashMap
 *      lookup, an O(1) ThreadLocalRandom draw, then one push per token in that
 *      production); a terminal is appended to a StringBuilder. Every push and
 *      every pop is O(1) amortized, so the cost of one phrase is
 *
 *          Theta(number of tokens in the phrase's derivation tree)
 *
 *      i.e. the SIZE OF THE DERIVATION TREE, not the size of the grammar. This is
 *      the single fact that both experiments below are designed to test.
 *
 * EXPERIMENT 1 -- increasing non-terminals per production rule
 * -----------------------------------------------------------
 * Let k = the number of non-terminal occurrences in each production rule. k is the
 * BRANCHING FACTOR of the derivation tree, so the tree has roughly k^L nodes where
 * L is the number of expansion levels the grammar forces before reaching terminals.
 * Growing k therefore does something completely different depending on the shape of
 * the grammar, and a single sweep would hide that. So Experiment 1 sweeps k over two
 * grammar families that are identical except for their depth:
 *
 *   1A. FLAT grammar (L = 1 level of expansion):
 *           <start> -> <word> repeated k times
 *           <word>  -> one of P terminal words
 *       The derivation tree is one root with k children, so the tree has k + 1 nodes
 *       and generation should be Theta(k) -- LINEAR in k.
 *
 *   1B. LAYERED grammar (L = 5 levels of expansion):
 *           <start> -> <lvl1> repeated k times
 *           <lvl_i> -> <lvl_(i+1)> repeated k times      (i = 1..4)
 *           <lvl5>  -> one of P terminal words
 *       The derivation tree is a complete k-ary tree of depth 5, so it has
 *       Theta(k^5) nodes and generation should be Theta(k^5) -- EXPONENTIAL in k.
 *
 * In BOTH families every production rule of a given non-terminal is structurally
 * identical (same number of non-terminals, differing only in which words/branches
 * are named), so the derivation tree size is DETERMINISTIC for a given k. That
 * removes phrase-length randomness from the measurement entirely and is what makes
 * the k-sweep a clean controlled experiment.
 *
 * Also controlled in 1A: the grammar contains exactly 2 non-terminals for every k,
 * so the HashMap never changes size. The ONLY thing that varies with k is the number
 * of non-terminals per production rule -- which is exactly the variable named in the
 * assignment. Construction time is recorded alongside generation time for 1A, since
 * the one production line does get longer as k grows (that is unavoidable) and we
 * want to show that the two phases scale independently.
 *
 *   1C. A follow-up probe that samples k on both sides of the two points where the
 *       flat grammar's production line crosses a power-of-two character count,
 *       to explain the staircase seen in the 1A construction curve. See
 *       {@link #experiment1cBufferProbe}.
 *
 *   1D. An envelope sweep confirming that construction is nonetheless still
 *       Theta(k): the staircase is a bounded oscillation of the constant factor,
 *       not a change in growth rate. See {@link #experiment1dLinearityEnvelopes}.
 *
 * EXPERIMENT 2 -- increasing the number of phrases generated
 * ---------------------------------------------------------
 * A single MEDIUM-sized grammar is fixed (21 non-terminals, 6 production rules each,
 * 3 non-terminals per rule, 4 expansion levels -> 3^4 = 81 terminals per phrase), and
 * the number of phrases M is swept. Each phrase is generated independently from the
 * same immutable HashMap, so total time should be Theta(M) -- linear -- and time per
 * phrase should be flat.
 *
 * WHAT IS AND IS NOT TIMED
 * ------------------------
 * Only the algorithm is timed. Writing the phrases to System.out is deliberately
 * excluded: console/pipe throughput is a property of the terminal, not of the
 * generator, and it would swamp and add noise to every measurement here. Grammar
 * file I/O IS included in the construction measurement (the file is in the OS page
 * cache after the first read, so this measures parsing, not disk).
 *
 * CONTROLLING FOR NOISE (same methodology as the earlier assignments)
 * ------------------------------------------------------------------
 *   - JVM warm-up: WARMUP_TRIALS full passes are run and discarded before any
 *     timing is recorded, so HotSpot has JIT-compiled generatePhrase() to native
 *     code before measurement begins.
 *   - Each data point is measured TIMED_TRIALS times and the MINIMUM is kept. OS
 *     scheduling and GC pauses can only ADD time, so the minimum is the least
 *     contaminated estimate.
 *   - System.gc() is requested between trials to reduce the chance of a collection
 *     landing inside a timed region.
 *   - A running "sink" accumulates phrase lengths and is printed at the end, so the
 *     JIT cannot delete the generation loop as dead code.
 *   - All grammar files are generated from a fixed SEED, so the exact same grammars
 *     are used on every run and by anyone reproducing this.
 *
 * OUTPUT
 * ------
 * Eight tab-separated data files ("x <tab> y"), written to
 * CS2420Analysis/comprehensive:
 *     FlatGenerationData        k  <tab> nanoseconds per phrase   (Exp 1A)
 *     FlatConstructionData      k  <tab> microseconds per construction (Exp 1A)
 *     ConstructionBufferProbeData  k <tab> microseconds per construction (Exp 1C)
 *     EnvelopeLowData           k  <tab> microseconds per construction (Exp 1D)
 *     EnvelopeHighData          k  <tab> microseconds per construction (Exp 1D)
 *     LayeredGenerationData     k  <tab> nanoseconds per phrase   (Exp 1B)
 *     PhraseCountTotalData      M  <tab> milliseconds for all M phrases (Exp 2)
 *     PhraseCountPerPhraseData  M  <tab> nanoseconds per phrase   (Exp 2)
 *
 * HOW TO REPRODUCE
 * ----------------
 *   1. Compile the comprehensive package.
 *   2. Run this class's main method (no arguments). It generates its own grammar
 *      files into a temp directory, so nothing else needs to be set up. Takes a
 *      couple of minutes.
 *   3. Run CS2420Analysis/comprehensive/plots.py to regenerate the figures.
 *
 * @author Jonathan Moses
 * @version July 28, 2026
 */
public class RandomPhraseGeneratorTiming {

	// ---- Experiment 1A: flat grammar, one level of expansion ----

	/** Non-terminals per production rule, swept for the flat (depth-1) grammar. */
	private static final int[] FLAT_K = {
			250, 500, 750, 1000, 1250, 1500, 1750, 2000, 2250, 2500,
			2750, 3000, 3250, 3500, 3750, 4000, 4250, 4500, 4750, 5000
	};

	/** Phrases generated per timed trial in Experiment 1A. */
	private static final int FLAT_PHRASES = 5_000;

	/** Constructions timed per trial in Experiment 1A. */
	private static final int CONSTRUCTION_REPS = 200;

	/**
	 * Experiment 1C: k values straddling the two points where the production line
	 * (6 characters per "<word>") crosses a power of two -- 8192 characters at
	 * k = 1366 and 16384 characters at k = 2731. See {@link #experiment1cBufferProbe}.
	 */
	private static final int[] PROBE_K = {
			1340, 1355, 1360, 1365, 1366, 1370, 1385, 1400,
			2700, 2720, 2728, 2731, 2732, 2740, 2760, 2800
	};

	/**
	 * Experiment 1D: powers of two (as character counts) whose boundaries the
	 * envelope sweep straddles -- 8192 up to 2,097,152 characters per production
	 * line. See {@link #experiment1dLinearityEnvelopes}.
	 */
	private static final int[] ENVELOPE_POWERS = {13, 14, 15, 16, 17, 18, 19, 20, 21};

	// ---- Experiment 1B: layered grammar, five levels of expansion ----

	/** Non-terminals per production rule, swept for the layered (depth-5) grammar. */
	private static final int[] LAYERED_K = {1, 2, 3, 4, 5, 6, 7, 8};

	/** Expansion levels in the layered grammar; derivation tree size is k^LEVELS. */
	private static final int LAYERED_LEVELS = 5;

	/** Phrases generated per timed trial in Experiment 1B. */
	private static final int LAYERED_PHRASES = 1_000;

	// ---- Experiment 2: fixed medium grammar, sweep phrase count ----

	/** Phrase counts M swept against the fixed medium-sized grammar. */
	private static final int[] PHRASE_COUNTS = {
			50_000, 100_000, 150_000, 200_000, 250_000,
			300_000, 350_000, 400_000, 450_000, 500_000
	};

	/** Shape of the fixed medium grammar used in Experiment 2. */
	private static final int MEDIUM_LEVELS = 4;              // expansion levels
	private static final int MEDIUM_K = 3;                   // non-terminals per rule
	private static final int MEDIUM_RULES = 6;               // productions per non-terminal
	private static final int MEDIUM_PER_LEVEL = 5;           // distinct non-terminals per level

	// ---- Shared experiment controls ----

	/** Production rules per non-terminal in the Experiment 1 grammars. */
	private static final int RULES_PER_NONTERMINAL = 4;

	/** Full passes discarded before timing begins, to let the JIT compile. */
	private static final int WARMUP_TRIALS = 2;

	/** Timed trials per data point; the minimum is kept. */
	private static final int TIMED_TRIALS = 5;

	/** Fixed seed -> byte-identical grammar files on every run. */
	private static final long SEED = 42;

	/** Where the timing data files are written. */
	private static final String OUT_DIR =
			System.getProperty("user.home") + "/PycharmProjects/CS2420Analysis/comprehensive";

	/** Where the generated grammar files are written. */
	private static final String GRAMMAR_DIR =
			System.getProperty("java.io.tmpdir") + "/rpg-timing-grammars";

	/** Terminal words used as the leaves of every generated grammar. */
	private static final String[] WORDS = {
			"alpha ", "bravo ", "charlie ", "delta ", "echo ", "foxtrot ",
			"golf ", "hotel ", "india ", "juliett "
	};

	/** Accumulates phrase lengths so the JIT cannot elide the generation loops. */
	private static long sink = 0;

	public static void main(String[] args) throws IOException {
		new File(GRAMMAR_DIR).mkdirs();
		new File(OUT_DIR).mkdirs();

		warmUp();

		double[] flatGen = experiment1aGeneration();
		double[] flatCon = experiment1aConstruction();
		double[] probeCon = experiment1cBufferProbe();
		experiment1dLinearityEnvelopes();
		double[] layeredGen = experiment1bLayered();
		double[] totalMs = new double[PHRASE_COUNTS.length];
		double[] perPhraseNs = new double[PHRASE_COUNTS.length];
		experiment2(totalMs, perPhraseNs);

		writeData("FlatGenerationData", FLAT_K, flatGen);
		writeData("FlatConstructionData", FLAT_K, flatCon);
		writeData("ConstructionBufferProbeData", PROBE_K, probeCon);
		writeData("LayeredGenerationData", LAYERED_K, layeredGen);
		writeData("PhraseCountTotalData", PHRASE_COUNTS, totalMs);
		writeData("PhraseCountPerPhraseData", PHRASE_COUNTS, perPhraseNs);

		System.out.println("\nData files written to " + OUT_DIR);
		System.out.println("(sink = " + sink + ")");
	}

	/**
	 * Runs both grammar families at small sizes and throws the results away, so the
	 * HotSpot JIT has compiled the generator before any measurement is taken.
	 */
	private static void warmUp() throws IOException {
		System.out.println("Warming up the JVM (" + WARMUP_TRIALS + " passes)...");
		String flat = writeFlatGrammar(500);
		String layered = writeLayeredGrammar(3, LAYERED_LEVELS);
		for (int w = 0; w < WARMUP_TRIALS; w++) {
			timeGeneration(new RandomPhraseGenerator(flat), 2_000);
			timeGeneration(new RandomPhraseGenerator(layered), 2_000);
			timeConstruction(flat, 50);
		}
	}

	// ------------------------------------------------------------------
	// Experiment 1A -- flat grammar: generation should be Theta(k)
	// ------------------------------------------------------------------

	/** @return minimum observed nanoseconds per phrase, one entry per k in FLAT_K. */
	private static double[] experiment1aGeneration() throws IOException {
		System.out.println("\nExperiment 1A: flat grammar (1 expansion level), "
				+ FLAT_PHRASES + " phrases per trial");
		System.out.printf("%12s%22s%22s%n",
				"k", "ns per phrase", "ns per non-terminal");

		double[] results = new double[FLAT_K.length];
		for (int i = 0; i < FLAT_K.length; i++) {
			int k = FLAT_K[i];
			String grammarFile = writeFlatGrammar(k);

			double best = Double.MAX_VALUE;
			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				RandomPhraseGenerator generator = new RandomPhraseGenerator(grammarFile);
				System.gc();
				best = Math.min(best, timeGeneration(generator, FLAT_PHRASES));
			}

			results[i] = best;
			System.out.printf("%12d%22.2f%22.4f%n", k, best, best / k);
		}
		return results;
	}

	/** @return minimum observed microseconds per construction, one entry per k. */
	private static double[] experiment1aConstruction() throws IOException {
		System.out.println("\nExperiment 1A: grammar construction (parse) time, "
				+ CONSTRUCTION_REPS + " constructions per trial");
		System.out.printf("%12s%22s%n", "k", "microseconds");

		double[] results = new double[FLAT_K.length];
		for (int i = 0; i < FLAT_K.length; i++) {
			int k = FLAT_K[i];
			String grammarFile = writeFlatGrammar(k);

			double best = Double.MAX_VALUE;
			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				System.gc();
				best = Math.min(best, timeConstruction(grammarFile, CONSTRUCTION_REPS));
			}

			results[i] = best;
			System.out.printf("%12d%22.2f%n", k, best);
		}
		return results;
	}

	/**
	 * Explains the STAIRCASE visible in the Experiment 1A construction plot.
	 *
	 * The construction curve does not rise smoothly; it jumps sharply between
	 * k = 1250 and k = 1500, and again between k = 2500 and k = 2750. The flat
	 * grammar's single production line is exactly 6 characters per non-terminal
	 * ("<word>"), so those two windows are precisely where the line length crosses
	 * 8192 and 16384 characters.
	 *
	 * That points at java.util.Scanner. Its internal buffer starts at 1024 chars and
	 * DOUBLES whenever a token or line will not fit; each doubling re-runs the
	 * line-matching regex over everything read so far. So nextLine() on a very long
	 * production line costs a STEP FUNCTION of the line length -- constant across a
	 * whole range of k, then a jump at each power of two.
	 *
	 * This method tests that prediction directly by sampling k on both sides of the
	 * two predicted boundaries. If the hypothesis is right, the jump appears between
	 * two ADJACENT k values (a single extra non-terminal), not gradually.
	 *
	 * @return minimum observed microseconds per construction, one entry per PROBE_K
	 */
	private static double[] experiment1cBufferProbe() throws IOException {
		System.out.println("\nExperiment 1C: is the construction staircase caused by "
				+ "Scanner buffer doubling?");
		System.out.printf("%12s%14s%22s%n", "k", "line chars", "microseconds");

		double[] results = new double[PROBE_K.length];
		for (int i = 0; i < PROBE_K.length; i++) {
			int k = PROBE_K[i];
			String grammarFile = writeFlatGrammar(k);
			int lineChars = 6 * k; // "<word>" is 6 characters

			double best = Double.MAX_VALUE;
			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				System.gc();
				best = Math.min(best, timeConstruction(grammarFile, CONSTRUCTION_REPS));
			}

			results[i] = best;
			boolean justPastPowerOfTwo = lineChars == 8196 || lineChars == 16392;
			System.out.printf("%12d%14d%22.2f%s%n", k, lineChars, best,
					justPastPowerOfTwo ? "   <- first k past a power of two" : "");
		}
		return results;
	}

	/**
	 * Settles whether construction is still LINEAR in k despite the staircase.
	 *
	 * A staircase could in principle hide superlinear growth, and the endpoint fit in
	 * Experiment 1A only spanned a 20x range of k -- weak evidence either way. The
	 * decisive test is to sample the two EXTREMES of the oscillation separately and
	 * check each one's trend over many doublings:
	 *
	 *   "just below" a power of two -- the CHEAPEST phase. Scanner's buffer barely
	 *                                  fits the line, so nextPow2(L) ~ L.
	 *   "just past"  a power of two -- the COSTLIEST phase. The buffer had to double
	 *                                  one last time, so nextPow2(L) ~ 2L.
	 *
	 * Sampling geometrically (k doubles each step) holds the oscillation phase
	 * constant within each envelope, isolating the underlying trend. If construction
	 * is Theta(k), BOTH envelopes must have a flat time-per-non-terminal, and the gap
	 * between them must stay a bounded ratio rather than widening.
	 *
	 * Result: both envelopes are flat (~160 ns and ~260 ns per non-terminal) out to
	 * lines of two million characters, a constant ~1.6x apart. Construction is
	 * Theta(k); the staircase is a bounded oscillation of the constant factor.
	 *
	 * Writes one data file per envelope.
	 */
	private static void experiment1dLinearityEnvelopes() throws IOException {
		System.out.println("\nExperiment 1D: is construction still linear despite the "
				+ "staircase? (envelope sweep)");
		System.out.printf("%14s%10s%14s%14s%18s%n",
				"phase", "k", "line chars", "microseconds", "ns per non-term");

		for (int phase = 0; phase < 2; phase++) {
			String label = (phase == 0) ? "just below" : "just past";
			int[] ks = new int[ENVELOPE_POWERS.length];
			double[] times = new double[ENVELOPE_POWERS.length];
			int slot = 0;

			for (int power : ENVELOPE_POWERS) {
				// The production line is 6 characters per non-terminal ("<word>"),
				// so 6k crosses 2^power at k = 2^power / 6.
				int boundary = (1 << power) / 6;
				int k = (phase == 0) ? boundary : boundary + 1;

				String grammarFile = writeFlatGrammar(k);
				// Keep total timed work roughly constant as k grows.
				int reps = Math.max(20, 2_000_000 / k);

				double best = Double.MAX_VALUE;
				for (int trial = 0; trial < TIMED_TRIALS; trial++) {
					System.gc();
					best = Math.min(best, timeConstruction(grammarFile, reps));
				}

				ks[slot] = k;
				times[slot] = best;
				slot++;
				System.out.printf("%14s%10d%14d%14.1f%18.1f%n",
						label, k, 6 * k, best, best * 1_000 / k);
			}

			writeData(phase == 0 ? "EnvelopeLowData" : "EnvelopeHighData", ks, times);
			System.out.println();
		}
	}

	// ------------------------------------------------------------------
	// Experiment 1B -- layered grammar: generation should be Theta(k^LEVELS)
	// ------------------------------------------------------------------

	/** @return minimum observed nanoseconds per phrase, one entry per k in LAYERED_K. */
	private static double[] experiment1bLayered() throws IOException {
		System.out.println("\nExperiment 1B: layered grammar (" + LAYERED_LEVELS
				+ " expansion levels), " + LAYERED_PHRASES + " phrases per trial");
		System.out.printf("%12s%16s%22s%22s%n",
				"k", "k^" + LAYERED_LEVELS, "ns per phrase", "ns per terminal");

		double[] results = new double[LAYERED_K.length];
		for (int i = 0; i < LAYERED_K.length; i++) {
			int k = LAYERED_K[i];
			String grammarFile = writeLayeredGrammar(k, LAYERED_LEVELS);
			long leaves = (long) Math.pow(k, LAYERED_LEVELS);

			double best = Double.MAX_VALUE;
			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				RandomPhraseGenerator generator = new RandomPhraseGenerator(grammarFile);
				System.gc();
				best = Math.min(best, timeGeneration(generator, LAYERED_PHRASES));
			}

			results[i] = best;
			System.out.printf("%12d%16d%22.2f%22.4f%n", k, leaves, best, best / leaves);
		}
		return results;
	}

	// ------------------------------------------------------------------
	// Experiment 2 -- fixed medium grammar, sweep the number of phrases
	// ------------------------------------------------------------------

	/**
	 * Times generating M phrases from one fixed medium-sized grammar, for each M in
	 * PHRASE_COUNTS.
	 *
	 * @param totalMs      filled with total milliseconds for all M phrases
	 * @param perPhraseNs  filled with nanoseconds per phrase
	 */
	private static void experiment2(double[] totalMs, double[] perPhraseNs) throws IOException {
		String grammarFile = writeMediumGrammar();
		long grammarBytes = new File(grammarFile).length();

		System.out.println("\nExperiment 2: fixed medium grammar (" + grammarBytes
				+ " bytes, " + (MEDIUM_LEVELS * MEDIUM_PER_LEVEL + 1) + " non-terminals, "
				+ MEDIUM_K + " non-terminals per rule, " + MEDIUM_RULES + " rules each)");
		// One-time construction cost, for comparison against the per-phrase cost:
		// it is amortized over all M phrases, so it should be negligible.
		double constructionUs = Double.MAX_VALUE;
		for (int trial = 0; trial < TIMED_TRIALS; trial++) {
			System.gc();
			constructionUs = Math.min(constructionUs,
					timeConstruction(grammarFile, CONSTRUCTION_REPS));
		}
		System.out.printf("one-time construction of this grammar: %.2f us%n", constructionUs);

		System.out.printf("%14s%18s%22s%22s%n",
				"phrases (M)", "total (ms)", "ns per phrase", "construction share");

		for (int i = 0; i < PHRASE_COUNTS.length; i++) {
			int phrases = PHRASE_COUNTS[i];

			double bestNsPerPhrase = Double.MAX_VALUE;
			for (int trial = 0; trial < TIMED_TRIALS; trial++) {
				RandomPhraseGenerator generator = new RandomPhraseGenerator(grammarFile);
				System.gc();
				bestNsPerPhrase = Math.min(bestNsPerPhrase, timeGeneration(generator, phrases));
			}

			perPhraseNs[i] = bestNsPerPhrase;
			totalMs[i] = bestNsPerPhrase * phrases / 1_000_000.0;
			double constructionShare = (constructionUs / 1_000.0) / totalMs[i] * 100.0;
			System.out.printf("%14d%18.3f%22.2f%21.4f%%%n",
					phrases, totalMs[i], bestNsPerPhrase, constructionShare);
		}
	}

	// ------------------------------------------------------------------
	// Timing primitives
	// ------------------------------------------------------------------

	/**
	 * Times {@code phrases} calls to generatePhrase() on an already-constructed
	 * generator. Grammar construction is NOT inside the timed region.
	 *
	 * @return average nanoseconds per phrase
	 */
	private static double timeGeneration(RandomPhraseGenerator generator, int phrases) {
		long local = 0;
		long start = System.nanoTime();
		for (int i = 0; i < phrases; i++) {
			local += generator.generatePhrase().length();
		}
		long elapsed = System.nanoTime() - start;
		sink += local;
		return (double) elapsed / phrases;
	}

	/**
	 * Times {@code reps} constructions of a generator from the given grammar file.
	 * The file is read from the OS page cache after the first repetition, so this
	 * measures parsing rather than disk latency.
	 *
	 * @return average microseconds per construction
	 */
	private static double timeConstruction(String grammarFile, int reps) {
		long local = 0;
		long start = System.nanoTime();
		for (int i = 0; i < reps; i++) {
			local += new RandomPhraseGenerator(grammarFile).hashCode();
		}
		long elapsed = System.nanoTime() - start;
		sink += local;
		return (double) elapsed / reps / 1_000.0;
	}

	// ------------------------------------------------------------------
	// Grammar file generators
	// ------------------------------------------------------------------

	/**
	 * Writes the FLAT grammar for Experiment 1A:
	 *
	 * <pre>
	 * {
	 * &lt;start&gt;
	 * &lt;word&gt;&lt;word&gt;...&lt;word&gt;    (k occurrences, one production rule)
	 * }
	 * {
	 * &lt;word&gt;
	 * alpha                        (RULES_PER_NONTERMINAL terminal rules)
	 * ...
	 * }
	 * </pre>
	 *
	 * Exactly two non-terminals exist regardless of k, so the HashMap size is held
	 * constant and k is the only variable.
	 *
	 * @param k non-terminals per production rule
	 * @return path to the grammar file
	 */
	private static String writeFlatGrammar(int k) throws IOException {
		String path = GRAMMAR_DIR + "/flat_" + k + ".g";
		StringBuilder out = new StringBuilder();

		out.append("Flat grammar for Experiment 1A: ").append(k)
		   .append(" non-terminals per production rule, 1 expansion level.\n\n");

		out.append("{\n<start>\n");
		out.append("<word>".repeat(k)).append("\n}\n\n");

		out.append("{\n<word>\n");
		for (int rule = 0; rule < RULES_PER_NONTERMINAL; rule++) {
			out.append(WORDS[rule % WORDS.length]).append("\n");
		}
		out.append("}\n");

		writeFile(path, out.toString());
		return path;
	}

	/**
	 * Writes the LAYERED grammar for Experiment 1B: every non-terminal at level i
	 * expands into k copies of the level-(i+1) non-terminal, and the deepest level
	 * expands into a single terminal word. The derivation tree is therefore a
	 * complete k-ary tree of depth {@code levels}, holding k^levels terminals.
	 *
	 * @param k      non-terminals per production rule
	 * @param levels number of expansion levels below &lt;start&gt;
	 * @return path to the grammar file
	 */
	private static String writeLayeredGrammar(int k, int levels) throws IOException {
		String path = GRAMMAR_DIR + "/layered_k" + k + "_L" + levels + ".g";
		StringBuilder out = new StringBuilder();

		out.append("Layered grammar for Experiment 1B: ").append(k)
		   .append(" non-terminals per production rule, ").append(levels)
		   .append(" expansion levels, ").append((long) Math.pow(k, levels))
		   .append(" terminals per phrase.\n\n");

		// <start> -> k copies of <lvl1>
		out.append("{\n<start>\n");
		for (int rule = 0; rule < RULES_PER_NONTERMINAL; rule++) {
			out.append("<lvl1>".repeat(k)).append("\n");
		}
		out.append("}\n\n");

		// <lvl_i> -> k copies of <lvl_(i+1)>, for the interior levels
		for (int level = 1; level < levels; level++) {
			out.append("{\n<lvl").append(level).append(">\n");
			for (int rule = 0; rule < RULES_PER_NONTERMINAL; rule++) {
				out.append(("<lvl" + (level + 1) + ">").repeat(k)).append("\n");
			}
			out.append("}\n\n");
		}

		// deepest level -> a terminal word
		out.append("{\n<lvl").append(levels).append(">\n");
		for (int rule = 0; rule < RULES_PER_NONTERMINAL; rule++) {
			out.append(WORDS[rule % WORDS.length]).append("\n");
		}
		out.append("}\n");

		writeFile(path, out.toString());
		return path;
	}

	/**
	 * Writes the fixed MEDIUM grammar for Experiment 2: MEDIUM_LEVELS layers of
	 * MEDIUM_PER_LEVEL distinct non-terminals each (plus &lt;start&gt;), every
	 * non-terminal having MEDIUM_RULES production rules, every rule naming MEDIUM_K
	 * randomly chosen non-terminals from the next layer down.
	 *
	 * Because every rule holds the same NUMBER of non-terminals, each phrase expands
	 * into exactly MEDIUM_K^MEDIUM_LEVELS terminals no matter which rules the random
	 * draws select. Phrase cost is therefore constant, and Experiment 2 measures the
	 * effect of the phrase COUNT alone with no phrase-length noise mixed in.
	 *
	 * @return path to the grammar file
	 */
	private static String writeMediumGrammar() throws IOException {
		String path = GRAMMAR_DIR + "/medium.g";
		Random rng = new Random(SEED);
		StringBuilder out = new StringBuilder();

		out.append("Fixed medium grammar for Experiment 2: ")
		   .append(MEDIUM_LEVELS * MEDIUM_PER_LEVEL + 1).append(" non-terminals, ")
		   .append(MEDIUM_RULES).append(" production rules each, ")
		   .append(MEDIUM_K).append(" non-terminals per rule, ")
		   .append(MEDIUM_LEVELS).append(" expansion levels, ")
		   .append((long) Math.pow(MEDIUM_K, MEDIUM_LEVELS))
		   .append(" terminals per phrase.\n\n");

		// <start> -> MEDIUM_K non-terminals drawn from level 1
		out.append("{\n<start>\n");
		for (int rule = 0; rule < MEDIUM_RULES; rule++) {
			for (int slot = 0; slot < MEDIUM_K; slot++) {
				out.append("<n1_").append(rng.nextInt(MEDIUM_PER_LEVEL)).append(">");
			}
			out.append("\n");
		}
		out.append("}\n\n");

		// interior levels -> MEDIUM_K non-terminals drawn from the next level down
		for (int level = 1; level < MEDIUM_LEVELS; level++) {
			for (int index = 0; index < MEDIUM_PER_LEVEL; index++) {
				out.append("{\n<n").append(level).append("_").append(index).append(">\n");
				for (int rule = 0; rule < MEDIUM_RULES; rule++) {
					for (int slot = 0; slot < MEDIUM_K; slot++) {
						out.append("<n").append(level + 1).append("_")
						   .append(rng.nextInt(MEDIUM_PER_LEVEL)).append(">");
					}
					out.append("\n");
				}
				out.append("}\n\n");
			}
		}

		// deepest level -> terminal words
		for (int index = 0; index < MEDIUM_PER_LEVEL; index++) {
			out.append("{\n<n").append(MEDIUM_LEVELS).append("_").append(index).append(">\n");
			for (int rule = 0; rule < MEDIUM_RULES; rule++) {
				out.append(WORDS[rng.nextInt(WORDS.length)]).append("\n");
			}
			out.append("}\n\n");
		}

		writeFile(path, out.toString());
		return path;
	}

	// ------------------------------------------------------------------
	// File helpers
	// ------------------------------------------------------------------

	/** Writes {@code contents} to {@code path}, overwriting any existing file. */
	private static void writeFile(String path, String contents) throws IOException {
		try (PrintWriter out = new PrintWriter(new FileWriter(path))) {
			out.print(contents);
		}
	}

	/** Writes "x <tab> y" rows, one per data point, into the analysis directory. */
	private static void writeData(String filename, int[] xValues, double[] yValues)
			throws IOException {
		try (PrintWriter out = new PrintWriter(new FileWriter(OUT_DIR + "/" + filename))) {
			for (int i = 0; i < xValues.length; i++) {
				out.printf("%d\t%.6f%n", xValues[i], yValues[i]);
			}
		}
	}
}
