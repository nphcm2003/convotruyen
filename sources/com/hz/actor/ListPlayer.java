package com.hz.actor;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.City;
import com.hz.core.Country;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.OpenVip;
import com.hz.core.PlayerBag;
import com.hz.core.ReportStatement;
import com.hz.core.Skill;
import com.hz.gui.GContainer;
import com.hz.gui.GLabel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.ChatMsg;
import com.hz.main.GameForm;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ListPlayer extends Player {
    public static final byte ACTOR_ACCEPTDISCIPLE_FIND_TYPE_ALL = 3;
    public static final byte ACTOR_ACCEPTDISCIPLE_FIND_TYPE_OFFLINE = 2;
    public static final byte ACTOR_ACCEPTDISCIPLE_FIND_TYPE_ONLINE = 1;
    public static final byte ACTOR_SELL_FIND_ORDER_BY_DF = -1;
    public static final byte ACTOR_SELL_FIND_ORDER_BY_LEVEL_ASC = 1;
    public static final byte ACTOR_SELL_FIND_ORDER_BY_LEVEL_DESC = 2;
    public static final byte ACTOR_SELL_FIND_ORDER_BY_MONEY_ASC = 3;
    public static final byte ACTOR_SELL_FIND_ORDER_BY_MONEY_DESC = 4;
    public static final byte ACTOR_SELL_FIND_TYPE_DF = 1;
    public static final byte ACTOR_SELL_FIND_TYPE_ID = 3;
    public static final byte ACTOR_SELL_FIND_TYPE_NAME = 2;
    public static final byte ACTOR_SELL_INFO_TYPE_CITY = 7;
    public static final byte ACTOR_SELL_INFO_TYPE_COUNTRY = 8;
    public static final byte ACTOR_SELL_INFO_TYPE_DETAIL = 1;
    public static final byte ACTOR_SELL_INFO_TYPE_ITEM = 2;
    public static final byte ACTOR_SELL_INFO_TYPE_PET_DATA = 5;
    public static final byte ACTOR_SELL_INFO_TYPE_PET_LIST = 4;
    public static final byte ACTOR_SELL_INFO_TYPE_SKILL = 3;
    public static final byte ACTOR_SELL_INFO_TYPE_STORAGE = 6;
    public static final byte ACTOR_SELL_INFO_TYPE_STORAGE_VIP = 9;
    public static final short FAG_IS_PHOTO = 1;
    public static final short FAG_IS_VIP = 2;
    public static final byte FRIEND_FLAG_IS_GM = 2;
    public static final byte FRIEND_FLAG_IS_TEACHER = 4;
    public static final byte FRIEND_FLAG_IS_VIP = 1;
    public static final byte FRIEND_FLAG_IS_VIP_CQ = 8;
    public static final int MAX_JOB_SELECT = 2;
    public static final int MAX_MODEL = 3;
    private static final int MENU_ADD_MASTER = 4;
    private static final int MENU_INVITE_COUNTRY = 3;
    private static final int MENU_VIEW_CARD = 1;
    private static final int MENU_VIEW_CITY = 2;
    private static final int MENU_VIEW_PHOTO = 0;
    public static final int MONSTER_BOOK_ALL_OPEN = 1;
    public static final int MONSTER_BOOK_OPEN = 2;
    public static final int UI_INTO_ACTOR_SELL_LIST = 15;
    public static final int UI_INTO_ARENA_SEE_OTHER = 18;
    public static final int UI_INTO_BLACK_LIST = 3;
    public static final int UI_INTO_CLOSEFRIEND_LIST = 19;
    public static final int UI_INTO_COUNTRY_APPLY = 6;
    public static final int UI_INTO_COUNTRY_MEM = 5;
    public static final int UI_INTO_COUNTRY_OTHER_MEM = 8;
    public static final int UI_INTO_ESCORT_TEAM = 7;
    public static final int UI_INTO_FRIEND_LIST = 2;
    public static final int UI_INTO_LOTTERY_DRAW_PLAYER = 17;
    public static final int UI_INTO_MASTER_LIST = 9;
    public static final int UI_INTO_MASTER_SHOP_LIST = 16;
    public static final int UI_INTO_NEAR_LIST = 0;
    public static final int UI_INTO_PHOTO_LIST = 13;
    public static final int UI_INTO_RANK_LIST = 14;
    public static final int UI_INTO_SOLDIER_APPLY = 11;
    public static final int UI_INTO_SOLDIER_LIST = 10;
    public static final int UI_INTO_TEMP_TALK = 4;
    public static final int UI_INTO_TYPE_CHAT = 1;
    public static final int UI_INTO_WARTOP_LIST = 12;
    public byte actorBuyJobIndex;
    public byte actorBuySexIndex;
    public byte actorBuySortIndex;
    public byte actorMasterJobIndex;
    public byte actorMasterStatusIndex;
    public int actorSearchValueID;
    public String actorSearchValueName;
    public short countryBookNum;
    public String disciple;
    public byte flag;
    private byte gridX;
    private byte gridY;
    public byte jobSelectIndex;
    public String killInfo;
    public int luckNum;
    public String manifesto;
    public int mapId;
    public String mapName;
    public byte model;
    public int ownerId;
    public String rewardDate;
    public int rewardMoney2;
    public int rewardMoney3;
    public Item rewarditem;
    public int sellPrice;
    public GameSprite sellSprite;
    public Object tempObj;
    public long times;
    public String winnerList;
    public static final String[] SortText = {GameText.STR_ACTOR_SELL_FIND_DF, GameText.STR_ACTOR_SELL_FIND_LEVEL_ASC, GameText.STR_ACTOR_SELL_FIND_LEVEL_DESC, GameText.STR_ACTOR_SELL_FIND_MONEY_ASC, GameText.STR_ACTOR_SELL_FIND_MONEY_DESC};
    private static short questionId = 0;
    private static boolean isVipType = false;
    private static boolean isSuperType = false;
    public static final String[] StatusText = {GameText.getText(174), GameText.STR_LIST_DESC_NOT_ONLINE, "Tất cả"};
    public byte actorSearchType = 1;
    Vector actorBuyList = new Vector();
    byte[] jobSortIDTable = {-1, 1, 2, 3, 4, 5, 6, 10, 11, 12};
    byte[] sexSortIDTable = {-1, 0, 1};
    byte[] SortEvent = {-1, 1, 2, 3, 4};
    Vector masterList = new Vector();
    byte[] statusIDTable = {1, 2, 3};

    public byte getSortEvent(int i) {
        if (i == 0) {
            return (byte) -1;
        }
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    b = 4;
                    if (i != 4) {
                        return (byte) -1;
                    }
                }
            }
        }
        return b;
    }

    public int getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(int i) {
        this.ownerId = i;
    }

    public boolean isFlag(int i) {
        return (i & this.flag) != 0;
    }

    public void setGridXY(int i, int i2) {
        this.gridX = (byte) i;
        this.gridY = (byte) i2;
    }

    public byte getGridX() {
        return this.gridX;
    }

    public byte getGridY() {
        return this.gridY;
    }

    public static ListPlayer fromBytesToCountryAssingMem(Message message) {
        if (message == null) {
            return null;
        }
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.setVipLevel2(message.getByte());
        listPlayer.setVipLevel3(message.getByte());
        listPlayer.setVip2LevelOverdue(message.getByte());
        listPlayer.setMaxVIP(message.getByte());
        listPlayer.setId(message.getInt());
        listPlayer.setName(message.getString());
        listPlayer.setLevel(message.getByte());
        listPlayer.setJob(message.getByte());
        listPlayer.setSex(message.getByte());
        listPlayer.setCountryRank(message.getByte());
        listPlayer.countryHonor = message.getInt();
        listPlayer.countryBookNum = message.getShort();
        if (!message.getBoolean()) {
            listPlayer.times = message.getInt();
        } else {
            listPlayer.setStatusBit(1);
        }
        message.getByte();
        listPlayer.setVipLevel(message.getByte());
        byte b = message.getByte();
        if (b == 1) {
            listPlayer.setStatusBit(262144);
        } else if (b == 2) {
            listPlayer.setStatusBit(65536);
        }
        return listPlayer;
    }

    public static Player fromBytesToEscortTeam(Message message) {
        Player player = null;
        if (message == null) {
            return null;
        }
        int i = message.getInt();
        byte b = message.getByte();
        if (b == 3) {
            player = new Player();
        } else if (b == 5) {
            Mercenary mercenary = new Mercenary();
            mercenary.groupId = message.getShort();
            player = mercenary;
        }
        player.id = i;
        player.icon1 = message.getLong();
        player.icon2 = message.getLong();
        player.icon3 = message.getLong();
        player.name = message.getString();
        player.level = message.getByte();
        player.job = message.getByte();
        player.hp = message.getInt();
        player.hpMax = message.getInt();
        player.setPlayerSprite(player.createSprite(false));
        return player;
    }

    public String getOnlineDesc() {
        if (isStatusBit(1)) {
            return GameText.getText(174);
        }
        String timeStrByMin = Utilities.getTimeStrByMin((int) this.times, false);
        if (Tool.isNullText(timeStrByMin)) {
            return GameText.getText(175);
        }
        return timeStrByMin + GameText.getText(176);
    }

    public String getWarTopNameInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName());
        sb.append(" (");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) getLevel()) + ""));
        sb.append(Define.getJobString(getJob()));
        sb.append(")");
        return sb.toString();
    }

    public String getMapName() {
        return this.mapName;
    }

    public void setMapName(String str) {
        this.mapName = str;
    }

    public long getTimes() {
        return this.times;
    }

    public int getLongLeaveTime() {
        return Utilities.getPlanTime(this.times);
    }

    public String getLeaveTime() {
        long times = getTimes() - System.currentTimeMillis();
        if (times <= 0) {
            return "";
        }
        int i = (int) (times / 60000);
        if (times % 60000 > 0) {
            i++;
        }
        return Utilities.getTimeStrByMin(i, true);
    }

    public void setTimes(long j) {
        this.times = j;
    }

    public byte getModel() {
        return this.model;
    }

    public void setModel(byte b) {
        this.model = b;
    }

    @Override // com.hz.actor.Model
    public void setSex(byte b) {
        super.setSex(b);
        this.icon1 &= -2;
        this.icon1 |= ((long) b) & 1;
    }

    @Override // com.hz.actor.Model
    public void setRace(byte b) {
        super.setRace(b);
        this.icon1 &= -7;
        this.icon1 |= (((long) b) & 3) << 1;
    }

    @Override // com.hz.actor.Model
    public void setJob(byte b) {
        super.setJob(b);
        this.icon1 &= -121;
        this.icon1 |= (((long) b) & 15) << 3;
    }

    public static ListPlayer getRandomCreatePlayer() {
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.setSex((byte) Tool.rand(0, 1));
        listPlayer.setRace((byte) Tool.rand(0, 1));
        listPlayer.initJobByRace(0);
        listPlayer.model = (byte) Tool.rand(3);
        return listPlayer;
    }

    public void initJobByRace(int i) {
        this.jobSelectIndex = (byte) i;
        setJob(Define.getJobByRace(this.race, i));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    public void setStyleDataToIcon() {
        long j;
        long j2 = 1;
        long handAndFeet = setHandAndFeet((((long) getSex()) & 1) | ((((long) getRace()) & 3) << 1) | ((((long) getJob()) & 15) << 3));
        byte b = this.model;
        if (b != 0) {
            j = 2;
            if (b == 1) {
                j2 = 2;
                j = 1;
            } else if (b != 2) {
                j = 1;
            } else {
                j2 = 3;
            }
        } else {
            j = 1;
        }
        setIcon1(handAndFeet | ((j2 & 15) << 7) | ((j & 15) << 13));
    }

    public static Vector doShowPlayerMenu(Model model, int i) {
        return doShowPlayerMenu(null, model, i, true, null);
    }

    public static void doShowPlayerMenu(UIHandler uIHandler, Model model, int i) {
        doShowPlayerMenu(uIHandler, model, i, false, null);
    }

    public static void doShowPlayerMenu(UIHandler uIHandler, Model model, int i, String str) {
        doShowPlayerMenu(uIHandler, model, i, false, str);
    }

    private static Vector doShowPlayerMenu(UIHandler uIHandler, Model model, int i, boolean z, String str) {
        Player player;
        String str2;
        if (model == null || model.isTabStatus(64) || (player = GameWorld.myPlayer) == null) {
            return null;
        }
        UIObject uIObject = uIHandler != null ? uIHandler.getUIObject() : null;
        ChatMsg chatMsg = uIObject != null ? uIObject.getChatMsg() : null;
        boolean zIsShopMode = model.isShopMode();
        boolean zIsBattleRemote = model.isBattleRemote();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (i == 1 && chatMsg != null && chatMsg.channel == 8) {
            if (!z && uIHandler != null) {
                UIHandler.createTitleChoiceMenu(Tool.getStringArrayByVector(vector), vector2, uIHandler, model, str);
            }
            return vector2;
        }
        boolean z2 = model.getId() != GameWorld.getPlayerID() && model.getId() >= 10;
        if (z2 && i != 15) {
            addChoiceMenu(vector, GameText.getText(106), vector2, UIHandler.EVENT_ALL_MENU_CHAT);
            addChoiceMenu(vector, GameText.getText(180), vector2, UIHandler.EVENT_ALL_MENU_SEE_INFO);
        }
        switch (i) {
            case 0:
                if (zIsBattleRemote) {
                    addChoiceMenu(vector, GameText.getText(181), vector2, UIHandler.EVENT_ALL_MENU_VIEW_BATTLE);
                }
                if (zIsShopMode) {
                    addChoiceMenu(vector, GameText.getText(GameText.TI_SEE_PLAYER_SHOP), vector2, UIHandler.EVENT_ALL_MENU_SEE_SHOP);
                } else {
                    if (!player.isMember() && !model.isPlayerTeam() && !player.getMemberById(model.id)) {
                        addChoiceMenu(vector, GameText.getText(184), vector2, UIHandler.EVENT_ALL_MENU_INVITE_TEAM);
                    }
                    if (!player.isPlayerTeam()) {
                        addChoiceMenu(vector, GameText.getText(16), vector2, UIHandler.EVENT_ALL_MENU_JOIN_TEAM);
                    }
                    if (!Model.isSameTeam(player, model) && !model.isMember()) {
                        addChoiceMenu(vector, GameText.getText(22), vector2, UIHandler.EVENT_ALL_MENU_PK);
                    }
                }
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addPlayerMenu(vector, vector2, 4, model);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addPlayerMenu(vector, vector2, 3, model);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addPlayerMenu(vector, vector2, 0, model);
                if (Tool.isBit(256, GameWorld.loginSetting)) {
                    addChoiceMenu(vector, GameText.getText(182), vector2, UIHandler.EVENT_ALL_MENU_SEE_ACHIEVE);
                    addChoiceMenu(vector, GameText2.STR_CHAT_UP2, vector2, UIDefine.EVENT_ALL_CHAT_UP);
                }
                break;
            case 1:
                if (chatMsg != null) {
                    if (chatMsg.isHaveItem()) {
                        addChoiceMenu(vector, GameText.getText(185), vector2, UIHandler.EVENT_ALL_MENU_CHAT_ITEM_SEE);
                    }
                    if (chatMsg.isLuckMoney()) {
                        addChoiceMenu(vector, GameText2.STR_GET_LUCKMONEY, vector2, UIDefine.EVENT_ALL_GET_LUACKMONEY);
                    }
                    if (chatMsg.isHaveMission()) {
                        addChoiceMenu(vector, GameText.getText(GameText.TI_SEE_MISSION), vector2, UIHandler.EVENT_ALL_MENU_CHAT_MISSION_SEE);
                    }
                    if (chatMsg.isCountry()) {
                        addChoiceMenu(vector, GameText.getText(187), vector2, UIHandler.EVENT_ALL_MENU_CHAT_COUNTRY_SEE);
                    }
                    if (Tool.isBit(32, chatMsg.flag)) {
                        addChoiceMenu(vector, GameText.getText(GameText.TI_BIND_PHONE), vector2, UIHandler.EVENT_ALL_MENU_BIND_PHONE);
                        addChoiceMenu(vector, GameText.getText(GameText.TI_BIND_EMAIL), vector2, 11301);
                    }
                    if (Tool.isBit(1, chatMsg.flag)) {
                        addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                    }
                    if (Tool.isBit(512, chatMsg.flag)) {
                        if (GameWorld.isQQVip) {
                            addChoiceMenu(vector, GameText.STR_QQ_DIAMOND_ACTIVATE, vector2, 11302);
                        } else {
                            addChoiceMenu(vector, GameText.getText(GameText.TI_VIP_ACTIVATE), vector2, 11302);
                        }
                    }
                }
                if (z2) {
                    addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                    addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                    addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                    if (chatMsg != null && (chatMsg.channel == 2 || chatMsg.channel == 5)) {
                        addChoiceMenu(vector, GameText.getText(184), vector2, UIHandler.EVENT_ALL_MENU_INVITE_TEAM);
                        addChoiceMenu(vector, GameText.getText(16), vector2, UIHandler.EVENT_ALL_MENU_JOIN_TEAM);
                    }
                    addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                    addPlayerMenu(vector, vector2, 1, model);
                }
                if (chatMsg != null && chatMsg.channel != 6 && !chatMsg.isLuckMoney()) {
                    addChoiceMenu(vector, GameText.getText(GameText.TI_CHAT_SAME_CHANNEL), vector2, UIHandler.EVENT_ALL_MENU_CHAT_SAME_CHANNEL);
                }
                if (chatMsg != null && !chatMsg.isLuckMoney()) {
                    addChoiceMenu(vector, GameText.getText(GameText.TI_SYSTEM_CHAT_SET), vector2, UIHandler.EVENT_ALL_MENU_CHAT_SET);
                }
                if (chatMsg != null && z2) {
                    addChoiceMenu(vector, GameText2.STR_REPORT_STATEMENT, vector2, UIDefine.EVENT_ALL_REPORT_STATEMENT);
                    ReportStatement.setMsg(chatMsg);
                }
                break;
            case 2:
                addChoiceMenu(vector, GameText2.STR_CHANGE_FRIEND_REMARDS, vector2, UIDefine.EVENT_ALL_CHANGE_FRIEND_REMARD);
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(GameText.TI_DELETE_FRIEND), vector2, UIHandler.EVENT_ALL_MENU_DEL_RELATION);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(GameText.TI_RELATION_FLY), vector2, UIHandler.EVENT_ALL_MENU_RELATION_FLY);
                addPlayerMenu(vector, vector2, 4, model);
                addChoiceMenu(vector, GameText.getText(184), vector2, UIHandler.EVENT_ALL_MENU_INVITE_TEAM);
                addChoiceMenu(vector, GameText.getText(16), vector2, UIHandler.EVENT_ALL_MENU_JOIN_TEAM);
                addPlayerMenu(vector, vector2, 3, model);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
            case 3:
                addChoiceMenu(vector, GameText2.STR_CHANGE_FRIEND_REMARDS, vector2, UIDefine.EVENT_ALL_CHANGE_FRIEND_REMARD);
                addChoiceMenu(vector, GameText.getText(138), vector2, UIHandler.EVENT_ALL_MENU_DEL_RELATION);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
            case 4:
            case 14:
            case 16:
            case 17:
            case 18:
                addPlayerMenu(vector, vector2, 4, model);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addPlayerMenu(vector, vector2, 3, model);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                addChoiceMenu(vector, GameText.getText(182), vector2, UIHandler.EVENT_ALL_MENU_SEE_ACHIEVE);
                break;
            case 5:
                byte countryRank = player.getCountryRank();
                if (countryRank > 0 && countryRank < model.getCountryRank()) {
                    if (countryRank >= 1 && countryRank <= 4) {
                        addChoiceMenu(vector, GameText.getText(GameText.TI_LEAVE_COUNTRY), vector2, UIHandler.EVENT_ALL_LEAVE_COUNTRY);
                    }
                    if (countryRank >= 1 && countryRank < 4) {
                        addChoiceMenu(vector, GameText.getText(GameText.TI_ADJUST_JOB), vector2, UIHandler.EVENT_ALL_MENU_COUNTRY_ADJUST_JOB);
                    }
                    if (countryRank == 1) {
                        addChoiceMenu(vector, GameText.getText(GameText.TI_BECOME_KING), vector2, UIHandler.EVENT_ALL_MENU_COUNTRY_BECOME_KING);
                    }
                }
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
            case 7:
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                break;
            case 8:
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
            case 9:
                addChoiceMenu(vector, GameText2.STR_CHANGE_FRIEND_REMARDS, vector2, UIDefine.EVENT_ALL_CHANGE_FRIEND_REMARD);
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(GameText.TI_RELATION_FLY), vector2, UIHandler.EVENT_ALL_MENU_RELATION_FLY);
                addChoiceMenu(vector, GameText.getText(GameText.TI_DEL_MASTER), vector2, UIHandler.EVENT_ALL_MENU_DEL_MASTER);
                addPlayerMenu(vector, vector2, 3, model);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
            case 10:
                addChoiceMenu(vector, GameText.getText(200), vector2, UIHandler.EVENT_ALL_SOLDIER_REMOVE);
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
            case 12:
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                break;
            case 13:
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                addChoiceMenu(vector, GameText.getText(183), vector2, UIHandler.EVENT_ALL_MENU_FRIEND);
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                break;
            case 15:
                addChoiceMenu(vector, GameText.getText(201), vector2, UIHandler.EVENT_ACTOR_BUY_PLAYER);
                addChoiceMenu(vector, GameText.getText(202), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_INFO);
                addChoiceMenu(vector, GameText.getText(203), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_BAG);
                addChoiceMenu(vector, GameText.getText(187), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_COUNTRY);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_CITY);
                addChoiceMenu(vector, GameText.getText(204), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_PETLIST);
                addChoiceMenu(vector, GameText.getText(205), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_STORE);
                if (!GameWorld.isQQVip) {
                    str2 = "VIP";
                } else {
                    str2 = GameText.STR_QQ_DIAMOND;
                }
                addChoiceMenu(vector, Utilities.manageString(GameText.STR_VIP_STORAGE_SEE, str2), vector2, UIHandler.EVENT_ALL_MENU_SHOPPLAYER_STORE_VIP);
                addChoiceMenu(vector, GameText.getText(182), vector2, UIHandler.EVENT_ALL_MENU_SEE_ACHIEVE_SHOP);
                addChoiceMenu(vector, GameText.getText(206), vector2, UIHandler.EVENT_ALL_MENU_CANTACT_SELLER);
                break;
            case 19:
                addChoiceMenu(vector, GameText2.STR_CHANGE_FRIEND_REMARDS, vector2, UIDefine.EVENT_ALL_CHANGE_FRIEND_REMARD);
                addChoiceMenu(vector, GameText.getText(42), vector2, UIHandler.EVENT_ALL_MENU_SEND_MAIL_BY_ID);
                addChoiceMenu(vector, GameText.getText(GameText.TI_DELETE_FRIEND), vector2, UIHandler.EVENT_ALL_MENU_DEL_RELATION);
                addChoiceMenu(vector, GameText.getText(131), vector2, UIHandler.EVENT_ALL_MENU_BLACK);
                addChoiceMenu(vector, GameText.getText(GameText.TI_RELATION_FLY), vector2, UIHandler.EVENT_ALL_MENU_RELATION_FLY);
                addPlayerMenu(vector, vector2, 4, model);
                addChoiceMenu(vector, GameText.getText(184), vector2, UIHandler.EVENT_ALL_MENU_INVITE_TEAM);
                addChoiceMenu(vector, GameText.getText(16), vector2, UIHandler.EVENT_ALL_MENU_JOIN_TEAM);
                addPlayerMenu(vector, vector2, 3, model);
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
                addPlayerMenu(vector, vector2, 1, model);
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                break;
        }
        if (!z && uIHandler != null) {
            UIHandler.createTitleChoiceMenu(Tool.getStringArrayByVector(vector), vector2, uIHandler, model, str);
        }
        return vector2;
    }

    private static void addPlayerMenu(Vector vector, Vector vector2, int i, Model model) {
        if (model == null) {
            return;
        }
        Player player = GameWorld.myPlayer;
        if (i == 0) {
            if (model.isHasPhoto()) {
                addChoiceMenu(vector, GameText.getText(190), vector2, UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
                return;
            }
            return;
        }
        if (i == 1) {
            if (model.isHasCard()) {
                addChoiceMenu(vector, GameText.getText(208), vector2, UIHandler.EVENT_ALL_CARD_VIEW);
                return;
            }
            return;
        }
        if (i == 2) {
            if (model.isHasCity()) {
                addChoiceMenu(vector, GameText.getText(135), vector2, UIHandler.EVENT_ALL_MENU_SEE_CITY);
            }
        } else {
            if (i == 3) {
                if (player == null || player.getCountryId() <= 0 || player.getCountryRank() < 1 || player.getCountryRank() > 4) {
                    return;
                }
                addChoiceMenu(vector, GameText.getText(134), vector2, UIHandler.EVENT_ALL_MENU_INVITE_COUNTRY);
                return;
            }
            if (i == 4 && player != null && !player.isMaster() && player.getLevel() <= 40) {
                addChoiceMenu(vector, GameText.getText(207), vector2, UIHandler.EVENT_ALL_MENU_ADD_MASTER);
            }
        }
    }

    private static void addChoiceMenu(Vector vector, String str, Vector vector2, int i) {
        vector.addElement(str);
        vector2.addElement(new Integer(i));
    }

    public static int getUIIntoType(UIHandler uIHandler) {
        if (uIHandler == null) {
            return -1;
        }
        int type = uIHandler.getType();
        if (type != 60) {
            if (type != 64) {
                return (type == 73 || type != 93) ? 0 : 7;
            }
            return 1;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(240);
        String text = ((GLabel) gWindowByEventType.focusWidget).getText();
        if (gWindowByEventType == null) {
            return 0;
        }
        if (text.equals(GameText.getText(126))) {
            return 2;
        }
        if (text.equals(GameText.getText(131))) {
            return 3;
        }
        if (text.equals(GameText.getText(GameText.TI_TEMP_TALK))) {
            return 4;
        }
        if (text.equals(GameText.getText(150))) {
            return 9;
        }
        return text.equals(GameText2.STR_CLOSE_FRIEND) ? 19 : 0;
    }

    public static boolean doRelationAddMsg(byte b, byte b2, Object obj) {
        Message messageCreateRelationAddById;
        String str;
        if (!SafeLock.doSafeLockVerify() || obj == null) {
            return false;
        }
        if (b2 == 1) {
            messageCreateRelationAddById = MsgHandler.createRelationAddById(b, ((Integer) obj).intValue());
        } else if (b2 == 2) {
            messageCreateRelationAddById = MsgHandler.createRelationAddByName(b, (String) obj);
        } else {
            messageCreateRelationAddById = b2 != 3 ? null : MsgHandler.createRelationAddByUid(b, (String) obj);
        }
        if (!MsgHandler.waitForRequest(messageCreateRelationAddById)) {
            return false;
        }
        if (b == 0) {
            str = GameText.STR_MAKE_FRIEND_SUCCEE;
        } else if (b != 1) {
            str = "Thao tác thành công!";
        } else {
            str = GameText.STR_NO_TALK_SUCCEE;
        }
        UIHandler.alertMessage(str);
        return true;
    }

    public static boolean doRelationDelMsg(byte b, int i) {
        if (!SafeLock.doSafeLockVerify() || !MsgHandler.waitForRequest(MsgHandler.createRelationDel(b, i))) {
            return false;
        }
        if (b == 0 || b == 7) {
            UIHandler.alertMessage(GameText.STR_DEL_FRIEND_SUCCEE);
        } else if (b == 1) {
            UIHandler.alertMessage(GameText.STR_TI_DEL_RELATION_SUCCEE);
        }
        return true;
    }

    public static boolean doRelationAddMaster(Model model) {
        if (!SafeLock.doSafeLockVerify() || model == null || !MsgHandler.waitForRequest(MsgHandler.createRelationAddMaster(model.getId()))) {
            return false;
        }
        UIHandler.alertMessage(GameText.STR_REQUEST_ADD_MASTER);
        return true;
    }

    public static boolean doRelationDelMaster(Model model) {
        if (!SafeLock.doSafeLockVerify() || model == null || UIHandler.waitForTwiceSureUI(GameText.getText(GameText.TI_DEL_MASTER), Utilities.manageString(GameText.STR_DEL_MASTER_ASK_CON, PowerString.makeColorString(((ListPlayer) model).getListDesc(false), 65280)), 3) == 20) {
            return false;
        }
        Message messageCreateRelationDelMaster = MsgHandler.createRelationDelMaster(model.getId());
        if (!MsgHandler.waitForRequest(messageCreateRelationDelMaster)) {
            return false;
        }
        byte b = messageCreateRelationDelMaster.getByte();
        if (b < 0) {
            UIHandler.errorMessage(messageCreateRelationDelMaster.getString());
            return false;
        }
        Player player = GameWorld.myPlayer;
        if (player != null) {
            player.addValue(65, b);
        }
        UIHandler.alertMessage(GameText.STR_DEL_MASTER_SUCCEE);
        return true;
    }

    public static Object[] doRelationListMsg(UIHandler uIHandler, int i, int i2) {
        GWindow gWindowByEventType;
        GLabel gLabel;
        String text;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(240)) == null || (gLabel = (GLabel) gWindowByEventType.focusWidget) == null || (text = gLabel.getText()) == null) {
            return null;
        }
        if (text.equals(GameText.getText(126))) {
            return doRelationFriendListMsg(i, i2);
        }
        if (text.equals(GameText.getText(131))) {
            return doRelationBlackListMsg(i, i2);
        }
        if (text.equals(GameText.getText(150))) {
            return doRelationMasterListMsg(i, i2);
        }
        if (text.equals(GameText2.STR_CLOSE_FRIEND)) {
            return doRelationCloseFriendListMsg(i, i2);
        }
        if (text.equals(GameText2.STR_TUTOR)) {
            return doRelationTutorListMsg(i, i2);
        }
        return null;
    }

    public static Object[] doRelationFriendListMsg(int i, int i2) {
        return doRelationListMsg(0, i, i2);
    }

    public static Object[] doRelationBlackListMsg(int i, int i2) {
        return doRelationListMsg(1, i, i2);
    }

    public static Object[] doRelationMasterListMsg(int i, int i2) {
        return doRelationListMsg(3, i, i2);
    }

    public static Object[] doRelationCloseFriendListMsg(int i, int i2) {
        return doRelationListMsg(7, i, i2);
    }

    public static Object[] doRelationTutorListMsg(int i, int i2) {
        return doRelationListMsg(8, i, i2);
    }

    public static Object[] doRelationListMsg(int i, int i2, int i3) {
        Message receiveMsg;
        Message receiveMsg2;
        Vector vector = new Vector();
        if (i == 8) {
            if (!MsgHandler.waitForRequest(MsgHandler.createRelationTutorList()) || (receiveMsg2 = MsgHandler.getReceiveMsg()) == null) {
                return null;
            }
            int i4 = receiveMsg2.getInt();
            if (i4 == 0) {
                byte b = receiveMsg2.getByte();
                for (int i5 = 0; i5 < b; i5++) {
                    ListPlayer listPlayer = new ListPlayer();
                    listPlayer.setId(receiveMsg2.getInt());
                    listPlayer.setName(receiveMsg2.getString());
                    listPlayer.setInfo(receiveMsg2.getString());
                    listPlayer.setTitle(receiveMsg2.getString());
                    listPlayer.setSex(receiveMsg2.getByte());
                    listPlayer.setRace(receiveMsg2.getByte());
                    listPlayer.setJob(receiveMsg2.getByte());
                    listPlayer.setLevel(receiveMsg2.getByte());
                    listPlayer.setStatusBit(1);
                    listPlayer.flag = (byte) 4;
                    listPlayer.model = (byte) 0;
                    vector.addElement(listPlayer);
                }
            }
            return new Object[]{vector, new Integer(i4)};
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createRelationList((byte) i, (byte) i2, (short) i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        if (s > 0) {
            byte b2 = receiveMsg.getByte();
            byte b3 = (i == 3 || i == 4) ? receiveMsg.getByte() : (byte) 0;
            for (int i6 = 0; i6 < b2; i6++) {
                try {
                    ListPlayer listPlayer2 = new ListPlayer();
                    listPlayer2.setId(receiveMsg.getInt());
                    listPlayer2.setName(receiveMsg.getString());
                    listPlayer2.setLevel(receiveMsg.getByte());
                    listPlayer2.setVipLevel2(receiveMsg.getByte());
                    listPlayer2.setVipLevel3(receiveMsg.getByte());
                    listPlayer2.setVip2LevelOverdue(receiveMsg.getByte());
                    listPlayer2.setMaxVIP(receiveMsg.getByte());
                    if (7 == i) {
                        listPlayer2.setCloseness(receiveMsg.getInt());
                    }
                    if (receiveMsg.getBoolean()) {
                        listPlayer2.setStatusBit(1);
                        listPlayer2.mapName = receiveMsg.getString();
                    } else {
                        listPlayer2.clearStatusBit(1);
                    }
                    listPlayer2.flag = receiveMsg.getByte();
                    byte b4 = receiveMsg.getByte();
                    if (!GameWorld.isQQVip) {
                        listPlayer2.setVipLevel(b4);
                    } else if (b4 > 50) {
                        listPlayer2.setVipLevel((byte) (b4 + 1));
                    } else if (b4 > 0) {
                        listPlayer2.setVipLevel((byte) (b4 + 10));
                    }
                    listPlayer2.setRemark(receiveMsg.getString());
                    listPlayer2.model = b3;
                    vector.addElement(listPlayer2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return new Object[]{vector, new Integer(s)};
    }

    public static boolean doSeePlayerMsg(Model model, ListPlayer listPlayer) {
        Message receiveMsg;
        if (model == null || listPlayer == null || !MsgHandler.waitForRequest(MsgHandler.createPlayerSee(model.getId())) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            listPlayer.setStatusBit(1);
            listPlayer.setId(receiveMsg.getInt());
            listPlayer.setName(receiveMsg.getString());
            listPlayer.setIp(receiveMsg.getString());
            listPlayer.setLevel(receiveMsg.getByte());
            listPlayer.setLevel2(receiveMsg.getByte());
            listPlayer.setJob(receiveMsg.getByte());
            listPlayer.setIcon1(receiveMsg.getLong());
            listPlayer.setIcon2(receiveMsg.getLong());
            listPlayer.setIcon3(receiveMsg.getLong());
            listPlayer.partnerName = receiveMsg.getString();
            listPlayer.combatPoint = receiveMsg.getInt();
            listPlayer.killCount = receiveMsg.getInt();
            listPlayer.Pkwincount = receiveMsg.getInt();
            listPlayer.Pklosecount = receiveMsg.getInt();
            listPlayer.countryName = receiveMsg.getString();
            String string = receiveMsg.getString();
            byte b = receiveMsg.getByte();
            if (b > 10) {
                listPlayer.setVipLevel((byte) (b - 10));
            } else {
                listPlayer.setVipLevel2(b);
            }
            listPlayer.setVipLevel3(receiveMsg.getByte());
            listPlayer.setVip2LevelOverdue(receiveMsg.getByte());
            listPlayer.setMaxVIP(receiveMsg.getByte());
            listPlayer.fromItemSetData(receiveMsg);
            byte b2 = receiveMsg.getByte();
            if (b2 > 0) {
                listPlayer.setBag(new PlayerBag(listPlayer));
            }
            for (int i = 0; i < b2; i++) {
                Item itemFromBytes = Item.fromBytes(receiveMsg);
                if (itemFromBytes != null) {
                    listPlayer.bag.setItem(itemFromBytes);
                }
            }
            listPlayer.setEnchantValue(receiveMsg.getInt());
            listPlayer.setIconpet1(receiveMsg.getShort());
            if (Tool.isNullText(string)) {
                listPlayer.setTitle(model.getTitle());
            } else {
                listPlayer.setTitle(string);
            }
            listPlayer.setMode(model.getMode());
            listPlayer.setLeaderID(model.getLeaderID());
            listPlayer.members = model.members;
            listPlayer.setPlayerSprite(listPlayer.createSprite(false));
            GameWorld.doGetItemSuit(listPlayer.getBagAllEquip());
            return true;
        }
        listPlayer.clearStatusBit(1);
        UIHandler.alertMessage(GameText.STR_DO_SEE_PLAYER_NOT_ONLINE);
        return false;
    }

    public static boolean doInviteTeamMsg(Player player, Model model) {
        if (player == null || model == null) {
            return false;
        }
        if (model.isPlayerTeam()) {
            UIHandler.alertMessage(GameText.STR_INIVITE_TEAM_OTHER_PLAYER);
            return false;
        }
        if (player.isMember()) {
            UIHandler.alertMessage(GameText.STR_INIVITE_TEAM_IS_MEMBER);
            return false;
        }
        MsgHandler.addSyncMessage(MsgHandler.createInviteTeamMsg((byte) 1, model.getId()));
        WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_INIVITE_TEAM, model.getName()));
        return true;
    }

    public static boolean doJoinTeamMsg(Player player, Model model) {
        if (player == null || model == null) {
            return false;
        }
        if (player.isPlayerTeam()) {
            UIHandler.alertMessage(GameText.STR_JOINTEAM_IS_PLAYER_TEAM);
            return false;
        }
        MsgHandler.addSyncMessage(MsgHandler.createInviteTeamMsg((byte) 2, model.getId()));
        WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_JOINTEAM, model.getName()));
        return true;
    }

    public static boolean doDelTeamMsg(Player player) {
        if (player == null) {
            return false;
        }
        if (!player.isLeader()) {
            UIHandler.alertMessage(GameText.STR_DEL_Team_IS_MEMBER);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createSetTeamMsg((byte) 3, 0))) {
            return false;
        }
        GameWorld.dismissTeam(player.getLeaderID());
        UIHandler.alertMessage(GameText.STR_DEL_TEAM_SUCCEE);
        return true;
    }

    public static boolean doLeaveTeamMsg(Player player) {
        if (player == null) {
            return false;
        }
        if (!player.isPlayerTeam()) {
            UIHandler.alertMessage(GameText.STR_LEAVE_TEAM_NOT_ON_TEAM);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createSelfLeaveTeamMsg())) {
            return false;
        }
        Model model = GameWorld.getModel(player.getLeaderID());
        if (model != null) {
            model.removeMember(player.getId());
        }
        UIHandler.alertMessage(GameText.STR_LEAVE_TEAM_SUCCEE);
        return true;
    }

    public static boolean doKickTeamerMsg(Player player, Model model) {
        if (player == null || model == null) {
            return false;
        }
        if (!player.isPlayerLeader()) {
            UIHandler.alertMessage(GameText.STR_KICK_TEAM_IS_MEMBER);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createSetTeamMsg((byte) 4, model.getId()))) {
            return false;
        }
        player.removeMember(model.getId());
        UIHandler.alertMessage(GameText.STR_KICK_TEAM_MEMBER_SUCCEE);
        return true;
    }

    public static boolean doChangeLeaderMsg(Player player, Model model) {
        if (player == null || model == null) {
            return false;
        }
        if (player.isPlayerLeader()) {
            return MsgHandler.waitForRequest(MsgHandler.createSetTeamMsg((byte) 2, model.getId()));
        }
        UIHandler.alertMessage(GameText.STR_CHANGE_LEADER_IS_MEMBER);
        return false;
    }

    public static Object[] doMonsterBookListMsg(UIObject uIObject, int i, int i2, int i3) {
        Message receiveMsg;
        short s;
        short s2;
        short s3;
        if (!MsgHandler.waitForRequest(MsgHandler.createMonsterBookList(i, i2, i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        if (i == 1) {
            s = receiveMsg.getShort();
            s3 = receiveMsg.getShort();
            s2 = s;
        } else {
            if (i == 2) {
                s = receiveMsg.getShort();
                s2 = receiveMsg.getShort();
            } else {
                s = 0;
                s2 = 0;
            }
            s3 = s2;
        }
        short s4 = receiveMsg.getShort();
        uIObject.intValue2 = s;
        uIObject.intValue3 = s3;
        Vector vector = new Vector();
        for (int i4 = 0; i4 < s4; i4++) {
            ListPlayer listPlayer = new ListPlayer();
            if (i == 1 ? receiveMsg.getBoolean() : true) {
                listPlayer.partnerId = receiveMsg.getShort();
                listPlayer.id = receiveMsg.getShort();
                listPlayer.name = receiveMsg.getString();
                listPlayer.mapName = receiveMsg.getString();
            } else {
                listPlayer.partnerId = receiveMsg.getShort();
            }
            vector.addElement(listPlayer);
        }
        return new Object[]{vector, new Integer(s2)};
    }

    public static boolean doMonsterBookDetailMsg(ListPlayer listPlayer) {
        Message receiveMsg;
        if (listPlayer == null || !listPlayer.isHasMonsterBook()) {
            return false;
        }
        if (listPlayer.isTabStatus(128)) {
            return true;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createMonsterBookDetail((short) listPlayer.id)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        listPlayer.info = receiveMsg.getString();
        listPlayer.title = receiveMsg.getString();
        listPlayer.tempObj = Utilities.loadColorImage(receiveMsg.getBytes(), null);
        listPlayer.setTabStatus(true, 128);
        return true;
    }

    public boolean isHasMonsterBook() {
        return getId() > 0;
    }

    public static String getPlayerListInfo(ListPlayer listPlayer) {
        String str = "";
        if (listPlayer == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = new StringBuilder();
        sb.append(listPlayer.getName());
        sb.append("(");
        sb.append(Define.getSexString(listPlayer.getSex()));
        sb.append(") ");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) listPlayer.getLevel()) + ""));
        sb.append("\n");
        stringBuffer.append(sb.toString());
        stringBuffer.append(Define.getRaceString(listPlayer.getRace()) + " " + Define.getJobString(listPlayer.getJob()) + "\n");
        stringBuffer.append(Utilities.manageString(GameText.STR_PLAYER_LIST_INFO_MAP, listPlayer.getMapName()));
        if (listPlayer.isStatusBit(4)) {
            String leaveTime = listPlayer.getLeaveTime();
            if (!Tool.isNullText(leaveTime)) {
                str = "" + Utilities.manageString(GameText.STR_PLAYER_LIST_TEMP_DEL, leaveTime);
            }
        }
        if (listPlayer.isStatusBit(8)) {
            str = str + GameText.STR_PLAYER_LIST_STATUS_FROST;
        }
        if (listPlayer.isStatusBit(16)) {
            str = str + GameText.STR_PLAYER_LIST_STATUS_SELL;
        }
        if (listPlayer.isStatusBit(32)) {
            str = str + GameText.STR_PLAYER_LIST_STATUS_ENGAGE;
        }
        if (listPlayer.isStatusBit(64)) {
            str = str + GameText.STR_PLAYER_LIST_STATUS_CLOSE;
        }
        if (listPlayer.isStatusBit(128)) {
            str = str + GameText.STR_PLAYER_LIST_STATUS_MOUTH;
        }
        if (listPlayer.isTabStatus(512)) {
            String leaveTime2 = listPlayer.getLeaveTime();
            if (!Tool.isNullText(leaveTime2)) {
                str = (str + Utilities.manageString(GameText.STR_PLAYER_LIST_OFFLINE_DOING, listPlayer.getInfo())) + Utilities.manageString(GameText.STR_PLAYER_LIST_OFFLINE_TIME, leaveTime2);
            }
        }
        if (listPlayer.isStatusBit(256)) {
            str = str + GameText.STR_PLAYER_LIST_STATUS_COMMENTS;
        }
        if (!Tool.isNullText(str)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_PLAYER_LIST_STATUS, str));
        }
        return stringBuffer.toString();
    }

    public String getListDesc(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.name;
        if (!Tool.isNullText(this.remark) && z) {
            str = this.remark;
        }
        stringBuffer.append(str);
        StringBuilder sb = new StringBuilder("(");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) this.level) + ""));
        stringBuffer.append(sb.toString());
        if (isStatusBit(1)) {
            stringBuffer.append(" " + GameText.getText(174));
        } else {
            stringBuffer.append(" Offline");
        }
        if (GameWorld.myPlayer != null && GameWorld.myPlayer.partnerId == this.id) {
            stringBuffer.append(" Bạn đời");
        }
        byte b = this.model;
        if (b == 3) {
            stringBuffer.append(" Sư phụ");
        } else if (b == 4) {
            stringBuffer.append(" Đệ tử");
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public static void doSeePlayerPet(Player player, Item item, UIHandler uIHandler) {
        MyPet myPet = (MyPet) player.getPet();
        if (myPet == null) {
            myPet = new MyPet(player);
        }
        myPet.petItem = item;
        if (MyPet.doPetInfoMsg(myPet, 4, new Object[]{new Integer(player.getId())})) {
            player.setPet(myPet);
            UIHandler.createPetInfoUI(myPet, uIHandler, (byte) 1);
        }
    }

    public static void doActorSellList() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIHandler.EVENT_ALL_SKILL_AUTO_INITIATIVE)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                Player playerFromBytesToActorSellList = fromBytesToActorSellList(receiveMsg);
                if (playerFromBytesToActorSellList != null) {
                    playerFromBytesToActorSellList.setPlayerSprite(playerFromBytesToActorSellList.createSprite(false));
                    vector.addElement(playerFromBytesToActorSellList);
                }
            }
            UIHandler.createActorSellListUI(vector, receiveMsg.getInt(), receiveMsg.getInt());
        }
    }

    public static Player fromBytesToActorSellList(Message message) {
        if (message == null) {
            return null;
        }
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.id = message.getInt();
        listPlayer.name = message.getString();
        listPlayer.sex = message.getByte();
        listPlayer.race = message.getByte();
        listPlayer.job = message.getByte();
        listPlayer.level = message.getByte();
        listPlayer.icon1 = message.getLong();
        listPlayer.icon2 = message.getLong();
        listPlayer.icon3 = message.getLong();
        if (message.getBoolean()) {
            listPlayer.setStatusBit(16);
            listPlayer.sellPrice = message.getInt();
        }
        return listPlayer;
    }

    public static boolean doActorSell(UIHandler uIHandler, Player player) {
        int i;
        int i2;
        if (!SafeLock.doSafeLockVerify() || player == null) {
            return false;
        }
        ListPlayer listPlayer = (ListPlayer) player;
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject != null) {
            i2 = uIObject.intValue1;
            i = uIObject.intValue2;
        } else {
            i = 0;
            i2 = 0;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createInputForm(51, GameText.STR_ACTOR_SELL, Utilities.manageString(GameText.STR_ACTOR_SELL_PRICE_LIMITS, i2 + "~" + i), "", 6, 2));
        if (messageWaitForGameForm == null) {
            return false;
        }
        int i3 = messageWaitForGameForm.getInt();
        if (UIHandler.waitForTwiceSureUI(GameText.STR_ACTOR_SELL, Utilities.manageString(GameText.STR_ACTOR_SELL_ASK_UP, i3 + GameText.STR_MONEY1), 3) == 20) {
            return false;
        }
        Message message = new Message(11040);
        message.putInt(listPlayer.id);
        message.putInt(i3);
        if (!MsgHandler.waitForRequest(message)) {
            return false;
        }
        listPlayer.sellPrice = i3;
        listPlayer.setStatusBit(16);
        return true;
    }

    public static boolean doCancelActorSell(Player player) {
        if (!SafeLock.doSafeLockVerify() || player == null || UIHandler.waitForTwiceSureUI(GameText.STR_ACTOR_SELL_CANCEL, GameText.STR_ACTOR_SELL_ASK_DOWN, 3) == 20) {
            return false;
        }
        Message message = new Message(UIDefine.EVENT_ALL_GET_LUACKMONEY);
        message.putInt(player.id);
        if (!MsgHandler.waitForRequest(message)) {
            return false;
        }
        player.clearStatusBit(16);
        return true;
    }

    public static void doActorSellMyMenuAction(UIHandler uIHandler, Player player, int i) {
        boolean zDoActorSell;
        if (i == 11190) {
            zDoActorSell = doActorSell(uIHandler, player);
        } else {
            zDoActorSell = i != 11191 ? false : doCancelActorSell(player);
        }
        if (!zDoActorSell || uIHandler == null) {
            return;
        }
        UIHandler.updateDataToActorSellList(uIHandler);
    }

    public Vector getSortJobMenuList() {
        Vector vector = new Vector();
        for (int i = 0; i < this.jobSortIDTable.length; i++) {
            byte jobEvent = getJobEvent(i);
            if (jobEvent < 0) {
                vector.addElement("Tất cả");
            } else {
                vector.addElement(Define.getJobString(jobEvent));
            }
        }
        return vector;
    }

    public String getJobStr() {
        Vector sortJobMenuList = getSortJobMenuList();
        if (Tool.isArrayIndexOutOfBounds(this.actorBuyJobIndex, sortJobMenuList)) {
            return "";
        }
        return (String) sortJobMenuList.elementAt(this.actorBuyJobIndex);
    }

    public byte getJobEvent(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.jobSortIDTable)) {
            return (byte) -1;
        }
        return this.jobSortIDTable[i];
    }

    public Vector getSortSexMenuList() {
        Vector vector = new Vector();
        for (int i = 0; i < this.sexSortIDTable.length; i++) {
            byte sexEvent = getSexEvent(i);
            if (sexEvent < 0) {
                vector.addElement(GameText.STR_ACTOR_SELL_FIND_DF);
            } else {
                vector.addElement(Define.getSexString(sexEvent));
            }
        }
        return vector;
    }

    public String getSexStr() {
        Vector sortSexMenuList = getSortSexMenuList();
        if (Tool.isArrayIndexOutOfBounds(this.actorBuySexIndex, sortSexMenuList)) {
            return "";
        }
        return (String) sortSexMenuList.elementAt(this.actorBuySexIndex);
    }

    public byte getSexEvent(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.sexSortIDTable)) {
            return (byte) -1;
        }
        return this.sexSortIDTable[i];
    }

    public static String getSortString(int i) {
        if (i >= 0) {
            String[] strArr = SortText;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "sort_" + i;
    }

    public static Object[] doActorBuy(ListPlayer listPlayer, int i, int i2) {
        Message receiveMsg;
        short s;
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_TOP_NUM);
        byte jobEvent = listPlayer.getJobEvent(listPlayer.actorBuyJobIndex);
        byte sexEvent = listPlayer.getSexEvent(listPlayer.actorBuySexIndex);
        byte sortEvent = listPlayer.getSortEvent(listPlayer.actorBuySortIndex);
        message.putByte(listPlayer.actorSearchType);
        byte b = listPlayer.actorSearchType;
        if (b == 2) {
            message.putString(listPlayer.actorSearchValueName);
        } else if (b == 3) {
            message.putInt(listPlayer.actorSearchValueID);
        } else {
            message.putByte(jobEvent);
            message.putByte(sexEvent);
            message.putByte(sortEvent);
        }
        message.putByte((byte) i);
        message.putShort((short) i2);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null || (s = receiveMsg.getShort()) < 0) {
            return null;
        }
        byte b2 = receiveMsg.getByte();
        listPlayer.actorBuyList = new Vector();
        for (int i3 = 0; i3 < b2; i3++) {
            ListPlayer listPlayerFromBytesToActorBuyList = fromBytesToActorBuyList(receiveMsg);
            if (listPlayerFromBytesToActorBuyList != null) {
                listPlayer.actorBuyList.addElement(listPlayerFromBytesToActorBuyList);
            }
        }
        return new Object[]{listPlayer.actorBuyList, new Integer(s)};
    }

    public static ListPlayer fromBytesToActorBuyList(Message message) {
        if (message == null) {
            return null;
        }
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.id = message.getInt();
        listPlayer.name = message.getString();
        listPlayer.sex = message.getByte();
        listPlayer.race = message.getByte();
        listPlayer.job = message.getByte();
        listPlayer.level = message.getByte();
        listPlayer.icon1 = message.getLong();
        listPlayer.icon2 = message.getLong();
        listPlayer.icon3 = message.getLong();
        listPlayer.sellPrice = message.getInt();
        listPlayer.ownerId = message.getInt();
        listPlayer.setPlayerSprite(listPlayer.createSprite(false));
        listPlayer.sellSprite = listPlayer.getPlayerSprite();
        return listPlayer;
    }

    public ListPlayer getListPlayerInfoData(int i) {
        Vector vector = this.actorBuyList;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.actorBuyList)) {
            return null;
        }
        return (ListPlayer) this.actorBuyList.elementAt(i);
    }

    public boolean doActorSearchType(UIHandler uIHandler) {
        try {
            Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createActorSellSearch());
            if (messageWaitForGameForm == null) {
                return false;
            }
            byte b = messageWaitForGameForm.getByte();
            String string = messageWaitForGameForm.getString();
            if (b == 2) {
                this.actorSearchType = (byte) 2;
                this.actorSearchValueName = string;
            } else if (b == 3) {
                this.actorSearchType = (byte) 3;
                this.actorSearchValueID = Define.getIdByAreaID(string, GameWorld.getPlayerID());
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public static void doActorSelectJob(UIHandler uIHandler, ListPlayer listPlayer, GWidget gWidget) {
        GContainer frameContainer;
        Vector sortJobMenuList = listPlayer.getSortJobMenuList();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        String[] stringArrayByVector = Tool.getStringArrayByVector(sortJobMenuList);
        int i = 0;
        while (true) {
            byte[] bArr = listPlayer.jobSortIDTable;
            if (i >= bArr.length) {
                break;
            }
            vector.addElement(new Integer(bArr[i]));
            vector2.addElement(new Integer(-1));
            i++;
        }
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(stringArrayByVector, sortJobMenuList, Utilities.getMenuWidth(stringArrayByVector), UIAction.getUIActionInstance(), (short) 38, uIHandler, -1);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gWidget == null) {
            return;
        }
        frameContainer.setPos(gWidget.getXX(), (gWidget.getYY() + gWidget.getH()) - 2);
    }

    public static void doActorSelectSex(UIHandler uIHandler, ListPlayer listPlayer, GWidget gWidget) {
        GContainer frameContainer;
        Vector sortSexMenuList = listPlayer.getSortSexMenuList();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        String[] stringArrayByVector = Tool.getStringArrayByVector(sortSexMenuList);
        int i = 0;
        while (true) {
            byte[] bArr = listPlayer.sexSortIDTable;
            if (i >= bArr.length) {
                break;
            }
            vector.addElement(new Integer(bArr[i]));
            vector2.addElement(new Integer(-1));
            i++;
        }
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(stringArrayByVector, sortSexMenuList, Utilities.getMenuWidth(stringArrayByVector) + 30, UIAction.getUIActionInstance(), (short) 39, uIHandler, -1);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gWidget == null) {
            return;
        }
        frameContainer.setPos(gWidget.getXX(), (gWidget.getYY() + gWidget.getH()) - 2);
    }

    public static void doActorSelectSort(UIHandler uIHandler, ListPlayer listPlayer, GWidget gWidget) {
        GContainer frameContainer;
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        for (int i = 0; i < SortText.length; i++) {
            vector.addElement(getSortString(i));
            vector2.addElement(new Integer(listPlayer.SortEvent[i]));
            vector3.addElement(new Integer(-1));
        }
        String[] stringArrayByVector = Tool.getStringArrayByVector(vector);
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(stringArrayByVector, vector, Utilities.getMenuWidth(stringArrayByVector) - 12, UIAction.getUIActionInstance(), (short) 40, uIHandler, -1);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gWidget == null) {
            return;
        }
        frameContainer.setPos(gWidget.getXX() - 20, (gWidget.getYY() + gWidget.getH()) - 2);
    }

    public boolean doActorSellBuy(int i) {
        ListPlayer listPlayerInfoData;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || (listPlayerInfoData = getListPlayerInfoData(i)) == null) {
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_ACTOR_SELL_BUY, Utilities.manageString(GameText.STR_ACTOR_SELL_BUY_ASK, listPlayerInfoData.sellPrice + Player.getMoneyText(11)), 3) == 20 || !Model.checkEnoughMoney(listPlayerInfoData.sellPrice, 0, 0)) {
            return false;
        }
        Message message = new Message(11048);
        message.putInt(listPlayerInfoData.id);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i2 = receiveMsg.getInt();
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return false;
        }
        player.setMoneyByType(11, i2);
        return true;
    }

    public static void doSeeSellActorInfo(Model model, byte b, MyPet myPet) {
        UIHandler uIHandlerCreateStorageUI;
        Message receiveMsg;
        Message receiveMsg2;
        Message receiveMsg3;
        if (model != null && (model instanceof ListPlayer)) {
            ListPlayer listPlayer = (ListPlayer) model;
            if (b == 1 || b == 2 || b == 3 || b == 4 ? !listPlayer.isTabStatus(131072) : b != 6 ? b != 9 || !listPlayer.isTabStatus(2097152) : !listPlayer.isTabStatus(262144)) {
                Message message = new Message(UIHandler.EVENT_ALL_PLAYERCARD_BACKGROUND);
                message.putInt(listPlayer.id);
                if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                    byte b2 = receiveMsg.getByte();
                    Tool.debug("size=" + ((int) b2));
                    for (int i = 0; i < b2; i++) {
                        Message message2 = new Message(UIHandler.EVENT_ALL_PLAYERCARD_STYLE);
                        message2.putInt(listPlayer.id);
                        message2.putInt(i);
                        Tool.debug("发送11172协议 i=" + i);
                        if (!MsgHandler.waitForRequest(message2) || (receiveMsg3 = MsgHandler.getReceiveMsg()) == null) {
                            return;
                        }
                        short s = receiveMsg3.getShort();
                        short s2 = receiveMsg3.getShort();
                        Vector vectorProcessDataPlayerItemMsg = MsgHandler.processDataPlayerItemMsg(receiveMsg3);
                        Tool.debug("接收11172协议 i=" + i + ",startPos=" + ((int) s) + ",endPos=" + ((int) s2) + ",itemList数量=" + vectorProcessDataPlayerItemMsg.size());
                        if (listPlayer.bag == null) {
                            listPlayer.bag = new PlayerBag(listPlayer);
                        } else {
                            listPlayer.bag.clearItem2(s, s2);
                        }
                        listPlayer.bag.initBagItem(vectorProcessDataPlayerItemMsg);
                    }
                    Message message3 = new Message(11049);
                    message3.putInt(listPlayer.id);
                    message3.putByte(b);
                    if (b == 5) {
                        message3.putShort((myPet == null || myPet.petItem == null) ? (short) -1 : myPet.petItem.slotPos);
                    }
                    if (MsgHandler.waitForRequest(message3) && (receiveMsg2 = MsgHandler.getReceiveMsg()) != null) {
                        switch (b) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                MsgHandler.processDataPlayerDetail(receiveMsg2, listPlayer);
                                Vector vectorProcessDataPlayerItemMsg2 = MsgHandler.processDataPlayerItemMsg(receiveMsg2);
                                if (listPlayer.bag == null) {
                                    listPlayer.bag = new PlayerBag(listPlayer);
                                    listPlayer.bag.initBagItem(vectorProcessDataPlayerItemMsg2);
                                }
                                listPlayer.skillList = MsgHandler.processDataPlayerSkillMsg(receiveMsg2, true);
                                listPlayer.talentList = MsgHandler.processDataPlayerTalentMsg(receiveMsg2, true);
                                listPlayer.formationList = Skill.doGetFormation(receiveMsg2);
                                listPlayer.setTabStatus(true, 131072);
                                break;
                            case 5:
                                if (!myPet.isTabStatus(32)) {
                                    myPet.setTabStatus(true, 32);
                                    MyPet.fromBytesDetail(receiveMsg2, myPet);
                                    if (myPet != null) {
                                        myPet.refreshWorldSprite();
                                    }
                                }
                                UIHandler.createPetInfoUI(myPet, null, (byte) 3);
                                break;
                            case 6:
                                listPlayer.numStroe = receiveMsg2.getByte();
                                Vector vectorProcessDataPlayerItemMsg3 = MsgHandler.processDataPlayerItemMsg(receiveMsg2);
                                if (listPlayer.bag == null) {
                                    listPlayer.bag = new PlayerBag(listPlayer);
                                }
                                listPlayer.bag.initBagItem(vectorProcessDataPlayerItemMsg3);
                                listPlayer.setTabStatus(true, 262144);
                                break;
                            case 7:
                                City cityFromBytes = City.fromBytes(receiveMsg2);
                                cityFromBytes.isOtherPlayer = true;
                                UIHandler.createCityInfoUI(cityFromBytes);
                                break;
                            case 8:
                                listPlayer.countryHonor = receiveMsg2.getInt();
                                listPlayer.countryRank = receiveMsg2.getByte();
                                listPlayer.status = receiveMsg2.getInt();
                                Country country = new Country(-1);
                                Country.fromBytes(country, receiveMsg2);
                                country.sellPlayer = listPlayer;
                                UIHandler.createCountryStatusUI(country, (byte) 2);
                                break;
                            case 9:
                                receiveMsg2.getByte();
                                Vector vectorProcessDataPlayerItemMsg4 = MsgHandler.processDataPlayerItemMsg(receiveMsg2);
                                if (listPlayer.bag == null) {
                                    listPlayer.bag = new PlayerBag(listPlayer);
                                }
                                listPlayer.bag.initBagItem(vectorProcessDataPlayerItemMsg4);
                                listPlayer.setTabStatus(true, 2097152);
                                break;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (b != 1) {
                if (b == 2) {
                    UIHandler.createWorldEquipUI(listPlayer, 0);
                    return;
                }
                if (b != 3) {
                    if (b == 4) {
                        UIHandler.createMercenaryListUI(listPlayer, (byte) 4);
                        return;
                    }
                    if (b != 6) {
                        if (b == 9 && (uIHandlerCreateStorageUI = UIHandler.createStorageUI((byte) 5, listPlayer)) != null) {
                            GWidget gWidgetByEventType = uIHandlerCreateStorageUI.getGWidgetByEventType(38);
                            if (gWidgetByEventType != null) {
                                gWidgetByEventType.setShow(false);
                            }
                            GWidget gWidgetByEventType2 = uIHandlerCreateStorageUI.getGWidgetByEventType(UIDefine.EVENT_ALL_ENCHANT_SELL);
                            if (gWidgetByEventType2 != null) {
                                gWidgetByEventType2.setShow(false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    UIHandler uIHandlerCreateStorageUI2 = UIHandler.createStorageUI((byte) 3, listPlayer);
                    if (uIHandlerCreateStorageUI2 != null) {
                        GWidget gWidgetByEventType3 = uIHandlerCreateStorageUI2.getGWidgetByEventType(38);
                        if (gWidgetByEventType3 != null) {
                            gWidgetByEventType3.setShow(false);
                        }
                        GWidget gWidgetByEventType4 = uIHandlerCreateStorageUI2.getGWidgetByEventType(UIDefine.EVENT_ALL_ENCHANT_SELL);
                        if (gWidgetByEventType4 != null) {
                            gWidgetByEventType4.setShow(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            UIHandler.createWorldPlayerInfoUI(listPlayer, -2);
        }
    }

    public static void doSeeActorSell(UIHandler uIHandler, ListPlayer listPlayer, int i) {
        ListPlayer listPlayerInfoData;
        if (listPlayer == null || (listPlayerInfoData = listPlayer.getListPlayerInfoData(i)) == null) {
            return;
        }
        doShowPlayerMenu(uIHandler, listPlayerInfoData, 15);
    }

    public static void doOpenVIP(Item item, UIHandler uIHandler) {
        if (GameWorld.isQQVip) {
            doOpenVIP(item, uIHandler, true);
        } else {
            doOpenVIP(item, uIHandler, false);
        }
    }

    public static void doOpenVIP(Item item, UIHandler uIHandler, boolean z) {
        Message receiveMsg;
        String strManageString;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        Message message = new Message(11053);
        if (z) {
            message.putByte((byte) 1);
        } else {
            message.putByte((byte) 0);
        }
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            if (GameWorld.myPlayer.getVipLevel2() < 1) {
                strManageString = Utilities.manageString(GameText.STR_VIP_PAST_DUE_INFO, new String[]{"VIP", "VIP", "VIP", "VIP"});
            } else {
                strManageString = Utilities.manageString(GameText2.STR_VIP_PAST_DUE_INFO, new String[]{"VIP", "VIP", "VIP", "VIP"});
            }
            if (b < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            if (b == 1) {
                Tool.platformRequest(receiveMsg.getString());
                return;
            }
            short s = receiveMsg.getShort();
            if (s > 0) {
                for (int i = 0; i < s; i++) {
                    int i2 = receiveMsg.getShort();
                    String string = receiveMsg.getString();
                    int[] iArr = {i2, receiveMsg.getInt(), receiveMsg.getByte()};
                    vector.addElement(string);
                    vector2.addElement(iArr);
                }
            }
            Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
            if (player.getVipLevel() > 0) {
                if (item == null) {
                    item = player.bag.getItem(17);
                }
                if (item != null) {
                    long jCurrentTimeMillis = item.expireTime - System.currentTimeMillis();
                    if (jCurrentTimeMillis > 0) {
                        strManageString = Utilities.manageString(GameText.STR_VIP_TIME_INFO, new String[]{"VIP", getTime(jCurrentTimeMillis), "VIP"});
                    }
                    if (GameWorld.isQQVip && jCurrentTimeMillis < Utilities.MILLIS_IN_DAY) {
                        strManageString = GameText2.STR_VIP_TIME_INFO2;
                    }
                }
            } else {
                strManageString = Utilities.manageString(GameText.STR_VIP_ACTIVATE_INFO, new String[]{"VIP", "VIP", "VIP"});
            }
            UIHandler.createAreaMessageWin(strManageString + "", Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 33, uIHandler);
        }
    }

    public static void vipSelect(UIHandler uIHandler, int[] iArr) {
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || uIHandler == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_VIP_PAY_ASK, PowerString.makeColorString(Model.getMoneyText(iArr[2]) + iArr[1], 16711680)), 3) == 20) {
            return;
        }
        switch (iArr[2]) {
            case 11:
                if (!Model.checkEnoughMoney(iArr[1], 0, 0)) {
                    return;
                }
                break;
            case 12:
                if (!Model.checkEnoughMoney(0, iArr[1], 0)) {
                    return;
                }
                break;
            case 13:
                if (!Model.checkEnoughMoney(0, 0, iArr[1])) {
                    return;
                }
                break;
        }
        byte vipLevel = player.getVipLevel();
        Message message = new Message(11054);
        message.putShort((short) iArr[0]);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            int i = receiveMsg.getInt();
            byte b2 = receiveMsg.getByte();
            long j = receiveMsg.getLong();
            byte b3 = receiveMsg.getByte();
            byte b4 = receiveMsg.getByte();
            if (GameWorld.isQQVip) {
                GameWorld.myPlayer.setIsVIPActive(receiveMsg.getByte());
            }
            if (j > 0) {
                getTime(j);
            }
            Item itemFromBytes = Item.fromBytes(receiveMsg);
            player.fromItemSetData(receiveMsg);
            player.fromSkillData(receiveMsg);
            if (itemFromBytes != null) {
                player.bag.setItem(itemFromBytes, (short) 17);
            }
            player.setMoneyByType(b, i);
            player.vipLevel = b2;
            player.setVipLevel2(b2);
            player.setVipLevel3(b3);
            player.vip2LevelOverdue = b4;
            if (j > 0) {
                player.setStatusBit(1024);
            }
            player.refreshWorldSprite();
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.close();
                if (itemFromBytes != null && player.bag != null) {
                    UIHandler.updateDataToPlayerEquipUI(parent.getParent(), player, false);
                }
            } else {
                UIHandler uIByType = UIHandler.getUIByType(2);
                if (uIByType != null) {
                    UIHandler.updateDataToPlayerEquipUI(uIByType, GameWorld.myPlayer, false);
                }
            }
            if (vipLevel > 0) {
                if (player.getVipLevel2() < 2) {
                    UIHandler.alertMessage(GameText.STR_VIP_RENEWAL_SUCCEE);
                    return;
                } else {
                    UIHandler.alertMessage(GameText2.STR_VIP_RENEWAL_SUCCEE);
                    return;
                }
            }
            UIHandler.alertMessage(GameText.STR_VIP_ACTIVATE_SUCCEE);
        }
    }

    public static String getTime(long j) {
        if (j <= 0) {
            return "";
        }
        int i = (int) (j / 60000);
        if (j % 60000 != 0) {
            i++;
        }
        return Utilities.getTimeStrByMin(i, true);
    }

    public static void getVipInfo() {
        new OpenVip();
        UIHandler.createOpenVIPUI(getOpenVipByMSg());
    }

    private static OpenVip getOpenVipByMSg() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(new Message(11055)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        String string = receiveMsg.getString();
        byte b = receiveMsg.getByte();
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        Tool.debug("exp=======" + i + "=============" + i2);
        byte b2 = receiveMsg.getByte();
        OpenVip openVip = new OpenVip();
        openVip.strInfo = string;
        openVip.vipLevel = b;
        openVip.curExp = i;
        openVip.maxExp = i2;
        openVip.itemVector = new Vector();
        for (int i3 = 0; i3 < b2; i3++) {
            Item item = new Item();
            try {
                Item.fromBytesAtts2(item, receiveMsg);
                if (item.isVipTimeItem()) {
                    item.setExpireTime(receiveMsg.getInt());
                }
                openVip.itemVector.addElement(item);
                item.durability = item.durMax;
            } catch (Exception unused) {
            }
        }
        return openVip;
    }

    public static void doOpenQuestion(boolean z, boolean z2) {
        Message receiveMsg;
        Item item;
        String str;
        isVipType = z;
        isSuperType = z2;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        if (z) {
            if (player.bag == null || (item = player.bag.getItem(17)) == null) {
                return;
            }
            if (!GameWorld.isQQVip) {
                str = "VIP";
            } else {
                str = GameText.STR_QQ_DIAMOND;
            }
            String strManageString = Utilities.manageString(GameText.STR_OPEN_QUESTION_NOT_VIP, new String[]{str, str, str});
            long jCurrentTimeMillis = item.expireTime - System.currentTimeMillis();
            if (player.getVipLevel() > 0 && jCurrentTimeMillis <= 0) {
                strManageString = Utilities.manageString(GameText.STR_VIP_RENEWAL_ASK, new String[]{str, str, str});
            }
            if (jCurrentTimeMillis <= 0 && !z2 && UIHandler.waitForTwiceSureUI(GameText.getText(15), strManageString, 3) != 20) {
                doOpenVIP(item, null);
                return;
            }
        }
        if (z2 && player.getSuperQqLevel() <= 0) {
            doSuperQQNotice();
            return;
        }
        Message message = new Message(11056);
        message.putBoolean(z);
        message.putBoolean(z2);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            if (b <= 0) {
                UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText.STR_VIP_QUESTION_FINISH);
                return;
            }
            StringBuffer stringBuffer = new StringBuffer(GameText.STR_VIP_QUESTION_TITLE);
            questionId = receiveMsg.getShort();
            stringBuffer.append(receiveMsg.getString() + "\n");
            byte b2 = receiveMsg.getByte();
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            if (b2 > 0) {
                for (int i = 0; i < b2; i++) {
                    byte b3 = receiveMsg.getByte();
                    String string = receiveMsg.getString();
                    stringBuffer.append((int) b3);
                    stringBuffer.append("、");
                    stringBuffer.append(string);
                    stringBuffer.append("\n");
                    Tool.addChoiceMenu(vector, string, vector2, b3);
                }
            }
            Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
            stringBuffer.append(Utilities.manageString(GameText.STR_VIP_QUESTION_MY_COUNT, ((int) b) + ""));
            UIHandler.createAreaMessageWin(stringBuffer.toString(), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 34, null);
        }
    }

    public static void answerSelect(int i) {
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        Message message = new Message(11057);
        message.putShort(questionId);
        message.putByte((byte) i);
        message.putBoolean(isVipType);
        message.putBoolean(isSuperType);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            boolean z = receiveMsg.getBoolean();
            short s = receiveMsg.getShort();
            StringBuffer stringBuffer = new StringBuffer();
            boolean z2 = false;
            if (z) {
                boolean z3 = receiveMsg.getBoolean();
                stringBuffer.append(Utilities.manageString(GameText.STR_VIP_QUESTION_RIGHT, MsgHandler.processMissionReward(player, 0, receiveMsg, false)));
                z2 = z3;
            } else {
                stringBuffer.append(GameText.STR_VIP_QUESTION_ERROR);
            }
            if (s > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(Utilities.manageString(GameText.STR_VIP_QUESTION_ANSWER_RIGHT, ((int) s) + ""));
                sb.append("\n");
                stringBuffer.append(sb.toString());
            }
            if (b > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_VIP_QUESTION_MY_COUNT, ((int) b) + ""));
            } else {
                stringBuffer.append(GameText.STR_VIP_QUESTION_FINISH);
            }
            UIHandler.waitForTwiceSureUI(GameText.getText(15), stringBuffer.toString());
            if (z2) {
                UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText.STR_VIP_QUESTION_PASS_ALL);
            }
            doOpenQuestion(isVipType, isSuperType);
        }
    }

    public static void doSuperQQNotice() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIHandler.EVENT_ALL_MAIL_REPLY)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            UIHandler.alertMessage(receiveMsg.getString());
        }
    }

    public String getMasterJobStr() {
        Vector sortJobMenuList = getSortJobMenuList();
        if (Tool.isArrayIndexOutOfBounds(this.actorMasterJobIndex, sortJobMenuList)) {
            return "";
        }
        return (String) sortJobMenuList.elementAt(this.actorMasterJobIndex);
    }

    public static String getStatusString(byte b) {
        if (b >= 0) {
            String[] strArr = StatusText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return GameText.getText(174);
    }

    public Vector getStatusMenuList() {
        Vector vector = new Vector();
        for (int i = 0; i < this.statusIDTable.length; i++) {
            vector.addElement(getStatusString((byte) i));
        }
        return vector;
    }

    public String getStatusStr() {
        Vector statusMenuList = getStatusMenuList();
        if (Tool.isArrayIndexOutOfBounds(this.actorMasterStatusIndex, statusMenuList)) {
            return "";
        }
        return (String) statusMenuList.elementAt(this.actorMasterStatusIndex);
    }

    public byte getStatusEvent(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.statusIDTable)) {
            return (byte) -1;
        }
        return this.statusIDTable[i];
    }

    public static Object[] doMasterList(ListPlayer listPlayer, int i, int i2) {
        Message receiveMsg;
        Message message = new Message(11062);
        byte statusEvent = listPlayer.getStatusEvent(listPlayer.actorMasterStatusIndex);
        byte jobEvent = listPlayer.getJobEvent(listPlayer.actorMasterJobIndex);
        message.putByte(statusEvent);
        message.putByte(jobEvent);
        message.putByte((byte) i);
        message.putShort((short) i2);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        if (s < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        listPlayer.masterList = new Vector();
        for (int i3 = 0; i3 < b; i3++) {
            ListPlayer listPlayerFromBytesToMasterList = fromBytesToMasterList(receiveMsg);
            if (listPlayerFromBytesToMasterList != null) {
                listPlayer.masterList.addElement(listPlayerFromBytesToMasterList);
            }
        }
        return new Object[]{listPlayer.masterList, new Integer(s)};
    }

    public static ListPlayer fromBytesToMasterList(Message message) {
        if (message == null) {
            return null;
        }
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.id = message.getInt();
        listPlayer.name = message.getString();
        listPlayer.flag = message.getByte();
        listPlayer.job = message.getByte();
        listPlayer.manifesto = message.getString();
        listPlayer.level = message.getByte();
        listPlayer.vipLevel = message.getByte();
        if (message.getBoolean()) {
            listPlayer.setStatusBit(1);
        }
        return listPlayer;
    }

    public ListPlayer getMasterListPlayer(int i) {
        Vector vector = this.masterList;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.masterList)) {
            return null;
        }
        return (ListPlayer) this.masterList.elementAt(i);
    }

    public static void doMasterSelectJob(UIHandler uIHandler, ListPlayer listPlayer, GWidget gWidget) {
        GContainer frameContainer;
        Vector sortJobMenuList = listPlayer.getSortJobMenuList();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        String[] stringArrayByVector = Tool.getStringArrayByVector(sortJobMenuList);
        int i = 0;
        while (true) {
            byte[] bArr = listPlayer.jobSortIDTable;
            if (i >= bArr.length) {
                break;
            }
            vector.addElement(new Integer(bArr[i]));
            vector2.addElement(new Integer(-1));
            i++;
        }
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(stringArrayByVector, sortJobMenuList, Utilities.getMenuWidth(stringArrayByVector) + 35, UIAction.getUIActionInstance(), (short) 44, uIHandler, -1);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gWidget == null) {
            return;
        }
        frameContainer.setPos(gWidget.getXX(), gWidget.getYY() + gWidget.getH());
    }

    public static void doMasterSelectStatus(UIHandler uIHandler, ListPlayer listPlayer, GWidget gWidget) {
        GContainer frameContainer;
        Vector statusMenuList = listPlayer.getStatusMenuList();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        String[] stringArrayByVector = Tool.getStringArrayByVector(statusMenuList);
        int i = 0;
        while (true) {
            byte[] bArr = listPlayer.statusIDTable;
            if (i >= bArr.length) {
                break;
            }
            vector.addElement(new Integer(bArr[i]));
            vector2.addElement(new Integer(-1));
            i++;
        }
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(stringArrayByVector, statusMenuList, Utilities.getMenuWidth(stringArrayByVector) + 35, UIAction.getUIActionInstance(), (short) 45, uIHandler, -1);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gWidget == null) {
            return;
        }
        frameContainer.setPos(gWidget.getXX(), gWidget.getYY() + gWidget.getH());
    }

    public static void doMasterListAcceptInfo(UIHandler uIHandler) {
        String str;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (player.getLevel() >= 40) {
            Tool.addChoiceMenu(vector, GameText.STR_MASTER_ACCEPT_PLAYER, vector2, 11304);
            str = GameText.STR_MASTER_ACCEPT_INFO;
        } else {
            str = GameText.STR_MASTER_ACCEPTDISCIPLE;
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler.createAreaMessageWin(str, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 35, uIHandler);
    }

    public static void doMasterListAccept(UIHandler uIHandler, int i) {
        Message messageWaitForGameForm;
        if (uIHandler == null || i != 11304 || !SafeLock.doSafeLockVerify() || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createInputForm(59, GameText.STR_MASTER_ACCEPT, GameText.STR_MASTER_ACCEPT_MANIFESTO, "", 100, 0))) == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        Message message = new Message(11060);
        message.putString(string);
        if (MsgHandler.waitForRequest(message)) {
            UIHandler.alertMessage(GameText.STR_MASTER_SUCCEE);
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject == null) {
                return;
            }
            uIObject.getPageData();
            UIHandler.updateDataToMasterListUI(uIHandler, false);
        }
    }

    public static void doSeeMasterInfo(UIHandler uIHandler, ListPlayer listPlayer, int i) {
        ListPlayer masterListPlayer;
        if (listPlayer == null || (masterListPlayer = listPlayer.getMasterListPlayer(i)) == null) {
            return;
        }
        doShowPlayerMenu(uIHandler, masterListPlayer, 16, masterListPlayer.manifesto);
    }

    public static void doChangeFriendRemards(Model model) {
        Message messageWaitForGameForm;
        Message receiveMsg;
        UIObject uIObject;
        if (model == null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createFriendsRemards())) == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        Message message = new Message(13548);
        message.putString(string);
        message.putInt(model.id);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            UIHandler uIByType = UIHandler.getUIByType(60);
            if (uIByType != null && (uIObject = uIByType.getUIObject()) != null) {
                uIObject.getPageData();
            }
            UIHandler.alertMessage(GameText2.STR_CHANGE_REMARDS_SUCCESS);
        }
    }

    public static void doOpenVIPLevelUp(Item item, UIHandler uIHandler) {
        Message receiveMsg;
        if (GameWorld.myPlayer == null || !MsgHandler.waitForRequest(new Message(11160)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (b < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return;
        }
        short s = receiveMsg.getShort();
        if (s > 0) {
            for (int i = 0; i < s; i++) {
                int i2 = receiveMsg.getShort();
                String string = receiveMsg.getString();
                int[] iArr = {i2, receiveMsg.getInt(), receiveMsg.getByte()};
                vector.addElement(string);
                vector2.addElement(iArr);
            }
        }
        new OpenVip();
        UIHandler.createVIPUpgradeUI(uIHandler, Tool.getStringArrayByVector(vector), vector2, getOpenVipByMSg());
    }

    public static void vipLevelUpSelect(UIHandler uIHandler, int[] iArr) {
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || uIHandler == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_VIP_PAY_ASK, PowerString.makeColorString(Model.getMoneyText(iArr[2]) + iArr[1], 16711680)), 3) == 20) {
            return;
        }
        switch (iArr[2]) {
            case 11:
                if (!Model.checkEnoughMoney(iArr[1], 0, 0)) {
                    return;
                }
                break;
            case 12:
                if (!Model.checkEnoughMoney(0, iArr[1], 0)) {
                    return;
                }
                break;
            case 13:
                if (!Model.checkEnoughMoney(0, 0, iArr[1])) {
                    return;
                }
                break;
        }
        Message message = new Message(UIHandler.EVENT_ALL_MENU_COUNTRY_ADJUST_JOB);
        message.putShort((short) iArr[0]);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            int i = receiveMsg.getInt();
            byte b2 = receiveMsg.getByte();
            byte b3 = receiveMsg.getByte();
            if (GameWorld.isQQVip) {
                GameWorld.myPlayer.setIsVIPActive(receiveMsg.getByte());
            }
            byte b4 = receiveMsg.getByte();
            if (b4 == 1) {
                UIHandler.alertMessage(receiveMsg.getString());
                player.setMaxVIP(receiveMsg.getByte());
            }
            Tool.debug("ListPlayer.vipLevelUpSelect()moneytype=====" + ((int) b) + "======money======" + i + "====level2 ===== " + ((int) b2) + "===========isopenAlert ======" + ((int) b4));
            Item itemFromBytes = Item.fromBytes(receiveMsg);
            player.fromItemSetData(receiveMsg);
            player.fromSkillData(receiveMsg);
            if (itemFromBytes != null) {
                player.bag.setItem(itemFromBytes, (short) 17);
            }
            player.setMoneyByType(b, i);
            player.vipLevel2 = b2;
            player.vipLevel3 = b3;
            player.refreshWorldSprite();
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                if (itemFromBytes == null || player.bag == null) {
                    return;
                }
                UIHandler.updateDataToPlayerEquipUI(parent.getParent(), player, false);
                return;
            }
            UIHandler uIByType = UIHandler.getUIByType(2);
            if (uIByType != null) {
                UIHandler.updateDataToPlayerEquipUI(uIByType, GameWorld.myPlayer, false);
            }
        }
    }

    public boolean isPartner() {
        return GameWorld.myPlayer != null && GameWorld.myPlayer.partnerId == this.id;
    }
}
