package com.gabriel.draw.service;

import com.gabriel.draw.model.Line;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;

import java.awt.*;


public class LineRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Line line = (Line) shape;
        Graphics2D g2 = (Graphics2D) g;

        Color color = shape.getColor();
        if (color == null) {
            color = Color.BLACK; // default color if none set
        }
        g2.setColor(color);
        g2.setStroke(new BasicStroke(shape.getLineThickness()));

        g2.drawLine(line.getLocation().x, line.getLocation().y, line.getEnd().x, line.getEnd().y);
    }
}