package Ui.Shared;

import javax.swing.*;
import java.awt.*;

public class BaseView extends JPanel{
    private final int errorMsgDuration = 3000;
    private JPanel placeholderPanel;

    private JLabel errorMsgLabel;

    private Timer errorMsgTimer;

    public BaseView(){
        placeholderPanel = new JPanel();
        errorMsgLabel = new JLabel();

        errorMsgTimer = new Timer(errorMsgDuration, e -> errorMsgLabel.setText(""));
        errorMsgTimer.setRepeats(false);
    }

    public void initUi(){
        setLayout(new BorderLayout());
        placeholderPanel.setLayout(new BorderLayout());
        add(placeholderPanel, BorderLayout.CENTER);
        errorMsgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(errorMsgLabel, BorderLayout.SOUTH);
    }

    public void showMsg(String e, boolean success){
        if (success) errorMsgLabel.setForeground(Color.GREEN); else errorMsgLabel.setForeground(Color.RED);
        errorMsgLabel.setText(e);
        errorMsgTimer.restart();
    }


    public void switchPanel(JPanel panel){
        placeholderPanel.removeAll();
        placeholderPanel.add(panel, BorderLayout.CENTER);
        placeholderPanel.revalidate();
        placeholderPanel.repaint();
    }

}
