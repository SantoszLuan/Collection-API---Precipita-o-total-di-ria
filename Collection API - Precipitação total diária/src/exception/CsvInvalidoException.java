package exception;

public class CsvInvalidoException extends RuntimeException {

    public CsvInvalidoException(String mensagem) {
        super(mensagem);
    }
}
