package form;

import java.awt.Color;
import java.awt.Graphics;

public class Rektangel extends Form {

    private int bas;
    private int hojd;
    private boolean Fylld;
    private Color color;
    private int xPos;
    private int yPos;

    public Rektangel(int x, int y, int bas, int hojd, boolean f) {
        super(x, y);
        this.bas = bas;
        this.hojd = hojd;
        this.Fylld = f;
        this.xPos = x;
        this.yPos = y;

        color = new Color((int) (Math.random() * 255), (int) (Math.random() * 255), (int) (Math.random() * 255));
    }

    public double getArea() {
        return bas * hojd;
    }

    public String whatAmI() {
        return "Rektangel";
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(xPos, yPos, bas, hojd);
    }

}
