package ie.atu.productv4;

import ie.atu.productv3.Book;
import ie.atu.productv3.Product;
import ie.atu.productv3.Software;

public class ProductDB {

    //  public static Book or Software getProduct(String productCode) {
    // In a more realistic application, this code would get the data for the product from a file or database
    // For now, this code just uses if/else statements to return the correct product data

    //We need all the book and software objects, but what kind of object do we return?
    //}

    public static Product getProduct(String productCode){
        ie.atu.productv3.Software mySoftware = null;
        Product myProduct = null;
        ie.atu.productv3.Book myBook = null;
        Music myMusic = null;
        TV myTV = null;
        if (productCode.equalsIgnoreCase("java")) {
            myBook = new ie.atu.productv3.Book();
            myBook.setCode(productCode);
            myBook.setDescription("ATU Java Programming");
            myBook.setPrice(57.50);
            myBook.setAuthor("Joe Brown");
            myProduct = myBook;
        }
        else if (productCode.equalsIgnoreCase("jsp")) {
            myBook = new ie.atu.productv3.Book();
            myBook.setCode(productCode);
            myBook.setDescription("Java Servlets and JSP");
            myBook.setPrice(57.50);
            myBook.setAuthor("Mike White");
            myProduct = myBook;
        }
        else if (productCode.equalsIgnoreCase("mysql")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("Lennon's MySQL");
            myBook.setPrice(54.50);
            myBook.setAuthor("Jim Lennon");
            myProduct = myBook;
        }
        else if (productCode.equalsIgnoreCase("studios")) {
            mySoftware = new ie.atu.productv3.Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Visual Studios");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Microsoft 1.1");
            myProduct = mySoftware;
        }
        else if (productCode.equalsIgnoreCase("eclipse")) {
            mySoftware = new ie.atu.productv3.Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Build Java apps");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Eclipse Neon");
            myProduct = mySoftware;
        }
        else if (productCode.equalsIgnoreCase("oracle")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Latest MySQL");
            mySoftware.setPrice(54.50);
            mySoftware.setVersion("Oracle 3.0");
            myProduct = mySoftware;
        }
        else if (productCode.equalsIgnoreCase("PINK")) {
           myMusic = new Music();
           myMusic.setCode(productCode);
           myMusic.setDescription("Wish you were there");
           myMusic.setPrice(8.00);
           myProduct = myMusic;

        }
        else if (productCode.equalsIgnoreCase("kdl43")) {
            myTV = new TV();
            myTV.setCode(productCode);
            myTV.setDescription("KDL 43");
            myTV.setPrice(819.00);
            myProduct = myTV;
        }
        return myProduct;
    }
}


