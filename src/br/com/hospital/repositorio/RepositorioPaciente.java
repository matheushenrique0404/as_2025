package br.com.hospital.repositorio;

import br.com.hospital.model.Paciente;


public interface RepositorioPaciente {
    void salvar(Paciente paciente);
    Paciente buscarPorCPF (String cpf);
}
