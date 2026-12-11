package com.hz.string;

import androidx.core.view.InputDeviceCompat;
import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.main.GameView;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class StringEntity {
    public static final byte TYPE_BAG = 5;
    public static final byte TYPE_COLOR_STRING = 1;
    public static final byte TYPE_ENTER = 7;
    public static final byte TYPE_FACE_ICON = 4;
    public static final byte TYPE_ICON = 3;
    public static final byte TYPE_MISSION = 6;
    public static final byte TYPE_NONE = 0;
    protected int index;
    protected Object obj;
    private int sizeValue;
    private int value;
    protected byte backColorIconIndex = -1;
    protected byte itemNum = 0;
    private int iconOffset = 0;

    public void setIconOffset(int i) {
        this.iconOffset = i;
    }

    protected StringEntity(byte b) {
        setType(b);
    }

    protected void initStringData(String str, int i, boolean z, Font font) {
        this.obj = str;
        this.index = i;
        setUnderLine(z);
        setWidth(font.stringWidth(str));
        setHeight(font.getHeight());
        setLength(str.length());
    }

    protected void initIconData(int i, int i2, int i3) {
        Image image;
        byte b = (byte) (i3 - 1);
        this.backColorIconIndex = b;
        if (b >= 0) {
            this.itemNum = (byte) i;
            i = 1;
        }
        ImageSet imageSet = GameView.getImageSet(i);
        this.obj = imageSet;
        this.index = i2;
        setLength(7);
        if (imageSet != null) {
            if (this.backColorIconIndex >= 0 && GameView.backIcons != null && GameView.backIcons.length > 0 && (image = GameView.backIcons[0]) != null) {
                setWidth(image.getWidth() + 1);
                setHeight(image.getHeight());
            } else {
                setWidth(imageSet.getFrameWidth(i2));
                setHeight(imageSet.getFrameHeight(i2));
            }
        }
    }

    protected void initFaceIconData(int i) {
        this.obj = GameView.faceImage;
        this.index = i;
        if (GameView.faceImage != null) {
            setWidth(GameView.faceImage.getFrameWidth(i));
            setHeight(GameView.faceImage.getFrameHeight(i));
        }
        setLength(4);
    }

    protected void initBagData(int i) {
        this.index = i;
        setLength(4);
    }

    protected void initMissionData(int i) {
        this.index = i;
        setLength(6);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    protected void draw(Graphics graphics, int i, int i2, int i3) {
        int width;
        int height;
        int type;
        int i4;
        Object obj;
        ImageSet imageSet;
        int i5;
        if ((i3 & 1) != 0) {
            width = getWidth() >> 1;
        } else {
            if ((i3 & 8) != 0) {
                width = getWidth();
            }
            if ((i3 & 2) != 0) {
                height = getHeight() >> 1;
            } else {
                if ((i3 & 32) != 0) {
                    height = getHeight();
                }
                type = getType();
                if (type != 1) {
                    i4 = this.index;
                    if (i4 != -1) {
                        graphics.setColor(i4);
                    }
                    obj = this.obj;
                    if (obj != null) {
                        graphics.drawString((String) obj, i, i2, 20);
                    }
                    if (isUnderLine()) {
                        int height2 = (i2 + getHeight()) - 2;
                        graphics.drawLine2(i + 1, height2, (i + getWidth()) - 2, height2);
                        return;
                    }
                    return;
                }
                if (type != 3 || type == 4) {
                    int i6 = i2 + this.iconOffset;
                    imageSet = (ImageSet) this.obj;
                    if (imageSet != null || (i5 = this.index) < 0) {
                    }
                    byte b = this.backColorIconIndex;
                    if (b >= 0) {
                        Utilities.drawGameImage(graphics, GameView.getBackIcon(b), i, i6, 20);
                        imageSet.drawHVFrame(graphics, this.index, (getWidth() >> 1) + i, (getHeight() >> 1) + i6);
                        if (this.itemNum > 0) {
                            GameView.drawImageNumber(graphics, GameView.getImageSet(1002), 0, "" + ((int) this.itemNum), (i + getWidth()) - 1, (i6 + getHeight()) - 1, 0, 40);
                            return;
                        }
                        return;
                    }
                    imageSet.drawTopLeftFrame(graphics, i5, i, i6);
                    return;
                }
                return;
            }
            i2 -= height;
            type = getType();
            if (type != 1) {
                i4 = this.index;
                if (i4 != -1) {
                    graphics.setColor(i4);
                }
                obj = this.obj;
                if (obj != null) {
                    graphics.drawString((String) obj, i, i2, 20);
                }
                if (isUnderLine()) {
                    int height3 = (i2 + getHeight()) - 2;
                    graphics.drawLine2(i + 1, height3, (i + getWidth()) - 2, height3);
                    return;
                }
                return;
            }
            if (type != 3) {
            }
            int i7 = i2 + this.iconOffset;
            imageSet = (ImageSet) this.obj;
            if (imageSet != null) {
            }
        }
        i -= width;
        if ((i3 & 2) != 0) {
            height = getHeight() >> 1;
        } else {
            if ((i3 & 32) != 0) {
                height = getHeight();
            }
            type = getType();
            if (type != 1) {
                i4 = this.index;
                if (i4 != -1) {
                    graphics.setColor(i4);
                }
                obj = this.obj;
                if (obj != null) {
                    graphics.drawString((String) obj, i, i2, 20);
                }
                if (isUnderLine()) {
                    int height4 = (i2 + getHeight()) - 2;
                    graphics.drawLine2(i + 1, height4, (i + getWidth()) - 2, height4);
                    return;
                }
                return;
            }
            if (type != 3) {
            }
            int i8 = i2 + this.iconOffset;
            imageSet = (ImageSet) this.obj;
            if (imageSet != null) {
            }
        }
        i2 -= height;
        type = getType();
        if (type != 1) {
            i4 = this.index;
            if (i4 != -1) {
                graphics.setColor(i4);
            }
            obj = this.obj;
            if (obj != null) {
                graphics.drawString((String) obj, i, i2, 20);
            }
            if (isUnderLine()) {
                int height5 = (i2 + getHeight()) - 2;
                graphics.drawLine2(i + 1, height5, (i + getWidth()) - 2, height5);
                return;
            }
            return;
        }
        if (type != 3) {
        }
        int i9 = i2 + this.iconOffset;
        imageSet = (ImageSet) this.obj;
        if (imageSet != null) {
        }
    }

    protected void setWidth(int i) {
        this.sizeValue = i | (this.sizeValue & (-32768));
    }

    protected void setHeight(int i) {
        this.sizeValue = (i << 15) | (this.sizeValue & (-1073709057));
    }

    protected int getWidth() {
        return this.sizeValue & 32767;
    }

    protected int getHeight() {
        return (this.sizeValue >> 15) & 32767;
    }

    protected void setType(byte b) {
        this.value = (b & 255) | (this.value & InputDeviceCompat.SOURCE_ANY);
    }

    protected int getType() {
        return this.value & 255;
    }

    protected int getLength() {
        return (this.value >> 8) & 65535;
    }

    protected void setLength(int i) {
        this.value = (i << 8) | (this.value & (-16776961));
    }

    protected boolean isUnderLine() {
        return ((this.value >> 24) & 1) == 1;
    }

    protected void setUnderLine(boolean z) {
        int i = this.value & (-16777217);
        this.value = i;
        if (z) {
            this.value = 16777216 | i;
        }
    }

    protected boolean isStringEntity() {
        Object obj = this.obj;
        return obj != null && (obj instanceof String);
    }

    protected String getStrValue() {
        if (!isStringEntity()) {
            return "";
        }
        return (String) this.obj;
    }
}
