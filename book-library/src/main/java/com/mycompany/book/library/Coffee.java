public class Coffee extends Cafe {

    private String type;
    private double price;

    public Coffee() {
    }

    public Coffee(String name, String location, String type, double price) {
        super(name, location);
        this.type = type;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}