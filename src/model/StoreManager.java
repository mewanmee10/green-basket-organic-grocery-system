/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class StoreManager extends User {

    public StoreManager(String username, String password) {
        super(username, password);
    }

    @Override
    public String getRole() {
        return "Store Manager";
    }
}