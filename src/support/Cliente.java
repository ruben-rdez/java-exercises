package support;

public class Cliente {
    private String name;

    public Cliente(String name) {
        this.name = name;
    }

    public String getNameUppercase() {
        return name.toUpperCase();
    }

    public static void main(String[] args) {
        Cliente cliente = obtenerCliente("Suki");
        if (cliente != null) {
            System.out.println(cliente.getNameUppercase());
        } else {
            System.out.println("Cliente no válido");
        }
    }

    public static Cliente obtenerCliente(String name) {
        if (name != null && name.length() > 3) {
            return new Cliente(name);
        }
        return null;
    }
}
