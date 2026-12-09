import Admin_Dashboard.AdminViewController;
import Admin_Dashboard.AdminView;

import javax.swing.*;
import java.awt.*;

public class Main {
    public void main(){
        var view = new AdminView();
        view.initUi();
        var equipmentManagementController = new AdminViewController(view);
        var jFrame = new JFrame();
        jFrame.add(view, BorderLayout.CENTER);
        jFrame.setSize(600, 500);
        jFrame.setVisible(true);
    }
}
