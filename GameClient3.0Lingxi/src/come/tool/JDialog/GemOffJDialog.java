package come.tool.JDialog;

import org.come.entity.Goodstable;

import com.tool.btn.GemMakeBtn;

public class GemOffJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		// TODO Auto-generated method stub
		Goodstable[] goods=(Goodstable[]) object;
		if(tishi){
			GemMakeBtn.GemXXX(false, goods);
		}
	}
}
