package br.comcoderbank.portaldocliente.DTOs.Requests;

import br.comcoderbank.portaldocliente.Entity.enums.Status;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

public record ClienteRequestDTO (


        @NotBlank(message = "O campo nome é obrigatorio")
        @Size(message = "O campo nome deve ter pelo menos 3 caracteres.",min = 3)
    String nome,

    @NotBlank(message = "O campo CPF é invalido")
    @CPF(message = "O campo CPF precisa ser valido")
    String cpf,

    Status status,

    @NotBlank(message = "O campo email é obrigatorio")
    @Email(message = "O campo email precisa ser Valido")
    String email,

    String endereco,

    @Min(message = "A Idade minima precisa ser igual ou maior a 18 anos",value = 18) @Max(message = "A Idade maxima precisa ser igual a 18 anos",value = 65)
    Integer idade
    )
{
}
