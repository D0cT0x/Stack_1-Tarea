import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextArea txtMensaje;
    private JButton btnInsertar;
    private JTextArea txtResultado;
    private JPanel principal;
    private JButton btnPeek;
    private JButton btnPop;
    private JLabel lblElementosPila;
    private JLabel lblPeek;
    private JLabel lblPop;

    Pila pila = new Pila();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    private void actualizarCantidad() {
        lblElementosPila.setText("Elementos en la pila: " + pila.tamaño());
    }

    public Ventana() {
        btnInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String titulo = txtTitulo.getText();
                String mensaje = txtMensaje.getText();

                try {
                    int codigo = Integer.parseInt(txtCodigo.getText());

                    Publicacion post = new Publicacion(codigo, titulo, mensaje);
                    pila.push(post);
                    txtResultado.setText(pila.toString());
                    actualizarCantidad();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "El código debe ser un número entero y no debe contener letras. Por favor, ingrese de nuevo.");
                    txtCodigo.setText("");
                    txtCodigo.requestFocus();
                }
            }
        });
        btnPeek.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try {
                    String elem = String.valueOf(pila.peek());
                    lblPeek.setText(elem);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "La pila sin elementos");
                }
            }
        });
        btnPop.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String elem = String.valueOf(pila.pop());
                    lblPop.setText(elem);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "La pila esta vacia");
                }
                txtResultado.setText(pila.toString());
                actualizarCantidad();
            }
        });
    }
}
