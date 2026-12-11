package com.hz.core;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.WorldPanel;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class PowerMsg {
    private static final int NOTICE_BACKGROUND_COLOR = -1610612736;
    private static final int NOTICE_FONT_COLOR = 65280;
    private static final int NOTICE_FRAME = 65;
    private static final int NOTICE_SHOW_TIME = 2;
    private static final int NOTICE_START_HEIGHT = 10;
    private static final int POINT_BACKGROUND_COLOR = -1610612736;
    private static final int POINT_FONT_COLOR = 16439945;
    public static final int POINT_POS_PLAYER_INFO_DOWN = 0;
    private static final int POINT_SHOW_COUNT = 3;
    private static final int POINT_SHOW_TIME = 1000;
    private static final int PROMPT_BACKGROUND_COLOR = -1610612736;
    private static final int PROMPT_BACKGROUND_COLOR2 = 1776408;
    private static final int PROMPT_BORDER2 = 3;
    private static final int PROMPT_FONT_COLOR = 16776960;
    private static final int PROMPT_FONT_COLOR2 = 16439945;
    private static final int PROMPT_FRAME_COLOR2 = 16777215;
    private static final int PROMPT_SHOW_COUNT = 2;
    private static final int PROMPT_SHOW_TIME = 3000;
    private static final int PROMPT_SHOW_TIME2 = 2000;
    public static final int STATUS_DISTORY = 2;
    public static final int STATUS_START_INIT = 1;
    public static final int TYPE_POWERMSG_CHAT = 0;
    public static final int TYPE_POWERMSG_NOTICE = 2;
    public static final int TYPE_POWERMSG_POINT = 3;
    public static final int TYPE_POWERMSG_PROMPT = 1;
    public static final int TYPE_POWERMSG_PROMPT2 = 4;
    private int drawX;
    private int drawY;
    private long endTime;
    private String msgString;
    private PowerString[] powerArray;
    private PowerString powerString;
    private long startTime;
    private int status;
    private final int type;
    private static final int PROMPT_START_HEIGHT = (GameCanvas.SCREEN_HEIGHT / 6) + Utilities.FONT_HEIGHT_HALF;
    public static final int POINT_WIDTH = (GameCanvas.SCREEN_WIDTH * 3) / 4;

    private void paintChat(Graphics graphics) {
    }

    private boolean isStatus(int i) {
        return Tool.isBit(i, this.status);
    }

    private void setStatus(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    private PowerMsg(String str, int i) {
        this.msgString = str;
        this.type = i;
    }

    private PowerMsg(String str, int i, int i2, int i3) {
        this(str, i);
        this.drawX = i2;
        this.drawY = i3;
    }

    private void init() {
        this.startTime = System.currentTimeMillis();
        int i = this.type;
        if (i == 1) {
            PowerString[] powerStringArrSplitPowerString = PowerString.splitPowerString(this.msgString, Utilities.FONT, GameCanvas.SCREEN_WIDTH - 10);
            this.powerArray = powerStringArrSplitPowerString;
            this.endTime = this.startTime + ((long) (powerStringArrSplitPowerString.length * 3000));
            return;
        }
        if (i == 2) {
            PowerString powerStringCreatePowerString = PowerString.createPowerString(this.msgString, Utilities.FONT);
            this.powerString = powerStringCreatePowerString;
            this.endTime = this.startTime + ((long) ((((powerStringCreatePowerString.getWidth() + GameCanvas.SCREEN_HALF_WIDTH) / 2) + 1) * 65));
        } else if (i == 3) {
            PowerString[] powerStringArrSplitPowerString2 = PowerString.splitPowerString(this.msgString, Utilities.FONT, POINT_WIDTH);
            this.powerArray = powerStringArrSplitPowerString2;
            this.endTime = this.startTime + ((long) (((powerStringArrSplitPowerString2.length / 3) + (powerStringArrSplitPowerString2.length % 3 <= 0 ? 0 : 1)) * 3000));
        } else {
            if (i != 4) {
                return;
            }
            PowerString[] powerStringArrSplitPowerString3 = PowerString.splitPowerString(this.msgString, Utilities.FONT, GameCanvas.SCREEN_WIDTH - 16);
            this.powerArray = powerStringArrSplitPowerString3;
            this.endTime = this.startTime + ((long) (powerStringArrSplitPowerString3.length * 2000));
        }
    }

    public boolean destroy() {
        long j = this.endTime;
        boolean z = j > 0 && j <= System.currentTimeMillis();
        if (z) {
            setStatus(true, 2);
        }
        return z;
    }

    public void paint(Graphics graphics) {
        if (isStatus(2)) {
            return;
        }
        if (!isStatus(1)) {
            setStatus(true, 1);
            init();
        }
        int i = this.type;
        if (i == 0) {
            paintChat(graphics);
            return;
        }
        if (i == 1) {
            paintPrompt(graphics);
            return;
        }
        if (i == 2) {
            paintNotice(graphics);
        } else if (i == 3) {
            paintPoint(graphics);
        } else {
            if (i != 4) {
                return;
            }
            paintPrompt2(graphics);
        }
    }

    public static PowerMsg createPowerMsgPrompt2(String str, int i, int i2) {
        if (i < 0 || i > GameCanvas.SCREEN_WIDTH || i2 < 0 || i2 > GameCanvas.SCREEN_HEIGHT) {
            i2 = GameCanvas.SCREEN_HEIGHT - (Utilities.FONT_HEIGHT * 4);
            i = 0;
        }
        return new PowerMsg(str, 4, i, i2);
    }

    public static PowerMsg createPowerMsgChat(String str) {
        return new PowerMsg(str, 0);
    }

    public static PowerMsg createPowerMsgPrompt(String str) {
        return new PowerMsg(str, 1);
    }

    public static PowerMsg createPowerMsgNotice(String str) {
        return new PowerMsg(str, 2);
    }

    public static PowerMsg createPowerMsgPoint(String str, int i, int i2) {
        return new PowerMsg(str, 3, i, i2);
    }

    public static PowerMsg createPowerMsgPoint(String str, int i) {
        return new PowerMsg(str, 3, 0, i != 0 ? 0 : UIHandler.getWorldPlayerInfoHeight(WorldPanel.gameworldPanelUI) + 4);
    }

    private void paintPrompt2(Graphics graphics) {
        if (this.powerArray == null) {
            return;
        }
        int i = GameCanvas.SCREEN_WIDTH;
        int i2 = i - 6;
        int i3 = Utilities.FONT_HEIGHT;
        int i4 = i3 + 2;
        this.drawX = 3;
        graphics.setColor(16777215);
        GameView.fillArcRect(graphics, this.drawX, this.drawY, i2, i4);
        graphics.setColor(PROMPT_BACKGROUND_COLOR2);
        GameView.fillArcRect(graphics, this.drawX + 1, this.drawY + 1, i - 8, i3);
        graphics.setColor(Utilities.COLOR_GOLD_YELLOW);
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.startTime) / 2000);
        if (iCurrentTimeMillis >= 0) {
            PowerString[] powerStringArr = this.powerArray;
            if (iCurrentTimeMillis < powerStringArr.length) {
                powerStringArr[iCurrentTimeMillis].draw(graphics, i2 / 2, ((this.drawY + (i4 / 2)) - Utilities.FONT_HEIGHT_HALF) + 3, 17);
            }
        }
    }

    private void paintPrompt(Graphics graphics) {
        if (this.powerArray == null) {
            return;
        }
        int i = PROMPT_START_HEIGHT;
        int i2 = GameCanvas.SCREEN_WIDTH;
        int i3 = Utilities.FONT_HEIGHT;
        PowerString[] powerStringArr = this.powerArray;
        int length = i3 * (powerStringArr.length > 2 ? 2 : powerStringArr.length);
        GameView.fillAlphaRect(graphics, -1610612736, 0, i, i2, length);
        graphics.setClip(0, i, i2, length);
        graphics.setColor(16776960);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        int i4 = (int) (((long) 0) + ((jCurrentTimeMillis / Alert.DEFAULT_TIMEOUT) * ((long) Utilities.FONT_HEIGHT)));
        long j = (Alert.DEFAULT_TIMEOUT - (jCurrentTimeMillis % Alert.DEFAULT_TIMEOUT)) / 100;
        if (j < 6) {
            i4 = (int) (((long) i4) + (((long) (Utilities.FONT_HEIGHT / 6)) * (6 - j)));
        }
        int i5 = 0;
        while (true) {
            PowerString[] powerStringArr2 = this.powerArray;
            if (i5 < powerStringArr2.length) {
                powerStringArr2[i5].draw(graphics, i2 / 2, i - i4, 17);
                i += Utilities.FONT_HEIGHT;
                i5++;
            } else {
                graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
                return;
            }
        }
    }

    private void paintNotice(Graphics graphics) {
        if (this.powerString == null) {
            return;
        }
        int i = GameCanvas.SCREEN_WIDTH;
        int i2 = Utilities.FONT_HEIGHT;
        GameView.fillAlphaRect(graphics, -1610612736, 0, 10, i, i2);
        graphics.setClip(0, 10, i, i2);
        graphics.setColor(65280);
        this.powerString.draw(graphics, (i / 2) - ((((int) (System.currentTimeMillis() - this.startTime)) / 65) * 2), 10, 20);
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
    }

    private void paintPoint(Graphics graphics) {
        if (this.powerArray == null) {
            return;
        }
        int i = this.drawX;
        int i2 = this.drawY;
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.startTime) / Alert.DEFAULT_TIMEOUT);
        int height = i2;
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = (3 * iCurrentTimeMillis) + i3;
            if (i4 >= 0) {
                PowerString[] powerStringArr = this.powerArray;
                if (i4 < powerStringArr.length) {
                    PowerString powerString = powerStringArr[i4];
                    GameView.fillAlphaRect(graphics, -1610612736, i, height, powerString.getWidth() + 2, powerString.getHeight());
                    graphics.setColor(Utilities.COLOR_GOLD_YELLOW);
                    powerString.draw(graphics, i, height + 3, 20);
                    height += powerString.getHeight() + 1;
                }
            }
        }
    }
}
