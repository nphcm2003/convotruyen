package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import java.util.Vector;
import kotlinx.serialization.json.internal.JsonReaderKt;

/* JADX INFO: loaded from: classes2.dex */
public class WarArmy {
    public static final byte STATUS_IS_DEL = 1;
    public static final byte STATUS_IS_REMOVE = 2;
    public byte armyPlayerNum;
    public byte armyStatus;
    public byte buildPos;
    public Model leader;
    public Vector modelList;

    public int getLeaderID() {
        Model model = this.leader;
        if (model == null) {
            return -1;
        }
        return model.getId();
    }

    public boolean isStatus(int i) {
        return Tool.isBit(i, this.armyStatus);
    }

    public void setStatus(int i, boolean z) {
        this.armyStatus = (byte) Tool.setBit(z, i, this.armyStatus);
    }

    public static WarArmy fromBytes(Message message) {
        WarArmy warArmy = new WarArmy();
        warArmy.modelList = new Vector();
        byte b = message.getByte();
        warArmy.buildPos = message.getByte();
        for (int i = 0; i < b; i++) {
            Player player = new Player();
            player.setId(message.getInt());
            player.setName(message.getString());
            player.setLevel(message.getByte());
            player.setJob(message.getByte());
            player.setIcon1(message.getLong());
            player.setIcon2(message.getLong());
            player.setIcon3(message.getLong());
            player.hp = message.getInt();
            player.hpMax = message.getInt();
            warArmy.modelList.addElement(player);
        }
        return warArmy;
    }

    public void refreshSprite() {
        Vector vector = this.modelList;
        if (vector == null || vector.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.modelList.size(); i++) {
            Model model = (Model) this.modelList.elementAt(i);
            if (model != null && model.getPlayerSprite() == null) {
                model.setPlayerSprite(model.createSprite(false));
            }
        }
    }

    public Model[] getModelArray() {
        Model[] modelArr = new Model[this.modelList.size()];
        for (int i = 0; i < this.modelList.size(); i++) {
            modelArr[i] = (Model) this.modelList.elementAt(i);
        }
        return modelArr;
    }

    public boolean isMyArmy() {
        Vector vector = this.modelList;
        if (vector != null && !vector.isEmpty()) {
            for (int i = 0; i < this.modelList.size(); i++) {
                Model model = (Model) this.modelList.elementAt(i);
                if (model != null && model.getId() == GameWorld.getPlayerID()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getArmyID() {
        Vector vector = this.modelList;
        if (vector != null && !vector.isEmpty()) {
            for (int i = 0; i < this.modelList.size(); i++) {
                Model model = (Model) this.modelList.elementAt(i);
                if (model != null) {
                    return model.getId();
                }
            }
        }
        return -1;
    }

    public Model getLeader() {
        Vector vector = this.modelList;
        if (vector == null || vector.isEmpty()) {
            return null;
        }
        return (Model) this.modelList.elementAt(0);
    }

    public String getLeaderName() {
        Model leader = getLeader();
        if (leader != null) {
            return leader.getName();
        }
        return "(Chưa biết)";
    }

    public int getArmyPlayerNum() {
        Vector vector = this.modelList;
        if (vector == null || vector.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.modelList.size(); i2++) {
            if (this.modelList.elementAt(i2) != null) {
                i++;
            }
        }
        return i;
    }

    public Model getModel(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.modelList)) {
            return null;
        }
        return (Model) this.modelList.elementAt(i);
    }

    public String getArmyInfo1() {
        String strManageString = Utilities.manageString(GameText.STR_ESCORT_SIMPLE_DESC, new String[]{getArmyPlayerNum() + "", getLeaderName()});
        if (this.buildPos < 0) {
            return strManageString;
        }
        return "【" + CountryWar.getBuildName(this.buildPos, true) + "】" + strManageString;
    }

    public String getArmyInfo2() {
        String str = "【" + CountryWar.getBuildName(this.buildPos, true) + "】";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        String str2 = ((int) this.armyPlayerNum) + "";
        Model model = this.leader;
        sb.append(Utilities.manageString(GameText.STR_ESCORT_SIMPLE_DESC, new String[]{str2, model != null ? model.getName() : GameText.STR_COUNTRY_WAR_ROUND_NULL}));
        return sb.toString();
    }

    public String getModelInfo(int i) {
        Model model = getModel(i);
        if (model == null) {
            return JsonReaderKt.NULL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(model.getName());
        sb.append(" ");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) model.getLevel()) + ""));
        sb.append(Define.getJobString(model.getJob()));
        return sb.toString();
    }

    public int getModelId(int i) {
        Model model = getModel(i);
        if (model == null) {
            return -1;
        }
        return model.getId();
    }

    public static void getMenuAndEvent(WarArmy warArmy, Vector vector, Vector vector2, int i, boolean z) {
        if (warArmy == null) {
            return;
        }
        boolean zIsOpeArmy = CountryWar.isOpeArmy(GameWorld.myPlayer);
        if (i == 13111) {
            if (zIsOpeArmy) {
                Tool.addChoiceMenu(vector, GameText.getText(154), vector2, UIHandler.EVENT_ALL_WAR_ARMY_REMOVE);
                Tool.addChoiceMenu(vector, GameText.getText(GameText.TI_DELETE_ARMY), vector2, UIHandler.EVENT_ALL_WAR_ARMY_DELETE);
                Tool.addChoiceMenu(vector, GameText.getText(79), vector2, UIHandler.EVENT_ALL_WAR_ARMY_DETAIL);
            } else {
                Tool.addChoiceMenu(vector, null, vector2, -1);
                Tool.addChoiceMenu(vector, GameText.getText(79), vector2, UIHandler.EVENT_ALL_WAR_ARMY_DETAIL);
            }
        } else if (i == 13112) {
            if (zIsOpeArmy) {
                Tool.addChoiceMenu(vector, GameText.getText(155), vector2, UIHandler.EVENT_ALL_WAR_ARMY_INSERT);
                Tool.addChoiceMenu(vector, GameText.getText(GameText.TI_DELETE_ARMY), vector2, UIHandler.EVENT_ALL_WAR_ARMY_DELETE);
                Tool.addChoiceMenu(vector, GameText.getText(79), vector2, UIHandler.EVENT_ALL_WAR_ARMY_DETAIL);
            } else {
                Tool.addChoiceMenu(vector, null, vector2, -1);
                Tool.addChoiceMenu(vector, GameText.getText(79), vector2, UIHandler.EVENT_ALL_WAR_ARMY_DETAIL);
            }
        }
        if (vector == null || !z) {
            return;
        }
        for (int size = vector.size() - 1; size >= 0; size--) {
            if (vector.elementAt(size) == null) {
                vector.removeElementAt(size);
                vector2.removeElementAt(size);
            }
        }
    }
}
