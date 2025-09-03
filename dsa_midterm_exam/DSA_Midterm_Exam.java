/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author Nepomuceno.
 */
public class DSA_Midterm_Exam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        IphonesModel model1 = new IphonesModel("Iphone6", "pink", 5000, 32);
        IphonesModel model2 = new IphonesModel("Iphone7", "silver", 7000, 64);
        IphonesModel model3 = new IphonesModel("IphoneXR", "red", 10000, 128);
        IphonesModel model4 = new IphonesModel("Iphone11", "black", 15000, 256);
        
        IphonesModel[] IphonesModel = new IphonesModel[10];

        Array list = new Array(IphonesModel);
        list.addElement(model1);
        list.addElement(model2);
        list.addElement(model3);
        list.addElement(model4);
        
        System.out.println("List of IphonesModel:");
        list.showElement();
        
        list.addElementAfter(model4, 1);
        System.out.println("Updated list of IphonesModel");
        list.showElement();
        
        list.deleteElementAt(1);
        System.out.println("Update list");
        list.showElement();
    }
    
}
