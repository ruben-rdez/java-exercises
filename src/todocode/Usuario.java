package todocode;

class Usuario {
    String name;

    public Usuario(String name) {
        this.name = name;
    }

    void showInfo() {
        System.out.println("Name: " + name);
    }
}

class AdminUser extends Usuario {
    static int adminCount = 0;

    public AdminUser(String name) {
        super(name);
        adminCount++;
    }
}

class GuestUser extends Usuario {
    static int guestCount = 0;

    public GuestUser(String name) {
        super(name);
        guestCount++;
    }
}

