package org.come.control;

import java.math.BigDecimal;
import java.util.Vector;

import com.tool.role.RoleData;
import org.come.Frame.RankingListJframe;
import org.come.Jpanel.RankingListJpanel;
import org.come.action.FromServerAction;
import org.come.bean.LoginResult;
import org.come.bean.UserRoleArrBean;
import org.come.tianti.LadderJframe;
import org.come.tianti.LadderJpanel;
import org.come.until.AnalysisString;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;
import org.come.until.Music;

import com.tool.image.ImageMixDeal;

public class RankingListControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// 依据协议头进行划分方法
		// String mesProcess[]=mes.split("//");
		switch (type) {
		case "pankinglist":
			accessPankingList(mes);
			break;
		}
	}

	/**
	 * 获取排行榜信息
	 */
	public void accessPankingList(String mes) {
		// 清除排行榜界面
		RankingListJpanel rankingListJpanel = RankingListJframe.getRankingListJframe().getRankingListJpanel();
		int size = rankingListJpanel.getTableModel().getRowCount();
		for (int j = 0; j < size; j++) {
			rankingListJpanel.getTableModel().removeRow(0);
		}
		UserRoleArrBean listRoleMes = GsonUtil.getGsonUtil().getgson().fromJson(mes, UserRoleArrBean.class);
		if (listRoleMes == null || listRoleMes.getList() == null || listRoleMes.getList().size() == 0) {
			return;
		}
		//天梯
		int index = listRoleMes.getIndex();
		LadderJpanel ladderJpanel = LadderJframe.getLadderJframe().getLadderJpanel();
		if(index == 8){
			ladderJpanel.setLoginResultList(listRoleMes.getList());
//			ladderJpanel.setCurrSeason(listRoleMes.getCurrSeason());
//			ladderJpanel.setSeasonInfo(listRoleMes.getSeasonInfo());
			ladderJpanel.setCurrSeason("当前赛季");
			ladderJpanel.setSeasonInfo("赛季信息");
			return;
		}
		int ranking = 0;
		// 展示排行榜信息
		for (int i = 0; i < listRoleMes.getList().size(); i++) {
			Vector<String> veStrings = new Vector<String>();
			veStrings.add((i + 1) + "");
			veStrings.add(listRoleMes.getList().get(i).getRolename());
			veStrings.add(AnalysisString.lvl(listRoleMes.getList().get(i).getGrade()) + "级");
			if (listRoleMes.getList().get(i).getGold() != null && listRoleMes.getList().get(i).getGold().compareTo(new BigDecimal(0)) > 0) {
				veStrings.add(listRoleMes.getList().get(i).getGold().toString());
			}
			if (listRoleMes.getList().get(i).getBangScore() != null) {
			    if(rankingListJpanel.getListPank().getSelectedIndex() == 6){
                    int intValue = listRoleMes.getList().get(i).getBangScore();
                    int num=0;
                    int lvl=0;
                    if(intValue!=0){
                        num = intValue%6 != 0 ? intValue/6 + 1:intValue/6;
                        lvl = intValue%6 == 0 ? 6 : intValue%6;
                    }
                    veStrings.add(num+"层"+lvl+"关");
                }else{
                    veStrings.add(listRoleMes.getList().get(i).getBangScore() + "");
                }
			}
			if (listRoleMes.getList().get(i).getHjmax() != null) {
			    if(rankingListJpanel.getListPank().getSelectedIndex() == 6){
                    int intValue = listRoleMes.getList().get(i).getHjmax();
                    int num=0;
                    int lvl=0;
                    if(intValue!=0){
                        num = intValue%6 != 0 ? intValue/6 + 1:intValue/6;
                        lvl = intValue%6 == 0 ? 6 : intValue%6;
                    }
                    veStrings.add(num+"层"+lvl+"关");
                }
//                else{
//                    veStrings.add(listRoleMes.getList().get(i).getHjmax() + "");
//                }
			}
			if (listRoleMes.getList().get(i).getPkrecord() != null) {
                BigDecimal pkrecord = listRoleMes.getList().get(i).getPkrecord();
                String pk = rankingListJpanel.getPk(pkrecord);
                veStrings.add(pk+listRoleMes.getList().get(i).getPkrecord()+"点");
            }
			//天梯
			if (listRoleMes.getList().get(i).getTtRecord() != null) {
				veStrings.add(ladderJpanel.getTilte(listRoleMes.getList().get(i).getTtRecord().intValue()));
			}
			rankingListJpanel.getTableModel().addRow(veStrings);
			// 判断如果自己有在排行榜中
			if (listRoleMes.getList().get(i).getRolename().equals(ImageMixDeal.userimg.getRoleShow().getRolename())) {
				ranking = i + 1;
			} else {
				rankingListJpanel.getLabtext4().setText((i + 1) + "");
			}
		}
		if (ranking != 0) {// 自己在排行榜中
			rankingListJpanel.getLabtext4().setText(ranking + "");
		} else {// 自己未在排行榜中
			rankingListJpanel.getLabtext4().setText("暂时未能上榜，请继续加油");
		}
		if(!RankingListJframe.getRankingListJframe().isVisible()){
		    FormsManagement.showForm(60);
		}
		// 打开面板
		Music.addyinxiao("开关窗口.mp3");
	}
}
