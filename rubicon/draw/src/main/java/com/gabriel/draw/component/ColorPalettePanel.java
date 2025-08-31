package com.gabriel.draw.component;

import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorPalettePanel extends JPanel implements ActionListener {

    private final AppService appService;

    public ColorPalettePanel(AppService appService) {
        this.appService = appService;
        setLayout(new GridLayout(0, 1)); // vertical column

        // Add color buttons
        addColorButton("Red", Color.RED);
        addColorButton("Orange", Color.ORANGE);
        addColorButton("Yellow", Color.YELLOW);
        addColorButton("Green", Color.GREEN);
        addColorButton("Blue", Color.BLUE);
        addColorButton("Violet", new Color(148, 0, 211));
        addColorButton("Black", Color.BLACK);
        addColorButton("White", Color.WHITE);
    }

    private void addColorButton(String name, Color color) {
        JButton btn = new JButton();
        btn.setBackground(color);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setToolTipText(name);
        btn.addActionListener(this);
        add(btn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton source = (JButton) e.getSource();
        appService.setColor(source.getBackground());
    }
}
