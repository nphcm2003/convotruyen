package com.hz.main;

import com.hz.GameMIDlet;
import com.hz.actor.ListPlayer;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.battle.BattleAniEngine;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Advertisement;
import com.hz.core.AniResourceSave;
import com.hz.core.Arena;
import com.hz.core.CountryBoss;
import com.hz.core.CountryWar;
import com.hz.core.Define;
import com.hz.core.Escort;
import com.hz.core.FilpGame;
import com.hz.core.GuessGame;
import com.hz.core.GuideManager;
import com.hz.core.LinkupGame;
import com.hz.core.LoginLotteryDraw;
import com.hz.core.NewArena;
import com.hz.core.NewEscort;
import com.hz.core.Notice;
import com.hz.core.OnLineReWard;
import com.hz.core.SkyArena;
import com.hz.core.TeamBoss;
import com.hz.core.WaterPipeGame;
import com.hz.map.GameMap;
import com.hz.net.HttpThread;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.lori.app.PipActivity;
import com.lori.common.GameListener;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class GameCanvas extends Canvas implements Runnable, GameListener {
    private static final int ANDROID_CALL_BACK_TYPE_BACK_MENU = 1;
    private static final int CLEAN = 3;
    public static long CurrentTime = 0;
    private static final int DELAY_LOGO = 2000;
    private static final int INIT = 1;
    private static final int LOGIC = 2;
    private static final int LOGO_NUM = 3;
    public static final int MIN_SLEEP_TIME = 5;
    public static final int PAGE_NUM_PLAYER_LIST = 3;
    private static final int PAINT = 4;
    public static final int POINTER_NO = Integer.MIN_VALUE;
    public static int SCREEN_HALF_HEIGHT = 0;
    public static int SCREEN_HALF_WIDTH = 0;
    public static int SCREEN_HEIGHT = 0;
    public static int SCREEN_WIDTH = 0;
    public static int SLEEP_TIME = 65;
    public static final int STAGE_ADVERTISEMENT = 64;
    public static final int STAGE_ADVERTISEMENT_START = 63;
    public static final int STAGE_ARENA = 55;
    public static final int STAGE_ARENA_NEW = 69;
    public static final int STAGE_ARENA_NEW_BATTLE = 70;
    public static final int STAGE_ARENA_NEW_START = 68;
    public static final int STAGE_ARENA_START = 54;
    public static final int STAGE_BATTLE = 31;
    public static final int STAGE_BATTLE_START = 30;
    public static final int STAGE_BATTLE_TEST = 33;
    public static final int STAGE_BATTLE_TEST_2 = 32;
    public static final int STAGE_BATTLE_TEST_3 = 34;
    public static final int STAGE_CHAR_LIST = 6;
    public static final int STAGE_CONN_WORLD = 13;
    public static final int STAGE_CONN_WORLD_CHECK = 14;
    public static final int STAGE_COUNTRY_BOSS = 62;
    public static final int STAGE_COUNTRY_BOSS_START = 61;
    public static final int STAGE_COUNTRY_WAR = 51;
    public static final int STAGE_COUNTRY_WAR_START = 50;
    public static final int STAGE_ERROR = 127;
    public static final int STAGE_FILP_GAME = 75;
    public static final int STAGE_GAME_AREA_LINE = 8;
    public static final int STAGE_GUESS_GAME = 72;
    public static final int STAGE_ICON_TEST = 35;
    public static final int STAGE_IMG_CHECK = 65;
    public static final int STAGE_INIT = 2;
    public static final int STAGE_JUMP_MAP_WAIT = 12;
    public static final int STAGE_LINKUP_GAME = 74;
    public static final int STAGE_LOCAL_LOGIN = 3;
    public static final int STAGE_LOCAL_MENU = 36;
    public static final int STAGE_LOGIN_LOTTERYDRAW = 67;
    public static final int STAGE_LOGIN_LOTTERYDRAW_START = 66;
    public static final int STAGE_LOGIN_MAP_IMAGE = 16;
    public static final int STAGE_LOGIN_WAIT = 11;
    public static final int STAGE_LOGO = 1;
    public static final int STAGE_MAIN_MENU = 5;
    public static final int STAGE_MAP_IMAGE = 15;
    public static final int STAGE_NEW_ESCORT = 57;
    public static final int STAGE_NEW_ESCORT_START = 56;
    public static final int STAGE_NO_CHANGE = 0;
    public static final int STAGE_QQ_LOGIN = 37;
    public static final int STAGE_QQ_PAYINFO = 38;
    public static final int STAGE_QUIT = 99;
    public static final int STAGE_SKY_ARENA = 59;
    public static final int STAGE_SKY_ARENA_START = 58;
    public static final int STAGE_TEAM_BOSS = 53;
    public static final int STAGE_TEAM_BOSS_START = 52;
    public static final int STAGE_TITLE_MOVIE = 4;
    public static final int STAGE_WATERPIPE_GAME = 73;
    public static final int STAGE_WORLD = 20;
    public static final int STAGE_WORLD_MAP = 60;
    public static final int WORLD_FLAG_TURIST_REGISTER = 1;
    public static final int WORLD_FLAG_UPDATE_ICON = 2;
    public static final int WORLD_FLAG_UPDATE_INFO = 4;
    public static Advertisement advertisement = null;
    public static Advertisement advertisementgame = null;
    public static Vector allPlayerList = null;
    public static Arena arena = null;
    public static Battle battle = null;
    public static BattleAniEngine battleAni = null;
    public static String battleRewardMessage = null;
    public static CountryBoss countryBoss = null;
    public static CountryWar countryWar = null;
    public static int eranaBattlecount = 0;
    static Escort escort = null;
    public static FilpGame filpGame = null;
    public static Graphics g = null;
    public static int gAction = 0;
    static int gAltKey = 0;
    static long gAltTime = 0;
    public static int gCounter = 0;
    public static byte gCurPage = 0;
    public static byte gMaxPage = 0;
    public static int gStage = 1;
    public static String gString = null;
    public static long gTime = 0;
    public static String gameNotice = null;
    public static int gkey = 0;
    public static GuessGame guessGame = null;
    public static GameCanvas instance = null;
    public static boolean isCheakNotice = false;
    private static boolean isInitialize = true;
    public static int isMotion = 0;
    public static boolean isshowgamead = false;
    public static boolean isshowloginad = true;
    public static LinkupGame linkupGame = null;
    private static UIHandler loadingUI = null;
    public static LoginLotteryDraw loginLotteryDraw = null;
    public static NewArena newArena = null;
    public static ListPlayer[] playerlist = null;
    public static int pointDraggedFlag = Integer.MIN_VALUE;
    public static int pointPressedFlag = Integer.MIN_VALUE;
    public static int pointReleasedFlag = Integer.MIN_VALUE;
    public static int pointRepeatedFlag = Integer.MIN_VALUE;
    private static long pointRepeatedStartTime;
    public static int pressingkey;
    public static String screen;
    public static SkyArena skyarena;
    public static int stageCounter;
    private static int statusCallBack;
    public static TeamBoss teamBoss;
    public static Vector vNewAreanbattle;
    private static String wapUrl;
    public static WaterPipeGame waterPipeGame;
    private static int worldEventFlag;
    private static String worldShowLoginRewardMessage;
    private static String worldShowMessage;
    private static String worldShowTitle;
    private Image gImg = null;

    public static int getXFromPointer(int i) {
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return i & 32767;
    }

    public static int getYFromPointer(int i) {
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return (i >> 15) & 32767;
    }

    public int doXXX(int i, int i2) {
        return 0;
    }

    @Override // com.lori.common.GameListener
    public void switchAccountBack() {
    }

    public static boolean isHasNextPage() {
        byte b = gMaxPage;
        return b > 1 && gCurPage < b - 1;
    }

    public static boolean isHasPrevPage() {
        return gMaxPage > 1 && gCurPage > 0;
    }

    public static boolean nextPlayerListPage() {
        if (!isHasNextPage()) {
            UIHandler.alertMessage(GameText.STR_LAST_PAGE);
            return false;
        }
        gCurPage = (byte) (gCurPage + 1);
        getCurPagePlayerList();
        return true;
    }

    public static boolean prevPlayerListPage() {
        if (!isHasPrevPage()) {
            UIHandler.alertMessage(GameText.STR_FIRST_PAGE);
            return false;
        }
        gCurPage = (byte) (gCurPage - 1);
        getCurPagePlayerList();
        return true;
    }

    private static void getCurPagePlayerList() {
        if (allPlayerList == null) {
            return;
        }
        int i = gCurPage * 3;
        int i2 = i + 3;
        playerlist = new ListPlayer[3];
        int i3 = 0;
        for (int i4 = 0; i4 < allPlayerList.size(); i4++) {
            if (i4 >= i && i4 < i2) {
                if (i3 >= playerlist.length) {
                    break;
                }
                playerlist[i3] = (ListPlayer) allPlayerList.elementAt(i4);
                i3++;
            }
        }
        sortCharListPlayer(GameWorld.lastPlayerID);
    }

    public static int countCharListPlayer() {
        int i = 0;
        if (playerlist == null) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            ListPlayer[] listPlayerArr = playerlist;
            if (i >= listPlayerArr.length) {
                return i2;
            }
            if (listPlayerArr[i] != null) {
                i2++;
            }
            i++;
        }
    }

    public static ListPlayer getCharListPlayer(int i) {
        ListPlayer[] listPlayerArr = playerlist;
        if (listPlayerArr != null && i >= 0 && i < listPlayerArr.length) {
            return listPlayerArr[i];
        }
        return null;
    }

    public static void sortCharListPlayer(int i) {
        if (playerlist == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            ListPlayer[] listPlayerArr = playerlist;
            if (i2 >= listPlayerArr.length) {
                return;
            }
            ListPlayer listPlayer = listPlayerArr[i2];
            if (listPlayer != null && listPlayer.getId() == i) {
                if (i2 != 0) {
                    ListPlayer[] listPlayerArr2 = playerlist;
                    ListPlayer listPlayer2 = listPlayerArr2[0];
                    listPlayerArr2[0] = listPlayerArr2[i2];
                    listPlayerArr2[i2] = listPlayer2;
                    return;
                }
                return;
            }
            i2++;
        }
    }

    public static boolean isEscortStatus() {
        return escort != null;
    }

    public static void clearEscort() {
        if (GameWorld.gameMap != null) {
            GameWorld.gameMap.clearEscortUI();
        }
        escort = null;
        if (GameWorld.myPlayer != null) {
            GameWorld.myPlayer.clearFightPower();
        }
        UIHandler.updateWorldPlayerInfoUI();
    }

    public static void createEscort(Escort escort2, byte b) {
        if (b == 0) {
            escort = escort2;
            GameWorld.gameMap.createEscortUI(escort2);
        } else if (b == 1) {
            escort = (NewEscort) escort2;
            GameWorld.gameMap.createNewEscortUI(escort2);
        }
        UIHandler.updateWorldPlayerInfoUI();
    }

    public static Escort getEscort() {
        return escort;
    }

    public GameCanvas() {
        setFullScreenMode(true);
        SCREEN_WIDTH = getWidth();
        int height = getHeight();
        SCREEN_HEIGHT = height;
        int i = SCREEN_WIDTH;
        SCREEN_HALF_WIDTH = i / 2;
        SCREEN_HALF_HEIGHT = height / 2;
        GameView.uiMaxWidth = i;
        GameView.uiMaxHeight = SCREEN_HEIGHT;
        WorldMessage.getInstance();
        String appProperty = GameMIDlet.instance.getAppProperty("cp");
        if (Tool.isNullText(appProperty)) {
            return;
        }
        GameWorld.CP_ID = (short) Tool.parseInt(appProperty.trim(), 0);
    }

    @Override // java.lang.Runnable
    public void run() {
        doRepaint();
        doStage(gStage, 1, 0);
        isInitialize = false;
        while (gStage != 99) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = gCounter + 1;
                gCounter = i;
                if ((i & 7) == 0) {
                    isMotion = 1 - isMotion;
                }
                if (i > 9999) {
                    gCounter = 0;
                }
                logic();
                doRepaint();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                int i2 = SLEEP_TIME;
                long jSumValue = Tool.sumValue(i2, (int) (-jCurrentTimeMillis2), 5, i2);
                Tool.sleep(jSumValue);
                CurrentTime += jSumValue;
            } catch (Exception e) {
                e.printStackTrace();
                Form form = new Form(GameText.STR_RUN_ERROR);
                form.append(e.toString());
                GameMIDlet.display.setCurrent(form);
                return;
            }
        }
        GameStore.saveSystem();
        MsgHandler.closeConnect();
        Worker.closeWorker();
        HttpThread.closeHttpThread();
        if (!Tool.isNullText(wapUrl)) {
            Tool.sleep(200L);
            Tool.platformRequest(wapUrl);
        }
        GameMIDlet.instance.notifyDestroyed();
    }

    public static void quitGameAndGoUrl(String str) {
        wapUrl = str;
        GameWorld.changeStage(99);
    }

    public boolean isInForm() {
        return GameMIDlet.display.getCurrent() != this;
    }

    public void logic() {
        int i;
        if (logicCallBack()) {
            MsgHandler.doSocketHeart();
            GameWorld.doGuide();
            for (int i2 = 0; i2 < 6; i2++) {
                if (GameView.vipSprite[i2] != null) {
                    GameView.vipSprite[i2].action();
                }
            }
            if (GameView.superQQSprite != null) {
                GameView.superQQSprite.action();
            }
            Advertisement.doClearGameAd();
            WorldMessage.logic();
            UIHandler.logic();
            int i3 = gStage;
            int i4 = gkey;
            gkey = 0;
            int iDoStage = doStage(i3, 2, i4);
            if (iDoStage != 0 && iDoStage != (i = gStage)) {
                doStage(i, 3, 0);
                gStage = iDoStage;
                doStage(iDoStage, 1, 0);
            }
            if (pointReleasedFlag != Integer.MIN_VALUE) {
                cleanPointerKey();
            }
        }
    }

    public int doStage(int i, int i2, int i3) {
        if (i2 == 2) {
            MsgHandler.handleMessages();
            int iExecuteGlobalControlList = GameWorld.executeGlobalControlList();
            if (iExecuteGlobalControlList != 0 && iExecuteGlobalControlList != i) {
                return iExecuteGlobalControlList;
            }
            if (GameForm.currentForm != null) {
                GameForm.currentForm.logic();
                cleanKey();
                cleanPointerKey();
            }
        }
        if (i == 1) {
            return doGameLogo(i2, i3);
        }
        if (i == 2) {
            return doGameInit(i2, i3);
        }
        if (i == 4) {
            return doTitleMovie(i2, i3);
        }
        if (i == 5) {
            return doMainMenu(i2, i3);
        }
        if (i == 6) {
            return doCharList(i2, i3);
        }
        if (i == 8) {
            return doServerList(i2, i3);
        }
        if (i == 20) {
            return doWorld(i2, i3);
        }
        if (i == 127) {
            return doError(i2, i3);
        }
        if (i == 30) {
            return doBattleStart(i2, i3);
        }
        if (i == 31) {
            return doBattle(i2, i3);
        }
        switch (i) {
            case 11:
                return doLoginWait(i2, i3);
            case 12:
                return doJumpMapWait(i2, i3);
            case 13:
            case 14:
                return doConnWorld(i2, i3, i == 14);
            case 15:
            case 16:
                return doMapImage(i2, i3, i == 16);
            default:
                switch (i) {
                    case 50:
                        return doCountryWarStart(i2, i3);
                    case 51:
                        return doCountryWar(i2, i3);
                    case 52:
                        return doTeamBossStart(i2, i3);
                    case 53:
                        return doTeamBoss(i2, i3);
                    case 54:
                        return doArenaStart(i2, i3);
                    case 55:
                        return doArena(i2, i3);
                    default:
                        switch (i) {
                            case 58:
                                return doSkyArenaStart(i2, i3);
                            case 59:
                                return doSkyArena(i2, i3);
                            case 60:
                                return doWorldMap(i2, i3);
                            case 61:
                                return doCountryBossStart(i2, i3);
                            case 62:
                                return doCountryBoss(i2, i3);
                            case 63:
                                return doAdvertisementStart(i2, i3);
                            case 64:
                                return doAdvertisement(i2, i3);
                            default:
                                switch (i) {
                                    case 66:
                                        return doLoginLotteryDrawStart(i2, i3);
                                    case 67:
                                        return doLoginLotterDraw(i2, i3);
                                    case 68:
                                        return doNewArenaStart(i2, i3);
                                    case 69:
                                        return doNewArena(i2, i3);
                                    case 70:
                                        return doBattleTestSee(i2, i3);
                                    default:
                                        switch (i) {
                                            case 72:
                                                return doGuessGame(i2, i3);
                                            case 73:
                                                return doWaterPipeGame(i2, i3);
                                            case 74:
                                                return doLinkupGame(i2, i3);
                                            case 75:
                                                return doFilpGame(i2, i3);
                                            default:
                                                return 0;
                                        }
                                }
                        }
                }
        }
    }

    private static final void getLoadingUI(String str) {
        if (loadingUI == null) {
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(UIDefine.TYPE_LOGIN_WAIT);
            loadingUI = uIHandlerCreateUIFromXML;
            UIHandler.updateDataToLoginWaitUI(uIHandlerCreateUIFromXML, str, true);
            loadingUI.show();
        }
        UIHandler topUI = UIHandler.getTopUI();
        if (topUI == null || topUI.getType() != 218) {
            UIHandler.addUI(loadingUI);
        }
        UIHandler uIHandler = loadingUI;
        if (uIHandler != null) {
            Advertisement.setUIWH(uIHandler.getFrameContainer().getW(), loadingUI.getFrameContainer().getH());
        }
    }

    public int doLoginWait(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            getLoadingUI(GameText.getText(25));
            stageCounter = 0;
            if (GameStore.isGameSetting(134217728)) {
                SLEEP_TIME = 1;
            } else {
                SLEEP_TIME = 65;
            }
        } else if (i != 2) {
            if (i == 3) {
                GameWorld.lastPlayerID = GameWorld.getPlayerID();
                GameStore.saveSystem();
                UIHandler.closeAllUI();
            } else if (i == 4) {
                GameView.clearScreen(g);
            }
        } else if (stageCounter == 0) {
            MsgHandler.waitForRequest(MsgHandler.createPlayerEnterMsg(GameWorld.getPlayerID(), GameWorld.strImgCheck), 90, 180);
            stageCounter++;
        }
        return 0;
    }

    public int doJumpMapWait(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            getLoadingUI(GameText.getText(25));
            stageCounter = 0;
        } else if (i != 2) {
            if (i == 3) {
                UIHandler.closeAllUI();
                MsgHandler.jumpMapMsg = null;
            } else if (i == 4) {
                GameView.clearScreen(g);
            }
        } else if (stageCounter == 0) {
            if (!MsgHandler.waitForRequest(MsgHandler.jumpMapMsg, 90, 180)) {
                return 20;
            }
            stageCounter++;
        }
        return 0;
    }

    public int doConnWorld(int i, int i2, boolean z) {
        if (i == 1) {
            UIHandler.closeAllUI();
            getLoadingUI(GameText.getText(25));
        } else {
            if (i == 2) {
                if (Define.isEscortMap(GameWorld.getCurMapID()) && !isEscortStatus()) {
                    z = true;
                }
                MsgHandler.waitForRequest(MsgHandler.createWorldDataMessage(64, z), 90, 180);
                if (GameWorld.isHaveGlobelControl(81)) {
                    return 0;
                }
                return (GameWorld.gameMap == null || GameWorld.gameMap.isTag((byte) 8)) ? 20 : 15;
            }
            if (i == 3) {
                UIHandler.closeAllUI();
            } else if (i == 4) {
                GameView.clearScreen(g);
            }
        }
        return 0;
    }

    private final int doMapImageLogic() {
        if (GameWorld.gameMap == null) {
            UIHandler.alertMessage(GameText.getText(14), GameText.STR_GAME_MAP_NULL, (byte) 5, true);
            return 0;
        }
        if (isEscortStatus()) {
            return 20;
        }
        GameWorld.gameMap.init();
        return 20;
    }

    public int doMapImage(int i, int i2, boolean z) {
        if (i == 1) {
            gAction = 0;
            stageCounter = 0;
            UIHandler.closeAllUI();
            getLoadingUI(GameText.getText(26));
            FragmentData.checkCache();
            ResourceHandler.packImgData = ResourceHandler.loadPackageData(Utilities.PATH_MAP, 1);
            MsgHandler.waitForRequest(MsgHandler.createWorldDataMessage(Define.NEW_SCENE_DATA_FLAG, z), 90, 180);
        } else if (i != 2) {
            if (i == 3) {
                MsgHandler.worldReflashType = MsgHandler.WORLD_REFLASH_NONE;
                gAction = 0;
                UIHandler.closeAllUI();
                ResourceHandler.clearPageData();
                ResourceHandler.checkMapCache();
                System.gc();
            } else if (i == 4) {
                GameView.clearScreen(g);
            }
        } else if (stageCounter == 0) {
            UIHandler.updateDataToLoginWaitUI(loadingUI, GameText.STR_IN_CREATE_SCREEN, false);
            stageCounter++;
        } else {
            return doMapImageLogic();
        }
        return 0;
    }

    public int doCharList(int i, int i2) {
        if (i == 1) {
            GameWorld.setLoginSetting(true, 4);
            loadingUI = null;
            GameWorld.clearAllData();
            gAction = -1;
            UIHandler.closeAllUI();
            Vector vector = allPlayerList;
            if (vector != null) {
                gMaxPage = (byte) (vector.size() / 3);
                if (allPlayerList.size() % 3 > 0) {
                    gMaxPage = (byte) (gMaxPage + 1);
                }
                gCurPage = (byte) 0;
            }
            getCurPagePlayerList();
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(216);
            uIHandlerCreateUIFromXML.setDefaultListener();
            uIHandlerCreateUIFromXML.show();
            UIHandler.addUI(uIHandlerCreateUIFromXML);
            UIHandler.updateDataToPlayerListUI(uIHandlerCreateUIFromXML);
        } else if (i == 3) {
            playerlist = null;
            allPlayerList = null;
            System.gc();
            gAction = 0;
        } else if (i == 4) {
            GameView.clearScreen(g);
        }
        return 0;
    }

    private int doGameLogo(int i, int i2) {
        if (i == 1) {
            gAction = -1;
            GameStore.readSystem();
            if (!GameStore.isFirstInstance) {
                GameWorld.doPushFirstInstance();
            }
        } else if (i == 2) {
            if (!com.lori.common.Tool.doNetWorking()) {
                UIHandler.alertMessage(GameText.getText(15), GameText2.STR_CHECK_NETWORKING_FALSE_INFO, 3, (byte) 103, false);
            } else if (i2 <= 0 && gAction < 3) {
                if (System.currentTimeMillis() > gTime) {
                    do {
                        int i3 = gAction;
                        if (i3 >= 3) {
                            break;
                        }
                        gAction = i3 + 1;
                        this.gImg = null;
                        this.gImg = Utilities.readPNGFile(Utilities.PATH_LOGO + gAction + Utilities.NAME_SUFFIX_PNG);
                        gTime = System.currentTimeMillis() + 2000;
                    } while (this.gImg == null);
                }
            } else {
                return 2;
            }
        } else if (i == 3) {
            this.gImg = null;
            gAction = 0;
            System.gc();
        } else if (i == 4 && this.gImg != null) {
            g.setColor(0);
            if (gAction == 1) {
                g.setColor(16777215);
            }
            g.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
            g.drawImage(this.gImg, SCREEN_HALF_WIDTH, SCREEN_HALF_HEIGHT, 3);
        }
        return 0;
    }

    public int doGameInit(int i, int i2) {
        if (i == 1) {
            doRepaint();
            ResourceHandler.loadAllIDList();
            GameView.initImage();
            GameMap.initGameMapData();
            GameStore.readSystem();
            String appProperty = GameMIDlet.instance.getAppProperty("MIDlet-Version");
            if (!Tool.isNullText(appProperty)) {
                GameWorld.buildVersion = appProperty.trim();
            }
            String appProperty2 = GameMIDlet.instance.getAppProperty("handset");
            if (!Tool.isNullText(appProperty2)) {
                GameWorld.handset = appProperty2.trim();
            }
            String appProperty3 = GameMIDlet.instance.getAppProperty("quitUrl");
            if (!Tool.isNullText(appProperty3)) {
                GameWorld.quitUrl = appProperty3.trim();
            }
        } else {
            if (i == 2) {
                if (GameWorld.CP_ID != 0 && Tool.isEmulator()) {
                    return 99;
                }
                GameWorld.changeStage(4);
                return 0;
            }
            if (i == 4) {
                GameView.drawLoading(g);
            }
        }
        return 0;
    }

    private final void doMapLogic() {
        GameMap gameMap = GameWorld.gameMap;
        if (gameMap == null || UIHandler.hasUI() || isInForm() || isEscortStatus()) {
            return;
        }
        gameMap.logic();
    }

    public static void setWorldEventFlag(int i, boolean z) {
        worldEventFlag = Tool.setBit(z, i, worldEventFlag);
    }

    public static void setWorldShowMsg(String str, String str2) {
        if (Tool.isNullText(str2)) {
            return;
        }
        if (Tool.isNullText(str)) {
            str = GameText.getText(15);
        }
        worldShowTitle = str;
        worldShowMessage = str2;
    }

    public static void clearWorldShowMsg() {
        worldShowTitle = null;
        worldShowMessage = null;
    }

    public static void setWorldShowLoginRewardMsg(String str) {
        if (Tool.isNullText(str)) {
            return;
        }
        worldShowLoginRewardMessage = str;
    }

    public static void clearWorldShowLoginRewardMsg() {
        worldShowLoginRewardMessage = null;
    }

    public int doWorld(int i, int i2) {
        Message messageCreateWorldDataReflashMsg;
        if (i == 1) {
            cleanBattleData();
            countryWar = null;
            teamBoss = null;
            countryBoss = null;
            loadingUI = null;
            UIHandler.closeAllUI();
            AniResourceSave.doGetNewAniResource();
            if (WorldPanel.gameworldPanelUI == null) {
                WorldPanel.gameworldPanelUI = UIHandler.createUIFromXML(211);
                WorldPanel.gameworldPanelUI.setDefaultListener();
                WorldPanel.gameworldPanelUI.show();
                UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                WorldMessage.initWorldShowLocation(WorldPanel.gameworldPanelUI, true);
                UIHandler.initAgeIconTip(WorldPanel.gameworldPanelUI);
            }
            UIHandler.updateWorldPlayerInfoUI();
            UIHandler.updateWorldIconPoint();
            GameMap.initSmallMapWidth(WorldPanel.gameworldPanelUI);
            if (isEscortStatus()) {
                WorldMessage.initWorldShowLocation(GameWorld.getEscortUI(), false);
            } else {
                WorldMessage.initWorldShowLocation(WorldPanel.gameworldPanelUI, false);
            }
            MsgHandler.initMyPlayerSyncPosition();
            Advertisement.doLoadAd();
            UIHandler.upateDataToGameAdvertisement(WorldPanel.gameworldPanelUI);
        } else if (i == 2) {
            if (MsgHandler.worldReflashType != MsgHandler.WORLD_REFLASH_NONE) {
                if (MsgHandler.worldReflashType == MsgHandler.WORLD_REFLASH_BASE) {
                    messageCreateWorldDataReflashMsg = MsgHandler.createWorldDataMessage(64, true);
                } else {
                    messageCreateWorldDataReflashMsg = MsgHandler.createWorldDataReflashMsg();
                }
                MsgHandler.worldReflashType = MsgHandler.WORLD_REFLASH_NONE;
                MsgHandler.waitForRequest(messageCreateWorldDataReflashMsg);
                UIHandler.updateWorldIconPoint();
            } else {
                String str = battleRewardMessage;
                if (str != null) {
                    WorldMessage.addPointMsg(str, 0);
                    battleRewardMessage = null;
                    GameWorld.checkOneKeyMissionFinish(false);
                }
                String str2 = worldShowLoginRewardMessage;
                if (str2 != null) {
                    GameWorld.doLoginRewardAsk(str2);
                    clearWorldShowLoginRewardMsg();
                }
                String str3 = worldShowMessage;
                if (str3 != null) {
                    UIHandler.alertMessage(worldShowTitle, str3, 3, (byte) 104, true);
                    clearWorldShowMsg();
                }
                if (!Notice.getInstance().isSameOneDay(Notice.currTime, Notice.saveTime)) {
                    Notice.isCloseNotice = false;
                    Notice.saveTime = Notice.currTime;
                    GameStore.saveSystem();
                }
                if (!Notice.isCloseNotice && !Notice.isOneceOpen && Notice.isOpen) {
                    Notice.isOneceOpen = true;
                    UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_NOTICE);
                }
                if (Notice.getInstance().nitem != null) {
                    Notice.getInstance().openShop((short) Notice.getInstance().nitem.getShopID());
                }
                RedPacket.getInstance().ShowRedPacket();
                int i3 = worldEventFlag;
                if (i3 > 0) {
                    if (Tool.isBit(1, i3)) {
                        GameWorld.doModifyTourist(true, true);
                    }
                    if (Tool.isBit(4, worldEventFlag)) {
                        UIHandler escortUI = WorldPanel.gameworldPanelUI;
                        if (isEscortStatus() && GameWorld.gameMap != null) {
                            escortUI = GameWorld.gameMap.getEscortUI();
                        }
                        UIHandler.updateWorldPlayerInfoUI(escortUI, (byte) 0, true);
                    }
                    if (Tool.isBit(2, worldEventFlag)) {
                        UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                    }
                    worldEventFlag = 0;
                }
                doMapLogic();
                GameWorld.logicOtherModels();
                GameWorld.myPlayer.logicPlayer();
                if (GameWorld.logicNPCs()) {
                    WorldPanel.myMoveVector.removeAllElements();
                } else {
                    WorldPanel.handleKey(i2, pressingkey);
                    if (GameWorld.gameMap != null) {
                        GameWorld.gameMap.setCameraToPlayer(GameWorld.myPlayer);
                    }
                    if (isEscortStatus()) {
                        escort.logic();
                    } else {
                        MsgHandler.doSoftSync();
                    }
                    GuideManager.doCheckGuide();
                }
            }
        } else if (i == 4 && GameView.forcePaintWorld) {
            GameView.clearScreen(g);
            if (GameWorld.gameMap != null) {
                GameWorld.gameMap.draw(g, true);
            }
            Weather.run(g);
            if (isEscortStatus()) {
                escort.paint(g);
            } else {
                GameView.drawMyPlayerEffect(g, GameWorld.myPlayer);
                if (WorldPanel.gameworldPanelUI != null) {
                    WorldPanel.gameworldPanelUI.draw(g);
                }
                if (GameWorld.myPlayer.isAutoMove()) {
                    g.setColor(16776960);
                    g.drawString(GameText.STR_IN_AUTO_RUN, SCREEN_WIDTH / 2, SCREEN_HEIGHT / 2, 17);
                }
            }
        }
        return 0;
    }

    public static void cleanBattleData() {
        battle = null;
        vNewAreanbattle = null;
        BattleAniEngine battleAniEngine = battleAni;
        if (battleAniEngine != null) {
            battleAniEngine.clear();
            battleAni = null;
            System.gc();
        }
    }

    public int doTitleMovie(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            loadTipTitleImage();
            return 0;
        }
        if (i == 2) {
            if (i2 == 0 && pointReleasedFlag == Integer.MIN_VALUE) {
                return 0;
            }
            PipActivity.DEFAULT_ACTIVITY.cmnManager.Login(PipActivity.context);
            return 5;
        }
        if (i != 3) {
            if (i != 4) {
                return 0;
            }
            paintTipMainMenu(g);
            return 0;
        }
        GameView.mainTipMenuBack = null;
        GameView.mainTipEnter = null;
        GameView.mainTip = null;
        GameView.ageTip = null;
        System.gc();
        return 0;
    }

    private final void loadTitleImage() {
        if (GameView.mainMenuBack == null) {
            GameView.mainMenuBack = Utilities.readPNGFile("/common/ti.png");
        }
    }

    private final void loadTipTitleImage() {
        if (GameView.mainMenuBack == null) {
            GameView.mainMenuBack = Utilities.readPNGFile("/common/ti.png");
        }
        if (GameView.mainTipMenuBack == null) {
            GameView.mainTipMenuBack = Utilities.readPNGFile("/common/ti_tip.png");
        }
        if (GameView.mainTipEnter == null) {
            GameView.mainTipEnter = Utilities.readPNGFile("/common/ti_enter.png");
        }
        if (GameView.mainTip == null) {
            GameView.mainTip = Utilities.readPNGFile("/common/3000.png");
        }
        if (GameView.ageTip == null) {
            GameView.ageTip = Utilities.readPNGFile("/common/3001.png");
        }
    }

    public int doServerList(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            UIHandler.createServerListUI();
            GameWorld.createLoginNoticeListUI();
            return 0;
        }
        if (i != 3) {
            return 0;
        }
        ServerInfo.gameAreaList = null;
        GameWorld.clearLoginNoticeList();
        return 0;
    }

    public int doMainMenu(int i, int i2) {
        if (i == 1) {
            loadingUI = null;
            GameWorld.clearAllData();
            UIHandler.closeAllUI();
            loadTitleImage();
            UIHandler.createLoginMenuUI();
            return 0;
        }
        if (i == 3) {
            GameView.mainMenuBack = null;
            System.gc();
            return 0;
        }
        if (i != 4) {
            return 0;
        }
        paintMainMenu(g);
        return 0;
    }

    private final void paintMainMenu(Graphics graphics) {
        graphics.setClip(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
        GameView.clearScreen(graphics);
        if (GameView.mainMenuBack != null) {
            graphics.drawImage(GameView.mainMenuBack, SCREEN_HALF_WIDTH, SCREEN_HALF_HEIGHT, 3);
        }
        graphics.setColor(16777215);
        GameView.drawBorderString(graphics, 0, 16777215, "v" + GameWorld.buildVersion, SCREEN_WIDTH, 0, 24);
        GameView.drawBorderString(graphics, 0, 16777215, GameText.STR_GOOD, SCREEN_HALF_WIDTH, SCREEN_HEIGHT, 33);
    }

    private final void paintTipMainMenu(Graphics graphics) {
        graphics.setClip(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
        GameView.clearScreen(graphics);
        if (GameView.mainTipMenuBack != null) {
            graphics.drawImage(GameView.mainTipMenuBack, SCREEN_HALF_WIDTH, SCREEN_HALF_HEIGHT, 3);
        }
        Image image = GameView.mainTipEnter;
        if (GameView.mainTip != null) {
            graphics.drawImage(GameView.mainTip, SCREEN_HALF_WIDTH, SCREEN_HALF_HEIGHT + 50, 3);
        }
        if (GameView.ageTip != null) {
            graphics.drawImage(GameView.ageTip, 90, 30, 3);
        }
    }

    public int doWorldMap(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            return 0;
        }
        if (i == 2) {
            WorldMap.logic(i2);
            return 0;
        }
        if (i == 3) {
            WorldMap.clean();
            return 0;
        }
        if (i != 4) {
            return 0;
        }
        WorldMap.paint(g);
        return 0;
    }

    public int doArenaStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        if (arena != null) {
            return 55;
        }
        ChatMsg.addChatSystemMsg(GameText.STR_ARENA_INIT_FAIL);
        return 14;
    }

    public int doArena(int i, int i2) {
        if (i == 1) {
            UIHandler.updateWorldPlayerInfoUI(arena.arenaUI, (byte) 0, true);
        } else if (i == 2) {
            Arena arena2 = arena;
            if (arena2 != null) {
                arena2.logic(i2);
                int i3 = worldEventFlag;
                if (i3 > 0) {
                    if (Tool.isBit(4, i3)) {
                        UIHandler.updateWorldPlayerInfoUI(arena.arenaUI, (byte) 0, true);
                    }
                    worldEventFlag = 0;
                }
                String str = battleRewardMessage;
                if (str != null) {
                    WorldMessage.addPointMsg(str, 0);
                    battleRewardMessage = null;
                }
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            Arena arena3 = arena;
            if (arena3 != null) {
                arena3.paint(g);
            }
        }
        return 0;
    }

    public int doNewArenaStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        if (newArena != null) {
            return 69;
        }
        ChatMsg.addChatSystemMsg(GameText.STR_ARENA_INIT_FAIL);
        return 14;
    }

    public int doNewArena(int i, int i2) {
        if (i == 1) {
            UIHandler.updateWorldPlayerInfoUI(newArena.newArenaUI, (byte) 0, true);
        } else if (i == 2) {
            NewArena newArena2 = newArena;
            if (newArena2 != null) {
                newArena2.logic(i2);
                int i3 = worldEventFlag;
                if (i3 > 0) {
                    if (Tool.isBit(4, i3)) {
                        UIHandler.updateWorldPlayerInfoUI(newArena.newArenaUI, (byte) 0, true);
                    }
                    worldEventFlag = 0;
                }
                String str = battleRewardMessage;
                if (str != null) {
                    WorldMessage.addPointMsg(str, 0);
                    battleRewardMessage = null;
                }
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            NewArena newArena3 = newArena;
            if (newArena3 != null) {
                newArena3.paint(g);
            }
        }
        return 0;
    }

    public static boolean isSkyArenaStatus() {
        return skyarena != null;
    }

    public int doSkyArenaStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        if (skyarena != null) {
            return 59;
        }
        ChatMsg.addChatSystemMsg(GameText.STR_SKYARENA_INIT_FAIL);
        return 14;
    }

    public int doSkyArena(int i, int i2) {
        if (i == 2) {
            SkyArena skyArena = skyarena;
            if (skyArena != null) {
                skyArena.logic(i2);
                String str = battleRewardMessage;
                if (str != null) {
                    WorldMessage.addPointMsg(str, 0);
                    battleRewardMessage = null;
                }
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            SkyArena skyArena2 = skyarena;
            if (skyArena2 != null) {
                skyArena2.paint(g);
            }
        }
        return 0;
    }

    public int doGuessGame(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            UIHandler.updateWorldPlayerInfoUI(guessGame.guessGameUI, (byte) 0, true);
        } else if (i == 2) {
            GuessGame guessGame2 = guessGame;
            if (guessGame2 != null) {
                guessGame2.logic(i2);
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            GuessGame guessGame3 = guessGame;
            if (guessGame3 != null) {
                guessGame3.paint(g);
            }
        }
        return 0;
    }

    public int doWaterPipeGame(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            UIHandler.updateWorldPlayerInfoUI(waterPipeGame.waterPipeGameUI, (byte) 0, true);
        } else if (i == 2) {
            WaterPipeGame waterPipeGame2 = waterPipeGame;
            if (waterPipeGame2 != null) {
                waterPipeGame2.logic(i2);
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            WaterPipeGame waterPipeGame3 = waterPipeGame;
            if (waterPipeGame3 != null) {
                waterPipeGame3.paint(g);
            }
        }
        return 0;
    }

    public int doLinkupGame(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            UIHandler.updateWorldPlayerInfoUI(linkupGame.linkupGameUI, (byte) 0, true);
        } else if (i == 2) {
            LinkupGame linkupGame2 = linkupGame;
            if (linkupGame2 != null) {
                linkupGame2.logic(i2);
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            LinkupGame linkupGame3 = linkupGame;
            if (linkupGame3 != null) {
                linkupGame3.paint(g);
            }
        }
        return 0;
    }

    public int doFilpGame(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            UIHandler.updateWorldPlayerInfoUI(filpGame.filpGameUI, (byte) 0, true);
        } else if (i == 2) {
            FilpGame filpGame2 = filpGame;
            if (filpGame2 != null) {
                filpGame2.logic(i2);
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            FilpGame filpGame3 = filpGame;
            if (filpGame3 != null) {
                filpGame3.paint(g);
            }
        }
        return 0;
    }

    public int doTeamBossStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        if (teamBoss != null) {
            return 53;
        }
        ChatMsg.addChatSystemMsg(GameText.STR_TEAMBOSS_INIT_FAIL);
        return 14;
    }

    public int doTeamBoss(int i, int i2) {
        if (i == 1) {
            UIHandler.updateWorldPlayerInfoUI();
        } else if (i == 2) {
            TeamBoss teamBoss2 = teamBoss;
            if (teamBoss2 != null) {
                teamBoss2.logic(i2);
                int i3 = worldEventFlag;
                if (i3 > 0) {
                    if (Tool.isBit(4, i3)) {
                        UIHandler.updateWorldPlayerInfoUI(teamBoss.teamBossUI, (byte) 0, true);
                    }
                    worldEventFlag = 0;
                }
                String str = battleRewardMessage;
                if (str != null) {
                    WorldMessage.addPointMsg(str, 0);
                    battleRewardMessage = null;
                }
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            TeamBoss teamBoss3 = teamBoss;
            if (teamBoss3 != null) {
                teamBoss3.paint(g);
                Weather.run(g);
            }
        }
        return 0;
    }

    public int doAdvertisementStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        if (advertisement != null) {
            return 64;
        }
        ChatMsg.addChatSystemMsg(GameText.STR_AD_LOAD_FAIL);
        return 14;
    }

    public int doAdvertisement(int i, int i2) {
        if (i == 2) {
            Advertisement advertisement2 = advertisement;
            if (advertisement2 == null) {
                return 0;
            }
            advertisement2.logic(i2);
            return 0;
        }
        if (i == 3) {
            GameView.clearScreen(g);
            return 0;
        }
        if (i != 4) {
            return 0;
        }
        GameView.clearScreen(g);
        Advertisement advertisement3 = advertisement;
        if (advertisement3 == null) {
            return 0;
        }
        advertisement3.paint(g);
        return 0;
    }

    public int doLoginLotteryDrawStart(int i, int i2) {
        if (i != 1) {
            if (i == 2) {
                return 67;
            }
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        UIHandler.closeAllUI();
        GameView.clearPointer();
        LoginLotteryDraw loginLotteryDraw2 = loginLotteryDraw;
        if (loginLotteryDraw2 == null) {
            return 0;
        }
        loginLotteryDraw2.initUI();
        return 0;
    }

    public int doLoginLotterDraw(int i, int i2) {
        if (i == 2) {
            LoginLotteryDraw loginLotteryDraw2 = loginLotteryDraw;
            if (loginLotteryDraw2 == null) {
                return 0;
            }
            loginLotteryDraw2.logic(i2);
            return 0;
        }
        if (i == 3) {
            GameView.clearScreen(g);
            return 0;
        }
        if (i != 4) {
            return 0;
        }
        GameView.clearScreen(g);
        LoginLotteryDraw loginLotteryDraw3 = loginLotteryDraw;
        if (loginLotteryDraw3 == null) {
            return 0;
        }
        loginLotteryDraw3.paint(g);
        return 0;
    }

    public int doCountryBossStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        if (countryBoss != null) {
            return 62;
        }
        ChatMsg.addChatSystemMsg(GameText.STR_TEAMBOSS_INIT_FAIL);
        return 14;
    }

    public int doCountryBoss(int i, int i2) {
        if (i == 1) {
            UIHandler.updateWorldPlayerInfoUI();
        } else if (i == 2) {
            CountryBoss countryBoss2 = countryBoss;
            if (countryBoss2 != null) {
                countryBoss2.logic(i2);
                int i3 = worldEventFlag;
                if (i3 > 0) {
                    if (Tool.isBit(4, i3)) {
                        UIHandler.updateWorldPlayerInfoUI(countryBoss.countryBossUI, (byte) 0, true);
                    }
                    worldEventFlag = 0;
                }
                String str = battleRewardMessage;
                if (str != null) {
                    WorldMessage.addPointMsg(str, 0);
                    battleRewardMessage = null;
                }
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            CountryBoss countryBoss3 = countryBoss;
            if (countryBoss3 != null) {
                countryBoss3.paint(g);
                Weather.run(g);
            }
        }
        return 0;
    }

    public int doCountryWarStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
            return 0;
        }
        if (i != 2) {
            if (i != 4) {
                return 0;
            }
            GameView.drawLoading(g);
            return 0;
        }
        CountryWar countryWar2 = countryWar;
        if (countryWar2 == null) {
            ChatMsg.addChatSystemMsg(GameText.STR_WAR_INIT_FAIL);
            return 14;
        }
        countryWar2.init();
        return 51;
    }

    public int doCountryWar(int i, int i2) {
        if (i == 1) {
            UIHandler.updateWorldPlayerInfoUI();
        } else if (i == 2) {
            CountryWar countryWar2 = countryWar;
            if (countryWar2 != null) {
                countryWar2.logic(i2);
                int i3 = worldEventFlag;
                if (i3 > 0) {
                    if (Tool.isBit(4, i3)) {
                        UIHandler.updateWorldPlayerInfoUI(countryWar.countryWarUI, (byte) 0, true);
                    }
                    worldEventFlag = 0;
                }
            }
        } else if (i == 4) {
            GameView.clearScreen(g);
            CountryWar countryWar3 = countryWar;
            if (countryWar3 != null) {
                countryWar3.paint(g);
            }
        }
        return 0;
    }

    public int doBattleStart(int i, int i2) {
        if (i == 1) {
            UIHandler.closeAllUI();
            GameView.clearPointer();
        } else {
            if (i == 2) {
                if (battle == null) {
                    ChatMsg.addChatSystemMsg(GameText.STR_BATTLE_INIT_FAIL);
                    return 14;
                }
                FragmentData.doBattleSpriteRequest();
                battleAni = new BattleAniEngine(battle, GameWorld.gameMap);
                if (!GameWorld.isLoginSetting(16384)) {
                    return 31;
                }
                GameWorld.setLoginSetting(false, 16384);
                battleAni.setGuide();
                return 31;
            }
            if (i == 4) {
                GameView.drawLoading(g);
            }
        }
        return 0;
    }

    public int doBattle(int i, int i2) {
        BattleAniEngine battleAniEngine;
        if (i == 1) {
            loadingUI = null;
            return 0;
        }
        if (i == 2) {
            BattleAniEngine battleAniEngine2 = battleAni;
            if (battleAniEngine2 == null) {
                return 0;
            }
            battleAniEngine2.logic(i2);
            return 0;
        }
        if (i != 3) {
            if (i != 4 || (battleAniEngine = battleAni) == null) {
                return 0;
            }
            battleAniEngine.paint(g);
            return 0;
        }
        if (GameWorld.myPlayer == null) {
            return 0;
        }
        GameWorld.myPlayer.resetBattleBuffer();
        MsgHandler.sendRequest(new Message(UIHandler.EVENT_ALL_MENU_INVITE_COUNTRY));
        Player player = (Player) GameWorld.myPlayer.getPet();
        if (player == null) {
            return 0;
        }
        player.resetBattleBuffer();
        return 0;
    }

    public int doBattleTestSee(int i, int i2) {
        NewArena newArena2;
        Player playerByPos;
        BattleAniEngine battleAniEngine;
        if (i == 1) {
            battleAni = new BattleAniEngine(battle, GameWorld.gameMap);
        } else if (i == 2) {
            int i3 = eranaBattlecount + 1;
            eranaBattlecount = i3;
            if (i3 > 150) {
                eranaBattlecount = 0;
                Vector vector = vNewAreanbattle;
                if (vector != null && vector.size() > 0 && (newArena2 = (NewArena) vNewAreanbattle.elementAt(0)) != null) {
                    battle.setBattleResult(newArena2.result);
                    battle.round = newArena2.round;
                    battle.roundEndTime = newArena2.planTime;
                    battle.waitStatus = newArena2.waitStatus;
                    battle.setRemoteWaiting(false);
                    if (newArena2.vplayer != null && newArena2.vplayer.size() > 0) {
                        for (int i4 = 0; i4 < newArena2.vplayer.size(); i4++) {
                            NewArena newArena3 = (NewArena) newArena2.vplayer.elementAt(i4);
                            if (newArena3 != null && (playerByPos = battle.getPlayerByPos(newArena3.pos)) != null) {
                                playerByPos.hp = newArena3.hp;
                                playerByPos.mp = newArena3.mp;
                                playerByPos.bStatus = newArena3.bstatus;
                            }
                        }
                    }
                    if (newArena2.vresultControlList != null && newArena2.vresultControlList.size() > 0) {
                        for (int i5 = 0; i5 < newArena2.vresultControlList.size(); i5++) {
                            Control control = (Control) newArena2.vresultControlList.elementAt(i5);
                            if (control != null) {
                                battle.addAniControl(control);
                            }
                        }
                    }
                    battleAni.makeBattleAni();
                    if (newArena2.result != 0) {
                        GameWorld.handleMyPlayerDurability(false, true);
                        UIHandler.updateWorldIconPoint();
                        UIHandler.updateWorldPlayerInfoUI();
                    }
                    vNewAreanbattle.removeElement(newArena2);
                }
            }
            if (battleAni != null) {
                Vector vector2 = vNewAreanbattle;
                if (vector2 == null || vector2.size() < 1) {
                    battleAni.setEndCounter();
                }
                battleAni.logic(i2);
            }
            Vector vector3 = vNewAreanbattle;
            if ((vector3 == null || vector3.size() < 1) && eranaBattlecount > 75) {
                GameWorld.changeStage(69);
                NewArena newArena4 = newArena;
                if (newArena4 != null) {
                    newArena4.isAlert = true;
                }
                NewArena.doEnter(true);
            }
        } else if (i != 3) {
            if (i == 4 && (battleAniEngine = battleAni) != null) {
                battleAniEngine.paint(g);
            }
        } else if (GameWorld.myPlayer != null) {
            GameWorld.myPlayer.resetBattleBuffer();
            MsgHandler.sendRequest(new Message(UIHandler.EVENT_ALL_MENU_INVITE_COUNTRY));
            Player player = (Player) GameWorld.myPlayer.getPet();
            if (player != null) {
                player.resetBattleBuffer();
            }
        }
        return 0;
    }

    public int doError(int i, int i2) {
        if (i == 1) {
            MsgHandler.closeConnect();
            UIHandler.closeAllUI();
            return 0;
        }
        if (i == 2) {
            if (UIHandler.hasUI()) {
                return 0;
            }
            UIHandler.alertMessage(GameText.getText(14), gString, (byte) 5, true);
            return 0;
        }
        if (i != 3) {
            return 0;
        }
        gString = null;
        UIHandler.closeAllUI();
        return 0;
    }

    public void doRepaint() {
        if (GameForm.currentForm != null) {
            return;
        }
        repaint();
        serviceRepaints();
    }

    @Override // javax.microedition.lcdui.Canvas
    public void paint(Graphics graphics) {
        if (isInitialize) {
            graphics.setColor(0);
            graphics.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
            return;
        }
        g = graphics;
        if (graphics.getFont() != Utilities.FONT) {
            g.setFont(Utilities.FONT);
        }
        doStage(gStage, 4, 0);
        GameView.drawPointerNPC(g);
        WorldMessage.paintBottomUIMsg(g);
        UIHandler.drawAll(g);
        WorldMessage.paintUpUIMsg(g);
        if (OnLineReWard.getInstance() != null) {
            OnLineReWard.getInstance().doUpdateTime(g);
        }
        if (GameView.isLoading) {
            GameView.drawLoading(g);
        }
        if (MsgHandler.isRequestWaiting && loadingUI == null) {
            MsgHandler.drawWaiting(g);
        }
        GameView.drawPointer(g);
        if (GameWorld.guideFrame != null) {
            GameWorld.guideFrame.draw();
        }
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void keyPressed(int i) {
        if (i == -6 || i == -7) {
            gkey = i;
            pressingkey = i;
            return;
        }
        int gameAction = getGameAction(i);
        if (gameAction == 1) {
            i = 50;
        } else if (gameAction == 2) {
            i = 52;
        } else if (gameAction == 5) {
            i = 54;
        } else if (gameAction == 6) {
            i = 56;
        } else if (gameAction == 8) {
            i = 53;
        }
        gkey = i;
        pressingkey = i;
        pointRepeatedStartTime = System.currentTimeMillis();
        if (gAltKey == 0) {
            int i2 = gkey;
            if (i2 == 42) {
                gAltKey = i2 << 8;
                gAltTime = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (System.currentTimeMillis() - gAltTime < 500) {
            gkey = gAltKey | gkey;
            gAltTime = 0L;
            pressingkey = 0;
        }
        gAltKey = 0;
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void keyReleased(int i) {
        pressingkey = 0;
    }

    public static boolean isKeyRepeatePress() {
        return pressingkey != 0 && System.currentTimeMillis() - pointRepeatedStartTime >= 500;
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void pointerPressed(int i, int i2) {
        if (isInitialize) {
            return;
        }
        int zoomPointX = ZoomHandler.getZoomPointX(i);
        int zoomPointY = ZoomHandler.getZoomPointY(i2);
        pointRepeatedStartTime = System.currentTimeMillis();
        int i3 = zoomPointX | (zoomPointY << 15);
        pointRepeatedFlag = i3;
        pointPressedFlag = i3;
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void pointerDragged(int i, int i2) {
        if (isInitialize) {
            return;
        }
        pointDraggedFlag = ZoomHandler.getZoomPointX(i) | (ZoomHandler.getZoomPointY(i2) << 15);
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void pointerReleased(int i, int i2) {
        if (isInitialize) {
            return;
        }
        int zoomPointX = ZoomHandler.getZoomPointX(i);
        int zoomPointY = ZoomHandler.getZoomPointY(i2);
        pointRepeatedFlag = Integer.MIN_VALUE;
        pointReleasedFlag = zoomPointX | (zoomPointY << 15);
    }

    public static boolean isPointerRepeatePress() {
        return pointRepeatedFlag != Integer.MIN_VALUE && System.currentTimeMillis() - pointRepeatedStartTime >= 500;
    }

    public static void clearRepeatedPress() {
        pointRepeatedFlag = Integer.MIN_VALUE;
    }

    public static void cleanKey() {
        gkey = 0;
        pressingkey = 0;
    }

    public static void cleanPointerKey() {
        pointPressedFlag = Integer.MIN_VALUE;
        pointDraggedFlag = Integer.MIN_VALUE;
        pointReleasedFlag = Integer.MIN_VALUE;
        pointRepeatedFlag = Integer.MIN_VALUE;
    }

    private static void setStatusCallBack(boolean z, int i) {
        statusCallBack = Tool.setBit(z, i, statusCallBack);
    }

    public static boolean isStatusCallBack(int i) {
        return Tool.isBit(i, statusCallBack);
    }

    private boolean logicCallBack() {
        if (isStatusCallBack(1)) {
            setStatusCallBack(false, 1);
            doAndroidBackMenu();
        }
        return true;
    }

    private static final boolean doAndroidBackMenu() {
        UIHandler topUI = UIHandler.getTopUI();
        if (topUI == null) {
            return false;
        }
        topUI.handleKey(-7);
        return true;
    }

    @Override // com.lori.common.GameListener
    public void setAndroidBackListener() {
        setStatusCallBack(true, 1);
    }

    @Override // com.lori.common.GameListener
    public boolean isHasUI() {
        UIHandler topUI;
        int type;
        if (MsgHandler.isRequestWaiting) {
            return false;
        }
        boolean zHasUI = UIHandler.hasUI();
        if (zHasUI && (topUI = UIHandler.getTopUI()) != null && ((type = topUI.getType()) == 213 || type == 218)) {
            return false;
        }
        return zHasUI;
    }

    public String getResolutionAtJ2me() {
        int height = instance.getHeight();
        return instance.getWidth() + "x" + height;
    }
}
