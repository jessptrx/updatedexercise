package com.gabriel.draw.component;

import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class DrawingMenuBar extends JMenuBar implements ActionListener {
    private AppService appService;

    private final JMenuItem lineMenuItem = new JMenuItem("Line");
    private final JMenuItem rectangleMenuItem = new JMenuItem("Rectangle");
    private final JMenuItem ellipseMenuItem = new JMenuItem("Ellipse");

    private final JMenuItem moveMenuItem = new JMenuItem("Move");
    private final JMenuItem scaleMenuItem = new JMenuItem("Scale");
    private final JMenuItem fillMenuItem = new JMenuItem("Fill");

    private final JMenuItem undoMenuItem = new JMenuItem("Undo");
    private final JMenuItem redoMenuItem = new JMenuItem("Redo");

    public DrawingMenuBar(AppService appService ){
        super();
        this.appService = appService;
        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E);
        add(editMenu);
        undoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
        undoMenuItem.addActionListener(this);
        editMenu.add(undoMenuItem);
        redoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));;
        redoMenuItem.addActionListener(this);
        editMenu.add(redoMenuItem);

        JMenu drawMenu = new JMenu("Draw");
        drawMenu.setMnemonic(KeyEvent.VK_D);
        editMenu.add(drawMenu);
        drawMenu.add(lineMenuItem);
        lineMenuItem.addActionListener(this);
        drawMenu.add(rectangleMenuItem);
        rectangleMenuItem.addActionListener(this);
        drawMenu.add(ellipseMenuItem);
        ellipseMenuItem.addActionListener(this);

        JMenu thicknessMenu = new JMenu("Thickness");
        drawMenu.add(thicknessMenu);

        int[] thicknessOptions = {1, 2, 4, 8};
        for (int t : thicknessOptions) {
            JMenuItem item = new JMenuItem(t + " px");
            item.addActionListener(e -> appService.setLineThickness(t));
            thicknessMenu.add(item);
        }

        JMenu transformMenu = new JMenu("Transform");
        add(transformMenu);
        transformMenu.add(moveMenuItem);
        moveMenuItem.addActionListener(this);
        transformMenu.add(scaleMenuItem);
        scaleMenuItem.addActionListener(this);
        transformMenu.add(fillMenuItem);
        fillMenuItem.addActionListener(this);
    }



    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == undoMenuItem) {
            appService.undo();
        } else if (e.getSource() == redoMenuItem) {
            appService.redo();
        } else if (e.getSource() == lineMenuItem) {
            appService.setShapeMode(ShapeMode.Line);
            appService.setDrawMode(DrawMode.Idle);
        } else if (e.getSource() == rectangleMenuItem) {
            appService.setShapeMode(ShapeMode.Rectangle);
            appService.setDrawMode(DrawMode.Idle);
        } else if (e.getSource() == ellipseMenuItem) {
            appService.setShapeMode(ShapeMode.Ellipse);
            appService.setDrawMode(DrawMode.Idle);
        } else if (e.getSource() == moveMenuItem) {
            appService.setDrawMode(DrawMode.Move);
        } else if (e.getSource() == scaleMenuItem) {
            appService.setDrawMode(DrawMode.Scale);
        } else if (e.getSource() == fillMenuItem) {
            appService.setDrawMode(DrawMode.Fill);
            // Fill will use appService.getColor() for the shape's fill
        }
    }
}
