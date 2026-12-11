package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class LoginLotteryDraw {
    public static final int CIRCLE = 48;
    public static final byte FREE_LOTTERY = 0;
    public static final byte LOGIN_LOTTERYDRAY_NEED_LEVEL = 3;
    public static final int MAXINDEX = 16;
    public static final byte USE_GOLD_LOTTERY = 1;
    public static boolean isEnterHasReWard = false;
    public static boolean isHasOpen = false;
    public static boolean isNeedCheck = false;
    public static boolean isOpen = true;
    public static int leftCount = 0;
    public static String reWardDesc = "";
    public static int tempAllCount;
    public static int tempCount;
    public int allCount;
    public int count;
    public String desc;
    public String desc2;
    public String drawDescMsg1;
    public String drawDescMsg2;
    public String drawDescMsg3;
    public String drawTimeMsg1;
    public String drawTimeMsg2;
    public String drawTimeMsg3;
    public boolean isItem;
    public Item item;
    UIHandler loginLotteryDrawUI;
    public int type;
    public Vector vLoginLotteryDraw;
    public int value;
    public byte vipCount;
    public String vipdesc;
    public static int[] CONTINUE_LOTTERY_MONEY = {11, 50};
    public static int index = 0;
    public static int maxfocusIndex = 0;
    public static int nowfocusIndex = 1;
    public static boolean isRun = false;
    public static boolean isLast = false;
    public static int focusIndex = 0;
    public static byte speed = 0;
    public static byte spacecount = 0;

    public static void doPushIsOpen(Message message) {
        leftCount = message.getInt();
        isOpen = message.getBoolean();
        isNeedCheck = true;
        isHasOpen = false;
    }

    public static boolean LoginAlert() {
        Player player = GameWorld.myPlayer;
        return player != null && isOpen && isNeedCheck && !isHasOpen && player.getLevel() >= 3;
    }

    public static boolean closeGameNotice() {
        Player player = GameWorld.myPlayer;
        return player != null && isOpen && leftCount > 0 && !isHasOpen && player.getLevel() >= 3;
    }

    public static boolean showInWorld() {
        Player player = GameWorld.myPlayer;
        return player != null && isOpen && player.getLevel() >= 3;
    }

    public static boolean showInMenu() {
        Player player = GameWorld.myPlayer;
        return player != null && isOpen && player.getLevel() >= 3;
    }

    public static void doEnter() {
        Message receiveMsg;
        String string;
        Player player = GameWorld.myPlayer;
        if (player == null || !MsgHandler.waitForRequest(new Message(UIHandler.EVENT_ALL_ITEM_SCENE)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return;
        }
        LoginLotteryDraw loginLotteryDraw = new LoginLotteryDraw();
        loginLotteryDraw.desc = receiveMsg.getString();
        loginLotteryDraw.vipdesc = receiveMsg.getString();
        loginLotteryDraw.vipCount = receiveMsg.getByte();
        loginLotteryDraw.allCount = receiveMsg.getInt();
        loginLotteryDraw.count = receiveMsg.getInt();
        loginLotteryDraw.drawDescMsg1 = receiveMsg.getString();
        loginLotteryDraw.drawTimeMsg1 = receiveMsg.getString();
        loginLotteryDraw.drawDescMsg2 = receiveMsg.getString();
        loginLotteryDraw.drawTimeMsg2 = receiveMsg.getString();
        loginLotteryDraw.drawDescMsg3 = receiveMsg.getString();
        loginLotteryDraw.drawTimeMsg3 = receiveMsg.getString();
        loginLotteryDraw.vLoginLotteryDraw = new Vector();
        byte b = receiveMsg.getByte();
        for (int i = 0; i < b; i++) {
            if (receiveMsg.getBoolean()) {
                if (receiveMsg.getBoolean()) {
                    LoginLotteryDraw loginLotteryDraw2 = new LoginLotteryDraw();
                    loginLotteryDraw2.isItem = true;
                    try {
                        Item item = new Item();
                        loginLotteryDraw2.item = item;
                        Item.fromBytesAtts2(item, receiveMsg);
                        loginLotteryDraw2.item.quantity = receiveMsg.getShort();
                        Item item2 = loginLotteryDraw2.item;
                        item2.durability = item2.durMax;
                    } catch (Exception unused) {
                    }
                    loginLotteryDraw.vLoginLotteryDraw.addElement(loginLotteryDraw2);
                }
            } else {
                LoginLotteryDraw loginLotteryDraw3 = new LoginLotteryDraw();
                loginLotteryDraw3.isItem = false;
                loginLotteryDraw3.type = receiveMsg.getInt();
                loginLotteryDraw3.value = receiveMsg.getInt();
                loginLotteryDraw3.desc2 = receiveMsg.getString();
                loginLotteryDraw.vLoginLotteryDraw.addElement(loginLotteryDraw3);
            }
        }
        GameCanvas.loginLotteryDraw = loginLotteryDraw;
        if (receiveMsg.getByte() > 0) {
            isEnterHasReWard = true;
            if (receiveMsg.getBoolean()) {
                try {
                    string = GameText2.STR_LOGIN_LOTTERYDRAW_REWARD + MsgHandler.processAddItemMsg(receiveMsg, 2);
                } catch (Exception unused2) {
                    string = "";
                }
            } else {
                player.money1 = receiveMsg.getInt();
                player.money2 = receiveMsg.getInt();
                player.money3 = receiveMsg.getInt();
                player.exp = receiveMsg.getInt();
                string = receiveMsg.getString();
            }
            reWardDesc = string;
        } else {
            isEnterHasReWard = false;
        }
        GameWorld.changeStage(66);
    }

    public static String getContinueLotteryText() {
        int i = CONTINUE_LOTTERY_MONEY[1];
        if (i <= 0) {
            return "";
        }
        return Utilities.manageString("Tiếp tục ra cần tiêu thụ %U", PowerString.makeColorString(i + Model.getMoneyText(CONTINUE_LOTTERY_MONEY[0]), 16711680)) + "\n";
    }

    public static void doPlaySelectMenu(UIHandler uIHandler, Player player, Message message) {
        Vector vector = new Vector();
        vector.addElement(GameText2.STR_USE_GOLD);
        vector.addElement(GameText.getText(4));
        int[] moneyArrayValue = GameWorld.getMoneyArrayValue(CONTINUE_LOTTERY_MONEY);
        if (Model.checkEnoughMoney(moneyArrayValue[0], moneyArrayValue[1], moneyArrayValue[2])) {
            UIHandler.createAreaMessageWin(message.getString(), Tool.getStringArrayByVector(vector), new Object[]{GameWorld.myPlayer}, UIAction.getUIActionInstance(), UIDefine.SUB_TYPE_LOTTERY_ITEM, uIHandler);
        }
    }

    public static boolean doPlayMenuSelect(UIHandler uIHandler, String str) {
        if (str.equals(GameText2.STR_USE_GOLD)) {
            String continueLotteryText = getContinueLotteryText();
            if (!Tool.isNullText(continueLotteryText)) {
                short sWaitForTwiceSureUI = UIHandler.waitForTwiceSureUI(GameText.getText(15), continueLotteryText + GameText.STR_MYPET_CHANGE_NAME_ASK, 3);
                uIHandler.close();
                if (sWaitForTwiceSureUI == 20) {
                    return false;
                }
                doPlay((byte) 1);
            }
        }
        return true;
    }

    public static void doPlay(byte b) {
        Message receiveMsg;
        String string;
        Player player = GameWorld.myPlayer;
        if (player == null || GameCanvas.loginLotteryDraw == null) {
            return;
        }
        Message message = new Message(UIHandler.EVENT_ALL_ITEM_UP_SHOP);
        message.putByte(b);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                doPlaySelectMenu(null, player, receiveMsg);
                return;
            }
            int i = receiveMsg.getInt();
            isRun = true;
            isLast = false;
            focusIndex = i;
            nowfocusIndex = 0;
            int i2 = index;
            maxfocusIndex = i + 48 + (i2 != 0 ? 16 - i2 : 0);
            spacecount = (byte) -1;
            if (receiveMsg.getBoolean()) {
                try {
                    string = GameText2.STR_LOGIN_LOTTERYDRAW_REWARD + MsgHandler.processAddItemMsg(receiveMsg, 2);
                } catch (Exception unused) {
                    string = "";
                }
                tempCount = receiveMsg.getInt();
                tempAllCount = receiveMsg.getInt();
                leftCount = tempCount;
            } else {
                player.money1 = receiveMsg.getInt();
                player.money2 = receiveMsg.getInt();
                player.money3 = receiveMsg.getInt();
                player.exp = receiveMsg.getInt();
                tempCount = receiveMsg.getInt();
                tempAllCount = receiveMsg.getInt();
                string = receiveMsg.getString();
                leftCount = tempCount;
            }
            GameCanvas.loginLotteryDraw.count--;
            if (GameCanvas.loginLotteryDraw.count < 0) {
                GameCanvas.loginLotteryDraw.count = 0;
            }
            reWardDesc = string;
        }
    }

    public void initUI() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(160);
        if (uIHandlerCreateUIFromXML == null || uIHandlerCreateUIFromXML.getFrameContainer() == null) {
            return;
        }
        UIObject uIObj = UIObject.getUIObj(uIHandlerCreateUIFromXML);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        uIObj.setLoginLotterDraw(this);
        this.loginLotteryDrawUI = uIHandlerCreateUIFromXML;
        UIHandler.updateDatatoLoginLotteryDraw(uIHandlerCreateUIFromXML, 0);
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.loginLotteryDrawUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
    }

    public boolean handlerMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.loginLotteryDrawUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.loginLotteryDrawUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.loginLotteryDrawUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.loginLotteryDrawUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.loginLotteryDrawUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void logic(int i) {
        if (!isRun) {
            handlerMouse();
            handleKey(i);
        }
        if (isRun) {
            int i2 = nowfocusIndex;
            if (i2 == 0) {
                speed = (byte) 2;
            } else {
                int i3 = maxfocusIndex;
                if (i2 == i3 || i2 == 1 || i2 == i3 - 1) {
                    speed = (byte) 3;
                } else if (i2 == 2 || i2 == i3 - 2) {
                    speed = (byte) 2;
                } else if (i2 == 3 || i2 == i3 - 3) {
                    speed = (byte) 1;
                } else {
                    speed = (byte) 0;
                }
            }
            if (index == 16) {
                index = 0;
            }
            int i4 = maxfocusIndex;
            if (i2 >= i4) {
                isLast = true;
            }
            if (i2 > i4) {
                nowfocusIndex = 0;
            }
            if (spacecount >= speed) {
                if (isLast && index == focusIndex) {
                    isRun = false;
                    UIHandler.alertMessage(reWardDesc);
                    reWardDesc = "";
                    GameCanvas.loginLotteryDraw.allCount = tempAllCount;
                    GameCanvas.loginLotteryDraw.count = tempCount;
                }
                UIHandler uIHandler = this.loginLotteryDrawUI;
                if (uIHandler != null) {
                    UIHandler.updateDatatoLoginLotteryDraw(uIHandler, index);
                }
                index++;
                nowfocusIndex++;
                spacecount = (byte) 0;
            }
            spacecount = (byte) (spacecount + 1);
        }
        if (isEnterHasReWard) {
            UIHandler.alertMessage(reWardDesc);
            isEnterHasReWard = false;
        }
    }

    public LoginLotteryDraw getLoginLotteryDraw(int i) {
        Vector vector = this.vLoginLotteryDraw;
        if (vector == null || vector.size() <= 0 || Tool.isArrayIndexOutOfBounds(i, this.vLoginLotteryDraw)) {
            return null;
        }
        return (LoginLotteryDraw) this.vLoginLotteryDraw.elementAt(i);
    }
}
