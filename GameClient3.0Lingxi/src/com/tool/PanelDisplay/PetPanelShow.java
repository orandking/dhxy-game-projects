package com.tool.PanelDisplay;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.come.Frame.MsgJframe;
import org.come.Frame.PetEquipmentJframe;
import org.come.Frame.TestPetJframe;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.entity.RoleSummoning;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.until.*;

import com.tool.role.RoleData;

/**
 * @author 郑吉利
 * @date : 2017年11月23日 下午2:19:31
 */

// 点击召唤兽监听
public class PetPanelShow implements MouseListener {
    public static void Show() {
        // 将召唤兽信息放入到列表中
        List<RoleSummoning> pets = UserMessUntil.getPetListTable();
        TestPetJpanel.showListModel(pets, RoleData.getRoleData().getLoginResult().getSummoning_id());
        for (int i = 0; i < 3; i++) {
            TestPetJpanel.getLabNedan()[i].setGoodstable(null);
            TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
        }
        // 如果已经携带了召唤兽,那么打开面板的时候默认就打开所有的选中的信息
        if (pets.size() != 0) {
            UserMessUntil.setChosePetMes( UserMessUntil.getPetRgid(RoleData.getRoleData().getLoginResult().getSummoning_id()));
            ShowMesForJpanel();
		}
//        if(FormsManagement.getframe(67).isVisible()){
//            FormsManagement.HideForm(67);
//        }else{
//            FormsManagement.showForm(67);
//            PetEquipmentJframe.getPetEquipmentJframe().getEquipmentJpanel().showPet(UserMessUntil.getChosePetMes());
//        }
        if (!FormsManagement.getframe(6).isVisible()) {
            FormsManagement.showForm(6);
            Music.addyinxiao("开关窗口.mp3");// 打开面板
        } else {
            FormsManagement.HideForm(6);
            Music.addyinxiao("关闭窗口.mp3");
        }
    }


    //召唤兽寄存
    public static void Show1() {
        // 将召唤兽信息放入到列表中
        List<RoleSummoning> pets = UserMessUntil.getPetListTable();
        TestPetJpanel.showListModel(pets, RoleData.getRoleData().getLoginResult().getSummoning_id());
        for (int i = 0; i < 3; i++) {//怀旧
            TestPetJpanel.getLabNedan()[i].setGoodstable(null);
            TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
        }
        // 如果已经携带了召唤兽,那么打开面板的时候默认就打开所有的选中的信息
        if (pets.size() != 0) {
            UserMessUntil.setChosePetMes( UserMessUntil.getPetRgid(RoleData.getRoleData().getLoginResult().getSummoning_id()));
            ShowMesForJpanel();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        Show();
        ZhuJpanel.getLabpetimg().setBounds(ZhuJpanel.getLabpetimg().getX()+1, ZhuJpanel.getLabpetimg().getY()+1, 38, 38);//召唤兽图标回弹效果
        //打开召唤兽面板默认打开物品使用栏
        if (e.getButton() == MouseEvent.BUTTON3&& FightingMixDeal.State == HandleState.USUAL) {
            if (FormsManagement.getframe(67).isVisible()||!FormsManagement.getframe(6).isVisible()) {
                FormsManagement.HideForm(67);
            } else {
                ZhuJpanel.setUseGoodsType(1);
                FormsManagement.showForm(67);
                PetEquipmentJframe.getPetEquipmentJframe().getEquipmentJpanel().showPet(UserMessUntil.getChosePetMes());
                FormsManagement.upgradForm(67);
                FormsManagement.HideForm(2);//防止人物背包使用物品类型冲突
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub
        ZhuJpanel.getLabpetimg().setBounds(ZhuJpanel.getLabpetimg().getX()-1, ZhuJpanel.getLabpetimg().getY()-1, 38, 38);//召唤兽图标回弹效果
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        RoleSummoning chosePetMes = UserMessUntil.getChosePetMes();
        if(chosePetMes!=null) {
            PathPoint point = GameJpanel.getGameJpanel().mousepath();
            MsgJframe.getJframe().getJapnel().showzhaohuans(chosePetMes.getSummoningname() + " 忠诚: " + chosePetMes.getFaithful(),"FFFFFF",point.getX(),point.getY());
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        FormsManagement.HideForm(46);
    }
    
    public static void ShowMesForJpanel() {
    	PetAddPointMouslisten.showPetValue(true);
    }

    /**
     * 将选中的召唤兽信息展示在面板信息里面
     */
    public static void ShowMesForJpanel(boolean showHead) {
        // 进行面板展示
        PetAddPointMouslisten.showPetValue(showHead);
    }

    /**
     * 召唤兽等级的展示
     */
    public static void changeGrade(int grade, String name) {
        // 判断召唤兽的等级
        if (grade <= 100) {

            TestPetJpanel.getLablevel().setForeground(Color.white);
            TestPetJpanel.getLablevel().setText("0转" + grade + "级");
            TestPetJpanel.getLabname().setText(name);

        } else if (grade > 100 && grade <= 221) {

            TestPetJpanel.getLablevel().setForeground(Color.white);
            TestPetJpanel.getLablevel().setText("1转" + (grade - 101) + "级");
            TestPetJpanel.getLabname().setText(name);

        } else if (grade > 221 && grade <= 362) {

            TestPetJpanel.getLablevel().setForeground(Color.white);
            TestPetJpanel.getLablevel().setText("2转" + (grade - 222) + "级");
            TestPetJpanel.getLabname().setText(name);

        } else if (grade > 362 && grade <= 543) {

            TestPetJpanel.getLablevel().setForeground(Color.white);
            TestPetJpanel.getLablevel().setText("3转" + (grade - 363) + "级");
            TestPetJpanel.getLabname().setText(name);

        } else {
            TestPetJpanel.getLablevel().setForeground(Color.white);
            TestPetJpanel.getLablevel().setText("点化" + (grade - 544) + "级");
            TestPetJpanel.getLabname().setText(name);
        }
        // 根据是否飞升提供不同的面板
        TestPetJpanel.getTestPetJpanel().changeSoaringPanel(AnalysisString.petTurnRount(grade));
    }
}
