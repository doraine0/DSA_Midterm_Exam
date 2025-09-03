/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class IphonesModel {

    public String model;
    public String color;
    public int price;
    public int storage;

    public IphonesModel(String model, String color, int price, int storage) {
        this.model = model;
        this.color = color;
        this.price = price;
        this.storage = storage;
   }
        
        public IphonesModel() {
        }
        
    /**
     *
     * @return
     */
    @Override
       public String toString(){
        String info = String.format(
                "MODEL: %-15s  COLOR: %-15s \t PRICE: %.2f STORAGE: %.2f",
                model, color, price, storage
        );
        return info; 
    }        
  }

           