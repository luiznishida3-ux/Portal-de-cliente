package br.comcoderbank.portaldocliente.DTOs.Responses;

import br.comcoderbank.portaldocliente.Entity.enums.Status;

public record ClienteResumoResponseDTO(
        Long id,
        String nome,
        Status status

){

}
