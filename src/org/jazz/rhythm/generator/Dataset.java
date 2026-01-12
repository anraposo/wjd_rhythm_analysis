package org.jazz.rhythm.generator;

import java.util.List;

public interface Dataset {

	/**
	 * 
	 */
	int getPhrasesCount();

	/**
	 * 
	 */
	List<Phrase> getPhrases();

	/**
	 * 
	 * @return
	 */
	List<Entry> getEntries();

	/**
	 * 
	 * @return
	 */
	List<String> getExistingPerformers();

	/**
	 * 
	 * @return
	 */
	List<String> getExistingMlus();

	/**
	 * 
	 * @return
	 */
	List<String> getExistingStyles();

	/**
	 * 
	 * @return
	 */
	List<String> getExistingTempos();

	/**
	 * 
	 * @return
	 */
	List<String> getExistingPatterns();

	/**
	 * 
	 */
	void loadPhrases();

	/**
	 * 
	 */
	void loadEntries();

}