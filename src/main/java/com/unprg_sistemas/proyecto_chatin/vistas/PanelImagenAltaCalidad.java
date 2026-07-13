package com.unprg_sistemas.proyecto_chatin.vistas;


import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;


public class PanelImagenAltaCalidad extends JPanel {
        private BufferedImage imagen;

        public PanelImagenAltaCalidad() {
            try {
                
                setLocation(0, 0);
                File archivo = new File("src/main/java/imagenes/apartment.png");
                imagen = ImageIO.read(archivo);
            } catch (IOException e) {
                System.out.println("Error al cargar la imagen. Verifica la ruta.");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2d = (Graphics2D) g.create();

            // Activación estricta de la alta calidad de renderizado
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

            // Dibujar la imagen escalada para que ocupe casi todo el panel
            // Puedes cambiar '500, 500' por las dimensiones que desees
            g2d.drawImage(imagen, 0, 0 , 220, 220, this);

            g2d.dispose(); // Liberar recursos
        }
    }


