/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hotel_mangment;

/**
 *
 * @author G.B
 */
public abstract class Rooms {

    private int roomNumber;
    private boolean isAvailable;
    private String customerName;   // custmer name
    private String customerPhone;  // number of custmer

    public Rooms(int _roomNumber, boolean _isAvailable) {
        this.roomNumber = _roomNumber;
        this.isAvailable = _isAvailable;
        this.customerName = null;
        this.customerPhone = null;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean _available) {
        this.isAvailable = _available;
    }

    // === info of custmer ===
    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerInfo(String name, String phone) {
        this.customerName = name;
        this.customerPhone = phone;
    }

    // clean information custmer whene delet booking
    public void clearCustomerInfo() {
        this.customerName = null;
        this.customerPhone = null;
    }

    // دالة مجردة للسعر
    public abstract double getPrice();
}

// ============================
// rooms
// ============================
class StandardRooms extends Rooms {

    private static double price;

    public StandardRooms(int _roomNumber, boolean _isAvailable, double _price) {
        super(_roomNumber, _isAvailable);
        price = _price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public static void setPrice(double _newPrice) {
        price = _newPrice;
    }
}

// ============================
// suites
// ============================
class suiteRooms extends Rooms {

    private static double price;

    public suiteRooms(int _roomNumber, boolean _isAvailable, double _price) {
        super(_roomNumber, _isAvailable);
        price = _price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public static void setPrice(double _newPrice) {
        price = _newPrice;
    }

}
