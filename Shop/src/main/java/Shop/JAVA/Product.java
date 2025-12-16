package Shop.JAVA;

public class Product {
    protected String name;
    protected String description;
    protected double price;
    protected int barcode;
    protected int id;
    public Product(String name,String description,double price,int barcode){
        this.name=name;
        this.description=description;
        this.price=price;
        this.barcode=barcode;
    }


    public Product(int id ,String name,String description,double price,int barcode){
        this.name=name;
        this.description=description;
        this.price=price;
        this.barcode=barcode;
        this.id=id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getBarcode() {
        return barcode;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }
}
