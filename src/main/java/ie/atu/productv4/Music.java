package ie.atu.productv4;

import ie.atu.productv3.Product;

import java.text.NumberFormat;
import java.util.Locale;

public class Music extends Product {
    private double Price;
    private String Description;
    private String Code;
    private String Artist;
    private String Label;
    protected static int count = 0;


    public Music(){
        Price = 0.0;
        Description = "";
        Code = "";
        Artist = "";
        Label = "";
        count++;
    }

    //Setting setters and getters
    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getCode() {
        return Code;
    }

    public void setCode(String code) {
        Code = code;
    }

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

    public String getPriceFormatted() {
        Locale cLocale = new Locale.Builder().setLanguage("en").setRegion("GR").build();
        NumberFormat currency = NumberFormat.getCurrencyInstance(cLocale);
        return currency.format(Price);
    }

    public String toString() {
        return Description + " by " + Artist + "Pink Floyd \n Part of the Columbia group";
    }

    public static int getCount() {
        return count;
    }
}
