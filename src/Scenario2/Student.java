package Scenario2;
class Student {
    private String name;
    private int roll;
    private String course;
    private int[] marks = new int[3];

    public Student(String name, int roll, String course, int[] marks) {
        this.name = name;
        this.roll = roll;
        this.course = course;
        this.marks = marks;
    }

    public int getRoll() { return roll; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }

    public void display() {
        System.out.println("Roll: " + roll + " | Name: " + name +
                " | Course: " + course +
                " | Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);
    }
}
