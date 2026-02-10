import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc=new Scanner(System.in);
        InventoryManager manager=new InventoryManager();

        manager.loadFromFile();

        while(true){
            System.out.println("\n1.Add 2.View 3.Save&Exit");
            int choice=sc.nextInt();

            if(choice==1){
                System.out.print("ID:");
                int id=sc.nextInt();

                System.out.print("Name:");
                String name=sc.next();

                System.out.print("Qty:");
                int qty=sc.nextInt();

                System.out.print("Price:");
                double price=sc.nextDouble();

                manager.addProduct(new Product(id,name,qty,price));
            }
            else if(choice==2){
                manager.viewProducts();
            }
            else if(choice==3){
                manager.saveToFile();
                break;
            }
        }
    }
}
