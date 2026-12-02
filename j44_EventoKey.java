import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class j44_EventoKey {
    public static void main(String[] args) {

        JFrame ventana = new JFrame("j44_EventoKey - Eventos de Teclado");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(450, 300);
        ventana.setLayout(new FlowLayout());
        ventana.setLocationRelativeTo(null);

        // Campo de texto
        JTextField campoTexto = new JTextField(20);

        // Dos etiquetas
        JLabel etiqueta = new JLabel("Escribe algo en el campo de texto...");
        JLabel etiqueta2 = new JLabel("Estado: Esperando teclado");

        // Dos botones
        JButton botonLimpiar = new JButton("Limpiar");
        JButton botonMostrar = new JButton("Mostrar texto");

        // Evento del teclado
        campoTexto.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    etiqueta.setText("¡Presionaste ENTER!");
                    etiqueta2.setText("Texto: " + campoTexto.getText());
                } else {
                    String nombreTecla =
                            KeyEvent.getKeyText(e.getKeyCode());

                    etiqueta.setText("Tecla presionada: " + nombreTecla);
                    etiqueta2.setText("Escribiendo...");
                }
            }
        });

        // Botón limpiar
        botonLimpiar.addActionListener(e -> {
            campoTexto.setText("");
            etiqueta.setText("Campo de texto limpio");
            etiqueta2.setText("Estado: Esperando teclado");
            campoTexto.requestFocus();
        });

        // Botón mostrar texto
        botonMostrar.addActionListener(e -> {
            etiqueta.setText("Texto ingresado:");
            etiqueta2.setText(campoTexto.getText());
        });

        // Agregar componentes
        ventana.add(new JLabel("Escribe aquí:"));
        ventana.add(campoTexto);

        ventana.add(etiqueta);
        ventana.add(etiqueta2);

        ventana.add(botonLimpiar);
        ventana.add(botonMostrar);

        ventana.setVisible(true);
    }
}