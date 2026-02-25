/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br.senai.ads3.agenda_fatesg.controllers;

import com.br.senai.ads3.agenda_fatesg.domains.Contato;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Clayton
 */
public class ContatoController implements IContatoCrudController{

    final String fileName = "Agenda.txt";

    @Override
    public boolean insert(Contato contato) {
        try {
            File arquivo = new File(fileName);

            if (!arquivo.exists()) {
                arquivo.createNewFile();
            }

            List<String> linhas = java.nio.file.Files.readAllLines(arquivo.toPath());

            for (String linha : linhas) {

                if (linha.trim().isEmpty()) continue;

                String[] registro = linha.split(";");


                if (registro.length >= 4) {
                    String nomeSalvo = registro[0];
                    String status = registro[3];

                    if (nomeSalvo.equalsIgnoreCase(contato.getNome())
                            && status.equalsIgnoreCase("ativo")) {
                        JOptionPane.showMessageDialog(null, "Erro: O nome '" + contato.getNome() + "' já está cadastrado!");
                        return false;
                    }
                }
            }


            String novoRegistro = contato.getNome() + ";"
                    + contato.getEmail() + ";"
                    + contato.getTelefone() + ";ativo";

            java.nio.file.Files.write(
                    arquivo.toPath(),
                    java.util.Arrays.asList(novoRegistro),
                    java.nio.file.StandardOpenOption.APPEND
            );

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage());
            return false;
        }    }

    @Override
    public boolean update(Contato contato) {
        try {
            File arquivo = new File(fileName);
            if (!arquivo.exists()) return false;

            List<String> linhas = java.nio.file.Files.readAllLines(arquivo.toPath());
            List<String> novasLinhas = new ArrayList<>();
System.out.println(contato.getNome()+contato.getEmail());
            for (String linha : linhas) {
                String[] registro = linha.split(";");
                if (registro.length >= 1 && registro[0].equalsIgnoreCase(contato.getNome())) {
                    String linhaAtualizada = contato.getNome() + ";"
                            + contato.getEmail() + ";"
                            + contato.getTelefone() + ";ativo";
                    novasLinhas.add(linhaAtualizada);
                } else {
                    System.out.println("entrei aqui");
                    novasLinhas.add(linha);
                }
            }
            System.out.println(contato.getNome()+contato.getEmail());
            java.nio.file.Files.write(arquivo.toPath(), novasLinhas);
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Contato contato) {
        try {
            File arquivo = new File(fileName);
            if (!arquivo.exists()) return false;

            List<String> linhas = java.nio.file.Files.readAllLines(arquivo.toPath());

            // Limpamos o que veio da tela para comparação
            String nomeBusca = contato.getNome().trim();
            String emailBusca = contato.getEmail().trim();
            String telBusca = contato.getTelefone().replaceAll("\\D", "");

            boolean removeu = linhas.removeIf(l -> {
                String[] d = l.split(";");
                if (d.length < 3) return false;

                // No arquivo a ordem é: 0:Nome, 1:Email, 2:Telefone
                String nomeArq = d[0].trim();
                String emailArq = d[1].trim();
                String telArq = d[2].trim().replaceAll("\\D", "");

                return nomeArq.equalsIgnoreCase(nomeBusca) &&
                        emailArq.equalsIgnoreCase(emailBusca) &&
                        telArq.equals(telBusca);
            });

            if (removeu) {
                java.nio.file.Files.write(arquivo.toPath(), linhas);
            }
            return removeu;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<Contato> searchAll() {
        List<Contato> result = new ArrayList<>();

        try {
            File arquivo = new File(fileName);

            if (!arquivo.exists()) {
                arquivo.createNewFile();
            }

            BufferedReader leitor = new BufferedReader(new FileReader(arquivo));
            String linha;

            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(";");

                if (dados.length >= 4 && dados[3].equalsIgnoreCase("ativo")) {
                    Contato contato = new Contato(dados[0], dados[1], dados[2]);
                    result.add(contato);
                }
            }

            leitor.close();

            Collections.reverse(result);

        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao ler arquivo");
        }

        return result;
    }

    @Override
    public boolean exists(Contato contato) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
