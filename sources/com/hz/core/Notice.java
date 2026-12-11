package com.hz.core;

import com.hz.actor.Player;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Notice {
    public static long currTime = 0;
    private static Notice instance = null;
    public static boolean isCloseNotice = false;
    public static boolean isOneceOpen = false;
    public static boolean isOpen = false;
    public static long saveTime;
    public Vector noticeList = new Vector();
    public NoticeItem nitem = null;

    public static Notice getInstance() {
        if (instance == null) {
            instance = new Notice();
        }
        return instance;
    }

    public void fromBytes(Message message) {
        Vector vector = new Vector();
        currTime = System.currentTimeMillis();
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            vector.addElement(NoticeItem.fromBytes(message));
        }
        this.noticeList = vector;
    }

    public void ClickNoticePlane(NoticeItem noticeItem, Player player) {
        if (noticeItem.getType() != 0) {
            return;
        }
        int clickFunctionType = noticeItem.getClickFunctionType();
        if (clickFunctionType == 0) {
            if (player.isShopMode()) {
                UIHandler.alertMessage(GameText2.STR_NOTICE_SHOP_ERROR);
                return;
            } else if (noticeItem.getMapId() > 0) {
                GameWorld.doJumpMap(noticeItem.getMapId(), noticeItem.getPx(), noticeItem.getPy());
                this.nitem = noticeItem;
                return;
            } else {
                openShop((short) noticeItem.getShopID());
                return;
            }
        }
        if (clickFunctionType == 1) {
            if (player.isShopMode()) {
                UIHandler.alertMessage(GameText2.STR_NOTICE_SHOP_ERROR);
                return;
            } else if (player.isMember()) {
                UIHandler.alertMessage(GameText2.STR_DAILY_TEMP_ERROR);
                return;
            } else {
                GameWorld.doJumpMap(noticeItem.getMapId(), noticeItem.getPx(), noticeItem.getPy());
                return;
            }
        }
        if (clickFunctionType != 2) {
            return;
        }
        if (noticeItem.getShopID() == 23711) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_CRARGE_SHOP);
            return;
        }
        if (noticeItem.getShopID() == 23712) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_CONSUMER_SHOP);
            return;
        }
        if (noticeItem.getShopID() == 23713) {
            UIHandler.createPayAchieveUI();
            return;
        }
        if (noticeItem.getShopID() == 23714) {
            if (OnLineReWard.getInstance().getOnLineReWardItemList() == null || OnLineReWard.getInstance().getOnLineReWardItemList().size() <= 0) {
                UIHandler.alertMessage(GameText2.STR_ONLINEREWARD_NULL_ITEM);
            } else {
                UIAction.doMenuButton(UIDefine.EVENT_ALL_ONLINE_REWARD);
            }
        }
    }

    public void openShop(short s) {
        GameWorld.doBrowseShop(s, null);
        this.nitem = null;
    }

    public boolean isSameOneDay(long j, long j2) {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j)).equals(new SimpleDateFormat("yyyy-MM-dd").format(new Date(j2)));
    }
}
