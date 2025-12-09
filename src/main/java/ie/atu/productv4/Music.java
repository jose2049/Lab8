package ie.atu.productv4;

import java.text.NumberFormat;
import java.util.Locale;

public class Music extends Product {
    private String Artist;
    private String Label;


    public Music(){
        super();
        Artist = "";
        Label = "";
        count++;
    }

    //Setting setters and getters
    public String getArtist() {
        return Artist;
    }

    public void setArtist(String artist) {
        Artist = artist;
    }

    public String getLabel() {
        return Label;
    }

    public void setLabel(String label) {
        Label = label;
    }

    public String toString() {
        return getDescription() + " by " + Artist +  "Part of the" + Label;
    }
}
