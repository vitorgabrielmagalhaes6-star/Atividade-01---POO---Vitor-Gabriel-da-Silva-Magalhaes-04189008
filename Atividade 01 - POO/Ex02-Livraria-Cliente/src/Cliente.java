public class Cliente {
    String nome;
    String email;
    String telefone;

    void cadastrar() {
        System.out.println("Cliente cadastrado: " + nome);
    }

    void comprar(Livro livro) {
        System.out.println(nome + " comprou o livro: " + livro.titulo);
    }
}
