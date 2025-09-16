/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.hospital.repositorio;

import br.com.hospital.model.Medico;

public interface RepositorioMedico {
    
    void salvar (Medico medico);
    Medico buscarPorCPF (String crm);
    
}
