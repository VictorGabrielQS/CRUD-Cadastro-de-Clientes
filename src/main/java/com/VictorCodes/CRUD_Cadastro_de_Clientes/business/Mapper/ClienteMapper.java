package com.VictorCodes.CRUD_Cadastro_de_Clientes.business.Mapper;


import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO.ClienteDTORequest;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO.ClienteDTOResponse;
import com.VictorCodes.CRUD_Cadastro_de_Clientes.infrastructure.Entities.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface ClienteMapper {


    // Entidade -> DTO de resposta
    ClienteDTOResponse toDTO(Cliente cliente);


    // DTO de requisição -> Entidade
    Cliente toEntity(ClienteDTORequest clienteDTORequest);


    // Atualizar elemento do Banco
    void updateClienteFromDTO(ClienteDTORequest clienteDTORequest , @MappingTarget Cliente cliente);




}
