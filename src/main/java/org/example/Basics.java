package org.example ;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public  class Basics extends JFrame implements ActionListener , MouseMotionListener , MouseListener , KeyListener {

private final JButton button1 ;
private final JButton button2 ;
private final JButton button3 ;
private final JButton button4 ;
private final JPanel panel ;
private final JTextArea textArea ;
private final JTextField textFieldMouseMotion ;
private final JTextField textFieldMouseLeftClick ;
private final JTextField textFieldMouseRightClick ;
private final JLabel labelMouseMotion ;
private final JLabel labelMouseRightClick ;
private final JLabel labelMouseLeftClick ;
private final JLabel xyCoordinates ;
private final JButton clear ;


private  int leftClicks = 0 ;
private  int rightClicks =0 ;


public Basics(){
    setTitle("Basics");
    setLocationRelativeTo(this);
    setSize(700,700);
    setLayout(new BorderLayout(100,100));


    button1=new JButton("button1") ;
    button2=new JButton("button2") ;
    button3=new JButton("button3") ;
    button4=new JButton("button4") ;
    clear = new JButton("Clear") ;
    panel = new JPanel();
    textArea = new JTextArea("") ;
    textFieldMouseMotion = new JTextField("Mouse's coordinates")  ;
    labelMouseMotion = new JLabel("Mouse's (x,y)") ;
    labelMouseRightClick = new JLabel("Right click counter") ;
    labelMouseLeftClick = new JLabel("left click counter") ;
    xyCoordinates = new JLabel("(x,y) coordinates") ;
    textFieldMouseLeftClick = new JTextField() ;
    textFieldMouseRightClick = new JTextField() ;
    panel.setLayout(new GridLayout(3,2 , 40 ,40));


    panel.add(button1) ;
    panel.add(button2) ;
    panel.add(button3) ;
    panel.add(button4) ;
    panel.add(textFieldMouseMotion) ;
    panel.add(textFieldMouseLeftClick);
    panel.add(textFieldMouseRightClick) ;
    panel.add(clear) ;
    panel.add(xyCoordinates);

    panel.add(labelMouseRightClick) ;
    panel.add(labelMouseLeftClick) ;



    add(panel , BorderLayout.NORTH) ;
    add(textArea , BorderLayout.CENTER) ;


    button1.addActionListener(this);
    button2.addActionListener(this);
    button3.addActionListener(this);
    button4.addActionListener(this);
    textFieldMouseRightClick.addActionListener(this);
    textFieldMouseLeftClick.addActionListener(this);
    clear.addActionListener(this);
    textFieldMouseMotion.addActionListener(this);



    button1.addMouseListener(this);
    button2.addMouseListener(this);
    button3.addMouseListener(this);
    button4.addMouseListener(this);
    textArea.addMouseListener(this);


    button1.addMouseMotionListener(this);
    button2.addMouseMotionListener(this);
    button3.addMouseMotionListener(this);
    button4.addMouseMotionListener(this);
    textArea.addMouseMotionListener(this);
    clear.addMouseMotionListener(this);


    panel.addKeyListener(this);
    this.addKeyListener(this);



    this.addMouseMotionListener(this);
    this.addMouseListener(this);


    setVisible(true);
    this.requestFocusInWindow();

}
    public static void main(String[] args) {
        new Basics() ;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if(e.getSource().equals(button1)){
          System.out.println("\n button1 is pressed");
          textArea.setText(textArea.getText()+ "\nbutton1");
      } else if (e.getSource().equals(button2)) {
          System.out.println("\n button2 is pressed");
          textArea.setText(textArea.getText()+ "\n button2");
      }else if (e.getSource().equals(button3)) {
          System.out.println("\n button3 is pressed");
          textArea.setText(textArea.getText()+ "\n button3");
      }else if (e.getSource().equals(button4)) {
          System.out.println("\n button4 is pressed");
          textArea.setText(textArea.getText()+ "\n button4");
      }else if(e.getSource().equals(clear)){
                textFieldMouseLeftClick.setText("");
                textFieldMouseRightClick.setText("");
                textArea.setText("");
                textFieldMouseMotion.setText("");
      }
    }



    @Override
    public void mouseDragged(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        textFieldMouseMotion.setText("(" + e.getX()+","+e.getY()+")");
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(SwingUtilities.isLeftMouseButton(e)) {
            leftClicks++;
            textFieldMouseLeftClick.setText(String.valueOf(leftClicks));
        }else if(SwingUtilities.isRightMouseButton(e)){
            rightClicks++ ;
            textFieldMouseRightClick.setText(String.valueOf(rightClicks));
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

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()==KeyEvent.VK_LEFT){
            textArea.setText(textArea.getText()+"\n left pressed");
        } else if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            textArea.setText(textArea.getText()+"\n right pressed");
        } else if(e.getKeyCode()==KeyEvent.VK_UP){
            textArea.setText(textArea.getText()+"\n up pressed");
        } else if(e.getKeyCode()==KeyEvent.VK_DOWN){
            textArea.setText(textArea.getText()+"\n down pressed");
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

    }
}


// Task : add key listener for up , down ,right , left
// add mouse listener for the clicks counter