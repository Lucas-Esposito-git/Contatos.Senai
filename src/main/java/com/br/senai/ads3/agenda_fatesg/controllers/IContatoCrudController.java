/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.br.senai.ads3.agenda_fatesg.controllers;

import com.br.senai.ads3.agenda_fatesg.domains.Contato;

/**
 *
 * @author Clayton
 */
public interface IContatoCrudController extends IContatoSearchController{
    boolean insert(Contato contato);
    boolean update(Contato contato);
    boolean delete(Contato contato);
}
