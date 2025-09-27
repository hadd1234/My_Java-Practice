class Transport 
{
	void move()
	{
		System.out.println("Gneric transport movement");
	}
}
class Cars extends Transport
{
	@Override
	void move()
	{
		System.out.println("Car drives on roads");
	}
}
class Boat extends Transport
{
	@Override
	void move()
	{
		System.out.println("Boat sails in water");
	}
}
class Airplane extends Transport
{
	@Override
	void move()
	{
		System.out.println("Airplane flies in the sky");
	}
}

public class TransportTest 
{
	public static void main (String args[])
	{
		Transport[] transports =
		{
			new Cars(),
			new Boat(),
			new Airplane()
		};
		for (Transport t : transports)
		{
			t.move();
		}
	}
	
}
