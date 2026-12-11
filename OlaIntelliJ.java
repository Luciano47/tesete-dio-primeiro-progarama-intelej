/**
 * OlaIntelliJ — primeiro programa no IntelliJ (curso DIO).
 *
 * Mostra a tabuada completa de um número e separa os resultados
 * em pares e ímpares, usando laços de repetição e o operador %.
 */
public class OlaIntelliJ {

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    static void tabuadaCompleta(int numero) {
        System.out.println("Tabuada completa do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            String tipo = ehPar(resultado) ? "par" : "ímpar";
            System.out.printf("  %d x %2d = %3d  (%s)%n", numero, i, resultado, tipo);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Olá, IntelliJ! ===");
        int numero = 9;
        tabuadaCompleta(numero);

        int pares = 0;
        int impares = 0;
        for (int i = 1; i <= 10; i++) {
            if (ehPar(numero * i)) {
                pares++;
            } else {
                impares++;
            }
        }
        System.out.printf("Resultados pares: %d | ímpares: %d%n", pares, impares);

        // Números de 1 a 20 separados
        StringBuilder listaPares = new StringBuilder();
        StringBuilder listaImpares = new StringBuilder();
        for (int i = 1; i <= 20; i++) {
            if (ehPar(i)) {
                listaPares.append(i).append(" ");
            } else {
                listaImpares.append(i).append(" ");
            }
        }
        System.out.println("Pares de 1 a 20:   " + listaPares.toString().trim());
        System.out.println("Ímpares de 1 a 20: " + listaImpares.toString().trim());

        boolean ok = pares == 5 && impares == 5 && ehPar(4) && !ehPar(7);
        System.out.println(ok ? "Teste: OK ✅" : "Teste: FALHOU ❌");
        if (!ok) {
            System.exit(1);
        }
    }
}
