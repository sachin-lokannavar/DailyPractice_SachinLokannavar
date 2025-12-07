public class marks {

    private int marks;

    public void setmarks(int m) {
        marks = m;
    }

    public int getmarks() {
        return marks;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setMarks(90);
        System.out.println("Marks: " + s1.getMarks());
    }
}