import model.Precipitacao;
import repository.CsvRepository;
import service.PrecipitacaoService;

import java.time.Month;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        //csv
        String caminho = "dados_acarau_2025.csv";

        CsvRepository repository = new CsvRepository();

        List<Precipitacao> dados =
                repository.carregarDados(caminho);

        PrecipitacaoService service =
                new PrecipitacaoService(dados);

        int ano = 2025;

        System.out.println("Total por mês");

        Map<Month, Double> totalMes =
                service.totalPorMes(ano);

        totalMes.forEach((mes, total) ->
                System.out.println(mes + ": " + total + " mm"));

        System.out.println();

        System.out.println("Maior Precipitação: ");
        System.out.println(service.maiorPrecipitacaoAno(ano));

        System.out.println();

        System.out.println("Menor Precipitação: ");
        System.out.println(service.menorPrecipitacaoAno(ano));

        System.out.println();

        System.out.println("Mês de Maior Precipitação:");
        System.out.println(service.mesMaiorPrecipitacao(ano));

        System.out.println();

        System.out.println("Mês de Menor Precipitação:");
        System.out.println(service.mesMenorPrecipitacao(ano));

        System.out.println();

        System.out.println("=Média Anual: ");
        System.out.println(service.mediaAnual(ano) + " mm");

        System.out.println();

        System.out.println("Média Mensal: ");

        Map<Month, Double> medias =
                service.mediaPorMes(ano);

        medias.forEach((mes, media) ->
                System.out.println(mes + ": " + media + " mm"));

        System.out.println();

        System.out.println("Maiores Precipitações: ");

        List<Precipitacao> top10 =
                service.top10MaioresPrecipitacoes(ano);

        top10.forEach(System.out::println);
    }
}
