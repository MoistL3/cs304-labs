package org.example;

import com.jogamp.opengl.awt.GLCanvas;

import javax.swing.*;
import java.awt.*;

public class GCanvasTutorial  extends JFrame {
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

}
