package org.come.shaung;


import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.UIUtils;
import org.come.mouslisten.PointChangeMouslisten;
import org.come.until.CutButtonImage;
import org.soaring.btn.CharacterBtn;

import javax.swing.*;
import java.awt.*;

public class Change_shuangJpanel extends JPanel {
      private JLabel labnamech,labrootbone,labintelligence,labpower,labspeed,labability,labpointnumber;
      private JLabel labnamech1,labability1,labrootbone1,labintelligence1,labpower1,labspeed1,labpointnumber1;
      private CharacterBtn[] dians = new CharacterBtn[10];
      private CharacterBtn[] dians1 = new CharacterBtn[10];
      private JList<String> listname;
      private DefaultListModel<String> modelname;
      private RoleshuangsxBtn btnsure,btnhide,btnbaocun,btnchongzhi;
      private Change_shuangJframe change_shuangJframe;

      private JTextArea textArea;

      private ImageIcon icon;
      public Change_shuangJpanel(Change_shuangJframe change_shuangJframe) throws Exception {
        this.change_shuangJframe = change_shuangJframe;
        setPreferredSize(new Dimension(449, 316));
        setLayout(null);
        setBackground(UIUtils.Color_BACK);
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 120);
        offBtn.setBounds(421, 0, 25, 25);
        add(offBtn);

        for (int i = 0; i < dians.length; i++) {
          if (i % 2 == 0) {
            dians[i] = new CharacterBtn("inkImg/button/12.png", 1, 10 + i);
          } else {
            dians[i] = new CharacterBtn("inkImg/button/11.png", 1, 10 + i);
          }
          dians[i].setBounds(183 + i % 2 * 14, 92 + i / 2 * 34, 12, 16);
          dians[i].addMouseListener(new PointChangeMouslisten(i + 20));
          add(dians[i]);
        }


        for (int i = 0; i < dians1.length; i++) {
          if (i % 2 == 0) {
            dians1[i] = new CharacterBtn("inkImg/button/12.png", 1, 10 + i);
          } else {
            dians1[i] = new CharacterBtn("inkImg/button/11.png", 1, 10 + i);
          }
          dians1[i].setBounds(384 + i % 2 * 14, 92 + i / 2 * 34, 12, 16);
          dians1[i].addMouseListener(new PointChangeMouslisten(i + 30));
          add(dians1[i]);
        }

        labrootbone = new JLabel();
        labrootbone.setBounds(120, 90, 61, 18);
        labrootbone.setForeground(Color.WHITE);
        labrootbone.setFont(new Font("微软雅黑", 1, 16));
        add(labrootbone);
        labintelligence = new JLabel();
        labintelligence.setBounds(120, 124, 61, 18);
        labintelligence.setForeground(Color.WHITE);
        labintelligence.setFont(new Font("微软雅黑", 1, 16));
        add(labintelligence);


        labpower = new JLabel();
        labpower.setBounds(120, 158, 61, 18);
        labpower.setForeground(Color.WHITE);
        labpower.setFont(new Font("微软雅黑", 1, 16));
        add(labpower);


        labspeed = new JLabel();
        labspeed.setBounds(120, 192, 61, 15);
        labspeed.setForeground(Color.WHITE);
        labspeed.setFont(new Font("微软雅黑", 1, 16));
        add(labspeed);


        labability = new JLabel("0");
        labability.setBounds(120, 226, 61, 15);
        labability.setForeground(Color.WHITE);
        labability.setFont(new Font("微软雅黑", 1, 16));
        add(labability);


        labpointnumber = new JLabel();
        labpointnumber.setBounds(158, 58, 41, 18);
        labpointnumber.setForeground(Color.WHITE);
        labpointnumber.setFont(new Font("微软雅黑", 1, 16));
        add(labpointnumber);


        labrootbone1 = new JLabel();
        labrootbone1.setBounds(321, 90, 61, 18);
        labrootbone1.setForeground(Color.WHITE);
        labrootbone1.setFont(new Font("微软雅黑", 1, 16));
        add(labrootbone1);


        labintelligence1 = new JLabel();
        labintelligence1.setBounds(321, 124, 61, 18);
        labintelligence1.setForeground(Color.WHITE);
        labintelligence1.setFont(new Font("微软雅黑", 1, 16));
        add(labintelligence1);


        labpower1 = new JLabel();
        labpower1.setBounds(321, 158, 61, 18);
        labpower1.setForeground(Color.WHITE);
        labpower1.setFont(new Font("微软雅黑", 1, 16));
        add(labpower1);


        labspeed1 = new JLabel();
        labspeed1.setBounds(321, 192, 61, 18);
        labspeed1.setForeground(Color.WHITE);
        labspeed1.setFont(new Font("微软雅黑", 1, 16));
        add(labspeed1);


        labability1 = new JLabel("0");
        labability1.setBounds(321, 226, 61, 18);
        labability1.setForeground(Color.WHITE);
        labability1.setFont(new Font("微软雅黑", 1, 16));
        add(labability1);


        labpointnumber1 = new JLabel();
        labpointnumber1.setBounds(360, 58, 41, 18);
        labpointnumber1.setForeground(Color.WHITE);
        labpointnumber1.setFont(new Font("微软雅黑", 1, 16));
        add(labpointnumber1);




        this.labnamech = new JLabel();
        this.labnamech.setBounds(95, 16, 128, 28);
        this.labnamech.setForeground(Color.black);
        this.labnamech.setFont(new Font("楷体", 1, 28));
        this.labnamech.setText("方案一");
        add(labnamech);


        labnamech1 = new JLabel();
        labnamech1.setBounds(290, 16, 128, 28);
        labnamech1.setForeground(Color.black);
        labnamech1.setFont(new Font("楷体", 1, 28));
        labnamech1.setText("方案二");
        add(labnamech1);


        btnsure = new RoleshuangsxBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "切换", 1, this);
        btnsure.setBounds(95, 240, 34, 26);
        add(btnsure);


        btnhide = new RoleshuangsxBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "切换", 2, this);
        btnhide.setBounds(305, 240, 34, 26);
        add(btnhide);

        btnbaocun = new RoleshuangsxBtn("inkImg/button/34.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "保存方案", 3, this);
        btnbaocun.setBounds(135, 240, 68, 26);
        add(btnbaocun);

        btnchongzhi = new RoleshuangsxBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "重置", 4, this);
        btnchongzhi.setBounds(215, 240, 34, 26);
        add(btnchongzhi);

        textArea = new JTextArea();
        textArea.setBounds(56, 215, 204, 107);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setOpaque(false);
        textArea.setForeground(Color.white);
        add(textArea);
      }




      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
          icon = new ImageIcon("inkImg/background/S290.png");
        }
        g.drawImage(this.icon.getImage(), 0, 0, 449, 316, this);
      }

      public JLabel getLabnamech() {
        return this.labnamech;
      }

      public void setLabnamech(JLabel labnamech) {
        this.labnamech = labnamech;
      }

      public JList<String> getListname() {
        return this.listname;
      }

      public void setListname(JList<String> listname) {
        this.listname = listname;
      }

      public DefaultListModel<String> getModelname() {
        return this.modelname;
      }

      public void setModelname(DefaultListModel<String> modelname) {
        this.modelname = modelname;
      }

      public RoleshuangsxBtn getBtnsure() {
        return this.btnsure;
      }

      public void setBtnsure(RoleshuangsxBtn btnsure) {
        this.btnsure = btnsure;
      }

      public RoleshuangsxBtn getBtnhide() {
        return this.btnhide;
      }

      public void setBtnhide(RoleshuangsxBtn btnhide) {
        this.btnhide = btnhide;
      }

      public Change_shuangJframe getChange_shuangJframe() {
        return this.change_shuangJframe;
      }

      public void setChange_shuangJframe(Change_shuangJframe change_shuangJframe) {
        this.change_shuangJframe = change_shuangJframe;
      }

      public void adddian(int type, int point) {
        try {
          if (type == 0) {
            type = Integer.parseInt(labrootbone.getText());
            labrootbone.setText((new StringBuilder(String.valueOf(type + point))).toString());
          } else if (type == 1) {
            type = Integer.parseInt(labintelligence.getText());
            labintelligence.setText((new StringBuilder(String.valueOf(type + point))).toString());
          } else if (type == 2) {
            type = Integer.parseInt(labpower.getText());
            labpower.setText((new StringBuilder(String.valueOf(type + point))).toString());
          } else if (type == 3) {
            type = Integer.parseInt(labspeed.getText());
            labspeed.setText((new StringBuilder(String.valueOf(type + point))).toString());
          } else if (type == 4) {
            type = Integer.parseInt(labability.getText());
            labability.setText((new StringBuilder(String.valueOf(type + point))).toString());
          }
          type = Integer.parseInt(labpointnumber.getText());
          labpointnumber.setText((new StringBuilder(String.valueOf(type - point))).toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
      }
      public int getdian(int type) {
        try {
          if (type == 0) {
            type = Integer.parseInt(labrootbone.getText());
          } else if (type == 1) {
            type = Integer.parseInt(labintelligence.getText());
          } else if (type == 2) {
            type = Integer.parseInt(labpower.getText());
          } else if (type == 3) {
            type = Integer.parseInt(labspeed.getText());
          } else if (type == 4) {
            type = Integer.parseInt(labability.getText());
          } else if (type == 5) {
            type = Integer.parseInt(labpointnumber.getText());
          }
        } catch (Exception e) {
          type = 0;
          e.printStackTrace();
        }
        return type;
      }
      public void adddian1(int type, int point) {
          try {
            if (type == 0) {
              type = Integer.parseInt(labrootbone1.getText());
              labrootbone1.setText((new StringBuilder(String.valueOf(type + point))).toString());
            } else if (type == 1) {
              type = Integer.parseInt(labintelligence1.getText());
              this.labintelligence1.setText((new StringBuilder(String.valueOf(type + point))).toString());
            } else if (type == 2) {
              type = Integer.parseInt(labpower1.getText());
              labpower1.setText((new StringBuilder(String.valueOf(type + point))).toString());
            } else if (type == 3) {
              type = Integer.parseInt(labspeed1.getText());
              labspeed1.setText((new StringBuilder(String.valueOf(type + point))).toString());
            } else if (type == 4) {
              type = Integer.parseInt(labability1.getText());
              labability1.setText((new StringBuilder(String.valueOf(type + point))).toString());
            }
            type = Integer.parseInt(labpointnumber1.getText());
            labpointnumber1.setText((new StringBuilder(String.valueOf(type - point))).toString());
          } catch (Exception e) {
              e.printStackTrace();
          }
      }
      public int getdian1(int type) {
          try {
            if (type == 0) {
              type = Integer.parseInt(labrootbone1.getText());
            } else if (type == 1) {
              type = Integer.parseInt(labintelligence1.getText());
            } else if (type == 2) {
              type = Integer.parseInt(labpower1.getText());
            } else if (type == 3) {
              type = Integer.parseInt(labspeed1.getText());
            } else if (type == 4) {
              type = Integer.parseInt(labability1.getText());
            } else if (type == 5) {
              type = Integer.parseInt(labpointnumber1.getText());
            }
          } catch (Exception e) {
            type = 0;
            e.printStackTrace();
          }
          return type;
      }

      public void changeSoaringPanel(int lvltrue) {
          if (lvltrue <= 3) {
              dians[8].setVisible(false);
              dians[9].setVisible(false);
              dians1[8].setVisible(false);
              dians1[9].setVisible(false);
              labability.setVisible(false);
              labability1.setVisible(false);
              icon = CutButtonImage.getImage("inkImg/background/S290.png", -1, -1);
              btnsure.setBounds(95, 240, 34, 26);
              btnbaocun.setBounds(155, 240, 68, 26);
              btnchongzhi.setBounds(235, 240, 34, 26);
              btnhide.setBounds(305, 240, 34, 26);
            } else {
              dians[8].setVisible(true);
              dians[9].setVisible(true);
              dians1[8].setVisible(true);
              dians1[9].setVisible(true);
              labability.setVisible(true);
              labability1.setVisible(true);
              icon = CutButtonImage.getImage("inkImg/background/S291.png", -1, -1);
              btnsure.setBounds(95, 275, 34, 26);
              btnbaocun.setBounds(155, 275, 68, 26);
              btnchongzhi.setBounds(235, 275, 34, 26);
              btnhide.setBounds(305, 275, 34, 26);
            }
      }
      public CharacterBtn[] getDians() {
        return this.dians;
      }

      public void setDians(CharacterBtn[] dians) {
        this.dians = dians;
      }

      public CharacterBtn[] getDians1() {
        return this.dians1;
      }

      public void setDians1(CharacterBtn[] dians1) {
        this.dians1 = dians1;
      }

      public JLabel getLabrootbone() {
        return this.labrootbone;
      }

      public void setLabrootbone(JLabel labrootbone) {
        this.labrootbone = labrootbone;
      }

      public JLabel getLabintelligence() {
        return this.labintelligence;
      }

      public void setLabintelligence(JLabel labintelligence) {
        this.labintelligence = labintelligence;
      }

      public JLabel getLabpower() {
        return this.labpower;
      }

      public void setLabpower(JLabel labpower) {
        this.labpower = labpower;
      }

      public JLabel getLabspeed() {
        return this.labspeed;
      }

      public void setLabspeed(JLabel labspeed) {
        this.labspeed = labspeed;
      }

      public JLabel getLabpointnumber() {
        return this.labpointnumber;
      }
      public JLabel getLabability() {
        return this.labability;
      }

      public void setLabability(JLabel labability) {
        this.labability = labability;
      }
      public void setLabpointnumber(JLabel labpointnumber) {
        this.labpointnumber = labpointnumber;
      }
      public JLabel getLabrootbone1() {
        return this.labrootbone1;
      }

      public void setLabrootbone1(JLabel labrootbone1) {
        this.labrootbone1 = labrootbone1;
      }

      public JLabel getLabintelligence1() {
        return this.labintelligence1;
      }

      public void setLabintelligence1(JLabel labintelligence1) {
        this.labintelligence1 = labintelligence1;
      }

      public JLabel getLabpower1() {
        return this.labpower1;
      }

      public void setLabpower1(JLabel labpower1) {
        this.labpower1 = labpower1;
      }

      public JLabel getLabspeed1() {
        return this.labspeed1;
      }

      public void setLabspeed1(JLabel labspeed1) {
        this.labspeed1 = labspeed1;
      }

      public JLabel getLabpointnumber1() {
        return this.labpointnumber1;
      }
      public JLabel getLabability1() {
        return this.labability1;
      }

      public void setLabability1(JLabel labability1) {
        this.labability1 = labability1;
      }
      public void setLabpointnumber1(JLabel labpointnumber1) {
        this.labpointnumber1 = labpointnumber1;
      }
}
