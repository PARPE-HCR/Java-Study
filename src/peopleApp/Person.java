package peopleApp;

abstract class Animal{
	abstract void speak();
}


class Person extends Animal {
	public String name;
	public int age;
	public Person(String name,int age) {
		this.name = name;
		this.age = age;
		
	}
	@Override
	public void speak() {
		System.out.println("제 이름은 " + name + " 나이는 " + age +"살 입니다"); 
	}
}
