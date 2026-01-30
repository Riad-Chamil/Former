package form;

import java.awt.Color;
import java.awt.Graphics;

public class Triangel extends Form {

    private int bas;
    private int hojd;
    private Color color;
    private int xPos;
    private int yPos;
    private boolean fylld;

    public Triangel(int x, int y, int bas, int hojd, boolean f) {
        super(x, y);
        this.bas = bas;
        this.hojd = hojd;
        this.xPos = x;
        this.yPos = y;
        this.fylld = f;
        color = new Color((int) (Math.random() * 255), (int) (Math.random() * 255), (int) (Math.random() * 255));

    }

    public double getArea() {
        return (bas * hojd) / 2.0;
    }

    public String whatAmI() {
        return "Triangel";

    }

    public void draw(Graphics g) {
        g.setColor(color);
        int[] xPoints = {xPos, xPos + bas / 2, xPos + bas};
        int[] yPoints = {yPos, yPos - hojd, yPos};
        g.fillPolygon(xPoints, yPoints, 3);

    }
}
