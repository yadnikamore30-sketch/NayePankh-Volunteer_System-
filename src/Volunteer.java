public class Volunteer {

    int id;
    String name;
    int age;
    String email;
    String phone;
    String interest;

    public Volunteer(int id, String name, int age,
                     String email, String phone,
                     String interest) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.interest = interest;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nName: " + name +
                "\nAge: " + age +
                "\nEmail: " + email +
                "\nPhone: " + phone +
                "\nInterest: " + interest +
                "\n-------------------------";
    }
}