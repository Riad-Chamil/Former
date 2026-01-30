package form;

import java.awt.Graphics;
import java.io.Serializable;

public abstract class Form implements Serializable {

    protected int x;
    protected int y;

    public Form(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public abstract double getArea();

    public abstract String whatAmI();

    public abstract void draw(Graphics g);
}
