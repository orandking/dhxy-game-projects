package come.tool.FightingEffect;

import come.tool.Fighting.FightingState;
import come.tool.Fighting.StateProgress;

public interface  Effect {
	/**解析行为模式**/
	StateProgress analysisAction(FightingState State,int path);
}
