package repository;

import model.Precipitacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CsvRepository {

    public List<Precipitacao> carregarDados(String caminhoArquivo) {

        List<Precipitacao> lista = new ArrayList<>();
        //formato da data
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (BufferedReader br =
                     new BufferedReader(new FileReader(caminhoArquivo))) {

            String linha;

            br.readLine();

            while ((linha = br.readLine()) != null) {

                String[] partes = linha.split(",");

                LocalDate data =
                        LocalDate.parse(partes[0], formatter);

                double precipitacao =
                        Double.parseDouble(partes[1]);

                lista.add(new Precipitacao(data, precipitacao));
            }
        //Mensagem de rrro
        } catch (IOException e) {
            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }

        return lista;
    }
}
