//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        boolean b = hola(50);
        System.out.println(b);
    }

    public static void saludar() {
        System.out.println("Hola");
    }

    public static boolean hola(int numero) {
        if (numero > 0) {
            return true;
        }
        return false;
    }

}