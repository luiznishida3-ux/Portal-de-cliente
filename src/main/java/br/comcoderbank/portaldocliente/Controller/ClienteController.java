package br.comcoderbank.portaldocliente.Controller;

import br.comcoderbank.portaldocliente.Entity.Cliente;
import br.comcoderbank.portaldocliente.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping
    public ResponseEntity<Cliente> salvar(@RequestBody Cliente cliente){
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteRepository.save(cliente));
    }
    @GetMapping
    public ResponseEntity<List<Cliente>> obterTodos(){
        return ResponseEntity.ok(clienteRepository.findAll());
    }
    @GetMapping("/{Id}")
    public ResponseEntity<Cliente> ProcurarPorID(@PathVariable Long Id){
        var cliente = new Cliente();
        cliente = clienteRepository.findById(Id).orElseThrow(null);
        return cliente != null ? ResponseEntity.ok(cliente) : ResponseEntity.notFound().build();
    }
    @PutMapping("/{Id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable(value = "Id") Long Id, @RequestBody Cliente cliente){
        var clienteOptional = clienteRepository.findById(Id);

        return clienteOptional.map(c -> {
                    c.setNome(cliente.getNome());
                    c.setCpf(cliente.getCpf());
                    c.setEndereco(cliente.getEndereco());
                    c.setEmail(cliente.getEmail());
                    c.setIdade(cliente.getIdade());

                    Cliente atualizado = clienteRepository.save(c);

                    return ResponseEntity.ok(atualizado);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> remover(@PathVariable Long Id){
        clienteRepository.deleteById(Id);
        return ResponseEntity.noContent().build();
    }
}
