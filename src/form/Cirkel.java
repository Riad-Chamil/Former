package form;

import java.awt.Color;
import java.awt.Graphics;

public class Cirkel extends Form {

    private int radie;
    private Color color;
    private int xPos;
    private int yPos;
    private boolean fylld;

    public Cirkel(int x, int y, int radie, boolean f) {
        super(x, y);
        this.radie = radie;
        this.xPos = x;
        this.yPos = y;
        this.fylld = f;

        color = new Color((int) (Math.random() * 255), (int) (Math.random() * 255), (int) (Math.random() * 255));
    }

    public double getArea() {
        return Math.PI * radie * radie;
    }

    public String whatAmI() {
        return "Cirkel";
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(xPos, yPos, radie, radie);

    }
}
