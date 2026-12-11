package com.hz.core;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.gui.IGTopDraw;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class MessageFrame implements IGTopDraw {
    public static final int BORDER = 8;
    public static final int BOTTOM_MIDDLE_ALIGN = 2;
    public static final int CSS_ARC_RECT = 1;
    public static final int CSS_HALF_APHA = 2;
    public static final int FRC_LEFT = 1;
    public static final int FRC_MIDDLE = 2;
    public static final int FRC_RIGHT = 3;
    public static final int HEIGHT = 8;
    public static final int IMAGE_BOTTOM_LEFT = 1;
    public static final int IMAGE_BOTTOM_MIDDLE_ALIGN = 4;
    public static final int IMAGE_MIDDLE_CENTER = 2;
    public static final int IMAGE_TOP_LEFT = 0;
    public static final int IMAGE_TOP_MIDDLE_ALIGN = 3;
    public static final int MF_ALIGH = 9;
    public static final int MF_ALL = 14;
    public static final int MF_BOTTOM = 5;
    public static final int MF_CSS = 10;
    public static final int MF_FRC_BOTTOM_X = 12;
    public static final int MF_FRC_TOP_X = 11;
    public static final int MF_H = 3;
    public static final int MF_IMAGE_ALIGN = 13;
    public static final int MF_LEFT = 6;
    public static final int MF_MAX_W = 8;
    public static final int MF_RIGHT = 7;
    public static final int MF_TOP = 4;
    public static final int MF_W = 2;
    public static final int MF_X = 0;
    public static final int MF_Y = 1;
    public static final int TIME_1 = 30;
    public static final int TIME_2 = 60;
    public static final int TIME_3 = 90;
    public static final int TIME_4 = 120;
    public static final int TIME_5 = 150;
    public static final int TOP_MIDDLE_ALIGN = 1;
    public static final int WIDTH = 8;
    public static final int WIDTH_MAX = (GameCanvas.SCREEN_WIDTH / 3) * 2;
    Image arrowImage;
    int drawCount;
    int hotKeyGuide;
    ImageSet hotKeySet;
    Object imageSprite;
    boolean isShowFrc;
    boolean isShowMsg;
    boolean isShowTime;
    PowerString[] message;
    int[] vmData;

    private final int[] drawKeyPanel(boolean z) {
        return null;
    }

    public void setHotKey(String str, int i) {
    }

    public static int getTimeByStr(String str) {
        if (Tool.isNullText(str)) {
            return 30;
        }
        int iIndexOf = str.indexOf("\n");
        int i = 0;
        while (iIndexOf != -1) {
            i++;
            iIndexOf = str.indexOf("\n", iIndexOf + 1);
        }
        if (i < 3) {
            return 30;
        }
        if (i < 5) {
            return 60;
        }
        if (i < 7) {
            return 90;
        }
        return i < 9 ? 120 : 150;
    }

    public void setImageSprite(Object obj, int i) {
        this.imageSprite = obj;
        this.vmData[13] = i;
    }

    public int getAttribute(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.vmData)) {
            return -1;
        }
        return this.vmData[i];
    }

    public int getMaxW() {
        return getAttribute(8);
    }

    public void setMessage(String str) {
        if (str == null || str.trim().length() <= 0) {
            this.message = null;
            return;
        }
        int[] iArr = this.vmData;
        iArr[2] = iArr[8];
        PowerString[] powerStringArrSplitPowerString = PowerString.splitPowerString(str, Utilities.FONT, this.vmData[2]);
        if (powerStringArrSplitPowerString.length == 1) {
            int[] iArr2 = this.vmData;
            iArr2[2] = Math.min(iArr2[8], powerStringArrSplitPowerString[0].getWidth());
        }
        this.vmData[3] = Utilities.FONT_HEIGHT * powerStringArrSplitPowerString.length;
        this.message = powerStringArrSplitPowerString;
    }

    public void setWH(int i, int i2) {
        this.isShowMsg = false;
        int[] iArr = this.vmData;
        iArr[2] = i;
        iArr[3] = i2;
    }

    public void setDrawCount(int i) {
        this.drawCount = i;
    }

    public boolean logic() {
        int i = this.drawCount - 1;
        this.drawCount = i;
        return i < 0;
    }

    public MessageFrame(int i, int i2, boolean z) {
        this.vmData = new int[14];
        this.isShowFrc = true;
        this.isShowMsg = true;
        this.isShowTime = false;
        this.drawCount = 0;
        this.hotKeyGuide = -1;
        setAttribute(null, i, -1, i2, z, 0, GameCanvas.SCREEN_HEIGHT, 0, GameCanvas.SCREEN_WIDTH);
    }

    public MessageFrame(String str, int i, int i2, int i3, boolean z) {
        this.vmData = new int[14];
        this.isShowFrc = true;
        this.isShowMsg = true;
        this.isShowTime = false;
        this.drawCount = 0;
        this.hotKeyGuide = -1;
        setAttribute(str, i, i2, i3, z, 0, GameCanvas.SCREEN_HEIGHT, 0, GameCanvas.SCREEN_WIDTH);
    }

    public MessageFrame(int i) {
        this.vmData = new int[14];
        this.isShowFrc = true;
        this.isShowMsg = true;
        this.isShowTime = false;
        this.drawCount = 0;
        this.hotKeyGuide = -1;
        this.arrowImage = Utilities.readPNGFile("/common/guide.png");
        setAttribute("", GameCanvas.SCREEN_WIDTH - 4, -1, i, false, 0, GameCanvas.SCREEN_HEIGHT, 0, GameCanvas.SCREEN_WIDTH);
    }

    public void setAttribute(String str, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
        this.isShowTime = z;
        int[] iArr = this.vmData;
        iArr[8] = i;
        iArr[9] = i2;
        iArr[10] = i3;
        iArr[4] = i4;
        iArr[5] = i5;
        iArr[6] = i6;
        iArr[7] = i7;
        setMessage(str);
    }

    @Override // com.hz.gui.IGTopDraw
    public void draw() {
        drawKeyPanel(true);
        Graphics graphics = GameCanvas.g;
        int[] iArr = this.vmData;
        doDraw(graphics, iArr[0], iArr[1], iArr[11], iArr[12]);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0110 A[PHI: r14
  0x0110: PHI (r14v8 char) = (r14v6 char), (r14v10 char) binds: [B:59:0x00df, B:57:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0116  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131  */
    /* JADX WARN: Code duplicated, block: B:68:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:77:0x0167  */
    /* JADX WARN: Code duplicated, block: B:78:0x016d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0176  */
    /* JADX WARN: Code duplicated, block: B:84:0x0181  */
    /* JADX WARN: Code duplicated, block: B:87:0x018a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0197  */
    /* JADX WARN: Code duplicated, block: B:92:0x019b  */
    /* JADX WARN: Code duplicated, block: B:93:0x019d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x01a9 A[SYNTHETIC] */
    public void doDraw(Graphics graphics, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        Object obj;
        int i9;
        int height;
        int i10;
        PowerString[] powerStringArr;
        PowerString powerString;
        int i11;
        int i12;
        int i13;
        int i14;
        Object obj2;
        int i15;
        char c;
        if (this.isShowMsg && this.message == null) {
            return;
        }
        if (this.isShowTime) {
            int i16 = this.drawCount - 1;
            this.drawCount = i16;
            if (i16 < 0) {
                return;
            }
        }
        int[] iArr = this.vmData;
        int i17 = iArr[2];
        int i18 = i17 + 8;
        int i19 = iArr[3];
        int i20 = i19 + 8;
        int i21 = i18 / 2;
        int i22 = i - i21;
        int i23 = i2 - (iArr[9] == 1 ? i20 : 0);
        int i24 = iArr[6];
        if (i22 < i24) {
            i22 = i24 + 5;
        }
        int i25 = i22 + i18;
        int i26 = iArr[7];
        if (i25 > i26) {
            i22 = (i26 - i18) - 5;
        }
        int i27 = i22;
        int i28 = iArr[4];
        if (i23 < i28) {
            i23 = i28 + 5;
        }
        int i29 = i23 + i20;
        int i30 = iArr[5];
        if (i29 > i30) {
            i23 = (i30 - i20) - 5;
        }
        int i31 = i4;
        int i32 = i23;
        if (i31 < i27) {
            i31 = i27 + 1;
        }
        int i33 = i27 + i18;
        int i34 = i31 > i33 ? i33 - 1 : i31;
        int i35 = iArr[10];
        if (i35 == 1) {
            graphics.setColor(4352372);
            GameView.fillArcRect(graphics, i27, i32, i18, i20);
            graphics.setColor(14414311);
            GameView.fillArcRect(graphics, i27 + 1, i32 + 1, i17 + 6, i19 + 6);
            i5 = 14414311;
        } else {
            if (i35 != 2) {
                i5 = 0;
            } else {
                GameView.fillAlphaRect(graphics, -1409286144, i27, i32, i18, i20);
                i6 = 16765054;
                i5 = 0;
            }
            if (this.isShowFrc) {
                i15 = this.vmData[9];
                if (i15 != 1) {
                    i7 = i6;
                    i8 = i32;
                    GameView.fillTriangle(graphics, i5, i3, i8 + i20 + 7, 8, 8, i34, (byte) 2);
                } else if (i15 != 2) {
                    i7 = i6;
                    i8 = i32;
                    GameView.fillTriangle(graphics, i5, i3, i32 - 7, 8, 8, i34, (byte) 3);
                } else if (i15 != 3) {
                    c = 4;
                    if (this.arrowImage != null) {
                        if (GameCanvas.isMotion == 1) {
                            Utilities.drawGameImage(graphics, this.arrowImage, i, i32 + 2, 33, 2);
                        } else {
                            Utilities.drawGameImage(graphics, this.arrowImage, i, i32 + 4, 33, 2);
                        }
                        i8 = i32;
                        i7 = i6;
                    } else {
                        i8 = i32;
                        i7 = i6;
                    }
                } else {
                    if (i15 != 4 && this.arrowImage != null) {
                        if (GameCanvas.isMotion == 1) {
                            graphics.drawImage(this.arrowImage, i, (i32 + i20) - 2, 17);
                        } else {
                            c = 4;
                            graphics.drawImage(this.arrowImage, i, (i32 + i20) - 4, 17);
                            i8 = i32;
                            i7 = i6;
                        }
                    }
                    i7 = i6;
                    i8 = i32;
                }
            } else {
                i7 = i6;
                i8 = i32;
            }
            obj = this.imageSprite;
            if (obj != null) {
                i11 = this.vmData[13];
                if (i11 != 0) {
                    i12 = 36;
                    i13 = i27;
                    i14 = i8;
                } else if (i11 != 1) {
                    i14 = i8 + i20;
                    i12 = 20;
                    i13 = i27;
                } else if (i11 != 2) {
                    i13 = i27;
                    i12 = 0;
                    i14 = 0;
                } else {
                    i13 = i21 + i27;
                    i14 = i8 + i20;
                    i12 = 0;
                }
                if (obj instanceof Image) {
                    graphics.drawImage((Image) obj, i13, i14, i12);
                }
                obj2 = this.imageSprite;
                if (obj2 instanceof GameSprite) {
                    ((GameSprite) obj2).draw(graphics, i13, i14);
                }
            }
            if (this.isShowMsg) {
                return;
            }
            graphics.setColor(i7);
            i9 = i27 + 4;
            height = i8 + 4;
            i10 = 0;
            while (true) {
                powerStringArr = this.message;
                if (i10 < powerStringArr.length) {
                    return;
                }
                powerString = powerStringArr[i10];
                if (powerString == null) {
                    powerString.draw(graphics, i9, height, 0);
                    height += powerString.getHeight();
                }
                i10++;
            }
        }
        i6 = 0;
        if (this.isShowFrc) {
            i7 = i6;
            i8 = i32;
        } else {
            i15 = this.vmData[9];
            if (i15 != 1) {
                i7 = i6;
                i8 = i32;
                GameView.fillTriangle(graphics, i5, i3, i8 + i20 + 7, 8, 8, i34, (byte) 2);
            } else if (i15 != 2) {
                i7 = i6;
                i8 = i32;
                GameView.fillTriangle(graphics, i5, i3, i32 - 7, 8, 8, i34, (byte) 3);
            } else if (i15 != 3) {
                c = 4;
                if (this.arrowImage != null) {
                    if (GameCanvas.isMotion == 1) {
                        Utilities.drawGameImage(graphics, this.arrowImage, i, i32 + 2, 33, 2);
                    } else {
                        Utilities.drawGameImage(graphics, this.arrowImage, i, i32 + 4, 33, 2);
                    }
                    i8 = i32;
                    i7 = i6;
                } else {
                    i8 = i32;
                    i7 = i6;
                }
            } else if (i15 != 4) {
                i7 = i6;
                i8 = i32;
            } else if (GameCanvas.isMotion == 1) {
                graphics.drawImage(this.arrowImage, i, (i32 + i20) - 2, 17);
                i7 = i6;
                i8 = i32;
            } else {
                c = 4;
                graphics.drawImage(this.arrowImage, i, (i32 + i20) - 4, 17);
                i8 = i32;
                i7 = i6;
            }
        }
        obj = this.imageSprite;
        if (obj != null) {
            i11 = this.vmData[13];
            if (i11 != 0) {
                i12 = 36;
                i13 = i27;
                i14 = i8;
            } else if (i11 != 1) {
                i14 = i8 + i20;
                i12 = 20;
                i13 = i27;
            } else if (i11 != 2) {
                i13 = i27;
                i12 = 0;
                i14 = 0;
            } else {
                i13 = i21 + i27;
                i14 = i8 + i20;
                i12 = 0;
            }
            if (obj instanceof Image) {
                graphics.drawImage((Image) obj, i13, i14, i12);
            }
            obj2 = this.imageSprite;
            if (obj2 instanceof GameSprite) {
                ((GameSprite) obj2).draw(graphics, i13, i14);
            }
        }
        if (this.isShowMsg) {
            return;
        }
        graphics.setColor(i7);
        i9 = i27 + 4;
        height = i8 + 4;
        i10 = 0;
        while (true) {
            powerStringArr = this.message;
            if (i10 < powerStringArr.length) {
                return;
            }
            powerString = powerStringArr[i10];
            if (powerString == null) {
                powerString.draw(graphics, i9, height, 0);
                height += powerString.getHeight();
            }
            i10++;
        }
    }

    public void doUpdate(String str, GWidget gWidget, boolean z, int i) {
        int w = gWidget.getW();
        int h = gWidget.getH();
        int absX = gWidget.getAbsX() + (w / 2);
        int absY = gWidget.getAbsY();
        if (!z) {
            h = 0;
        }
        doUpdate(str, absX, absY + h, z, i);
    }

    public void doUpdate(String str, int i, int i2, boolean z, int i3) {
        int i4;
        int i5;
        if (i3 == 1) {
            i4 = i - 2;
            i5 = i - 7;
        } else if (i3 != 3) {
            i4 = i;
            i5 = i4;
        } else {
            i4 = i + 2;
            i5 = i + 7;
        }
        int[] iArr = this.vmData;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[11] = i4;
        iArr[12] = i5;
        iArr[9] = z ? 2 : 1;
        setMessage(str);
    }

    public void doUpdate(int i, int i2, int i3) {
        int i4;
        int i5;
        if (i3 == 1) {
            i4 = i - 2;
            i5 = i - 7;
        } else if (i3 != 3) {
            i4 = i;
            i5 = i4;
        } else {
            i4 = i + 2;
            i5 = i + 7;
        }
        int[] iArr = this.vmData;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[11] = i4;
        iArr[12] = i5;
        draw();
    }

    public void doUpdateKeyShopView(int i, int i2, GameSprite gameSprite) {
        if (gameSprite == null) {
            doClear();
            return;
        }
        int width = gameSprite.getWidth();
        int height = gameSprite.getHeight();
        int i3 = GameCanvas.SCREEN_WIDTH / 3;
        if (width > i3) {
            width = i3;
        }
        setWH(width, height);
        int[] iArr = this.vmData;
        iArr[0] = i;
        iArr[1] = i2;
        setImageSprite(gameSprite, 2);
        setDrawCount(90);
        this.vmData[9] = 2;
        this.isShowFrc = false;
    }

    public void doUpdateGuide(String str, int i, int i2, int i3) {
        if (this.arrowImage == null) {
            return;
        }
        setMessage(str);
        int height = this.arrowImage.getHeight();
        if (i3 == 4) {
            i2 -= height + this.vmData[3];
        } else if (i3 == 3) {
            i2 += height;
        }
        int[] iArr = this.vmData;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[9] = i3;
    }

    public void updateFrc(int i, int i2) {
        int i3;
        int[] iArr = this.vmData;
        int i4 = iArr[2];
        if (i4 == 0) {
            return;
        }
        if (i2 >= i4 / 2) {
            i2 = (i4 / 2) - 10;
        }
        int i5 = 0;
        if (i == 1) {
            int i6 = (iArr[0] - (i4 / 2)) + i2;
            i5 = i6 + 2;
            i3 = i6 + 7;
        } else if (i == 3) {
            int i7 = (iArr[0] + (i4 / 2)) - i2;
            i5 = i7 - 2;
            i3 = i7 - 7;
        } else {
            i3 = 0;
        }
        iArr[11] = i5;
        iArr[12] = i3;
    }

    public static void clearUIMsgFrame(GContainer gContainer) {
        if (gContainer.topDrawVector == null) {
            return;
        }
        for (int i = 0; i < gContainer.topDrawVector.size(); i++) {
            Object objElementAt = gContainer.topDrawVector.elementAt(i);
            if (objElementAt != null && (objElementAt instanceof MessageFrame)) {
                ((MessageFrame) objElementAt).doClear();
            }
        }
    }

    public void doClear() {
        setDrawCount(0);
        setMessage(null);
        setImageSprite(null, 0);
    }
}
