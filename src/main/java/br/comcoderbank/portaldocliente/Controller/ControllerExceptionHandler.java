package br.comcoderbank.portaldocliente.Controller;

import br.comcoderbank.portaldocliente.Exception.ClienteJaExistenteException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.net.URI;
import java.util.HashMap;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler({ClienteJaExistenteException.class})
    @ResponseBody
    @ResponseStatus(HttpStatus.CONFLICT)
    public ProblemDetail conflict(final Throwable exception){
         var exceptionMessage = exception.getMessage();
        var problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,exceptionMessage);

        problemDetail.setTitle("conflict CPF já existente");
        problemDetail.setType(URI.create("https://www.coderbank.com.br/fordevs/docs/erros/conflict"));
        return problemDetail;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleValidation(final MethodArgumentNotValidException ex){
        final var errors = builderHashMapValidationErros(ex);

        var problemDetail =  ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,errors.toString());
        problemDetail.setTitle("Data sent in the request is invalid");
        problemDetail.setType(URI.create("https://www.coderbank.com.br/fordevs/docs/erros/invalids-requests"));
        return problemDetail;
    }

    private static HashMap<Object, Object> builderHashMapValidationErros(MethodArgumentNotValidException ex) {
        final var errors = new HashMap<>();
        ex.getBindingResult().getAllErrors()
                .forEach((error) -> {
                    var fielName = ((FieldError) error).getField();
                    var errorMessage = error.getDefaultMessage();
                    errors.put(fielName,errorMessage);
                });
        return errors;
    }
}
