public class No<T>{

    T item;
    No prox;

    public No(){

    }
    public No(T item){
        this.item = item;
        this.prox = null;
    }
}
