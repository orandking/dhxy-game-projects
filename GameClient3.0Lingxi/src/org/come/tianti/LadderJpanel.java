package org.come.tianti;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.NewPart;
import com.tool.tcp.PartTwo;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.bean.LoginResult;
import org.come.until.CutButtonImage;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class LadderJpanel extends JPanel {
    // 背景图片
    private ImageIcon beijing;
    // 头像图片
    private JLabel headImg;
    private LadderPanelBtn startTheGame, ladderPoints, ladderLottery, award1, award2, award3;
    private String seasonInfo = "";
    private String currSeason = "";
    private List<LoginResult> loginResultList;

    public LadderJpanel() {
        this.setPreferredSize(new Dimension(682, 475));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        beijing = new ImageIcon("inkImg/background/S284.png");

        headImg = new JLabel();
        headImg.setBounds(30, 50, 75, 100);
        ImageIcon Img = CutButtonImage.getImage("img/head/" + RoleData.getRoleData().getLoginResult().getSpecies_id() + ".png", 75, 100);
        headImg.setIcon(Img);
        this.add(headImg);


        //开始比赛
        startTheGame = new LadderPanelBtn("inkImg/button/ttgo.png", 1, 1);
        startTheGame.setBounds(550, 60, 98, 19);
        this.add(startTheGame);
        //天梯积分
        ladderPoints = new LadderPanelBtn("inkImg/button/ttjf.png", 1, 2);
        ladderPoints.setBounds(550, 90, 98, 19);
        this.add(ladderPoints);

        //天梯抽奖
        ladderLottery = new LadderPanelBtn("inkImg/button/ttjc.png", 1, 3);
        ladderLottery.setBounds(550, 120, 98, 19);
        this.add(ladderLottery);
        //奖励1
        award1 = new LadderPanelBtn("inkImg/button/ttcc1.png", 1, 4);
        award1.setBounds(450, 60, 72, 19);
        this.add(award1);
        //奖励2
        award2 = new LadderPanelBtn("inkImg/button/ttcc10.png", 1, 5);
        award2.setBounds(450, 90, 72, 19);
        this.add(award2);
        //奖励3
        award3 = new LadderPanelBtn("inkImg/button/ttcc20.png", 1, 6);
        award3.setBounds(450, 120, 72, 19);
        this.add(award3);



        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 604);
        offBtn.setBounds(684 - 37, 10, 25, 25);
        this.add(offBtn);
    }
    NewPart part;
    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.drawImage(beijing.getImage(), 0, 0, 674, 449, null);
        LoginResult login = RoleData.getRoleData().getLoginResult();
        BigDecimal ttRecord = login.getScoretype("天梯积分");
        String userName = login.getRolename();
        g.setFont(UIUtils.TEXT_BOLD_FONT);
        if (loginResultList != null) {
            g.setFont(UIUtils.TEXT_FONT);
            for (int i = 0; i < 5; i++) {
                LoginResult loginResult = loginResultList.get(i);
//                int cout = loginResult.getTtFail() + loginResult.getFighting();
//                if (cout == 0)
//                    continue;teamArena
                g.setColor(Color.black);

                String skin = loginResult.getSpecies_id().toString();
                part = SpriteFactory.createPart(skin, 2, 1, null);
                part.draw(g, 100 + i * 120, 270, 4, ImageMixDeal.userimg.getTime());
                Ladder ladder = getLadder(loginResult.getGrade());
                g.setColor(ladder.getColor());
                g.drawString(loginResult.getRolename(), 95 + i * 115, 325);
                g.drawString(ladder.getLevel(), 95 + i * 115, 342);
                g.setColor(Color.black);
                g.drawString("胜" + loginResult.getTtVictory() + "/败" + loginResult.getTtFail(), 95 + i * 115, 380);
//                    g.drawString(ttRecord.toString(), 95 + i * 115, 360);
                g.drawString(getTilte(loginResult.getTtRecord().intValue()), 95 + i * 115, 360);

            }
        }

        Boolean b = false;
        Integer index = 0;
        if (loginResultList != null) {
            for (LoginResult loginResult : loginResultList) {
                index += 1;
                if (loginResult.getRole_id().compareTo(login.getRole_id()) == 0) {
                    login=loginResult;
                    b = true;
                    break;
                }
            }
        }

        Ladder ladder = getLadder(login.getGrade());

//        g.setColor(ladder.getColor());
        g.setColor(Color.black);
        g.drawString(userName, 150, 75);
        g.drawString(ladder.getLevel(), 150, 105);
        g.drawString(ttRecord.intValue() + "", 150, 135);
        g.drawString("胜" + login.getTtVictory() + "/败" + login.getTtFail(), 350, 75);
        g.drawString(b ? "第 " + index + " 名" : "暂未上榜", 350, 105);
        g.drawString("暂无排名", 350, 136);


//        Graphics2D g2d = (Graphics2D) g.create();
//        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
//        g2d.setFont(UIUtils.TEXT_HYK20);
//        g2d.drawString(this.currSeason, 50, 40);
//
//        g2d.setFont(UIUtils.TEXT_NAME_FONT);
//        g2d.setColor(Color.red);
//        g2d.drawString(this.seasonInfo, 50, 170);

    }

    private Ladder getLadder(Integer grade) {
        Ladder ladder = new Ladder();
        // 判断人物的等级
        if (grade <= 102) {
            ladder.setColor(new Color(0, 255, 0));
            ladder.setLevel("0转" + grade + "级");
        } else if (grade > 102 && grade <= 210) {
            ladder.setColor(new Color(255, 140, 0));
            ladder.setLevel("1转" + (grade - 102 + 14) + "级");
        } else if (grade > 210 && grade <= 338) {
            ladder.setColor(new Color(0, 245, 255));
            ladder.setLevel("2转" + (grade - 210 + 14) + "级");
        } else if (grade > 338 && grade <= 459) {
            ladder.setColor(new Color(238, 44, 44));
            ladder.setLevel("3转" + (grade - 338 + 59) + "级");
        } else if (grade > 459) {
            ladder.setColor(new Color(155, 48, 255));
            ladder.setLevel("飞升" + (grade - 459 + 139) + "级");
        }
        return ladder;
    }
    public  String getTilte(int pk) {
        if (pk < 100)
            return "倔强青铜" + pk + "点";
        if (pk < 200)
            return "秩序白银" + (pk - 100) + "点";
        if (pk < 300)
            return "荣耀黄金" + (pk - 200) + "点";
        if (pk < 400)
            return "尊贵铂金" + (pk - 300) + "点";
        if (pk < 500)
            return "永恒钻石" + (pk - 400) + "点";
        if (pk < 600)
            return "至尊星耀" + (pk - 500) + "点";
        if (pk < 700) {
            return "最强王者" + (pk - 600) + "点";
        }
        return "荣耀王者" + (pk - 700) + "点";
    }
    public String getSeasonInfo() {
        return seasonInfo;
    }

    public void setSeasonInfo(String seasonInfo) {
        this.seasonInfo = seasonInfo;
    }

    public String getCurrSeason() {
        return currSeason;
    }

    public void setCurrSeason(String currSeason) {
        this.currSeason = currSeason;
    }

    public List<LoginResult> getLoginResultList() {
        return loginResultList;
    }

    public void setLoginResultList(List<LoginResult> loginResultList) {
        this.loginResultList = loginResultList;
    }
}


