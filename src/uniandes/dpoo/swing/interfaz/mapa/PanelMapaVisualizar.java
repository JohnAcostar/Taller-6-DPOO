package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Font;
import java.awt.BasicStroke;

import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel
{
    /**
     * La etiqueta donde se dibuja el mapa y se hacen las señales de los restaurantes
     */
    private JLabel labMapa;

    /**
     * La lista de restaurantes que se están dibujando en el mapa
     */
    private List<Restaurante> restaurantes;

    public PanelMapaVisualizar( )
    {
        this.labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) );
        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        add( labMapa, BorderLayout.CENTER );
    }

    @Override
    public void paint( Graphics g )
    {
        super.paint( g );
        if (restaurantes == null) return;
        Graphics2D g2d = ( Graphics2D )g;
        g2d.setRenderingHint( RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON );

        // Offset caused by the border/insets of the label inside this panel
        int offX = labMapa.getX( );
        int offY = labMapa.getY( );

        for( Restaurante r : restaurantes )
        {
            int px = offX + r.getX( );
            int py = offY + r.getY( );

            // Draw a filled red circle
            g2d.setColor( Color.RED );
            g2d.fillOval( px - 5, py - 5, 10, 10 );
            g2d.setColor( Color.DARK_GRAY );
            g2d.setStroke( new BasicStroke( 1 ) );
            g2d.drawOval( px - 5, py - 5, 10, 10 );

            // Draw the restaurant name
            g2d.setColor( Color.BLACK );
            g2d.setFont( new Font( "SansSerif", Font.BOLD, 11 ) );
            g2d.drawString( r.getNombre( ), px + 7, py + 4 );
        }
    }

    /**
     * Actualiza la lista de restaurantes y llama al método repaint() para que se actualice el mapa
     * @param nuevosRestaurantes
     */
    public void actualizarMapa( List<Restaurante> nuevosRestaurantes )
    {
        if( restaurantes != null )
        {
            this.restaurantes.clear( );
            this.restaurantes.addAll( nuevosRestaurantes );
        }
        else
        {
            this.restaurantes = nuevosRestaurantes;
        }
        repaint( );
    }
}
