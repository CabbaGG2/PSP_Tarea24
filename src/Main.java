import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("Servicio de averiguar ip");
            System.out.println("Marca 'A' si quieres averiguar la ip de un dominio: ");
            System.out.println("Marca 'B' si quieres averiguar la ip de la maquina local: ");
            System.out.println("Marca otra cosa si quieres terminar el programa...");
            String decision = sc.nextLine();
            if(decision.equals("A")) {
                System.out.println("Ingresa un nombre de dominio: ");
                String dominio = sc.nextLine();
                try {
                    InetAddress ip = InetAddress.getByName(dominio);
                    System.out.println("La dirección ip de " + dominio + " es: " + ip.getHostAddress());
                } catch (UnknownHostException e) {
                    throw new RuntimeException(e);
                }
            } else if(decision.equals("B")) {
                InetAddress local = null;
                try {
                    local = InetAddress.getLocalHost();
                } catch (UnknownHostException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("La dirección ip de local es: "  + local.getHostAddress());

            } else {
                System.out.println("Saliendo del programa...");
                sc.close();
                break;
            }
        }

    }
}
