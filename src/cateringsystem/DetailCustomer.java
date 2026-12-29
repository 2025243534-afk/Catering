/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cateringsystem;

/**
 *
 * @author acer
 */
public class DetailCustomer {
    private final String customerID;
    private final  String Name;
    private final  String PhoneNum;
    private final String Address;

    public DetailCustomer(String customerID, String Name, String PhoneNum, String Address) {
        this.customerID = customerID;
        this.Name = Name;
        this.PhoneNum = PhoneNum;
        this.Address = Address;
    }

    public String getCustomerID() { return customerID; }
    public String getName() { return Name; }
    public String getPhoneNum() { return PhoneNum; }
    public String getAddress() { return Address; }

    
    public String toString(String CustomerID) {
        return CustomerID + ";" + Name + ";" + PhoneNum + ";" + Address;
    }
    
    
}
