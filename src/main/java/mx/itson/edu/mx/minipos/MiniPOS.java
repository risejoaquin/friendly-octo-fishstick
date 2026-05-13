package mx.itson.edu.mx.minipos;

import mx.itson.edu.mx.minipos.ui.VistaPrincipal;

import javax.swing.*;

/**
 * Punto de entrada de la aplicación MiniPoS.
 * Arranca el EDT de Swing y muestra la ventana principal.
 *
 * @author Equipo MiniPoS – ITSON
 */
public class MiniPOS {

    public static void main(String[] args) {
        aplicarLookAndFeel();
        SwingUtilities.invokeLater(() -> {
            VistaPrincipal ventana = new VistaPrincipal();
            ventana.setVisible(true);
        });
    }

    /**
     * Intenta aplicar Nimbus; si no está disponible, usa el Look & Feel del sistema.
     */
    private static void aplicarLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    return;
                }
            }
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Swing usará su Look & Feel por defecto
        }
    }
}
