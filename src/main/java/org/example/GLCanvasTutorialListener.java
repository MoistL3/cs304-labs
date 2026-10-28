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
        gl.glVertex2i(0,0);


        gl.glEnd();

    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {

    }
}
