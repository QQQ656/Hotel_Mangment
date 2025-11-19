/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hotel_mangment;

/**
 *
 * @author G.B
 */
public class Hotel {

    private StandardRooms[] standardRooms;
    private suiteRooms[] suiteRooms;
    private double totalEarnings;

    public Hotel(int numStandard, double standardPrice, int numSuites, double suitePrice) {
        // creat rooms and suites
        standardRooms = new StandardRooms[numStandard];
        suiteRooms = new suiteRooms[numSuites];

        // initialization rooms
        for (int i = 0; i < numStandard; i++) {
            standardRooms[i] = new StandardRooms(i + 1, true, standardPrice);
        }

        // initialization suites
        for (int i = 0; i < numSuites; i++) {
            suiteRooms[i] = new suiteRooms(i + 1, true, suitePrice);
        }

        totalEarnings = 0;
    }

    // serch for room number and return the number if dont found return -1
    public int findAvailableStandardRoom() {
        for (int i = 0; i < standardRooms.length; i++) {
            if (standardRooms[i].isAvailable()) {
                return standardRooms[i].getRoomNumber();
            }
        }
        return -1;
    }

    // serch for suite number and return the number if dont found return -1
    public int findAvailableSuiteRoom() {
        for (int i = 0; i < suiteRooms.length; i++) {
            if (suiteRooms[i].isAvailable()) {
                return suiteRooms[i].getRoomNumber();
            }
        }
        return -1;
    }

    // booking room
    public boolean bookStandardRoom(String customerName, String phoneNumber) {
        int roomNum = findAvailableStandardRoom();
        if (roomNum == -1) {

            System.out.println("================================");
            System.out.println("Soory ther is not room Available");
            System.out.println("================================");
            return false;
        }

        for (StandardRooms r : standardRooms) {
            if (r.getRoomNumber() == roomNum) {
                r.setAvailable(false);
                r.setCustomerInfo(customerName, phoneNumber);
                totalEarnings += r.getPrice();
                //System.out.println("The Room Has Ben Bocked :" + roomNum + " <-> For Custmer " + customerName);
                // call Notification function after booking
                bookingNotification("Standred Room ", roomNum, customerName);
                check_hotel_capacity();
                low_availability_Alert();
                break;
            }
        }
        return true;
    }

    // booking suite
    public boolean bookSuiteRoom(String customerName, String phoneNumber) {
        int suiteNum = findAvailableSuiteRoom();
        if (suiteNum == -1) {
            System.out.println("==================================");
            System.out.println("Soory ther is not Suites Available");
            System.out.println("==================================");
            return false;
        }

        for (suiteRooms s : suiteRooms) {
            if (s.getRoomNumber() == suiteNum) {
                s.setAvailable(false);
                s.setCustomerInfo(customerName, phoneNumber);
                totalEarnings += s.getPrice();
                // System.out.println(" The Suites Has Ben Bocked :" + suiteNum + " <-> For Custmer  " + customerName);
                // call Notification function after booking
                bookingNotification(" Suite ", suiteNum, customerName);
                check_hotel_capacity();
                low_availability_Alert();
                break;
            }
        }
        return true;
    }

    // Show Total Earnings
    public double getTotalEarnings() {
        return totalEarnings;
    }

    // Show How Rooms Status
    public void showRoomsStatus() {
        System.out.println("\n=== Normal Room ===");
        for (StandardRooms r : standardRooms) {
            System.out.println("Room Number" + r.getRoomNumber() + " Available || Not Available :  " + r.isAvailable());
        }

        System.out.println("\n=== Suite ===");
        for (suiteRooms s : suiteRooms) {
            System.out.println("Suite Number" + s.getRoomNumber() + " Available || Not Available : " + s.isAvailable());
        }
    }

    // show information custmer by room number
    public void showRoomState(int numRoom) {
        for (int i = 0; i < standardRooms.length; i++) {
            if (standardRooms[i].getRoomNumber() == numRoom) {
                System.out.println("Custmer Name : " + standardRooms[i].getCustomerName() + "\nCustmer Phone NUmber : " + standardRooms[i].getCustomerPhone());
                break;
            } else {
                System.out.println("The room is not bocked");
            }
        }

    }

    //  search foor booking by custmer name in rooms or suites
    public void printCustmerBookningRoom(String custmerName) {
        for (StandardRooms r : standardRooms) {
            if (!r.isAvailable() && custmerName.equals(r.getCustomerName())) {
                System.out.println("Custmer : " + custmerName + "\nRoom Number : " + r.getRoomNumber());
                break;
            }
        }

        for (suiteRooms s : suiteRooms) {
            if (!s.isAvailable() && custmerName.equals(s.getCustomerName())) {
                System.out.println("Custmer : " + custmerName + "\nSuite Number : " + s.getRoomNumber());
                break;
            }
        }
    }

    // check hotel capacity 
    //مابيدخل على الدالة الى ان تنتهي عدد الغرف والاجنحه
    public void check_hotel_capacity() {
        int totalRoom = standardRooms.length;
        int totalSuites = suiteRooms.length;
        int occupieRooms = 0;
        int occupieSuites = 0;
        for (StandardRooms room : standardRooms) {
            if (!room.isAvailable()) {
                occupieRooms++;
            }
        }
        for (suiteRooms suite : suiteRooms) {
            if (!suite.isAvailable()) {
                occupieSuites++;
            }
        }
        if (occupieRooms == totalRoom) {
            System.out.println("---------------------------");
            System.out.println("Hotel is completely Full..!");
            System.out.println("All  Rooms are currently oocupied..!");
        }
        if (occupieSuites == totalSuites) {
            //System.out.println("Hotel is completely Full..!");
            System.out.println("All Suites are currently oocupied..!");
        }

    }

    // alret for low room and suite availability
    public void low_availability_Alert() {
        int availabilStandred = 0;//5-4-3-2
        int availabilSuite = 0;
        for (StandardRooms room : standardRooms) {
            if (room.isAvailable()) {
                availabilStandred++;
            }

        }
        for (suiteRooms suite : suiteRooms) {
            if (suite.isAvailable()) {
                availabilSuite++;
            }

        }
        if (availabilStandred <= 2) {
            System.out.println("==============================");
            System.out.println("Standred rooms almost solde..!");
            System.out.println("Only Have : [" + availabilStandred + "] Standred rooms left");
            System.out.println("==============================");

        }
        if (availabilSuite <= 2) {
            System.out.println("Suites almost solde..!");
            System.out.println("Only Have : [" + availabilSuite + "] Suites left");
            System.out.println("==============================");

        }
    }

    // Notification whene adding new Booking
    // اول مايتم الحجز على طوول بعرض معلوماته على الشاشه 
    public void bookingNotification(String roomType, int roomNumber, String custmerName) {
        System.out.println("========================");
        System.out.println("New Booking Notification :");
        System.out.println("Boked :" + roomType + "\nNumber :" + roomNumber);
        System.out.println("For Custmer : " + custmerName);

    }

}
