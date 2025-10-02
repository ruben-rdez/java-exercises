package todocode;

class User {
    static int totalUsers = 0;
    String name;

    public User(String name) {
        this.name = name;
        totalUsers++;
    }

    void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Total users: " + totalUsers);
    }

    public static void main(String[] args) {
        User u1 = new User("Alice");
        User u2 = new User("Bob");
        User u3 = new User("Charlie");

        u1.showInfo();
        u2.showInfo();
        u3.showInfo();
    }
}
