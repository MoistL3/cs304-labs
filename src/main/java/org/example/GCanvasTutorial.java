package org.example;

import com.jogamp.opengl.awt.GLCanvas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class GCanvasTutorial  extends JFrame implements MouseListener {
    public static void main(String[] args) {
        new GCanvasTutorial() ;
    }

    public GCanvasTutorial(){
        setTitle("GCanvas tutorial");
        setLocationRelativeTo(this);
        setSize(700,700);
        setLayout(new BorderLayout(100,100));


        GLCanvas glCanvas = new GLCanvas() ;
        glCanvas.addGLEventListener(new GLCanvasTutorialListener());
        add(glCanvas,BorderLayout.CENTER);





        setVisible(true);
        this.requestFocusInWindow();

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {

    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {

    }
}
