import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("""
                --------------------------------------------
                     BEM VINDO/A AO CONVERSOR DE MOEDAS
                --------------------------------------------
                """);

        while (continuar){
            try{
                System.out.println("""
                        ESCOLHA A CONVERSÃO
                    
                    1 - REAL PARA DÓLAR
                    2 - DÓLAR PARA REAL
                    3 - REAL PARA EURO
                    4 - EURO PARA REAL
                    5 - REAL PARA IENE
                    6 - IENE PARA REAL
                    7 - SAIR
                    
                    digite aqui: """);
                int escolha = teclado.nextInt();

                if (escolha == 7){
                    continuar = false;
                    System.out.println("Finalizando programa...");
                } else if (escolha < 1 || escolha >7) {
                    System.out.println();
                    System.out.println("ESCOLHA INVALIDA! TENTE NOVAMENTE.");
                    System.out.println("*******************************************");
                }else{
                    System.out.println("""
                    --------------------------------------------
                    Digite o valor que deseja converter:""");
                    double valor = teclado.nextDouble();

                    Conexao conexao = new Conexao();
                    Moeda moeda;
                    switch (escolha){
                        case 1:
                            moeda = conexao.conectaApi("BRL", "USD", valor);
                            System.out.println("*************************************************");
                            System.out.println("| Valor: " + valor + " [BRL] corresponde a " + moeda + " [USD] |");
                            System.out.println("*************************************************");
                            break;
                        case 2:
                            moeda = conexao.conectaApi("USD", "BRL", valor);
                            System.out.println("*************************************************");
                            System.out.println("| Valor: " + valor + " [USD] corresponde a " + moeda + " [BRL] |");
                            System.out.println("*************************************************");
                            break;
                        case 3:
                            moeda = conexao.conectaApi("BRL", "EUR", valor);
                            System.out.println("*************************************************");
                            System.out.println("| Valor: " + valor + " [BRL] corresponde a " + moeda + " [EUR] |");
                            System.out.println("*************************************************");
                            break;
                        case 4:
                            moeda = conexao.conectaApi("EUR", "BRL", valor);
                            System.out.println("*************************************************");
                            System.out.println("| Valor: " + valor + " [EUR] corresponde a " + moeda + " [BRL] |");
                            System.out.println("*************************************************");
                            break;
                        case 5:
                            moeda = conexao.conectaApi("BRL", "JPY", valor);
                            System.out.println("*************************************************");
                            System.out.println("| Valor: " + valor + " [BRL] corresponde a " + moeda + " [JPY] |");
                            System.out.println("*************************************************");
                            break;
                        case 6:
                            moeda = conexao.conectaApi("JPY", "BRL", valor);
                            System.out.println("*************************************************");
                            System.out.println("| Valor: " + valor + " [JPY] corresponde a " + moeda + " [BRL] |");
                            System.out.println("*************************************************");
                            break;
                    }
                }
            } catch (InputMismatchException e){
                System.out.println("OPÇÃO INVÁLIDA! APENAS NÚMEROS INTEIROS DE 1 A 7.");
                System.out.println("*************************************************");
                teclado.nextLine();
            }

        }
    }
}
