package Session07.ex03;

public class Cat extends Animal{
    private String breed;

    public Cat(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void meow() {
        System.out.println("Meow Meow");
    }
}
