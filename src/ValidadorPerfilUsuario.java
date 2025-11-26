import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.println("Ingrese su nombre de usuario:");
        nombreUsuario = scanner.nextLine();
        System.out.println("Ingrese su edad: ");
        edad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese su saldo de cuenta: ");
        saldoCuenta = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Ingrese su si es premium: ");
        esPremium = scanner.nextBoolean();

        boolean accesoExclusivo = edad >= 18 && esPremium;
        boolean calificaPromocion = saldoCuenta > 1000 || edad < 25;
        boolean perfilIncompleto = saldoCuenta == 0 || !nombreUsuario.equals("invitado");
        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);



        System.out.println("\n---Informacion del Usuario---");
        System.out.println("Nombre del ususario: " + nombreUsuario);
        System.out.println("Edad del ususario: " + edad);
        System.out.println("Saldo de la cuenta: " + saldoCuenta);
        System.out.println("\n---Accesos y promociones---");
        System.out.println("El usuario tiene acceso exclusivo: " + accesoExclusivo);
        System.out.println("El usuario califica para promocion: " + calificaPromocion);
        System.out.println("El perfil esta incompleto: " + perfilIncompleto);
        System.out.println("El perfil esta completamente activo: " + perfilActivoTotal);
    }


}
