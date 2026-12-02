import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class j42_EventoSimple {
    public static void main(String[] args) {

        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("j42_EventoSimple");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(400, 220);
        ventana.setLayout(new FlowLayout());

        // 2. Creamos dos botones
        JButton boton1 = new JButton("Botón 1");
        JButton boton2 = new JButton("Botón 2");

        // 3. Creamos dos etiquetas
        JLabel etiqueta1 = new JLabel("Esperando botón 1...");
        JLabel etiqueta2 = new JLabel("Esperando botón 2...");

        // 4. Evento del primer botón
        boton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                etiqueta1.setText("Presionaste el botón 1.");
            }
        });

        // 5. Evento del segundo botón
        boton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                etiqueta2.setText("Presionaste el botón 2.");
            }
        });

        // 6. Añadimos los componentes
        ventana.add(boton1);
        ventana.add(etiqueta1);

        ventana.add(boton2);
        ventana.add(etiqueta2);

        // 7. Mostramos la ventana
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}