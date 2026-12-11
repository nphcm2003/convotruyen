package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameForm;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Mail {
    public static final int DEL_STATUS = 1;
    public static final byte MAIL_GM_BUG = 0;
    public static final byte MAIL_GM_MONEY = 1;
    public static final byte MAIL_MAX_ATTACHMENT = 3;
    public static final short MAIL_STATUS_READ_ITEM = 5;
    public static final short MAIL_STATUS_READ_TEXT = 4;
    public static final short MAIL_STATUS_READ_TRADE = 6;
    public static final short MAIL_STATUS_UNREAD_ITEM = 2;
    public static final short MAIL_STATUS_UNREAD_TEXT = 1;
    public static final short MAIL_STATUS_UNREAD_TRADE = 3;
    public static final int MAIL_TYPE_BACK = 64;
    public static final int MAIL_TYPE_CHARGE_FAIL = 256;
    public static final int MAIL_TYPE_MONEY = 4;
    public static final int MAIL_TYPE_PLAYER = 32;
    public static final int MAIL_TYPE_RECEIPT = 128;
    public static final int MAIL_TYPE_SEND = 1;
    public static final int MAIL_TYPE_SERVICE = 16;
    public static final int MAIL_TYPE_SYSTEM = 2;
    public static final int MAIL_TYPE_TASK = 8;
    public static final byte PAGE_NUM_MAX = 127;
    public Item[] attachItem;
    private String content;
    public String datetime;
    public long id;
    private int intValue1;
    public int money1;
    public int money2;
    public int money3;
    public boolean needcheck;
    public int[] newMailNum = new int[5];
    public int reqMoney1;
    public int reqMoney2;
    public int reqMoney3;
    public Item[] selectItem;
    public byte sendType;
    public String sendcontent;
    private byte status;
    public String title;
    private String toName;
    public int toPID;
    public int type;

    public static boolean isAllAttach(int i) {
        return i == 8 || i == 192;
    }

    public static boolean isServiceEmail(int i) {
        return i == 16 || i == 18;
    }

    public boolean isTypeBit(int i) {
        return (i & this.type) != 0;
    }

    private void setTabStatus(boolean z, int i) {
        this.intValue1 = Tool.setBit(z, i, this.intValue1);
    }

    public boolean isTabStatus(int i) {
        return Tool.isBit(i, this.intValue1);
    }

    public boolean addAttachItem(Item item) {
        if (item == null) {
            return false;
        }
        if (this.attachItem == null) {
            this.attachItem = new Item[3];
        }
        int i = 0;
        while (true) {
            Item[] itemArr = this.attachItem;
            if (i >= itemArr.length) {
                return false;
            }
            if (itemArr[i] == null) {
                itemArr[i] = item;
                return true;
            }
            i++;
        }
    }

    public boolean setAttachItem(Item item, int i) {
        if (this.attachItem == null) {
            this.attachItem = new Item[3];
        }
        if (i < 0) {
            return false;
        }
        Item[] itemArr = this.attachItem;
        if (i > itemArr.length) {
            return false;
        }
        itemArr[i] = item;
        return true;
    }

    public int isSameAttachItem(Item item) {
        if (item == null || this.attachItem == null) {
            return -1;
        }
        int i = 0;
        while (true) {
            Item[] itemArr = this.attachItem;
            if (i >= itemArr.length) {
                return -1;
            }
            Item item2 = itemArr[i];
            if (item2 != null && item2.slotPos == item.slotPos && this.attachItem[i].id == item.id) {
                return i;
            }
            i++;
        }
    }

    public boolean isHasReqMoney(StringBuffer stringBuffer) {
        String string;
        String str;
        String str2;
        if (stringBuffer == null) {
            stringBuffer = new StringBuffer();
        }
        int i = this.reqMoney1;
        if (i <= 0 && this.reqMoney2 <= 0 && this.reqMoney3 <= 0) {
            return false;
        }
        String string2 = "";
        if (i <= 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder("");
            sb.append(PowerString.makeColorString("KNB -" + this.reqMoney1, 16711680));
            sb.append(" ");
            string = sb.toString();
        }
        if (this.reqMoney2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(PowerString.makeColorString("Lá -" + this.reqMoney2, 16711680));
            sb2.append(" ");
            string = sb2.toString();
        }
        if (this.reqMoney3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(PowerString.makeColorString("Bạc -" + this.reqMoney3, 16711680));
            sb3.append(" ");
            string = sb3.toString();
        }
        if (!Tool.isNullText(string)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_PAY, string));
        }
        if (this.money1 <= 0) {
            str = "";
        } else {
            str = "KNB +" + this.money1 + " ";
        }
        if (this.money2 > 0) {
            str = str + "Lá +" + this.money2 + " ";
        }
        if (this.money3 > 0) {
            str = str + "Bạc +" + this.money3 + " ";
        }
        if (!Tool.isNullText(str)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_PRESENT, str));
        }
        int i2 = this.money1 - this.reqMoney1;
        if (i2 != 0) {
            boolean z = i2 < 0;
            StringBuilder sb4 = new StringBuilder("");
            StringBuilder sb5 = new StringBuilder(GameText.STR_MONEY1);
            StringBuilder sb6 = z ? new StringBuilder(" ") : new StringBuilder(" +");
            sb6.append(i2);
            sb5.append(sb6.toString());
            sb5.append(" ");
            sb4.append(PowerString.makeColorString(sb5.toString(), z ? 16711680 : 16439945));
            string2 = sb4.toString();
        }
        int i3 = this.money2 - this.reqMoney2;
        if (i3 != 0) {
            boolean z2 = i3 < 0;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string2);
            StringBuilder sb8 = new StringBuilder(GameText.STR_MONEY2);
            StringBuilder sb9 = z2 ? new StringBuilder(" ") : new StringBuilder(" +");
            sb9.append(i3);
            sb8.append(sb9.toString());
            sb8.append(" ");
            sb7.append(PowerString.makeColorString(sb8.toString(), z2 ? 16711680 : 16439945));
            string2 = sb7.toString();
        }
        int i4 = this.money3 - this.reqMoney3;
        if (i4 != 0) {
            boolean z3 = i4 < 0;
            StringBuilder sb10 = new StringBuilder();
            sb10.append(string2);
            StringBuilder sb11 = new StringBuilder(GameText.STR_MONEY3);
            if (z3) {
                str2 = " " + i4;
            } else {
                str2 = " +" + i4;
            }
            sb11.append(str2);
            sb11.append(" ");
            sb10.append(PowerString.makeColorString(sb11.toString(), z3 ? 16711680 : 16439945));
            string2 = sb10.toString();
        }
        if (!Tool.isNullText(string2)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_GROSS, string2));
        }
        return true;
    }

    public boolean isHasAttachItem() {
        Item[] itemArr = this.attachItem;
        if (itemArr != null && itemArr.length >= 0) {
            int i = 0;
            while (true) {
                Item[] itemArr2 = this.attachItem;
                if (i >= itemArr2.length) {
                    break;
                }
                if (itemArr2[i] != null) {
                    return true;
                }
                i++;
            }
        }
        return this.money1 > 0 || this.money2 > 0 || this.money3 > 0 || this.reqMoney1 > 0 || this.reqMoney2 > 0 || this.reqMoney3 > 0;
    }

    public boolean isHasSelectItem() {
        Item[] itemArr = this.selectItem;
        if (itemArr != null && itemArr.length >= 0) {
            int i = 0;
            while (true) {
                Item[] itemArr2 = this.selectItem;
                if (i >= itemArr2.length) {
                    break;
                }
                if (itemArr2[i] != null) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public String getMissionRewardDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Mission.convertDesc(this.content));
        stringBuffer.append("\n");
        Mission mission = new Mission((short) -1);
        mission.money2 = this.money2;
        mission.money3 = this.money3;
        mission.rewardItems = this.attachItem;
        stringBuffer.append(mission.getMissionRewardString(false, this.money1));
        return stringBuffer.toString();
    }

    public String getTitleDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        if (isTypeBit(1)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_TITLE_TYPE_SEND, this.toName));
        } else if (isTypeBit(64)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_TITLE_TYPE_BACK, this.toName));
        } else {
            stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_TITLE_TYPE_OTHER, this.toName));
        }
        switch (this.status) {
            case 1:
            case 4:
                stringBuffer.append(GameText.getText(86));
                break;
            case 2:
            case 5:
                stringBuffer.append(GameText.getText(86));
                break;
            case 3:
            case 6:
                stringBuffer.append(GameText.STR_MAIL_READ_MAIL);
                break;
            default:
                stringBuffer.append(GameText.STR_MAIL_UNKNOWN_MAIL);
                break;
        }
        return stringBuffer.toString();
    }

    public String getStatusDesc() {
        if (isTabStatus(1)) {
            return "[Đã xóa ]";
        }
        switch (this.status) {
            case 1:
            case 2:
            case 3:
                return "(Mới)";
            case 4:
            case 5:
            case 6:
                return "[Đã đọc]";
            default:
                return "";
        }
    }

    public void setReadStatus() {
        byte b = this.status;
        if (b == 1) {
            this.status = (byte) 4;
        } else if (b == 2) {
            this.status = (byte) 5;
        } else {
            if (b != 3) {
                return;
            }
            this.status = (byte) 6;
        }
    }

    public static void getMailOperateMenu(Mail mail, Vector vector, Vector vector2) {
        if (mail == null) {
            return;
        }
        if (mail.isTypeBit(32)) {
            vector.addElement(GameText.getText(58));
            vector2.addElement(new Integer(UIHandler.EVENT_ALL_MAIL_REPLY));
        }
        if (mail.isTypeBit(256) && PayInfo.isMo9AutoPayOpen) {
            vector.addElement(GameText2.STR_CONTINUE_PAY);
            vector2.addElement(new Integer(UIDefine.EVENT_ALL_ENTER_CONTINUE_PAY));
        }
        if (mail.isHasAttachItem()) {
            if (mail.isTypeBit(1)) {
                vector.addElement(GameText.getText(54));
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_MAIL_REGAIN));
                return;
            }
            if (mail.isTypeBit(32)) {
                vector.addElement(GameText.getText(76));
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_MAIL_REFUSE));
            }
            vector.addElement(GameText.getText(51));
            vector2.addElement(new Integer(UIHandler.EVENT_ALL_MAIL_PICK));
            return;
        }
        vector.addElement(GameText.getText(52));
        vector2.addElement(new Integer(UIHandler.EVENT_ALL_MAIL_DEL));
    }

    public static Mail fromBytes(Message message, Mail mail) {
        mail.toPID = message.getInt();
        if (mail.isTypeBit(1)) {
            message.getInt();
            mail.type = 1;
        } else {
            mail.type = message.getInt();
        }
        if (message.getBoolean()) {
            mail.setTabStatus(true, 1);
        }
        mail.content = message.getString();
        mail.datetime = message.getString();
        mail.money1 = message.getInt();
        mail.money2 = message.getInt();
        mail.money3 = message.getInt();
        mail.reqMoney1 = message.getInt();
        mail.reqMoney2 = message.getInt();
        mail.reqMoney3 = message.getInt();
        int i = message.getByte();
        if (i > 0) {
            mail.attachItem = new Item[i];
            for (int i2 = 0; i2 < i; i2++) {
                mail.attachItem[i2] = Item.fromMailBytes(message);
            }
        }
        int i3 = message.getByte();
        if (i3 > 0) {
            mail.selectItem = new Item[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                mail.selectItem[i4] = Item.fromMailBytes(message);
            }
        }
        int i5 = mail.type;
        if (i5 == 8 || i5 == 2) {
            mail.title = message.getString();
        } else if (Tool.isNullText(mail.title)) {
            mail.title = mail.getTitleDesc();
        }
        if (mail.type == 16) {
            mail.sendcontent = message.getString();
        }
        return mail;
    }

    public static Mail fromBytesSimpleMail(Message message, int i) {
        Mail mail = new Mail();
        mail.type = i;
        mail.id = message.getLong();
        mail.toName = message.getString();
        mail.status = message.getByte();
        if (message.getBoolean()) {
            mail.title = message.getString();
        } else {
            mail.title = mail.getTitleDesc();
        }
        mail.needcheck = message.getBoolean();
        return mail;
    }

    public static void doMaildeduct(Player player, Mail mail) {
        Item[] itemArr;
        if (player == null || mail == null) {
            return;
        }
        int i = mail.money1;
        if (i > 0) {
            player.addValue(11, -i);
        }
        int i2 = mail.money2;
        if (i2 > 0) {
            player.addValue(12, -i2);
        }
        int i3 = mail.money3;
        if (i3 > 0) {
            player.addValue(13, -i3);
        }
        PlayerBag playerBag = player.bag;
        if (playerBag == null || (itemArr = mail.attachItem) == null || itemArr.length <= 0) {
            return;
        }
        for (Item item : itemArr) {
            if (item != null) {
                playerBag.removeBagItemByPos(item.slotPos, item.quantity);
            }
        }
    }

    public boolean isPayMoneySure() {
        StringBuffer stringBuffer = new StringBuffer();
        Item[] itemArr = this.attachItem;
        if (itemArr != null && itemArr.length >= 0) {
            int i = 0;
            while (true) {
                Item[] itemArr2 = this.attachItem;
                if (i >= itemArr2.length) {
                    break;
                }
                Item item = itemArr2[i];
                if (item != null) {
                    stringBuffer.append(Utilities.manageString(GameText.STR_MAIL_AFFIX, item.getRewardDesc()));
                }
                i++;
            }
        }
        if (this.money1 > 0) {
            stringBuffer.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_MAIL_PRESENT, GameText.STR_MONEY1 + this.money1), 16776960));
        }
        if (this.money2 > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_MAIL_PRESENT, GameText.STR_MONEY2 + this.money2), 16776960));
            sb.append("\n");
            stringBuffer.append(sb.toString());
        }
        if (this.money3 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_MAIL_PRESENT, GameText.STR_MONEY3 + this.money3), 16776960));
            sb2.append("\n");
            stringBuffer.append(sb2.toString());
        }
        if (!Tool.isNullText(stringBuffer.toString()) && this.reqMoney1 <= 0 && this.reqMoney2 <= 0 && this.reqMoney3 <= 0) {
            if (UIHandler.waitForTwiceSureUI(GameText.getText(57), stringBuffer.toString() + GameText.STR_MAIL_SEND_ASK, 3) == 20) {
                return true;
            }
        }
        return false;
    }

    public static boolean doMailSendMsg(Mail mail, int i) {
        Message messageCreateMailSendByID;
        if (!SafeLock.doSafeLockVerify() || mail == null) {
            return false;
        }
        if (Tool.isNullText(mail.toName)) {
            UIHandler.warnMessage(GameText.STR_MAIL_NO_NAME);
            return false;
        }
        if (mail.isPayMoneySure()) {
            return false;
        }
        if (i == 1) {
            messageCreateMailSendByID = MsgHandler.createMailSendByID(mail, Tool.parseInt(mail.toName, 0));
        } else if (i == 2) {
            messageCreateMailSendByID = MsgHandler.createMailSendByName(mail, mail.toName);
        } else {
            if (i != 3) {
                return false;
            }
            messageCreateMailSendByID = MsgHandler.createMailSendByUID(mail, mail.toName);
        }
        if (messageCreateMailSendByID == null) {
            return false;
        }
        boolean zWaitForRequest = MsgHandler.waitForRequest(messageCreateMailSendByID);
        if (zWaitForRequest) {
            doMaildeduct(GameWorld.myPlayer, mail);
            UIHandler.alertMessage((mail.reqMoney1 > 0 || mail.reqMoney2 > 0 || mail.reqMoney3 > 0) ? "Gửi thư thành công!\n1) Sau khi giao dịch thành công, hãy vào/cffff00Biên nhận/Thư trả về/p để kiểm tra\n2)Nếu đối phương kẹt thư, lâu không trả lời, mi có thể vào /cffff00Thư giao dịch đã gửi/p chủ động nhận thư " : GameText.STR_MAIL_SEND_SUCCESS);
        }
        return zWaitForRequest;
    }

    public static final Object[] doMailListMsg(int i, int i2, int i3) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createMailListMsg(i, (byte) i2, (short) i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i4 = 0; i4 < b; i4++) {
            Mail mailFromBytesSimpleMail = fromBytesSimpleMail(receiveMsg, i);
            if (mailFromBytesSimpleMail != null) {
                vector.addElement(mailFromBytesSimpleMail);
            }
        }
        return new Object[]{vector, new Integer(s)};
    }

    public static final boolean doMailInformMsg(Mail mail) {
        if (mail == null || !mail.isTypeBit(32) || UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText.STR_MAIL_INFORM_ASK) == 20) {
            return false;
        }
        Message message = new Message(11051);
        message.putLong(mail.id);
        if (!MsgHandler.waitForRequest(message)) {
            return false;
        }
        UIHandler.alertMessage(GameText.STR_MAIL_INFORM_SUCCESS);
        return true;
    }

    public static final boolean doMailDetailMsg(Mail mail) {
        Message receiveMsg;
        boolean z = false;
        if (mail == null) {
            return false;
        }
        if (mail.isTabStatus(1)) {
            UIHandler.alertMessage(GameText.STR_NO_MAIL);
            return false;
        }
        if ((mail.needcheck && !SafeLock.doSafeLockVerify()) || !MsgHandler.waitForRequest(MsgHandler.createMailDetailMsg(mail.id)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        boolean zIsTypeBit = mail.isTypeBit(8);
        if (mail.isTypeBit(16) && !mail.isTypeBit(2)) {
            z = true;
        }
        fromBytes(receiveMsg, mail);
        mail.setReadStatus();
        if (zIsTypeBit) {
            NPC.doMissionInfoView(mail);
        } else if (z) {
            UIHandler.createServiceMailReceUI(mail);
        } else {
            UIHandler.createMailReceUI(mail);
        }
        UIHandler.notifyUIAction(44, 111);
        return true;
    }

    public static final boolean doAttachItemMsg(Mail mail, Item item) {
        Message receiveMsg;
        if ((!mail.isTypeBit(8) && !SafeLock.doSafeLockVerify()) || mail == null) {
            return false;
        }
        if (!mail.isTypeBit(64) && !mail.isTypeBit(128)) {
            StringBuffer stringBuffer = new StringBuffer();
            if (mail.isHasReqMoney(stringBuffer) && (UIHandler.waitForTwiceSureUI(GameText.getText(51), Utilities.manageString(GameText.STR_MAIL_PICK_ASK, stringBuffer.toString()), 6) == 20 || !Model.checkEnoughMoney(mail.reqMoney1, mail.reqMoney2, mail.reqMoney3))) {
                return false;
            }
        }
        if (!mail.isHasSelectItem()) {
            item = null;
        } else if (item == null) {
            int i = 0;
            while (true) {
                Item[] itemArr = mail.selectItem;
                if (i >= itemArr.length) {
                    break;
                }
                Item item2 = itemArr[i];
                if (item2 != null) {
                    item = item2;
                    break;
                }
                i++;
            }
        }
        int i2 = item == null ? 0 : item.id;
        if (mail.isTypeBit(8) && mail.isTabStatus(1)) {
            return true;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createMailAttachMsg(mail, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        UIHandler.alertMessage(GameText.getText(51), receiveMsg.getTempSb() + receiveMsg.getMsgInfo());
        mail.setTabStatus(true, 1);
        UIHandler.notifyUIAction(44, 111);
        return true;
    }

    public static final boolean doDeleteMailMsg(Mail mail) {
        if (!SafeLock.doSafeLockVerify() || mail == null || !MsgHandler.waitForRequest(MsgHandler.createMailDeleteMsg(mail.id))) {
            return false;
        }
        mail.setTabStatus(true, 1);
        UIHandler.notifyUIAction(44, 111);
        UIHandler.alertMessage(GameText.STR_MAIL_DEL_SUCCESS);
        return true;
    }

    public static final boolean doBackmailMsg(Mail mail) {
        if (!SafeLock.doSafeLockVerify() || mail == null || !MsgHandler.waitForRequest(MsgHandler.createMailBackMsg(mail.id))) {
            return false;
        }
        mail.setTabStatus(true, 1);
        UIHandler.notifyUIAction(44, 111);
        UIHandler.alertMessage(GameText.STR_MAIL_BACK_SUCCESS);
        return true;
    }

    public static final void doMailSendGMMsg(int i, String str) {
        if (MsgHandler.waitForRequest(MsgHandler.createMailSendGMMsg(i, str))) {
            UIHandler.alertMessage(GameText.STR_MAIL_SEND_GM_SUCCESS);
        }
    }

    public static boolean doMenuButton(UIHandler uIHandler, Mail mail, int i) {
        return doMenuButton(uIHandler, mail, null, i);
    }

    public static boolean doMenuButton(UIHandler uIHandler, Mail mail, Item item, int i) {
        boolean zDoMailInformMsg = false;
        if (uIHandler != null && mail != null) {
            if (i == 910) {
                mail.doItemSee(item, uIHandler);
            } else if (i == 11298) {
                zDoMailInformMsg = doMailInformMsg(mail);
            } else if (i == 11403) {
                UIHandler.alertMessage(GameText.STR_NOT_OPEN);
            } else if (i != 11404) {
                switch (i) {
                    case UIHandler.EVENT_ALL_MAIL_REPLY /* 11080 */:
                        UIHandler.createMailSendUI(mail.toName, (byte) 2);
                        zDoMailInformMsg = true;
                        break;
                    case UIHandler.EVENT_ALL_MAIL_REFUSE /* 11081 */:
                    case UIHandler.EVENT_ALL_MAIL_REGAIN /* 11082 */:
                        zDoMailInformMsg = doBackmailMsg(mail);
                        break;
                    case UIHandler.EVENT_ALL_MAIL_PICK /* 11083 */:
                        zDoMailInformMsg = doAttachItemMsg(mail, item);
                        break;
                    case UIHandler.EVENT_ALL_MAIL_DEL /* 11084 */:
                        zDoMailInformMsg = doDeleteMailMsg(mail);
                        break;
                    case UIHandler.EVENT_ALL_MAIL_SEND /* 11085 */:
                        zDoMailInformMsg = doMailSendMsg(mail, mail.sendType);
                        if (zDoMailInformMsg) {
                            PlayerBag.clearBagAllItemStatus(GameWorld.myPlayer, 1);
                        }
                        break;
                }
            } else {
                zDoMailInformMsg = doDeleteMailMsg(mail);
            }
            if (zDoMailInformMsg) {
                uIHandler.close();
            }
        }
        return zDoMailInformMsg;
    }

    private boolean doItemSee(Item item, UIHandler uIHandler) {
        if (item == null) {
            return false;
        }
        if (item.isPetType()) {
            MyPet myPet = new MyPet(null);
            myPet.petItem = item;
            if (MyPet.doPetInfoMsg(myPet, 3, new Object[]{new Long(this.id), new Short(item.slotPos)})) {
                UIHandler.createPetInfoUI(myPet, uIHandler);
            }
            return true;
        }
        return item.doMailViewItem(this);
    }

    public void newMailNoticeAction() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createMailNewNotice()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            this.newMailNum[0] = Tool.byte2short(receiveMsg.getByte());
            this.newMailNum[1] = Tool.byte2short(receiveMsg.getByte());
            this.newMailNum[2] = Tool.byte2short(receiveMsg.getByte());
            this.newMailNum[3] = Tool.byte2short(receiveMsg.getByte());
            this.newMailNum[4] = Tool.byte2short(receiveMsg.getByte());
        }
    }

    public int removeNewMailNum(int i) {
        if (i == 4) {
            int[] iArr = this.newMailNum;
            int i2 = iArr[2] - 1;
            iArr[2] = i2;
            return i2;
        }
        if (i == 8) {
            int[] iArr2 = this.newMailNum;
            int i3 = iArr2[1] - 1;
            iArr2[1] = i3;
            return i3;
        }
        if (i == 18) {
            int[] iArr3 = this.newMailNum;
            int i4 = iArr3[3] - 1;
            iArr3[3] = i4;
            return i4;
        }
        if (i == 32) {
            int[] iArr4 = this.newMailNum;
            int i5 = iArr4[0] - 1;
            iArr4[0] = i5;
            return i5;
        }
        if (i != 192) {
            return 0;
        }
        int[] iArr5 = this.newMailNum;
        int i6 = iArr5[4] - 1;
        iArr5[4] = i6;
        return i6;
    }

    public boolean isDirectAttach() {
        if (this.reqMoney1 > 0 || this.reqMoney2 > 0 || this.reqMoney3 > 0 || isHasSelectItem()) {
            return false;
        }
        if (this.money1 > 0 || this.money2 > 0 || this.money3 > 0) {
            return true;
        }
        Item[] itemArr = this.attachItem;
        if (itemArr != null && itemArr.length >= 0) {
            int i = 0;
            while (true) {
                Item[] itemArr2 = this.attachItem;
                if (i >= itemArr2.length) {
                    break;
                }
                if (itemArr2[i] != null) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public static void doAllAttach(Vector vector, int i) {
        Player player;
        int i2;
        Message receiveMsg;
        Message receiveMsg2;
        if (!SafeLock.doSafeLockVerify() || !isAllAttach(i) || vector == null || vector.size() == 0 || (player = GameWorld.myPlayer) == null) {
            return;
        }
        int i3 = player.get(11);
        int i4 = player.get(12);
        int i5 = player.get(13);
        StringBuffer stringBuffer = new StringBuffer();
        int i6 = 0;
        int i7 = 1;
        while (true) {
            try {
                String strManageString = "";
                if (i6 >= vector.size()) {
                    int i8 = i4;
                    if (i7 == 1) {
                        if (vector.size() < 1) {
                            UIHandler.alertMessage(GameText.STR_MAIL_PICK_NULL);
                            return;
                        }
                        return;
                    }
                    int i9 = player.get(11) - i3;
                    if (i9 > 0) {
                        StringBuilder sb = new StringBuilder("");
                        sb.append(PowerString.makeColorString(GameText.STR_MONEY1 + i9, 16776960));
                        sb.append(" ");
                        strManageString = sb.toString();
                    }
                    int i10 = player.get(12) - i8;
                    if (i10 > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(strManageString);
                        sb2.append(PowerString.makeColorString(GameText.STR_MONEY2 + i10, Utilities.COLOR_MONEY2));
                        sb2.append(" ");
                        strManageString = sb2.toString();
                    }
                    int i11 = player.get(13) - i5;
                    if (i11 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(strManageString);
                        sb3.append(PowerString.makeColorString(GameText.STR_MONEY3 + i11, Utilities.COLOR_MONEY3));
                        sb3.append(" ");
                        strManageString = sb3.toString();
                    }
                    if (!Tool.isNullText(strManageString)) {
                        strManageString = Utilities.manageString(GameText.STR_MAIL_PICK_MONEY_INFO, strManageString);
                    }
                    UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText.STR_MAIL_PICK_SUCCESS_INFO, strManageString + stringBuffer.toString()), 6, true);
                    UIHandler.notifyUIAction(44, 111);
                    return;
                }
                Mail mail = (Mail) vector.elementAt(i6);
                if (mail == null || mail.isTabStatus(1)) {
                    i2 = i4;
                } else {
                    MsgHandler.loadingText = Utilities.manageString(GameText.STR_MAIL_PICK_READ_NUM, i7 + "");
                    if (mail.needcheck && !SafeLock.doSafeLockVerify()) {
                        return;
                    }
                    i2 = i4;
                    if (MsgHandler.waitForRequest(MsgHandler.createMailDetailMsg(mail.id)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                        fromBytes(receiveMsg, mail);
                        if (mail.isDirectAttach()) {
                            MsgHandler.loadingText = Utilities.manageString(GameText.STR_MAIL_PICK_GET_NUM, i7 + "");
                            if (MsgHandler.waitForRequest(MsgHandler.createMailAttachMsg(mail, 0)) && (receiveMsg2 = MsgHandler.getReceiveMsg()) != null) {
                                stringBuffer.append(receiveMsg2.getMsgInfo());
                                mail.setTabStatus(true, 1);
                                i7++;
                            }
                        }
                    }
                }
                i6++;
                i4 = i2;
            } catch (Exception unused) {
                UIHandler.alertMessage(GameText.STR_MAIL_PICK_ERROR);
                MsgHandler.worldReflashType = MsgHandler.WORLD_REFLASH_ALL;
                return;
            }
        }
    }

    public static void doMailSendGM() {
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createSendGMMail());
        if (messageWaitForGameForm == null) {
            return;
        }
        doMailSendGMMsg(messageWaitForGameForm.getInt(), messageWaitForGameForm.getString());
    }

    public String getToName() {
        return this.toName;
    }

    public String getToName(boolean z) {
        if (z && Tool.isNullText(this.toName)) {
            return GameText.STR_MAIL_CHOICE_PEOPLE;
        }
        return this.toName;
    }

    public void setToName(String str) {
        this.toName = str;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent(boolean z) {
        if (z && Tool.isNullText(this.content)) {
            return GameText.STR_MAIL_INPUT_CON;
        }
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }
}
