package org.come.mouslisten;

import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import come.tool.Fighting.FightingMixDeal;
import come.tool.Fighting.Fightingimage;
import come.tool.Fighting.TypeState;
import come.tool.handle.HandleState;
import org.come.Frame.TestPetJframe;
import org.come.Frame.Teststatejframe;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.TeststateJpanel;
import org.come.bean.LoginResult;
import org.come.entity.RoleSummoning;
import org.come.gltools.RendererTools;
import org.come.shaung.Change_shuangJframe;
import org.come.shaung.Change_shuangJpanel;
import org.come.until.AnalysisString;
import org.come.until.Article;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import com.tool.PanelDisplay.PetPanelShow;
import com.tool.PanelDisplay.RolePanelShow;
import com.tool.pet.PetProperty;
import com.tool.role.GetExp;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;

import javax.swing.*;

/***
 * @author 黄建彬
 * @date : 2018年1月3日 下午7:26:09
 * 
 *       召唤兽点数切换
 */
public class PetAddPointMouslisten {
    /**
     * 人物属性添加增加对应的属性
     * 
     * @throws Exception
     */
    public static void getplayerValue() {
        Teststatejframe.getTeststatejframe();
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        TeststateJpanel teststateJpanel = Teststatejframe.getTeststatejframe().getTeststateJpanel();
        // 判断飞升与否
        int lvltrue = AnalysisString.lvltrue(loginResult.getGrade());
        teststateJpanel.changeSoaringPanel(lvltrue);

        // 设置面板里面的基本参数
        // 种族
        teststateJpanel.getLabrace().setText(loginResult.getRace_name());
        // 设置帮派
        teststateJpanel.getLabgangs().setText(loginResult.getGangname());
        // 称谓
        teststateJpanel.getLabappellation().setText(loginResult.getTitle());
        // 名字
        teststateJpanel.getLabrolename().setText(loginResult.getRolename());
        // id
        teststateJpanel.getLabappeleid().setText(loginResult.getRole_id() + "");
        // 设置头像
        teststateJpanel.getLabrolehead().setIcon(
                CutButtonImage.getImage("img/head/" + loginResult.getSpecies_id() + ".png", -1, -1));
        // 设置声望
        teststateJpanel.getLabprestige().setText(loginResult.getPrestige().toString());
        // 设置战绩
        teststateJpanel.getLabrecord().setText(loginResult.getPkrecord().toString());
        // 设置等级
        RolePanelShow.changeGrade(loginResult.getGrade());
        // 设置经验
        // 飞升与不飞升有区别
        if (lvltrue <= 3) {
        	String curr = loginResult.getExperience().toString();
        	String max = RolePanelShow.accessMaxValue(loginResult.getGrade()).toString();

//            curr = curr.length() > 7&&curr.length() < 9 ? curr.substring(0, curr.length() - 4) + "万" :curr.length() > 8 ? curr.substring(0, curr.length() - 8) + "亿": curr;
            curr = curr.length() > 7&&curr.length() < 9 ? BigDecimal.valueOf(Double.valueOf(curr)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :curr.length() > 8 ? BigDecimal.valueOf(Double.valueOf(curr)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": curr;
            max = max.length() > 7&&max.length()<9 ? BigDecimal.valueOf(Double.valueOf(max)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :max.length() > 8 ? BigDecimal.valueOf(Double.valueOf(max)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": max;
            teststateJpanel.getLabEXP().setText(curr + "/"+ max);
        } else {
            teststateJpanel.getLabEXP().setText(loginResult.getExperience().toString());
        }
        // 可分配点数
        teststateJpanel.getLabpointnumber().setText(loginResult.getCanpoint().toString());
        RoleProperty property = RoleProperty.property;
        if (property == null) {
            return;
        }
        // 根骨输入框
        teststateJpanel.getLabrootbone().setText(RoleProperty.getBone(loginResult) + "");
        // 灵性输入框
        teststateJpanel.getLabintelligence().setText(RoleProperty.getSpir(loginResult) + "");
        // 力量输入框
        teststateJpanel.getLabpower().setText(RoleProperty.getPower(loginResult) + "");
        // 敏捷输入框
        teststateJpanel.getLabspeed().setText(RoleProperty.getSpeed(loginResult) + "");
        // 定力输入框
        teststateJpanel.getLabability().setText(RoleProperty.getCalm(loginResult) + "");
        // 设置hp
        teststateJpanel.getLabHP().setText(loginResult.getHp().intValue() + "/" + RoleProperty.getHp(loginResult));
        // 设置mp
        teststateJpanel.getLabMP().setText(loginResult.getMp().intValue() + "/" + RoleProperty.getMp(loginResult));
        // 设置ap
        teststateJpanel.getLabAP().setText(RoleProperty.getAp(loginResult) + "");
        // 设置sp
        teststateJpanel.getLabSP().setText(RoleProperty.getSp(loginResult) + "");
        // 设置cp(定力)
        teststateJpanel.getLabCP().setText(RoleProperty.getCdz(loginResult) + "");
        // 血条
        Article.manxie(loginResult);
        //双属性
        Change_shuangJpanel jpanel = Change_shuangJframe.getChange_shuangjframe().getChange_shuangjpanel();
        jpanel.getLabpointnumber().setText(loginResult.getCanpoint1().toString());
        jpanel.getLabpointnumber1().setText(loginResult.getCanpoint2().toString());
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        int v11 = 0;
        int v22 = 0;
        int v33 = 0;
        int v44 = 0;
        int v55 = 0;
        if(loginResult.getShuangsx() != null) {
            String vs[] = loginResult.getShuangsx().split("\\|");
            String vs1[] = vs[0].split("=");
            String vs2[] = vs[1].split("=");
            v1 = Integer.parseInt(vs1[0]);
            v2 = Integer.parseInt(vs1[1]);
            v3 = Integer.parseInt(vs1[2]);
            v4 = Integer.parseInt(vs1[3]);
            v5 = Integer.parseInt(vs1[4]);
            v11 = Integer.parseInt(vs2[0]);
            v22 = Integer.parseInt(vs2[1]);
            v33 = Integer.parseInt(vs2[2]);
            v44 = Integer.parseInt(vs2[3]);
            v55 = Integer.parseInt(vs2[4]);
        }
        jpanel.getLabrootbone().setText((new StringBuilder(String.valueOf(v1))).toString());
        jpanel.getLabintelligence().setText((new StringBuilder(String.valueOf(v2))).toString());
        jpanel.getLabpower().setText((new StringBuilder(String.valueOf(v3))).toString());
        jpanel.getLabspeed().setText((new StringBuilder(String.valueOf(v4))).toString());
        jpanel.getLabability().setText((new StringBuilder(String.valueOf(v5))).toString());
        jpanel.getLabrootbone1().setText((new StringBuilder(String.valueOf(v11))).toString());
        jpanel.getLabintelligence1().setText((new StringBuilder(String.valueOf(v22))).toString());
        jpanel.getLabpower1().setText((new StringBuilder(String.valueOf(v33))).toString());
        jpanel.getLabspeed1().setText((new StringBuilder(String.valueOf(v44))).toString());
        jpanel.getLabability1().setText((new StringBuilder(String.valueOf(v55))).toString());
    }


    public static void getplayerValue1() {
        Teststatejframe.getTeststatejframe();
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        TeststateJpanel teststateJpanel = Teststatejframe.getTeststatejframe().getTeststateJpanel();
        // 判断飞升与否
        int lvltrue = AnalysisString.lvltrue(loginResult.getGrade());
        teststateJpanel.changeSoaringPanel(lvltrue);

        // 设置面板里面的基本参数
        // 种族
        teststateJpanel.getLabrace().setText(loginResult.getRace_name());
        // 设置帮派
        teststateJpanel.getLabgangs().setText(loginResult.getGangname());
        // 称谓
        teststateJpanel.getLabappellation().setText(loginResult.getTitle());
        // 名字
        teststateJpanel.getLabrolename().setText(loginResult.getRolename());
        // id
        teststateJpanel.getLabappeleid().setText(loginResult.getRole_id() + "");
        // 设置头像
        teststateJpanel.getLabrolehead().setIcon( CutButtonImage.getImage("img/head/" + loginResult.getSpecies_id() + ".png", -1, -1));
        // 设置声望
        teststateJpanel.getLabprestige().setText(loginResult.getPrestige().toString());
        // 设置战绩
        teststateJpanel.getLabrecord().setText(loginResult.getPkrecord().toString());
        // 设置等级
        RolePanelShow.changeGrade(loginResult.getGrade());
        // 设置经验
        // 飞升与不飞升有区别
        if (lvltrue <= 3) {
            String curr = loginResult.getExperience().toString();
            String max = RolePanelShow.accessMaxValue(loginResult.getGrade()).toString();
//            curr = curr.length() > 7&&curr.length() < 9 ? curr.substring(0, curr.length() - 4) + "万" :curr.length() > 8 ? curr.substring(0, curr.length() - 8) + "亿": curr;
//            max = max.length() > 7&&max.length()<9 ? max.substring(0, max.length() - 4) + "万" :max.length() > 8 ? max.substring(0, max.length() - 8) + "亿": max;
            curr = curr.length() > 7&&curr.length() < 9 ? BigDecimal.valueOf(Double.valueOf(curr)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :curr.length() > 8 ? BigDecimal.valueOf(Double.valueOf(curr)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": curr;
            max = max.length() > 7&&max.length()<9 ? BigDecimal.valueOf(Double.valueOf(max)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :max.length() > 8 ? BigDecimal.valueOf(Double.valueOf(max)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": max;
            teststateJpanel.getLabEXP().setText(curr + "/"+ max);
        } else {
            teststateJpanel.getLabEXP().setText(loginResult.getExperience().toString());
        }
        // 可分配点数
        teststateJpanel.getLabpointnumber().setText(loginResult.getCanpoint().toString());
        RoleProperty property = RoleProperty.property;
        if (property == null) {
            return;
        }
        // 根骨输入框
        teststateJpanel.getLabrootbone().setText(RoleProperty.getBone(loginResult) + "");
        // 灵性输入框
        teststateJpanel.getLabintelligence().setText(RoleProperty.getSpir(loginResult) + "");
        // 力量输入框
        teststateJpanel.getLabpower().setText(RoleProperty.getPower(loginResult) + "");
        // 敏捷输入框
        teststateJpanel.getLabspeed().setText(RoleProperty.getSpeed(loginResult) + "");
        // 定力输入框
        teststateJpanel.getLabability().setText(RoleProperty.getCalm(loginResult) + "");
        // 设置hp
        teststateJpanel.getLabHP().setText(loginResult.getHp().intValue() + "/" + RoleProperty.getHp(loginResult));
        // 设置mp
        teststateJpanel.getLabMP().setText(loginResult.getMp().intValue() + "/" + RoleProperty.getMp(loginResult));
        // 设置ap
        teststateJpanel.getLabAP().setText(RoleProperty.getAp(loginResult) + "");
        // 设置sp
        teststateJpanel.getLabSP().setText(RoleProperty.getSp(loginResult) + "");
        // 设置cp(定力)
        teststateJpanel.getLabCP().setText(RoleProperty.getCdz(loginResult) + "");
        //双属性
        Change_shuangJpanel jpanel = Change_shuangJframe.getChange_shuangjframe().getChange_shuangjpanel();
        jpanel.getLabpointnumber().setText(loginResult.getCanpoint1().toString());
        jpanel.getLabpointnumber1().setText(loginResult.getCanpoint2().toString());
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        int v11 = 0;
        int v22 = 0;
        int v33 = 0;
        int v44 = 0;
        int v55 = 0;
        if(loginResult.getShuangsx() != null) {
            String vs[] = loginResult.getShuangsx().split("\\|");
            String vs1[] = vs[0].split("=");
            String vs2[] = vs[1].split("=");
            v1 = Integer.parseInt(vs1[0]);
            v2 = Integer.parseInt(vs1[1]);
            v3 = Integer.parseInt(vs1[2]);
            v4 = Integer.parseInt(vs1[3]);
            v5 = Integer.parseInt(vs1[4]);
            v11 = Integer.parseInt(vs2[0]);
            v22 = Integer.parseInt(vs2[1]);
            v33 = Integer.parseInt(vs2[2]);
            v44 = Integer.parseInt(vs2[3]);
            v55 = Integer.parseInt(vs2[4]);
        }
        jpanel.getLabrootbone().setText((new StringBuilder(String.valueOf(v1))).toString());
        jpanel.getLabintelligence().setText((new StringBuilder(String.valueOf(v2))).toString());
        jpanel.getLabpower().setText((new StringBuilder(String.valueOf(v3))).toString());
        jpanel.getLabspeed().setText((new StringBuilder(String.valueOf(v4))).toString());
        jpanel.getLabability().setText((new StringBuilder(String.valueOf(v5))).toString());
        jpanel.getLabrootbone1().setText((new StringBuilder(String.valueOf(v11))).toString());
        jpanel.getLabintelligence1().setText((new StringBuilder(String.valueOf(v22))).toString());
        jpanel.getLabpower1().setText((new StringBuilder(String.valueOf(v33))).toString());
        jpanel.getLabspeed1().setText((new StringBuilder(String.valueOf(v44))).toString());
        jpanel.getLabability1().setText((new StringBuilder(String.valueOf(v55))).toString());
    }
    
    /**
     * 召唤兽增加对应的属性
     */
    public static void getPetValue() {
        // 刷新面板
        showPetValue();
    }
    
    public static void showPetValue() {
    	showPetValue(true);
    }
    /**
     * 进行召唤兽根骨属性面板刷新
     */
    public static void showPetValue(boolean showHead) {
        RoleSummoning pet = UserMessUntil.getChosePetMes();
        if (pet != null) {
            // 属性
            int[] pets = PetProperty.getPetHMASp(pet);
            TestPetJpanel.getLabHP().setText(pet.getBasishp() + "/" + pets[0]);
            TestPetJpanel.getLabMP().setText(pet.getBasismp() + "/" + pets[1]);
            TestPetJpanel.getLabAP().setText(pets[2] + "");
            TestPetJpanel.getLabSP().setText(pets[3] + "");
            TestPetJpanel.getLabCP().setText(pets[4] + "");
            // 设置对应的根骨灵性
            TestPetJpanel.getLabrootbone().setText(pet.getZBone() + "");
            TestPetJpanel.getLabintelligence().setText(pet.getZSpir() + "");
            TestPetJpanel.getLabpower().setText(pet.getZPower() + "");
            TestPetJpanel.getLabspeed().setText(pet.getZSpeed() + "");
            TestPetJpanel.getLabconcentrate().setText(pet.getZCalm() + "");
            // 可分配点数
            TestPetJpanel.getLabpointnumber().setText(pet.getCanpoint() + "");

            String curr = pet.getExp().toString();
        	String max = GetExp.getBBExp(pet.getTurnRount(), AnalysisString.petLvlint(pet.getGrade())) + "";
        	
//        	curr = curr.length() > 7 ? curr.substring(0, curr.length() - 3) + "K" : curr;
//        	max = max.length() > 7 ? max.substring(0, max.length() - 3) + "K" : max;

            curr = curr.length() > 7&&curr.length() < 9 ? BigDecimal.valueOf(Double.valueOf(curr)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :curr.length() > 8 ? BigDecimal.valueOf(Double.valueOf(curr)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": curr;
            max = max.length() > 7&&max.length()<9 ? BigDecimal.valueOf(Double.valueOf(max)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :max.length() > 8 ? BigDecimal.valueOf(Double.valueOf(max)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": max;
            TestPetJpanel.getLabEXP().setText(curr + "/" + max);
            // 忠诚
            TestPetJpanel.getLabloyalty().setText(pet.getFaithful().toString());
            // 亲密
            TestPetJpanel.getLabclose().setText(pet.getFriendliness() + "");
            // 等级
            PetPanelShow.changeGrade(pet.getGrade(), pet.getSummoningname());

            // 刷新血条
            if (showHead) {
            	Article.souxie(pet);
            }
            // 判断选中的召唤兽是不是携带的召唤兽
            if (RoleData.getRoleData().getLoginResult().getSummoning_id() != null) {
                // 有携带的召唤兽
                if ((RoleData.getRoleData().getLoginResult().getSummoning_id().compareTo(UserMessUntil.getChosePetMes().getSid())) == 0) {
                    TestPetJpanel.getTestPetJpanel().getBtnwar().setText("休息");
                    TestPetJpanel.getTestPetJpanel().getBtnwar().setTypeBtn(3);
                } else {
                	TestPetJpanel.getTestPetJpanel().getBtnwar().setText("参战");
                    TestPetJpanel.getTestPetJpanel().getBtnwar().setTypeBtn(2);
                }
                //1级展示灵犀技能313611232
                if (UserMessUntil.getChosePetMes() != null && UserMessUntil.getChosePetMes().getTurnRount() <= 4) {
                	TestPetJpanel.getTestPetJpanel().getLingxi().setVisible(true);
                } else {
                	TestPetJpanel.getTestPetJpanel().getLingxi().setVisible(false);
                }
            }
            // 将内丹也展示出来
            // 判断这只召唤兽是否有内丹
            if (pet.getInnerGoods() != null && !pet.getInnerGoods().equals("")) {// 有
                String[] strings = pet.getInnerGoods().split("\\|");
                for (int i = 0; i < 3; i++) {
                    TestPetJpanel.getLabNedan()[i].setGoodstable(null);
                    TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
                }
                if (strings.length > 0) {
                    for (int i = 0; i < strings.length; i++) {
                        // 将内丹物品放进去监听中
                        TestPetJframe.getTestPetJframe().getTestPetJpanel().add(TestPetJpanel.getLabNedan()[i]);
                        TestPetJpanel.getLabNedan()[i].setGoodstable(GoodsListFromServerUntil.fushis
                                .get(new BigDecimal(strings[i])));
                    }
                }
            } else {// 没有
                for (int i = 0; i < 3; i++) {
                    TestPetJpanel.getLabNedan()[i].setGoodstable(null);
                    TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
                }
            }
        }
    }

    /**
     * 清空界面
     */
    public static void clearWindow() {
        TestPetJpanel.getLabname().setText("");
        // 属性
        TestPetJpanel.getLabHP().setText("");
        TestPetJpanel.getLabMP().setText("");
        TestPetJpanel.getLabAP().setText("");
        TestPetJpanel.getLabSP().setText("");
        // 设置对应的根骨灵性
        TestPetJpanel.getLabrootbone().setText("");
        TestPetJpanel.getLabintelligence().setText("");
        TestPetJpanel.getLabpower().setText("");
        TestPetJpanel.getLabspeed().setText("");
        // 可分配点数
        TestPetJpanel.getLabpointnumber().setText("");
        TestPetJpanel.getLabEXP().setText("");
        // 忠诚
        TestPetJpanel.getLabloyalty().setText("");
        // 等级
        TestPetJpanel.getLablevel().setText("");
        // 内丹
        for (int i = 0; i < 3; i++) {
            TestPetJpanel.getLabNedan()[i].setGoodstable(null);
            TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
        }
    }

    /**
     * 当前等级换算
     */
    public static int newgrade(int grade) {
        int newgrade = 0;// 判断人物的等级
        if (grade <= 102) {
            newgrade = grade;
        } else if (grade > 102 && grade <= 210) {
            newgrade = grade - 102 + 14;
        } else if (grade > 210 && grade <= 338) {
            newgrade = grade - 210 + 14;
        } else if (grade > 338 && grade <= 504) {
            newgrade = grade - 338 + 14;
        } else if (grade > 504) {
            newgrade = grade - 504 + 14;
        }
        return newgrade;
    }

    /**
     * 进行确认加点
     * 
     * @throws Exception
     */
    public static void sureGetPlayerPoint() {
//         getplayerValue();
        // 刷新装备属性
        RoleProperty.getRoleProperty().equipWearOff();
    }
}
