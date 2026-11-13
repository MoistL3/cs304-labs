package org.example;

import com.jogamp.opengl.awt.GLCanvas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Quiz1App extends JFrame implements KeyListener {
    GLCanvas glCanvas = new GLCanvas() ;
    Quiz1GlEventListener listener = new Quiz1GlEventListener() ;
    private final JButton scale = new JButton("Scale");
    private final JButton translate = new JButton("translate");
    private final JButton rotate = new JButton("rotate");

    private JTextField scaleXValue = new JTextField("scale x ");
    private JTextField scaleYValue = new JTextField(3);
    private JTextField translateXValue = new JTextField(3);
    private JTextField translateYValue = new JTextField(3);
    private JTextField rotateAngleValue = new JTextField(3);



    public static void main(String[] args) {
        new Quiz1App();
    }


    public Quiz1App(){
        setTitle("LabTask");
        setLocationRelativeTo(this);
        setSize(700,700);


        glCanvas.addGLEventListener(listener);
        glCanvas.addKeyListener(this);
        add(glCanvas, BorderLayout.CENTER);

        this.addKeyListener(this);

        setVisible(true);
        this.requestFocusInWindow();
        this.isFocusable() ;


    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            listener.translateXValue+=2;
            System.out.println("right");
        }
        glCanvas.repaint();
        if(e.getKeyCode()==KeyEvent.VK_LEFT){
            listener.translateXValue-=2 ;
            System.out.println("left");
        }
        glCanvas.repaint();

        if(e.getKeyCode()==KeyEvent.VK_UP){
            listener.scaleXValue+=0.5 ;
            listener.scaleYValue+=0.5 ;

        }
        glCanvas.repaint();


        if(e.getKeyCode()==KeyEvent.VK_SPACE){
            listener.rotateAngleValue+=2;

        }
        glCanvas.repaint();


        if(e.getKeyCode()==KeyEvent.VK_DOWN){
            listener.scaleXValue-=0.5 ;
            listener.scaleYValue-=0.5 ;

        }
        glCanvas.repaint();


    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

    }
}
