import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        exibirMensagem();
        System.out.println(somarCincoEDez());
        saudacao("Lucas");
        System.out.println(dobro(6));
        System.out.println(media(10, 8));
        System.out.println(ehPar(2));
        System.out.println(maiorNmero(5, 8));
        System.out.println(potencia(5, 8));
        tabuada(5);
        System.out.println(fatorial(6));
        int[] valores = {5, 10, 15};
        System.out.println(somaArray(valores));
        System.out.println(inverterNumero(123));
        System.out.println(contarVogais("Como eu quero comprar um tênis."));
        System.out.println(ehPrimo(123));
        System.out.println(Arrays.toString(fibonacci(10)));
        System.out.println(Arrays.toString(ordenarArray(new int[]{7, 1, 4, 6, 8, 10, 9, 2, 3, 5})));
        System.out.println(celciusToFarenhigt(50));
        System.out.println(segundoMaior(new int[]{7, 1, 4, 6, 8, 10, 9, 2, 3, 5}));
        System.out.println(ehPalindromo("ovo"));
        System.out.println(mdc(48, 32));


    }


    // 1. Imprimir uma mensagem:
// Crie um metodo exibirMensagem() que não recebe parâmetros e não retorna valor. Ele deve apenas imprimir "Bem-vindo à prática de métodos!".
    public static void exibirMensagem() {
        System.out.println("Bem-vindo à prática de métodos!");
    }


//   2. Soma fixa
//   Crie um metodo somarCincoEDez() que não recebe parâmetros e retorna um inteiro com a soma de 5 + 10.


    public static int somarCincoEDez() {
        return (5 + 10);
    }
//    3. Saudação personalizada
//    Crie um metodo saudacao(String nome) que recebe um nome como parâmetro e exibe "Olá, [nome]!".


    public static void saudacao(String nome) {
        System.out.println("Ola " + nome);
    }
//    4. Dobro de um número
//    Crie um metodo dobro(int num) que recebe um número inteiro e retorna o seu dobro.


    public static int dobro(int num) {
        return (num * 2);
    }
// 5.Média de dois números
// Crie um metodo media(int num1, int num2) que recebe dois números inteiros e retorna a média aritmética deles.


    public static double media(int num1, int num2) {
        int soma = num1 + num2;
        return (soma / 2);
    }
//6. Verificar número par
//    Crie um metodo ehPar(int num) que retorna true se o número for par e false caso contrário.


    public static boolean ehPar(int num) {
        boolean par = false;
        if (num % 2 == 0) {
            par = true;
        } else {
            par = false;
        }
        return par;


    }
//7.Maior entre dois números
//    Crie um metodo maiorNumero(int a, int b) que retorna o maior dos dois números informados.


    public static int maiorNmero(int num1, int num2) {
        int maior = num1;


        if (num2 > maior) {
            maior = num2;
        } else {
            maior = num1;
        }
        return maior;
    }
//   8.Cálculo de potência
//   Crie um metodo potencia(int base, int expoente) que recebe dois números e retorna base^expoente.


    public static int potencia(int base, int exponente) {
        int resultado = 1;
        for (int i = 0; i < exponente; i++) {
            resultado *= base;


        }
        return resultado;
    }


//    9. Tabuada de um número
//    Crie um metodo tabuada(int num) que recebe um número inteiro e exibe sua tabuada de 1 a 10.


    public static void tabuada(int num) {
        int N = 0;
        for (int i = 1; i <= 10; i++){
            N = num * i;
            System.out.println(N);


        }
    }
//    10. Cálculo de fatorial
//    Crie um metodo fatorial(int num) que retorna o fatorial de um número (ex: 5! = 5×4×3×2×1 = 120).


    public static int fatorial(int num){
        int resultado = 1;
        for (int i = 1; i <= num; i++){
            resultado = resultado * i;
        }
        return resultado;
    }
//   11. Soma de elementos de um array
//    Crie um metodo somaArray(int[] numeros) que recebe um array de inteiros e retorna a soma de seus elementos.


    public static int somaArray(int [] numeros) {
        int soma = 0;


        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }


        return soma;
    }
//   12.  Inverter um número
//    Crie um metodo inverterNumero(int num) que recebe um número inteiro de três
//     dígitos e retorna o número invertido (exemplo: 123 - 321).




    public static int inverterNumero(int num){


        int centena = num / 100;
        int dezena = (num / 10) % 10;
        int unidade = num % 10;


        int invertido = unidade * 100 + dezena * 10 + centena;


        return invertido;
    }
// 13. Contar vogais em uma String
//    Crie um metodo contarVogais(String frase) que recebe uma frase e retorna quantas vogais (a, e, i, o, u) ela contém.




    public static int contarVogais(String frase){
        int contador = 0;


        frase = frase.toLowerCase();


        for(int i = 0; i < frase.length(); i++){
            char c = frase.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i'  || c == 'o' || c == 'u'||
                    c == 'á'|| c == 'é' || c == 'í'  || c == 'ó' || c == 'ú'|| c == 'ã'|| c == 'õ'){
                contador++;
            }




        }
        return contador;
    }
//14.Verificar se um número é primo
//    Crie um metodo ehPrimo(int num) que recebe um número e retorna true se ele for primo, e false caso contrário.


    public static boolean ehPrimo(int num) {
        if (num <= 1) {
            return false;
        }


        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }


        return true;
    }
    //    15. Gerar sequência de Fibonacci
//    Crie um metodo fibonacci(int n) que retorna um array com os n primeiros termos da sequência de Fibonacci.
    public static int[] fibonacci(int n) {


        int[] resultado = new int[n];


        if (n > 0) {
            resultado[0] = 0;
        }


        if (n > 1) {
            resultado[1] = 1;
        }


        for (int i = 2; i < n; i++) {
            resultado[i] = resultado[i - 1] + resultado[i - 2];
        }


        return resultado;
    }


//    16. Ordenar um array de inteiros
//    Crie um metodo ordenarArray(int[] numeros) que recebe um array de inteiros e o retorna ordenado em ordem crescente.


    public static int[] ordenarArray(int[] numeros) {


        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }


        return numeros;
    }
//   17. Converter temperatura
//    Crie um metodo celsiusParaFahrenheit(double celsius) que recebe uma temperatura em Celsius e retorna sua conversão para Fahrenheit.


    public static double celciusToFarenhigt(double celcius) {
        return((celcius * 9 / 5) + 32);
    }


//    18. Descobrir o segundo maior número em um array
//    Crie um metodo segundoMaior(int[] numeros) que recebe um array e retorna o segundo maior número contido nele.


    public static int segundoMaior(int[] numeros) {


        int maior = Integer.MIN_VALUE;
        int segundo = Integer.MIN_VALUE;


        for (int num : numeros) {
            if (num > maior) {
                segundo = maior;
                maior = num;
            } else if (num > segundo && num != maior) {
                segundo = num;
            }
        }


        return segundo;
    }


//  17. Verificar se uma palavra é palíndromo
//    Crie um metodo ehPalindromo(String palavra) que retorna true se a palavra for igual de trás para frente (ex: "ovo", "radar").


    public static boolean ehPalindromo(String palavra) {


        palavra = palavra.toLowerCase();


        int inicio = 0;
        int fim = palavra.length() - 1;


        while (inicio < fim) {
            if (palavra.charAt(inicio) != palavra.charAt(fim)) {
                return false;
            }
            inicio++;
            fim--;
        }


        return true;
    }
    //  20. Cálculo do MDC (Máximo Divisor Comum)
//    Crie um metodo mdc(int a, int b) que recebe dois números e retorna o Máximo Divisor Comum deles (utilize o Algoritmo de Euclides).
    public static int mdc(int a, int b) {


        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }


        return a;
    }
}
