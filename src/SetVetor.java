import java.util.Arrays;

public class SetVetor<T> implements ISet<T>{
    private static final int TAM_INICIAL = 10;
    private static final int PERC = 50;
    private T[] itens;
    private int ultimo;

    protected SetVetor() {
        this.itens = (T[]) new Object[TAM_INICIAL];
        ultimo = -1;
    }

    //Nao importa a ordem no conjunto ao inserir
    //Nao pode itens repetidos
    @Override
    public boolean inserir(T e) {
        if (posicao(e) != -1)
            return false;
        if (ultimo == itens.length-1) {
            try {
                aumentaVetor();
            } catch (OutOfMemoryError ex) {
                return false;
            }
        }

        ultimo++;
        itens[ultimo] = e;

        return true;
    }

    //A estrategia utilizada sera por o ultimo elemento na posicao do que foi removido
    @Override
    public boolean remover(T e) {

        int p = posicao(e);
        if (p == -1 || ultimo == -1)
            return false;

        itens[p] = itens[ultimo];
        itens[ultimo] = null;

        ultimo--;
        return true;


    }

    @Override
    public boolean contem(T e) {
        return posicao(e) != -1;
    }

    @Override
    public Integer quantidade() {
        return ultimo +1;
    }

    @Override
    public boolean estaVazia() {
        return ultimo == -1;
    }

    @Override
    public boolean removerTodos() {

        try {
            for (int i = 0; i <= ultimo; i++)
                itens[i] = null;

            itens = (T[]) new Object[TAM_INICIAL];
            ultimo = -1;
            return true;

        } catch (RuntimeException e) {
            return false;
        }
    }
    /**
     * Retorna uma string com os itens do conjunto no formato [e1, e2, e3, ..., en].
     */
    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();

        buffer.append("[");

        if (ultimo >= 0) {
            for (int i = 0; i < ultimo; i++) {
                buffer.append(itens[i]);
                buffer.append(", ");
            }
            buffer.append(itens[ultimo]);
        }
        buffer.append("]");

        return buffer.toString();
    }

    private void aumentaVetor(){

        int novoTam = itens.length + (itens.length * PERC / 100);
        T[] novo = (T[]) new Object[novoTam];

        System.arraycopy(itens, 0, novo, 0, ultimo+1);

        itens = novo;
    }
    private int posicao(T e) {
        for (int i = 0; i <= ultimo; i++)
            if (itens[i].equals(e))
                return i;

        return -1;
    }

}
