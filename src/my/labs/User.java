package my.labs;

class User {
    private int id;
    public String name;

    User(String name) {
        this.name = name;
    }
    void modifyUser(String newName) {
        this.name = newName;
    }

    void printUser() {
        System.out.println("Информация о пользователе:\n\t"+"Имя пользователя: " + name);
    }

    void deleteUser() {
        // created for the compatibility purposes only
    }

    protected int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }


}
