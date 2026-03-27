package StaffManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Manager manager = new Manager();

        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.println("Staff Management System");
            System.out.println("======================");
            System.out.println("1. Add Staff");
            System.out.println("2. Display Staff");
            System.out.println("3. Delete Staff");
            System.out.println("4. Update Staff");
            System.out.println("5. Search Staff");
            System.out.println("6. Exit");
            System.out.println("=====================");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice){
                case 1:
                    Scanner scanner = new Scanner(System.in);
                    System.out.println("1. Add One Staff ");
                    System.out.println("2. Add Multiple Staff ");
                    System.out.print("Choose Option: ");
                    int addChoice = scanner.nextInt();
                    scanner.nextLine();
                    if (addChoice ==1){
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter Gender: ");
                        String gender = sc.nextLine();

                        System.out.print("Enter Role: ");
                        String role = sc.nextLine();
                        manager.addStaff(new Staff(name,id,salary, gender,role));
                        System.out.println("Add successfully...");
                        break;
                    }
                    if (addChoice ==2){
                        System.out.print("How many Staff do you want to add: ");
                        int addstaff = scanner.nextInt();
                        for (int i=1; i<=addstaff; i++){
                            int n =i;
                            System.out.println("Staff: "+ n);

                            System.out.print("Enter ID: ");
                            int id = Integer.parseInt(sc.nextLine());

                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Salary: ");
                            double salary = Double.parseDouble(sc.nextLine());

                            System.out.print("Enter Gender: ");
                            String gender = sc.nextLine();

                            System.out.print("Enter Role: ");
                            String role = sc.nextLine();
                            manager.addStaff(new Staff(name,id,salary, gender,role));

                        }
                        System.out.println("Add successfully...");
                    }
                    break;
                    //Display data to console ===========================================
                case 2:
                    manager.loadDataFromFile();
                    manager.display_info();
                    break;
                case 3:
                    System.out.print("Enter ID to delete: ");
                        int deleteId = Integer.parseInt(sc.nextLine());
                        System.out.print("Are you sure you want to delete this staff? (yes/no): ");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("yes")){
                            manager.deleteStaff(deleteId);
                            System.out.println("Staff ID: " + deleteId + " has been Deleted!...");
                            break;
                        }
                        if (confirm.equalsIgnoreCase("no")){
                            System.out.println("Deleted Cancel....");
                        }
                    break;
                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new Salary: ");
                    double newSalary = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter new Gender: ");
                    String newGender = sc.nextLine();

                    System.out.print("Enter new Role: ");
                    String newRole = sc.nextLine();
                    manager.updateStaff(updateId, newName, newSalary, newGender,newRole);
                    break;
                case 5:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    manager.searchStaff(searchName);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

    }
}
