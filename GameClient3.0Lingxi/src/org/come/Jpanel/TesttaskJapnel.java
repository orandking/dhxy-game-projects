package org.come.Jpanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.plaf.basic.BasicTreeUI;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import com.alibaba.fastjson.JSONObject;
import com.tool.ModerateTask.*;
import com.tool.ModerateTask.Task;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.time.TimerUtil;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.apache.commons.lang.StringUtils;
import org.come.Frame.ZhuFrame;
import org.come.bean.*;
import org.come.mouslisten.Mouselistener;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.JpanelOnJalbelBtn;
import com.tool.tcpimg.InputBean;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

/**任务指引
 * @author 郑天宇
 * @date : 2017年11月20日 下午3:21:40
 */
public class TesttaskJapnel extends JPanel {
	private JScrollPane jScrollPane,//任务列表滚动条
	                    jScrollPane2;//任务介绍滚动条
	private JTree jTree; //任务列表
	private DefaultMutableTreeNode top; // 总节点
	
	private int taskId;
	private RichLabel label;
	private JpanelOnJalbelBtn btnQX;
	private InputBean inputBean;
	FormsOnOffBtn offBtn;//皮肤切换 313611232
	public TesttaskJapnel() {
		// TODO Auto-generated constructor stub
		this.setPreferredSize(new Dimension(582, 415));
		this.setBackground(Color.BLACK);
		this.setLayout(null);
		this.setBackground(UIUtils.Color_BACK);
		
		// 关闭按钮事件
		offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 3);
		offBtn.setBounds(559, 0, 25, 25);
		this.add(offBtn);
				
		top = new DefaultMutableTreeNode();
		jTree = new JTree(top);
		jTree.setOpaque(false);
		jTree.putClientProperty("JTree.lineStyle", "None"); //去除jtree的线条
		((BasicTreeUI)jTree.getUI()).setLeftChildIndent(0); //设置父节点与子节点左对齐，并去除缩进
		DefaultTreeCellRenderer cellRenderer = new DefaultTreeCellRenderer() {
			@Override
			public Component getTreeCellRendererComponent(JTree tree, Object value, 
					boolean selected, boolean expanded, boolean leaf,int row, boolean hasFocus) {
				super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);
				// 判断是几级的叶子
				DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
				if (node.getUserObject() instanceof TaskData) {
					TaskData taskData = (TaskData) node.getUserObject();
					Task tmpTask = Hero.getHero().getTaskId(taskData.getTaskID());
					if (null != tmpTask) {
						setText(taskData.getTaskName()+"  [√]");
						this.setForeground(Color.green);
					} else {
						Task taskSet = Hero.getHero().getTaskSet(taskData.getTaskSetID());
						if (taskSet != null) {
							setText(taskData.getTaskName()+"  [√]");
							this.setForeground(Color.green);
						}else{
							setText(taskData.getTaskName());
							this.setForeground(Color.white);
						}
					}
				}
				return this;
			}
		};
		cellRenderer.setLeafIcon(null); //设置叶子图标
		cellRenderer.setOpenIcon(new ImageIcon("img/xy2uiimg/expand.png")); //设置打开子节点图标
		cellRenderer.setClosedIcon(new ImageIcon("img/xy2uiimg/not_expanded.png")); //设置关闭子节点图标
		cellRenderer.setFont(new Font("宋体", Font.PLAIN, 14));// 设置字体.
		cellRenderer.setBackgroundNonSelectionColor(new Color(0,0,0,0));//设置非选定节点的背景色
		cellRenderer.setBackgroundSelectionColor(new Color(99,93,90));//设置节点在选中状态下的背景色
		cellRenderer.setBorderSelectionColor(new Color(0,0,0,0));//设置选中状态下节点边框的颜色
		cellRenderer.setTextNonSelectionColor(Color.white);//设置绘制未选中状态下节点文本的颜色
		cellRenderer.setTextSelectionColor(Color.white);//设置绘制选中状态下节点文本的颜色
		
		jTree.setCellRenderer(cellRenderer);
		jTree.setRootVisible(false); //隐藏根节点  
		jTree.setRowHeight(20); //设置节点行高
		//单击展开子节点
		jTree.addMouseListener(new MouseAdapter() { // 添加鼠标事件处理
			   @Override
			   public void mousePressed(MouseEvent e) {
				   DefaultMutableTreeNode node = (DefaultMutableTreeNode) jTree.getLastSelectedPathComponent();
				   if (SwingUtilities.isLeftMouseButton(e)) { // 点击了鼠标左键
			         TreePath path = jTree.getSelectionPath(); 
			         if(path != null){  
			        	 if(jTree.isExpanded(path)){
			        		 jTree.collapsePath(path);// 关闭节点
			        	 }else{
			        		 jTree.expandPath(path);// 展开节点
			        	 }
			         }
			        	     
			      }   
			   }
		});
		jTree.addTreeSelectionListener(new TreeSelectionListener() {
			@Override
			public void valueChanged(TreeSelectionEvent e) {
				JTree tree = (JTree) e.getSource();
				DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
				if (node!=null&&node.isLeaf()) {//叶子节点
					taskMsg((TaskData)node.getUserObject());
				}
			}
		});
		//任务列表滚动条
		jScrollPane = new JScrollPane(jTree);
		jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
		jScrollPane.getVerticalScrollBar().setUnitIncrement(190);
		jScrollPane.getViewport().setOpaque(false);
		jScrollPane.setOpaque(false);
		jScrollPane.setBounds(50, 79, 217, 307);
		jScrollPane.setBorder(BorderFactory.createEmptyBorder());
		jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		this.add(jScrollPane);
		
		label=new RichLabel("", UIUtils.TEXT_FONT1, 287);
		label.addMouseListener(new MouseListener() {
			
			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub
				if (inputBean!=null) {
					Mouselistener.DJInputBean(inputBean);
					inputBean=null;
				}
			}
			
			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub
				
				inputBean=label.isMonitor(e.getX(), e.getY());
				if (inputBean!=null) {
					inputBean.setM(true);
				}
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void mouseClicked(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		//任务介绍滚动条
		jScrollPane2 = new JScrollPane(label);
		jScrollPane2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		jScrollPane2.getVerticalScrollBar().setUI(new SrcollPanelUI());
		jScrollPane2.getVerticalScrollBar().setUnitIncrement(190);
		jScrollPane2.getViewport().setOpaque(false);
		jScrollPane2.setOpaque(false);
		jScrollPane2.setBounds(275, 79, 287, 307);
		jScrollPane2.setBorder(BorderFactory.createEmptyBorder());
		jScrollPane2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		this.add(jScrollPane2);
		
		// 确认加点
		btnQX = new JpanelOnJalbelBtn("inkImg/button/49.png", 1, UIUtils.COLOR_BTNTEXT, 10, "取消任务", this);
		btnQX.setBounds(490, 38, 68, 17);
        this.add(btnQX);
	}
	private ImageIcon icon;
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		// 任务栏
		if (icon==null){
			icon=new ImageIcon("inkImg/background/S37.png");
		}
		g.drawImage(icon.getImage(), 0, 0, 582, 415, this);
	}
	private List<Integer> setList=new ArrayList<>();
	//未领取任务指引
	public List<Task> notLintaskData=new ArrayList<>();
	/**展示已领取的任务*/
	public void showTaskMethod(boolean isShow){
		if(!isShow){
			System.out.println("showTaskMethod:"+isShow);
		}
		notLintaskData.clear();
		top.removeAllChildren();
		setList.clear();//大到小
		AllTask allTask=UserMessUntil.getAllTask();
		Hero.getHero().getSetId(setList);
		allTask.getSetId(setList);
		LoginResult loginResult = RoleData.getRoleData().getLoginResult();
		Integer grade= AnalysisString.lvlint(ImageMixDeal.userimg.getRoleShow().getGrade());
		int manturn=ImageMixDeal.userimg.getRoleShow().getTurnAround();
		ConcurrentHashMap<String,  List<TaskGuide>> allTaskGuide= UserMessUntil.getAllTaskGuide();
		if(allTaskGuide.isEmpty()){return;}
		allTaskGuide.keySet().forEach(x->{
			List<TaskGuide> list= allTaskGuide.get(x);
			if(list==null || list.size()==0){
				return;
			}
			DefaultMutableTreeNode node=null;
			//RoleData.getRoleData().getPrivateData().getTaskComplete()  111-2-2  第一个setid, 第二个 领取次数, 第三个 完成次数
			Integer jian=0;
			boolean isChengwei=true;
			for (int i=0;i<list.size();i++){
				JSONObject task = (JSONObject) JSONObject.toJSON(list.get(i));
				String level = task.getString("level");
				String raceName = task.getString("raceName");//种族任务过滤
				int minlvl=0; int maxlvl=200; int turn=0; int maxturn=4; int maxLvl=200;
				if (level!=null&&!level.equals("")) {
					String[] lvls=level.split("\\|");
					String[] vs=lvls[0].split("\\-");
					minlvl=Integer.parseInt(vs[0]);
					maxlvl=Integer.parseInt(vs[1]);
					if (lvls.length>=2) {
						turn=Integer.parseInt(lvls[1]);
					}
					if (lvls.length==3) {
						vs=lvls[2].split("\\-");
						maxturn=Integer.parseInt(vs[0]);
						maxLvl=Integer.parseInt(vs[1]);
					}
				}
				if ((grade<minlvl||grade>maxlvl)||
						(manturn<turn)||
						(manturn>maxturn||(manturn==maxturn&&grade>maxLvl)) ) {
					jian++;
					continue;
				}

				if(TimerUtil.isTime(task.getString("openTime"))){
					jian++;
					continue;
				}
				//种族任务过滤
				if(StringUtils.isNotEmpty(raceName)&&!raceName.equals(loginResult.getRace_name())){
					jian++;
					continue;
				}
				TaskData taskData = UserMessUntil.getTaskData(task.getInteger("taskID"));
				boolean isXie=true;
				boolean isadd=true;//未领取任务指引
//				Task tmpTask = Hero.getHero().getTaskId(taskData.getTaskID());
//				if (null != tmpTask) {
//					taskData = tmpTask.getTaskData();
//				} else {
				Task taskSet = Hero.getHero().getTaskSet(taskData.getTaskSetID());
					if (taskSet != null) {
						isadd=false;//未领取任务指引
						if (taskData.getTaskSetID() == 1321) {
							if(isChengwei){
								isChengwei=false;
								taskData = taskSet.getTaskData();
								//称谓剧情过滤
								isXie = isaBoolean(loginResult, taskData, isXie);
							}else{
								isXie=false;
							}
						}else if(taskData.getTaskSetID()!=1321){
							taskData = taskSet.getTaskData();
						}
					}else{
						if (taskData.getTaskSetID() == 1321) {
							isXie = isaBoolean(loginResult, taskData, isXie);
						}
					}
//				}
				taskData.setClassify(task.getString("classify"));
				taskData.setIsZhiyin(task.getInteger("isZhiyin"));//未领取任务指引
				//排除满次数的任务
				String taskComplete = RoleData.getRoleData().getPrivateData().getTaskComplete();

				if(StringUtils.isNotEmpty(taskComplete)) {
					String[] vs = taskComplete.split("\\|");
					String qz = taskData.getTaskSetID() + "-";
					for (int j = 0; j < vs.length; j++) {
						if (vs[j].startsWith(qz)) {
							String[] ts = vs[j].split("-");
							Integer tasksetid = Integer.parseInt(ts[0]);//setid
							Integer rnum = Integer.parseInt(ts[1]);//领取次数
							Integer cnum = Integer.parseInt(ts[2]);//完成次数
							TaskSet taskSet1 = UserMessUntil.getTaskSet(tasksetid);
							int sumreceive = taskSet1.getSumreceive();//最大领取次数
							int sumlimit = taskSet1.getSumlimit();//最大完成次数
							if ((sumlimit != 0 && cnum >= sumlimit) || (sumreceive != 0 && rnum > sumreceive)) {
								//不展示此任务
								isXie = false;
							}
						}
					}
				}

				if(!isXie)jian++;
				if (node == null) {
					node = new DefaultMutableTreeNode();
				}

				if(isXie){
					//未领取任务指引
					if(taskData.getIsZhiyin()==1&&isadd){
						notLintaskData.add(taskShow1(Hero.getHero().getTaskId(taskData.getTaskID()),taskData));
					}
					node.add(new DefaultMutableTreeNode(taskData));
				}
			}
			if(list.size()-jian>0&&node!=null){
				node.setUserObject(x+"("+(list.size()-jian)+")");
			}
			if (node!=null&&node.getUserObject()!=null&&isShow) {//未领取任务指引
				top.add(node);
			}
		});


//		for (int i = 0; i < typeList.size(); i++) {
//			String taskType=typeList.get(i);
//			DefaultMutableTreeNode node=null;
//			for (int j = setList.size()-1;j>=0;j--) {
//				TaskSet taskSet=UserMessUntil.getTaskSet(setList.get(j));
//				if (taskSet.getTaskType().equals(taskType)) {
//					setList.remove(j);
//					Task task=Hero.getHero().getTaskSet(taskSet.getTaskSetID());
//					if (task!=null) {
//						if (node == null) {
//							node = new DefaultMutableTreeNode(taskType+"(1)");
//						}
//						DefaultMutableTreeNode treeNode=new DefaultMutableTreeNode(task.getTaskData());
//						node.add(treeNode);
//					}
//				}
//			}
//			if (node!=null) {
//				top.add(node);
//			}
//		}
		DefaultTreeModel treeModel = (DefaultTreeModel)jTree.getModel();
		treeModel.reload();
		//未领取任务指引
		if(notLintaskData.size()>0&& FightingMixDeal.State == HandleState.USUAL){
			ZhuFrame.getZhuJpanel().getTaskGuideView().setVisible(true);
			ZhuFrame.getZhuJpanel().getTaskGuideView().setV(true);
		}

	}
	private static boolean isaBoolean(LoginResult loginResult, TaskData taskData, boolean isXie) {
		if(taskData.getTaskSetID()==1321){
			Integer titlePlot = loginResult.getTitlePlot();
			if(titlePlot.compareTo(0)==0&&!taskData.getTaskName().contains("一称")){
				isXie = false;
			}else if(titlePlot.compareTo(1)==0&&!taskData.getTaskName().contains("二称")){
				isXie = false;
			}else if(titlePlot.compareTo(2)==0&&!taskData.getTaskName().contains("三称")){
				isXie = false;
			}else if(titlePlot.compareTo(3)==0&&!taskData.getTaskName().contains("四称")){
				isXie = false;
			}else if(titlePlot.compareTo(4)==0&&!taskData.getTaskName().contains("五称")){
				isXie = false;
			}else if(titlePlot.compareTo(5)==0&&!taskData.getTaskName().contains("六称")){
				isXie = false;
			}else if(titlePlot.compareTo(6)==0&&!taskData.getTaskName().contains("七称")){
				isXie = false;
			}else if(titlePlot.compareTo(7)==0&&!taskData.getTaskName().contains("八称")){
				isXie = false;
			}else if(titlePlot.compareTo(8)==0&&!taskData.getTaskName().contains("九称")){
				isXie = false;
			}else if(titlePlot.compareTo(9)==0&&!taskData.getTaskName().contains("十称")){
				isXie = false;
			}else if(titlePlot.compareTo(10)==0){
				isXie = false;
			}
		}
		return isXie;
	}

	/**切换显示内容*/
	public void taskMsg(TaskData taskData){
		if (taskId==taskData.getTaskID()) {
			return;
		}
		Task task = Hero.getHero().getTaskId(taskData.getTaskID());
		taskShow(task, taskData);
	}
	/**取消任务*/
	public void removeTask(){
		Task task=Hero.getHero().getTaskId(taskId);
		if (task==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("选择要取消的任务");
			return;
		}
		//上线新手任务
		if (task.getTaskData().getTaskSetID()==113) {
			ZhuFrame.getZhuJpanel().addPrompt2("新手任务不能取消!");
			return;
		}
		if (Util.getTime()<TaskMixDeal.time+60000) {
			ZhuFrame.getZhuJpanel().addPrompt2("你需要等待1分钟才能再一次取消任务");
			return;
		}
		TaskMixDeal.time=Util.getTime();
		String mes = Agreement.getAgreement().TaskNAgreement("E"+task.getTaskId());
		SendMessageUntil.toServer(mes);
	}
	public void taskShow(Task task,TaskData taskData){
        if (taskData==null) {
			this.taskId=0;
			label.setTextSize("",287);
			return;
		}
		this.taskId=taskData.getTaskID();
		StringBuffer buffer=new StringBuffer();
		buffer.delete(0,buffer.length());
		if (task!=null) {
			if (taskData.getTaskText()!=null) {
				buffer.append("#Y任务目的:#r#W");
				String text=taskData.getTaskText();
				int value1=-1;
				int value2=-1;
				int size=0;
				do {
					value1=text.indexOf("{");
					if (value1!=-1) {
						value2=text.indexOf("}");
					}
					if (value1==-1||value2==-1) {
						buffer.append(text);
					}else {
						buffer.append(text.substring(0, value1));
						String type=text.substring(value1+1, value2);
						if (type.startsWith("目标")) {
							if (size<task.getProgress().size()) {
								TaskProgress progress=task.getProgress().get(size);
								if (progress.getType()==0||progress.getType()==1||progress.getType()==2||progress.getType()==3) {
									if (progress.getMap()==0) {
									    buffer.append(progress.getDName());
								    }else {
								    	Coordinates coordinates=new Coordinates(progress.getMap(),progress.getX(),progress.getY());										
								    	InputBean inputBean=new InputBean(null,progress.getType()+20,new BigDecimal(progress.getDId()),progress.getDName(),"G",coordinates);
										if (progress.getType()==1||progress.getType()==2) {
											buffer.append("#G");
											buffer.append(UserMessUntil.getAllmapbean().getAllMap().get(progress.getMap()+"").getMapname());
											buffer.append("#W击杀");
										}
										buffer.append("#V");
										buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
										buffer.append("#L");
										buffer.append("(");
										buffer.append(progress.getX()/20);
										buffer.append(",");
										buffer.append(progress.getY()/20);
										buffer.append(")");
								    }	
								}else if (progress.getType()==4) {
								    //称谓剧情
								    buffer.append(UserMessUntil.getAllmapbean().getAllMap().get(progress.getMap()+"").getMapname());
									buffer.append("给予");
									if (progress.getMap()==0) {
									    buffer.append(progress.getGName());
								    }else {
								    	Coordinates coordinates=new Coordinates(progress.getMap(),progress.getX(),progress.getY());										
								    	InputBean inputBean=new InputBean(null,progress.getType()+20,new BigDecimal(progress.getGId()),progress.getGName(),"G",coordinates);
										buffer.append("#V");
										buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
										buffer.append("#L");
										buffer.append("(");
										buffer.append(progress.getX()/20);
										buffer.append(",");
										buffer.append(progress.getY()/20);
										buffer.append(")");
								    }
								}else if (progress.getType()==5) {
									buffer.append("护送");
									buffer.append(progress.getDName());
									buffer.append("到");
									if (progress.getMap()==0) {
									    buffer.append(progress.getGName());
								    }else {
								    	Coordinates coordinates=new Coordinates(progress.getMap(),progress.getX(),progress.getY());										
								    	InputBean inputBean=new InputBean(null,progress.getType()+20,new BigDecimal(progress.getGId()),progress.getGName(),"G",coordinates);
										buffer.append("#V");
										buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
										buffer.append("#L");
										buffer.append("(");
										buffer.append(progress.getX()/20);
										buffer.append(",");
										buffer.append(progress.getY()/20);
										buffer.append(")");
								    }
								}
							}
							size++;
						}else if (type.startsWith("位置")) {
							String[] vs=type.split("-");
							Coordinates coordinates=new Coordinates(Integer.parseInt(vs[1]), Integer.parseInt(vs[2]), Integer.parseInt(vs[3]));
							InputBean inputBean=new InputBean(null,10,null,vs[1].substring(2),"G",coordinates);
							buffer.append("#V");
							buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
							buffer.append("#L");
							buffer.append("(");
							buffer.append(coordinates.getX()/20);
							buffer.append(",");
							buffer.append(coordinates.getY()/20);
							buffer.append(")");
						}
						text=text.substring(value2+1);
					}
				} while (value1!=-1&&value2!=-1);
			}
			if (task.getProgress().size()!=0) {
				if (buffer.length()!=0) {
					buffer.append("#r #r");
				}
				buffer.append("#Y任务状态:");
				for (int i = 0; i < task.getProgress().size(); i++) {
					TaskProgress progress=task.getProgress().get(i);
					buffer.append("#r#W");
					buffer.append(progress.getDName());
					buffer.append(":#G");
					buffer.append(progress.getSum());
					buffer.append("/");
					buffer.append(progress.getMax());
				}
			}
			TaskSet taskSet=UserMessUntil.getTaskSet(taskData.getTaskSetID());
			if (taskSet.getTaskMsg()!=null) {
				if (buffer.length()!=0) {
					buffer.append("#r #r");
				}
				buffer.append("#Y任务提示:#r#W");
				buffer.append(taskSet.getTaskMsg());
			}
		}else {
			//todo 组装任务指引数据
			ConcurrentHashMap<String, List<TaskGuide>> allTaskGuide = UserMessUntil.getAllTaskGuide();
			if (allTaskGuide.isEmpty()) {
				return;
			}
			List<TaskGuide> list = allTaskGuide.get(taskData.getClassify());
			JSONObject taskGuide = null;
			for (int i = 0; i < list.size(); i++) {
				taskGuide = (JSONObject) JSONObject.toJSON(list.get(i));
				if (taskData.getTaskID() == taskGuide.getInteger("taskID")) {
					break;
				}
			}
			if (null == taskGuide) {
				return;
			}
			String name = taskGuide.getString("targetName");
			String x = taskGuide.getString("x");
			String y = taskGuide.getString("y");
			String mapId = taskGuide.getString("mapID");
			String text = taskGuide.getString("text");
			if (text != null) {
				buffer.append("#Y任务目的:#r#W");
				int value1 = -1;
				int value2 = -1;
				do {
					value1 = text.indexOf("{");
					if (value1 != -1) {
						value2 = text.indexOf("}");
					}
					if (value1 == -1 || value2 == -1) {
						buffer.append(text);
					} else {
						buffer.append(text.substring(0, value1));
						String type = text.substring(value1 + 1, value2);
						if (type.startsWith("目标")) {
							Coordinates coordinates = new Coordinates(Integer.valueOf(mapId), Integer.valueOf(x), Integer.valueOf(y));
							InputBean inputBean = new InputBean(null, 22, new BigDecimal(taskGuide.get("npcID") + ""), name, "G", coordinates);
							buffer.append("#V");
							buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
							buffer.append("#L");
							buffer.append("(");
							buffer.append(Integer.valueOf(x) / 20);
							buffer.append(",");
							buffer.append(Integer.valueOf(y) / 20);
							buffer.append(")");
						}
						text = text.substring(value2 + 1);
					}
				} while (value1 != -1 && value2 != -1);
			}
		}
		label.setTextSize(buffer.toString(),287);
	}

	//未领取任务指引
	public Task taskShow1(Task task,TaskData taskData){
		StringBuffer buffer=new StringBuffer();
		buffer.delete(0,buffer.length());
		if (task!=null) {
			if (taskData.getTaskText()!=null) {
				buffer.append("#Y任务目的:#r#W");
				String text=taskData.getTaskText();
				int value1=-1;
				int value2=-1;
				int size=0;
				do {
					value1=text.indexOf("{");
					if (value1!=-1) {
						value2=text.indexOf("}");
					}
					if (value1==-1||value2==-1) {
						buffer.append(text);
					}else {
						buffer.append(text.substring(0, value1));
						String type=text.substring(value1+1, value2);
						if (type.startsWith("目标")) {
							if (size<task.getProgress().size()) {
								TaskProgress progress=task.getProgress().get(size);
								if (progress.getType()==0||progress.getType()==1||progress.getType()==2||progress.getType()==3) {
									if (progress.getMap()==0) {
										buffer.append(progress.getDName());
									}else {
										Coordinates coordinates=new Coordinates(progress.getMap(),progress.getX(),progress.getY());
										InputBean inputBean=new InputBean(null,progress.getType()+20,new BigDecimal(progress.getDId()),progress.getDName(),"G",coordinates);
										if (progress.getType()==1||progress.getType()==2) {
											buffer.append("#G");
											buffer.append(UserMessUntil.getAllmapbean().getAllMap().get(progress.getMap()+"").getMapname());
											buffer.append("#W击杀");
										}
										buffer.append("#V");
										buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
										buffer.append("#L");
										buffer.append("(");
										buffer.append(progress.getX()/20);
										buffer.append(",");
										buffer.append(progress.getY()/20);
										buffer.append(")");
									}
								}else if (progress.getType()==4) {
									//称谓剧情
									buffer.append(UserMessUntil.getAllmapbean().getAllMap().get(progress.getMap()+"").getMapname());
									buffer.append("给予");
									if (progress.getMap()==0) {
										buffer.append(progress.getGName());
									}else {
										Coordinates coordinates=new Coordinates(progress.getMap(),progress.getX(),progress.getY());
										InputBean inputBean=new InputBean(null,progress.getType()+20,new BigDecimal(progress.getGId()),progress.getGName(),"G",coordinates);
										buffer.append("#V");
										buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
										buffer.append("#L");
										buffer.append("(");
										buffer.append(progress.getX()/20);
										buffer.append(",");
										buffer.append(progress.getY()/20);
										buffer.append(")");
									}
								}else if (progress.getType()==5) {
									buffer.append("护送");
									buffer.append(progress.getDName());
									buffer.append("到");
									if (progress.getMap()==0) {
										buffer.append(progress.getGName());
									}else {
										Coordinates coordinates=new Coordinates(progress.getMap(),progress.getX(),progress.getY());
										InputBean inputBean=new InputBean(null,progress.getType()+20,new BigDecimal(progress.getGId()),progress.getGName(),"G",coordinates);
										buffer.append("#V");
										buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
										buffer.append("#L");
										buffer.append("(");
										buffer.append(progress.getX()/20);
										buffer.append(",");
										buffer.append(progress.getY()/20);
										buffer.append(")");
									}
								}
							}
							size++;
						}else if (type.startsWith("位置")) {
							String[] vs=type.split("-");
							Coordinates coordinates=new Coordinates(Integer.parseInt(vs[1]), Integer.parseInt(vs[2]), Integer.parseInt(vs[3]));
							InputBean inputBean=new InputBean(null,10,null,vs[1].substring(2),"G",coordinates);
							buffer.append("#V");
							buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
							buffer.append("#L");
							buffer.append("(");
							buffer.append(coordinates.getX()/20);
							buffer.append(",");
							buffer.append(coordinates.getY()/20);
							buffer.append(")");
						}
						text=text.substring(value2+1);
					}
				} while (value1!=-1&&value2!=-1);
			}
			if (task.getProgress().size()!=0) {
				if (buffer.length()!=0) {
					buffer.append("#r #r");
				}
				buffer.append("#Y任务状态:");
				for (int i = 0; i < task.getProgress().size(); i++) {
					TaskProgress progress=task.getProgress().get(i);
					buffer.append("#r#W");
					buffer.append(progress.getDName());
					buffer.append(":#G");
					buffer.append(progress.getSum());
					buffer.append("/");
					buffer.append(progress.getMax());
				}
			}
			TaskSet taskSet=UserMessUntil.getTaskSet(taskData.getTaskSetID());
			if (taskSet.getTaskMsg()!=null) {
				if (buffer.length()!=0) {
					buffer.append("#r #r");
				}
				buffer.append("#Y任务提示:#r#W");
				buffer.append(taskSet.getTaskMsg());
			}
		}else {
			//todo 组装任务指引数据
			ConcurrentHashMap<String, List<TaskGuide>> allTaskGuide = UserMessUntil.getAllTaskGuide();
			if (allTaskGuide.isEmpty()) {
				return null;
			}
			List<TaskGuide> list = allTaskGuide.get(taskData.getClassify());
			JSONObject taskGuide = null;
			for (int i = 0; i < list.size(); i++) {
				taskGuide = (JSONObject) JSONObject.toJSON(list.get(i));
				if (taskData.getTaskID() == taskGuide.getInteger("taskID")) {
					break;
				}
			}
			if (null == taskGuide) {
				return null;
			}
			String name = taskGuide.getString("targetName");
			String x = taskGuide.getString("x");
			String y = taskGuide.getString("y");
			String mapId = taskGuide.getString("mapID");
			String text = taskGuide.getString("text");
			if (text != null) {
				buffer.append("#Y"+taskGuide.getString("taskName")+":#r#W");
				int value1 = -1;
				int value2 = -1;
				do {
					value1 = text.indexOf("{");
					if (value1 != -1) {
						value2 = text.indexOf("}");
					}
					if (value1 == -1 || value2 == -1) {
						buffer.append(text);
					} else {
						buffer.append(text.substring(0, value1));
						String type = text.substring(value1 + 1, value2);
						if (type.startsWith("目标")) {
							Coordinates coordinates = new Coordinates(Integer.valueOf(mapId), Integer.valueOf(x), Integer.valueOf(y));
							InputBean inputBean = new InputBean(null, 22, new BigDecimal(taskGuide.get("npcID") + ""), name, "G", coordinates);
							buffer.append("#V");
							buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
							buffer.append("#L");
							buffer.append("(");
							buffer.append(Integer.valueOf(x) / 20);
							buffer.append(",");
							buffer.append(Integer.valueOf(y) / 20);
							buffer.append(")");
						}
						text = text.substring(value2 + 1);
					}
				} while (value1 != -1 && value2 != -1);
			}
		}
		Task task1 = new Task(taskData.getTaskID(),1);
		RichLabel label =new RichLabel();
		label.setTextSize(buffer.toString(),165);
		task1.setRichLabel(label);
		return task1;
	}
	public int getTaskId() {
		return taskId;
	}

	public JScrollPane getjScrollPane() {
		return jScrollPane;
	}

	public void setjScrollPane(JScrollPane jScrollPane) {
		this.jScrollPane = jScrollPane;
	}

	public JScrollPane getjScrollPane2() {
		return jScrollPane2;
	}

	public void setjScrollPane2(JScrollPane jScrollPane2) {
		this.jScrollPane2 = jScrollPane2;
	}

	public JTree getjTree() {
		return jTree;
	}

	public void setjTree(JTree jTree) {
		this.jTree = jTree;
	}

	public DefaultMutableTreeNode getTop() {
		return top;
	}

	public void setTop(DefaultMutableTreeNode top) {
		this.top = top;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public RichLabel getLabel() {
		return label;
	}

	public void setLabel(RichLabel label) {
		this.label = label;
	}

	public JpanelOnJalbelBtn getBtnQX() {
		return btnQX;
	}

	public void setBtnQX(JpanelOnJalbelBtn btnQX) {
		this.btnQX = btnQX;
	}

	public InputBean getInputBean() {
		return inputBean;
	}

	public void setInputBean(InputBean inputBean) {
		this.inputBean = inputBean;
	}

	public FormsOnOffBtn getOffBtn() {
		return offBtn;
	}

	public void setOffBtn(FormsOnOffBtn offBtn) {
		this.offBtn = offBtn;
	}

	public ImageIcon getIcon() {
		return icon;
	}

	public void setIcon(ImageIcon icon) {
		this.icon = icon;
	}

	public List<Integer> getSetList() {
		return setList;
	}

	public void setSetList(List<Integer> setList) {
		this.setList = setList;
	}

	public List<Task> getNotLintaskData() {
		return notLintaskData;
	}

	public void setNotLintaskData(List<Task> notLintaskData) {
		this.notLintaskData = notLintaskData;
	}
}
