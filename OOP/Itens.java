
public abstract class Itens{
    private int id;
    private String name;
    private double price;
    
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }

    public Itens(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    //@Override
    public abstract String displayItens();
}
