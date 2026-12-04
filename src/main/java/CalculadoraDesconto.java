
public class CalculadoraDesconto {

    public static double calcularPrecoFinal(double preco, boolean clienteVip) {

        double desconto = 0.0;

        if (clienteVip == true) {
            desconto = 0.10;
        }

        return preco - (preco * desconto);
    }

    private static void exibirAviso() {
        System.out.println("Bem-vindo à nossa loja!");
    }

    public static void main(String[] args) {

        double precoProduto = 200.00;
        boolean clienteVip = true;

        double precoFinal = calcularPrecoFinal(precoProduto, clienteVip);

        System.out.println("Preço original: R$ " + precoProduto);
        System.out.println("Preço final: R$ " + precoFinal);
    }
}
