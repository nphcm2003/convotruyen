package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class PetComposite {
    public boolean ischoice;
    public byte petbackicon;
    public PetComposite petcomposite;
    public MyPet petcompositepet;
    public byte petgrade;
    public int petid;
    public byte petlevel;
    public String petname;
    public String petneedinfo;
    public int petneedmoney1;
    public int petneedmoney2;
    public int petneedmoney3;
    public byte petneednum;
    public byte petneegrade;
    public short petslotpos;
    public short pettype;
    public Vector vcompositeList;

    public static Vector doGetPetCompositeShopData() {
        Message receiveMsg;
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_ICON2);
        message.putShort(GameWorld.shopID);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Vector vector = new Vector();
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        for (int i = 0; i < b; i++) {
            PetComposite petComposite = new PetComposite();
            petComposite.petcomposite = new PetComposite();
            MyPet myPetFromBytesInfo = MyPet.fromBytesInfo(receiveMsg, GameWorld.myPlayer);
            petComposite.petcompositepet = myPetFromBytesInfo;
            myPetFromBytesInfo.setName(receiveMsg.getString());
            petComposite.petbackicon = receiveMsg.getByte();
            int i2 = receiveMsg.getInt();
            petComposite.petcomposite.vcompositeList = new Vector();
            for (int i3 = 0; i3 < i2; i3++) {
                PetComposite petCompositefrombytes = getPetCompositefrombytes(receiveMsg);
                if (petCompositefrombytes != null) {
                    petComposite.petcomposite.vcompositeList.addElement(petCompositefrombytes);
                }
            }
            vector.addElement(petComposite);
        }
        return vector;
    }

    public static PetComposite getPetCompositefrombytes(Message message) {
        if (message == null) {
            return null;
        }
        PetComposite petComposite = new PetComposite();
        petComposite.petid = message.getInt();
        petComposite.petname = message.getString();
        petComposite.pettype = message.getShort();
        petComposite.petgrade = message.getByte();
        petComposite.petneednum = message.getByte();
        petComposite.petneedmoney1 = message.getInt();
        petComposite.petneedmoney2 = message.getInt();
        petComposite.petneedmoney3 = message.getInt();
        petComposite.petneegrade = message.getByte();
        return petComposite;
    }

    public static void doPetCompositeSelectMenu(UIHandler uIHandler, PetComposite petComposite) {
        Vector vector;
        if (uIHandler == null || petComposite == null || (vector = petComposite.petcomposite.vcompositeList) == null || vector.size() <= 0) {
            return;
        }
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        Tool.addChoiceMenu(vector2, GameText.getText(4), vector3, -1);
        for (int i = 0; i < petComposite.petcomposite.vcompositeList.size(); i++) {
            PetComposite petComposite2 = (PetComposite) petComposite.petcomposite.vcompositeList.elementAt(i);
            if (petComposite2 != null) {
                vector2.addElement(GameText.STR_COMBIN + Define.getGradeString(petComposite2.petgrade, true));
                vector3.addElement(petComposite2);
            }
        }
        UIHandler.createAreaMessageWin(petComposite.getPetCompositeNeedInfo(), Tool.getStringArrayByVector(vector2), vector3, UIAction.getUIActionInstance(), (byte) 55, uIHandler);
    }

    private String getPetCompositeNeedInfo() {
        String strManageString = Utilities.manageString(GameText.STR_PETCOMPOSITE_NEED_INFO, this.petcompositepet.getName());
        for (int i = 0; i < this.petcomposite.vcompositeList.size(); i++) {
            PetComposite petComposite = (PetComposite) this.petcomposite.vcompositeList.elementAt(i);
            if (petComposite != null) {
                strManageString = strManageString + "\n" + petComposite.getPetCompositeInfo();
            }
        }
        return strManageString;
    }

    private String getPetCompositeInfo() {
        String str = "";
        if (GameWorld.myPlayer == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Define.getGradeString(this.petgrade, true));
        sb.append(" : ");
        sb.append(PowerString.makeColorString(this.petname, Define.getGradeColor(this.petneegrade)));
        if (this.petneednum > 0) {
            str = "X" + ((int) this.petneednum);
        }
        sb.append(str);
        String string = sb.toString();
        if (this.petneedmoney1 > 0) {
            string = string + " KNB" + this.petneedmoney1;
        }
        if (this.petneedmoney2 > 0) {
            string = string + " Lá" + this.petneedmoney2;
        }
        if (this.petneedmoney3 <= 0) {
            return string;
        }
        return string + " Bạc" + this.petneedmoney3;
    }

    public static void doPetCompositeSelect(UIHandler uIHandler, PetComposite petComposite) {
        Message receiveMsg;
        if (uIHandler == null || petComposite == null) {
            return;
        }
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_ICON3);
        message.putShort(petComposite.pettype);
        message.putByte(petComposite.petgrade);
        message.putShort(GameWorld.shopID);
        message.putInt(petComposite.petid);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            MyPet myPet = new MyPet(null);
            petComposite.petcompositepet = myPet;
            MyPet.fromBytesDetail(receiveMsg, myPet);
            short s = receiveMsg.getShort();
            byte b = receiveMsg.getByte();
            MyPet myPet2 = petComposite.petcompositepet;
            if (myPet2 != null) {
                myPet2.pettype = s;
                petComposite.petcompositepet.petmaxage = b;
                petComposite.petcompositepet.petneedid = petComposite.petid;
                petComposite.petcompositepet.refreshWorldSprite();
                UIHandler.createPetInfoUI(petComposite.petcompositepet, uIHandler, (byte) 4);
            }
        }
    }

    public static void doPetCompositeImmediately(UIHandler uIHandler, MyPet myPet) {
        Message receiveMsg;
        if (myPet == null) {
            return;
        }
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_ITEM_BACKGROUND);
        message.putShort(myPet.pettype);
        message.putByte(myPet.grade);
        message.putShort(GameWorld.shopID);
        message.putInt(myPet.petneedid);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            boolean z = receiveMsg.getBoolean();
            String string = receiveMsg.getString();
            if (z) {
                int i = receiveMsg.getByte();
                short[] sArr = new short[i];
                for (int i2 = 0; i2 < i; i2++) {
                    sArr[i2] = receiveMsg.getShort();
                }
                doPetCompositeEnSure(myPet.pettype, myPet.grade, sArr, string, receiveMsg.getInt(), receiveMsg.getInt(), receiveMsg.getInt(), myPet.petneedid);
                return;
            }
            UIHandler.alertMessage(string);
        }
    }

    public static boolean doPetCompositeEnSure(short s, byte b, short[] sArr, String str, int i, int i2, int i3, int i4) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null || !SafeLock.doSafeLockVerify() || UIHandler.waitForTwiceSureUI(GameText.getText(15), str, 3) != 10 || !Model.checkEnoughMoney(i, i2, i3)) {
            return false;
        }
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_MONEY3);
        message.putShort(s);
        message.putByte(b);
        message.putShort(GameWorld.shopID);
        message.putByte((byte) sArr.length);
        for (short s2 : sArr) {
            message.putShort(s2);
        }
        message.putInt(i);
        message.putInt(i2);
        message.putInt(i3);
        message.putInt(i4);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        String strProcessAddItemMsg = MsgHandler.processAddItemMsg(receiveMsg, 2);
        int i5 = receiveMsg.getInt();
        int i6 = receiveMsg.getInt();
        int i7 = receiveMsg.getInt();
        player.money1 = i5;
        player.money2 = i6;
        player.money3 = i7;
        int i8 = receiveMsg.getInt();
        for (int i9 = 0; i9 < i8; i9++) {
            playerBag.removeItem(receiveMsg.getShort());
        }
        UIHandler.alertMessage(strProcessAddItemMsg);
        UIHandler.updateWorldPlayerInfoUI();
        UIHandler uIByType = UIHandler.getUIByType(201, 4);
        if (uIByType == null) {
            return true;
        }
        UIHandler.updateDataToPlayerMoney(uIByType, player);
        return true;
    }

    public static PetComposite doPetCompositeSelectPetData(MyPet myPet) {
        Message receiveMsg;
        if (myPet == null) {
            return null;
        }
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_MONEY2);
        message.putShort(myPet.pettype);
        message.putByte(myPet.grade);
        message.putShort(GameWorld.shopID);
        message.putInt(myPet.petneedid);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        PetComposite petComposite = new PetComposite();
        if (receiveMsg.getBoolean()) {
            petComposite.petid = myPet.petneedid;
            petComposite.petneednum = receiveMsg.getByte();
            petComposite.pettype = receiveMsg.getShort();
            petComposite.petgrade = receiveMsg.getByte();
            petComposite.vcompositeList = new Vector();
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                PetComposite petComposite2 = new PetComposite();
                petComposite2.ischoice = receiveMsg.getBoolean();
                petComposite2.petslotpos = receiveMsg.getShort();
                petComposite2.petname = receiveMsg.getString();
                petComposite2.petlevel = receiveMsg.getByte();
                petComposite2.petgrade = receiveMsg.getByte();
                petComposite.vcompositeList.addElement(petComposite2);
            }
            petComposite.petneedmoney1 = receiveMsg.getInt();
            petComposite.petneedmoney2 = receiveMsg.getInt();
            petComposite.petneedmoney3 = receiveMsg.getInt();
            petComposite.petneedinfo = receiveMsg.getString();
        } else {
            UIHandler.alertMessage(receiveMsg.getString());
        }
        return petComposite;
    }

    public void updateVcompositeList(PetComposite petComposite) {
        Vector vector = this.vcompositeList;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.vcompositeList.size(); i++) {
            PetComposite petComposite2 = (PetComposite) this.vcompositeList.elementAt(i);
            if (petComposite2 != null && petComposite2.petslotpos == petComposite.petslotpos) {
                this.vcompositeList.setElementAt(petComposite, i);
            }
        }
    }

    public boolean isFullFit() {
        if (this.petneednum <= 0) {
            return true;
        }
        Vector vector = this.vcompositeList;
        if (vector == null || vector.size() <= 0) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.vcompositeList.size(); i2++) {
            PetComposite petComposite = (PetComposite) this.vcompositeList.elementAt(i2);
            if (petComposite != null && petComposite.ischoice) {
                i++;
            }
        }
        return i == this.petneednum;
    }

    public String getSelectInfo() {
        String string = " × " + ((int) this.petneednum);
        Vector vector = this.vcompositeList;
        if (vector != null || vector.size() > 0) {
            int i = 0;
            for (int i2 = 0; i2 < this.vcompositeList.size(); i2++) {
                PetComposite petComposite = (PetComposite) this.vcompositeList.elementAt(i2);
                if (petComposite != null && petComposite.ischoice) {
                    i++;
                }
            }
            if (i > 0) {
                int i3 = i != this.petneednum ? 16711680 : 65280;
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(" (");
                sb.append(PowerString.makeColorString(i + "", i3));
                sb.append(")");
                string = sb.toString();
            }
        }
        return Utilities.manageString(GameText.STR_COMPOSITE_INFO, string);
    }

    public short[] getSelectslotposArray() {
        Vector vector = this.vcompositeList;
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        short[] sArr = new short[this.petneednum];
        int i = 0;
        for (int i2 = 0; i2 < this.vcompositeList.size(); i2++) {
            PetComposite petComposite = (PetComposite) this.vcompositeList.elementAt(i2);
            if (petComposite != null && petComposite.ischoice) {
                if (i > this.petneednum - 1) {
                    break;
                }
                sArr[i] = petComposite.petslotpos;
                i++;
            }
        }
        return sArr;
    }

    public String getEnSureSelectInfo() {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return "";
        }
        String str = this.petneedmoney1 <= 0 ? "" : GameText.STR_MONEY1 + getMoneyStr(player.money1, this.petneedmoney1, 11) + "\n";
        if (this.petneedmoney2 > 0) {
            str = str + GameText.STR_MONEY2 + getMoneyStr(player.money2, this.petneedmoney2, 12) + "\n";
        }
        if (this.petneedmoney3 > 0) {
            str = str + GameText.STR_MONEY3 + getMoneyStr(player.money3, this.petneedmoney3, 13) + "\n";
        }
        Vector vector = this.vcompositeList;
        if (vector != null && vector.size() > 0) {
            Vector vector2 = new Vector();
            int[] iArr = new int[this.vcompositeList.size()];
            int i = 0;
            for (int i2 = 0; i2 < this.vcompositeList.size(); i2++) {
                PetComposite petComposite = (PetComposite) this.vcompositeList.elementAt(i2);
                if (petComposite != null && petComposite.ischoice) {
                    StringBuilder sb = new StringBuilder("/c");
                    sb.append(Integer.toHexString(Define.getGradeColor(petComposite.petgrade)));
                    sb.append(petComposite.petname);
                    sb.append("/p  ");
                    sb.append(Utilities.manageString(GameText.getText(177), ((int) petComposite.petlevel) + ""));
                    String string = sb.toString();
                    if (!vector2.contains(string)) {
                        vector2.addElement(string);
                        iArr[i] = 1;
                        i++;
                    } else {
                        int iLastIndexOf = vector2.lastIndexOf(string);
                        iArr[iLastIndexOf] = iArr[iLastIndexOf] + 1;
                    }
                }
            }
            for (int i3 = 0; i3 < vector2.size(); i3++) {
                str = str + ((String) vector2.elementAt(i3)) + " × " + iArr[i3] + "\n";
            }
        }
        return Utilities.manageString(GameText.STR_ENSURE_COMPOSITE_INFO, new String[]{str, this.petneedinfo});
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public String getMoneyStr(int i, int i2, int i3) {
        int i4;
        if (i >= i2) {
            switch (i3) {
                case 11:
                    i4 = 16776960;
                    break;
                case 12:
                    i4 = Utilities.COLOR_MONEY2;
                    break;
                case 13:
                    i4 = Utilities.COLOR_MONEY3;
                    break;
                default:
                    i4 = 16711680;
                    break;
            }
        } else {
            i4 = 16711680;
        }
        return PowerString.makeColorString(i2 + "", i4);
    }
}
