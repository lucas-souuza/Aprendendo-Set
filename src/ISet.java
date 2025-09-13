public interface ISet<T> {

    /**
     * Insere um elemento sem repeticao
     * em qualquer posicao do conjunto.
     */
    boolean inserir(T e);

    /**
     * Remove e retorna o um elemento do conjunto.
     */
    boolean remover(T e);

    /**
     * Verifica se contem o item no conjunto.
     */
    boolean contem(T e);

    /**
     * Retorna a quantidade de elementos no conjunto.
     */
    Integer quantidade();

    /**
     * Retorna verdadeiro se o conjunto estiver vazia.
     */
    boolean estaVazia();

    /**
     * Remove todos os elementos do conjunto.
     */
    boolean removerTodos();
}