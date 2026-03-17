package br.comcoderbank.portaldocliente.DTOs.Responses;

import br.comcoderbank.portaldocliente.Entity.enums.Status;

public record ClienteResponseDTO (

    Long Id,

    Status status,

    String CriadoPeloUsuario,

    String criadoDataEHora,

    String EditadoPeloUsuario,

    String EditadoDataEHora
    )
{ }
