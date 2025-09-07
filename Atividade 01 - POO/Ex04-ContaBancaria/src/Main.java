public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.numeroConta = "001";
        conta1.titular = "Maria";

        ContaBancaria conta2 = new ContaBancaria();
        conta2.numeroConta = "002";
        conta2.titular = "João";

        conta1.depositar(200);
        conta1.sacar(50);
        conta1.consultarSaldo();

        conta2.depositar(1000);
        conta2.sacar(1200);
        conta2.consultarSaldo();
    }
}
