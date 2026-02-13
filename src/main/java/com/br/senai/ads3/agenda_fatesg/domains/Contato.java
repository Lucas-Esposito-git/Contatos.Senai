package com.br.senai.ads3.agenda_fatesg.domains;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author CLAYTON.MARQUES
 */

@Data
public class Contato {
    private Long id;
    private String nome;
    private String email;
    private String telefone;

    public Contato(){

    }

    public Contato(String nome, String email, String telefone){
        this.email = email;
        this.nome = nome;
        this.telefone = telefone;
    }

    public Contato(Long id, String nome, String email, String telefone){
        this.email = email;
        this.nome = nome;
        this.telefone = telefone;
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
