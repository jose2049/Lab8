package ie.atu.productv4;

import java.text.NumberFormat;
import java.util.Locale;

public class TV extends Product {
    private float ScreenSize;
    private String Manufacturer;

    //Inherit the values from product and add 2 new fields
    public TV(){
        super();
        ScreenSize = 0;
        Manufacturer = "";
        count++;
    }

    //Getters and Setters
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

    public String toString() {
        return getDescription() + " by " + Manufacturer  + "\nScreen size is " + getScreenSize();
    }
}
