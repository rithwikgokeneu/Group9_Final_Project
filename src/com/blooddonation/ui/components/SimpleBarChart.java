package com.blooddonation.ui.components;

import java.awt.*;
import java.util.Map;
import javax.swing.*;

public class SimpleBarChart extends JPanel {
    private Map<String, Integer> data;
    private String title;
    private Color[] colors = {
        new Color(220, 20, 60), // Crimson
        new Color(65, 105, 225), // Royal Blue
        new Color(34, 139, 34), // Forest Green
        new Color(255, 140, 0), // Dark Orange
        new Color(148, 0, 211), // Dark Violet
        new Color(0, 206, 209)  // Dark Turquoise
    };

    public SimpleBarChart(String title, Map<String, Integer> data) {
        this.title = title;
        this.data = data;
        setPreferredSize(new Dimension(300, 200));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (data == null || data.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw Title
        g2.setFont(new Font("Dialog", Font.BOLD, 14));
        g2.setColor(Color.DARK_GRAY);
        FontMetrics fm = g2.getFontMetrics();
        int titleWidth = fm.stringWidth(title);
        g2.drawString(title, (getWidth() - titleWidth) / 2, 20);

        // Draw Bars
        int padding = 40;
        int barWidth = (getWidth() - (2 * padding)) / data.size();
        int maxVal = data.values().stream().mapToInt(v -> v).max().orElse(1);
        int maxHeight = getHeight() - (2 * padding) - 20;

        int x = padding;
        int i = 0;
        
        g2.setFont(new Font("Dialog", Font.PLAIN, 10));
        
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            int val = entry.getValue();
            int barHeight = (int) ((double) val / maxVal * maxHeight);
            
            // Bar
            g2.setColor(colors[i % colors.length]);
            g2.fillRoundRect(x + 5, getHeight() - padding - barHeight, barWidth - 10, barHeight, 5, 5);
            
            // Label
            g2.setColor(Color.GRAY);
            String label = entry.getKey();
            int labelWidth = g2.getFontMetrics().stringWidth(label);
            g2.drawString(label, x + (barWidth - labelWidth) / 2, getHeight() - padding + 15);
            
            // Value
            g2.setColor(Color.BLACK);
            String valueStr = String.valueOf(val);
            int valWidth = g2.getFontMetrics().stringWidth(valueStr);
            g2.drawString(valueStr, x + (barWidth - valWidth) / 2, getHeight() - padding - barHeight - 5);

            x += barWidth;
            i++;
        }
        
        // Axis Line
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawLine(padding, getHeight() - padding, getWidth() - padding, getHeight() - padding);
    }
}
