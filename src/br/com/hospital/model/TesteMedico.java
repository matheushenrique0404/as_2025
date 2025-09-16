
package br.com.hospital.model;

import java.time.LocalDate;

public class TesteMedico {
    
    private String descricao;
    private LocalDate data;
    
    public TesteMedico(String descricao, LocalDate data){
        this.descricao = descricao;
        this.data = data;
    }
    
    public String getDescricao(){
        return descricao;
    }
    
    public LocalDate getData(){
        return data;
    }
    
}
