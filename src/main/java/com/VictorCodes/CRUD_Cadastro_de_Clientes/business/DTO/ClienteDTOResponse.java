package com.VictorCodes.CRUD_Cadastro_de_Clientes.business.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ClienteDTOResponse {

    private String nome;

    private String email;

    private String telefone;


}
