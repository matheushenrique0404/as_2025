/*
DIP - DEPENDENCY INVERSION PRINCIPLE
Módulos de alto nível não devem depender
de módulos de bixo nível.
Ambos devem depender da abstração.
*/
package br.com.hospital.servico;

import br.com.hospital.model.Paciente;
import br.com.hospital.model.TesteMedico;
import br.com.hospital.notificacao.Notificacao;
import br.com.hospital.repositorio.RepositorioPaciente;

public class RegistroTesteServico {
    private RepositorioPaciente repositorio;
    private Notificacao notificacao;
    
    public RegistroTesteServico(RepositorioPaciente repositorio, Notificacao notificacao){
        this.repositorio = repositorio;
        this.notificacao = notificacao;
    }
    
    public void registrarTeste(String cpf, TesteMedico teste){
        Paciente paciente = repositorio.buscarPorCPF(cpf);
        if (paciente!= null){
            paciente.adicionarTeste(teste);
            repositorio.salvar(paciente);
            notificacao.enviar("Teste registrado para paciente: "+ paciente.getNome());
        }else{
            System.out.println("Paciente não encontrado.");
        }
    }
}
