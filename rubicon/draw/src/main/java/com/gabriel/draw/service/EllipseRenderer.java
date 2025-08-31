package com.gabriel.draw.service;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class EllipseRenderer implements RendererService {
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Ellipse ellipse = (Ellipse) shape;
        Graphics2D g2 = (Graphics2D) g;

        Color color = shape.getColor();
        if (color == null) {
            color = Color.BLACK;
        }

        int x = shape.getLocation().x;
        int y = shape.getLocation().y;
        int width = shape.getEnd().x-shape.getLocation().x;
        int height = shape.getEnd().y-shape.getLocation().y;
        if(width < 0) {
            x = shape.getEnd().x;
            width = -width;
        }
        if(height < 0) {
            y = shape.getEnd().y ;
            height = -height;
        }

        if (shape.getFill() != null) {
            g2.setColor(shape.getFill());
            g2.fillOval(x, y, width, height);
        }

        g2.setColor(color);
        g2.setStroke(new BasicStroke(shape.getLineThickness()));

        g2.drawOval(x,y, width, height);
    }
}