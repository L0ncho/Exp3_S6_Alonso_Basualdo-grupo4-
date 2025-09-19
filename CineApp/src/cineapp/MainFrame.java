package cineapp;

import CRUD.AgregarPelicula;
import java.awt.BorderLayout;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Clase que reprenseta la ventana principal de la aplicacion
 * @author alons
 */
public class MainFrame extends JFrame {
    /**
     * Construcotr de la calase, con parametros como el tamaño de la ventana, opcion para terminar el proceso de ejecucion del codigo al cerrar la ventana
     */
    public MainFrame() {
        setTitle("Cine - Gestion de Peliculas");
        setSize(400, 300); // tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // cerrar la aplicacion al cerrar la ventana
        setLocationRelativeTo(null); // centrar la ventana en la pantalla

        // crear la barra de herramientas
        JToolBar toolbar = new JToolBar();
        add(toolbar, BorderLayout.NORTH);

        // CREAR BOTONOES PAR ALA BARRA DE HERRAMIENTAS
        JButton addButton = new JButton("Agregar");
        JButton editButton = new JButton("Editar");
        JButton deleteButton = new JButton("Eliminar");

        //Añadir botones a la barra de herramientas
        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);

        /**
         * Este metodo, añade un ActionListener al boton agregrar para mostrar la leyenda, agregarpelicula
         */
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AgregarPelicula agregarPelicula = new AgregarPelicula(MainFrame.this);
                //hacer visible el dialogo
                agregarPelicula.setVisible(true);
            }
        });
        //hacer visible el cuadro de dialogo
        setVisible(true);

    }
}
