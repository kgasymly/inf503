public class Person {
    private String name;
    private Gender gender;

    public Person(String name, Gender gender) {
        this.name = name;
        this.gender = gender;
    }
    public String toString() {
        return "P[" + name + ", " + gender + "]";
    }
}

