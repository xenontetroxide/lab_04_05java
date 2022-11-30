package my.labs;

class Theme {
    private int id;
    public String name;

    Theme(String name) {
        this.name = name;
    }
    void modifyTheme(String newName) {
        this.name = newName;
    }

    void printTheme() {
        System.out.println("Тема:\n\tНазвание: " + name);
    }

    void deleteTheme() {
        // created for the compatibility purposes only
    }

    protected int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }
}
