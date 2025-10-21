//Nome: VITOR GABRIEL LOPES SOUZA. Matricula: 325129722
public class ArattaiGrowthTracker {

    public static void main(String[] args) {
        int[] downloadsDiaros = {850000, 1050000, 1100000, 950000, 1200000, 1000000, 850000};
        String[] diasDaSemana = {"Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sab"};

        int soma = 0;
        for (int v : downloadsDiaros) {
            soma += v;
        }
        System.out.println("\n=== Análise de Crescimento do Arattai (7 dias) ===");
        System.out.println("[R2] Total de Downloads na Semana: " +soma);
      
        int maximo = downloadsDiaros[0];
        int min = downloadsDiaros[0];
        int diaMax = 0;
        int diaMin = 0;
        for (int i = 1; i < downloadsDiaros.length; i++) {
            if (downloadsDiaros[i] > maximo) {
                maximo = downloadsDiaros[i];
                diaMax = i;
            }
            if (downloadsDiaros[i] < min) {
                min = downloadsDiaros[i];
                diaMin = i;
            }
        }
        System.out.println("\n[R3] Analise de Extremos:\n");
        System.out.println("Dia de Pico de Downloads: " + diasDaSemana[diaMax] + " com " + maximo + " downloads.");
        System.out.println("\nDia de Mínimo de Downloads: " + diasDaSemana[diaMin] + " com " + min + " downloads.");

        int metaDiaria = 1000000;
        int metaPositiva = 0;
        System.out.println("\n[R4] Analise de Metas (Meta Diaria: 1000000):\n");
        for (int i = 0; i < downloadsDiaros.length; i++) {
            int valor = downloadsDiaros[i];
            String resultado;
            if (valor > metaDiaria) {
                resultado = "SUCESSO! ";
                metaPositiva++;
            } else {
                resultado = "Não atingiu. ";
            }
            System.out.println("  > " + diasDaSemana[i] + ": " + resultado +"( "+valor + " downloads)");
        }

        System.out.println("\n[Relatório Final] O Arattai supero a meta diaria em " + metaPositiva + " dias esta semana");
    }
}