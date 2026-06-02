package org.come.mouslisten;

import javax.swing.ImageIcon;

import org.come.Frame.PetSkillsJframe;
import org.come.Jpanel.PetSkillsJpanel;
import org.come.bean.Skill;
import org.come.until.UserMessUntil;

public class ChosePetSkillsMouslisten {

    // 刷新展示召唤兽技能的方法
    public static void refreshPetSkills() {
        PetSkillsJpanel petSkillsJpanel = PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel();
        int Skillwl1 = 0;
        // 判断该召唤兽是否有技能
        if (UserMessUntil.getChosePetMes() != null && UserMessUntil.getChosePetMes().getPetSkills() != null && !UserMessUntil.getChosePetMes().getPetSkills().equals("")) {
            String[] petskills = UserMessUntil.getChosePetMes().getPetSkills().split("\\|");
            // 先将界面清空
            for (int i = 0; i < 9; i++) {
                petSkillsJpanel.getLabPetskills()[i].setIcon(null);
                petSkillsJpanel.getShowPetSkills()[i].setSkill(null);
            }
            // 将技能展示出来
            for (int i = 0; i < petskills.length; i++) {
                Skill skill = UserMessUntil.getSkillBean().getSkillMap().get(petskills[i]);
                ImageIcon img = new ImageIcon("img/skill/wxs_" + petskills[i] + ".png");
                img.setImage(img.getImage().getScaledInstance(50, 50, 10));

                if (UserMessUntil.getChosePetMes().getPetSkillswl() != null &&
                        !UserMessUntil.getChosePetMes().getPetSkillswl().equals("")) {
                    String[] petskillswl = UserMessUntil.getChosePetMes().getPetSkillswl().split("\\|");
                    for (int i1 = 0; i1 < petskillswl.length; i1++) {
                        String[] level = petskillswl[i1].split("=");
                        if (petskills[i].equals(level[0])) {
                            Skillwl1 = Integer.parseInt(level[1]);
                        }
                    }
                }
                petSkillsJpanel.getShowPetSkills()[i].setSkillwl(Skillwl1);
                if (Skillwl1 == 0) {
                    petSkillsJpanel.getLabPetskills()[i].setIcon(img);
                } else {
                    ImageIcon img1 = new ImageIcon("img/skill/wxs_" + petskills[i] + "x.png");
                    img1.setImage(img1.getImage().getScaledInstance(52, 52, 10));
                    petSkillsJpanel.getLabPetskills()[i].setIcon(img1);
                }
                petSkillsJpanel.getShowPetSkills()[i].setSkill(skill);
                Skillwl1 = 0;
            }

            if (UserMessUntil.getChosePetMes().getOpenSeal() <= 8) {
                for (int i = UserMessUntil.getChosePetMes().getOpenSeal(); i < 9; i++) {
                    petSkillsJpanel.getLabPetskills()[i].setIcon(new ImageIcon("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png"));
                    petSkillsJpanel.getShowPetSkills()[i].setSkill(null);
                }
            }
        } else {

            // 先将界面清空
            for (int i = 0; i < 9; i++) {

                petSkillsJpanel.getLabPetskills()[i].setIcon(null);
                petSkillsJpanel.getShowPetSkills()[i].setSkill(null);

            }

            if (UserMessUntil.getChosePetMes().getOpenSeal() <= 8) {

                for (int i = UserMessUntil.getChosePetMes().getOpenSeal(); i < 9; i++) {

                    petSkillsJpanel.getLabPetskills()[i].setIcon(new ImageIcon(
                            "img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png"));
                    petSkillsJpanel.getShowPetSkills()[i].setSkill(null);

                }
            }
        }

        //启灵技能
//        if (UserMessUntil.getChosePetMes() != null && UserMessUntil.getChosePetMes().getPetQlSkills() != null && !UserMessUntil.getChosePetMes().getPetQlSkills().equals("")) {
//            String[] petnaturalskill = UserMessUntil.getChosePetMes().getPetQlSkills().split("\\|");
//            int i;
//            for (i = 0; i < 6; i++) {
//                petSkillsJpanel.getQlPetskills()[i].setIcon(null);
//                petSkillsJpanel.getShowQlPetSkills()[i].setSkill(null);
//            }
//            for (i = 0; i < petnaturalskill.length; i++) {
//                Skill skill = UserMessUntil.getSkillBean().getSkillMap().get(petnaturalskill[i]);
//                ImageIcon img = new ImageIcon("img/skill/wxs_" + petnaturalskill[i] + ".png");
//                img.setImage(img.getImage().getScaledInstance(50, 50, 10));
//                if (UserMessUntil.getChosePetMes().getPetSkillswl() != null &&
//                        !UserMessUntil.getChosePetMes().getPetSkillswl().equals("")) {
//                    String[] petskillswl = UserMessUntil.getChosePetMes().getPetSkillswl().split("\\|");
//                    for (int i1 = 0; i1 < petskillswl.length; i1++) {
//                        String[] level = petskillswl[i1].split("=");
//                        if (petnaturalskill[i].equals(level[0])) {
//                            Skillwl1 = Integer.parseInt(level[1]);
//                        }
//                    }
//                }
//                petSkillsJpanel.getShowQlPetSkills()[i].setSkillwl(Skillwl1);
//                if (Skillwl1 == 0) {
//                    petSkillsJpanel.getQlPetskills()[i].setIcon(img);
//                } else {
//                    ImageIcon img1 = new ImageIcon("img/skill/wxs_" + petnaturalskill[i] + "x.png");
//                    img1.setImage(img1.getImage().getScaledInstance(52, 52, 10));
//                    petSkillsJpanel.getQlPetskills()[i].setIcon(img1);
//                }
//                petSkillsJpanel.getShowQlPetSkills()[i].setSkill(skill);
//                Skillwl1 = 0;
//            }
//            if (UserMessUntil.getChosePetMes().getOpenql().intValue() <= 5)
//                for (i = UserMessUntil.getChosePetMes().getOpenql().intValue(); i < 6; i++) {
//                    petSkillsJpanel.getQlPetskills()[i].setIcon(new ImageIcon("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png"));
//                    petSkillsJpanel.getShowQlPetSkills()[i].setSkill(null);
//                }
//        } else {
//            int i;
//            for (i = 0; i < 6; i++) {
//                petSkillsJpanel.getQlPetskills()[i].setIcon(null);
//                petSkillsJpanel.getShowQlPetSkills()[i].setSkill(null);
//            }
//            if (UserMessUntil.getChosePetMes().getOpenql().intValue() <= 6) {
//                for (i = UserMessUntil.getChosePetMes().getOpenql().intValue(); i < 6; i++) {
//                    petSkillsJpanel.getQlPetskills()[i].setIcon(new ImageIcon("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png"));
//                    petSkillsJpanel.getShowQlPetSkills()[i].setSkill(null);
//                }
//            }
//        }

        // 判断召唤兽有没有神兽技能
        if (UserMessUntil.getChosePetMes().getBeastSkills() != null && !UserMessUntil.getChosePetMes().getBeastSkills().equals("")) {
            // 先清空
            petSkillsJpanel.getLabPetskills()[8].setIcon(null);
            petSkillsJpanel.getShowPetSkills()[8].setSkill(null);
            // 将技能展示出来
            Skill skill = UserMessUntil.getSkillBean().getSkillMap().get(UserMessUntil.getChosePetMes().getBeastSkills());
            ImageIcon img = new ImageIcon("img/skill/wxs_" + UserMessUntil.getChosePetMes().getBeastSkills() + ".png");
            img.setImage(img.getImage().getScaledInstance(50, 50, 10));
            petSkillsJpanel.getLabPetskills()[8].setIcon(img);
            petSkillsJpanel.getShowPetSkills()[8].setSkill(skill);
        } else {
            // 先将界面清空
            petSkillsJpanel.getLabPetskills()[8].setIcon(null);
            petSkillsJpanel.getShowPetSkills()[8].setSkill(null);
            if (UserMessUntil.getChosePetMes().getOpenSeal() < 9) {
                petSkillsJpanel.getLabPetskills()[8].setIcon(new ImageIcon("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png"));
                petSkillsJpanel.getShowPetSkills()[8].setSkill(null);
            }
        }

        //天生技能图片
//        if (UserMessUntil.getChosePetMes().getSkill() != null && !UserMessUntil.getChosePetMes().getSkill().equals("")) {
//            String[] petnaturalskill = UserMessUntil.getChosePetMes().getSkill().split("\\|");
//            for (int i = 0; i < 6; i++) {
//                petSkillsJpanel.getTsskills()[i].setIcon(null);
//                petSkillsJpanel.getShowtsSkills()[i].setSkill(null);
//                petSkillsJpanel.getBox().setText("");
//            }
//            for (int i = 0; i < petnaturalskill.length; i++) {
//                Skill skill = UserMessUntil.getSkillBean().getSkillMap().get(petnaturalskill[i]);
//                ImageIcon img = new ImageIcon("inkImg/petskill/" + petnaturalskill[i] + ".png");
//                img.setImage(img.getImage().getScaledInstance(50, 50, 10));
//                petSkillsJpanel.getTsskills()[i].setIcon(img);
//                petSkillsJpanel.getShowtsSkills()[i].setSkill(skill);
//            }
//        }else{
//            for (int i = 0; i < 6; i++) {
//                petSkillsJpanel.getTsskills()[i].setIcon(null);
//                petSkillsJpanel.getShowtsSkills()[i].setSkill(null);
//                petSkillsJpanel.getBox().setText("");
//            }
//        }


        // 先将召唤兽面板的天生技能清空
//        PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getModelNaturalskill().removeAllElements();
        // 判断召唤兽有没有天生技能
//        if (UserMessUntil.getChosePetMes().getSkill() != null && !UserMessUntil.getChosePetMes().getSkill().equals("")) {
// 天生技能图片 隐藏原来的部分
            String[] petnaturalskill = UserMessUntil.getChosePetMes().getSkill().split("\\|");
//            for (int i = 0; i < petnaturalskill.length; i++) {
//                Skill skill = UserMessUntil.getSkillBean().getSkillMap().get(petnaturalskill[i]);
//                // 将召唤兽技能展示出来
//                PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getModelNaturalskill()
//                        .add(i, skill.getSkillname());
//            }
//        }
        //葫芦娃
        PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().addNaturalSkills(UserMessUntil.getChosePetMes());
    }

}
