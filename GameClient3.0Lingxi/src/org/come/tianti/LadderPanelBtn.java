package org.come.tianti;

import com.tool.btn.MoBanBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import org.come.Frame.ShoppingBuyJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.model.Shop;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;
import org.come.until.Music;
import org.come.until.UserMessUntil;

import java.awt.event.MouseEvent;
import java.util.List;

/**
 * 物品栏界面按钮
 *
 * @author Administrator
 */
public class LadderPanelBtn extends MoBanBtn {
    private int num;

    public LadderPanelBtn(String iconpath, int type, int num) {
        // TODO Auto-generated constructor stub
        super(iconpath, type);
        this.num = num;
    }

    @Override
    public void chooseyes() {

    }

    /**
     * 判断属于哪个按钮点击调用不同的方法
     */
    public void btnjt() {
        // TODO Auto-generated method stub

    }

    @Override
    public void chooseno() {
        btnjt();
    }


    private void enterTheLadder() {
        String[] v = ImageMixDeal.userimg.getTeams();
        if (v != null) {
            int palSum = 0;
            LoginResult login = RoleData.getRoleData().getLoginResult();
            if (login.getPals() != null && !login.getPals().equals("")) {
                palSum = login.getPals().split("\\|").length;
            }
            if (v.length + palSum < 5) {
                ZhuFrame.getZhuJpanel().addPrompt2("队伍人数不够" + 5 + "个人,先凑齐人数在来吧");
                return;
            }
        }
    }

    @Override
    public void nochoose(MouseEvent e) {
        switch (num) {
            //匹配天梯
            case 1:
                String sendmes = Agreement.getAgreement().laddArenaAgreement("O");
                SendMessageUntil.toServer(sendmes);
                FormsManagement.HideForm(604);
//              SendMessageUntil.toServer(Agreement.getAgreement().gangbattle(29+"|"));
                break;
            case 2:
                List<Shop> npcshop = UserMessUntil.getNpcshop().getNpcShopMap().get("2029");
                ShoppingBuyJframe.getShoppingBuyJframe().getShoppingBuyJpanel().showshop(npcshop, "2029", null);
                FormsManagement.showForm(23);
                break;
            case 3:
                LadderLotteryJframe.getLadderLotteryJframe().getLadderLotteryJpanel().getlotteryTypeGoods(6);
                FormsManagement.showForm(606);
                Music.addyinxiao("开关窗口.mp3");
                FormsManagement.HideForm(605);
                break;
            //奖励1
            case 4:
                sendmes = Agreement.getAgreement().laddArenaAgreement("4");
                SendMessageUntil.toServer(sendmes);
                break;
            //奖励2
            case 5:
                sendmes = Agreement.getAgreement().laddArenaAgreement("5");
                SendMessageUntil.toServer(sendmes);
                break;
            //奖励3
            case 6:
                sendmes = Agreement.getAgreement().laddArenaAgreement("6");
                SendMessageUntil.toServer(sendmes);
                break;
        }

    }


}
