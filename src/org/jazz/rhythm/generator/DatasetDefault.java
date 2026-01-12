package org.jazz.rhythm.generator;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DatasetDefault {
	
	protected String filenamePhrases;
	protected String filenameEntries;
	
	protected ArrayList<Phrase> phrases = new ArrayList<Phrase>();
	protected ArrayList<Entry> entries = new ArrayList<Entry>();

	/**
	 * 
	 */
	public DatasetDefault(String filenamePhrases, String filenameEntries) {
		
		this.filenamePhrases = filenamePhrases;
		this.filenameEntries = filenameEntries;
	}
	
	/**
	 * 
	 */
	public int getPhrasesCount() {
		
		return phrases.size();
	}
	
	/**
	 * 
	 */
	public List<Phrase> getPhrases() {
		
		return Collections.unmodifiableList(phrases);
	}
	
	/**
	 * 
	 * @return
	 */
	public List<Entry> getEntries() {
		
		return Collections.unmodifiableList(entries);
	}
	
	/**
	 * 
	 * @return
	 */
	public List<String> getExistingPerformers() {
		
		return entries.stream()
				.map(Entry::getPerformer)
				.distinct()
				.collect(Collectors.toList());
	}
	
	/**
	 * 
	 * @return
	 */
	public List<String> getExistingMlus() {
		
		return entries.stream()
				.map(Entry::getMlu)
				.distinct()
				.collect(Collectors.toList());
	}
	
	/**
	 * 
	 * @return
	 */
	public List<String> getExistingStyles() {
		
		return entries.stream()
				.map(Entry::getStyle)
				.distinct()
				.collect(Collectors.toList());
	}
	
	/**
	 * 
	 * @return
	 */
	public List<String> getExistingTempos() {
		
		return entries.stream()
				.map(Entry::getTempo)
				.distinct()
				.collect(Collectors.toList());
	}
	
	/**
	 * 
	 * @return
	 */
	public List<String> getExistingPatterns() {
		
		return entries.stream()
				.map(Entry::getPattern)
				.distinct()
				.collect(Collectors.toList());
	}
	
	/**
	 * 
	 */
	public void loadPhrases() {
		
		try (BufferedReader br = new BufferedReader(new FileReader(filenamePhrases))) {
			String line = br.readLine(); // to skip header
            // Read each line of the CSV file
            while ((line = br.readLine()) != null) {
                // Split the line by semicolon
                String[] fields = line.split(";");
                
                // Create an Event object with the fields
                if (fields.length == 15) { // Adjust the number according to the actual number of fields
                	
                	Phrase phrase = new Phrase(
	                        fields[0], fields[1], fields[2], fields[3], fields[4], fields[5],
	                        fields[6], fields[7], fields[8], fields[9], fields[10], fields[11],
	                        fields[12], fields[13], fields[14]
	                    );
	                    
	                    phrases.add(phrase);
	                    
                } else {
                    System.out.println("Loading phrase: Incorrect number of fields in line: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	/**
	 * 
	 */
	protected void buildBigrams() {
	
		for (Phrase phrase : phrases) {
			
			String[] patterns = phrase.getPatterns();
			
			for (int i = 0; i < patterns.length-1; i++) {
				
				Entry b = new Entry(
						String.valueOf(i+1),
						phrase.getMlu(),
						phrase.getStyle(),
						phrase.getTempo(),
						phrase.getPerformer(),
						String.valueOf(patterns[i].length()),
						String.valueOf(patterns[i+1].length()),
						patterns[i].length() + "," + patterns[i+1].length(),
						patterns[i],
						patterns[i+1],
						patterns[i] + "," + patterns[i+1]
					);
				
				entries.add(b);
			}
			
			Entry b = new Entry(
					String.valueOf(patterns.length),
					phrase.getMlu(),
					phrase.getStyle(),
					phrase.getTempo(),
					phrase.getPerformer(),
					patterns[patterns.length-1].length()+"",
					"0",
					patterns[patterns.length-1].length() + ",0",
					patterns[patterns.length-1],
					"0",
					patterns[patterns.length-1] + ",0"
				);
			
			entries.add(b);
		}
		
		//exportBigramsToCsv();
	}
	
	/**
	 * 
	 */
	public void loadEntries() {
		
		try (BufferedReader br = new BufferedReader(new FileReader(filenameEntries))) {
			String line = br.readLine(); // to skip header
            // Read each line of the CSV file
            while ((line = br.readLine()) != null) {
                // Split the line by semicolon
                String[] fields = line.split(",");
                
                // Create an Entry object with the fields
                if (fields.length == 11) { // Adjust the number according to the actual number of fields
                	
                	Entry bigram = new Entry(
	                        fields[0], fields[1], fields[2], fields[3], fields[4], fields[5],
	                        fields[6], fields[7], fields[8], fields[9], fields[10]
	                    );
	                    
	                    entries.add(bigram);
	                    
                } else {
                    System.out.println("Loading bigram: Incorrect number of fields in line: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	/*private void entriesFrequencies() {
		
		// Total number of bigrams
        long totalBigrams = entries.size();

        // Calculate counts for patterns
        Map<String, Long> patternCounts = entries.stream()
            .collect(Collectors.groupingBy(Entry::getPattern, Collectors.counting()));

        // Calculate counts for followers
        Map<String, Long> followerCounts = entries.stream()
            .collect(Collectors.groupingBy(Entry::getFollower, Collectors.counting()));

        // Calculate counts for bigrams
        Map<String, Long> bigramCounts = entries.stream()
            .collect(Collectors.groupingBy(Entry::getBigram, Collectors.counting()));
        
     // Total number of bigrams per mlu, style, tempo, performer
        Map<String, Long> totalBigramsMlu = entries.stream()
            .collect(Collectors.groupingBy(Entry::getMlu, Collectors.counting()));
        Map<String, Long> totalBigramsStyle = entries.stream()
            .collect(Collectors.groupingBy(Entry::getStyle, Collectors.counting()));
        Map<String, Long> totalBigramsTempo = entries.stream()
            .collect(Collectors.groupingBy(Entry::getTempo, Collectors.counting()));
        Map<String, Long> totalBigramsPerformer = entries.stream()
            .collect(Collectors.groupingBy(Entry::getPerformer, Collectors.counting()));

        // Calculate counts for pattern, follower, and bigram grouped by (mlu, style, tempo, performer)
        Map<String, Long> patternMluCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getPatternKey("mlu"), Collectors.counting()));
        Map<String, Long> patternStyleCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getPatternKey("style"), Collectors.counting()));
        Map<String, Long> patternTempoCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getPatternKey("tempo"), Collectors.counting()));
        Map<String, Long> patternPerformerCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getPatternKey("performer"), Collectors.counting()));

        Map<String, Long> followerMluCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getFollowerKey("mlu"), Collectors.counting()));
        Map<String, Long> followerStyleCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getFollowerKey("style"), Collectors.counting()));
        Map<String, Long> followerTempoCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getFollowerKey("tempo"), Collectors.counting()));
        Map<String, Long> followerPerformerCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getFollowerKey("performer"), Collectors.counting()));

        Map<String, Long> bigramMluCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getBigramKey("mlu"), Collectors.counting()));
        Map<String, Long> bigramStyleCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getBigramKey("style"), Collectors.counting()));
        Map<String, Long> bigramTempoCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getBigramKey("tempo"), Collectors.counting()));
        Map<String, Long> bigramPerformerCounts = entries.stream()
            .collect(Collectors.groupingBy(b -> b.getBigramKey("performer"), Collectors.counting()));



        // Update each Bigram object with frequencies
        entries.forEach(bigram -> {
        	
            long patternCount = patternCounts.get(bigram.getPattern());
            long followerCount = followerCounts.get(bigram.getFollower());
            long bigramCount = bigramCounts.get(bigram.getBigram());

            double patternFreq = (double) patternCount / totalBigrams;
            double followerFreq = (double) followerCount / totalBigrams;
            double bigramFreq = (double) bigramCount / totalBigrams;

            bigram.setPattern_freq(patternFreq);
            bigram.setFollower_freq(followerFreq);
            bigram.setBigram_freq(bigramFreq);
            
            bigram.setPattern_abs(patternCount);
            bigram.setFollower_abs(followerCount);
            bigram.setBigram_abs(bigramCount);
            
            // For pattern
            bigram.setPattern_mlu_freq((double) patternMluCounts.get(bigram.getPatternKey("mlu")) / totalBigramsMlu.get(bigram.getMlu()));
            bigram.setPattern_mlu_abs(patternMluCounts.get(bigram.getPatternKey("mlu")));  // Absolute frequency for mlu

            bigram.setPattern_style_freq((double) patternStyleCounts.get(bigram.getPatternKey("style")) / totalBigramsStyle.get(bigram.getStyle()));
            bigram.setPattern_style_abs(patternStyleCounts.get(bigram.getPatternKey("style")));  // Absolute frequency for style

            bigram.setPattern_tempo_freq((double) patternTempoCounts.get(bigram.getPatternKey("tempo")) / totalBigramsTempo.get(bigram.getTempo()));
            bigram.setPattern_tempo_abs(patternTempoCounts.get(bigram.getPatternKey("tempo")));  // Absolute frequency for tempo

            bigram.setPattern_performer_freq((double) patternPerformerCounts.get(bigram.getPatternKey("performer")) / totalBigramsPerformer.get(bigram.getPerformer()));
            bigram.setPattern_performer_abs(patternPerformerCounts.get(bigram.getPatternKey("performer")));  // Absolute frequency for performer

            // For follower
            bigram.setFollower_mlu_freq((double) followerMluCounts.get(bigram.getFollowerKey("mlu")) / totalBigramsMlu.get(bigram.getMlu()));
            bigram.setFollower_mlu_abs(followerMluCounts.get(bigram.getFollowerKey("mlu")));  // Absolute frequency for mlu

            bigram.setFollower_style_freq((double) followerStyleCounts.get(bigram.getFollowerKey("style")) / totalBigramsStyle.get(bigram.getStyle()));
            bigram.setFollower_style_abs(followerStyleCounts.get(bigram.getFollowerKey("style")));  // Absolute frequency for style

            bigram.setFollower_tempo_freq((double) followerTempoCounts.get(bigram.getFollowerKey("tempo")) / totalBigramsTempo.get(bigram.getTempo()));
            bigram.setFollower_tempo_abs(followerTempoCounts.get(bigram.getFollowerKey("tempo")));  // Absolute frequency for tempo

            bigram.setFollower_performer_freq((double) followerPerformerCounts.get(bigram.getFollowerKey("performer")) / totalBigramsPerformer.get(bigram.getPerformer()));
            bigram.setFollower_performer_abs(followerPerformerCounts.get(bigram.getFollowerKey("performer")));  // Absolute frequency for performer

            // For bigram
            bigram.setBigram_mlu_freq((double) bigramMluCounts.get(bigram.getBigramKey("mlu")) / totalBigramsMlu.get(bigram.getMlu()));
            bigram.setBigram_mlu_abs(bigramMluCounts.get(bigram.getBigramKey("mlu")));  // Absolute frequency for mlu

            bigram.setBigram_style_freq((double) bigramStyleCounts.get(bigram.getBigramKey("style")) / totalBigramsStyle.get(bigram.getStyle()));
            bigram.setBigram_style_abs(bigramStyleCounts.get(bigram.getBigramKey("style")));  // Absolute frequency for style

            bigram.setBigram_tempo_freq((double) bigramTempoCounts.get(bigram.getBigramKey("tempo")) / totalBigramsTempo.get(bigram.getTempo()));
            bigram.setBigram_tempo_abs(bigramTempoCounts.get(bigram.getBigramKey("tempo")));  // Absolute frequency for tempo

            bigram.setBigram_performer_freq((double) bigramPerformerCounts.get(bigram.getBigramKey("performer")) / totalBigramsPerformer.get(bigram.getPerformer()));
            bigram.setBigram_performer_abs(bigramPerformerCounts.get(bigram.getBigramKey("performer")));  // Absolute frequency for performer

        });
	}*/
	
	/**
	 * 
	 */
	protected void exportPhrasesToCsv() {
		
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filenamePhrases))) {
            // Header row
            String header = "id;mlu;style;tempo;performer;feel;barsspan;startbar;startbeat;endbar;endbeat;";
            header += "notes;length;divisions;rhythm";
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
	
	/**
	 * 
	 */
	protected void exportEntriesToCsv() {
		
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filenameEntries))) {
            // Header row
            String header = "position,mlu,style,tempo,performer,division,division_follower,division_bigram,pattern,follower,bigram";
            
            /*
            // Adding fields for pattern
            header += "pattern_freq;pattern_abs;";           // For pattern mlu
            header += "pattern_mlu_freq;pattern_mlu_abs;";           // For pattern mlu
            header += "pattern_style_freq;pattern_style_abs;";        // For pattern style
            header += "pattern_tempo_freq;pattern_tempo_abs;";        // For pattern tempo
            header += "pattern_performer_freq;pattern_performer_abs;";// For pattern performer

            // Adding fields for follower
            header += "follower_freq;follower_abs;";           // For follower mlu
            header += "follower_mlu_freq;follower_mlu_abs;";           // For follower mlu
            header += "follower_style_freq;follower_style_abs;";        // For follower style
            header += "follower_tempo_freq;follower_tempo_abs;";        // For follower tempo
            header += "follower_performer_freq;follower_performer_abs;";// For follower performer

            // Adding fields for bigram
            header += "bigram_freq;bigram_abs;";           // For bigram mlu
            header += "bigram_mlu_freq;bigram_mlu_abs;";           // For bigram mlu
            header += "bigram_style_freq;bigram_style_abs;";        // For bigram style
            header += "bigram_tempo_freq;bigram_tempo_abs;";        // For bigram tempo
            header += "bigram_performer_freq;bigram_performer_abs;";// For bigram performer
            */
            
            writer.write(header);
            writer.newLine();

            // Data rows
            for (Entry b : entries) {
            	String line = String.join(",",
            			
            			b.getPosition(),
            		    b.getMlu(),
            		    b.getStyle(),
            		    b.getTempo(),
            		    b.getPerformer(),
            		    b.getDivision(),
            		    b.getDivision_follower(),
            		    "[" + b.getDivision_bigram().replace(",", "|") + "]",
            		    b.getPattern(),
            		    b.getFollower(),
            		    "[" + b.getBigram().replace(",", "|") + "]"

            		    /*
            		    // Pattern frequencies and absolutes
            		    String.valueOf(b.getPattern_freq()),
            		    String.valueOf(b.getPattern_abs()),
            		    String.valueOf(b.getPattern_mlu_freq()),
            		    String.valueOf(b.getPattern_mlu_abs()),
            		    String.valueOf(b.getPattern_style_freq()),
            		    String.valueOf(b.getPattern_style_abs()),
            		    String.valueOf(b.getPattern_tempo_freq()),
            		    String.valueOf(b.getPattern_tempo_abs()),
            		    String.valueOf(b.getPattern_performer_freq()),
            		    String.valueOf(b.getPattern_performer_abs()),

            		    // Follower frequencies and absolutes
            		    String.valueOf(b.getFollower_freq()),
            		    String.valueOf(b.getFollower_abs()),
            		    String.valueOf(b.getFollower_mlu_freq()),
            		    String.valueOf(b.getFollower_mlu_abs()),
            		    String.valueOf(b.getFollower_style_freq()),
            		    String.valueOf(b.getFollower_style_abs()),
            		    String.valueOf(b.getFollower_tempo_freq()),
            		    String.valueOf(b.getFollower_tempo_abs()),
            		    String.valueOf(b.getFollower_performer_freq()),
            		    String.valueOf(b.getFollower_performer_abs()),

            		    // Bigram frequencies and absolutes
            		    String.valueOf(b.getBigram_freq()),
            		    String.valueOf(b.getBigram_abs()),
            		    String.valueOf(b.getBigram_mlu_freq()),
            		    String.valueOf(b.getBigram_mlu_abs()),
            		    String.valueOf(b.getBigram_style_freq()),
            		    String.valueOf(b.getBigram_style_abs()),
            		    String.valueOf(b.getBigram_tempo_freq()),
            		    String.valueOf(b.getBigram_tempo_abs()),
            		    String.valueOf(b.getBigram_performer_freq()),
            		    String.valueOf(b.getBigram_performer_abs())
            		    */
            		    
            		);
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}