package com.VictorCodes.CRUD_Cadastro_de_Clientes.infrastructure.Repositorys;



import com.VictorCodes.CRUD_Cadastro_de_Clientes.infrastructure.Entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ClienteRepository extends JpaRepository<Cliente ,Integer> {
    Cliente findByNome(String nome);
}
