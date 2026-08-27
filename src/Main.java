import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        mostrarMenu();
    }


    static void mostrarMenu(){
    Pokemons persona = new Pokemons();
    String pokemon_escogido;
    Scanner scanner = new Scanner(System.in);
    boolean iniciar_menu = true;
    System.out.println("Bienvenido nuevo entrenador pokemon!");

    while (iniciar_menu){
        System.out.println("1. Escoge tu pokemon inicial: ");
        System.out.println("2. Dar caramelos raros.");
        System.out.println("3. Ver pokemon." );
        System.out.println("4. Salir");  

        System.out.println("Por favor ingrese una opción: ");

        pokemon_escogido = scanner.nextLine();

        switch (pokemon_escogido) {
            case "1":
                System.out.println("Los iniciales que puedes escoger son:");
                System.out.println("Bulbasaur.");
                System.out.println("Charmander.");
                System.out.println("Squirtle.");
                Pokemons.nombre = scanner.nextLine()
                break;        
            default:
                break;
        }
    }


    
}

}

