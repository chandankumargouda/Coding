import java.awt.*;
import java.awt.event.*;
public class Flag extends Frame{
    public void paint(Graphics g){
        g.setColor(Color.white);
        g.drawString("Indian Flag",400,50);

        g.setColor(Color.white);
        g.drawLine(250,100,250,750);

        g.setColor(Color.orange);
        g.fillRect(250,100,400,100);

        g.setColor(Color.white);
        g.fillRect(250,200,400,100);

        g.setColor(Color.green);
        g.fillRect(250,300,400,100);

        g.setColor(Color.blue);
        g.fillOval(400,220,70,70);

    }
    public static void main(String[] args){
        Flag frame=new Flag();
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