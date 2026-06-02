package org.come.until;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.tree.DefaultMutableTreeNode;

import org.come.Jpanel.GoodsMsgJpanel;
import org.come.Jpanel.StorageJadeJpanel;
import org.come.Jpanel.StorageJadeJpanel2;
import org.come.Jpanel.StorageJadeJpanel3;
import org.come.Jpanel.StorageJadeJpanel4;
import org.come.bean.IncludedPart;
import org.come.bean.JadeorGoodstableBean;
import org.come.bean.RoleSuitBean;
import org.come.entity.Goodstable;
import org.come.entity.PartJade;

import com.tool.role.RoleData;

/**
 * 获取套装信息一些相对应的方法
 */
public class AccessSuitMsgUntil {
    public static int exvalue = 3;// 九天玄玉可以兑换的灵修值

    /** 循环展示套装的方法（已有玉符） */
    public static void showSuitMethod(DefaultMutableTreeNode top, boolean bool) {
        top.removeAllChildren();
        if (UserMessUntil.getAllSuit().getRolesuit() == null) {
            return;
        }
        Iterator<Map.Entry<Integer, RoleSuitBean>> iterator = UserMessUntil.getAllSuit().getRolesuit().entrySet()
                .iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, RoleSuitBean> entry = iterator.next();
            boolean bool2 = true;
            int suitid = AccessSuitMsgUntil.returnSuitID(entry.getValue().getSname());// 套装id
            // 将套装名和部件名都展示上去
            DefaultMutableTreeNode node = new DefaultMutableTreeNode(entry.getValue().getSname());
            List<String> partlist = AccessSuitMsgUntil.returnPartsList(entry.getValue().getHaveParts());

            if (partlist != null && partlist.size() > 0) {
                for (int i = 0; i < partlist.size(); i++) {
                    node.add(new DefaultMutableTreeNode(returnPartsName(partlist.get(i))));
                    int partId = Integer.parseInt(partlist.get(i));// 部件id
                    if (bool2) {
                        bool2 = RoleData.getRoleData().getPackRecord().getPartJade(suitid, partId).isJade();
                    }
                }
            }
            if (!bool) {// 只显示有玉符的套装
                if (!bool2) {
                    top.add(node);
                }
            } else {// 显示所有套装
                top.add(node);
            }
        }
    }

    /**
     * type: 1 获取人物身上未装备、且不是套装的装备 type: 2 获取人物身上的套装
     */
    public static List<Goodstable> accessIdlEqu(int type) {
        List<Goodstable> listEqui = new ArrayList<Goodstable>();
        for (int i = 0; i < GoodsListFromServerUntil.getGoodslist().length; i++) {
            // 获取装备
            if (GoodsListFromServerUntil.getGoodslist()[i] != null) {
                long goodid = GoodsListFromServerUntil.getGoodslist()[i].getGoodsid().longValue();
                long goodtype = GoodsListFromServerUntil.getGoodslist()[i].getType();
                // 判断是不是装备且不是新手装备(不能是武器、鞋子、护身符)
                if (Goodtype.EquipmentType(goodtype) != -1 && Goodtype.EquipmentType(goodtype) != 0
                        && Goodtype.EquipmentType(goodtype) != 4 && Goodtype.EquipmentType(goodtype) != 5) {
                    if (goodid != 6029 && goodid != 6030 && goodid != 6031 && goodid != 6032 && goodid != 6033
                            && goodid != 6034) {
                        // 判断是不是套装
                        if (type == 2) {// 是
                            if (GoodsListFromServerUntil.getGoodslist()[i].getValue().indexOf("套装属性") != -1) {
                                listEqui.add(GoodsListFromServerUntil.getGoodslist()[i]);
                            }
                        } else if (type == 1) {// 不是
                            if (GoodsListFromServerUntil.getGoodslist()[i].getValue().indexOf("套装属性") == -1) {
                                listEqui.add(GoodsListFromServerUntil.getGoodslist()[i]);
                            }
                        }
                    }
                }
            }
        }
        return listEqui;
    }

    /** 获取已收录的套装部件数 */
    public static int getCollNum(int suitid) {
        int num = 0;
        List<IncludedPart> parts = getIncludedMsg(suitid);
        if (parts == null)
            return 0;
        for (int i = 0; i < parts.size(); i++) {
            if (parts.get(i).getNumber() > 0) {
                num++;
            }
        }
        return num;
    }

    /** 获取已收录套装的信息 */
    public static List<IncludedPart> getIncludedMsg(int suitid) {
        List<IncludedPart> listMsg = new ArrayList<IncludedPart>();
        List<String> parts = returnPartsList(UserMessUntil.getAllSuit().getRolesuit().get(suitid).getHaveParts());
        String[] v = RoleData.getRoleData().getPackRecord().getCollect(suitid);
        for (int i = 0; i < parts.size(); i++) {
            IncludedPart part = new IncludedPart();
            part.setPartid(parts.get(i));
            if (v != null) {
                boolean bool = false;
                for (int j = 0; j < v.length; j++) {
                    if (v[j].equals(parts.get(i))) {
                        bool = true;
                    }
                }
                if (bool) {
                    part.setNumber(1);
                } else {
                    part.setNumber(0);
                }
            } else {
                part.setNumber(0);
            }
            listMsg.add(part);
        }
        return listMsg;
    }

    /**
     * 判断该套装是否仅剩一个部件未得到（即是否可以激活）
     */
    public static boolean isActivate(List<IncludedPart> parts, int index) {
        boolean bool = true;
        for (int i = 0; i < parts.size(); i++) {
            if (parts.get(i).getNumber() == 0 && i != index) {
                bool = false;
            }
        }
        return bool;
    }

    /**
     * 当玉符数量发生变化时，刷新界面
     */
    public static void refreshJadeShow(PartJade jade) {
        // 合成界面
        if (StorageJadeJpanel3.partJade != null) {
            if (StorageJadeJpanel3.partJade.getSuitid() == jade.getSuitid()
                    && StorageJadeJpanel3.partJade.getPartId() == jade.getPartId()) {
                StorageJadeJpanel3.partJade = jade;
            }
        }
        // 玉符升级界面
        if (StorageJadeJpanel4.partJade != null) {
            if (StorageJadeJpanel4.partJade.getSuitid() == jade.getSuitid()
                    && StorageJadeJpanel4.partJade.getPartId() == jade.getPartId()) {
                StorageJadeJpanel4.partJade = jade;
            }
        }
        // 兑换灵修值界面
        if (StorageJadeJpanel.partJade != null) {
            if (StorageJadeJpanel.partJade.getSuitid() == jade.getSuitid()
                    && StorageJadeJpanel.partJade.getPartId() == jade.getPartId()) {
                StorageJadeJpanel.partJade = jade;
            }
        }
        // 收录玉符界面
        if (StorageJadeJpanel2.partJade != null) {
            if (StorageJadeJpanel2.partJade.getSuitid() == jade.getSuitid()
                    && StorageJadeJpanel2.partJade.getPartId() == jade.getPartId()) {
                StorageJadeJpanel2.partJade = jade;
            }
        }
    }

    /**
     * 获取物品的套装具体属性
     */
    public static List<String> getSuitAttr(String attr) {
        if (attr == null)
            return null;
        List<String> attribute = new ArrayList<>();
        String[] attrs = attr.split("\\&");
        for (int i = 4; i < attrs.length; i++) {
            String[] ss = attrs[i].split("\\=");
            attribute.add(ss[0]);
            attribute.add(ss[1] + GoodsMsgJpanel.tianjia(ss[0]));
        }
        return attribute;
    }

    /**
     * 获取物品的套装属性
     */
    public static String getExtra(String value, String extra) {
        String[] v = value.split("\\|");
        for (int i = 0; i < v.length; i++) {
            if (v[i].length() >= 4 && v[i].substring(0, 4).equals(extra)) {
                return v[i];
            }
        }
        return null;
    }

    /**
     * 获取/修改套装的品质 /升级后品质
     */
    public static String returnnewEx(int type, String value) {
        // 套装属性&id&部件&品质
        String[] attrs = value.split("\\&");
        String newEx = "";
        String pz = attrs[3];
        if (type == 0) {// 获取
            newEx = pz;
        } else if (type == 1) {// 修改
            int index = returnJadeType(pz) + 1;
            StringBuffer buffer = new StringBuffer();
            for (int i = 0; i < attrs.length; i++) {
                if (i != 0) {
                    buffer.append("&");
                }
                if (i != 3) {
                    buffer.append(attrs[i]);
                } else {
                    buffer.append(returnJadeName(index));
                }
            }
            // int index = returnJadeType(pz)+1;
            // newEx = attrs[0];
            // for (int i = 1; i < attrs.length; i++) {
            // String[] attr = attrs[i].split("\\=");
            // if(attr[0].equals("套装品质")){
            // if(index <= 5 && index > 0){
            // attr[1] = returnJadeName(index);
            // }
            // }
            // newEx= newEx +"&"+ attr[0] +"="+ attr[1];
            // }
            newEx = buffer.toString();
        } else if (type == 3) {
            int index = returnJadeType(pz) + 1;
            newEx = returnJadeName(index);
        }
        return newEx;
    }

    /**
     * 获取转移所需灵修值
     */
    public static int getSxlxz(String value) {
        int sxlxz = 0;
        String key = returnnewEx(0, getExtra(value, "套装属性"));

        switch (key) {
        case "把玩":
            sxlxz = 10;
            break;
        case "贴身":
            sxlxz = 20;
            break;
        case "珍藏":
            sxlxz = 40;
            break;
        case "无价":
            sxlxz = 80;
            break;
        case "传世":
            sxlxz = 160;
            break;

        default:
            break;
        }

        return sxlxz;
    }

    /**
     * 返回所需要的消耗金钱
     */
    public static BigDecimal returnMoney(JadeorGoodstableBean goodstableBean, int type) {
        if (goodstableBean.getGoodstable() == null || goodstableBean.getPartJade() == null
                || goodstableBean.getType() == 0) {
            return null;
        }
        BigDecimal big = new BigDecimal(0);
        if (type == 1) {// 合成
            big = new BigDecimal(100000);
        } else if (type == 2) {// 套装升级
            big = new BigDecimal(10000000);
        }

        return big;
    }

    /**
     * 拆解获取部件list的方法
     */
    public static List<String> returnPartsList(String parts) {

        List<String> partlist = new ArrayList<String>();
        if (parts != null && !parts.equals("")) {
            String[] v = parts.split("\\|");
            for (int i = 0; i < v.length; i++) {
                partlist.add(v[i]);
            }
        }
        return partlist;
    }

    /**
     * 通过套装名获得套装id的方法
     */
    public static Integer returnSuitID(String sname) {

        int id = -1;
        if (UserMessUntil.getAllSuit().getRolesuit() == null) {
            return null;
        }
        Iterator<Map.Entry<Integer, RoleSuitBean>> iterator = UserMessUntil.getAllSuit().getRolesuit().entrySet()
                .iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, RoleSuitBean> entry = iterator.next();
            if (entry.getValue().getSname().equals(sname)) {
                id = entry.getKey();
                break;
            }
        }
        if (id == -1)
            return null;
        return id;
    }

    /**
     * 通过部件id获取部件名的方法
     */
    public static String returnPartsName(String id) {
        String pname = null;
        if (id.equals("1")) {
            pname = "帽子";
        } else if (id.equals("2")) {
            pname = "项链";
        } else if (id.equals("3")) {
            pname = "衣服";
        } else if (id.equals("6")) {
            pname = "面具";
        } else if (id.equals("7")) {
            pname = "腰带";
        } else if (id.equals("8")) {
            pname = "披风";
        } else if (id.equals("9")) {
            pname = "挂件";
        } else if (id.equals("10")) {
            pname = "左戒指";
        } else if (id.equals("11")) {
            pname = "右戒指";
        }
        // if(pname.equals(""))return null;
        return pname;
    }

    /**
     * 通过部件名获取部件id的方法
     */
    public static Integer returnPartsID(String pname) {
        int id = -1;
        if (pname.equals("帽子")) {
            id = 1;
        } else if (pname.equals("项链")) {
            id = 2;
        } else if (pname.equals("衣服")) {
            id = 3;
        } else if (pname.equals("面具")) {
            id = 6;
        } else if (pname.equals("腰带")) {
            id = 7;
        } else if (pname.equals("披风")) {
            id = 8;
        } else if (pname.equals("挂件")) {
            id = 9;
        } else if (pname.equals("左戒指")) {
            id = 10;
        } else if (pname.equals("右戒指")) {
            id = 11;
        }
        if (id == -1)
            return null;
        return id;
    }

    /**
     * 获取玉符的品质方法
     */
    public static String returnJadeName(int type) {
        String name = "把玩";
        switch (type) {
        case 1:
            name = "把玩";
            break;
        case 2:
            name = "贴身";
            break;
        case 3:
            name = "珍藏";
            break;
        case 4:
            name = "无价";
            break;
        case 5:
            name = "传世";
            break;
        default:
            break;
        }
        return name;
    }

    /**
     * 获取玉符的品质方法
     */
    public static int returnJadeType(String name) {

        int index = 0;
        switch (name) {
        case "把玩":
            index = 1;
            break;
        case "贴身":
            index = 2;
            break;
        case "珍藏":
            index = 3;
            break;
        case "无价":
            index = 4;
            break;
        case "传世":
            index = 5;
            break;
        default:
            break;
        }
        return index;
    }

    /**
     * 获取玉符升级(所需的玉符数量)方法
     */
    public static int returnJadeNum(int type) {
        int num = 0;
        switch (type) {
        case 1:
            num = 5;
            break;
        case 2:
            num = 4;
            break;
        case 3:
            num = 3;
            break;
        case 4:
            num = 3;
            break;
        default:
            break;
        }
        return num;
    }

    /**
     * 获取玉符升级(所需的金钱)方法
     */
    public static BigDecimal returnJadeMoney(int type) {
        BigDecimal num = null;
        switch (type) {
        case 1:
            num = new BigDecimal(5000000);
            break;
        case 2:
            num = new BigDecimal(5000000);
            break;
        case 3:
            num = new BigDecimal(5000000);
            break;
        case 4:
            num = new BigDecimal(5000000);
            break;
        default:
            break;
        }
        return num;
    }

    /** 获取玉符可以兑换的灵修值的方法 */
    public static int returnExcNum(int type) {
        int num = 0;
        switch (type) {
        case 1:
            num = 1;
            break;
        case 2:
            num = 1;
            break;
        case 3:
            num = 2;
            break;
        case 4:
            num = 2;
            break;
        case 5:
            num = 3;
            break;
        default:
            break;
        }
        return num;
    }

    /** HGC-2019-12-24 */
    /** 获取伙伴装备value中的某个属性 */
    public static String getPalEquipAgree(String value, String type) {
        String[] split = value.split("\\|");
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(type)) {
                return split[i];
            }
        }
        return null;
    }
}
