package org.example;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;

import java.awt.*;

public class Quiz1GlEventListener extends PopupMenu implements GLEventListener {



    public double scaleXValue = 1;
    public double scaleYValue = 1;
    public double translateXValue = 0;
    public double translateYValue = 0;
    public double rotateAngleValue = 0;

    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2() ;
        gl.glClearColor(0.0f ,0.0f,0.0f,1.0f);
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glOrtho(-250, 250.0, -150.0, 150.0, -1, 1);

        gl.glMatrixMode(GL2.GL_MODELVIEW);
        gl.glLoadIdentity();
    }

    @Override
    public void dispose(GLAutoDrawable drawable) {

    }

    @Override
    public void display(GLAutoDrawable drawable) {

        GL2 gl = drawable.getGL().getGL2();
        System.out.println("works");
        drawGraph(gl);
        drawLines(gl);
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {

    }

    private void drawGraph(GL2 gl){
        float red;
        float green;
        float blue;
        gl.glClear(GL2.GL_COLOR_BUFFER_BIT);
////////////////////
//drawing the grid
        red = 0.2f;
        green = 0.2f;
        blue = 0.2f;
        gl.glColor3f(red, green, blue);
//You may notice I'm using GL_LINES here.
//Details of glBegin() will be discussed latter.
        gl.glBegin(GL2.GL_LINES);
//draw the vertical lines
        for (int x = -250; x <= 250; x += 10) {
            gl.glVertex2d(x, -150);
            gl.glVertex2d(x, 150);
        }
//draw the horizontal lines
        for (int y = -150; y <= 150; y += 10) {
            gl.glVertex2d(-250, y);
            gl.glVertex2d(250, y);
        }
        gl.glEnd();
//////////////////////////////
// draw the x-axis and y-axis
        red = 0.0f;
        green = 0.2f;
        blue = 0.4f;
        gl.glColor3f(red, green, blue);
        gl.glBegin(GL2.GL_LINES);
//line for y-axis
        gl.glVertex2d(0, 140);
        gl.glVertex2d(0, -140);
//line for x-axis
        gl.glVertex2d(240, 0);
        gl.glVertex2d(-240, 0);
        gl.glEnd();
/////////////////////
// draw arrow heads
        gl.glBegin(GL2.GL_TRIANGLES);
        gl.glVertex2d(0, 150);
        gl.glVertex2d(-5, 140);
        gl.glVertex2d(5, 140);
        gl.glVertex2d(0, -150);
        gl.glVertex2d(-5, -140);
        gl.glVertex2d(5, -140);
        gl.glVertex2d(250, 0);
        gl.glVertex2d(240, -5);
        gl.glVertex2d(240, 5);
        gl.glVertex2d(-250, 0);
        gl.glVertex2d(-240, -5);
        gl.glVertex2d(-240, 5);
        gl.glEnd();
    }


    private void drawLines(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);
        gl.glLineWidth(2f);

        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(-60, 30);
            gl.glVertex2d(-30, 30);
            gl.glEnd();
        }

        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(-60, 30);
            gl.glVertex2d(-60, 10);
            gl.glEnd();
        }
        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(-20, 10);
            gl.glVertex2d(-60, 10);
            gl.glEnd();
        }
        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(-20, 10);
            gl.glVertex2d(-20, -10);
            gl.glEnd();
        }

        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(-20, -10);
            gl.glVertex2d(-50, -10);
            gl.glEnd();
        }


        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(30, 50);
            gl.glVertex2d(10, 50);
            gl.glEnd();
        }

        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(10, 10);
            gl.glVertex2d(10, 50);
            gl.glEnd();
        }

        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(10, 10);
            gl.glVertex2d(30, 10);
            gl.glEnd();
        }

     {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(30,20 );
            gl.glVertex2d(30, 10);
            gl.glEnd();
        }

        {   // خط
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(30,20 );
            gl.glVertex2d(10, 20);
            gl.glEnd();
        }




        gl.glPopMatrix();
    }



}


