import java.awt.*;
import java.awt.event.*;
public class first extends Frame{
    public void paint(Graphics g){
        g.setColor(Color.red);
        g.drawString("chandan",50,100);
    }
    public static void main(String[] args){
        first frame=new first();
        frame.setTitle("chandan");
        frame.setSize(800,200);
        frame.setVisible(true);
        frame.setBackground(Color.white);
        frame.addWindowListener(new myclass());
    }
}
   
class myclass extends WindowAdapter{
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
}
