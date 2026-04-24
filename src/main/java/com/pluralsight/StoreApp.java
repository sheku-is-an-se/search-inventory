package com.pluralsight;

import java.io.*;
import java.util.ArrayList;

public class StoreApp {
    public static void main(String[] args) {
        ArrayList<Product> inventory = getInventory();
        System.out.println("We carry the following inventory: ");


        for (Product p : inventory) {
            System.out.printf("id: %d name: %s - price: $%.2f%n",
                    p.getId(), p.getName(), p.getPrice());
        }


    }

    public static ArrayList<Product> getInventory() {

        ArrayList<Product> inventory = new ArrayList<>();


        try {
            FileReader fileReader = new FileReader("src/main/resources/inventory.csv");
            // create a BufferedReader to manage input stream
            BufferedReader bufReader = new BufferedReader(fileReader);


            String line = bufReader.readLine();

            //line = bufReader.readLine();


            while (line != null) {
                String[] parts = line.split("\\|");

                int id = Integer.parseInt(parts[0]);
                String nameString = parts[1];
                double price = Double.parseDouble(parts[2]);

                Product newProduct;
                newProduct = new Product(id, nameString, price);


                inventory.add(newProduct);

                line = bufReader.readLine();
            }
            bufReader.close();



        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        return inventory;
    }

}




