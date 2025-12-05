package ie.atu.productv4;

import ie.atu.productv3.Product;

import java.text.NumberFormat;
import java.util.Locale;

public class TV extends Product {
    private double Price;
    private String Description;
    private String Code;
    private float ScreenSize;
    private String Manufacturer;
    protected static int count = 0;

    public TV(){
        Price = 0;
        Description = "";
        Code = "";
        ScreenSize = 0;
        Manufacturer = "";
        count++;
    }

    @Override
    public double getPrice() {
        return Price;
    }

    @Override
    public void setPrice(double price) {
        Price = price;
    }

    @Override
    public String getDescription() {
        return Description;
    }

    @Override
    public void setDescription(String description) {
        Description = description;
    }

    @Override
    public String getCode() {
        return Code;
    }

    @Override
    public void setCode(String code) {
        Code = code;
    }

    public float getScreenSize() {
        return ScreenSize;
    }

    public void setScreenSize(float screenSize) {
        ScreenSize = screenSize;
    }

    public String getManufacturer() {
        return Manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        Manufacturer = manufacturer;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        TV.count = count;
    }

    public String getPriceFormatted() {
        Locale cLocale = new Locale.Builder().setLanguage("en").setRegion("GR").build();
        NumberFormat currency = NumberFormat.getCurrencyInstance(cLocale);
        return currency.format(Price);
    }

    public String toString() {
        return Description + " by " + Manufacturer + "SONY";
    }

}
