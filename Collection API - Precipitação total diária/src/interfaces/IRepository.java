package interfaces;

import model.Precipitacao;
import java.util.List;

public interface IRepository {

    List<Precipitacao> carregarDados(String caminhoArquivo);
}
