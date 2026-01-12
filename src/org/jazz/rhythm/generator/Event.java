package org.jazz.rhythm.generator;

public class Event {
	
	private String melid;
    private String id;
    private String event_id;
    private String beat_id;
    private String g_phrase_id;
    private String MLA_main_type;
    private String period;
    private String division;
    private String bar;
    private String beat;
    private String tatum;
    private String bitstring;
    private String mcm_48;
    private String ioiclass_rel_raw;
    private String ioiclass_abs_raw;
    private String onset;
    private String pitch_raw;
    private String cdpcx_raw;
    private String cpc_raw;
    private String fuzzyint_raw;
    private String int_raw;
    private String phrase_begin;
    private String phrase_end;
    private String chord;
    private String local_scale_degree;
    private String local_key;
    private String chord_types_raw;
    private String phrase_pos;
    private String MLA_length;
    private String MLA_pos;
    private String tempoclass;
    private String style;
    private String rhythmfeel;
    private String signature;
    private String performer;
    private String avgtempo;
	
	/**
	 * 
	 * @param onset
	 * @param bar
	 * @param beat
	 * @param chord
	 * @param bassPitch
	 */
    public Event(String melid, String id, String event_id, String beat_id, String g_phrase_id, String MLA_main_type, 
            String period, String division, String bar, String beat, String tatum, String bitstring, 
            String mcm_48, String ioiclass_rel_raw, String ioiclass_abs_raw, String onset, String pitch_raw, 
            String cdpcx_raw, String cpc_raw, String fuzzyint_raw, String int_raw, String phrase_begin, 
            String phrase_end, String chord, String local_scale_degree, String local_key, String chord_types_raw, 
            String phrase_pos, String MLA_length, String MLA_pos, String tempoclass, String style, 
            String rhythmfeel, String signature, String performer, String avgtempo) {
    	
	   this.melid = melid;
	   this.id = id;
	   this.event_id = event_id;
	   this.beat_id = beat_id;
	   this.g_phrase_id = g_phrase_id;
	   this.MLA_main_type = MLA_main_type;
	   this.period = period;
	   this.division = division;
	   this.bar = bar;
	   this.beat = beat;
	   this.tatum = tatum;
	   this.bitstring = bitstring;
	   this.mcm_48 = mcm_48;
	   this.ioiclass_rel_raw = ioiclass_rel_raw;
	   this.ioiclass_abs_raw = ioiclass_abs_raw;
	   this.onset = onset;
	   this.pitch_raw = pitch_raw;
	   this.cdpcx_raw = cdpcx_raw;
	   this.cpc_raw = cpc_raw;
	   this.fuzzyint_raw = fuzzyint_raw;
	   this.int_raw = int_raw;
	   this.phrase_begin = phrase_begin;
	   this.phrase_end = phrase_end;
	   this.chord = chord;
	   this.local_scale_degree = local_scale_degree;
	   this.local_key = local_key;
	   this.chord_types_raw = chord_types_raw;
	   this.phrase_pos = phrase_pos;
	   this.MLA_length = MLA_length;
	   this.MLA_pos = MLA_pos;
	   this.tempoclass = tempoclass;
	   this.style = style;
	   this.rhythmfeel = rhythmfeel;
	   this.signature = signature;
	   this.performer = performer;
	   this.avgtempo = avgtempo;
	}
    
    

	public String getMelid() {
		return melid;
	}



	public String getId() {
		return id;
	}



	public String getEvent_id() {
		return event_id;
	}



	public String getBeat_id() {
		return beat_id;
	}



	public String getPhraseid() {
		return g_phrase_id;
	}



	public String getMLA_main_type() {
		return MLA_main_type;
	}



	public String getPeriod() {
		return period;
	}



	public String getDivision() {
		return division;
	}



	public String getBar() {
		return bar;
	}



	public String getBeat() {
		return beat;
	}



	public String getTatum() {
		return tatum;
	}



	public String getBitstring() {
		return bitstring;
	}



	public String getMcm_48() {
		return mcm_48;
	}



	public String getIoiclass_rel_raw() {
		return ioiclass_rel_raw;
	}



	public String getIoiclass_abs_raw() {
		return ioiclass_abs_raw;
	}



	public String getOnset() {
		return onset;
	}



	public String getPitch_raw() {
		return pitch_raw;
	}



	public String getCdpcx_raw() {
		return cdpcx_raw;
	}



	public String getCpc_raw() {
		return cpc_raw;
	}



	public String getFuzzyint_raw() {
		return fuzzyint_raw;
	}



	public String getInt_raw() {
		return int_raw;
	}



	public String getPhrase_begin() {
		return phrase_begin;
	}



	public String getPhrase_end() {
		return phrase_end;
	}



	public String getChord() {
		return chord;
	}



	public String getLocal_scale_degree() {
		return local_scale_degree;
	}



	public String getLocal_key() {
		return local_key;
	}



	public String getChord_types_raw() {
		return chord_types_raw;
	}



	public String getPhrase_pos() {
		return phrase_pos;
	}



	public String getMLA_length() {
		return MLA_length;
	}



	public String getMLA_pos() {
		return MLA_pos;
	}



	public String getTempoclass() {
		return tempoclass;
	}



	public String getStyle() {
		return style;
	}



	public String getRhythmfeel() {
		return rhythmfeel;
	}



	public String getSignature() {
		return signature;
	}



	public String getPerformer() {
		return performer;
	}



	public String getAvgtempo() {
		return avgtempo;
	}



	@Override
	public String toString() {
        return String.format("Event{melid='%s', id='%s', event_id='%s', beat_id='%s', g_phrase_id='%s', MLA_main_type='%s', period='%s', division='%s', bar='%s', beat='%s', tatum='%s', bitstring='%s', mcm_48='%s', ioiclass_rel_raw='%s', ioiclass_abs_raw='%s', onset='%s', pitch_raw='%s', cdpcx_raw='%s', cpc_raw='%s', fuzzyint_raw='%s', int_raw='%s', phrase_begin='%s', phrase_end='%s', chord='%s', local_scale_degree='%s', local_key='%s', chord_types_raw='%s', phrase_pos='%s', MLA_length='%s', MLA_pos='%s', tempoclass='%s', style='%s', rhythmfeel='%s', signature='%s', performer='%s', avgtempo='%s'}",
                melid, id, event_id, beat_id, g_phrase_id, MLA_main_type, period, division, bar, beat, tatum, bitstring, 
                mcm_48, ioiclass_rel_raw, ioiclass_abs_raw, onset, pitch_raw, cdpcx_raw, cpc_raw, fuzzyint_raw, int_raw, 
                phrase_begin, phrase_end, chord, local_scale_degree, local_key, chord_types_raw, phrase_pos, MLA_length, 
                MLA_pos, tempoclass, style, rhythmfeel, signature, performer, avgtempo);
    }
}
