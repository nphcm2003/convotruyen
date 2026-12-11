package com.hz.main;

import com.facebook.appevents.AppEventsConstants;
import com.hz.GameMIDlet;
import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Authentication;
import com.hz.core.Country;
import com.hz.core.Define;
import com.hz.core.Mission;
import com.hz.core.NewEscortPoint;
import com.hz.core.Photo;
import com.hz.gui.GWindow;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import com.hz.ui.UIObject;
import com.lori.app.PipActivity;
import java.util.Vector;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.ImageItem;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import kotlinx.serialization.json.internal.JsonReaderKt;

/* JADX INFO: loaded from: classes2.dex */
public class GameForm extends Form implements UIListener, CommandListener, ItemStateListener {
    public static final int FORM_CHANNEL_COUNTRY = 2;
    public static final int FORM_CHANNEL_MAP = 4;
    public static final int FORM_CHANNEL_SERVER = 0;
    public static final int FORM_CHANNEL_TEAM = 5;
    public static final int FORM_CHANNEL_UNION = 3;
    public static final int FORM_CHANNEL_WORLD = 1;
    public static final int MAX_ACTOR_PRICE_MAX = 6;
    public static final int MAX_BIND_PHONE = 12;
    public static final int MAX_CHAT_LEN = 120;
    public static final int MAX_CITY_NAME_LEN = 20;
    public static final int MAX_CITY_SIGN_LEN = 100;
    public static final int MAX_COUNTRY_AFFICHE_LEN = 100;
    public static final int MAX_COUNTRY_NAME_LEN = 12;
    public static final int MAX_FRIEND_REMARDS = 14;
    public static final int MAX_IDCARD_LEN = 18;
    public static final int MAX_LUCKMONEY_COUNT_LEN = 2;
    public static final int MAX_LUCKMONEY_LEN = 5;
    public static final int MAX_MAIL_CONTENT_LEN = 100;
    public static final int MAX_MASTER_MANIFESTO = 100;
    public static final int MAX_NAME_LENGTH = 12;
    public static final int MAX_OTHER_PRICE_MAX = 8;
    public static final int MAX_PET_NAME_LEN = 12;
    public static final int MAX_PHOTO_COMMENT = 50;
    public static final int MAX_PLAYER_CARD_SIGN_COMMENT = 50;
    public static final int MAX_SAFELOCK_PWD_LEN = 6;
    public static final int MAX_SPECIAL_CODE_LEN = 30;
    public static final int MAX_USERNAME_LENGTH = 32;
    public static final int STATUS_IS_BACK = 2;
    private static final int STATUS_IS_CLOSE = 1;
    public static final int STATUS_IS_REFLASH = 4;
    public static final int TYPE_ACTOR_SELL = 51;
    public static final int TYPE_ACTOR_SELL_SEARCH = 57;
    public static final int TYPE_ADD_FRIEND = 36;
    public static final int TYPE_ARMY_LAND = 62;
    public static final int TYPE_BECOME_KING = 61;
    public static final int TYPE_BILL = 41;
    public static final int TYPE_BIND_IDCARD = 68;
    public static final int TYPE_BIND_MAIL = 58;
    public static final int TYPE_BIND_PHONE = 44;
    public static final int TYPE_CANCEL_BIND = 47;
    public static final int TYPE_CHANGE_JOB = 60;
    public static final int TYPE_CHANGE_PASSWORD = 49;
    public static final int TYPE_CHAT = 4;
    public static final int TYPE_CHOICE_LUCKMONEY = 76;
    public static final int TYPE_CITY_NAME = 11;
    public static final int TYPE_CITY_SIGN = 12;
    public static final int TYPE_COUNTRY_AFFICHE = 23;
    public static final int TYPE_COUNTRY_LIST_SEARCH = 77;
    public static final int TYPE_COUNTRY_NAME = 21;
    public static final int TYPE_COUNTRY_STORE_PUT = 30;
    public static final int TYPE_COUNTRY_enterRate = 25;
    public static final int TYPE_COUNTRY_taxRate = 24;
    public static final int TYPE_CREATE_UNION = 34;
    public static final int TYPE_FIND_PASSWORD = 46;
    public static final int TYPE_FRIEND_REMARDS = 67;
    public static final int TYPE_GOODS_AUTO_PROVIDE = 19;
    public static final int TYPE_GOODS_HAND_SELL = 18;
    public static final int TYPE_GOODS_NAME = 17;
    public static final int TYPE_GOODS_PROVIDE = 26;
    public static final int TYPE_GOODS_PURCHASE = 20;
    public static final int TYPE_IMG_CHECK = 64;
    public static final int TYPE_INTEGRAL_BUY = 37;
    public static final int TYPE_KING_CMD = 63;
    public static final int TYPE_LOCK_USER = 48;
    public static final int TYPE_LOGIN = 1;
    public static final int TYPE_LUCKMONEY = 75;
    public static final int TYPE_MAIL_ATTACH_ITEM = 31;
    public static final int TYPE_MAIL_CONTENT = 8;
    public static final int TYPE_MAIL_GM_SEND = 10;
    public static final int TYPE_MAIL_MONEY = 7;
    public static final int TYPE_MAIL_NAME = 9;
    public static final int TYPE_MAIL_REQMONEY = 6;
    public static final int TYPE_MASTER_ACCEPT = 59;
    public static final int TYPE_MOBILE_CMCC_BIND_ACCOUNT = 74;
    public static final int TYPE_MOBILE_TRAFFIC_CARD = 73;
    public static final int TYPE_MODIFY_ACTOR = 42;
    public static final int TYPE_MODIFY_PLAYER = 43;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_PET_CHANGE_NAME = 22;
    public static final int TYPE_PHOTO_ALBUMS_SEARCH = 29;
    public static final int TYPE_PHOTO_COMMENT = 27;
    public static final int TYPE_PHOTO_PREVIEW = 50;
    public static final int TYPE_PLAYER_ACCOUNT_CANCELLATION_CARD = 83;
    public static final int TYPE_PLAYER_ACCOUNT_CANCELLATION_NAME = 82;
    public static final int TYPE_PLAYER_CARD_SIGN = 28;
    public static final int TYPE_PLAYER_IDENTIFY = 71;
    public static final int TYPE_PLAYER_LIST_CARD = 81;
    public static final int TYPE_PLAYER_LIST_CODE = 79;
    public static final int TYPE_PLAYER_LIST_NAME = 80;
    public static final int TYPE_PLAYER_LIST_PHONE = 78;
    public static final int TYPE_PLAYER_NAME = 3;
    public static final int TYPE_PLAYER_RAIDERS = 65;
    public static final int TYPE_PLAYER_SHOP_BUY = 14;
    public static final int TYPE_PLAYER_SHOP_NAME = 16;
    public static final int TYPE_PLAYER_SHOP_PRICE = 15;
    public static final int TYPE_PLAYER_SHOP_SELL = 13;
    public static final int TYPE_PRAIDERS_COM = 66;
    public static final int TYPE_QQ_SAFELOCK_QUESTION = 72;
    public static final int TYPE_REGISTER = 2;
    public static final int TYPE_REGISTER_INVITE = 69;
    public static final int TYPE_REGISTER_INVITE_IDCARD = 70;
    public static final int TYPE_RESET_PASSWORD = 45;
    public static final int TYPE_SAFELOCK_MODIFY = 53;
    public static final int TYPE_SAFELOCK_REMOVE = 54;
    public static final int TYPE_SAFELOCK_SET = 52;
    public static final int TYPE_SAFELOCK_VERIFY = 56;
    public static final int TYPE_SPECIAL_CODE = 40;
    public static final int TYPE_WAR_DECLARE = 32;
    public static final int TYPE_WIN_ACTION_DO = 35;
    public static final int TYPE_WIN_ACTION_WARN = 33;
    static int chatChannelType = 2;
    static String chatTempString = "";
    public static GameForm currentForm = null;
    private static Message inputMsg = null;
    static int luckMoney = 0;
    static int luckMoneyCount = 0;
    static int luckMoneyType = 1;
    ChoiceGroup aChoiceGroup;
    Command actionCmd;
    TextField chatField;
    Model chatPrivateModel;
    Command cmdAddCountry;
    Command cmdAddItem;
    Command cmdAddLuckMoney;
    Command cmdAddMission;
    Command cmdBack;
    Command cmdCancel;
    Command cmdFace;
    Command cmdMenu;
    Command cmdOK;
    Command cmdRefresh;
    Command cmdSend;
    Command cmdUpload;
    Command cmdViewPro;
    Object obj;
    GameForm oldForm;
    int status;
    public int type;
    UIHandler ui;

    private static final int getFormSelectIndexByChannel(int i) {
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 5;
        }
        if (i != 7) {
            return i != 8 ? 1 : 0;
        }
        return 3;
    }

    @Override // javax.microedition.lcdui.ItemStateListener
    public void itemStateChanged(Item item) {
    }

    public static final short getChatChannel(String str) {
        if (str.equals(GameText2.STR_SERVER)) {
            return (short) 8;
        }
        if (str.equals(GameText.STR_WORLD)) {
            return (short) 1;
        }
        if (str.equals(GameText.STR_AREA)) {
            return (short) 2;
        }
        if (str.equals(GameText.STR_COUNTRY)) {
            return (short) 3;
        }
        if (str.equals("Đội")) {
            return (short) 4;
        }
        return str.equals(GameText2.STR_UNION) ? (short) 7 : (short) 2;
    }

    public static final String[] getChatChannelList() {
        return new String[]{GameText2.STR_SERVER, GameText.STR_WORLD, GameText.STR_COUNTRY, GameText2.STR_UNION, GameText.STR_AREA, "Đội"};
    }

    public int getType() {
        return this.type;
    }

    void setStatus(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    public boolean isStatus(int i) {
        return Tool.isBit(i, this.status);
    }

    public UIObject setUI(UIHandler uIHandler) {
        this.ui = uIHandler;
        if (uIHandler != null) {
            return uIHandler.getUIObject();
        }
        return null;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }

    public static Message getInputMsg(int i) {
        Message message = inputMsg;
        if (message == null || message.getType() != i) {
            return null;
        }
        inputMsg.reset();
        return inputMsg;
    }

    private static final void setChatChannel(int i) {
        chatChannelType = i;
    }

    private static final void setLuckMoneyType(int i) {
        luckMoneyType = i;
    }

    public GameForm(int i) {
        this(i, "");
    }

    public GameForm(int i, String str) {
        super(str);
        this.cmdOK = new Command(GameText.getText(23), 6, 1);
        this.cmdMenu = new Command(GameText.STR_CMD_MENU, 6, 1);
        this.cmdCancel = new Command("Hủy", 2, 1);
        this.cmdBack = new Command(GameText.getText(4), 1, 1);
        this.cmdSend = new Command(GameText.STR_MAIL_SEND, 6, 1);
        this.cmdFace = new Command(GameText.STR_CMD_FACE, 1, 2);
        this.cmdAddItem = new Command(GameText.STR_CMD_ADD_ITEM, 1, 2);
        this.cmdAddMission = new Command(GameText.STR_CMD_ADD_MISSSION, 1, 2);
        this.cmdAddLuckMoney = new Command(GameText2.STR_ADDLUCKMONEY, 1, 2);
        this.cmdAddCountry = new Command(GameText.STR_CMD_ADD_COUNTRY, 1, 2);
        this.cmdRefresh = new Command("Làm mới", 1, 2);
        this.cmdViewPro = new Command("查看服务协议", 1, 2);
        this.cmdUpload = new Command(GameText.STR_CMD_UPLOAD, 6, 1);
        this.aChoiceGroup = null;
        this.type = i;
        inputMsg = new Message(i);
    }

    public void setListener() {
        addCommand(this.cmdOK);
        addCommand(this.cmdBack);
        setCommandListener(this);
        setCurrentForm();
    }

    public static Message waitForGameForm(GameForm gameForm) {
        if (gameForm == null) {
            return null;
        }
        GameCanvas.cleanKey();
        GameCanvas.cleanPointerKey();
        while (true) {
            GameCanvas.instance.logic();
            if (!gameForm.isStatus(1)) {
                Tool.sleep(50L);
            } else {
                return getInputMsg(gameForm.getType());
            }
        }
    }

    public static GameForm createIntegralBuyForm() {
        GameForm gameForm = new GameForm(37, GameText.STR_CMD_TYPE_INTEGRAL_BUY);
        gameForm.append(new TextField(GameText.STR_CMD_TYPE_INTEGRAL_BUY_INPUT, "1", 2, 2));
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createAddFriend() {
        GameForm gameForm = new GameForm(36, GameText.STR_CMD_TYPE_ADD_FRIEND);
        gameForm.append(new TextField(null, "", 20, 0));
        ChoiceGroup choiceGroup = new ChoiceGroup(GameText.STR_CMD_TYPE_ADD_FRIEND_INPUT, 1);
        choiceGroup.append("ID", null);
        choiceGroup.setSelectedIndex(choiceGroup.append("Tên", null), true);
        gameForm.append(choiceGroup);
        gameForm.setListener();
        return gameForm;
    }

    private void logicAddFriend(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            String str = form[0];
            byte b = (byte) (Tool.parseInt(form[1], 0) + 1);
            if (b == 1 && !Define.checkID(str)) {
                Utilities.alertForm(GameText.STR_ID_NULL, this);
                return;
            }
            inputMsg.putByte(b);
            inputMsg.putString(str);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createWinActionDo(Country country) {
        GameForm gameForm = new GameForm(35, GameText.STR_TYPE_WIN_ACTION_DO);
        ChoiceGroup choiceGroup = new ChoiceGroup(GameText.STR_TYPE_WIN_ACTION_DO_LEVEL, 1);
        for (int i = 0; i < country.buildingList.size(); i++) {
            byte[] bArr = (byte[]) country.buildingList.elementAt(i);
            if (bArr != null) {
                choiceGroup.append(Define.getBuildingText(bArr[0]) + "(" + ((int) bArr[1]) + ")", null);
            }
        }
        choiceGroup.setSelectedIndex(0, true);
        gameForm.append(choiceGroup);
        ChoiceGroup choiceGroup2 = new ChoiceGroup(GameText.STR_TYPE_WIN_ACTION_DO_ERROR, 1);
        for (int i2 = 0; i2 < country.warnInfoList.size(); i2++) {
            choiceGroup2.append((String) ((Object[]) country.warnInfoList.elementAt(i2))[1], null);
        }
        choiceGroup2.setSelectedIndex(0, true);
        gameForm.append(choiceGroup2);
        gameForm.setListener();
        return gameForm;
    }

    private void logicWinActionDo(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            inputMsg.putInt(Tool.parseInt(form[0], 0));
            inputMsg.putInt(Tool.parseInt(form[1], 0));
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createUnionCreate() {
        GameForm gameForm = new GameForm(34, GameText.STR_TYPE_CREATE_UNION);
        gameForm.append(new TextField(GameText.STR_TYPE_CREATE_UNION_NAME, "", 20, 0));
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createWarWinWarn() {
        GameForm gameForm = new GameForm(33, GameText.STR_TYPE_WIN_ACTION_WARN);
        gameForm.append(new TextField(GameText.STR_TYPE_WIN_ACTION_WARN_TO, "", 100, 0));
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createWarDeclare() {
        GameForm gameForm = new GameForm(32, GameText.STR_TYPE_WAR_DECLARE);
        gameForm.append(new TextField(GameText.STR_MONEY1, AppEventsConstants.EVENT_PARAM_VALUE_NO, 12, 2));
        gameForm.append(new TextField(GameText.STR_MONEY3, AppEventsConstants.EVENT_PARAM_VALUE_NO, 12, 2));
        appendString(gameForm, GameText.STR_TYPE_WAR_DECLARE_INFO1);
        appendString(gameForm, GameText.STR_TYPE_WAR_DECLARE_INFO2);
        gameForm.setListener();
        return gameForm;
    }

    private void logicWarDeclare(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            String str = form[0];
            String str2 = form[1];
            inputMsg.putInt(Tool.parseInt(str, 0));
            inputMsg.putInt(Tool.parseInt(str2, 0));
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createResetPassword(byte b, String str) {
        GameForm gameForm = new GameForm(45, GameText.STR_RESET_PASSWORD);
        gameForm.append(new TextField(GameText2.STR_TYPE_USER_NAME, "", 32, 0));
        if (b == 1) {
            gameForm.append(new TextField(GameText.STR_ENTER_EMAIL_OR_PHONE, "", 100, 0));
            appendString(gameForm, GameText.STR_RESET_PSD_INFO);
            appendString(gameForm, GameText.STR_SURE_BIND_EMAIL_PHONE);
        } else {
            gameForm.append(new TextField(GameText.STR_ENTER_EMAIL, "", 100, 0));
            appendString(gameForm, GameText.STR_RESET_PSD_INFO2);
            appendString(gameForm, str);
        }
        gameForm.setListener();
        return gameForm;
    }

    private void logicResetPassword(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            String str = form[0];
            String str2 = form[1];
            inputMsg.putString(str);
            inputMsg.putString(str2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createFindPassword(byte b, String str) {
        GameForm gameForm = new GameForm(46, GameText.STR_FIND_PASSWORD);
        if (b == 1) {
            gameForm.append(new TextField(GameText.STR_ENTER_EMAIL_OR_PHONE, "", 100, 0));
            appendString(gameForm, GameText.STR_FIND_PSD_EMAIL_PHONE);
            appendString(gameForm, GameText.STR_SURE_BIND_EMAIL_PHONE);
        } else {
            gameForm.append(new TextField(GameText.STR_ENTER_EMAIL, "", 100, 0));
            appendString(gameForm, GameText.STR_FIND_PSD_SEND_TO_EMAIL);
            appendString(gameForm, str);
        }
        gameForm.setListener();
        return gameForm;
    }

    private void logicFindPassword(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                backToGame();
                return;
            }
            inputMsg.putString(form[0]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createChangePassword() {
        GameForm gameForm = new GameForm(49, GameText.STR_TYPE_CHANGE_PASSWORD);
        gameForm.append(new TextField(GameText.STR_ENTER_USERNAME, "", 32, 0));
        gameForm.append(new TextField(GameText.STR_ENTER_PASSWORD, "", 32, 0));
        gameForm.append(new TextField(GameText.STR_ENTER_PASSWORD_AGAIN, "", 32, 0));
        gameForm.append(new TextField(GameText2.STR_ENTER_NEW_PASSWORD_AGAIN, "", 32, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicChangePassword(Command command) {
        if (command == this.cmdOK) {
            Object[] form = Utilities.getForm(this);
            if (form == null || form.length != 4) {
                backToGame();
                return;
            }
            String str = form[0];
            String str2 = form[1];
            String str3 = form[2];
            Object obj = form[3];
            if (Tool.isNullText(str) || Tool.isNullText(str2) || Tool.isNullText(str3)) {
                Utilities.alertForm(GameText2.STR_ENTER_USERNAME_PASSWORD_NOTNULL, this);
                return;
            }
            if (!str.equals(GameWorld.tempUsername) || !str2.equals(GameWorld.tempPassword)) {
                Utilities.alertForm(GameText2.STR_ENTER_TRUE_USERNAME_PASSWORD, this);
                return;
            }
            if (str3.length() < 6 || str3.length() > 32) {
                Utilities.alertForm(GameText.STR_TYPE_REGISTER_PWD, this);
                return;
            }
            if (!str3.equals(obj)) {
                Utilities.alertForm(GameText2.STR_ENTER_NEW_PASSWORD_NOTMATCH, this);
                return;
            }
            if (str3.equals(str2)) {
                Utilities.alertForm(GameText2.STR_ENTER_NEW_PASSWORD_OTHER, this);
                return;
            }
            inputMsg.putString(str);
            inputMsg.putString(str2);
            inputMsg.putString(str3);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createCancelBind(byte b, String str) {
        GameForm gameForm = new GameForm(47, GameText.STR_BIND_CANCEL);
        gameForm.append(new TextField(GameText.STR_ENTER_USERNAME, "", 32, 0));
        gameForm.append(new TextField(GameText.STR_ENTER_PASSWORD, "", 32, 0));
        if (b == 1) {
            appendString(gameForm, GameText.STR_BIND_INFO);
            appendString(gameForm, GameText.STR_SURE_BIND_EMAIL_PHONE);
        } else {
            appendString(gameForm, GameText.STR_BIND_INFO2);
            appendString(gameForm, str);
        }
        gameForm.setListener();
        return gameForm;
    }

    private void logicCancelBind(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            inputMsg.putString(form[0]);
            inputMsg.putString(form[1]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createLockUser() {
        GameForm gameForm = new GameForm(48, GameText.STR_TYPE_LOCK_USER);
        gameForm.append(new TextField(GameText.STR_ENTER_USERNAME, "", 32, 0));
        gameForm.append(new TextField(GameText.STR_TYPE_LOCK_USER_PHONE, "", 12, 2));
        appendString(gameForm, GameText.STR_TYPE_LOCK_USER_INFO1);
        appendString(gameForm, GameText.STR_TYPE_LOCK_USER_INFO2);
        gameForm.setListener();
        return gameForm;
    }

    private void logicLockUser(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            inputMsg.putString(form[0]);
            inputMsg.putString(form[1]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createBindPhone(String str, boolean z) {
        String str2;
        String str3;
        int i;
        if (z) {
            str2 = GameText.STR_TYPE_BIND_PHONE;
            str3 = GameText.STR_TYPE_BIND_PHONE_INPUT;
            i = 44;
        } else {
            str2 = GameText.STR_TYPE_BIND_EMAIL;
            str3 = GameText.STR_TYPE_BIND_EMAIL_INPUT;
            i = 58;
        }
        GameForm gameForm = new GameForm(i, str2);
        gameForm.append(new TextField(str3, str, 100, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicBindPhone(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                backToGame();
                return;
            }
            String str = form[0];
            StringBuffer stringBuffer = new StringBuffer();
            if (this.type == 44 && !Tool.isPhoneString(str, stringBuffer)) {
                Utilities.alertForm(stringBuffer.toString(), this);
                return;
            } else {
                inputMsg.putString(str);
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createModifyActorName(String str) {
        if (!Tool.isNullText(str) && str.length() > 12) {
            str = str.substring(0, 11);
        }
        GameForm gameForm = new GameForm(42, GameText.STR_TYPE_MODIFY_NAME);
        gameForm.append(new TextField(GameText.STR_TYPE_MODIFY_NAME_INFO, str, 12, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicModifyActorName(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                backToGame();
                return;
            }
            String str = form[0];
            if (GameWorld.isTouristActorName(str)) {
                Utilities.alertForm(GameText.STR_NAME_NOT_FIT, this);
                return;
            } else {
                inputMsg.putString(str);
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createModifyPlayerName(String str, String str2) {
        GameForm gameForm = new GameForm(43, GameText.STR_TYPE_MODIFY_ACCCOUNT);
        gameForm.append(new TextField(GameText.STR_ACTOR_MODIFY_NAME_INFO, str, 32, 0));
        if (!Tool.isNullText(GameWorld.tempChangeNameInfo)) {
            gameForm.append(GameWorld.tempChangeNameInfo);
            GameWorld.tempChangeNameInfo = "";
        }
        gameForm.append(new TextField(GameText.STR_ACTOR_MODIFY_PASSWORD_INFO, str2, 32, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicSendLuckMoney(Command command) {
        Message receiveMsg;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 3) {
                backToGame();
                return;
            }
            String str = form[0];
            String str2 = form[1];
            try {
                int i = Integer.parseInt(str);
                int i2 = Integer.parseInt(str2);
                if (i >= 0 && i <= 10000) {
                    if (i2 >= 0 && i2 <= 20) {
                        luckMoney = i;
                        luckMoneyCount = i2;
                        setLuckMoneyType(((ChoiceGroup) get(2)).getSelectedIndex() + 1);
                        int i3 = luckMoneyType;
                        if (2 == i3) {
                            creatChoiceLuckMoneyType();
                            return;
                        }
                        if (MsgHandler.waitForRequest(MsgHandler.createSendLuckMoney(luckMoney, luckMoneyCount, chatChannelType, i3, "123")) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                            if (receiveMsg.getByte() < 0) {
                                UIHandler.errorMessage(receiveMsg.getString());
                                okToGame();
                                return;
                            } else {
                                GameWorld.myPlayer.money1 = receiveMsg.getInt();
                                backToGame();
                                return;
                            }
                        }
                        return;
                    }
                    backToGame();
                    UIHandler.alertMessage(GameText2.STR_LUCKMONEY_COUNT_NOT_FIT);
                    return;
                }
                backToGame();
                UIHandler.alertMessage(GameText2.STR_LUCKMONEY_NOT_FIT);
                return;
            } catch (Exception unused) {
                backToGame();
                UIHandler.alertMessage(GameText2.STR_LUCKMONEY_WARNING);
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    private void logicChoiceRKLTYpe(Command command) {
        String str;
        Message receiveMsg;
        String[] form = Utilities.getForm(this);
        if (form == null || form.length != 1 || (str = form[0]) == null) {
            return;
        }
        String strTrim = str.trim();
        if (command == this.cmdOK) {
            if (strTrim.equals("") || !MsgHandler.waitForRequest(MsgHandler.createSendLuckMoney(luckMoney, luckMoneyCount, chatChannelType, luckMoneyType, strTrim)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return;
            }
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                okToGame();
                return;
            } else {
                GameWorld.myPlayer.money1 = receiveMsg.getInt();
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    private void logicModifyPlayerName(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            String str = form[0];
            String str2 = form[1];
            if (GameWorld.isTouristPlayerName(str)) {
                Utilities.alertForm(GameText.STR_TOURIST_NAME_NOT_FIT, this);
                return;
            }
            inputMsg.putString(str);
            inputMsg.putString(str2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createBillForm(String str, String str2, String str3) {
        GameForm gameForm = new GameForm(41, Utilities.manageString(GameText.STR_TYPE_BILL, "-" + str2));
        gameForm.append(new TextField(GameText.STR_TYPE_BILL_NAME, "", 32, 0));
        gameForm.append(new TextField(GameText.STR_TYPE_BILL_PWD, "", 32, 0));
        if (!Tool.isNullText(str3)) {
            appendString(gameForm, str3);
        }
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createBillForm(String str, String str2) {
        GameForm gameForm = new GameForm(41, Utilities.manageString(GameText.STR_TYPE_BILL, "-" + str));
        gameForm.append(new TextField(GameText.STR_TYPE_BILL_NAME, "", 32, 0));
        gameForm.append(new TextField(GameText.STR_TYPE_BILL_PWD, "", 32, 0));
        if (!Tool.isNullText(str2)) {
            appendString(gameForm, str2);
        }
        gameForm.setListener();
        return gameForm;
    }

    private void logicBill(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            inputMsg.putString(form[0]);
            inputMsg.putString(form[1]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static final void appendString(GameForm gameForm, String str) {
        String[] strArrSplitString;
        String str2;
        if (gameForm == null || (strArrSplitString = Utilities.splitString(str, Utilities.FONT, GameCanvas.SCREEN_WIDTH)) == null) {
            return;
        }
        int i = 0;
        while (i < strArrSplitString.length) {
            String str3 = "";
            if (i < strArrSplitString.length) {
                str2 = strArrSplitString[i];
                i++;
            } else {
                str2 = "";
            }
            if (i < strArrSplitString.length) {
                str3 = strArrSplitString[i];
                i++;
            }
            gameForm.append(new StringItem(str2, str3));
        }
    }

    public static GameForm createMailAttachItem(int i) {
        GameForm gameForm = new GameForm(31, GameText.STR_TYPE_MAIL_ATTACH_ITEM);
        gameForm.append(new TextField(GameText.STR_TYPE_MAIL_ATTACH_ITEM_NUM, i + "", 2, 2));
        gameForm.setListener();
        return gameForm;
    }

    private void logicMailAttachItem(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                backToGame();
                return;
            } else {
                inputMsg.putInt(Tool.parseInt(form[0], 1));
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createCountryStorePut(int i) {
        GameForm gameForm = new GameForm(30, GameText.STR_TYPE_COUNTRY_STORE_PUT);
        gameForm.append(new TextField(GameText.STR_TYPE_MAIL_ATTACH_ITEM_NUM, i + "", 2, 2));
        gameForm.append(new TextField(GameText.STR_TYPE_COUNTRY_STORE_CONVERT, "1", 5, 2));
        gameForm.setListener();
        return gameForm;
    }

    private void logicCountryStorePut(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                return;
            }
            inputMsg.putInt(Tool.parseInt(form[0], 0));
            inputMsg.putInt(Tool.parseInt(form[1], 0));
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createCountrySearch() {
        GameForm gameForm = new GameForm(77, GameText2.STR_TYPE_COUNTRY_LIST_SEARCH);
        gameForm.append(new TextField("", "", 12, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicCountrySearch(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null) {
                backToGame();
                return;
            } else {
                inputMsg.putString(form[0]);
                okToGame(152);
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createActorSellSearch() {
        GameForm gameForm = new GameForm(57, GameText.STR_TYPE_ACTOR_SELL_SEARCH);
        gameForm.append(new TextField("", "", 20, 0));
        ChoiceGroup choiceGroup = new ChoiceGroup(GameText.STR_TYPE_ACTOR_SELL_SEARCH_NAME, 1);
        choiceGroup.append("Tên", null);
        choiceGroup.setSelectedIndex(choiceGroup.append("ID", null), true);
        gameForm.append(choiceGroup);
        gameForm.setListener();
        return gameForm;
    }

    private void logicActorSellSearch(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            inputMsg.putByte((byte) (Tool.parseInt(form[1], 0) + 2));
            inputMsg.putString(form[0]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSearchAlbums() {
        GameForm gameForm = new GameForm(29, GameText.STR_TYPE_PHOTO_ALBUMS_SEARCH);
        gameForm.append(new TextField(GameText.STR_TYPE_PHOTO_ALBUMS_SEARCH_N, "", 20, 0));
        ChoiceGroup choiceGroup = new ChoiceGroup(null, 1);
        int iAppend = choiceGroup.append("Tên", null);
        choiceGroup.append("ID", null);
        choiceGroup.setSelectedIndex(iAppend, true);
        gameForm.append(choiceGroup);
        gameForm.setListener();
        return gameForm;
    }

    private void logicSearchAlbums(Command command) {
        String str;
        String str2;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form != null) {
                int i = 2;
                if (form.length != 2 || (str = form[0]) == null || str.equals("") || (str2 = form[1]) == null || str2.equals("")) {
                    return;
                }
                int i2 = Tool.parseInt(str2, 0);
                if (i2 != 0) {
                    if (i2 != 1) {
                        i = i2;
                    } else {
                        str = "" + Define.getIdByAreaID(str, GameWorld.getPlayerID());
                        i = 1;
                    }
                }
                inputMsg.putInt(i);
                inputMsg.putString(str);
                okToGame();
                return;
            }
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createPetChangeNameForm(String str) {
        return createInputForm(22, GameText.STR_TYPE_PET_CHANGE_NAME, GameText.STR_TYPE_PET_NEW_NAME, str, 12, 0);
    }

    public static GameForm createGoodsPurchaseForm() {
        if (!SafeLock.doSafeLockVerify()) {
            return null;
        }
        GameForm gameForm = new GameForm(20, GameText.STR_TYPE_GOODS_PURCHASE);
        gameForm.append("Nhập đơn giá: ");
        gameForm.append(new TextField(Model.getMoneyText(11) + ":", "", 8, 2));
        gameForm.append(new TextField(Model.getMoneyText(13) + ":", "", 8, 2));
        gameForm.append(new TextField(GameText.STR_TYPE_GOODS_PURCHASE_NUM, "1", 3, 2));
        gameForm.setListener();
        return gameForm;
    }

    private void logicGoodsPurchase(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 3) {
                return;
            }
            int i = Tool.parseInt(form[0], 0);
            int i2 = Tool.parseInt(form[1], 0);
            int i3 = Tool.parseInt(form[2], 1);
            inputMsg.putInt(i);
            inputMsg.putInt(i2);
            inputMsg.putInt(i3);
            okToGame(19);
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createGoodsProvideForm(int i, int i2, int i3) {
        return createInputForm(i2, GameText.STR_TYPE_GOODS_PROVIDE, GameText.STR_TYPE_GOODS_PROVIDE_SEAR_NAME, i + "", i3, 2);
    }

    public static GameForm createGoodsHandSellForm(int i) {
        if (!SafeLock.doSafeLockVerify()) {
            return null;
        }
        GameForm gameForm = new GameForm(18, GameText.STR_TYPE_GOODS_HAND_SELL);
        gameForm.append(new TextField(Model.getMoneyText(11) + GameText.STR_TYPE_GOODS_HAND_SELL_PRICE, "", 8, 2));
        gameForm.append(new TextField(Model.getMoneyText(13) + GameText.STR_TYPE_GOODS_HAND_SELL_PRICE, "", 8, 2));
        if (i > 1) {
            gameForm.append(new TextField(Utilities.manageString(GameText.STR_TYPE_GOODS_HAND_SELL_NUM, i + ""), i + "", 2, 2));
        }
        gameForm.append(GameText.STR_TYPE_GOODS_HAND_SELL_INFO);
        gameForm.setListener();
        return gameForm;
    }

    private void logicGoodsHandSell(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length < 2) {
                return;
            }
            int i = Tool.parseInt(form[0], 0);
            int i2 = Tool.parseInt(form[1], 0);
            int i3 = form.length == 3 ? Tool.parseInt(form[2], 1) : 1;
            inputMsg.putInt(i);
            inputMsg.putInt(i2);
            inputMsg.putInt(i3);
            okToGame(17);
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createGoodsNameForm(String str) {
        return createInputForm(17, GameText.STR_TYPE_GOODS_PROVIDE, GameText.STR_TYPE_GOODS_PROVIDE_SEAR_KEY, str, 20, 0);
    }

    private void logicGoodsName(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                return;
            }
            inputMsg.putString(form[0]);
            okToGame(16);
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createPlayerShopNameForm(String str) {
        return createInputForm(16, GameText.STR_TYPE_PLAYER_SHOP_NAME, GameText.STR_TYPE_PLAYER_SHOP_NAME_ENTER, str, 32, 0);
    }

    public static GameForm createPlayerShopSellForm(int i, int i2, boolean z, short s) {
        GameForm gameForm = new GameForm(13, GameText.STR_TYPE_PLAYER_SHOP_SELL);
        gameForm.append(new TextField("Nhập đơn giá: ", i + "", 8, 2));
        ChoiceGroup choiceGroup = new ChoiceGroup(null, 1);
        choiceGroup.setSelectedIndex(choiceGroup.append(Model.getMoneyText(11), null), true);
        choiceGroup.append(Model.getMoneyText(13), null);
        gameForm.append(choiceGroup);
        if (i2 > 1) {
            gameForm.append(new TextField(Utilities.manageString(GameText.STR_TYPE_PLAYER_SHOP_SELL_NUM, i2 + ""), i2 + "", 2, 2));
        }
        if (z) {
            appendString(gameForm, Utilities.manageString(GameText2.STR_ENCHANT_SHOP_ONE_NEED, ((int) s) + ""));
        }
        gameForm.setListener();
        return gameForm;
    }

    private final void logicPlayerShopSellForm(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length < 2) {
                return;
            }
            int i = 1;
            String str = form[1];
            if (str == null || str.equals("")) {
                return;
            }
            int i2 = Integer.parseInt(str);
            if (i2 == 0) {
                i2 = 11;
            } else if (i2 == 1) {
                i2 = 13;
            }
            int i3 = Tool.parseInt(form[0], 0);
            if (i3 <= 0) {
                return;
            }
            if (form.length != 3 || (i = Tool.parseInt(form[2], 0)) > 0) {
                inputMsg.putInt(i2);
                inputMsg.putInt(i3);
                inputMsg.putInt(i);
                okToGame();
                return;
            }
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createPlayerShopBuyForm(String str, int i) {
        GameForm gameForm = new GameForm(14, GameText.STR_TYPE_PLAYER_SHOP_BUY);
        gameForm.append(new TextField(Utilities.manageString(GameText.STR_TYPE_PLAYER_SHOP_BUY_NAME, new String[]{str, i + ""}), i + "", 2, 2));
        gameForm.setListener();
        return gameForm;
    }

    private final void logicPlayerShopBuyForm(Command command) {
        String str;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1 || (str = form[0]) == null || str.equals("")) {
                return;
            }
            inputMsg.putInt(Tool.parseInt(str, 1));
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createPlayerShopPriceForm(int i, int i2) {
        GameForm gameForm = new GameForm(15, GameText.STR_TYPE_PLAYER_SHOP_PRICE);
        gameForm.append(new TextField("Nhập đơn giá: ", i2 + "", 8, 2));
        ChoiceGroup choiceGroup = new ChoiceGroup(null, 1);
        choiceGroup.append(Model.getMoneyText(11), null);
        choiceGroup.append(Model.getMoneyText(13), null);
        choiceGroup.setSelectedIndex(i > 0 ? 1 : 0, true);
        gameForm.append(choiceGroup);
        gameForm.setListener();
        return gameForm;
    }

    private final void logicPlayerShopPriceForm(Command command) {
        String str;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2 || (str = form[1]) == null || str.equals("")) {
                return;
            }
            int i = Integer.parseInt(str);
            if (i == 0) {
                i = 11;
            } else if (i == 1) {
                i = 13;
            }
            String str2 = form[0];
            if (str2 == null || str2.trim().equals("")) {
                return;
            }
            inputMsg.putInt(i);
            inputMsg.putInt(Tool.parseInt(str2, 1));
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    private final void chatFormTitleUpdate(int i) {
        String name;
        switch (i) {
            case 1:
                name = GameText.STR_WORLD;
                break;
            case 2:
                name = GameText.STR_AREA;
                break;
            case 3:
                name = GameText.STR_COUNTRY;
                break;
            case 4:
                name = "Đội";
                break;
            case 5:
                Model model = this.chatPrivateModel;
                if (model != null) {
                    name = model.getName();
                    if (!Tool.isNullText(this.chatPrivateModel.getRemark())) {
                        name = this.chatPrivateModel.getRemark();
                    }
                    break;
                }
            case 6:
            default:
                name = "";
                break;
            case 7:
                name = GameText2.STR_UNION;
                break;
            case 8:
                name = GameText2.STR_SERVER;
                break;
        }
        setTitle(Utilities.manageString(GameText.STR_TYPE_CHAT_BEGIN, "-" + name));
    }

    public static GameForm createPrivateChatForm(Model model, boolean z) {
        if (model == null) {
            return null;
        }
        return createChatForm(5, model, z);
    }

    public static GameForm createChatForm(int i, boolean z) {
        if (i == 5 && ChatMsg.tempTalkMsgList.size() > 0) {
            return createPrivateChatForm((Model) ChatMsg.tempTalkMsgList.elementAt(0), z);
        }
        if (i == -1) {
            i = chatChannelType;
        }
        if (i == 6 || i == 5) {
            i = 2;
        }
        return createChatForm(i, null, z);
    }

    private static final GameForm createChatForm(int i, Model model, boolean z) {
        ChoiceGroup choiceGroup;
        if (z) {
            UIHandler.closeAllUI();
        }
        GameForm gameForm = new GameForm(4);
        setChatChannel(i);
        gameForm.chatPrivateModel = model;
        gameForm.chatFormTitleUpdate(i);
        String str = chatTempString;
        if (str != null && str.length() >= 120) {
            str = "";
        }
        int iChatPrivateSelect = 0;
        TextField textField = new TextField(GameText.STR_INPUT, str, 120, 0);
        gameForm.chatField = textField;
        gameForm.append(textField);
        gameForm.addCommand(gameForm.cmdSend);
        if (i != 5) {
            String[] chatChannelList = getChatChannelList();
            choiceGroup = new ChoiceGroup(GameText.STR_TYPE_CHAT_CHANNEL_CHOICE, 1, chatChannelList, null);
            int formSelectIndexByChannel = getFormSelectIndexByChannel(chatChannelType);
            if (formSelectIndexByChannel < chatChannelList.length) {
                iChatPrivateSelect = formSelectIndexByChannel;
            }
        } else {
            if (model == null) {
                return null;
            }
            Vector vectorChatPrivateList = ChatMsg.chatPrivateList(model);
            ChoiceGroup choiceGroup2 = new ChoiceGroup(GameText.STR_TYPE_CHAT_PRIVATE_CHOICE, 1);
            while (iChatPrivateSelect < vectorChatPrivateList.size()) {
                Model model2 = (Model) vectorChatPrivateList.elementAt(iChatPrivateSelect);
                String name = model2.getName();
                if (!Tool.isNullText(model2.getRemark())) {
                    name = model2.getRemark() + "(" + model2.getName() + ")";
                }
                choiceGroup2.append(name, null);
                iChatPrivateSelect++;
            }
            iChatPrivateSelect = ChatMsg.chatPrivateSelect(model, vectorChatPrivateList);
            choiceGroup = choiceGroup2;
        }
        choiceGroup.setSelectedIndex(iChatPrivateSelect, true);
        gameForm.append(choiceGroup);
        gameForm.addCommand(gameForm.cmdFace);
        gameForm.addCommand(gameForm.cmdAddItem);
        gameForm.addCommand(gameForm.cmdAddMission);
        gameForm.addCommand(gameForm.cmdAddLuckMoney);
        if (GameWorld.myPlayer != null && GameWorld.myPlayer.getCountryId() > 0) {
            gameForm.addCommand(gameForm.cmdAddCountry);
        }
        gameForm.addCommand(gameForm.cmdBack);
        gameForm.setCommandListener(gameForm);
        gameForm.setCurrentForm();
        return gameForm;
    }

    private static final GameForm createLuckMoneyForm(int i) {
        if (!SafeLock.doSafeLockVerify()) {
            return null;
        }
        UIHandler.closeAllUI();
        GameForm gameForm = new GameForm(75, GameText2.STR_SENDLUCKMONEY);
        setChatChannel(i);
        gameForm.append(new TextField(GameText2.STR_LUCKMONEY, "", 5, 0));
        gameForm.append(new TextField(GameText2.STR_LUCKMONEYCOUNT, "", 2, 0));
        ChoiceGroup choiceGroup = new ChoiceGroup(GameText2.STR_LUCKMONEY_TYPE_CHOICE, 1, new String[]{GameText2.STR_LUCKMONEY_TYPE_PYQ, GameText2.STR_LUCKMONEY_TYPE_RKL, GameText2.STR_LUCKMONEY_TYPE_PJF}, null);
        choiceGroup.setSelectedIndex(luckMoneyType - 1, true);
        gameForm.append(choiceGroup);
        luckMoney = 0;
        luckMoneyCount = 0;
        gameForm.setListener();
        return gameForm;
    }

    private static final GameForm creatChoiceLuckMoneyType() {
        UIHandler.closeAllUI();
        return createInputForm(76, GameText.STR_TYPE_PLAYER_NAME, GameText2.STR_RKL_TYPE_TITLE, "", 120, 0);
    }

    public static GameForm createInputForm(int i, String str, String[] strArr, String[] strArr2, int[] iArr, int[] iArr2) {
        GameForm gameForm = null;
        if (strArr != null && strArr2 != null && iArr != null && iArr2 != null && strArr.length == strArr2.length && strArr.length == iArr.length && strArr.length == iArr2.length) {
            gameForm = new GameForm(i, str);
            for (int i2 = 0; i2 < strArr.length; i2++) {
                gameForm.append(new TextField(strArr[i2], strArr2[i2], iArr[i2], iArr2[i2]));
            }
            gameForm.setListener();
        }
        return gameForm;
    }

    public static GameForm createInputForm(int i, String str, String str2, String str3, int i2, int i3) {
        return createInputForm(i, str, new String[]{str2}, new String[]{str3}, new int[]{i2}, new int[]{i3});
    }

    private void logicChatForm(Command command) {
        String str;
        Model model;
        try {
            Model modelChatPrivateModel = null;
            if (command == this.cmdSend) {
                String[] form = Utilities.getForm(this);
                if (form != null && form.length == 2 && (str = form[0]) != null && !str.trim().equals("")) {
                    ChoiceGroup choiceGroup = (ChoiceGroup) get(1);
                    String string = choiceGroup.getString(choiceGroup.getSelectedIndex());
                    int id = -1;
                    if (chatChannelType == 5 && (model = this.chatPrivateModel) != null) {
                        modelChatPrivateModel = ChatMsg.chatPrivateModel(model, string);
                        if (modelChatPrivateModel != null) {
                            id = modelChatPrivateModel.getId();
                        }
                    } else {
                        chatChannelType = getChatChannel(string);
                    }
                    Player player = GameWorld.myPlayer;
                    if (player == null) {
                        return;
                    }
                    switch (chatChannelType) {
                        case 1:
                            player.clearSettingBit(8);
                            break;
                        case 2:
                            player.clearSettingBit(16);
                            break;
                        case 3:
                            player.clearSettingBit(32);
                            break;
                        case 4:
                            player.clearSettingBit(64);
                            break;
                        case 5:
                            player.clearSettingBit(128);
                            ChatMsg.addTempTalkModel(modelChatPrivateModel);
                            break;
                        case 7:
                            player.clearSettingBit(65536);
                            break;
                        case 8:
                            player.clearSettingBit(Integer.MIN_VALUE);
                            break;
                    }
                    MsgHandler.addSyncMessage(MsgHandler.createChatMsg(chatChannelType, str, id));
                    chatTempString = "";
                    okToGame();
                    return;
                }
                return;
            }
            if (command == this.cmdAddCountry) {
                ChoiceGroup choiceGroup2 = (ChoiceGroup) get(1);
                if (getChatChannel(choiceGroup2.getString(choiceGroup2.getSelectedIndex())) == 8) {
                    backToGame();
                    UIHandler.alertMessage(GameText2.STR_CHATCHANNEL_LIMIT_COUNTRY);
                    return;
                } else {
                    doInsertCountry();
                    return;
                }
            }
            if (command == this.cmdAddItem) {
                ChoiceGroup choiceGroup3 = (ChoiceGroup) get(1);
                if (getChatChannel(choiceGroup3.getString(choiceGroup3.getSelectedIndex())) == 8) {
                    backToGame();
                    UIHandler.alertMessage(GameText2.STR_CHATCHANNEL_LIMIT_ITEM);
                    return;
                } else {
                    UIHandler uIHandlerCreateBagOperateUI = UIHandler.createBagOperateUI((byte) 2, null, null);
                    if (uIHandlerCreateBagOperateUI != null) {
                        uIHandlerCreateBagOperateUI.setListener(this);
                    }
                    okToGame();
                    return;
                }
            }
            if (command == this.cmdAddMission) {
                ChoiceGroup choiceGroup4 = (ChoiceGroup) get(1);
                if (getChatChannel(choiceGroup4.getString(choiceGroup4.getSelectedIndex())) == 8) {
                    backToGame();
                    UIHandler.alertMessage(GameText2.STR_CHATCHANNEL_LIMIT_ITEM);
                    return;
                } else {
                    UIHandler uIHandlerCreatePlayerMissionListUI = UIHandler.createPlayerMissionListUI((byte) 1, 12);
                    if (uIHandlerCreatePlayerMissionListUI != null) {
                        uIHandlerCreatePlayerMissionListUI.setListener(this);
                    }
                    okToGame();
                    return;
                }
            }
            if (command == this.cmdAddLuckMoney) {
                ChoiceGroup choiceGroup5 = (ChoiceGroup) get(1);
                String string2 = choiceGroup5.getString(choiceGroup5.getSelectedIndex());
                getChatChannel(string2);
                createLuckMoneyForm(getChatChannel(string2));
                return;
            }
            if (command == this.cmdFace) {
                UIHandler uIHandlerCreateFaceUI = UIHandler.createFaceUI();
                if (uIHandlerCreateFaceUI != null) {
                    uIHandlerCreateFaceUI.setListener(this);
                }
                okToGame();
                return;
            }
            if (command == this.cmdBack) {
                TextField textField = this.chatField;
                if (textField != null) {
                    chatTempString = textField.getString();
                }
                backToGame();
            }
        } catch (Exception unused) {
        }
    }

    public static GameForm createCountryTaxRate(int i) {
        GameForm gameForm = new GameForm(24, GameText.STR_TYPE_COUNTRY_TAXRATE);
        gameForm.append(new TextField(GameText.STR_TYPE_COUNTRY_TAXRATE_NUM, "" + i, 3, 2));
        appendString(gameForm, GameText.STR_COUNTRY_PRICE_ADUST_INFO);
        gameForm.setListener();
        return gameForm;
    }

    private void logicSpecialCodeForm(Command command) {
        String str;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length < 1 || (str = form[0]) == null || str.equals("")) {
                return;
            }
            okToGame(-1);
            if (GameWorld.doSpecialCode(str)) {
                Object obj = this.obj;
                if (obj != null && (obj instanceof ServerInfo)) {
                    ((ServerInfo) obj).isNeedSpecialCode = false;
                }
                notifyFormQuit(35);
                return;
            }
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    private void logicInputStringForm(Command command) {
        String str;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length < 1 || (str = form[0]) == null || str.equals("")) {
                return;
            }
            inputMsg.putString(str);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    private void logicInputIntForm(Command command, int i) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                return;
            }
            inputMsg.putInt(Tool.parseInt(form[0], i));
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createkingCommandForm() {
        GameForm gameFormCreateInputForm = createInputForm(63, GameText.STR_COUNTRY_BOOK_USE, GameText.STR_KING_COMMAND_COUNT_INFO, "", 12, 2);
        appendString(gameFormCreateInputForm, GameText.STR_KING_COMMAND_COUNT_EXPLAIN);
        return gameFormCreateInputForm;
    }

    public static GameForm createPlayerNameForm(String str) {
        return createInputForm(3, GameText.STR_TYPE_PLAYER_NAME, GameText.STR_TYPE_MODIFY_NAME_INFO, str, 12, 0);
    }

    public static GameForm createCountryNameForm(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        return createInputForm(21, str, GameText.STR_TYPE_COUNTRY_NAME, str2, 12, 0);
    }

    private void logicCountryName(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                backToGame();
                return;
            }
            String str = form[0];
            if (str == null || str.trim().equals("")) {
                return;
            }
            if (!Utilities.checkName(str)) {
                Utilities.alertForm(GameText.STR_ERROR_CHAR, this);
                return;
            } else {
                inputMsg.putString(str);
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSpecialCodeForm(String str) {
        return createInputForm(40, GameText.STR_INPUT, str, "", 30, 0);
    }

    private void logicPlayerName(Command command) {
        String str;
        String[] form = Utilities.getForm(this);
        if (form == null || form.length != 1 || (str = form[0]) == null) {
            return;
        }
        String strTrim = str.trim();
        if (command == this.cmdOK) {
            if (strTrim.equals("") || !Utilities.checkName(strTrim)) {
                Utilities.alertForm(GameText.STR_ERROR_CHAR, this);
                return;
            } else {
                inputMsg.putString(strTrim);
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            inputMsg.putString(strTrim);
            backToGame();
        }
    }

    public static GameForm createLoginForm(String str, String str2) {
        GameForm gameForm = new GameForm(1, GameText.STR_TYPE_LOGIN);
        gameForm.append(new TextField(GameText.STR_TYPE_LOGIN_NAME, str, 32, 0));
        gameForm.append(new TextField(GameText.STR_TYPE_LOGIN_PWD, str2, 32, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicLogin(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                backToGame();
                return;
            }
            GameWorld.tempUsername = form[0].trim();
            if (Tool.isNullText(GameWorld.tempUsername)) {
                Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                return;
            }
            GameWorld.tempPassword = form[1].trim();
            if (Tool.isNullText(GameWorld.tempPassword)) {
                Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                return;
            } else {
                okToGame(31);
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSendGMMail() {
        GameForm gameForm = new GameForm(10, "Liên hệ CS");
        gameForm.append(new TextField(GameText.STR_TYPE_MAIL_GM_SEND_QUESTION, "", 100, 0));
        ChoiceGroup choiceGroup = new ChoiceGroup(null, 1);
        int iAppend = choiceGroup.append(GameText2.STR_GM_EMAIL_ASK, null);
        choiceGroup.append(GameText2.STR_GM_EMAIL_APPEAR, null);
        choiceGroup.append(GameText2.STR_GM_EMAIL_RECHARGE_QUESTION, null);
        choiceGroup.append("Ý kiến", null);
        choiceGroup.setSelectedIndex(iAppend, true);
        gameForm.append(choiceGroup);
        gameForm.setListener();
        return gameForm;
    }

    private void logicMailGM(Command command) {
        String str;
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2 || (str = form[1]) == null || str.equals("")) {
                return;
            }
            int i = Tool.parseInt(str, 0);
            String str2 = form[0];
            if (str2 == null || str2.equals("")) {
                Utilities.alertForm(GameText2.STR_GM_EMAIL_CONTEXT_NOT_NULL, this);
                return;
            }
            inputMsg.putInt(i);
            inputMsg.putString(str2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSendMailName(String str, int i) {
        GameForm gameForm = new GameForm(9, GameText.STR_TYPE_MAIL_NAME);
        gameForm.append(new TextField(GameText.STR_TYPE_MAIL_NAME_ENTER, str, 20, 0));
        ChoiceGroup choiceGroup = new ChoiceGroup(null, 1);
        choiceGroup.append("Tên", null);
        choiceGroup.append("ID", null);
        choiceGroup.setSelectedIndex(i == 3 ? 1 : 0, true);
        gameForm.append(choiceGroup);
        gameForm.setListener();
        return gameForm;
    }

    private void logicMailName(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form != null) {
                int i = 2;
                if (form.length == 2) {
                    String str = form[0];
                    int i2 = Tool.parseInt(form[1], 0);
                    if (i2 != 0) {
                        if (i2 != 1) {
                            i = i2;
                        } else {
                            if (!Define.checkID(str)) {
                                Utilities.alertForm(GameText.STR_ID_NULL, this);
                                return;
                            }
                            i = 3;
                        }
                    }
                    inputMsg.putString(str);
                    inputMsg.putInt(i);
                    okToGame();
                    return;
                }
            }
            backToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSendMailContent(String str) {
        return createInputForm(8, GameText.STR_TYPE_MAIL_CONTENT, GameText.STR_TYPE_MAIL_CONTENT_ENTER, str, 100, 0);
    }

    private void logicMailContent(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                return;
            }
            inputMsg.putString(form[0]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSendMailMoney(int i, int i2) {
        return createInputForm(7, GameText.STR_TYPE_MAIL_MONEY, new String[]{Utilities.manageString(GameText.STR_TYPE_MAIL_MONEY_ENTER, Model.getMoneyText(11) + ":"), Utilities.manageString(GameText.STR_TYPE_MAIL_MONEY_ENTER, Model.getMoneyText(13) + ":")}, new String[]{i + "", i2 + ""}, new int[]{20, 20}, new int[]{2, 2});
    }

    private void logicMailMoney(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                return;
            }
            int i = Tool.parseInt(form[0], 0);
            int i2 = Tool.parseInt(form[1], 0);
            inputMsg.putInt(i);
            inputMsg.putInt(i2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSendMailReqMoney(int i, int i2) {
        return createInputForm(6, GameText.STR_TYPE_MAIL_REQMONEY, new String[]{Utilities.manageString(GameText.STR_TYPE_MAIL_MONEY_ENTER, Model.getMoneyText(11) + ":"), Utilities.manageString(GameText.STR_TYPE_MAIL_MONEY_ENTER, Model.getMoneyText(13) + ":")}, new String[]{i + "", i2 + ""}, new int[]{20, 20}, new int[]{2, 2});
    }

    private void logicMailReqMoney(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                return;
            }
            int i = Tool.parseInt(form[0], 0);
            int i2 = Tool.parseInt(form[1], 0);
            inputMsg.putInt(i);
            inputMsg.putInt(i2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createPhotoPreviewForm(Photo photo) {
        GameForm gameForm = new GameForm(50);
        if (photo == null) {
            gameForm.setTitle(Utilities.manageString(GameText.STR_TYPE_PHOTO_PREVIEW, JsonReaderKt.NULL));
        } else {
            Image image = photo.viewImage;
            int dataLength = photo.getDataLength();
            gameForm.setTitle(Utilities.manageString(GameText.STR_TYPE_PHOTO_PREVIEW, image.getWidth() + "x" + image.getHeight() + "," + (dataLength / 1024) + "." + ((dataLength % 1024) / 100) + "K"));
            gameForm.append(new ImageItem("", Utilities.zoomImage(image, (PipActivity.disWidth / 320) * image.getWidth(), (PipActivity.disHeight / NewEscortPoint.STANDARD_HEIGHT) * image.getHeight(), true), 0, "(Trống)"));
        }
        gameForm.addCommand(gameForm.cmdUpload);
        gameForm.addCommand(gameForm.cmdBack);
        gameForm.setCommandListener(gameForm);
        gameForm.setCurrentForm();
        return gameForm;
    }

    private void logicPhotoForm(Command command) {
        if (command == this.cmdUpload) {
            okToGame();
            Photo photo = (Photo) this.obj;
            if (Photo.phototype == 0) {
                photo.doUploadPhoto();
                return;
            } else {
                if (1 == Photo.phototype) {
                    Authentication.doUploadIdentify(photo.getImgData(), photo.imgType);
                    return;
                }
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createRegisterForm() {
        GameForm gameForm = new GameForm(2, GameText.STR_TYPE_REGISTER);
        gameForm.append(new TextField(GameText.STR_TYPE_REGISTER_NAME, GameWorld.tempUsername, 32, 0));
        gameForm.append(new TextField(GameText.STR_TYPE_REGISTER_PWD, GameWorld.tempPassword, 32, 0));
        gameForm.setListener();
        return gameForm;
    }

    private void logicRegister(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length < 2) {
                backToGame();
                return;
            }
            GameWorld.tempUsername = form[0].trim();
            if (Tool.isNullText(GameWorld.tempUsername)) {
                Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                return;
            }
            GameWorld.tempPassword = form[1].trim();
            if (Tool.isNullText(GameWorld.tempPassword)) {
                Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                return;
            } else {
                okToGame(32);
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createCountryEnterRateModify(int i, int i2) {
        return createInputForm(25, GameText.STR_TYPE_COUNTRY_ENTER_RATE, new String[]{Utilities.manageString(GameText.STR_TYPE_COUNTRY_ENTER_RATE_CON, new String[]{Model.getMoneyText(11), "100"}), Utilities.manageString(GameText.STR_TYPE_COUNTRY_ENTER_RATE_CON, new String[]{Model.getMoneyText(13), "100000"})}, new String[]{i + "", i2 + ""}, new int[]{10, 10}, new int[]{2, 2});
    }

    private void logicCountryEnterRateModify(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                return;
            }
            String str = form[0];
            String str2 = form[1];
            inputMsg.putString(str);
            inputMsg.putString(str2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSafeLockSetForm() {
        GameForm gameForm = new GameForm(52, GameText.STR_TYPE_SAFELOCK_SET);
        gameForm.append(new TextField(GameText.STR_TYPE_SAFELOCK_SET_PWD, "", 6, 2));
        appendString(gameForm, "Cài mã an toàn cần đăng kí số điện thoại hoặc email trước \nKhóa an toàn có tác dụng với mọi nhân vật trong tài khoản.\nMỗi lần đăng nhập tài khoản đều phải nhập khóa an toàn mới có thể tiến hành các thao tác quan trọng với nhân vật và tài sản.\nVí dụ:  Trước khi nhập khóa an toàn, không thể vứt bỏ trang bị hoặc dùng Vàng để giao dịch.\n");
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createUseByOneKayForm() {
        GameForm gameForm = new GameForm(52, "");
        gameForm.append(new TextField(GameText2.STR_USE_BY_ONE_KEY_NUM, "", 6, 2));
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createSafeLockModifForm() {
        GameForm gameForm = new GameForm(53, GameText.STR_TYPE_SAFELOCK_MODIFY);
        gameForm.append(new TextField(GameText.STR_TYPE_SAFELOCK_MODIFY_OLD_PWD, "", 6, 2));
        gameForm.append(new TextField(GameText.STR_TYPE_SAFELOCK_MODIFY_NEW_PWD, "", 6, 2));
        appendString(gameForm, GameText.STR_SAFELOCK_EXPLAIN);
        gameForm.setListener();
        return gameForm;
    }

    private void logicSafeLockModifyForm(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length < 2) {
                return;
            }
            String str = form[0];
            String str2 = form[1];
            inputMsg.putString(str);
            inputMsg.putString(str2);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static GameForm createSafeLockRemoveForm() {
        GameForm gameForm = new GameForm(54, GameText.STR_TYPE_SAFELOCK_REMOVE);
        gameForm.append(new TextField(GameText.STR_TYPE_SAFELOCK_REMOVE_PWD, "", 6, 2));
        appendString(gameForm, GameText.STR_TYPE_SAFELOCK_REMOVE_INFO);
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createSafeLockVerifyForm() {
        GameForm gameForm = new GameForm(56, GameText.STR_TYPE_SAFELOCK_VERIFY);
        gameForm.append(new TextField(GameText.STR_TYPE_SAFELOCK_REMOVE_PWD, "", 6, 2));
        appendString(gameForm, GameText.STR_TYPE_SAFELOCK_VERIFY_INFO);
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createImgCheckLoginForm(byte[] bArr, byte b) {
        GameForm gameForm = new GameForm(64, GameText.STR_IMG_CHECK_LOGIN);
        Image imageLoadColorImage = Utilities.loadColorImage(bArr, null);
        int width = imageLoadColorImage.getWidth();
        int height = imageLoadColorImage.getHeight();
        gameForm.append(new ImageItem("", Utilities.zoomImage(imageLoadColorImage, (PipActivity.disWidth / 320) * width, (PipActivity.disHeight / NewEscortPoint.STANDARD_HEIGHT) * height, true), 0, "(Trống)"));
        gameForm.append(new TextField(GameText.STR_IMG_CHECK_LOGIN_INFO, "", 30, 0));
        gameForm.addCommand(gameForm.cmdRefresh);
        gameForm.setListener();
        return gameForm;
    }

    private void logicImgCheckLoginForm(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                return;
            }
            inputMsg.putString(form[0]);
            okToGame();
            return;
        }
        if (command == this.cmdRefresh) {
            backToGame();
            setStatus(true, 4);
        } else if (command == this.cmdBack) {
            backToGame();
            setStatus(true, 2);
        }
    }

    public static GameForm createFriendsRemards() {
        GameForm gameFormCreateInputForm = createInputForm(67, GameText2.STR_FRIEND_REMARDS, GameText2.STR_FRIEND_REMARDS_INFO, "", 14, 0);
        appendString(gameFormCreateInputForm, GameText2.STR_CHANGE_REMARDS_INFO);
        return gameFormCreateInputForm;
    }

    public void logicFriendsRemards(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 1) {
                return;
            }
            inputMsg.putString(form[0]);
            okToGame();
            return;
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public void logicIdentity(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                return;
            }
            String str = form[0];
            String str2 = form[1];
            if (Tool.isNullText(str)) {
                Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                return;
            } else {
                if (Tool.isNullText(str2)) {
                    Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                    return;
                }
                inputMsg.putString(str);
                inputMsg.putString(str2);
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public void logic() {
        Command command = this.actionCmd;
        this.actionCmd = null;
        switch (this.type) {
            case 1:
                logicLogin(command);
                break;
            case 2:
                logicRegister(command);
                break;
            case 3:
                logicPlayerName(command);
                break;
            case 4:
                logicChatForm(command);
                break;
            case 5:
            case 11:
            case 12:
            case 16:
            case 22:
            case 23:
            case 24:
            case 27:
            case 28:
            case 33:
            case 34:
            case 38:
            case 39:
            case 52:
            case 54:
            case 55:
            case 56:
            case 59:
            case 60:
            case 61:
            case 62:
            case 65:
            case 66:
            case 69:
            case 70:
            case 72:
            case 73:
            case 74:
            default:
                logicInputStringForm(command);
                break;
            case 6:
                logicMailReqMoney(command);
                break;
            case 7:
                logicMailMoney(command);
                break;
            case 8:
                logicMailContent(command);
                break;
            case 9:
                logicMailName(command);
                break;
            case 10:
                logicMailGM(command);
                break;
            case 13:
                logicPlayerShopSellForm(command);
                break;
            case 14:
                logicPlayerShopBuyForm(command);
                break;
            case 15:
                logicPlayerShopPriceForm(command);
                break;
            case 17:
                logicGoodsName(command);
                break;
            case 18:
                logicGoodsHandSell(command);
                break;
            case 19:
            case 26:
                logicInputIntForm(command, 1);
                break;
            case 20:
                logicGoodsPurchase(command);
                break;
            case 21:
                logicCountryName(command);
                break;
            case 25:
                logicCountryEnterRateModify(command);
                break;
            case 29:
                logicSearchAlbums(command);
                break;
            case 30:
                logicCountryStorePut(command);
                break;
            case 31:
                logicMailAttachItem(command);
                break;
            case 32:
                logicWarDeclare(command);
                break;
            case 35:
                logicWinActionDo(command);
                break;
            case 36:
                logicAddFriend(command);
                break;
            case 37:
                logicInputIntForm(command, 0);
                break;
            case 40:
                logicSpecialCodeForm(command);
                break;
            case 41:
                logicBill(command);
                break;
            case 42:
                logicModifyActorName(command);
                break;
            case 43:
                logicModifyPlayerName(command);
                break;
            case 44:
            case 58:
                logicBindPhone(command);
                break;
            case 45:
                logicResetPassword(command);
                break;
            case 46:
                logicFindPassword(command);
                break;
            case 47:
                logicCancelBind(command);
                break;
            case 48:
                logicLockUser(command);
                break;
            case 49:
                logicChangePassword(command);
                break;
            case 50:
                logicPhotoForm(command);
                break;
            case 51:
                logicInputIntForm(command, 0);
                break;
            case 53:
                logicSafeLockModifyForm(command);
                break;
            case 57:
                logicActorSellSearch(command);
                break;
            case 63:
                logicInputIntForm(command, 0);
                break;
            case 64:
                logicImgCheckLoginForm(command);
                break;
            case 67:
                logicFriendsRemards(command);
                break;
            case 68:
                logicBindIDCard(command);
                break;
            case 71:
                logicIdentity(command);
                break;
            case 75:
                logicSendLuckMoney(command);
                break;
            case 76:
                logicChoiceRKLTYpe(command);
                break;
            case 77:
                logicCountrySearch(command);
                break;
        }
    }

    protected void backToGame() {
        GameMIDlet.display.setCurrent(GameCanvas.instance);
        setStatus(true, 1);
        currentForm = null;
        inputMsg = null;
        notifyFormQuit(29);
    }

    protected void okToGame(int i) {
        GameMIDlet.display.setCurrent(GameCanvas.instance);
        setStatus(true, 1);
        currentForm = null;
        notifyFormQuit(i);
    }

    protected void okToGame() {
        okToGame(30);
    }

    private void notifyFormQuit(int i) {
        UIHandler uIHandler = this.ui;
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(i);
        }
    }

    @Override // javax.microedition.lcdui.CommandListener
    public void commandAction(Command command, Displayable displayable) {
        this.actionCmd = command;
    }

    private final void insertChatMsg(String str, boolean z) {
        TextField textField;
        if (Tool.isNullText(str) || (textField = this.chatField) == null) {
            return;
        }
        String string = textField.getString();
        if (string.length() < 120 - str.length()) {
            if (z) {
                com.lori.common.Tool.setTextField(this.chatField, string + str);
                return;
            }
            this.chatField.setString(string + str);
        }
    }

    public void setCurrentForm() {
        GameForm gameForm = currentForm;
        if (gameForm != null && gameForm != this) {
            gameForm.setStatus(true, 1);
        }
        currentForm = this;
        GameMIDlet.display.setCurrent(this);
    }

    public void doInsertMission(Mission mission) {
        if (mission == null) {
            return;
        }
        insertChatMsg(PowerString.makeMissionString(mission.getId()), false);
        setCurrentForm();
    }

    public void doInsertItem(com.hz.core.Item item) {
        if (item == null) {
            UIHandler.alertMessage(GameText.STR_NOT_SELECT_ITEM);
        } else {
            insertChatMsg(PowerString.makeBagString(item.slotPos), false);
            setCurrentForm();
        }
    }

    public void doInsertFace(int i) {
        insertChatMsg(PowerString.makeFaceString(i), false);
        setCurrentForm();
    }

    public void doInsertCountry() {
        insertChatMsg(PowerString.makeCountryString(), true);
    }

    private final void processFaceLayer(UIHandler uIHandler, int i) {
        GWindow gWindow;
        if (i == 1) {
            uIHandler.close();
            setCurrentForm();
        } else {
            if (i != 0 || (gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIHandler.EVENT_FACE_WINDOW)) == null) {
                return;
            }
            uIHandler.close();
            doInsertFace(gWindow.focusIndex);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        int type = uIHandler.getType();
        if (type == 37) {
            UIAction.processPlayerMissionListLayer(uIHandler, i, this);
        } else if (type == 96) {
            UIAction.processBagOperateLayer(uIHandler, i, this);
        } else {
            if (type != 106) {
                return;
            }
            processFaceLayer(uIHandler, i);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        uIHandler.close();
    }

    public static GameForm createBindIDCard() {
        GameForm gameForm = new GameForm(68, GameText2.STR_BAND_IDCARD);
        gameForm.append(new TextField(GameText2.STR_TYPE_REGISTER_REALNAME, GameWorld.tempRealName, 100, 0));
        gameForm.append(new TextField("Nhập số CMND", GameWorld.tempIDCard, 18, 0));
        appendString(gameForm, GameText2.STR_BAND_IDCARD_INFO);
        gameForm.setListener();
        return gameForm;
    }

    public void logicBindIDCard(Command command) {
        if (command == this.cmdOK) {
            String[] form = Utilities.getForm(this);
            if (form == null || form.length != 2) {
                return;
            }
            String str = form[0];
            String str2 = form[1];
            if (Tool.isNullText(str)) {
                Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                return;
            } else {
                if (Tool.isNullText(str2)) {
                    Utilities.alertForm(GameText.STR_NULL_ENTER, this);
                    return;
                }
                inputMsg.putString(str);
                inputMsg.putString(str2);
                okToGame();
                return;
            }
        }
        if (command == this.cmdBack) {
            backToGame();
        }
    }

    public static final GameForm createIdentifyForm(Authentication authentication) {
        GameForm gameForm;
        if (authentication.isUpdate) {
            gameForm = new GameForm(71, GameText2.STR_IDENTIFY_AUTHENTICATION_CHANGE);
        } else {
            gameForm = new GameForm(71, GameText2.STR_IDENTIFY_AUTHENTICATION);
        }
        gameForm.append(new TextField(GameText2.STR_IDENTIFY_INPUT_ID, authentication.cardNum, 100, 0));
        gameForm.append(new TextField(GameText2.STR_IDENTIFY_INPUT_ENDDATE, authentication.cardDate, 100, 0));
        appendString(gameForm, GameText2.STR_IDENTIFY_INPUT_ENDDATE_INFO);
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createRegisterInviteForm(String str) {
        GameForm gameForm = new GameForm(69, GameText.STR_TYPE_REGISTER);
        gameForm.append(new TextField(GameText2.STR_TYPE_USER_NAME, GameWorld.tempUsername, 12, 0));
        if (!Tool.isNullText(GameWorld.tempRegisterInfo)) {
            gameForm.append(GameWorld.tempRegisterInfo);
            GameWorld.tempRegisterInfo = "";
        }
        gameForm.append(new TextField(GameText.STR_TYPE_REGISTER_PWD, GameWorld.tempPassword, 12, 0));
        gameForm.append(new TextField(str, "", 9, 2));
        appendString(gameForm, GameText2.STR_REFISTER_INFO);
        appendString(gameForm, GameText2.STR_INVITE_INFO);
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createRegisterForm2(String str, String str2) {
        GameForm gameForm = new GameForm(2, GameText.STR_TYPE_REGISTER);
        gameForm.append(new TextField(GameText2.STR_TYPE_USER_NAME, GameWorld.tempUsername, 12, 0));
        if (!Tool.isNullText(GameWorld.tempRegisterInfo)) {
            gameForm.append(GameWorld.tempRegisterInfo);
            GameWorld.tempRegisterInfo = "";
        }
        gameForm.append(new TextField(GameText.STR_TYPE_REGISTER_PWD, GameWorld.tempPassword, 12, 0));
        gameForm.append(new TextField(str, GameWorld.tempRealName, 100, 0));
        gameForm.append(new TextField(str2, GameWorld.tempIDCard, 18, 0));
        appendString(gameForm, GameText2.STR_REFISTER_INFO);
        gameForm.setListener();
        return gameForm;
    }

    public static GameForm createRegisterInviteForm2(String str, String str2, String str3) {
        GameForm gameForm = new GameForm(70, GameText.STR_TYPE_REGISTER);
        gameForm.append(new TextField(GameText2.STR_TYPE_USER_NAME, GameWorld.tempUsername, 12, 0));
        if (!Tool.isNullText(GameWorld.tempRegisterInfo)) {
            gameForm.append(GameWorld.tempRegisterInfo);
            GameWorld.tempRegisterInfo = "";
        }
        gameForm.append(new TextField(GameText.STR_TYPE_REGISTER_PWD, GameWorld.tempPassword, 12, 0));
        gameForm.append(new TextField(str, GameWorld.tempRealName, 100, 0));
        gameForm.append(new TextField(str2, GameWorld.tempIDCard, 18, 0));
        gameForm.append(new TextField(str3, "", 9, 2));
        appendString(gameForm, GameText2.STR_REFISTER_INFO);
        appendString(gameForm, GameText2.STR_INVITE_INFO);
        gameForm.setListener();
        return gameForm;
    }
}
