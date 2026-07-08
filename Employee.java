class Employee{
    private int id;
    private String name;
    private double salary;

    public void setId(int id) {
        this.id = id;
    }

     public int getId() {
        return id;
    }   

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setId(101);
        employee.setName("Sam");
        employee.setSalary(50000.0);

        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee Name: " + employee.getName());
        System.out.println("Employee Salary: " + employee.getSalary());
    }
}


