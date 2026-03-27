package StaffManagement;

public class Staff {

    //defind Attribute
    private String name;
    private int id;
    private double salary;
    private String gender;
    private String role;

    //Constructor with parameter
    public Staff(String name, int id, double salary, String gender, String role){
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.gender = gender;
        this.role = role;
    }

    //Getter and setter name
    public String getName(){
        return name;
    }
    public void SetName(String name){
        this.name = name;
    }

    //Getter and setter ID
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    //Getter and setter Salary
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }

    //Getter and setter Gender
    public String getGender(){
        return gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }

    public String getRole(){return role;}
    public void setRole(String role){this.role = role;}

//    Display Student info
    public void staff_info() {
//        System.out.printf("%-10s %-10s %-10s %-10s\n", "ID", "Name", "Salary","Gender");
        System.out.printf("%-10d %-10s %-10s %-10s %-10s\n",id, name,salary+"$", gender.toUpperCase(),role.toUpperCase());
//        System.out.println("ID: " + id +
//                ", Name: " + name +
//                ", Salary: " + salary+"$" +
//                ", Gender: " + gender);

    }
}
