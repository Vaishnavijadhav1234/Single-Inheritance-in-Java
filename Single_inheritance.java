class Single_base{

	void show()
	{
		System.out.println("This is a single inheritance base class or Parent class");
	}
	
}
class Single_inheritance extends Single_base
{
	void display()
	{
		System.out.println("This is a single inheritance derived class or child class");
	}
	public static void main(String args[])
	{
		Single_inheritance s=new Single_inheritance ();
		s.show();
		s.display();
		
	}
}