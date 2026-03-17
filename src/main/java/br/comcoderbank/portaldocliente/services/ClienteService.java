package br.comcoderbank.portaldocliente.services;

import br.comcoderbank.portaldocliente.DTOs.Requests.ClienteRequestDTO;
import br.comcoderbank.portaldocliente.DTOs.Responses.ClienteResponseDTO;
import br.comcoderbank.portaldocliente.DTOs.Responses.ClienteResumoResponseDTO;
import br.comcoderbank.portaldocliente.Entity.Cliente;
import br.comcoderbank.portaldocliente.Entity.enums.Status;
import br.comcoderbank.portaldocliente.Exception.ClienteJaExistenteException;
import br.comcoderbank.portaldocliente.Repository.ClienteRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {


    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteResponseDTO salvar(final ClienteRequestDTO clienteRequestDTO){

        verificarCpfDuplicado(clienteRequestDTO);

        Cliente clienteEntity = new Cliente();

        BeanUtils.copyProperties(clienteRequestDTO,clienteEntity);

        clienteEntity.setStatus(Status.ATIVO);

        clienteRepository.save(clienteEntity);

        return new ClienteResponseDTO(clienteEntity.getId(),
          clienteEntity.getStatus(),
          clienteEntity.getCriadoPeloUsuario(),
          clienteEntity.getCriadoDataEHora(),
          null,
          null
        );
    }
    private void verificarCpfDuplicado(final ClienteRequestDTO clienteRequestDTO){
        final var numeroCpf = clienteRequestDTO.cpf();
        if(clienteRepository.existsByCpf(numeroCpf)){
            throw new ClienteJaExistenteException("Cliente com numero de cpf " + numeroCpf + "já existente");
        }
    }
    public Page<ClienteResumoResponseDTO> obterClientes(Pageable pageable){
        return clienteRepository.findAll(pageable).map(this::converteparaclienteResumoDTO);
    }

    private ClienteResumoResponseDTO converteparaclienteResumoDTO(Cliente cliente) {
        return new ClienteResumoResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getStatus()
        );
    }
}
