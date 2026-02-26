package test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import main.SpellChecker;

class SpellCheckerTest {
	@Test
	void testEmptySpellCheckerWordCount() {
		SpellChecker checker = new SpellChecker();
		int answer = checker.getNumberOfWords();
		assertEquals(0, answer);
	}

	@Test
	void testSpellCheckerWordCount() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		int answer = checker.getNumberOfWords();
		assertEquals(1, answer);
	}

	@Test
	void testRepeatedWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("hello");
		int answer = checker.getNumberOfWords();
		assertEquals(1, answer);
	}

	@Test
	void testProperlySpelledWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		String answer = checker.isSpelledCorrectly("hello");
		assertEquals("hello", answer);
	}

	@Test
	void testNotProperlySpelledWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		Boolean answer = checker.isSpelledCorrectly("helllo");
		assertFalse(answer);
	}

	@Test
	void testProperlySpelledWordIgnoreCase() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		Boolean answer = checker.isSpelledCorrectlyIgnoreCase("HeLlO");
		assertTrue(answer);
	}

	@Test
	void testReturnPoperlySpelledIncorrectWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		assertEquals("hello", checker.returnProperlySpelledWord("hallo"));
	}

	@Test
	void testReturnPoperlySpelledCorrectWorld() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		assertEquals("hello", checker.returnProperlySpelledWord("hallo"));
	}


	@Test
	void testReturnPoperlySpelledSentences() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("world");
		checker.addWord("this");
		checker.addWord("is");
		checker.addWord("a");
		checker.addWord("test");
		String sentence = "hallo warld th1s is a test";
		String expected = "hello world this is a test";
		String answer = checker.returnProperlySpelledSentence(sentence);
		assertEquals(expected, answer);
	}

	@Test
	void testReturnPoperlySpelledSentencesWithPunctuation() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("world");
		checker.addWord("this");
		checker.addWord("is");
		checker.addWord("a");
		checker.addWord("test");
		String sentence = "hallo, warld! this is a tast.";
		String expected = "hello, world! this is a test.";
		String answer = checker.returnProperlySpelledSentence(sentence);
		assertEquals(expected, answer);
	}





}
