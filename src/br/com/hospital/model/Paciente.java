/* S - SINGLE RESPONSABILITY PRINCIPLE (SRP)
Uma classe deve ter apenas um motivo para mudar, ou seja, deve ter uma única responsabilidade.
 
 */
package br.com.hospital.model;

import java.util.ArrayList;
import java.util.List;

/**

 */
public class Paciente {
    
    private String nome;
    private String cpf;
    private List<TesteMedico> testes = new ArrayList<>();
    
    public Paciente(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
        
    }
        public void adicionarTeste(TesteMedico teste){
            testes.add(teste);
        }
        
        public List<TesteMedico> getTestes(){
            return testes;
        }
        
        public String getNome(){
            return nome;
            
        }
        
        public String getCpf(){
            return cpf;
        }
        
}
