package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.Frame.MsgJframe;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.mouslisten.GoodsMouslisten;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.mouslisten.PetEquipMouslisten;
import org.come.summonequip.JframeSummonEquipMain;
import org.come.summonequip.JpanelSummonEquipMain;
import org.come.until.*;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.PetEquipmentBtn;
import com.tool.btn.goodbtn;
import com.tool.image.ImageMixDeal;
import com.tool.pet.PetProperty;
import com.tool.tcpimg.UIUtils;

public class PetEquipmentJpanel extends JPanel {

    public JLabel[] GoodsListLabel = new JLabel[24]; // 用来存放24个物品表格
    // 放置4个背包切换按钮
    private goodbtn[] btnrights;
    private GoodsMouslisten[] goodsMouslistens = new GoodsMouslisten[24];// 用来存放24个物品的格子监听

    private JLabel[] labpetequ = new JLabel[4]; // 放置召唤兽的装备
    /** 召唤兽装备技能槽 */
    private JLabel equipSkillLab;
    /** 1洗练按钮forgeBtn<br> */
    private PetEquipmentBtn forgeBtn;
    /** 召唤兽装备技能信息 */
    private String equipSkillMessage;

    public PetEquipmentJpanel() {

        this.setPreferredSize(new Dimension(369, 499));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 67);
        offBtn.setBounds(335, 0, 25, 25);
        this.add(offBtn);

        // 放置召唤兽的装备
        for (int i = 0; i < 4; i++) {
            labpetequ[i] = new JLabel(){
            	@Override
            	protected void paintComponent(Graphics g) {
            		// TODO Auto-generated method stub
            		if (getIcon()!=null) {
            			g.setColor(UIUtils.COLOR_Pack);
            			g.fillRect(0, 0, 39, 39);	
					}
            		super.paintComponent(g);
            	}
            	
            };
            PetEquipMouslisten equipMouslisten = new PetEquipMouslisten(this, i);
            labpetequ[i].addMouseListener(equipMouslisten);
            if (i == 3) {
                labpetequ[i].setBounds(275, 173, 39, 39);
            } else {
                labpetequ[i].setBounds(42, 75 + i * 49, 39, 39);
            }
            this.add(labpetequ[i]);
        }
        // 存放物品的表格1~24
        for (int i = 0; i < 24; i++) {
            int row = i % 6;
            int col = i / 6;
            GoodsListLabel[i] = new JLabel();
            GoodsListLabel[i].setBounds(26 + row * 51, 268 + col * 51, 49, 49);
            goodsMouslistens[i] = new GoodsMouslisten(i);
            GoodsListLabel[i].addMouseListener(goodsMouslistens[i]);
            this.add(GoodsListLabel[i]);
        }
        // 背包四个页数的按钮
        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(332, 268 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }

        getEquipSkillLab();
        getForgeBtn();
    }

    /**
     * 重置可用按钮类型
     */
    public void btntype(int path) {
        for (int i = 0; i < path; i++) {
            btnrights[i].btntypechange(2);
        }
    }

    /** 初始化召唤兽装备 */
    public void showPet(RoleSummoning pet) {
        for (int i = 0; i < labpetequ.length; i++) {
            labpetequ[i].setIcon(null);
        }
        String stype = pet.getStye();
//        if (stype == null || stype.length() <= 1) {
//            return;
//        }
        if (stype == null ) {
            return;
        }
        String[] v = stype.split("\\|");
        for (int i = 1; i < v.length; i++) {
            String[] vs = v[i].split("-");
            if (vs.length >= 2) {
                Goodstable goodstable = GoodsListFromServerUntil.fushis.get(new BigDecimal(vs[1]));
                if (goodstable != null) {
                    ImageIcon icon = GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),39,39);
                    labpetequ[Integer.parseInt(vs[0])].setIcon(icon);
                }
            }
        }
        trueSkillIdView(v);
        equipSkillMessage = trueSkillId(v,pet);
    }

    /**
     * 判断三个召唤兽装备觉醒技是否一致(返回三个觉醒技的平均值)
     */
    public String trueSkillId(String[] v,RoleSummoning pet) {
        StringBuffer skillMessage = null;
        ArrayList<Goodstable> summonEquips = JframeSummonEquipMain.getJframeSummonEquipMain()
                .getJpanelSummonEquipMain().getSummonEquips(v);
        if (summonEquips.size() >= 3) {// 有三个装备时
            String[] skillIds = new String[3];
            for (int j = 0; j < summonEquips.size(); j++) {
                String[] values = summonEquips.get(j).getValue().split("\\|");
                // 取出觉醒技
                String valuesMessage = JframeSummonEquipMain.getJframeSummonEquipMain().getJpanelSummonEquipMain()
                        .getValuesMessage(values, "觉醒技");
                if (valuesMessage != null) {// 存在召唤兽装备技能
                    // 取出召唤兽装备技能Id
                    skillIds[j] = valuesMessage;
                } else {
                    break;
                }
                if (j == 2) {
                    String[] skillOne = skillIds[0].split("&");
                    String[] skillTwo = skillIds[1].split("&");
                    String[] skillThree = skillIds[2].split("&");
                    if (skillOne[1].equals(skillTwo[1]) && skillOne[1].equals(skillThree[1])) {// 三个装备的觉醒技一致
                        //乱舞狂刀浪淘沙专属觉醒技能
                        if(skillOne[1].equals("1321")){
                            if(pet.getSummoningid().equals("200099")){
                                skillMessage = new StringBuffer();
                                BigDecimal quality = averageMath(skillOne[2], skillTwo[2], skillThree[2]);
                                BigDecimal exp = averageMath(skillOne[3], skillTwo[3], skillThree[3]);
                                skillMessage.append(skillOne[1]);
                                skillMessage.append("&");
                                skillMessage.append(quality);
                                skillMessage.append("&");
                                skillMessage.append(exp.intValue());
                            }
                        }else{
                            skillMessage = new StringBuffer();
                            BigDecimal quality = averageMath(skillOne[2], skillTwo[2], skillThree[2]);
                            BigDecimal exp = averageMath(skillOne[3], skillTwo[3], skillThree[3]);
                            skillMessage.append(skillOne[1]);
                            skillMessage.append("&");
                            skillMessage.append(quality);
                            skillMessage.append("&");
                            skillMessage.append(exp.intValue());
                        }
                    }
                }
            }
        }
        return skillMessage == null ? null : skillMessage.toString();
    }

    /**
     * 判断三个召唤兽装备觉醒技是否一致(刷新页面)
     */
    public void trueSkillIdView(String[] v) {
        ArrayList<Goodstable> summonEquips = JframeSummonEquipMain.getJframeSummonEquipMain()
                .getJpanelSummonEquipMain().getSummonEquips(v);
        if (summonEquips.size() < 3) {
            equipSkillLab.setIcon(CutButtonImage.getImage("img/lingbao/msg/圆封.png", 28, 28));
        } else {// 有三个装备时
            String[] skillIds = new String[3];
            for (int j = 0; j < summonEquips.size(); j++) {
                String[] values = summonEquips.get(j).getValue().split("\\|");
                // 取出觉醒技
                String valuesMessage = JframeSummonEquipMain.getJframeSummonEquipMain().getJpanelSummonEquipMain()
                        .getValuesMessage(values, "觉醒技");
                if (valuesMessage != null) {// 存在召唤兽装备技能
                    // 取出召唤兽装备技能Id
                    skillIds[j] = valuesMessage.split("&")[1];
                } else {
                    break;
                }
                if (j == 2) {
                    if (skillIds[0].equals(skillIds[1]) && skillIds[0].equals(skillIds[2])) {// 三个装备的觉醒技一致
                        equipSkillLab.setIcon(CutButtonImage.getImage("img/skill/jx.png", -1, -1));
                    } else {
                        equipSkillLab.setIcon(CutButtonImage.getImage("img/lingbao/msg/圆封.png", -1, -1));
                    }
                }
            }
        }

        JpanelSummonEquipMain jpanelSummonEquipMain = JframeSummonEquipMain.getJframeSummonEquipMain()
                .getJpanelSummonEquipMain();
        if (jpanelSummonEquipMain.getJpanelNowEquip().isVisible()) {
            jpanelSummonEquipMain.getpaneMessage();
        }
    }

    /** 三个参数求平均 */
    public static BigDecimal averageMath(String one, String two, String three) {
        return (new BigDecimal(one).add(new BigDecimal(two)).add(new BigDecimal(three))).divide(new BigDecimal(3), 2,
                BigDecimal.ROUND_HALF_UP);
    }

    /** 穿脱装备 0-3脱指定位置装备 -1是穿装备 good不为空 */
    public void Equip(RoleSummoning pet, Goodstable good, int type) {
        String yb = pet.getStye();
        BigDecimal id = null;
        if (type != -1) {
            id = pet.ChangePart(null, type);
            labpetequ[type].setIcon(null);
        } else {
            type = getPetGoodType(good.getType());
            labpetequ[type].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),39,39));
            good.setStatus(1);
            GoodsMouslisten.gooduse(good, 0);
            GoodsListFromServerUntil.Deletebiaoid(good.getRgid());
            id = pet.ChangePart(good, type);
            GoodsListFromServerUntil.fushis.put(good.getRgid(), good);
        }
        Goodstable goodstable = GoodsListFromServerUntil.fushis.remove(id);
        if (goodstable != null) {
            goodstable.setStatus(0);
            GoodsMouslisten.gooduse(goodstable, 0);
            GoodsListFromServerUntil.addGood(goodstable);
        }
        int[] pets = PetProperty.getPetHMASp(pet);
        pet.setBasishp(pets[0]);
        pet.setBasismp(pets[1]);
        PetAddPointMouslisten.showPetValue();
        TestPetJpanel.part = null;
        if (!yb.equals(pet.getStye())) {
            //修复召唤兽刷属性
            SendRoleAndRolesummingUntil.sendRoleSumming("C"+GsonUtil.getGsonUtil().getgson().toJson(pet));
        }
        trueSkillIdView(pet.getStye().split("\\|"));
    }

    /** 获取装备的类型 */
    // 0兽环 1兽铃 2兽甲 3彩晶石
    public static int getPetGoodType(Long type) {
        if (type == 510) {
            return 0;
        } else if (type == 511) {
            return 1;
        } else if (type == 512) {
            return 2;
        } else if (type == 729) {
            return 3;
        }
        return 4;
    }

    private ImageIcon icon = new ImageIcon("inkImg/background/S64.png");

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.drawImage(icon.getImage(), 0, 0, 360, 499, this);
        if (TestPetJpanel.part != null) {
            TestPetJpanel.part.draw(g, 185, 185, 0, ImageMixDeal.userimg.getTime());
        }
        // 画物品的图片和数量
        GoodsListFromServerUntil.draw(g, 26, 268);
    }

    public JLabel[] getGoodsListLabel() {
        return GoodsListLabel;
    }

    public void setGoodsListLabel(JLabel[] goodsListLabel) {
        GoodsListLabel = goodsListLabel;
    }

    public goodbtn[] getBtnrights() {
        return btnrights;
    }

    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }

    public GoodsMouslisten[] getGoodsMouslistens() {
        return goodsMouslistens;
    }

    public void setGoodsMouslistens(GoodsMouslisten[] goodsMouslistens) {
        this.goodsMouslistens = goodsMouslistens;
    }

    public JLabel[] getLabpetequ() {
        return labpetequ;
    }

    public void setLabpetequ(JLabel[] labpetequ) {
        this.labpetequ = labpetequ;
    }

    public JLabel getEquipSkillLab() {
        if (equipSkillLab == null) {
            equipSkillLab = new JLabel();
            equipSkillLab.setIcon(CutButtonImage.getImage("img/lingbao/msg/圆封.png", -1, -1));
            equipSkillLab.setBounds(172, 197, 28, 28);
            equipSkillLab.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (equipSkillMessage != null) {
                        String[] split = equipSkillMessage.split("&");
                        Skill skill = UserMessUntil.getSkillId(split[0]);
                        MsgJframe
                                .getJframe()
                                .getJapnel()
                                .TYC(skill != null ? skill.getSkillname() : "",
                                        " #cFFFF00【技能等级】 "
                                                + JpanelSummonEquipMain.expChangeLevel(Long.parseLong(split[2]))
                                                + "#r 【类型】 通用#r#G"
                                                + GoodsMsgJpanel.SummonSkillRemark(skill.getRemark(), skill, split[1],
                                                        JpanelSummonEquipMain.expChangeLevel(Long.parseLong(split[2]))
                                                                + ""));
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    FormsManagement.HideForm(46);// 隐藏窗体
                }
            });
            this.add(equipSkillLab);
        }
        return equipSkillLab;
    }

    public void setEquipSkillLab(JLabel equipSkillLab) {
        this.equipSkillLab = equipSkillLab;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public PetEquipmentBtn getForgeBtn() {
        if (forgeBtn == null) {
            forgeBtn = new PetEquipmentBtn("inkImg/button/B59.png", 1, "洗练", 1);
            forgeBtn.setBounds(153, 228, 68, 26);
            this.add(forgeBtn);
        }
        return forgeBtn;
    }

    public void setForgeBtn(PetEquipmentBtn forgeBtn) {
        this.forgeBtn = forgeBtn;
    }

    public String getEquipSkillMessage() {
        return equipSkillMessage;
    }

    public void setEquipSkillMessage(String equipSkillMessage) {
        this.equipSkillMessage = equipSkillMessage;
    }

}
