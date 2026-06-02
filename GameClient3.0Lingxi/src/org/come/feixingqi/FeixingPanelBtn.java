package org.come.feixingqi;

import com.tool.btn.MoBanBtn;
import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.role.GetExp;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import come.tool.Fighting.FightingMixDeal;
import come.tool.JDialog.TiShiUtil;
import org.come.Frame.*;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.LoginResult;
import org.come.bean.RoleShow;
import org.come.control.EnterGameControl;
import org.come.entity.Goodstable;
import org.come.model.Gamemap;
import org.come.mouslisten.GoodsMouslisten;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import java.awt.event.MouseEvent;
import java.math.BigDecimal;
public class FeixingPanelBtn extends MoBanBtn {
    private FeixingJPanel feixingJPanel;
    public FeixingPanelBtn(String iconpath, int type, String text, FeixingJPanel feixingJPanel1) {
        super(iconpath, type, UIUtils.COLOR_BTNPUTONG);
        setText(text);
        setFont(UIUtils.TEXT_HY16);
        setVerticalTextPosition(0);
        setHorizontalTextPosition(0);
        this.feixingJPanel = feixingJPanel1;
    }
    public FeixingPanelBtn(String iconpath, int type, String text) {
        super(iconpath, type, UIUtils.COLOR_BTNPUTONG);
        setText(text);
        setFont(UIUtils.TEXT_HY16);
        setVerticalTextPosition(0);
        setHorizontalTextPosition(0);
    }
    public void chooseyes() {}
    public void chooseno() {}
    public void nochoose(MouseEvent e) {
        if (getText().equals("起飞") && FightingMixDeal.State == 0) {
            rideOrReset();
        }else if (getText().equals("装备") && FightingMixDeal.State == 0) {
          zhuengbei();
        } else if (getText().equals("降落") && FightingMixDeal.State == 0) {
          rideOrReset();
        } else if (getText().equals("升阶") && FightingMixDeal.State == 0) {
          feixingSJ();
        } else if (getText().equals("修炼") && FightingMixDeal.State == 0) {
          xiulian();
        } else if (getText().equals("补充") && FightingMixDeal.State == 0) {
          feedMount();
        } else if (getText().equals("摧毁") && FightingMixDeal.State == 0) {
          if (Util.isCanBuyOrno()) {
            return;
          }
          releaseMount();
        }else if (getText().equals("技能修炼") && FightingMixDeal.State == 0) {
          skillxiulian();
        }
    }

  private void skillxiulian() {
    Feixing feixing = ZhuJpanel.getListFeixing().get(FeixingJPanel.xuanzhong);
    int maxSkill=feixing.getFeixinglorder()*16;
    //当前阶位技能达到最大等级
    if(feixing.getSkilllvl()+1>maxSkill){
      ZhuFrame.getZhuJpanel().addPrompt2("当前阶位技能等级已满！无需升级!");
      return;
    }
    LoginResult loginResult = RoleData.getRoleData().getLoginResult();
    if (loginResult.getExperience().compareTo(new BigDecimal(2000000)) < 0) {
      ZhuFrame.getZhuJpanel().addPrompt2("经验不足");
      return;
    }
    if (loginResult.getGold().compareTo(new BigDecimal(2000000)) < 0) {
      ZhuFrame.getZhuJpanel().addPrompt2("金钱不足");
      return;
    }
    String mes = Agreement.getAgreement().rolechangeAgreement("A1" + "=" +  ZhuJpanel.getListFeixing().get(FeixingJPanel.xuanzhong).getMid());
    SendMessageUntil.toServer(mes);
  }

  private void xiulian() {
    if (FeixingJPanel.xuanzhong == -1) {
      ZhuFrame.getZhuJpanel().addPrompt2("没有选中飞行器!");
      return;
    }
    Feixing feixing = ZhuJpanel.getListFeixing().get(this.feixingJPanel.xuanzhong);
    if(feixing.getFeixinglorder()>=5){
      ZhuFrame.getZhuJpanel().addPrompt2("当前阶位等级已满！无需修炼!");
      return;
    }
    FormsManagement.showForm(911);
    if( this.feixingJPanel.xuanzhong!=-1) {
      FeixingSkillJframe.getFeixingSkillJframe().getFeixingSkillJpanel().showPanel(this.feixingJPanel);
    }
  }

  private void zhuengbei() {
      if(FeixingJPanel.xuanzhong==-1){
        ZhuFrame.getZhuJpanel().addPrompt2("请先选中,才能装备！");
        return;
      }
      if(this.feixingJPanel.getBtnRiding().getText().equals("降落")){
        RoleShow roleShow = ImageMixDeal.userimg.getRoleShow();
        Feixing mount = ZhuJpanel.getListFeixing().get(FeixingJPanel.xuanzhong);
        if(mount.getFeixingtili()<=mount.getFeixinglorder()*3){
          ZhuFrame.getZhuJpanel().addPrompt2("燃灵值不足!切换失败!");
          return;
        }else{
          feixingJPanel.feixingNO = feixingJPanel.xuanzhong;
          int mountid = mount.getFeixingid().intValue();
          RoleData.getRoleData().getLoginResult().setFeixing_id(mountid);
          RoleData.getRoleData().getLoginResult().setFeixinglorder(mount.getFeixinglorder());
          roleShow.setFeixing_id(mountid);
          roleShow.setFeixinglorder(mount.getFeixinglorder());
          ImageMixDeal.userimg.changeskin(null);
          String mes = Agreement.getAgreement().rolechangeAgreement("F" + roleShow.getFeixing_id() + "=" +  ZhuJpanel.getListFeixing().get(FeixingJPanel.feixingNO).getMid());
          SendMessageUntil.toServer(mes);
        }
      }else{
        FeixingJPanel.feixingNO = FeixingJPanel.xuanzhong;
      }
  }

    //起飞降落
    public  void rideOrReset() {
        RoleShow roleShow = ImageMixDeal.userimg.getRoleShow();
        if (this.feixingJPanel.getBtnRiding().getText().equals("起飞")) {
          if(this.feixingJPanel.feixingNO==-1){
            ZhuFrame.getZhuJpanel().addPrompt2("请先装备,才能起飞！");
            return;
          }
          //飞行器进不了屋子
          Gamemap gamemap = UserMessUntil.getAllmapbean().getAllMap().get(roleShow.getMapid()+"");
          if(gamemap.getFlyLimitation()==1){
              ZhuFrame.getZhuJpanel().addPrompt2("此地禁飞！");
              return;
          }
          Feixing feixing = ZhuJpanel.getListFeixing().get(feixingJPanel.getFeixingNO());
          int mountid = feixing.getFeixingid().intValue();
          if (feixing.getFeixingtili().intValue() <feixing.getFeixinglorder()*3) {
            ZhuFrame.getZhuJpanel().addPrompt2("燃灵值不足，不能起飞！");
            return;
          }
//          if(roleShow.getMount_id()!=0){
//              ZhuFrame.getZhuJpanel().addPrompt2("你还想把坐骑带上天不成?");
//              return;
//          }
          roleShow.setFeixing_id(mountid);
          roleShow.setFeixinglorder(feixing.getFeixinglorder());
          ExpIncreaseUntil.showFeixingValue(feixing);
          ImageMixDeal.userimg.changeskin(null);
          //开启燃灵值线程
          if(EnterGameControl.ranLingRunnable==null) {
            EnterGameControl.ranLingRunnable = new RanLingRunnable();
            Thread thread = new Thread(EnterGameControl.ranLingRunnable);
            GameClient.ff=true;
            thread.start();
          }else{
            GameClient.ff=true;
          }
          String mes = Agreement.getAgreement().rolechangeAgreement("F" + roleShow.getFeixing_id() + "=" +  feixing.getMid());
          SendMessageUntil.toServer(mes);
          if(feixingJPanel.getOpenTx().getIcon()!=null){
              ManimgAttribute.fxbj=true;
          }
          feixingJPanel.getBtnRiding().setText("降落");
        } else if (feixingJPanel.getBtnRiding().getText().equals("降落")) {
          if(EnterGameControl.ranLingRunnable!=null){
            GameClient.ff=false;
          }
          roleShow.setFeixing_id(0);
          ImageMixDeal.userimg.changeskin(null);
          String mes = Agreement.getAgreement().rolechangeAgreement("F");
          SendMessageUntil.toServer(mes);
          ManimgAttribute.fxbj=false;
          feixingJPanel.getBtnRiding().setText("起飞");
        }
    }
    //补充
    public void feedMount() {
        if (this.feixingJPanel.xuanzhong == -1) {
            ZhuFrame.getZhuJpanel().addPrompt("请选择您要补充燃料的飞行器！");
            return;
        }

        //打开窗口式使用燃料
//      ZhuJpanel.setUseGoodsType(3);
//      TestpackJframe.getTestpackJframe().setLocation(500, 80);
//      FormsManagement.upgradForm(2);

        //直接判断背包使用
        int a = 0;
        Feixing feixing = ZhuJpanel.getListFeixing().get(this.feixingJPanel.xuanzhong);
        for (int i = 0; i < GoodsListFromServerUntil.getGoodslist().length; i++) {
            if (GoodsListFromServerUntil.getGoodslist()[i] != null && GoodsListFromServerUntil.getGoodslist()[i].getType() == 1103) {
                GoodsListFromServerUntil.getGoodslist()[i].goodxh(1);
                if (GoodsListFromServerUntil.getGoodslist()[i].getUsetime() <= 0)
                    GoodsListFromServerUntil.Deleted(i);
                String mes = Agreement.getAgreement().rolechangeAgreement("A3" + "=" +GoodsListFromServerUntil.getGoodslist()[i].getRgid()+"=" + feixing.getMid());
                SendMessageUntil.toServer(mes);
                a = 1;
            }
        }
        if (a == 0) {
            ZhuFrame.getZhuJpanel().addPrompt2("您没有足够的燃石！！！");
        }
    }
    //销毁
    public void releaseMount() {
      if (this.feixingJPanel.xuanzhong == -1) {
        ZhuFrame.getZhuJpanel().addPrompt("请选择您要摧毁的飞行器！");
        return;
      }
      Feixing feixing = ZhuJpanel.getListFeixing().get(this.feixingJPanel.xuanzhong);
      if (ImageMixDeal.userimg.getRoleShow().getFeixing_id() != 0 && ImageMixDeal.userimg.getRoleShow().getFeixing_id() == feixing.getFeixingid().intValue()) {
        ZhuFrame.getZhuJpanel().addPrompt("请先下飞行器！");
        return;
      }
      OptionsJframe.getOptionsJframe().getOptionsJpanel() .showBox(TiShiUtil.Release, feixing, "#W确定要将飞行器:#G" + feixing.getFeixingname() + "#W摧毁吗?");
    }
    //升阶
    public void feixingSJ() {
      int mount_id = this.feixingJPanel.xuanzhong;
      if (mount_id == -1) { ZhuFrame.getZhuJpanel().addPrompt2("没有选中飞行器!"); return; }

      Feixing mount = ZhuJpanel.getListFeixing().get(mount_id);
      if (mount == null) {
        ZhuFrame.getZhuJpanel().addPrompt2("没有选中飞行器!");
        return;
      }
      if (mount.getFeixinglorder().intValue() >= 5) {
        ZhuFrame.getZhuJpanel().addPrompt2("飞行器已满阶!");
        return;
      }
      if (mount.getExp().intValue() < GetExp.getFeixingExp(mount.getFeixinglorder().intValue())) {
          ZhuFrame.getZhuJpanel().addPrompt2("灵动值不足!");
          return;
      }
      Integer feixinglorder = mount.getFeixinglorder();
      int maxSkill=feixinglorder*16;
      if(mount.getSkilllvl()<maxSkill){
        ZhuFrame.getZhuJpanel().addPrompt2("技能等级不足!");
        return;
      }
      Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
      Goodstable good=null;
      for(Goodstable g:goodslist){
        if(goodslist!=null&&g.getGoodsid().compareTo(new BigDecimal(90034))==0){
          good=g;
          break;
        }
      }
      if(good==null){
        ZhuFrame.getZhuJpanel().addPrompt2("灵兔绒不足!");
        return;
      }
      int goodNum = GoodsListFromServerUntil.getGoodNum(new BigDecimal(90034));
      if (goodNum < (feixinglorder==1?1:feixinglorder==2?3:feixinglorder==3?9:feixinglorder==4?27:9999)) {
          ZhuFrame.getZhuJpanel().addPrompt2("灵兔绒不足");
          return;
      }
      good.goodxh(feixinglorder==1?1:feixinglorder==2?3:feixinglorder==3?9:feixinglorder==4?27:9999);
      String mes = Agreement.getAgreement().rolechangeAgreement("A2" + "=" +  mount.getMid());
      SendMessageUntil.toServer(mes);
    }

  public FeixingJPanel getFeixingJPanel() {
    return feixingJPanel;
  }

  public void setFeixingJPanel(FeixingJPanel feixingJPanel) {
    this.feixingJPanel = feixingJPanel;
  }
}
