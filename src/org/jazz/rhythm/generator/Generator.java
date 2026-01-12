package org.jazz.rhythm.generator;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Generator {
	
	private Dataset trainingDataset = new TrainingDataset();
	
	// initial parameters probabilities
	private Map<String, Double> performerProbabilities = new HashMap<>();
    private Map<String, Map<String, Double>> tempoProbabilities = new HashMap<String,Map<String,Double>>();
    private Map<String,Map<String, Map<String, Double>>> mluProbabilities = new HashMap<String,Map<String,Map<String,Double>>>();
	
    // phrase length probabilities
    private Map<String,Map<String, Map<String, Map<Integer,Double>>>> lengthProbabilities = 
    		new HashMap<String,Map<String,Map<String,Map<Integer,Double>>>>();
	
	//private HashMap<Entry,Double> frequencies = new HashMap<Entry,Double>();

	/**
	 * 
	 */
	public Generator() {

		//System.out.println(dataset.getExistingPerformers());
		//System.out.println(dataset.getExistingMlus());
		//System.out.println(dataset.getExistingStyles());
		//System.out.println(dataset.getExistingTempos());
		//System.out.println(dataset.getExistingPatterns());		
		
		//updateFrequencies("1",null,"lick",null,"UP");
		//updateFrequencies("1",null,"lick",null,"MEDIUM UP");
		//updateFrequencies("1",null,"lick",null,"MEDIUM");
		//updateFrequencies("1",null,"lick",null,"MEDIUM SLOW");
		
		/*List<List<String>> rhythms;
		
		System.out.println("Charlie Parker,lick,UP");
		rhythms = generateSequenceOfRhythms(1,"Charlie Parker","lick",null,"UP");
		System.out.println(rhythms);
		System.out.println("---");

		System.out.println("John Coltrane,lick,UP");
		rhythms = generateSequenceOfRhythms(1,"John Coltrane","lick",null,"UP");
		System.out.println(rhythms);
		System.out.println("---");

		System.out.println("Miles Davis,lick,UP");
		rhythms = generateSequenceOfRhythms(1,"Miles Davis","lick",null,"UP");
		System.out.println(rhythms);
		System.out.println("---");*/
		
		calculatePerformerProbabilities();
		calculateTempoProbabilities();
		calculateMluProbabilities();
		calculateLengthProbabilities();
	}
	
	/**
	 * 
	 */
	private void calculateLengthProbabilities() {
        
        // Group phrases by performer, tempo, and mlu
        Map<String, Map<String, Map<String, List<Phrase>>>> groupedPhrases = trainingDataset.getPhrases().stream()
                .collect(Collectors.groupingBy(
                        Phrase::getPerformer,  // First level: group by performer
                        Collectors.groupingBy(
                                Phrase::getTempo,  // Second level: group by tempo
                                Collectors.groupingBy(
                                        Phrase::getMlu  // Third level: group by MLU
                                )
                        )
                ));

        // Iterate over each performer
        for (String performer : groupedPhrases.keySet()) {
            Map<String, Map<String, Map<Integer, Double>>> performerMap = new HashMap<>();

            // Iterate over each tempo for the current performer
            for (String tempo : groupedPhrases.get(performer).keySet()) {
                Map<String, Map<Integer, Double>> tempoMap = new HashMap<>();

                // Iterate over each MLU for the current tempo and performer
                for (String mlu : groupedPhrases.get(performer).get(tempo).keySet()) {
                    List<Phrase> phrases = groupedPhrases.get(performer).get(tempo).get(mlu);

                    // Count occurrences of each phrase length
                    Map<Integer, Long> lengthCounts = phrases.stream()
                            .collect(Collectors.groupingBy(
                                    Phrase::getBeatsAsInt,  // Group by phrase length in beats
                                    Collectors.counting()  // Count occurrences of each length
                            ));

                    // Calculate total phrases for this combination of performer/tempo/mlu
                    long totalPhrases = phrases.size();

                    // Calculate probabilities for each phrase length
                    Map<Integer, Double> lengthProbabilitiesMap = new HashMap<>();
                    for (Map.Entry<Integer, Long> entry : lengthCounts.entrySet()) {
                        int length = entry.getKey();
                        long count = entry.getValue();
                        double probability = (double) count / totalPhrases;
                        lengthProbabilitiesMap.put(length, probability);
                    }

                    // Store the probabilities for this mlu
                    tempoMap.put(mlu, lengthProbabilitiesMap);
                }

                // Store the probabilities for this tempo
                performerMap.put(tempo, tempoMap);
            }

            // Store the probabilities for this performer
            lengthProbabilities.put(performer, performerMap);
        }

        // For debugging: Print the resulting structure
        //System.out.println(lengthProbabilities);
    }
	
	/**
	 * 
	 */
	public List<Phrase> generatePhrases(int count) {
		
		List<Phrase> phrases = new ArrayList<Phrase>();
		
		for(int id=1; id<=count; id++) {
			
			String performer = this.getRandomPerformer();
			String tempo = this.getRandomTempo(performer);
			String mlu = this.getRandomMlu(performer,tempo);
						
			phrases.add( generatePhrase(id, performer, mlu, tempo));
		}
		
		return phrases;
	}
	
	/**
	 * 
	 */
	public Phrase generatePhrase(int id, String performer, String mlu, String tempo) {
		
		
		Integer length = this.getRandomLength(performer, tempo, mlu);
		
		String[] divisionAndPattern = generateDivisionAndPattern(performer, mlu, null, tempo, length).split(";");
		
		String division = divisionAndPattern[0];
		String pattern = divisionAndPattern[1];
		long notes = pattern.chars().filter(ch -> ch == '1').count();
		
		Phrase p = new Phrase(String.valueOf(id), mlu ,"-", tempo, performer, "-",  "-", "-", "-", "-", "-",
				String.valueOf(notes), String.valueOf(length), division, pattern);

		return p;
	}
	
	/**
	 * 
	 */
	public String getRandomPerformer() {
		
		return stochasticChooseString( performerProbabilities );
	}
	
	/**
	 * 
	 */
	public String getRandomTempo(String performer) {
		
		return stochasticChooseString( tempoProbabilities.get(performer) );
	}
	
	/**
	 * 
	 */
	public String getRandomMlu(String performer, String tempo) {
		
		return stochasticChooseString( mluProbabilities.get(performer).get(tempo) );
	}
	
	/**
	 * 
	 */
	public Integer getRandomLength(String performer, String tempo, String mlu) {
		
		return stochasticChooseInteger( lengthProbabilities.get(performer).get(tempo).get(mlu) );
	}
	
	/**
	 * 
	 */
	private void calculatePerformerProbabilities() {
		
        // Count total phrases
        long totalPhrases = trainingDataset.getPhrasesCount();

        // Count phrases by each performer and calculate probabilities
        Map<String, Long> performerCounts = trainingDataset.getPhrases().stream()
                .collect(Collectors.groupingBy(Phrase::getPerformer, Collectors.counting()));

        // Calculate probabilities
        for (Map.Entry<String, Long> entry : performerCounts.entrySet()) {
            double probability = (double) entry.getValue() / totalPhrases; // Probability calculation
            performerProbabilities.put(entry.getKey(), probability);
        }
    }
	
	/**
	 * 
	 */
	private void calculateTempoProbabilities() {
		
		for(String performer : performerProbabilities.keySet()) {
		
		    // Define the tempo values to include
		    List<String> targetTempos = List.of("MEDIUM SLOW", "MEDIUM", "MEDIUM UP", "UP");
	
		    // Filter phrases to include only those by the specified performer and matching target tempos
		    List<Phrase> filteredPhrases = trainingDataset.getPhrases().stream()
		            .filter(phrase -> phrase.getPerformer().equals(performer) && targetTempos.contains(phrase.getTempo()))
		            .collect(Collectors.toList());
	
		    // Count occurrences of each tempo for the performer
		    Map<String, Long> tempoCounts = filteredPhrases.stream()
		            .collect(Collectors.groupingBy(Phrase::getTempo, Collectors.counting()));
	
		    // Calculate total occurrences of matching tempos for the performer
		    long totalMatchingPhrases = filteredPhrases.size();
	
		    // Create a new map for storing probabilities for the specified performer
		    Map<String, Double> probabilities = new HashMap<>();
	
		    // Calculate probabilities for each tempo and populate the inner map
		    for (String tempo : targetTempos) {
		        double probability = totalMatchingPhrases > 0 ? (double) tempoCounts.getOrDefault(tempo, 0L) / totalMatchingPhrases : 0.0;
		        probabilities.put(tempo, probability);
		    }
	
		    // Store the probabilities in the outer map with the performer as the key
		    tempoProbabilities.put(performer, probabilities);
		}
	}

	/**
	 * 
	 */
	private void calculateMluProbabilities() {
		
	    for (String performer : performerProbabilities.keySet()) {

	        // Initialize a map to store tempo-based MLU probabilities for the current performer
	        Map<String, Map<String, Double>> probabilitiesTempo = new HashMap<>();

	        // Iterate over the tempos for each performer
	        for (String tempo : tempoProbabilities.get(performer).keySet()) {

	            // Define the MLU values to include
	            List<String> targetMlu = List.of("lick", "line");

	            // Filter phrases by performer, tempo, and matching MLU
	            List<Phrase> filteredPhrases = trainingDataset.getPhrases().stream()
	                    .filter(phrase -> phrase.getPerformer().equals(performer)
	                            && phrase.getTempo().equals(tempo)
	                            && targetMlu.contains(phrase.getMlu())) // Corrected check for MLU, not tempo
	                    .collect(Collectors.toList());

	            // Count occurrences of each MLU for the performer and tempo
	            Map<String, Long> mluCounts = filteredPhrases.stream()
	                    .collect(Collectors.groupingBy(Phrase::getMlu, Collectors.counting()));

	            // Calculate total occurrences of matching MLUs for the performer and tempo
	            long totalMatchingPhrases = filteredPhrases.size();

	            // Initialize a map to store probabilities for each MLU
	            Map<String, Double> probabilitiesMlu = new HashMap<>();

	            // Calculate probabilities for each MLU and populate the inner map
	            for (String mlu : targetMlu) {
	                double probability = totalMatchingPhrases > 0
	                        ? (double) mluCounts.getOrDefault(mlu, 0L) / totalMatchingPhrases
	                        : 0.0;
	                probabilitiesMlu.put(mlu, probability);
	            }

	            // Store the MLU probabilities for the current tempo
	            probabilitiesTempo.put(tempo, probabilitiesMlu);
	        }
		    
	        // Store the tempo-based MLU probabilities for the current performer
	        mluProbabilities.put(performer, probabilitiesTempo);
	    }

	    // Output the result for debugging
	    //System.out.println(mluProbabilities);
	}

	
	/**
	 * 
	 * @param count number of rhythms to be generated
	 */
	private List<List<String>> generateSequenceOfRhythms(int count, String performer, String mlu, String style, String tempo) {
		
		List<List<String>> rhythms = new ArrayList<List<String>>();
		
		for (int i=0; i<count; i++) {
			rhythms.add( generatePatternSequence(performer, mlu, style, tempo, 16) ); // TODO change 16 as length in beats
		}
		
		return rhythms;
	}
	
	/**
	 * 
	 */
	public String generateDivisionAndPattern(String performer, String mlu, String style, String tempo, int lenghtInBeats) {
		
		long time = System.currentTimeMillis();
		
		List<String> rhythm = new ArrayList<String>();
		
		List<Entry> filteredDataset = getFilteredDataset(performer, mlu, style, tempo);
		
		// generate the sequence of divisions
		List<String> divisionSequence = generateDivisionSequence(filteredDataset, lenghtInBeats);
		//System.out.println("Sequence of divisions: " + divisionSequence);
		
		// build matrix probabilities
		Map<String, Map<String,Double>> matrixProbabilities = buildProbabilitiesMatrix(filteredDataset, divisionSequence);
		
		// generate the sequence of patterns
		for (String division : divisionSequence) {
			rhythm.add( generatePattern(matrixProbabilities, division) );
		}
        //System.out.println("Pattern sequence generated in " + (System.currentTimeMillis() - time) + " ms");
		
		return (divisionSequence.toString() + ";" + rhythm.toString()).replace(" ", "").replace("[", "").replace("]", "");
	}
	
	/**
	 * 
	 */
	public List<String> generatePatternSequence(String performer, String mlu, String style, String tempo, int lenghtInBeats) {
		
		long time = System.currentTimeMillis();
		
		List<String> rhythm = new ArrayList<String>();
		
		List<Entry> filteredDataset = getFilteredDataset(performer, mlu, style, tempo);
		
		// generate the sequence of divisions
		List<String> divisionSequence = generateDivisionSequence(filteredDataset, lenghtInBeats);
		//System.out.println("Sequence of divisions: " + divisionSequence);
		
		// build matrix probabilities
		Map<String, Map<String,Double>> matrixProbabilities = buildProbabilitiesMatrix(filteredDataset, divisionSequence);
		
		// generate the sequence of patterns
		for (String division : divisionSequence) {
			rhythm.add( generatePattern(matrixProbabilities, division) );
		}
        //System.out.println("Pattern sequence generated in " + (System.currentTimeMillis() - time) + " ms");
		
		return rhythm;
	}
	
	/**
	 * 
	 */
	private List<Entry> getFilteredDataset(String performer, String mlu, String style, String tempo) {
		
		return trainingDataset.getEntries().stream()
                .filter(entry -> performer == null || performer.isEmpty() || entry.getPerformer().equals(performer))
                .filter(entry -> style == null || style.isEmpty() || entry.getStyle().equals(style))
                .filter(entry -> mlu == null || mlu.isEmpty() || entry.getMlu().equals(mlu))
                .filter(entry -> tempo == null || tempo.isEmpty() || entry.getTempo().equals(tempo))
                .collect(Collectors.toList());
	}
	
	/**
	 * 
	 */
	private List<String> generateDivisionSequence(List<Entry> filteredDataset, int lenghtInBeats) {
		
		List<String> divisionSequence = new ArrayList<String>();
		
		// Seed division
		String division = generateSeedDivision(filteredDataset);
		divisionSequence.add(division);

		// Markov Matrix
		Map<String, Map<String,Double>> markovMatrix = buildMarkovMatrix(filteredDataset);
		
		// generate sequence of divisions
		for(int i = 1; i < lenghtInBeats; i++) {
			
			division = generateFollowerDivision(markovMatrix, division);
			
			// if the division does note have follower in the Markov matrix it ends the sequence
			/*if ( division.equals("0"))
				break;
			*/
		
			divisionSequence.add(division);
			
			// generates a new seed if the division is 0
			if ( division.equals("0") ) {
				divisionSequence.add( generateSeedDivision(filteredDataset) );
				i++;
			}
		}
		
		return divisionSequence;
	}
	
	/**
	 * 
	 */
	private Map<String, Map<String,Double>> buildMarkovMatrix(List<Entry> filteredDataset) {
		
		//System.out.println("Building Markov matrix... ");
		
		long time = System.currentTimeMillis();
		
		// Step 1: Filter out any entries where division or divisionFollower is "0"
        List<Entry> validDataset = filteredDataset.stream()
                .filter(entry -> !entry.getDivision().equals("0") && !entry.getDivision_follower().equals("0"))
                .collect(Collectors.toList());

        // Step 2: Count transitions from each division to its follower
        Map<String, Map<String, Long>> transitionCounts = validDataset.stream()
                .collect(Collectors.groupingBy(
                        Entry::getDivision,  // Group by the initial 'division'
                        Collectors.groupingBy(
                                Entry::getDivision_follower, // Group by 'division_follower'
                                Collectors.counting()       // Count the transitions
                        )
                ));

        // Step 3: Normalize the counts to probabilities (Markov matrix)
        Map<String, Map<String, Double>> markovMatrix = transitionCounts.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,  // Keep the 'division' as the key
                        entry -> {
                            long total = entry.getValue().values().stream().mapToLong(Long::longValue).sum();  // Total transitions for this division
                            return entry.getValue().entrySet().stream()
                                    .collect(Collectors.toMap(
                                            Map.Entry::getKey,  // Keep the 'divisionFollower' as the key
                                            e -> (double) e.getValue() / total // Normalize to get probability
                                    ));
                        }
                ));
        
        // Print the Markov transition matrix
        /*markovMatrix.forEach((division, transitions) -> {
            System.out.println("Division: " + division);
            transitions.forEach((divisionFollower, probability) -> {
                System.out.println("  Follower: " + divisionFollower + ", Probability: " + probability);
            });
        });
        System.out.println("Markov matrix built in " + (System.currentTimeMillis() - time) + " ms");*/
        
		return markovMatrix;
	}
	
	/**
	 * 
	 */
	private String generateSeedDivision(List<Entry> filteredDataset) {
		
		Map<String, Long> absoluteDivisionFreq = filteredDataset.stream()
                .collect(Collectors.groupingBy(Entry::getDivision, Collectors.counting()));
		
		long totalEntries = filteredDataset.size();
		
		Map<String, Double> relativeDivisionFreq = absoluteDivisionFreq.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (double) entry.getValue() / totalEntries
                ));
		
		return stochasticChooseString(relativeDivisionFreq);
	}
	
	/**
	 * 
	 */
	private String generateFollowerDivision(Map<String, Map<String,Double>> markovMatrix, String division) {

		Map<String,Double> matrixRowDivision = markovMatrix.get(division);

		if ( matrixRowDivision != null ) {
			return stochasticChooseString(matrixRowDivision);
		} else {
			return "0"; // if the division never occurs in the matrix, i.e., the perfomer/mlu/tempo the divison does not have a follower
		}
	}
	
	/**
	 * 
	 */
	private Map<String, Map<String,Double>> buildProbabilitiesMatrix(List<Entry> filteredDataset, 
			List<String> divisionsSequence) {
		
		//System.out.println("Building pattern probabilities matrix... ");
		
		long time = System.currentTimeMillis();
		
		// Step 1: Get distinct values from divisionsSequence
        List<String> distinctDivisions = divisionsSequence.stream()
                .distinct()  // Get distinct divisions
                .collect(Collectors.toList());

        // Step 2: For each distinct division, calculate the pattern probabilities
        Map<String, Map<String, Double>> divisionPatternProbabilities = distinctDivisions.stream()
                .collect(Collectors.toMap(
                        division -> division,  // Use division as the key
                        division -> {
                            // Step 3: Filter the dataset for entries with the given division
                            List<Entry> filteredByDivision = filteredDataset.stream()
                                    .filter(entry -> entry.getDivision().equals(division))
                                    .collect(Collectors.toList());

                            // Step 4: Count occurrences of each pattern in the filtered dataset
                            Map<String, Long> patternCounts = filteredByDivision.stream()
                                    .collect(Collectors.groupingBy(
                                            Entry::getPattern,  // Group by the pattern field
                                            Collectors.counting()  // Count occurrences of each pattern
                                    ));

                            // Step 5: Calculate total occurrences for the division
                            long totalPatterns = filteredByDivision.size();

                            // Step 6: Calculate probabilities for each pattern
                            return patternCounts.entrySet().stream()
                                    .collect(Collectors.toMap(
                                            Map.Entry::getKey,  // The pattern
                                            entry -> (double) entry.getValue() / totalPatterns  // Probability calculation
                                    ));
                        }
                ));

        // Print the probabilities for each division
        /*divisionPatternProbabilities.forEach((division, patternProbabilities) -> {
            System.out.println("Division: " + division);
            patternProbabilities.forEach((pattern, probability) -> {
                System.out.println("  Pattern: " + pattern + ", Probability: " + probability);
            });
        });
        System.out.println("Probabilities matrix built in " + (System.currentTimeMillis() - time) + " ms");*/
		
        return divisionPatternProbabilities;
	}
	
	/**
	 * 
	 */
	private String generatePattern(Map<String, Map<String,Double>> probabilitiesMatrix, String division) {
		
		Map<String,Double> matrixRow = probabilitiesMatrix.get(division);

		String pattern = stochasticChooseString(matrixRow);
		
		return pattern != null ? pattern : "0";
	}
	
	/**
	 * 
	 * @param performer
	 * @param mlu
	 * @param style
	 * @param tempo
	 */
	/*private void updateFrequencies(String position, String performer, String mlu, String style, String tempo) {
		
		// Step 1: Filter the list based on the given parameters
		List<Entry> filteredEntries = getFilteredDataset(position, performer, mlu, style, tempo);
		
		// Step 2: Calculate the absolute frequencies
        Map<String, Long> absoluteDivisionFreq = filteredEntries.stream()
                .collect(Collectors.groupingBy(Entry::getDivision, Collectors.counting()));
        
        Map<String, Long> absolutePatternFreq = filteredEntries.stream()
                .collect(Collectors.groupingBy(Entry::getPattern, Collectors.counting()));

        Map<String, Long> absoluteFollowerFreq = filteredEntries.stream()
                .collect(Collectors.groupingBy(Entry::getFollower, Collectors.counting()));

        Map<String, Long> absoluteBigramFreq = filteredEntries.stream()
                .collect(Collectors.groupingBy(Entry::getBigram, Collectors.counting()));

		
        // Step 3: Calculate the total number of bigrams for relative frequency calculation
        long totalBigrams = filteredEntries.size();

        // Step 4: Calculate the relative frequencies
        Map<String, Double> relativeDivisionFreq = absoluteDivisionFreq.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (double) entry.getValue() / totalBigrams
                ));
        
        Map<String, Double> relativePatternFreq = absolutePatternFreq.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (double) entry.getValue() / totalBigrams
                ));

        Map<String, Double> relativeFollowerFreq = absoluteFollowerFreq.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (double) entry.getValue() / totalBigrams
                ));

        Map<String, Double> relativeBigramFreq = absoluteBigramFreq.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (double) entry.getValue() / totalBigrams
                ));
        
        // TODO
        
        //filteredBigrams.forEach(System.out::println);

        System.out.println(relativeDivisionFreq);
        //System.out.println(relativePatternFreq);
        //System.out.println(relativeFollowerFreq);
        //System.out.println(relativeBigramFreq);
	}*/
	
	/**
	 * 
	 */
	private static Integer stochasticChooseInteger( Map<Integer,Double> map ) {
		
		double p = Math.random();
		
		double cumulativeProbability  = 0.0;
		for ( Map.Entry<Integer, Double> entry : map.entrySet()) {
			cumulativeProbability += entry.getValue();
			if ( p <= cumulativeProbability )
				return entry.getKey();
		}
		return null;
	}
	
	/**
	 * 
	 */
	private static String stochasticChooseString( Map<String,Double> map ) {
		
		double p = Math.random();
		
		double cumulativeProbability  = 0.0;
		for ( Map.Entry<String, Double> entry : map.entrySet()) {
			cumulativeProbability += entry.getValue();
			if ( p <= cumulativeProbability )
				return entry.getKey().replace("?", "A");
		}
		return null;
	}
	
	/**
	 * 
	 */
	public void exportPhrasesToCsv(List<Phrase> phrases, String filename) {
		
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // Header row
            String header = "id;mlu;style;tempo;performer;feel;barsspan;startbar;startbeat;endbar;endbeat;";
            header += "notes;length;divisions;subrhythm";
            writer.write(header);
            writer.newLine();

            // Data rows
            for (Phrase phrase : phrases) {
                String line = String.join(";",
                    phrase.getId(),
                    phrase.getMlu(),
                    phrase.getStyle(),
                    phrase.getTempo(),
                    phrase.getPerformer(),
                    phrase.getFeel(),
                    phrase.getBarsSpan(),
                    phrase.getStartBar(),
                    phrase.getStartBeat(),
                    phrase.getEndBar(),
                    phrase.getEndBeat(),
                    phrase.getNotes(),
                    phrase.getBeats(),
                    phrase.getDivisions(),
                    phrase.getSubrhythm()
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
