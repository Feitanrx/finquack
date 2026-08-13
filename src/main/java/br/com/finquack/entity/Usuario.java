package br.com.finquack.entity;


import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Usuario extends PanacheEntity {

    public String nome;

    @Column(unique = true, nullable = false)
    public String email;

    public String senha;

    public String getNome() {
        return nome;
    }
}
