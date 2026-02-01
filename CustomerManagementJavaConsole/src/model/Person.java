package model;

public abstract class Person {
    // Protected để lớp con kế thừa truy cập được
    protected String id;
    protected String fullName;
    protected int age;
    protected String phone;
    protected String email;
    protected String address;

    protected Person() {}

    protected Person(String id, String fullName, int age, String phone, String email, String address) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    // Getters/Setters (encapsulation)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    // Mỗi loại Person có thể hiển thị khác nhau
    public abstract String toDisplayString();
}
