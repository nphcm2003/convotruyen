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
import com.hz.core.City;
import com.hz.core.CostReward;
import com.hz.core.Country;
import com.hz.core.CountryBoss;
import com.hz.core.CountryWar;
import com.hz.core.Daily;
import com.hz.core.DiscountShop;
import com.hz.core.Enchant;
import com.hz.core.Escort;
import com.hz.core.FeedbackApp;
import com.hz.core.FilpGame;
import com.hz.core.Furnace;
import com.hz.core.GameUpGrade;
import com.hz.core.GuessGame;
import com.hz.core.InfoData;
import com.hz.core.Item;
import com.hz.core.LinkupGame;
import com.hz.core.LoginLotteryDraw;
import com.hz.core.LotteryDraw;
import com.hz.core.Mail;
import com.hz.core.MarryWish;
import com.hz.core.MessageFrame;
import com.hz.core.Milestone;
import com.hz.core.Mission;
import com.hz.core.MountRaiders;
import com.hz.core.NewArena;
import com.hz.core.NewArenaRank;
import com.hz.core.NewEscort;
import com.hz.core.PayDescribe;
import com.hz.core.PayInfo;
import com.hz.core.PetComposite;
import com.hz.core.Photo;
import com.hz.core.PlayerCard;
import com.hz.core.PlayerRaiders;
import com.hz.core.PlayerRaidersComment;
import com.hz.core.Raiders;
import com.hz.core.ShopItem;
import com.hz.core.Skill;
import com.hz.core.SkyArena;
import com.hz.core.SpriteGuide;
import com.hz.core.Talent;
import com.hz.core.TeamBoss;
import com.hz.core.Vitality;
import com.hz.core.WarArmy;
import com.hz.core.WaterPipeGame;
import com.hz.gui.GLabel;
import com.hz.main.ChatMsg;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class UIObject {
    public static final int IS_GUIDE = 16;
    public static final int PAGE_SET_CLIENT_DATA = 2;
    public static final int PAGE_SET_LOAD = 1;
    public static final int PAGE_SET_MULTIPLE = 8;
    public static final int PAGE_SET_REQUEST_UPDATE = 4;
    private Achieve achieve;
    private ActivityData activiteData;
    private ActorLoginReward actorloginreward;
    private Arena arena;
    private PlayerCard card;
    private ChatMsg chatMsg;
    private City city;
    private CostReward costReward;
    private Country country;
    private CountryBoss countryBoss;
    private CountryWar countryWar;
    private int curPage;
    private Vector curPageObjList;
    private Daily daily;
    private Enchant enchant;
    private Escort escort;
    private FeedbackApp feedbackApp;
    private FilpGame filpGame;
    private Furnace furnace;
    private GameUpGrade gameupgrade;
    private GuessGame guessGame;
    private InfoData infoData;
    public int intValue1;
    public int intValue2;
    public int intValue3;
    public int intValue4;
    private Item item;
    private LinkupGame linkupGame;
    private ListPlayer listPlayer;
    private LoginLotteryDraw loginLotterDraw;
    private LotteryDraw lotteryDraw;
    private Mail mail;
    private int maxPage;
    private Mercenary mercenary;
    private Milestone milestone;
    private Mission mission;
    private Model model;
    private MountRaiders mountraiders;
    private NewArena newArena;
    private NewArenaRank newArenaRank;
    private NewEscort newescort;
    private NPC npc;
    public Object object;
    private Item orderItem;
    private int pageDisplayNum;
    Hashtable pageHash;
    PageObj pageObj;
    private Vector pageObjList;
    private PayInfo payInfo;
    private PayDescribe paydescribe;
    private MyPet pet;
    private PetComposite petcomposite;
    private Photo photo;
    private Player player;
    private PlayerRaiders playerraiders;
    private PlayerRaidersComment playerraidersComment;
    private Raiders raiders;
    private ShopItem shopItem;
    private Skill skill;
    private SkyArena skyarena;
    private SpriteGuide spriteguide;
    int status;
    public String strValue = "";
    private Talent talent;
    private TeamBoss teamBoss;
    public Vector tempObjList;
    private int totalNum;
    UIHandler uiHandler;
    private Vitality vitality;
    private WarArmy warArmy;
    private WaterPipeGame waterPipeGame;

    public void setStatusBit(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    public boolean isStatusBit(int i) {
        return Tool.isBit(i, this.status);
    }

    public void setPageLoad(boolean z) {
        setStatusBit(z, 1);
    }

    public void setPageClientData(boolean z) {
        setStatusBit(z, 2);
    }

    public void setPageRequestUpdate(boolean z) {
        setStatusBit(z, 4);
    }

    public UIObject(UIHandler uIHandler) {
        this.uiHandler = uIHandler;
        if (uIHandler != null) {
            uIHandler.setObj(this);
        }
    }

    public static UIObject getUIObj(UIHandler uIHandler) {
        return new UIObject(uIHandler);
    }

    public void removePhoto(Photo photo) {
        Object obj;
        if (photo == null || (obj = this.object) == null || !(obj instanceof Vector)) {
            return;
        }
        Vector vector = (Vector) obj;
        for (int i = 0; i < vector.size(); i++) {
            Object objElementAt = vector.elementAt(i);
            if (objElementAt != null && (objElementAt instanceof Photo)) {
                Photo photo2 = (Photo) objElementAt;
                if (photo2.id == photo.id) {
                    vector.removeElement(photo2);
                    return;
                }
            }
        }
    }

    public String getHashtableValue(int i) {
        Object obj;
        Object obj2 = this.object;
        return ((obj2 instanceof Hashtable) && (obj = ((Hashtable) obj2).get(new Integer(i))) != null && (obj instanceof Integer)) ? obj.toString() : "Không";
    }

    private class PageObj {
        private int curPage;
        private Vector curPageObjList;
        private int maxPage;
        private int pageDisplayNum;
        private Vector pageObjList;
        private int status;
        private int totalNum;

        public PageObj(int i, int i2, Vector vector) {
            this.status = Tool.setBit(true, 8, i2);
            this.pageDisplayNum = i;
            this.pageObjList = vector;
        }

        public void setData() {
            this.totalNum = UIObject.this.totalNum;
            this.pageObjList = UIObject.this.pageObjList;
            this.curPage = UIObject.this.curPage;
            this.curPageObjList = UIObject.this.curPageObjList;
            this.maxPage = UIObject.this.maxPage;
            this.pageDisplayNum = UIObject.this.pageDisplayNum;
            this.status = UIObject.this.status;
        }

        public void getData() {
            UIObject.this.totalNum = this.totalNum;
            UIObject.this.pageObjList = this.pageObjList;
            UIObject.this.curPage = this.curPage;
            UIObject.this.curPageObjList = this.curPageObjList;
            UIObject.this.maxPage = this.maxPage;
            UIObject.this.pageDisplayNum = this.pageDisplayNum;
            UIObject.this.status = this.status;
        }

        public void setNoLoad() {
            this.status = Tool.setBit(false, 1, this.status);
        }
    }

    public void initMultiplePage(int i, int i2, int i3, Vector vector) {
        PageObj pageObj = new PageObj(i2, i3, vector);
        if (this.pageHash == null) {
            this.pageHash = new Hashtable();
        }
        this.pageHash.put(new Integer(i), pageObj);
    }

    public boolean getMultipleData(int i) {
        return getMultipleData(i, false);
    }

    public boolean getMultipleData(int i, boolean z) {
        PageObj pageObj = (PageObj) this.pageHash.get(new Integer(i));
        this.pageObj = pageObj;
        if (pageObj == null) {
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_MULTIPLEDATA_ERROR, i + ""));
            return false;
        }
        pageObj.getData();
        if (!z) {
            doLoadPageData();
            return true;
        }
        getPageData();
        return true;
    }

    public void setMultpleNoLoad(int i) {
        PageObj pageObj;
        Hashtable hashtable = this.pageHash;
        if (hashtable == null || (pageObj = (PageObj) hashtable.get(new Integer(i))) == null) {
            return;
        }
        pageObj.setNoLoad();
    }

    private void initPageParam() {
        int i = this.pageDisplayNum;
        if (i <= 0) {
            return;
        }
        int i2 = this.totalNum;
        int i3 = i2 / i;
        this.maxPage = i3;
        if (i2 % i > 0) {
            this.maxPage = i3 + 1;
        }
        if (this.maxPage < 1) {
            this.maxPage = 1;
        }
        int i4 = this.curPage;
        int i5 = this.maxPage;
        if (i4 > i5 - 1) {
            this.curPage = i5 - 1;
        }
    }

    private void resetCurPage() {
        this.curPage = 0;
    }

    public void removePageObj(Object obj) {
        Vector vector;
        if (obj == null || (vector = this.pageObjList) == null || vector.isEmpty()) {
            return;
        }
        this.pageObjList.removeElement(obj);
    }

    private boolean setCurPageObjList() {
        int i;
        Vector vector = this.pageObjList;
        if (vector == null) {
            return false;
        }
        this.totalNum = vector.size();
        this.curPageObjList = new Vector();
        int i2 = this.curPage;
        int i3 = this.pageDisplayNum;
        int i4 = i2 * i3;
        int i5 = i3 + i4;
        while (i4 < i5) {
            if (!Tool.isArrayIndexOutOfBounds(i4, this.pageObjList)) {
                this.curPageObjList.addElement(this.pageObjList.elementAt(i4));
            }
            i4++;
        }
        if (this.curPageObjList.isEmpty() && this.totalNum > 0 && (i = this.curPage) > 0) {
            this.curPage = i - 1;
            setCurPageObjList();
        }
        return true;
    }

    public boolean isCurPageObjListEmpty() {
        Vector vector = this.curPageObjList;
        return vector == null || vector.isEmpty();
    }

    private boolean prevPage() {
        int i = this.curPage;
        if (i <= 0) {
            UIHandler.alertMessage(GameText.STR_FIRST_PAGE);
            return false;
        }
        this.curPage = i - 1;
        return getPageData();
    }

    public boolean isPrevPage() {
        return this.curPage > 0;
    }

    private boolean nextPage() {
        int i = this.curPage;
        if (i >= this.maxPage - 1) {
            UIHandler.alertMessage(GameText.STR_LAST_PAGE);
            return false;
        }
        this.curPage = i + 1;
        return getPageData();
    }

    public boolean isNextPage() {
        return this.curPage < this.maxPage - 1;
    }

    public void doLoadPageData() {
        if (!isStatusBit(1)) {
            setStatusBit(true, 1);
            getPageData();
        } else {
            updatePageDataToUI();
        }
    }

    public void doRequestPageUpdate() {
        if (isStatusBit(4)) {
            getPageData();
        } else {
            updatePageDataToUI();
        }
    }

    public void doResetPageData() {
        resetCurPage();
        getPageData();
    }

    public boolean doUpAndDownPageAction(int i) {
        int i2;
        if (i == 2) {
            i2 = UIHandler.EVENT_ALL_UPPAGE;
        } else {
            i2 = i == 3 ? UIHandler.EVENT_ALL_DOWNPAGE : -1;
        }
        return doUpAndDownPageEvent(i2);
    }

    public boolean doUpAndDownPageEvent(int i) {
        if (i == 902) {
            prevPage();
            return true;
        }
        if (i != 903) {
            return false;
        }
        nextPage();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x021f  */
    public boolean getPageData() {
        PageObj pageObj;
        Object[] objArrDoGoodsSellFindMsg;
        boolean curPageObjList = false;
        if (this.uiHandler == null) {
            return false;
        }
        if (!isStatusBit(2)) {
            int type = this.uiHandler.getType();
            short subType = this.uiHandler.getSubType();
            int i = this.curPage + 1;
            if (type == 44) {
                objArrDoGoodsSellFindMsg = Mail.doMailListMsg(this.intValue1, this.pageDisplayNum, i);
            } else if (type == 61) {
                objArrDoGoodsSellFindMsg = Mercenary.doMercenaryListMsg(this.pageDisplayNum, i);
            } else if (type == 60) {
                objArrDoGoodsSellFindMsg = ListPlayer.doRelationListMsg(this.uiHandler, this.pageDisplayNum, i);
            } else if ((type == 68 || type == 151) && this.intValue2 == 62) {
                objArrDoGoodsSellFindMsg = ShopItem.doGoodsSellFindMsg((Object[]) this.object, this.pageDisplayNum, i);
            } else if (type == 207 && this.intValue2 != 114) {
                objArrDoGoodsSellFindMsg = ShopItem.doGoodsSellFindMsg((Object[]) this.object, this.pageDisplayNum, i);
            } else if ((type == 68 || type == 151 || type == 207) && this.intValue2 == 114) {
                objArrDoGoodsSellFindMsg = ShopItem.doGoodsPurchaseListMsg(this.intValue1, this.orderItem, this.pageDisplayNum, i);
            } else if (type == 82) {
                objArrDoGoodsSellFindMsg = ListPlayer.doMonsterBookListMsg(this, this.intValue1, this.pageDisplayNum, i);
            } else if (type == 79) {
                if (subType == 0) {
                    objArrDoGoodsSellFindMsg = Country.doCountryList(this.country, this.pageDisplayNum, i);
                } else if (subType == 1) {
                    objArrDoGoodsSellFindMsg = Country.doWarDeclareList(this.country, this.pageDisplayNum, i);
                } else if (subType == 3) {
                    objArrDoGoodsSellFindMsg = Country.doCommandCreateWarDeclareList(this.country, this.pageDisplayNum, i);
                } else {
                    objArrDoGoodsSellFindMsg = null;
                }
            } else if (type == 74) {
                objArrDoGoodsSellFindMsg = Country.doCountryMemberList(this.country, this.pageDisplayNum, i);
            } else if (type == 89) {
                objArrDoGoodsSellFindMsg = Escort.doEscortRobListMsg(this.pageDisplayNum, i);
            } else if (type == 112) {
                objArrDoGoodsSellFindMsg = NewEscort.doEscortRobListMsg(this.pageDisplayNum, i);
            } else if (type == 223) {
                objArrDoGoodsSellFindMsg = MarryWish.doMarryWishListMsg(this.pageDisplayNum, i);
            } else if (type == 92) {
                objArrDoGoodsSellFindMsg = Achieve.doAchieveListMsg(this.achieve, this.intValue1, this.pageDisplayNum, i);
            } else if (type == 206) {
                objArrDoGoodsSellFindMsg = Achieve.doSeeAchieveListMsg(this.achieve, this.pageDisplayNum, i);
            } else if (type == 83) {
                objArrDoGoodsSellFindMsg = Photo.doPhotoCommentListMsg(this.model, this.pageDisplayNum, i);
            } else if (type == 84) {
                objArrDoGoodsSellFindMsg = Photo.doGetAlbumsList(this.intValue1, (String) this.object, this.pageDisplayNum, i, (byte) this.intValue2);
            } else if (type == 98) {
                objArrDoGoodsSellFindMsg = Country.doCountryAssignMemList(this.pageDisplayNum, i, this.intValue1, this.country);
            } else if (type == 131) {
                objArrDoGoodsSellFindMsg = CountryWar.doWarArmyList(this.countryWar, this.intValue1, this.pageDisplayNum, i);
            } else if (type == 136) {
                objArrDoGoodsSellFindMsg = Country.doGetSoldierList(this.country, this.pageDisplayNum, i);
            } else if (type == 141) {
                objArrDoGoodsSellFindMsg = Country.doUIGetUnionList(this.uiHandler, this.country, this.pageDisplayNum, i);
            } else if (type == 140) {
                objArrDoGoodsSellFindMsg = Country.doUIGetWarTopList(this.uiHandler, this.country, this.pageDisplayNum, i);
            } else if (type == 202) {
                objArrDoGoodsSellFindMsg = InfoData.doViewRankInfo(this.infoData, this.pageDisplayNum, i);
            } else if (type == 204) {
                objArrDoGoodsSellFindMsg = ListPlayer.doActorBuy(this.listPlayer, this.pageDisplayNum, i);
            } else if (type == 208) {
                objArrDoGoodsSellFindMsg = ListPlayer.doMasterList(this.listPlayer, this.pageDisplayNum, i);
            } else if (type == 209) {
                objArrDoGoodsSellFindMsg = LotteryDraw.doActorLotteryDrawList(this.uiHandler, this.lotteryDraw, this.pageDisplayNum, i);
            } else if (type == 205) {
                objArrDoGoodsSellFindMsg = Arena.doArenaNearActorList(this.uiHandler, this.arena, this.intValue1, this.pageDisplayNum, i);
            } else if (type == 115) {
                objArrDoGoodsSellFindMsg = Achieve.doPayAchieveList(this.achieve, this.pageDisplayNum, i);
            } else if (type == 123) {
                objArrDoGoodsSellFindMsg = Raiders.doPetRaidersGetData(this.raiders, this.pageDisplayNum, i);
            } else if (type == 124) {
                objArrDoGoodsSellFindMsg = MountRaiders.doGetMountRaidersData(this.mountraiders, this.pageDisplayNum, i);
            } else if (type == 125) {
                objArrDoGoodsSellFindMsg = PlayerRaiders.doGetPlayerRaidersData(this.playerraiders, this.pageDisplayNum, i);
            } else if (type == 126) {
                objArrDoGoodsSellFindMsg = PlayerRaidersComment.doPlayerRaidersCommentGetData(this.playerraidersComment, this.pageDisplayNum, i);
            } else if (type == 175) {
                objArrDoGoodsSellFindMsg = NewArenaRank.doNewArenaRankActorList(this.uiHandler, this.newArenaRank, this.intValue1, this.pageDisplayNum, i);
            } else {
                objArrDoGoodsSellFindMsg = null;
            }
            if (objArrDoGoodsSellFindMsg == null) {
                return false;
            }
            this.curPageObjList = new Vector();
            this.totalNum = 0;
            if (objArrDoGoodsSellFindMsg != null && objArrDoGoodsSellFindMsg.length == 2) {
                this.curPageObjList = (Vector) objArrDoGoodsSellFindMsg[0];
                this.totalNum = ((Integer) objArrDoGoodsSellFindMsg[1]).intValue();
                curPageObjList = true;
            }
        } else {
            curPageObjList = setCurPageObjList();
        }
        initPageParam();
        if (isStatusBit(8) && (pageObj = this.pageObj) != null) {
            pageObj.setData();
        }
        if (curPageObjList) {
            updatePageDataToUI();
        }
        return !isCurPageObjListEmpty();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x0127 A[Catch: Exception -> 0x01bc, TryCatch #0 {Exception -> 0x01bc, blocks: (B:30:0x0041, B:31:0x0047, B:32:0x004e, B:33:0x0055, B:34:0x005c, B:70:0x018d, B:72:0x0199, B:73:0x01a0, B:75:0x01ac, B:76:0x01b3, B:35:0x0063, B:36:0x006a, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0088, B:41:0x0091, B:42:0x009a, B:43:0x00a3, B:44:0x00ac, B:45:0x00b3, B:46:0x00bc, B:47:0x00c7, B:48:0x00d0, B:49:0x00d9, B:50:0x00e2, B:51:0x00e9, B:52:0x00f4, B:53:0x00fb, B:54:0x0104, B:55:0x010d, B:56:0x0116, B:57:0x011f, B:58:0x0127, B:59:0x0136, B:60:0x013e, B:61:0x0144, B:62:0x014e, B:63:0x0156, B:64:0x015e, B:65:0x0166, B:66:0x016e, B:67:0x0176, B:68:0x017e, B:69:0x0186), top: B:79:0x000b }] */
    private void updatePageDataToUI() {
        UIHandler uIHandler = this.uiHandler;
        if (uIHandler == null) {
            return;
        }
        int type = uIHandler.getType();
        try {
            if (type == 41) {
                UIHandler.updateDataToKeyShopUI(this.uiHandler, this.curPageObjList);
            } else if (type == 42) {
                UIHandler.updateDataToShopItemUI(this.uiHandler, this.curPageObjList);
            } else if (type == 60) {
                UIHandler.updateDataToRelationListUI(this.uiHandler, this.curPageObjList);
            } else if (type == 61) {
                UIHandler.updateDataToMercenaryListUI(this.uiHandler, this.curPageObjList);
            } else if (type == 73) {
                UIHandler.updateDataToNearPlayerUI(this.uiHandler, this.curPageObjList);
            } else if (type == 74) {
                UIHandler.updateCountryInfoMemberUI(this.uiHandler, this.country, true);
            } else if (type == 140) {
                UIHandler.updateWarTopUI(this.uiHandler, this.country, false);
            } else if (type == 141) {
                UIHandler.updateWarUnionUI(this.uiHandler, this.country, false);
            } else if (type == 201) {
                this.object = this.curPageObjList;
                UIHandler.updateShopUI(this.uiHandler, false);
            } else if (type != 202) {
                switch (type) {
                    case 44:
                        UIHandler.updateDataToMailListUI(this.uiHandler, this.curPageObjList);
                        break;
                    case 68:
                        UIHandler.updateDataToShopItemUI(this.uiHandler, this.curPageObjList);
                        UIHandler.updateDataToPlayerMoney(this.uiHandler, GameWorld.myPlayer, true);
                        break;
                    case 79:
                        UIHandler.updateCountryStatusUI(this.uiHandler, this.country, false);
                        break;
                    case 89:
                        UIHandler.updateDataToEscortRobListUI(this.uiHandler, this.curPageObjList);
                        break;
                    case 92:
                        UIHandler.updateDataToAchieveListUI(this.uiHandler, this.curPageObjList, false);
                        break;
                    case 98:
                        UIHandler.updateCountryAssignMember(this.uiHandler, this.curPageObjList);
                        break;
                    case 112:
                        UIHandler.updateDataToNewEscortRobListUI(this.uiHandler, this.curPageObjList);
                        break;
                    case 115:
                        UIHandler.updateDataToPayAchieveUI(this.uiHandler);
                        break;
                    case 121:
                        this.object = this.curPageObjList;
                        UIHandler.updateDataToPetCompositeDataUI(this.uiHandler);
                        break;
                    case 131:
                        UIHandler.updateCountryWarArmyListUI(this.uiHandler, false);
                        break;
                    case 136:
                        UIHandler.updateCountryArmySoldierUI(this.uiHandler, this.country, false);
                        break;
                    case 151:
                        UIHandler.updateDataToKeyGoodListUI(this.uiHandler, this.curPageObjList);
                        break;
                    case 153:
                        UIHandler.updateDataToGoodTypeUI(this.uiHandler, this.curPageObjList);
                        break;
                    case 168:
                        this.object = this.curPageObjList;
                        UIHandler.updateDatatoEnchantUI(this.uiHandler);
                        break;
                    case 173:
                        UIHandler.updateDatatoNewArena(this.uiHandler, this.curPageObjList);
                        break;
                    case 175:
                        UIHandler.updateNewArenaRankUI(this.uiHandler);
                        break;
                    case UIDefine.TYPE_WISH_LIST /* 223 */:
                        MarryWish.updateDataToMarryWishListUI(this.uiHandler, this.curPageObjList);
                        break;
                    case UIDefine.TYPE_DISCOUNT_SHOPITEM /* 309 */:
                        DiscountShop.updateDataToDiscountShopItemUI(this.uiHandler, this.curPageObjList, false);
                        break;
                    default:
                        switch (type) {
                            case 82:
                                UIHandler.updateDataToMonsterListUI(this.uiHandler, this.curPageObjList);
                                break;
                            case 83:
                                UIHandler.updateDataToPhotoCommentListUI(this.uiHandler, this.curPageObjList, false);
                                break;
                            case 84:
                                UIHandler.updateDataToPhotoAlbumsListUI(this.uiHandler, this.curPageObjList);
                                break;
                            default:
                                switch (type) {
                                    case 123:
                                        UIHandler.updateDataToPetRaidersUI(this.uiHandler);
                                        break;
                                    case 124:
                                        UIHandler.updateDataToMountRaidersUI(this.uiHandler);
                                        break;
                                    case 125:
                                        UIHandler.updateDataToPlayerRaidersUI(this.uiHandler);
                                        break;
                                    case 126:
                                        UIHandler.updateDataToPlayerRaidersCommentUI(this.uiHandler);
                                        break;
                                    default:
                                        switch (type) {
                                            case 204:
                                                UIHandler.updateActorBuyListUI(this.uiHandler, false);
                                                break;
                                            case 205:
                                                UIHandler.updateArenaUI(this.uiHandler, false);
                                                break;
                                            case 206:
                                                UIHandler.updatedataToSeeAchieveUI(this.uiHandler);
                                                break;
                                            case 207:
                                                UIHandler.updateDataToShopItemUI(this.uiHandler, this.curPageObjList);
                                                UIHandler.updateDataToPlayerMoney(this.uiHandler, GameWorld.myPlayer, true);
                                                break;
                                            case 208:
                                                UIHandler.updateDataToMasterListUI(this.uiHandler, false);
                                                break;
                                            case 209:
                                                UIHandler.updateDataToLotteryDrawUI(this.uiHandler, false);
                                                UIHandler.updateArenaUI(this.uiHandler, false);
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                UIHandler.updateRankListUI(this.uiHandler);
            }
            GLabel gLabel = (GLabel) this.uiHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_PAGEINFO);
            if (gLabel != null) {
                gLabel.setText(getPageText());
            }
            GLabel gLabel2 = (GLabel) this.uiHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_PAGEINFO_NEW);
            if (gLabel2 != null) {
                gLabel2.setText(getPageText());
            }
            MessageFrame.clearUIMsgFrame(this.uiHandler.getFrameContainer());
        } catch (Exception unused) {
        }
    }

    private String getPageText() {
        return (this.curPage + 1) + "/" + this.maxPage;
    }

    public int getIndex(int i) {
        return (this.curPage * this.pageDisplayNum) + i + 1;
    }

    public Vector getCurObjList() {
        return this.curPageObjList;
    }

    public void setPageObjList(Vector vector) {
        this.pageObjList = vector;
        if (vector == null) {
            this.pageObjList = new Vector();
        }
    }

    public Vector getPageObjList() {
        return this.pageObjList;
    }

    public void setPageDisplayNum(int i) {
        this.pageDisplayNum = i;
    }

    public int getPageDisplayerNum() {
        return this.pageDisplayNum;
    }

    public int getTotalNum() {
        return this.totalNum;
    }

    public void setTotalNum(int i) {
        this.totalNum = i;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Skill getSkill() {
        return this.skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public NPC getNpc() {
        return this.npc;
    }

    public void setNpc(NPC npc) {
        this.npc = npc;
    }

    public Mission getMission() {
        return this.mission;
    }

    public void setMission(Mission mission) {
        this.mission = mission;
    }

    public Country getCountry() {
        return this.country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public Item getItem() {
        return this.item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Item getOrderItem() {
        return this.orderItem;
    }

    public void setOrderItem(Item item) {
        this.orderItem = item;
    }

    public Model getModel() {
        return this.model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public ListPlayer getListPlayer() {
        return this.listPlayer;
    }

    public void setListPlayer(ListPlayer listPlayer) {
        this.listPlayer = listPlayer;
    }

    public Photo getPhoto() {
        return this.photo;
    }

    public void setPhoto(Photo photo) {
        this.photo = photo;
    }

    public PlayerCard getPlayerCard() {
        return this.card;
    }

    public void setPlayerCard(PlayerCard playerCard) {
        this.card = playerCard;
    }

    public LotteryDraw getLotteryDraw() {
        return this.lotteryDraw;
    }

    public void setLotteryDraw(LotteryDraw lotteryDraw) {
        this.lotteryDraw = lotteryDraw;
    }

    public Arena getArena() {
        return this.arena;
    }

    public void setArena(Arena arena) {
        this.arena = arena;
    }

    public TeamBoss getTeamBoss() {
        return this.teamBoss;
    }

    public void setTeamBoss(TeamBoss teamBoss) {
        this.teamBoss = teamBoss;
    }

    public Mercenary getMercenary() {
        return this.mercenary;
    }

    public void setMercenary(Mercenary mercenary) {
        this.mercenary = mercenary;
    }

    public Mail getMail() {
        return this.mail;
    }

    public void setMail(Mail mail) {
        this.mail = mail;
    }

    public ShopItem getShopItem() {
        return this.shopItem;
    }

    public void setShopItem(ShopItem shopItem) {
        this.shopItem = shopItem;
    }

    public Escort getEscort() {
        return this.escort;
    }

    public void setEscort(Escort escort) {
        this.escort = escort;
    }

    public NewEscort getNewescort() {
        return this.newescort;
    }

    public void setNewescort(NewEscort newEscort) {
        this.newescort = newEscort;
    }

    public Achieve getAchieve() {
        return this.achieve;
    }

    public UIObject setAchieve(Achieve achieve) {
        this.achieve = achieve;
        return this;
    }

    public City getCity() {
        return this.city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public PayInfo getPayInfo() {
        return this.payInfo;
    }

    public void setPayInfo(PayInfo payInfo) {
        this.payInfo = payInfo;
    }

    public ChatMsg getChatMsg() {
        return this.chatMsg;
    }

    public void setChatMsg(ChatMsg chatMsg) {
        this.chatMsg = chatMsg;
    }

    public MyPet getMyPet() {
        return this.pet;
    }

    public void setMyPet(MyPet myPet) {
        this.pet = myPet;
    }

    public CountryWar getCountryWar() {
        return this.countryWar;
    }

    public void setCountryWar(CountryWar countryWar) {
        this.countryWar = countryWar;
    }

    public WarArmy getWarArmy() {
        return this.warArmy;
    }

    public void setWarArmy(WarArmy warArmy) {
        this.warArmy = warArmy;
    }

    public InfoData getInfoData() {
        return this.infoData;
    }

    public void setInfoData(InfoData infoData) {
        this.infoData = infoData;
    }

    public ActivityData getActiviteData() {
        return this.activiteData;
    }

    public void setActiviteData(ActivityData activityData) {
        this.activiteData = activityData;
    }

    public ActorLoginReward getActorloginreward() {
        return this.actorloginreward;
    }

    public void setActorloginreward(ActorLoginReward actorLoginReward) {
        this.actorloginreward = actorLoginReward;
    }

    public SpriteGuide getSpriteguide() {
        return this.spriteguide;
    }

    public void setSpriteguide(SpriteGuide spriteGuide) {
        this.spriteguide = spriteGuide;
    }

    public PayDescribe getPaydescribe() {
        return this.paydescribe;
    }

    public void setPaydescribe(PayDescribe payDescribe) {
        this.paydescribe = payDescribe;
    }

    public SkyArena getSkyarena() {
        return this.skyarena;
    }

    public void setSkyarena(SkyArena skyArena) {
        this.skyarena = skyArena;
    }

    public GameUpGrade getGameupgrade() {
        return this.gameupgrade;
    }

    public void setGameupgrade(GameUpGrade gameUpGrade) {
        this.gameupgrade = gameUpGrade;
    }

    public CountryBoss getCountryBoss() {
        return this.countryBoss;
    }

    public void setCountryBoss(CountryBoss countryBoss) {
        this.countryBoss = countryBoss;
    }

    public PetComposite getPetcomposite() {
        return this.petcomposite;
    }

    public void setPetcomposite(PetComposite petComposite) {
        this.petcomposite = petComposite;
    }

    public Raiders getRaiders() {
        return this.raiders;
    }

    public void setRaiders(Raiders raiders) {
        this.raiders = raiders;
    }

    public MountRaiders getMountraiders() {
        return this.mountraiders;
    }

    public void setMountraiders(MountRaiders mountRaiders) {
        this.mountraiders = mountRaiders;
    }

    public PlayerRaiders getPlayerraiders() {
        return this.playerraiders;
    }

    public void setPlayerraiders(PlayerRaiders playerRaiders) {
        this.playerraiders = playerRaiders;
    }

    public PlayerRaidersComment getPlayerraidersComment() {
        return this.playerraidersComment;
    }

    public void setPlayerraidersComment(PlayerRaidersComment playerRaidersComment) {
        this.playerraidersComment = playerRaidersComment;
    }

    public Furnace getFurnace() {
        return this.furnace;
    }

    public void setFurnace(Furnace furnace) {
        this.furnace = furnace;
    }

    public LoginLotteryDraw getLoginLotterDraw() {
        return this.loginLotterDraw;
    }

    public void setLoginLotterDraw(LoginLotteryDraw loginLotteryDraw) {
        this.loginLotterDraw = loginLotteryDraw;
    }

    public Enchant getEnchant() {
        return this.enchant;
    }

    public void setEnchant(Enchant enchant) {
        this.enchant = enchant;
    }

    public Vitality getVitality() {
        return this.vitality;
    }

    public void setVitality(Vitality vitality) {
        this.vitality = vitality;
    }

    public Milestone getMilestone() {
        return this.milestone;
    }

    public void setMilestone(Milestone milestone) {
        this.milestone = milestone;
    }

    public NewArena getNewArena() {
        return this.newArena;
    }

    public void setNewArena(NewArena newArena) {
        this.newArena = newArena;
    }

    public NewArenaRank getNewArenaRank() {
        return this.newArenaRank;
    }

    public void setNewArenaRank(NewArenaRank newArenaRank) {
        this.newArenaRank = newArenaRank;
    }

    public void setGuessGame(GuessGame guessGame) {
        this.guessGame = guessGame;
    }

    public GuessGame getGuessGame() {
        return this.guessGame;
    }

    public void setCostReward(CostReward costReward) {
        this.costReward = costReward;
    }

    public CostReward getCostReward() {
        return this.costReward;
    }

    public void setWaterPipeGame(WaterPipeGame waterPipeGame) {
        this.waterPipeGame = waterPipeGame;
    }

    public WaterPipeGame getWaterPipeGame() {
        return this.waterPipeGame;
    }

    public void setLinkupGame(LinkupGame linkupGame) {
        this.linkupGame = linkupGame;
    }

    public LinkupGame getLinkupGame() {
        return this.linkupGame;
    }

    public void setFilpGame(FilpGame filpGame) {
        this.filpGame = filpGame;
    }

    public FilpGame getFilpGame() {
        return this.filpGame;
    }

    public Talent getTalent() {
        return this.talent;
    }

    public void setTalent(Talent talent) {
        this.talent = talent;
    }

    public Daily getDaily() {
        return this.daily;
    }

    public void setDaily(Daily daily) {
        this.daily = daily;
    }

    public FeedbackApp getFeedbackApp() {
        return this.feedbackApp;
    }

    public void setFeedbackApp(FeedbackApp feedbackApp) {
        this.feedbackApp = feedbackApp;
    }
}
