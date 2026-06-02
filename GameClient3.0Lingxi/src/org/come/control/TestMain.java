package org.come.control;

import com.main.Main;
import org.come.Frame.GameJframe;
import org.come.login.LoginFrame;
import org.come.mouslisten.SystemMouslisten;
import org.come.until.DeviceEshopUntil;
import org.come.until.FormsManagement;
import org.come.until.UserMessUntil;

public class TestMain {
    public static GameJframe gameJframe;
    public TestMain() {
        try {
            DeviceEshopUntil.initEshopUntil(UserMessUntil.getEshops());
            gameJframe = new GameJframe();
            FormsManagement.showForm(57);
            SystemMouslisten.readSysteminit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
