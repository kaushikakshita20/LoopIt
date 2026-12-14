package model;

// 20.11.2026 - AKSHITA KAUSHIK
public class User {
    private int userId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String password;
    private Role role;

    public User(int userId, String name, String email,
                String password, Role role) {

        this(userId, name, email, null, null, password, role);
    }


    public User(int userId, String name, String email,
                String phone, String address,
                String password, Role role) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.password = password;
        this.role = role;
    }
    public int getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {return phone;}
    public String getAddress() {return address;}
    public String getPassword() {
        return password;
    }
    public Role getRole() {
        return role;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
