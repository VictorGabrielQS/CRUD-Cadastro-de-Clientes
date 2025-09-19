package com.VictorCodes.CRUD_Cadastro_de_Clientes.business;

import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO.ClienteDTORequest;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO.ClienteDTOResponse;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.Mapper.ClienteMapper;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.infrastructure.Entities.Cliente;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.infrastructure.Repositorys.ClienteRepository;
import jakarta.transaction.Transactional;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper mapper;


    //Criar
    public ClienteDTOResponse criarCliente(ClienteDTORequest clienteDTORequest){

        // DTO de entrada -> Entidade
        Cliente cliente = mapper.toEntity(clienteDTORequest);

        // Salva no banco
        Cliente salvo = clienteRepository.save(cliente);

        // Entidade -> DTO de saída
        return mapper.toDTO(salvo);
    }



    //Lista Paginada
    public Page<ClienteDTOResponse> listarClientesPaginado(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Cliente> clientes = clienteRepository.findAll(pageable);

        return clientes.map(mapper::toDTO);
    }



    // Buscar por Nome
    public ClienteDTOResponse buscarClientePorNome(String nome){
        Cliente cliente = clienteRepository.findByNome(nome); // retorna a entidade
        return mapper.toDTO(cliente); // converte para DTO
    }



    // Atualizar
    public ClienteDTOResponse atualizarCliente(Integer id , ClienteDTORequest clienteDTORequest) {

        // Procura se o Cliente existe
        Cliente clienteExistente = clienteRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Cliente Não Encontrado."));

        //Atualizar campo da entidade existente: dadosNovos , dadosAntigos
        mapper.updateClienteFromDTO(clienteDTORequest , clienteExistente);


        // Salva a entidade Atualizada
        Cliente clienteAtualizado = clienteRepository.save(clienteExistente);

        // Converte para DTO de resposta
        return mapper.toDTO(clienteAtualizado);
    }


    // Deletar
    @Transactional
    public void deletarCliente(Integer id){
        clienteRepository.deleteById(id);
    }




}
