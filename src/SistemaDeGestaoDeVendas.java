import java.util.Scanner;

public class SistemaDeGestaoDeVendas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("====== Gestão De Vendas ======");

        String[] nomes = new String[5];
        double[] precos = new double[5];
        int opcao = 0;
        double totalVendido = 0;

        for (int i = 0; i < nomes.length; i++){

            System.out.println("Nome do produto " + (i + 1) + ": ");
            nomes[i] = leitor.nextLine();

            System.out.println("Preço de " + nomes[i] + ": ");
            precos[i] = leitor.nextDouble();

            leitor.nextLine();
        }

        do {
            System.out.println("\n====== MENU DE VENDAS ======");
            System.out.println("1 - Listar Produtos");
            System.out.println("2 - Realizar Venda");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção: ");
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("--- Lista de Produtos ---");
                    for (int i = 0; i < nomes.length; i++){
                        System.out.println(i + " - " + nomes[i] + ": R$" + precos[i]);
                    }
                    break;
                case 2:
                    System.out.println("Digite o código do produto (0-4): ");
                    int indice = leitor.nextInt();

                    totalVendido += precos[indice];
                    System.out.println("Venda de " + nomes[indice] + " realizado com sucesso!");
                    break;
                case 0:
                    System.out.println("\n==================================");
                    System.out.println("    FECHAMENTO DE CAIXA");
                    System.out.println("    Total Vendido: R$" + totalVendido);
                    System.out.println("================================");
                    System.out.println("Saindo do sistema... Até amanhã!");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 0);

    }
}
