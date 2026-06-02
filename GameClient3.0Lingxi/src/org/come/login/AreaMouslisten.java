package org.come.login;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import com.main.Main;
import org.come.entity.RegionResult;
import org.come.socket.DownLoadTxt;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;

import org.come.until.Util;

public class AreaMouslisten implements MouseListener {

	private BigDecimal i;
	private SpriteBtn btn;
	private LoginJpanel loginJpanel;
    private RegionResult area;
    
    public AreaMouslisten(BigDecimal i, SpriteBtn btn, LoginJpanel loginJpanel, RegionResult area) {
        super();
        this.i = i;
        this.btn = btn;
        this.loginJpanel = loginJpanel;
        this.area = area;
    }
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}
	@Override
	public void mousePressed(MouseEvent e) {
		// 点击
		if (btn.isChoose()) {
			if (btn.getZhen() != 2) {// 选择类 选中
				btn.btn(2);
			}
		} else {
			btn.btn(2);
		}
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		// 鼠标释放
		if (!btn.isChoose()) {// 非选择类生效
			btn.btn(0);
			try {
			    /** zrikka 2020 0414 **/
                Main.frame.getLoginJpanel().getAreaView().getLabMsgTip().setText("");
//                String ip = area.getOt_ip();
//                String port = area.getOt_prot();
//                String project = area.getOt_project();
//                SendMessageUntil.project = project;
                GameClient.BT = area.getRA_NAME();

                Main.frame.getLoginJpanel().setRa_id(area.getRA_ID()+"");
				GameClient.tempreId=area.getRA_ID();//设置区id
//                GetServerStatues serverStatues = new GetServerStatues();
//                serverStatues.setIp(ip);
//                serverStatues.setPort(port);
//
//                String res = GsonUtil.getGsonUtil().getgson().toJson(serverStatues);
//                String sendmes = Agreement.getAgreement().AreaStatuesAgreement(res);
//                SendMessageUntil.loginToServer(sendmes);
				Main.frame.getLoginJpanel().framechange(0, null);//进入登录界面
				/**
				 * 根据选区连接服务器
				 */
				SendMessageUntil.getClientUntil(area.getIp(),area.getPort());
                DownLoadTxt.ip=area.getIp();//txtIp
				DownLoadTxt.port=area.getDowPort();//txtport
				//网盘热更新
				try {
					String v = Util.readTxt("resource/other/version.txt");
					if(v!=null)
						GameClient.VERSION=v;
				}catch (Exception ee){
				}
//				ChooseArea chooseArea = new ChooseArea();
//				chooseArea.setQid(i.toString());
//				chooseArea.setUid(Main.frame.getLoginJpanel().getLogin_uid());
//				Main.frame.getLoginJpanel().setRa_id(i.toString());
//				String sendmes = Agreement.getAgreement().uidAndQidForRoleAgreement(GsonUtil.getGsonUtil().getgson().toJson(chooseArea));
//				SendMessageUntil.toServer(sendmes);
                /** zrikka 2020 0415 */
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		if (btn.getZhen() != 2) {
			btn.btn(1);
		}
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		if (btn.getZhen() != 2) {
			btn.btn(0);
		}
	}
}
