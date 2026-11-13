package org.example;

import com.jogamp.opengl.GL;
import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;

import java.awt.*;

public class GLCanvasTutorialListener extends PopupMenu implements GLEventListener {
    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2() ;
        gl.glClearColor(0.0f ,0.0f,0.0f,1.0f);
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glOrtho(-250.0, 250.0, -150.0, 150.0, -1, 1);

    }

    @Override
    public void dispose(GLAutoDrawable drawable) {

    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2() ;
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);



        gl.glPointSize(13.0f);
        gl.glColor3f(1.0f,0.0f,0.0f);

        gl.glBegin(GL.GL_POINTS);
        gl.glVertex2i(3,130);
        gl.glEnd();

      /*  gl.glPointSize(66.0f);
        gl.glColor3f(0.0f, 2.0f , 0.0f);

        gl.glBegin(GL.GL_POINTS);
        gl.glVertex2i(5,5);
        gl.glEnd();*/


     /*   gl.glColor3f(0.0f , 0.0f , 1.0f);
        gl.glBegin(GL.GL_TRIANGLES);
        gl.glVertex2i(100 , 0);
        gl.glVertex2i(-100 , 0);
        gl.glVertex2i(0 , 100);
        gl.glEnd();*/


        gl.glColor3f(1.3f , 4f,2f);
        gl.glBegin(GL.GL_LINES);
        gl.glVertex2i(100,0);
        gl.glVertex2i(-100,0);
        gl.glVertex2i(100,0);
        gl.glVertex2i(0,100);
        gl.glVertex2i(0,100);
        gl.glVertex2i(-100,0);
        gl.glEnd();


         double THREE_SIXTY = 2*Math.PI ;
         double ONE_DEGREE = (Math.PI/180) ;
         double r =40 ;
         gl.glColor3f(1f , 0f,0f);
         gl.glBegin(GL.GL_TRIANGLE_FAN);
         int cx =0 ; int cy =0 ;
         gl.glVertex2i(cx,cy);
         gl.glPointSize(0.0001f);
         for(double a =0; a< THREE_SIXTY ; a+=ONE_DEGREE){
             int x = (int)(r*Math.cos(a))+cx ;
             int y = (int)(r*Math.sin(a))+cy ;
             gl.glVertex2d(x,y);
         }
         gl.glEnd();

    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {

    }
}
