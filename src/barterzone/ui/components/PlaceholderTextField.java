package barterzone.ui.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class PlaceholderTextField extends JTextField implements FocusListener {
    private String placeholder;
    private boolean showingPlaceholder;
    private Color placeholderColor = Color.GRAY;
    private Color normalColor = Color.BLACK;
    
    public PlaceholderTextField(String placeholder) {
        this.placeholder = placeholder;
        this.showingPlaceholder = true;
        super.setText(placeholder);
        super.setForeground(placeholderColor);
        addFocusListener(this);
    }
    
    @Override
    public void focusGained(FocusEvent e) {
        if (showingPlaceholder) {
            showingPlaceholder = false;
            super.setText("");
            super.setForeground(normalColor);
        }
    }
    
    @Override
    public void focusLost(FocusEvent e) {
        if (getText().isEmpty()) {
            showingPlaceholder = true;
            super.setText(placeholder);
            super.setForeground(placeholderColor);
        }
    }
    
    @Override
    public String getText() {
        return showingPlaceholder ? "" : super.getText();
    }
    
    @Override
    public void setText(String t) {
        if (t == null || t.isEmpty()) {
            showingPlaceholder = true;
            super.setText(placeholder);
            super.setForeground(placeholderColor);
        } else {
            showingPlaceholder = false;
            super.setText(t);
            super.setForeground(normalColor);
        }
    }
}