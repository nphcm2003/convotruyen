package com.hz.core;

import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class PetGuide {
    public int itemid;
    public short itemslotPos;
    public Vector vPetList;

    public static void doPetGuideList(Item item) {
        Message receiveMsg;
        UIHandler.closeAllUI();
        if (item == null) {
            return;
        }
        Message message = new Message(12034);
        message.putShort(item.slotPos);
        message.putInt(item.id);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            PetGuide petGuide = new PetGuide();
            petGuide.itemslotPos = item.slotPos;
            petGuide.itemid = item.id;
            petGuide.vPetList = new Vector();
            for (int i = 0; i < b; i++) {
                MyPet myPet = new MyPet(null);
                myPet.setId(receiveMsg.getInt());
                myPet.setName(receiveMsg.getString());
                myPet.setLevel((byte) receiveMsg.getInt());
                myPet.setJob((byte) receiveMsg.getInt());
                myPet.compre = (byte) receiveMsg.getInt();
                myPet.grow = (byte) receiveMsg.getInt();
                myPet.setIcon1(receiveMsg.getLong());
                myPet.grade = receiveMsg.getByte();
                petGuide.vPetList.addElement(myPet);
            }
            UIHandler.createPetGuideUI(petGuide);
        }
    }

    public static void doPetGuideSelect(short s, int i, int i2) {
        Player player;
        PlayerBag playerBag;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || (player = GameWorld.myPlayer) == null || (playerBag = player.bag) == null) {
            return;
        }
        Message message = new Message(12032);
        message.putShort(s);
        message.putInt(i);
        message.putInt(i2);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            playerBag.removeBagItemByPos(s, 1);
            try {
                UIHandler.alertMessage(MsgHandler.processAddItemMsg(receiveMsg, 2));
            } catch (Exception unused) {
            }
            boolean z = receiveMsg.getBoolean();
            UIHandler.updateWorldPlayerInfoUI();
            if (z) {
                UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH);
            }
        }
    }

    public MyPet getPetByIndex(int i) {
        Vector vector = this.vPetList;
        if (vector == null || Tool.isArrayIndexOutOfBounds(i, vector)) {
            return null;
        }
        return (MyPet) this.vPetList.elementAt(i);
    }
}
