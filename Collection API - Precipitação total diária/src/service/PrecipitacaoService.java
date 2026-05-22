package service;

import interfaces.IService;
import model.Precipitacao;

import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PrecipitacaoService implements IService {

    private List<Precipitacao> dados;

    public PrecipitacaoService(List<Precipitacao> dados) {
        this.dados = dados;
    }

    @Override
    public Map<Month, Double> totalPorMes(int ano) {

        return dados.stream()
                .filter(p -> p.getData().getYear() == ano)
                .collect(Collectors.groupingBy(
                        p -> p.getData().getMonth(),
                        Collectors.summingDouble(
                                Precipitacao::getPrecipitacao)
                ));
    }

    @Override
    public Precipitacao maiorPrecipitacaoAno(int ano) {

        return dados.stream()
                .filter(p -> p.getData().getYear() == ano)
                .max(Comparator.comparingDouble(
                        Precipitacao::getPrecipitacao))
                .orElse(null);
    }

    @Override
    public Precipitacao menorPrecipitacaoAno(int ano) {

        return dados.stream()
                .filter(p -> p.getData().getYear() == ano)
                .min(Comparator.comparingDouble(
                        Precipitacao::getPrecipitacao))
                .orElse(null);
    }

    @Override
    public Month mesMaiorPrecipitacao(int ano) {

        return totalPorMes(ano)
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    @Override
    public Month mesMenorPrecipitacao(int ano) {

        return totalPorMes(ano)
                .entrySet()
                .stream()
                .min(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    @Override
    public double mediaAnual(int ano) {

        return dados.stream()
                .filter(p -> p.getData().getYear() == ano)
                .mapToDouble(Precipitacao::getPrecipitacao)
                .average()
                .orElse(0);
    }

    @Override
    public Map<Month, Double> mediaPorMes(int ano) {

        return dados.stream()
                .filter(p -> p.getData().getYear() == ano)
                .collect(Collectors.groupingBy(
                        p -> p.getData().getMonth(),
                        Collectors.averagingDouble(
                                Precipitacao::getPrecipitacao)
                ));
    }

    @Override
    public List<Precipitacao> top10MaioresPrecipitacoes(int ano) {

        return dados.stream()
                .filter(p -> p.getData().getYear() == ano)
                .sorted(Comparator.comparingDouble(
                        Precipitacao::getPrecipitacao).reversed())
                .limit(10)
                .collect(Collectors.toList());
    }
}
