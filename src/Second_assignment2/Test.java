package Second_assignment2;

public class Test {
    public static void main(String[] args) {

        Student st1 = new Student("Ahmed", 28, 3.5);
        Student st2 = new Student("Omar",122,3.4);

        st1.disPlyInfo();
        st1.study();

        System.out.println();

        st2.disPlyInfo();
        st2.study();

        System.out.println();

        st1.setGpa(2.8);
        st2.setGpa(3);

        System.out.println("Updated GPA for Ahmed: "+ st1.getGpa());
        System.out.println("Updated GPA for Ahmed: "+ st2.getGpa());

    }
}
