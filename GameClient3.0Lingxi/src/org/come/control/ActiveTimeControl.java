package org.come.control;

import org.come.action.FromServerAction;

public class ActiveTimeControl implements FromServerAction {
    public  static String activetime="";
    @Override
    public void controlMessFromServer(String mes, String type) {
        activetime=mes;
    }
}
