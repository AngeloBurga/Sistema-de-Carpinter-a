package com.unprg_sistemas.proyecto_chatin.vistas;

import static com.unprg_sistemas.proyecto_chatin.vistas.Main.content;
import static com.unprg_sistemas.proyecto_chatin.vistas.Main.contentLogo;
import java.awt.BorderLayout;
import javax.swing.JPanel;

public class Paneles {

    public static void ShowJPanel(JPanel p) {
        p.setSize(1320, 680);
        p.setLocation(0, 0);

        content.removeAll();
        content.add(p, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
    
    public static void PanelIcon(JPanel p){
        p.setSize(300, 240);
        p.setLocation(0, 0);

        contentLogo.removeAll();
        contentLogo.add(p, BorderLayout.CENTER);
        contentLogo.revalidate();
        contentLogo.repaint();
    }
    
    public static void InitContent() {
        ShowJPanel(new Inicio());
        PanelIcon(new PanelImagenAltaCalidad());
    }
}
