import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class j43_EventoItem {
    public static void main(String[] args) {

        // 1. Crear ventana
        JFrame ventana = new JFrame("j43_EventoItem - Selección de Estado");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(450, 250);
        ventana.setLayout(new FlowLayout());
        ventana.setLocationRelativeTo(null);

        // 2. Crear componentes
        JCheckBox casilla = new JCheckBox("Suscribirse al boletín de noticias");

        JLabel etiqueta = new JLabel("Estado: No suscrito");
        JLabel etiqueta2 = new JLabel("Mensaje: Esperando acción");

        JButton boton1 = new JButton("Suscribirse");
        JButton boton2 = new JButton("Cancelar suscripción");

        // 3. Evento de la casilla
        casilla.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    etiqueta.setText("Estado: ¡Suscrito con éxito!");
                } else {
                    etiqueta.setText("Estado: No suscrito");
                }
            }
        });

        // 4. Evento del botón Suscribirse
        boton1.addActionListener(e -> {
            casilla.setSelected(true);
            etiqueta.setText("Estado: ¡Suscrito con éxito!");
            etiqueta2.setText("Mensaje: Suscripción realizada");
        });

        // 5. Evento del botón Cancelar
        boton2.addActionListener(e -> {
            casilla.setSelected(false);
            etiqueta.setText("Estado: No suscrito");
            etiqueta2.setText("Mensaje: Suscripción cancelada");
        });

        // 6. Agregar componentes a la ventana
        ventana.add(casilla);
        ventana.add(etiqueta);
        ventana.add(etiqueta2);
        ventana.add(boton1);
        ventana.add(boton2);

        // 7. Mostrar ventana
        ventana.setVisible(true);
    }
}