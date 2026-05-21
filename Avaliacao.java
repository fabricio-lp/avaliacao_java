
/* Se você está vendo esta mensagem é porque fez tudo certo até aqui. 
    Boa prova! */


// C# melhor que Java, mas vamos lá...


void main() {

    System.out.println("=============================================");
    System.out.println("Analisador de Desempenho de Linha de Produção");
    System.out.println("=============================================");
    int pecas = 0;
    int lote = 0;

    do {
    System.out.print("Digite o número de peças defeituosas de cada lote (Digite um número negativo para encerrar): ");
    int input = Integer.parseInt(System.console().readLine());
        if (input < 0) {
            break;
        }
        pecas += input;
        lote++;

    } while (true);
    if (lote > 0) {
        double media = (double) pecas / lote;
        System.out.println("=============================================");
        System.out.printf("Média de peças defeituosas por lote: %.2f\n", media);
        System.out.println("Resultado da Avaliação:");
        if (media <= 2 ) {
            System.out.println("Máquina Regulada (Excelente)");
        } 
        if (media > 2 && media <= 5) {
            System.out.println("Alerta: Necessita de Manutenção Preventiva");
        } 
        if (media > 5) {
            System.out.println("Paragem Crítica: Máquina Danificada");
        }
        System.out.println("=============================================");
    } else {
        System.out.println("Nenhum lote foi analisado, não é possível calcular a média.");
    }

}

