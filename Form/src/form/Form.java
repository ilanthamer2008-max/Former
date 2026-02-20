/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package form;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.io.Serializable;

/**
 *
 * @author ilafe01
 */
public abstract class Form implements Serializable {

    protected int xPos;
    protected int yPos;
    protected boolean positivRiktning;
    protected boolean running;
    protected Color color;
    protected int bas;
    protected int höjd;

    public Form(int x, int y) {
        this.xPos = x;
        this.yPos = y;

    }

    public int getxPos() {
        return this.xPos;
    }

    public int getyPos() {
        return this.yPos;
    }
    public int getbas(){
        return this.bas;
    }
     public int gethöjd(){
        return this.höjd;
    }

    public Point getPos() {
        return new Point(xPos, yPos);
    }

    public void setRunning(boolean run) {
        this.running = run;

    }
    boolean höger = false;
    public void move(int x, int y) {
    if (höger){
        xPos +=5;
        if(xPos>=300){
            höger=false;
        }
        
    }
    
    else{
        xPos-=5;
        if(xPos<=0){
            höger=true;
        }
    }
   
    }

    public abstract void draw(Graphics g);
    public abstract String WhatAmI();
    public abstract double getArea(); 
     

    

}
