
import java.util.Scanner;
public class CalculadoraSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bem vindo a minha primeira calculadora!");
        System.out.print("\nDigite o primeiro numero: ");
        int x = sc.nextInt();
        System.out.print("Digite o segundo numero: ");
        int y = sc.nextInt(); 
        System.out.println("Escolha a operacao que deseja realizar: ");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtracao");
        System.out.println("3 - Multiplicacao");
        System.out.println("4 - Divisao");
        int operacao=sc.nextInt();
        double resultado;
        
        switch (operacao) {
            case 1:
                resultado = Soma(x, y);
                System.out.println("O resultado da soma eh: " + resultado);
                break;
            case 2:
                resultado = Subtracao(x, y);
                System.out.println("O resultado da Subtração eh: " + resultado);
                break;
            case 3:
                resultado = Multiplicacao(x, y);
                System.out.println("O resultado da Multiplicacao é: " + resultado);
                break;
            case 4:
                if(y==0){
                    System.out.println("Erro: Divisao por zero nao eh permitida!");
                }else{
                resultado = Divisao(x, y);
                System.out.println("O resultado da Divisao eh: " + resultado);
                }
                break;
            default:
                System.out.println("Escolha uma operação válida!");
                break;
        }
        sc.close();
        }  
    static int Soma(int x, int y){
        return x + y;
    }
    static int Subtracao(int x, int y){
        return x - y;
    }
    static int Multiplicacao(int x, int y){
        return x * y;
    }
    static int Divisao(int x, int y){
        return x / y;
    }
}