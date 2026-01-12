package org.jazz.rhythm.generator;

public class Entry {
	
	private String position;

	private String mlu;
	private String style;
	private String tempo;
	private String performer;
	private String division;
	private String division_follower;
	private String division_bigram;
	private String pattern;
	private String follower;
	private String bigram;
	
	private Double pattern_freq;
	private Long pattern_abs;
	private Double follower_freq;
	private Long follower_abs;
	private Double bigram_freq;
	private Long bigram_abs;
	
	// pattern mlu
	private Double pattern_mlu_freq;
	private Long pattern_mlu_abs;
	// pattern style 
	private Double pattern_style_freq;
	private Long pattern_style_abs;
	// pattern tempo 
	private Double pattern_tempo_freq;
	private Long pattern_tempo_abs;
	// pattern performer
	private Double pattern_performer_freq;
	private Long pattern_performer_abs;
	
	// Follower mlu
    private Double follower_mlu_freq;
    private Long follower_mlu_abs;
    // Follower style
    private Double follower_style_freq;
    private Long follower_style_abs;
    // Follower tempo
    private Double follower_tempo_freq;
    private Long follower_tempo_abs;
    // Follower performer
    private Double follower_performer_freq;
    private Long follower_performer_abs;
    
    // Bigram mlu
    private Double bigram_mlu_freq;
    private Long bigram_mlu_abs;
    // Bigram style
    private Double bigram_style_freq;
    private Long bigram_style_abs;
    // Bigram tempo
    private Double bigram_tempo_freq;
    private Long bigram_tempo_abs;
    // Bigram performer
    private Double bigram_performer_freq;
    private Long bigram_performer_abs;
	
	public Entry(String position, String mlu, String style, String tempo, String performer, String division, String division_follower,
			String division_bigram, String pattern, String follower, String bigram) {
		
		this.position = position;
		this.mlu = mlu;
		this.style = style;
		this.tempo = tempo;
		this.performer = performer;
		this.division = division;
		this.division_follower = division_follower;
		this.division_bigram = division_bigram;
		this.pattern = pattern;
		this.follower = follower;
		this.bigram = bigram;
	}

	public String getMlu() {
		return mlu;
	}

	public void setMlu(String mlu) {
		this.mlu = mlu;
	}

	public String getStyle() {
		return style;
	}

	public void setStyle(String style) {
		this.style = style;
	}

	public String getTempo() {
		return tempo;
	}

	public void setTempo(String tempo) {
		this.tempo = tempo;
	}

	public String getPerformer() {
		return performer;
	}

	public void setPerformer(String performer) {
		this.performer = performer;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	public String getDivision_follower() {
		return division_follower;
	}

	public void setDivision_follower(String division_follower) {
		this.division_follower = division_follower;
	}

	public String getDivision_bigram() {
		return division_bigram;
	}

	public void setDivision_bigram(String division_bigram) {
		this.division_bigram = division_bigram;
	}

	public String getPattern() {
		return pattern;
	}

	public void setPattern(String pattern) {
		this.pattern = pattern;
	}

	public String getFollower() {
		return follower;
	}

	public void setFollower(String follower) {
		this.follower = follower;
	}

	public String getBigram() {
		return bigram;
	}

	public void setBigram(String bigram) {
		this.bigram = bigram;
	}

	public Double getPattern_freq() {
		return pattern_freq;
	}

	public void setPattern_freq(Double pattern_freq) {
		this.pattern_freq = pattern_freq;
	}

	public Double getFollower_freq() {
		return follower_freq;
	}

	public void setFollower_freq(Double follower_freq) {
		this.follower_freq = follower_freq;
	}

	public Double getBigram_freq() {
		return bigram_freq;
	}

	public void setBigram_freq(Double bigram_freq) {
		this.bigram_freq = bigram_freq;
	}

	public Long getPattern_abs() {
		return pattern_abs;
	}

	public void setPattern_abs(Long pattern_abs) {
		this.pattern_abs = pattern_abs;
	}

	public Long getFollower_abs() {
		return follower_abs;
	}

	public void setFollower_abs(Long follower_abs) {
		this.follower_abs = follower_abs;
	}

	public Long getBigram_abs() {
		return bigram_abs;
	}

	public void setBigram_abs(Long bigram_abs) {
		this.bigram_abs = bigram_abs;
	}

	public Double getPattern_freq_mlu() {
		return pattern_mlu_freq;
	}

	public Long getPattern_abs_mlu() {
		return pattern_mlu_abs;
	}

	public void setPattern_abs_mlu(Long pattern_abs_mlu) {
		this.pattern_mlu_abs = pattern_abs_mlu;
	}

	public Double getPattern_freq_style() {
		return pattern_style_freq;
	}

	public Long getPattern_abs_style() {
		return pattern_style_abs;
	}

	public void setPattern_abs_style(Long pattern_abs_style) {
		this.pattern_style_abs = pattern_abs_style;
	}

	public Double getPattern_freq_tempo() {
		return pattern_tempo_freq;
	}

	public Long getPattern_abs_tempo() {
		return pattern_tempo_abs;
	}

	public void setPattern_abs_tempo(Long pattern_abs_tempo) {
		this.pattern_tempo_abs = pattern_abs_tempo;
	}

	public Double getPattern_freq_performer() {
		return pattern_performer_freq;
	}

	public void setPattern_freq_performer(Double pattern_freq_performer) {
		this.pattern_performer_freq = pattern_freq_performer;
	}

	public Long getPattern_abs_performer() {
		return pattern_performer_abs;
	}

	public void setPattern_abs_performer(Long pattern_abs_performer) {
		this.pattern_performer_abs = pattern_abs_performer;
	}

	public Double getPattern_mlu_freq() {
		return pattern_mlu_freq;
	}

	public void setPattern_mlu_freq(Double pattern_mlu_freq) {
		this.pattern_mlu_freq = pattern_mlu_freq;
	}

	public Long getPattern_mlu_abs() {
		return pattern_mlu_abs;
	}

	public void setPattern_mlu_abs(Long pattern_mlu_abs) {
		this.pattern_mlu_abs = pattern_mlu_abs;
	}

	public Double getPattern_style_freq() {
		return pattern_style_freq;
	}

	public void setPattern_style_freq(Double pattern_style_freq) {
		this.pattern_style_freq = pattern_style_freq;
	}

	public Long getPattern_style_abs() {
		return pattern_style_abs;
	}

	public void setPattern_style_abs(Long pattern_style_abs) {
		this.pattern_style_abs = pattern_style_abs;
	}

	public Double getPattern_tempo_freq() {
		return pattern_tempo_freq;
	}

	public void setPattern_tempo_freq(Double pattern_tempo_freq) {
		this.pattern_tempo_freq = pattern_tempo_freq;
	}

	public Long getPattern_tempo_abs() {
		return pattern_tempo_abs;
	}

	public void setPattern_tempo_abs(Long pattern_tempo_abs) {
		this.pattern_tempo_abs = pattern_tempo_abs;
	}

	public Double getPattern_performer_freq() {
		return pattern_performer_freq;
	}

	public void setPattern_performer_freq(Double pattern_performer_freq) {
		this.pattern_performer_freq = pattern_performer_freq;
	}

	public Long getPattern_performer_abs() {
		return pattern_performer_abs;
	}

	public void setPattern_performer_abs(Long pattern_performer_abs) {
		this.pattern_performer_abs = pattern_performer_abs;
	}

	public Double getFollower_mlu_freq() {
		return follower_mlu_freq;
	}

	public void setFollower_mlu_freq(Double follower_mlu_freq) {
		this.follower_mlu_freq = follower_mlu_freq;
	}

	public Long getFollower_mlu_abs() {
		return follower_mlu_abs;
	}

	public void setFollower_mlu_abs(Long follower_mlu_abs) {
		this.follower_mlu_abs = follower_mlu_abs;
	}

	public Double getFollower_style_freq() {
		return follower_style_freq;
	}

	public void setFollower_style_freq(Double follower_style_freq) {
		this.follower_style_freq = follower_style_freq;
	}

	public Long getFollower_style_abs() {
		return follower_style_abs;
	}

	public void setFollower_style_abs(Long follower_style_abs) {
		this.follower_style_abs = follower_style_abs;
	}

	public Double getFollower_tempo_freq() {
		return follower_tempo_freq;
	}

	public void setFollower_tempo_freq(Double follower_tempo_freq) {
		this.follower_tempo_freq = follower_tempo_freq;
	}

	public Long getFollower_tempo_abs() {
		return follower_tempo_abs;
	}

	public void setFollower_tempo_abs(Long follower_tempo_abs) {
		this.follower_tempo_abs = follower_tempo_abs;
	}

	public Double getFollower_performer_freq() {
		return follower_performer_freq;
	}

	public void setFollower_performer_freq(Double follower_performer_freq) {
		this.follower_performer_freq = follower_performer_freq;
	}

	public Long getFollower_performer_abs() {
		return follower_performer_abs;
	}

	public void setFollower_performer_abs(Long follower_performer_abs) {
		this.follower_performer_abs = follower_performer_abs;
	}

	public Double getBigram_mlu_freq() {
		return bigram_mlu_freq;
	}

	public void setBigram_mlu_freq(Double bigram_mlu_freq) {
		this.bigram_mlu_freq = bigram_mlu_freq;
	}

	public Long getBigram_mlu_abs() {
		return bigram_mlu_abs;
	}

	public void setBigram_mlu_abs(Long bigram_mlu_abs) {
		this.bigram_mlu_abs = bigram_mlu_abs;
	}

	public Double getBigram_style_freq() {
		return bigram_style_freq;
	}

	public void setBigram_style_freq(Double bigram_style_freq) {
		this.bigram_style_freq = bigram_style_freq;
	}

	public Long getBigram_style_abs() {
		return bigram_style_abs;
	}

	public void setBigram_style_abs(Long bigram_style_abs) {
		this.bigram_style_abs = bigram_style_abs;
	}

	public Double getBigram_tempo_freq() {
		return bigram_tempo_freq;
	}

	public void setBigram_tempo_freq(Double bigram_tempo_freq) {
		this.bigram_tempo_freq = bigram_tempo_freq;
	}

	public Long getBigram_tempo_abs() {
		return bigram_tempo_abs;
	}

	public void setBigram_tempo_abs(Long bigram_tempo_abs) {
		this.bigram_tempo_abs = bigram_tempo_abs;
	}

	public Double getBigram_performer_freq() {
		return bigram_performer_freq;
	}

	public void setBigram_performer_freq(Double bigram_performer_freq) {
		this.bigram_performer_freq = bigram_performer_freq;
	}

	public Long getBigram_performer_abs() {
		return bigram_performer_abs;
	}

	public void setBigram_performer_abs(Long bigram_performer_abs) {
		this.bigram_performer_abs = bigram_performer_abs;
	}

	
	
	public String getPosition() {
		return position;
	}

	public void setPosition_in_phrase(String position_in_phrase) {
		this.position = position_in_phrase;
	}

	@Override
	public String toString() {
		return "Bigram [position=" + position + ", mlu=" + mlu + ", style=" + style + ", tempo="
				+ tempo + ", performer=" + performer + ", division=" + division + ", division_follower="
				+ division_follower + ", division_bigram=" + division_bigram + ", pattern=" + pattern + ", follower="
				+ follower + ", bigram=" + bigram + "]";
	}

	public String getPatternKey(String field) {
        return field.equals("mlu") ? mlu + "," + pattern :
               field.equals("style") ? style + "," + pattern :
               field.equals("tempo") ? tempo + "," + pattern :
               performer + "," + pattern;
    }

    public String getFollowerKey(String field) {
        return field.equals("mlu") ? mlu + "," + follower :
               field.equals("style") ? style + "," + follower :
               field.equals("tempo") ? tempo + "," + follower :
               performer + "," + follower;
    }

    public String getBigramKey(String field) {
        return field.equals("mlu") ? mlu + "," + bigram :
               field.equals("style") ? style + "," + bigram :
               field.equals("tempo") ? tempo + "," + bigram :
               performer + "," + bigram;
    }
}
