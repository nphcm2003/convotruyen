package com.hz.core;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.net.Message;
import com.hz.string.PowerString;

/* JADX INFO: loaded from: classes2.dex */
public class WarBuild {
    public byte armyNum;
    public short buildHP;
    public final short buildHPMax;
    public String buildInfo;
    public byte buildLevel;
    public String buildName;
    public byte buildPos;
    public short enemyPower1;
    public short enemyPower2;
    public short enemyPowerValue1;
    public short enemyPowerValue2;
    public WarBuild nextWarBuild;
    public byte playerNum;
    public short power1;
    public short power2;
    public short powerValue1;
    public short powerValue2;
    public int reqArmyValue;
    public byte reqBookNum;
    public byte reqCampLevel;
    public int reqIron;
    public int reqLand;
    public int reqMoney1;
    public int reqMoney3;
    public int reqProsperity;
    public int reqStone;
    public int reqWood;

    public void exeDeductUpdateLevel(Country country) {
    }

    public WarBuild(byte b, short s) {
        this(b, s, s);
    }

    public WarBuild(byte b, short s, short s2) {
        this.buildPos = b;
        this.buildName = CountryWar.getBuildName(b, true);
        this.buildHP = s;
        this.buildHPMax = s2;
    }

    public static WarBuild formBytesToList(Message message, boolean z) {
        if (message == null) {
            return null;
        }
        byte b = message.getByte();
        WarBuild warBuild = new WarBuild(b, message.getByte());
        warBuild.buildName = CountryWar.getBuildName(b, false);
        warBuild.buildLevel = message.getByte();
        warBuild.buildInfo = message.getString();
        warBuild.power1 = (short) (message.getByte() & 65535);
        warBuild.powerValue1 = message.getShort();
        warBuild.power2 = (short) (message.getByte() & 65535);
        warBuild.powerValue2 = message.getShort();
        warBuild.enemyPower1 = (short) (message.getByte() & 65535);
        warBuild.enemyPowerValue1 = message.getShort();
        warBuild.enemyPower2 = (short) (message.getByte() & 65535);
        warBuild.enemyPowerValue2 = message.getShort();
        if (!z) {
            return warBuild;
        }
        warBuild.reqMoney1 = message.getInt();
        warBuild.reqMoney3 = message.getInt();
        warBuild.reqIron = message.getInt();
        warBuild.reqWood = message.getInt();
        warBuild.reqStone = message.getInt();
        warBuild.reqBookNum = message.getByte();
        warBuild.reqArmyValue = message.getInt();
        warBuild.reqProsperity = message.getInt();
        warBuild.reqCampLevel = message.getByte();
        warBuild.reqLand = message.getInt();
        return warBuild;
    }

    public void doUpdateLevel() {
        WarBuild warBuild = this.nextWarBuild;
        if (warBuild == null) {
            return;
        }
        this.buildPos = warBuild.buildPos;
        this.buildHP = warBuild.buildHP;
        this.buildLevel = warBuild.buildLevel;
        this.buildInfo = warBuild.buildInfo;
        this.power1 = warBuild.power1;
        this.powerValue1 = warBuild.powerValue1;
        this.power2 = warBuild.power2;
        this.powerValue2 = warBuild.powerValue2;
        this.enemyPower1 = warBuild.enemyPower1;
        this.enemyPowerValue1 = warBuild.enemyPowerValue1;
        this.enemyPower2 = warBuild.enemyPower2;
        this.enemyPowerValue2 = warBuild.enemyPowerValue2;
        this.nextWarBuild = null;
    }

    public String getBuildName() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.buildName);
        sb.append("(");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) this.buildLevel) + ""));
        sb.append(")");
        return sb.toString();
    }

    public boolean isCanUpdate() {
        return this.nextWarBuild != null;
    }

    public String getArmyBuildInfo(boolean z) {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = new StringBuilder();
        sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_WARBUILD_INFO_DUR, new String[]{getBuildName(), ((int) this.buildHP) + ""}), 16776960));
        sb.append("\n");
        stringBuffer.append(sb.toString());
        if (this.power1 == 0 || this.powerValue1 == 0) {
            str = "";
        } else {
            str = "" + PowerString.makeColorString(Define.getPowerDesc(this.power1, this.powerValue1), 65280) + "  ";
        }
        if (this.power2 != 0 && this.powerValue2 != 0) {
            str = str + PowerString.makeColorString(Define.getPowerDesc(this.power2, this.powerValue2), 65280) + "  ";
        }
        if (!Tool.isNullText(str)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WARBUILD_TO_OUR_EFF, str + "\n"));
        }
        if (this.enemyPower1 == 0 || this.enemyPowerValue1 == 0) {
            str2 = "";
        } else {
            str2 = "" + PowerString.makeColorString(Define.getPowerDesc(this.enemyPower1, this.enemyPowerValue1), 16711680) + "  ";
        }
        if (this.enemyPower2 != 0 && this.enemyPowerValue2 != 0) {
            str2 = str2 + PowerString.makeColorString(Define.getPowerDesc(this.enemyPower2, this.enemyPowerValue2), 16711680) + "  ";
        }
        if (!Tool.isNullText(str2)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WARBUILD_TO_OTHER_EFF, str2 + "\n"));
        }
        if (!Tool.isNullText(this.buildInfo)) {
            stringBuffer.append(Utilities.manageString("Miêu tả: %U", this.buildInfo + "\n"));
        }
        if (!z) {
            return stringBuffer.toString();
        }
        stringBuffer.append(Utilities.manageString(GameText.STR_WARBUILD_INFO_NEED, new String[]{GameText.STR_MONEY1 + this.reqMoney1 + "\nBạc" + this.reqMoney3 + "\n", this.reqIron + "", this.reqWood + "", this.reqStone + "", ((int) this.reqBookNum) + "", this.reqArmyValue + "", this.reqProsperity + "", ((int) this.reqCampLevel) + "", this.reqLand + ""}));
        return stringBuffer.toString();
    }

    public boolean isDestroy() {
        return this.buildHP <= 0;
    }

    public String getHPInfo() {
        if (isDestroy()) {
            return GameText.STR_WARBUILD_DESTROY;
        }
        return ((int) this.buildHP) + "";
    }

    public String getArmyNumInfo() {
        return ((int) this.armyNum) + "/" + ((int) this.playerNum);
    }

    public void clearArmyNum() {
        this.armyNum = (byte) 0;
        this.playerNum = (byte) 0;
    }

    public void setArmyNum(byte b, byte b2) {
        this.armyNum = b;
        this.playerNum = b2;
    }

    public String getInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Utilities.manageString(GameText.STR_WARBUILD_GET_INFO, new String[]{((int) this.buildLevel) + "", ((int) this.buildHP) + "", ((int) this.armyNum) + "", ((int) this.playerNum) + ""}));
        stringBuffer.append(getPowerDesc(GameCanvas.countryWar));
        return stringBuffer.toString();
    }

    public String getPowerDesc(CountryWar countryWar) {
        if (countryWar == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (this.power1 != 0 && this.powerValue1 != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString(Define.getPowerDesc(this.power1, this.powerValue1), this.powerValue1 > 0 ? 65280 : 16711680));
            sb.append("  ");
            stringBuffer.append(sb.toString());
        }
        if (this.power2 != 0 && this.powerValue2 != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PowerString.makeColorString(Define.getPowerDesc(this.power2, this.powerValue2), this.powerValue2 <= 0 ? 16711680 : 65280));
            sb2.append("  ");
            stringBuffer.append(sb2.toString());
        }
        if (Tool.isNullText(stringBuffer.toString())) {
            return "";
        }
        return Utilities.manageString(GameText.STR_WARBUILD_GET_POWER_DESC, new String[]{countryWar.isEnemyBuildPos(this.buildPos) ? GameText.STR_ENEMY : GameText.STR_OUT_SIDE, CountryWar.getBuildName(this.buildPos, false), stringBuffer.toString()});
    }
}
