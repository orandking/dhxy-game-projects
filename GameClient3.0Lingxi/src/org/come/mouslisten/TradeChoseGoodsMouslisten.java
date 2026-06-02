package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.BoothBoxJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;

public class TradeChoseGoodsMouslisten implements MouseListener {

    private int index;// 表格位置

    // private static String model;//判断是交易模式，还是在线摆摊模式

    public TradeChoseGoodsMouslisten(int index) {
        this.index = index;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // if (model == null){return;}//判断模式是否为空
        Goodstable good = GoodsListFromServerUntil.Getgood(index);
        if (good == null) {
            return;
        }
        if (GoodsListFromServerUntil.isJY(good)) {
            ZhuFrame.getZhuJpanel().addPrompt2("物品无法交易");
            return;
        }

        // if (model.equals("交易")) {
        // if (ImageMixDeal.userimg.getLoginResult().getLockTrans() != null) {
        // ZhuFrame.getZhuJpanel().addPrompt2("当前交易已锁定！");
        // return;
        // }
        // int numberGoods=-1;
        // for (int i = 0; i < 12; i++){
        // if(TradePutJpanel.GoodsListLabel2[i].getIcon() == null){
        // numberGoods = i;break;
        // }
        // }
        // if(numberGoods==-1){//提示信息
        // ZhuFrame.getZhuJpanel().addPrompt2("交易的物品种类最多只有12种！");
        // return;
        // }
        // if(EquipTool.isEquip(good.getType())){//不可重叠
        // //将新加入的物品放到物品列表中
        // TradePutJpanel.GoodsListListen2[numberGoods].setGoodstable(good);
        // //将物品从集合中删去
        // GoodsListFromServerUntil.Deleted(index+GoodsListFromServerUntil.Pagenumber*24);
        // //界面的效果
        // //将左边交易中选中把物品放上去
        // TradePutJpanel.GoodsListLabel2[numberGoods].setIcon(GoodsListFromServerUntil.imgpath(good.getSkin()));
        // TradePutJpanel.Usetime2[numberGoods] = good.getUsetime().toString();
        // }else {
        // int exi = -1;
        // //先判断这个物品是否有被选过
        // for (int i = 0; i < TradePutJpanel.GoodsListListen2.length; i++) {
        // if (TradePutJpanel.GoodsListListen2[i].getGoodstable() == null)
        // {continue;}
        // if
        // (TradePutJpanel.GoodsListListen2[i].getGoodstable().getGoodsid().compareTo(good.getGoodsid())
        // == 0){
        // exi = i;
        // }
        // }
        // if(exi != -1){//有被选过
        // //判断物品的个数大于一时
        // if(good.getUsetime() > 1){
        // //将要交易的物品的数量加一
        // TradePutJpanel.GoodsListListen2[exi].getGoodstable().setUsetime(TradePutJpanel.GoodsListListen2[exi].getGoodstable().getUsetime()+1);
        // //将交易背包里的该物品数量减一
        // good.setUsetime(good.getUsetime()-1);
        // //界面的效果
        // //将左边交易中的物品数量改变
        // TradePutJpanel.Usetime2[exi] =
        // TradePutJpanel.GoodsListListen2[exi].getGoodstable().getUsetime().toString();
        // }else{//这个物品的数量小于等于一时
        // //将要交易的物品的数量加一
        // TradePutJpanel.GoodsListListen2[exi].getGoodstable().setUsetime(TradePutJpanel.GoodsListListen2[exi].getGoodstable().getUsetime()+1);
        // //界面的效果
        // //将左边交易中的物品数量改变
        // TradePutJpanel.Usetime2[exi] =
        // TradePutJpanel.GoodsListListen2[exi].getGoodstable().getUsetime().toString();
        // //将物品从集合中删去
        // GoodsListFromServerUntil.Deleted(index+GoodsListFromServerUntil.Pagenumber*24);
        // }
        // }else{//没有被选过
        // //判断物品的个数大于一时
        // if(good.getUsetime() > 1){
        // //新的物品
        // Goodstable goodstable = new
        // Goodstable(good.getRgid(),good.getRole_id(),good.getGoodsid(),good.getGoodsname(),good.getSkin(),good.getType(),good.getQuality(),good.getValue(),good.getInstruction(),good.getStatus(),
        // 1);
        // //将新加入的物品放到物品列表中
        // TradePutJpanel.GoodsListListen2[numberGoods].setGoodstable(goodstable);
        // //将交易背包里的该物品数量减一
        // good.setUsetime(good.getUsetime()-1);
        // //界面的效果
        // //将这个图片显示在左边的物品栏中
        // TradePutJpanel.GoodsListLabel2[numberGoods].setIcon(GoodsListFromServerUntil.imgpath(goodstable.getSkin()));
        // //所要交易物品的数量
        // TradePutJpanel.Usetime2[numberGoods]
        // =goodstable.getUsetime().toString();
        // }else{//这个物品的数量小于等于一时
        // //将新加入的物品放到物品列表中
        // TradePutJpanel.GoodsListListen2[numberGoods].setGoodstable(good);
        // //将物品从集合中删去
        // GoodsListFromServerUntil.Deleted(index+GoodsListFromServerUntil.Pagenumber*24);
        // //界面的效果
        // //将左边交易中选中把物品放上去
        // TradePutJpanel.GoodsListLabel2[numberGoods].setIcon(GoodsListFromServerUntil.imgpath(good.getSkin()));
        // //所要交易物品的数量
        // TradePutJpanel.Usetime2[numberGoods] = good.getUsetime().toString();
        // }
        // }
        // }
        // //先将要交易的物品集合清空
        // ZhuJpanel.getListGoods().clear();
        // //遍历我所要交易的物品信息
        // for (int i = 0; i < TradePutJpanel.GoodsListListen2.length; i++) {
        // //若这个物品不为空
        // if(TradePutJpanel.GoodsListListen2[i].getGoodstable() !=null){
        // ZhuJpanel.getListGoods().add(TradePutJpanel.GoodsListListen2[i].getGoodstable());
        // }
        // }
        // //将消息发送给服务器
        // TransactionBean transactionBean = new TransactionBean();
        // transactionBean.setRoleName(ZhuJpanel.getTradename());
        // transactionBean.setGoodstables(ZhuJpanel.getListGoods());
        // // 向服务器发送点击的这个物品的信息
        // String
        // sendmes=Agreement.getAgreement().TransPlanAgreement(GsonUtil.getGsonUtil().getgson().toJson(transactionBean));
        // //向服务器发送信息
        // SendMessageUntil.toServer(sendmes);
        // }else if (model.equals("摆摊")) {
        // BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().XZBuy(good,null);
        // }

        BoothBoxJframe.getBoothboxjframe().getBoothboxjpanel().XZBuy(good, null);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub鼠标移入
        if (GoodsListFromServerUntil.Getgood(index) != null) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(index);
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub鼠标离开
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }
}
