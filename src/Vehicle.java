
public abstract class Vehicle 
{
	Vehicle()
	{
		System.out.println("Vehicle created");
	}
	
	abstract void startEngine1();
	
	public void fuelType() 
	{
		System.out.println("Generic fuel");	
	}	
}

 class Car extends Vehicle
{
	
	@Override
	void startEngine1() 
	{
		System.out.println("Car engine started");
		
	}
	public void fuelType()
	{
		System.out.println("Petrol");
	}	
}
 class ElectricCar extends Car implements GPS 
 {
	 void startEngine()
	 {
		 System.out.println("Electric car engine started");
	 }
	 public void chargeBattery() 
	 {
		System.out.println("Charging battery");
	 }
	@Override
	public void navigate(String location) 
	{
		System.out.println("Navigate to"+location);		
	}	 
 }
