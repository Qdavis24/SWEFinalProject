import EquipmentManagement.EquipmentManagementView;

import javax.swing.*;

public class AdminView {
    private JPanel navPanel;
    private JPanel activePanel;

    public AdminView(){
        navPanel = new JPanel();
        activePanel = new EquipmentManagementView();
    }

}
