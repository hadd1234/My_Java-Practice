public class Student 
{
	int rno=0, marks=0;
	String name="";
	
	void display ()
	{
		System.out.println("Roll number is: "+rno);
		System.out.println("Marks are: "+marks);
		System.out.println("Name is: "+name);
	}

	public static void main(String[] args) {
		Student S = new Student();
		Student B = new Student();
		S.rno = 11;
		S.marks = 100;
		S.name = "Test";
		B.rno = 11;
		B.marks = 100;
		B.name = "Test";
		S.display();
		B.display();

	}

}
