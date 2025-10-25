package br.com.cotiinformatica.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Entity //entidade do Spring Data JPA
@Table(name = "tb_perfil") //nome da tabela no banco de dados
public class Perfil {

    @Id //chave primária
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "nome", length = 25, nullable = false, unique = true)
    private String nome;

    //1 Perfil para MUITOS Usuários
    //mappedBy -> nome do atributo onde foi mapeada a chave estrangeira
    @OneToMany(mappedBy = "perfil")
    private List<Usuario> usuarios;
}
