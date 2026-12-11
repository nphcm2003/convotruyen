package com.hz.core;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.net.Message;
import com.hz.string.PowerString;

/* JADX INFO: loaded from: classes2.dex */
public class WarCommand {
    public static final byte BUILD_BUFF_ID_ALL = 100;
    public static final byte BUILD_BUFF_ID_DOWN_TOWER = 6;
    public static final byte BUILD_BUFF_ID_DOWN_WALL = 3;
    public static final byte BUILD_BUFF_ID_MIDDLE_TOWER = 5;
    public static final byte BUILD_BUFF_ID_NULL = 0;
    public static final byte BUILD_BUFF_ID_PALACE = 1;
    public static final byte BUILD_BUFF_ID_UP_TOWER = 4;
    public static final byte BUILD_BUFF_ID_UP_WALL = 2;
    private byte buildPower;
    private short buildPowerValue;
    public short did;
    private short enemypower1;
    private short enemypower2;
    private short enemypowervalue1;
    private short enemypowervalue2;
    private String info;
    private byte level;
    private String name;
    private short power1;
    private short power2;
    private short powervalue1;
    private short powervalue2;
    private int reqArmy;
    private byte reqArmyRate;
    private byte reqBook;
    private byte reqCamp;
    private byte round;

    public static final String getBuildPowerDesc(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (i2 > 0) {
            stringBuffer.append(GameText.STR_RECOVER);
        } else {
            stringBuffer.append(GameText.STR_REDUCE);
        }
        if (i != 100) {
            switch (i) {
                case 1:
                    stringBuffer.append(GameText.STR_COUNTRY_PALACE);
                    break;
                case 2:
                    stringBuffer.append(GameText.STR_COUNTRY_UP_WALL);
                    break;
                case 3:
                    stringBuffer.append(GameText.STR_COUNTRY_DOWN_WALL);
                    break;
                case 4:
                    stringBuffer.append(GameText.STR_COUNTRY_UP_TOWER);
                    break;
                case 5:
                    stringBuffer.append(GameText.STR_COUNTRY_MIDDLE_TOWER);
                    break;
                case 6:
                    stringBuffer.append(GameText.STR_COUNTRY_DOWN_TOWER);
                    break;
            }
        } else {
            stringBuffer.append(GameText.STR_ALL_BUILD);
        }
        stringBuffer.append(Utilities.manageString(GameText.STR_WAR_COMMAND_DUR, i2 + ""));
        return PowerString.makeColorString(stringBuffer.toString(), i2 > 0 ? 65280 : 16711680);
    }

    public static WarCommand formBytes(Message message) {
        WarCommand warCommand = new WarCommand();
        warCommand.did = message.getShort();
        warCommand.name = message.getString();
        warCommand.info = message.getString();
        warCommand.level = message.getByte();
        warCommand.reqCamp = message.getByte();
        warCommand.reqBook = message.getByte();
        warCommand.reqArmy = message.getInt();
        warCommand.round = message.getByte();
        warCommand.power1 = (short) (message.getByte() & 65535);
        warCommand.powervalue1 = message.getShort();
        warCommand.power2 = (short) (message.getByte() & 65535);
        warCommand.powervalue2 = message.getShort();
        warCommand.buildPower = message.getByte();
        warCommand.buildPowerValue = message.getShort();
        warCommand.enemypower1 = (short) (message.getByte() & 65535);
        warCommand.enemypowervalue1 = message.getShort();
        warCommand.enemypower2 = (short) (message.getByte() & 65535);
        warCommand.enemypowervalue2 = message.getShort();
        warCommand.reqArmyRate = message.getByte();
        return warCommand;
    }

    public String getNameInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_WAR_COMMAND_LEVEL_INFO, new String[]{this.name, ((int) this.level) + ""}), 16776960));
        return stringBuffer.toString();
    }

    public String getInfo() {
        String string;
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = new StringBuilder();
        String str2 = this.name;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) this.level);
        String str3 = "";
        sb2.append("");
        sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_WAR_COMMAND_LEVEL_INFO, new String[]{str2, sb2.toString()}), 16776960));
        sb.append("\n");
        stringBuffer.append(sb.toString());
        if (this.round > 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WAR_COMMAND_GET_INFO_ROUND, ((int) this.round) + "\n"));
        }
        if (this.reqCamp > 0) {
            StringBuilder sb3 = new StringBuilder("");
            sb3.append(Utilities.manageString(GameText.STR_WAR_COMMAND_INFO_REQ_CAMP, ((int) this.reqCamp) + ""));
            sb3.append("  ");
            string = sb3.toString();
        } else {
            string = "";
        }
        if (this.reqBook > 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string);
            sb4.append(Utilities.manageString(GameText.STR_WAR_COMMAND_INFO_REQ_BOOK, ((int) this.reqBook) + "  "));
            string = sb4.toString();
        }
        if (this.reqArmy > 0) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string);
            sb5.append(Utilities.manageString(GameText.STR_WAR_COMMAND_INFO_REQ_ARMY, this.reqArmy + "  "));
            string = sb5.toString();
        } else if (this.reqArmyRate > 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(Utilities.manageString(GameText.STR_WAR_COMMAND_INFO_REQ_ARMY_RT, new String[]{getReqArmyRateValue() + "", ((int) this.reqArmyRate) + ""}));
            sb6.append("  ");
            string = sb6.toString();
        }
        if (!Tool.isNullText(string)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_NEED, string + "\n"));
        }
        if (this.power1 == 0 || this.powervalue1 == 0) {
            str = "";
        } else {
            str = "" + PowerString.makeColorString(Define.getPowerDesc(this.power1, this.powervalue1), 65280) + "  ";
        }
        if (this.power2 != 0 && this.powervalue2 != 0) {
            str = str + PowerString.makeColorString(Define.getPowerDesc(this.power2, this.powervalue2), 65280) + "  ";
        }
        if (!Tool.isNullText(str)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WARBUILD_TO_OUR_ARMY_EFF, str + "\n"));
        }
        if (this.buildPower != 0 && this.buildPowerValue != 0) {
            stringBuffer.append(getBuildPowerDesc(this.buildPower, this.buildPowerValue) + "\n");
        }
        if (this.enemypower1 != 0 && this.enemypowervalue1 != 0) {
            str3 = "" + PowerString.makeColorString(Define.getPowerDesc(this.enemypower1, this.enemypowervalue1), 16711680) + "  ";
        }
        if (this.enemypower2 != 0 && this.enemypowervalue2 != 0) {
            str3 = str3 + PowerString.makeColorString(Define.getPowerDesc(this.enemypower2, this.enemypowervalue2), 16711680) + "  ";
        }
        if (!Tool.isNullText(str3)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WARBUILD_TO_OTHER_ARMY_EFF, str3 + "\n"));
        }
        if (!Tool.isNullText(this.info)) {
            stringBuffer.append(Utilities.manageString("Miêu tả: %U", this.info + "\n"));
        }
        return stringBuffer.toString();
    }

    public int getReqArmyRateValue() {
        if (GameCanvas.countryWar == null) {
            return 0;
        }
        return (GameCanvas.countryWar.strengthMax * this.reqArmyRate) / 100;
    }

    public boolean isCanUse(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            stringBuffer = new StringBuffer();
        }
        CountryWar countryWar = GameCanvas.countryWar;
        if (countryWar == null) {
            return false;
        }
        if (countryWar.armyLevel < this.reqCamp) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WAR_COMMAND_CAN_REQ_CAMP, (this.reqCamp - countryWar.armyLevel) + ""));
            return false;
        }
        if (countryWar.bookNum < this.reqBook) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WAR_COMMAND_CAN_REQ_BOOK, (this.reqBook - countryWar.bookNum) + ""));
            return false;
        }
        if (countryWar.strength < this.reqArmy) {
            stringBuffer.append(Utilities.manageString(GameText.STR_WAR_COMMAND_CAN_REQ_ARMY, (this.reqArmy - countryWar.strength) + ""));
            return false;
        }
        int i = (countryWar.strengthMax * this.reqArmyRate) / 100;
        if (countryWar.strength >= i) {
            return true;
        }
        stringBuffer.append(Utilities.manageString(GameText.STR_WAR_COMMAND_CAN_REQ_ARMY, (i - countryWar.strength) + ""));
        return false;
    }
}
