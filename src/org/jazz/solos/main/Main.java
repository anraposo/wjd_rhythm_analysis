package org.jazz.solos.main;

import java.util.List;

import org.jazz.rhythm.generator.Dataset;
import org.jazz.rhythm.generator.EvaluationDataset;
import org.jazz.rhythm.generator.Generator;
import org.jazz.rhythm.generator.Phrase;

public class Main {

	public static void main(String[] args) {
		
		//Generator generator = new Generator();
		
		// generate evaluation dataset
		
		Generator generator = new Generator();
		int count = 6559; // count of lick and line in the original dataset
		
		System.out.print("Generating " + count + " phrases... ");
		long time = System.currentTimeMillis();
		List<Phrase> phrases = generator.generatePhrases(count);
		System.out.println( (System.currentTimeMillis() - time) + " ms" );
		
		System.out.print("Exporting generated phrases... ");
		time = System.currentTimeMillis();
		generator.exportPhrasesToCsv(phrases, "generated_phrases.csv");
		System.out.println( (System.currentTimeMillis() - time) + " ms" );

		Dataset evaluationDataset = new EvaluationDataset();
		
		
		
		// generate samples for manuscript
		/*Generator generator = new Generator();
		
		System.out.println( "John Coltrane line UP " + 
				generator.generatePhrase(0, "John Coltrane", "line", "UP").getSubrhythm() );
		System.out.println( "John Coltrane line MEDIUM UP " + 
				generator.generatePhrase(0, "John Coltrane", "line", "MEDIUM UP").getSubrhythm() );
		System.out.println( "John Coltrane line MEDIUM " + 
				generator.generatePhrase(0, "John Coltrane", "line", "MEDIUM").getSubrhythm() );
		System.out.println( "John Coltrane line MEDIUM SLOW " + 
				generator.generatePhrase(0, "John Coltrane", "line", "MEDIUM SLOW").getSubrhythm() );
		System.out.println( "John Coltrane lick UP " + 
				generator.generatePhrase(0, "John Coltrane", "lick", "UP").getSubrhythm() );
		System.out.println( "John Coltrane lick MEDIUM UP " + 
				generator.generatePhrase(0, "John Coltrane", "lick", "MEDIUM UP").getSubrhythm() );
		System.out.println( "John Coltrane lick MEDIUM " + 
				generator.generatePhrase(0, "John Coltrane", "lick", "MEDIUM").getSubrhythm() );
		System.out.println( "John Coltrane lick MEDIUM SLOW " + 
				generator.generatePhrase(0, "John Coltrane", "lick", "MEDIUM SLOW").getSubrhythm() );*/
		
		
		System.out.println("Done!");
	}

}
