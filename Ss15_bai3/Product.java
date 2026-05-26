import exception.InvalidPriceException;

public class Product {
    private int id;
    private String name;
    private double price;

    // Constructor đầy đủ – ném Checked Exception nếu giá không hợp lệ
    public Product(int id, String name, double price) throws InvalidPriceException {
        if (price <= 0) {
            throw new InvalidPriceException(price);
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter / Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }

    public void setPrice(double price) throws InvalidPriceException {
        if (price <= 0) throw new InvalidPriceException(price);
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("| %-4d | %-28s | %15.0f VND |", id, name, price);
    }
}
