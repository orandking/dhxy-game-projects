package org.come.mouslisten;

import com.tool.btn.MoBanBtn;
import org.come.Frame.NPCJfram;
import org.come.Frame.TestsmallmapJframe;
import org.come.action.MapAction;
import org.come.entity.Goodstable;
import org.come.worldmap.TestscitymapJframe;

import java.awt.event.MouseEvent;
//小地图
public class SmallMapBtnListener extends MoBanBtn {
    private int caozuo;
    private int type; //1.小地图,2.世界小地图
    private Goodstable goodstable;
    public SmallMapBtnListener(String iconpath, int type, int caozuo, Goodstable goodstable,int type1) {
        super(iconpath, type);
        this.caozuo = caozuo;
        this.type=type1;
        this.goodstable = goodstable;
    }
    @Override
    public void chooseyes() {

    }

    @Override
    public void chooseno() {

    }

    @Override
    public void nochoose(MouseEvent e) {
        if (goodstable!=null&&(goodstable.getType()==2011||goodstable.getType()==2012)) {
            SmallMapBtnListener[] smallMapBtnListener=null;
            if(type==1){
                smallMapBtnListener = TestsmallmapJframe.getTestsmallmapJframe().getTestsmallmapJpanel().getSmallMapBtnListener();
            }else{
                smallMapBtnListener = TestscitymapJframe.getTestscitymapJframe().getTestscitymapJpanel().getSmallMapBtnListener();
            }
            SmallMapBtnListener smallMapBtnListener1 = smallMapBtnListener[caozuo];
            String text = smallMapBtnListener1.getName().split("=")[1];
            String[] split = text.split("\\|");
            String[] split1 = split[1].split(",");
            String[] vs = goodstable.getValue().split("\\|");
            for (int i = 0; i < vs.length; i++) {
                if (vs[i].startsWith("传送")) {
                    vs[i] = vs[i].split("=")[1];
                } else {
                    vs[i] = null;
                }
            }
            NPCJfram.getNpcJfram().getNpcjpanel().setFvalue(vs);
            NPCJfram.getNpcJfram().getNpcjpanel().setGood(goodstable);
            MapAction.npcmenuAction.get("菜单").menuControl(split[0]+"("+split1[0]+","+split1[1]+")");
        }

    }
}
