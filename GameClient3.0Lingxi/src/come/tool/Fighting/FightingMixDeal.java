package come.tool.Fighting;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import com.tool.tcp.NewPart;
import com.tool.tcp.Sprite;
import org.come.Frame.MsgJframe;
import org.come.Frame.PartnerArenaJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.GameJpanel;
import org.come.bean.FightOperation;
import org.come.bean.LoginResult;
import org.come.bean.NChatBean;
import org.come.consume.ConsumeTipJframe;
import org.come.consume.ConsumeTipJpanel;
import org.come.control.AssetControl;
import org.come.control.BattleConnectionControl;
import org.come.control.IntoGameControl;
import org.come.entity.RoleSummoning;
import org.come.model.Gamemap;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.ModerateTask.Hero;
import com.tool.PlayerKill.PKSys;
import com.tool.image.ImageMixDeal;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.pet.PetProperty;
import com.tool.role.RoleData;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import com.tool.time.TimeLimit;

import come.tool.FightingData.BattleEnd;
import come.tool.FightingData.FightingEndD;
import come.tool.FightingEffect.EffectType;
import come.tool.handle.HandleState;
import come.tool.handle.HandleType;
import sun.awt.image.ToolkitImage;

public class FightingMixDeal {
	/**回合时间 30秒*/ 
	public static final int ROUND_TIME = 45000;
	/**玩家自动操作时间*/ 
	public static final int AUTOMATION_PLAYER = 2000;
	/**召唤兽自动操作时间*/ 
	public static final int AUTOMATION_PET = 750;
    /** 战斗类型 */
    public static int BattleType;
    /** 战斗编号 */
    public static int FightingNumber;
    /** 回合数 */
    public static int CurrentRound;
    
    // 延迟时间
    public static long CorrectTime = 0;
    // 当前时间
    public static long time;
    // 当前战斗状态
    public static int State = 0;
    // 战斗播放指令
    public static Map<Integer, Statelist> BattlefieldPlay = new HashMap<>();
    // 法术显示
    public static List<SkillSpell> skills = new ArrayList<>();
    // //当前战斗数据
    public static List<Fightingimage> CurrentData = new ArrayList<>();
    // 时间
    public static long systime = System.currentTimeMillis();
    public static long cha = 0;
    public static BuffUtil buffUtil = new BuffUtil();
    // 那个阵营属于左边 主视角的阵营
    public static int camp = 1;
    public static int man = -1;

    /** 屏幕调整刷新位置 */
    public static void changepath() {
        for (int i = 0; i < CurrentData.size(); i++) {
            CurrentData.get(i).tiaoz(camp);
            //前置技能位置调整
            if (CurrentData.get(i).getFightingManData().cxxx("技能") != null && CurrentData.get(i).getFightingManData().cxxx("技能").size() > 0){
                List<TypeState> states = CurrentData.get(i).getFightingManData().cxxx("技能");
                for (int j = 0; j < states.size(); j++) {
                    String type = states.get(j).getType();
                    if (type.equals("气聚神凝")||type.equals("逆鳞")||type.equals("天罡八卦") || type.equals("清心静气") || type.equals("凝神一击") || type.equals("气吞山河") || type.equals("行气如虹") ||
                            type.equals("神龙摆尾") || type.equals("知盈处虚") || type.equals("流风回雪")) {
                        for (SkillTx ss : buffUtil.skills) {
                            ss.SReset(states.get(j).getType(), ScrenceUntil.Screen_x - 50 - (buffUtil.skills.size() - 1) * 40, ScrenceUntil.Screen_y - 85);
                        }
                    }
                }
            }
        }
        buffUtil.ViewPath(camp);
    }

    // 剩余自动回合
    public static int zdhh = 0;
    // 当前播放的音乐
    public static String Music1 = "";

    /**
     * 进度处理
     * 
     * @return
     */
    public synchronized static void PalyProgress(long pass) {
        time += pass;
        if (pass == 0)
            return;
        try {
            for (int i = 0, size = CurrentData.size(); i < size; i++) {
                CurrentData.get(i).addTime(pass);
            }
            long DieTime = (long) (pass * 1.6);
            for (int i = FightingMixDeal.skills.size() - 1; i >= 0; i--) {
                if (FightingMixDeal.skills.get(i).getDietime(DieTime)) {
                    FightingMixDeal.skills.remove(i);
                }
            }
            HandleType.getHandleById(State).handle(pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //场景切换特效
    static BufferedImage screenshot;
    // 切换背景图
    public static void CgImg(int id) {
//        id %= MAX;
//        id++;
        try {
            //场景切换特效
            Robot robot = new Robot();
            //场景切换特效
             screenshot = robot.createScreenCapture(new Rectangle((int)ZhuFrame.getZhuJpanel().getLocationOnScreen().getX(), (int)ZhuFrame.getZhuJpanel().getLocationOnScreen().getY(),
                    ZhuFrame.getZhuJpanel().getWidth(), ZhuFrame.getZhuJpanel().getHeight()));
            if (id != bjid) {
                bjid = id;
                bj = new ImageIcon("resource/map/" + bjid + ".png").getImage();
            }
            //场景切换特效
            bj1 = new ImageIcon(screenshot.getScaledInstance(screenshot.getWidth() , screenshot.getHeight() , BufferedImage.SCALE_DEFAULT)).getImage();
            if (yq == null || nq == null) {
                yq = new ImageIcon("resource/map/yq.png").getImage();
                nq = new ImageIcon("resource/map/nq.png").getImage();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private static int MAX = 5;
    private static int bjid;
    private static Image bj;
    private static Image bj1;
    private static Image yq;
    public static String yqz;
    private static Image nq;
    public static String nqz;
    /**
     * 字段名:di 第<br>
     * 字段名:bout 回合<br>
     * 字段名:se 第几个回合数<br>
     * 
     * @time 2019年12月28日 上午10:45:03<br>
     */
    //TODO 战斗状态画图
    private static String di = "第 ";
    private static String bout = " 回合";
    private static String se = Integer.toString(CurrentRound);
    private static int seInt = CurrentRound;


    public static int[][] getImgPixel(BufferedImage buffImg){
        int w = buffImg.getWidth();
        int h = buffImg.getHeight();
        int[][] pixelArray = new int[w][h];
        for(int i=0;i<w;i++){
            for(int j=0;j<h;j++){
                int pixel = buffImg.getRGB(i, j);
                pixelArray[i][j] = pixel;
            }
        }
        return pixelArray;
    }
    //场景切换特效
    static int i1=1;
    static int i2=1;
    //场景切换特效
    public static void drawImg(BufferedImage buffImg, Graphics gr){
        int width = buffImg.getWidth();
        int height = buffImg.getHeight();
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        for (int i = 0; i < width; i ++) {
            for (int j = 0; j < height; j++) {
                int pixel = buffImg.getRGB(i, j);
                Color color = ImageMixDeal.colorCache.computeIfAbsent(pixel, Color::new);
                switch (BattleConnectionControl.rondamNum1) {
                    case 1: //左上右下
                        ImageMixDeal.movePixel(newImage, i, j, (j % 60 < 30) ? i + i2 : i - i2, (j % 60 < 30) ? j + i2 : j - i2, color);
                        break;
                    case 2: //左右
                        ImageMixDeal.movePixel(newImage, i, j, (j % 60 < 30) ? i + i2 : i - i2, j, color);
                        break;
                    case 3: //不用
                        ImageMixDeal.movePixel(newImage, i, j, i + i2, j + i2, color);
                        break;
                    case 4: //上下
                        ImageMixDeal.movePixel(newImage, i, j, i, (i % 60 < 30) ? j + i2 : j - i2, color);
                        break;
                }
            }
        }
        // 将处理后的图像数据绘制回原始图像（如果需要的话）
        gr.drawImage(newImage, 0, 0, null);
    }
    //战斗倒计时 下面5个变量
    static Sprite ling=SpriteFactory.VloadSprite("resource/bang/0.tcp", null);
    static Sprite daojishi1=SpriteFactory.VloadSprite("resource/bang/1.tcp", null);
    static Sprite tcp12 = SpriteFactory.VloadSprite("resource/mouse/特效/镜子.tcp", null);
    static Image djsbj = new ImageIcon("resource/bang/time//26.png").getImage();//倒计时背景图
    static long temp =0;
    static long temp1 =0;

    //场景切换特效
    static int bjtimeFlag=0;//切换背景计数器
    public static float alpha=1.0f;
    /** 画图 */
    public static void Drawing(Graphics2D g, long dietime) {
        try {
            //场景切换特效
            switch (BattleConnectionControl.rondamNum){
                case 0:
                    if(bjtimeFlag<10&&screenshot!=null) {
                        bjtimeFlag++;
                        if (i2 > ScrenceUntil.Screen_x) {
                            i2 = 1;
                        } else {
                            i2 += 80;
                        }
                        g.drawImage(bj, 0, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                        drawImg(screenshot, g);//切换背景切片
                    } else{
                        i2=1;
                        g.drawImage(bj, 0, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                    }
                    break;
                case 1:
                    if(bjtimeFlag<80&&bj1!=null) {
                        bjtimeFlag++;
                        g.drawImage(bj, 0, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                        if(i1>ScrenceUntil.Screen_x) {
                            i1 = 1;
                        }else{
                            i1+=10;
                        }
                        if (alpha >0.0250) {
                            alpha-=0.0125;
                        }else{
                            alpha=1.0f;
                        }
                        Graphics2D g2 = (Graphics2D)g.create();
                        AlphaComposite ac = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha);
                        g2.setComposite(ac);
                        if(BattleConnectionControl.rondamNum1==1){
                            g2.drawImage(bj1, 0, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                        }else if(BattleConnectionControl.rondamNum1==2){
                            g2.drawImage(bj1, 0+i1+55, 0+i1-5, ScrenceUntil.Screen_x-i1, ScrenceUntil.Screen_y-i1+8, null);
                        }else if(BattleConnectionControl.rondamNum1==3){
                            g2.drawImage(bj1, 0, 0+i1, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                        }else if(BattleConnectionControl.rondamNum1==4){
                            g2.drawImage(bj1, 0+i1, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                        }
                    }else{
                        i1=1;
                        g.drawImage(bj, 0, 0, ScrenceUntil.Screen_x, ScrenceUntil.Screen_y, null);
                    }
                    break;
            }

            //乾坤遮天在人物后面画,覆盖人物
//            buffUtil.draw(g);
            for (int i = 0, size = CurrentData.size(); i < size; i++) {
                g.setColor(Color.yellow);
                CurrentData.get(i).Drawing(g, dietime);
            }
            buffUtil.draw(g);
            for (int i = 0; i < skills.size(); i++) {
                skills.get(i).draw(g);
            }
            for (int i = 0, size = CurrentData.size(); i < size; i++) {
                CurrentData.get(i).Drawing2(g, dietime);
            }
            for (int i = 0, size = CurrentData.size(); i < size; i++) {
                CurrentData.get(i).drawSay(g);
            }
    		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            if (State <= HandleState.HANDLE_PET) {
                g.setFont(new Font("隶书", Font.BOLD, 64));
                long surplus = (45 - time / 1000);
                String times = surplus < 0 ? "0" : surplus + "";
                //战斗倒计时 注释原来的
//                g.setColor(UIUtils.COLOR_FightingRound_Black);
//                g.drawString(times, ScrenceUntil.Screen_x / 2 + 1, 111);
//                g.setColor(Color.RED);
//                g.drawString(times, ScrenceUntil.Screen_x / 2, 110);
                //战斗倒计时
                String ge="";
                String shi="";
                if(times.length()==2){
                    ge = times.substring(0, 1);
                    shi = times.substring(1);
                }else{
                    ge="0";
                    shi=times;
                }
                if(temp!=surplus){
                    temp=surplus;
                    ling=SpriteFactory.VloadSprite("resource/bang/time/"+ge+".tcp", null);
                    daojishi1=SpriteFactory.VloadSprite("resource/bang/time/"+shi+".tcp", null);
                }
                tcp12.updateToTime(temp1+=43,0);
                tcp12.draw(g,ScrenceUntil.Screen_x / 2-25, 18);
                ling.updateToTime(ImageMixDeal.userimg.getTime(),0);
                ling.draw(g,ScrenceUntil.Screen_x / 2, 50);
                daojishi1.updateToTime(ImageMixDeal.userimg.getTime(),0);
                daojishi1.draw(g,ScrenceUntil.Screen_x / 2+35, 50);
            }
            if (zdhh != 0) {
            	g.setFont(new Font("隶书", Font.BOLD, 18));
                g.setColor(UIUtils.COLOR_FightingRound_Black);
                g.drawString("剩余", ScrenceUntil.Screen_x - 134, 121);
                g.setColor(new Color(198,166,8));
                g.drawString("剩余", ScrenceUntil.Screen_x - 135, 120);
        		String count = zdhh +"";
        		g.setColor(UIUtils.COLOR_FightingRound_Black);
        		g.drawString( count , ScrenceUntil.Screen_x - 92, 121);
        		g.setColor(Color.RED);
        		g.drawString( count , ScrenceUntil.Screen_x - 93, 120);
        		g.setColor(UIUtils.COLOR_FightingRound_Black);
        		g.drawString("回合", ScrenceUntil.Screen_x - 51, 121);
        		g.setColor(new Color(198,166,8));
        		g.drawString("回合", ScrenceUntil.Screen_x - 52, 120);
            }
            g.drawImage(djsbj, 35, 48, null);//回合背景图
            g.setFont(UIUtils.TEXT_HYK20);
            g.setColor(UIUtils.COLOR_FightingRound_Black);
            g.drawString(di, 41, 71);
            g.drawString(bout, 73 + se.length() * 11, 71);
            g.setColor(UIUtils.COLOR_FightingRound);
            g.drawString(di, 40, 70);
            g.drawString(bout, 72 + se.length() * 11, 70);
            if (seInt != CurrentRound) {
                seInt = CurrentRound;
                se = Integer.toString(CurrentRound);
            }
            g.setFont(UIUtils.TEXT_FONT3);
            g.setColor(UIUtils.COLOR_FightingRound_Black);
            g.drawString(se, 73, 71);
            g.setColor(Color.yellow);
            g.drawString(se, 72, 70);
            g.setFont(UIUtils.TEXT_FONT);
            if (yqz != null) {
                g.drawImage(yq, ScrenceUntil.Screen_x - 330, 15, null);
                g.drawString(yqz, ScrenceUntil.Screen_x - 305, 30);
            }
            if (nqz != null) {
                g.drawImage(nq, ScrenceUntil.Screen_x - 290, 15, null);
                g.drawString(nqz, ScrenceUntil.Screen_x - 265, 30);
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }

    /**
     * 切换状态
     */
    public static void changeState(int state) {
        if (state == HandleState.HANDLE_END || state == HandleState.HANDLE_PLAYER || state == HandleState.HANDLE_PET
                || state == HandleState.HANDLE_WAIT) {
            CorrectTime = 0;
        }
        System.out.println("改变状态:" +state);
        State = state;
    }
    /**回合结束后 找出死亡切不为玩家的清除*/
    public static void qingchusiwang() {
        int bbman = myman() + 5;
        for (int i = CurrentData.size() - 1; i >= 0; i--) {
            FightingManData data = CurrentData.get(i).getFightingManData();
            if (data.getHp_Current() <= 0) {
                if (data.getType() == 0)
                    continue;
                if (data.getType() == 2)
                    continue;
                if (isFightType()) {
                    if (data.getType() == 1 && FightingMixDeal.camp == data.getCamp() && bbman == data.getMan()
                            && TimeLimit.getLimits().getLimit("VIP") == null) {
                        RoleSummoning bb = Article.bb(data.getId());
                        if (bb != null) {
                            bb.setBasishp( PetProperty.getPetHMASp(bb)[0]);
                            bb.setBasismp( PetProperty.getPetHMASp(bb)[1]);
                            bb.addFaithful(-10);
                            Article.souxie(bb);
                            try {
                                //修复召唤兽刷属性
                                SendRoleAndRolesummingUntil.sendRoleSumming("E"+GsonUtil.getGsonUtil().getgson().toJson(bb));
                            } catch (Exception e) {
                                // TODO Auto-generated catch block
                                e.printStackTrace();
                            }
                        }
                    }
                }
                //记录战斗消耗
                if(data.getType() == 1){
                    ConsumeTipJpanel consumeTipJpanel = ConsumeTipJframe.getConsumeTipJframe().getConsumeTipJpanel();
                    if(FightingMixDeal.camp != data.getCamp()){
                        consumeTipJpanel.setPetnumone(consumeTipJpanel.getPetnumone()+1);
                    }else{
                        consumeTipJpanel.setPetnumtow(consumeTipJpanel.getPetnumtow()+1);
                    }
                }
                if(data.getType() == 3){
                    ConsumeTipJpanel consumeTipJpanel = ConsumeTipJframe.getConsumeTipJframe().getConsumeTipJpanel();
                    if(FightingMixDeal.camp != data.getCamp()){
                        consumeTipJpanel.setLingnumone(consumeTipJpanel.getLingnumone()+1);
                    }else{
                        consumeTipJpanel.setLingnumtow(consumeTipJpanel.getLingnumtow()+1);
                    }
                }
                CurrentData.remove(i);
            }
        }
    }

    /**
     * 根据接出流程战斗事件FightingEvents
     */
    public static List<StateProgress> AnalysisFightingEvents(FightingEvents fightingEvents, int JD) {
        List<StateProgress> States = new ArrayList<>();
        try {
            FightingState Originator = fightingEvents.getOriginator();
            if (Originator != null) {
                String type = Originator.getStartState();
                if (type.equals("召唤") || type.equals("召回") || type.equals("闪现")) {
                    StateProgress progress = EffectType.getEffectById(3).analysisAction(Originator, -1);
                    if (progress != null) {
                        States.add(progress);
                    }
                } else if (type.equals("逃跑成功") || type.equals("逃跑失败")) {
                    int path = FightingMixDeal.CurrentData(Originator.getCamp(), Originator.getMan());
                    if (path != -1) {
                        StateProgress progress = EffectType.getEffectById(4).analysisAction(Originator, path);
                        if (progress != null) {
                            States.add(progress);
                        }
                    }
                } else if (type.equals("捕捉失败") || type.equals("捕捉成功")) {
                    int path = FightingMixDeal.CurrentData(Originator.getCamp(), Originator.getMan());
                    if (path != -1) {
                        StateProgress progress = EffectType.getEffectById(5).analysisAction(Originator, path);
                        if (progress != null) {
                            States.add(progress);
                        }
                    }
                }else if(type.equals("支援")){//灵宝技能修复
                    StateProgress progress = EffectType.getEffectById(7).analysisAction(Originator, -1);
                    if (progress != null) {
                        States.add(progress);
                    }
                }
            } else {
                for (int i = 0; i < fightingEvents.getAccepterlist().size(); i++) {
                    FightingState fightingState = fightingEvents.getAccepterlist().get(i);
                    String type = fightingState.getStartState();
                    StateProgress progress = null;
                    if (type.equals("召唤") || type.equals("召回") || type.equals("闪现")) {
                        progress = EffectType.getEffectById(3).analysisAction(fightingState, -1);
                    } else if(type.equals("支援")){//灵宝技能修复
                        progress = EffectType.getEffectById(7).analysisAction(fightingState, -1);
                    }else {
                        int path = FightingMixDeal.CurrentData(fightingState.getCamp(), fightingState.getMan());
                        if (path != -1) {
                            if (type.equals("移动") || type.equals("瞬移") || type.equals("遁地")) {
                                progress = EffectType.getEffectById(1).analysisAction(fightingState, path);
                            } else if (type.equals("技能移动")) {
                                progress = EffectType.getEffectById(6).analysisAction(fightingState, path);
                            } else {
                                progress = EffectType.getEffectById(2).analysisAction(fightingState, path);
                            }
                        }
                    }
                    if (progress != null) {
                        if (progress.getSpell() != null) {
                            progress.getSpell().setRound(JD);
                        }
                        States.add(progress);
                    }
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
            System.err.println(GsonUtil.getGsonUtil().getgson().toJson(fightingEvents));
            e.printStackTrace();
        }
        return States;
    }

    /** 找到删除指定位置 */
    public static void depath(int mycamp, int myman) {
        int bbman = FightingMixDeal.myman() + 5;
        for (int i = 0; i < CurrentData.size(); i++) {
            FightingManData data = CurrentData.get(i).getFightingManData();
            if (data.getCamp() == mycamp && data.getMan() == myman) {
                if (FightingMixDeal.camp == data.getCamp() && bbman == data.getMan()) {
                    RoleSummoning bb = Article.bb(data.getId());
                    if (bb != null) {
                        if (FightingMixDeal.isFightType() && TimeLimit.getLimits().getLimit("VIP") == null) {
                            if (data.getHp_Current() <= 0) {
                            	bb.setBasishp( PetProperty.getPetHMASp(bb)[0]);
                                bb.setBasismp( PetProperty.getPetHMASp(bb)[1]);
                                bb.addFaithful(-10);
                                Article.souxie(bb);
                            }
                            //修复召唤兽刷属性
                            SendRoleAndRolesummingUntil.sendRoleSumming("E"+GsonUtil.getGsonUtil().getgson().toJson(bb));
                        }
                    }
                }
                CurrentData.remove(i);
                break;
            }
        }
    }

    /**
     * 进入回合战斗状态
     */
    public static void RoundFighting() {
    	FormsManagement.HideForm(46);
        FormsManagement.HideForm(34);
        FormsManagement.HideForm(6);
        ZhuFrame.getZhuJpanel().HideBeastBtn();
    }

    /**
     * 进入回合决策状态
     */
    public static void RoundDecision() {
        try {
            //回合操作提示
            if (GameClient.isTiShi) {
                NChatBean nChatBean = new NChatBean();
                nChatBean.setMessage("#W★第#Y" + CurrentRound + "#W回合战斗指令结束★");
                Fightingimage fightingimage = FightingMixDeal.CurrentDataImage(camp, man);
                nChatBean.setId(11);
                nChatBean.setRole(fightingimage.getFightingManData().getManname());
                String value = Agreement.getAgreement().chatAgreement(GsonUtil.getGsonUtil().getgson().toJson(nChatBean));
                SendMessageUntil.toServer(value);
            }
        }catch (Exception e){

        }
        time = 0;
        CurrentRound++;
        if (ZhuFrame.getZhuJpanel().getZidong().getText().equals("取消")&&zdhh-- <= 0) {
        	ZhuFrame.getZhuJpanel().getZidong().setText("自动");
        }
        ZhuFrame.getZhuJpanel().HideBeastBtn();
        System.out.println("回合结束之后:"+camp);
        if (camp != -1) {
            ZhuFrame.getZhuJpanel().ShowManBtn(isLL());
            changeState(State = HandleState.HANDLE_PLAYER);
        } else {
            changeState(State = HandleState.HANDLE_WAIT);
        }
        for (int i = CurrentData.size() - 1; i >= 0; i--) {
            CurrentData.get(i).getmsg();
            //战斗等待时间
            if(FightingMixDeal.CurrentData.get(i).getFightingManData().getCamp()==FightingMixDeal.camp){
                CurrentData.get(i).getFightingManData().setIsCaozuo(0);
            }
        }
    }
    /** 观战退出战斗场景 */
    public static void FightingEnd() {
    	GameJpanel.alpha = 0.3f;
        // 结束战斗返回场景音乐
        changeState(State = HandleState.USUAL);
        BattlefieldPlay.clear();
        time = 0;
        CorrectTime = 0;
        CurrentRound = 0;
        Music.addbeijing(UserMessUntil.getAllmapbean().getAllMap().get(ImageMixDeal.userimg.getRoleShow().getMapid() + "").getMusic()+".mp3");
        OutFighting();
    }

    /** 战斗结束发送服务器 */
    public static void FightingEnd(BattleEnd battleEnd) {
    	GameJpanel.alpha = 0.3f;
        // 结束战斗返回场景音乐
        changeState(State = HandleState.USUAL);
        BattlefieldPlay.clear();
        time = 0;
        CorrectTime = 0;
        CurrentRound = 0;

        Music.addbeijing(UserMessUntil.getAllmapbean().getAllMap()
                .get(ImageMixDeal.userimg.getRoleShow().getMapid() + "").getMusic()
                + ".mp3");
        if (battleEnd == null) {
            FightingEndD fightingEndD = new FightingEndD();
            fightingEndD.setFightingsumber(FightingNumber);
            String sendMes = Agreement.FightingendAgreement(GsonUtil.getGsonUtil().getgson().toJson(fightingEndD));
            SendMessageUntil.toServer(sendMes);
        } else if (FightingMixDeal.camp != -1) {
            FrameMessageChangeJpanel.addtext(5, battleEnd.getCamp() == FightingMixDeal.camp ? "战斗胜利" : "战斗失败", null,
                    null);
            if (battleEnd.getTaskDaily() != null) {
                PKSys.getPkSys().upPK(battleEnd.getTaskDaily());
            }
            AssetControl.asset(battleEnd.getAssetUpdate());
            Hero.getHero().addTask(battleEnd.getTaskn());
            if (battleEnd.getMsg() != null && !battleEnd.getMsg().equals("")) {
                String[] vs = battleEnd.getMsg().split("\\|");
                for (int i = 0; i < vs.length; i++) {
                    FrameMessageChangeJpanel.addtext(5, vs[i], null, null);
                }
            }
            if (battleEnd.getArenaBean()!=null) {
            	PartnerArenaJframe.getPartnerArenaJframe().getPartnerArenaMainPanel().showView(battleEnd.getArenaBean());    
            }
        }
        OutFighting();
    }

	/**找到玩家的位置*/
	public static int myman() { return man; }
	/**找到玩家或者玩家召唤兽数据*/
	public static Fightingimage getdata(int type) { return CurrentDataImage(camp, myman() + type * 5); }
	/**判断是否还有召唤兽*/
	public static boolean MyBeastLifeAndDeath() { return CurrentDataImage(camp, myman() + 5)!=null; }
	/**判断是否是 人死 召唤兽死 true 是*/
	public static boolean isLL() {
		Fightingimage fightingimage=CurrentDataImage(camp, man+5);
		if (fightingimage==null||fightingimage.getFightingManData().getHp_Current()<=0) {
			fightingimage=CurrentDataImage(camp, man);
			if (fightingimage==null||fightingimage.getFightingManData().getHp_Current()<=0) {
				return true;
			}
		}
		return false;
	}
	/**根据阵营 和 位置找到在CurrentData的位置*/
	public static int CurrentData(int camp, int man) {
		for (int i = 0; i < CurrentData.size(); i++) {
			if (CurrentData.get(i).getFightingManData().getCamp() == camp
					&& CurrentData.get(i).getFightingManData().getMan() == man) {
				return i;
			}
		}
		return -1;
	}
	/**根据阵营 和 位置找到在CurrentData的位置*/
	public static Fightingimage CurrentDataImage(int camp, int man) {
		for (int i = 0; i < CurrentData.size(); i++) {
			Fightingimage fightingimage=CurrentData.get(i);
			if (fightingimage.getFightingManData().getCamp()==camp&&fightingimage.getFightingManData().getMan()==man) {
				return CurrentData.get(i);
			}
		}
		return null;
	}

    /** 返回玩家或者召唤兽的战斗FightingState */
    public static FightingState FightingState(String type, int type1) {
        if (type1 == 0) {
            return new FightingState(camp, myman(), type);
        } else {
            return new FightingState(camp, myman() + 5, type);
        }
    }

    /** 初始化战斗数据的的方法313611232 */
    public static void CurrentData(List<FightingManData> fightingManDatas, String buff, FightingManData mydata) {
        buffUtil.buffs.clear();
        int my_camp = -1;
        int my_man = -1;
        if (mydata != null) {
            my_camp = mydata.getCamp();
            my_man = mydata.getMan();
            nqz = mydata.getNqz() + "";
            yqz = mydata.getYqz() + "";
            buffUtil.SXSkill(mydata.cxxx("技能"));
        } else {
            buffUtil.skills.clear();
        }
        buffUtil.CS(buff, my_camp);
        
        // TODO 根据当前地图切换战斗背景
        LoginResult loginResult=RoleData.getRoleData().getLoginResult();
		Gamemap gamemap = UserMessUntil.getAllmapbean().getAllMap().get(loginResult.getMapid() + "");
        CgImg(Integer.valueOf(gamemap.getBackground()));
        camp = my_camp;
        man = my_man;
        if (CurrentData == null)
            CurrentData = new ArrayList<>();
        else
            CurrentData.clear();
        int xz = 15;
        while (fightingManDatas.size() != 0) {
            for (int i = fightingManDatas.size() - 1; i >= 0; i--) {
//              int man=fightingManDatas.get(i).getMan();
//              if (man<10) {man=man/5*5+(5-man%5);}
            	if (fightingManDatas.get(i).getMan() >= xz) {
                    CurrentData.add(new Fightingimage(fightingManDatas.remove(i), my_camp));
                }
            }
            if (xz > 10) {
                xz -= 5;
            } else {
                xz--;
            }
        }
        if (camp == -1) {
            ZhuFrame.getZhuJpanel().getZidong().setText("离开");
        } else if (zdhh > 0) {
            ZhuFrame.getZhuJpanel().getZidong().setText("取消");
        } else {
            ZhuFrame.getZhuJpanel().getZidong().setText("自动");
        }
        CurrentRound = 1;
        ZhuFrame.getZhuJpanel().intoFighting();
        if(FightingMixDeal.BattleType == 101){
            if (FormsManagement.getInternalForm2(5) != null) {
                if (FormsManagement.getframe(5).isVisible()) {
                    FormsManagement.HideForm(5);
                }
            }
        }else if(FightingMixDeal.BattleType == 103){
            if (FormsManagement.getInternalForm2(111) != null) {
                if (FormsManagement.getframe(111).isVisible()) {
                    FormsManagement.HideForm(111);
                }
            }
        }
    }

    /** 退出战斗场景 */
    public static void OutFighting() {
        buffUtil.isMcqh = false;
        ZhuFrame.getZhuJpanel().outFighting();
        CurrentData.clear();
        BattlefieldPlay.clear();
        skills.clear();
        Music1 = "";
        FightingMixDeal.FightingNumber = -1;
        SpriteFactory.ResetAndRemove();
        nqz = null;
        yqz = null;
        buffUtil.buffs.clear();
        //切换特效标识归位 场景切换特效
        bjtimeFlag=0;

        //战斗退出复原主面板图标
        ZhuFrame.getZhuJpanel().isyincang(true);
    }
    
    public static int x = -1;
    public static int y = -1;
    
    //TODO 鼠标悬停NPC名字变色（战斗）
    /** 判断是否移动到人物上 监听触发 */
    public static void nameColor(int x, int y) {
    	FightingMixDeal.x = x;
    	FightingMixDeal.y = y;
    	//玩家操作或召唤兽操作
        if (State == HandleState.HANDLE_PLAYER || State == HandleState.HANDLE_PET) {
            // 只会触发野怪召唤兽人物
            for (int i = 0; i < CurrentData.size(); i++) {// 不为灵宝和宝宝
            	//  0属于玩家  1属于召唤兽  2属于野怪3属于灵宝 4属于宝宝 
                if (CurrentData.get(i).getFightingManData().getType() < 3) {
                    String[] split = CurrentData.get(i).getFightingManData().getModel().split("_");
                    if (CurrentData.get(i).isContains(x, y)) {// 触发监听
                    	// 名字变色
                    	CurrentData.get(i).setNameColor(UIUtils.COLOR_NPC_SELECT);
                        if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE1)) {
                            MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE12);
                        }
                        if(GameClient.roleType==1&&CurrentData.get(i).getFightingManData().getType()==0) {//高亮
                            List<NewPart> newParts = new ArrayList<>();
                            ImageMixDeal.isPartIsNull(CurrentData.get(i).getPart(), newParts);
                            NewPart tempPart =ImageMixDeal.makeNewPart(newParts, true);
                            if (tempPart != null) CurrentData.get(i).setPart(tempPart);
                        }else{
                            if (CurrentData.get(i).getFightingManData().getType() != 0) {
                                List<NewPart> newParts = new ArrayList<>();
                                ImageMixDeal.isPartIsNull(CurrentData.get(i).getPart(), newParts);
                                NewPart tempPart = null;
                                for (NewPart pp : newParts) {
                                    pp = (SpriteFactory.createPart(pp.getSkin(), pp.getAct(), pp.getLvl(), "gl"));
                                    if (tempPart == null) {
                                        tempPart = pp;
                                    } else {
                                        tempPart = tempPart.addPart(pp);
                                    }
                                }
                                CurrentData.get(i).setPart(tempPart);
                            }
                        }
					} else {
                        if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE12)) {
                            MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                        }
						CurrentData.get(i).setDefaultNameColor();
                        /**
                         * 战斗中,旧版角色正常,新版角色是partTwo, 除玩家外其他正常
                         */
                        if(GameClient.roleType==1&&CurrentData.get(i).getFightingManData().getType()==0) {//高亮
                            List<NewPart> newParts = new ArrayList<>();
                            ImageMixDeal.isPartIsNull(CurrentData.get(i).getPart(), newParts);
                            NewPart tempPart =ImageMixDeal.makeNewPart(newParts, false);
                            if (tempPart != null) CurrentData.get(i).setPart(tempPart);
                        }else{
                           if (CurrentData.get(i).getFightingManData().getType() != 0) {
                               List<NewPart> newParts = new ArrayList<>();
                               ImageMixDeal.isPartIsNull(CurrentData.get(i).getPart(), newParts);
                               NewPart tempPart = null;
                               for (NewPart pp : newParts) {
//                                   if(CurrentData.get(i).getFightingManData().getType()==1){
//                                       pp=CurrentData.get(i).getFightingManData().getPart();
//                                   }else{
                                       pp = (SpriteFactory.createPart(pp.getSkin(), pp.getAct(), pp.getLvl(),null));
//                                   }
                                   if (tempPart == null) {
                                       tempPart = pp;
                                   } else {
                                       tempPart = tempPart.addPart(pp);
                                   }
                               }
                               CurrentData.get(i).setPart(tempPart);
                           }
                        }
					}
                }
            }
        }
    }
    
    /** 判断是否移动到人物上 监听触发 */
    public static void status() {
    	if (x == -1 || y == -1) {
    		return;
    	}
    	//玩家操作或召唤兽操作
        if (State == HandleState.HANDLE_PLAYER || State == HandleState.HANDLE_PET) {
            // 只会触发野怪召唤兽人物
            for (int i = 0; i < CurrentData.size(); i++) {// 不为灵宝和宝宝
            	//  0属于玩家  1属于召唤兽  2属于野怪3属于灵宝 4属于宝宝 
                if (CurrentData.get(i).getFightingManData().getType() != 3  
                        && CurrentData.get(i).getFightingManData().getType() != 4) {
                    if (CurrentData.get(i).isContains(x, y)) {// 触发监听
                    	MsgJframe.getJframe().getJapnel().battleState(CurrentData.get(i).getFightingManData());
					}
                }
            }
        }
    }

    /** 判断是否点击到人物上 监听触发 */
    public static void MonitorTrigger(int x, int y) {
        if (State == HandleState.HANDLE_PLAYER || State == HandleState.HANDLE_PET) {
            // 只会触发野怪召唤兽人物
            for (int i = 0; i < CurrentData.size(); i++) {// 不为灵宝和宝宝
                if (CurrentData.get(i).getFightingManData().getType() != 3
                        && CurrentData.get(i).getFightingManData().getType() != 4) {
                    if (CurrentData.get(i).isContains(x, y)) {// 触发监听
                        FightingMonitor.Fighting(CurrentData.get(i));
                        return;
                    }
                }
            }
            SkillTx skillTx = buffUtil.MonitorBuff(x, y);
            if (skillTx != null) {
                //额外技能释放冷却313611232
                if (skillTx.isIs()) {
                    ZhuFrame.getZhuJpanel().addPrompt2("技能冷却中!");
                    return;
                }
                if (State != HandleState.HANDLE_PLAYER) {
                    return;
                }
                //天罡八卦3回合后释放
                if(skillTx.getSkill().getSkillid().equals("23009")&&CurrentRound<4){
                    ZhuFrame.getZhuJpanel().addPrompt2("当前回合无法释放:"+skillTx.getSkill().getSkillname());
                    return;
                }
                Fightingimage fightingimage = getdata(0);
                if (fightingimage == null) {
                    return;
                }
                if (skillTx.getId() >= 9001 && skillTx.getId() <= 9500) {// 套装技能
                    if (fightingimage.getFightingManData().getNqz() < 100) {
                        ZhuFrame.getZhuJpanel().addPrompt2("你怒气值还未达到100,无法释放" + skillTx.getSkill().getSkillname());
                        return;
                    }
                }
                FightOperation operation = new FightOperation();
                operation.Record(fightingimage.getFightingManData().getCamp(), fightingimage.getFightingManData().getMan(), 1, skillTx.getSkill().getSkillname());
                FightingEvents events = FightingMonitor.AttackGenerate(operation);
                FightingMonitor.FightingOperation(events);
                skillTx.setIs(true);
//                ZhuFrame.getZhuJpanel().addPrompt2("你释放了" + skillTx.getSkill().getSkillname());
                ZhuFrame.getZhuJpanel().addPrompt3("你释放了" + skillTx.getSkill().getSkillname());
                return;
            }
        }
    }

    /** 加载音乐 */
    public static void LoadMusic(String yinyue) {
        if (yinyue != null && !yinyue.equals("")) {
            if (!Music1.equals(yinyue)) {
                Music1 = yinyue;
                Music.addyinxiao(yinyue + ".mp3");
            }
        }
    }

    /** 获取随机人物数据 camp true表示同阵营 false表示不同同阵营 my true表示能选自己 false表示不能 */
    public static Fightingimage Randomdata(boolean similar, boolean my, int man) {
        int cp = similar ? camp : EnemyCamp(camp);
        Fightingimage fightingimage = null;
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < CurrentData.size(); i++) {
            FightingManData data = CurrentData.get(i).getFightingManData();
            if (cp == data.getCamp()) {
                if (similar && my && man == data.getMan())
                    continue;
                a.add(i);
            }
        }
        if (a.size() != 0) {
            fightingimage = CurrentData.get(a.get(Util.random.nextInt(a.size())));
        }
        return fightingimage;
    }

    /** 找到敌方阵营 */
    public static int EnemyCamp(int camp) {
        for (int i = 0; i < CurrentData.size(); i++) {
            if (CurrentData.get(i).getFightingManData().getCamp() != camp) {
                return CurrentData.get(i).getFightingManData().getCamp();
            }
        }
        return -1;
    }

    // 添加战斗对话
    public static void Dialogue(String name, String text) {
        for (int i = 0; i < CurrentData.size(); i++) {
            if (CurrentData.get(i).getFightingManData().getType() == 0) {
                if (CurrentData.get(i).getFightingManData().getManname().equals(name)) {
                    CurrentData.get(i).Dialogue(text);
                    return;
                }
            }
        }
    }

    /** 判断阵营的玩家死亡人数 */
    public static int zyd(int camp) {
        int size = 0;
        for (int i = CurrentData.size() - 1; i >= 0; i--) {
            FightingManData data = CurrentData.get(i).getFightingManData();
            if (camp == data.getCamp() && data.getType() == 0 && data.getHp_Current() <= 0)
                size++;
        }
        return size;
    }

    /** 获取战斗中列表 */
    public static List<String> dwd(int camp) {
        List<String> buffer = new ArrayList<>();
        // 获取带头的
        for (int i = CurrentData.size() - 1; i >= 0; i--) {
            FightingManData data = CurrentData.get(i).getFightingManData();
            if (camp == data.getCamp() && data.getType() == 0 && data.getMan() == 2) {
                buffer.add(data.getManname());
                break;
            }
        }
        for (int i = CurrentData.size() - 1; i >= 0; i--) {
            FightingManData data = CurrentData.get(i).getFightingManData();
            if (camp == data.getCamp() && data.getType() == 0 && data.getMan() != 2) {
                buffer.add(data.getManname());
            }
        }
        return buffer;
    }

    /** true 表示会掉 判断战斗类型是否会掉血法忠诚 */
    public static boolean isFightType() {
        if (BattleType == 5 || BattleType == 11 || BattleType == 12 || BattleType == 31 || BattleType == 33
                || BattleType == 34) {
            return false;
        }
        return true;
    }
}