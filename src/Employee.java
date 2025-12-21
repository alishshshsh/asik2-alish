public class Employee extends Human {
    private String job;
    private float pay;
    public static String status = "Working";
    public Employee(String name, int age, boolean isHuman, String job, float pay) {
        super(name, age, isHuman);
        this.job = job;
        this.pay = pay;
    }
    public String getJob() { return job; }
    public void setJob(String job) { this.job = job; }
    public float getSalary() { return pay; }
    public void setSalary(float salary) { this.pay = pay; }
    @Override
    public void walk() {
        System.out.println(getName() + " goes to" + job);
    }
}