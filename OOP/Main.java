public class Main {
    public void main(String[] output){
       //Itens i = new Itens(1, "Maçã", 10.99);
       Fruits fruits = new Fruits(0, "Ygor", 10.99, "pink");
       Bakery bakery = new Bakery(0, "Bread", 2.99, "Sourdough", 5);

       System.out.println(fruits.displayItens());
        System.out.println(bakery.displayItens());
    }
}

