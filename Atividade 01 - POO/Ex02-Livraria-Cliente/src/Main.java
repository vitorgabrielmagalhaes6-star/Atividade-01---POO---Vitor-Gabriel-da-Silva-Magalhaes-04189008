public class Main{
    public static void main(String[] args) {
     
        Cliente cliente = new Cliente();
        cliente.nome = "João";
        cliente.email = "joao@email.com";
        cliente.telefone = "9999-9999";

        Livro livro = new Livro();
        livro.titulo = "O Senhor dos Anéis";
        livro.autor = "J. R. R. Tolkien";
        livro.preco = 59.90;

        cliente.cadastrar();
        cliente.comprar(livro);
    }
}
