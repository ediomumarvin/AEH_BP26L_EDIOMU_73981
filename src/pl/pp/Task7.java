package pl.pp;
public class Task7 {
    public static void main(String[] args) {
        Person person1 = new Person();
        person1.hiToAll();
        person1.forename = "John";
        person1.surname = "Doe";
        person1.age = 24;
        person1.address = "Warsaw";
        person1.yearOfBirth = 2002;
        person1.hiToAll();
        Person person2 = new Person("Alice", "Hart", 42);
        person2.address = "London";
        person2.yearOfBirth = 1982;
        person2.growOld(10);
        for (int i = 0; i < 3; i++) {
            person2.beYounger();}
        person1.growOld(5);
        person1.hiToAll();
        person2.hiToAll();
    }
}