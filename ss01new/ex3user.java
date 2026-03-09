package ss01new;

public class ex3user {

    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi không thể âm");
        }
        this.age = age;
    }
}