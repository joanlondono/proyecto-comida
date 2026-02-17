import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean seguir=true;
        int opcion=0;
        while(seguir) {
            System.out.println("bienvenido al sistema de comida rapida");
            System.out.println("Mostrar menú completo");
            System.out.println("1.) INGRESAR PEDIDO");
            System.out.println("2.) BUSCAR PEDIDO");
            System.out.println("3.) ACTUALIZAR PEDIDO");
            System.out.println("4.)REALIZAR PEDIDO");
           
            System.out.print("Seleccione una opción: ");
            opcion=sc.nextInt();
            
            switch(opcion) {
                case 1:
                    metodoCRUD menu = new metodoCRUD();
                    menu.mostrarMenu();
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 5:
                    
                    break;
                case 6:
                    
                    break;
                case 7:
                    seguir = false;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor intente nuevamente.");
            }
        
    }
}
}
