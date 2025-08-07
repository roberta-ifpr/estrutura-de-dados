package lista;

public class ListaEncadeada<T> {
    private No<T> inicio; //guarda o endereço do primeiro nó
    private No<T> fim;

    private int tamanho = 0;

    public ListaEncadeada() {
    }

    public void add(T elemento){
        //instanciar o nó
        No<T> no = new No<T>(elemento);
        no.setProximo(null);
        if (tamanho==0){
            this.inicio = no;
            this.fim = no;
            
        }else{
            this.fim.setProximo(no);
            this.fim = no;
        }
        tamanho++;
    }

 


   @Override
    public String toString() {
        No<T> no = inicio;
        String resp = "";
      for (int i = 0; i < tamanho; i++) {
        resp = resp+" "+ no.getElemento()+" ";
        no = no.getProximo();
      }
      return resp;
    }

    


}
