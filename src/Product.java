import java.util.Objects;
public class Product {
    String name;
    String description;
    String ID;
    double cost;

    public Product(String name, String description, String ID, double cost) {
        this.cost = cost;
        this.ID = ID;
        this.description = description;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String toCSV(){
        return name + ", " + description + ", " + ID + ", " + cost;
    }
    public String toString() {
        return name + " " + description + " " + ID + " " + cost;
    }

    public String toXML(){
        return "<Product>" +
                "<ID>" + ID + "</ID>" +
                "<name>" + name + "</name>" +
                "<description>" + description + "</description>" +
                "<cost>" + cost + "</cost>" +
                "</Product>";
    }

    public String toJSON(){
        return "{" + "\"ID\":" + ID + "\"name\":" + name + "\"description\":" + description + "\"cost\":" + cost + "}";
    }

    public boolean equals(Object o){
        if(o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return cost == product.cost && Objects.equals(ID, product.ID) && Objects.equals(name, product.name) && Objects.equals(description, product.description);
    }
}
