package Main;

import model.Usuario;
import java.repository.UsuarioRepository;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        BicicletasRepository bicicletasRepository = new BicicletasRepository();

        /* Pedir datos al usuario */
        System.out.print("Ingrese la marca de la bicicleta: ");
        String Marca = scanner.nextLine();

        System.out.print("Ingrese el color de la bicicleta: ");
        String Color = scanner.nextLine();
        

        System.out.print("Ingrese el precio de la bicicleta: ");
        Long precio = scanner.nextLong();

        /** Crear usuario nuevo */
        Bicicletas bicicletas = new Bicicletas(Marca, Color, precio);


        bicicletasRepository.insertarBicicleta(bicicletas);

        System.out.print(bicicletas);

        scanner.close();
}


}
