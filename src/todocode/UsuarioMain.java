package todocode;

public class UsuarioMain {
        public static void main(String[] args) {
            Usuario u1 = new AdminUser("Alice");
            Usuario u2 = new GuestUser("Bob");
            Usuario u3 = new AdminUser("Carlos");
            Usuario u4 = new GuestUser("Diana");

            System.out.println("Total Admins: " + AdminUser.adminCount);
            System.out.println("Total Guests: " + GuestUser.guestCount);
        }
}
