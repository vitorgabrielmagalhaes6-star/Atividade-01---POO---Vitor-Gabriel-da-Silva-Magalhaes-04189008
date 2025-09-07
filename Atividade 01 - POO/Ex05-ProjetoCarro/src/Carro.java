public class Carro {
    String marca;
    String modelo;
    int ano;

    void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    void ligar() {
        System.out.println("Carro ligado!");
    }
}
