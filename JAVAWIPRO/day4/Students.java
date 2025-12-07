public class Students {
	int age;
	String name;
	int grade;

	Students(String name, int age, int grade) {
		this.name = name;
		this.age = age;
		this.grade = grade;
	}

	void info() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Grade: " + grade);

	}

	public static void main(String[] args) {
		Students s1 = new Students("Sachin", 25, 90);
		s1.info();
		Students s2 = new Students("Swati", 25, 99);
		s2.info();
	}
}