package bai6;

public class User {
    public final int id;        // ID không thể sửa
    public String username;
    public String password;

    public User(int id, String username, String password) {
        this.id = id;           // bắt buộc gán ở đây
        this.username = username;
        this.password = password;
    }

    @Override
    public String toString() {
        return "User[id=" + id + ", name=" + username + "]";
    }
}
