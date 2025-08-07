import lista.ListaEncadeada;
import lista.No;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Testa Lista");

        ListaEncadeada lista = new ListaEncadeada<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);

        System.out.println(lista.toString());
    }
}
