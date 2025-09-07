public class Livro {
    String titulo;
    int numeroPaginas;
    int anoPublicacao;
    double preco;

    void cadastrar() {
        System.out.println("Cadastrando no banco de dados...");
    }

    double calcFrete(String cep) {
       
        double valorBase = 12.50;
        if (cep != null && cep.startsWith("66")) { 
            valorBase = 9.90;
        }
        return valorBase;
    }

    void vender() {
        System.out.printf("Vendendo livro por R$ %.2f%n", preco);
    }

    String trocar() {
        return "Livro trocado!";
    }
}
