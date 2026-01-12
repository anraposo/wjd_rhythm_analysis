package org.jazz.rhythm.generator;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainingDataset extends DatasetDefault implements Dataset {

	private static final String FILE_PHRASES = "data_phrases.csv";
	private static final String FILE_ENTRIES = "data_entries.csv";
	private static final String FILE_EVENTS = "data_events.csv";
	
	protected ArrayList<Event> events = new ArrayList<Event>();
	
	/**
	 * 
	 */
	public TrainingDataset() {
		
		super(FILE_PHRASES, FILE_ENTRIES);

		long time;
		
		// PHRASES
		File filePhrases = new File(filenamePhrases);
		if ( !filePhrases.exists() ) {
					
			time = System.currentTimeMillis();
			System.out.print("Loading events from file... ");
			loadEvents();
			System.out.println((System.currentTimeMillis() - time) + " ms");
					
			time = System.currentTimeMillis();
			System.out.print("Building phrases... ");
			buildPhrases();
			System.out.println((System.currentTimeMillis() - time) + " ms");
						
		} else {
						
			time = System.currentTimeMillis();
			System.out.print("Loading phrases from file... ");
			loadPhrases();
			System.out.println((System.currentTimeMillis() - time) + " ms");
		}
		
		// BIGRAMS
		File fileBigrams = new File(filenameEntries);
		if ( !fileBigrams.exists() ) {
		
			time = System.currentTimeMillis();
			System.out.print("Building entries... ");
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

		System.out.println("Training dataset built with success!");
	}
	
	/**
	 * 
	 * @return
	 */
	private List<String> getExistingPhraseIDs() {
		
		return events.stream()
	            .map(Event::getPhraseid)  // Extract the phraseid field
	            .distinct()            // Ensure uniqueness
	            .collect(Collectors.toList()); // Collect into a List
	}
	
	/**
	 * 
	 */
	public List<Event> getPhraseEvents(String phraseid){
		return events.stream()
	            .filter(event -> event.getPhraseid().equals(phraseid)) // Filter events by the specified melid
	            .collect(Collectors.toList()); // Collect into a List
	}
	
	/**
	 * 
	 */
	public void loadEvents() {
		
		try (BufferedReader br = new BufferedReader(new FileReader(FILE_EVENTS))) {
			String line;
            // Read each line of the CSV file
            while ((line = br.readLine()) != null) {
                // Split the line by semicolon
                String[] fields = line.split(";");
                
                // Create an Event object with the fields
                if (fields.length == 36) { // Adjust the number according to the actual number of fields
                	
                	// load only the following styles: BEBOP, COOL, HARDBOP and POSTBOP
                	// and with tempo <> SLOW
                	if ( (fields[31].equals("BEBOP") || fields[31].equals("COOL") 
                			|| fields[31].equals("HARDBOP")  || fields[31].equals("POSTBOP")) 
                			&& !fields[30].equals("SLOW") ) {
                		
                		// division 4 the pattern 0101 is much too common so this are really cases of laid back eights (2: 11) (Klaus)
                		// likewise the 3: 101 patterns, which are swung eighths (Klaus)
                		if ( (fields[7].equals("4") && fields[11].equals("0101")) || 
                			 (fields[7].equals("3") && fields[11].equals("101")) ) {
                			fields[7] = "2";
                			fields[11] = "11";
                		}
                		
	                    Event event = new Event(
	                        fields[0], fields[1], fields[2], fields[3], fields[4], fields[5],
	                        fields[6], fields[7], fields[8], fields[9], fields[10], fields[11],
	                        fields[12], fields[13], fields[14], fields[15], fields[16], fields[17],
	                        fields[18], fields[19], fields[20], fields[21], fields[22], fields[23],
	                        fields[24], fields[25], fields[26], fields[27], fields[28], fields[29],
	                        fields[30], fields[31], fields[32], fields[33], fields[34], fields[35]
	                    );
	                    
	                    //System.out.println(event);
	                    events.add(event);
                	}
                } else {
                    System.out.println("Incorrect number of fields in line: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	/**
	 * 
	 */
	private void buildPhrases() {
		
		for (String phraseid : getExistingPhraseIDs()) {
		
			int phraseBeats = 0;
			String rhythm = "";
			String subrhythm = "";
			
			//if (phraseid.startsWith("55_")) { // Charlie Parker's Donna Lee
			
				List<Event> phraseEvents = getPhraseEvents(phraseid);
			
				List<String> distinctBars = phraseEvents.stream()
			            .map(Event::getBar) 
			            .distinct()               
			            .collect(Collectors.toList()); 
				
				for (String bar : distinctBars) {
					
					// count beats in bar
					List<String> beatsInBar = phraseEvents.stream()
							.filter(e -> e.getBar().equals(bar))
							.map(Event::getBeat)                  
				            .distinct() // Ensure uniqueness
				            .collect(Collectors.toList());              
					
					// add to total beats in phrase
					phraseBeats += beatsInBar.size();
					
					// TODO if decided, add rests (if any) in the beginning of the rhtyhm/subrhythm
					/*for(int i=1; i < Integer.valueOf(phraseEvents.get(0).getBeat()); i++) {
						rhythm += ",0";
						subrhythm += ",0";
					}*/
					
					for (String beat : beatsInBar) {
						
						// get beat bitstring
						List<String> bitstring = phraseEvents.stream()
								.filter(e -> e.getBar().equals(bar) && e.getBeat().equals(beat))
					            .map(Event::getBitstring)              
					            .collect(Collectors.toList());
						
						subrhythm += "," + bitstring.get(0);
						
						rhythm += "," + bitstring.get(0).chars().filter(c -> c == '1').count();
					}
				}

				Phrase phrase = new Phrase(
						phraseid, 
						phraseEvents.get(0).getMLA_main_type(),
						phraseEvents.get(0).getStyle(),
						phraseEvents.get(0).getTempoclass(),
						phraseEvents.get(0).getPerformer(),
						phraseEvents.get(0).getRhythmfeel(),
						String.valueOf(
							Integer.valueOf(phraseEvents.get(phraseEvents.size()-1).getBar()) - 
							Integer.valueOf(phraseEvents.get(0).getBar()) + 1
						),
						phraseEvents.get(0).getBar(),
						phraseEvents.get(0).getBeat(),
						phraseEvents.get(phraseEvents.size()-1).getBar(),
						phraseEvents.get(phraseEvents.size()-1).getBeat(),
						String.valueOf(phraseEvents.size()),
						String.valueOf(phraseBeats),
						rhythm.substring(1,rhythm.length()),
						subrhythm.substring(1,subrhythm.length())
				);
				
				phrases.add(phrase);
			//}
		}
		
		exportPhrasesToCsv();
	}
}
