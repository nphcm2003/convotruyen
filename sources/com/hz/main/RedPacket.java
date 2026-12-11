package com.hz.main;

import com.hz.gui.GGameIcon;
import com.hz.net.Message;
import com.hz.sprite.AnimationCallback;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class RedPacket {
    private static RedPacket instance;
    private Vector RedPackets = new Vector();
    private boolean isRedPacketState = false;
    private int redpacketAni = 6004;
    private int openAni = 6003;

    public static RedPacket getInstance() {
        if (instance == null) {
            instance = new RedPacket();
        }
        return instance;
    }

    public void setRedPacketState(boolean z) {
        this.isRedPacketState = z;
    }

    public void AddRedPacket(ChatMsg chatMsg) {
        if (chatMsg == null || !chatMsg.isLuckMoney() || chatMsg.getSenderId() >= 10) {
            return;
        }
        this.RedPackets.addElement(chatMsg);
    }

    public void ShowRedPacket() {
        if (this.RedPackets.isEmpty() || this.RedPackets.size() <= 0) {
            return;
        }
        if (UIHandler.getUIByType(UIDefine.TYPE_RED_PACKET) == null) {
            this.isRedPacketState = false;
        }
        if (this.isRedPacketState) {
            return;
        }
        UIHandler.createRedPacketUI((ChatMsg) this.RedPackets.firstElement());
        this.isRedPacketState = true;
    }

    public void PlayRedPacketAnimation(GGameIcon gGameIcon) {
        GameSprite gameSpriteCreateSprite = GameSprite.createSprite(this.redpacketAni);
        if (gameSpriteCreateSprite == null) {
            return;
        }
        gameSpriteCreateSprite.setMotionAlive(true);
        gameSpriteCreateSprite.setMotionTurnOff(true);
        gameSpriteCreateSprite.setCurAnimationLoopTime(-1);
        gGameIcon.setSprite(gameSpriteCreateSprite);
    }

    public void PlayFireworksAnimation(final ChatMsg chatMsg) {
        UIHandler uIByType = UIHandler.getUIByType(UIDefine.TYPE_RED_PACKET);
        GGameIcon gGameIcon = (GGameIcon) uIByType.getGWidgetByEventType(UIDefine.EVENT_RED_PACKET);
        if (gGameIcon == null) {
            return;
        }
        gGameIcon.setShow(false);
        GGameIcon gGameIcon2 = (GGameIcon) uIByType.getGWidgetByEventType(UIDefine.EVENT_RED_PACKET_OPEN_FIREWORKS);
        if (gGameIcon2 == null) {
            return;
        }
        gGameIcon2.setShow(true);
        GameSprite gameSpriteCreateSprite = GameSprite.createSprite(this.openAni);
        if (gameSpriteCreateSprite == null) {
            return;
        }
        gameSpriteCreateSprite.setMotionAlive(true);
        gameSpriteCreateSprite.setMotionTurnOff(true);
        gameSpriteCreateSprite.setCurAnimationLoopTime(1);
        gGameIcon2.setSprite(gameSpriteCreateSprite);
        gameSpriteCreateSprite.aniCallback = new AnimationCallback() { // from class: com.hz.main.RedPacket.1
            @Override // com.hz.sprite.AnimationCallback
            public void callBack() {
                RedPacket.this.doGetLuckMoney(chatMsg);
            }
        };
    }

    public void openRedPacket(UIHandler uIHandler) {
        UIObject uIObject;
        ChatMsg chatMsg;
        if (this.RedPackets.isEmpty() || this.RedPackets.size() <= 0 || (uIObject = uIHandler.getUIObject()) == null || (chatMsg = (ChatMsg) uIObject.object) == null) {
            return;
        }
        PlayFireworksAnimation(chatMsg);
    }

    public void CloseRedPacket() {
        ChatMsg chatMsg;
        UIHandler uIByType = UIHandler.getUIByType(UIDefine.TYPE_RED_PACKET);
        UIObject uIObject = uIByType.getUIObject();
        if (uIObject == null || (chatMsg = (ChatMsg) uIObject.object) == null) {
            return;
        }
        this.RedPackets.removeElement(chatMsg);
        this.isRedPacketState = false;
        UIHandler.deleteUI(uIByType);
        uIByType.cycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetLuckMoney(ChatMsg chatMsg) {
        Message receiveMsg;
        String str;
        Message message = new Message(13558);
        message.putByte((byte) 2);
        message.putLong(chatMsg.luckMoneyID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(GameText.getText(15), receiveMsg.getString(), (byte) 113, true);
                return;
            }
            byte b = receiveMsg.getByte();
            int i = receiveMsg.getInt();
            int i2 = receiveMsg.getInt();
            if (b == 1) {
                GameWorld.myPlayer.money1 = i2;
                str = GameText.STR_MONEY1;
            } else if (b == 2) {
                GameWorld.myPlayer.money2 = i2;
                str = GameText.STR_MONEY2;
            } else if (b != 3) {
                str = "";
            } else {
                GameWorld.myPlayer.money3 = i2;
                str = GameText.STR_MONEY3;
            }
            UIHandler.alertMessage(GameText.getText(15), GameText2.STR_CONGRATULATE + i + str, (byte) 113, true);
        }
    }
}
