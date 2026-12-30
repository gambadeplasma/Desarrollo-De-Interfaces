package mansionzombiegrafica.ventanas;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class FondoImagen {

    private FondoImagen() {
    }

    public static void aplicar(JPanel panel, String rutaImagen, Object constraints) {
        URL url = FondoImagen.class.getResource(rutaImagen);
        if (url == null) {
            return;
        }

        int ancho = panel.getWidth();
        int alto = panel.getHeight();
        if (ancho <= 0 || alto <= 0) {
            return;
        }

        Image imagenEscalada = new ImageIcon(url).getImage()
                .getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);

        JLabel fondo = new JLabel(new ImageIcon(imagenEscalada)) {
            @Override
            public void setBounds(int x, int y, int width, int height) {
                Container padre = getParent();
                if (padre != null) {
                    super.setBounds(0, 0, padre.getWidth(), padre.getHeight());
                } else {
                    super.setBounds(x, y, width, height);
                }
            }

            @Override
            public Dimension getPreferredSize() {
                return new Dimension(0, 0);
            }

            @Override
            public Dimension getMinimumSize() {
                return new Dimension(0, 0);
            }

            @Override
            public Dimension getMaximumSize() {
                return new Dimension(0, 0);
            }
        };

        hacerTransparente(panel);
        panel.add(fondo, constraints);
        panel.setComponentZOrder(fondo, panel.getComponentCount() - 1);
        panel.doLayout();
    }

    private static void hacerTransparente(Container contenedor) {
        if (contenedor instanceof JPanel panel) {
            panel.setOpaque(false);
        }
        for (Component componente : contenedor.getComponents()) {
            if (componente instanceof Container hijo) {
                hacerTransparente(hijo);
            }
        }
    }
}
