package org.come.worldmap;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleCaoZuoBtn;
import com.tool.tcpimg.UIUtils;
import org.come.model.Gamemap;
import org.come.until.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class TestWorldMapJpanel extends JPanel {
    private RoleCaoZuoBtn btn_changan,btn_dayata,btn_huanggong,btn_huashengsi,btn_longgong,btn_luoyang,btn_changandong,btn_jinnei,btn_yucun,btn_guimen
            ,btn_shanhu,btn_lunhui,btn_changshou ,btn_beiju ,btn_aolai ,btn_bianjin ,btn_tiangong ,btn_futou ,btn_huoyun  ,btn_shituo
            ,btn_nver,btn_baoxiang,btn_guanghangong,btn_yaochi,btn_pantao,btn_fangcunshan,btn_changshouwai,btn_putuoshan,btn_xiuluo,btn_lingshou
            ,btn_yuma,btn_fengchao,btn_longku,btn_haidimigong,btn_diyumigong,btn_nvercun,btn_pingding,btn_baigu,btn_wanshou,btn_sisheng,btn_wuzhi,btn_wuzhaung,btn_lanruo
                    ;
    // 排行榜类型中的对象
    private DefaultListModel<String> pankModel;
    public TestWorldMapJpanel() {
        this.setPreferredSize(new Dimension(642, 420));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 909);
        offBtn.setBounds(642 - 37, 10, 25, 25);
        this.add(offBtn);

        pankModel = new DefaultListModel<String>();
        List<Gamemap> values = UserMessUntil.getAllmapbean().getAllMap().values().stream().sorted(Comparator.comparingInt(m -> Integer.parseInt(m.getMapid()))).collect(Collectors.toList());
        List<String> collect = values
                .stream()
                .map(s -> s.getMapname())
                .distinct()
                .collect(Collectors.toList());

        int count = 0;
        List<List<String>> rs = new ArrayList<>();
        List<String> tmp = new ArrayList<>();
        for (int i = 0; i < collect.size(); i++) {
            count++;
            if (count >= 40) {
                rs.add(tmp);
                tmp = new ArrayList<>();
                count = 0;
            } else {
                tmp.add(collect.get(i));
            }
        }

        btn_changan = new RoleCaoZuoBtn("img/world-map/1207.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_changan.setBounds(376, 247, 90, 26);
        btn_changan.addMouseListener(new ClickHelper("长安城"));
        this.add(btn_changan);
        btn_dayata = new RoleCaoZuoBtn("img/world-map/1221.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_dayata.setBounds(360, 225, 54, 16);
        btn_dayata.addMouseListener(new ClickHelper("大雁塔一层"));
        this.add(btn_dayata);
        btn_huashengsi = new RoleCaoZuoBtn("img/world-map/1254.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_huashengsi.setBounds(400, 200, 54, 16);
        btn_huashengsi.addMouseListener(new ClickHelper("化生寺"));
        this.add(btn_huashengsi);
        btn_huanggong = new RoleCaoZuoBtn("img/world-map/1298.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_huanggong.setBounds(440, 225, 54, 16);
        btn_huanggong.addMouseListener(new ClickHelper("皇宫"));
        this.add(btn_huanggong);
        btn_luoyang = new RoleCaoZuoBtn("img/world-map/1236.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_luoyang.setBounds(345, 332, 80, 26);
        btn_luoyang.addMouseListener(new ClickHelper("洛阳城"));
        this.add(btn_luoyang);
        btn_changandong = new RoleCaoZuoBtn("img/world-map/1193.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_changandong.setBounds(467, 280, 54, 16);
        btn_changandong.addMouseListener(new ClickHelper("长安东"));
        this.add(btn_changandong);
        btn_jinnei = new RoleCaoZuoBtn("img/world-map/1210.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_jinnei.setBounds(340, 300, 74, 16);
        btn_jinnei.addMouseListener(new ClickHelper("大唐境内"));
        this.add(btn_jinnei);

        btn_longgong = new RoleCaoZuoBtn("img/world-map/1244.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_longgong.setBounds(520, 190,45, 31);
        btn_longgong.addMouseListener(new ClickHelper("龙宫"));
        this.add(btn_longgong);
        btn_haidimigong = new RoleCaoZuoBtn("img/world-map/1268.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_haidimigong.setBounds(520, 220,75, 20);
        btn_haidimigong.addMouseListener(new ClickHelper("海底迷宫1"));
        this.add(btn_haidimigong);
        btn_yucun = new RoleCaoZuoBtn("img/world-map/1208.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_yucun.setBounds(530, 250,75, 20);
        btn_yucun.addMouseListener(new ClickHelper("东海渔村"));
        this.add(btn_yucun);
        btn_shanhu = new RoleCaoZuoBtn("img/world-map/1213.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_shanhu.setBounds(540, 280,75, 20);
        btn_shanhu.addMouseListener(new ClickHelper("珊瑚海岛"));
        this.add(btn_shanhu);


        btn_guimen = new RoleCaoZuoBtn("img/world-map/1211.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_guimen.setBounds(490, 370,48, 22);
        btn_guimen.addMouseListener(new ClickHelper("地府"));
        this.add(btn_guimen);
        btn_lanruo = new RoleCaoZuoBtn("img/world-map/3012.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_lanruo.setBounds(560, 365,54, 20);
        btn_lanruo.addMouseListener(new ClickHelper("兰若寺"));
        this.add(btn_lanruo);
        btn_lunhui = new RoleCaoZuoBtn("img/world-map/1227.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_lunhui.setBounds(440, 350,54, 20);
        btn_lunhui.addMouseListener(new ClickHelper("轮回司"));
        this.add(btn_lunhui);
        btn_diyumigong = new RoleCaoZuoBtn("img/world-map/1275.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_diyumigong.setBounds(505, 330,75, 20);
        btn_diyumigong.addMouseListener(new ClickHelper("地狱迷宫1"));
        this.add(btn_diyumigong);

        btn_changshou = new RoleCaoZuoBtn("img/world-map/1228.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_changshou.setBounds(65, 168,80, 31);
        btn_changshou.addMouseListener(new ClickHelper("长寿村"));
        this.add(btn_changshou);
        btn_fangcunshan = new RoleCaoZuoBtn("img/world-map/1246.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_fangcunshan.setBounds(57, 135,54, 20);
        btn_fangcunshan.addMouseListener(new ClickHelper("方寸山"));
        this.add(btn_fangcunshan);
        btn_changshouwai = new RoleCaoZuoBtn("img/world-map/1229.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_changshouwai.setBounds(35, 210,75, 20);
        btn_changshouwai.addMouseListener(new ClickHelper("长寿村外"));
        this.add(btn_changshouwai);
        btn_putuoshan = new RoleCaoZuoBtn("img/world-map/1252.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_putuoshan.setBounds(35, 300,80, 20);
        btn_putuoshan.addMouseListener(new ClickHelper("普陀山"));
        this.add(btn_putuoshan);


        btn_aolai = new RoleCaoZuoBtn("img/world-map/1250.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_aolai.setBounds(500, 110,80, 40);
        btn_aolai.addMouseListener(new ClickHelper("傲来国"));
        this.add(btn_aolai);
        btn_nvercun = new RoleCaoZuoBtn("img/world-map/1248.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_nvercun.setBounds(545, 80,54, 20);
        btn_nvercun.addMouseListener(new ClickHelper("女儿村"));
        this.add(btn_nvercun);


        btn_baoxiang = new RoleCaoZuoBtn("img/world-map/3180.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_baoxiang.setBounds(155, 195,75, 31);
        btn_baoxiang.addMouseListener(new ClickHelper("宝象国"));
        this.add(btn_baoxiang);
        btn_pingding = new RoleCaoZuoBtn("img/world-map/3307.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_pingding.setBounds(130, 235,54, 20);
        btn_pingding.addMouseListener(new ClickHelper("平顶山"));
        this.add(btn_pingding);
        btn_baigu = new RoleCaoZuoBtn("img/world-map/1280.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_baigu.setBounds(230, 220,54, 20);
        btn_baigu.addMouseListener(new ClickHelper("白骨山"));
        this.add(btn_baigu);
        btn_wanshou = new RoleCaoZuoBtn("img/world-map/1278.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_wanshou.setBounds(215, 245,54, 20);
        btn_wanshou.addMouseListener(new ClickHelper("万寿山"));
        this.add(btn_wanshou);
        btn_sisheng = new RoleCaoZuoBtn("img/world-map/1279.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_sisheng.setBounds(200, 265,54, 20);
        btn_sisheng.addMouseListener(new ClickHelper("四圣庄"));
        this.add(btn_sisheng);
        btn_huoyun = new RoleCaoZuoBtn("img/world-map/3210.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_huoyun.setBounds(120, 263,75, 20);
        btn_huoyun.addMouseListener(new ClickHelper("火云戈壁"));
        this.add(btn_huoyun);
        btn_nver = new RoleCaoZuoBtn("img/world-map/3308.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_nver.setBounds(115, 288,54, 20);
        btn_nver.addMouseListener(new ClickHelper("女儿国"));
        this.add(btn_nver);
        btn_futou = new RoleCaoZuoBtn("img/world-map/1272.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_futou.setBounds(275, 275,54, 20);
        btn_futou.addMouseListener(new ClickHelper("斧头帮"));
        this.add(btn_futou);
        btn_wuzhi = new RoleCaoZuoBtn("img/world-map/1242.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_wuzhi.setBounds(275, 295,54, 20);
        btn_wuzhi.addMouseListener(new ClickHelper("五指山"));
        this.add(btn_wuzhi);
        btn_wuzhaung = new RoleCaoZuoBtn("img/world-map/1263.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_wuzhaung.setBounds(290, 245,54, 20);
        btn_wuzhaung.addMouseListener(new ClickHelper("五庄观"));
        this.add(btn_wuzhaung);
        btn_bianjin = new RoleCaoZuoBtn("img/world-map/1251.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_bianjin.setBounds(180, 295,75, 20);
        btn_bianjin.addMouseListener(new ClickHelper("大唐边境"));
        this.add(btn_bianjin);
        btn_shituo = new RoleCaoZuoBtn("img/world-map/1259.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_shituo.setBounds(175, 320,54, 20);
        btn_shituo.addMouseListener(new ClickHelper("狮驼岭"));
        this.add(btn_shituo);

        btn_tiangong = new RoleCaoZuoBtn("img/world-map/1230.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_tiangong.setBounds(80, 93,50, 31);
        btn_tiangong.addMouseListener(new ClickHelper("天宫"));
        this.add(btn_tiangong);
        btn_yaochi = new RoleCaoZuoBtn("img/world-map/1232.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_yaochi.setBounds(43, 73,40, 20);
        btn_yaochi.addMouseListener(new ClickHelper("瑶池"));
        this.add(btn_yaochi);
        btn_yuma = new RoleCaoZuoBtn("img/world-map/1231.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_yuma.setBounds(128, 73,54, 20);
        btn_yuma.addMouseListener(new ClickHelper("御马监"));
        this.add(btn_yuma);
        btn_guanghangong = new RoleCaoZuoBtn("img/world-map/1240.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_guanghangong.setBounds(42, 36,54, 20);
        btn_guanghangong.addMouseListener(new ClickHelper("广寒宫"));
        this.add(btn_guanghangong);
        btn_pantao = new RoleCaoZuoBtn("img/world-map/1241.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_pantao.setBounds(110, 30,54, 20);
        btn_pantao.addMouseListener(new ClickHelper("蟠桃园"));
        this.add(btn_pantao);


        btn_beiju = new RoleCaoZuoBtn("img/world-map/1267.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_beiju.setBounds(295, 77,110, 31);
        btn_beiju.addMouseListener(new ClickHelper("北俱芦洲"));
        this.add(btn_beiju);
        btn_xiuluo = new RoleCaoZuoBtn("img/world-map/3205.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_xiuluo.setBounds(330, 25,75, 20);
        btn_xiuluo.addMouseListener(new ClickHelper("修罗古城"));
        this.add(btn_xiuluo);
        btn_lingshou = new RoleCaoZuoBtn("img/world-map/1296.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_lingshou.setBounds(300, 42,54, 20);
        btn_lingshou.addMouseListener(new ClickHelper("灵兽村"));
        this.add(btn_lingshou);
        btn_fengchao = new RoleCaoZuoBtn("img/world-map/1289.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_fengchao.setBounds(272, 60,40, 20);
        btn_fengchao.addMouseListener(new ClickHelper("凤巢一层"));
        this.add(btn_fengchao);
        btn_longku = new RoleCaoZuoBtn("img/world-map/1282.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 0);
        btn_longku.setBounds(370, 55,40, 20);
        btn_longku.addMouseListener(new ClickHelper("龙窟一层"));
        this.add(btn_longku);



    }

       private ImageIcon icon = CutButtonImage.getImage("img/world-map/world-map-bg.png", 800, 800);

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.drawImage(icon.getImage(), 0, 0, 642, 420, this);

    }

    public DefaultListModel<String> getPankModel() {
        return pankModel;
    }

    public void setPankModel(DefaultListModel<String> pankModel) {
        this.pankModel = pankModel;
    }

    public static class ClickHelper implements MouseListener {


        private JList<String> helper;
        private String mapname;
        private Random random=new Random();

        public ClickHelper(String mapname) {
            this.mapname = mapname;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            int button = e.getButton();
            if (button != e.BUTTON1) {
                FormsManagement.HideForm(909);
                return;
            }

            Gamemap mapByName = UserMessUntil.getAllmapbean().getMapByName(mapname);
            if (!TestscitymapJframe.getTestscitymapJframe().isVisible()) {
                if (Util.mapmodel.getMin_x() > 0) {
                    Util.loadMap1(mapByName);
                    TestscitymapJframe.getTestscitymapJframe().setLocation(100, 50);
                    FormsManagement.showForm(910);
                    TestscitymapJframe.getTestscitymapJframe().getTestscitymapJpanel().extracted(TestscitymapJframe.getTestscitymapJframe().getChuansongNum(),mapByName.getMapid());
                }
            } else {
                FormsManagement.HideForm(910);
            }

        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }
    }
}
