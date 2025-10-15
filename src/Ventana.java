import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static java.lang.Integer.parseInt;

public class Ventana {
    private JComboBox cboRutas;
    private JTextField txtNombre;
    private JTextField txtCedula;
    private JTextField txtBoletos;
    private JButton btnComprar;
    private JTextArea txtCompraRealizada;
    private JPanel Principal;
    private JLabel txtDisponibles;
    private JLabel txtVendidas;
    private JLabel txtTotal;
    private int disponibles;
    private int vendidos;
    private int total;
    private final ColaCompra cola = new ColaCompra();
    private ArrayList<String> listaCedulas;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public Ventana() {
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ruta = cboRutas.getSelectedItem().toString();
                String nombre = txtNombre.getText();
                String cedula = txtCedula.getText();
                int numBoletos = parseInt(txtBoletos.getText());
                if (numBoletos > 5 || numBoletos < 0){
                    txtBoletos.setText("");
                    JOptionPane.showMessageDialog(null, "Solo puedes comprar hasta 5 boletos");

                }


                Compra compra = new Compra(ruta, nombre, cedula, numBoletos);
                cola.encolar(compra);
                txtCompraRealizada.setText(cola.toString());
                System.out.println(compra);


            }
        });


    }

}
