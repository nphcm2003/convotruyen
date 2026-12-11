package com.hz.core;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.net.Message;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class NoticeItem {
    public static final int NOTICE_JUMP_MAP = 1;
    public static final int NOTICE_OPON_SHOP = 0;
    public static final int NOTICE_SPECIFIC_UI = 2;
    private Image background;
    private String content;
    private String enddate;
    private int mapId;
    private int px;
    private int py;
    private int shopID;
    private String startdate;
    private byte type;

    public byte getType() {
        return this.type;
    }

    public void setType(byte b) {
        this.type = b;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getStartdate() {
        String str = this.startdate;
        return str.substring(0, str.length() - 3);
    }

    public void setStartdate(String str) {
        this.startdate = str;
    }

    public String getEnddate() {
        String str = this.enddate;
        return str.substring(0, str.length() - 3);
    }

    public void setEnddate(String str) {
        this.enddate = str;
    }

    public int getShopID() {
        return this.shopID;
    }

    public void setShopID(int i) {
        this.shopID = i;
    }

    public int getMapId() {
        return this.mapId;
    }

    public void setMapId(int i) {
        this.mapId = i;
    }

    public int getPx() {
        return this.px;
    }

    public void setPx(int i) {
        this.px = i;
    }

    public int getPy() {
        return this.py;
    }

    public void setPy(int i) {
        this.py = i;
    }

    public Image getBackground() {
        return this.background;
    }

    public void setBackground(Image image) {
        this.background = image;
    }

    public static NoticeItem fromBytes(Message message) {
        NoticeItem noticeItem = new NoticeItem();
        fromBytes(noticeItem, message);
        return noticeItem;
    }

    public static NoticeItem fromBytes(NoticeItem noticeItem, Message message) {
        try {
            noticeItem.type = message.getByte();
            noticeItem.content = message.getString();
            noticeItem.startdate = message.getString();
            noticeItem.enddate = message.getString();
            noticeItem.shopID = message.getInt();
            noticeItem.mapId = message.getInt();
            noticeItem.px = message.getInt();
            noticeItem.py = message.getInt();
            if (noticeItem.type == 0) {
                noticeItem.background = getImageByName(noticeItem.content);
            }
        } catch (Exception e) {
            Tool.error("NoticeItem(Message) is ERROR!!!!!!!!");
            e.printStackTrace();
        }
        return noticeItem;
    }

    public int getClickFunctionType() {
        if (getShopID() < 23711 || getShopID() > 23730) {
            return (getMapId() <= 0 || getShopID() != 0) ? 0 : 1;
        }
        return 2;
    }

    public static Image getImageByName(String str) {
        Image imageLoadColorImage = Utilities.loadColorImage(AniResourceSave.doGetAniResourceFromBytes(str + Utilities.NAME_SUFFIX_PNG), null);
        if (imageLoadColorImage == null) {
            imageLoadColorImage = Utilities.readPNGFile(Utilities.PATH_COMMON + str + Utilities.NAME_SUFFIX_PNG);
        }
        if (imageLoadColorImage == null) {
            Tool.debug("Notice.getImageByName()im == null");
        }
        return imageLoadColorImage;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("type=(" + ((int) this.type) + "),");
        stringBuffer.append("content=(" + this.content + "),");
        stringBuffer.append("startdate=(" + this.startdate + "),");
        stringBuffer.append("enddate=(" + this.enddate + "),");
        stringBuffer.append("shopID=(" + this.shopID + "),");
        stringBuffer.append("mapId=(" + this.mapId + "),");
        stringBuffer.append("px=(" + this.px + "),");
        stringBuffer.append("py=(" + this.py + ")");
        return stringBuffer.toString();
    }
}
