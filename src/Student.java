public class Student extends Person{
    private static final double stipend = 36660.00;

    private double gpa;

    public Student(){
        super();
        this.gpa = 0.0;
    }

    public Student(String name, String surname, double gpa){
        super(name, surname);
        this.gpa = gpa;
    }

    public double getGpa(double gpa){
        return gpa;
    }

    public void setGpa(double gpa){
        this.gpa = gpa;
    }

    @Override
    public double getPaymentAmount(){
        if(gpa > 2.67){
            return stipend;
        }
        return 0.0;
    }

    @Override
    public int compareTo(Person other){
        return Double.compare(getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString(){
        return "Student: " + super.toString();
    }
}
