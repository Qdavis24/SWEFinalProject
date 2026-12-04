import EquipmentManagement.EquipmentManagementController;
import EquipmentManagement.EquipmentManagementPanel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public void main(){
        var panel = new EquipmentManagementPanel();
        panel.initUi();
        var equipmentManagementController = new EquipmentManagementController(panel);
        var jFrame = new JFrame();
        jFrame.add(panel, BorderLayout.CENTER);
        jFrame.setSize(600, 400);
        jFrame.setVisible(true);
    }
}
