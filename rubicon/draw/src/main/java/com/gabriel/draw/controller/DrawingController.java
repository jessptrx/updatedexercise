package com.gabriel.draw.controller;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.draw.model.Line;
import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.draw.view.DrawingView;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.Ellipse2D;

public class DrawingController  implements MouseListener, MouseMotionListener {
    private Point end;
    final private DrawingView drawingView;

    Shape currentShape;
    private Point lastMousePoint;
    AppService appService;
     public DrawingController(AppService appService, DrawingView drawingView){
       this.appService = appService;
         this.drawingView = drawingView;
         drawingView.addMouseListener(this);
         drawingView.addMouseMotionListener(this);
     }
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point start = e.getPoint();
        if(appService.getDrawMode() == DrawMode.Idle) {
            start = e.getPoint();
            switch (appService.getShapeMode()){
                case Line:  currentShape = new Line(start, start);
                    break;
                case Rectangle:
                    currentShape = new Rectangle(start, start);
                    break;
                case  Ellipse:
                    currentShape = new Ellipse(start, start);
                    break;
            }

            Color currentColor = appService.getColor();
            if (currentColor == null) currentColor = Color.BLACK;
            currentShape.setColor(currentColor);

            Color currentFill = appService.getFill();
            if (currentFill != null) currentShape.setFill(currentFill);

            currentShape.setLineThickness(appService.getLineThickness());
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape,false );
            appService.setDrawMode(DrawMode.MousePressed);
            appService.repaint();
        }
        else if (appService.getDrawMode() == DrawMode.Move ||
                appService.getDrawMode() == DrawMode.Scale) {
            currentShape = drawingUnderPoint(start);
            lastMousePoint = start;
        }
        else if (appService.getDrawMode() == DrawMode.Fill) {
            currentShape = drawingUnderPoint(start);
            if (currentShape != null) {
                currentShape.setFill(appService.getColor()); // fill with current color
                appService.repaint();
            }
        }
    }

    private Shape drawingUnderPoint(Point p) {
        // Get all shapes from the drawing
        for (int i = ((Drawing) appService.getModel()).getShapes().size() - 1; i >= 0; i--) {
            Shape s = ((Drawing) appService.getModel()).getShapes().get(i);
            if (shapeContainsPoint(s, p)) {
                return s;
            }
        }
        return null;
    }

    private boolean shapeContainsPoint(Shape s, Point p) {
        int x1 = s.getLocation().x;
        int y1 = s.getLocation().y;
        int x2 = s.getEnd().x;
        int y2 = s.getEnd().y;

        int left = Math.min(x1, x2);
        int right = Math.max(x1, x2);
        int top = Math.min(y1, y2);
        int bottom = Math.max(y1, y2);

        return (p.x >= left && p.x <= right && p.y >= top && p.y <= bottom);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (currentShape == null) return;

        Point releasePoint = e.getPoint();

        switch (appService.getDrawMode()) {
            case MousePressed:
                appService.create(currentShape);
                appService.setDrawMode(DrawMode.Idle); // reset to idle only after drawing
                currentShape = null;
                break;
            case Fill:
                if (currentShape != null) {
                    currentShape.setFill(appService.getColor());
                }
                break;
            case Move:
            case Scale:
            default:
                break;
        }

        lastMousePoint = null;
        appService.repaint();
    }


    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (currentShape == null) return;

        Point currentPoint = e.getPoint();

        switch (appService.getDrawMode()) {
            case MousePressed:
                appService.scale(currentShape, currentPoint);
                break;

            case Move: // move shape
                int dx = currentPoint.x - lastMousePoint.x;
                int dy = currentPoint.y - lastMousePoint.y;

                Point loc = currentShape.getLocation();
                Point end = currentShape.getEnd();
                currentShape.setLocation(new Point(loc.x + dx, loc.y + dy));
                currentShape.setEnd(new Point(end.x + dx, end.y + dy));

                lastMousePoint = currentPoint;
                break;

            case Scale:
                appService.scale(currentShape, currentPoint);
                break;
            default:
                break;
        }
        appService.repaint();
    }



    @Override
    public void mouseMoved(MouseEvent e) {

    }
}
