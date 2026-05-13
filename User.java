public class User {
    private String username;
    private String password;
 
    public User(String username, String password) {
    if (username == null || username.isBlank())
        throw new IllegalArgumentException(
            "Username tidak boleh kosong.");
    if (password == null || password.length() < 6)
        throw new IllegalArgumentException(
            "Password minimal 6 karakter.");
    this.username = username;
    this.password = password;
}
 
    public String getUsername() {
        return username;
    }
 
    protected boolean verifyPassword(String input) {
    try {
        if (input == null || input.isBlank())
            throw new IllegalArgumentException(
                "Input password tidak boleh kosong.");
        return this.password.equals(input);

    } catch (IllegalArgumentException e) {
        System.out.println("[ERROR] Verifikasi gagal: " 
            + e.getMessage());
        return false;
    }
}
 
    public void login() {
        System.out.println(username + " berhasil login ke sistem.");
    }
}