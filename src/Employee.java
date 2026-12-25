public class Employee extends Person {
    private String position;
    private double salary;

    public Employee(){
        super();
        this.position = "";
        this.salary = 0.0;
    }

    public Employee(String name, String surname, String position, double salary){
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    public String getPosition(){
        return position;
    }

    public void setPosition(String Position){
        this.position = position;
    }

    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    public double getPaymentAmount(){
        return salary;
    }

    @Override
    public int compareTo(Person other){
        return Double.compare(getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString(){
        return "Employee: " + super.toString();
    }
}
