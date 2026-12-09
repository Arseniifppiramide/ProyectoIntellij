public class Main {
    public static void main(String[] args) {

        System.out.println("Esta cosa solo sabe sumar y restar");

        System.out.println("La suma es muy chula: ");
        Sumar suma = new Sumar();
        System.out.println(suma.resultado);

        System.out.println("La resta: ");
        Restar resta = new Restar();
        System.out.println(resta.resultado);

        System.out.println("This programme costs 10 billion us dollars");
    }
}
