package loginjoptionatividade;

import javax.swing.JOptionPane;

public class LoginJOptionAtividade {

    public static void main(String[] args) {

        conta();

    }

    public static void conta() {
        
        JOptionPane.showMessageDialog(null, "Solicitação de login");

        String nome = JOptionPane.showInputDialog("digite seu login:");

        String senha = JOptionPane.showInputDialog("digite sua senha:");

        if (nome.equals("admin") && senha.equals("1313")) {
            
            
            JOptionPane.showMessageDialog(null,"Login realizado com sucesso!");

        } else {
            
            JOptionPane.showMessageDialog(null, "Login ou senha inválidos");
        }

    }

}
