public class SetEncadeado<T> implements ISet<T>{

    private No head;
    private int qtdItens = 0;

    private class No{

        public T item;
        public No prox;

        public No(T item){
            this.item = item;
            this.prox = null;
        }
    }
    @Override
    public boolean inserir(T e) {
        if (posicao(e) != -1)
            return false;

        No no;
        try {
            no = new No(e);
        }
        catch (OutOfMemoryError ex) {
            return false;
        }

        no.prox = head;
        head = no;

        qtdItens++;
        return true;

    }

    @Override
    public boolean remover(T e) {
        //se o head estiver nulo, nao tem itens no conjunto, retorna falso
        if (head == null){
            return false;
        }

        No aux = head;// aux vai comecar com o primeiro
        No anterior = null; //variavel pra pegar o item anterior do qual a gente quer excluir

        //enquanto aux nao for nulo (ou seja, existir o proximo no)
        //e enquanto o item NAO for o do argumento
        //Quando eh o item que <T> e, sai do loop
        while (aux != null && !aux.item.equals(e)){
            anterior = aux;
            aux = aux.prox;
        }

        if (aux == null){//se aux estiver nulo, nao achou o item ,<T> e
            return false;
        }

        if (anterior == null) {//se o anterior estiver nulo, o item eh o unico a ser removido

            head = head.prox;
        }
        else //se nao, prox do anterior vai comecar a apontar para o prox do aux
            anterior.prox = aux.prox;

        //exclui as referencias
        aux.item = null;
        aux.prox = null;
        //diminui a qtd de itens
        qtdItens--;

        return true;
    }

    @Override
    public boolean contem(T e) {
        return false;
    }

    @Override
    public Integer quantidade() {
        return 0;
    }

    @Override
    public boolean estaVazia() {
        return false;
    }

    @Override
    public boolean removerTodos() {
        return false;
    }

    private int posicao(T e) {
        No aux = head;
        int p = 0;

        while (aux != null) {
            if (e.equals(aux.item))
                return p;
            aux = aux.prox;
            p++;
        }

        return -1;
    }
    /**
     * Retorna uma string com os itens do conjunto no formato [e1, e2, e3, ..., en].
     */
    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();

        buffer.append("[");

        if (head != null) {
            No aux = head;

            while (aux.prox != null) {
                buffer.append(aux.item);
                buffer.append(", ");
                aux = aux.prox;
            }

            buffer.append(aux.item);
        }

        buffer.append("]");

        return buffer.toString();
    }
}
