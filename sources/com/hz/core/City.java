package com.hz.core;

import com.hz.actor.Player;
import com.hz.main.GameForm;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class City {
    public int masterId;
    GameSprite sprite;
    public boolean isOtherPlayer = false;
    public byte race = 0;
    public String cityScaleName = "";
    public byte cityBranch = 0;
    public byte cityStatus = 0;
    public String cityStatusName = "";
    public int prosperityDegree = 0;
    public int armyStrength = 0;
    public int money1 = 0;
    public int money2 = 0;
    public int money3 = 0;
    public byte storageNum = 0;
    public String cityName = "";
    public String citySign = "";
    public long icon1 = 0;
    public long icon2 = 0;
    public long icon3 = 0;
    public byte masterLevel = 0;
    public String masterName = "";
    public String masterCountryName = "";
    public String masterUnionName = "";

    public int getMasterId() {
        return this.masterId;
    }

    public GameSprite getMasterSprite() {
        if (this.sprite == null) {
            this.sprite = GameSprite.createSpriteByIcon(this.icon1, this.icon2, this.icon3, false);
        }
        return this.sprite;
    }

    public static City fromBytes(Message message) {
        City city = new City();
        try {
            city.cityName = message.getString();
            city.cityScaleName = message.getString();
            city.cityStatusName = message.getString();
            city.citySign = message.getString();
            city.masterId = message.getInt();
            city.masterName = message.getString();
            city.masterLevel = message.getByte();
            city.icon1 = message.getLong();
            city.icon2 = message.getLong();
            city.icon3 = message.getLong();
            city.prosperityDegree = message.getInt();
            city.armyStrength = message.getInt();
            city.masterCountryName = message.getString();
            city.masterUnionName = message.getString();
            city.money1 = message.getInt();
            city.money2 = message.getInt();
            city.money3 = message.getInt();
        } catch (Exception unused) {
        }
        return city;
    }

    public boolean doGetMoney() {
        Message receiveMsg;
        if (this.money1 == 0 && this.money2 == 0 && this.money3 == 0) {
            UIHandler.alertMessage(GameText.STR_CITY_DO_GET_MONEY_FAIL);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createGetCityMoneyMsg(this.masterId)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        this.money1 -= i;
        this.money2 -= i2;
        this.money3 -= i3;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return true;
        }
        player.addValue(11, i);
        player.addValue(12, i2);
        player.addValue(13, i3);
        return true;
    }

    public boolean doCityNameModify() {
        Message messageWaitForGameForm;
        if (!SafeLock.doSafeLockVerify() || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createInputForm(11, GameText.STR_CITY_CHANGE_NAME_TITLE, GameText.STR_CITY_NAME, this.cityName, 20, 0))) == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        if (!MsgHandler.waitForRequest(MsgHandler.createModifyCityNameMsg(this.masterId, string))) {
            return false;
        }
        this.cityName = string;
        return true;
    }

    public boolean doCitySignModify() {
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createInputForm(12, GameText.STR_CITY_SIGN_CHANGE_TITLE, GameText.STR_CITY_SIGN_CON, this.citySign, 100, 0));
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        if (!MsgHandler.waitForRequest(MsgHandler.createModifyCitySignMsg(this.masterId, string))) {
            return false;
        }
        this.citySign = string;
        return true;
    }

    public static City doViewCityInfo(int i) {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createBrowseCityInfoMsg(i)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            return fromBytes(receiveMsg);
        }
        return null;
    }

    public static boolean doEnterCity(int i) {
        return MsgHandler.waitForRequest(MsgHandler.createJumpCityMessage(i, 64), 90, 180);
    }

    public static void doCityMenuButton(int i, City city, UIHandler uIHandler) {
        boolean zDoCityNameModify;
        if (city == null) {
            return;
        }
        switch (i) {
            case UIHandler.EVENT_ALL_CITY_CHANGE_NAME /* 11140 */:
                zDoCityNameModify = city.doCityNameModify();
                break;
            case UIHandler.EVENT_ALL_CITY_CHANGE_SIGN /* 11141 */:
                zDoCityNameModify = city.doCitySignModify();
                break;
            case UIHandler.EVENT_ALL_CITY_GET_MONEY /* 11142 */:
                zDoCityNameModify = city.doGetMoney();
                break;
            case UIHandler.EVENT_ALL_CITY_INTO /* 11143 */:
                if (uIHandler != null && uIHandler.getUIObject() != null) {
                    uIHandler.getUIObject().setStatusBit(false, 16);
                    MessageFrame.clearUIMsgFrame(uIHandler.getFrameContainer());
                }
                doEnterCity(city.getMasterId());
            default:
                zDoCityNameModify = false;
                break;
        }
        if (!zDoCityNameModify || uIHandler == null) {
            return;
        }
        UIHandler.updateCityInfoUI(uIHandler, city, false);
    }
}
