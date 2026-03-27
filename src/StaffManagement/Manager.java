package StaffManagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Manager {
    private ArrayList<Staff> staffs = new ArrayList<>();
    private String FILE_NAME = "staff_information";

    //    Save data to file
    public void saveTofile(){
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(FILE_NAME))){
            for (Staff staff : staffs){
                writer.write(staff.getId() + "," + staff.getName() + "," + staff.getSalary() + "," + staff.getGender() + "," + staff.getRole());
                writer.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error save data to file" + e.getMessage());
        }
    }
//    Load data from file
    public void loadDataFromFile(){
        staffs.clear(); // Clear existing data to prevent duplicates
        try(BufferedReader reader = new BufferedReader(new java.io.FileReader(FILE_NAME))){
            for (String line = reader.readLine(); line != null; line = reader.readLine()){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double salary = Double.parseDouble(data[2]);
                String gender = data[3];
                String role = data[4];
//                System.out.printf("%-10s %-10s %-10s %-10s\n", "ID", "Name", "Salary","Gender");
                staffs.add(new Staff(name, id, salary , gender,role));
            }
        } catch (Exception e) {
            System.out.println("Error load data from file" + e.getMessage());
        }
    }

    //    Add Staff
    public void addStaff(Staff staff){
        staffs.add(staff);
        saveTofile();
    }
    //Delete Staff
    public void deleteStaff( int id){
        staffs.removeIf(staff -> staff.getId() == id);
        saveTofile();
    }

    //update Staff Data
    public void updateStaff(int id, String name, double salary, String gender, String role){
        for (Staff staff : staffs){
            if (staff.getId() == id){
                staff.SetName(name);
                staff.setSalary(salary);
                staff.setGender(gender);
                staff.setRole(role);
            }
        }
        saveTofile();
    }
    public void display_info(){
        Collections.sort(staffs, Comparator.comparing(Staff::getId));
        for (Staff staff : staffs){

            staff.staff_info();
        }
    }
    // Search Staff by name
    public void searchStaff(String name){
        boolean found = false;
        for (Staff staff : staffs){
            if (staff.getName().toLowerCase().contains(name.toLowerCase())){
                staff.staff_info();
                found = true;
            }
        }
        if (!found){
            System.out.println("No staff found with name containing: " + name);
        }
    }
}
