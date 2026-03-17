package br.comcoderbank.portaldocliente.Exception;

public class ClienteJaExistenteException extends  RuntimeException {

    public ClienteJaExistenteException(String message){
        super(message);
    }
}
