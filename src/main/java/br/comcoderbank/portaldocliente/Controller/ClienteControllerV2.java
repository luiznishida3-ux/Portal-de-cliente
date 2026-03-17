package br.comcoderbank.portaldocliente.Controller;

import br.comcoderbank.portaldocliente.DTOs.Requests.ClienteRequestDTO;
import br.comcoderbank.portaldocliente.DTOs.Responses.ClienteResponseDTO;
import br.comcoderbank.portaldocliente.DTOs.Responses.ClienteResumoResponseDTO;
import br.comcoderbank.portaldocliente.DTOs.Responses.PagedRenponse;
import br.comcoderbank.portaldocliente.Entity.Cliente;
import br.comcoderbank.portaldocliente.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v2/clientes")
public class ClienteControllerV2 {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> salvar(@Valid @RequestBody ClienteRequestDTO clienteRequestDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.salvar(clienteRequestDTO));
    }
    @GetMapping
    public PagedRenponse<ClienteResumoResponseDTO> obterClientes(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanho
    ){
        var pageable = PageRequest.of(pagina, tamanho);
        var paginaClientes = clienteService.obterClientes(pageable);

             return new PagedRenponse<>(paginaClientes);
    }
}
