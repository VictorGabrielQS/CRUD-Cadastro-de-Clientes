package com.VictorCodes.CRUD_Cadastro_de_Clientes.controller;

import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.ClienteService;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO.ClienteDTORequest;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO.ClienteDTOResponse;
import jakarta.websocket.server.PathParam;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/cliente")
public class ClienteController {
    private final ClienteService clienteService;



    // Cria Cliente

    @PostMapping
    public ResponseEntity<ClienteDTOResponse> criarCliente(@RequestBody ClienteDTORequest clienteDTORequest){
        return ResponseEntity.ok(clienteService.criarCliente(clienteDTORequest));
    }


    // Lista Cliente Paginado

    @GetMapping
    public Page<ClienteDTOResponse> listarClientesPaginado(@RequestParam int page , @RequestParam int size){
        return clienteService.listarClientesPaginado(page , size);
    }


    // Buscar Cliente Por nome

    @GetMapping("/nome")
    public ResponseEntity<ClienteDTOResponse> buscarClientePorNome(@RequestParam(name = "nome") String nome ){
        return ResponseEntity.ok(clienteService.buscarClientePorNome(nome));
    }


    // Atualizar Cliente

    @PutMapping
    public ResponseEntity<ClienteDTOResponse> atualizarCliente(@PathVariable Integer id , @RequestBody ClienteDTORequest clienteDTORequest){
        return ResponseEntity.ok(clienteService.atualizarCliente(id, clienteDTORequest));
    }


    // Deleta Cliente

    public ResponseEntity<Void> deletarCliente(@PathVariable Integer id){
        return ResponseEntity.ok().build();
    }


}
