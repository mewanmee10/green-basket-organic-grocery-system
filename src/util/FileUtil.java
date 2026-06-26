/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import model.Product;
import model.User;
import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    private static final String FILE_NAME = "products.dat";
    private static final String USERS_FILE_NAME = "users.dat";

    public static void saveProducts(ArrayList<Product> products) {
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(products);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Product> loadProducts() {
        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Product>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void saveUsers(ArrayList<User> users) {
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(USERS_FILE_NAME))) {
            oos.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<User> loadUsers() {
        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(USERS_FILE_NAME))) {
            return (ArrayList<User>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
