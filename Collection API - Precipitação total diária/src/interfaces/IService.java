package interfaces;

import model.Precipitacao;

import java.time.Month;
import java.util.List;
import java.util.Map;

public interface IService {

    Map<Month, Double> totalPorMes(int ano);

    Precipitacao maiorPrecipitacaoAno(int ano);

    Precipitacao menorPrecipitacaoAno(int ano);

    Month mesMaiorPrecipitacao(int ano);

    Month mesMenorPrecipitacao(int ano);

    double mediaAnual(int ano);

    Map<Month, Double> mediaPorMes(int ano);

    List<Precipitacao> top10MaioresPrecipitacoes(int ano);
}
