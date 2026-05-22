package repository;

import exception.CsvInvalidoException;
import interfaces.IRepository;
import model.Precipitacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CsvRepository implements IRepository {

    @Override
    public List<Precipitacao> carregarDados(String caminhoArquivo) {

        List<Precipitacao> lista = new ArrayList<>();
        //Formato da data br
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (BufferedReader br =
                     new BufferedReader(new FileReader(caminhoArquivo))) {

            String linha;

            br.readLine();

            while ((linha = br.readLine()) != null) {

                if (linha.isBlank()) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes.length < 2) {
                    continue;
                }

                LocalDate data =
                        LocalDate.parse(partes[0], formatter);

                double precipitacao =
                        Double.parseDouble(
                                partes[1].replace(",", ".")
                        );

                lista.add(new Precipitacao(data, precipitacao));
            }

        } catch (IOException e) {
            throw new CsvInvalidoException(
                    "Erro ao ler o arquivo CSV."
            );
        }

        return lista;
    }
}
