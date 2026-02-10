import java.util.*;
import java.io.*;

public class InventoryManager {

    HashMap<Integer,Product> inventory=new HashMap<>();
    String filePath="data/inventory.txt";

    public void addProduct(Product p){
        if(inventory.containsKey(p.id)){
            System.out.println("Duplicate ID!");
            return;
        }
        inventory.put(p.id,p);
    }

    public void viewProducts(){
        for(Product p:inventory.values()){
            System.out.println(p);
        }
    }

    public void saveToFile() throws Exception{
        BufferedWriter bw=new BufferedWriter(new FileWriter(filePath));
        for(Product p:inventory.values()){
            bw.write(p.toString());
            bw.newLine();
        }
        bw.close();
    }

    public void loadFromFile() throws Exception{
        File f=new File(filePath);
        if(!f.exists()) return;

        BufferedReader br=new BufferedReader(new FileReader(filePath));
        String line;

        while((line=br.readLine())!=null){
            String[] parts=line.split(",");
            Product p=new Product(
                Integer.parseInt(parts[0]),
                parts[1],
                Integer.parseInt(parts[2]),
                Double.parseDouble(parts[3])
            );
            inventory.put(p.id,p);
        }
        br.close();
    }
}
