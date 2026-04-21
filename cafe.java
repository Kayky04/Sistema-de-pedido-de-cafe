import java.util.Scanner;

public class cafe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cafeExpresso = 0;
        int cappuccino = 0;
        int paoDeQueijo = 0;
        int cookieDeChocolate = 0;
        double valorFinal = 0;
        int iniciarPedido = 1;
        int iniciarDia = 1;
        int contadorPedido = 0;
        double valorArrecadado = 0;
        double valorDoCookie = 0;
        int contadorCappuccino = 0;
        double valorDoacaoTotal = 0;
        double valorDoacao = 0;

        while (iniciarDia == 1) {
            System.out.println("---------------------------------------");
            System.out.println("   OLÁ,SEJA BEM-VINDO AO CAFÉ TECH   ");
            System.out.println("---------------------------------------");
            System.out.println("Antes de iniciarmos o seu pedido, me informa o seu nome!");
            String nome = sc.nextLine();
            System.out.println("Olá, " + nome + ", esse é o nosso menu:");
            System.out.println("Código 1 - Café Expresso R$6,00");
            System.out.println("Código 2 - Cappuccino R$9,00");
            System.out.println("Código 3 - Pão de Queijo R$5,00");
            System.out.println("Código 4 - Cookie de Chocolate R$12,00");
            System.out.println("Os Cookies de Chocolate estão em promoção. Na compra de mais de 3 unidades, cada Cookie sai a R$ 10,00.");
            System.out.println("Para adicionar um item ao seu pedido, basta digitar o código do produto, para encerrar o pedido, digite 0.");

            while (iniciarPedido == 1) {
                int produto = sc.nextInt();

                if (produto == 1) {
                    cafeExpresso++;
                    System.out.println("1 café expresso adicionado ao pedido.");
                } else if (produto == 2) {
                    cappuccino++;
                    System.out.println("1 cappuccino adicionado ao pedido.");
                } else if (produto == 3) {
                    paoDeQueijo++;
                    System.out.println("1 pão de queijo adicionado ao pedido.");
                } else if (produto == 4) {
                    cookieDeChocolate++;
                    System.out.println("1 cookie de chocolate adicionado ao pedido.");
                } else if (produto == 0) {
                    iniciarPedido--;
                } else {
                    System.out.println("Item inexistente.");
                }
            }

            if (cookieDeChocolate > 3) {
                valorDoCookie = cookieDeChocolate * 10;
            } else {
                valorDoCookie = cookieDeChocolate * 12;
            }

            System.out.println("O seu pedido atualizado é:  café expresso " + cafeExpresso + ", cappuccino " + cappuccino + ", pão de queijo " + paoDeQueijo + ", cookie de chocolate " + cookieDeChocolate + ".");
            valorFinal = cafeExpresso * 6 + cappuccino * 9 + paoDeQueijo * 5 + valorDoCookie;

            if (valorFinal > 150) {
                valorFinal = valorFinal * 0.90;
            } else if (valorFinal >= 50 && valorFinal < 150) {
                valorFinal = valorFinal * 0.95;
            }

            System.out.printf("%s, o valor do seu pedido é R$%.2f%n", nome, valorFinal);
            System.out.println("Nós estamos fazendo uma campanha para a ONG Zero Fome. Caso deseje doar 2% do valor da sua compra para esta instituição, esse valor será somado ao valor total a pagar.");
            System.out.println("Digite 1 para doar e 2 para negar.");
            int EscolhaDoacao = sc.nextInt();
            sc.nextLine();
            if (EscolhaDoacao == 1) {
                valorDoacao = valorFinal * 0.02;
                System.out.printf("O valor da doação é R$%.2f%n", valorDoacao);
                valorFinal = valorFinal + valorDoacao;
                System.out.printf("%s, o valor do seu pedido com a doação é R$%.2f%n", nome,  valorFinal);
            } else {
                System.out.println("Tudo bem, sem problemas.");
            }
            valorArrecadado = valorArrecadado + valorFinal;
            contadorCappuccino = contadorCappuccino + cappuccino;
            contadorPedido = contadorPedido + 1;
            valorDoacaoTotal = valorDoacaoTotal + valorDoacao;
            System.out.println("Digite 1 para iniciar um novo pedido, 0 para encerrar pedidos.");
            int continuarPedido = sc.nextInt();
            sc.nextLine();
            if (continuarPedido == 1) {
                cafeExpresso = 0;
                cappuccino = 0;
                paoDeQueijo = 0;
                cookieDeChocolate = 0;
                iniciarPedido = 1;
            } else {
                System.out.println("digite 1 para fechar o café tech e ter o relatório, digite 0 para continuar funcionando");
                int encerrarDia = sc.nextInt();
                sc.nextLine();
                if (encerrarDia == 1) {
                    iniciarDia--;
                    System.out.printf("O valor total de vendas é R$%.2f%n", valorArrecadado);
                    System.out.println("A quantidade de pedidos feitos é " + contadorPedido + ".");
                    System.out.println("A quantidade de cappuccino vendidos hoje foi " + contadorCappuccino + ".");
                    System.out.printf("O valor total de doação é R$%.2f%n", valorDoacaoTotal);
                } else {
                    System.out.println("vamos continuar o dia!");
                }
            }
        }
    }
}
