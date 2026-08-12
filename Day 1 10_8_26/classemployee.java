class Employee{
    int empid;
    String name;
    int salary;

    Employee(int empid, String name, int salary){
        this.empid = empid;
        this.name = name;
        this.salary = salary;
    }

    void address(String address){
        System.out.println("Employee Address: " + address);
    }

}
class main{
    public static void main(String[] args) {
        Employee emp1 = new Employee(101, "Ichigo", 50000);
        Employee emp2 = new Employee(102, "Rukia", 60000);
        Employee[] employees = {emp1, emp2};
    }
}