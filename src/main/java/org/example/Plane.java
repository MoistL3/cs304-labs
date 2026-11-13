package org.example;

import com.jogamp.opengl.awt.GLCanvas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Plane extends JFrame implements ActionListener, KeyListener , MouseListener {

    public GLCanvas glCanvas = new GLCanvas();
    private PlaneGLEventListener listener = new PlaneGLEventListener();

    private final JButton scale = new JButton("Scale");
    private final JButton translate = new JButton("translate");
    private final JButton rotate = new JButton("rotate");

    private JTextField scaleXValue = new JTextField("scale x ");
    private JTextField scaleYValue = new JTextField(3);
    private JTextField translateXValue = new JTextField(3);
    private JTextField translateYValue = new JTextField(3);
    private JTextField rotateAngleValue = new JTextField(3);
    private final JPanel panel = new JPanel() ;


    public static void main(String[] args) {
        new Plane();
    }

    public Plane(){


        glCanvas.addGLEventListener(listener);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);
        add(glCanvas, BorderLayout.CENTER);

        scale.addActionListener(this);
        translate.addActionListener(this);
        rotate.addActionListener(this);

        panel.setLayout(new GridLayout(3, 3));
        panel.add(scaleXValue);
        panel.add(scaleYValue);
        panel.add(scale);
        panel.add(translateXValue);
        panel.add(translateYValue);
        panel.add(translate);
        panel.add(rotateAngleValue);
        panel.add(new JLabel());   // خانة فاضية
        panel.add(rotate);
        add(panel, BorderLayout.SOUTH);
        this.addKeyListener(this);
        glCanvas.addKeyListener(this);



        setVisible(true);
        this.requestFocusInWindow();

    }



    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("sdfghjklkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkk");
        try {
            if (e.getSource().equals(scale)) {
                System.out.println("Scale");
                listener.scaleXValue = Double.parseDouble(scaleXValue.getText());
                listener.scaleYValue = Double.parseDouble(scaleYValue.getText());
            } else if (e.getSource().equals(translate)) {
                System.out.println("Translate");
                listener.translateXValue = Double.parseDouble(translateXValue.getText());
                listener.translateYValue = Double.parseDouble(translateYValue.getText());
            } else if (e.getSource().equals(rotate)) {
                System.out.println("Rotate");
                listener.rotateAngleValue = Double.parseDouble(rotateAngleValue.getText());
            }
            glCanvas.repaint();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }


    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            listener.translateXValue+=1 ;
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getClickCount()==2){
            listener.scaleXValue+=4 ;
        }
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
