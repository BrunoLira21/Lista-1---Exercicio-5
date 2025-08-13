/*Programador: Bruno Lira
 * Data: 13/08/2025
 * Desafio: Crie uma aplicação em Java que tenha uma função recursiva que,
            recebendo um número inteiro (N), apresente uma saída da somatória
            S = 1 + 1/2 + 1/3 + 1/4 +...+ 1/N
            O Código deve apresentar, em formato de comentário,
            como foi definida a condição de parada;
            O Código deve apresentar, em formato de comentário, como
            como foi definida a relação de chamada dos passos.
*/
package Lista1;
import java.util.Scanner;

public class LT1_EX5 {
    public static void main (String[] args){
    Scanner ler = new Scanner (System.in);
    int num;
    do{
    System.out.println("Qual o valor natural e diferente de zero para o somatório?");
    num = ler.nextInt();
    } while(num <= 0);
    
    double resultado = recursivaFracao((double)num);
    System.out.printf("O resultado do somatório é: %.2f\n", resultado);
    }
    
    public static double recursivaFracao(double n){
        if (n <= 1){
            return 1;//Quando o valor for 1, o retorno seria 1 e não deve fazer quando for 0, então quando for menor ou igual a 1, já retorna 1;
        } else {
            return (1/n) + recursivaFracao(n - 1); //ele faz a divisão de todos os números e soma com o 1 da primeira condição.
        }
    }

}

