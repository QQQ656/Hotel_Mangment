/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.hotel_mangment;

import java.util.Scanner;

/**
 *
 * @author G.B
 */
public class Hotel_Mangment {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Get hotel details from user
        System.out.println("===== Hotel Setup =====");
        System.out.print("Enter number of standard rooms: ");
        int numStandard = input.nextInt();
        System.out.print("Enter standard room price: ");
        double standardPrice = input.nextDouble();
        System.out.print("Enter number of suites: ");
        int numSuites = input.nextInt();
        System.out.print("Enter suite price: ");
        double suitePrice = input.nextDouble();
        // Create hotel
        Hotel myHotel = new Hotel(numStandard, standardPrice, numSuites, suitePrice);
        System.out.println("\nHotel created successfully!");
        System.out.println("Standard Room: " + numStandard + "\nRoom Price: " + standardPrice + "$");
        System.out.println("Suites : " + numSuites + "\nSuites Price : " + suitePrice + " $");
        System.out.println("\nHotel created successfully!");
        int mainChoice;
        do {
            System.out.println("\n===== Hotel System =====");
            System.out.println("1. Manager Section");
            System.out.println("2. Customer Section");
            System.out.println("3. Customer Section For Sign in ");
            System.out.println("0. Exit");
            System.out.print("Choose section: ");
            mainChoice = input.nextInt();
            input.nextLine();
            switch (mainChoice) {
                case 1:
                    System.out.println("Enter admin_user : ");
                    String admin_user = input.nextLine();//Manager
                    System.out.println("Enter admin_Psswerd : ");
                    int passwred = input.nextInt();//765490
                    if ("Manager".equals(admin_user) && passwred == 765490) {
                        // 
                        System.out.println("Welcome Mr Manager ..!");
                        // Manager Section
                        int managerChoice;
                        do {
                            System.out.println("\n----- Manager Section -----");
                            System.out.println("1. Show all rooms status and Suites");
                            System.out.println("2. Show total earnings");
                            System.out.println("3. Show Hotel System Notification");
                            System.out.println("0. Back to Main Menu");
                            System.out.print("Choose option: ");
                            managerChoice = input.nextInt();
                            input.nextLine();
                            switch (managerChoice) {
                                case 1:
                                    myHotel.showRoomsStatus();
                                    break;
                                case 2:
                                    System.out.println("Total earnings: " + myHotel.getTotalEarnings() + " $");
                                    break;
                                case 3:
                                    System.out.println("System Notification : ");
                                    myHotel.check_hotel_capacity();
                                    myHotel.low_availability_Alert();
                                    break;
                                case 0:
                                    System.out.println("Returning to Main Menu...");
                                    break;
                                default:
                                    System.out.println("Invalid choice");
                            }
                        } while (managerChoice != 0);
                        break;
                    } else {
                        System.out.println("Invalied user name or password ..!");
                    }
                    break;
                case 2:
                    System.out.println("Enter user name : ");
                    String custmer_name = input.nextLine();//Custmer
                    System.out.println("Enter password_custmer : ");
                    int password_custmer = input.nextInt();//442345
                    if ("Custmer".equals(custmer_name) && password_custmer == 442345) {
                        System.out.println("Welcom You : ");
                        // Customer Section
                        int customerChoice;
                        do {
                            System.out.println("\n----- Customer Section -----");
                            System.out.println("1. Show available rooms and Suites");
                            System.out.println("2. Search booking by customer name");
                            System.out.println("3. show information custmer by room number");
                            System.out.println("0. Back to Main Menu");
                            System.out.print("Choose option: ");
                            customerChoice = input.nextInt();
                            input.nextLine();
                            switch (customerChoice) {
                                case 1:
                                    myHotel.showRoomsStatus();
                                    break;
                                case 2:
                                    System.out.print("Enter customer name to search: ");
                                    String searchName = input.nextLine();
                                    myHotel.printCustmerBookningRoom(searchName);
                                    break;
                                case 3:
                                    System.out.print("Enter room number: ");
                                    int roomNum = input.nextInt();
                                    myHotel.showRoomState(roomNum);
                                    break;
                                case 0:
                                    System.out.println("Returning to Main Menu...");
                                    break;
                                default:
                                    System.out.println("Invalid choice");
                            }
                        } while (customerChoice != 0);
                        break;
                    } else {
                        System.out.println("Invalied user name or password ..!");
                    }
                    break;
                case 3:
                    int customerChoice2;
                    do {
                        System.out.println("\n----- Customer Section  For Sign In -----");
                        System.out.println("1. Book a standard room");
                        System.out.println("2. Book a suite");
                        System.out.println("0. Back To Main Menu ");
                        customerChoice2 = input.nextInt();
                        input.nextLine();
                        switch (customerChoice2) {
                            case 1:
                                System.out.print("Enter customer name: ");
                                String name1 = input.nextLine();
                                System.out.print("Enter phone number: ");
                                String phone1 = input.nextLine();
                                myHotel.bookStandardRoom(name1, phone1);
                                break;
                            case 2:
                                System.out.print("Enter customer name: ");
                                String name2 = input.nextLine();
                                System.out.print("Enter phone number: ");
                                String phone2 = input.nextLine();
                                myHotel.bookSuiteRoom(name2, phone2);
                                break;
                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice");
                        }
                    } while (customerChoice2 != 0);
                    break;
                case 0:
                    System.out.println("===============================================================");
                    System.out.println("=========Thank you for using the system. Goodbye!============");
                    System.out.println("=============================================================");
                    System.out.println("---------Created by : Abdalmlek Marwan Mahywer..!------------");
                    System.out.println("=============================================================");
                    break;
                default:
                    System.out.println("Invalid choice, please try again");
            }
        } while (mainChoice != 0);
    }
}
