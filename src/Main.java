public class Main {
    public static void main(String[] args) {

        ISet<Integer> set = new SetEncadeado<>();
        set.inserir(2);
        set.inserir(3);
        System.out.println(set);
        set.remover(2);
        System.out.println(set);
        set.remover(3);
    }
}