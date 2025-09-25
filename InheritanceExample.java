import java.util.*;
class Animal
{
	static String Name;
	static String Gender;
	Animal(String name,String gender)
	{
		this.Name=name;
		this.Gender=gender;
	}
	
	public static void makeSound()
	{
		System.out.println("Method inside the inheritance class is executed....");
	}

	public static void printName()
	{
		System.out.println("Method from Animal class is executed "+ Name);
	}
	
	public static void printGender()
	{
		System.out.println("Method from Animal parent class is executed "+Gender);
	}
}
class Cat extends Animal
{
	Cat(String name,String gender)
	{
		super(name,gender);	
	}
	public static void printName()
	{
		System.out.println("Method from cat child class is executed......");
	}
	public static void makeSound()
	{
		System.out.println("This method is calling from cat child class");
	}
}
class Dog extends Animal
{
	Dog(String name,String gender)
	{
		super(name,gender);	
	}
	public static void printName()
	{
		System.out.println("This method is calling from cat child class......");
	}
	public static void makeSound()
	{
		System.out.println("This method is calling from cat child class");
	}
}
class InheritanceExample
{
	public static void main(String[]args)
	{
		Animal a1=new Animal("Monkey","Male");
		Animal a2=new Cat("Cat","Male");
		Animal a3=new Dog("Dog","Male");
		a1.makeSound();
		a2.makeSound();
		a3.makeSound();
		Cat c1=(Cat)a2;
		c1.makeSound();
		Dog d1=(Dog)a3;
		d1.makeSound();
	}
}