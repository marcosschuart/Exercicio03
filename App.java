//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);

        double num, num1;
        int escolha;
        
        System.out.println("Digite o valor do primeiro número: ");
        num = leia.nextDouble();

        System.out.println("Digite o valor do segundo número: ");
        num1 = leia.nextDouble();

        System.out.println("1- Soma 2-Subtração 3-Multiplicação 4-Divisão");

        System.out.println("Escolha: ");
        escolha = leia.nextInt();

        switch (escolha) {
            case 1:
               double soma = num+num1;

               System.out.printf("%.1f",soma);
                break;
            case 2:
                double Subtração = num-num1;
                
                System.out.printf("%.1f", Subtração);
                break;
            case 3:
                double Multiplicação = num*num1;

                System.out.printf("%.1f", Multiplicação);
                break;
            case 4:
                if(num1 == 0){
                    System.out.println("Erro: divisao por zero não é permitida!");
                } else{
                    double Divisao = num/num1;
                    System.out.printf("%.1f", Divisao);
                }        
            default:
                System.out.println("Operação Inválida!");
                break;
        }
    }
}
