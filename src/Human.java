public class Human {
    private String name;
    private int age;
    private boolean isHuman;
    public Human(String name, int age, boolean isHuman) {
        this.name = name;
        this.age = age;
        this.isHuman = isHuman;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public boolean isIsHuman() { return isHuman; }
    public void setIsHuman(boolean isHuman) { this.isHuman = isHuman; }
    public void info() {
        System.out.println("Im" + name);
    }
    public void walk() {
        System.out.println(name + " going for a walk");
    }
}