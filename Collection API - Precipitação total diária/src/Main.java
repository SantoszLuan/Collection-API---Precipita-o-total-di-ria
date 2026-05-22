import interfaces.IRepository;
import interfaces.IService;
import model.Precipitacao;
import repository.CsvRepository;
import service.PrecipitacaoService;
import util.MesUtil;

import java.time.Month;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String caminho =
                "dados/dados_acarau_2025.csv";

        IRepository repository =
                new CsvRepository();

        List<Precipitacao> dados =
                repository.carregarDados(caminho);

        IService service =
                new PrecipitacaoService(dados);

        int ano = 2025;

        System.out.println("Total por mês: ");

        Map<Month, Double> totalMes =
                service.totalPorMes(ano);

        totalMes.forEach((mes, total) ->
                System.out.println(
                        MesUtil.traduzirMes(mes)
                                + ": "
                                + total
                                + " mm"
                ));

        System.out.println();

        System.out.println("Maior Precipitação: ");
        System.out.println(
                service.maiorPrecipitacaoAno(ano)
        );

        System.out.println();

        System.out.println("Menor Precipitação: ");
        System.out.println(
                service.menorPrecipitacaoAno(ano)
        );

        System.out.println();

        System.out.println(
                "Mês de Maior Precipitação: "
        );

        System.out.println(
                MesUtil.traduzirMes(
                        service.mesMaiorPrecipitacao(ano)
                )
        );

        System.out.println();

        System.out.println(
                "Mês de Maior Precipitação: "
        );

        System.out.println(
                MesUtil.traduzirMes(
                        service.mesMenorPrecipitacao(ano)
                )
        );

        System.out.println();

        System.out.println("Média Anual: ");

        System.out.println(
                service.mediaAnual(ano) + " mm"
        );

        System.out.println();

        System.out.println("Média Mensal: ");

        Map<Month, Double> medias =
                service.mediaPorMes(ano);

        medias.forEach((mes, media) ->
                System.out.println(
                        MesUtil.traduzirMes(mes)
                                + ": "
                                + media
                                + " mm"
                ));

        System.out.println();

        System.out.println(
                "Maiores Precipitações: "
        );

        List<Precipitacao> top10 =
                service.top10MaioresPrecipitacoes(ano);

        top10.forEach(System.out::println);
    }
}
