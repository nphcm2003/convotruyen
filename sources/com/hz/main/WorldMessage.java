package com.hz.main;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.PowerMsg;
import com.hz.gui.GWidget;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class WorldMessage {
    private static final int BG_COLOR_BATTLE = 5129056;
    private static final int BG_COLOR_WORLD = -1424870314;
    private static short CHAT_LOCATION_H = 0;
    private static short CHAT_LOCATION_W = 0;
    private static short CHAT_LOCATION_X = 0;
    private static short CHAT_LOCATION_Y = 0;
    private static final short DEFAULT_CHAT_H;
    private static final short DEFAULT_CHAT_W;
    private static final short DEFAULT_CHAT_X = 0;
    private static final short DEFAULT_CHAT_Y;
    private static final long LAST_TIME = 3000;
    private static final byte MAX_CHAT_SHOW_NUM = 3;
    private static short POINT_LOCATION_X = 0;
    private static short POINT_LOCATION_Y = 0;
    private static short PROMPT_LOCATION_X = 0;
    private static short PROMPT_LOCATION_Y = 0;
    private static final int TEXT_COLOR = 16709814;
    private static final int WORLD_MESSAGE_MAX_NUM = 10;
    private static WorldMessage instance;
    int startDrawBottomY;
    Vector promptMsssage = new Vector();
    Vector noticeMsssage = new Vector();
    Vector pointMsssage = new Vector();
    Vector chatMessages = new Vector();
    Vector messageTime = new Vector();

    public static void logic() {
        if (instance.promptMsssage.size() > 0 && ((PowerMsg) instance.promptMsssage.elementAt(0)).destroy()) {
            instance.promptMsssage.removeElementAt(0);
        }
        if (instance.noticeMsssage.size() > 0 && ((PowerMsg) instance.noticeMsssage.elementAt(0)).destroy()) {
            instance.noticeMsssage.removeElementAt(0);
        }
        if (instance.pointMsssage.size() <= 0 || !((PowerMsg) instance.pointMsssage.elementAt(0)).destroy()) {
            return;
        }
        instance.pointMsssage.removeElementAt(0);
    }

    public static boolean isPromptEmtry() {
        return instance.promptMsssage.size() <= 0;
    }

    public static void addPromptMsg(String str) {
        if (Tool.isNullText(str)) {
            return;
        }
        instance.promptMsssage.addElement(PowerMsg.createPowerMsgPrompt2(str, PROMPT_LOCATION_X, PROMPT_LOCATION_Y));
    }

    public static void delPromptMsg() {
        instance.promptMsssage.removeAllElements();
    }

    public static void addNoticeMsg(String str) {
        if (Tool.isNullText(str)) {
            return;
        }
        instance.noticeMsssage.addElement(PowerMsg.createPowerMsgNotice(str));
        ChatMsg.addChatMsg(new ChatMsg(6, -1, "", str, (byte) 0), false);
    }

    public static void addPointMsg(String str, int i, int i2) {
        if (Tool.isNullText(str)) {
            return;
        }
        instance.pointMsssage.addElement(PowerMsg.createPowerMsgPoint(str, i, i2));
    }

    public static void addPointMsg(String str, int i) {
        short s;
        if (Tool.isNullText(str)) {
            return;
        }
        short s2 = POINT_LOCATION_X;
        if (s2 < 0 || s2 > GameCanvas.SCREEN_WIDTH || (s = POINT_LOCATION_Y) < 0 || s > GameCanvas.SCREEN_HEIGHT) {
            instance.pointMsssage.addElement(PowerMsg.createPowerMsgPoint(str, i));
        } else {
            instance.pointMsssage.addElement(PowerMsg.createPowerMsgPoint(str, POINT_LOCATION_X, POINT_LOCATION_Y));
        }
    }

    private WorldMessage(int i) {
        this.startDrawBottomY = i;
    }

    public static WorldMessage getInstance() {
        if (instance == null) {
            instance = new WorldMessage(GameCanvas.SCREEN_HEIGHT - 10);
        }
        return instance;
    }

    public static void addMsg(ChatMsg chatMsg) {
        if (chatMsg != null && GameCanvas.skyarena == null && GameCanvas.arena == null) {
            if (GameWorld.myPlayer == null || !GameWorld.myPlayer.isSettingBit(8192)) {
                if (instance.chatMessages.size() >= 10) {
                    instance.chatMessages.removeAllElements();
                    instance.messageTime.removeAllElements();
                }
                instance.chatMessages.addElement(chatMsg);
                instance.messageTime.addElement(new Long(System.currentTimeMillis()));
            }
        }
    }

    private final void draw(Graphics graphics, boolean z) {
        for (int size = this.chatMessages.size(); size > 0; size--) {
            if (System.currentTimeMillis() - ((Long) this.messageTime.elementAt(0)).longValue() >= 3000) {
                ChatMsg chatMsg = (ChatMsg) this.chatMessages.elementAt(0);
                if (chatMsg != null) {
                    chatMsg.clean();
                }
                this.chatMessages.removeElementAt(0);
                this.messageTime.removeElementAt(0);
                if (this.messageTime.size() > 0) {
                    this.messageTime.removeElementAt(0);
                    this.messageTime.insertElementAt(new Long(System.currentTimeMillis()), 0);
                }
            } else {
                drawMsg(graphics, 0, 0, z);
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d A[PHI: r1
  0x002d: PHI (r1v2 short) = (r1v1 short), (r1v7 short) binds: [B:9:0x0021, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    private final int drawMsg(Graphics graphics, int i, int i2, boolean z) {
        PowerString[] powerStringArr;
        int height;
        ChatMsg chatMsg = (ChatMsg) this.chatMessages.elementAt(i);
        if (chatMsg == null || (powerStringArr = chatMsg.parse(CHAT_LOCATION_W, CHAT_LOCATION_H)) == null) {
            return 0;
        }
        int textTotalHeight = chatMsg.getTextTotalHeight();
        short s = CHAT_LOCATION_X;
        short s2 = CHAT_LOCATION_Y;
        if (s2 > GameCanvas.SCREEN_HALF_HEIGHT) {
            s2 = CHAT_LOCATION_Y;
            height = ((CHAT_LOCATION_H + s2) - i2) - textTotalHeight;
            if (height < s2) {
                height = s2;
            }
        } else {
            height = s2;
        }
        graphics.setClip(s, height, CHAT_LOCATION_W, CHAT_LOCATION_H);
        GameView.fillAlphaRect(graphics, BG_COLOR_WORLD, s, height, CHAT_LOCATION_W, textTotalHeight);
        graphics.setColor(TEXT_COLOR);
        for (PowerString powerString : powerStringArr) {
            if (powerString != null) {
                powerString.draw(graphics, s, height + 3, 0);
                height += powerString.getHeight();
            }
        }
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        return textTotalHeight;
    }

    public static void addSystemChat(String str) {
        addSystemChat(6, str);
    }

    public static void addSystemChat(int i, String str) {
        addMsg(new ChatMsg(i, -1, "", str, (byte) 0));
    }

    public static void paintBottomUIMsg(Graphics graphics) {
        if (GameCanvas.advertisementgame != null) {
            return;
        }
        instance.draw(graphics, false);
    }

    public static void paintUpUIMsg(Graphics graphics) {
        if (instance.pointMsssage.size() > 0) {
            ((PowerMsg) instance.pointMsssage.elementAt(0)).paint(graphics);
        }
        if (instance.promptMsssage.size() > 0) {
            ((PowerMsg) instance.promptMsssage.elementAt(0)).paint(graphics);
        }
        if (instance.noticeMsssage.size() > 0) {
            ((PowerMsg) instance.noticeMsssage.elementAt(0)).paint(graphics);
        }
    }

    static {
        short s = (short) GameCanvas.SCREEN_WIDTH;
        DEFAULT_CHAT_W = s;
        short s2 = (short) (Utilities.FONT_HEIGHT * 4);
        DEFAULT_CHAT_H = s2;
        short s3 = (short) (GameCanvas.SCREEN_HEIGHT - s2);
        DEFAULT_CHAT_Y = s3;
        CHAT_LOCATION_W = s;
        CHAT_LOCATION_H = s2;
        CHAT_LOCATION_X = (short) 0;
        CHAT_LOCATION_Y = s3;
        POINT_LOCATION_X = (short) 0;
        POINT_LOCATION_Y = (short) 0;
        PROMPT_LOCATION_X = (short) 0;
        PROMPT_LOCATION_Y = (short) 0;
    }

    private static void setChatLocationParam(int i, int i2, int i3, int i4) {
        CHAT_LOCATION_X = (short) i;
        short s = (short) i2;
        CHAT_LOCATION_Y = s;
        short s2 = (short) i3;
        CHAT_LOCATION_W = s2;
        short s3 = (short) i4;
        CHAT_LOCATION_H = s3;
        if (s3 <= 0) {
            CHAT_LOCATION_H = DEFAULT_CHAT_H;
        }
        if (s2 <= 0) {
            CHAT_LOCATION_W = DEFAULT_CHAT_W;
        }
        if (s < 0) {
            CHAT_LOCATION_Y = (short) 0;
        } else if (s + CHAT_LOCATION_H > GameCanvas.SCREEN_HEIGHT) {
            CHAT_LOCATION_Y = (short) (GameCanvas.SCREEN_HEIGHT - CHAT_LOCATION_H);
        }
        short s4 = CHAT_LOCATION_X;
        if (s4 < 0) {
            CHAT_LOCATION_X = (short) 0;
        } else if (s4 + CHAT_LOCATION_W > GameCanvas.SCREEN_WIDTH) {
            CHAT_LOCATION_X = (short) (GameCanvas.SCREEN_WIDTH - CHAT_LOCATION_W);
        }
    }

    private static void setPointLocationParam(int i, int i2) {
        POINT_LOCATION_X = (short) i;
        POINT_LOCATION_Y = (short) i2;
    }

    private static void setPromptLocationParam(int i, int i2) {
        PROMPT_LOCATION_X = (short) i;
        PROMPT_LOCATION_Y = (short) i2;
    }

    public static void initWorldShowLocation(UIHandler uIHandler, boolean z) {
        if (uIHandler != null) {
            if (z) {
                GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_POINT_LOCATION);
                if (gWidgetByEventType != null) {
                    gWidgetByEventType.setShow(false);
                    setPointLocationParam(gWidgetByEventType.getXX(), gWidgetByEventType.getYY());
                }
                GWidget gWidgetByEventType2 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_PROMPT_LOCATION);
                if (gWidgetByEventType2 != null) {
                    gWidgetByEventType2.setShow(false);
                    setPromptLocationParam(gWidgetByEventType2.getXX(), gWidgetByEventType2.getYY());
                    return;
                }
                return;
            }
            GWidget gWidgetByEventType3 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_CHAT_LOCATION);
            if (gWidgetByEventType3 != null) {
                gWidgetByEventType3.setShow(false);
                setChatLocationParam(gWidgetByEventType3.getXX(), gWidgetByEventType3.getYY(), gWidgetByEventType3.getW(), gWidgetByEventType3.getH());
                return;
            }
        }
        setChatLocationParam(0, DEFAULT_CHAT_Y, DEFAULT_CHAT_W, DEFAULT_CHAT_H);
    }
}
