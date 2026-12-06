import EquipmentManagement.EquipmentManagementController;
import EquipmentManagement.EquipmentManagementView;

import javax.swing.*;
import java.awt.*;

public class Main {
    public void main(){
        var view = new EquipmentManagementView();
        view.initUi();
        var equipmentManagementController = new EquipmentManagementController(view);
        var jFrame = new JFrame();
        jFrame.add(view, BorderLayout.CENTER);
        jFrame.setSize(600, 400);
        jFrame.setVisible(true);
    }
}
