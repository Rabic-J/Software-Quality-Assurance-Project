package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LibrarySystem system = new LibrarySystem();
        Catalogue catalogue = system.catalogue;
        system.active_user = system.users.getUser(0);
        User user = system.active_user;
        Book book;
        int index;
        boolean bool;

        while(true){
            display(system.mainMenu());
            index = inputIndex(2);
            if(index == 0){
                while(true){
                    display(system.borrowBookMenu());
                    index = inputIndex(system.catalogue.getCatalogueSize()-1);
                    book = system.catalogue.getBook(index);
                    display(system.selectedBookConfirmation(book));
                    bool = inputYesNo();
                    if(bool){
                        if(user.borrowBook(book)) break;
                        else{
                            // if user has book
                            // else if user has hold
                            // offer hold
                            display(system.holdOffer(book));
                            bool = inputYesNo();
                            if(bool) user.placeHold(book);
                            else break;
                        }
                    }
                }

            }else if(index==1){

            }else{
                break;
            }
        }
    }
    public static void display(String s){
        System.out.println("-----------------------------------------------------------------------------------");
        System.out.println(s);
    }

    public static boolean inputYesNo(){
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.print("Input (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("y")) return true;
            else if (input.equals("n")) return false;
        }
    }

    public static int inputIndex(int range){
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Input (0 - " + range + "): ");
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                if (input >= 0 && input <= range) {
                    return input;
                }
            } else {
                scanner.next(); // Clear invalid input
            }
        }
    }

    public static void inputAnything(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input (anything): ");
        String input = scanner.nextLine();
    }

}