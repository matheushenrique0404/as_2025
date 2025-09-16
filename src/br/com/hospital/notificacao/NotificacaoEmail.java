
package br.com.hospital.notificacao;

public class NotificacaoEmail implements Notificacao{
    public void enviar(String mensagem){
        System.out.println("E-mail " + mensagem);
               
    }
}
