package br.com.lirielfelix.todolist.user;

public class UserModel {
    
    private String username;
    private String name;
    private String password;

    // Insere o valor
    public void setUsername(String username) {
        this.username = username;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Busca o valor
    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }
}
