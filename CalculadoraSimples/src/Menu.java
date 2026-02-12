import java.util.Scanner;

public class Menu {
    //atributos
    double num1, num2, num3, resultado;
    String operacao;
    boolean continuar = true;

    //métodos

    public void calculadora(){
        // Para usar a calculadora - biblioteca de Scanner
        Scanner sc = new Scanner(System.in); //Permite a entrada de dados
        //Laço de repetição
        //do - while
        do {
            System.out.println("===Calculadora Simples===");
            System.out.println("==Escolha a operação==");
            System.out.println("=1 - Soma=");
            System.out.println("=2 - Subtração=");
            System.out.println("=3 - Multiplicação");
            System.out.println("=4 - Divisão");
            System.out.println("=5 - Potência");
            System.out.println("=6 - Raiz Quadrada");
            System.out.println("=7 - Soma de Três");
            System.out.println("=8 - Sair");
            System.out.println("========================");
            operacao = sc.next();
            //escolhi a operação > Decisão
            Calculos cl = new Calculos();
            switch (operacao) {
                case "1":
                    digiteNumeros();
                    resultado = cl.soma(num1, num2);
                    System.out.println("Resultado: "+resultado);
                    break;

                case "2":
                    digiteNumeros();
                    resultado = cl.subtracao(num1, num2);
                    System.out.println("Resultado: "+resultado);
                    break;
                
                case "3":
                    digiteNumeros();
                    resultado = cl.multiplicacao(num1, num2);
                    System.out.println("Resultado: "+resultado);
                    break;
                
                case "4":
                    digiteNumeros();
                    //Verificar se o número 2 é 0
                    if(num2 == 0){
                        System.err.println("Não é possivel dividir por zero");
                        System.err.println("Tente novamente");

                    } else { 
                        resultado = cl.divisao(num1, num2);
                        System.out.println("Resultado: "+resultado);
                    }
                    break;

                case "5":
                    digiteNumeros();
                    resultado = cl.potencia(num1, num2);
                    System.out.println("Resultado: "+resultado);
                    break;

                case "6":
                    digite1Numero();
                    resultado = cl.raiz(resultado);
                    System.out.println("Resultado: "+resultado);
                    break;

                case "7":
                    digite3Numeros();
                    resultado = cl.somaTres(num1, num2, num3);
                    System.out.println("Resultado: "+resultado);
                    break;

                case "8":
                    System.out.println("Encerrando sistema");
                    break;

                default:
                    System.err.println("Digite uma operação válida");
                    break;
            }

        } while (continuar);
        sc.close();
    } 

    public void digiteNumeros(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o primeiro número : ");
        num1 = sc.nextDouble();
        System.out.println("Informe o segundo número: ");
        num2 = sc.nextDouble();
    }

    public void digite1Numero(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o número : ");
        num1 = sc.nextDouble();
    }

    public void digite3Numeros(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o primeiro número : ");
        num1 = sc.nextDouble();
        System.out.println("Informe o segundo número: ");
        num2 = sc.nextDouble();
        System.out.println("Informe o terceiro número: ");
        num3 = sc.nextDouble();
    }
}
