package org.jazz.rhythm.generator;

import java.io.File;

public class EvaluationDataset extends DatasetDefault implements Dataset {

	private static final String FILE_PHRASES = "generated_phrases.csv";
	private static final String FILE_ENTRIES = "generated_entries.csv";
	
	/**
	 * 
	 */
	public EvaluationDataset() {
		
		super(FILE_PHRASES, FILE_ENTRIES);

		long time;
		
		// PHRASES
		File filePhrases = new File(filenamePhrases);
		if ( !filePhrases.exists() ) {
					
			System.out.println("Generated phrases file not found!");
						
		} else {
						
			time = System.currentTimeMillis();
			System.out.print("Loading generated phrases from file... ");
			loadPhrases();
			System.out.println((System.currentTimeMillis() - time) + " ms");
		}
		
		// BIGRAMS
		File fileBigrams = new File(filenameEntries);
		if ( !fileBigrams.exists() ) {
		
			time = System.currentTimeMillis();
			System.out.print("Building entries from generated phrases... ");
			buildBigrams();
			//bigramsFrequencies();
			exportEntriesToCsv();
			System.out.println((System.currentTimeMillis() - time) + " ms");
			
		} else {
			
			time = System.currentTimeMillis();
			System.out.print("Loading entries from file... ");
			loadEntries();
			System.out.println((System.currentTimeMillis() - time) + " ms");
		}

		System.out.println("Evaluation dataset built with success!");
	}
}
