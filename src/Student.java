public class Student extends Human {
    private String uni;
    private float gpa;
    public Student(String name, int age, boolean isHuman, String uni, float gpa) {
        super(name, age, isHuman);
        this.uni = uni;
        this.gpa = gpa;
    }
    public String getUni() { return uni; }
    public void setUni(String uni) { this.uni = uni; }
    public float getGpa() { return gpa; }
    public void setGpa(float gpa) { this.gpa = gpa; }
    @Override
    public void walk() {
        System.out.println(getName() + " goes to university" + uni);
    }
}