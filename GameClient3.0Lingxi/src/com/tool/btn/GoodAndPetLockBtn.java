package com.tool.btn;

import java.awt.event.MouseEvent;

import org.come.until.FormsManagement;
import org.come.until.MessagrFlagUntil;
import org.come.until.Util;

import com.tool.role.RoleData;

public class GoodAndPetLockBtn extends MoBanBtn {
	
	private int locktype;
	public GoodAndPetLockBtn(String iconpath, int type, int locktype) {
		super(iconpath, type);
		this.locktype = locktype;
		// TODO Auto-generated constructor stub
	}

	@Override
	public void chooseyes() {
		// TODO Auto-generated method stub

	}

	@Override
	public void chooseno() {
		// TODO Auto-generated method stub

	}

	@Override
	public void nochoose(MouseEvent e) {
		// TODO Auto-generated method stub
		if(locktype == 1){//物品加锁
			MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE10);
		}else if(locktype == 2){//物品解锁
			if(Util.canBuyOrno){//已解锁
				MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE11);
			}else{//未解锁
				if (RoleData.getRoleData().getLoginResult().getPassword()==null) {
					FormsManagement.showForm(32);
				}else {
					FormsManagement.showForm(33);
				}
			}
		}else if(locktype == 3){//召唤兽加锁
			MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE10);
		}else if(locktype == 4){//召唤兽解锁
			if(Util.canBuyOrno){//已解锁
				MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE11);
			}else{//未解锁
				if (RoleData.getRoleData().getLoginResult().getPassword()==null) {
					FormsManagement.showForm(32);
				}else {
					FormsManagement.showForm(33);
				}
			}
		}else if (locktype == 5) {//宝宝技能锁  加锁
			MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE10);
		} else if (locktype == 6) {//技能解锁
			if (Util.canBuyOrno) {
				MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE11);
			} else {
				if (RoleData.getRoleData().getLoginResult().getPassword() == null) {
					FormsManagement.showForm(32);
				} else {
					FormsManagement.showForm(33);
				}
			}
		}
	}

}
