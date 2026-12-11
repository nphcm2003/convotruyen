package com.hz.ui;

import com.hz.actor.ListPlayer;
import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Achieve;
import com.hz.core.ActivityData;
import com.hz.core.ActorLoginReward;
import com.hz.core.Arena;
import com.hz.core.Authentication;
import com.hz.core.AutoSellItem;
import com.hz.core.Boss;
import com.hz.core.ChargeActivity;
import com.hz.core.ChatUp;
import com.hz.core.City;
import com.hz.core.ColorBox;
import com.hz.core.Core;
import com.hz.core.CostReward;
import com.hz.core.Country;
import com.hz.core.CountryBoss;
import com.hz.core.CountryWar;
import com.hz.core.Craftsman;
import com.hz.core.CreatPlayer;
import com.hz.core.Daily;
import com.hz.core.Define;
import com.hz.core.DiscountShop;
import com.hz.core.Enchant;
import com.hz.core.Escort;
import com.hz.core.FeedbackApp;
import com.hz.core.FilpGame;
import com.hz.core.Furnace;
import com.hz.core.GameUpGrade;
import com.hz.core.GuessGame;
import com.hz.core.GuideManager;
import com.hz.core.InfoData;
import com.hz.core.Item;
import com.hz.core.LinkupGame;
import com.hz.core.LoginLotteryDraw;
import com.hz.core.LotteryDraw;
import com.hz.core.Mail;
import com.hz.core.Marry;
import com.hz.core.MarryWish;
import com.hz.core.MessageFrame;
import com.hz.core.Milestone;
import com.hz.core.Mission;
import com.hz.core.MountGuide;
import com.hz.core.MountRaiders;
import com.hz.core.MoveWarehouse;
import com.hz.core.NewArena;
import com.hz.core.NewArenaRank;
import com.hz.core.NewArenaReward;
import com.hz.core.NewEscort;
import com.hz.core.Notice;
import com.hz.core.NoticeItem;
import com.hz.core.ObjectData;
import com.hz.core.OnLineReWard;
import com.hz.core.OnLineReWardItem;
import com.hz.core.OpenVip;
import com.hz.core.Param;
import com.hz.core.PayDescribe;
import com.hz.core.PayInfo;
import com.hz.core.PetComposite;
import com.hz.core.PetEvolve;
import com.hz.core.PetGuide;
import com.hz.core.PetSeal;
import com.hz.core.Photo;
import com.hz.core.PicPanel;
import com.hz.core.PlayerBag;
import com.hz.core.PlayerCard;
import com.hz.core.PlayerRaiders;
import com.hz.core.PlayerRaidersComment;
import com.hz.core.PlayerTurnMonster;
import com.hz.core.Point;
import com.hz.core.Raiders;
import com.hz.core.ReportStatement;
import com.hz.core.ReportStatementData;
import com.hz.core.ShopItem;
import com.hz.core.Skill;
import com.hz.core.SkyArena;
import com.hz.core.SpriteGuide;
import com.hz.core.Talent;
import com.hz.core.TeamBoss;
import com.hz.core.UseByOneKey;
import com.hz.core.Vitality;
import com.hz.core.WarArmy;
import com.hz.core.WarBuild;
import com.hz.core.WarCommand;
import com.hz.core.WaterPipeGame;
import com.hz.gui.GContainer;
import com.hz.gui.GGameIcon;
import com.hz.gui.GIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GTextArea;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.ChatMsg;
import com.hz.main.GameCanvas;
import com.hz.main.GameForm;
import com.hz.main.GameStore;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.RedPacket;
import com.hz.main.SafeLock;
import com.hz.main.ServerInfo;
import com.hz.main.WorldMap;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.lori.app.PipActivity;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class UIAction implements UIListener {
    public static final byte STORAGETYPE1 = 1;
    public static final byte STORAGETYPE2 = 2;
    public static final byte STORAGETYPE3 = 3;
    public static final byte STORAGETYPE4 = 4;
    private static UIAction instance;
    public static String[] menuStr = {GameText.STR_SHARE_TO_MICROBLOG, GameText.getText(4)};
    int chatChannelType;
    private long lastTimes = 0;
    private long times = 0;

    private void processKeyShopLayer(UIHandler uIHandler, int i) {
    }

    private final void processKeyTwiceSureLayer(UIHandler uIHandler, int i) {
    }

    private UIAction() {
    }

    public static UIAction getUIActionInstance() {
        if (instance == null) {
            instance = new UIAction();
        }
        return instance;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    private final void processAreaMessageWinLayer(UIHandler uIHandler, int i) {
        Object objElementAt;
        String text;
        UIObject uIObject;
        Object obj;
        Talent[] talentArr;
        UIObject uIObject2;
        byte b;
        boolean z;
        int i2;
        Country country;
        if (uIHandler == null) {
            return;
        }
        UIObject uIObject3 = uIHandler.getUIObject();
        UIHandler parent = uIHandler.getParent();
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(2);
        if (gWindow == null) {
            return;
        }
        Object obj2 = gWindow.getObj();
        if (obj2 == null) {
            uIHandler.close();
            return;
        }
        if (obj2 instanceof Vector) {
            Vector vector = (Vector) obj2;
            if (Tool.isArrayIndexOutOfBounds(gWindow.focusIndex, vector)) {
                objElementAt = null;
            } else {
                objElementAt = vector.elementAt(gWindow.focusIndex);
            }
        } else {
            objElementAt = null;
        }
        GLabel gLabel = (GLabel) gWindow.focusWidget;
        if (gLabel == null || (text = gLabel.getText()) == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        if (i == 4 || i == 5) {
            if (subType == 13) {
                Item item = (Item) objElementAt;
                if (item != null) {
                    String str = item.getNameInfo() + "\n" + item.getDesc(null);
                    if (item.isPetType()) {
                        str = (str + "\n") + PowerString.makeColorString(GameText.STR_SEE_PET_TIP, 16776960);
                    }
                    UIHandler.updateAreaMessageTextAreaInfo(uIHandler, str);
                    return;
                }
                return;
            }
            if (subType == 14) {
                Mission mission = (Mission) objElementAt;
                if (mission != null) {
                    UIHandler.updateAreaMessageTextAreaInfo(uIHandler, mission.getDetails(false));
                    return;
                }
                return;
            }
            if (subType == 27) {
                if (!(objElementAt instanceof Item) || parent == null || uIObject3 == null) {
                    return;
                }
                UIHandler.updateAreaMessageTextAreaInfo(uIHandler, GameWorld.getItemCombinSelectItemInfo((Item) objElementAt, parent.getSubType() == 6));
                return;
            }
            if (subType == 63 && (objElementAt instanceof Enchant) && parent != null) {
                Enchant enchant = (Enchant) objElementAt;
                if (enchant == null) {
                    uIHandler.close();
                    return;
                }
                if (enchant.item == null || enchant.enchantshopitem == null) {
                    return;
                }
                String str2 = enchant.item.name;
                if (enchant.item.isUpgradeItem) {
                    str2 = str2 + PowerString.makeColorString("(Tiến bậc)", 16776960);
                }
                UIHandler.updateAreaMessageTextAreaInfo(uIHandler, Utilities.manageString(GameText2.STR_ENCHANT_SHOP_BUY_INFO, ((ShopItem) enchant.enchantshopitem).getMoneyString()) + "\n" + PowerString.makeColorString(str2, Define.getGradeColor(enchant.item.grade)) + "\n" + enchant.item.getDesc(GameWorld.myPlayer));
                return;
            }
            return;
        }
        if (i == 0) {
            if (subType == 21) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    doWarArmyEvent(parent, ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 22) {
                uIHandler.close();
                if (!(objElementAt instanceof Integer) || uIObject3 == null || (country = uIObject3.getCountry()) == null) {
                    return;
                }
                int iIntValue = ((Integer) objElementAt).intValue();
                if (iIntValue == 30105 || iIntValue == 30106) {
                    Country.doWinActionDo(country);
                    return;
                }
                return;
            }
            if (subType == 20) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    switch (((Integer) objElementAt).intValue()) {
                        case UIHandler.EVENT_ALL_ARMY_VIEW_DECLARE_COUNTRY /* 30100 */:
                            Country.doViewCountryInfo(uIObject3.intValue1);
                            break;
                        case UIHandler.EVENT_ALL_ARMY_AGREE_DECLARE_MONEY /* 30101 */:
                            Country.doWarDeclareAsk(1);
                            break;
                        case UIHandler.EVENT_ALL_ARMY_REFUSE_DECLARE_MONEY /* 30102 */:
                            Country.doWarDeclareAsk(2);
                            break;
                    }
                    return;
                }
                return;
            }
            if (subType == 19) {
                if (objElementAt instanceof Integer) {
                    doCountryWarEvent(parent, ((Integer) objElementAt).intValue());
                }
                uIHandler.close();
                return;
            }
            if (subType == 15) {
                if (objElementAt instanceof Integer) {
                    doMenuButton(parent, ((Integer) objElementAt).intValue());
                }
                uIHandler.close();
                return;
            }
            if (subType == 16) {
                if (objElementAt instanceof Integer) {
                    doMenuButton(parent, ((Integer) objElementAt).intValue());
                }
                uIHandler.close();
                return;
            }
            if (subType == 13) {
                Item item2 = (Item) objElementAt;
                if (item2 == null) {
                    uIHandler.close();
                    return;
                }
                String str3 = item2.getNameInfo() + "\n" + item2.getDesc(null);
                if (item2.isPetType()) {
                    str3 = (str3 + "\n") + PowerString.makeColorString(GameText.STR_SEE_PET_TIP, 16776960);
                }
                UIHandler.updateAreaMessageTextAreaInfo(uIHandler, str3);
                if (gWindow.oldFocusIndex != gWindow.focusIndex) {
                    return;
                }
                ChatMsg.doPetSee(item2, uIObject3.intValue1);
                return;
            }
            if (subType == 14) {
                Mission mission2 = (Mission) objElementAt;
                if (mission2 == null) {
                    uIHandler.close();
                    return;
                } else {
                    UIHandler.updateAreaMessageTextAreaInfo(uIHandler, mission2.getDetails(false));
                    return;
                }
            }
            if (subType == 3) {
                if (obj2 instanceof Object[]) {
                    uIHandler.close();
                    if (text.equals(GameText.getText(79))) {
                        Object[] objArr = (Object[]) obj2;
                        ListPlayer.doSeePlayerPet((Player) objArr[0], (Item) objArr[1], uIHandler);
                        return;
                    }
                    return;
                }
                return;
            }
            if (subType == 56) {
                if (obj2 instanceof Object[]) {
                    uIHandler.close();
                    if (text.equals(GameText.getText(79))) {
                        Object[] objArr2 = (Object[]) obj2;
                        Player player = (Player) objArr2[0];
                        PlayerRaiders.doSeePlayerRaidersPet(player, parent);
                        return;
                    }
                    return;
                }
                return;
            }
            if (subType == 10) {
                if (objElementAt instanceof Integer) {
                    if (Escort.doEscortEventMsg(GameCanvas.getEscort(), ((Integer) objElementAt).intValue())) {
                        uIHandler.close();
                        return;
                    }
                    return;
                }
                return;
            }
            if (subType == 7) {
                if (obj2 instanceof ActivityData) {
                    ActivityData activityData = (ActivityData) obj2;
                    uIHandler.close();
                    if (text.equals(GameText.getText(GameText.TI_INTO_ACTIVITY_MAP)) || text.equals(GameText.getText(GameText.TI_ENTER))) {
                        activityData.doJumpMap();
                        return;
                    }
                    return;
                }
                return;
            }
            if (subType == 4) {
                if ((obj2 instanceof Item) || (obj2 instanceof ShopItem)) {
                    uIHandler.close();
                    processShopItemMenu(uIHandler.getParent(), obj2, text);
                    return;
                }
                return;
            }
            if (subType == 72) {
                Item item3 = (Item) obj2;
                if (uIObject3 == null || item3 == null) {
                    uIHandler.close();
                    return;
                }
                uIObject3.getItem();
                Player player2 = uIObject3.getPlayer();
                int i3 = uIObject3.intValue1;
                if (text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                if (text.equals(GameText2.STR_EQ_IDENTIFY_COMMON)) {
                    parent.setStatusFlag(false, 524288);
                    GameWorld.doWorldIdentifyItemAction(parent, player2, item3, null, false);
                    uIHandler.close();
                    return;
                } else {
                    if (text.equals(GameText2.STR_EQ_IDENTIFY_UPGRADE)) {
                        if (!item3.isUpgradeItem) {
                            UIHandler.alertMessage(GameText2.STR_EQ_IDENTIFY_CANNOT_UPGRADE);
                        } else {
                            parent.setStatusFlag(true, 524288);
                            GameWorld.doWorldIdentifyItemAction(parent, player2, item3, null, false);
                        }
                        uIHandler.close();
                        return;
                    }
                    return;
                }
            }
            if (subType == 17) {
                Item item4 = (Item) obj2;
                if (uIObject3 == null || item4 == null) {
                    uIHandler.close();
                    return;
                }
                Item item5 = uIObject3.getItem();
                Player player3 = uIObject3.getPlayer();
                byte b2 = (byte) uIObject3.intValue1;
                if (parent == null || !parent.isStatusFlag(524288)) {
                    b = 1;
                    z = false;
                    i2 = 4;
                } else {
                    z = true;
                    i2 = 4;
                    b = 3;
                }
                if (text.equals(GameText.getText(i2))) {
                    uIHandler.close();
                    return;
                }
                if (text.equals(GameText.getText(152))) {
                    GameWorld.doWorldIdentifyItemAction(parent, player3, item4, uIHandler, false);
                    return;
                }
                if (text.equals(GameText.getText(153)) && MsgHandler.waitForRequest(MsgHandler.createIdentifyAsk(b2, item4.slotPos, item4.id, true, z))) {
                    String str4 = PowerString.makeColorString(GameText.STR_IDENTIFY_RESULT, 65280) + "\n" + Item.getEquipCompareDesc(item5, item4, b);
                    if (b2 == 1) {
                        player3.bag.setItem(item5, item4.slotPos);
                        if (parent != null) {
                            parent.notifyLayerAction(50);
                        }
                    } else {
                        item5.setItemPowerDataTo(item4);
                    }
                    UIHandler.updateIdentifyMessageUI(parent, item4, player3, uIHandler, item5, 2, str4);
                    return;
                }
                return;
            }
            if (subType == 50) {
                Item item6 = (Item) objElementAt;
                Item item7 = (Item) uIHandler.getObj();
                if (item6 == null) {
                    uIHandler.close();
                    return;
                } else {
                    GameWorld.doWorldAttachChangeGemSelect(item6, item7, uIHandler);
                    return;
                }
            }
            if (subType == 1) {
                Item item8 = (Item) objElementAt;
                Item item9 = (Item) uIHandler.getObj();
                if (item8 == null) {
                    if (text.equals(GameText.STR_REPLACE_INLAY_GEM)) {
                        GameWorld.doWorldAttachChangeGemMenu(item9, parent);
                    }
                    uIHandler.close();
                    return;
                } else {
                    if (item9.isAttackBroken() && UIHandler.waitForTwiceSureUI(GameText.getText(1), item9.getAttackTwoSureInfo(), 6) == 20) {
                        return;
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    GameWorld.doWorldAttachItemAction(GameWorld.myPlayer, item9, item8, stringBuffer);
                    UIHandler.updateAttachMessageUI(uIHandler, GameWorld.myPlayer, stringBuffer.toString(), false);
                    UIHandler.updateDataToEquipPopUI(UIHandler.getUIByType(4), GameWorld.myPlayer, item9, false);
                    UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), GameWorld.myPlayer, false);
                    return;
                }
            }
            if (subType == 0) {
                if (obj2 instanceof Object[]) {
                    Object[] objArr3 = (Object[]) obj2;
                    uIHandler.close();
                    if (!text.equals(GameText.getText(125))) {
                        if (text.equals(GameText.getText(23))) {
                            Item item10 = (Item) objArr3[0];
                            int[] iArr = (int[]) objArr3[1];
                            ShopItem.getGoodsProvideInfo(uIHandler.getParent(), item10, iArr[2], iArr);
                            return;
                        }
                        return;
                    }
                    if (parent == null || (uIObject2 = (UIObject) parent.getObj()) == null) {
                        return;
                    }
                    uIObject2.setItem((Item) objArr3[0]);
                    uIObject2.setOrderItem((Item) objArr3[0]);
                    processGoodsInitPage(parent, GameText.getText(114));
                    return;
                }
                return;
            }
            if (subType == 23) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    doWarUnionEvent(parent, ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 24) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    int iIntValue2 = ((Integer) objElementAt).intValue();
                    if (iIntValue2 == -10) {
                        doWarUnionEvent(parent, UIHandler.EVENT_ALL_UNION_APPLY_HELP);
                        return;
                    }
                    if (iIntValue2 == -11) {
                        doWarUnionEvent(parent, UIHandler.EVENT_ALL_UPPAGE);
                        return;
                    } else if (iIntValue2 == -12) {
                        doWarUnionEvent(parent, UIHandler.EVENT_ALL_DOWNPAGE);
                        return;
                    } else {
                        Country.doViewCountryInfo(iIntValue2);
                        return;
                    }
                }
                return;
            }
            if (subType == 25) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    doMenuButton(parent, ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 26) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    doShopEvent(parent, ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 28) {
                if (!(objElementAt instanceof Integer)) {
                    uIHandler.close();
                    return;
                }
                switch (((Integer) objElementAt).intValue()) {
                    case UIHandler.EVENT_ALL_ITEM_COMBIN_CONTINUE /* 11185 */:
                        GameWorld.doItemCombin_3(parent, uIHandler);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_COMBIN_REPLACE /* 11186 */:
                        GameWorld.doItemCombin_5(parent, uIHandler, (byte) 0);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_COMBIN_REPLACE_POWER /* 11188 */:
                        GameWorld.doItemCombin_5(parent, uIHandler, (byte) 1);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_COMBIN_REPLACE_SKILL /* 11189 */:
                        GameWorld.doItemCombin_5(parent, uIHandler, (byte) 2);
                        break;
                }
                return;
            }
            if (subType == 29) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    GameWorld.doPartnerAdd((byte) ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 30 || subType == 31) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    doTeamBossEvent(parent, ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 53 || subType == 54) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    doCountryBossEvent(parent, ((Integer) objElementAt).intValue());
                    return;
                }
                return;
            }
            if (subType == 27) {
                if (!(objElementAt instanceof Item) || parent == null || uIObject3 == null) {
                    uIHandler.close();
                    return;
                }
                Item item11 = (Item) objElementAt;
                if (gWindow.focusIndex != gWindow.oldFocusIndex) {
                    UIHandler.updateAreaMessageTextAreaInfo(uIHandler, GameWorld.getItemCombinSelectItemInfo(item11, parent.getSubType() == 6));
                    return;
                } else {
                    GameWorld.doItemCombin_2_2(parent, uIObject3.getShopItem(), item11);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 32) {
                if (!(objElementAt instanceof Integer) || parent == null) {
                    uIHandler.close();
                    return;
                } else {
                    uIHandler.close();
                    doArenaEvent(parent, ((Integer) objElementAt).intValue());
                    return;
                }
            }
            if (subType == 33) {
                if (!(objElementAt instanceof int[])) {
                    uIHandler.close();
                    return;
                } else {
                    ListPlayer.vipSelect(uIHandler, (int[]) objElementAt);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 79) {
                if (!(objElementAt instanceof int[])) {
                    uIHandler.close();
                    return;
                } else {
                    ListPlayer.vipLevelUpSelect(uIHandler, (int[]) objElementAt);
                    return;
                }
            }
            if (subType == 80) {
                if (!(objElementAt instanceof int[])) {
                    uIHandler.close();
                    return;
                } else {
                    MoveWarehouse.MoveWarehouseLevelUpSelect(uIHandler, (int[]) objElementAt);
                    return;
                }
            }
            if (subType == 34) {
                if (!(objElementAt instanceof Integer)) {
                    uIHandler.close();
                    return;
                } else {
                    ListPlayer.answerSelect(((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 57) {
                if (!(objElementAt instanceof Integer)) {
                    uIHandler.close();
                    return;
                } else {
                    processPetRaidersLayer(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 58) {
                if (!(objElementAt instanceof Integer)) {
                    uIHandler.close();
                    return;
                } else {
                    processMountRaidersLayer(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 35) {
                if (!(objElementAt instanceof Integer) || parent == null) {
                    uIHandler.close();
                    return;
                } else {
                    ListPlayer.doMasterListAccept(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 36) {
                if (!(objElementAt instanceof Integer) || parent == null) {
                    uIHandler.close();
                    return;
                } else {
                    LotteryDraw.doLotteryDraw(uIHandler, ((Integer) objElementAt).intValue());
                    return;
                }
            }
            if (subType == 37) {
                if (!(objElementAt instanceof Integer) || parent == null) {
                    uIHandler.close();
                    return;
                } else {
                    doLotteryDraw(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 41) {
                if (!(objElementAt instanceof Integer) || parent == null) {
                    uIHandler.close();
                    return;
                } else {
                    ActivityData.doSelectPollList(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 40) {
                if (!(objElementAt instanceof Integer)) {
                    uIHandler.close();
                    return;
                } else {
                    ((Integer) objElementAt).intValue();
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 42) {
                if (!(obj2 instanceof Object[]) || parent == null) {
                    uIHandler.close();
                    return;
                }
                Object[] objArr4 = (Object[]) obj2;
                Model model = (Model) objArr4[0];
                Photo photo = (Photo) objArr4[1];
                if (text.equals(GameText.getText(52))) {
                    Photo.doDeletePhotoSay(model, photo, parent);
                } else if (text.equals(GameText.getText(209))) {
                    Photo.doPhotoSayShow(model, photo, parent);
                } else if (text.equals(GameText.getText(210))) {
                    Photo.doPhotoSayHide(model, photo, parent);
                }
                uIHandler.close();
                return;
            }
            if (subType == 43) {
                if (!(obj2 instanceof Object[]) || parent == null) {
                    uIHandler.close();
                    return;
                }
                Object[] objArr5 = (Object[]) obj2;
                Model model2 = (Model) objArr5[0];
                PlayerCard playerCard = (PlayerCard) objArr5[1];
                if (text.equals(GameText.STR_PLAYER_CARD_SEE)) {
                    doMenuButton(uIHandler, UIHandler.EVENT_ALL_CARD_VIEW, model2);
                } else if (text.equals(GameText.STR_PLAYER_CARD_CREATE) && playerCard.doPlayerCardGenerate()) {
                    UIHandler.createPlayerCardUI(model2, playerCard);
                }
                uIHandler.close();
                return;
            }
            if (subType == 44) {
                if (!(obj2 instanceof Object[]) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Object[] objArr6 = (Object[]) obj2;
                    Skill.doPlayerSkillDropSelect((Player) objArr6[0], (Skill) objArr6[1], uIHandler, text);
                    return;
                }
            }
            if (subType == 45) {
                if (!(obj2 instanceof Object[]) || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Object[] objArr7 = (Object[]) obj2;
                    GameWorld.doSelectPetAddSkillMenu((Item) objArr7[0], text, uIHandler, (MyPet) objArr7[1], (Vector) objArr7[2], (Vector) objArr7[3], (Item) objArr7[4]);
                    return;
                }
            }
            if (subType == 46) {
                if (!(obj2 instanceof Object[]) || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                Object[] objArr8 = (Object[]) obj2;
                GameWorld.doSelectPetAddSkillMenu2(text, (MyPet) objArr8[0], (Item) objArr8[1]);
                uIHandler.close();
                return;
            }
            if (subType == 47) {
                if (!(objElementAt instanceof Integer) || parent == null) {
                    uIHandler.close();
                    return;
                } else {
                    doPlayerMissionListEvent(parent, ((Integer) objElementAt).intValue(), null);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 48) {
                if (!(obj2 instanceof Object[]) || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Object[] objArr9 = (Object[]) obj2;
                    GameWorld.doPetUseResetItemMenuSelect((MyPet) objArr9[0], (Item) objArr9[1], text);
                    return;
                }
            }
            if (subType == 49) {
                if (!(obj2 instanceof Object[]) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Object[] objArr10 = (Object[]) obj2;
                    GameWorld.doItemStarMenuSelect(uIHandler, (Item) objArr10[0], text, (Player) objArr10[1]);
                    return;
                }
            }
            if (subType == 75) {
                if (!(obj2 instanceof Object[]) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Object[] objArr11 = (Object[]) obj2;
                    GameWorld.doItemStar(uIHandler, (Item) objArr11[0], text, (Player) objArr11[1]);
                    return;
                }
            }
            if (subType == 74) {
                if (!(obj2 instanceof Object[]) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Object[] objArr12 = (Object[]) obj2;
                    GameWorld.doItemUpgradeStarMenuSelect(uIHandler, (Item) objArr12[0], text, (Player) objArr12[1]);
                    return;
                }
            }
            if (subType == 78) {
                if (text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    LoginLotteryDraw.doPlayMenuSelect(uIHandler, text);
                    return;
                }
            }
            if (subType == 51) {
                if (!(obj2 instanceof Achieve) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                if (text.equals(GameText.STR_PAY_DESCRIBE_IN_RECHARGE)) {
                    UIHandler.createPayInfoListUI();
                    uIHandler.close();
                    return;
                } else if (text.equals(GameText.getText(67))) {
                    Achieve.doSeePayAchieveItemSelect(parent, (Achieve) obj2);
                    uIHandler.close();
                    return;
                } else {
                    if (text.equals(GameText.getText(185))) {
                        ((Achieve) obj2).doSeePayAchieveItem(parent, true);
                        return;
                    }
                    return;
                }
            }
            if (subType == 52) {
                if (!(obj2 instanceof GameUpGrade) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                GameUpGrade gameUpGrade = (GameUpGrade) obj2;
                if (text.equals(GameText.getText(GameText.TI_ENTER))) {
                    parent.close();
                    GameUpGrade.doGameUpgradeJumpMap(gameUpGrade.id, gameUpGrade.stonenum);
                    return;
                }
                return;
            }
            if (subType == 55) {
                if (!(objElementAt instanceof PetComposite) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    PetComposite.doPetCompositeSelect(parent, (PetComposite) objElementAt);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 59) {
                if (!(objElementAt instanceof Craftsman) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Furnace.doOpenCraftsman(parent, (Craftsman) objElementAt);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 60) {
                if (parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    processLoginLotteryDrawLayer(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 61) {
                if (parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    doMenuButton(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 62) {
                if (text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    doMenuButton(parent, ((Integer) objElementAt).intValue());
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 63) {
                if (!(objElementAt instanceof Enchant) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                Enchant enchant2 = (Enchant) objElementAt;
                if (enchant2 == null) {
                    uIHandler.close();
                    return;
                }
                if (gWindow.oldFocusIndex != gWindow.focusIndex) {
                    if (enchant2.item == null || enchant2.enchantshopitem == null) {
                        return;
                    }
                    UIHandler.updateAreaMessageTextAreaInfo(uIHandler, Utilities.manageString(GameText2.STR_ENCHANT_SHOP_BUY_INFO, ((ShopItem) enchant2.enchantshopitem).getMoneyString()) + "\n" + PowerString.makeColorString(enchant2.item.name, Define.getGradeColor(enchant2.item.grade)) + "\n" + enchant2.item.getDesc(GameWorld.myPlayer));
                    return;
                }
                if (text.equals(GameText2.STR_AUTO_MESSAGE)) {
                    return;
                }
                Enchant.doEnchantShopBuy(enchant2, uIHandler);
                return;
            }
            if (subType == 64) {
                if (parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    doPlayerMissionListEvent(parent, ((Integer) objElementAt).intValue(), null);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 65) {
                if (text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                return;
            }
            if (subType == 66) {
                if (parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Vitality.doSeeInfoSelect(((Integer) objElementAt).intValue(), parent);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 69) {
                if (!(objElementAt instanceof Milestone) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Milestone.doSeePartDetailsMenuSelect((Milestone) objElementAt, parent);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 70) {
                if (!(objElementAt instanceof Milestone) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                } else {
                    Milestone.doGetReWard((Milestone) objElementAt, parent);
                    uIHandler.close();
                    return;
                }
            }
            if (subType == 71) {
                if (text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                if (text.equals(GameText2.STR_PLAYER_TURNMONSTER_CANCEL)) {
                    PlayerTurnMonster.doCancelTurnMonsterCard();
                }
                uIHandler.close();
                return;
            }
            if (subType == 73) {
                if (!(objElementAt instanceof PetSeal) || parent == null || text.equals(GameText.getText(4))) {
                    uIHandler.close();
                    return;
                }
                PetSeal petSeal = (PetSeal) objElementAt;
                if (petSeal != null) {
                    MyPet.doGetPetSealSelect(petSeal, uIHandler, parent);
                    return;
                }
                return;
            }
            if (subType == 114) {
                if (!(objElementAt instanceof Integer) || uIObject3 == null) {
                    uIHandler.close();
                    return;
                }
                Player player4 = uIObject3.getPlayer();
                Talent talent = uIObject3.getTalent();
                if (talent != null && ((Integer) objElementAt).intValue() == 31316) {
                    Talent talentLearnTalent = talent.learnTalent(uIHandler, player4, talent);
                    boolean z2 = talentLearnTalent != null;
                    if (z2) {
                        uIObject3.setTalent(talentLearnTalent.nextlevel);
                        if (z2) {
                            talentLearnTalent.refreshLearnTalentUI(uIHandler, talentLearnTalent);
                        }
                        if (uIHandler.getParent() == null || !z2 || (uIObject = uIHandler.getParent().getUIObject()) == null || (obj = uIObject.object) == null || (talentArr = (Talent[]) obj) == null || talentArr.length <= 0) {
                            return;
                        }
                        uIObject.object = talentLearnTalent.refreshShopData(talentArr, talentLearnTalent);
                        byte b3 = talentLearnTalent.type;
                        if (b3 == 0) {
                            uIHandler.getParent().notifyLayerAction(159);
                        } else if (b3 == 1) {
                            uIHandler.getParent().notifyLayerAction(160);
                        } else {
                            if (b3 != 2) {
                                return;
                            }
                            uIHandler.getParent().notifyLayerAction(161);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00fe  */
    private final void processTwiceSureLayer(UIHandler uIHandler, int i) {
        Message messageCreatePlayerEvent;
        if (uIHandler.subType == 1) {
            if (i == 0) {
                GWidget actionGWidget = uIHandler.getActionGWidget();
                if (actionGWidget == null) {
                    return;
                }
                uIHandler.close();
                int eventType = actionGWidget.getEventType();
                if (eventType == 2) {
                    uIHandler.setSubType((short) 10);
                    return;
                } else {
                    if (eventType == 3) {
                        uIHandler.setSubType((short) 20);
                        return;
                    }
                    return;
                }
            }
            if (i == 1) {
                uIHandler.close();
                uIHandler.setSubType((short) 20);
                return;
            }
        }
        if (uIHandler.subType == 8) {
            Daily daily = uIHandler.getUIObject().getDaily();
            if (i == 0) {
                GWidget actionGWidget2 = uIHandler.getActionGWidget();
                if (actionGWidget2 == null) {
                    return;
                }
                uIHandler.close();
                int eventType2 = actionGWidget2.getEventType();
                if (eventType2 == 2) {
                    daily.sendMoppingStartMsg(uIHandler);
                    uIHandler.setSubType((short) 10);
                    return;
                } else {
                    if (eventType2 == 3) {
                        uIHandler.setSubType((short) 20);
                        return;
                    }
                    return;
                }
            }
            if (i == 1) {
                uIHandler.close();
                uIHandler.setSubType((short) 20);
                return;
            }
        }
        if (uIHandler.getSubType() == 7) {
            if (i == 0) {
                GWidget actionGWidget3 = uIHandler.getActionGWidget();
                if (actionGWidget3 == null) {
                    return;
                }
                uIHandler.close();
                int eventType3 = actionGWidget3.getEventType();
                if (eventType3 == 2) {
                    UIHandler.createPlayerMissionListUI((byte) 0, 16);
                    uIHandler.setSubType((short) 10);
                    return;
                } else {
                    if (eventType3 == 3) {
                        uIHandler.setSubType((short) 20);
                        return;
                    }
                    return;
                }
            }
            if (i == 1) {
                uIHandler.close();
                uIHandler.setSubType((short) 20);
                return;
            }
        }
        GContainer frameContainer = uIHandler.getFrameContainer();
        if (frameContainer == null || frameContainer.getObj() == null) {
            return;
        }
        int iIntValue = ((Integer) frameContainer.getObj()).intValue();
        if (i == 1) {
            uIHandler.close();
            if (uIHandler.getSubType() == 3) {
                Message messageCreatePlayerEvent2 = MsgHandler.createPlayerEvent(iIntValue, (byte) 2);
                uIHandler.setStatusFlag(false, 512);
                doTwiceSureSendMsg(messageCreatePlayerEvent2, uIHandler, iIntValue);
                return;
            }
            return;
        }
        if (i != 0) {
            messageCreatePlayerEvent = null;
        } else {
            GWidget actionGWidget4 = uIHandler.getActionGWidget();
            if (actionGWidget4 == null) {
                return;
            }
            int eventType4 = actionGWidget4.getEventType();
            uIHandler.close();
            if (eventType4 == 2) {
                messageCreatePlayerEvent = MsgHandler.createPlayerEvent(iIntValue, (byte) 1);
            } else if (eventType4 != 3) {
                messageCreatePlayerEvent = null;
            } else {
                if ((uIHandler.getSubType() == 5 || uIHandler.getSubType() == 6) && !SafeLock.doSafeLockVerify()) {
                    return;
                }
                messageCreatePlayerEvent = MsgHandler.createPlayerEvent(iIntValue, (byte) 2);
                uIHandler.setStatusFlag(false, 512);
            }
        }
        if (messageCreatePlayerEvent != null) {
            doTwiceSureSendMsg(messageCreatePlayerEvent, uIHandler, iIntValue);
        }
    }

    private void doTwiceSureSendMsg(Message message, UIHandler uIHandler, int i) {
        if (uIHandler != null && ((uIHandler.getSubType() == 3 || uIHandler.isStatusFlag(512)) && !SafeLock.doSafeLockVerify() && message != null)) {
            message = MsgHandler.createPlayerEvent(i, (byte) 2);
        }
        MsgHandler.addSyncMessage(message);
        MsgHandler.nextSyncTime = 0L;
        GameWorld.removePlayerEvent(i);
        UIHandler parent = uIHandler.getParent();
        if (parent != null) {
            parent.notifyLayerAction(50);
        }
    }

    public void processWorldGridLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        UIHandler.closeAllUI();
        doMenuButton(uIHandler, eventType, null);
    }

    public void processWorldPanelLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 18 || eventType == 19) {
            processWorldPanelShow(uIHandler, 10, 19, eventType);
            processWorldPanelShow(uIHandler, 3, 9, eventType);
        } else {
            if (eventType == 11379) {
                GIcon gIcon = (GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_ALL_AGE_TIP_INFO);
                if (gIcon != null) {
                    gIcon.setShow(!gIcon.isShow());
                    return;
                }
                return;
            }
            doMenuButton(null, eventType, null);
        }
    }

    public void processWorldPanelShow(UIHandler uIHandler, int i, int i2, int i3) {
        GLabel gLabel;
        GContainer frameContainer;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(i);
        if (gWindowByEventType == null || (gLabel = (GLabel) uIHandler.getGWidgetByEventType(i2)) == null || (frameContainer = uIHandler.getFrameContainer()) == null) {
            return;
        }
        if (i3 == 8 || i3 == 18) {
            frameContainer.remove(gWindowByEventType, false);
            frameContainer.add(gLabel);
        } else if (i3 == 9 || i3 == 19) {
            frameContainer.remove(gLabel, false);
            frameContainer.add(gWindowByEventType);
        }
        frameContainer.show();
    }

    public void processTitleChoiceMenu(UIHandler uIHandler, int i) {
        Vector vector;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(2);
        if (gWindowByEventType == null || (vector = (Vector) gWindowByEventType.getObj()) == null || vector.size() == 0 || Tool.isArrayIndexOutOfBounds(gWindowByEventType.focusIndex, vector)) {
            return;
        }
        UIObject uIObject = uIHandler.getUIObject();
        Model model = uIObject != null ? uIObject.getModel() : null;
        Object objElementAt = vector.elementAt(gWindowByEventType.focusIndex);
        if (objElementAt == null) {
            uIHandler.close();
        } else if (i == 0) {
            uIHandler.close();
            if (objElementAt instanceof Integer) {
                doMenuButton(uIHandler.getParent(), ((Integer) objElementAt).intValue(), model);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0169  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d  */
    /* JADX WARN: Code duplicated, block: B:108:0x017e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0182  */
    /* JADX WARN: Code duplicated, block: B:111:0x0195  */
    /* JADX WARN: Code duplicated, block: B:113:0x0199  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:455:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:457:0x05c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:507:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    public void processChoiceMenuByVectorList(UIHandler uIHandler, int i) {
        Vector vector;
        int type;
        UIObject uIObject;
        short subType;
        int i2;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(2);
        if (gWindowByEventType == null || (vector = (Vector) gWindowByEventType.getObj()) == null || vector.size() == 0 || Tool.isArrayIndexOutOfBounds(gWindowByEventType.focusIndex, vector)) {
            return;
        }
        Object objElementAt = vector.elementAt(gWindowByEventType.focusIndex);
        if (objElementAt == null) {
            uIHandler.close();
            return;
        }
        UIObject uIObject2 = (UIObject) uIHandler.getObj();
        UIHandler parent = uIHandler.getParent();
        if (parent != null) {
            type = parent.getType();
            if (parent.getObj() != null && (parent.getObj() instanceof UIObject)) {
                uIObject = parent.getUIObject();
            }
            subType = uIHandler.getSubType();
            if (i == 0) {
                if (subType == 33) {
                    uIHandler.close();
                    if ((objElementAt instanceof Integer) || uIObject2 == null || uIObject2.getCountry() == null) {
                        return;
                    } else {
                        doCountryStatusEvent(((Integer) objElementAt).intValue(), parent, uIObject2.getCountry());
                    }
                } else if (subType == 31) {
                    uIHandler.close();
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    } else {
                        Country.doViewCountryInfo(((Integer) objElementAt).intValue());
                    }
                } else if (subType == 29) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    }
                    if (parent != null) {
                        if (uIObject != null && uIObject.getCountry() != null) {
                            uIObject.getCountry().soldierRank = ((Integer) objElementAt).byteValue();
                        }
                        parent.notifyLayerAction(133);
                    }
                } else if (subType == 28) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    }
                    if (parent != null) {
                        if (uIObject != null) {
                            uIObject.intValue1 = ((Integer) objElementAt).intValue();
                        }
                        parent.notifyLayerAction(121);
                    }
                } else if (subType == 27) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    } else {
                        doCountryWarArmyListEvent(parent, ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 26) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    } else {
                        doCountryWarOtherEvent(parent, ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 25) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    } else {
                        doMenuButton(((Integer) objElementAt).intValue());
                    }
                } else if (subType == 21) {
                    if ((objElementAt instanceof Object[]) || parent == null) {
                        return;
                    }
                    Object[] objArr = (Object[]) objElementAt;
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    PlayerCard playerCard = uIObject != null ? uIObject.getPlayerCard() : null;
                    if (playerCard != null) {
                        playerCard.titleID = (short) iIntValue;
                        if (playerCard.titleID == -1) {
                            playerCard.title = "";
                        } else if (gWindowByEventType.focusWidget != null && (gWindowByEventType.focusWidget instanceof GLabel)) {
                            playerCard.title = ((GLabel) gWindowByEventType.focusWidget).getText();
                        }
                        parent.notifyLayerAction(50);
                    } else if (Achieve.doAchieveUseTitleMsg(objArr)) {
                        parent.notifyLayerAction(114);
                    }
                } else if (subType == 22) {
                    uIObject.getPlayerCard().background = ((Integer) objElementAt).byteValue();
                    parent.notifyLayerAction(50);
                } else if (subType != 24) {
                    uIObject.getPlayerCard().style = (byte) (((Integer) objElementAt).byteValue() + 1);
                    parent.notifyLayerAction(50);
                } else if (subType == 23) {
                    if ((objElementAt instanceof Integer) || uIObject2 == null) {
                        return;
                    } else {
                        Country.doCountryAdjustJob(parent, uIObject2.getModel(), ((Integer) objElementAt).intValue());
                    }
                } else if (subType != 18 || subType == 19 || subType == 20) {
                    if ((objElementAt instanceof Integer) || uIObject == null || uIObject.getCountry() == null) {
                        return;
                    }
                    int iIntValue2 = ((Integer) objElementAt).intValue();
                    switch (subType) {
                        case 18:
                            uIObject.getCountry().searchBuildingID = (byte) iIntValue2;
                            break;
                        case 19:
                            uIObject.getCountry().searchMemberStatus = (byte) iIntValue2;
                            break;
                        case 20:
                            uIObject.getCountry().searchRankID = (byte) iIntValue2;
                            break;
                    }
                    uIObject.doResetPageData();
                } else if (subType == 3) {
                    if (!(objElementAt instanceof Item) || uIObject2 == null) {
                        return;
                    }
                    GameWorld.doEquipAction(GameWorld.myPlayer, (Item) objElementAt, (byte) uIObject2.intValue1);
                    UIHandler.updateDataToPlayerEquipUI(uIHandler.getParent(), GameWorld.myPlayer, false);
                } else if (subType == 4) {
                    if (!(objElementAt instanceof Item) || uIObject2 == null) {
                        return;
                    }
                    Item item = (Item) objElementAt;
                    Player player = uIObject2.getPlayer();
                    if (parent != null) {
                        parent.setStatusFlag(false, 524288);
                    }
                    if (GameWorld.doWorldIdentifyItemAction(parent, player, item, null, false) && parent != null) {
                        parent.notifyLayerAction(50);
                    }
                } else if (subType == 60) {
                    if (!(objElementAt instanceof Item) || uIObject2 == null) {
                        return;
                    }
                    Player player2 = uIObject2.getPlayer();
                    parent.setStatusFlag(true, 524288);
                    if (GameWorld.doWorldIdentifyItemAction(parent, player2, (Item) objElementAt, null, false) && parent != null) {
                        parent.notifyLayerAction(50);
                    }
                } else if (subType == 13) {
                    if (!(objElementAt instanceof Byte) || parent == null) {
                        return;
                    }
                    GWidget gWidgetByEventType = parent.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_GRADE);
                    if (gWidgetByEventType != null) {
                        gWidgetByEventType.setObj(objElementAt);
                    }
                    if (type == 150) {
                        UIHandler.updateDataToKeyGoodSearchUI(parent);
                    } else if (type == 68 || type == 207) {
                        UIHandler.updateDataToGoodsBuy(parent, true, parent.isStatusFlag(1024));
                    } else if (type == 151) {
                        UIHandler.updateDataToKeyGoodNewSearchUI(parent);
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 14) {
                    if (!(objElementAt instanceof Byte) || parent == null) {
                        return;
                    }
                    GWidget gWidgetByEventType2 = parent.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_LEVEL);
                    if (gWidgetByEventType2 != null) {
                        gWidgetByEventType2.setObj(objElementAt);
                    }
                    if (type == 150) {
                        UIHandler.updateDataToKeyGoodSearchUI(parent);
                    } else if (type == 68 || type == 207) {
                        UIHandler.updateDataToGoodsBuy(parent, false, parent.isStatusFlag(1024));
                    } else if (type == 151) {
                        UIHandler.updateDataToKeyGoodNewSearchUI(parent);
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 41) {
                    if (!(objElementAt instanceof Byte) || parent == null) {
                        return;
                    }
                    GWidget gWidgetByEventType3 = parent.getGWidgetByEventType(UIHandler.EVENT_GOODS_NEW_BUY_TYPE);
                    if (gWidgetByEventType3 != null) {
                        gWidgetByEventType3.setObj(objElementAt);
                    }
                    if (type == 207) {
                        UIHandler.updateDataToGoodsBuy(parent, false, parent.isStatusFlag(1024));
                    } else if (type == 151) {
                        UIHandler.updateDataToKeyGoodNewSearchUI(parent);
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 42) {
                    if (!(objElementAt instanceof Byte) || parent == null) {
                        return;
                    }
                    GWidget gWidgetByEventType4 = parent.getGWidgetByEventType(UIHandler.EVENT_GOODS_NEW_PURCHASE_TYPE);
                    if (gWidgetByEventType4 != null) {
                        gWidgetByEventType4.setObj(objElementAt);
                    }
                    UIHandler.updateDataToPurchaseList(parent);
                } else if (subType == 43) {
                    if (!(objElementAt instanceof Byte) || parent == null) {
                        return;
                    }
                    GWidget gWidgetByEventType5 = parent.getGWidgetByEventType(UIHandler.EVENT_GOODS_NEW_PUBLISH_TYPE);
                    if (gWidgetByEventType5 != null) {
                        gWidgetByEventType5.setObj(objElementAt);
                    }
                    if (parent.getUIObject() != null) {
                        UIHandler.updateDataToPublishList(parent);
                    }
                } else if (subType == 15) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    }
                    if (parent.getUIObject() != null) {
                        parent.getUIObject().intValue1 = ((Integer) objElementAt).intValue();
                    }
                    UIHandler.updateDataToNearPlayerUI(parent);
                } else if (subType == 34) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    } else {
                        doWarTopEvent(parent, ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 35) {
                    if (!(objElementAt instanceof Integer) || parent == null || uIObject == null) {
                        return;
                    }
                    byte b = (byte) gWindowByEventType.focusIndex;
                    if (b != uIObject.getInfoData().typeIndex && b != -1) {
                        uIObject.getInfoData().setTypeIndex(b);
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 36) {
                    if (!(objElementAt instanceof Integer) || parent == null || uIObject == null) {
                        return;
                    }
                    byte b2 = (byte) gWindowByEventType.focusIndex;
                    if (b2 != uIObject.getInfoData().subTypeIndex && b2 != -1) {
                        uIObject.getInfoData().subTypeIndex = b2;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 37) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    } else {
                        SafeLock.handlerLockMenuAction(((Integer) objElementAt).intValue());
                    }
                } else if (subType == 58) {
                    if (!(objElementAt instanceof Integer)) {
                        return;
                    } else {
                        Authentication.handlerLockMenuAction(((Integer) objElementAt).intValue());
                    }
                } else if (subType == 59) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    Authentication authentication = (Authentication) uIObject.object;
                    if (authentication != null && (i2 = gWindowByEventType.focusIndex) != authentication.selectindex) {
                        authentication.selectindex = (byte) i2;
                        UIHandler.updateDataToIdentifyUI(parent);
                    }
                    UIHandler.closeUIByType(16);
                } else if (subType == 38) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    ListPlayer listPlayer = uIObject.getListPlayer();
                    int i3 = gWindowByEventType.focusIndex;
                    if (i3 != listPlayer.actorBuyJobIndex || listPlayer.actorSearchType != 1) {
                        listPlayer.actorSearchType = (byte) 1;
                        listPlayer.actorBuyJobIndex = (byte) i3;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 39) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    ListPlayer listPlayer2 = uIObject.getListPlayer();
                    int i4 = gWindowByEventType.focusIndex;
                    if (i4 != listPlayer2.actorBuySexIndex || listPlayer2.actorSearchType != 1) {
                        listPlayer2.actorSearchType = (byte) 1;
                        listPlayer2.actorBuySexIndex = (byte) i4;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 40) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    ListPlayer listPlayer3 = uIObject.getListPlayer();
                    int i5 = gWindowByEventType.focusIndex;
                    if (i5 != listPlayer3.actorBuySortIndex || listPlayer3.actorSearchType != 1) {
                        listPlayer3.actorSearchType = (byte) 1;
                        listPlayer3.actorBuySortIndex = (byte) i5;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 44) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    ListPlayer listPlayer4 = uIObject.getListPlayer();
                    int i6 = gWindowByEventType.focusIndex;
                    if (i6 != listPlayer4.actorMasterJobIndex) {
                        listPlayer4.actorMasterJobIndex = (byte) i6;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 45) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    ListPlayer listPlayer5 = uIObject.getListPlayer();
                    int i7 = gWindowByEventType.focusIndex;
                    if (i7 != listPlayer5.actorMasterStatusIndex) {
                        listPlayer5.actorMasterStatusIndex = (byte) i7;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 46) {
                    if (parent == null || uIObject == null) {
                        return;
                    } else {
                        Photo.doSearchAlbumsListMenuSelect(uIObject, parent, gWindowByEventType.focusIndex);
                    }
                } else if (subType == 48) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    } else {
                        doStorageRefreshMenuSelect(parent, ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 49) {
                    if (!(objElementAt instanceof ServerInfo)) {
                        uIHandler.close();
                        return;
                    } else if (doPlayerListMsg(null, (ServerInfo) objElementAt, true)) {
                        UIHandler.closeAllUI();
                    }
                } else if (subType == 50) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    Raiders raiders = uIObject.getRaiders();
                    int i8 = gWindowByEventType.focusIndex;
                    if (i8 != raiders.petJobIndex) {
                        raiders.petJobIndex = (byte) i8;
                        uIObject.doResetPageData();
                    }
                } else if (subType == 51) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    MountRaiders mountraiders = uIObject.getMountraiders();
                    int i9 = gWindowByEventType.focusIndex;
                    if (i9 != mountraiders.mountIndex) {
                        mountraiders.mountIndex = (byte) i9;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 52) {
                    if (parent == null || uIObject == null) {
                        return;
                    }
                    PlayerRaiders playerraiders = uIObject.getPlayerraiders();
                    int i10 = gWindowByEventType.focusIndex;
                    if (i10 != playerraiders.pjobindex) {
                        playerraiders.pjobindex = (byte) i10;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                } else if (subType == 53 || subType == 54) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    }
                    processPlayerRaidersLayer(parent, ((Integer) objElementAt).intValue());
                    UIHandler.closeUIByType(16);
                } else if (subType == 55) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    } else {
                        processPlayerRaidersCommentLayer(parent, ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 56) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    } else {
                        Enchant.doChangeShopType(parent, ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 63) {
                    if (!(objElementAt instanceof Integer) || parent == null) {
                        return;
                    } else {
                        MoveWarehouse.processMoveWarehouseLayer(parent, (byte) ((Integer) objElementAt).intValue());
                    }
                } else if (subType == 47) {
                    if (parent == null || uIObject == null) {
                        return;
                    } else {
                        doMicroBlogShareSelect(parent, gWindowByEventType.focusIndex);
                    }
                } else if (subType == 57) {
                    if (parent == null || uIObject == null || !(objElementAt instanceof Integer)) {
                        return;
                    }
                    NewArenaRank newArenaRank = uIObject.getNewArenaRank();
                    int i11 = gWindowByEventType.focusIndex;
                    if (i11 != newArenaRank.searchIndex) {
                        uIObject.intValue1 = ((Integer) objElementAt).intValue();
                        newArenaRank.searchIndex = i11;
                        uIObject.doResetPageData();
                        UIHandler.closeUIByType(16);
                    }
                }
                uIHandler.close();
            }
        }
        type = -1;
        uIObject = null;
        subType = uIHandler.getSubType();
        if (i == 0) {
            if (subType == 33) {
                uIHandler.close();
                if (objElementAt instanceof Integer) {
                    return;
                } else {
                    return;
                }
            }
            if (subType == 31) {
                uIHandler.close();
                if (!(objElementAt instanceof Integer)) {
                    return;
                } else {
                    Country.doViewCountryInfo(((Integer) objElementAt).intValue());
                }
            } else if (subType == 29) {
                if (!(objElementAt instanceof Integer)) {
                    return;
                }
                if (parent != null) {
                    if (uIObject != null) {
                        uIObject.getCountry().soldierRank = ((Integer) objElementAt).byteValue();
                    }
                    parent.notifyLayerAction(133);
                }
            } else if (subType == 28) {
                if (!(objElementAt instanceof Integer)) {
                    return;
                }
                if (parent != null) {
                    if (uIObject != null) {
                        uIObject.intValue1 = ((Integer) objElementAt).intValue();
                    }
                    parent.notifyLayerAction(121);
                }
            } else if (subType == 27) {
                if (!(objElementAt instanceof Integer)) {
                    return;
                } else {
                    doCountryWarArmyListEvent(parent, ((Integer) objElementAt).intValue());
                }
            } else if (subType == 26) {
                if (!(objElementAt instanceof Integer)) {
                    return;
                } else {
                    doCountryWarOtherEvent(parent, ((Integer) objElementAt).intValue());
                }
            } else if (subType == 25) {
                if (!(objElementAt instanceof Integer)) {
                    return;
                } else {
                    doMenuButton(((Integer) objElementAt).intValue());
                }
            } else {
                if (subType == 21) {
                    if (objElementAt instanceof Object[]) {
                        return;
                    } else {
                        return;
                    }
                }
                if (subType == 22) {
                    uIObject.getPlayerCard().background = ((Integer) objElementAt).byteValue();
                    parent.notifyLayerAction(50);
                } else {
                    if (subType != 24) {
                        if (subType == 23) {
                            if (objElementAt instanceof Integer) {
                                return;
                            } else {
                                return;
                            }
                        } else if (subType != 18) {
                            if (objElementAt instanceof Integer) {
                                return;
                            } else {
                                return;
                            }
                        } else if (objElementAt instanceof Integer) {
                            return;
                        } else {
                            return;
                        }
                    }
                    uIObject.getPlayerCard().style = (byte) (((Integer) objElementAt).byteValue() + 1);
                    parent.notifyLayerAction(50);
                }
            }
            uIHandler.close();
        }
    }

    public static void doItemMenuButton(UIHandler uIHandler, int i, Item item) {
        if (item == null) {
        }
        switch (i) {
            case UIHandler.EVENT_ALL_ITEM_STALL_BUY /* 11117 */:
                GameWorld.doStallBuy(item, uIHandler);
                break;
            case UIHandler.EVENT_ALL_ITEM_STALL_PET_DETAIL /* 11118 */:
                GameWorld.doStallPetDetail(item, uIHandler);
                break;
            case UIHandler.EVENT_ALL_ITEM_GOOD_PET_DETAIL /* 11119 */:
                GameWorld.doGoodPetDetail(item, uIHandler);
                break;
        }
    }

    public static final void doMenuButton(int i) {
        doMenuButton(null, i, null);
    }

    public static final void doMenuButton(UIHandler uIHandler, int i) {
        doMenuButton(uIHandler, i, null);
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0250  */
    /* JADX WARN: Code duplicated, block: B:135:0x0255  */
    public static final void doMenuButton(UIHandler uIHandler, int i, Model model) {
        GWindow gWindowByEventType;
        UIHandler uIByType;
        UIHandler uIByType2;
        UIHandler uIByType3;
        UIObject uIObject = (uIHandler == null || !(uIHandler.getObj() instanceof UIObject)) ? null : (UIObject) uIHandler.getObj();
        ChatMsg chatMsg = uIObject != null ? uIObject.getChatMsg() : null;
        if (i == 902 || i == 903) {
            if (uIObject == null) {
                return;
            }
            uIObject.doUpAndDownPageEvent(i);
            return;
        }
        if (i != 941) {
            if (i == 942) {
                UIHandler.createChatMsgUI(5);
                return;
            }
            if (i == 11161) {
                Country.doCountryAdjustJob(uIHandler, model);
                return;
            }
            if (i == 11162) {
                Country.doCountryBecomeKing(uIHandler, model);
                return;
            }
            b = 0;
            byte b = 0;
            if (i == 11241) {
                if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(5)) == null || gWindowByEventType.getObj() == null) {
                    return;
                }
                GameForm.createChatForm(((Integer) gWindowByEventType.getObj()).intValue(), false);
                return;
            }
            if (i == 11242) {
                UIHandler.createChatMsgChannelUI();
                return;
            }
            switch (i) {
                case 51:
                    if (GameCanvas.advertisementgame != null) {
                        Tool.platformRequest(GameCanvas.advertisementgame.adUrl);
                        GameCanvas.advertisementgame = null;
                        GameCanvas.isshowgamead = false;
                        UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                        return;
                    }
                    return;
                case 53:
                    GameCanvas.advertisementgame = null;
                    GameCanvas.isshowgamead = false;
                    UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                    return;
                case 184:
                    CostReward.getCostRewardLists();
                    return;
                case UIHandler.EVENT_ALL_LEAVE_COUNTRY /* 11018 */:
                    Country.doCountryDelMem(uIHandler, model);
                    return;
                case UIHandler.EVENT_ALL_CARD_VIEW /* 11036 */:
                    UIHandler.createPlayerCardUI(model, PlayerCard.doGetPlayerCard(model));
                    return;
                case UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW /* 11038 */:
                    UIHandler.createPhotoListUI(model);
                    return;
                case UIDefine.EVENT_ALL_GET_LUACKMONEY /* 11041 */:
                    if (chatMsg != null) {
                        chatMsg.doGetLuckMoney();
                        return;
                    }
                    return;
                case UIHandler.EVENT_ALL_ITEM_INTEGRAL_EQUIP /* 11182 */:
                    GameWorld.doItemIntegral_2(uIHandler);
                    return;
                case UIDefine.EVENT_ALL_ITEM_SURE_ENCHANT /* 11198 */:
                    Enchant.doItemEnChant(uIHandler, (byte) 2);
                    return;
                case UIHandler.EVENT_ALL_MENU_ACTIVITY_LIST /* 11216 */:
                    UIHandler.createPlayerMissionListUI((byte) 0, 13);
                    return;
                case UIHandler.EVENT_ALL_MENU_INFODATA_LIST /* 11217 */:
                    UIHandler.createActivityListUI((byte) 1);
                    return;
                case UIHandler.EVENT_ALL_MENU_MONSTER_LIST /* 11218 */:
                    UIHandler.createMonsterListUI();
                    return;
                case UIHandler.EVENT_ALL_MENU_RELATION /* 11219 */:
                    if (GameWorld.isShowRelation) {
                        UIHandler.createRelationListUI((byte) 0, uIHandler);
                        return;
                    } else {
                        UIHandler.alertMessage(GameText2.STR_NO_HAS_RELATION);
                        return;
                    }
                case UIHandler.EVENT_ALL_MENU_ACHIEVE /* 11220 */:
                    UIHandler.createAchieveManageUI();
                    return;
                case UIHandler.EVENT_ALL_MENU_ALBUMS_LIST /* 11221 */:
                    UIHandler.createPhotoAlbumsListUI();
                    return;
                case UIHandler.EVENT_ALL_MENU_MY_ALBUMS /* 11222 */:
                    UIHandler.createPhotoListUI(GameWorld.myPlayer);
                    return;
                case UIHandler.EVENT_ALL_MENU_MY_CARD /* 11223 */:
                    UIHandler.createWorldPlayerInfoUI(GameWorld.myPlayer, 34);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPING /* 11224 */:
                    UIHandler.createWorldEquipUI(GameWorld.myPlayer, 1);
                    return;
                case UIHandler.EVENT_ALL_MENU_NEAR /* 11225 */:
                    break;
                case UIHandler.EVENT_ALL_MENU_TEAM /* 11226 */:
                    UIHandler.createKeyTeamUI();
                    return;
                case UIHandler.EVENT_ALL_MENU_NOTICE /* 11227 */:
                    UIHandler.NoticeMessage(0);
                    return;
                case UIHandler.EVENT_ALL_MENU_SYSTEM_PLAYER_LIST /* 11228 */:
                    GameWorld.doLogOutMsg((byte) 1, true);
                    return;
                case UIHandler.EVENT_ALL_MENU_SYSTEM_CHAT_SET /* 11229 */:
                    UIHandler.createSettingUI(GameWorld.myPlayer);
                    return;
                case UIHandler.EVENT_ALL_MENU_SYSTEM_MOVE /* 11230 */:
                    GameWorld.doJumpRebornMap();
                    return;
                case UIHandler.EVENT_ALL_MENU_SYSTEM_QUIT /* 11231 */:
                    GameWorld.doLogOutMsg((byte) 3, true);
                    return;
                case UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH /* 11232 */:
                    UIHandler.updateWorldIconPoint();
                    MsgHandler.waitForRequest(MsgHandler.createWorldDataReflashMsg());
                    return;
                case UIHandler.EVENT_ALL_MENU_REGISTER /* 11239 */:
                    GameWorld.doRegisterFormControl(UIHandler.getUIByType(215));
                    return;
                case UIHandler.EVENT_ALL_MENU_PAY_INFO /* 11244 */:
                    PayDescribe.doPayDesList(null);
                    return;
                case UIHandler.EVENT_ALL_MENU_ENTER_CAMERA /* 11245 */:
                    Photo.enterCamera((byte) 0);
                    return;
                case UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID /* 11246 */:
                    if (model != null) {
                        UIHandler.createMailSendUI(model.getClientUid(false), (byte) 3);
                        return;
                    }
                    return;
                case UIHandler.EVENT_ALL_MENU_GAME_CLOSE /* 11247 */:
                    GameWorld.doQuitGame();
                    return;
                case UIHandler.EVENT_ALL_MENU_RELATION_FLY /* 11248 */:
                    GameWorld.doRelationFlyAction(model);
                    return;
                case UIHandler.EVENT_ALL_MENU_PLAYER_EVENT /* 11249 */:
                    break;
                case UIHandler.EVENT_ALL_MENU_CHAT_ITEM_SEE /* 11250 */:
                    if (chatMsg != null) {
                        chatMsg.doViewChatItem(model);
                        return;
                    }
                    return;
                case UIHandler.EVENT_ALL_MENU_CHAT_MISSION_SEE /* 11251 */:
                    if (chatMsg != null) {
                        chatMsg.doViewChatMission(model);
                        return;
                    }
                    return;
                case UIHandler.EVENT_ALL_MENU_ADD_MASTER /* 11252 */:
                    ListPlayer.doRelationAddMaster(model);
                    return;
                case UIHandler.EVENT_ALL_MENU_DEL_MASTER /* 11253 */:
                    if (!ListPlayer.doRelationDelMaster(model) || (uIByType = UIHandler.getUIByType(60)) == null) {
                        return;
                    }
                    uIByType.notifyLayerAction(120);
                    return;
                case UIHandler.EVENT_ALL_MENU_MODIFY_ACTOR /* 11254 */:
                    GameWorld.doModifyActorName();
                    return;
                case UIHandler.EVENT_ALL_MENU_MODIFY_PLAYER /* 11255 */:
                    GameWorld.doModifyPlayerName();
                    return;
                case UIHandler.EVENT_ALL_MENU_PLAYER_SETTING /* 11256 */:
                    UIHandler.createSettingUI(GameWorld.myPlayer);
                    return;
                case UIHandler.EVENT_ALL_MENU_BIND_PHONE /* 11258 */:
                    GameWorld.doBindTelephone(true);
                    return;
                case UIHandler.EVENT_ALL_MENU_USER_MANAGE /* 11259 */:
                    GameWorld.doPlayerManage();
                    return;
                case UIHandler.EVENT_ALL_MENU_GAME_SETTING /* 11260 */:
                    UIHandler.createSettingUI(GameWorld.myPlayer);
                    return;
                case UIHandler.EVENT_ALL_MENU_GAME_HELP /* 11261 */:
                    UIHandler.alertMessage(GameWorld.GetChannelHelp());
                    return;
                case UIHandler.EVENT_ALL_MENU_VERSION_UPDATE /* 11262 */:
                    GameWorld.doVesionCheck();
                    return;
                case UIHandler.EVENT_ALL_MENU_RESET_PASSWORD /* 11264 */:
                    GameWorld.doResetPassword();
                    return;
                case UIHandler.EVENT_ALL_MENU_FIND_PASSWORD /* 11265 */:
                    GameWorld.doFindPassword();
                    return;
                case UIHandler.EVENT_ALL_MENU_CANCEL_BIND /* 11266 */:
                    GameWorld.doCancelBind();
                    return;
                case UIHandler.EVENT_ALL_MENU_CHANGE_PASSWORD /* 11270 */:
                    GameWorld.doChangePassword();
                    return;
                case UIHandler.EVENT_ALL_MENU_PLATFORM_CENTER /* 11279 */:
                    PipActivity.DEFAULT_ACTIVITY.cmnManager.SwitchAccount(PipActivity.context);
                    return;
                case UIHandler.EVENT_ALL_MENU_VIEW_BATTLE /* 11280 */:
                    if (model != null) {
                        GameWorld.doBattleSeeInter(model.getId());
                        return;
                    }
                    return;
                case UIHandler.EVENT_ALL_MENU_WORLD_MAP /* 11281 */:
                    WorldMap.doEnterWorldMap();
                    return;
                case UIHandler.EVENT_ALL_MENU_WAR_RANKLIST /* 11282 */:
                    UIHandler.createWarTopUI((byte) 0);
                    return;
                case UIHandler.EVENT_ALL_MENU_WAR_DECLARE /* 11283 */:
                    UIHandler.createCountryStatusUI(new Country(-1), (byte) 1);
                    return;
                case UIHandler.EVENT_ALL_VIEW_WORLD_BUFF /* 11284 */:
                    String strDoViewMyPlayerBuffInfo = GameWorld.doViewMyPlayerBuffInfo();
                    if (GameWorld.myPlayer != null && GameWorld.myPlayer.playerTurnMonster != null) {
                        PlayerTurnMonster.doSeeTurnMonsterInfo(strDoViewMyPlayerBuffInfo);
                        return;
                    } else {
                        UIHandler.alertMessage(strDoViewMyPlayerBuffInfo);
                        return;
                    }
                case UIHandler.EVENT_ALL_MENU_CHAT_COUNTRY_SEE /* 11286 */:
                    if (chatMsg != null) {
                        Country.doViewCountryInfo(chatMsg.countryID);
                        return;
                    }
                    return;
                case UIHandler.EVENT_ALL_MENU_RANK /* 11287 */:
                    UIHandler.createRankListUI();
                    return;
                case UIHandler.EVENT_ALL_MENU_SAFELOCK /* 11288 */:
                    SafeLock.createSafeLockChooiceMenu();
                    return;
                case UIHandler.EVENT_ACTOR_BUY_PLAYER /* 11289 */:
                    doActorBuyEvent(uIHandler, UIHandler.EVENT_ACTOR_BUY_PLAYER);
                    return;
                case UIHandler.EVENT_ALL_MENU_SEE_ACHIEVE /* 11290 */:
                case UIHandler.EVENT_ALL_MENU_SEE_ACHIEVE_SHOP /* 11291 */:
                    UIHandler.createSeeAchieveUI(model, i == 11291);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_INFO /* 11292 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 1, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_BAG /* 11293 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 2, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_PETLIST /* 11294 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 4, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_STORE /* 11295 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 6, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_CITY /* 11296 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 7, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_COUNTRY /* 11297 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 8, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_CANTACT_SELLER /* 11299 */:
                    if (model != null) {
                        Model model2 = new Model((byte) 3);
                        model2.setId(((ListPlayer) model).getOwnerId());
                        UIHandler.createMailSendUI(model2.getClientUid(false), (byte) 3);
                        return;
                    }
                    return;
                case 11301:
                    GameWorld.doBindTelephone(false);
                    return;
                case 11302:
                    ListPlayer.doOpenVIP(null, null);
                    return;
                case 11305:
                    UIHandler.createMasterListUI();
                    return;
                case 11306:
                    UIHandler.createLotteryDrawUI((byte) 0, UIHandler.EVENT_LOTTERY_DRAW_LIST_TAB_NOW);
                    return;
                case 11309:
                    ActivityData.doMixServerActivityActorJoin();
                    return;
                case 11310:
                    ActivityData.doMixServerActivityActorCancel();
                    return;
                case UIHandler.EVENT_ALL_MENU_MIX_SERVER_COUNTRY_JOIN /* 11311 */:
                    ActivityData.doMixServerActivityCountryJoin();
                    return;
                case UIHandler.EVENT_ALL_MENU_MIX_SERVER_COUNTRY_CAN /* 11312 */:
                    ActivityData.doMixServerActivityCountryCancel();
                    return;
                case UIHandler.EVENT_ALL_MENU_NEW_ESCORT_LIST /* 11314 */:
                    UIHandler.createNewEscortRobListUI();
                    return;
                case UIHandler.EVENT_ALL_MENU_SHOPPLAYER_STORE_VIP /* 11315 */:
                    ListPlayer.doSeeSellActorInfo(model, (byte) 9, null);
                    return;
                case UIHandler.EVENT_ALL_MENU_TITLE_DOING /* 11317 */:
                    UIHandler.alertMessage(GameText.STR_FUNCTION_NOT_OPEN);
                    return;
                case UIHandler.EVENT_ALL_VIEW_WORLD_SPRITE_GUIDE /* 11318 */:
                    SpriteGuide.doSpriteGuide((byte) 2, null, null);
                    return;
                case UIHandler.EVENT_ALL_VIEW_WORLD_DEL_AUTO_FIRE /* 11319 */:
                    GameWorld.TAG_IS_AUTO_FIGHT_FLAG = false;
                    UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                    return;
                case UIHandler.EVENT_ALL_ALL_VIEW_WORLD_SHOP /* 11321 */:
                    GameWorld.doBrowseShop((short) 4, null);
                    return;
                case UIHandler.EVENT_ALL_SKY_ARENA_MENU /* 11322 */:
                    SkyArena.doEnterSkyArena(null, true);
                    return;
                case UIHandler.EVENT_ALL_COUNTRY_BOSS /* 11324 */:
                    CountryBoss.processCountryBoss(true, null);
                    return;
                case UIHandler.EVENT_ALL_COUNTRY_BOSS_ACTIVATE /* 11326 */:
                    CountryBoss.doCountryBossActivity();
                    return;
                case UIDefine.EVENT_ALL_PET_RAIDERS /* 11330 */:
                    UIHandler.createPetRaidersUI();
                    return;
                case UIDefine.EVENT_ALL_MOUNT_RAIDERS /* 11331 */:
                    UIHandler.createMountRaidersUI();
                    return;
                case UIDefine.EVENT_ALL_PLAYER_RAIDERS /* 11332 */:
                    UIHandler.createPlayerRaidersUI();
                    return;
                case UIDefine.EVENT_ALL_PLAYER_RAIDERS_APPLY /* 11333 */:
                    PlayerRaiders.doApplyPlayerRaiders();
                    return;
                case UIDefine.EVENT_ALL_GETREWARD_ITEM /* 11334 */:
                    GameWorld.doGetWardItem();
                    return;
                case UIDefine.EVENT_ALL_RANDOM_NPC_AWARD /* 11335 */:
                    GameWorld.doGetRandomNpcAward();
                    return;
                case UIDefine.EVENT_ALL_CHANGE_FRIEND_REMARD /* 11336 */:
                    if (model != null) {
                        ListPlayer.doChangeFriendRemards(model);
                        return;
                    }
                    return;
                case UIDefine.EVENT_ALL_MENU_BIND_IDCARD /* 11337 */:
                    GameWorld.doBindIDCard();
                    return;
                case UIDefine.EVENT_ALL_TRADE_PLAT_SSO_URL_SHOP /* 11339 */:
                    GameWorld.doTradePlatSSOLink();
                    return;
                case UIDefine.EVENT_ALL_INVITE_SHOP /* 11340 */:
                    GameWorld.doGetInvite();
                    return;
                case UIDefine.EVENT_ALL_DUIHUAN_SHOP /* 11341 */:
                    GameWorld.doBrowseShop((short) 10007, null);
                    return;
                case UIDefine.EVENT_ALL_LOGIN_LOTTERYDRAW_SHOP /* 11344 */:
                    LoginLotteryDraw.doEnter();
                    return;
                case UIDefine.EVENT_ALL_CHAT_UP /* 11346 */:
                    ChatUp.doChatUp(model.getId());
                    return;
                case UIDefine.EVENT_ALL_ONLINE_REWARD /* 11348 */:
                    OnLineReWard.getInstance().initUI();
                    return;
                case UIDefine.EVENT_ALL_MARRY_CARD_SHOP /* 11350 */:
                    Marry.doMarryInvitationCard((byte) 1);
                    return;
                case UIDefine.EVENT_ALL_MARRY_ITEM_SHOP /* 11351 */:
                    Marry.doMarryInvitationCard((byte) 2);
                    return;
                case UIDefine.EVENT_ALL_ENTER_COPY_SHOP /* 11352 */:
                    UIHandler.createCopyUI();
                    return;
                case UIDefine.EVENT_ALL_CRARGE_SHOP /* 11353 */:
                    ChargeActivity.doGetChargeActivityLists();
                    return;
                case UIDefine.EVENT_ALL_SEE_FORMATION /* 11355 */:
                    Skill.doWorldSeeFormation();
                    return;
                case UIDefine.EVENT_ALL_ENTER_NEWARENA /* 11360 */:
                    NewArena.doEnter(false);
                    return;
                case UIDefine.EVENT_ALL_PLAYER_IDENTIFY /* 11362 */:
                    Authentication.createIdentifyChooiceMenu();
                    return;
                case UIDefine.EVENT_ALL_ENTER_NEWARENA_SIGN /* 11363 */:
                    NewArena.doActive();
                    return;
                case UIDefine.EVENT_ALL_CONSUMER_SHOP /* 11367 */:
                    CostReward.getCostRewardLists();
                    return;
                case UIDefine.EVENT_ALL_CNCC_BIND_ACCOUNT /* 11368 */:
                    GameWorld.doCmccBindAccount();
                    return;
                case UIDefine.EVENT_ALL_REPORT_STATEMENT /* 11369 */:
                    UIHandler.createReportStatementUI(model);
                    return;
                case UIDefine.EVENT_ALL_MENU_DAILY /* 11373 */:
                    Daily.doOpenDaily();
                    return;
                case UIDefine.EVENT_ALL_MENU_ACCOUNT_CANCELLATIONT /* 11374 */:
                    if (GameWorld.MenuAccountCancellationt().booleanValue()) {
                        UIHandler.alertMessage(GameText.STR_FUNCTION_NOT_OPEN);
                        return;
                    }
                    return;
                case UIDefine.EVENT_ALL_SHOWPOPUP_EVENT /* 11375 */:
                    PipActivity.DEFAULT_ACTIVITY.cmnManager.ShowPopupEvent(PipActivity.context);
                    return;
                case UIDefine.EVENT_ALL_FEEDBACKAPP /* 11376 */:
                    FeedbackApp.doOpenFeedback();
                    return;
                case UIHandler.EVENT_ALL_SOLDIER_REMOVE /* 30104 */:
                    doWarArmyEvent(uIHandler, i);
                    return;
                default:
                    switch (i) {
                        case UIHandler.EVENT_ALL_INFO_NEW_POINT /* 935 */:
                            UIHandler.createWorldPlayerInfoUI(GameWorld.myPlayer, -1);
                            break;
                        case UIHandler.EVENT_ALL_INFO_NEW_MAIL /* 936 */:
                            UIHandler.createMailUI((byte) 0);
                            break;
                        case UIHandler.EVENT_ALL_INFO_DUR_BROCKEN /* 937 */:
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append(GameText.STR_ALL_INFO_DUR_BROCKEN);
                            GameWorld.myPlayer.bag.isDestroyEquip(false, stringBuffer);
                            UIHandler.alertMessage(stringBuffer.toString());
                            break;
                        case UIHandler.EVENT_ALL_INFO_TEAM_ICON /* 938 */:
                            UIHandler.createNearPlayerUI(1);
                            break;
                        default:
                            switch (i) {
                                case UIHandler.EVENT_ALL_INFO_PLAYER_INFO_HEAD /* 944 */:
                                    GameWorld.doWorldTouristFiveLevel();
                                    break;
                                case UIHandler.EVENT_ALL_INFO_PLAYER_INFO_HPMP /* 945 */:
                                    GameWorld.doQuickAddHP(GameWorld.myPlayer);
                                    break;
                                case UIHandler.EVENT_ALL_INFO_PET_INFO_HEAD /* 946 */:
                                    UIHandler.createPetInfoUI(GameWorld.getPlayerPet(), null);
                                    break;
                                case UIHandler.EVENT_ALL_INFO_PET_INFO_HPMP /* 947 */:
                                    GameWorld.doQuickAddHP(GameWorld.getPlayerPet());
                                    break;
                                default:
                                    switch (i) {
                                        case UIHandler.EVENT_ALL_MENU_CHAT /* 11000 */:
                                            GameForm.createPrivateChatForm(model, false);
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_FRIEND /* 11001 */:
                                            if (model != null && ListPlayer.doRelationAddMsg((byte) 0, (byte) 1, new Integer(model.getId())) && (uIByType2 = UIHandler.getUIByType(60)) != null) {
                                                uIByType2.notifyLayerAction(120);
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_BLACK /* 11002 */:
                                            if (model != null && ListPlayer.doRelationAddMsg((byte) 1, (byte) 1, new Integer(model.getId())) && (uIByType3 = UIHandler.getUIByType(60)) != null) {
                                                uIByType3.notifyLayerAction(120);
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_PK /* 11003 */:
                                            if (model != null) {
                                                MsgHandler.addSyncMessage(MsgHandler.createPKAskMsg(model.getId()));
                                                UIHandler.alertMessage(GameText.STR_PK_OTHER_WAIT_INFO);
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_INVITE_COUNTRY /* 11004 */:
                                            if (model != null && SafeLock.doSafeLockVerify()) {
                                                MsgHandler.addSyncMessage(MsgHandler.createCountryInvite(model.getId()));
                                                break;
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_SEE_CITY /* 11005 */:
                                            UIHandler.createCityInfoUI(City.doViewCityInfo(model.getId()));
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_SEND_MAIL /* 11006 */:
                                            if (model != null) {
                                                UIHandler.createMailSendUI(model.getName(), (byte) 2);
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_SEE_SHOP /* 11007 */:
                                            ShopItem.doPlayerShopListMsg(model);
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_INVITE_TEAM /* 11008 */:
                                            ListPlayer.doInviteTeamMsg(GameWorld.myPlayer, model);
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_JOIN_TEAM /* 11009 */:
                                            ListPlayer.doJoinTeamMsg(GameWorld.myPlayer, model);
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_SEE_INFO /* 11010 */:
                                            if (model != null && model.getType() == 3) {
                                                ListPlayer listPlayer = new ListPlayer();
                                                if (ListPlayer.doSeePlayerMsg(model, listPlayer)) {
                                                    UIHandler.createSeePlayerUI(listPlayer, ListPlayer.getUIIntoType(uIHandler));
                                                }
                                                break;
                                            } else if (model != null && model.getType() == 5 && (model instanceof Mercenary)) {
                                                Mercenary mercenary = (Mercenary) model;
                                                if (Mercenary.doMercenaryInfoMsg(mercenary, model.getId(), false)) {
                                                    UIHandler.createMercenaryInfoUI(mercenary, (short) 3, null);
                                                }
                                                break;
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_MENU_DEL_RELATION /* 11011 */:
                                            if (model != null) {
                                                UIHandler uIByType4 = UIHandler.getUIByType(60);
                                                int uIIntoType = ListPlayer.getUIIntoType(uIByType4);
                                                if (uIIntoType != 2) {
                                                    if (uIIntoType == 3) {
                                                        b = 1;
                                                    } else if (uIIntoType == 19) {
                                                        b = 7;
                                                    }
                                                }
                                                if (ListPlayer.doRelationDelMsg(b, model.getId()) && uIByType4 != null) {
                                                    uIByType4.notifyLayerAction(120);
                                                    break;
                                                }
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_DEL_TEAM /* 11012 */:
                                            if (ListPlayer.doDelTeamMsg(GameWorld.myPlayer) && uIHandler != null) {
                                                uIHandler.notifyLayerAction(116);
                                                break;
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_LEAVE_TEAM /* 11013 */:
                                            if (ListPlayer.doLeaveTeamMsg(GameWorld.myPlayer) && uIHandler != null) {
                                                uIHandler.notifyLayerAction(116);
                                                break;
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_KICK_TEAMER /* 11014 */:
                                            if (ListPlayer.doKickTeamerMsg(GameWorld.myPlayer, model) && uIHandler != null) {
                                                uIHandler.notifyLayerAction(116);
                                                break;
                                            }
                                            break;
                                        case UIHandler.EVENT_ALL_CHANGE_LEADER /* 11015 */:
                                            if (ListPlayer.doChangeLeaderMsg(GameWorld.myPlayer, model) && uIHandler != null) {
                                                uIHandler.notifyLayerAction(116);
                                                break;
                                            }
                                            break;
                                        default:
                                            switch (i) {
                                                case UIHandler.EVENT_ALL_MENU_WORLD_GRID /* 11200 */:
                                                    UIHandler.createWorldGridMenu();
                                                    break;
                                                case 11201:
                                                    UIHandler.createWorldItemListUI(GameWorld.myPlayer, (byte) 0, null, null, null);
                                                    break;
                                                case 11202:
                                                    UIHandler.createSystemSetUI();
                                                    break;
                                                case 11203:
                                                    UIHandler.createMercenaryListUI(GameWorld.myPlayer, (byte) 2);
                                                    break;
                                                case 11204:
                                                    UIHandler.createMailUI((byte) 0);
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_CHAT_ROOM /* 11205 */:
                                                    UIHandler.createChatMsgUI(GameWorld.myPlayer.isTabStatus(32768) ? 5 : -1);
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_CHAT_INPUT /* 11206 */:
                                                    GameForm.createChatForm(-1, true);
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_MISSION /* 11207 */:
                                                    UIHandler.createPlayerMissionListUI((byte) 0, 12);
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_EQUIP /* 11208 */:
                                                    UIHandler.createWorldEquipUI(GameWorld.myPlayer, 0);
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_PLAYER /* 11209 */:
                                                    UIHandler.createWorldPlayerInfoUI(GameWorld.myPlayer, -1);
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_NEAR /* 11210 */:
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_COUNTRY /* 11211 */:
                                                    Country.doViewCountryStatus(GameWorld.myPlayer.getCountryId());
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_CITY /* 11212 */:
                                                    UIHandler.createCityInfoUI(City.doViewCityInfo(GameWorld.myPlayer.getId()));
                                                    break;
                                                case UIHandler.EVENT_ALL_MENU_WORLD_MERCENARY /* 11213 */:
                                                    UIHandler.createMercenaryListUI(GameWorld.myPlayer, (byte) 1);
                                                    break;
                                                case UIHandler.EVENT_ALL_MY_COUNTRY /* 11214 */:
                                                    Country.doViewCountryInfo(GameWorld.myPlayer.getCountryId());
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case UIHandler.EVENT_ALL_MENU_STALL_START /* 11234 */:
                                                            GameWorld.doStallStart(uIHandler);
                                                            break;
                                                        case UIHandler.EVENT_ALL_MENU_STALL_END /* 11235 */:
                                                            GameWorld.doStallEnd(uIHandler);
                                                            break;
                                                        case UIHandler.EVENT_ALL_MENU_STALL_RECORD /* 11236 */:
                                                            GameWorld.doStallRecord();
                                                            break;
                                                        case UIHandler.EVENT_ALL_MENU_SKILL_TAB /* 11237 */:
                                                            UIHandler.createWorldPlayerInfoUI(GameWorld.myPlayer, 31);
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
            }
            GameWorld.myPlayer.isPlayerTeam();
            UIHandler.createNearPlayerUI(0);
            return;
        }
        UIHandler.createPlayerEventUI();
    }

    public static final boolean doPlayerListMsg(UIHandler uIHandler, ServerInfo serverInfo, boolean z) {
        GameForm gameFormCreateSpecialCodeForm;
        if (serverInfo == null) {
            UIHandler.alertMessage(GameText.STR_SERVER_NULL);
            return false;
        }
        if (serverInfo.state == 4) {
            UIHandler.alertMessage(GameText.STR_SERVER_STATE_STOP);
            return false;
        }
        ServerInfo areaServer = serverInfo.getAreaServer();
        if (areaServer != null && areaServer.isNeedSpecialCode) {
            if (uIHandler != null && (gameFormCreateSpecialCodeForm = GameForm.createSpecialCodeForm(GameText.STR_VERIIFICATION_CODE)) != null) {
                gameFormCreateSpecialCodeForm.setUI(uIHandler);
                gameFormCreateSpecialCodeForm.setObj(areaServer);
            }
            return false;
        }
        if (!MsgHandler.openConnect(serverInfo.httpUrl, serverInfo.sockUrl)) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return false;
        }
        MsgHandler.loadingText = GameText.STR_VERSION_CHECK;
        if (!MsgHandler.waitForRequest(MsgHandler.createFirstGameServerMsg())) {
            return false;
        }
        if (z) {
            doPlayerListUIMsg();
        }
        ServerInfo.setLastLogin(serverInfo);
        return true;
    }

    public static final void doPlayerListUIMsg() {
        MsgHandler.loadingText = GameText.STR_LOAD_ROLE;
        if (MsgHandler.waitForRequest(MsgHandler.createPLayerListMsg())) {
            GameWorld.changeStage(6);
        }
    }

    public void processEquipPopLayer(UIHandler uIHandler, int i) {
        GWindow gWindow;
        Item item;
        Tool.debug("UIAction.processEquipPopLayer() actionType = " + i);
        UIHandler parent = uIHandler.getParent();
        if (parent == null) {
        }
        UIObject uIObject = parent.getUIObject();
        Player player = (Player) parent.getFrameContainer().getObj();
        if (player == null || (gWindow = (GWindow) uIHandler.getGWidgetByEventType(4)) == null || (item = (Item) gWindow.getObj()) == null || i != 0) {
            return;
        }
        SpriteGuide.clearSriteGuide(uIHandler);
        GuideManager.clearGuide(uIHandler);
        GLabel gLabel = (GLabel) gWindow.focusWidget;
        if (gLabel == null) {
            return;
        }
        int eventType = gLabel.getEventType();
        if (eventType == 11180 || eventType == 11181) {
            GameWorld.doItemIntegralOnUI(parent, item, eventType == 11181);
            uIHandler.close();
            return;
        }
        if (eventType == 11196 || eventType == 11197) {
            Enchant.doItemEnChantOnUI(parent, item, eventType == 11196);
            uIHandler.close();
            return;
        }
        if (eventType == 11199) {
            if (GameWorld.doHightVIPStorageOpeAction(player, item, 1)) {
                parent.notifyLayerAction(50);
            }
            uIHandler.close();
            return;
        }
        if (eventType == 11338) {
            Country.doSeeCountryStoragePet(item);
            return;
        }
        if (eventType == 11518) {
            int iCreatInputNumUI = UseByOneKey.creatInputNumUI();
            if (iCreatInputNumUI == 0 || !GameWorld.doVIPSellEquipAction(player, item, (short) iCreatInputNumUI)) {
                return;
            }
            parent.notifyLayerAction(50);
            uIHandler.close();
            return;
        }
        if (eventType == 11302) {
            ListPlayer.doOpenVIP(item, uIHandler, false);
            return;
        }
        if (eventType == 11303) {
            uIHandler.close();
            ListPlayer.getVipInfo();
            return;
        }
        if (eventType == 11515) {
            ListPlayer.doOpenVIPLevelUp(item, uIHandler);
            return;
        }
        if (eventType == 11516) {
            int iCreatInputNumUI2 = UseByOneKey.creatInputNumUI();
            if (iCreatInputNumUI2 == 0 || !GameWorld.doWorldUseItemAction(player, item, true, null, null, iCreatInputNumUI2, true)) {
                return;
            }
            UIHandler.updateDataToPlayerEquipUI(parent, player, false);
            uIHandler.close();
            return;
        }
        switch (eventType) {
            case UIHandler.EVENT_ALL_ITEM_EQUIP /* 11096 */:
                if (GameWorld.doEquipAction(player, item)) {
                    UIHandler.updateDataToPlayerEquipUI(parent, player, false);
                    uIHandler.close();
                }
                break;
            case UIHandler.EVENT_ALL_ITEM_BIND /* 11097 */:
                if (GameWorld.doWorldItemBind(player, item)) {
                    uIHandler.close();
                    break;
                }
                break;
            case UIHandler.EVENT_ALL_ITEM_COMPARE /* 11098 */:
                UIHandler.updateDataToEquipPopUI(uIHandler, player, item, true);
                gLabel.setText(GameText.getText(9));
                gLabel.setEventType(UIHandler.EVENT_ALL_ITEM_UN_COMPARE);
                break;
            case UIHandler.EVENT_ALL_ITEM_IDENTIFY /* 11099 */:
                if (GameWorld.doWorldIdentifyItemSelect(parent, player, item)) {
                    uIHandler.close();
                }
                break;
            case UIHandler.EVENT_ALL_ITEM_INLAY /* 11100 */:
                GameWorld.doWorldAttachItemMenu(player, item, uIHandler);
                break;
            default:
                switch (eventType) {
                    case UIHandler.EVENT_ALL_ITEM_ALL_DEL /* 11102 */:
                        if (GameWorld.doDelEquipAction(player, item)) {
                            parent.notifyLayerAction(50);
                            uIHandler.close();
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_UN_EQUIP /* 11103 */:
                        if (GameWorld.doUnEquipAction(player, item)) {
                            uIHandler.close();
                            UIHandler.updateDataToPlayerEquipUI(parent, player, false);
                            break;
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_USE /* 11104 */:
                        if (SafeLock.doSafeLockVerify()) {
                            if (item.isIdentifyScrollItem() || item.isHighIdentifyScrollItem()) {
                                uIHandler.close();
                                createCanIdentifyItemList(player, parent, item);
                            } else if (item.isUpgradeIdentifyScrollItem()) {
                                uIHandler.close();
                                createCanIdentifyUpgradeItemList(player, parent, item);
                            } else if (item.isUpgradeIntensifyScroll()) {
                                uIHandler.close();
                                createCanIntensifyUpgradeItemList(player, parent, item);
                            } else if (item.type == 31) {
                                Skill.doUseLearnSkillItem(uIHandler, item, false, null, null);
                            } else if (179 == item.power1) {
                                PetGuide.doPetGuideList(item);
                            } else if (180 == item.power1) {
                                MountGuide.doGetMountGuideItemList(item);
                            } else if (181 == item.power1) {
                                Enchant.doEnchantGetLists(item, false, null);
                                uIHandler.close();
                            } else if (182 == item.power1) {
                                Skill.doUseFormationBookItem(item, parent);
                                uIHandler.close();
                            } else if (185 == item.power1) {
                                PlayerTurnMonster.doUseTurnMonsterCard(item);
                                uIHandler.close();
                            } else if (GameWorld.doWorldUseItemAction(player, item, true)) {
                                UIHandler.updateDataToPlayerEquipUI(parent, player, false);
                                uIHandler.close();
                            }
                            break;
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_DETAIL /* 11105 */:
                        UIHandler.alertMessage(GameText.STR_TODO);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_SCENE /* 11106 */:
                        UIHandler.createWorldItemListUI(GameWorld.myPlayer, (byte) 1, item, null, parent);
                        uIHandler.close();
                        break;
                    case UIHandler.EVENT_ALL_ITEM_UP_SHOP /* 11107 */:
                        if (GameWorld.doStallUpItem(item, parent)) {
                            parent.notifyLayerAction(50);
                            uIHandler.close();
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_DOWN_SHOP /* 11108 */:
                        if (GameWorld.doStallDownItem(item)) {
                            parent.notifyLayerAction(50);
                            uIHandler.close();
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_CHANGE_PRICE /* 11109 */:
                        if (GameWorld.doStallChangePrice(item)) {
                            uIHandler.close();
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_UN_COMPARE /* 11110 */:
                        UIHandler.updateDataToEquipPopUI(uIHandler, player, item, false);
                        gLabel.setText(GameText.getText(3));
                        gLabel.setEventType(UIHandler.EVENT_ALL_ITEM_COMPARE);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_PUT_STORAGE /* 11111 */:
                        if (GameWorld.doStorageOpeAction(player, item, 1)) {
                            parent.notifyLayerAction(50);
                            Tool.debug("LGQQQ 放入仓库 parentUI= " + parent.type);
                        }
                        uIHandler.close();
                        break;
                    case UIHandler.EVENT_ALL_ITEM_GET_STORAGE /* 11112 */:
                        if (GameWorld.doStorageOpeAction(player, item, 0)) {
                            parent.notifyLayerAction(50);
                            Tool.debug("LGQQQ 取出仓库 parentUI= " + parent.type);
                        }
                        uIHandler.close();
                        break;
                    case UIHandler.EVENT_ALL_ITEM_PUT_COUNTRY_STORE /* 11113 */:
                        if (uIObject != null) {
                            if (Country.doCountryStoragePut(uIObject.getCountry(), player, item)) {
                                parent.notifyLayerAction(50);
                            }
                            uIHandler.close();
                            break;
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_GET_COUNTRY_STORE /* 11114 */:
                        if (uIObject != null) {
                            if (Country.doCountryStoreGet(uIObject.getCountry(), item)) {
                                parent.notifyLayerAction(50);
                            }
                            uIHandler.close();
                            break;
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_DEL_COUNTRY_STORE /* 11115 */:
                        if (uIObject != null) {
                            if (Country.doCountryStoreDel(uIObject.getCountry(), item)) {
                                parent.notifyLayerAction(50);
                            }
                            uIHandler.close();
                            break;
                        }
                        break;
                    case UIHandler.EVENT_ALL_ITEM_REFURSE /* 11116 */:
                        if (GameWorld.doRefurseBag(parent)) {
                            uIHandler.close();
                        }
                        break;
                    default:
                        switch (eventType) {
                            case 11190:
                                GameWorld.doItemStarSelectMenu(parent, item, (byte) 1, false, true);
                                uIHandler.close();
                                break;
                            case 11191:
                                if (GameWorld.doVIPSellEquipAction(player, item)) {
                                    parent.notifyLayerAction(50);
                                    uIHandler.close();
                                }
                                break;
                            case 11192:
                                if (GameWorld.doVIPStorageOpeAction(player, item, 1)) {
                                    parent.notifyLayerAction(50);
                                }
                                uIHandler.close();
                                break;
                            case 11193:
                                if (GameWorld.doVIPStorageOpeAction(player, item, 0)) {
                                    parent.notifyLayerAction(50);
                                }
                                uIHandler.close();
                                break;
                            case UIHandler.EVENT_ALL_ITEM_REFRESH_VIP_STORAGE /* 11194 */:
                                doStorageRefreshMenuSelect(parent, UIHandler.EVENT_ALL_ITEM_REFRESH_VIP_STORAGE);
                                uIHandler.close();
                                break;
                            default:
                                switch (eventType) {
                                    case UIDefine.EVENT_ALL_ITEM_GET_HIGHT_VIP_STORAGE /* 111100 */:
                                        if (GameWorld.doHightVIPStorageOpeAction(player, item, 0)) {
                                            parent.notifyLayerAction(50);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_PUT_BAG_MOVEWAREHOUSE_STORAGE /* 111101 */:
                                        if (GameWorld.doBag_MoveWarehouseStorageOpeAction(player, item, 1)) {
                                            parent.notifyLayerAction(50);
                                            Tool.debug("LGQQQ 放入移动仓库(背包) parentUI= " + parent.type);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_GET_BAG_MOVEWAREHOUSE_STORAGE /* 111102 */:
                                        if (GameWorld.doBag_MoveWarehouseStorageOpeAction(player, item, 0)) {
                                            parent.notifyLayerAction(50);
                                            Tool.debug("LGQQQ 取出移动仓库(背包) parentUI= " + parent.type);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_PUT_PERSONAL_MOVEWAREHOUSE_STORAGE /* 111103 */:
                                        if (GameWorld.doPersonal_MoveWarehouseStorageOpeAction(player, item, 1)) {
                                            parent.notifyLayerAction(50);
                                            Tool.debug("LGQQQ 放入移动仓库(个人仓库) parentUI= " + parent.type);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_GET_PERSONAL_MOVEWAREHOUSE_STORAGE /* 111104 */:
                                        if (GameWorld.doPersonal_MoveWarehouseStorageOpeAction(player, item, 0)) {
                                            parent.notifyLayerAction(50);
                                            Tool.debug("LGQQQ 取出移动仓库(个人仓库) parentUI= " + parent.type);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_PUT_VIP_MOVEWAREHOUSE_STORAGE /* 111105 */:
                                        if (GameWorld.doVIP_MoveWarehouseStorageOpeAction(player, item, 1)) {
                                            parent.notifyLayerAction(50);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_GET_VIP_MOVEWAREHOUSE_STORAGE /* 111106 */:
                                        if (GameWorld.doVIP_MoveWarehouseStorageOpeAction(player, item, 0)) {
                                            parent.notifyLayerAction(50);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_PUT_HIGHTVIP_MOVEWAREHOUSE_STORAGE /* 111107 */:
                                        if (GameWorld.doHightVIP_MoveWarehouseStorageOpeAction(player, item, 1)) {
                                            parent.notifyLayerAction(50);
                                        }
                                        uIHandler.close();
                                        break;
                                    case UIDefine.EVENT_ALL_ITEM_GET_HIGHTVIP_MOVEWAREHOUSE_STORAGE /* 111108 */:
                                        if (GameWorld.doHightVIP_MoveWarehouseStorageOpeAction(player, item, 0)) {
                                            parent.notifyLayerAction(50);
                                        }
                                        uIHandler.close();
                                        break;
                                    default:
                                        uIHandler.close();
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public void createCanIdentifyItemList(Player player, UIHandler uIHandler, Item item) {
        Player player2;
        PlayerBag playerBag;
        Message receiveMsg;
        if (item == null || (player2 = GameWorld.myPlayer) == null || (playerBag = player2.bag) == null) {
            return;
        }
        Message message = new Message(12041);
        message.putInt(item.id);
        message.putBoolean(false);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            if (b < 1) {
                UIHandler.alertMessage(GameText.STR_BAG_HAVE_NULL_CAN_IDENTIFY);
                return;
            }
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                Item bagItemBySlotPos = playerBag.getBagItemBySlotPos(receiveMsg.getShort());
                if (bagItemBySlotPos != null) {
                    vector.addElement(bagItemBySlotPos);
                }
            }
            if (vector.size() <= 0) {
                UIHandler.alertMessage(GameText.STR_BAG_HAVE_NULL_CAN_IDENTIFY);
            } else {
                vector.insertElementAt(null, 0);
                UIObject.getUIObj(UIHandler.createChoiceMenu(GameWorld.getItemNameInfo(vector, true), vector, -1, this, (short) 4, uIHandler)).setPlayer(player);
            }
        }
    }

    public void createCanIdentifyUpgradeItemList(Player player, UIHandler uIHandler, Item item) {
        Player player2;
        PlayerBag playerBag;
        Message receiveMsg;
        if (item == null || (player2 = GameWorld.myPlayer) == null || (playerBag = player2.bag) == null) {
            return;
        }
        Message message = new Message(12041);
        message.putInt(item.id);
        message.putBoolean(true);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            if (b < 1) {
                UIHandler.alertMessage(GameText2.STR_BAG_HAVE_NULL_CAN_UPGRADE);
                return;
            }
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                Item bagItemBySlotPos = playerBag.getBagItemBySlotPos(receiveMsg.getShort());
                if (bagItemBySlotPos != null) {
                    vector.addElement(bagItemBySlotPos);
                }
            }
            if (vector.size() <= 0) {
                UIHandler.alertMessage(GameText2.STR_BAG_HAVE_NULL_CAN_UPGRADE);
            } else {
                vector.insertElementAt(null, 0);
                UIObject.getUIObj(UIHandler.createChoiceMenu(GameWorld.getItemNameInfo(vector, true), vector, -1, this, (short) 60, uIHandler)).setPlayer(player);
            }
        }
    }

    public void createCanIntensifyUpgradeItemList(Player player, UIHandler uIHandler, Item item) {
        Player player2;
        PlayerBag playerBag;
        Message receiveMsg;
        if (item == null || (player2 = GameWorld.myPlayer) == null || (playerBag = player2.bag) == null) {
            return;
        }
        Message message = new Message(12041);
        message.putInt(item.id);
        message.putBoolean(true);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            if (b < 1) {
                UIHandler.alertMessage(GameText2.STR_BAG_HAVE_NULL_CAN_UPGRADESTAR);
                return;
            }
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                Item bagItemBySlotPos = playerBag.getBagItemBySlotPos(receiveMsg.getShort());
                if (bagItemBySlotPos != null) {
                    vector.addElement(bagItemBySlotPos);
                }
            }
            if (vector.size() <= 0) {
                UIHandler.alertMessage(GameText2.STR_BAG_HAVE_NULL_CAN_UPGRADESTAR);
            } else {
                vector.insertElementAt(null, 0);
                UIObject.getUIObj(UIHandler.createChoiceMenu(GameWorld.getItemNameInfo(vector, true), vector, -1, this, (short) 60, uIHandler)).setPlayer(player);
            }
        }
    }

    public void processPlayerEquipLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        String text;
        GWindow parentWindow;
        Player player = (Player) uIHandler.getFrameContainer().getObj();
        if (player == null) {
            return;
        }
        GuideManager.clearGuide(uIHandler);
        if (i == 1 || i == 14) {
            PlayerBag.clearBagAllItemStatus(player, 0);
            PlayerBag.clearBagAllItemStatus(player, 3);
            if (!player.isShopMode()) {
                GameWorld.shopList = null;
            }
            GameWorld.tempList = null;
            GameWorld.tempEnChantList = null;
            uIHandler.close();
            return;
        }
        if (i == 150) {
            Tool.debug("processPlayerEquipLayer() updateDataToPlayerEquipUI actionType=" + i);
            UIHandler.updateDataToPlayerEquipUI(uIHandler, player, false);
            return;
        }
        if (i == 50 || i == 107) {
            Tool.debug("processPlayerEquipLayer() updateDataToPlayerEquipUI actionType=" + i);
            UIHandler.updateDataToPlayerEquipUI(uIHandler, player, false);
            return;
        }
        if (i == 17) {
            Message inputMsg = GameForm.getInputMsg(18);
            if (inputMsg == null) {
                return;
            }
            int i2 = inputMsg.getInt();
            int i3 = inputMsg.getInt();
            int i4 = inputMsg.getInt();
            if (!(i2 == 0 && i3 == 0) && i4 > 0 && ShopItem.doGoodsSellSubmitMsg(player, ((UIObject) uIHandler.getObj()).getItem(), (byte) i4, i2, i3)) {
                Vector vectorDoGoodsSellListMsg = ShopItem.doGoodsSellListMsg();
                if (uIHandler.getType() == 41) {
                    ((UIObject) uIHandler.getObj()).setPageObjList(vectorDoGoodsSellListMsg);
                    uIHandler.notifyLayerAction(108);
                    return;
                } else {
                    GameWorld.shopList = vectorDoGoodsSellListMsg;
                    UIHandler.updateDataToPlayerEquipUI(uIHandler, player, false);
                    return;
                }
            }
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Item item = (Item) actionGWidget.getObj();
        if (actionGWidget.getEventType() == 11316) {
            if (uIHandler.isStatusFlag(8192)) {
                uIHandler.setStatusFlag(false, 8192);
            } else {
                uIHandler.setStatusFlag(true, 8192);
            }
            UIHandler.updateDataToPlayerEquipUI(uIHandler, player, false);
            return;
        }
        if (actionGWidget.getEventType() == 38 || actionGWidget.getEventType() == 43) {
            processEquipTextAction(uIHandler, ((GLabel) actionGWidget).getText());
            return;
        }
        if (actionGWidget.getEventType() == 11356) {
            Enchant.doChangeShopTypeMenu(uIHandler, actionGWidget);
            return;
        }
        if (actionGWidget.getEventType() == 11371) {
            MoveWarehouse.doChangeMoveWarehouseTypeMenu(uIHandler, actionGWidget);
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(240);
        if (gWindowByEventType == null || (text = ((GLabel) gWindowByEventType.focusWidget).getText()) == null || (parentWindow = actionGWidget.getParentWindow()) == null) {
            return;
        }
        int eventType = parentWindow.getEventType();
        if (eventType == 32) {
            if (uIHandler.getType() == 68 || uIHandler.getType() == 207) {
                processEquipMessageClear(uIHandler);
                return;
            }
            return;
        }
        if (eventType == 30) {
            if (item != null) {
                createPlayerEquipPopMenu(uIHandler, item, eventType, text);
                return;
            } else {
                processEquipUISelectEquip(uIHandler, actionGWidget);
                return;
            }
        }
        if (eventType == 34 || eventType == 41) {
            if (uIHandler.getType() == 68) {
                processEquipMessageShow(uIHandler, parentWindow, item);
                return;
            } else {
                if (item == null) {
                    return;
                }
                createPlayerEquipPopMenu(uIHandler, item, eventType, text);
                return;
            }
        }
        if (eventType != 11316) {
            return;
        }
        if (uIHandler.isStatusFlag(8192)) {
            uIHandler.setStatusFlag(false, 8192);
        } else {
            uIHandler.setStatusFlag(true, 8192);
        }
        uIHandler.notifyLayerAction(108);
    }

    public static void processEquipMessageClear(UIHandler uIHandler) {
        processEquipMessageAction(uIHandler, null, null, true);
    }

    private static final void processEquipMessageShow(UIHandler uIHandler, GWindow gWindow, Item item) {
        processEquipMessageAction(uIHandler, gWindow, item, false);
    }

    private static final void processEquipMessageAction(UIHandler uIHandler, GWindow gWindow, Item item, boolean z) {
        GWidget gWidget;
        if (uIHandler == null) {
            return;
        }
        Object javaTopDraw = uIHandler.getFrameContainer().getJavaTopDraw(0);
        if (javaTopDraw == null || !(javaTopDraw instanceof MessageFrame)) {
            return;
        }
        MessageFrame messageFrame = (MessageFrame) javaTopDraw;
        if (z) {
            messageFrame.doClear();
            return;
        }
        if (gWindow == null || (gWidget = gWindow.focusWidget) == null) {
            return;
        }
        if (item instanceof ShopItem) {
            item = (ShopItem) item;
        }
        boolean z2 = gWindow.getEventType() != 34;
        String desc = item == null ? null : item.getDesc(GameWorld.myPlayer, messageFrame.getAttribute(8), true);
        messageFrame.doUpdate(desc, gWidget, z2, 2);
        messageFrame.setDrawCount(MessageFrame.getTimeByStr(desc));
    }

    private static final void processEquipTextAction(UIHandler uIHandler, String str) {
        Player player = (Player) uIHandler.getFrameContainer().getObj();
        if (player == null || Tool.isNullText(str)) {
            return;
        }
        if (str.equals(GameText.getText(82))) {
            if (MoveWarehouse.currMoveWarehouse > 0) {
                MoveWarehouse.doStorageRefresh(uIHandler);
            } else {
                GameWorld.doRefurseBag(uIHandler);
            }
        } else if (str.equals(GameText.getText(160))) {
            GameWorld.doItemIntegral_1(uIHandler);
        } else if (str.equals(GameText2.STR_ENCHANT_EQUIP)) {
            Enchant.doItemEnChant(uIHandler, (byte) 1);
        } else if (str.equals(GameText.getText(98))) {
            doMenuButton(UIHandler.EVENT_ALL_MENU_STALL_RECORD);
        } else if (str.equals(GameText.getText(83))) {
            doMenuButton(uIHandler, UIHandler.EVENT_ALL_MENU_STALL_START);
        } else if (str.equals(GameText.getText(84))) {
            doMenuButton(uIHandler, UIHandler.EVENT_ALL_MENU_STALL_END);
        } else if (str.equals(GameText.getText(113))) {
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(34);
            if (gWindowByEventType == null || gWindowByEventType.focusWidget.getObj() == null) {
                UIHandler.alertMessage(GameText.STR_GOODS_SELL_NO_SELECT);
                return;
            } else {
                Item item = (Item) gWindowByEventType.focusWidget.getObj();
                GameForm.createGoodsHandSellForm(item.quantity).setUI(uIHandler).setItem(item);
            }
        } else if (str.equals(GameText.getText(118))) {
            GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(41);
            if (gWindowByEventType2 == null || gWindowByEventType2.focusWidget.getObj() == null) {
                UIHandler.alertMessage(GameText.STR_GOODS_CANCEL_SELL_NO_SELECT);
                return;
            } else if (ShopItem.doGoodsSellRetrieveMsg((ShopItem) gWindowByEventType2.focusWidget.getObj())) {
                UIHandler.updateDataToPlayerEquipUI(uIHandler, player, false);
            }
        } else if (str.equals(GameText.getText(114))) {
            GWindow gWindowByEventType3 = uIHandler.getGWindowByEventType(34);
            if (gWindowByEventType3 == null || gWindowByEventType3.focusWidget.getObj() == null) {
                UIHandler.alertMessage(GameText.STR_GOODS_SUPPLY_NO_SELECT);
                return;
            }
            ShopItem.getGoodsProvideInfo(uIHandler, (Item) gWindowByEventType3.focusWidget.getObj());
        }
        processEquipMessageClear(uIHandler);
    }

    private void processEquipUISelectEquip(UIHandler uIHandler, GWidget gWidget) {
        byte eventType;
        Vector canEquipListByPos;
        Player player;
        if ((uIHandler != null && (player = (Player) uIHandler.getFrameContainer().getObj()) != null && player != GameWorld.myPlayer) || (canEquipListByPos = GameWorld.getCanEquipListByPos((eventType = (byte) gWidget.getEventType()))) == null || canEquipListByPos.size() == 0) {
            return;
        }
        canEquipListByPos.insertElementAt(null, 0);
        String[] itemNameInfo = GameWorld.getItemNameInfo(canEquipListByPos, true);
        int menuWidth = Utilities.getMenuWidth(itemNameInfo);
        if (menuWidth < GameCanvas.SCREEN_HALF_WIDTH) {
            menuWidth = GameCanvas.SCREEN_HALF_WIDTH;
        }
        UIObject.getUIObj(UIHandler.createChoiceMenu2(itemNameInfo, canEquipListByPos, menuWidth, this, (short) 3, uIHandler)).intValue1 = eventType;
    }

    public static void createPlayerEquipPopMenu(UIHandler uIHandler, Item item, int i, String str) {
        Object obj = uIHandler.getFrameContainer().getObj();
        if (item == null || obj == null) {
            return;
        }
        Player player = (Player) obj;
        if (item.isPetType() && item.isPetEquip() && player == GameWorld.myPlayer) {
            MyPet myPet = (MyPet) GameWorld.myPlayer.getPet();
            if (myPet != null) {
                myPet.petItem = item;
            }
            UIHandler.createPetInfoUI(myPet, uIHandler);
            return;
        }
        if (item.isColorBox() && str.equals(GameText.getText(0))) {
            ColorBox.doColorBoxLookUp(item, player);
            return;
        }
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(4);
        uIHandlerCreateUIFromXML.setParent(uIHandler);
        updatePlayerEquipPopMenu(uIHandlerCreateUIFromXML, obj, item, str, i);
        uIHandlerCreateUIFromXML.setDefaultListener();
        UIHandler.addUI(uIHandlerCreateUIFromXML);
        UIHandler.updateDataToEquipPopUI(uIHandlerCreateUIFromXML, obj, item, false);
        if (GameWorld.isLoginSetting(8192)) {
            GameWorld.setLoginSetting(false, 8192);
            GameWorld.setGuide(9);
        }
        GWindow gWindow = (GWindow) uIHandlerCreateUIFromXML.getGWidgetByEventType(4);
        if (gWindow != null && uIHandler.isStatusFlag(16384) && str.equals(GameText.getText(0))) {
            for (int i2 = 0; i2 < gWindow.getChildNum(); i2++) {
                GWidget javaChild = gWindow.getJavaChild(i2);
                if (javaChild != null && javaChild.getEventType() == 11096) {
                    String str2 = GameText.STR_BATTLE_ATTACK_HERE + GameText.getText(0);
                    MessageFrame messageFrame = new MessageFrame(1);
                    messageFrame.doUpdateGuide(str2, javaChild.getXX() + (javaChild.getW() / 2), javaChild.getYY() + 5, 4);
                    uIHandlerCreateUIFromXML.getFrameContainer().addTopDraw(messageFrame);
                    uIHandlerCreateUIFromXML.setStatusFlag(true, 16384);
                }
            }
        }
        if ((GuideManager.isPetGuide && 179 == item.power1) || (GuideManager.isMountGuide && 180 == item.power1)) {
            for (int i3 = 0; i3 < gWindow.getChildNum(); i3++) {
                GWidget javaChild2 = gWindow.getJavaChild(i3);
                if (javaChild2 != null && javaChild2.getEventType() == 11104) {
                    String str3 = GameText.STR_BATTLE_ATTACK_HERE + GameText.getText(8);
                    MessageFrame messageFrame2 = new MessageFrame(1);
                    messageFrame2.doUpdateGuide(str3, javaChild2.getXX() + (javaChild2.getW() / 2), javaChild2.getYY() + 5, 4);
                    uIHandlerCreateUIFromXML.getFrameContainer().addTopDraw(messageFrame2);
                }
            }
        }
        SpriteGuide.clearSriteGuide(uIHandler);
    }

    private static final void updatePlayerEquipPopMenu(UIHandler uIHandler, Object obj, Item item, String str, int i) {
        String str2;
        String str3;
        if (uIHandler == null || obj == null) {
            return;
        }
        Player player = (Player) obj;
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        byte itemClass = item.getItemClass();
        boolean zIsEquited = item.isEquited();
        Tool.debug("isNotOperate=" + item.isNotOperate());
        if (str.equals(GameText.getText(0)) && !item.isNotOperate()) {
            if (player != GameWorld.myPlayer) {
                Tool.addChoiceMenu(vector2, GameText.getText(4), vector, -1);
            } else if (item.slotPos == 17) {
                if (!GameWorld.isQQVip) {
                    str2 = "";
                } else {
                    str2 = GameText.STR_QQ_DIAMOND_ACTIVATE;
                }
                if (player.getVipLevel() <= 0) {
                    str3 = GameText.STR_VIP_ACTIVATE;
                } else {
                    if (GameWorld.isQQVip) {
                        str2 = GameText.STR_QQ_DIAMOND_RENEWAL;
                    }
                    str3 = "Chi tiết";
                }
                if (GameWorld.isQQVip) {
                    if (GameWorld.myPlayer.getIsVIPActive() == 0) {
                        str3 = GameText.STR_VIP_ACTIVATE;
                    } else {
                        str3 = "Chi tiết";
                    }
                }
                if (GameWorld.isQQVip) {
                    Tool.addChoiceMenu(vector2, str2, vector, UIDefine.EVENT_ALL_MENU_VIP_ACTIVATE);
                }
                Tool.addChoiceMenu(vector2, str3, vector, 11302);
                Tool.addChoiceMenu(vector2, GameText.STR_VIP_PRIVILEGE, vector, 11303);
                if (GameWorld.isQQVip) {
                    if (GameWorld.myPlayer.getIsVIPActive() == 1) {
                        Tool.addChoiceMenu(vector2, GameText2.STR_VIP_LEVELUP, vector, 11515);
                    }
                } else if (GameWorld.isVip(GameWorld.myPlayer) && GameWorld.myPlayer.getVipLevel2() < 9) {
                    Tool.addChoiceMenu(vector2, GameText2.STR_VIP_LEVELUP, vector, 11515);
                }
            } else {
                if (itemClass == 1 || itemClass == 2) {
                    Tool.addChoiceMenu(vector2, zIsEquited ? "Tháo" : GameText.STR_EQUIP, vector, zIsEquited ? UIHandler.EVENT_ALL_ITEM_UN_EQUIP : UIHandler.EVENT_ALL_ITEM_EQUIP);
                    boolean zIsCanAttach = item.isCanAttach();
                    Tool.addChoiceMenu(vector2, zIsCanAttach ? GameText.STR_GEM : null, vector, zIsCanAttach ? UIHandler.EVENT_ALL_ITEM_INLAY : -1);
                    boolean zIsBinded = item.isBinded();
                    if (!zIsBinded) {
                        Tool.addChoiceMenu(vector2, !zIsBinded ? GameText.STR_EQUIP_BIND : null, vector, !zIsBinded ? UIHandler.EVENT_ALL_ITEM_BIND : -1);
                    } else {
                        boolean z = item.ascensionStar > 0;
                        Tool.addChoiceMenu(vector2, z ? GameText2.STR_ITEM_STAR : null, vector, z ? 11190 : -1);
                    }
                    boolean z2 = (PlayerBag.getCompareEquip(player.bag, item.type) == null || zIsEquited) ? false : true;
                    Tool.addChoiceMenu(vector2, z2 ? GameText.STR_EQUIP_COMPARE : null, vector, z2 ? UIHandler.EVENT_ALL_ITEM_COMPARE : -1);
                    boolean zIsIdentifyItem = item.isIdentifyItem();
                    Tool.addChoiceMenu(vector2, zIsIdentifyItem ? GameText.STR_EQUIP_IDENTIFY : null, vector, zIsIdentifyItem ? UIHandler.EVENT_ALL_ITEM_IDENTIFY : -1);
                    if (GameWorld.myPlayer.getVipLevel2() > 7 && GameWorld.isVip(GameWorld.myPlayer) && item.quantity > 1) {
                        Tool.addChoiceMenu(vector2, GameText2.STR_SELL_BY_ONE_KEY, vector, UIDefine.EVENT_ALL_ITEM_SELL_BY_ONE_KEY);
                    }
                    Tool.addChoiceMenu(vector2, !zIsEquited ? GameText.getText(99) : null, vector, zIsEquited ? -1 : 11191);
                } else if (itemClass == 3) {
                    Tool.addChoiceMenu(vector2, zIsEquited ? "Nghỉ" : "Chiến", vector, zIsEquited ? UIHandler.EVENT_ALL_ITEM_UN_EQUIP : UIHandler.EVENT_ALL_ITEM_EQUIP);
                    Tool.addChoiceMenu(vector2, GameText.STR_PROP, vector, UIHandler.EVENT_ALL_ITEM_SCENE);
                    Tool.addChoiceMenu(vector2, !zIsEquited ? GameText.STR_FREE_PET : null, vector, !zIsEquited ? UIHandler.EVENT_ALL_ITEM_ALL_DEL : -1);
                } else if (itemClass == 4) {
                    if (item.isCanUse(1) && !item.isPetCanUseItem() && MoveWarehouse.currMoveWarehouse <= 0) {
                        Tool.addChoiceMenu(vector2, GameText.STR_USE, vector, UIHandler.EVENT_ALL_ITEM_USE);
                        if (item.isCanUseByOneKeyItem() && GameWorld.myPlayer.getVipLevel2() > 7 && GameWorld.isVip(GameWorld.myPlayer)) {
                            Tool.addChoiceMenu(vector2, GameText2.STR_USE_BY_ONE_KEY, vector, UIDefine.EVENT_ALL_ITEM_USE_BY_ONE_KEY);
                        }
                    } else {
                        Tool.addChoiceMenu(vector2, GameText.getText(4), vector, -1);
                    }
                    if (GameWorld.myPlayer.getVipLevel2() > 7 && GameWorld.isVip(GameWorld.myPlayer)) {
                        Tool.addChoiceMenu(vector2, GameText2.STR_SELL_BY_ONE_KEY, vector, UIDefine.EVENT_ALL_ITEM_SELL_BY_ONE_KEY);
                    }
                    Tool.addChoiceMenu(vector2, GameText.getText(99), vector, 11191);
                } else {
                    Tool.addChoiceMenu(vector2, GameText.getText(4), vector, -1);
                    if (GameWorld.myPlayer.getVipLevel2() > 7 && GameWorld.isVip(GameWorld.myPlayer)) {
                        Tool.addChoiceMenu(vector2, GameText2.STR_SELL_BY_ONE_KEY, vector, UIDefine.EVENT_ALL_ITEM_SELL_BY_ONE_KEY);
                    }
                    Tool.addChoiceMenu(vector2, GameText.getText(99), vector, 11191);
                }
                if (MoveWarehouse.currMoveWarehouse <= 0) {
                    if (Model.getPlayerMoveWarehouseMax(player) > 0) {
                        Tool.addChoiceMenu(vector2, !zIsEquited ? "Nhập kho" : null, vector, zIsEquited ? -1 : UIDefine.EVENT_ALL_ITEM_PUT_BAG_MOVEWAREHOUSE_STORAGE);
                    }
                } else {
                    Tool.addChoiceMenu(vector2, !zIsEquited ? "Xuất kho" : null, vector, zIsEquited ? -1 : UIDefine.EVENT_ALL_ITEM_GET_BAG_MOVEWAREHOUSE_STORAGE);
                }
            }
        } else if (str.equals(GameText.getText(116))) {
            switch (i) {
                case 0:
                    if (player.bag.isValidStoragePos(item.slotPos)) {
                        if (MoveWarehouse.currMoveWarehouse > 0) {
                            Tool.addChoiceMenu(vector2, GameText.STR_GET_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_GET_PERSONAL_MOVEWAREHOUSE_STORAGE);
                        } else {
                            Tool.addChoiceMenu(vector2, GameText.STR_GET_STORAGE, vector, UIHandler.EVENT_ALL_ITEM_GET_STORAGE);
                        }
                    } else if (player.bag.isValidBagPos(item.slotPos)) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_STORAGE, vector, UIHandler.EVENT_ALL_ITEM_PUT_STORAGE);
                    } else if (player.bag.isValidMoveWareHousePos(item.slotPos) && MoveWarehouse.currMoveWarehouse > 0) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_PUT_PERSONAL_MOVEWAREHOUSE_STORAGE);
                    }
                    Tool.addChoiceMenu(vector2, "Hủy", vector, UIHandler.EVENT_ALL_ITEM_ALL_DEL);
                    break;
                case 1:
                    if (player.bag.isValidBagPos(item.slotPos)) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_COUNTRY_STORE, vector, UIHandler.EVENT_ALL_ITEM_PUT_COUNTRY_STORE);
                        Tool.addChoiceMenu(vector2, "Hủy", vector, UIHandler.EVENT_ALL_ITEM_ALL_DEL);
                    } else {
                        if (itemClass == 3) {
                            Tool.addChoiceMenu(vector2, GameText.STR_DETAIL, vector, UIDefine.EVENT_ALL_SEE_COUNTRY_STORAGE_PET);
                        }
                        Tool.addChoiceMenu(vector2, GameText.STR_EXCHANGE, vector, UIHandler.EVENT_ALL_ITEM_GET_COUNTRY_STORE);
                        Tool.addChoiceMenu(vector2, GameText.STR_DEL, vector, UIHandler.EVENT_ALL_ITEM_DEL_COUNTRY_STORE);
                    }
                    break;
                case 2:
                    if (player.bag.isValidBagPos(item.slotPos)) {
                        Tool.addChoiceMenu(vector2, "Hủy", vector, UIHandler.EVENT_ALL_ITEM_ALL_DEL);
                    } else {
                        Tool.addChoiceMenu(vector2, GameText.STR_EXCHANGE, vector, UIHandler.EVENT_ALL_ITEM_GET_COUNTRY_STORE);
                    }
                    break;
                case 3:
                    Tool.addChoiceMenu(vector2, GameText.getText(4), vector, -1);
                    break;
                case 4:
                    if (player.bag.isValidVipStoragePos(item.slotPos)) {
                        if (MoveWarehouse.currMoveWarehouse > 0) {
                            Tool.addChoiceMenu(vector2, GameText.STR_GET_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_GET_VIP_MOVEWAREHOUSE_STORAGE);
                        } else {
                            Tool.addChoiceMenu(vector2, GameText.STR_GET_STORAGE, vector, 11193);
                        }
                    } else if (player.bag.isValidBagPos(item.slotPos)) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_STORAGE, vector, 11192);
                    } else if (player.bag.isValidMoveWareHousePos(item.slotPos) && MoveWarehouse.currMoveWarehouse > 0) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_PUT_VIP_MOVEWAREHOUSE_STORAGE);
                    }
                    Tool.addChoiceMenu(vector2, GameText.getText(2), vector, UIHandler.EVENT_ALL_ITEM_ALL_DEL);
                    break;
                case 5:
                    Tool.addChoiceMenu(vector2, GameText.getText(4), vector, -1);
                    break;
                case 6:
                    if (player.bag.isValidHightVipStoragePos(item.slotPos)) {
                        if (MoveWarehouse.currMoveWarehouse > 0) {
                            Tool.addChoiceMenu(vector2, GameText.STR_GET_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_GET_HIGHTVIP_MOVEWAREHOUSE_STORAGE);
                        } else {
                            Tool.addChoiceMenu(vector2, GameText.STR_GET_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_GET_HIGHT_VIP_STORAGE);
                        }
                    } else if (player.bag.isValidBagPos(item.slotPos)) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_PUT_HIGHT_VIP_STORAGE);
                    } else if (player.bag.isValidMoveWareHousePos(item.slotPos) && MoveWarehouse.currMoveWarehouse > 0) {
                        Tool.addChoiceMenu(vector2, GameText.STR_PUT_STORAGE, vector, UIDefine.EVENT_ALL_ITEM_PUT_HIGHTVIP_MOVEWAREHOUSE_STORAGE);
                    }
                    Tool.addChoiceMenu(vector2, GameText.getText(2), vector, UIHandler.EVENT_ALL_ITEM_ALL_DEL);
                    break;
            }
        } else if (!str.equals(GameText.getText(117)) || player.isShopMode()) {
            if (str.equals(GameText.getText(159))) {
                if (i == 41) {
                    Tool.addChoiceMenu(vector2, "Tháo", vector, UIHandler.EVENT_ALL_ITEM_INTEGRAL_CANCEL);
                } else if (i == 34 && !item.isNotOperate() && !item.isIntegral() && !item.isEnchant() && ((itemClass == 1 || itemClass == 2) && !player.isShopMode() && !item.isTimeItemTimeOut())) {
                    Tool.addChoiceMenu(vector2, "Đưa lên", vector, UIHandler.EVENT_ALL_ITEM_INTEGRAL_SURE);
                }
            } else if (str.equals(GameText2.STR_ENCHANT)) {
                if (i == 41) {
                    Tool.addChoiceMenu(vector2, GameText2.STR_ENCHANT_CANCEL, vector, UIDefine.EVENT_ALL_ITEM_CANCEL_ENCHANT);
                } else if (i == 34 && !item.isNotOperate() && !item.isIntegral() && !item.isEnchant() && item.isEquipClass()) {
                    Tool.addChoiceMenu(vector2, GameText2.STR_ENCHANT_INPUT, vector, 11196);
                }
            }
        } else if (i == 41) {
            Tool.addChoiceMenu(vector2, GameText.STR_DOWN_SHOP, vector, UIHandler.EVENT_ALL_ITEM_DOWN_SHOP);
            Tool.addChoiceMenu(vector2, GameText.STR_ITME_CHANGE_PRICE, vector, UIHandler.EVENT_ALL_ITEM_CHANGE_PRICE);
        } else if (i == 34 && !item.isNotOperate() && !item.isIntegral() && !item.isEnchant() && (uIHandler.getParent() == null || !uIHandler.getParent().isStatusFlag(262144) || 181 == item.power1)) {
            Tool.addChoiceMenu(vector2, "Đưa lên", vector, UIHandler.EVENT_ALL_ITEM_UP_SHOP);
        }
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(4);
        if (gWindow.focusWidget == null) {
            gWindow.setFirstFocus();
        }
        Vector vector3 = new Vector();
        int iIntValue = 0;
        for (int i2 = 0; i2 < gWindow.getChildNum(); i2++) {
            GLabel gLabel = (GLabel) gWindow.getJavaChild(i2);
            String str4 = !Tool.isArrayIndexOutOfBounds(i2, vector2) ? (String) vector2.elementAt(i2) : null;
            if (str4 == null) {
                gLabel.setShow(false);
                vector3.addElement(gLabel);
            } else {
                gLabel.setText(str4);
                Integer num = (Integer) vector.elementAt(i2);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                gLabel.setEventType(iIntValue);
            }
        }
        for (int childNum = gWindow.getChildNum() - 1; childNum > 0; childNum--) {
            GLabel gLabel2 = (GLabel) gWindow.getJavaChild(childNum);
            if (!gLabel2.isShow()) {
                gWindow.remove(gLabel2, false);
            }
        }
        for (int childNum2 = gWindow.getChildNum() - 1; childNum2 > 0; childNum2--) {
            GLabel gLabel3 = (GLabel) gWindow.getJavaChild(childNum2);
            if (!gLabel3.isShow()) {
                gWindow.remove(gLabel3, false);
            }
        }
        int length = gWindow.getJavaChildren().length;
        int i3 = ((length / 3) + (length % 3 > 0 ? 1 : 0)) * 40;
        gWindow.setBounds(7, 238, 286, i3);
        gWindow.setMinSize(286, i3);
    }

    private final void processMainMenu(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
        }
        if (i == 31) {
            GameWorld.doLoginServer((byte) 3);
            return;
        }
        if (i == 32) {
            GameWorld.doLoginServer((byte) 1);
            return;
        }
        if (i == 51) {
            i = 0;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        switch (actionGWidget.getEventType()) {
            case UIHandler.EVENT_ALL_MENU_LOGIN_ENTER /* 11238 */:
                GameForm.createLoginForm(GameWorld.tempUsername, GameWorld.tempPassword).setUI(uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_REGISTER /* 11239 */:
                GameWorld.doRegisterFormControl(uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_PLAYER_TRY_PLAYER /* 11240 */:
                UIHandler.createTouristUI();
                break;
        }
    }

    private void processCountryDonateLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        if (i == 1) {
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.notifyLayerAction(118);
            }
            uIHandler.close();
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doCountryDonateEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doCountryDonateEvent(UIHandler uIHandler, int i) {
        Object obj;
        if (uIHandler == null) {
        }
        short subType = uIHandler.getSubType();
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject == null) {
            return;
        }
        Country country = uIObject.getCountry();
        switch (i) {
            case UIHandler.EVENT_COUNTRY_DONATE_TAB_MONEY1 /* 10301 */:
            case UIHandler.EVENT_COUNTRY_DONATE_TAB_MONEY3 /* 10302 */:
            case UIHandler.EVENT_COUNTRY_DONATE_TAB_WOOD /* 10303 */:
            case UIHandler.EVENT_COUNTRY_DONATE_TAB_STONE /* 10304 */:
            case UIHandler.EVENT_COUNTRY_DONATE_TAB_IRON /* 10305 */:
                UIHandler.updateCountryDonateUI(uIHandler, true);
                break;
            case UIHandler.EVENT_COUNTRY_DONATE_BUTTON /* 10306 */:
                GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_DONATE_LIST_WINDOW);
                if (gWindowByEventType != null && gWindowByEventType.focusWidget != null && (obj = gWindowByEventType.focusWidget.getObj()) != null && (obj instanceof int[])) {
                    if (subType == 0) {
                        if (Country.doCountryPeopleDonateAction(country, (int[]) obj)) {
                            UIHandler.updateCountryDonateUI(uIHandler, false);
                        }
                        break;
                    } else if (subType == 1 && Country.doCountryResourseAction(country, (int[]) obj)) {
                        UIHandler.updateCountryDonateUI(uIHandler, false);
                        break;
                    }
                }
                break;
        }
    }

    private void processTouristLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        ListPlayer listPlayer;
        int eventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_TOURIST_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null || (listPlayer = (ListPlayer) gWindowByEventType.focusWidget.getObj()) == null) {
            return;
        }
        if (i == 0) {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            } else {
                eventType = actionGWidget.getEventType();
            }
        } else {
            eventType = -1;
        }
        if (eventType != 10705) {
            return;
        }
        byte sex = listPlayer.getSex();
        byte model = listPlayer.getModel();
        byte job = listPlayer.getJob();
        GameWorld.toursex = sex;
        GameWorld.tourstyle = model;
        GameWorld.tourjob = job;
        GameWorld.doTourist(sex, model, job);
    }

    private void processPlayerEventLayer(UIHandler uIHandler, int i) {
        ObjectData objectData;
        int eventType;
        if (uIHandler == null) {
            return;
        }
        if (i == 1) {
            UIHandler.updateWorldIconPoint();
            uIHandler.close();
            return;
        }
        if (i == 50) {
            UIHandler.updateDataToPlayerEventUI(uIHandler);
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_PLAYER_EVENT_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null || (objectData = (ObjectData) gWindowByEventType.focusWidget.getObj()) == null) {
            return;
        }
        if (i == 0) {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            } else {
                eventType = actionGWidget.getEventType();
            }
        } else {
            eventType = -1;
        }
        if (eventType != 10402) {
            return;
        }
        if (objectData.byte0 == 100) {
            doMenuButton(11204);
            GameWorld.removePlayerEvent(objectData.int0);
            UIHandler.updateDataToPlayerEventUI(uIHandler);
            return;
        }
        if (objectData.byte0 == 101) {
            GameWorld.doModifyTourist(true, true);
            return;
        }
        if (objectData.byte0 == 102) {
            doMenuButton(UIHandler.EVENT_ALL_MENU_ACTIVITY_LIST);
            GameWorld.removePlayerEvent(objectData.int0);
            UIHandler.updateDataToPlayerEventUI(uIHandler);
            return;
        }
        UIHandler.closeUIByType(21, 2);
        UIHandler.closeUIByType(14, 2);
        UIHandler uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(objectData.str0, objectData.str1, objectData.str2, objectData.str3, objectData.long0, new Integer(objectData.int0));
        uIHandlerCreateTwiceSureUI.setSubType((short) 2);
        uIHandlerCreateTwiceSureUI.setParent(uIHandler);
        if (objectData.byte0 == 6) {
            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
        } else if (objectData.byte0 == 7) {
            uIHandlerCreateTwiceSureUI.setSubType((short) 6);
        }
        if (Define.isNeedLockVerify(objectData.byte0)) {
            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
        }
    }

    private void processPayInfoListLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        PayInfo payInfo;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(10201)) == null || gWindowByEventType.focusWidget == null || (payInfo = (PayInfo) gWindowByEventType.focusWidget.getObj()) == null || (actionGWidget = uIHandler.getActionGWidget()) == null || actionGWidget.getEventType() != 10202) {
            return;
        }
        payInfo.doMenuAction();
    }

    private void processPayTypeInfoListLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        PayInfo payInfo;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_BILL_TYPE_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null || (payInfo = (PayInfo) gWindowByEventType.focusWidget.getObj()) == null || (actionGWidget = uIHandler.getActionGWidget()) == null || actionGWidget.getEventType() != 30802) {
            return;
        }
        payInfo.doMenuAction();
    }

    private void processCountryMemberLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Country country = uIObject.getCountry();
        if (i == 110) {
            UIHandler.updateCountryInfoTaskUI(uIHandler, uIHandler.getUIObject().getCountry());
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_76_LIST_WINDOW);
        if (gWindowByEventType != null && i == 0 && (actionGWidget = uIHandler.getActionGWidget()) != null && actionGWidget.getEventType() == 7608) {
            doCountryMemberEvent(UIHandler.EVENT_COUNTRY_76_MISSION_DETAIL, uIHandler, gWindowByEventType.focusWidget.getObj(), country);
        }
    }

    public static void doCountryMemberEvent(int i, UIHandler uIHandler, Object obj, Country country) {
        if (uIHandler == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        if (i == 7608 && (obj instanceof ObjectData)) {
            ObjectData objectData = (ObjectData) obj;
            String countryMissionDesc = objectData.getCountryMissionDesc();
            if (subType == 0 || subType == 1) {
                UIHandler.alertMessage(countryMissionDesc);
            } else if (subType == 2) {
                if (country.isMyMission) {
                    Country.handleCountryMissionAction(objectData.getCountryMission(), objectData.getCountryAssignIds(), uIHandler);
                } else {
                    UIHandler.alertMessage(countryMissionDesc);
                }
            }
        }
    }

    private void processCountryAssignMemLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Country country;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i == 1) {
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.notifyLayerAction(50);
            }
            country.clearLoadAssign();
            uIHandler.close();
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_ISSIGN_MEM_LIST_WINDOW);
        if (gWindowByEventType == null) {
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        doCountryAssignMemberEvent(eventType, uIHandler);
    }

    public static final void doCountryAssignMemberEvent(int i, UIHandler uIHandler) {
        UIObject uIObject;
        Country country;
        ListPlayer listPlayer;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i != 9807) {
            switch (i) {
                case UIHandler.EVENT_COUNTRY_ISSIGN_MEM_SUBMIT /* 9802 */:
                    Country.doCountryAssignMission(uIObject.intValue1, country);
                    break;
                case UIHandler.EVENT_COUNTRY_ISSIGN_MEM_CHOOSE_MEM /* 9803 */:
                    UIHandler.alertMessage(GameText.STR_TODO);
                    break;
                case UIHandler.EVENT_COUNTRY_ISSIGN_MEM_CHOOSE_RANK /* 9804 */:
                    UIHandler.alertMessage(GameText.STR_TODO);
                    break;
            }
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_ISSIGN_MEM_LIST_WINDOW);
        if (gWindowByEventType == null || (listPlayer = (ListPlayer) gWindowByEventType.focusWidget.getObj()) == null) {
            return;
        }
        if (country.isAssignMem(listPlayer)) {
            country.assignModelList.remove(new Integer(listPlayer.getId()));
            uIObject.doRequestPageUpdate();
        } else {
            country.assignModelList.put(new Integer(listPlayer.getId()), listPlayer);
            uIObject.doRequestPageUpdate();
        }
    }

    private void processCountryMissionLayer(UIHandler uIHandler, int i) {
        Country country;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (country = uIHandler.getUIObject().getCountry()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_97_LIST_WINDOW)) == null) {
            return;
        }
        if (i == 1) {
            if (!country.isSameIdPublicList() && UIHandler.waitForTwiceSureUI(GameText.STR_PUBLISH_MISSION, GameText.STR_PUBLISH_COUNTRY_MISSION_ASK, 3) == 10) {
                doCountryMissionEvent(UIHandler.EVENT_COUNTRY_97_PUBLISH, uIHandler);
            }
            if (country.isLoad(2048)) {
                country.setLoadStatus(false, 2048);
                Country.getCountryMainMenu(country, true);
                if (uIHandler.getParent() != null) {
                    uIHandler.getParent().notifyLayerAction(118);
                }
            } else {
                country.usePoint = uIHandler.getUIObject().intValue1;
            }
            uIHandler.close();
            return;
        }
        if (i == 50) {
            ObjectData objectData = (ObjectData) gWindowByEventType.focusWidget.getObj();
            if (objectData != null) {
                objectData.setCountryAssignInfo(country.assignModelList);
            }
            UIHandler.updateCountryMission(uIHandler);
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doCountryMissionEvent(actionGWidget.getEventType(), uIHandler);
    }

    public static final void doCountryMissionEvent(int i, UIHandler uIHandler) {
        UIObject uIObject;
        Country country;
        GWindow gWindowByEventType;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_97_LIST_WINDOW)) == null) {
            return;
        }
        if (i == 9709) {
            Country.doCountryPublishMission(uIObject.intValue2, country);
            return;
        }
        switch (i) {
            case UIHandler.EVENT_COUNTRY_97_MISSION_DETAIL /* 9714 */:
                ObjectData objectData = (ObjectData) gWindowByEventType.focusWidget.getObj();
                if (objectData != null) {
                    UIHandler.alertMessage(objectData.getCountryMissionDesc());
                }
                break;
            case UIHandler.EVENT_COUNTRY_97_MISSION_SELECT /* 9715 */:
                ObjectData objectData2 = (ObjectData) gWindowByEventType.focusWidget.getObj();
                if (objectData2 != null) {
                    boolean zIsStatus = objectData2.isStatus(1);
                    byte b = objectData2.byte0;
                    if (zIsStatus) {
                        country.usePoint -= b;
                    } else {
                        country.usePoint += b;
                    }
                    objectData2.setStatus(!zIsStatus, 1);
                    UIHandler.updateCountryMission(uIHandler);
                }
                break;
            case UIHandler.EVENT_COUNTRY_97_MISSION_APPOINT /* 9716 */:
                ObjectData objectData3 = (ObjectData) gWindowByEventType.focusWidget.getObj();
                if (objectData3 != null) {
                    UIHandler.createCountryAssignMember(country, uIHandler, objectData3.getCountryMission().getId(), objectData3.getCountryRightNum());
                }
                break;
        }
    }

    public static void processBagOperateLayer(UIHandler uIHandler, int i, GameForm gameForm) {
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        if (i == 1) {
            uIHandler.close();
            if (gameForm != null) {
                gameForm.setCurrentForm();
                return;
            }
            return;
        }
        if (i == 50) {
            UIHandler.updateDataToBagOperateUI(uIHandler, true);
            return;
        }
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(34);
        if (gWindow == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Item item = (Item) gWindow.focusWidget.getObj();
        int eventType = actionGWidget.getEventType();
        if (eventType == 11150 || eventType == 11151) {
            if (subType != 2) {
                doBagOperateMenu(eventType, item, uIHandler);
                return;
            } else {
                if (gameForm != null) {
                    uIHandler.close();
                    gameForm.doInsertItem(item);
                    return;
                }
                return;
            }
        }
        if (eventType != 11316) {
            return;
        }
        if (uIHandler.isStatusFlag(8192)) {
            uIHandler.setStatusFlag(false, 8192);
        } else {
            uIHandler.setStatusFlag(true, 8192);
        }
        GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_MENU_SHOW_STAR);
        if (gLabel != null) {
            if (uIHandler.isStatusFlag(8192)) {
                gLabel.setText("Đóng");
            } else {
                gLabel.setText(GameText.STR_SEARCH);
            }
            UIHandler.updateDataToMyPlayerBag(uIHandler, GameWorld.myPlayer);
        }
    }

    public static boolean doBagOperateMenu(int i, Item item, UIHandler uIHandler) {
        if (item == null) {
            UIHandler.alertMessage(GameText.STR_NOT_SELECT_ITEM);
            return false;
        }
        if (uIHandler.getType() != 96) {
            return false;
        }
        if (i == 11150) {
            int i2 = item.quantity;
            if (i2 > 1) {
                Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createMailAttachItem(i2));
                if (messageWaitForGameForm == null) {
                    return false;
                }
                i2 = messageWaitForGameForm.getInt();
            }
            Item itemM427clone = item.m427clone();
            item.setVarItemDataTo(itemM427clone);
            itemM427clone.quantity = (short) i2;
            uIHandler.getParent().getUIObject().setItem(itemM427clone);
            uIHandler.getParent().notifyLayerAction(117);
            uIHandler.close();
        } else if (i == 11151) {
            ShopItem.getGoodsProvideInfo(uIHandler, item);
        }
        return false;
    }

    private void processStorageLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Player player;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (player = uIObject.getPlayer()) == null) {
            return;
        }
        if (i == 1) {
            uIHandler.close();
            if (player == GameWorld.myPlayer) {
                player.bag.clearStorageItem();
                player.bag.clearVipStorageItem();
                player.bag.clearHightVipStorageItem();
                return;
            }
            return;
        }
        if (i == 50) {
            Tool.debug("LGQQQ  仓库处理界面   更新UI");
            UIHandler.updateDataToStorageUI(uIHandler, false);
            return;
        }
        short subType = uIHandler.getSubType();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Item item = (Item) actionGWidget.getObj();
        int eventType = actionGWidget.getEventType();
        if (eventType == 38) {
            if (subType == 4 || subType == 0 || subType == 6) {
                doStorageRefreshMenu(uIHandler);
                return;
            } else {
                processEquipTextAction(uIHandler, GameText.getText(82));
                return;
            }
        }
        if (eventType == 11316) {
            if (uIHandler.isStatusFlag(8192)) {
                uIHandler.setStatusFlag(false, 8192);
            } else {
                uIHandler.setStatusFlag(true, 8192);
            }
            UIHandler.updateDataToStorageUI(uIHandler, false);
            return;
        }
        if (eventType == 11371) {
            MoveWarehouse.doChangeMoveWarehouseTypeMenu(uIHandler, actionGWidget);
            return;
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow == null || item == null) {
            return;
        }
        int eventType2 = parentWindow.getEventType();
        if (eventType2 == 34 || eventType2 == 9502) {
            createPlayerEquipPopMenu(uIHandler, item, uIHandler.getSubType(), GameText.getText(116));
            UIHandler.updateItemNameToBagUI(uIHandler, parentWindow.focusWidget);
        }
    }

    public static void doStorageRefreshMenu(UIHandler uIHandler) {
        if (uIHandler == null || GameWorld.myPlayer == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        new Vector();
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        Tool.addChoiceMenu(vector, GameText.STR_REFRESH_BAG, vector2, 38);
        Tool.addChoiceMenu(vector, GameText.STR_REFRESH_STORAGE, vector2, UIHandler.EVENT_ALL_ITEM_REFRESH_VIP_STORAGE);
        Tool.addChoiceMenu(vector, GameText2.STR_REFRESH_MOBILE_WAREHOUSE_STORAGE, vector2, 11196);
        UIHandler.createChoiceMenu2(Tool.getStringArrayByVector(vector), vector2, 120, getUIActionInstance(), (short) 48, uIHandler);
    }

    public static void doStorageRefreshMenuSelect(UIHandler uIHandler, int i) {
        if (uIHandler == null) {
            return;
        }
        if (i == 38) {
            processEquipTextAction(uIHandler, GameText.getText(82));
        } else if (i == 11194) {
            doStorageRefresh(uIHandler);
        } else {
            if (i != 11196) {
                return;
            }
            MoveWarehouse.doStorageRefresh(uIHandler);
        }
    }

    public static boolean doStorageRefresh(UIHandler uIHandler) {
        Player player;
        Message receiveMsg;
        if (uIHandler == null || (player = GameWorld.myPlayer) == null || player.bag == null) {
            return false;
        }
        short subType = uIHandler.getSubType();
        byte b = subType == 4 ? (byte) 2 : (byte) 1;
        if (subType == 6) {
            b = 3;
        }
        Message message = new Message(12026);
        message.putByte(b);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b2 = receiveMsg.getByte();
        if (b2 != 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        player.bag.clearStorageItem();
        if (subType == 4) {
            player.bag.clearVipStorageItem();
        }
        if (subType == 6) {
            player.bag.clearHightVipStorageItem();
        }
        short s = receiveMsg.getShort();
        Tool.debug("GameWorld.doVIPStorageListAction() rs = " + ((int) b2) + " , size ======" + ((int) s) + "\n");
        Vector vector = new Vector();
        for (int i = 0; i < s; i++) {
            vector.addElement(Item.fromBytes(receiveMsg));
        }
        player.bag.initBagItem(vector);
        GameWorld.doGetItemSuit(player.getBagAllEquip());
        UIHandler.updateDataToStorageUI(uIHandler, false);
        return true;
    }

    private void processServerListLayer(UIHandler uIHandler, int i) {
        int eventType;
        if (uIHandler == null) {
            return;
        }
        if (i == 1) {
            GameWorld.changeStage(5);
            return;
        }
        if (i == 35) {
            i = 0;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ALL_SERVER_LIST_WINDOW);
        ServerInfo serverInfo = (gWindowByEventType == null || gWindowByEventType.focusWidget == null) ? null : (ServerInfo) gWindowByEventType.focusWidget.getObj();
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIHandler.EVENT_RECOMMEND_SERVER_WINDOW);
        ServerInfo serverInfo2 = (gWindowByEventType2 == null || gWindowByEventType2.focusWidget == null) ? null : (ServerInfo) gWindowByEventType2.focusWidget.getObj();
        GWindow gWindowByEventType3 = uIHandler.getGWindowByEventType(UIHandler.EVENT_ALL_SERVER_WINDOW);
        ServerInfo serverInfo3 = (gWindowByEventType3 == null || gWindowByEventType3.focusWidget == null) ? null : (ServerInfo) gWindowByEventType3.focusWidget.getObj();
        if (i == 0) {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            } else {
                eventType = actionGWidget.getEventType();
            }
        } else {
            eventType = 0;
        }
        if (eventType == 21403) {
            if (serverInfo.isSingleLineArea()) {
                if (doPlayerListMsg(uIHandler, (ServerInfo) serverInfo.getLineList().elementAt(0), true)) {
                    uIHandler.close();
                    return;
                }
                return;
            } else {
                if (!serverInfo.equal(gWindowByEventType.getObj())) {
                    gWindowByEventType.setObj(serverInfo);
                } else {
                    gWindowByEventType.setObj(null);
                }
                UIHandler.updateDataToServerListUI(uIHandler, false);
                return;
            }
        }
        if (eventType == 21407) {
            if (doPlayerListMsg(uIHandler, serverInfo, true)) {
                uIHandler.close();
                return;
            }
            return;
        }
        if (eventType == 21410) {
            if (doPlayerListMsg(uIHandler, ServerInfo.getLastServerInfo(), true)) {
                uIHandler.close();
                return;
            }
            return;
        }
        if (eventType == 21414) {
            if (serverInfo2.isSingleLineArea()) {
                if (doPlayerListMsg(uIHandler, (ServerInfo) serverInfo2.getLineList().elementAt(0), true)) {
                    uIHandler.close();
                    return;
                }
                return;
            }
            serverInfo2.doSelectLineMenu();
            return;
        }
        if (eventType != 21415) {
            return;
        }
        if (serverInfo3.isSingleLineArea()) {
            if (doPlayerListMsg(uIHandler, (ServerInfo) serverInfo3.getLineList().elementAt(0), true)) {
                uIHandler.close();
                return;
            }
            return;
        }
        serverInfo3.doSelectLineMenu();
    }

    private void processAchieveListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Achieve achieve;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (achieve = uIObject.getAchieve()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ACHIEVE_LIST_WINDOW)) == null) {
            return;
        }
        Achieve achieve2 = (Achieve) gWindowByEventType.focusWidget.getObj();
        if (i == 1) {
            if (uIObject.intValue2 == 1) {
                Achieve.doAchieveManageMsg(achieve);
                UIHandler.updateDataToAchieveManageUI(uIHandler.getParent());
            }
            uIHandler.close();
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        switch (eventType) {
            case UIHandler.EVENT_ACHIEVE_TAB_1 /* 9207 */:
            case UIHandler.EVENT_ACHIEVE_TAB_2 /* 9208 */:
            case UIHandler.EVENT_ACHIEVE_TAB_3 /* 9209 */:
                UIHandler.updateDataToAchieveListUI(uIHandler, null, true);
                break;
            default:
                Achieve.doEventAchieveList(eventType, achieve2, uIHandler);
                break;
        }
    }

    private void processAchieveManageLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Achieve achieve;
        GWindow gWindowByEventType;
        int eventType;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (achieve = uIObject.getAchieve()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ACHIEVE_TYPE_WINDOW)) == null) {
            return;
        }
        if (i == 114) {
            achieve.setNowTitle(GameWorld.myPlayer.getTitle());
            UIHandler.updateDataToAchieveManageUI(uIHandler);
            return;
        }
        if (i == 0) {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            } else {
                eventType = actionGWidget.getEventType();
            }
        } else {
            eventType = -1;
        }
        if (eventType == 9101 || eventType == 9102) {
            achieve.doAchieveChangeTitle(uIHandler);
        } else {
            if (eventType != 9107) {
                return;
            }
            achieve.setBigType(((Integer) gWindowByEventType.focusWidget.getObj()).intValue());
            UIHandler.createAchieveListUI(achieve, uIHandler);
        }
    }

    private void processEscortRobLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ESCORT_ROB_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        Escort escort = (Escort) gWindowByEventType.focusWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        Escort.doEventEscortRobList(eventType, escort);
    }

    private void processNewEscortRobLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(11201)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        NewEscort newEscort = (NewEscort) gWindowByEventType.focusWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        NewEscort.doEventEscortRobList(eventType, newEscort);
    }

    private void processEscortTeamLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        Model model;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ESCORT_TEAM_WINDOW)) == null || gWindowByEventType.focusWidget == null || (model = (Model) gWindowByEventType.focusWidget.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doMenuButton(uIHandler, actionGWidget.getEventType(), model);
    }

    private void processEscortLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Escort escort;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (escort = uIObject.getEscort()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ESCORT_LIST_WINDOW)) == null) {
            return;
        }
        int i2 = gWindowByEventType.focusIndex;
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Escort.doEventEscort(actionGWidget.getEventType(), escort, i2);
    }

    private void processNewEscortLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        NewEscort newEscort;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (newEscort = (NewEscort) uIObject.getEscort()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ESCORT_LIST_WINDOW)) == null) {
            return;
        }
        int i2 = gWindowByEventType.focusIndex;
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        NewEscort.doEventNewEscort(actionGWidget.getEventType(), newEscort, null);
    }

    private void processSettingLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        int i2 = uIObject.intValue1;
        if (i == 1) {
            Player player = uIObject.getPlayer();
            if (player != null && player.getSetting() != i2 && UIHandler.waitForTwiceSureUI(GameText.STR_GAME_SETTING, GameText.STR_GAME_SETTING_ASK, 6) == 10 && MsgHandler.waitForRequest(MsgHandler.createChangeSettingMessgae(i2))) {
                boolean zIsBit = Tool.isBit(268435456, i2);
                boolean zIsSettingBit = player.isSettingBit(268435456);
                boolean zIsBit2 = Tool.isBit(134217728, i2);
                boolean zIsSettingBit2 = player.isSettingBit(134217728);
                player.setSetting(i2);
                GameStore.saveSetting();
                if (zIsBit != zIsSettingBit) {
                    player.refreshPlayerAllSprite();
                }
                UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                if (zIsBit2 != zIsSettingBit2) {
                    if (GameWorld.isGameAccelerateMode()) {
                        GameCanvas.SLEEP_TIME = 1;
                    } else {
                        GameCanvas.SLEEP_TIME = 65;
                    }
                }
            }
            if (player == null && GameStore.getGameSetting() != i2) {
                GameStore.setGameSetting(i2);
                GameStore.saveSystem();
            }
            uIHandler.close();
        }
        if (i == 119) {
            UIHandler.updateDataToSettingUI(uIHandler, false);
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 952) {
            UIHandler.alertMessage(GameText.getText(15), "/cffff00 tăng tốc trò chơi /p\n mở: Trò chơi tiến vào chế độ tăng tốc\n Đóng: Trò chơi thoát chế độ tăng tốc", 20, true);
            return;
        }
        if (eventType == 953) {
            UIHandler.alertMessage(GameText.getText(15), "/cffff00Hiện tên người/p\nĐơn giản:  Hiện tên người chơi mặc định\nChi tiết:  Tên người chơi hiện rõ ràng/cff0000(Ảnh hưởng độ mượt)/p\nĐóng:  Không hiện tên người chơi/c00ff00(Mượt)/p\n/cffff00Bản đồ nhỏ/p\nĐơn giản:  Không hiện quái\nĐóng:  Không hiện bản đồ nhỏ/c00ff00(Mượt)/p\n/cffff00Hiện người chơi/p\nĐơn giản:  Chỉ hiện người chơi quanh mình\nChi tiết:  Hiện toàn bộ/cff0000(Ảnh hưởng độ mượt)/p\n Đóng:  Không hiện người chơi khác/c00ff00(Mượt)/p\n/cffff00Bản đồ/p\nMặc định:  Bản đồ đẹp\nĐơn giản:  Bản đồ đơn giản/c00ff00(Tiết kiệm lưu lượng, game mượt)/p\n Đóng:  Không hiện nguyên tố bản đồ/c00ff00(Tiết kiệm lưu lượng, game mượt)/p\n/cffff00Hình động/p\nMặc định:  NPC phong phú,Hình động quái vật\nĐơn giản:  Hình động bản tiết kiệm/c00ff00(Tiết kiệm lưu lượng, game mượt)/p\n/cffff0Hình nhân vật/p\nMặc định:  Nhiều hình đổi trang bị\nĐơn giản:  Tỉ lệ nhỏ, hình động tác đơn giản/c00ff00(Tiết kiệm bộ nhớ, game mượt)/p\n/cffff00Số người chơi/p\nTất cả:  Tải mọi người chơi bản đồ\n50 hoặc 20 người:  Tải không quá 50 hoặc 20 người trên bản đồ (/c00ff00Tiết kiệm lưu lượng/p, /cff0000Nhưng ảnh hưởng tới tương tác/p)\nNhiều người và cần xã giao, có thể thiết lập <Tất cả>, lúc khác nên thiết lập <50/20> người", 20, true);
        } else if (actionGWidget.getParentWindow().getEventType() == 240) {
            UIHandler.updateDataToSettingUI(uIHandler, true);
        } else {
            uIObject.intValue1 = UIHandler.setSettingIndex(i2, eventType);
            UIHandler.updateDataToSettingUI(uIHandler, false);
        }
    }

    private void processSystemSetLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i == 119) {
            UIHandler.updateDataToSystemSetUI(uIHandler, false, false);
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 8703) {
            processSystemMenu(uIHandler);
        } else {
            doMenuButton(uIHandler, eventType, null);
        }
    }

    private final void processSystemMenu(UIHandler uIHandler) {
        int[] iArr;
        uIHandler.notifyLayerAction(1);
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_SETTING_SYSTEM_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null || (iArr = (int[]) gWindowByEventType.getObj()) == null) {
            return;
        }
        doMenuButton(uIHandler, iArr[gWindowByEventType.focusIndex], null);
        uIHandler.close();
    }

    private void processPhotoAlbumsListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_PHOTO_ALBUMS_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        Model model = (Model) gWindowByEventType.focusWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        doPhotoAlbumsListEvent(uIHandler, eventType, model);
    }

    public static void doPhotoAlbumsListEvent(UIHandler uIHandler, int i, Model model) {
        if (uIHandler == null) {
            return;
        }
        if (i != 8402) {
            switch (i) {
                case UIHandler.EVENT_PHOTO_ALBUMS_ENTER /* 8405 */:
                    doMenuButton(uIHandler, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW, model);
                    break;
                case UIHandler.EVENT_PHOTO_ALBUMS_SEARCH /* 8406 */:
                    Photo.doSearchAlbumsListMenu(uIHandler.getUIObject(), uIHandler);
                    break;
                case UIHandler.EVENT_PHOTO_TAB_POPULARITY /* 8407 */:
                case UIHandler.EVENT_PHOTO_TAB_CURRENT /* 8408 */:
                case UIHandler.EVENT_PHOTO_TAB_NEWEST /* 8409 */:
                    Photo.doChangePhotoAlbumList(uIHandler, i);
                    break;
            }
            return;
        }
        ListPlayer.doShowPlayerMenu(uIHandler, model, 13);
    }

    private void processPhotoCommentListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        if (i == 115) {
            uIObject.doRequestPageUpdate();
            if (uIHandler.getParent() != null) {
                uIHandler.getParent().notifyLayerAction(i);
                return;
            }
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_PHOTO_COMMENT_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        Model model = (Model) gWindowByEventType.focusWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        if (eventType != 8302 && eventType != 11300) {
            Photo.doMenuButton(uIHandler, eventType, uIObject.getPhoto(), uIObject.getModel());
        } else if (model != null) {
            if (eventType == 8302) {
                UIHandler.alertMessage(Utilities.manageString("Bình luận của %U ", model.getName()), model.getInfo());
            } else {
                Photo.doMenuPhotoSay(model, uIObject.getPhoto(), uIHandler);
            }
        }
    }

    private void processPhotoListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Model model;
        GWidget gWidget;
        Photo photo;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (model = uIObject.getModel()) == null) {
            return;
        }
        if (i == 115) {
            UIHandler.updateDataToPhotoListUI(uIHandler, false);
            return;
        }
        if (i == 50) {
            UIHandler.updateDataToPhotoListUI(uIHandler, true);
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_PHOTO_LIST_WINDOW);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || (photo = (Photo) gWidget.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        if (actionGWidget == gWidget) {
            if (Photo.doViewPhoto(photo)) {
                UIHandler.updateDataToPhotoListUI(uIHandler, false);
                return;
            }
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 8608) {
            gWindowByEventType.focusIndex = gWindowByEventType.focusIndex < gWindowByEventType.getChildNum() - 1 ? gWindowByEventType.focusIndex + 1 : 0;
            gWindowByEventType.setFocus(gWindowByEventType.focusIndex);
            if (Photo.doViewPhoto((Photo) gWindowByEventType.focusWidget.getObj())) {
                UIHandler.updateDataToPhotoListUI(uIHandler, false);
                return;
            }
            return;
        }
        Photo.doMenuButton(uIHandler, eventType, uIObject.getPhoto(), model);
    }

    private void processPhotoViewLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (uIObject == null) {
            return;
        }
        Photo photo = uIObject.getPhoto();
        Model model = uIObject.getModel();
        if (uIHandler.getGWindowByEventType(8502) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 11222) {
            uIHandler.close();
            doMenuButton(uIHandler, eventType, model);
        } else {
            if (eventType == 11308) {
                try {
                    GameCanvas.g = GameWorld.gameMap.m_bbGraphics;
                    UIHandler.drawAll(GameCanvas.g);
                    GameWorld.gameMap.setTag((byte) 2, true);
                    com.lori.common.Tool.dotakeScreenShot(GameWorld.gameMap.m_bbImage, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (Photo.doMenuButton(uIHandler, eventType, photo, model)) {
                uIHandler.close();
            }
        }
    }

    private void processMonsterListLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        int eventType;
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (uIObject == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_MONSTER_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        ListPlayer listPlayer = (ListPlayer) gWindowByEventType.focusWidget.getObj();
        if (i == 0) {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            }
            eventType = actionGWidget.getEventType();
            if (uIObject.doUpAndDownPageEvent(eventType)) {
                return;
            }
        } else {
            eventType = -1;
        }
        if (eventType == 8202) {
            ListPlayer.doMonsterBookDetailMsg(listPlayer);
            UIHandler.updateDataToMonsterListUI(uIHandler);
        } else {
            if (eventType != 8205) {
                return;
            }
            uIObject.intValue1 = uIObject.intValue1 == 1 ? 2 : 1;
            uIObject.doResetPageData();
        }
    }

    private void processActivityListLayer(UIHandler uIHandler, int i) {
        GWidget gWidget;
        Object obj;
        Object[] objArrDoViewGameHelp;
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (uIObject == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ACTIVITY_LIST_WINDOW);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || (obj = gWidget.getObj()) == null || i != 0) {
            return;
        }
        if (subType == 0) {
            ActivityData activityData = (ActivityData) obj;
            Vector vector = new Vector();
            if (activityData.isHasMap()) {
                vector.addElement(GameText.getText(GameText.TI_INTO_ACTIVITY_MAP));
            }
            vector.addElement(GameText.getText(4));
            UIHandler.createAreaMessageWin(activityData.detailInfo, Tool.getStringArrayByVector(vector), obj, this, (byte) 7, uIHandler);
            return;
        }
        if (subType == 1) {
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue == -1) {
                    uIHandler.close();
                }
                objArrDoViewGameHelp = InfoData.doBrowseGameHelpList(iIntValue);
            } else if (obj instanceof InfoData) {
                objArrDoViewGameHelp = ((InfoData) obj).doViewGameHelp();
                if (objArrDoViewGameHelp == null) {
                    return;
                }
            } else {
                objArrDoViewGameHelp = null;
            }
            Vector vector2 = (Vector) objArrDoViewGameHelp[0];
            uIObject.intValue1 = ((Integer) objArrDoViewGameHelp[1]).intValue();
            uIObject.object = objArrDoViewGameHelp[2];
            UIHandler.updateDataToActivityListUI(uIHandler, vector2);
        }
    }

    private void processSkillShopLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GLinePanel gLinePanel;
        Skill skill;
        Player player;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        if (i == 109) {
            Tool.debug("捕捉技能商店更新页面");
            UIHandler.updateDataToSkillShopUI(uIHandler, false);
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_SKILL_SHOP_LIST_WINDOW);
        if (gWindowByEventType == null || (gLinePanel = (GLinePanel) gWindowByEventType.focusWidget) == null || (skill = (Skill) gLinePanel.getObj()) == null || (player = uIObject.getPlayer()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 3610) {
            KeyUIAction.gotoSkillShopMenu(uIHandler, player, skill, true);
        }
        MessageFrame messageFrame = (MessageFrame) uIHandler.getFrameContainer().getJavaTopDraw(0);
        if (messageFrame == null) {
            return;
        }
        messageFrame.setDrawCount(0);
        if (eventType == 3605 || eventType == 3615) {
            boolean z = gLinePanel.getAbsY() < GameCanvas.SCREEN_HALF_HEIGHT;
            String desc = skill.getDesc(true, messageFrame.getMaxW());
            messageFrame.doUpdate(desc, GameCanvas.SCREEN_HALF_WIDTH + 30, gLinePanel.getAbsY() + (z ? gLinePanel.getH() : 0), z, 2);
            messageFrame.setDrawCount(MessageFrame.getTimeByStr(desc));
        }
    }

    private void processRelationListLayer(UIHandler uIHandler, int i) {
        String text;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (uIObject == null) {
            return;
        }
        if (i == 141) {
            uIObject.getPageData();
            return;
        }
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(240);
        if (gWindowByEventType2 == null || (text = ((GLabel) gWindowByEventType2.focusWidget).getText()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(6001)) == null) {
            return;
        }
        Model model = (Model) gWindowByEventType.focusWidget.getObj();
        boolean zEquals = text.equals(GameText.getText(GameText.TI_TEMP_TALK));
        if (i == 120) {
            if (model == null || zEquals) {
                return;
            }
            model.setTabStatus(true, 64);
            uIObject.doRequestPageUpdate();
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        int eventType2 = actionGWidget.getParentWindow() != null ? actionGWidget.getParentWindow().getEventType() : 0;
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        if (eventType == 905) {
            gWindowByEventType2.doLRLeft(true);
            UIHandler.updateDataToRelationListUI(uIHandler);
            return;
        }
        if (eventType == 906) {
            gWindowByEventType2.doLRRight(true);
            UIHandler.updateDataToRelationListUI(uIHandler);
            return;
        }
        if (eventType2 == 240) {
            UIHandler.updateDataToRelationListUI(uIHandler);
            return;
        }
        if (eventType == 6008) {
            if (text.equals(GameText2.STR_CLOSE_FRIEND)) {
                UIHandler.alertMessage(GameText.getText(15), GameText2.CLOSE_FRIEND_EXPLAIN, 20, true);
                return;
            } else {
                if (text.equals(GameText2.STR_TUTOR)) {
                    UIHandler.alertMessage(GameText.getText(15), GameText2.TUTOR_EXPLAIN, 20, true);
                    return;
                }
                return;
            }
        }
        if (eventType == 6005) {
            GameWorld.doAddFriend(uIHandler);
            return;
        }
        if (model == null) {
            return;
        }
        if (eventType == 6003) {
            if (!model.isStatusBit(1) && !zEquals) {
                UIHandler.alertMessage(GameText.STR_NO_ONLINE_SEE_PLAYER);
                return;
            }
            ListPlayer listPlayer = new ListPlayer();
            if (ListPlayer.doSeePlayerMsg(model, listPlayer)) {
                UIHandler.createSeePlayerUI(listPlayer, ListPlayer.getUIIntoType(uIHandler));
                return;
            }
            return;
        }
        if (eventType == 6004) {
            doMenuButton(uIHandler, UIHandler.EVENT_ALL_MENU_CHAT, model);
            return;
        }
        if (eventType2 == 6001) {
            if (subType == 0) {
                ListPlayer.doShowPlayerMenu(uIHandler, model, ListPlayer.getUIIntoType(uIHandler));
                return;
            }
            if (subType == 1) {
                uIHandler.close();
                UIHandler parent = uIHandler.getParent();
                if (parent == null || parent.getObj() == null) {
                    return;
                }
                Mail mail = parent.getUIObject().getMail();
                mail.setToName(model.getClientUid(false));
                mail.sendType = (byte) 3;
                UIHandler.updateDataToMailSendUI(parent);
            }
        }
    }

    private void processSeePlayerLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(30);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        Item item = (Item) gWindowByEventType.focusWidget.getObj();
        Player player = (Player) uIHandler.getObj();
        if (player == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        if (actionGWidget.getEventType() == 11316) {
            if (uIHandler.isStatusFlag(8192)) {
                uIHandler.setStatusFlag(false, 8192);
            } else {
                uIHandler.setStatusFlag(true, 8192);
            }
            UIHandler.updateDataToSeePlayerEquipItemUI(uIHandler);
        }
        if (actionGWidget.getEventType() >= 0 && actionGWidget.getEventType() < 30) {
            if (item != null && item.isPetType()) {
                ListPlayer.doSeePlayerPet(player, item, uIHandler);
                return;
            } else {
                UIHandler.updateDataToSeePlayerUI(uIHandler);
                return;
            }
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow != null && parentWindow.getEventType() == 7210) {
            doMenuButton(uIHandler, ((Integer) parentWindow.focusWidget.getObj()).intValue(), (Player) uIHandler.getObj());
        }
    }

    private void processNearPlayerLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (i == 116) {
            UIHandler.updateDataToNearPlayerUI(uIHandler);
            return;
        }
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_NEAR_LIST_WINDOW)) == null) {
            return;
        }
        Model model = (Model) gWindowByEventType.getJavaChild(gWindowByEventType.focusIndex).getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        if (eventType == 7301) {
            String text = ((GLabel) actionGWidget).getText();
            if (text.equals(GameText.getText(19))) {
                doMenuButton(uIHandler, UIHandler.EVENT_ALL_DEL_TEAM, GameWorld.myPlayer);
                return;
            } else if (text.equals(GameText.getText(17))) {
                doMenuButton(uIHandler, UIHandler.EVENT_ALL_LEAVE_TEAM, GameWorld.myPlayer);
                return;
            } else {
                addUIByNearChoiceSelect(uIHandler);
                return;
            }
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow == null) {
            return;
        }
        int eventType2 = parentWindow.getEventType();
        if (eventType2 == 240) {
            UIHandler.updateDataToNearPlayerUI(uIHandler);
            return;
        }
        if (eventType2 != 7302) {
            if (eventType2 == 30008) {
                doMenuButton(uIHandler, eventType, model);
            }
        } else {
            if (eventType == 7304) {
                ListPlayer listPlayer = new ListPlayer();
                if (ListPlayer.doSeePlayerMsg(model, listPlayer)) {
                    UIHandler.createSeePlayerUI(listPlayer, 0);
                    return;
                }
                return;
            }
            UIHandler.updateDataToNearPlayerSprite(model, uIHandler);
            ListPlayer.doShowPlayerMenu(uIHandler, model, 0);
        }
    }

    private void addUIByNearChoiceSelect(UIHandler uIHandler) {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        for (int i = 0; i < Define.NEARSTR.length; i++) {
            vector.addElement(new Integer(i));
            if (i == 0) {
                vector2.addElement("Tất cả");
            } else {
                vector2.addElement(Define.getNearStr(i));
            }
        }
        UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector2), vector, -1, this, (short) 15, uIHandler);
    }

    private void processGoodsLayer(UIHandler uIHandler, int i) {
        GWidget gWidget;
        String text;
        if (uIHandler == null) {
            return;
        }
        boolean zIsStatusFlag = uIHandler.isStatusFlag(1024);
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (uIObject == null) {
            return;
        }
        if (i == 113) {
            uIObject.doRequestPageUpdate();
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(240);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || (text = ((GLabel) gWidget).getText()) == null) {
            return;
        }
        if (i != 0) {
            if (i == 19) {
                processShopItemLayer(uIHandler, i);
                return;
            } else if (i == 17) {
                processPlayerEquipLayer(uIHandler, i);
                return;
            } else {
                if (i == 16) {
                    processGoodsSearchName(uIHandler);
                    return;
                }
                return;
            }
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType != 902 && eventType != 903) {
            if (eventType != 4222) {
                if (eventType == 6805) {
                    KeyUIAction.gotoGoodNewSelectGrade(uIHandler, actionGWidget);
                    return;
                }
                if (eventType == 6807) {
                    KeyUIAction.gotoGoodNewSelectLevel(uIHandler, actionGWidget);
                    return;
                }
                if (eventType != 15005) {
                    if (eventType != 6802) {
                        if (eventType != 6803) {
                            switch (eventType) {
                            }
                            return;
                        } else {
                            processGoodsInitPage(uIHandler, text);
                            return;
                        }
                    }
                    KeyUIAction.gotoGoodSelectName(uIHandler);
                    return;
                }
                KeyUIAction.gotoGoodNewSelectType(uIHandler, actionGWidget);
                return;
            }
            processShopItemLayer(uIHandler, i);
            return;
        }
        if (zIsStatusFlag && text.equals(GameText.getText(62))) {
            uIObject.doUpAndDownPageEvent(eventType);
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow != null) {
            int eventType2 = parentWindow.getEventType();
            if (eventType2 == 240) {
                Vector vector = new Vector();
                String text2 = ((GLabel) parentWindow.focusWidget).getText();
                if (text2.equals(GameText.getText(113))) {
                    vector = ShopItem.doGoodsSellListMsg();
                } else if (text2.equals(GameText.getText(115))) {
                    vector = ShopItem.doGoodsPurchaseMyListMsg();
                } else if (text2.equals(GameText.getText(62))) {
                    uIObject.intValue2 = 62;
                }
                if (vector == null) {
                    return;
                }
                GameWorld.shopList = vector;
                UIHandler.updateDataToGoodsUI(uIHandler, true);
                return;
            }
            if (eventType2 == 6801) {
                processGoodsInitPage(uIHandler, text);
                return;
            }
            if (eventType2 == 6818) {
                uIObject.setItem(null);
                processGoodsInitPage(uIHandler, text);
                return;
            } else if (eventType2 == 6825) {
                UIHandler.updateDataToGoodsPurchase(uIHandler, false);
                return;
            } else if (eventType2 == 6826) {
                processGoodsPurchaseMenu(uIHandler);
                return;
            }
        }
        GLinePanel gLinePanel = (GLinePanel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_LIST);
        GLinePanel gLinePanel2 = (GLinePanel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_PURCHASE_LIST_BIG_PANEL);
        if (uIHandler.getFrameContainer().children.contains(gLinePanel) || uIHandler.getFrameContainer().children.contains(gLinePanel2)) {
            processShopItemLayer(uIHandler, i);
        } else if (uIHandler.getFrameContainer().children.contains((GLinePanel) uIHandler.getGWidgetByEventType(44))) {
            processPlayerEquipLayer(uIHandler, i);
        }
    }

    public static void processGoodsSearchName(UIHandler uIHandler) {
        Message inputMsg = GameForm.getInputMsg(17);
        if (inputMsg == null) {
            return;
        }
        String string = inputMsg.getString();
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_FIND_NAME);
        if (gWidgetByEventType != null) {
            gWidgetByEventType.setObj(string);
        }
        GWidget gWidgetByEventType2 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_NEW_SHOPITEM_SEARCH_NAME);
        if (gWidgetByEventType2 != null) {
            gWidgetByEventType2.setObj(string);
        }
        if (uIHandler.getType() == 68 || uIHandler.getType() == 207) {
            UIHandler.updateDataToGoodsBuy(uIHandler, false, uIHandler.isStatusFlag(1024));
        } else if (uIHandler.getType() == 150) {
            UIHandler.updateDataToKeyGoodSearchUI(uIHandler);
        } else if (uIHandler.getType() == 151) {
            UIHandler.updateDataToKeyGoodNewSearchUI(uIHandler);
        }
    }

    public static void processGoodsPurchaseMenu(UIHandler uIHandler) {
        GLabel gLabel;
        String text;
        GWindow gWindowByEventType;
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIHandler.EVENT_GOODS_PURCHASE_MYLIST_MENU_WINDOW);
        if (gWindowByEventType2 == null || (gLabel = (GLabel) gWindowByEventType2.focusWidget) == null || (text = gLabel.getText()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_GOODS_PURCHASE_MYLIST_WINDOW)) == null) {
            return;
        }
        ShopItem shopItem = (ShopItem) gWindowByEventType.focusWidget.getObj();
        if (shopItem == null) {
            UIHandler.alertMessage(GameText.STR_SHOPITEM_NO_SELETE_ITEM);
            return;
        }
        if (text.equals(GameText.getText(123))) {
            if (ShopItem.doGoodsPurchaseGetMsg(shopItem)) {
                UIHandler.updateDataToGoodsUI(uIHandler, false);
            }
        } else if (text.equals(GameText.getText(124)) && ShopItem.doGoodsPurchaseCancelMsg(shopItem)) {
            UIHandler.updateDataToGoodsUI(uIHandler, false);
        }
    }

    public static void processGoodsInitPage(UIHandler uIHandler, String str) {
        UIObject uIObject;
        UIHandler uIHandlerCreateUIFromXML;
        GLabel gLabel;
        if (uIHandler == null || str == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        boolean zIsStatusFlag = uIHandler.isStatusFlag(1024);
        if (str.equals(GameText.getText(115))) {
            uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(71);
        } else {
            uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(69);
        }
        if (zIsStatusFlag && uIHandlerCreateUIFromXML.getType() == 69 && (gLabel = (GLabel) uIHandlerCreateUIFromXML.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_LIST_BACK)) != null) {
            gLabel.setText(GameText.getText(168));
        }
        Enumeration enumerationKeys = uIHandlerCreateUIFromXML.getVMGWidgets().keys();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            if (num.intValue() != 240) {
                uIHandler.addEventGWidget((GWidget) uIHandlerCreateUIFromXML.getVMGWidgets().get(num));
            }
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_SHOPITEM_SHOW_ITEM_PANEL);
        if (zIsStatusFlag && str.equals(GameText.getText(62))) {
            gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_NEW_SHOPITEM_SHOW_ITEM_PANEL);
        }
        if (gWindowByEventType == null) {
            return;
        }
        uIObject.setPageDisplayNum(gWindowByEventType.getChildNum());
        if (str.equals(GameText.getText(62))) {
            uIObject.object = ShopItem.getGoodsFindDataByUI(uIHandler, uIHandler.isStatusFlag(1024));
            uIObject.intValue2 = 62;
            uIObject.setPageClientData(false);
            uIObject.setPageRequestUpdate(false);
        } else if (str.equals(GameText.getText(114))) {
            GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIHandler.EVENT_GOODS_PURCHASE_TYPE_WINDOW);
            if (gWindowByEventType2 == null) {
                return;
            }
            uIObject.intValue1 = ((Byte) gWindowByEventType2.focusWidget.getObj()).byteValue();
            uIObject.intValue2 = 114;
            GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_NEW_PUBLISH_TYPE);
            if (gLabel2 != null && gLabel2.getObj() == null) {
                gLabel2.setText(Define.getPurchaseTypeText(uIObject.intValue1));
            }
            uIObject.setPageClientData(false);
            uIObject.setPageRequestUpdate(false);
        } else if (str.equals(GameText.getText(115))) {
            GWindow gWindowByEventType3 = uIHandler.getGWindowByEventType(UIHandler.EVENT_GOODS_PURCHASE_TYPE_WINDOW);
            if (gWindowByEventType3 == null) {
                return;
            }
            byte bByteValue = ((Byte) gWindowByEventType3.focusWidget.getObj()).byteValue();
            GLabel gLabel3 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_NEW_PURCHASE_TYPE);
            if (gLabel3 != null) {
                if (gLabel3.getObj() != null) {
                    bByteValue = ((Byte) gLabel3.getObj()).byteValue();
                    gLabel3.setText(Define.getPurchaseTypeText(((Byte) gLabel3.getObj()).byteValue()));
                } else {
                    gLabel3.setText(Define.getPurchaseTypeText(bByteValue));
                }
            }
            uIObject.setPageObjList((Vector) ShopItem.doGoodsPurchaseTypeListMsg(bByteValue)[0]);
            uIObject.setPageClientData(true);
            uIObject.setPageRequestUpdate(false);
        }
        uIObject.doResetPageData();
        if (str.equals(GameText.getText(115))) {
            UIHandler.delAndAddGWidgetToGoods(uIHandler, GameText.getText(120));
        } else {
            UIHandler.delAndAddGWidgetToGoods(uIHandler, GameText.getText(119));
        }
    }

    private void processChatMsgChannelLayer(UIHandler uIHandler, int i) {
        Player player;
        GWindow gWindowByEventType;
        if (uIHandler == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                MsgHandler.addSyncMessage(MsgHandler.createChangeSettingMessgae(player.getSetting()));
                uIHandler.close();
                return;
            }
            return;
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null || actionGWidget.getEventType() != 4 || (gWindowByEventType = uIHandler.getGWindowByEventType(1)) == null) {
            return;
        }
        GLabel gLabel = (GLabel) actionGWidget;
        gLabel.setFocus(true ^ gLabel.isFocus());
        int i2 = GameText.SELECT_CHANNEL2[gWindowByEventType.focusIndex];
        if (player.isSettingBit(i2)) {
            player.clearSettingBit(i2);
        } else {
            player.setSettingBit(i2);
        }
        UIHandler.updateDataToChatMsgChannelUI(uIHandler, player);
    }

    private void processChatMsgLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(5)) == null) {
            return;
        }
        UIObject uIObject = uIHandler.getUIObject();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 2) {
            doMenuButton(UIHandler.EVENT_ALL_MENU_RELATION);
            return;
        }
        if (eventType == 3) {
            doMenuButton(UIHandler.EVENT_ALL_MENU_CHAT_SET);
            return;
        }
        if (eventType == 4) {
            doMenuButton(uIHandler, UIHandler.EVENT_ALL_MENU_CHAT_SAME_CHANNEL);
            return;
        }
        if (eventType == 8) {
            ChatMsg chatMsg = (ChatMsg) actionGWidget.getObj();
            if (chatMsg == null) {
                return;
            }
            if (uIObject != null) {
                uIObject.setChatMsg(chatMsg);
            }
            Model model = new Model(chatMsg.getSenderId(), chatMsg.getName());
            model.setRemark(chatMsg.getRemark());
            ListPlayer.doShowPlayerMenu(uIHandler, model, 1, chatMsg.getText());
            return;
        }
        if (eventType == 9) {
            UIHandler.updateDataToChatMsgUI(uIHandler, -1);
            return;
        }
        if (eventType == 905) {
            gWindowByEventType.doLRLeft(true);
            UIHandler.updateDataToChatMsgUI(uIHandler, -1);
        } else {
            if (eventType != 906) {
                return;
            }
            gWindowByEventType.doLRRight(true);
            UIHandler.updateDataToChatMsgUI(uIHandler, -1);
        }
    }

    private void processMercenaryListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_MERCENARY_LIST_WONDOW)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (i == 112) {
            uIObject.removePageObj(obj);
            return;
        }
        if (i == 107) {
            uIObject.doRequestPageUpdate();
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow != null && parentWindow.getEventType() == 240) {
            UIHandler.updateDataToMercenaryListUI(uIHandler);
        } else if (actionGWidget instanceof GLabel) {
            doMerPetMenuButton(obj, uIHandler, eventType);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c0  */
    public static boolean doMerPetMenuButton(Object obj, UIHandler uIHandler, int i) {
        MyPet myPet;
        Mercenary mercenary;
        String str;
        String strManageString;
        String strManageString2;
        boolean zDoGetPetSealDetails;
        boolean zDoDelEquipAction = false;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Mercenary) {
            mercenary = (Mercenary) obj;
            myPet = null;
        } else if (obj instanceof MyPet) {
            myPet = (MyPet) obj;
            mercenary = null;
        } else {
            myPet = null;
            mercenary = null;
        }
        if (i == 998) {
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(1);
            }
        } else if (i == 11329) {
            UIHandler.alertMessage(myPet.petraidersinfo);
        } else if (i == 11327) {
            PetComposite.doPetCompositeImmediately(uIHandler, myPet);
        } else {
            if (i != 11328) {
                if (i == 11131) {
                    if (mercenary != null) {
                        zDoGetPetSealDetails = Mercenary.doMercenarySetStatus(mercenary, (byte) 2);
                    } else if (myPet != null) {
                        zDoGetPetSealDetails = GameWorld.doEquipAction(GameWorld.myPlayer, myPet.petItem, 1, myPet, uIHandler);
                    }
                } else if (i == 11132) {
                    if (mercenary != null) {
                        zDoGetPetSealDetails = Mercenary.doMercenarySetStatus(mercenary, (byte) 1);
                    } else if (myPet != null) {
                        zDoGetPetSealDetails = GameWorld.doUnEquipAction(GameWorld.myPlayer, myPet.petItem, myPet, uIHandler);
                    }
                } else if (i == 11133) {
                    if (mercenary != null) {
                        if (Mercenary.doMercenaryInfoMsg(mercenary, GameWorld.getPlayerID(), uIHandler.getSubType() == 0)) {
                            UIHandler.createMercenaryInfoUI(mercenary, uIHandler.getSubType(), uIHandler);
                            return true;
                        }
                    } else if (myPet != null) {
                        UIObject uIObject = uIHandler.getUIObject();
                        Player player = uIObject != null ? uIObject.getPlayer() : null;
                        if (player != null && player != GameWorld.myPlayer) {
                            ListPlayer.doSeeSellActorInfo(player, (byte) 5, myPet);
                            return true;
                        }
                        if (MyPet.doPetSeeMsg(myPet)) {
                            UIHandler.createPetInfoUI(myPet, uIHandler);
                            return true;
                        }
                    }
                } else if (i == 11136) {
                    if (mercenary != null) {
                        zDoDelEquipAction = Mercenary.doMercenaryBuyMsg(mercenary, uIHandler);
                    }
                } else if (i == 11134) {
                    if (mercenary != null) {
                        zDoDelEquipAction = Mercenary.doMercenaryDelMsg(mercenary);
                    } else if (myPet != null) {
                        zDoDelEquipAction = GameWorld.doDelEquipAction(GameWorld.myPlayer, myPet.petItem);
                    }
                } else if (i == 11135) {
                    if (myPet != null) {
                        UIHandler.createWorldItemListUI(GameWorld.myPlayer, (byte) 1, myPet.petItem, myPet, uIHandler);
                    }
                } else if (i == 11137) {
                    if (myPet != null) {
                        UIHandler.createWorldItemListUI(GameWorld.myPlayer, (byte) 2, myPet.petItem, myPet, uIHandler);
                    }
                } else if (i == 11138) {
                    if (myPet != null) {
                        UIHandler.createWorldItemListUI(GameWorld.myPlayer, (byte) 3, myPet.petItem, myPet, uIHandler);
                    }
                } else if (i == 11139) {
                    if (myPet != null) {
                        UIHandler.createWorldItemListUI(GameWorld.myPlayer, (byte) 4, myPet.petItem, myPet, uIHandler);
                    }
                } else if (i == 11130) {
                    if (myPet != null) {
                        zDoGetPetSealDetails = MyPet.doPetChangeNameMsg(myPet, uIHandler);
                    }
                } else if (i == 11365) {
                    if (myPet != null) {
                        zDoGetPetSealDetails = MyPet.doGetPetSealDetails(myPet, uIHandler);
                    }
                } else if (i == 11263 && myPet != null) {
                    if (!GameWorld.isQQVip) {
                        str = "VIP";
                    } else {
                        str = GameText.STR_QQ_DIAMOND;
                    }
                    if (myPet.getVipLevel() > 0) {
                        if (myPet.getVipLevel() > 1) {
                            strManageString2 = Utilities.manageString(GameText.getText(177), ((int) myPet.getVipLevel()) + "");
                        } else {
                            strManageString2 = "";
                        }
                        strManageString = Utilities.manageString(GameText.STR_PET_SET_FIGHT_NEED_INFO, str + strManageString2);
                    } else {
                        strManageString = "";
                    }
                    UIHandler.alertMessage("Chi tiết trân thú", Utilities.manageString(GameText.STR_PET_EXPLAIN_INFO, new String[]{strManageString, ((int) myPet.cp) + "", ((int) myPet.growLevel) + ""}));
                }
                if (zDoDelEquipAction) {
                    ((Model) obj).setTabStatus(true, 64);
                    if (uIHandler != null) {
                        uIHandler.notifyLayerAction(112);
                    }
                }
                if (zDoGetPetSealDetails && uIHandler != null) {
                    uIHandler.notifyLayerAction(107);
                }
                return zDoGetPetSealDetails;
            }
            UIHandler.createPetCompositeDataUI(myPet);
        }
        zDoGetPetSealDetails = zDoDelEquipAction;
        if (zDoDelEquipAction) {
            ((Model) obj).setTabStatus(true, 64);
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(112);
            }
        }
        if (zDoGetPetSealDetails) {
            uIHandler.notifyLayerAction(107);
        }
        return zDoGetPetSealDetails;
    }

    private void processServiceMailReceLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Mail mail;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (mail = uIObject.getMail()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Mail.doMenuButton(uIHandler, mail, actionGWidget.getEventType());
    }

    private void processMailReceLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Mail mail;
        GWidget actionGWidget;
        GLabel gLabel;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (mail = uIObject.getMail()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 5502) {
            Mail.doMenuButton(uIHandler, mail, UIHandler.EVENT_ALL_MAIL_PICK);
        } else if (eventType == 5508) {
            GLinePanel gLinePanel = (GLinePanel) actionGWidget.getParent();
            if (gLinePanel == null || gLinePanel.getObj() == null) {
                return;
            } else {
                Mail.doMenuButton(uIHandler, mail, (Item) gLinePanel.getObj(), UIHandler.EVENT_NOTE);
            }
        } else if (eventType == 11082) {
            Mail.doMenuButton(uIHandler, mail, UIHandler.EVENT_ALL_MAIL_REGAIN);
        } else if (eventType == 11298) {
            Mail.doMenuButton(uIHandler, mail, UIHandler.EVENT_ALL_MENU_RECMAIL_REPORT);
        }
        GContainer parent = actionGWidget.getParent();
        if (parent == null || !(parent instanceof GWindow) || parent.getEventType() != 5511 || (gLabel = (GLabel) ((GWindow) parent).focusWidget) == null) {
            return;
        }
        Mail.doMenuButton(uIHandler, mail, ((Integer) gLabel.getObj()).intValue());
    }

    private void processMailSendLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Mail mail;
        GWidget actionGWidget;
        boolean attachItem;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (mail = uIObject.getMail()) == null) {
            return;
        }
        if (i == 1 || i == 14) {
            PlayerBag.clearBagAllItemStatus(GameWorld.myPlayer, 1);
            uIHandler.close();
            return;
        }
        if (i != 117) {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            doMailSendMenu(actionGWidget.getEventType(), mail, uIHandler);
            return;
        }
        Item item = uIObject.getItem();
        if (item == null) {
            return;
        }
        uIObject.setItem(null);
        int iIsSameAttachItem = mail.isSameAttachItem(item);
        if (iIsSameAttachItem >= 0) {
            mail.setAttachItem(item, iIsSameAttachItem);
            UIHandler.updateDataToMailSendUI(uIHandler);
            return;
        }
        if (uIHandler.getActionGWidget().getEventType() == 15) {
            attachItem = mail.addAttachItem(item);
        } else {
            attachItem = mail.setAttachItem(item, uIHandler.getGWindowByEventType(1).getFocusIndex());
        }
        if (attachItem) {
            UIHandler.updateDataToMailSendUI(uIHandler);
        }
    }

    public static boolean doMailSendMenu(int i, Mail mail, UIHandler uIHandler) {
        Message messageWaitForGameForm;
        Message messageWaitForGameForm2;
        if (mail == null) {
            return false;
        }
        switch (i) {
            case 2:
            case 3:
                if (!SafeLock.doSafeLockVerify() || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createSendMailReqMoney(mail.reqMoney1, mail.reqMoney3))) == null) {
                    return false;
                }
                mail.reqMoney1 = messageWaitForGameForm.getInt();
                mail.reqMoney3 = messageWaitForGameForm.getInt();
                UIHandler.updateDataToMailSendUI(uIHandler);
                return true;
            case 4:
                UIHandler.createRelationListUI((byte) 1, uIHandler);
                return true;
            case 5:
                Message messageWaitForGameForm3 = GameForm.waitForGameForm(GameForm.createSendMailName(mail.getToName(), mail.sendType));
                if (messageWaitForGameForm3 == null) {
                    return false;
                }
                mail.setToName(messageWaitForGameForm3.getString());
                mail.sendType = (byte) messageWaitForGameForm3.getInt();
                UIHandler.updateDataToMailSendUI(uIHandler);
                return true;
            case 6:
                mail.setToName("");
                UIHandler.updateDataToMailSendUI(uIHandler);
                return true;
            case 7:
            case 8:
                if (!SafeLock.doSafeLockVerify() || (messageWaitForGameForm2 = GameForm.waitForGameForm(GameForm.createSendMailMoney(mail.money1, mail.money3))) == null) {
                    return false;
                }
                mail.money1 = messageWaitForGameForm2.getInt();
                mail.money3 = messageWaitForGameForm2.getInt();
                UIHandler.updateDataToMailSendUI(uIHandler);
                return true;
            case 9:
                Message messageWaitForGameForm4 = GameForm.waitForGameForm(GameForm.createSendMailContent(mail.getContent()));
                if (messageWaitForGameForm4 == null) {
                    return false;
                }
                mail.setContent(messageWaitForGameForm4.getString());
                UIHandler.updateDataToMailSendUI(uIHandler);
                return true;
            case 10:
                Mail.doMenuButton(uIHandler, mail, UIHandler.EVENT_ALL_MAIL_SEND);
                return true;
            case 11:
            case 15:
                return UIHandler.createBagOperateUI((byte) 0, uIHandler, mail.attachItem) != null;
            case 12:
            case 13:
            default:
                return false;
            case 14:
                int iIsSameAttachItem = mail.isSameAttachItem((Item) uIHandler.getGWindowByEventType(1).focusWidget.getObj());
                if (iIsSameAttachItem >= 0) {
                    mail.setAttachItem(null, iIsSameAttachItem);
                    UIHandler.updateDataToMailSendUI(uIHandler);
                }
                return true;
        }
    }

    public static void doMailListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Mail mail = uIObject.getMail();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(2);
        if (gWindowByEventType == null) {
            return;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (i != 10) {
            if (i == 16) {
                Mail.doMailSendGM();
                return;
            } else {
                doMenuButton(uIHandler, i);
                return;
            }
        }
        if (!Mail.doMailDetailMsg((Mail) obj) || mail == null) {
            return;
        }
        mail.removeNewMailNum(uIObject.intValue1);
    }

    private void processMailListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Mail mail = uIObject.getMail();
        if (i == 1) {
            UIHandler parent = uIHandler.getParent();
            if (parent != null && mail != null) {
                mail.newMailNoticeAction();
                parent.notifyLayerAction(50);
            }
            uIHandler.close();
            return;
        }
        if (i == 111) {
            uIObject.doRequestPageUpdate();
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(2);
        if (gWindowByEventType == null) {
            return;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        if (eventType == 10) {
            Mail.doMailDetailMsg((Mail) obj);
        } else if (eventType == 15) {
            Mail.doAllAttach(uIObject.getCurObjList(), uIObject.intValue1);
        } else if (eventType == 16) {
            Mail.doMailSendGM();
        }
    }

    private void processMailLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || uIObject.getMail() == null) {
            return;
        }
        if (i == 50) {
            UIHandler.updateDataToMailUI(uIHandler);
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        switch (actionGWidget.getEventType()) {
            case UIHandler.EVENT_ALL_MENU_MAIL_SEND_PLAYER /* 11271 */:
                UIHandler.createMailSendUI(null, (byte) -1);
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_SEND_GM /* 11272 */:
                Mail.doMailSendGM();
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_RECEIVE_PLAYER /* 11273 */:
                UIHandler.createMailListUI((byte) 0, 32, GameText.STR_PLAYER_EMAIL, uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_RECEIVE_TASK /* 11274 */:
                UIHandler.createMailListUI((byte) 0, 8, GameText.STR_MISSION_REWARD_TITLE, uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_RECEIVE_PAY /* 11275 */:
                UIHandler.createMailListUI((byte) 0, 4, GameText.STR_PAY_EMAIL, uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_RECEIVE_SYSTEM /* 11276 */:
                UIHandler.createMailListUI((byte) 0, 18, GameText.STR_SERVICE_SYSTEM_EMAIL, uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_RECEIVE_SEND /* 11277 */:
                UIHandler.createMailListUI((byte) 0, 1, GameText.STR_HAVE_SEND_EMAIL, uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_MAIL_RECIEVE_BACK /* 11278 */:
                UIHandler.createMailListUI((byte) 0, GameText.TI_CHAT_SAME_CHANNEL, GameText.STR_BACK_RECEIPT_EMAIL, uIHandler);
                break;
        }
    }

    private void processMissionLayer(UIHandler uIHandler, int i) {
        NPC npc;
        Mail mail;
        SpriteGuide spriteguide;
        Daily daily;
        if (i == 0 || i == 6) {
            UIObject uIObject = (UIObject) uIHandler.getObj();
            if (uIObject != null) {
                npc = uIObject.getNpc();
                mail = uIObject.getMail();
                uIObject.getItem();
                spriteguide = uIObject.getSpriteguide();
                daily = uIObject.getDaily();
            } else {
                npc = null;
                mail = null;
                spriteguide = null;
                daily = null;
            }
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(6);
            if (gWindowByEventType == null) {
                return;
            }
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget != null && actionGWidget.getEventType() == 9 && uIObject != null) {
                Item item = (Item) actionGWidget.getObj();
                uIObject.setItem(item);
                item.doViewItem();
                return;
            }
            Object obj = gWindowByEventType.focusWidget.getObj();
            Item item2 = uIObject != null ? uIObject.getItem() : null;
            short subType = uIHandler.getSubType();
            switch (subType) {
                case 1:
                    uIHandler.close();
                    if (obj != null) {
                        NPC.handlerMissionNPCAction(npc, (Object[]) obj);
                        break;
                    }
                    break;
                case 2:
                    uIHandler.close();
                    NPC.doMissionInfoView(GameWorld.myPlayer, (Mission) obj, npc, (byte) 3);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 12:
                case 13:
                case 14:
                    if ((subType != 4 || SafeLock.doSafeLockVerify()) && Mission.doMenuButton(uIHandler, npc, item2, ((Integer) obj).intValue(), null)) {
                        uIHandler.close();
                    }
                    break;
                case 11:
                    Mail.doMenuButton(uIHandler, mail, item2, ((Integer) obj).intValue());
                    break;
                case 15:
                    SpriteGuide.doMenuButton(uIHandler, spriteguide, ((Integer) obj).intValue());
                    break;
                case 16:
                    Daily.doMenuButton(uIHandler, daily, ((Integer) obj).intValue());
                    break;
            }
        }
    }

    public static void processPlayerMissionListLayer(UIHandler uIHandler, int i, GameForm gameForm) {
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        if (i == 1) {
            uIHandler.close();
            if (gameForm != null) {
                gameForm.setCurrentForm();
                return;
            }
            return;
        }
        if (i == 110) {
            UIHandler.updateDataToPlayerMissionListUI(uIHandler, true);
        } else {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            doPlayerMissionListEvent(uIHandler, actionGWidget.getEventType(), gameForm);
        }
    }

    public static void doPlayerMissionListEvent(UIHandler uIHandler, int i, GameForm gameForm) {
        UIObject uIObject;
        GLinePanel gLinePanel;
        Vitality vitality;
        GIcon gIcon;
        GLinePanel gLinePanel2;
        Vitality vitality2;
        GLabel gLabel;
        Milestone milestone;
        GLinePanel gLinePanel3;
        Milestone milestone2;
        if (uIHandler == null || uIHandler.getType() != 37 || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        switch (i) {
            case 1:
                UIHandler.updateDataToPlayerMissionInfo(uIHandler, false);
                break;
            case 6:
                if (subType != 1) {
                    UIHandler.updateDataToPlayerMissionInfo(uIHandler, true);
                } else if (gameForm != null) {
                    uIHandler.close();
                    gameForm.doInsertMission(getMissionByWindow(uIHandler));
                }
                break;
            case 9:
                NPC.doMissionInfoView(GameWorld.myPlayer, getMissionByWindow(uIHandler), null, (byte) 9, uIHandler);
                UIHandler.updateDataToPlayerMissionInfo(uIHandler, false);
                break;
            case 12:
            case 13:
            case 16:
            case 17:
            case 18:
            case 19:
                if (i == 13 && !uIObject.isStatusBit(1)) {
                    uIObject.object = ActivityData.doBrowseActivityList();
                    uIObject.setStatusBit(true, 1);
                }
                if (i == 17) {
                    uIObject.setGameupgrade(GameUpGrade.doGameUpgradeGetData((byte) 1));
                }
                if (i == 18) {
                    uIObject.setGameupgrade(GameUpGrade.doGameUpgradeGetData((byte) 2));
                }
                if (i == 16) {
                    uIObject.setVitality(Vitality.doEnter());
                }
                if (i == 19) {
                    uIObject.setMilestone(Milestone.doMilestoneEnter());
                }
                UIHandler.updatePlayerMissionListUI(uIHandler, true);
                UIHandler.updateDataToPlayerMissionInfo(uIHandler, i == 12);
                break;
            case UIHandler.EVENT_ACTIVITY_LIB /* 8103 */:
                ActivityData activityByWindow = getActivityByWindow(uIHandler);
                if (activityByWindow != null) {
                    if (activityByWindow.pollIDList.length > 0) {
                        ActivityData.doPollList(activityByWindow, uIHandler);
                    } else {
                        Vector vector = new Vector();
                        if (activityByWindow.isHasMap()) {
                            vector.addElement(GameText.getText(GameText.TI_INTO_ACTIVITY_MAP));
                        } else if (activityByWindow.isHasShop()) {
                            vector.addElement(GameText.getText(GameText.TI_ENTER));
                        }
                        vector.addElement(GameText.getText(4));
                        UIHandler.createAreaMessageWin(activityByWindow.detailInfo, Tool.getStringArrayByVector(vector), activityByWindow, getUIActionInstance(), (byte) 7, uIHandler);
                    }
                }
                break;
            case UIHandler.EVENT_ALL_TASK_ACCEPT /* 11023 */:
            case 11026:
                if (Mission.doMenuButton(uIHandler, null, null, i, getMissionByWindow(uIHandler))) {
                    uIHandler.notifyLayerAction(110);
                    if (i == 11023) {
                        NPC.doMissionInfoView(GameWorld.myPlayer, getMissionByWindow(uIHandler), null, (byte) 9, uIHandler);
                        UIHandler.updateDataToPlayerMissionInfo(uIHandler, false);
                    }
                }
                break;
            case 11029:
                NPC.doMissionInfoView(GameWorld.myPlayer, getMissionByWindow(uIHandler), null, (byte) 14, uIHandler);
                UIHandler.updateDataToPlayerMissionInfo(uIHandler, false);
                break;
            case 11304:
                ActorLoginReward.doActorLoginRewardMenu(getActorLoginRewarByWindow(uIHandler), uIHandler);
                break;
            case 11305:
                updateLoginRewardDataToMsgFrame(uIHandler);
                break;
            case UIHandler.EVENT_ALL_MENU_ACTOR_LOGIN_GET_REWARD /* 11313 */:
                ActorLoginReward.doActorLoginRewardGet(uIHandler, getActorLoginRewarByWindow(uIHandler));
                break;
            case UIDefine.EVENT_GAME_UPGRADE_LIB /* 11902 */:
                UIHandler.updateDataToGameUpGradeUIInfo(uIHandler, getGameUpGradeByWindow(uIHandler));
                break;
            case UIDefine.EVENT_GAME_UPGRADE_LIB_KEY /* 11903 */:
                GameUpGrade gameUpGradeByWindow = getGameUpGradeByWindow(uIHandler);
                if (gameUpGradeByWindow != null) {
                    Vector vector2 = new Vector();
                    if (gameUpGradeByWindow.mapid > 0) {
                        vector2.addElement(GameText.getText(GameText.TI_ENTER));
                    }
                    vector2.addElement(GameText.getText(4));
                    UIHandler.createAreaMessageWin(gameUpGradeByWindow.desc, Tool.getStringArrayByVector(vector2), gameUpGradeByWindow, getUIActionInstance(), (byte) 52, uIHandler);
                }
                break;
            case UIDefine.EVENT_GAME_UPGRADE_PLAYER_AREA /* 11912 */:
                GameUpGrade gameUpGradeByWindow2 = getGameUpGradeByWindow(uIHandler);
                if (gameUpGradeByWindow2 != null && gameUpGradeByWindow2.mapid > 0 && gameUpGradeByWindow2.status == 0) {
                    GameUpGrade.doGameUpgradeJumpMap(gameUpGradeByWindow2.id, gameUpGradeByWindow2.stonenum);
                    break;
                }
                break;
            case UIDefine.EVENT_VITALITY_ITEM_ID /* 16904 */:
            case UIDefine.EVENT_VITALITY_ITEM_STATUS /* 16905 */:
            case UIDefine.EVENT_VITALITY_GET /* 16909 */:
                GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_VITALITY_ITEM_WINDOW);
                if (gWindowByEventType != null && gWindowByEventType.focusWidget != null && (gLinePanel = (GLinePanel) gWindowByEventType.focusWidget) != null && (vitality = (Vitality) gLinePanel.getObj()) != null) {
                    if (i == 16904) {
                        for (int i2 = 0; i2 < gWindowByEventType.getChildNum(); i2++) {
                            GLinePanel gLinePanel4 = (GLinePanel) gWindowByEventType.getJavaChild(i2);
                            if (gLinePanel4 != null && (gIcon = (GIcon) gLinePanel4.getJavaChildByEvent(UIDefine.EVENT_VITALITY_ITEM_ID)) != null) {
                                if (i2 == gWindowByEventType.focusIndex) {
                                    gIcon.setFocus(true);
                                } else {
                                    gIcon.setFocus(false);
                                }
                            }
                        }
                        Vitality.doSeeReward(vitality, uIHandler);
                    } else if (i != 16909 && i == 16905) {
                        Vitality.doGetReward(vitality, uIHandler, gWindowByEventType.focusIndex);
                    }
                    break;
                }
                break;
            case UIDefine.EVENT_VITALITY_STATE /* 16908 */:
                Vitality.doSeeInfoMenu(uIHandler);
                break;
            case UIDefine.EVENT_VITALITY_LIST /* 16911 */:
                GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIDefine.EVENT_VITALITY_LIST_WINDOW);
                if (gWindowByEventType2 != null && gWindowByEventType2.focusWidget != null && (gLinePanel2 = (GLinePanel) gWindowByEventType2.focusWidget) != null && (vitality2 = (Vitality) gLinePanel2.getObj()) != null) {
                    Vitality.doSeeCon(vitality2, uIHandler);
                    break;
                }
                break;
            case UIDefine.EVENT_MILESTONE_WINDOW_LIST_NAME /* 17003 */:
                GWindow gWindowByEventType3 = uIHandler.getGWindowByEventType(17002);
                if (gWindowByEventType3 != null && gWindowByEventType3.focusWidget != null && (gLabel = (GLabel) gWindowByEventType3.focusWidget) != null && (milestone = (Milestone) gLabel.getObj()) != null) {
                    Milestone.doSeeChapter(milestone.chapterId, uIHandler);
                    break;
                }
                break;
            case 17004:
            case 17006:
                GWindow gWindowByEventType4 = uIHandler.getGWindowByEventType(17002);
                if (gWindowByEventType4 != null && gWindowByEventType4.focusWidget != null && (gLinePanel3 = (GLinePanel) gWindowByEventType4.focusWidget) != null && (milestone2 = (Milestone) gLinePanel3.getObj()) != null) {
                    GLabel gLabel2 = (GLabel) gLinePanel3.getJavaChildByEvent(17006);
                    if (gLabel2 == null || !gLabel2.getText().equals(GameText.STR_MISSION_REWARD)) {
                        Milestone.doSeePartDetailsMenu(milestone2, uIHandler);
                    } else {
                        Milestone.doSeeRewardMenu(milestone2, uIHandler);
                    }
                    break;
                }
                break;
        }
    }

    public static Mission getMissionByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(1);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Mission) gWindowByEventType.focusWidget.getObj();
    }

    public static ActivityData getActivityByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ACTIVITY_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (ActivityData) gWindowByEventType.focusWidget.getObj();
    }

    public static ActorLoginReward getActorLoginRewarByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(11303);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (ActorLoginReward) gWindowByEventType.focusWidget.getObj();
    }

    public static GameUpGrade getGameUpGradeByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_GAME_UPGRADE_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (GameUpGrade) gWindowByEventType.focusWidget.getObj();
    }

    public static void updateLoginRewardDataToMsgFrame(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        ActorLoginReward actorLoginReward;
        Object javaTopDraw;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(11303)) == null || (gWidget = gWindowByEventType.focusWidget) == null || (actorLoginReward = (ActorLoginReward) gWidget.getObj()) == null || actorLoginReward.rewItemSize <= 0) {
            return;
        }
        Item item = actorLoginReward.itemList.size() > 0 ? (Item) actorLoginReward.itemList.elementAt(0) : null;
        boolean z = gWindowByEventType.focusIndex < gWindowByEventType.getChildNum() / 2;
        if (item == null || uIHandler.getFrameContainer() == null || (javaTopDraw = uIHandler.getFrameContainer().getJavaTopDraw(0)) == null || !(javaTopDraw instanceof MessageFrame)) {
            return;
        }
        MessageFrame messageFrame = (MessageFrame) javaTopDraw;
        String desc = item.getDesc(GameWorld.myPlayer, messageFrame.getAttribute(8));
        messageFrame.doUpdate(desc, gWidget, z, 2);
        messageFrame.setDrawCount(MessageFrame.getTimeByStr(desc));
    }

    private void processShopItemLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        boolean zIsStatusFlag = uIHandler.isStatusFlag(1024);
        if (i == 108) {
            UIHandler.updateDataToShopItemUI(uIHandler);
            return;
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(240);
        if (gWindowByEventType == null) {
            return;
        }
        String text = ((GLabel) gWindowByEventType.focusWidget).getText();
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIDefine.EVENT_SHOPITEM_SHOW_ITEM_PANEL);
        if (zIsStatusFlag && text.equals(GameText.getText(62))) {
            gWindowByEventType2 = uIHandler.getGWindowByEventType(UIHandler.EVENT_NEW_SHOPITEM_SHOW_ITEM_PANEL);
        }
        if (gWindowByEventType2 == null) {
            return;
        }
        Object obj = gWindowByEventType2.focusWidget.getObj();
        if (i != 0) {
            if (i == 19) {
                ShopItem.doGoodPublishOrder(obj, uIHandler);
                return;
            }
            return;
        }
        if (eventType == 902 || eventType == 903) {
            uIObject.doUpAndDownPageEvent(eventType);
            return;
        }
        if (eventType != 4208 && eventType != 6828) {
            if (eventType == 11090) {
                KeyUIAction.gotoGoodNewTypeMenu(uIHandler, (byte) 42, actionGWidget);
                return;
            }
            if (eventType == 11121) {
                KeyUIAction.gotoGoodNewTypeMenu(uIHandler, (byte) 43, actionGWidget);
                return;
            }
            if (eventType != 4210 && eventType != 4211 && eventType != 20707 && eventType != 20708) {
                switch (eventType) {
                    case UIDefine.EVENT_SHOPITEM_TAB_BUY /* 4220 */:
                    case UIDefine.EVENT_SHOPITEM_TAB_SELL /* 4221 */:
                        UIHandler.updateDataToShopItemUI(uIHandler);
                        return;
                    case UIDefine.EVENT_SHOPITEM_ITEM_ALL_PANEL /* 4222 */:
                        UIHandler.updateDataToShopItemInfo(uIHandler, text, (Item) obj);
                        return;
                    default:
                        switch (eventType) {
                            case UIHandler.EVENT_GOODS_BUY_LIST_BACK /* 6815 */:
                                UIHandler.updateDataToGoodsUI(uIHandler, false);
                                break;
                        }
                        return;
                }
            }
        }
        processShopItemMenu(uIHandler, obj, ((GLabel) actionGWidget).getText());
    }

    public void processShopItemMenu(UIHandler uIHandler, Object obj, String str) {
        if (uIHandler == null || str == null || ((UIObject) uIHandler.getObj()) == null) {
            return;
        }
        int type = uIHandler.getType();
        short subType = uIHandler.getSubType();
        if (str.equals(GameText.getText(122)) || str.equals(GameText.getText(167))) {
            GameWorld.shopList = ShopItem.doGoodsPurchaseMyListMsg();
            if (GameWorld.shopList != null) {
                UIHandler.updateDataToGoodsUI(uIHandler, false);
                return;
            }
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        if (obj == null) {
            UIHandler.warnMessage(GameText.STR_SHOPITEM_NO_SELETE_ITEM);
            return;
        }
        ShopItem shopItem = obj instanceof ShopItem ? (ShopItem) obj : null;
        Item item = obj instanceof Item ? (Item) obj : null;
        if (str.equals(GameText.getText(59))) {
            if (ShopItem.doItemShopBuyMsg(player, shopItem, 99, uIHandler)) {
                uIHandler.notifyLayerAction(108);
                return;
            }
            return;
        }
        if (str.equals(GameText.getText(60))) {
            if (ShopItem.doItemShopBuyMsg(player, shopItem, 30, uIHandler)) {
                uIHandler.notifyLayerAction(108);
                return;
            }
            return;
        }
        if (str.equals(GameText.getText(61)) || str.equals(GameText.getText(62)) || str.equals(GameText2.STR_ENCHANT_SHOP_CHOICE)) {
            if (type != 42 && type != 41) {
                if ((type == 68 || type == 207) && ShopItem.doGoodsSellBuyMsg(shopItem)) {
                    shopItem.setStatusBit(true, 512);
                    uIHandler.notifyLayerAction(113);
                    return;
                }
                return;
            }
            if (subType == 0) {
                if (ShopItem.doItemShopBuyMsg(player, shopItem, 1, uIHandler)) {
                    uIHandler.notifyLayerAction(108);
                    return;
                }
                return;
            } else if (subType == 1) {
                GameWorld.doStallBuy(shopItem, uIHandler);
                return;
            } else {
                if (subType == 3) {
                    Enchant.doEnchantGetLists(shopItem, true, uIHandler);
                    return;
                }
                return;
            }
        }
        if (str.equals(GameText2.STR_AUTO_SELL_MENU)) {
            AutoSellItem.doGetItemLists();
            return;
        }
        if (str.equals(GameText.getText(38))) {
            if (ShopItem.doItemshopSellMsg(player, item, item.quantity)) {
                uIHandler.notifyLayerAction(108);
                return;
            }
            return;
        }
        if (str.equals(GameText.getText(36)) || str.equals(GameText.getText(63))) {
            if (ShopItem.doItemshopSellMsg(player, item, 1)) {
                uIHandler.notifyLayerAction(108);
                return;
            }
            return;
        }
        if (str.equals(GameText.getText(114))) {
            ShopItem.doGoodsProvideMsg(uIHandler, shopItem, 0);
            return;
        }
        if (str.equals(GameText.getText(121))) {
            GameForm.createGoodsPurchaseForm().setUI(uIHandler);
            return;
        }
        if (str.equals(GameText.getText(79))) {
            if (uIHandler.getType() == 68 || uIHandler.getType() == 207) {
                doItemMenuButton(uIHandler, UIHandler.EVENT_ALL_ITEM_GOOD_PET_DETAIL, item);
            } else if (uIHandler.getType() == 42) {
                doItemMenuButton(uIHandler, UIHandler.EVENT_ALL_ITEM_STALL_PET_DETAIL, shopItem);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    private void processWorldItemLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GLinePanel gLinePanel;
        Item item;
        byte b;
        if (uIHandler == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject == null || (gWindowByEventType = uIHandler.getGWindowByEventType(5)) == null || (gLinePanel = (GLinePanel) gWindowByEventType.focusWidget) == null || (item = (Item) gLinePanel.getObj()) == null) {
            return;
        }
        if (i != 0) {
            b = -1;
        } else {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            }
            if (gWindowByEventType.oldFocusIndex == gWindowByEventType.focusIndex || actionGWidget.getEventType() == 3) {
                b = 3;
            } else if (actionGWidget.getEventType() == 4) {
                b = 4;
            } else {
                b = -1;
            }
        }
        if (b != 3) {
            if (b != 4) {
                return;
            }
            UIHandler.updateDataToWorldItemInfo(uIHandler, item, null);
            return;
        }
        boolean zDoWorldUseItemAction = false;
        boolean z = item.quantity == 1;
        boolean z2 = item.isChestItem() ? true : z;
        if (subType == 0) {
            if (item.id == -10000) {
                GameWorld.doQuickAddHP(GameWorld.myPlayer);
                z = true;
                zDoWorldUseItemAction = true;
            } else {
                if (item.id == -10001) {
                    doMenuButton(UIHandler.EVENT_ALL_VIEW_WORLD_SPRITE_GUIDE);
                    uIHandler.close();
                } else if (item.id == -10002) {
                    doMenuButton(UIHandler.EVENT_ALL_ALL_VIEW_WORLD_SHOP);
                    uIHandler.close();
                } else if (item.isIdentifyScrollItem() || item.isHighIdentifyScrollItem()) {
                    uIHandler.close();
                    createCanIdentifyItemList(GameWorld.myPlayer, null, item);
                    return;
                } else if (item.isUpgradeIdentifyScrollItem()) {
                    uIHandler.close();
                    createCanIdentifyUpgradeItemList(GameWorld.myPlayer, uIHandler, item);
                    return;
                } else if (item.isUpgradeIntensifyScroll()) {
                    uIHandler.close();
                    createCanIntensifyUpgradeItemList(GameWorld.myPlayer, uIHandler, item);
                    return;
                } else if (item.isSkillBook()) {
                    zDoWorldUseItemAction = Skill.doUseLearnSkillItem(uIHandler, item, false, null, null);
                } else {
                    zDoWorldUseItemAction = GameWorld.doWorldUseItemAction(GameWorld.myPlayer, item, z2);
                }
                z = false;
            }
        } else if (subType == 1) {
            if (item.isPetSkillBook()) {
                zDoWorldUseItemAction = Skill.doUseLearnSkillItem(uIHandler, item, true, uIObject.getMyPet(), uIObject.getItem());
            } else if (item.isPetSealSkillBook()) {
                zDoWorldUseItemAction = Skill.doUsePetSealItemLearnSkill(uIHandler, item, true, uIObject.getMyPet(), uIObject.getItem());
            } else if (item.isPetExpBook() && gLinePanel.getIsCanBatchUse() == 1) {
                if (GameWorld.myPlayer.getVipLevel2() > 7 && !GameWorld.isVipOverDue(GameWorld.myPlayer) && item.quantity > 1) {
                    int iCreatInputNumUI = UseByOneKey.creatInputNumUI();
                    if (iCreatInputNumUI != 0) {
                        zDoWorldUseItemAction = GameWorld.doWorldUseItemAction(GameWorld.myPlayer, item, z2, uIObject.getItem(), uIObject.getMyPet(), iCreatInputNumUI, true);
                    }
                } else {
                    UIHandler.alertMessage(GameText2.STR_VIP8_NOTENOUGH);
                }
            } else {
                zDoWorldUseItemAction = GameWorld.doWorldUseItemAction(GameWorld.myPlayer, item, z2, uIObject.getItem(), uIObject.getMyPet());
            }
        } else if (subType == 3 || subType == 2 || subType == 4 || subType == 5) {
            zDoWorldUseItemAction = GameWorld.doWorldUseItemAction(GameWorld.myPlayer, item, z2, uIObject.getItem(), uIObject.getMyPet());
        }
        if (zDoWorldUseItemAction) {
            if (uIHandler.getParent() != null) {
                uIHandler.getParent().notifyLayerAction(50);
            }
            UIHandler.updateDataToWorldItemListUI(uIHandler, GameWorld.myPlayer);
            if (z) {
                return;
            }
            UIHandler.updateDataToWorldItemInfo(uIHandler, item, Utilities.manageString(GameText.STR_WORLD_USE_ITEM_INFO, ((int) item.quantity) + ""));
        }
    }

    private final void processLoginUIAction(UIHandler uIHandler, int i) {
        if (i == 1) {
            doMenuButton(UIHandler.EVENT_ALL_MENU_GAME_CLOSE);
            return;
        }
        if (i == 31) {
            UIHandler.updateDataToLoginUI(uIHandler);
            return;
        }
        if (i == 32) {
            GameWorld.doLoginServer((byte) 1);
            UIHandler.updateDataToLoginUI(uIHandler);
            return;
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget != null && i == 0) {
            int eventType = actionGWidget.getEventType();
            if (eventType != 1) {
                if (eventType == 2) {
                    GameWorld.isSave = !GameWorld.isSave;
                    UIHandler.updateDataToLoginUI(uIHandler);
                    return;
                }
                if (eventType != 3) {
                    if (eventType == 5) {
                        if (GameWorld.isAgree) {
                            GameWorld.doLoginServer((byte) 2);
                            return;
                        } else {
                            UIHandler.alertMessage(GameText2.STR_AGREE_TIP);
                            return;
                        }
                    }
                    if (eventType == 7) {
                        if (GameWorld.isAgree) {
                            GameWorld.doLoginServer((byte) 0);
                            return;
                        } else {
                            UIHandler.alertMessage(GameText2.STR_AGREE_TIP);
                            return;
                        }
                    }
                    if (eventType == 10) {
                        GameWorld.isAgree = !GameWorld.isAgree;
                        UIHandler.updateDataToLoginUI(uIHandler);
                        return;
                    } else if (eventType == 11) {
                        Tool.platformRequest("https://pvtk2.cmn.vn/pvtk2/policy.html");
                        return;
                    } else {
                        doMenuButton(uIHandler, eventType);
                        return;
                    }
                }
            }
            GameForm.createLoginForm(GameWorld.tempUsername, GameWorld.tempPassword).setUI(uIHandler);
        }
    }

    public static final void doDelPlayerMsg(UIHandler uIHandler, ListPlayer listPlayer) {
        Message receiveMsg;
        if (SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createDelPlayerMsg(listPlayer.getId())) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            listPlayer.setStatusBit(4);
            listPlayer.setTimes(System.currentTimeMillis() + ((long) (receiveMsg.getShort() * 60000)));
            UIHandler.updatePlayerListInfo(uIHandler, listPlayer);
        }
    }

    public static final void doCancelDelPlayerMsg(UIHandler uIHandler, ListPlayer listPlayer) {
        if (MsgHandler.waitForRequest(MsgHandler.createCancelDelPlayerMsg(listPlayer.getId()))) {
            listPlayer.clearStatusBit(4);
            UIHandler.updatePlayerListInfo(uIHandler, listPlayer);
        }
    }

    public static final void doPlayerListEnterGame(ListPlayer listPlayer) {
        if (listPlayer == null) {
            UIHandler.alertMessage(GameText.getText(14), GameText.STR_PLAYERLIST_ENTER_GAME_NULL, true);
            return;
        }
        if (listPlayer.isStatusBit(4)) {
            UIHandler.alertMessage(GameText.getText(14), GameText.STR_STATUS_TEMP_DEL, true);
        } else {
            if (listPlayer.isTabStatus(512) && listPlayer.getLongLeaveTime() > 0 && UIHandler.waitForTwiceSureUI(GameText.STR_OFFLINE_MISSION_NOW, GameText.STR_OFFLINE_MISSION_DEL_ASK, 6) == 20) {
                return;
            }
            GameWorld.createMyPlayer(listPlayer.getId());
            GameWorld.changeStage(11);
        }
    }

    public static final void doPlayerListDelete(UIHandler uIHandler, ListPlayer listPlayer) {
        if (listPlayer == null) {
            UIHandler.alertMessage(GameText.getText(14), GameText.STR_PLAYERLIST_DEL_NULL, true);
        } else if (listPlayer.isStatusBit(4)) {
            doCancelDelPlayerMsg(uIHandler, listPlayer);
        } else {
            doDelPlayerMsg(uIHandler, listPlayer);
        }
    }

    public static final void doPlayerListCreate(int i) {
        if (GameWorld.checkTourist()) {
            return;
        }
        GameCanvas.gAction = i;
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(300);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        UIHandler.addUI(uIHandlerCreateUIFromXML);
        CreatPlayer.updateDataToCreatePlayerUI(uIHandlerCreateUIFromXML, ListPlayer.getRandomCreatePlayer());
    }

    private final void processPlayerListAction(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(1)) == null) {
            return;
        }
        ListPlayer charListPlayer = GameCanvas.getCharListPlayer(2 - gWindowByEventType.focusIndex);
        if (i == 1) {
            GameWorld.changeStage(5);
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 3) {
            doPlayerListEnterGame(charListPlayer);
            return;
        }
        if (eventType == 4) {
            doPlayerListDelete(uIHandler, charListPlayer);
            return;
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow == null) {
            return;
        }
        int eventType2 = parentWindow.getEventType();
        if (eventType2 != 1) {
            if (eventType2 != 2) {
                return;
            }
            if (parentWindow.focusIndex == 0) {
                processPlayerChangePageAction(uIHandler, UIHandler.EVENT_ALL_UPPAGE);
                return;
            } else {
                if (parentWindow.focusIndex == 1) {
                    processPlayerChangePageAction(uIHandler, UIHandler.EVENT_ALL_DOWNPAGE);
                    return;
                }
                return;
            }
        }
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(23);
        for (int i2 = 0; i2 < gWindowByEventType.getChildNum(); i2++) {
            GGameIcon gGameIcon = (GGameIcon) gWindowByEventType.getJavaChild(i2);
            if (gGameIcon != null) {
                GGameIcon gGameIcon2 = (GGameIcon) gWindowByEventType2.getJavaChild(i2);
                if (gGameIcon.isFocus()) {
                    gGameIcon2.setSprite(GameSprite.createSprite(6002));
                    gGameIcon2.setAction(true);
                    if (charListPlayer != null) {
                        gGameIcon2.setOffsetXY(0, (-gGameIcon.getsprite().getHeight()) - 55);
                    } else {
                        gGameIcon2.setOffsetXY(0, -120);
                    }
                    gGameIcon2.setShow(true);
                } else {
                    gGameIcon2.setSprite(null);
                    gGameIcon2.setShow(false);
                }
            }
        }
        if (charListPlayer != null) {
            UIHandler.updatePlayerListInfo(uIHandler, charListPlayer);
        } else {
            doPlayerListCreate(gWindowByEventType.focusIndex);
        }
    }

    public int getPersonAgeFromIdCard(String str) {
        try {
            int i = Integer.parseInt(str.substring(6, 10));
            int i2 = Integer.parseInt(str.substring(10, 12));
            int i3 = Integer.parseInt(str.substring(12, 14));
            Calendar calendar = Calendar.getInstance();
            int i4 = calendar.get(1) - i;
            int i5 = (calendar.get(2) + 1) - i2;
            int i6 = calendar.get(5) - i3;
            if (i4 == 0) {
                return 0;
            }
            if (i5 < 0) {
                i4--;
            }
            return (i5 != 0 || i6 >= 0) ? i4 : i4 - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static void processPlayerChangePageAction(UIHandler uIHandler, int i) {
        if (uIHandler == null) {
            return;
        }
        if (i == 902) {
            if (!GameCanvas.prevPlayerListPage()) {
                return;
            }
        } else if (i != 903 || !GameCanvas.nextPlayerListPage()) {
            return;
        }
        UIHandler.updateDataToPlayerListUI(uIHandler);
    }

    private final void processCreatePlayerAction(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i == 1) {
            UIHandler.closeTopUI();
            return;
        }
        ListPlayer listPlayer = (ListPlayer) uIHandler.getFrameContainer().getObj();
        if (listPlayer == null) {
            return;
        }
        if (i == 51) {
            GameForm.createPlayerNameForm(listPlayer.getName()).setUI(uIHandler);
            return;
        }
        if (i == 30 || i == 29) {
            Message inputMsg = GameForm.getInputMsg(3);
            if (inputMsg == null) {
                return;
            }
            listPlayer.setName(inputMsg.getString());
            if (i == 30 && SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createAddPlayerMsg(listPlayer))) {
                doPlayerListEnterGame(GameCanvas.getCharListPlayer(GameCanvas.gAction));
                return;
            }
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        if (actionGWidget.getEventType() == 6) {
            if (SafeLock.doSafeLockVerify()) {
                GameForm.createPlayerNameForm(listPlayer.getName()).setUI(uIHandler);
            }
        } else {
            GWindow parentWindow = actionGWidget.getParentWindow();
            if (parentWindow == null) {
                return;
            }
            CreatPlayer.doCreatePlayerAction(uIHandler, listPlayer, parentWindow.getEventType(), parentWindow.focusIndex);
        }
    }

    private static final void doCreatePlayerAction(UIHandler uIHandler, ListPlayer listPlayer, int i, int i2) {
        if (i == 2) {
            listPlayer.setSex((byte) i2);
        } else if (i == 3) {
            listPlayer.setRace((byte) i2);
            listPlayer.initJobByRace(0);
        } else if (i == 4) {
            listPlayer.initJobByRace(i2);
        } else if (i == 5) {
            listPlayer.setModel((byte) i2);
        }
        UIHandler.updateDataToCreatePlayerUI(uIHandler, listPlayer);
    }

    public void processTipsInfoChangeState(UIHandler uIHandler, int i) {
        if (i == 1) {
            uIHandler.close();
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.notifyLayerAction(51);
            }
            short subType = uIHandler.getSubType();
            if (subType >= 0 && subType != 0) {
                switch (subType) {
                    case 101:
                        GameWorld.doModifyActorName();
                        break;
                    case 102:
                        GameWorld.doModifyPlayerName();
                        break;
                    case 103:
                        GameCanvas.quitGameAndGoUrl(GameWorld.quitUrl);
                        break;
                    case 104:
                        if (LoginLotteryDraw.closeGameNotice()) {
                            LoginLotteryDraw.isHasOpen = true;
                            LoginLotteryDraw.doEnter();
                        }
                        break;
                    case 105:
                        break;
                    default:
                        switch (subType) {
                            case 107:
                                GuessGame.doGuessGameExit(false);
                                break;
                            case 108:
                                GuessGame.doShowResultInfo();
                                break;
                            case 109:
                                LinkupGame.doLinkupGameExit(false);
                                break;
                            case 110:
                                LinkupGame.doShowResultInfo();
                                break;
                            case 111:
                                FilpGame.doFilpGameExit(false);
                                break;
                            case 112:
                                FilpGame.doShowResultInfo();
                                break;
                            case 113:
                                RedPacket.getInstance().CloseRedPacket();
                                break;
                            default:
                                GameWorld.changeStage(subType);
                                break;
                        }
                        break;
                }
            }
        }
    }

    public void processCityInfoLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        if (i == 1) {
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject != null && uIObject.isStatusBit(16)) {
                UIHandler.alertMessage(GameText.STR_FIRST_ENTER_CITY);
                return;
            } else {
                uIHandler.close();
                return;
            }
        }
        City city = uIHandler.getUIObject().getCity();
        if (city == null) {
            return;
        }
        if (i == 50) {
            UIHandler.updateCityInfoUI(uIHandler, city, false);
        } else {
            if (city.isOtherPlayer || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            City.doCityMenuButton(actionGWidget.getEventType(), city, uIHandler);
        }
    }

    public void processCountryStatusLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        Country country;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_STATUS_TAB_WINDOW)) == null) {
            return;
        }
        int eventType = gWindowByEventType.focusWidget.getEventType();
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i == 50) {
            UIHandler.updateCountryStatusUI(uIHandler, country, false);
            return;
        }
        if (i == 118) {
            UIHandler.updateCountryStatusUI(uIHandler, country, false);
            return;
        }
        if (i == 152) {
            Message inputMsg = GameForm.getInputMsg(77);
            if (inputMsg == null) {
                return;
            }
            Country.SEARCH_COUNTRY_NAME = inputMsg.getString();
            UIHandler.updateCountryStatusUI(uIHandler, country, true);
            uIObject.getPageData();
            return;
        }
        if (i == 1) {
            Country.SEARCH_COUNTRY_NAME = "";
            if (eventType == 7449) {
                processCityInfoLayer(uIHandler, i);
                return;
            }
            uIHandler.close();
        }
        if (i == 0) {
            GWidget actionGWidget = uIHandler.getActionGWidget();
            if (actionGWidget == null) {
                return;
            }
            int eventType2 = actionGWidget.getEventType();
            if (eventType == 7449 && eventType2 != 7449) {
                processCityInfoLayer(uIHandler, i);
                return;
            }
            if (uIObject.doUpAndDownPageEvent(eventType2)) {
                return;
            }
            GWindow parentWindow = actionGWidget.getParentWindow();
            if ((parentWindow != null ? parentWindow.getEventType() : -1) == 7442) {
                if (uIObject.getCity() != null && uIObject.isStatusBit(16)) {
                    GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_COUNTRY_TAB_CITY);
                    if (gWidgetByEventType != null) {
                        parentWindow.setFocus(gWidgetByEventType);
                    }
                    UIHandler.alertMessage(GameText.STR_FIRST_ENTER_CITY);
                    return;
                }
                doCountryStatusEvent(eventType, uIHandler, null);
                GContainer frameContainer = uIHandler.getFrameContainer();
                frameContainer.toTop(frameContainer.getIndex(gWindowByEventType));
                frameContainer.show();
                return;
            }
            if (eventType2 == 8006 || eventType2 == 8007 || eventType2 == 8010) {
                if (Tool.isArrayIndexOutOfBounds(parentWindow.focusIndex, country.countryList)) {
                    return;
                } else {
                    doCountryStatusEvent(eventType2, uIHandler, (Country) country.countryList.elementAt(parentWindow.focusIndex));
                }
            } else {
                doCountryStatusEvent(eventType2, uIHandler, null);
            }
        }
        if (i == 0) {
            SpriteGuide.clearSriteGuide(uIHandler);
        }
    }

    public static void doCountryStatusEvent(int i, UIHandler uIHandler, Country country) {
        Country country2;
        if (uIHandler == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject == null || (country2 = uIObject.getCountry()) == null || country2.sellPlayer != null) {
            return;
        }
        if (i == 7429) {
            if (country2.doCountryAfficheModify()) {
                UIHandler.updateCountryStatusUI(uIHandler, country2, false);
                return;
            }
            return;
        }
        if (i == 7432) {
            Country.doCountryActive(country2.id, country2);
            UIHandler.updateCountryStatusUI(uIHandler, country2, false);
            return;
        }
        if (i == 7441) {
            int iDoCreateCountry = Country.doCreateCountry(country2.name);
            if (iDoCreateCountry >= 0) {
                country2.id = iDoCreateCountry;
                Country.getCountryInfo(country2);
                UIHandler.updateCountryStatusUI(uIHandler, country2, false);
                return;
            }
            return;
        }
        if (i == 7446) {
            Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCountryNameForm(GameText.STR_CREATE_COUNTRY, country2.name));
            if (messageWaitForGameForm == null) {
                return;
            }
            country2.name = messageWaitForGameForm.getString();
            doCountryStatusEvent(UIHandler.EVENT_COUNTRY_CREATE_MENU, uIHandler, null);
            return;
        }
        if (i == 7449) {
            if (uIObject.getCity() == null) {
                UIHandler.alertMessage(GameText2.STR_VITALITY_DAILY_NOT_HAVE_CITY);
                return;
            } else {
                UIHandler.updateCountryStatusUI(uIHandler, country2, true);
                return;
            }
        }
        if (i == 8002) {
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            for (int i2 = 0; i2 < Define.buildingText.length; i2++) {
                vector.addElement(Define.buildingText[i2]);
                vector2.addElement(new Integer(i2));
            }
            vector.addElement(GameText.getText(4));
            vector2.addElement(null);
            UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector), vector2, -1, getUIActionInstance(), (short) 18, uIHandler);
            return;
        }
        if (i == 11016) {
            Country.doEnterCountry(country2, uIHandler);
            return;
        }
        if (i == 11018) {
            Country.doLeaveCountry(country2);
            return;
        }
        if (i == 7443) {
            UIHandler.updateCountryStatusUI(uIHandler, country2, true);
            return;
        }
        if (i == 7444) {
            if (subType != 0) {
                return;
            }
            UIHandler.updateCountryStatusUI(uIHandler, country2, true);
            uIObject.doLoadPageData();
            return;
        }
        if (i == 8006) {
            if (country == null) {
                return;
            }
            Country.doViewCountryInfo(country.id);
            return;
        }
        if (i == 8007) {
            Country.doEnterCountry(country, uIHandler);
            return;
        }
        if (i == 8010) {
            if (subType == 3) {
                country2.doCommandCreateWarDeclare(country);
                return;
            } else {
                UIHandler.createWarDeclare(uIHandler, country);
                return;
            }
        }
        if (i == 8011) {
            if (Tool.isNullText(country2.idefinecationInfo)) {
                return;
            }
            UIHandler.alertMessage(country2.idefinecationInfo);
            return;
        }
        if (i == 8013) {
            GameForm.createCountrySearch().setUI(uIHandler);
            return;
        }
        if (i == 8014) {
            UIHandler.alertMessage(GameText.getText(15), GameText2.STR_COUNTRY_DESCRIBE, 6, true);
            return;
        }
        if (i == 11214) {
            UIHandler.createCountryInfo(country2, uIHandler, (byte) 0);
            return;
        }
        if (i == 11215) {
            UIHandler.createCountryArmyUI();
            return;
        }
        if (i == 30111) {
            Country.doWarDeclare(country, false);
            return;
        }
        if (i != 30112) {
            switch (i) {
                case UIHandler.EVENT_ALL_CITY_CHANGE_NAME /* 11140 */:
                case UIHandler.EVENT_ALL_CITY_CHANGE_SIGN /* 11141 */:
                case UIHandler.EVENT_ALL_CITY_GET_MONEY /* 11142 */:
                    City.doCityMenuButton(i, uIObject.getCity(), uIHandler);
                    break;
                default:
                    doMenuButton(uIHandler, i);
                    break;
            }
            return;
        }
        Country.doWarDeclare(country, true);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1091)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public void processCountryInfoLayer(com.hz.ui.UIHandler r7, int r8) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hz.ui.UIAction.processCountryInfoLayer(com.hz.ui.UIHandler, int):void");
    }

    public static final void doCountryInfoEvent(int i, UIHandler uIHandler, Object obj) {
        UIObject uIObject;
        Country country;
        GContainer frameContainer;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_BUILDING_WINDOW);
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_MAIN_MENU_LIST_WINDOW);
        if (i == 7447) {
            UIHandler.createCountryDonateUI(uIHandler, country, (byte) 0);
            return;
        }
        if (i == 7910) {
            GWindow gWindowByEventType3 = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_COMMAND_WINDOW);
            if (((Boolean) gWindowByEventType3.getJavaChild(gWindowByEventType3.focusIndex).getObj()).booleanValue()) {
                UIHandler.alertMessage(GameText.STR_COUNTRY_BOOK_COOL_WAIT);
                return;
            }
            byte commandType = country.getCommandType(gWindowByEventType3.focusIndex);
            if (commandType == 1) {
                if (country.doCountryChangeName(commandType)) {
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    return;
                }
                return;
            }
            if (commandType == 3) {
                UIHandler.createCountryDonateUI(uIHandler, country, (byte) 1);
                return;
            }
            if (commandType == 9) {
                if (country.doCountryKingCommand(commandType)) {
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    return;
                }
                return;
            } else if (commandType == 10) {
                if (country.doCountryCreateWarCommand(commandType)) {
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    return;
                }
                return;
            } else {
                if (country.doCountryBookUse(commandType)) {
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    return;
                }
                return;
            }
        }
        if (i == 8012) {
            if (country.doCountrySetOnlineNotify(!country.onlineNotify)) {
                UIHandler.updateCountryInfoUI(uIHandler, country, false);
                return;
            }
            return;
        }
        if (i == 10508) {
            if (gWindowByEventType2 == null || gWindowByEventType2.focusWidget == null) {
                return;
            }
            UIHandler.createCountryMission(country, uIHandler, (byte) 0, ((int[]) gWindowByEventType2.focusWidget.getObj())[0]);
            return;
        }
        if (i == 7703) {
            if (obj != null) {
                ListPlayer listPlayer = (ListPlayer) obj;
                if (listPlayer.getId() == GameWorld.getPlayerID()) {
                    return;
                }
                ListPlayer.doShowPlayerMenu(uIHandler, listPlayer, GameWorld.myPlayer.getCountryId() == country.id ? 5 : 8);
                return;
            }
            return;
        }
        if (i == 7704) {
            ListPlayer.doShowPlayerMenu(uIHandler, (ListPlayer) obj, 6);
            return;
        }
        if (i == 7714) {
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            for (int i2 = 0; i2 < Define.searchMemText.length; i2++) {
                if (i2 != 3 || country.isMyCountry(GameWorld.myPlayer)) {
                    vector.addElement(Define.searchMemText[i2]);
                    vector2.addElement(new Integer(i2));
                }
            }
            vector2.addElement(null);
            int menuWidth = Utilities.getMenuWidth(Tool.getStringArrayByVector(vector));
            GLinePanel gLinePanel = (GLinePanel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_COUNTRY_MEMBER_STATUS_FILTER);
            UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(Tool.getStringArrayByVector(vector), vector2, menuWidth + 30, getUIActionInstance(), (short) 19, uIHandler);
            if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gLinePanel == null) {
                return;
            }
            frameContainer.setPos(gLinePanel.getXX() + 2, (gLinePanel.getYY() + gLinePanel.getH()) - 1);
            return;
        }
        if (i == 7715) {
            Vector vector3 = new Vector();
            Vector vector4 = new Vector();
            vector3.addElement("Tất cả");
            vector4.addElement(new Integer(0));
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 1), vector4, 1);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 2), vector4, 2);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 3), vector4, 3);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 4), vector4, 4);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 10), vector4, 10);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 11), vector4, 11);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 5), vector4, 5);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 6), vector4, 6);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 7), vector4, 7);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 8), vector4, 8);
            Tool.addChoiceMenu(vector3, Define.getRankString((byte) 9), vector4, 9);
            Tool.addChoiceMenu(vector3, GameText.getText(4), vector4, -1);
            UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector3), vector4, -1, getUIActionInstance(), (short) 20, uIHandler);
            return;
        }
        if (i == 30035) {
            Country.doCountryApplyDeal(uIHandler, country, (ListPlayer) obj, true);
            return;
        }
        if (i != 30036) {
            switch (i) {
                case UIHandler.EVENT_COUNTRY_TAB_INFO /* 7403 */:
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    break;
                case UIHandler.EVENT_COUNTRY_TAB_BUILDING /* 7404 */:
                    Country.getCountryBuildingInfo(country);
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    break;
                case UIHandler.EVENT_COUNTRY_TAB_MEMBER /* 7405 */:
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    uIObject.doLoadPageData();
                    break;
                case UIHandler.EVENT_COUNTRY_TAB_MISSION /* 7406 */:
                    Country.getCountryMainMenu(country, false);
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    break;
                case UIHandler.EVENT_COUNTRY_TAB_POWER /* 7407 */:
                    Country.getCountryBuildingInfo(country);
                    Country.getCountryInfo(country, (byte) 2);
                    UIHandler.updateCountryInfoUI(uIHandler, country, true);
                    break;
                default:
                    switch (i) {
                        case UIHandler.EVENT_COUNTRY_AFFICHE_MODIFY /* 7429 */:
                            if (country.doCountryAfficheModify()) {
                                UIHandler.updateCountryInfoUI(uIHandler, country, false);
                            }
                            break;
                        case UIHandler.EVENT_COUNTRY_ENTER_MENU /* 7430 */:
                            Country.doEnterCountry(country, uIHandler);
                            break;
                        case UIHandler.EVENT_COUNTRY_APPLY_MENU /* 7431 */:
                            country.doCountryApply();
                            break;
                        default:
                            switch (i) {
                                case UIHandler.EVENT_COUNTRY_BUILDING_DEL /* 7507 */:
                                    if (country.doCountryBuildingRemove(gWindowByEventType.focusIndex)) {
                                        UIHandler.updateCountryInfoUI(uIHandler, country, false);
                                    }
                                    break;
                                case UIHandler.EVENT_COUNTRY_BUILDING_BUILD /* 7508 */:
                                    if (country.doCountryBuildingUpgrade(gWindowByEventType.focusIndex)) {
                                        UIHandler.updateCountryInfoUI(uIHandler, country, false);
                                    }
                                    break;
                                case UIHandler.EVENT_COUNTRY_BUILDING_VIEW /* 7509 */:
                                    UIHandler.alertMessage(GameText.STR_BUIND_INFO, country.getBuildingInfo(gWindowByEventType.focusIndex, false), 6, (byte) -1, true);
                                    break;
                                default:
                                    switch (i) {
                                        case UIHandler.EVENT_COUNTRY_MEMBER_LIST_ALL /* 7718 */:
                                            country.searchMemberStatus = (byte) 0;
                                            uIObject.doResetPageData();
                                            break;
                                        case UIHandler.EVENT_COUNTRY_MEMBER_LIST_ONLINE /* 7719 */:
                                            country.searchMemberStatus = (byte) 1;
                                            uIObject.doResetPageData();
                                            break;
                                        case UIHandler.EVENT_COUNTRY_MEMBER_LIST_OFF_ONLINE /* 7720 */:
                                            country.searchMemberStatus = (byte) 2;
                                            uIObject.doResetPageData();
                                            break;
                                        case UIHandler.EVENT_COUNTRY_MEMBER_LIST_APPLY /* 7721 */:
                                            country.searchMemberStatus = (byte) 3;
                                            uIObject.doResetPageData();
                                            break;
                                        case UIHandler.EVENT_COUNTRY_MEMBER_APPLY_ALL_YES /* 7722 */:
                                            Country.doCountryApplyAllDeal(uIHandler, country, true);
                                            break;
                                        case UIHandler.EVENT_COUNTRY_MEMBER_APPLY_ALL_NO /* 7723 */:
                                            Country.doCountryApplyAllDeal(uIHandler, country, false);
                                            break;
                                        default:
                                            switch (i) {
                                                case UIHandler.EVENT_COUNTRY_BUTTON_OpenRecruit /* 7903 */:
                                                    if (country.doCountryRecruit(!country.isOpenRecruit)) {
                                                        UIHandler.updateCountryInfoUI(uIHandler, country, false);
                                                        break;
                                                    }
                                                    break;
                                                case UIHandler.EVENT_COUNTRY_BUTTON_KING_PASS /* 7904 */:
                                                    if (SafeLock.doSafeLockVerify()) {
                                                        if (!country.isKing(GameWorld.myPlayer)) {
                                                            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
                                                        } else {
                                                            GWindow gWindowByEventType4 = uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRY_TAB_WINDOW);
                                                            if (gWindowByEventType4 != null) {
                                                                gWindowByEventType4.setFocus(uIHandler.getGWidgetByEventType(UIHandler.EVENT_COUNTRY_TAB_MEMBER));
                                                                UIHandler.updateCountryInfoUI(uIHandler, country, true);
                                                                uIObject.doLoadPageData();
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case UIHandler.EVENT_COUNTRY_BUTTON_TaxRate /* 7905 */:
                                                    if (country.doCountryTaxRateModify()) {
                                                        UIHandler.updateCountryInfoUI(uIHandler, country, false);
                                                    }
                                                    break;
                                                case UIHandler.EVENT_COUNTRY_BUTTON_EnterRate /* 7906 */:
                                                    if (country.doCountryEnterRateModify()) {
                                                        UIHandler.updateCountryInfoUI(uIHandler, country, false);
                                                    }
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case UIHandler.EVENT_COUNTRY_MAIN_MENU_TODAY /* 10501 */:
                                                            UIHandler.createCountryMemberMission(country, (byte) 0);
                                                            break;
                                                        case UIHandler.EVENT_COUNTRY_MAIN_MENU_TOMORROW /* 10502 */:
                                                            UIHandler.createCountryMemberMission(country, (byte) 1);
                                                            break;
                                                        case UIHandler.EVENT_COUNTRY_MAIN_MENU_ASSIGN /* 10503 */:
                                                            UIHandler.createCountryMission(country, uIHandler, (byte) 1, -1);
                                                            break;
                                                        default:
                                                            if (obj instanceof ListPlayer) {
                                                                doMenuButton(uIHandler, i, (Model) obj);
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        Country.doCountryApplyDeal(uIHandler, country, (ListPlayer) obj, false);
    }

    public void processWarTopLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doWarTopEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doWarTopEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Country country;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i == 902 || i == 903) {
            doMenuButton(uIHandler, i);
            return;
        }
        if (i != 14008) {
            if (i != 14090) {
                switch (i) {
                    case UIHandler.EVENT_WARTOP_TAB_PLAYER /* 14002 */:
                    case UIHandler.EVENT_WARTOP_TAB_COUNTRYPLAYER /* 14003 */:
                    case UIHandler.EVENT_WARTOP_TAB_COUNTRY /* 14004 */:
                        UIHandler.updateWarTopUI(uIHandler, country, true);
                        uIObject.getMultipleData(i);
                        break;
                }
                return;
            }
            Country country2 = (Country) getWarTopObjectByWindow(uIHandler);
            if (country2 != null) {
                Country.doViewCountryInfo(country2.id);
                return;
            }
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARTOP_TAB_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        int eventType = gWindowByEventType.focusWidget.getEventType();
        if (eventType == 14002 || eventType == 14003) {
            ListPlayer.doShowPlayerMenu(uIHandler, (ListPlayer) getWarTopObjectByWindow(uIHandler), 12);
        } else if (eventType == 14004) {
            UIHandler.createWarTopCountryMenu(uIHandler, (Country) getWarTopObjectByWindow(uIHandler));
        }
    }

    public static Object getWarTopObjectByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARTOP_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return gWindowByEventType.focusWidget.getObj();
    }

    public void processWarUnionLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Country country = uIObject.getCountry();
        if (i == 134) {
            UIHandler.updateWarUnionUI(uIHandler, country, false);
        } else {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            doWarUnionEvent(uIHandler, actionGWidget.getEventType());
        }
    }

    public static void doWarUnionEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Country country;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i == 902 || i == 903) {
            doMenuButton(uIHandler, i);
            return;
        }
        if (i == 14204) {
            Country.doQuitUnion(country, uIHandler);
            return;
        }
        if (i == 14215) {
            UIHandler.createUnionMyUnionMenu(getMyUnionCountryByUI(uIHandler), uIHandler, country);
            return;
        }
        if (i == 14290) {
            Country myUnionCountryByUI = getMyUnionCountryByUI(uIHandler);
            if (myUnionCountryByUI != null) {
                Country.doViewCountryInfo(myUnionCountryByUI.fightID);
                return;
            }
            return;
        }
        if (i == 30110) {
            Country.doUnionApplyHelp(getMyUnionCountryByUI(uIHandler));
            return;
        }
        if (i == 14209) {
            Country.doCreateUnion(country, uIHandler);
            return;
        }
        if (i == 14210) {
            UIHandler.createUnionWarListMenu(getUnionWarListByUI(uIHandler), uIHandler);
            return;
        }
        if (i == 14223) {
            UIHandler.createUnionListCountry(getUnionListByUI(uIHandler));
            return;
        }
        if (i == 14224) {
            Country unionListByUI = getUnionListByUI(uIHandler);
            if (unionListByUI != null) {
                Country.doAddUnion(unionListByUI, country);
                return;
            }
            return;
        }
        if (i == 30107) {
            Country.doUnionDelMember(country, getMyUnionCountryByUI(uIHandler), uIHandler);
            return;
        }
        if (i != 30108) {
            switch (i) {
                case UIHandler.EVENT_ARMYUNION_TAB_MYUNION /* 14102 */:
                    Country.doGetMyUnion(country);
                    UIHandler.updateWarUnionUI(uIHandler, country, true);
                    break;
                case UIHandler.EVENT_ARMYUNION_TAB_COUNTRYWAR /* 14103 */:
                case UIHandler.EVENT_ARMYUNION_TAB_OTHERWAR /* 14104 */:
                case UIHandler.EVENT_ARMYUNION_TAB_UNIONLIST /* 14105 */:
                    UIHandler.updateWarUnionUI(uIHandler, country, true);
                    uIObject.getMultipleData(i, true);
                    break;
                default:
                    switch (i) {
                        case UIHandler.EVENT_UNIONLIB_MYUNION_LIB_YES /* 14218 */:
                            Country.doDealApplyUnion(country, getMyUnionCountryByUI(uIHandler), true, uIHandler);
                            break;
                        case UIHandler.EVENT_UNIONLIB_MYUNION_LIB_NO /* 14219 */:
                            Country.doDealApplyUnion(country, getMyUnionCountryByUI(uIHandler), false, uIHandler);
                            break;
                        case UIHandler.EVENT_UNIONLIB_MYUNION_LIB_VIEW /* 14220 */:
                            Country myUnionCountryByUI2 = getMyUnionCountryByUI(uIHandler);
                            if (myUnionCountryByUI2 != null) {
                                Country.doViewCountryInfo(myUnionCountryByUI2.id);
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        Country.doUnionChange(country, getMyUnionCountryByUI(uIHandler), uIHandler);
    }

    public static Country getMyUnionCountryByUI(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_UNIONLIB_MYUNION_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Country) gWindowByEventType.focusWidget.getObj();
    }

    public static Country getUnionListByUI(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_UNIONLIB_UNION_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Country) gWindowByEventType.focusWidget.getObj();
    }

    public static Country getUnionWarListByUI(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_UNIONLIB_WAR_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Country) gWindowByEventType.focusWidget.getObj();
    }

    public void processWarArmyLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Country country;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i == 131) {
            UIHandler.updateCountryArmyBuildUI(uIHandler, country, false);
            return;
        }
        if (i == 132) {
            UIHandler.updateCountryArmySoldierUI(uIHandler, country, false);
            return;
        }
        if (i == 133) {
            uIObject.getPageData();
        } else {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            doWarArmyEvent(uIHandler, actionGWidget.getEventType());
        }
    }

    public static void doWarArmyEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Country country;
        if (uIHandler == null || uIHandler.getType() != 136 || (uIObject = uIHandler.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return;
        }
        if (i == 13628) {
            Country.doSoldierApply();
            return;
        }
        if (i == 13629) {
            UIHandler.createCountryStatusUI(country, (byte) 1);
            return;
        }
        if (i == 13803) {
            UIHandler.createSoldierRankSelect(uIHandler);
            return;
        }
        if (i == 13904) {
            WarBuild warBuildByListWindow = getWarBuildByListWindow(uIHandler);
            if (warBuildByListWindow != null) {
                UIHandler.alertMessage(GameText.getText(15), warBuildByListWindow.getArmyBuildInfo(false), 6, true);
                return;
            }
            return;
        }
        if (i == 13905) {
            UIHandler.createArmyBuildUpdateUI(uIHandler, getWarBuildByListWindow(uIHandler));
            return;
        }
        if (i == 30035) {
            Country.doSoldierDealApply(country, getModelBySoldierWindow(uIHandler), true, uIHandler);
            return;
        }
        if (i == 30036) {
            Country.doSoldierDealApply(country, getModelBySoldierWindow(uIHandler), false, uIHandler);
            return;
        }
        if (i == 30103) {
            Country.doBuildUpdateLevel(country, getWarBuildByListWindow(uIHandler), uIHandler);
            return;
        }
        if (i != 30104) {
            switch (i) {
                case UIHandler.EVENT_ARMYUI_TAB_CMPA /* 13623 */:
                    UIHandler.updateCountryArmyUI(uIHandler, country, true);
                    break;
                case UIHandler.EVENT_ARMYUI_TAB_SOLDIER /* 13624 */:
                    UIHandler.updateCountryArmyUI(uIHandler, country, true);
                    uIObject.doLoadPageData();
                    break;
                case UIHandler.EVENT_ARMYUI_TAB_WAR_PLACE /* 13625 */:
                    Country.doGetBuildList(country);
                    UIHandler.updateCountryArmyUI(uIHandler, country, true);
                    break;
                case UIHandler.EVENT_ARMYUI_TAB_WAR_FIGHT /* 13626 */:
                    UIHandler.createWarUnionUI();
                    GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ARMYUI_TAB_WINDOW);
                    if (gWindowByEventType != null) {
                        gWindowByEventType.setFocus(gWindowByEventType.oldFocusIndex);
                    }
                    break;
                default:
                    switch (i) {
                        case UIHandler.EVENT_ARMYSOLDIER_APPLY_MENU_ALL_YES /* 13805 */:
                            Country.doSoldierDealApply(country, true, uIHandler);
                            break;
                        case UIHandler.EVENT_ARMYSOLDIER_APPLY_MENU_ALL_NO /* 13806 */:
                            Country.doSoldierDealApply(country, false, uIHandler);
                            break;
                        case UIHandler.EVENT_ARMYSOLDIER_SOLDIER_LIB /* 13807 */:
                            ListPlayer.doShowPlayerMenu(uIHandler, getModelBySoldierWindow(uIHandler), 10);
                            break;
                        case UIHandler.EVENT_ARMYSOLDIER_APPLY_LIB /* 13808 */:
                            ListPlayer.doShowPlayerMenu(uIHandler, getModelBySoldierWindow(uIHandler), 11);
                            break;
                        default:
                            switch (i) {
                                case UIHandler.EVENT_ARMYSOLDIER_TYPE_FIGHT_SOLDIER /* 13810 */:
                                    country.soldierType = (byte) 1;
                                    uIObject.doResetPageData();
                                    break;
                                case UIHandler.EVENT_ARMYSOLDIER_TYPE_MY_APPLY /* 13811 */:
                                    country.soldierType = (byte) 2;
                                    uIObject.doResetPageData();
                                    break;
                                case UIHandler.EVENT_ARMYSOLDIER_TYPE_HELP_APPLY /* 13812 */:
                                    country.soldierType = (byte) 3;
                                    uIObject.doResetPageData();
                                    break;
                                default:
                                    doMenuButton(uIHandler, i, getModelBySoldierWindow(uIHandler));
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        Country.doSoldierDelete(getModelBySoldierWindow(uIHandler), uIHandler);
    }

    private static WarBuild getWarBuildByListWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ARMYBUILD_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (WarBuild) gWindowByEventType.focusWidget.getObj();
    }

    private static Model getModelBySoldierWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ARMYSOLDIER_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Model) gWindowByEventType.focusWidget.getObj();
    }

    private void processCountryWarStatusLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doCountryWarStatusEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doCountryWarStatusEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        CountryWar countryWar;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (countryWar = uIObject.getCountryWar()) == null) {
            return;
        }
        if (i == 14306) {
            UIHandler.updateCountryWarStatusUI(uIHandler);
            return;
        }
        if (i == 14307) {
            CountryWar.doGetViewArmyList(countryWar);
            UIHandler.updateCountryWarStatusUI(uIHandler);
            return;
        }
        if (i != 14315) {
            if (i != 14316) {
                return;
            }
            CountryWar.doGetReportList(countryWar);
            UIHandler.updateCountryWarStatusUI(uIHandler);
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARSTATUS_LIST_WINDOW);
        WarArmy warArmy = (gWindowByEventType == null || gWindowByEventType.focusWidget == null) ? null : (WarArmy) gWindowByEventType.focusWidget.getObj();
        if (warArmy != null) {
            GameWorld.doBattleSeeInter(warArmy.getLeaderID());
        }
    }

    public void processCountryWarCommandLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doCountryWarCommandEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doCountryWarCommandEvent(UIHandler uIHandler, int i) {
        if (uIHandler != null && uIHandler.getType() == 135) {
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARBUFF_LIST_WINDOW);
            WarCommand warCommand = (gWindowByEventType == null || gWindowByEventType.focusWidget == null) ? null : (WarCommand) gWindowByEventType.focusWidget.getObj();
            if (i == 30066) {
                CountryWar.doUseCommand(warCommand);
            } else {
                if (i != 30067) {
                    return;
                }
                UIHandler.alertMessage(GameText.getText(15), warCommand.getInfo(), 20, true);
            }
        }
    }

    public void processCountryWarBuild(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        UIHandler parent = uIHandler.getParent();
        if ((i == 0 && uIHandler.getActionGWidget() == null) || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARBUILD_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        CountryWar.doInsertArmy(parent, gWindowByEventType.focusIndex, uIObject.getWarArmy());
        uIHandler.close();
    }

    public void processMyTeamLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doMyTeamEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doMyTeamEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        if (i == 30057) {
            if (SafeLock.doSafeLockVerify()) {
                CountryWar.doQuitCountryWar(uIObject.getCountryWar());
            }
        } else {
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARTEAM_LIST_WINDOW);
            if (gWindowByEventType != null) {
                doMenuButton(uIHandler, i, (Model) gWindowByEventType.focusWidget.getObj());
            }
        }
    }

    public void processCountryWarArmyListLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        if (i == 121) {
            uIObject.getPageData();
            return;
        }
        if (i == 122) {
            UIHandler.updateCountryWarArmyListUI(uIHandler, false);
            return;
        }
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        if (actionGWidget instanceof GLabel) {
            String text = ((GLabel) actionGWidget).getText();
            if (text.equals(GameText.getText(79))) {
                eventType = UIHandler.EVENT_ALL_WAR_ARMY_DETAIL;
            } else if (text.equals(GameText.getText(155))) {
                eventType = UIHandler.EVENT_ALL_WAR_ARMY_INSERT;
            } else if (text.equals(GameText.getText(GameText.TI_DELETE_ARMY))) {
                eventType = UIHandler.EVENT_ALL_WAR_ARMY_DELETE;
            } else if (text.equals(GameText.getText(154))) {
                eventType = UIHandler.EVENT_ALL_WAR_ARMY_REMOVE;
            }
        }
        if (eventType == 13105) {
            eventType = UIHandler.EVENT_ALL_WAR_ARMY_LIST_MENU;
        }
        doCountryWarArmyListEvent(uIHandler, eventType);
    }

    public static void doCountryWarArmyListEvent(UIHandler uIHandler, int i) {
        if (uIHandler != null && uIHandler.getType() == 131) {
            short subType = uIHandler.getSubType();
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject == null) {
                return;
            }
            CountryWar countryWar = uIObject.getCountryWar();
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WAR_ARMY_LIST_WINDOW);
            WarArmy warArmy = (gWindowByEventType == null || gWindowByEventType.focusWidget == null) ? null : (WarArmy) gWindowByEventType.focusWidget.getObj();
            if (i == 13111 || i == 13112) {
                UIHandler.updateCountryWarArmyListUI(uIHandler, true);
                return;
            }
            if (i == 30050) {
                CountryWar.doAddArmy(uIHandler, countryWar, uIObject.intValue1);
                return;
            }
            if (i == 30051) {
                if (warArmy != null) {
                    warArmy.refreshSprite();
                    UIHandler.createEscortTeamUI(warArmy.getModelArray(), (byte) 1);
                    return;
                }
                return;
            }
            if (i == 30058) {
                UIHandler.createWarBuildSelectMenu(uIHandler);
                return;
            }
            if (i == 30068) {
                UIHandler.createWarArmyPopupMenu(uIHandler, warArmy);
                return;
            }
            switch (i) {
                case UIHandler.EVENT_ALL_WAR_ARMY_REMOVE /* 30062 */:
                    CountryWar.doRemoveArmy(uIHandler, warArmy);
                    break;
                case UIHandler.EVENT_ALL_WAR_ARMY_INSERT /* 30063 */:
                    if (subType == 0) {
                        CountryWar.doInsertArmy(uIHandler, uIObject.intValue2, warArmy);
                    } else if (subType == 1) {
                        UIHandler.createCountryWarOpeBuild(countryWar, warArmy, uIHandler);
                    }
                    break;
                case UIHandler.EVENT_ALL_WAR_ARMY_DELETE /* 30064 */:
                    CountryWar.doDeleteArmy(uIHandler, warArmy);
                    break;
                default:
                    doMenuButton(uIHandler, i);
                    break;
            }
        }
    }

    public void processCountryWarLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doCountryWarEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doCountryWarEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        CountryWar countryWar;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (countryWar = uIObject.getCountryWar()) == null) {
            return;
        }
        int windowBuildPos = CountryWar.getWindowBuildPos(uIHandler.getGWindowByEventType(UIHandler.EVENT_COUNTRYWAR_BUILD_WINDOW));
        if (i != 13009 && i != 13010) {
            if (i == 30050) {
                CountryWar.doAddArmy(uIHandler, countryWar, windowBuildPos);
                return;
            }
            if (i != 30069) {
                switch (i) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        break;
                    default:
                        switch (i) {
                            case UIHandler.EVENT_ALL_WAR_ARMY_MENU /* 30055 */:
                                UIHandler.createMyTeamUI(countryWar);
                                break;
                            case UIHandler.EVENT_ALL_WAR_POWER_MENU /* 30056 */:
                                UIHandler.createWarPowerMenu(uIHandler);
                                break;
                            case UIHandler.EVENT_ALL_WAR_QUIT_MENU /* 30057 */:
                                CountryWar.doQuitCountryWar(countryWar);
                                break;
                        }
                        return;
                }
            } else {
                UIHandler.createCountryWarArmyListUI(countryWar, (byte) 0, windowBuildPos, -1);
            }
            doMenuButton(uIHandler, i);
            return;
        }
        CountryWar.doUIOpeTouchBuild(uIHandler, countryWar, windowBuildPos);
    }

    public static void doCountryWarOtherEvent(UIHandler uIHandler, int i) {
        if (i != 30070) {
            switch (i) {
                case UIHandler.EVENT_ALL_WAR_MY_ARMY /* 30052 */:
                    UIHandler.createMyTeamUI(GameCanvas.countryWar);
                    break;
                case UIHandler.EVENT_ALL_WAR_ARMY_LIST /* 30053 */:
                    UIHandler.createCountryWarArmyListUI(GameCanvas.countryWar, (byte) 1, -1, -1);
                    break;
                case UIHandler.EVENT_ALL_WAR_SOLDIER_ARRAY /* 30054 */:
                    UIHandler.createWarTopUI((byte) 1);
                    break;
                default:
                    switch (i) {
                        case UIHandler.EVENT_ALL_WAR_EMBATTLE /* 30059 */:
                            UIHandler.createCountryWarStatusUI(GameCanvas.countryWar);
                            break;
                        case UIHandler.EVENT_ALL_WAR_READY_ARMY_LIST /* 30060 */:
                            UIHandler.createCountryWarArmyListUI(GameCanvas.countryWar, (byte) 1, -1, UIHandler.EVENT_WAR_ARMY_TAB_READY);
                            break;
                        case UIHandler.EVENT_ALL_WAP_SCHEME /* 30061 */:
                            UIHandler.createCountryWarCommandListUI(GameCanvas.countryWar);
                            break;
                    }
                    break;
            }
        }
        if (GameWorld.myPlayer != null) {
            Country.doViewWarCountryInfo(GameWorld.myPlayer.getCountryId());
        }
    }

    public void processActorSellMyList(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ROLE_SELL_WINDOW)) == null || (gWidget = gWindowByEventType.focusWidget) == null) {
            return;
        }
        Player player = (Player) gWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 11190 || eventType == 11191) {
            ListPlayer.doActorSellMyMenuAction(uIHandler, player, eventType);
        }
    }

    public void processActorBuyList(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ACTOR_BUY_LIST_WINDOW)) == null || ((UIObject) uIHandler.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (gWindowByEventType.oldFocusIndex == gWindowByEventType.focusIndex && actionGWidget.getEventType() == 20414) {
            eventType = UIHandler.EVENT_ACTOR_BUY_LIB;
        }
        doActorBuyEvent(uIHandler, eventType);
    }

    public static void doActorBuyEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        boolean zDoActorSellBuy;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        ListPlayer listPlayer = uIObject.getListPlayer();
        if (i != 11289) {
            if (i == 20404) {
                ListPlayer.doActorSelectSex(uIHandler, listPlayer, uIHandler.getGWidgetByEventType(UIHandler.EVENT_ACTOR_BUY_SEX_SELECT));
            } else if (i == 20406) {
                ListPlayer.doActorSelectSort(uIHandler, listPlayer, uIHandler.getGWidgetByEventType(UIHandler.EVENT_ACTOR_BUY_SORT_SELECT));
            } else if (i == 20409) {
                ListPlayer.doSeeActorSell(uIHandler, listPlayer, getActorSellBuyWindowFocusIndex(uIHandler));
                UIHandler.updateActorBuyListUI(uIHandler, false);
            } else if (i == 20401) {
                ListPlayer.doSeeActorSell(uIHandler, listPlayer, getActorSellBuyWindowFocusIndex(uIHandler));
            } else if (i == 20402) {
                ListPlayer.doActorSelectJob(uIHandler, listPlayer, uIHandler.getGWidgetByEventType(UIHandler.EVENT_ACTOR_BUY_JOB_SELECT));
            } else if (i == 20413) {
                zDoActorSellBuy = listPlayer.doActorSearchType(uIHandler);
            } else if (i == 20414) {
                UIHandler.updateActorBuyListUI(uIHandler, false);
            } else {
                doMenuButton(uIHandler, i);
            }
            zDoActorSellBuy = false;
        } else {
            zDoActorSellBuy = listPlayer.doActorSellBuy(getActorSellBuyWindowFocusIndex(uIHandler));
            if (zDoActorSellBuy) {
                UIHandler.alertMessage(GameText.STR_ACTOR_BUY_PLAYER_SUCCESS);
            }
        }
        if (!zDoActorSellBuy || uIHandler == null) {
            return;
        }
        uIObject.getPageData();
        UIHandler.updateActorBuyListUI(uIHandler, false);
    }

    public static int getActorSellBuyWindowFocusIndex(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ACTOR_BUY_LIST_WINDOW);
        if (gWindowByEventType == null) {
            return 0;
        }
        return gWindowByEventType.focusIndex;
    }

    public void processSeeAchieveListLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || ((UIObject) uIHandler.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doSeeAchieveEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doSeeAchieveEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Achieve achieve = uIObject.getAchieve();
        if (i == 20602) {
            achieve.setCheckType((byte) 1);
            uIObject.doResetPageData();
            UIHandler.updatedataToSeeAchieveUI(uIHandler);
            return;
        }
        if (i == 20603) {
            if (achieve.isOtherAchieveFirstRequest) {
                UIHandler.alertMessage(GameText.STR_SEE_ACHIEVE_EXPLAIN);
                achieve.isOtherAchieveFirstRequest = false;
            }
            achieve.setCheckType((byte) 2);
            uIObject.doResetPageData();
            UIHandler.updatedataToSeeAchieveUI(uIHandler);
            return;
        }
        if (i == 20605) {
            UIHandler.alertMessage(GameText.STR_SEE_ACHIEVE_EXPLAIN);
        } else if (i == 20607) {
            getSeeAchieveWindowFocusIndex(uIHandler);
        } else {
            doMenuButton(uIHandler, i);
        }
    }

    public static void getSeeAchieveWindowFocusIndex(UIHandler uIHandler) {
        GWidget gWidget;
        Achieve achieve;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_SEE_ACHIEVE_LIST_WINDOW);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || (achieve = (Achieve) gWidget.getObj()) == null) {
            return;
        }
        String name = achieve.getName();
        if (name.indexOf("%") != -1) {
            String[] strArrSplit = Tool.split(achieve.getName(), "%");
            name = strArrSplit[0] + strArrSplit[1];
        }
        UIHandler.alertMessage(name, achieve.getSimpleDesc(), 20, true);
    }

    public void processLotteryDrawLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doLotteryDraw(uIHandler, actionGWidget.getEventType());
    }

    public static void doLotteryDraw(UIHandler uIHandler, int i) {
        UIObject uIObject;
        LotteryDraw lotteryDraw;
        if (uIHandler == null || uIHandler.getType() != 209 || (uIObject = uIHandler.getUIObject()) == null || (lotteryDraw = uIObject.getLotteryDraw()) == null) {
            return;
        }
        uIHandler.getSubType();
        if (i == 902 || i == 903) {
            doMenuButton(uIHandler, i);
            return;
        }
        if (i == 11307) {
            if (lotteryDraw.openStatus == -3) {
                UIHandler.alertMessage(GameText.STR_LOTTERY_DRAW_NOT_OPEN);
                return;
            } else {
                lotteryDraw.doLotteryDrawView(uIHandler, false);
                return;
            }
        }
        if (i == 20905) {
            if (lotteryDraw.item != null) {
                lotteryDraw.item.doViewItem();
            }
        } else {
            if (i == 20908) {
                LotteryDraw.doSeeLotteryDrawNowPlayerInfo(uIHandler, lotteryDraw, getLotteryDrawWindowFocusIndex(uIHandler));
                return;
            }
            if (i == 20910) {
                UIHandler.alertMessage(lotteryDraw.doSeeHistoryReward(lotteryDraw, getLotteryDrawWindowFocusIndex(uIHandler)));
                return;
            }
            if (i == 21002) {
                LotteryDraw.doSeeLotteryDrawHistoryPlayerInfo(uIHandler, lotteryDraw, getLotteryDrawHistoryWindowFocusIndex(uIHandler));
            } else if (i == 20902 || i == 20903) {
                UIHandler.updateDataToLotteryDrawUI(uIHandler, true);
                uIObject.getMultipleData(i, true);
            }
        }
    }

    public static int getLotteryDrawWindowFocusIndex(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_LOTTERY_DRAW_LIST_WINDOW);
        if (gWindowByEventType == null) {
            return 0;
        }
        return gWindowByEventType.focusIndex;
    }

    public static int getLotteryDrawHistoryWindowFocusIndex(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_LOTTERY_DRAW_HISTORY_WINDOW);
        if (gWindowByEventType == null) {
            return 0;
        }
        return gWindowByEventType.focusIndex;
    }

    public void processMasterListLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getGWindowByEventType(UIHandler.EVENT_MASTER_LIST_WINDOW) == null || ((UIObject) uIHandler.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doMasterList(uIHandler, actionGWidget.getEventType());
    }

    public static void doMasterList(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        ListPlayer listPlayer = uIObject.getListPlayer();
        if (i == 11304) {
            ListPlayer.doMasterListAcceptInfo(uIHandler);
            return;
        }
        if (i == 20802) {
            ListPlayer.doMasterSelectJob(uIHandler, listPlayer, uIHandler.getGWidgetByEventType(UIHandler.EVENT_MASTER_LIST_SELECT_JOB));
            return;
        }
        if (i == 20804) {
            ListPlayer.doMasterSelectStatus(uIHandler, listPlayer, uIHandler.getGWidgetByEventType(UIHandler.EVENT_MASTER_LIST_SELECT_STATUS));
        } else if (i == 20805) {
            ListPlayer.doSeeMasterInfo(uIHandler, listPlayer, getMasterWindowFocusIndex(uIHandler));
        } else {
            doMenuButton(uIHandler, i);
        }
    }

    public static int getMasterWindowFocusIndex(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_MASTER_LIST_WINDOW);
        if (gWindowByEventType == null) {
            return 0;
        }
        return gWindowByEventType.focusIndex;
    }

    public void processRankListLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || ((GWindow) uIHandler.getGWidgetByEventType(UIHandler.EVENT_RANK_LIST_WINDOW)) == null || ((UIObject) uIHandler.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doRankEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doRankEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        InfoData infoData = uIObject.getInfoData();
        if (i == 20202) {
            InfoData.doRankSelectType(uIHandler, infoData, uIHandler.getGWidgetByEventType(UIHandler.EVENT_RANK_CONTENT_TYPE1));
            return;
        }
        if (i == 20204) {
            InfoData.doRankSelectSubType(uIHandler, infoData, uIHandler.getGWidgetByEventType(UIHandler.EVENT_RANK_CONTENT_TYPE2));
            return;
        }
        if (i == 20206) {
            InfoData.doSeeMyRank(infoData);
        } else if (i == 20210) {
            InfoData.doSeeRankPlayer(uIHandler, infoData, getRankWindowFocusIndex(uIHandler));
        } else {
            doMenuButton(uIHandler, i);
        }
    }

    public static int getRankWindowFocusIndex(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_RANK_LIST_WINDOW);
        if (gWindowByEventType == null) {
            return 0;
        }
        return gWindowByEventType.focusIndex;
    }

    public void processSkyArenaLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doSkyArenaEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doSkyArenaEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || uIObject.getSkyarena() == null) {
            return;
        }
        switch (i) {
            case UIHandler.EVENT_SKYARENA_DEFIER_MENU /* 11709 */:
                SkyArena.doSkyArenaPK();
                break;
            case UIHandler.EVENT_SKYARENA_GUARDIAN_INFO /* 11710 */:
                SkyArena.doSkyArenaWatchInfo((byte) 2);
                break;
            case UIHandler.EVENT_SKYARENA_PROGRESS_MENU /* 11711 */:
                SkyArena.doSkyArenaWatchInfo((byte) 1);
                break;
            case UIHandler.EVENT_SKYARENA_NOW_LAYER /* 11712 */:
            default:
                doMenuButton(uIHandler, i);
                break;
            case UIHandler.EVENT_SKYARENA_QUIT /* 11713 */:
                SkyArena.doSkyArenaExit();
                break;
        }
    }

    public void processArenaLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doArenaEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doArenaEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Arena arena;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (arena = uIObject.getArena()) == null) {
            return;
        }
        if (i == 20502) {
            Arena.doPointMenu(arena);
            return;
        }
        if (i == 20503) {
            Arena.doArenaExit();
            return;
        }
        if (i == 20506) {
            Player arenaBossByWindow = getArenaBossByWindow(uIHandler);
            if (arenaBossByWindow == null || arenaBossByWindow.arenaStutas == Arena.STATUS_NONE) {
                return;
            }
            ListPlayer.doShowPlayerMenu(uIHandler, arenaBossByWindow, 18);
            return;
        }
        if (i == 20513) {
            Player arenaBossByWindow2 = getArenaBossByWindow(uIHandler);
            if (arenaBossByWindow2 != null) {
                if (arenaBossByWindow2.arenaStutas == Arena.STATUS_NONE) {
                    Arena.doArenaPK(arenaBossByWindow2, arenaBossByWindow2.getId());
                    return;
                } else {
                    if (arenaBossByWindow2.arenaStutas == Arena.STATUS_PK) {
                        GameWorld.doBattleSeeInter(arenaBossByWindow2.getId());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        switch (i) {
            case UIHandler.EVENT_ATHLETICS_UPDATE_LIST /* 20515 */:
                Arena.doUpdateArenaNearActorList();
                break;
            case UIHandler.EVENT_ATHLETICS_QUICK_PK /* 20516 */:
                Arena.doArenaPK(null, -1);
                break;
            case UIHandler.EVENT_ATHLETICS_RANDOM_WATCH /* 20517 */:
                Arena.doArenaWatch();
                break;
            case UIHandler.EVENT_ATHLETICS_SHOW_ALL /* 20518 */:
                if (uIObject.intValue1 == Arena.STATUS_NONE) {
                    uIObject.intValue1 = Arena.STATUS_PK;
                } else if (uIObject.intValue1 == Arena.STATUS_PK) {
                    uIObject.intValue1 = Arena.STATUS_NONE;
                }
                uIObject.doResetPageData();
                break;
            default:
                doMenuButton(uIHandler, i);
                break;
        }
    }

    public static Player getArenaBossByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(20501)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Player) gWindowByEventType.focusWidget.getObj();
    }

    public void processTeamBossLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doTeamBossEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doTeamBossEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        TeamBoss teamBoss;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (teamBoss = uIObject.getTeamBoss()) == null) {
            return;
        }
        if (i == 20002) {
            UIHandler.alertMessage(teamBoss.getIntegralInfo());
            return;
        }
        if (i == 20003) {
            TeamBoss.doTeamBossQuit();
            return;
        }
        if (i == 20007) {
            TeamBoss.doFight_1(uIHandler, getBossByUIWindow(uIHandler));
            return;
        }
        switch (i) {
            case UIHandler.EVENT_ALL_TEAMBOSS_ENTER_FIGHT /* 30201 */:
                TeamBoss.doFight_2(teamBoss, getBossByUIWindow(uIHandler));
                break;
            case UIHandler.EVENT_ALL_TEAMBOSS_CONTINUE_FIGHT /* 30202 */:
                TeamBoss.doFight_2(teamBoss, getBossByUIWindow(uIHandler));
                break;
            case UIHandler.EVENT_ALL_TEAMBOSS_QUIT_FIGHT /* 30203 */:
                TeamBoss.doQuitFight();
                break;
            default:
                doMenuButton(uIHandler, i);
                break;
        }
    }

    public static Boss getBossByUIWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_TEAMBOSS_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Boss) gWindowByEventType.focusWidget.getObj();
    }

    public void processCountryBossLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        doCountryBossEvent(uIHandler, actionGWidget.getEventType());
    }

    public static void doCountryBossEvent(UIHandler uIHandler, int i) {
        UIObject uIObject;
        CountryBoss countryBoss;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (countryBoss = uIObject.getCountryBoss()) == null) {
            return;
        }
        if (i == 12002) {
            UIHandler.alertMessage(countryBoss.getBattleLog());
            return;
        }
        if (i == 12003) {
            CountryBoss.doCountryBossQuit();
            return;
        }
        if (i == 12013) {
            CountryBoss.doFightAsk(uIHandler, getCountryBossByUIWindow(uIHandler));
            return;
        }
        if (i == 12014) {
            UIHandler.alertMessage(countryBoss.getBattleResource());
            return;
        }
        switch (i) {
            case UIHandler.EVENT_ALL_TEAMBOSS_ENTER_FIGHT /* 30201 */:
                CountryBoss.doFight(countryBoss, getCountryBossByUIWindow(uIHandler));
                break;
            case UIHandler.EVENT_ALL_TEAMBOSS_CONTINUE_FIGHT /* 30202 */:
                CountryBoss.doFight(countryBoss, getCountryBossByUIWindow(uIHandler));
                break;
            case UIHandler.EVENT_ALL_TEAMBOSS_QUIT_FIGHT /* 30203 */:
                CountryBoss.doQuitFight();
                break;
            default:
                doMenuButton(uIHandler, i);
                break;
        }
    }

    public static Boss getCountryBossByUIWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_COUNTRYBOSS_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Boss) gWindowByEventType.focusWidget.getObj();
    }

    public void processShopLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        if (i == 151) {
            UIHandler.updateShopUI(uIHandler, false);
        } else {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            doShopEvent(uIHandler, actionGWidget.getEventType());
        }
    }

    public static void doShopEvent(UIHandler uIHandler, int i) {
        if (uIHandler != null && uIHandler.getType() == 201) {
            uIHandler.getSubType();
            if (i == 902 || i == 903) {
                doMenuButton(uIHandler, i);
                return;
            }
            if (i == 11183) {
                GameWorld.doItemCombin_1(uIHandler, getShopItemByWindow(uIHandler));
                return;
            }
            if (i == 11184) {
                GameWorld.doItemCombin_2(uIHandler, getShopItemByWindow(uIHandler));
                return;
            }
            if (i == 11187) {
                GameWorld.doIntegralBuy(uIHandler, getShopItemByWindow(uIHandler));
                return;
            }
            if (i == 11195) {
                PetComposite.doPetCompositeSelectMenu(uIHandler, getPetCompositeByWindow(uIHandler));
                return;
            }
            if (i != 11517) {
                if (i != 20108) {
                    return;
                }
                UIHandler.updateShopUI(uIHandler, false);
            } else {
                int iCreatInputNumUI = UseByOneKey.creatInputNumUI();
                if (iCreatInputNumUI != 0) {
                    GameWorld.doItemCombinByOneKey_2(uIHandler, getShopItemByWindow(uIHandler), iCreatInputNumUI);
                }
            }
        }
    }

    public static ShopItem getShopItemByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_SPECIAL_SHOP_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (obj instanceof ShopItem) {
            return (ShopItem) obj;
        }
        return null;
    }

    public static PetComposite getPetCompositeByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_SPECIAL_SHOP_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (obj instanceof PetComposite) {
            return (PetComposite) obj;
        }
        return null;
    }

    public void processPlayerCardLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i == 1) {
            GameView.clearPlayerCardImageSet();
            uIHandler.close();
        } else {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            doPlayerCard(uIHandler, actionGWidget.getEventType());
        }
    }

    public static void doPlayerCard(UIHandler uIHandler, int i) {
        String strDotakeScreenShot;
        if (uIHandler == null) {
            return;
        }
        if (i == 11308) {
            if (GameWorld.gameMap.m_bbGraphics != null && GameWorld.gameMap.m_bbImage != null) {
                try {
                    GameCanvas.g = GameWorld.gameMap.m_bbGraphics;
                    UIHandler.drawAll(GameCanvas.g);
                    GameWorld.gameMap.setTag((byte) 2, true);
                } catch (Exception unused) {
                }
                strDotakeScreenShot = com.lori.common.Tool.dotakeScreenShot(GameWorld.gameMap.m_bbImage, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
            } else {
                strDotakeScreenShot = "";
            }
            MessageFrame.clearUIMsgFrame(uIHandler.getFrameContainer());
            doMicroBlogShareMenu(uIHandler, strDotakeScreenShot);
            return;
        }
        doMenuButton(uIHandler, i);
    }

    public static void doMicroBlogShareMenu(UIHandler uIHandler, String str) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        uIObject.strValue = str;
        new Vector();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        for (int i = 0; i < 2; i++) {
            vector.addElement(new Integer(i));
            vector2.addElement(new Integer(-1));
        }
        UIHandler.createChoiceMenu2(menuStr, vector, Utilities.getMenuWidth(menuStr) + 20, getUIActionInstance(), (short) 47, uIHandler);
    }

    public static void doMicroBlogShareSelect(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || i != 0) {
            return;
        }
        com.lori.common.Tool.microBlogShare(i, uIObject.strValue);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        switch (uIHandler.getType()) {
            case 2:
                processPlayerEquipLayer(uIHandler, i);
                break;
            case 4:
                processEquipPopLayer(uIHandler, i);
                break;
            case 7:
                processTipsInfoChangeState(uIHandler, i);
                break;
            case 13:
                processTitleChoiceMenu(uIHandler, i);
                break;
            case 14:
                processTwiceSureLayer(uIHandler, i);
                break;
            case 15:
                processAreaMessageWinLayer(uIHandler, i);
                break;
            case 16:
            case 304:
                processChoiceMenuByVectorList(uIHandler, i);
                break;
            case 21:
                processKeyTwiceSureLayer(uIHandler, i);
                break;
            case 35:
                processWorldItemLayer(uIHandler, i);
                break;
            case 36:
                processSkillShopLayer(uIHandler, i);
                break;
            case 37:
                processPlayerMissionListLayer(uIHandler, i, null);
                break;
            case 41:
                processKeyShopLayer(uIHandler, i);
                break;
            case 42:
                processShopItemLayer(uIHandler, i);
                break;
            case 43:
                processMailLayer(uIHandler, i);
                break;
            case 44:
                processMailListLayer(uIHandler, i);
                break;
            case 46:
                processMissionLayer(uIHandler, i);
                break;
            case 54:
                processMailSendLayer(uIHandler, i);
                break;
            case 55:
                processMailReceLayer(uIHandler, i);
                break;
            case 60:
                processRelationListLayer(uIHandler, i);
                break;
            case 61:
                processMercenaryListLayer(uIHandler, i);
                break;
            case 63:
                processCityInfoLayer(uIHandler, i);
                break;
            case 64:
                processChatMsgLayer(uIHandler, i);
                break;
            case 66:
                processChatMsgChannelLayer(uIHandler, i);
                break;
            case 68:
            case 207:
                processGoodsLayer(uIHandler, i);
                break;
            case 72:
                processSeePlayerLayer(uIHandler, i);
                break;
            case 73:
                processNearPlayerLayer(uIHandler, i);
                break;
            case 74:
                processCountryInfoLayer(uIHandler, i);
                break;
            case 76:
                processCountryMemberLayer(uIHandler, i);
                break;
            case 79:
                processCountryStatusLayer(uIHandler, i);
                break;
            case 81:
            case 305:
                processActivityListLayer(uIHandler, i);
                break;
            case 82:
                processMonsterListLayer(uIHandler, i);
                break;
            case 83:
                processPhotoCommentListLayer(uIHandler, i);
                break;
            case 84:
                processPhotoAlbumsListLayer(uIHandler, i);
                break;
            case 85:
                processPhotoViewLayer(uIHandler, i);
                break;
            case 86:
                processPhotoListLayer(uIHandler, i);
                break;
            case 87:
                processSystemSetLayer(uIHandler, i);
                break;
            case 88:
                processSettingLayer(uIHandler, i);
                break;
            case 89:
                processEscortRobLayer(uIHandler, i);
                break;
            case 90:
                processEscortLayer(uIHandler, i);
                break;
            case 91:
                processAchieveManageLayer(uIHandler, i);
                break;
            case 92:
                processAchieveListLayer(uIHandler, i);
                break;
            case 93:
                processEscortTeamLayer(uIHandler, i);
                break;
            case 94:
                processPlayerCardLayer(uIHandler, i);
                break;
            case 95:
                processStorageLayer(uIHandler, i);
                break;
            case 96:
                processBagOperateLayer(uIHandler, i, null);
                break;
            case 97:
                processCountryMissionLayer(uIHandler, i);
                break;
            case 98:
                processCountryAssignMemLayer(uIHandler, i);
                break;
            case 102:
                processPayInfoListLayer(uIHandler, i);
                break;
            case 103:
                processCountryDonateLayer(uIHandler, i);
                break;
            case 104:
                processPlayerEventLayer(uIHandler, i);
                break;
            case 107:
                processTouristLayer(uIHandler, i);
                break;
            case 111:
                processNewEscortLayer(uIHandler, i);
                break;
            case 112:
                processNewEscortRobLayer(uIHandler, i);
                break;
            case 114:
                processServiceMailReceLayer(uIHandler, i);
                break;
            case 115:
                processPayAchieve(uIHandler, i);
                break;
            case 116:
                processPayDescribe(uIHandler, i);
                break;
            case 117:
                processSkyArenaLayer(uIHandler, i);
                break;
            case 118:
                processOpenVip(uIHandler, i);
                break;
            case 119:
                processCopy(uIHandler, i);
                break;
            case 120:
                processCountryBossLayer(uIHandler, i);
                break;
            case 121:
                processPetCompostieData(uIHandler, i);
                break;
            case 122:
                processAdvertisement(uIHandler, i);
                break;
            case 123:
                processPetRaiders(uIHandler, i);
                break;
            case 124:
                processMountRaiders(uIHandler, i);
                break;
            case 125:
                processPlayerRaiders(uIHandler, i);
                break;
            case 126:
                processPlayerRaidersComment(uIHandler, i);
                break;
            case 128:
                processFurnace(uIHandler, i);
                break;
            case 129:
                processFurnaceItemList(uIHandler, i);
                break;
            case 130:
                processCountryWarLayer(uIHandler, i);
                break;
            case 131:
                processCountryWarArmyListLayer(uIHandler, i);
                break;
            case 132:
                processCountryWarBuild(uIHandler, i);
                break;
            case 133:
                processMyTeamLayer(uIHandler, i);
                break;
            case 135:
                processCountryWarCommandLayer(uIHandler, i);
                break;
            case 136:
                processWarArmyLayer(uIHandler, i);
                break;
            case 140:
                processWarTopLayer(uIHandler, i);
                break;
            case 141:
                processWarUnionLayer(uIHandler, i);
                break;
            case 143:
                processCountryWarStatusLayer(uIHandler, i);
                break;
            case 160:
                processLoginLotteryDraw(uIHandler, i);
                break;
            case 161:
                processChatUp(uIHandler, i);
                break;
            case 162:
                processOnLineReWard(uIHandler, i);
                break;
            case 163:
                processPetGuide(uIHandler, i);
                break;
            case 164:
                processMountGuide(uIHandler, i);
                break;
            case 165:
                processPetEvolve(uIHandler, i);
                break;
            case 166:
                processAutoSell(uIHandler, i);
                break;
            case 167:
                processChangeActivity(uIHandler, i);
                break;
            case 168:
                processEnchant(uIHandler, i);
                break;
            case 171:
                processColorBox(uIHandler, i);
                break;
            case 173:
                processNewArena(uIHandler, i);
                break;
            case 174:
                processIdentify(uIHandler, i);
                break;
            case 175:
                processNewArenaRank(uIHandler, i);
                break;
            case 176:
                processNewArenaReward(uIHandler, i);
                break;
            case 183:
                processGuessGame(uIHandler, i);
                break;
            case 184:
                processCostReward(uIHandler, i);
                break;
            case 185:
                processwaterPipeGame(uIHandler, i);
                break;
            case 200:
                processTeamBossLayer(uIHandler, i);
                break;
            case 201:
                processShopLayer(uIHandler, i);
                break;
            case 202:
                processRankListLayer(uIHandler, i);
                break;
            case 203:
                processActorSellMyList(uIHandler, i);
                break;
            case 204:
                processActorBuyList(uIHandler, i);
                break;
            case 205:
                processArenaLayer(uIHandler, i);
                break;
            case 206:
                processSeeAchieveListLayer(uIHandler, i);
                break;
            case 208:
                processMasterListLayer(uIHandler, i);
                break;
            case 209:
                processLotteryDrawLayer(uIHandler, i);
                break;
            case 211:
                processWorldPanelLayer(uIHandler, i);
                break;
            case 212:
                processWorldGridLayer(uIHandler, i);
                break;
            case 213:
                processMainMenu(uIHandler, i);
                break;
            case 214:
                processServerListLayer(uIHandler, i);
                break;
            case 215:
            case 217:
                processLoginUIAction(uIHandler, i);
                break;
            case 216:
                processPlayerListAction(uIHandler, i);
                break;
            case UIDefine.TYPE_WISH_LIST /* 223 */:
                processMarryWishLayer(uIHandler, i);
                break;
            case 300:
                processCreatePlayerAction(uIHandler, i);
                break;
            case 301:
                processlinkUpGame(uIHandler, i);
                break;
            case 302:
                processfilpGame(uIHandler, i);
                break;
            case 307:
                processReportStatementLayer(uIHandler, i);
                break;
            case 308:
                processPayTypeInfoListLayer(uIHandler, i);
                break;
            case UIDefine.TYPE_DISCOUNT_SHOPITEM /* 309 */:
                processDiscountShopItemLayer(uIHandler, i);
                break;
            case UIDefine.TYPE_VIP_UPGRADE /* 310 */:
                processVIPUpgradeLayer(uIHandler, i);
                break;
            case UIDefine.TYPE_RED_PACKET /* 311 */:
                processRedPacketLayer(uIHandler, i);
                break;
            case UIDefine.TYPE_NOTICE /* 312 */:
                processNoticeLayer(uIHandler, i);
                break;
            case UIDefine.TYPE_TALENT /* 313 */:
                processTalentLayer(uIHandler, i);
                break;
            case UIDefine.TYPE_DAILY /* 314 */:
                processDailyLayer(uIHandler, i);
                break;
            case 316:
                processFeedbackAppLayer(uIHandler, i);
                break;
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        uIHandler.close();
    }

    public static void processPayDescribeLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Player player = GameWorld.myPlayer;
        PayDescribe paydescribe = uIObject.getPaydescribe();
        Vector vector = paydescribe.achievementInfo;
        PayDescribe payDescribe = !vector.isEmpty() ? (PayDescribe) vector.elementAt(0) : null;
        if (i != 11320) {
            if (i != 11603) {
                if (i == 11608) {
                    if (player.getLevel() < paydescribe.reqLevel) {
                        UIHandler.alertMessage(Utilities.manageString(GameText.STR_PAY_DESCRIBE_LEVEL, ((int) paydescribe.reqLevel) + ""));
                        return;
                    }
                    if (payDescribe == null || paydescribe.chargeMoney < payDescribe.gainValue || vector.isEmpty() || payDescribe.gainValue <= 0) {
                        if (UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText.STR_GET_ACHIEVE_PAY_ASK, GameText.STR_YES, "Không", 3) == 10) {
                            UIHandler.closeAllUI();
                            UIHandler.createPayInfoListUI();
                            return;
                        }
                        return;
                    }
                    if (Achieve.doAchieveGainRewardMsg(payDescribe.achieveID, payDescribe.category)) {
                        paydescribe.achievementInfo.removeElement(payDescribe);
                        UIHandler.updateDataToPayDescribe(uIHandler, 0, false);
                        return;
                    }
                    return;
                }
                if (i != 11617) {
                    switch (i) {
                        case UIDefine.EVENT_PAY_DESCRIBE_RECHARGE /* 11610 */:
                            UIHandler.createPayInfoListUI();
                            uIHandler.close();
                            break;
                    }
                    return;
                }
                PayDescribe payDescribeUIWindow = getPayDescribeUIWindow(uIHandler);
                if (payDescribeUIWindow != null) {
                    if (payDescribeUIWindow.isCanGet()) {
                        if (Achieve.doAchieveGainRewardMsg(payDescribeUIWindow.achieveID, payDescribeUIWindow.category)) {
                            PayDescribe.doPayDesList(uIHandler);
                            return;
                        }
                        return;
                    } else {
                        if (payDescribeUIWindow.item != null) {
                            UIHandler.alertMessage(PowerString.makeColorString(payDescribeUIWindow.item.name, Define.getGradeColor(payDescribeUIWindow.item.grade)) + "\n" + payDescribeUIWindow.item.getDesc(null));
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            UIHandler.updateDataToPayDescribe(uIHandler, i, true);
            return;
        }
        UIHandler.createPayAchieveUI();
        uIHandler.close();
    }

    public static PayDescribe getPayDescribeUIWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_PAY_DESCRIBE_ITEM_WINODW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (PayDescribe) gWindowByEventType.focusWidget.getObj();
    }

    public void processPayDescribe(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPayDescribeLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPayAchieve(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPayAchieveLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPayAchieveLayer(UIHandler uIHandler, int i) {
        Achieve payAchieveUIWindow;
        if (uIHandler == null || uIHandler.getUIObject() == null) {
            return;
        }
        if (i == 902 || i == 903) {
            doMenuButton(uIHandler, i);
            return;
        }
        if (i == 11502) {
            Achieve payAchieveUIWindow2 = getPayAchieveUIWindow(uIHandler);
            if (payAchieveUIWindow2 != null) {
                payAchieveUIWindow2.doSeePayAchieveItem(uIHandler, false);
                return;
            }
            return;
        }
        if ((i == 11506 || i == 11507) && (payAchieveUIWindow = getPayAchieveUIWindow(uIHandler)) != null) {
            payAchieveUIWindow.doSeePayAchieveItem(uIHandler, true);
        }
    }

    public static Achieve getPayAchieveUIWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_PAY_ACHIEVE_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Achieve) gWindowByEventType.focusWidget.getObj();
    }

    public static void processOpenVip(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processOpenVipLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processOpenVipLayer(UIHandler uIHandler, int i) {
        if (uIHandler == null) {
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_OPEN_VIP_ITEM_WINDOW);
        GTextArea gTextArea = (GTextArea) uIHandler.getGWidgetByEventType(UIDefine.EVENT_OPEN_VIP_EXPLAIN_SHOW);
        Item item = gWindowByEventType != null ? (Item) gWindowByEventType.focusWidget.getObj() : null;
        if (i == 11802) {
            if (item != null) {
                if (item.isVipSignItem()) {
                    UIHandler.alertMessage(item.getVipSignItemInfo(true));
                    return;
                } else {
                    UIHandler.alertMessage(item.getDesc(null));
                    return;
                }
            }
            return;
        }
        if (i == 11805) {
            UIHandler.alertMessage(GameText2.STR_DO_OPEN_VIP_EXPLAIN_INFO);
            return;
        }
        if (i == 11816) {
            gTextArea.setText(GameText2.STR_NO_VIP_INFO1);
            return;
        }
        if (i == 11818) {
            ListPlayer.doOpenVIP(null, uIHandler);
            return;
        }
        if (i != 11819) {
            switch (i) {
                case UIDefine.EVENT_OPEN_VIP_2_3_EXPLAIN /* 11808 */:
                    gTextArea.setText("Đặc quyền VIP2 (chỉ nhân vật này):\n1. Có tất cả Đ.Quyền /c00ff00VIP1/p.\n2. Trên cơ bản VIP1 /c00ff00thêm số lần Vấn Đáp VIP/p.\n3. Có /c00ff00Quà Login Ngày VIP2/p.\n4. Trên cơ bản VIP1 /c00ff00thêm số lần Dung Luyện VIP/p.\n5. Có /c00ff00Shop VIP/p.\n6. Thêm giới hạn bạn bè, DS ẩn.\nĐặc quyền VIP3 (chỉ nhân vật này)\n1. Có tất cả Đ.Quyền /c00ff00VIP2/p.\n2. Trên cơ bản VIP2/c00ff00thêm số lần Vấn Đáp VIP/p.\n3. Có /c00ff00Quà Login Ngày VIP3/p.\n4. Trên cơ bản VIP2/c00ff00thêm số lần Dung Luyện VIP/p.\n");
                    break;
                case UIDefine.EVENT_OPEN_VIP_4_6_EXPLAIN /* 11809 */:
                    gTextArea.setText("Đặc quyền VIP4 (chỉ nhân vật này)\n1. Có tất cả Đ.Quyền /c00ff00VIP3/p.\n2. Có /c00ff00thành tích VIP4/p.\nĐặc quyền VIP5 (chỉ nhân vật này)\n1. Có tất cả Đ.Quyền  /c00ff00VIP4/p.\n2. Có /c00ff00thành tích danh hiệu VIP5/p.\n3. Có /c00ff00biểu tượng màu VIP5/p.\n4. Có /c00ff00Shop VIP/p.\n5. Thêm giới hạn bạn bè, DS ẩn.\n6. Mở khóa/c00ff00vipKho VIP cao (20 ô)/p。\nĐặc quyền VIP6 (chỉ nhân vật này)\n1. Có tất cả Đ.Quyền  /c00ff00VIP5/p.\n2. Có /c00ff00thành tích danh hiệu VIP6/p.\n3. Có /c00ff00biểu tượng màu VIP6/p.\n4. /c00ff00Giao dịch miễn thuế/p.\n5./c00ff00Chat không tốn loa nhỏ/p.\n6. Rút ngắn CD chat /c00ff00kênh TG/p.\n7. Tăng số ô/c00ff00viptrong Kho Vip (20 ô)/p。\n");
                    break;
                case UIDefine.EVENT_OPEN_VIP_7_8_EXPLAIN /* 11810 */:
                    gTextArea.setText("Đặc quyền VIP7 (chỉ nhân vật này)\n1. Có tất cả Đ.Quyền /c00ff00VIP6/p.\n2. Có /c00ff00thành tích danh hiệu VIP7/p.\n3. Có /c00ff00biểu tượng màu VIP7/p.\n4. /c00ff00Cộng số ô kho (12 ô)/p.\n5. Tăng số ô/c00ff00viptrong Kho Vip (20 ô)/p。\nĐặc quyền VIP8 (chỉ nhân vật này)\n1. Có tất cả Đ.Quyền /c00ff00VIP7/p.\n2. Có /c00ff00thành tích danh hiệu VIP8/p.\n3. Có /c00ff00biểu tượng màu VIP8/p.\n4. Có /c00ff00Dùng hàng loạt, hợp thành (bao gồm hợp đá, vé EXP, Phù Ma), tính năng bán/p.\n5. Có /c00ff00Shop VIP/p.\n6. /c00ff00Ưu đãi đạo cụ Shop VIP/p.\n7.Thêm giới hạn bạn bè, DS ẩn.\n8. Tăng số ô/c00ff00viptrong Kho Vip (20 ô)/p。\n");
                    break;
                case UIDefine.EVENT_OPEN_VIP_9_EXPLAIN /* 11811 */:
                    gTextArea.setText(GameText2.STR_NO_VIP_INFO9);
                    break;
            }
            return;
        }
        ListPlayer.doOpenVIPLevelUp(item, uIHandler);
    }

    public static void processPetCompostieData(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPetCompostieDataLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPetCompostieDataLayer(UIHandler uIHandler, int i) {
        Player player;
        PlayerBag playerBag;
        UIObject uIObject;
        PetComposite petcomposite;
        Item item;
        if (uIHandler == null || (player = GameWorld.myPlayer) == null || (playerBag = player.bag) == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_PET_COMPOSITEDATA_LIST_WINDOW) == null || (uIObject = uIHandler.getUIObject()) == null || (petcomposite = uIObject.getPetcomposite()) == null) {
            return;
        }
        if (i == 12103) {
            PetComposite petCompositeDataUIWindow = getPetCompositeDataUIWindow(uIHandler);
            if (petCompositeDataUIWindow != null) {
                if (petCompositeDataUIWindow.ischoice) {
                    petCompositeDataUIWindow.ischoice = false;
                } else {
                    petCompositeDataUIWindow.ischoice = true;
                }
                if (petcomposite.vcompositeList != null) {
                    petcomposite.updateVcompositeList(petCompositeDataUIWindow);
                    uIObject.setPageObjList(petcomposite.vcompositeList);
                    uIObject.setPetcomposite(petcomposite);
                    UIHandler.updateDataToPetCompositeDataUI(uIHandler);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 12105) {
            if (i == 12106) {
                if (PetComposite.doPetCompositeEnSure(petcomposite.pettype, petcomposite.petgrade, petcomposite.getSelectslotposArray(), petcomposite.getEnSureSelectInfo(), petcomposite.petneedmoney1, petcomposite.petneedmoney2, petcomposite.petneedmoney3, petcomposite.petid)) {
                    uIHandler.close();
                    return;
                }
                return;
            }
            doMenuButton(uIHandler, i);
            return;
        }
        PetComposite petCompositeDataUIWindow2 = getPetCompositeDataUIWindow(uIHandler);
        if (petCompositeDataUIWindow2 == null || (item = playerBag.getItem(petCompositeDataUIWindow2.petslotpos)) == null) {
            return;
        }
        MyPet myPet = new MyPet(player);
        myPet.petItem = item;
        if (MyPet.doPetSeeMsg(myPet)) {
            UIHandler.createPetInfoUI(myPet, uIHandler, (byte) 4);
        }
    }

    public static PetComposite getPetCompositeDataUIWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_PET_COMPOSITEDATA_LIST_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (PetComposite) gWindowByEventType.focusWidget.getObj();
    }

    public static void processAdvertisement(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processAdvertisementLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processAdvertisementLayer(UIHandler uIHandler, int i) {
        if (uIHandler == null) {
            return;
        }
        if (i == 5) {
            GameWorld.doLoginServer((byte) 2);
            return;
        }
        if (i == 998) {
            GameWorld.doQuitGame();
            return;
        }
        if (i == 12203) {
            if (GameCanvas.advertisement == null || GameCanvas.advertisement.adcurrentad == null) {
                return;
            }
            Tool.platformRequest(GameCanvas.advertisement.adcurrentad.adUrl);
            return;
        }
        if (i == 12206) {
            GameWorld.doLoginServer((byte) 0);
        } else if (i == 12207) {
            GameWorld.changeStage(5);
        } else {
            doMenuButton(i);
        }
    }

    public static void processPetRaiders(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_PET_RAIDERS_LIST_WINDOW) == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        uIObject.getRaiders();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPetRaidersLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPetRaidersLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        MyPet myPetDoSeeRaidersPet;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Raiders raiders = uIObject.getRaiders();
        if (i == 12302) {
            UIHandler.updateDataToPetRaidersUI(uIHandler);
            Raiders raidersByWindow = getRaidersByWindow(uIHandler);
            if (raidersByWindow == null || raidersByWindow.pet == null) {
                return;
            }
            UIHandler.alertMessage(raidersByWindow.pet.petraidersinfo);
            return;
        }
        if (i != 12306) {
            if (i == 12307) {
                Raiders.doPetRaidersSelectJob(uIHandler, raiders, uIHandler.getGWidgetByEventType(UIDefine.EVENT_PET_RAIDERS_SELECT));
                return;
            } else {
                doMenuButton(uIHandler, i);
                return;
            }
        }
        Raiders raidersByWindow2 = getRaidersByWindow(uIHandler);
        if (raidersByWindow2 == null || raidersByWindow2.pet == null || (myPetDoSeeRaidersPet = MyPet.doSeeRaidersPet(raidersByWindow2.pet.getId())) == null) {
            return;
        }
        myPetDoSeeRaidersPet.petraidersinfo = raidersByWindow2.pet.petraidersinfo;
        myPetDoSeeRaidersPet.refreshWorldSprite();
        UIHandler.createPetInfoUI(myPetDoSeeRaidersPet, uIHandler, (byte) 5);
    }

    public static Raiders getRaidersByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_PET_RAIDERS_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Raiders) gWindowByEventType.focusWidget.getObj();
    }

    public static void processMountRaiders(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_MOUNT_RAIDERS_LIST_WINDOW) == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        uIObject.getMountraiders();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processMountRaidersLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processMountRaidersLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        MountRaiders mountraiders = uIObject.getMountraiders();
        if (i == 12402) {
            UIHandler.updateDataToMountRaidersUI(uIHandler);
            MountRaiders mountRaidersByWindow = getMountRaidersByWindow(uIHandler);
            if (mountRaidersByWindow != null) {
                UIHandler.alertMessage(mountRaidersByWindow.strInfo);
                return;
            }
            return;
        }
        if (i != 12406) {
            if (i == 12407) {
                MountRaiders.doMountRaidersSelectLevel(uIHandler, mountraiders, uIHandler.getGWidgetByEventType(UIDefine.EVENT_MOUNT_RAIDERS_SELECT));
                return;
            } else {
                doMenuButton(uIHandler, i);
                return;
            }
        }
        MountRaiders mountRaidersByWindow2 = getMountRaidersByWindow(uIHandler);
        if (mountRaidersByWindow2 == null || mountRaidersByWindow2.item == null) {
            return;
        }
        UIHandler.alertMessage(mountRaidersByWindow2.item.getDesc(null));
    }

    public static MountRaiders getMountRaidersByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_MOUNT_RAIDERS_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (MountRaiders) gWindowByEventType.focusWidget.getObj();
    }

    public static void processPlayerRaiders(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || ((UIObject) uIHandler.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPlayerRaidersLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPlayerRaidersLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        PlayerRaiders playerraiders = uIObject.getPlayerraiders();
        if (i == 12402) {
            UIHandler.updateDataToMountRaidersUI(uIHandler);
            MountRaiders mountRaidersByWindow = getMountRaidersByWindow(uIHandler);
            if (mountRaidersByWindow != null) {
                UIHandler.alertMessage(mountRaidersByWindow.strInfo);
                return;
            }
            return;
        }
        if (i == 12509) {
            PlayerRaiders playerRaidersByWindow = getPlayerRaidersByWindow(uIHandler);
            if (playerRaidersByWindow != null) {
                UIHandler.createPlayerRaidersCommentUI(playerRaidersByWindow, uIHandler);
                return;
            }
            return;
        }
        if (i != 12510) {
            switch (i) {
                case UIDefine.EVENT_PLAYER_RAIDERS_COMMENT /* 12523 */:
                    if (playerraiders != null && playerraiders.playerraiders != null) {
                        UIHandler.createPlayerRaidersCommentUI(playerraiders.playerraiders, uIHandler);
                        break;
                    }
                    break;
                case UIDefine.EVENT_PLAYER_RAIDERS_DETAIL /* 12524 */:
                    if (playerraiders != null && playerraiders.playerraiders != null) {
                        PlayerRaiders.doSeePlayerInfo(playerraiders.playerraiders.pjob, playerraiders.playerraiders.pid);
                        break;
                    }
                    break;
                case UIDefine.EVENT_PLAYER_RAIDERS_SELECT /* 12525 */:
                    PlayerRaiders.doPlayerraidersSelectJob(uIHandler, playerraiders, uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_RAIDERS_SELECT));
                    break;
                default:
                    doMenuButton(uIHandler, i);
                    break;
            }
            return;
        }
        PlayerRaiders playerRaidersByWindow2 = getPlayerRaidersByWindow(uIHandler);
        if (playerRaidersByWindow2 != null) {
            PlayerRaiders.doSeePlayerInfo(playerRaidersByWindow2.pjob, playerRaidersByWindow2.pid);
        }
    }

    public static PlayerRaiders getPlayerRaidersByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(12501)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (PlayerRaiders) gWindowByEventType.focusWidget.getObj();
    }

    public static void processPlayerRaidersComment(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPlayerRaidersCommentLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPlayerRaidersCommentLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        PlayerRaidersComment playerraidersComment = uIObject.getPlayerraidersComment();
        if (i == 12602) {
            PlayerRaidersComment playerRaidersCommentByWindow = getPlayerRaidersCommentByWindow(uIHandler);
            if (playerRaidersCommentByWindow != null) {
                UIHandler.alertMessage(playerRaidersCommentByWindow.publishname + " : " + playerRaidersCommentByWindow.conent);
                return;
            }
            return;
        }
        if (i == 12604) {
            if (playerraidersComment != null) {
                UIHandler.alertMessage(playerraidersComment.gmcomment);
            }
        } else if (i != 12605) {
            doMenuButton(uIHandler, i);
        } else if (playerraidersComment != null) {
            playerraidersComment.doCommentPlayer(uIHandler);
        }
    }

    public static PlayerRaidersComment getPlayerRaidersCommentByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_PLAYER_RAIDERS_COM_LIST_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (PlayerRaidersComment) gWindowByEventType.focusWidget.getObj();
    }

    public static void processFurnace(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_FURNACE_CRAFTSMAN_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processFurnaceLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processFurnaceLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Furnace furnace;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (furnace = uIObject.getFurnace()) == null) {
            return;
        }
        if (i == 12814) {
            Craftsman craftsmanByWindow = getCraftsmanByWindow(uIHandler);
            if (craftsmanByWindow != null) {
                Furnace.doOpenCraftsmanMenu(uIHandler, craftsmanByWindow);
                return;
            }
            return;
        }
        switch (i) {
            case UIDefine.EVENT_FURNACE_BEGIN /* 12807 */:
                GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_FURNACE_MONEY_WINDOW);
                if (gWindowByEventType != null || gWindowByEventType.focusWidget != null) {
                    Furnace.doOperateFurnace(uIHandler, (Furnace) gWindowByEventType.focusWidget.getObj());
                }
                break;
            case UIDefine.EVENT_FURNACE_SEE_LIST /* 12808 */:
                Furnace.doSeeFurnaceItemLists();
                break;
            case UIDefine.EVENT_FURNACE_ITEM /* 12809 */:
                if (furnace.item != null) {
                    UIHandler.alertMessage(furnace.item.getRewardDesc() + "\n" + furnace.item.getDesc(null));
                }
                break;
            default:
                doMenuButton(uIHandler, i);
                break;
        }
    }

    public static Craftsman getCraftsmanByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_FURNACE_CRAFTSMAN_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        return (Craftsman) gWindowByEventType.focusWidget.getObj();
    }

    public static void processFurnaceItemList(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processFurnaceItemListLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processFurnaceItemListLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget javaChildByEvent;
        Item item;
        if (uIHandler == null || uIHandler.getUIObject() == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_FURNACE_ITEM_LIST_WINDOWS)) == null) {
            return;
        }
        switch (i) {
            case UIDefine.EVENT_FURNACE_ITEM_LIST_LIB_ITEM1 /* 12904 */:
            case UIDefine.EVENT_FURNACE_ITEM_LIST_LIB_ITEM2 /* 12905 */:
            case UIDefine.EVENT_FURNACE_ITEM_LIST_LIB_ITEM3 /* 12906 */:
            case UIDefine.EVENT_FURNACE_ITEM_LIST_LIB_ITEM4 /* 12907 */:
                GLinePanel gLinePanel = (GLinePanel) gWindowByEventType.focusWidget;
                if (gLinePanel != null && (javaChildByEvent = gLinePanel.getJavaChildByEvent(i)) != null && (item = (Item) javaChildByEvent.getObj()) != null) {
                    UIHandler.alertMessage(item.getRewardDesc() + "\n" + item.getDesc(null));
                    break;
                }
                break;
            default:
                doMenuButton(uIHandler, i);
                break;
        }
    }

    public static void processLoginLotteryDraw(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM_WINDOWS) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processLoginLotteryDrawLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processLoginLotteryDrawLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        Object obj;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || uIObject.getLoginLotterDraw() == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM_WINDOWS)) == null) {
            return;
        }
        if (i == 998) {
            GameCanvas.loginLotteryDraw = null;
            GameWorld.changeStage(20);
            return;
        }
        if (i != 11345) {
            switch (i) {
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM1 /* 16002 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM2 /* 16003 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM3 /* 16004 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM4 /* 16005 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM5 /* 16006 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM6 /* 16007 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM7 /* 16008 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM8 /* 16009 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM9 /* 16010 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM10 /* 16011 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM11 /* 16012 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM12 /* 16013 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM13 /* 16014 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM14 /* 16015 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM15 /* 16016 */:
                case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM16 /* 16017 */:
                    GIcon gIcon = (GIcon) uIHandler.getGWidgetByEventType(i);
                    if (gIcon != null && (obj = gIcon.getObj()) != null && (obj instanceof LoginLotteryDraw)) {
                        LoginLotteryDraw loginLotteryDraw = (LoginLotteryDraw) gIcon.getObj();
                        if (loginLotteryDraw.isItem) {
                            UIHandler.alertMessage(loginLotteryDraw.item != null ? PowerString.makeColorString(loginLotteryDraw.item.name, Define.getGradeColor(loginLotteryDraw.item.grade)) + "\n" + loginLotteryDraw.item.getDesc(null) : "");
                        } else {
                            UIHandler.alertMessage(loginLotteryDraw.desc2);
                        }
                    }
                    if (gWindowByEventType.focusWidget != null) {
                        LoginLotteryDraw.index = gWindowByEventType.focusIndex;
                    }
                    break;
                default:
                    doMenuButton(uIHandler, i);
                    break;
            }
            return;
        }
        LoginLotteryDraw.doPlay((byte) 0);
    }

    public static void processChatUp(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processChatUpLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processChatUpLayer(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        ChatUp chatUp;
        if (uIHandler == null || uIHandler.getUIObject() == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_CHAT_UP_WINDOW)) == null) {
            return;
        }
        if (i == 16105) {
            if (gWindowByEventType.focusWidget == null || (chatUp = (ChatUp) gWindowByEventType.focusWidget.getObj()) == null || chatUp.player == null) {
                return;
            }
            GameForm.createPrivateChatForm(chatUp.player, false);
            return;
        }
        doMenuButton(uIHandler, i);
    }

    public static void processOnLineReWard(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processOnLineReWardLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processOnLineReWardLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        OnLineReWard onLineReWard = (OnLineReWard) uIObject.object;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_ONLINE_REWARD_WINDOW);
        if (gWindowByEventType == null || ((GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_ONLINE_REWARD_CURRENT_ITEM)) == null) {
            return;
        }
        if (i == 16201) {
            if (gWindowByEventType.focusWidget != null) {
                OnLineReWardItem onLineReWardItem = (OnLineReWardItem) gWindowByEventType.focusWidget.getObj();
                if (onLineReWard == null || onLineReWardItem == null || onLineReWardItem.getItem() == null) {
                    return;
                }
                UIHandler.alertMessage(PowerString.makeColorString(onLineReWardItem.getItem().name, Define.getGradeColor(onLineReWardItem.getItem().grade)) + "\n" + onLineReWardItem.getItem().getDesc(null));
                return;
            }
            return;
        }
        if (i == 16205) {
            if (onLineReWard != null) {
                onLineReWard.doAllGetReward(uIHandler);
                return;
            }
            return;
        }
        if (i == 16208) {
            if (gWindowByEventType.focusWidget != null) {
                OnLineReWardItem onLineReWardItem2 = (OnLineReWardItem) gWindowByEventType.focusWidget.getObj();
                if (onLineReWard == null || onLineReWardItem2 == null || onLineReWardItem2.getItem() == null) {
                    return;
                }
                onLineReWardItem2.doGetReward(uIHandler);
                return;
            }
            return;
        }
        if (i == 16210) {
            OnLineReWardItem currentReWardItem = onLineReWard.getCurrentReWardItem();
            if (onLineReWard == null || currentReWardItem == null || currentReWardItem.getItem() == null) {
                return;
            }
            UIHandler.alertMessage(PowerString.makeColorString(currentReWardItem.getItem().name, Define.getGradeColor(currentReWardItem.getItem().grade)) + "\n" + currentReWardItem.getItem().getDesc(null));
            return;
        }
        doMenuButton(uIHandler, i);
    }

    public static void processPetGuide(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_PET_LIST_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPetGuideLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPetGuideLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        PetGuide petGuide;
        GWindow gWindowByEventType;
        MyPet myPet;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (petGuide = (PetGuide) uIObject.object) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_PET_LIST_WINDOW)) == null) {
            return;
        }
        if (i == 16302) {
            if (gWindowByEventType.focusWidget != null && (myPet = (MyPet) gWindowByEventType.focusWidget.getObj()) != null) {
                PetGuide.doPetGuideSelect(petGuide.itemslotPos, petGuide.itemid, myPet.getId());
            }
            uIHandler.close();
            return;
        }
        doMenuButton(uIHandler, i);
        UIHandler.updateDatatoPetGuideUI(uIHandler);
    }

    public static void processMountGuide(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processMountGuideLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processMountGuideLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        MountGuide mountGuide;
        GWindow gWindowByEventType;
        Item item;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (mountGuide = (MountGuide) uIObject.object) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_MOUNT_LIST_WINDOW)) == null) {
            return;
        }
        if (i == 16402) {
            if (gWindowByEventType.focusWidget != null && (item = (Item) gWindowByEventType.focusWidget.getObj()) != null) {
                MountGuide.doMountGuideSelect(mountGuide.itemslotPos, mountGuide.itemid, item.id);
            }
            uIHandler.close();
            return;
        }
        doMenuButton(uIHandler, i);
        UIHandler.updateDatatoMountGuideUI(uIHandler);
    }

    public static void processPetEvolve(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processPetEvolveLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processPetEvolveLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        PetEvolve petEvolve;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (petEvolve = (PetEvolve) uIObject.object) == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_EVOLVE_LIST_WINDOW) == null) {
            return;
        }
        if (i == 16502) {
            PetEvolve.doGetPetEvolveSure(uIHandler, petEvolve.petsoltpos, petEvolve.costmoney);
        } else {
            doMenuButton(uIHandler, i);
        }
    }

    public static void processAutoSell(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_AUTO_SELL_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processAutoSellLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processAutoSellLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Player player;
        AutoSellItem autoSellItem;
        GWindow gWindowByEventType;
        Item item;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (player = GameWorld.myPlayer) == null || (autoSellItem = (AutoSellItem) uIObject.object) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_AUTO_SELL_WINDOW)) == null) {
            return;
        }
        if (i == 16603) {
            if (gWindowByEventType.focusWidget == null || (item = (Item) gWindowByEventType.focusWidget.getObj()) == null) {
                return;
            }
            UIHandler.alertMessage(item.getDesc(player));
            return;
        }
        if (i != 16604) {
            if (i == 16606) {
                autoSellItem.doSellItem();
                uIHandler.close();
                return;
            } else {
                doMenuButton(uIHandler, i);
                return;
            }
        }
        if (autoSellItem.vItemLists != null && gWindowByEventType.focusWidget != null && !Tool.isArrayIndexOutOfBounds(gWindowByEventType.focusIndex, autoSellItem.vItemLists)) {
            Item item2 = (Item) autoSellItem.vItemLists.elementAt(gWindowByEventType.focusIndex);
            if (item2 != null) {
                autoSellItem.allpices -= item2.price;
            }
            autoSellItem.vItemLists.removeElementAt(gWindowByEventType.focusIndex);
            if (autoSellItem.vItemLists.size() < 1) {
                uIHandler.close();
                return;
            }
        }
        UIHandler.updateDatatoAutoSellUI(uIHandler);
    }

    public static void processChangeActivity(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_CHARGE_ACTIVITY_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processChangeActivityLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processChangeActivityLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        ChargeActivity chargeActivity;
        GWindow gWindowByEventType;
        ChargeActivity chargeActivity2;
        ChargeActivity chargeActivity3;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null || (chargeActivity = (ChargeActivity) uIObject.object) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_CHARGE_ACTIVITY_WINDOW)) == null) {
            return;
        }
        if (i != 16711) {
            switch (i) {
                case UIDefine.EVENT_CHARGE_ACTIVITY_LIB /* 16702 */:
                case UIDefine.EVENT_CHARGE_ACTIVITY_LIB_ITEM /* 16703 */:
                    if (gWindowByEventType.focusWidget != null && (chargeActivity2 = (ChargeActivity) gWindowByEventType.focusWidget.getObj()) != null && chargeActivity2.item != null) {
                        UIHandler.alertMessage(PowerString.makeColorString(chargeActivity2.item.name, Define.getGradeColor(chargeActivity2.item.grade)) + "\n" + chargeActivity2.item.getDesc(null));
                        break;
                    }
                    break;
                case UIDefine.EVENT_CHARGE_ACTIVITY_LIB_PLAY /* 16704 */:
                    if (gWindowByEventType.focusWidget != null && (chargeActivity3 = (ChargeActivity) gWindowByEventType.focusWidget.getObj()) != null && chargeActivity3.item != null && chargeActivity3.status == 1) {
                        chargeActivity.doGetChargeActivityItem(uIHandler, chargeActivity3.item.id, (byte) gWindowByEventType.focusIndex);
                        break;
                    }
                    break;
                default:
                    doMenuButton(uIHandler, i);
                    break;
            }
            return;
        }
        doMenuButton(UIHandler.EVENT_ALL_MENU_PAY_INFO);
        uIHandler.close();
    }

    public static void processEnchant(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIHandler.EVENT_SPECIAL_SHOP_LIST_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processEnchantLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processEnchantLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Enchant enchant;
        GWindow gWindowByEventType;
        Item item;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null || (enchant = uIObject.getEnchant()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_SPECIAL_SHOP_LIST_WINDOW)) == null) {
            return;
        }
        if (i != 20105) {
            if (i == 20108) {
                UIHandler.updateDatatoEnchantUI(uIHandler);
                return;
            } else {
                doMenuButton(uIHandler, i);
                return;
            }
        }
        if (gWindowByEventType.focusWidget == null || gWindowByEventType.focusWidget.getObj() == null || (item = (Item) gWindowByEventType.focusWidget.getObj()) == null || enchant.item == null) {
            return;
        }
        Enchant.doEnchantItemUse(enchant.item, item, uIHandler);
    }

    public static void processCopy(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_GAME_UPGRADE_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processCopyLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processCopyLayer(UIHandler uIHandler, int i) {
        GameUpGrade gameUpGradeByWindow;
        if (uIHandler == null || uIHandler.getUIObject() == null || GameWorld.myPlayer == null) {
            return;
        }
        if (i == 11902) {
            UIHandler.updateDataToGameUpGradeUIInfo(uIHandler, getGameUpGradeByWindow(uIHandler));
            return;
        }
        if (i != 11903) {
            if (i == 11912 && (gameUpGradeByWindow = getGameUpGradeByWindow(uIHandler)) != null && gameUpGradeByWindow.mapid > 0 && gameUpGradeByWindow.status == 0) {
                GameUpGrade.doGameUpgradeJumpMap(gameUpGradeByWindow.id, gameUpGradeByWindow.stonenum);
                return;
            }
            return;
        }
        GameUpGrade gameUpGradeByWindow2 = getGameUpGradeByWindow(uIHandler);
        if (gameUpGradeByWindow2 != null) {
            Vector vector = new Vector();
            if (gameUpGradeByWindow2.mapid > 0) {
                vector.addElement(GameText.getText(GameText.TI_ENTER));
            }
            vector.addElement(GameText.getText(4));
            UIHandler.createAreaMessageWin(gameUpGradeByWindow2.desc, Tool.getStringArrayByVector(vector), gameUpGradeByWindow2, getUIActionInstance(), (byte) 52, uIHandler);
        }
    }

    public static void processColorBox(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_COLORBOX_ITEM_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processColorBoxLayer(uIHandler, actionGWidget.getEventType());
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x00c2, please report this as an issue */
    public static void processColorBoxLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Player player;
        GIcon gIcon;
        ColorBox colorBox;
        Item item;
        String strMakeColorString;
        String strMakeColorString2;
        boolean z;
        String strManageString;
        Item item2;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        ColorBox colorBox2 = (ColorBox) uIObject.object;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_COLORBOX_ITEM_WINDOW);
        if (gWindowByEventType == null) {
            return;
        }
        UIHandler uIByType = UIHandler.getUIByType(2);
        if (i == 17104 || i == 17105) {
            if (gWindowByEventType.focusWidget != null) {
                GLinePanel gLinePanel = (GLinePanel) gWindowByEventType.focusWidget;
                if (gLinePanel != null && (colorBox = (ColorBox) gLinePanel.getObj()) != null && colorBox.vItemsData != null && (item = (Item) colorBox.vItemsData.elementAt(0)) != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(PowerString.makeColorString(item.name + " X " + ((int) item.quantity), Define.getGradeColor(item.grade)));
                    sb.append("\n");
                    UIHandler.alertMessage(sb.toString() + item.getDesc(null));
                }
                int i2 = 0;
                while (i2 < gWindowByEventType.getChildNum()) {
                    GLinePanel gLinePanel2 = (GLinePanel) gWindowByEventType.getJavaChild(i2);
                    if (gLinePanel2 != null && (gIcon = (GIcon) gLinePanel2.getJavaChildByEvent(UIDefine.EVENT_COLORBOX_ITEM_LIB_ID)) != null) {
                        gIcon.setFocus(i2 == gWindowByEventType.focusIndex);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        if (i == 17109) {
            if (colorBox2 == null || colorBox2.item == null) {
                return;
            }
            if (colorBox2.thatDay < colorBox2.maxDay) {
                if (colorBox2.vColorBox != null) {
                    ColorBox colorBox3 = (ColorBox) colorBox2.vColorBox.lastElement();
                    strMakeColorString = (colorBox3 == null || colorBox3.vItemsData == null || (item2 = (Item) colorBox3.vItemsData.firstElement()) == null) ? "" : PowerString.makeColorString(item2.name, Define.getGradeColor(item2.grade));
                    int i3 = 0;
                    while (true) {
                        if (i3 < colorBox2.vColorBox.size()) {
                            ColorBox colorBox4 = (ColorBox) colorBox2.vColorBox.elementAt(i3);
                            if (colorBox4 != null && colorBox4.isCanGet) {
                                Item item3 = (Item) colorBox4.vItemsData.firstElement();
                                strMakeColorString2 = item3 != null ? PowerString.makeColorString(item3.name, Define.getGradeColor(item3.grade)) : "";
                                z = true;
                                break;
                            }
                            i3++;
                        } else {
                            strMakeColorString2 = "";
                        }
                    }
                    if (z) {
                        strManageString = GameText2.STR_COLORBOX_OPEN_ASK1;
                    } else {
                        strManageString = Utilities.manageString(GameText2.STR_COLORBOX_OPEN_ASK2, new String[]{((int) colorBox2.thatDay) + "", strMakeColorString2});
                    }
                    if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_COLORBOX_OPEN_ASK3, new String[]{strManageString, ((int) colorBox2.maxDay) + "", strMakeColorString}), 3) != 10) {
                        return;
                    }
                } else {
                    strMakeColorString = "";
                    strMakeColorString2 = strMakeColorString;
                }
                z = false;
                if (z) {
                    strManageString = GameText2.STR_COLORBOX_OPEN_ASK1;
                } else {
                    strManageString = Utilities.manageString(GameText2.STR_COLORBOX_OPEN_ASK2, new String[]{((int) colorBox2.thatDay) + "", strMakeColorString2});
                }
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_COLORBOX_OPEN_ASK3, new String[]{strManageString, ((int) colorBox2.maxDay) + "", strMakeColorString}), 3) != 10) {
                    return;
                }
            }
            if (GameWorld.doWorldUseItemAction(player, colorBox2.item, true)) {
                if (uIByType != null) {
                    UIHandler.updateDataToPlayerEquipUI(uIByType, player, false);
                }
                uIHandler.close();
                return;
            }
            return;
        }
        if (i == 17110 && colorBox2 != null && colorBox2.item != null && GameWorld.doVIPSellEquipAction(player, colorBox2.item)) {
            if (uIByType != null) {
                uIByType.notifyLayerAction(50);
            }
            uIHandler.close();
        }
    }

    public static void processNewArena(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_NEWARENA_OTHER_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processNewArenaLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processNewArenaLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        NewArena newArena = uIObject.getNewArena();
        if (uIHandler.getGWindowByEventType(UIDefine.EVENT_NEWARENA_OTHER_WINDOW) == null) {
            return;
        }
        if (i == 17302) {
            NewArena.doClearInterval(uIHandler);
            return;
        }
        if (i == 17305) {
            NewArena.doSaveAdjust();
            return;
        }
        if (i == 17306) {
            NewArenaRank.doGetRankSearchType();
            return;
        }
        if (i == 17319) {
            NewArena.doClearInterval(uIHandler);
            return;
        }
        if (i == 17320) {
            NewArena.doAddSurplus(uIHandler);
            return;
        }
        if (i == 17322) {
            UIHandler.alertMessage(GameText2.STR_FIGHT_VALUE + newArena.fightValue + "\nHạng: " + newArena.rank + "\nĐiểm:" + newArena.score);
            return;
        }
        if (i != 17323) {
            switch (i) {
                case UIDefine.EVENT_NEWARENA_CHALLENGE /* 17314 */:
                    if (newArena != null) {
                        short s = newArena.firstCost;
                        if (!newArena.isInCool()) {
                            NewArena.doChallenge(getNewArenaByWindow(uIHandler), s);
                        } else {
                            UIHandler.alertMessage(GameText2.STR_RESIDUE_COOLING_CHALLENGE);
                        }
                    }
                    break;
                case UIDefine.EVENT_NEWARENA_REFRESH /* 17315 */:
                    NewArena.doRefresh(uIHandler);
                    break;
                case UIDefine.EVENT_NEWARENA_EXIT /* 17316 */:
                    NewArena.doExit();
                    break;
                case UIDefine.EVENT_NEWARENA_SELF_RESIDUE_CHALLENGE /* 17317 */:
                    NewArena.doAddSurplus(uIHandler);
                    break;
                default:
                    doMenuButton(uIHandler, i);
                    break;
            }
            return;
        }
        NewArena.doSeeState();
    }

    public static NewArena getNewArenaByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_NEWARENA_OTHER_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (obj instanceof NewArena) {
            return (NewArena) obj;
        }
        return null;
    }

    public static void processNewArenaRank(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_NEWARENA_RANK_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processNewArenaRankLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processNewArenaRankLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        NewArenaRank newArenaRank = uIObject.getNewArenaRank();
        if (uIHandler.getGWindowByEventType(UIDefine.EVENT_NEWARENA_RANK_WINDOW) == null) {
            return;
        }
        if (i == 17507) {
            NewArenaRank.doSeeMyRank();
            return;
        }
        if (i == 17508) {
            NewArenaReward.checkScoreReward(uIHandler);
        } else if (i == 17510) {
            NewArenaRank.doNewArenaSelectType(uIHandler, newArenaRank, uIHandler.getGWidgetByEventType(UIDefine.EVENT_NEWARENA_RANK_SELECT_STATUS));
        } else {
            doMenuButton(uIHandler, i);
        }
    }

    public static void processNewArenaReward(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || uIHandler.getGWindowByEventType(UIDefine.EVENT_CHECK_REWARD_WINDOW) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processNewArenaRewardLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processNewArenaRewardLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GLabel gLabel;
        Item item;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_CHECK_REWARD_WINDOW);
        if (gWindowByEventType == null) {
            return;
        }
        if (i == 17606) {
            NewArenaReward newArenaRewardByWindow = getNewArenaRewardByWindow(uIHandler);
            if (newArenaRewardByWindow != null) {
                newArenaRewardByWindow.doGetScoreReward(uIHandler, gWindowByEventType.focusWidget);
                return;
            }
            return;
        }
        if (i == 17607) {
            GLinePanel gLinePanel = (GLinePanel) gWindowByEventType.focusWidget;
            if (gLinePanel == null || (gLabel = (GLabel) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_CHECK_REWARD_LIB_ITEMNAME)) == null || (item = (Item) gLabel.getObj()) == null) {
                return;
            }
            UIHandler.alertMessage(PowerString.makeColorString(item.name, Define.getGradeColor(item.grade)) + "\n" + item.getDesc(null));
            return;
        }
        doMenuButton(uIHandler, i);
    }

    public static NewArenaReward getNewArenaRewardByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_CHECK_REWARD_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (obj instanceof NewArenaReward) {
            return (NewArenaReward) obj;
        }
        return null;
    }

    public static void processIdentify(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
            return;
        }
        if (i == 36) {
            UIHandler.updateDataToIdentifyUI(uIHandler);
        } else {
            if (uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            processIdentifyLayer(uIHandler, actionGWidget.getEventType());
        }
    }

    public static void processIdentifyLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        Message messageWaitForGameForm;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        Authentication authentication = (Authentication) uIObject.object;
        if (i == 3304) {
            Photo.enterCamera((byte) 1);
            return;
        }
        if (i == 17407) {
            KeyUIAction.gotoIdentifySelectType(uIHandler, uIHandler.getGWidgetByEventType(UIDefine.EVENT_AUTHENTICATION_DROPDOWN));
            return;
        }
        if (i != 17403 && i != 17404) {
            doMenuButton(null, i, null);
        } else {
            if (authentication == null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createIdentifyForm(authentication))) == null) {
                return;
            }
            authentication.cardNum = messageWaitForGameForm.getString();
            authentication.cardDate = messageWaitForGameForm.getString();
            UIHandler.updateDataToIdentifyUI(uIHandler);
        }
    }

    public static void processGuessGame(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processGuessGameLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processGuessGameLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GuessGame guessFromViewByIndex;
        GuessGame guessFromVByIndex;
        GuessGame guessGameByWindow;
        GuessGame guessFromViewByIndex2;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        GuessGame guessGame = uIObject.getGuessGame();
        if (uIHandler.getGWindowByEventType(UIDefine.EVENT_GUESS_GAME_WINDOW1) == null) {
            return;
        }
        switch (i) {
            case UIDefine.EVENT_GUESS_GAME_WINDOW1_ICONS /* 18305 */:
                break;
            case UIDefine.EVENT_GUESS_GAME_WINDOW2_ICONS /* 18306 */:
                if (GameCanvas.guessGame != null && !GameCanvas.guessGame.isGameOver && !GameCanvas.guessGame.isshowwindow && (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_GUESS_GAME_WINDOW2)) != null && (guessFromViewByIndex = guessGame.getGuessFromViewByIndex(guessGame.nowindex)) != null && (guessFromVByIndex = guessFromViewByIndex.getGuessFromVByIndex(gWindowByEventType.focusIndex)) != null) {
                    guessFromVByIndex.iconindexsel = -1;
                    guessFromVByIndex.iconcolorindexsel = -1;
                    GameCanvas.guessGame = guessGame;
                    uIObject.setGuessGame(guessGame);
                    UIHandler.updateDatatoGuessGame(uIHandler, false);
                    break;
                }
                break;
            case UIDefine.EVENT_GUESS_GAME_WINDOW3_ICONS /* 18307 */:
                if (GameCanvas.guessGame != null && !GameCanvas.guessGame.isGameOver && !GameCanvas.guessGame.isshowwindow && uIHandler.getGWindowByEventType(UIDefine.EVENT_GUESS_GAME_WINDOW3) != null && (guessGameByWindow = getGuessGameByWindow(uIHandler, 3)) != null && (guessFromViewByIndex2 = guessGame.getGuessFromViewByIndex(guessGame.nowindex)) != null && guessFromViewByIndex2.vGuessGame.size() > 0) {
                    for (int i2 = 0; i2 < guessFromViewByIndex2.vGuessGame.size(); i2++) {
                        GuessGame guessGame2 = (GuessGame) guessFromViewByIndex2.vGuessGame.elementAt(i2);
                        if (guessGame2 != null && guessGame2.isSelectNull()) {
                            guessGame2.iconindexsel = guessGameByWindow.iconindex;
                            guessGame2.iconcolorindexsel = guessGameByWindow.iconcolorindex;
                            GameCanvas.guessGame = guessGame;
                            uIObject.setGuessGame(guessGame);
                            UIHandler.updateDatatoGuessGame(uIHandler, false);
                        }
                        break;
                    }
                    break;
                }
                break;
            case UIDefine.EVENT_GUESS_GAME_DECISION /* 18308 */:
                GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIDefine.EVENT_GUESS_GAME_WINDOW2);
                if (gWindowByEventType2 != null) {
                    GuessGame guessFromViewByIndex3 = guessGame.getGuessFromViewByIndex(guessGame.nowindex);
                    for (int i3 = 0; i3 < gWindowByEventType2.getChildNum(); i3++) {
                        GuessGame guessFromVByIndex2 = guessFromViewByIndex3.getGuessFromVByIndex(i3);
                        if (guessFromVByIndex2 != null && (guessFromVByIndex2.iconindexsel == -1 || guessFromVByIndex2.iconcolorindexsel == -1)) {
                            UIHandler.alertMessage(GameText2.STR_GUESSGAME_CAN_NOT_NEXT);
                        }
                    }
                }
                GameCanvas.guessGame.doShowResult(true);
                break;
            case UIDefine.EVENT_GUESS_GAME_TITLE /* 18309 */:
            default:
                doMenuButton(uIHandler, i);
                break;
            case UIDefine.EVENT_GUESS_GAME_EXIT /* 18310 */:
                guessGame.doGuessGameFinish(false, true);
                break;
        }
    }

    public static GuessGame getGuessGameByWindow(UIHandler uIHandler, int i) {
        int i2;
        if (2 == i) {
            i2 = UIDefine.EVENT_GUESS_GAME_WINDOW2;
        } else {
            i2 = 3 == i ? UIDefine.EVENT_GUESS_GAME_WINDOW3 : UIDefine.EVENT_GUESS_GAME_WINDOW1;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(i2);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (obj instanceof GuessGame) {
            return (GuessGame) obj;
        }
        return null;
    }

    public static void processCostReward(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processCostRewardLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processCostRewardLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        String str;
        CostReward vCostRewardByIndex;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        CostReward costReward = uIObject.getCostReward();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_CONSUMER_ACCUMULATED_WINDOW);
        if (gWindowByEventType == null) {
            return;
        }
        if (i != 18406) {
            if (i == 18410) {
                if (gWindowByEventType.focusWidget == null || (vCostRewardByIndex = costReward.getVCostRewardByIndex(gWindowByEventType.focusIndex)) == null) {
                    return;
                }
                if (vCostRewardByIndex.status == 0 && costReward.getFromTypeArrayIsCanGet((byte) vCostRewardByIndex.rewardtypeid)) {
                    UIHandler.alertMessage(GameText2.STR_VITALITY_CAN_NOT_GET_INFO);
                }
                if (vCostRewardByIndex.status == 1 && costReward.doGetReward(vCostRewardByIndex)) {
                    CostReward.getCostRewardLists();
                    return;
                }
                return;
            }
            doMenuButton(uIHandler, i);
            return;
        }
        CostReward costRewardByWindow = getCostRewardByWindow(uIHandler);
        if (costRewardByWindow != null) {
            if (costRewardByWindow.rewardtype > 0) {
                if (costRewardByWindow.rewarItem != null) {
                    UIHandler.alertMessage(PowerString.makeColorString(costRewardByWindow.rewarItem.name, Define.getGradeColor(costRewardByWindow.rewarItem.grade)) + "\n" + costRewardByWindow.rewarItem.getDesc(null));
                    return;
                }
                return;
            }
            if (costRewardByWindow.rewardtype != -1) {
                str = "";
            } else {
                str = GameText.STR_MONEY1;
            }
            if (costRewardByWindow.rewardtype == -2) {
                str = GameText.STR_MONEY2;
            }
            if (costRewardByWindow.rewardtype == -3) {
                str = GameText.STR_MONEY3;
            }
            UIHandler.alertMessage(str + costRewardByWindow.count);
        }
    }

    public static CostReward getCostRewardByWindow(UIHandler uIHandler) {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_CONSUMER_ACCUMULATED_WINDOW);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (obj instanceof CostReward) {
            return (CostReward) obj;
        }
        return null;
    }

    public static void processwaterPipeGame(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processwaterPipeGameLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processwaterPipeGameLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        WaterPipeGame waterPipeGame;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        WaterPipeGame waterPipeGame2 = uIObject.getWaterPipeGame();
        int i2 = waterPipeGame2 != null ? waterPipeGame2.rownum : 0;
        if (i2 == 5) {
            gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_WATERPIPEGAME_WINDOWS5);
        } else {
            gWindowByEventType = i2 == 7 ? uIHandler.getGWindowByEventType(UIDefine.EVENT_WATERPIPEGAME_WINDOWS7) : null;
        }
        if (i != 18505) {
            if (i != 18508) {
                doMenuButton(uIHandler, i);
                return;
            } else {
                if (waterPipeGame2 != null) {
                    waterPipeGame2.doWaterPipeGameExit(true);
                    return;
                }
                return;
            }
        }
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        int i3 = gWindowByEventType.focusIndex;
        if (waterPipeGame2.getVWaterPipeGameByArrayIndex(i3) != null) {
            return;
        }
        if (waterPipeGame2.vWaterPipeGame != null && waterPipeGame2.vWaterPipeGame.size() > 0 && (waterPipeGame = (WaterPipeGame) waterPipeGame2.vWaterPipeGame.elementAt(0)) != null) {
            waterPipeGame2.setVWaterPipeGameByArrayIndex(i3, waterPipeGame);
            waterPipeGame2.vWaterPipeGame.removeElementAt(0);
        }
        if (GameCanvas.waterPipeGame != null) {
            GameCanvas.waterPipeGame.waterArray = waterPipeGame2.waterArray;
            GameCanvas.waterPipeGame.nowpassnum = waterPipeGame2.nowpassnum;
        }
        uIObject.setWaterPipeGame(waterPipeGame2);
        UIHandler.updateDatatoWaterPipeGameUI(uIHandler, false);
    }

    public static WaterPipeGame getWaterPipeGameByWindow(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        if (i == 5) {
            gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_WATERPIPEGAME_WINDOWS5);
        } else {
            gWindowByEventType = i == 7 ? uIHandler.getGWindowByEventType(UIDefine.EVENT_WATERPIPEGAME_WINDOWS7) : null;
        }
        if (gWindowByEventType != null && gWindowByEventType.focusWidget != null) {
            Object obj = gWindowByEventType.focusWidget.getObj();
            if (obj instanceof WaterPipeGame) {
                return (WaterPipeGame) obj;
            }
        }
        return null;
    }

    public static void processlinkUpGame(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processlinkUpGameLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processlinkUpGameLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget gWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        LinkupGame linkupGame = uIObject.getLinkupGame();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_LINKUP_GGAMEICON_WINDOW);
        switch (i) {
            case 40002:
                if (gWindowByEventType == null || gWindowByEventType.focusWidget == null || (gWidget = gWindowByEventType.focusWidget) == null || !(gWidget instanceof GGameIcon)) {
                    return;
                }
                GGameIcon gGameIcon = (GGameIcon) gWidget;
                if (gGameIcon.getObj() == null) {
                    return;
                }
                int[] iArrAnalysisDate = linkupGame.analysisDate((String) gGameIcon.getObj());
                int i2 = iArrAnalysisDate[0];
                int i3 = iArrAnalysisDate[1];
                if (linkupGame.firstPoint == null || (linkupGame.firstPoint.x == i3 && linkupGame.firstPoint.y == i2)) {
                    linkupGame.firstPoint = new Point(i3, i2);
                    linkupGame.firstPoint.gwidget = gGameIcon;
                    linkupGame.isStartCountdown = true;
                    linkupGame.isGameOver = false;
                    if (linkupGame.time_start == -1) {
                        linkupGame.time_start = System.currentTimeMillis();
                        linkupGame.time = Long.valueOf((linkupGame.time.longValue() * 1000) + System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                linkupGame.secondPoint = new Point(i3, i2);
                linkupGame.secondPoint.gwidget = gGameIcon;
                List<Point> listCheckLinked = Core.checkLinked(linkupGame.arr, linkupGame.firstPoint, linkupGame.secondPoint);
                if (listCheckLinked == null) {
                    linkupGame.firstPoint = linkupGame.secondPoint;
                    return;
                }
                linkupGame.arr[linkupGame.firstPoint.x][linkupGame.firstPoint.y].setStatus(0);
                linkupGame.playSprite(linkupGame.firstPoint.gwidget);
                linkupGame.arr[linkupGame.secondPoint.x][linkupGame.secondPoint.y].setStatus(0);
                linkupGame.playSprite(linkupGame.secondPoint.gwidget);
                linkupGame.firstPoint = null;
                linkupGame.secondPoint = null;
                Param.ChessCount -= 2;
                if (Param.ChessCount <= 0) {
                    linkupGame.gameOver(false);
                }
                linkupGame.pointList = listCheckLinked;
                uIObject.setLinkupGame(linkupGame);
                return;
            case 40006:
                if (linkupGame != null) {
                    UIHandler.alertMessage(GameText.getText(15), GameText2.STR_LINKUPGAME_RULE, 6, true);
                    return;
                }
                break;
            case UIDefine.EVENT_LINKUP_RESET /* 40007 */:
                break;
            case UIDefine.EVENT_LINKUP_EXIT /* 40009 */:
                if (linkupGame != null) {
                    linkupGame.doLinkupGameFinish(true);
                    return;
                }
                return;
            default:
                doMenuButton(uIHandler, i);
                return;
        }
        if (linkupGame != null) {
            if (Param.refreshcount < Param.refreshCountConstant) {
                linkupGame.refreshGame(uIHandler);
                Param.refreshcount++;
                UIHandler.updateDatatoLinkupGameUI(uIHandler, false);
                return;
            }
            UIHandler.alertMessage(GameText2.STR_RESET_TIMES_USED_UP);
        }
    }

    public static void processfilpGame(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || uIHandler.getUIObject() == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        processfilpGameLayer(uIHandler, actionGWidget.getEventType());
    }

    public static void processfilpGameLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWidget gWidget;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || GameWorld.myPlayer == null) {
            return;
        }
        FilpGame filpGame = uIObject.getFilpGame();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_FILP_GGAMEICON_WINDOW);
        if (i != 40102) {
            if (i != 40106) {
                if (i != 40108) {
                    doMenuButton(uIHandler, i);
                    return;
                }
            } else if (filpGame != null) {
                UIHandler.alertMessage(GameText.getText(15), GameText2.STR_FILPGAME_RULE, 6, true);
                return;
            }
            if (filpGame != null) {
                filpGame.doFilpGameFinish(true);
                return;
            }
            return;
        }
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null || (gWidget = gWindowByEventType.focusWidget) == null || !(gWidget instanceof GGameIcon)) {
            return;
        }
        GGameIcon gGameIcon = (GGameIcon) gWidget;
        if (gGameIcon.getObj() == null) {
            return;
        }
        PicPanel picPanel = (PicPanel) gGameIcon.getObj();
        Tool.debug("UIAction.processfilpGameLayer()x= " + picPanel.x);
        Tool.debug("UIAction.processfilpGameLayer()y= " + picPanel.y);
        if (filpGame.firstPoint == null || (filpGame.firstPoint.x == picPanel.x && filpGame.firstPoint.y == picPanel.y)) {
            filpGame.firstPoint = picPanel;
            if (!filpGame.firstPoint.getShow()) {
                filpGame.firstPoint.setShowFilp(true);
            }
            if (filpGame.time_start == -1) {
                filpGame.time_start = System.currentTimeMillis();
                filpGame.time = (filpGame.time * 1000) + System.currentTimeMillis();
                filpGame.gameStart = true;
                return;
            }
            return;
        }
        if (filpGame.secondPoint == null) {
            filpGame.secondPoint = picPanel;
            filpGame.secondPoint.setShowFilp(true);
            filpGame.CheakPicPanel();
        }
    }

    public static void createOpenQQGameUI(OpenVip openVip) {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(UIDefine.TYPE_QQGAME);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        updateDataToOpenQQGameUI(uIHandlerCreateUIFromXML, openVip);
        UIHandler.addUI(uIHandlerCreateUIFromXML);
    }

    public static void updateDataToOpenQQGameUI(UIHandler uIHandler, OpenVip openVip) {
        String str;
        String str2;
        if (uIHandler == null) {
            return;
        }
        try {
            GTextArea gTextArea = (GTextArea) uIHandler.getGWidgetByEventType(UIDefine.EVENT_OPEN_QQGAME_OPEN_INFO);
            if (gTextArea != null) {
                if (openVip == null) {
                    str2 = "";
                } else {
                    str2 = openVip.strInfo;
                }
                gTextArea.setText(str2);
            }
            GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_OPEN_QQGAME_OPEN_TITLE);
            if (gLabel != null) {
                gLabel.setText(GameText.STR_DO_OPEN_DIAMOND);
            }
            GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_OPEN_QQGAME_OPEN_MENU);
            if (gLabel2 != null) {
                gLabel2.setText(GameText.STR_DO_OPEN_DIAMOND);
            }
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_OPEN_QQGAME_ITEM_WINDOW);
            if (gWindowByEventType == null) {
                return;
            }
            if (gWindowByEventType.focusWidget == null) {
                gWindowByEventType.setFirstFocus();
            }
            for (int i = 0; i < gWindowByEventType.getChildNum(); i++) {
                GContainer gContainer = (GContainer) gWindowByEventType.getJavaChild(i);
                if (gContainer != null) {
                    Item item = (Item) openVip.itemVector.elementAt(i);
                    if (item != null) {
                        gContainer.setObj(item);
                    }
                    GIcon gIcon = (GIcon) gContainer.getJavaChildByEvent(UIDefine.EVENT_OPEN_QQGAME_LIB_ICON);
                    if (gIcon != null) {
                        gIcon.setIconIndex(item != null ? item.bagIcon : (short) -1, item != null ? item.grade : (byte) -1);
                    }
                    GLabel gLabel3 = (GLabel) gContainer.getJavaChildByEvent(UIDefine.EVENT_OPEN_QQGAME_LIB_NAME);
                    if (gLabel3 != null) {
                        if (item == null) {
                            str = "";
                        } else {
                            str = item.name;
                        }
                        gLabel3.setText(str);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private void processMarryWishLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        GWindow gWindowByEventType;
        GWidget actionGWidget;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_WISH_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        MarryWish marryWish = (MarryWish) gWindowByEventType.focusWidget.getObj();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (uIObject.doUpAndDownPageEvent(eventType)) {
            return;
        }
        MarryWish.doEventMarrayWishList(eventType, marryWish);
    }

    private void processReportStatementLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        ReportStatement reportStatement = (ReportStatement) uIObject.object;
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget != null && i == 0) {
            int eventType = actionGWidget.getEventType();
            ReportStatementData reportStatementData = (ReportStatementData) actionGWidget.getParent().getObj();
            if (eventType == 30704) {
                uIHandler.close();
                reportStatement.submitReport();
            } else {
                if (eventType != 30708) {
                    return;
                }
                reportStatementData.setSign(!reportStatementData.isSign());
                UIHandler.updateDataToReportStatementUI(uIHandler);
            }
        }
    }

    private void processDiscountShopItemLayer(UIHandler uIHandler, int i) {
        UIObject uIObject;
        if (uIHandler == null || (uIObject = (UIObject) uIHandler.getObj()) == null) {
            return;
        }
        if (i == 108) {
            DiscountShop.updateDataToDiscountShopItemUI(uIHandler, null, true);
            return;
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_SHOW_ITEM_PANEL);
        if (gWindowByEventType == null) {
            return;
        }
        Object obj = gWindowByEventType.focusWidget.getObj();
        if (i == 0) {
            if (eventType == 902 || eventType == 903) {
                uIObject.doUpAndDownPageEvent(eventType);
                return;
            }
            if (eventType != 30915 && eventType != 30916) {
                switch (eventType) {
                    case UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_NINETY_NINE /* 30906 */:
                    case UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_THIRTY /* 30907 */:
                    case UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_ONE /* 30908 */:
                        processDiscountShopItemMenu(uIHandler, obj, ((GLabel) actionGWidget).getText());
                        break;
                }
                return;
            }
            DiscountShop.updateDataToDiscountShopItemInfo(uIHandler, (ShopItem) obj);
        }
    }

    public void processDiscountShopItemMenu(UIHandler uIHandler, Object obj, String str) {
        Player player;
        if (uIHandler == null || str == null || ((UIObject) uIHandler.getObj()) == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        if (obj == null) {
            UIHandler.warnMessage(GameText.STR_SHOPITEM_NO_SELETE_ITEM);
            return;
        }
        ShopItem shopItem = obj instanceof ShopItem ? (ShopItem) obj : null;
        if (str.equals(GameText.getText(59))) {
            if (ShopItem.doItemShopBuyMsg(player, shopItem, 99, uIHandler)) {
                uIHandler.notifyLayerAction(108);
            }
        } else if (str.equals(GameText.getText(60))) {
            if (ShopItem.doItemShopBuyMsg(player, shopItem, 30, uIHandler)) {
                uIHandler.notifyLayerAction(108);
            }
        } else if ((str.equals(GameText.getText(61)) || str.equals(GameText.getText(62))) && ShopItem.doItemShopBuyMsg(player, shopItem, 1, uIHandler)) {
            uIHandler.notifyLayerAction(108);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    private final void processVIPUpgradeLayer(UIHandler uIHandler, int i) {
        GWindow gWindow;
        Object objElementAt;
        if (uIHandler == null || (gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIDefine.EVENT_VIP_PROGRESS_MENU)) == null) {
            return;
        }
        Object obj = gWindow.getObj();
        if (obj == null) {
            uIHandler.close();
            return;
        }
        if (obj instanceof Vector) {
            Vector vector = (Vector) obj;
            if (Tool.isArrayIndexOutOfBounds(gWindow.focusIndex, vector)) {
                objElementAt = null;
            } else {
                objElementAt = vector.elementAt(gWindow.focusIndex);
            }
        } else {
            objElementAt = null;
        }
        if (((GLabel) gWindow.focusWidget) == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        if (i == 0 && subType == 79) {
            ListPlayer.vipLevelUpSelect(uIHandler, (int[]) objElementAt);
            ListPlayer.doOpenVIPLevelUp(null, uIHandler);
        }
    }

    private final void processRedPacketLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (i == 0 && eventType == 311002) {
            RedPacket.getInstance().openRedPacket(uIHandler);
        } else if (i == 1) {
            Tool.debug("RedPacket.processRedPacketLayer()actionType == ACTION_BACK");
            RedPacket.getInstance().setRedPacketState(false);
            uIHandler.close();
        }
    }

    private final void processNoticeLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
        }
        Player player = uIHandler.getUIObject().getPlayer();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        Tool.debug("UIAction.processNoticeLayer() eventType = " + eventType);
        switch (eventType) {
            case UIDefine.EVENT_NOTICE_SETTING /* 31207 */:
                Notice.isCloseNotice = !Notice.isCloseNotice;
                Notice.saveTime = System.currentTimeMillis();
                UIHandler.updateIsCloseNoticeData(uIHandler);
                GameStore.saveSystem();
                break;
            case UIDefine.EVENT_NOTICE_LIB /* 31208 */:
                Object obj = actionGWidget.getObj();
                if (obj == null) {
                    Tool.debug("UIHandler.updateDataToNoticeUI()obj==null");
                } else if (obj instanceof NoticeItem) {
                    Notice.getInstance().ClickNoticePlane((NoticeItem) obj, player);
                    uIHandler.close();
                }
                break;
            case UIDefine.EVENT_NOTICE_ACTIVITY_INFO /* 31211 */:
                UIHandler.updateDataToNoticeUI(uIHandler, 0);
                break;
            case UIDefine.EVENT_NOTICE_VERSION_UPDATE /* 31212 */:
                UIHandler.updateDataToNoticeUI(uIHandler, 1);
                break;
            case UIDefine.EVENT_NOTICE_BUG_INFO /* 31213 */:
                UIHandler.updateDataToNoticeUI(uIHandler, 2);
                break;
        }
    }

    private final void processTalentLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null) {
        }
        switch (i) {
            case 159:
                UIHandler.updateDataToTalentUI(uIHandler, 0);
                break;
            case 160:
                UIHandler.updateDataToTalentUI(uIHandler, 1);
                break;
            case 161:
                UIHandler.updateDataToTalentUI(uIHandler, 2);
                break;
            default:
                if (i == 0 && (actionGWidget = uIHandler.getActionGWidget()) != null) {
                    int eventType = actionGWidget.getEventType();
                    Tool.debug("UIAction.processTalentLayer() eventType = " + eventType);
                    if (eventType == 31303) {
                        UIHandler.alertMessage(GameText2.STR_TALENT_DES);
                        break;
                    } else if (eventType != 31310) {
                        switch (eventType) {
                            case UIDefine.EVENT_TALENT_LIB_TALENT_ATTACK_TAB /* 31313 */:
                                UIHandler.updateDataToTalentUI(uIHandler, 0);
                                break;
                            case UIDefine.EVENT_TALENT_LIB_TALENT_DEFENSE_TAB /* 31314 */:
                                UIHandler.updateDataToTalentUI(uIHandler, 1);
                                break;
                            case UIDefine.EVENT_TALENT_LIB_TALENT_COMMON_TAB /* 31315 */:
                                UIHandler.updateDataToTalentUI(uIHandler, 2);
                                break;
                        }
                    } else {
                        Talent talent = (Talent) actionGWidget.getParent().getObj();
                        talent.createLearnTalentUI(GameWorld.myPlayer, talent, uIHandler);
                        break;
                    }
                }
                break;
        }
    }

    private final void processDailyLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Daily daily = (Daily) actionGWidget.getParent().getObj();
        Player player = uIHandler.getUIObject().getPlayer();
        int eventType = actionGWidget.getEventType();
        Tool.debug("UIAction.processTalentLayer() eventType = " + eventType);
        if (eventType == 31417) {
            UIHandler.alertMessage(GameText2.STR_DAILY_REWARD + daily.getItemInfo());
        } else {
            if (eventType != 31426) {
                switch (eventType) {
                    case UIDefine.EVENT_DAILY_TASKS_ACTIVITY_TAB /* 31402 */:
                        UIHandler.updateDataToDailyUI(uIHandler, (byte) 1);
                        break;
                    case UIDefine.EVENT_DAILY_TASKS_SPORTS_TAB /* 31403 */:
                        UIHandler.updateDataToDailyUI(uIHandler, (byte) 2);
                        break;
                    case UIDefine.EVENT_DAILY_TASKS_CHALLENGE_TAB /* 31404 */:
                        UIHandler.updateDataToDailyUI(uIHandler, (byte) 3);
                        break;
                    case UIDefine.EVENT_DAILY_TASKS_EVERYDAY_TAB /* 31405 */:
                        UIHandler.updateDataToDailyUI(uIHandler, (byte) 4);
                        break;
                    case UIDefine.EVENT_DAILY_TASKS_NOT_OPEN_TAB /* 31406 */:
                        UIHandler.updateDataToDailyUI(uIHandler, (byte) 5);
                        break;
                }
                return;
            }
            daily.doJoinOrTrack(uIHandler, player);
        }
    }

    private final void processFeedbackAppLayer(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (uIHandler == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        FeedbackApp feedbackApp = uIHandler.getUIObject().getFeedbackApp();
        int eventType = actionGWidget.getEventType();
        Tool.debug("UIAction.processFeedbackAppLayer() eventType = " + eventType);
        if (eventType == 31608) {
            Item item = (Item) ((GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_FEEDBACKAPP_REWARD_ITEM1_ICON)).getObj();
            if (item != null) {
                UIHandler.alertMessage(PowerString.makeColorString(item.name, Define.getGradeColor(item.grade)) + "\n" + item.getDesc(null));
                return;
            }
            return;
        }
        if (eventType == 31612) {
            Item item2 = (Item) ((GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_FEEDBACKAPP_REWARD_ITEM2_ICON)).getObj();
            if (item2 != null) {
                UIHandler.alertMessage(PowerString.makeColorString(item2.name, Define.getGradeColor(item2.grade)) + "\n" + item2.getDesc(null));
                return;
            }
            return;
        }
        if (eventType != 31616) {
            if (eventType != 31619) {
                return;
            }
            feedbackApp.ClickFeedbackAppBtn();
            uIHandler.close();
            return;
        }
        Item item3 = (Item) ((GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_FEEDBACKAPP_REWARD_ITEM3_ICON)).getObj();
        if (item3 != null) {
            UIHandler.alertMessage(PowerString.makeColorString(item3.name, Define.getGradeColor(item3.grade)) + "\n" + item3.getDesc(null));
        }
    }
}
