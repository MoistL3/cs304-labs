package org.example;

import com.jogamp.newt.event.KeyEvent;
import com.jogamp.newt.event.KeyListener;
import com.jogamp.opengl.GL;
import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;

import java.awt.*;

public class PlaneGLEventListener extends PopupMenu implements GLEventListener {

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

        System.err.println("lol");
        GL2 gl = drawable.getGL().getGL2();

        drawGraph(gl);

        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        drawRectangles(gl);
        drawHalfCircle(gl);

        gl.glPopMatrix();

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





    public void drawHalfCircle(GL2 gl) {
        gl.glColor3f(1f, 0f, 0f);

        gl.glPushMatrix();
        gl.glTranslated(200, 0, 0);
        gl.glRotated(-90, 0, 0, 1);

        gl.glBegin(GL.GL_TRIANGLE_FAN);
        gl.glVertex2d(0, 0);
        for (int deg = 0; deg <= 180; deg++) {
            double a = Math.toRadians(deg);
            gl.glVertex2d(35 * Math.cos(a), 35 * Math.sin(a));
        }
        gl.glEnd();

        gl.glPopMatrix();
    }



// ======================= المفرغ =======================

    private void drawCircles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);
        gl.glLineWidth(2f);

        {   // دايرة
            gl.glColor3f(1f, 1f, 0f);
            gl.glBegin(GL2.GL_LINE_LOOP);
            for (int deg = 0; deg < 360; deg++) {
                double a = Math.toRadians(deg);
                gl.glVertex2d(40 * Math.cos(a), 40 * Math.sin(a));
            }
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawRectangles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);
        gl.glLineWidth(2f);

        {   // مستطيل 1
            gl.glColor3f(0f, 1f, 1f);
            gl.glBegin(GL2.GL_LINE_LOOP);
            gl.glVertex2d(-50, -30);
            gl.glVertex2d(50, -30);
            gl.glVertex2d(50, 30);
            gl.glVertex2d(-50, 30);
            gl.glEnd();
        }

        {   // مستطيل 2
            gl.glColor3f(0f, 1f, 1f);
            gl.glBegin(GL2.GL_LINE_LOOP);
            gl.glVertex2d(25, -10);
            gl.glVertex2d(75, -10);
            gl.glVertex2d(75, 50);
            gl.glVertex2d(25, 50);
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawTriangles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);
        gl.glLineWidth(2f);

        {   // مثلث
            gl.glColor3f(0f, 1f, 0f);
            gl.glBegin(GL2.GL_LINE_LOOP);
            gl.glVertex2d(0, 40);
            gl.glVertex2d(-40, -30);
            gl.glVertex2d(40, -30);
            gl.glEnd();
        }

        gl.glPopMatrix();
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
            gl.glVertex2d(-60, -40);
            gl.glVertex2d(60, 40);
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

// ======================= المصمت =======================

    private void drawFilledCircles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        {   // دايرة مصمتة
            gl.glColor3f(1f, 1f, 0f);
            gl.glBegin(GL2.GL_TRIANGLE_FAN);
            gl.glVertex2d(0, 0);
            for (int deg = 0; deg <= 360; deg++) {
                double a = Math.toRadians(deg);
                gl.glVertex2d(40 * Math.cos(a), 40 * Math.sin(a));
            }
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawFilledRectangles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        {   // مستطيل مصمت
            gl.glColor3f(0f, 1f, 1f);
            gl.glBegin(GL2.GL_POLYGON);
            gl.glVertex2d(-50, -30);
            gl.glVertex2d(50, -30);
            gl.glVertex2d(50, 30);
            gl.glVertex2d(-50, 30);
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawFilledTriangles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        {   // مثلث مصمت
            gl.glColor3f(0f, 1f, 0f);
            gl.glBegin(GL2.GL_TRIANGLES);
            gl.glVertex2d(0, 40);
            gl.glVertex2d(-40, -30);
            gl.glVertex2d(40, -30);
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawFilledLines(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        {   // خط سميك
            gl.glColor3f(1f, 0.5f, 0f);
            gl.glLineWidth(6f);
            gl.glBegin(GL2.GL_LINES);
            gl.glVertex2d(-60, -40);
            gl.glVertex2d(60, 40);
            gl.glEnd();
            gl.glLineWidth(1f);
        }

        gl.glPopMatrix();
    }


    private void drawQuarterCircles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);
        gl.glLineWidth(2f);

        {   // ربع دايرة مفرغ (من 0 لـ 90 درجة)
            gl.glColor3f(1f, 0f, 1f);
            gl.glBegin(GL2.GL_LINE_LOOP);
            gl.glVertex2d(0, 0);                       // المركز، وبيقفل بيه الحدود
            for (int deg = 0; deg <= 90; deg++) {
                double a = Math.toRadians(deg);
                gl.glVertex2d(40 * Math.cos(a), 40 * Math.sin(a));
            }
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawFilledQuarterCircles(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        {   // ربع دايرة مصمت
            gl.glColor3f(1f, 0f, 1f);
            gl.glBegin(GL2.GL_TRIANGLE_FAN);
            gl.glVertex2d(0, 0);
            for (int deg = 0; deg <= 90; deg++) {
                double a = Math.toRadians(deg);
                gl.glVertex2d(40 * Math.cos(a), 40 * Math.sin(a));
            }
            gl.glEnd();
        }

        gl.glPopMatrix();
    }

    private void drawPoints(GL2 gl) {
        gl.glPushMatrix();
        gl.glTranslated(translateXValue, translateYValue, 0);
        gl.glRotated(rotateAngleValue, 0, 0, 1);
        gl.glScaled(scaleXValue, scaleYValue, 1);

        {   // نقطة
            gl.glColor3f(1f, 1f, 1f);
            gl.glPointSize(8f);
            gl.glBegin(GL2.GL_POINTS);
            gl.glVertex2d(50, 30);
            gl.glEnd();
            gl.glPointSize(1f);
        }

        gl.glPopMatrix();
    }


}

