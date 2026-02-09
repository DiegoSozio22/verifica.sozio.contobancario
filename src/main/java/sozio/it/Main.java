package sozio.it;


public class Main {
    public static void main(String[] args) {

        ContoBancario conto = new ContoBancario("IT312423423423", 1000);

        System.out.println("conto iniziale");
        System.out.println(conto);

        conto.deposita(600);
        System.out.println("depostito di 600");
        System.out.println(conto);

        conto.preleva(200);
        System.out.println("prelievo di 200");
        System.out.println(conto);

       
    }
}

