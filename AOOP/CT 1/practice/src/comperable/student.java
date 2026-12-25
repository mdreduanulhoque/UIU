package comperable;

public class student implements Comparable<student>{
    String name;
    int age;
    double cgpa;

    public student(String name, int age, double cgpa) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
    }

    public String toString() {
        return "Name: " + name + " Age: " + age + " CGPA: " + cgpa;
    }

    @Override
    public int compareTo(student o) {
        if(this.age > o.age) return 1;
        else if(this.age < o.age) return -1;
        else return 0;
    }
}
