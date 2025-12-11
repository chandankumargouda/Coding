import java.awt.*;
import java.awt.event.*;
public class House extends Frame{
    public void paint(Graphics g){
        g.setColor(Color.white);
        g.drawString("House",400,50);

        g.setColor(Color.orange);
        g.fillRect(300,250,500,500);

        g.setColor(Color.white);
        g.fillRect(350,330,120,120);

        g.setColor(Color.black);
        g.drawLine(370,370,370,120);

        g.setColor(Color.white);
        g.fillRect(630,330,120,120);

        g.setColor(Color.white);
        g.fillRect(500,400,100,350);
    }
    public static void main(String[] args){
        House frame=new House();
        frame.setSize(300,200);
        frame.setVisible(true);
        frame.setBackground(Color.black);
        frame.addWindowListener(new myclass());
    }
}
 class myclass extends WindowAdapter{
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
}