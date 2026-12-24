package workshop6;

public class main {

}

class Students{
	int marks;
	String name;
	String module;
}

class marks{
	Students s = new Students();
	public void calMarks() {
		System.out.println("Marks is: "+s.marks);
	}
}