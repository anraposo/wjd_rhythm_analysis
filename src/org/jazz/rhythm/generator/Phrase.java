package org.jazz.rhythm.generator;

import java.util.Arrays;

public class Phrase {
	
	private String id;
	private String mlu;
	private String style;
	private String tempo;
	private String performer;
	private String feel;
	private String barsSpan;
	private String startBar;
	private String startBeat;
	private String endBar;
	private String endBeat;
	private String notes;
	private String beats;
	private String rhythm;
	private String subrhythm;
	private String divisions;
	
	private String[] patterns;
    
    /**
     * 
     */
    public Phrase(String id, String mlu, String style, String tempo, String performer, 
    		String feel, String barsSpan, String startBar, String startBeat, String endBar, String endBeat,
    		String notes, String beats, String rhythm, String subrhythm) {
    	
		this.id = id;
		this.mlu = mlu;
		this.style = style;
		this.tempo = tempo;
		this.performer = performer;
		this.feel = feel;
		this.barsSpan = barsSpan;
		this.startBar = startBar;
		this.startBeat = startBeat;
		this.endBar = endBar;
		this.endBeat = endBeat;
		this.notes = notes;
		this.beats = beats;
		this.rhythm = rhythm;
		this.subrhythm = subrhythm;
		
    	patterns = subrhythm.split(",");
    	
    	divisions = "";
    	for(String pattern : patterns) {
    		divisions += pattern.length() + ",";
    	}
    	divisions = divisions.substring(0, divisions.length() - 1);
	}
    
    
    /**
     * 
     * @param i
     * @return
     */
    public String getPattern(int i) {
    	
    	if ( i>=0 && i < patterns.length )
    		return patterns[i];
    	
    	return "0";
    }
    
    
    /**
     * 
     * @return
     */
    public String[] getPatterns() {
    	
    	return patterns;
    }
    
    
    /**
     * 
     * @return
     */
    public int getNumberOfPatterns() {
    	return patterns.length;
    }
    
    
    /**
     * 
     */
    /*private void extractTrigrams() {
    	
    	for(int i=2; i<bitstrings.length; i++) {
    		Ngram trigram = new Ngram();
    		trigram.add(bitstrings[i-2]);
    		trigram.add(bitstrings[i-1]);
    		trigram.add(bitstrings[i]);
    		trigrams.add(trigram);
    	}
    }*/
    
    
	public String getId() {
		return id;
	}



	public String getMlu() {
		return mlu;
	}



	public String getStyle() {
		return style;
	}



	public String getTempo() {
		return tempo;
	}



	public String getPerformer() {
		return performer;
	}



	public String getFeel() {
		return feel;
	}
	

	public String getStartBar() {
		return startBar;
	}

	public String getEndBar() {
		return endBar;
	}

	public String getEndBeat() {
		return endBeat;
	}
	
	

	public String getStartBeat() {
		return startBeat;
	}
	
	

	public String getBarsSpan() {
		return barsSpan;
	}



	public String getNotes() {
		return notes;
	}



	public String getBeats() {
		return beats;
	}



	public Integer getBeatsAsInt() {
		return Integer.valueOf(beats);
	}



	public String getRhythm() {
		return rhythm;
	}



	public String getSubrhythm() {
		return subrhythm;
	}



	public String getDivisions() {
		return divisions;
	}

	@Override
	public String toString() {
		return "Phrase [id=" + id + ", mlu=" + mlu + ", style=" + style + ", tempo=" + tempo + ", performer="
				+ performer + ", feel=" + feel + ", barsSpan=" + barsSpan + ", startBar=" + startBar + ", startBeat="
				+ startBeat + ", endBar=" + endBar + ", endBeat=" + endBeat + ", notes=" + notes + ", beats=" + beats
				+ ", rhythm=" + rhythm + ", subrhythm=" + subrhythm + ", bitstrings=" + Arrays.toString(patterns)
				+ ", divisions=" + divisions +"]";
	}

}
