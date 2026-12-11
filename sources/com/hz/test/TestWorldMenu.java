package com.hz.test;

import com.hz.actor.ListPlayer;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Advertisement;
import com.hz.core.Arena;
import com.hz.core.Authentication;
import com.hz.core.ChargeActivity;
import com.hz.core.Country;
import com.hz.core.CountryWar;
import com.hz.core.Define;
import com.hz.core.Furnace;
import com.hz.core.Item;
import com.hz.core.Marry;
import com.hz.core.NewArena;
import com.hz.core.NewArenaRank;
import com.hz.core.PayDescribe;
import com.hz.core.Photo;
import com.hz.core.PlayerBag;
import com.hz.core.SpriteGuide;
import com.hz.gui.GLabel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameWorld;
import com.hz.main.WorldMessage;
import com.hz.map.GameMap;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class TestWorldMenu implements UIListener {
    public static final String TEXT_BACK = "返回";
    public static final String TEXT_MAP_JUMP = "地图跳转测试";
    public static final String TEXT_CHEAT_CODE = "输入作弊指令";
    public static final String TEXT_REFRESH_WORLD_DATA = "刷新世界数据";
    public static final String TEXT_LOGIN_OUT_PLAYER_LIST = "登出人物列表";
    public static final String TEXT_LOGIN_OUT_MAIN_MENU = "登出主界面";
    public static final String TEXT_SETTING = "系统设置";
    public static final String TEXT_XML_UI_TEST = "脚本UI测试";
    public static final String TEXT_CG_BILL_DESCRIBE = "充值描述";
    public static final String TEXT_SAFELOCK = "安全锁";
    public static final String TEXT_NEWARENA_ACTIVE = "新竞技场报名";
    public static final String TEXT_NEWARENA = "新竞技场";
    public static final String TEXT_NEWARENA_RANK = "新竞技场排行";
    public static final String TEXT_PLAYER_IDENTIFY = "身份验证相关";
    public static final String TEXT_MARRY = "结婚喜帖";
    public static final String TEXT_MARRY2 = "结婚礼品";
    public static final String TEXT_CHANGEACTIVITY = "充值活动";
    public static final String TEXT_CHOUJIANG = "登录抽奖";
    public static final String TEXT_DUIHUAN = "激活码兑换";
    public static final String TEXT_INVITE = "邀请码";
    public static final String TEXT_URL = "测试链接";
    public static final String TEXT_FURNACE = "熔炉系统";
    public static final String TEXT_BIND_IDCARD = "绑定身份证";
    public static final String TEXT_AD = "广告";
    public static final String TEXT_PET_RAIDERS = "宠物攻略";
    public static final String TEXT_MOUNT_RAIDERS = "坐骑攻略";
    public static final String TEXT_PLAYER_APP = "职业攻略申请";
    public static final String TEXT_PLAYER = "职业攻略列表";
    public static final String TEXT_GETREWARD_ITEM = "奖品兑换";
    public static final String TEXT_PETCOMBIN = "宠物合成商店";
    public static final String TEXT_COUNTRY_BOSS_ACT = "国家攻城激活";
    public static final String TEXT_COUNTRY_BOSS = "国家攻城";
    public static final String TEXT_COUNTRY_GET_VIP_ITEM = "VIP领国家奖励";
    public static final String TEXT_SKY_ARENA = "天空竞技场";
    public static final String TEXT_PAY_ACHIEVE = "充值成就";
    public static final String TEXT_ARENA = "个人竞技场";
    public static final String TEXT_TEAM_ARENA = "团队竞技场";
    public static final String TEXT_SPRITE_GUIDE = "精灵助手";
    public static final String TEXT_SYSTEM_MOVE = "脱离卡死";
    public static final String TEXT_NEW_ESCORT_ROB_LIST = "新劫镖";
    public static final String TEXT_ACTOR_LOTTERY_DRAW_LIST = "抽奖";
    public static final String TEXT_LOGIN_REWARDS_LIST = "登录奖励列表";
    public static final String TEXT_LOGIN_REWARDS_GET = "领取登录奖励";
    public static final String TEXT_MIX_SERVER_ACTIVITY_ACTOR_JOIN = "跨服报名(角色)";
    public static final String TEXT_MIX_SERVER_ACTIVITY_ACTOR_CANCEL = "跨服取消报名(角色)";
    public static final String TEXT_MIX_SERVER_ACTIVITY_COUNTRY_JOIN = "跨服报名(国家)";
    public static final String TEXT_MIX_SERVER_ACTIVITY_COUNTRY_CANCEL = "跨服取消报名(国家)";
    public static final String TEXT_MASTER_LIST = "拜师收徒";
    public static final String TEXT_VIP_QUESTION = "测试vip答题";
    public static final String TEXT_BIND_EMAIL = "绑定邮箱";
    public static final String TEXT_BILL_LIST = "充值列表";
    public static final String TEXT_RANK = "测试排行榜";
    public static final String TEXT_ACTOR_SELL_LIST = "我的挂售角色列表";
    public static final String TEXT_ACTOR_BUY = "商店购买角色列表";
    public static final String TEXT_TEAMBOSS = "团队副本";
    public static final String TEXT_WARTOP = "国战排行";
    public static final String TEXT_WAR_DECLARE = "宣战列表";
    public static final String TEXT_ENTER_COUNTRYWAR = "进入国战";
    public static final String TEXT_ENTER_COUNTRYARMY = "国战军队";
    public static final String TEXT_WAR_ASK = "宣战应答";
    public static final String TEXT_VIEW_WAR = "观看国战";
    public static final String TEXT_WIN_ACTION = "惩罚战败国";
    public static final String TEXT_UNION_UI = "联盟操作";
    public static final String TEXT_CLOAK_TEST = "背部精灵调试";
    public static final String TEXT_PET_TEST = "宠物调试";
    public static final String TEXT_HOUSE_TEST = "坐骑调试";
    public static final String TEXT_BATTLE_ANI_TEST = "动画调试(美术)";
    public static final String TEXT_CHECK_FRAGMENTFILE = "切片调试(美术)";
    public static final String TEXT_DATA_TEST = "数据测试";
    public static final String TEXT_MAP_CROSS = "通行性信息显示/不显示";
    public static final String TEXT_SUPER_WALK = "无视地形(穿墙)开关";
    public static final String TEXT_SKILL_SHOP = "打开技能商店";
    public static final String TEXT_SHOP = "打开商店";
    public static final String TEXT_SYSTEM_MAIL = "发送系统邮件";
    public static final String TEXT_CITY_INFO = "城市信息";
    public static final String TEXT_SPRITE_ICON_TEST = "角色形象测试(策划)";
    public static final String TEXT_BAG_ICON_TEST = "物品Icon测试(策划)";
    public static final String TEXT_ACTIVITY_DATA = "活动列表";
    public static final String TEXT_GAME_HELP_DATA = "攻略列表";
    public static final String TEXT_RELOADING = "换装测试";
    public static final String TEXT_DOWN_FROM_UP = "从下往上滚消息";
    public static final String TEXT_LEFT_FROM_RIGHT = "从右往左滚消息";
    public static final String TEXT_POINT_POWERMSG = "测试提示信息";
    public static final String TEXT_MISSION_UI = "测试任务信息框";
    public static final String TEXT_AUTO_MOVE = "测试自动寻路";
    public static final String TEXT_MONSTER_LIST = "怪物图鉴";
    public static final String TEXT_UPLOAD_PHOTO = "上传测试照片";
    public static final String TEXT_QUIT = "关闭游戏";
    public static final String TEXT_PLAYER_EVENT = "请求队列";
    public static final String TEXT_TOURIST_MODIFY = "游客改名改账号";
    public static final String TEXT_BIND_TELEPHONE = "绑定手机";
    public static final String TEXT_WORLD_MAP = "世界地图";
    public static final String TEXT_TEMP_SHOP = "临时商店(合成)";
    public static final String TEXT_PARTNER_ADD = "结婚";
    public static final String TEXT_PARTNER_DEL = "离婚";
    public static final String TEXT_ATTRIBUTE = "属性点测试";
    public static final String[] testMenuList = {TEXT_MAP_JUMP, TEXT_CHEAT_CODE, TEXT_REFRESH_WORLD_DATA, TEXT_LOGIN_OUT_PLAYER_LIST, TEXT_LOGIN_OUT_MAIN_MENU, TEXT_SETTING, TEXT_XML_UI_TEST, TEXT_CG_BILL_DESCRIBE, TEXT_SAFELOCK, TEXT_NEWARENA_ACTIVE, TEXT_NEWARENA, TEXT_NEWARENA_RANK, TEXT_PLAYER_IDENTIFY, TEXT_MARRY, TEXT_MARRY2, TEXT_CHANGEACTIVITY, TEXT_CHOUJIANG, TEXT_DUIHUAN, TEXT_INVITE, TEXT_URL, TEXT_FURNACE, TEXT_BIND_IDCARD, TEXT_AD, TEXT_PET_RAIDERS, TEXT_MOUNT_RAIDERS, TEXT_PLAYER_APP, TEXT_PLAYER, TEXT_GETREWARD_ITEM, TEXT_PETCOMBIN, TEXT_COUNTRY_BOSS_ACT, TEXT_COUNTRY_BOSS, TEXT_COUNTRY_GET_VIP_ITEM, TEXT_SKY_ARENA, TEXT_PAY_ACHIEVE, TEXT_ARENA, TEXT_TEAM_ARENA, TEXT_SPRITE_GUIDE, TEXT_SYSTEM_MOVE, TEXT_NEW_ESCORT_ROB_LIST, TEXT_ACTOR_LOTTERY_DRAW_LIST, TEXT_LOGIN_REWARDS_LIST, TEXT_LOGIN_REWARDS_GET, TEXT_MIX_SERVER_ACTIVITY_ACTOR_JOIN, TEXT_MIX_SERVER_ACTIVITY_ACTOR_CANCEL, TEXT_MIX_SERVER_ACTIVITY_COUNTRY_JOIN, TEXT_MIX_SERVER_ACTIVITY_COUNTRY_CANCEL, TEXT_MASTER_LIST, TEXT_VIP_QUESTION, TEXT_BIND_EMAIL, TEXT_BILL_LIST, TEXT_RANK, TEXT_ACTOR_SELL_LIST, TEXT_ACTOR_BUY, TEXT_TEAMBOSS, TEXT_WARTOP, TEXT_WAR_DECLARE, TEXT_ENTER_COUNTRYWAR, TEXT_ENTER_COUNTRYARMY, TEXT_WAR_ASK, TEXT_VIEW_WAR, TEXT_WIN_ACTION, TEXT_UNION_UI, TEXT_CLOAK_TEST, TEXT_PET_TEST, TEXT_HOUSE_TEST, TEXT_BATTLE_ANI_TEST, TEXT_CHECK_FRAGMENTFILE, TEXT_DATA_TEST, TEXT_MAP_CROSS, TEXT_SUPER_WALK, TEXT_SKILL_SHOP, TEXT_SHOP, TEXT_SYSTEM_MAIL, TEXT_CITY_INFO, TEXT_SPRITE_ICON_TEST, TEXT_BAG_ICON_TEST, TEXT_ACTIVITY_DATA, TEXT_GAME_HELP_DATA, TEXT_RELOADING, TEXT_DOWN_FROM_UP, TEXT_LEFT_FROM_RIGHT, TEXT_POINT_POWERMSG, TEXT_MISSION_UI, TEXT_AUTO_MOVE, TEXT_MONSTER_LIST, TEXT_UPLOAD_PHOTO, TEXT_QUIT, TEXT_PLAYER_EVENT, TEXT_TOURIST_MODIFY, TEXT_BIND_TELEPHONE, TEXT_WORLD_MAP, TEXT_TEMP_SHOP, TEXT_PARTNER_ADD, TEXT_PARTNER_DEL, TEXT_ATTRIBUTE};
    public static final String TEXT_TO_MAIN_MENU_SOCKET = "【外网】标题画面(Socket)";
    public static final String TEXT_TO_MAIN_MENU_HTTP = "【外网】标题画面(Http)";
    public static final String TEXT_TO_MAIN_MENU_SOCKET_TEST = "标题画面(Socket)";
    public static final String TEXT_TO_MAIN_MENU_HTTP_TEST = "标题画面(Http)";
    public static final String TEXT_TO_LOCAL_TEST = "进入本地测试";
    public static final String[] enterTestMenu = {TEXT_TO_MAIN_MENU_SOCKET, TEXT_TO_MAIN_MENU_HTTP, TEXT_TO_MAIN_MENU_SOCKET_TEST, TEXT_TO_MAIN_MENU_HTTP_TEST, TEXT_TO_LOCAL_TEST};

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(2)) == null || (gWidget = gWindowByEventType.focusWidget) == null || !(gWidget instanceof GLabel) || i != 0) {
            return;
        }
        GLabel gLabel = (GLabel) gWidget;
        if (gLabel.getObj() == null) {
            return;
        }
        String str = (String) gLabel.getObj();
        uIHandler.close();
        processTestWorldMenu(str);
    }

    public static void processTestWorldMenu(String str) {
        if (TEXT_RANK.equals(str)) {
            UIHandler.closeAllUI();
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_RANK);
        } else if (TEXT_NEWARENA_ACTIVE.equals(str)) {
            NewArena.doActive();
        } else if (TEXT_NEWARENA.equals(str)) {
            NewArena.doEnter(false);
        } else if (TEXT_NEWARENA_RANK.equals(str)) {
            NewArenaRank.doGetRankSearchType();
        } else if (TEXT_INVITE.equals(str)) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_INVITE_SHOP);
        } else if (TEXT_MARRY.equals(str)) {
            Marry.doMarryInvitationCard((byte) 1);
        } else if (TEXT_MARRY2.equals(str)) {
            Marry.doMarryInvitationCard((byte) 2);
        } else if (TEXT_CHANGEACTIVITY.equals(str)) {
            ChargeActivity.doGetChargeActivityLists();
        } else if (TEXT_DUIHUAN.equals(str)) {
            GameWorld.doBrowseShop((short) 10007, null);
        } else if (TEXT_CHOUJIANG.equals(str)) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_LOGIN_LOTTERYDRAW_SHOP);
        } else if (TEXT_URL.equals(str)) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_TRADE_PLAT_SSO_URL_SHOP);
        } else if (TEXT_FURNACE.equals(str)) {
            Furnace.doOpenFurnaceShop(Define.FURNACE_START);
        } else if (TEXT_BIND_IDCARD.equals(str)) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_MENU_BIND_IDCARD);
        } else if (TEXT_AD.equals(str)) {
            Advertisement.doAdvertisementSendData((byte) 0);
        } else if (TEXT_PLAYER_APP.equals(str)) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_PLAYER_RAIDERS_APPLY);
        } else if (TEXT_PLAYER.equals(str)) {
            UIHandler.closeAllUI();
            UIAction.doMenuButton(UIDefine.EVENT_ALL_PLAYER_RAIDERS);
        } else if (TEXT_GETREWARD_ITEM.equals(str)) {
            UIAction.doMenuButton(UIDefine.EVENT_ALL_GETREWARD_ITEM);
        } else if (TEXT_PET_RAIDERS.equals(str)) {
            UIHandler.closeAllUI();
            UIAction.doMenuButton(UIDefine.EVENT_ALL_PET_RAIDERS);
        } else if (TEXT_MOUNT_RAIDERS.equals(str)) {
            UIHandler.closeAllUI();
            UIAction.doMenuButton(UIDefine.EVENT_ALL_MOUNT_RAIDERS);
        } else if (TEXT_PETCOMBIN.equals(str)) {
            UIHandler.createShopUI((byte) 4);
        } else if (TEXT_COUNTRY_BOSS_ACT.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_COUNTRY_BOSS_ACTIVATE);
        } else if (TEXT_COUNTRY_BOSS.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_COUNTRY_BOSS);
        } else if (TEXT_COUNTRY_GET_VIP_ITEM.equals(str)) {
            GameWorld.doBrowseShop((short) 10039, null);
        } else if (TEXT_SKY_ARENA.equals(str)) {
            UIHandler.closeAllUI();
            UIAction.doMenuButton(UIHandler.EVENT_ALL_SKY_ARENA_MENU);
        } else if (TEXT_PAY_ACHIEVE.equals(str)) {
            UIHandler.createPayAchieveUI();
        } else if (TEXT_SPRITE_GUIDE.equals(str)) {
            UIHandler.closeAllUI();
            SpriteGuide.doSpriteGuide((byte) 2, null, null);
        } else if (TEXT_NEW_ESCORT_ROB_LIST.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_NEW_ESCORT_LIST);
        } else if (TEXT_MIX_SERVER_ACTIVITY_ACTOR_JOIN.equals(str)) {
            UIAction.doMenuButton(11309);
        } else if (TEXT_MIX_SERVER_ACTIVITY_ACTOR_CANCEL.equals(str)) {
            UIAction.doMenuButton(11310);
        } else if (TEXT_MIX_SERVER_ACTIVITY_COUNTRY_JOIN.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_MIX_SERVER_COUNTRY_JOIN);
        } else if (TEXT_MIX_SERVER_ACTIVITY_COUNTRY_CANCEL.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_MIX_SERVER_COUNTRY_CAN);
        } else if (TEXT_ACTOR_LOTTERY_DRAW_LIST.equals(str)) {
            UIAction.doMenuButton(11306);
        } else if (TEXT_MASTER_LIST.equals(str)) {
            UIAction.doMenuButton(11305);
        } else if (TEXT_VIP_QUESTION.endsWith(str)) {
            ListPlayer.doOpenQuestion(true, false);
        } else if (TEXT_SAFELOCK.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SAFELOCK);
        } else if (TEXT_ACTOR_SELL_LIST.equals(str)) {
            UIHandler.closeAllUI();
            GameWorld.doBrowseShop(Define.SHOP_PLAYER_SELL, null);
        }
        if (TEXT_ACTOR_BUY.equals(str)) {
            UIHandler.closeAllUI();
            GameWorld.doBrowseShop(Define.SHOP_PLAYER_BUY, null);
            return;
        }
        if (TEXT_TEAMBOSS.equals(str)) {
            GameWorld.doBrowseShop(Define.SHOP_TEAMBOSS, null);
            return;
        }
        if (TEXT_ARENA.equals(str)) {
            Arena.doEnterArena((byte) 1, true);
            return;
        }
        if (TEXT_TEAM_ARENA.equals(str)) {
            Arena.doEnterArena((byte) 2, true);
            return;
        }
        if (TEXT_PARTNER_ADD.equals(str)) {
            GameWorld.doBrowseShop(Define.SHOP_MARRY, null);
            return;
        }
        if (TEXT_PARTNER_DEL.equals(str)) {
            GameWorld.doBrowseShop(Define.SHOP_DIVORCE, null);
            return;
        }
        if (TEXT_ATTRIBUTE.equals(str)) {
            Handler.gotoAttributeForm();
            return;
        }
        if (TEXT_TEMP_SHOP.equals(str)) {
            GameWorld.shopID = (short) 1;
            UIHandler.createShopUI((byte) 0);
            return;
        }
        if (TEXT_WARTOP.equals(str)) {
            GameWorld.doBrowseShop((short) 11282, null);
            return;
        }
        if (TEXT_WAR_DECLARE.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_WAR_DECLARE);
            return;
        }
        if (TEXT_UNION_UI.equals(str)) {
            UIHandler.createWarUnionUI();
            return;
        }
        if (TEXT_WIN_ACTION.equals(str)) {
            Country.doWinActionInfo();
            return;
        }
        if (TEXT_WORLD_MAP.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_WORLD_MAP);
            return;
        }
        if (TEXT_VIEW_WAR.equals(str)) {
            CountryWar.doEnterWar(false);
            return;
        }
        if (TEXT_WAR_ASK.equals(str)) {
            Country.doGetWarDeclareInfo();
            return;
        }
        if (TEXT_ENTER_COUNTRYARMY.equals(str)) {
            UIHandler.createCountryArmyUI();
            return;
        }
        if (TEXT_ENTER_COUNTRYWAR.equals(str)) {
            CountryWar.doEnterWar(true);
            return;
        }
        if (TEXT_SYSTEM_MOVE.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_MOVE);
            return;
        }
        if (TEXT_BIND_TELEPHONE.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_BIND_PHONE);
            return;
        }
        if (TEXT_BIND_EMAIL.equals(str)) {
            UIAction.doMenuButton(11301);
            return;
        }
        if (TEXT_SETTING.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_PLAYER_SETTING);
            return;
        }
        if (TEXT_TOURIST_MODIFY.equals(str)) {
            GameWorld.doModifyActorName();
            return;
        }
        if (TEXT_PLAYER_EVENT.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_PLAYER_EVENT);
            return;
        }
        if (TEXT_SUPER_WALK.equals(str)) {
            UIHandler.closeAllUI();
            GameMap.superWalk = !GameMap.superWalk;
            if (GameMap.superWalk) {
                UIHandler.alertMessage("无视地形(穿墙)已开启");
                return;
            } else {
                UIHandler.alertMessage("无视地形(穿墙)已关闭");
                return;
            }
        }
        if (TEXT_SKILL_SHOP.equals(str)) {
            Handler.gotoSkillShopForm();
            return;
        }
        if (TEXT_SHOP.equals(str)) {
            Handler.gotoShopForm();
            return;
        }
        if (TEXT_SYSTEM_MAIL.equals(str)) {
            Handler.gotoSystemMailForm();
            return;
        }
        if (TEXT_XML_UI_TEST.equals(str)) {
            Handler.gotoXmlUIForm();
            return;
        }
        if (TEXT_MAP_JUMP.equals(str)) {
            Handler.gotoJumpMapForm();
            return;
        }
        if (TEXT_CHEAT_CODE.equals(str)) {
            Handler.gotoCheatCodeForm();
            return;
        }
        if (TEXT_CLOAK_TEST.equals(str)) {
            Handler.gotoBackSpriteForm();
            return;
        }
        if (TEXT_HOUSE_TEST.equals(str)) {
            UIHandler.closeAllUI();
            Handler.gotoHouseForm();
            return;
        }
        if (TEXT_PET_TEST.equals(str)) {
            Handler.gotoPetForm();
            return;
        }
        if (TEXT_BATTLE_ANI_TEST.equals(str)) {
            Handler.gotoBattleAniForm();
            return;
        }
        if (TEXT_REFRESH_WORLD_DATA.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH);
            return;
        }
        if (TEXT_LOGIN_OUT_PLAYER_LIST.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_PLAYER_LIST);
            return;
        }
        if (TEXT_LOGIN_OUT_MAIN_MENU.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_QUIT);
            return;
        }
        if (TEXT_CITY_INFO.equals(str)) {
            UIAction.doMenuButton(null, UIHandler.EVENT_ALL_MENU_WORLD_CITY, null);
            return;
        }
        if (TEXT_ACTIVITY_DATA.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_ACTIVITY_LIST);
            return;
        }
        if (TEXT_GAME_HELP_DATA.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_INFODATA_LIST);
            return;
        }
        if (TEXT_MONSTER_LIST.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_MONSTER_LIST);
            return;
        }
        if (TEXT_SPRITE_ICON_TEST.equals(str)) {
            GameWorld.changeStage(35);
            return;
        }
        if (TEXT_BAG_ICON_TEST.equals(str)) {
            Player player = new Player();
            PlayerBag playerBag = new PlayerBag(player);
            int i = 30;
            int i2 = 0;
            while (i < 90) {
                Item item = new Item();
                item.bagIcon = (short) i2;
                item.quantity = (byte) item.bagIcon;
                item.grade = (byte) (item.bagIcon % 5);
                playerBag.setItem(item, (short) i);
                i++;
                i2++;
            }
            player.setBag(playerBag);
            UIHandler.createWorldEquipUI(player, 0);
            return;
        }
        if (TEXT_RELOADING.equals(str)) {
            TestReloadImg.createReloadingUI();
            return;
        }
        if (TEXT_UPLOAD_PHOTO.equals(str)) {
            doUploadTestPhoto();
            return;
        }
        if (TEXT_DOWN_FROM_UP.equals(str)) {
            Handler.gotoTestWorldMessageForm();
            return;
        }
        if (TEXT_LEFT_FROM_RIGHT.equals(str)) {
            Handler.gotoTestNoticePowerMsgForm();
            return;
        }
        if (TEXT_POINT_POWERMSG.equals(str)) {
            StringBuffer stringBuffer = new StringBuffer("恭喜/cff0000你升/p了3级！\n+330经验\n+金999\n+铜500\n");
            stringBuffer.append("获得：" + GameWorld.myPlayer.bag.getItem(8).getNameInfo() + "x1\n");
            WorldMessage.addPointMsg(stringBuffer.toString(), 0);
            return;
        }
        if (TEXT_MISSION_UI.equals(str)) {
            doMissionUITest();
            return;
        }
        if (TEXT_AUTO_MOVE.equals(str)) {
            GameWorld.myPlayer.fromBytesByAutoMove(null);
            return;
        }
        if (TEXT_BILL_LIST.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_PAY_INFO);
            return;
        }
        if (TEXT_QUIT.equals(str)) {
            UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_GAME_CLOSE);
        } else if (TEXT_CG_BILL_DESCRIBE.equals(str)) {
            PayDescribe.doPayDesList(null);
        } else if (TEXT_PLAYER_IDENTIFY.equals(str)) {
            Authentication.createIdentifyChooiceMenu();
        }
    }

    private static void doUploadTestPhoto() {
        Photo photo = new Photo();
        photo.setImageData((byte) 2, Utilities.getFileByte(Utilities.PATH_COMMON + Tool.rand(1, 4) + Utilities.NAME_SUFFIX_PNG), false);
        photo.doUploadPhoto();
    }

    private static void doMissionUITest() {
        Vector vector = new Vector();
        vector.addElement(new Object[]{"任务1", new Integer(0)});
        vector.addElement(new Object[]{"任务2", new Integer(1)});
        vector.addElement(new Object[]{"任务3"});
        vector.addElement(new Object[]{"任务4", new Integer(-1)});
        UIHandler.createMissionUI("士兵围城", "大家都发控件的了的法力开始的刻录机的数据库", vector, new Vector(), null, (byte) 0, null);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler == null) {
            return;
        }
        uIHandler.close();
    }
}
