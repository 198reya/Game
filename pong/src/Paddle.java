import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
public class Paddle extends Rectangle{
    int id;
    int yVelocity;
    int speed =20;

 Paddle(int x, int y, int Paddle_Width, int Paddle_Height,int id){
    super(x,y,Paddle_Width,Paddle_Height);
    this.id=id;
 }
 public void keyPressed(KeyEvent e){
    if(id==2){
        if(e.getKeyCode()==KeyEvent.VK_DOWN){
            setYDirection(speed);
            move();
        }
        else if(e.getKeyCode()==KeyEvent.VK_UP){
            setYDirection(-speed);
            move();
        }
    }
    else if(id==1){
        if(e.getKeyCode()==KeyEvent.VK_A){
            setYDirection(speed);
            move();
        }
        else if(e.getKeyCode()==KeyEvent.VK_Q){
            setYDirection(-speed);
            move();
        }
    }
 }
 public void keyReleased(KeyEvent e){
    if(id==2){
        if(e.getKeyCode()==KeyEvent.VK_DOWN){
            setYDirection(0);
            move();
        }
        else if(e.getKeyCode()==KeyEvent.VK_UP){
            setYDirection(0);
            move();
        }
    }
    else if(id==1){
        if(e.getKeyCode()==KeyEvent.VK_A){
            setYDirection(0);
            move();
        }
        else if(e.getKeyCode()==KeyEvent.VK_Q){
            setYDirection(0);
            move();
        }
    }
 }
 public void setYDirection(int yDirection){
    yVelocity = yDirection;
 }
 public void move(){
    y= y+yVelocity;
 }
 public void draw(Graphics g){
    if(id==1){
        g.setColor(Color.cyan);
    }
    else{
    g.setColor(Color.pink);
    }
    g.fillRect(x, y, width, height);
 }
}
