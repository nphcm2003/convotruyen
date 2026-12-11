package com.hz.test;

import com.facebook.appevents.AppEventsConstants;
import com.hz.GameMIDlet;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Mail;
import com.hz.gui.GContainer;
import com.hz.gui.GIcon;
import com.hz.gui.GWidget;
import com.hz.main.GameCanvas;
import com.hz.main.GameForm;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.util.Vector;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextField;

/* JADX INFO: loaded from: classes2.dex */
public class TestForm extends GameForm implements CommandListener {
    public static final int TYPE_ATTRIBUTE = 115;
    public static final int TYPE_BACK_SPRITE = 109;
    public static final int TYPE_BATTLE_ANI = 106;
    public static final int TYPE_CHEAT_CODE = 102;
    public static final int TYPE_HOUSE_SPRITE = 110;
    public static final int TYPE_JUMP_MAP = 100;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_NOTICE_POWERMSG = 114;
    public static final int TYPE_PET_SPRITE = 111;
    public static final int TYPE_SEND_GM_MAIL = 108;
    public static final int TYPE_SEND_MAIL = 107;
    public static final int TYPE_SHOP = 105;
    public static final int TYPE_SKILL_SHOP = 104;
    public static final int TYPE_SYSTEM_MAIL = 112;
    public static final int TYPE_TEST_WORLDMESSAGE = 113;
    public static final int TYPE_XML_UI = 101;
    Command actionCmd;
    Command cmd_back;
    Command cmd_ok;

    public TestForm(int i) {
        super(i);
        this.cmd_ok = new Command("确定", 6, 1);
        this.cmd_back = new Command(TestWorldMenu.TEXT_BACK, 1, 1);
        init();
    }

    private void init() {
        String str;
        String str2;
        int i = this.type;
        String str3 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        switch (i) {
            case 100:
                setTitle("地图跳转");
                append(new TextField("地图ID", "5", 20, 0));
                append(new TextField("GX", "10", 20, 0));
                append(new TextField("GY", "10", 20, 0));
                append(new TextField("mini", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 0));
                break;
            case 101:
                setTitle(TestWorldMenu.TEXT_XML_UI_TEST);
                append(new TextField("脚本ID(*.xml):", "", 20, 0));
                break;
            case 102:
                setTitle("作弊指令");
                append(new TextField("请输入指令内容", "", 100, 0));
                break;
            case 104:
                setTitle("技能商店");
                append(new TextField("技能商店ID:", "", 20, 0));
                break;
            case 105:
                setTitle("商店");
                append(new TextField("商店ID:", "", 20, 0));
                break;
            case 106:
                setTitle("动画调试");
                append(new TextField("怪物ID(.xml)", "", 20, 0));
                append(new TextField("方式(0=近身,1=远程)", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 0));
                append(new TextField("站位(0=左边,1=右边)", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 0));
                break;
            case 107:
                setTitle("发邮件");
                ChoiceGroup choiceGroup = new ChoiceGroup("收件人:", 1);
                choiceGroup.append("收件人ID", null);
                int iAppend = choiceGroup.append("收件人名字", null);
                choiceGroup.append("收件人UID", null);
                choiceGroup.setSelectedIndex(iAppend, true);
                append(choiceGroup);
                append(new TextField("", "", 20, 0));
                append(new TextField("内容:", "", Integer.MAX_VALUE, 0));
                append("赠送:");
                append(new TextField("金:", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 2));
                append(new TextField("银:", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 2));
                append(new TextField("铜:", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 2));
                append("付费:");
                append(new TextField("金:", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 2));
                append(new TextField("银:", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 2));
                append(new TextField("铜:", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 2));
                break;
            case 108:
                setTitle("发客服邮件");
                ChoiceGroup choiceGroup2 = new ChoiceGroup("标签:", 1);
                int iAppend2 = choiceGroup2.append("BUG", null);
                choiceGroup2.append("充值", null);
                choiceGroup2.setSelectedIndex(iAppend2, true);
                append(choiceGroup2);
                append(new TextField("内容:", "", Integer.MAX_VALUE, 0));
                break;
            case 109:
                setTitle(TestWorldMenu.TEXT_CLOAK_TEST);
                append(new TextField("精灵ID(sprite_110*.xml)", "", 20, 0));
                if (GameWorld.myPlayer != null) {
                    str = "" + ((int) GameWorld.myPlayer.getSex());
                } else {
                    str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
                append(new TextField("性别(0=男,1=女)", str, 20, 0));
                append(new TextField("换色(0=不换，1,2,3=换色)", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 0));
                break;
            case 110:
                setTitle(TestWorldMenu.TEXT_HOUSE_TEST);
                append(new TextField("图片ID:", "14001", 20, 0));
                if (GameWorld.myPlayer != null) {
                    str3 = "" + ((int) GameWorld.myPlayer.getSex());
                }
                append(new TextField("性别(0=男,1=女)", str3, 20, 0));
                break;
            case 111:
                setTitle(TestWorldMenu.TEXT_PET_TEST);
                append(new TextField("宠物ID:(xxx.xml)", "501", 20, 0));
                append(new TextField("附体(0=不附体，1=附体)", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 0));
                if (GameWorld.myPlayer != null) {
                    str3 = "" + ((int) GameWorld.myPlayer.getSex());
                }
                append(new TextField("性别(0=男,1=女)", str3, 20, 0));
                break;
            case 112:
                setTitle(TestWorldMenu.TEXT_SYSTEM_MAIL);
                append(new TextField("接收者(ID)", "", 20, 0));
                append(new TextField("附件物品(以,分隔;最多3个 [ID,数量])", "0,0,0,0,0,0", 20, 0));
                append(new TextField("赠送金钱(以,分隔)", "0,0,0", 20, 0));
                append(new TextField("内容", "", 20, 0));
                append(new TextField("(0=系统邮件,1=充值邮件)", AppEventsConstants.EVENT_PARAM_VALUE_NO, 20, 0));
                break;
            case 113:
                setTitle("测试简报信息");
                append(new TextField("输入信息", "[测试提示信息]", 100, 0));
                break;
            case 114:
                setTitle("测试公告信息");
                append(new TextField("输入信息", "[测试公告]", 100, 0));
                break;
            case 115:
                if (GameWorld.myPlayer == null) {
                    str2 = TestWorldMenu.TEXT_ATTRIBUTE;
                } else {
                    str2 = "属性点测试(剩余" + GameWorld.myPlayer.get(4) + ")";
                }
                setTitle(str2);
                append(new TextField("力量", "", 20, 2));
                append(new TextField("体质", "", 20, 2));
                append(new TextField("敏捷", "", 20, 2));
                append(new TextField("智力", "", 20, 2));
                append(new TextField("感知", "", 20, 2));
                break;
        }
        addCommand(this.cmd_ok);
        addCommand(this.cmd_back);
        setCommandListener(this);
        GameForm.currentForm = this;
        GameMIDlet.display.setCurrent(this);
    }

    @Override // com.hz.main.GameForm
    public void logic() {
        Command command = this.actionCmd;
        this.actionCmd = null;
        if (command == this.cmd_ok) {
            logic(-6);
        } else if (command == this.cmd_back) {
            logic(-7);
        }
    }

    private void logic(int i) {
        if (i == -7) {
            backToGame();
            return;
        }
        if (i != -6) {
            return;
        }
        switch (this.type) {
            case 100:
                String[] form = Utilities.getForm(this);
                if (form != null && form.length >= 4) {
                    GameWorld.doJumpMap((short) Tool.parseInt(form[0], 0), (short) Tool.parseInt(form[1], 0), (short) Tool.parseInt(form[2], 0), ((short) Tool.parseInt(form[3], 0)) != 0);
                }
                break;
            case 101:
                String[] form2 = Utilities.getForm(this);
                if (form2 != null && form2.length >= 1) {
                    int i2 = Tool.parseInt(form2[0], 0);
                    if (i2 == 7) {
                        UIHandler.alertMessage("提示信息", "的看法健康的房间卡的了节快乐发送的开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了开的飞快觉得房价快递费是浪费的看见了会计师费及路口的疯狂了减肥的", false);
                    } else {
                        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(i2);
                        if (uIHandlerCreateUIFromXML.getFrameContainer() == null) {
                            System.out.println("fail to create XML UI, id = " + i2);
                        } else {
                            checkGIconNumber(uIHandlerCreateUIFromXML.getFrameContainer());
                            uIHandlerCreateUIFromXML.setDefaultListener();
                            uIHandlerCreateUIFromXML.show();
                            UIHandler.addUI(uIHandlerCreateUIFromXML);
                        }
                    }
                }
                break;
            case 102:
                String[] form3 = Utilities.getForm(this);
                if (form3 != null && form3.length >= 1) {
                    try {
                        processCheatCode(form3[0]);
                    } catch (Exception e) {
                        Tool.debug("processCheatCode() error, ex =" + e);
                        e.printStackTrace();
                    }
                }
                break;
            case 104:
                String[] form4 = Utilities.getForm(this);
                if (form4 != null && form4.length >= 1) {
                    processSkillShop(Tool.parseInt(form4[0], 0));
                }
                break;
            case 105:
                String[] form5 = Utilities.getForm(this);
                if (form5 != null && form5.length >= 1) {
                    processShop(Tool.parseInt(form5[0], 1));
                }
                break;
            case 107:
                String[] form6 = Utilities.getForm(this);
                if (form6 != null) {
                    int length = form6.length;
                }
                break;
            case 108:
                String[] form7 = Utilities.getForm(this);
                if (form7 != null && form7.length == 2) {
                    processSendGMMail(form7);
                }
                break;
            case 109:
                String[] form8 = Utilities.getForm(this);
                if (form8 != null && form8.length >= 3) {
                    processBackSpriteChange(Tool.parseInt(form8[0], 0), Tool.parseInt(form8[1], 0), Tool.parseInt(form8[2], 0));
                }
                break;
            case 110:
                String[] form9 = Utilities.getForm(this);
                if (form9 != null && form9.length >= 2) {
                    processHouseSpriteChange(Tool.parseInt(form9[0], 0), Tool.parseInt(form9[1], 0));
                }
                break;
            case 111:
                String[] form10 = Utilities.getForm(this);
                if (form10 != null && form10.length >= 3) {
                    processPetSpriteChange(Tool.parseInt(form10[0], 0), Tool.parseInt(form10[2], 0), Tool.parseInt(form10[1], 0));
                }
                break;
            case 112:
                String[] form11 = Utilities.getForm(this);
                if (form11 != null && form11.length >= 4) {
                    processSystemMail(form11);
                }
                break;
            case 113:
                String[] form12 = Utilities.getForm(this);
                if (form12 != null && form12.length == 1) {
                    WorldMessage.addPromptMsg(form12[0]);
                }
                break;
            case 114:
                String[] form13 = Utilities.getForm(this);
                if (form13 != null && form13.length == 1) {
                    WorldMessage.addNoticeMsg(form13[0]);
                }
                break;
            case 115:
                String[] form14 = Utilities.getForm(this);
                if (form14 != null && form14.length >= 5) {
                    processAttribute(form14);
                }
                break;
        }
        backToGame();
    }

    private static final void checkGIconNumber(GContainer gContainer) {
        if (gContainer == null) {
            return;
        }
        for (int i = 0; i < gContainer.getChildNum(); i++) {
            GWidget javaChild = gContainer.getJavaChild(i);
            if (javaChild != null) {
                if (javaChild instanceof GContainer) {
                    checkGIconNumber((GContainer) javaChild);
                } else if (javaChild instanceof GIcon) {
                    ((GIcon) javaChild).setNumber(Tool.rand(1, 99));
                }
            }
        }
    }

    private void gotoBattleByMonsterGroupID(int i) {
        Tool.debug("goto Battle: groundID = " + i);
        GameWorld.toBattle(i);
    }

    private void processAttribute(String[] strArr) {
        try {
            Vector vector = new Vector();
            for (int i = 0; i < strArr.length; i++) {
                int i2 = (short) (i + 6);
                int i3 = Tool.parseInt(strArr[i], 0);
                if (i3 != 0) {
                    vector.addElement(new int[]{i2, i3});
                }
            }
            Message message = new Message(UIHandler.EVENT_ALL_MENU_PK);
            message.putByte((byte) vector.size());
            for (int i4 = 0; i4 < vector.size(); i4++) {
                int[] iArr = (int[]) vector.elementAt(i4);
                if (iArr != null) {
                    Tool.debug("processAttribute() " + iArr[0] + "," + iArr[1]);
                    message.putShort((short) iArr[0]);
                    message.putInt(iArr[1]);
                }
            }
            MsgHandler.waitForRequest(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void processSystemMail(String[] strArr) {
        String str;
        String str2 = strArr[0];
        String str3 = strArr[1];
        String[] strArrSplit = Tool.split(str3, ",");
        if (strArrSplit == null || strArrSplit.length != 6) {
            Tool.error("TestForm.processSystemMail(): itemListString.length!=6, " + strArrSplit.length);
            return;
        }
        String str4 = strArr[2];
        String str5 = strArr[3];
        String[] strArrSplit2 = Tool.split(str4, ",");
        boolean z = Tool.parseInt(strArr[4], 0) == 1;
        Tool.debug("TestForm.processSystemMail(): reciveName=" + str2 + ",itemString=" + str3 + ",itemMoney=" + str4 + " ->" + z);
        Message message = new Message(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM2);
        message.putString(str2);
        if (z) {
            message.putByte((byte) 2);
            str = "充值邮件";
        } else {
            message.putByte((byte) 1);
            str = "系统邮件";
        }
        message.putString(str);
        message.putString(str5);
        if (strArrSplit2 != null) {
            if (strArrSplit2.length >= 1) {
                message.putInt(Tool.parseInt(strArrSplit2[0], 0));
            }
            if (strArrSplit2.length >= 2) {
                message.putInt(Tool.parseInt(strArrSplit2[1], 0));
            }
            if (strArrSplit2.length >= 3) {
                message.putInt(Tool.parseInt(strArrSplit2[2], 0));
            }
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        int i = 0;
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            int i3 = Tool.parseInt(strArrSplit[i], 0);
            i += 2;
            int i4 = Tool.parseInt(strArrSplit[i2], 0);
            if (i3 > 0 && i4 > 0) {
                vector.addElement(new Integer(i3));
                vector2.addElement(new Integer(i4));
            }
        }
        int size = vector.size();
        Tool.debug(" 附件个数： " + size);
        message.putByte((byte) size);
        for (int i5 = 0; i5 < size; i5++) {
            int iIntValue = ((Integer) vector.elementAt(i5)).intValue();
            int iIntValue2 = ((Integer) vector2.elementAt(i5)).intValue();
            message.putInt(iIntValue);
            message.putByte((byte) iIntValue2);
            Tool.debug(" ->： (" + iIntValue + "," + iIntValue2 + ")");
        }
        message.putByte((byte) 0);
        MsgHandler.waitForRequest(message);
    }

    private void processBackSpriteChange(int i, int i2, int i3) {
        Tool.debug("TestForm.processBackSpriteChange(): spriteID = " + i + ", sex = " + i2);
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        changeSex((byte) i2);
        long j = i;
        player.setIcon3((((((j >> ((int) (((long) Tool.getBitNum(15)) + 1))) & 3) << 32) | (player.getIcon3() & (-13153337360L)) | (15 & j) | (((j >> Tool.getBitNum(15)) & 1) << 28)) & (-49)) | ((((long) i3) & 3) << 4));
        player.setPlayerSprite(player.createSprite(false));
        player.checkPetInner();
    }

    private void processHouseSpriteChange(int i, int i2) {
        Tool.debug("TestForm.processHouseSpriteChange(): spriteID = " + i + ", sex = " + i2);
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        changeSex((byte) i2);
        long icon3 = player.getIcon3() & (-71668072449L);
        if (i > 0 && i - 14000 > 0) {
            int i3 = i - 14001;
            int i4 = (i3 / 4) + 1;
            icon3 = icon3 | ((((long) i4) & 15) << 22) | ((((long) (i3 % 4)) & 3) << 26) | ((((long) (i4 >> Tool.getBitNum(15))) & 1) << 29) | ((((long) (i4 >> ((int) (((long) Tool.getBitNum(15)) + 1)))) & 1) << 31) | ((((long) (i4 >> ((int) (((long) Tool.getBitNum(15)) + 2)))) & 1) << 36);
        }
        player.setIcon3(icon3);
        player.setPlayerSprite(player.createSprite(false));
        player.checkPetInner();
    }

    private void processPetSpriteChange(int i, int i2, int i3) {
        Tool.debug("TestForm.processPetSpriteChange(): petIcon = " + i + ", sex = " + i2 + ",isInner = " + i3);
        Player player = GameWorld.myPlayer;
        if (player == null || player.getPlayerSprite() == null) {
            return;
        }
        changeSex((byte) i2);
        MyPet myPet = new MyPet(player);
        myPet.setIcon1(i - 499);
        myPet.setPlayerSprite(myPet.createSprite(false));
        player.setPet(myPet);
        myPet.setPosition(player.getGx(), player.getGy());
        if (i3 != 0) {
            player.setTabStatus(true, 256);
        } else {
            player.getPlayerSprite().innerSprite = null;
            player.setTabStatus(false, 256);
        }
        player.checkPetInner();
    }

    private void processSkillShop(int i) {
        Tool.debug("TestForm.processSkillShop():  " + i);
        GameWorld.openShopSkill((short) i);
    }

    private void processShop(int i) {
        Tool.debug("TestForm.processShop():  " + i);
        GameWorld.doBrowseShop((short) i, null);
    }

    private void processSendGMMail(String[] strArr) {
        int i = Tool.parseInt(strArr[0], 0);
        String str = strArr[1];
        Tool.debug("TestForm.processSendGMMail() tab=" + i + " content=" + str);
        Mail.doMailSendGMMsg((byte) i, str);
    }

    private void processCheatCode(String str) {
        Tool.debug("processCheatCode(): " + str);
        WorldMessage.addSystemChat(str);
        String[] strArrSplit = Tool.split(str, " ");
        if (strArrSplit == null) {
            Tool.error("processCommand:cmd is null");
            return;
        }
        if (strArrSplit.length < 1) {
            Tool.error("processCommand:cmd.length < 1");
            return;
        }
        if (GameWorld.myPlayer == null) {
            return;
        }
        if (strArrSplit[0].equals("battle")) {
            gotoBattleByMonsterGroupID(Short.parseShort(strArrSplit[1]));
        } else {
            MsgHandler.sendRequest(MsgHandler.createCheatCodeMessage(str));
            MsgHandler.waitForRequest(MsgHandler.createWorldDataReflashMsg());
        }
    }

    private void changeSex(byte b) {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        if (b != 0) {
            b = 1;
        }
        player.setSex(b);
        player.setIcon1((player.getIcon1() & (-2)) | (((long) player.getSex()) & 1));
        player.refreshWorldSprite();
    }

    @Override // com.hz.main.GameForm
    protected void backToGame() {
        GameMIDlet.display.setCurrent(GameCanvas.instance);
        currentForm = null;
    }

    @Override // com.hz.main.GameForm, javax.microedition.lcdui.CommandListener
    public void commandAction(Command command, Displayable displayable) {
        this.actionCmd = command;
    }
}
