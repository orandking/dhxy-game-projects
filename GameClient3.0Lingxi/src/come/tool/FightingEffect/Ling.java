package come.tool.FightingEffect;

import com.tool.PanelDisplay.PetPanelShow;
import com.tool.role.RoleData;
import com.tool.role.RoleLingFa;
import com.tool.tcp.GetTcpPath;
import come.tool.Fighting.*;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.entity.RoleSummoning;
import org.come.model.Lingbao;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.Article;
import org.come.until.UserMessUntil;
//灵宝技能修复
public class Ling implements Effect{

	@Override
	public StateProgress analysisAction(FightingState State, int path) {
		// TODO Auto-generated method stub
		FightingManData bb=State.getFightingManData();
		int myman=FightingMixDeal.myman()+10;
		if (bb.getCamp()==FightingMixDeal.camp&&bb.getMan()==myman) {
			Lingbao[] lingBaos = RoleLingFa.getRoleLingFa().getLingBaos();
		}
		for (int i = 0; i < FightingMixDeal.CurrentData.size(); i++) {
			FightingManData data = FightingMixDeal.CurrentData.get(i).getFightingManData();
			if (data.getCamp() == bb.getCamp() && data.getMan() == bb.getMan()) {
				FightingMixDeal.CurrentData.remove(i);
			}
		}
		Fightingimage fightingimage=new Fightingimage(bb,FightingMixDeal.camp);
		FightingMixDeal.CurrentData.add(fightingimage);
		path=FightingMixDeal.CurrentData.size()-1;
		StateProgress progress=EffectType.getProgress(State, path);
		if (State.getStartState().equals("支援")) {
			SkillSpell skillSpell=new SkillSpell();
			skillSpell=new SkillSpell(GetTcpPath.getSkillTcp("1806"),fightingimage.getX(),fightingimage.getY());
			progress.setSpell(skillSpell);
		}
		return progress;
	}

}
