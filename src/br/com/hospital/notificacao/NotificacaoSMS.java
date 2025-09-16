/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.hospital.notificacao;

/**
 *
 * @author davi.vieiras
 */
public class NotificacaoSMS implements Notificacao{
    public void enviar(String mensagem){
        System.out.println("SMS: " + mensagem);
        
        
    }
}

/*LSP LISKOV SUBSTITUITION PRINCIPLE
  Ambas Notificações (email, sms) podem substituir Notificação sem quebrar o sistema
*/