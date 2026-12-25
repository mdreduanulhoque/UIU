package comperable;

import java.util.*;

public class main {
    static void main(String[] args) {

        ArrayList<student> s = new ArrayList<>();

        student s1 = new student("Rakib", 19, 3.02);
        student s2 = new student("Raib", 59, 2.02);
        student s3 = new student("Rib", 16, 0.02);
        student s4 = new student("Rakb", 17, 1.02);
        student s5 = new student("Rb", 36, 3.22);

        s.add(s1);
        s.add(s2);
        s.add(s3);
        s.add(s4);
        s.add(s5);

        Collections.sort(s);

        Iterator<student> i = s.iterator();
        while(i.hasNext()) {
            System.out.println(i.next());
        }

        Iterator<student> i1 = s.iterator();
        while(i1.hasNext()) {
            student temp = i1.next();;
            temp.cgpa = 3.00;
        }

        i = s.iterator();
        while(i.hasNext()) {
            System.out.println(i.next());
        }
    }
}
