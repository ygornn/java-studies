public class Bakery extends Itens {
    private String bakeryType;
    private int quantity;

    public String getBakeryType(){
        return bakeryType;
    }

    public int getQuantity(){
        return quantity;
    }

    public Bakery(int id, String name, double price, String bakeryType, int quantity){
        super(id, name, price);
        this.bakeryType = bakeryType;
        this.quantity = quantity;
    }

    public String displayItens(){
        return "ID: " + this.getId() + ", Name: " + this.getName() + ", Price: " + this.getPrice() + 
        ", Bakery Type: "+ this.getBakeryType() + ", Quantity: " + this.getQuantity();
    }
}