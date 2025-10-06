package MiniCarManagerApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CarManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String > cars = new ArrayList<>();

        int choice;

        do {
            //show menu
            System.out.println("\n===== Car manager menu ====");
            System.out.println("1. Add car");
            System.out.println("1. Remove car");
            System.out.println("3. Update car");
            System.out.println("4. Show all cars");
            System.out.println("5. Show size of List");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            choice = scanner.nextInt();
            scanner.nextLine();//consume new line

            switch (choice){
                case 1:
                    System.out.println("Enter car name to add:");
                    String carName = scanner.nextLine();
                    cars.add(carName);
                    System.out.println(carName + " Added successfully");
                    break;

                case 2:
                    System.out.println("Enter car name to remove:");
                    String removeCar = scanner.nextLine();
                   if (cars.remove(removeCar)){
                       System.out.println(removeCar + " Removed successfully!");
                   }else {
                       System.out.println(removeCar + " not found in the list!");
                   }
                   break;

                case 3:
                    System.out.println("Enter car name to update:");
                    String oldCar = scanner.nextLine();
                    if (cars.contains(oldCar)) {
                        System.out.println("Enter  new car name");
                        String newCar = scanner.nextLine();

                        //find where it is
                        int index = cars.indexOf(oldCar);

                        //replace it
                         cars.set(index, newCar);
                        System.out.println( oldCar + " Updated successfully to " + newCar);
                    }else {
                        System.out.println(oldCar + " not found iin the list!");
                    }
                    break;

                case 4:
                    System.out.println("\nCurrent list of cars:");
                    if (cars.isEmpty()){
                        System.out.println("no car found in the list");
                    }else {
                        //for each loop
                       /* for (String i : cars){
                            System.out.println(i + 1);
                        }*/

                        //normal loop
                        for (int i = 0; i<cars.size(); i++){
                            System.out.println((i + 1) + "." + cars.get(i));
                        }

                    }
                    break;
                case 5:
                    System.out.println("The size of the car list is " + cars.size());
                    break;

                case 6:
                    System.out.println("Exiting.....Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again!");
            }

        }while (choice != 6);
        scanner.close();

        Collections.sort(cars);
    }
}
