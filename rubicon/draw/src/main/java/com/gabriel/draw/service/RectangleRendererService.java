package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class RectangleRendererService implements RendererService {
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Rectangle rectangle = (Rectangle) shape;
        Graphics2D g2 = (Graphics2D) g;

        Color color = shape.getColor();
        if (color == null) {
            color = Color.BLACK; // default color if none set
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
            g2.fillRect(x, y, width, height);
        }

        g2.setColor(color);
        g2.setStroke(new BasicStroke(shape.getLineThickness()));

        g2.drawRect(x, y, width, height);
    }
}
