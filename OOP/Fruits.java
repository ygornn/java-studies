public class Fruits extends Itens {
    private String type;

    public String getType(){
        return type;
    }

    public Fruits(int id, String name, double price, String type){
        super(id, name, price);
        this.type = type;
    }

    public String displayItens(){
        return "ID: " + this.getId() + ", Name: " + this.getName() + ", Price: " + this.getPrice() + ", Type: "+ this.getType();
    }

}
