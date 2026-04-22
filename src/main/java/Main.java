import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Qual seu nome: ");
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Qual a sua idade: "));
        if (15<idade){
            if (idade<25){
                JOptionPane.showMessageDialog(null,nome + "\nACEITA (O)");
            }else{
                JOptionPane.showMessageDialog(null,nome + "\nNÃO ACEITA (O)");
            }
        }
        
    }
}
