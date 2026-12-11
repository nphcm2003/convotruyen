package com.hz.main;

import com.facebook.appevents.AppEventsConstants;
import com.hz.actor.ListPlayer;
import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.Monster;
import com.hz.actor.MyPet;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.battle.BattleAniEngine;
import com.hz.battle.MonsterAI;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Advertisement;
import com.hz.core.Arena;
import com.hz.core.ChatUp;
import com.hz.core.Country;
import com.hz.core.CountryBoss;
import com.hz.core.CountryWar;
import com.hz.core.Define;
import com.hz.core.Escort;
import com.hz.core.GuideManager;
import com.hz.core.Item;
import com.hz.core.LoginLotteryDraw;
import com.hz.core.Mail;
import com.hz.core.Mission;
import com.hz.core.MonsterGroup;
import com.hz.core.MoveWarehouse;
import com.hz.core.NewArena;
import com.hz.core.NewEscort;
import com.hz.core.Notice;
import com.hz.core.ObjectData;
import com.hz.core.OnLineReWard;
import com.hz.core.PlayerBag;
import com.hz.core.PlayerTurnMonster;
import com.hz.core.ShopItem;
import com.hz.core.Skill;
import com.hz.core.SkyArena;
import com.hz.core.Talent;
import com.hz.core.TeamBoss;
import com.hz.core.Vitality;
import com.hz.map.GameMap;
import com.hz.net.GZIP;
import com.hz.net.HttpConnector;
import com.hz.net.HttpRequest;
import com.hz.net.HttpThread;
import com.hz.net.Message;
import com.hz.net.ProtocolDefine;
import com.hz.net.SocketServer;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.PlayerInfoUIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.lori.app.PipActivity;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes2.dex */
public class MsgHandler {
    public static final byte ACTOR_LOGIN_NEED_IMAGE_CHECK = -13;
    public static final byte ACTOR_LOGIN_VERSIONOLD = -12;
    public static final byte CHECK_VERSION_LOW = 1;
    public static final byte CHECK_VERSION_NONE = 0;
    public static final byte CREATE_ERR_NEED_IMAGE_CHECK = -13;
    public static final byte CREATE_ERR_REGISTER = -16;
    public static String GAME_IP = "103.68.254.52";
    public static final long HEART_BEAT_TIME = 15000;
    public static final int HTTP = 2;
    public static final long HTTP_SYNC_INTERVAL = 10000;
    public static final String IP = "103.68.254.52";
    public static final String IP_TEST = "123.30.133.164";
    public static final String LOGIN_PROT_HTTP = ":8079";
    public static final String LOGIN_PROT_SOCKET = ":30000";
    private static final int MAP_IMAGE_MAX = 28000;
    private static final int MAX_OTHER_MOVE_TO = 5;
    public static byte MSG_RECEIVE_HTTP = 1;
    public static byte MSG_RECEIVE_NONE = 0;
    public static byte MSG_RECEIVE_SOCKET = 2;
    public static final int PET_INFO_CHAT = 5;
    public static final int PET_INFO_GOODS = 2;
    public static final int PET_INFO_MAIL = 3;
    public static final int PET_INFO_PLAYER_SHOP = 1;
    public static final int PET_INFO_SEE_PLAYER = 4;
    public static String PHOTO_IP = null;
    public static final String PHOTO_PROT_HTTP = ":28080";
    public static final int SOCKET = 1;
    public static final long SYNC_HTTP_INTERVAL = 10000;
    public static final long SYNC_SOCKET_INTERVAL = 5000;
    public static final byte TYPE_AUTO_CREATE_ERR_NEED_IMAGE_CHECK = 3;
    public static final byte TYPE_CREATE_ERR_NEED_IMAGE_CHECK = 2;
    public static final byte TYPE_LOGIN_ERR_NEED_IMAGE_CHECK = 1;
    public static final byte WAR_UNION_TYPE_ALL = 3;
    public static final byte WAR_UNION_TYPE_OTHER = 2;
    public static final byte WAR_UNION_TYPE_UNION = 1;
    public static byte WORLD_REFLASH_ALL = 1;
    public static byte WORLD_REFLASH_BASE = 2;
    public static byte WORLD_REFLASH_NONE = 0;
    public static int connMode = 1;
    private static byte httpRequestSerial = 0;
    public static boolean isRequestWaiting = false;
    public static Message jumpMapMsg = null;
    public static byte lastMoveTOGx = 0;
    public static byte lastMoveTOGy = 0;
    public static String loadingText = "Hãy đợi...";
    private static boolean loginOrRegister = false;
    public static byte msgReceiveTag = 0;
    static long nextHeartBeat = 0;
    public static long nextSyncTime = 0;
    private static Message receiveMsg = null;
    private static int sendMsgType = -1;
    public static int timeStamp;
    public static byte waitTimeOutCount;
    public static long waitingStartTime;
    public static byte worldReflashType;
    private static Vector syncList = new Vector();
    private static String HTTP_SERVER = null;
    public static HttpConnector httpConn = null;
    public static SocketServer socketConn = null;
    public static Vector allMessages = new Vector();
    private static boolean isShowMapImageTag = true;

    public static boolean checkNetWaitTimeOut() {
        if (waitTimeOutCount < 3) {
            return false;
        }
        closeConnect();
        UIHandler.toNetWorkError(4);
        return true;
    }

    public static void drawWaiting(Graphics graphics) {
        drawWaiting(graphics, loadingText);
    }

    public static void drawWaiting(Graphics graphics, String str) {
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis() - waitingStartTime;
        int i = (int) (jCurrentTimeMillis / 1000);
        boolean z = i > 10;
        if (z) {
            str2 = str + "(" + i + ")";
        } else {
            str2 = str;
        }
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        int iStringWidth = Utilities.FONT.stringWidth(str2) + 10;
        if (iStringWidth < GameCanvas.SCREEN_HALF_WIDTH) {
            iStringWidth = GameCanvas.SCREEN_HALF_WIDTH;
        }
        int i2 = iStringWidth;
        int i3 = Utilities.FONT_HEIGHT + 10;
        GameView.drawFrameBox(graphics, (GameCanvas.SCREEN_WIDTH - i2) / 2, (GameCanvas.SCREEN_HEIGHT - i3) / 2, i2, i3, new int[]{16770981, 5583650}, null, null, null, -1, -1);
        graphics.setColor(5583650);
        graphics.drawString(str2, GameCanvas.SCREEN_HALF_WIDTH, GameCanvas.SCREEN_HALF_HEIGHT - Utilities.FONT_HEIGHT_HALF, 17);
        if (z || jCurrentTimeMillis <= 0) {
            return;
        }
        int i4 = (int) ((jCurrentTimeMillis / 100) * ((long) 1));
        if (i4 >= i2) {
            i4 = i2;
        }
        int i5 = GameCanvas.SCREEN_HALF_HEIGHT + Utilities.FONT_HEIGHT_HALF;
        int i6 = GameCanvas.SCREEN_HALF_WIDTH - (i4 / 2);
        graphics.setColor(5583650);
        graphics.fillRect(i6, i5, i4, 2);
    }

    public static String getConnModeStr() {
        String strConcat = connMode == 2 ? "[Http]" : "[Socket]";
        if (httpConn != null) {
            strConcat = strConcat.concat("=H");
        }
        if (socketConn == null) {
            return strConcat;
        }
        return strConcat + "=S";
    }

    public static void allClear() {
        syncList.removeAllElements();
        cleanMsgTag();
        waitTimeOutCount = (byte) 0;
    }

    public static void cleanMsgTag() {
        sendMsgType = -1;
        receiveMsg = null;
    }

    public static void setMsgTag(int i, Message message) {
        sendMsgType = i;
        receiveMsg = message;
    }

    public static int getSendMsgType() {
        return sendMsgType;
    }

    public static Message getReceiveMsg() {
        return receiveMsg;
    }

    public static void addSyncMessage(Message message) {
        if (message == null) {
            return;
        }
        if (socketConn != null) {
            sendRequest(message);
        } else {
            syncList.addElement(message);
        }
    }

    public static String getSyncMessageData(Message message, boolean z) {
        byte[] dataBytes;
        byte[] dataBytes2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        if (z) {
            for (int i = 0; i < syncList.size(); i++) {
                try {
                    Message message2 = (Message) syncList.elementAt(i);
                    if (message2 != null && (dataBytes2 = message2.getDataBytes()) != null) {
                        dataOutputStream.write(dataBytes2);
                    }
                } catch (Exception unused) {
                    Tool.safeCloseOutputStream(byteArrayOutputStream);
                    Tool.safeCloseOutputStream(dataOutputStream);
                    return null;
                } catch (Throwable th) {
                    Tool.safeCloseOutputStream(byteArrayOutputStream);
                    Tool.safeCloseOutputStream(dataOutputStream);
                    throw th;
                }
            }
            syncList.removeAllElements();
        }
        if (message != null && (dataBytes = message.getDataBytes()) != null) {
            dataOutputStream.write(dataBytes);
        }
        String strEncode = Tool.encode(byteArrayOutputStream.toByteArray());
        Tool.safeCloseOutputStream(byteArrayOutputStream);
        Tool.safeCloseOutputStream(dataOutputStream);
        return strEncode;
    }

    public static void doSoftSync() {
        if (System.currentTimeMillis() < nextSyncTime) {
            return;
        }
        HttpConnector httpConnector = httpConn;
        if (httpConnector != null) {
            if (httpConnector.isBusy()) {
                return;
            }
            syncMoveTo();
            synOtherMoveTo();
            sendRequest(createSystemHeartMsg());
            nextSyncTime = System.currentTimeMillis() + 10000;
            return;
        }
        syncMoveTo();
        synOtherMoveTo();
        nextSyncTime = System.currentTimeMillis() + 5000;
    }

    public static void initMyPlayerSyncPosition() {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        lastMoveTOGx = (byte) player.getGx();
        lastMoveTOGy = (byte) player.getGy();
    }

    public static void syncMoveTo() {
        Player player = GameWorld.myPlayer;
        if (player == null || GameCanvas.gStage == 31 || player.isMember()) {
            return;
        }
        byte gx = (byte) player.getGx();
        byte gy = (byte) player.getGy();
        if (gx == lastMoveTOGx && gy == lastMoveTOGy) {
            return;
        }
        addSyncMessage(createMoveMessage(gx, gy));
        lastMoveTOGx = gx;
        lastMoveTOGy = gy;
    }

    public static void synOtherMoveTo() {
        if (GameCanvas.gStage == 31) {
            return;
        }
        addSyncMessage(createOtherMoveMessage());
    }

    public static void setHttpUrl(String str) {
        HTTP_SERVER = str;
    }

    public static void closeHttpConnection() {
        HttpConnector httpConnector = httpConn;
        if (httpConnector != null) {
            httpConnector.isRunning = false;
            httpConn.notifyMe();
        }
        httpConn = null;
    }

    public static void createHttpConnection() {
        if (httpConn != null) {
            return;
        }
        httpConn = new HttpConnector();
    }

    public static void doSocketHeart() {
        if (socketConn != null && System.currentTimeMillis() >= nextHeartBeat) {
            sendRequest(createSystemHeartMsg());
            nextHeartBeat = System.currentTimeMillis() + HEART_BEAT_TIME;
        }
    }

    public static void closeSocketConnection() {
        SocketServer socketServer = socketConn;
        if (socketServer != null) {
            try {
                socketServer.setSetting(true, (byte) 4);
                socketConn.stopNetwork();
            } catch (Exception unused) {
            }
            socketConn = null;
        }
    }

    public static boolean isOpenLoginConn() {
        SocketServer socketServer = socketConn;
        return (socketServer == null || socketServer.url == null || !socketConn.url.equals(getSocketLoginUrl())) ? false : true;
    }

    public static boolean openLoginServer() {
        String str = GAME_IP;
        if (!Tool.isNullText(GameStore.newGameIP)) {
            str = GameStore.newGameIP;
        }
        Tool.debug("MsgHandler.openLoginServer()，MsgHandler.GAME_IP=" + GAME_IP);
        return openConnect(MIDlet.PROTOCOL_HTTP + str + ":8079/A?", getSocketLoginUrl());
    }

    public static String getSocketLoginUrl() {
        String str = GAME_IP;
        if (!Tool.isNullText(GameStore.newGameIP)) {
            str = GameStore.newGameIP;
        }
        return "socket://" + str + LOGIN_PROT_SOCKET;
    }

    public static boolean openConnect(String str, String str2) {
        int i = connMode;
        boolean z = i == 2 && httpConn != null;
        boolean z2 = i == 1 && socketConn != null;
        if (z) {
            if (socketConn != null) {
                ChatMsg.addChatSystemMsg(GameText.STR_OPEN_CONNECT_SOCKET_ERROR);
            }
            closeSocketConnection();
            setHttpUrl(str);
            return true;
        }
        if (z2 && socketConn.url != null && str2 != null && socketConn.url.equals(str2) && !str2.equals(getSocketLoginUrl())) {
            if (httpConn != null) {
                ChatMsg.addChatSystemMsg(GameText.STR_OPEN_CONNECT_SOCKET_ERROR);
            }
            closeHttpConnection();
            return true;
        }
        ServerInfo serverInfoCreateConnectInfo = ServerInfo.createConnectInfo(str, str2);
        isRequestWaiting = true;
        loadingText = GameText.STR_OPEN_CONNECT_WAIT_LOAD;
        waitingStartTime = System.currentTimeMillis();
        closeHttpConnection();
        closeSocketConnection();
        serverInfoCreateConnectInfo.httpConnStartTime = System.currentTimeMillis() + ServerInfo.HTTP_START_TIME;
        if (z2) {
            serverInfoCreateConnectInfo.httpConnStartTime += ServerInfo.HTTP_START_TIME;
        }
        SocketServer socketServer = SocketServer.getSocketServer(serverInfoCreateConnectInfo.sockUrl);
        boolean z3 = false;
        while (true) {
            if ((socketServer.isConnectEnd() && socketServer.isNetOk()) || serverInfoCreateConnectInfo.connResult != 0) {
                break;
            }
            if (!z3 && !z2 && System.currentTimeMillis() >= serverInfoCreateConnectInfo.httpConnStartTime) {
                HttpThread.addOpenConnect(serverInfoCreateConnectInfo);
                z3 = true;
            }
            GameCanvas.instance.doRepaint();
            Tool.sleep(50L);
        }
        isRequestWaiting = false;
        loadingText = GameText.STR_PLEASE_WIAT;
        if (socketServer.isNetOk()) {
            closeHttpConnection();
            connMode = 1;
            socketServer.thread = null;
            socketConn = socketServer;
            return true;
        }
        if (serverInfoCreateConnectInfo.connResult == 1) {
            closeSocketConnection();
            socketServer.safeCloseThread();
            connMode = 2;
            HttpConnector.setConnSucess();
            setHttpUrl(serverInfoCreateConnectInfo.httpUrl);
            createHttpConnection();
            return true;
        }
        socketServer.safeCloseThread();
        return false;
    }

    public static void closeConnect() {
        closeHttpConnection();
        closeSocketConnection();
    }

    public static HttpRequest sendRequest(Message message) {
        cleanMsgTag();
        SocketServer socketServer = socketConn;
        if (socketServer != null) {
            if (message != null && !socketServer.sendMessage(message)) {
                UIHandler.toNetWorkError(5);
                return null;
            }
        } else if (httpConn != null) {
            HttpRequest httpSendURL = getHttpSendURL(HTTP_SERVER, message);
            httpConn.doSend(httpSendURL);
            return httpSendURL;
        }
        return null;
    }

    public static HttpRequest getHttpSendURL(String str, Message message) {
        String str2;
        byte b = (byte) (httpRequestSerial + 1);
        httpRequestSerial = b;
        if (b >= 10) {
            httpRequestSerial = (byte) 1;
        }
        String str3 = ((str + "S=" + GameWorld.sessionID) + "&T=" + timeStamp) + "&Q=" + ((int) httpRequestSerial);
        short type = message != null ? message.getType() : (short) -1;
        int playerID = GameWorld.getPlayerID();
        if (playerID <= 0) {
            str2 = (((((str3 + "&P=" + GameWorld.ukey) + "&L=5") + "&G=1000") + "&C=" + ((int) GameWorld.CP_ID)) + "&E=360080") + "&N=2";
        } else if (type == 2 || type == 10001) {
            str2 = str3 + "&P=" + GameWorld.ukey;
        } else {
            str2 = str3 + "&A=" + playerID;
            if (type == 3) {
                str2 = str2 + "&P=" + GameWorld.ukey;
            }
        }
        if (syncList.size() > 0) {
            str2 = str2 + "&M=0";
        }
        String syncMessageData = getSyncMessageData(message, true);
        if (syncMessageData != null) {
            str2 = str2 + "&D=" + syncMessageData;
        }
        return new HttpRequest(str2);
    }

    public static boolean waitForRequest(Message message) {
        return waitForRequest(message, 90, 90);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    public static boolean waitForRequest(Message message, int i, int i2) {
        if (message == null) {
            return false;
        }
        isRequestWaiting = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        waitingStartTime = jCurrentTimeMillis;
        long j = ((long) (i * 1000)) + jCurrentTimeMillis;
        long j2 = jCurrentTimeMillis + ((long) (i2 * 1000));
        HttpRequest httpRequestSendRequest = sendRequest(message);
        String str = loadingText;
        msgReceiveTag = MSG_RECEIVE_NONE;
        int i3 = 0;
        while (true) {
            if (httpConn == null) {
                if (System.currentTimeMillis() >= j) {
                    waitTimeOutCount = (byte) (waitTimeOutCount + 1);
                    WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_OPEN_CONNECT_TIME_OUT, ((int) waitTimeOutCount) + ""));
                    break;
                }
                SocketServer socketServer = socketConn;
                if (socketServer == null || !socketServer.isNetOk()) {
                    break;
                }
                if (isMessageInResult(message.getType(), true)) {
                    waitTimeOutCount = (byte) 0;
                    break;
                }
                byte b = msgReceiveTag;
                byte b2 = MSG_RECEIVE_NONE;
                if (b != b2) {
                    loadingText = GameText.STR_RECEIVE_DATA;
                    msgReceiveTag = b2;
                    waitingStartTime = System.currentTimeMillis();
                    i3 = 5;
                } else if (i3 > 0) {
                    i3--;
                } else {
                    loadingText = str;
                }
            } else {
                if (System.currentTimeMillis() >= j2) {
                    waitTimeOutCount = (byte) (waitTimeOutCount + 1);
                    WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_OPEN_CONNECT_TIME_OUT, ((int) waitTimeOutCount) + ""));
                    break;
                }
                if (!httpConn.isBusy()) {
                    waitTimeOutCount = (byte) 0;
                    break;
                }
                if (httpConn.isInResult(httpRequestSendRequest)) {
                    waitTimeOutCount = (byte) 0;
                    break;
                }
                byte b3 = msgReceiveTag;
                byte b4 = MSG_RECEIVE_NONE;
                if (b3 != b4) {
                    loadingText = GameText.STR_RECEIVE_DATA;
                    msgReceiveTag = b4;
                    waitingStartTime = System.currentTimeMillis();
                    i3 = 5;
                } else if (i3 > 0) {
                    i3--;
                } else {
                    loadingText = str;
                }
            }
            GameCanvas.instance.doRepaint();
            Tool.sleep(50L);
        }
        isRequestWaiting = false;
        loadingText = GameText.STR_PLEASE_WIAT;
        handleMessages();
        return !checkNetWaitTimeOut() && getSendMsgType() == message.getType();
    }

    public static void addMessage(Message message) {
        if (message == null) {
            return;
        }
        msgReceiveTag = MSG_RECEIVE_SOCKET;
        allMessages.addElement(message);
    }

    public static void handleMessages() {
        Message[] responses = null;
        if (socketConn != null) {
            synchronized (allMessages) {
                if (!allMessages.isEmpty()) {
                    int size = allMessages.size();
                    Message[] messageArr = new Message[size];
                    for (int i = 0; i < size; i++) {
                        messageArr[i] = (Message) allMessages.elementAt(i);
                    }
                    allMessages.removeAllElements();
                    responses = messageArr;
                }
            }
        } else {
            HttpConnector httpConnector = httpConn;
            if (httpConnector != null) {
                responses = httpConnector.getResponses();
            }
        }
        if (responses == null) {
            return;
        }
        for (Message message : responses) {
            handleMessage(message);
        }
    }

    private static final boolean isMessageInResult(short s, boolean z) {
        for (int i = 0; i < allMessages.size(); i++) {
            Message message = (Message) allMessages.elementAt(i);
            if (message != null) {
                short type = message.getType();
                if (type == s || type == 12504 || type == 14508 || type == 15039 || type == 14518 || type == 14525 || type == 14540 || type == 14547 || type == 12512 || type == 10503) {
                    return true;
                }
                if (z && type == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final void processNoHandlerMesssgae(Message message) {
        setMsgTag(message.getType(), message);
    }

    private static final void processMessage(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0339 A[Catch: Exception -> 0x03ec, TryCatch #0 {Exception -> 0x03ec, blocks: (B:5:0x0009, B:16:0x0032, B:17:0x0035, B:18:0x0038, B:19:0x003b, B:20:0x003e, B:21:0x0041, B:22:0x0044, B:23:0x0047, B:24:0x004a, B:25:0x005f, B:26:0x0064, B:27:0x0069, B:28:0x006e, B:29:0x0073, B:30:0x0078, B:31:0x007d, B:32:0x0082, B:33:0x0087, B:34:0x008c, B:35:0x0091, B:36:0x0096, B:37:0x009b, B:38:0x00a0, B:39:0x00a5, B:40:0x00aa, B:41:0x00af, B:42:0x00b4, B:43:0x00b9, B:44:0x00be, B:45:0x00c3, B:46:0x00c8, B:47:0x00cd, B:48:0x00d2, B:49:0x00d7, B:50:0x00dc, B:51:0x00e1, B:52:0x00e6, B:53:0x00eb, B:54:0x00f0, B:55:0x00f5, B:56:0x00fa, B:57:0x00ff, B:58:0x0104, B:59:0x0109, B:60:0x010e, B:61:0x0113, B:62:0x0118, B:63:0x011d, B:64:0x0122, B:65:0x0127, B:66:0x012c, B:67:0x0131, B:68:0x0136, B:69:0x013b, B:70:0x0140, B:71:0x0145, B:72:0x014a, B:73:0x014f, B:74:0x0154, B:75:0x0159, B:76:0x015e, B:77:0x0163, B:78:0x0168, B:79:0x016d, B:80:0x0172, B:81:0x0177, B:82:0x017c, B:83:0x0181, B:84:0x0186, B:85:0x018b, B:86:0x0190, B:87:0x0195, B:88:0x019a, B:89:0x019f, B:90:0x01a4, B:91:0x01a9, B:92:0x01ae, B:93:0x01b3, B:94:0x01b8, B:95:0x01bd, B:96:0x01c2, B:97:0x01c7, B:98:0x01cc, B:99:0x01d1, B:100:0x01d6, B:101:0x01db, B:102:0x01e0, B:103:0x01e5, B:104:0x01ea, B:105:0x01ef, B:106:0x01f4, B:107:0x01f9, B:108:0x01fe, B:109:0x0203, B:110:0x0208, B:111:0x020d, B:112:0x0212, B:113:0x0217, B:114:0x021c, B:115:0x0221, B:116:0x0226, B:117:0x022b, B:118:0x0230, B:119:0x0235, B:120:0x023a, B:121:0x023f, B:122:0x0244, B:123:0x0249, B:124:0x024e, B:125:0x0253, B:126:0x0258, B:127:0x025d, B:128:0x0262, B:129:0x0267, B:130:0x026c, B:131:0x0271, B:132:0x0276, B:133:0x027b, B:134:0x0280, B:135:0x0285, B:136:0x028a, B:137:0x028f, B:138:0x0294, B:139:0x0299, B:140:0x029e, B:141:0x02a3, B:142:0x02a8, B:143:0x02ad, B:144:0x02b2, B:145:0x02b7, B:146:0x02bc, B:147:0x02c1, B:148:0x02c6, B:149:0x02cb, B:150:0x02d0, B:151:0x02d5, B:152:0x02da, B:153:0x02df, B:154:0x02e4, B:155:0x02e9, B:156:0x02ee, B:157:0x02f3, B:158:0x02f8, B:159:0x02fd, B:160:0x0302, B:161:0x0307, B:162:0x030c, B:163:0x0311, B:164:0x0316, B:165:0x031b, B:166:0x0320, B:167:0x0325, B:168:0x032a, B:169:0x032f, B:170:0x0334, B:171:0x0339, B:172:0x033e, B:173:0x0343, B:174:0x0348, B:175:0x034d, B:176:0x0352, B:177:0x0357, B:178:0x035c, B:179:0x0361, B:180:0x0366, B:181:0x036b, B:182:0x0374, B:183:0x0379, B:184:0x037e, B:185:0x0383, B:186:0x0388, B:187:0x038d, B:188:0x0392, B:189:0x0397, B:190:0x039c, B:191:0x03a0, B:192:0x03a4, B:193:0x03a8, B:194:0x03ac, B:195:0x03b0, B:196:0x03b4, B:197:0x03b8, B:198:0x03bc, B:199:0x03c0, B:200:0x03c4, B:201:0x03c8, B:202:0x03cc, B:203:0x03d0, B:204:0x03d4, B:205:0x03d8, B:206:0x03dc, B:207:0x03e0, B:208:0x03e4, B:209:0x03e8), top: B:214:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03d0 A[Catch: Exception -> 0x03ec, FALL_THROUGH, TryCatch #0 {Exception -> 0x03ec, blocks: (B:5:0x0009, B:16:0x0032, B:17:0x0035, B:18:0x0038, B:19:0x003b, B:20:0x003e, B:21:0x0041, B:22:0x0044, B:23:0x0047, B:24:0x004a, B:25:0x005f, B:26:0x0064, B:27:0x0069, B:28:0x006e, B:29:0x0073, B:30:0x0078, B:31:0x007d, B:32:0x0082, B:33:0x0087, B:34:0x008c, B:35:0x0091, B:36:0x0096, B:37:0x009b, B:38:0x00a0, B:39:0x00a5, B:40:0x00aa, B:41:0x00af, B:42:0x00b4, B:43:0x00b9, B:44:0x00be, B:45:0x00c3, B:46:0x00c8, B:47:0x00cd, B:48:0x00d2, B:49:0x00d7, B:50:0x00dc, B:51:0x00e1, B:52:0x00e6, B:53:0x00eb, B:54:0x00f0, B:55:0x00f5, B:56:0x00fa, B:57:0x00ff, B:58:0x0104, B:59:0x0109, B:60:0x010e, B:61:0x0113, B:62:0x0118, B:63:0x011d, B:64:0x0122, B:65:0x0127, B:66:0x012c, B:67:0x0131, B:68:0x0136, B:69:0x013b, B:70:0x0140, B:71:0x0145, B:72:0x014a, B:73:0x014f, B:74:0x0154, B:75:0x0159, B:76:0x015e, B:77:0x0163, B:78:0x0168, B:79:0x016d, B:80:0x0172, B:81:0x0177, B:82:0x017c, B:83:0x0181, B:84:0x0186, B:85:0x018b, B:86:0x0190, B:87:0x0195, B:88:0x019a, B:89:0x019f, B:90:0x01a4, B:91:0x01a9, B:92:0x01ae, B:93:0x01b3, B:94:0x01b8, B:95:0x01bd, B:96:0x01c2, B:97:0x01c7, B:98:0x01cc, B:99:0x01d1, B:100:0x01d6, B:101:0x01db, B:102:0x01e0, B:103:0x01e5, B:104:0x01ea, B:105:0x01ef, B:106:0x01f4, B:107:0x01f9, B:108:0x01fe, B:109:0x0203, B:110:0x0208, B:111:0x020d, B:112:0x0212, B:113:0x0217, B:114:0x021c, B:115:0x0221, B:116:0x0226, B:117:0x022b, B:118:0x0230, B:119:0x0235, B:120:0x023a, B:121:0x023f, B:122:0x0244, B:123:0x0249, B:124:0x024e, B:125:0x0253, B:126:0x0258, B:127:0x025d, B:128:0x0262, B:129:0x0267, B:130:0x026c, B:131:0x0271, B:132:0x0276, B:133:0x027b, B:134:0x0280, B:135:0x0285, B:136:0x028a, B:137:0x028f, B:138:0x0294, B:139:0x0299, B:140:0x029e, B:141:0x02a3, B:142:0x02a8, B:143:0x02ad, B:144:0x02b2, B:145:0x02b7, B:146:0x02bc, B:147:0x02c1, B:148:0x02c6, B:149:0x02cb, B:150:0x02d0, B:151:0x02d5, B:152:0x02da, B:153:0x02df, B:154:0x02e4, B:155:0x02e9, B:156:0x02ee, B:157:0x02f3, B:158:0x02f8, B:159:0x02fd, B:160:0x0302, B:161:0x0307, B:162:0x030c, B:163:0x0311, B:164:0x0316, B:165:0x031b, B:166:0x0320, B:167:0x0325, B:168:0x032a, B:169:0x032f, B:170:0x0334, B:171:0x0339, B:172:0x033e, B:173:0x0343, B:174:0x0348, B:175:0x034d, B:176:0x0352, B:177:0x0357, B:178:0x035c, B:179:0x0361, B:180:0x0366, B:181:0x036b, B:182:0x0374, B:183:0x0379, B:184:0x037e, B:185:0x0383, B:186:0x0388, B:187:0x038d, B:188:0x0392, B:189:0x0397, B:190:0x039c, B:191:0x03a0, B:192:0x03a4, B:193:0x03a8, B:194:0x03ac, B:195:0x03b0, B:196:0x03b4, B:197:0x03b8, B:198:0x03bc, B:199:0x03c0, B:200:0x03c4, B:201:0x03c8, B:202:0x03cc, B:203:0x03d0, B:204:0x03d4, B:205:0x03d8, B:206:0x03dc, B:207:0x03e0, B:208:0x03e4, B:209:0x03e8), top: B:214:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03d8 A[Catch: Exception -> 0x03ec, TryCatch #0 {Exception -> 0x03ec, blocks: (B:5:0x0009, B:16:0x0032, B:17:0x0035, B:18:0x0038, B:19:0x003b, B:20:0x003e, B:21:0x0041, B:22:0x0044, B:23:0x0047, B:24:0x004a, B:25:0x005f, B:26:0x0064, B:27:0x0069, B:28:0x006e, B:29:0x0073, B:30:0x0078, B:31:0x007d, B:32:0x0082, B:33:0x0087, B:34:0x008c, B:35:0x0091, B:36:0x0096, B:37:0x009b, B:38:0x00a0, B:39:0x00a5, B:40:0x00aa, B:41:0x00af, B:42:0x00b4, B:43:0x00b9, B:44:0x00be, B:45:0x00c3, B:46:0x00c8, B:47:0x00cd, B:48:0x00d2, B:49:0x00d7, B:50:0x00dc, B:51:0x00e1, B:52:0x00e6, B:53:0x00eb, B:54:0x00f0, B:55:0x00f5, B:56:0x00fa, B:57:0x00ff, B:58:0x0104, B:59:0x0109, B:60:0x010e, B:61:0x0113, B:62:0x0118, B:63:0x011d, B:64:0x0122, B:65:0x0127, B:66:0x012c, B:67:0x0131, B:68:0x0136, B:69:0x013b, B:70:0x0140, B:71:0x0145, B:72:0x014a, B:73:0x014f, B:74:0x0154, B:75:0x0159, B:76:0x015e, B:77:0x0163, B:78:0x0168, B:79:0x016d, B:80:0x0172, B:81:0x0177, B:82:0x017c, B:83:0x0181, B:84:0x0186, B:85:0x018b, B:86:0x0190, B:87:0x0195, B:88:0x019a, B:89:0x019f, B:90:0x01a4, B:91:0x01a9, B:92:0x01ae, B:93:0x01b3, B:94:0x01b8, B:95:0x01bd, B:96:0x01c2, B:97:0x01c7, B:98:0x01cc, B:99:0x01d1, B:100:0x01d6, B:101:0x01db, B:102:0x01e0, B:103:0x01e5, B:104:0x01ea, B:105:0x01ef, B:106:0x01f4, B:107:0x01f9, B:108:0x01fe, B:109:0x0203, B:110:0x0208, B:111:0x020d, B:112:0x0212, B:113:0x0217, B:114:0x021c, B:115:0x0221, B:116:0x0226, B:117:0x022b, B:118:0x0230, B:119:0x0235, B:120:0x023a, B:121:0x023f, B:122:0x0244, B:123:0x0249, B:124:0x024e, B:125:0x0253, B:126:0x0258, B:127:0x025d, B:128:0x0262, B:129:0x0267, B:130:0x026c, B:131:0x0271, B:132:0x0276, B:133:0x027b, B:134:0x0280, B:135:0x0285, B:136:0x028a, B:137:0x028f, B:138:0x0294, B:139:0x0299, B:140:0x029e, B:141:0x02a3, B:142:0x02a8, B:143:0x02ad, B:144:0x02b2, B:145:0x02b7, B:146:0x02bc, B:147:0x02c1, B:148:0x02c6, B:149:0x02cb, B:150:0x02d0, B:151:0x02d5, B:152:0x02da, B:153:0x02df, B:154:0x02e4, B:155:0x02e9, B:156:0x02ee, B:157:0x02f3, B:158:0x02f8, B:159:0x02fd, B:160:0x0302, B:161:0x0307, B:162:0x030c, B:163:0x0311, B:164:0x0316, B:165:0x031b, B:166:0x0320, B:167:0x0325, B:168:0x032a, B:169:0x032f, B:170:0x0334, B:171:0x0339, B:172:0x033e, B:173:0x0343, B:174:0x0348, B:175:0x034d, B:176:0x0352, B:177:0x0357, B:178:0x035c, B:179:0x0361, B:180:0x0366, B:181:0x036b, B:182:0x0374, B:183:0x0379, B:184:0x037e, B:185:0x0383, B:186:0x0388, B:187:0x038d, B:188:0x0392, B:189:0x0397, B:190:0x039c, B:191:0x03a0, B:192:0x03a4, B:193:0x03a8, B:194:0x03ac, B:195:0x03b0, B:196:0x03b4, B:197:0x03b8, B:198:0x03bc, B:199:0x03c0, B:200:0x03c4, B:201:0x03c8, B:202:0x03cc, B:203:0x03d0, B:204:0x03d4, B:205:0x03d8, B:206:0x03dc, B:207:0x03e0, B:208:0x03e4, B:209:0x03e8), top: B:214:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03dc A[ADDED_TO_REGION, Catch: Exception -> 0x03ec, FALL_THROUGH, REMOVE, TryCatch #0 {Exception -> 0x03ec, blocks: (B:5:0x0009, B:16:0x0032, B:17:0x0035, B:18:0x0038, B:19:0x003b, B:20:0x003e, B:21:0x0041, B:22:0x0044, B:23:0x0047, B:24:0x004a, B:25:0x005f, B:26:0x0064, B:27:0x0069, B:28:0x006e, B:29:0x0073, B:30:0x0078, B:31:0x007d, B:32:0x0082, B:33:0x0087, B:34:0x008c, B:35:0x0091, B:36:0x0096, B:37:0x009b, B:38:0x00a0, B:39:0x00a5, B:40:0x00aa, B:41:0x00af, B:42:0x00b4, B:43:0x00b9, B:44:0x00be, B:45:0x00c3, B:46:0x00c8, B:47:0x00cd, B:48:0x00d2, B:49:0x00d7, B:50:0x00dc, B:51:0x00e1, B:52:0x00e6, B:53:0x00eb, B:54:0x00f0, B:55:0x00f5, B:56:0x00fa, B:57:0x00ff, B:58:0x0104, B:59:0x0109, B:60:0x010e, B:61:0x0113, B:62:0x0118, B:63:0x011d, B:64:0x0122, B:65:0x0127, B:66:0x012c, B:67:0x0131, B:68:0x0136, B:69:0x013b, B:70:0x0140, B:71:0x0145, B:72:0x014a, B:73:0x014f, B:74:0x0154, B:75:0x0159, B:76:0x015e, B:77:0x0163, B:78:0x0168, B:79:0x016d, B:80:0x0172, B:81:0x0177, B:82:0x017c, B:83:0x0181, B:84:0x0186, B:85:0x018b, B:86:0x0190, B:87:0x0195, B:88:0x019a, B:89:0x019f, B:90:0x01a4, B:91:0x01a9, B:92:0x01ae, B:93:0x01b3, B:94:0x01b8, B:95:0x01bd, B:96:0x01c2, B:97:0x01c7, B:98:0x01cc, B:99:0x01d1, B:100:0x01d6, B:101:0x01db, B:102:0x01e0, B:103:0x01e5, B:104:0x01ea, B:105:0x01ef, B:106:0x01f4, B:107:0x01f9, B:108:0x01fe, B:109:0x0203, B:110:0x0208, B:111:0x020d, B:112:0x0212, B:113:0x0217, B:114:0x021c, B:115:0x0221, B:116:0x0226, B:117:0x022b, B:118:0x0230, B:119:0x0235, B:120:0x023a, B:121:0x023f, B:122:0x0244, B:123:0x0249, B:124:0x024e, B:125:0x0253, B:126:0x0258, B:127:0x025d, B:128:0x0262, B:129:0x0267, B:130:0x026c, B:131:0x0271, B:132:0x0276, B:133:0x027b, B:134:0x0280, B:135:0x0285, B:136:0x028a, B:137:0x028f, B:138:0x0294, B:139:0x0299, B:140:0x029e, B:141:0x02a3, B:142:0x02a8, B:143:0x02ad, B:144:0x02b2, B:145:0x02b7, B:146:0x02bc, B:147:0x02c1, B:148:0x02c6, B:149:0x02cb, B:150:0x02d0, B:151:0x02d5, B:152:0x02da, B:153:0x02df, B:154:0x02e4, B:155:0x02e9, B:156:0x02ee, B:157:0x02f3, B:158:0x02f8, B:159:0x02fd, B:160:0x0302, B:161:0x0307, B:162:0x030c, B:163:0x0311, B:164:0x0316, B:165:0x031b, B:166:0x0320, B:167:0x0325, B:168:0x032a, B:169:0x032f, B:170:0x0334, B:171:0x0339, B:172:0x033e, B:173:0x0343, B:174:0x0348, B:175:0x034d, B:176:0x0352, B:177:0x0357, B:178:0x035c, B:179:0x0361, B:180:0x0366, B:181:0x036b, B:182:0x0374, B:183:0x0379, B:184:0x037e, B:185:0x0383, B:186:0x0388, B:187:0x038d, B:188:0x0392, B:189:0x0397, B:190:0x039c, B:191:0x03a0, B:192:0x03a4, B:193:0x03a8, B:194:0x03ac, B:195:0x03b0, B:196:0x03b4, B:197:0x03b8, B:198:0x03bc, B:199:0x03c0, B:200:0x03c4, B:201:0x03c8, B:202:0x03cc, B:203:0x03d0, B:204:0x03d4, B:205:0x03d8, B:206:0x03dc, B:207:0x03e0, B:208:0x03e4, B:209:0x03e8), top: B:214:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0136 A[Catch: Exception -> 0x03ec, TryCatch #0 {Exception -> 0x03ec, blocks: (B:5:0x0009, B:16:0x0032, B:17:0x0035, B:18:0x0038, B:19:0x003b, B:20:0x003e, B:21:0x0041, B:22:0x0044, B:23:0x0047, B:24:0x004a, B:25:0x005f, B:26:0x0064, B:27:0x0069, B:28:0x006e, B:29:0x0073, B:30:0x0078, B:31:0x007d, B:32:0x0082, B:33:0x0087, B:34:0x008c, B:35:0x0091, B:36:0x0096, B:37:0x009b, B:38:0x00a0, B:39:0x00a5, B:40:0x00aa, B:41:0x00af, B:42:0x00b4, B:43:0x00b9, B:44:0x00be, B:45:0x00c3, B:46:0x00c8, B:47:0x00cd, B:48:0x00d2, B:49:0x00d7, B:50:0x00dc, B:51:0x00e1, B:52:0x00e6, B:53:0x00eb, B:54:0x00f0, B:55:0x00f5, B:56:0x00fa, B:57:0x00ff, B:58:0x0104, B:59:0x0109, B:60:0x010e, B:61:0x0113, B:62:0x0118, B:63:0x011d, B:64:0x0122, B:65:0x0127, B:66:0x012c, B:67:0x0131, B:68:0x0136, B:69:0x013b, B:70:0x0140, B:71:0x0145, B:72:0x014a, B:73:0x014f, B:74:0x0154, B:75:0x0159, B:76:0x015e, B:77:0x0163, B:78:0x0168, B:79:0x016d, B:80:0x0172, B:81:0x0177, B:82:0x017c, B:83:0x0181, B:84:0x0186, B:85:0x018b, B:86:0x0190, B:87:0x0195, B:88:0x019a, B:89:0x019f, B:90:0x01a4, B:91:0x01a9, B:92:0x01ae, B:93:0x01b3, B:94:0x01b8, B:95:0x01bd, B:96:0x01c2, B:97:0x01c7, B:98:0x01cc, B:99:0x01d1, B:100:0x01d6, B:101:0x01db, B:102:0x01e0, B:103:0x01e5, B:104:0x01ea, B:105:0x01ef, B:106:0x01f4, B:107:0x01f9, B:108:0x01fe, B:109:0x0203, B:110:0x0208, B:111:0x020d, B:112:0x0212, B:113:0x0217, B:114:0x021c, B:115:0x0221, B:116:0x0226, B:117:0x022b, B:118:0x0230, B:119:0x0235, B:120:0x023a, B:121:0x023f, B:122:0x0244, B:123:0x0249, B:124:0x024e, B:125:0x0253, B:126:0x0258, B:127:0x025d, B:128:0x0262, B:129:0x0267, B:130:0x026c, B:131:0x0271, B:132:0x0276, B:133:0x027b, B:134:0x0280, B:135:0x0285, B:136:0x028a, B:137:0x028f, B:138:0x0294, B:139:0x0299, B:140:0x029e, B:141:0x02a3, B:142:0x02a8, B:143:0x02ad, B:144:0x02b2, B:145:0x02b7, B:146:0x02bc, B:147:0x02c1, B:148:0x02c6, B:149:0x02cb, B:150:0x02d0, B:151:0x02d5, B:152:0x02da, B:153:0x02df, B:154:0x02e4, B:155:0x02e9, B:156:0x02ee, B:157:0x02f3, B:158:0x02f8, B:159:0x02fd, B:160:0x0302, B:161:0x0307, B:162:0x030c, B:163:0x0311, B:164:0x0316, B:165:0x031b, B:166:0x0320, B:167:0x0325, B:168:0x032a, B:169:0x032f, B:170:0x0334, B:171:0x0339, B:172:0x033e, B:173:0x0343, B:174:0x0348, B:175:0x034d, B:176:0x0352, B:177:0x0357, B:178:0x035c, B:179:0x0361, B:180:0x0366, B:181:0x036b, B:182:0x0374, B:183:0x0379, B:184:0x037e, B:185:0x0383, B:186:0x0388, B:187:0x038d, B:188:0x0392, B:189:0x0397, B:190:0x039c, B:191:0x03a0, B:192:0x03a4, B:193:0x03a8, B:194:0x03ac, B:195:0x03b0, B:196:0x03b4, B:197:0x03b8, B:198:0x03bc, B:199:0x03c0, B:200:0x03c4, B:201:0x03c8, B:202:0x03cc, B:203:0x03d0, B:204:0x03d4, B:205:0x03d8, B:206:0x03dc, B:207:0x03e0, B:208:0x03e4, B:209:0x03e8), top: B:214:0x0009 }] */
    private static final void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        try {
            Tool.debug("从服务器接到了消息 - " + ((int) message.getType()));
            short type = message.getType();
            if (type == 1) {
                processFirstGameServerMsg(message);
            } else if (type == 2) {
                processPlayerEnterMsg(message);
            } else if (type == 3) {
                processPlayerLogoutMsg(message);
            } else if (type == 11033 || type == 11034) {
                processMessage(message);
            } else {
                switch (type) {
                    case 5:
                        processGameServerErrorNotify(message);
                        break;
                    case 5015:
                    case 5017:
                    case 11028:
                    case UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW /* 11038 */:
                    case UIHandler.EVENT_ALL_SKILL_AUTO_INITIATIVE /* 11039 */:
                    case UIHandler.EVENT_ALL_PHOTO_TOP_NUM /* 11042 */:
                    case UIHandler.EVENT_ALL_PHOTO_STEP_NUM /* 11043 */:
                    case 11050:
                    case 11053:
                    case 11055:
                    case 11062:
                    case 11063:
                    case 11064:
                    case 11065:
                    case 11067:
                    case 11071:
                    case 11073:
                    case 11077:
                    case UIHandler.EVENT_ALL_MAIL_REPLY /* 11080 */:
                    case UIHandler.EVENT_ALL_MAIL_PICK /* 11083 */:
                    case UIHandler.EVENT_ALL_ITEM_BIND /* 11097 */:
                    case UIHandler.EVENT_ALL_ITEM_SCENE /* 11106 */:
                    case UIHandler.EVENT_ALL_ITEM_UP_SHOP /* 11107 */:
                    case UIHandler.EVENT_ALL_ITEM_CHANGE_PRICE /* 11109 */:
                    case UIHandler.EVENT_ALL_ITEM_PUT_STORAGE /* 11111 */:
                    case UIHandler.EVENT_ALL_ITEM_PUT_COUNTRY_STORE /* 11113 */:
                    case UIHandler.EVENT_ALL_GOOD_BUY /* 11120 */:
                    case UIHandler.EVENT_ALL_GOOD_PUBLISH_ORDER /* 11121 */:
                    case UIHandler.EVENT_ALL_GOOD_AUTO_SUPPLY_ORDER /* 11125 */:
                    case 11126:
                    case UIHandler.EVENT_ALL_MER_PET_CHANGE_NAME /* 11130 */:
                    case 11146:
                    case 11147:
                    case 11148:
                    case 11149:
                    case UIHandler.EVENT_ALL_BAG_OPERATE_MAIL_ITEM /* 11150 */:
                    case UIHandler.EVENT_ALL_BAG_OPERATE_GOOD_ITEM /* 11151 */:
                    case 11160:
                    case UIHandler.EVENT_ALL_MENU_COUNTRY_ADJUST_JOB /* 11161 */:
                    case 11168:
                    case 11169:
                    case UIHandler.EVENT_ALL_PLAYERCARD_TITLE /* 11170 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_SPRITE /* 11506 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_EXP /* 11508 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_ICON2 /* 11509 */:
                    case UIDefine.EVENT_ALL_MENU_QQGAME_PRIVILEGE /* 11519 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_TITLE_RESULT /* 11520 */:
                    case 11521:
                    case 11524:
                    case 11527:
                    case 11528:
                    case UIDefine.EVENT_COUNTRYBOSS_IROM /* 12005 */:
                    case 12026:
                    case 12032:
                    case 12033:
                    case 12034:
                    case 12035:
                    case 12036:
                    case 12037:
                    case 12039:
                    case 12040:
                    case 12041:
                    case 12042:
                    case 12044:
                    case 12052:
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_DETAIL /* 12510 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_LEVEL2 /* 12511 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_PANEL /* 12513 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_NAME /* 12514 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_JOB /* 12517 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_DESC /* 12518 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_COUNT /* 12519 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_LEVEL2 /* 12520 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_BACKGROUND /* 12521 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_PANEL /* 12522 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_COMMENT /* 12523 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_DETAIL /* 12524 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_SELECT /* 12525 */:
                    case 12527:
                    case 12528:
                    case 12529:
                    case 12530:
                    case 12532:
                    case UIHandler.EVENT_COUNTRYWAR_BUILD_WINDOW /* 13001 */:
                    case 13533:
                    case 13537:
                    case 13548:
                    case 13551:
                    case 13552:
                    case 13559:
                    case UIHandler.EVENT_WARTOP_TAB_WINDOW /* 14001 */:
                    case UIHandler.EVENT_WARTOP_TAB_PLAYER /* 14002 */:
                    case 14012:
                    case 14013:
                    case 14015:
                    case 14019:
                    case 14534:
                    case 14551:
                    case 14553:
                    case 14554:
                    case 14556:
                    case 14557:
                    case 14558:
                    case 14559:
                    case 14562:
                    case 14563:
                    case 14565:
                    case 14566:
                    case 14567:
                    case 14568:
                    case 14569:
                    case 14570:
                    case 14571:
                    case 14572:
                    case 14573:
                    case 14574:
                    case 14576:
                    case 14577:
                    case 14578:
                    case 14582:
                    case 14583:
                    case 14586:
                    case 15009:
                    case 15012:
                    case 15016:
                    case 15031:
                    case 15038:
                    case 15505:
                    case 15514:
                    case 15515:
                    case 15516:
                    case 15517:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM7 /* 16008 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM8 /* 16009 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM9 /* 16010 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM10 /* 16011 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM11 /* 16012 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM12 /* 16013 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM13 /* 16014 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM14 /* 16015 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM15 /* 16016 */:
                    case UIDefine.EVENT_MILESTONE_FRAME /* 17001 */:
                    case 17002:
                    case UIDefine.EVENT_NEWARENA_RANK_FRAME /* 17501 */:
                    case UIDefine.EVENT_NEWARENA_RANK_WINDOW /* 17502 */:
                    case UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB /* 17503 */:
                    case UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB_MSG /* 17504 */:
                    case UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB_MSG2 /* 17505 */:
                    case UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB_RANK /* 17506 */:
                    case UIDefine.EVENT_NEWARENA_RANK_MYRANK /* 17507 */:
                    case UIDefine.EVENT_NEWARENA_RANK_REWARD /* 17508 */:
                    case UIDefine.EVENT_NEWARENA_RANK_STATUS /* 17509 */:
                        processNoHandlerMesssgae(message);
                        break;
                    case 10014:
                    case 11029:
                    case 11030:
                    case 11031:
                    case 11059:
                    case 11066:
                    case 11068:
                    case 11069:
                    case 11072:
                    case UIHandler.EVENT_ALL_MAIL_REFUSE /* 11081 */:
                    case UIHandler.EVENT_ALL_GOOD_ORDER_LIST /* 11090 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_MONEY2 /* 11510 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_ICON3 /* 11511 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_MONEY3 /* 11512 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_ITEM_BACKGROUND /* 11513 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_LINE /* 11514 */:
                    case 11515:
                    case UIDefine.EVENT_ALL_ITEM_USE_BY_ONE_KEY /* 11516 */:
                    case UIDefine.EVENT_ALL_ITEM_COMBIN_DO_USE_BY_ONE_KEY /* 11517 */:
                    case UIDefine.EVENT_ALL_ITEM_SELL_BY_ONE_KEY /* 11518 */:
                    case 12017:
                    case 12018:
                    case 12019:
                    case 12024:
                    case 12025:
                    case 12029:
                    case 12030:
                    case 12050:
                    case 12051:
                    case 12053:
                    case 12054:
                    case 12055:
                    case 12056:
                    case 12057:
                    case 13534:
                    case 13535:
                    case 13536:
                    case 13544:
                    case 13545:
                    case 13546:
                    case 13547:
                    case UIHandler.EVENT_WARTOP_LIST_WINDOW /* 14007 */:
                    case UIHandler.EVENT_WARTOP_LIB /* 14008 */:
                    case UIHandler.EVENT_WARTOP_LIB_NAME /* 14009 */:
                    case UIHandler.EVENT_WARTOP_LIB_INFO /* 14010 */:
                    case 14016:
                    case 14017:
                    case 14018:
                    case 15018:
                    case 15019:
                    case 15023:
                    case 15024:
                    case 15025:
                    case 15026:
                    case 15028:
                    case 15029:
                    case 15030:
                    case 15032:
                    case 15033:
                    case 15036:
                    case 15037:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM5 /* 16006 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM6 /* 16007 */:
                    case 16018:
                        processMessage(message);
                        break;
                    case 10527:
                        GameWorld.doAutoMove(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_PK /* 11003 */:
                        processAttributeAddMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_INVITE_COUNTRY /* 11004 */:
                        processAttributeUpdateMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_SEE_CITY /* 11005 */:
                        processModeChangeMessage(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_SEND_MAIL /* 11006 */:
                        processSettingChangeMessage(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_SEE_SHOP /* 11007 */:
                        processMailListMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_INVITE_TEAM /* 11008 */:
                        processMailDetailMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_JOIN_TEAM /* 11009 */:
                        processMailSendMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_SEE_INFO /* 11010 */:
                        processMailSendGMMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_DEL_RELATION /* 11011 */:
                        processMailAttachMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_DEL_TEAM /* 11012 */:
                        processMailBackMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_LEAVE_TEAM /* 11013 */:
                        processMailDeleteMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_KICK_TEAMER /* 11014 */:
                        processMailNotifyMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_CHANGE_LEADER /* 11015 */:
                    case UIHandler.EVENT_ALL_ENTER_COUNTRY /* 11016 */:
                    case UIHandler.EVENT_ALL_APPLY_COUNTRY /* 11017 */:
                    case UIHandler.EVENT_ALL_LEAVE_COUNTRY /* 11018 */:
                    case UIHandler.EVENT_ALL_SKILL_VIEW /* 11019 */:
                    case UIHandler.EVENT_ALL_SKILL_LEARN /* 11021 */:
                    case UIHandler.EVENT_ALL_SKILL_AUTO_SET /* 11022 */:
                        processPhotoHandler(message);
                        break;
                    case UIHandler.EVENT_ALL_SKILL_DROP /* 11020 */:
                        processGetAlbumsListMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_TASK_ACCEPT /* 11023 */:
                        processAchieveGetInfo(message);
                        break;
                    case UIHandler.EVENT_ALL_TASK_PATH /* 11024 */:
                        processAchieveList(message);
                        break;
                    case UIHandler.EVENT_ALL_TASK_DEL /* 11025 */:
                        processAchieveGainReward(message);
                        break;
                    case 11026:
                        processAchieveTitleList(message);
                        break;
                    case 11027:
                        processAchieveUseTitle(message);
                        break;
                    case UIHandler.EVENT_ALL_CARD_MAKE /* 11037 */:
                        processAttributeUpdateMsg2(message);
                        break;
                    case 11040:
                    case UIDefine.EVENT_ALL_GET_LUACKMONEY /* 11041 */:
                    case UIHandler.EVENT_ALL_PHOTO_LOVE_NUM /* 11044 */:
                    case UIHandler.EVENT_ALL_PHOTO_MORE_SAY_NUM /* 11045 */:
                    case 11048:
                    case 11049:
                    case 11051:
                    case 11052:
                    case 11054:
                    case 11056:
                    case 11057:
                    case 11060:
                    case 11078:
                    case UIHandler.EVENT_ALL_PLAYERCARD_BACKGROUND /* 11171 */:
                    case UIHandler.EVENT_ALL_PLAYERCARD_STYLE /* 11172 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB /* 11502 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_TITLE /* 11503 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_ITEM_NAME /* 11505 */:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_ITEM /* 11507 */:
                    case 12020:
                    case 12022:
                    case 13538:
                    case 13539:
                    case 13540:
                    case 14520:
                    case 14522:
                    case 14524:
                    case 14528:
                    case 14531:
                    case 14532:
                    case 14533:
                    case 14543:
                    case 14544:
                    case 14546:
                    case 15042:
                    case 15047:
                    case 15048:
                    case 15049:
                    case 15050:
                    case 15051:
                    case 15052:
                    case 15053:
                    case 15054:
                    case 15056:
                    case 15057:
                    case 15058:
                    case 15059:
                    case 15060:
                    case 15061:
                    case 15062:
                    case 15065:
                    case 15067:
                    case 15068:
                    case 15069:
                    case 15070:
                        processMessage(message);
                        break;
                    case 11047:
                    case 13541:
                    case 13542:
                    case 13543:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM3 /* 16004 */:
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM4 /* 16005 */:
                        setMsgTag(message.getType(), message);
                        break;
                    case 11058:
                        processVipChangeMessage(message);
                        break;
                    case 11075:
                        processLoginRewardMsg(message);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_DOWN_SHOP /* 11108 */:
                        OnLineReWard.doPushOnLineReWardInfo(message);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_UN_COMPARE /* 11110 */:
                    case UIHandler.EVENT_ALL_ITEM_GET_STORAGE /* 11112 */:
                        ChatUp.doChatUpRefresh(message);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_GET_COUNTRY_STORE /* 11114 */:
                        GuideManager.doGuidePush(message);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_DEL_COUNTRY_STORE /* 11115 */:
                        LoginLotteryDraw.doPushIsOpen(message);
                        break;
                    case UIHandler.EVENT_ALL_ITEM_REFURSE /* 11116 */:
                        GameWorld.doGetIsOpen(message);
                        break;
                    case UIHandler.EVENT_ALL_CITY_GET_MONEY /* 11142 */:
                        PlayerTurnMonster.doChangeTurnMonsterPush(message);
                        break;
                    case UIHandler.EVENT_ALL_MENU_COUNTRY_PUBLISH_TASK /* 11163 */:
                        processRelationTutorList(message);
                        break;
                    case 11166:
                    case 11167:
                    case UIHandler.EVENT_PAY_ACHIEVE_LIB_ACHIEVE /* 11504 */:
                    case 11529:
                    case 12021:
                    case 14527:
                    case 14536:
                    case 14537:
                    case 14538:
                    case 14539:
                    case 14541:
                    case 14549:
                    case 14550:
                    case 15041:
                    case 15044:
                    case 15045:
                    case 15046:
                    case 15055:
                    case 15063:
                    case 15064:
                    case 15066:
                    case 15071:
                    case 15072:
                    case 15073:
                    case 15074:
                    case 15075:
                    case 15076:
                        processNoHandlerMesssgae(message);
                        break;
                    case UIHandler.EVENT_PAY_ACHIEVE_WINDOW /* 11501 */:
                        processGetSuitInfoMsg(message);
                        break;
                    case 11522:
                        processPlayerEnchantShopStartMsg(message);
                        break;
                    case 11523:
                        processPlayerEnchantShopEndMsg(message);
                        break;
                    case 11525:
                        processPlayerEnchantShopItemListMsg(message);
                        break;
                    case 11526:
                        processPlayerEnchantShopRecordMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_LIST_WINDOW /* 12001 */:
                        processPlayerBagMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_QUIT /* 12003 */:
                        processBagRefreshMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_TIME /* 12004 */:
                        processItemShopListMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_IROM_VALUE /* 12006 */:
                        processItemShopSell(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_ROCK /* 12007 */:
                        processPlayerShopStartMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_ROCK_VALUE /* 12008 */:
                        processPlayerShopEndMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_WOOD_VALUE /* 12010 */:
                        processPlayerShopItemListMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_MONEY1 /* 12011 */:
                        processPlayerShopBuyMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_MONEY1_VALUE /* 12012 */:
                        processPlayerShopRecordMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_LIB /* 12013 */:
                        processPlayerShopNotifyMsg(message);
                        break;
                    case UIDefine.EVENT_COUNTRYBOSS_RESOURCE /* 12014 */:
                        processPlayerShopHasNotifyMsg(message);
                        break;
                    case 12015:
                        processIdentifyAsk(message);
                        break;
                    case 12016:
                        processItemInfoMsg(message);
                        break;
                    case 12023:
                        processBagRepaitByTeam(message);
                        break;
                    case 12027:
                        GameWorld.doAutoEquipUpdatedata(message);
                        break;
                    case 12031:
                        processTaskGetPetMessage(message);
                        break;
                    case 12043:
                        processPlayerTrunMonsterNotifyMsg(message);
                        break;
                    case 12049:
                        processCombatPointMsg(message);
                        break;
                    case 12059:
                        processStorageBagReplaceMsg(message);
                        break;
                    case 12502:
                        processLocalBattleReward(message);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_NAME /* 12503 */:
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_COUNT /* 12508 */:
                        processEnterRemoteBattle(message);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_SPRITE /* 12504 */:
                        processRemoteBattleNotify(message);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_JOB /* 12506 */:
                        processBattleUpdate(message);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_DESC /* 12507 */:
                    case UIHandler.EVENT_WARBUFF_LIST_WINDOW /* 13501 */:
                    case 15010:
                        processReqAskMsg(message);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_COMMENT /* 12509 */:
                        processBattleSeeExit(message);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LIB_BACKGROUND /* 12512 */:
                        SkyArena.doEnterSkyArena(message, false);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_SPRITE /* 12515 */:
                        SkyArena.doclearSkyArena(false);
                        break;
                    case UIDefine.EVENT_PLAYER_RAIDERS_LEVEL /* 12516 */:
                        SkyArena.doSkyArenaRefresh(message);
                        break;
                    case 12531:
                        NewArena.doPushRefresh(message);
                        break;
                    case 13002:
                        processMonsterBookDetailMsg(message);
                        break;
                    case UIHandler.EVENT_WARBUFF_LIB /* 13502 */:
                        processJoinTeamMsg(message);
                        break;
                    case UIHandler.EVENT_WARBUFF_LIB_CON1 /* 13503 */:
                        processLeaveTeamMsg(message);
                        break;
                    case UIHandler.EVENT_WARBUFF_LIB_USE_BUTTON /* 13504 */:
                        processChangeLeaderMsg(message);
                        break;
                    case UIHandler.EVENT_WARBUFF_LIB_SEE_BUTTON /* 13505 */:
                        processDismissTeamMsg(message);
                        break;
                    case UIHandler.EVENT_WARBUFF_LIB2 /* 13506 */:
                        processTeamSetMsg(message);
                        break;
                    case 13507:
                        processSelfLeaveTeamMsg(message);
                        break;
                    case 13508:
                        processDataTeamMsg(message);
                        break;
                    case 13509:
                        processChatSubmit(message);
                        break;
                    case 13510:
                    case 13511:
                    case 13512:
                    case 13513:
                    case 13514:
                    case 13515:
                    case 13550:
                        processChatMessageReceive(message);
                        break;
                    case 13516:
                        processGoodsSellFind(message);
                        break;
                    case 13517:
                        processGoodsSellBuy(message);
                        break;
                    case 13518:
                        processGoodsSellSubmit(message);
                        break;
                    case 13519:
                        processGoodsSellRetrieve(message);
                        break;
                    case 13520:
                        processGoodsSellList(message);
                        break;
                    case 13521:
                        processGoodsPurchaseSubmit(message);
                        break;
                    case 13522:
                        processGoodsPurchaseCancel(message);
                        break;
                    case 13523:
                        processGoodsPurchaseGet(message);
                        break;
                    case 13524:
                        processGoodsPurchaseMyList(message);
                        break;
                    case 13525:
                        processGoodsPurchaseList(message);
                        break;
                    case 13526:
                        processGoodsProvideMsg(message);
                        break;
                    case 13527:
                        processGoodsAutoProvide(message);
                        break;
                    case 13528:
                        processGoodsPurchaseTypeList(message);
                        break;
                    case 13529:
                        processRelationList(message);
                        break;
                    case 13530:
                        processRelationAdd(message);
                        break;
                    case 13531:
                        processRelationDel(message);
                        break;
                    case 13532:
                        processPlayerSee(message);
                        break;
                    case 13554:
                        processServerChatMessageReceive(message);
                        break;
                    case 13555:
                        processMarryWishList(message);
                        break;
                    case 13556:
                        processWishList(message);
                        break;
                    case 13557:
                        processMarryList(message);
                        break;
                    case 13558:
                        processRedPacket(message);
                        break;
                    case UIHandler.EVENT_WARTOP_TAB_COUNTRYPLAYER /* 14003 */:
                    case UIHandler.EVENT_WARTOP_TITLE_PANEL_COUNTRY /* 14006 */:
                        processDropSkill(message);
                        break;
                    case UIHandler.EVENT_WARTOP_TAB_COUNTRY /* 14004 */:
                    case UIHandler.EVENT_WARTOP_TITLE_PANEL_PLAYER /* 14005 */:
                        processAutoSkill(message);
                        break;
                    case 14011:
                        Skill.updatePlayerSkill(message);
                        break;
                    case 14014:
                        Skill.doUpdateFormation(message);
                        break;
                    case 14501:
                        processGetMissionDataMsg(message);
                        break;
                    case 14502:
                        processTastAcceptMsg(message);
                        break;
                    case 14503:
                        processTaskDeliverMsg(message);
                        break;
                    case 14504:
                        processTaskAbandonMsg(message);
                        break;
                    case 14505:
                        processMissionNPCStatus(message);
                        break;
                    case 14506:
                        processMissionTeamMemberAccept(message);
                        break;
                    case 14507:
                        processMissionTeamDeliver(message);
                        break;
                    case 14508:
                        processEscortStartMsg(message);
                        break;
                    case 14509:
                        processEscortPostQuit(message);
                        break;
                    case 14510:
                        processEscortMoveMsg(message);
                        break;
                    case 14511:
                        processEscortRefreshMsg(message);
                        break;
                    case 14512:
                        processTaskOffLineListMsg(message);
                        break;
                    case 14513:
                        processTaskOffLineActivateMsg(message);
                        break;
                    case 14514:
                        processEscortEventMsg(message);
                        break;
                    case 14515:
                        processEscortRobList(message);
                        break;
                    case 14516:
                        processEscortRob(message);
                        break;
                    case 14517:
                        processEscortListPlayer(message);
                        break;
                    case 14518:
                        TeamBoss.processTeamBoss(message);
                        break;
                    case 14519:
                        TeamBoss.doRefresh(message);
                        break;
                    case 14523:
                        TeamBoss.doOverNotice(message);
                        break;
                    case 14525:
                    case 14560:
                    case 14561:
                        break;
                    case 14526:
                        Arena.doArenaRefresh(message);
                        break;
                    case 14529:
                        Arena.doOverNotice(message);
                        break;
                    case 14535:
                        processNewEscortRobList(message);
                        break;
                    case 14540:
                        Arena.doprocessEnteryArena(message);
                        break;
                    case 14542:
                        CountryBoss.doRefresh(message);
                        break;
                    case 14545:
                        CountryBoss.doCountryBossEnd(message);
                        break;
                    case 14547:
                        CountryBoss.processCountryBoss(false, message);
                        break;
                    case 14548:
                        CountryBoss.doCountryBossGetScore(message);
                        break;
                    case 14555:
                        Vitality.doGetPush(message);
                        break;
                    case 14564:
                        processShowMessage(message);
                        break;
                    case UIHandler.EVENT_GOOD_SEARCH_LIST_WINDOW /* 15001 */:
                    case UIHandler.EVENT_GOOD_SEARCH_OK /* 15002 */:
                    case UIHandler.EVENT_GOOD_SEARCH_GRADE /* 15003 */:
                    case UIHandler.EVENT_GOOD_SEARCH_TYPE /* 15005 */:
                    case UIHandler.EVENT_GOOD_SEARCH_NAME /* 15006 */:
                    case 15007:
                    case 15008:
                    case 15011:
                    case 15013:
                    case 15014:
                    case 15015:
                    case 15020:
                    case 15021:
                    case 15022:
                    case 15034:
                    case 15077:
                        processCountryHandler(message);
                        break;
                    case UIHandler.EVENT_GOOD_SEARCH_LEVEL /* 15004 */:
                        processCountryListHandler(message);
                        break;
                    case 15017:
                        processCityCountryReflashMsg(message);
                        break;
                    case 15027:
                        processCountryStorageGet(message);
                        break;
                    case 15035:
                        processCountryNotify(message);
                        break;
                    case 15039:
                        processCountryWarEnter(message);
                        break;
                    case 15040:
                        CountryWar.doRefresh(message);
                        break;
                    case 15043:
                        CountryWar.doRoundNotice(message);
                        break;
                    case 15501:
                        processPetChangeNotifyMsg(message);
                        break;
                    case 15502:
                        processPetSeeMsg(message);
                        break;
                    case 15503:
                        processMercenaryListMsg(message);
                        break;
                    case 15504:
                        processMercenaryInfoMsg(message);
                        break;
                    case 15506:
                        processMercenaryMyListMsg(message);
                        break;
                    case 15507:
                        processMercenaryMyInfoMsg(message);
                        break;
                    case 15508:
                        processMercenarySetStatusMsg(message);
                        break;
                    case 15509:
                        processMercenaryNotifyMsg(message);
                        break;
                    case 15510:
                        processMercenaryDelMsg(message);
                        break;
                    case 15511:
                        processPetChangeName(message);
                        break;
                    case 15512:
                        processPetInfoMsg(message);
                        break;
                    case 15513:
                        Mercenary.doClearMyActivityMercenary(message);
                        break;
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM1 /* 16002 */:
                        processCheatCodeMsg(message);
                        break;
                    case UIDefine.EVENT_LOGIN_LOTTERYDRAW_DESC2 /* 16019 */:
                        GameWorld.updatePlayerMoney(message);
                        break;
                    default:
                        switch (type) {
                            case 5000:
                                processCheckEditionMsg(message);
                                break;
                            case Model.SET_EXP /* 5001 */:
                                processUserRegisterMsg(message);
                                break;
                            case Model.SET_EXPMAX /* 5002 */:
                                processUserLoginMsg(message);
                                break;
                            default:
                                switch (type) {
                                    case 5007:
                                        processAreaLineListMsg(message);
                                        break;
                                    case 5008:
                                        processCheckHttpMsg(message);
                                        break;
                                    default:
                                        switch (type) {
                                            case 10001:
                                                processListPlayerMsg(message);
                                                break;
                                            case 10002:
                                                processAddPlayerMsg(message);
                                                break;
                                            case 10003:
                                                processDelPlayerMsg(message);
                                                break;
                                            case 10004:
                                                processCancelDelPlayerMsg(message);
                                                break;
                                            case 10005:
                                            case 10008:
                                            case 10010:
                                                break;
                                            case 10006:
                                            case 10007:
                                            case 10011:
                                                break;
                                            case 10009:
                                                processMessage(message);
                                                break;
                                            case 10012:
                                                processAdvertisement(message);
                                                break;
                                            default:
                                                switch (type) {
                                                    case UIDefine.EVENT_ALL_CANCEL_ACCOUNT /* 10022 */:
                                                    case 10023:
                                                        processNoHandlerMesssgae(message);
                                                        break;
                                                    case 10024:
                                                    case 10025:
                                                    case 10026:
                                                        break;
                                                    default:
                                                        switch (type) {
                                                            case UIHandler.EVENT_COUNTRY_MAIN_MENU_TODAY /* 10501 */:
                                                                processSendEnterMap(message);
                                                                break;
                                                            case UIHandler.EVENT_COUNTRY_MAIN_MENU_TOMORROW /* 10502 */:
                                                                processSendLeaveMap(message);
                                                                break;
                                                            case UIHandler.EVENT_COUNTRY_MAIN_MENU_ASSIGN /* 10503 */:
                                                                processWorldDataMsg(message);
                                                                break;
                                                            default:
                                                                switch (type) {
                                                                    case UIHandler.EVENT_COUNTRY_MAIN_MENU_LIB /* 10505 */:
                                                                        processOtherMoveTo(message);
                                                                        break;
                                                                    case UIHandler.EVENT_COUNTRY_MAIN_MENU_POINT /* 10506 */:
                                                                        processJumpMapMsg(message);
                                                                        break;
                                                                    case UIHandler.EVENT_COUNTRY_MAIN_MENU_LIB_NAME /* 10507 */:
                                                                        processIconChangeMessage(message);
                                                                        break;
                                                                    case UIHandler.EVENT_COUNTRY_MAIN_MENU_LIB_BUTTON /* 10508 */:
                                                                        processPlayerEventMsg(message);
                                                                        break;
                                                                    case UIHandler.EVENT_COUNTRY_MAIN_MENU_PANEL /* 10509 */:
                                                                        processShowTextMsg(message);
                                                                        break;
                                                                    case 10510:
                                                                        processJumpCityMsg(message);
                                                                        break;
                                                                    case 10511:
                                                                        processBrowseCityInfoMsg(message);
                                                                        break;
                                                                    case 10512:
                                                                    case 10513:
                                                                    case 10514:
                                                                        processCityHandlerMsg(message);
                                                                        break;
                                                                    case 10515:
                                                                        processCityCountryReflashMsg(message);
                                                                        break;
                                                                    case 10516:
                                                                        processMapUpdateMsg(message);
                                                                        break;
                                                                    case 10517:
                                                                        processSetRebornMapMsg(message);
                                                                        break;
                                                                    case 10518:
                                                                    case 10525:
                                                                        processNoHandlerMesssgae(message);
                                                                        break;
                                                                    case 10519:
                                                                    case 10521:
                                                                        break;
                                                                    case 10520:
                                                                        processGetSpriteMessage(message);
                                                                        break;
                                                                    case 10522:
                                                                    case 10523:
                                                                    case 10524:
                                                                        processMessage(message);
                                                                        break;
                                                                    default:
                                                                        switch (type) {
                                                                            case 10534:
                                                                            case 10535:
                                                                                break;
                                                                            case 10536:
                                                                                processNoHandlerMesssgae(message);
                                                                                break;
                                                                            default:
                                                                                Tool.debug("no handle message: msg.type = " + ((int) message.getType()));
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
                                    case 5009:
                                    case 5010:
                                    case 5011:
                                    case 5012:
                                        processMessage(message);
                                        break;
                                }
                            case Model.SET_EXP2 /* 5003 */:
                                processNoHandlerMesssgae(message);
                                break;
                        }
                        break;
                }
            }
        } catch (Exception unused) {
            UIHandler.alertMessage("Xin kiểm tra xem phiên bản sử dụng đã là mới nhất chưa hoặc liên hệ CS!\nHotline：1900 6837\nEmail: hotro@cmn.com.vn");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    private static final void processPlayerEventMsg(Message message) {
        String text;
        String str;
        String text2;
        UIHandler uIHandlerCreateTwiceSureUI;
        int i = message.getInt();
        byte b = message.getByte();
        int i2 = message.getInt();
        String string = message.getString();
        String string2 = message.getString();
        String string3 = message.getString();
        long jCurrentTimeMillis = System.currentTimeMillis() + ((long) message.getInt());
        Model model = GameWorld.getModel(i2);
        switch (b) {
            case 1:
                text = GameText.getText(18);
                if (model == null) {
                }
                str = text;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 2:
                text = GameText.getText(16);
                if (model == null) {
                }
                str = text;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 3:
                text = GameText.getText(22);
                if (model == null) {
                }
                str = text;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 4:
                text2 = GameText.getText(134);
                str = text2;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 5:
                text2 = GameText.STR_ESCORT_MISSION;
                str = text2;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 6:
                text2 = GameText.getText(207);
                str = text2;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 7:
                text2 = GameText.STR_JOINCOUNTRYHANDLE;
                str = text2;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            case 8:
                text2 = GameText.STR_PARTNER;
                str = text2;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
            default:
                text2 = "Tiêu đề";
                str = text2;
                if (b != 5) {
                    GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(i, i2, b, jCurrentTimeMillis, str, string, string2, string3));
                }
                if (b != 7) {
                    UIHandler.closeUIByType(14, 2);
                    uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(str, string, string2, string3, jCurrentTimeMillis, new Integer(i));
                    if (uIHandlerCreateTwiceSureUI != null) {
                        if (b == 5) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 3);
                            uIHandlerCreateTwiceSureUI.setStatusFlag(false, 16);
                        } else if (b == 8) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 4);
                        } else if (b == 6) {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 5);
                        } else {
                            uIHandlerCreateTwiceSureUI.setSubType((short) 2);
                        }
                        if (Define.isNeedLockVerify(b)) {
                            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 512);
                        }
                        break;
                    }
                }
                break;
        }
    }

    private static final void processShowTextMsg(Message message) {
        byte b = message.getByte();
        String string = message.getString();
        if (b == 3) {
            UIHandler.alertMessage(string);
            return;
        }
        if (b == 4) {
            WorldMessage.addNoticeMsg(string);
        } else if (b == 5) {
            ChatMsg.addChatSystemMsg(string, true);
        } else {
            ChatMsg.addChatSystemMsg(string);
        }
    }

    private static final void processCheckEditionMsg(Message message) {
        byte b = message.getByte();
        Tool.debug("MsgHandler.processCheckEditionMsg() isPass = " + ((int) b));
        if (b == 1) {
            String string = message.getString();
            String string2 = message.getString();
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), string, 3) == 10) {
                GameCanvas.quitGameAndGoUrl(string2);
                return;
            }
            return;
        }
        if (b == 2) {
            UIHandler.alertMessage(message.getString());
            return;
        }
        if (message.getByte() == 1) {
            if (message.getBoolean()) {
                String string3 = message.getString();
                String string4 = message.getString();
                String string5 = message.getString();
                if (UIHandler.waitForTwiceSureUI(string3, string4, 3) == 10) {
                    GameCanvas.quitGameAndGoUrl(string5);
                }
            } else {
                UIHandler.alertMessage(message.getString());
            }
        }
        byte b2 = message.getByte();
        Vector vector = new Vector();
        for (int i = 0; i < b2; i++) {
            vector.addElement(new String[]{message.getString(), message.getString(), message.getString()});
        }
        String string6 = message.getString();
        if (!Tool.isNullText(string6)) {
            GameStore.newGameIP = string6;
            GameStore.saveSystem();
        }
        if (vector.size() > 0) {
            GameWorld.loginNoticeList = vector;
        } else {
            GameWorld.loginNoticeList = null;
        }
        setMsgTag(5000, message);
    }

    private static final void processUserLoginMsg(Message message) {
        byte b = message.getByte();
        StringBuilder sb = new StringBuilder("MsgHandler.processUserLoginMsg() result = ");
        sb.append(b == 0 ? "success" : "false");
        sb.append(",   result = ");
        sb.append((int) b);
        Tool.debug(sb.toString());
        if (b != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        GameWorld.ukey = message.getLong();
        GameWorld.sessionID = message.getInt();
        PHOTO_IP = message.getString();
        try {
            GameWorld.loginSetting = message.getInt();
        } catch (Exception unused) {
        }
        setMsgTag(Model.SET_EXPMAX, message);
    }

    private static final void processUserRegisterMsg(Message message) {
        byte b = message.getByte();
        StringBuilder sb = new StringBuilder("MsgHandler.processUserRegisterMsg() result = ");
        sb.append((int) b);
        sb.append(" , ");
        sb.append(b == 0 ? "success" : "false");
        Tool.debug(sb.toString());
        if (b != 0) {
            UIHandler uIHandlerErrorMessage = UIHandler.errorMessage(message.getString());
            if (b == -13) {
                GameWorld.doImgCheckLogin(message.getBytes(), (byte) 2);
            } else {
                if (b == -16) {
                    GameWorld.tempRegisterInfo = message.getString();
                }
                if (uIHandlerErrorMessage != null) {
                    uIHandlerErrorMessage.setParent(UIHandler.getUIByType(213));
                }
            }
            GameWorld.tempUsername = "";
            GameWorld.tempPassword = "";
            GameWorld.tempPhoneNumber = "";
            GameWorld.tempRealName = "";
            GameWorld.tempIDCard = "";
            return;
        }
        UIHandler.alertMessage(GameText2.STR_REGISTER_SUCCESS);
        setMsgTag(Model.SET_EXP, message);
    }

    private static final void processAreaLineListMsg(Message message) {
        byte b = message.getByte();
        ServerInfo.gameAreaList = new Vector();
        for (int i = 0; i < b; i++) {
            ServerInfo serverInfoFromAreaBytes = ServerInfo.fromAreaBytes(message);
            byte b2 = message.getByte();
            for (int i2 = 0; i2 < b2; i2++) {
                serverInfoFromAreaBytes.addLine(ServerInfo.fromLineBytes(message));
            }
            ServerInfo.gameAreaList.addElement(serverInfoFromAreaBytes);
        }
        setMsgTag(5007, message);
    }

    private static final void processGameJoinMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(5006, message);
        }
    }

    private static final void processGameServerErrorNotify(Message message) {
        message.getByte();
        UIHandler.alertMessage(GameText.getText(14), message.getString(), (byte) 5, true);
    }

    private static final void processFirstGameServerMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(1, message);
        }
    }

    private static final void processListPlayerMsg(Message message) {
        byte b = message.getByte();
        GameCanvas.allPlayerList = new Vector();
        for (int i = 0; i < b; i++) {
            GameCanvas.allPlayerList.addElement(getMessagePlayer(message));
        }
        setMsgTag(10001, message);
    }

    private static final void processAddPlayerMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler uIHandlerAlertMessage = UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            UIHandler uIByType = UIHandler.getUIByType(300);
            if (uIByType != null) {
                uIHandlerAlertMessage.setParent(uIByType);
                return;
            }
            return;
        }
        if (GameCanvas.gAction < 0 && GameCanvas.gAction >= GameCanvas.playerlist.length) {
            UIHandler.alertMessage(GameText.getText(14), GameText.STR_CREATE_FAIL, true);
        } else {
            GameCanvas.playerlist[GameCanvas.gAction] = getMessagePlayer(message);
            setMsgTag(10002, message);
        }
    }

    private static final void processPlayerEnterMsg(Message message) {
        byte b = message.getByte();
        if (b != 0) {
            GameCanvas.gString = message.getString();
            if (b == -13) {
                GameWorld.changeStage(65);
                GameWorld.doImgCheckLogin(message.getBytes(), (byte) 1);
                return;
            } else {
                GameWorld.changeStage(127);
                return;
            }
        }
        GameWorld.loginSetting = message.getInt();
        Skill.DELETE_SKILL_MONEY = new int[]{message.getByte(), message.getInt()};
        PlayerInfoUIAction.DEL_ARRTIBUTE = new int[]{message.getByte(), message.getInt(), message.getInt()};
        Country.ACTIVATE_MONEY = new int[]{message.getByte(), message.getInt()};
        MyPet.PET_CHANGE_NAME_MONEY = new int[]{message.getByte(), message.getShort()};
        GameWorld.PARTNER_ADD_MONEY = new int[]{message.getByte(), message.getInt()};
        processDataBlockFlagMsg(message);
        if (GameWorld.myPlayer != null && GameWorld.myPlayer.get(106) >= 10) {
            GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes(-2, 0, (byte) 102, System.currentTimeMillis() + Utilities.MILLIS_IN_DAY, GameText.STR_EVERT_DAY, GameText.STR_ACTIVITY_LIST, "", ""));
        }
        GuideManager.doClearGuideManager();
        setMsgTag(2, message);
        OnLineReWard.getInstance().setCurrentReWardItem(null);
    }

    private static final void processPlayerLogoutMsg(Message message) {
        byte b = message.getByte();
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), (byte) 5, true);
        } else {
            setMsgTag(3, message);
            GameWorld.doLogOutMsg(b, false);
        }
    }

    private static final void processModeChangeMessage(Message message) {
        int i = message.getInt();
        byte b = message.getByte();
        Model model = GameWorld.getModel(i);
        if (model == null) {
            return;
        }
        model.setMode(b);
    }

    private static final void processSettingChangeMessage(Message message) {
        message.getByte();
        setMsgTag(message.getType(), message);
    }

    private static final void processVipChangeMessage(Message message) {
        Model model = GameWorld.getModel(message.getInt());
        if (model == null) {
            return;
        }
        model.setVipLevel(message.getByte());
        model.refreshWorldSprite();
    }

    private static final void processIconChangeMessage(Message message) {
        Model model = GameWorld.getModel(message.getInt());
        if (model == null) {
            return;
        }
        boolean zIsTwoPeopleHouse = model.isTwoPeopleHouse();
        model.setIcon1(message.getLong());
        model.setIcon2(message.getLong());
        model.setIcon3(message.getLong());
        if (zIsTwoPeopleHouse != model.isTwoPeopleHouse()) {
            model.clearMemberHideStatus();
        }
        model.refreshWorldSprite();
    }

    private static final void processTaskGetPetMessage(Message message) {
        GameWorld.doTaskGetPet(message.getShort());
    }

    private static final void processSendEnterMap(Message message) {
        Model modelProcessDataPlayerListBase = processDataPlayerListBase(message, new Model((byte) 3));
        GameWorld.addModel(modelProcessDataPlayerListBase);
        if (modelProcessDataPlayerListBase.getPet() != null) {
            Worker.addWork(64, modelProcessDataPlayerListBase);
        }
        Worker.addWork(32, modelProcessDataPlayerListBase);
    }

    private static final void processSendLeaveMap(Message message) {
        int i = message.getInt();
        if (GameWorld.getModel(i) == null) {
            return;
        }
        GameWorld.removeModel(i);
    }

    private static final void processOtherMoveTo(Message message) {
        Model model;
        short s = message.getShort();
        boolean z = GameCanvas.gStage == 31;
        int playerID = GameWorld.getPlayerID();
        int i = 0;
        for (int i2 = 0; i2 < s; i2++) {
            int i3 = message.getInt();
            byte b = message.getByte();
            byte b2 = message.getByte();
            byte b3 = message.getByte();
            if (i3 != playerID && (model = GameWorld.getModel(i3)) != null) {
                model.setMode(b3);
                if (!model.isMember()) {
                    if (i >= 5) {
                        model.setPosition(b, b2);
                    } else if (z) {
                        model.setPosition(b, b2);
                    } else if (!Model.isSameTeam(GameWorld.myPlayer, model) && (Math.abs(model.getGx() - b) > 6 || Math.abs(model.getGy() - b2) > 6)) {
                        model.setPosition(b, b2);
                    } else {
                        i++;
                        model.addControl(Control.createMoveTo(i3, b, b2));
                    }
                }
            }
        }
    }

    private static final void processAttributeUpdateMsg2(Message message) {
        byte b = message.getByte();
        Player player = GameWorld.myPlayer;
        for (int i = 0; i < b; i++) {
            short s = message.getShort();
            String string = message.getString();
            if (player != null) {
                player.addValue(s, string);
            }
        }
    }

    private static final void processAttributeUpdateMsg(Message message) {
        byte b = message.getByte();
        Player player = GameWorld.myPlayer;
        for (int i = 0; i < b; i++) {
            short s = message.getShort();
            int i2 = message.getInt();
            if (player != null) {
                player.addValue(s, i2);
            }
        }
        player.addValue(message.getShort(), message.getInt());
        UIHandler.updateWorldPlayerInfoUI();
    }

    private static final void processCombatPointMsg(Message message) {
        Player player = GameWorld.myPlayer;
        player.combatPoint = message.getInt();
        player.ignore_back = message.getInt();
        player.ignore_magic_back = message.getInt();
        player.ignore_block = message.getInt();
        player.ignore_insight = message.getInt();
        player.ignore_wil = message.getInt();
        player.ignore_touch = message.getInt();
        UIHandler.updateWorldPlayerInfoUI();
    }

    private static final void processAttributeAddMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        player.cp = message.getShort();
        player.hp = message.getInt();
        player.mp = message.getInt();
        player.str = message.getShort();
        player.con = message.getShort();
        player.agi = message.getShort();
        player.ilt = message.getShort();
        player.wis = message.getShort();
        player.money1 = message.getInt();
        player.money2 = message.getInt();
        player.money3 = message.getInt();
        player.combatPoint = message.getInt();
        UIHandler.updateWorldPlayerInfoUI();
        setMsgTag(UIHandler.EVENT_ALL_MENU_PK, message);
    }

    private static final void processPlayerBagMsg(Message message) {
        byte b = message.getByte();
        StringBuilder sb = new StringBuilder("MsgHandler.processPlayerBagMsg() result = ");
        sb.append(b < 0 ? "false" : "success");
        sb.append(" ");
        sb.append((int) b);
        Tool.debug(sb.toString());
        if (b < 0) {
            GameWorld.doErrorJumpShop(message, b);
        } else {
            message.reset();
            setMsgTag(message.getType(), message);
        }
    }

    public static void processAddItemMsg(Message message) {
        processAddItemMsg(message, -1);
    }

    public static String processAddItemMsg(Message message, int i) {
        PlayerBag playerBag;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return "";
        }
        byte b = message.getByte();
        StringBuffer stringBuffer = new StringBuffer();
        Item item = null;
        for (int i2 = 0; i2 < b; i2++) {
            byte b2 = message.getByte();
            byte b3 = message.getByte();
            boolean z = true;
            if (b2 == 1) {
                message.getShort();
                item = Item.fromBytes(message);
                if (item.slotPos > 1000 && MoveWarehouse.currMoveWarehouse > 0) {
                    player.bag.addMoveWarehouseStorageItem(item, b3);
                } else {
                    player.bag.addItem(item, b3);
                }
            } else if (b2 == 2) {
                message.getInt();
                item = playerBag.getItem(message.getShort());
                if (item != null) {
                    item.quantity = (short) (item.quantity + b3);
                }
            }
            if (b3 > 0 && item != null) {
                if (GameCanvas.SCREEN_WIDTH <= 320 && GameCanvas.SCREEN_HEIGHT <= 320) {
                    z = false;
                }
                stringBuffer.append(item.getNameInfo(z) + GameText.getText(64) + ((int) b3));
                if (i == 0) {
                    player.getMissionHaveItemDesc(item.id, stringBuffer);
                }
                if (i == 2 && item.isPetType()) {
                    stringBuffer.append("\nChúc mừng mi nhận được trân thú mới");
                }
                stringBuffer.append("\n");
            }
        }
        message.addMsgInfo(stringBuffer.toString());
        return stringBuffer.toString();
    }

    public static final void parsePetReward(Message message, Player player, StringBuffer stringBuffer) {
        short s;
        short s2;
        short s3;
        short s4;
        short s5;
        int i = message.getInt();
        if (stringBuffer != null && i > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_PET_EXP_ADD, 16776960) + i + "\n");
        }
        if (player != null) {
            player.addValue(0, i);
        }
        byte b = message.getByte();
        if (b > 0) {
            short s6 = message.getShort();
            byte b2 = message.getByte();
            if (stringBuffer != null && b2 > 0) {
                stringBuffer.append(PowerString.makeColorString(GameText.STR_PET_GROW_LV, 16776960) + ((int) b2) + "\n");
            }
            if (b2 > 0) {
                s = message.getShort();
                s2 = message.getShort();
                s3 = message.getShort();
                s4 = message.getShort();
                s5 = message.getShort();
            } else {
                s = 0;
                s2 = 0;
                s3 = 0;
                s4 = 0;
                s5 = 0;
            }
            int i2 = message.getInt();
            int i3 = message.getInt();
            byte b3 = message.getByte();
            byte b4 = message.getByte();
            Vector vector = new Vector();
            for (int i4 = 0; i4 < b4; i4++) {
                vector.addElement(Skill.fromBytes(message));
            }
            if (player != null) {
                player.addValue(106, b);
                player.addValue(5, s6);
                player.addValue(83, b2);
                player.addValue(6, s);
                player.addValue(7, s2);
                player.addValue(8, s3);
                player.addValue(9, s4);
                player.addValue(10, s5);
                player.addValue(Model.SET_EXP, i2);
                player.addValue(Model.SET_EXPMAX, i3);
                player.cp = b3;
                for (int i5 = 0; i5 < vector.size(); i5++) {
                    Skill skill = (Skill) vector.elementAt(i5);
                    if (skill != null) {
                        player.learnSkill(skill);
                    }
                }
                player.resumeHPMP();
            }
        }
    }

    private static final void parseBattleNormalReward(Message message) {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = message.getInt();
        if (i > 0) {
            player.addValue(13, i);
            stringBuffer.append(PowerString.makeColorString("Đồng ", 16776960) + i + "    ");
        }
        processUpLevelMsg(message, player, stringBuffer);
        boolean z = message.getBoolean();
        if (message.getBoolean()) {
            parsePetReward(message, (Player) GameWorld.myPlayer.getPet(), stringBuffer);
        }
        int i2 = message.getByte();
        if (i2 > 0) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            byte b = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                iArr[i3] = message.getShort();
                byte b2 = message.getByte();
                iArr2[i3] = b2;
                b = (byte) (b + b2);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            player.updateAllKillMission(iArr, iArr2, stringBuffer2);
            if (stringBuffer2.toString().trim().length() > 0) {
                stringBuffer.append(stringBuffer2.toString());
            }
            if (b > 0) {
                player.addValue(18, b);
            }
        }
        if (message.getBoolean()) {
            Escort escort = GameCanvas.getEscort();
            byte b3 = message.getByte();
            if (b3 == 1) {
                NewEscort.processEscrotRefreshPosMsg(message, (NewEscort) escort);
            } else if (b3 == 0) {
                Escort.processEscrotRefreshPosMsg(message, escort);
            }
            processEscortEventReword(message);
        }
        processAddItemMsg(message, 0);
        stringBuffer.append(message.getMsgInfo());
        processAfterBattlePoint(player, stringBuffer, z);
        GameCanvas.battleRewardMessage = stringBuffer.toString();
    }

    public static void processAfterBattlePoint(Player player, StringBuffer stringBuffer, boolean z) {
        if (player == null || stringBuffer == null) {
            return;
        }
        if (z) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_BAG_FULL, 16711680) + "\n");
        } else if (player.bag.countFreePos() < 6) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_BAG_WILL_FULL, 16711680) + "\n");
        }
        int i = player.get(2);
        if (i <= 0 || player.get(29) / i > 4) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_HP_UNDER_QUARTER, 16711680) + "\n");
        }
    }

    public static final void processEscortEventReword(Message message) {
        PlayerBag playerBag;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null || message.getByte() < 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        String string = message.getString();
        if (!Tool.isNullText(string)) {
            stringBuffer.append(string + "\n");
        }
        short s = message.getShort();
        if (s >= 0) {
            message.getInt();
            playerBag.removeBagItemByPos(s, message.getByte());
        }
        short s2 = message.getShort();
        if (s2 > 0) {
            short s3 = message.getShort();
            if (Define.processWorldPower(player, s2, s3)) {
                stringBuffer.append(Define.getPowerDesc(s2, s3) + "\n");
            } else {
                player.addFightPower(s2, s3);
                stringBuffer.append(Utilities.manageString(GameText.STR_GET_BUFFER_INFO, Define.getPowerDesc(s2, s3)));
            }
        }
        player.checkHPMP();
        int i = message.getInt();
        int i2 = message.getInt();
        player.hp = i;
        player.mp = i2;
        player.setMoneyByType(11, message.getInt());
        player.setMoneyByType(12, message.getInt());
        player.setMoneyByType(13, message.getInt());
        if (message.getBoolean()) {
            processAddItemMsg(message, 0);
            stringBuffer.append(message.getMsgInfo());
        }
        if (Tool.isNullText(stringBuffer.toString()) || GameCanvas.getEscort() == null) {
            return;
        }
        GameCanvas.getEscort().setBattleMsg(stringBuffer.toString());
    }

    private static final void processLocalBattleReward(Message message) {
        Player player;
        Player player2;
        byte b = message.getByte();
        if (b < 0) {
            WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_ERROR_CODE_INFO, new String[]{message.getString(), ((int) b) + ""}));
            worldReflashType = WORLD_REFLASH_ALL;
            return;
        }
        if (b == 2) {
            parseBattleNormalReward(message);
            processMissionNPCStatus(message);
        }
        if (!message.getBoolean() && (player2 = GameWorld.myPlayer) != null) {
            player2.power = (short) -1;
        }
        processMyMercenaryCheck(message);
        if (message.getBoolean()) {
            worldReflashType = WORLD_REFLASH_BASE;
        }
        if (!message.getBoolean() && (player = GameWorld.myPlayer) != null) {
            player.countrypowerValue = (byte) 0;
        }
        GameWorld.handleMyPlayerDurability(false, false);
        UIHandler.updateWorldIconPoint();
        UIHandler.updateWorldPlayerInfoUI();
    }

    private static final void processEnterRemoteBattle(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            if (GameCanvas.gStage == 55) {
                Arena.doUpdateArenaNearActorList();
                return;
            }
            return;
        }
        processRemoteBattleNotify(message);
    }

    public static final Player parseBattleModel(Message message) {
        long j;
        long j2;
        long j3;
        short s;
        boolean z;
        int i = message.getInt();
        byte b = message.getByte();
        String string = message.getString();
        byte b2 = message.getByte();
        int i2 = message.getInt();
        int i3 = message.getInt();
        int i4 = message.getInt();
        int i5 = message.getInt();
        long j4 = message.getLong();
        if (b == 1 || b == 2 || b == 4) {
            j = message.getLong();
            j2 = 0;
            j3 = 0;
        } else {
            j = message.getLong();
            j2 = message.getLong();
            j3 = message.getLong();
        }
        if (b == 5) {
            s = message.getShort();
            z = message.getBoolean();
        } else {
            s = -1;
            z = false;
        }
        short s2 = s;
        long j5 = message.getLong();
        int i6 = message.getInt();
        Skill skillFromByteFormationSkill = message.getBoolean() ? Skill.fromByteFormationSkill(message) : null;
        short s3 = message.getShort();
        Player player = GameWorld.myPlayer;
        if (player == null || player.getId() != i) {
            Monster monster = new Monster();
            monster.setType(b);
            monster.setId(i);
            monster.setName(string);
            monster.position = b2;
            monster.hp = i2;
            monster.hpMax = i3;
            monster.mp = i4;
            monster.mpMax = i5;
            monster.bStatus = j4;
            monster.setIcon1(j);
            monster.setIcon2(j2);
            monster.setIcon3(j3);
            monster.bornStatus = j5;
            monster.keepout_atk_time = i6;
            monster.formationSkill = skillFromByteFormationSkill;
            monster.setIconpet1(s3);
            return monster;
        }
        if (b == 4) {
            Player player2 = (Player) player.getPet();
            if (player2 == null) {
                return null;
            }
            player2.position = b2;
            player2.bStatus = j4;
            player2.hp = i2;
            player2.mp = i4;
            return player2;
        }
        if (b == 5) {
            Mercenary mercenary = (Mercenary) player.getMercenaryById(s2);
            if (mercenary == null) {
                return null;
            }
            if (!z && (mercenary = (Mercenary) mercenary.getPet()) == null) {
                return null;
            }
            Mercenary mercenary2 = (Mercenary) mercenary.getClone();
            mercenary2.worldMer = mercenary;
            mercenary2.position = b2;
            mercenary2.bStatus = j4;
            mercenary2.hp = i2;
            mercenary2.mp = i4;
            return mercenary2;
        }
        player.position = b2;
        player.bStatus = j4;
        player.hp = i2;
        player.mp = i4;
        return player;
    }

    public static final void processRemoteBattleNotify(Message message) {
        message.getInt();
        byte b = message.getByte();
        byte b2 = message.getByte();
        byte b3 = message.getByte();
        int i = message.getInt();
        int i2 = message.getInt();
        int i3 = message.getInt();
        Player[] playerArr = new Player[34];
        byte b4 = message.getByte();
        for (int i4 = 0; i4 < b4; i4++) {
            Player battleModel = parseBattleModel(message);
            if (battleModel != null) {
                playerArr[battleModel.position] = battleModel;
            }
        }
        Battle battleCreateRemoteBattle = Battle.createRemoteBattle(0L, playerArr, null);
        battleCreateRemoteBattle.setType(b);
        battleCreateRemoteBattle.setBattleResult(b2);
        battleCreateRemoteBattle.round = b3;
        battleCreateRemoteBattle.roundEndTime = System.currentTimeMillis() + ((long) i);
        battleCreateRemoteBattle.waitStatus = i2;
        battleCreateRemoteBattle.nextBattleGroupID = i3;
        battleCreateRemoteBattle.setRemoteWaiting(false);
        GameCanvas.battle = battleCreateRemoteBattle;
        GameWorld.changeStage(30);
    }

    private static final void processBattleUpdate(Message message) {
        BattleAniEngine battleAniEngine;
        Player player;
        Player player2;
        byte b = message.getByte();
        Battle battle = GameCanvas.battle;
        if (battle == null || (battleAniEngine = GameCanvas.battleAni) == null) {
            return;
        }
        battleAniEngine.setTag(64, false);
        if (b < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        if (b == 0 && message.getByte() != 4) {
            battle.waitStatus = message.getInt();
            return;
        }
        Tool.debug("lgq waitStatus0= result > 0");
        byte b2 = message.getByte();
        byte b3 = message.getByte();
        int i = message.getInt();
        int i2 = message.getInt();
        battle.setBattleResult(b2);
        battle.round = b3;
        battle.roundEndTime = System.currentTimeMillis() + ((long) i);
        battle.waitStatus = i2;
        battle.setRemoteWaiting(false);
        byte b4 = message.getByte();
        for (int i3 = 0; i3 < b4; i3++) {
            byte b5 = message.getByte();
            int i4 = message.getInt();
            int i5 = message.getInt();
            long j = message.getLong();
            int i6 = message.getInt();
            int i7 = message.getInt();
            Player playerByPos = battle.getPlayerByPos(b5);
            if (playerByPos != null) {
                playerByPos.hp = i4;
                playerByPos.mp = i5;
                playerByPos.bStatus = j;
                playerByPos.setBattleIntValue(i6);
                playerByPos.keepout_atk_time = i7;
            }
        }
        byte b6 = message.getByte();
        for (int i8 = 0; i8 < b6; i8++) {
            battle.addAniControl(Control.fromBytes(message.getBytes()));
        }
        battleAniEngine.makeBattleAni();
        if (b2 != 0) {
            battleAniEngine.updateMercenaryHpMP();
            if (message.getBoolean()) {
                if (message.getByte() == 4) {
                    int i9 = message.getInt();
                    int i10 = message.getInt();
                    Player player3 = GameWorld.myPlayer;
                    if (player3 != null) {
                        player3.Pkwincount = i9;
                        player3.Pklosecount = i10;
                    }
                } else {
                    parseBattleNormalReward(message);
                    processMissionNPCStatus(message);
                }
            }
            if (!message.getBoolean() && (player2 = GameWorld.myPlayer) != null) {
                player2.power = (short) -1;
            }
            if (!message.getBoolean() && (player = GameWorld.myPlayer) != null) {
                player.countrypowerValue = (byte) 0;
            }
            processMyMercenaryCheck(message);
            GameWorld.handleMyPlayerDurability(false, true);
            UIHandler.updateWorldIconPoint();
            UIHandler.updateWorldPlayerInfoUI();
        }
    }

    private static final void processReqAskMsg(Message message) {
        if (message.getByte() != 0) {
            ChatMsg.addChatSystemMsg(message.getString(), true);
        }
    }

    private static final void processJoinTeamMsg(Message message) {
        String strMakeColorString;
        String strMakeColorString2;
        int i = message.getInt();
        int i2 = message.getInt();
        Model model = GameWorld.getModel(i2);
        if (model == null) {
            return;
        }
        Model model2 = GameWorld.getModel(i);
        if (model.addMember(model2) && Model.isSameTeam(GameWorld.myPlayer, model)) {
            int playerID = GameWorld.getPlayerID();
            UIHandler.updateWorldIconPoint();
            if (model2 == null) {
                strMakeColorString = GameText.STR_MEMBER;
            } else if (i == playerID) {
                strMakeColorString = GameText.getText(214);
            } else {
                strMakeColorString = PowerString.makeColorString(model2.getName(), 65280);
            }
            if (model == null) {
                strMakeColorString2 = GameText.STR_LEADER;
            } else if (i2 == playerID) {
                strMakeColorString2 = GameText.getText(214);
            } else {
                strMakeColorString2 = PowerString.makeColorString(model.getName(), 65280);
            }
            ChatMsg.addChatSystemMsg(Utilities.manageString(GameText.STR_ADD_TEAM_INFO, new String[]{strMakeColorString, strMakeColorString2}), true);
        }
    }

    private static final void processLeaveTeamMsg(Message message) {
        String strMakeColorString;
        String strMakeColorString2;
        int i = message.getInt();
        int i2 = message.getInt();
        byte b = message.getByte();
        byte b2 = message.getByte();
        Model model = GameWorld.getModel(i);
        Model model2 = GameWorld.getModel(i2);
        boolean zIsSameTeam = Model.isSameTeam(GameWorld.myPlayer, model);
        if (model != null) {
            model.removeMember(i2);
        }
        if (model2 != null) {
            model2.setPosition(b, b2);
        }
        if (zIsSameTeam) {
            int playerID = GameWorld.getPlayerID();
            UIHandler.updateWorldIconPoint();
            if (model2 == null) {
                strMakeColorString = GameText.STR_MEMBER;
            } else if (i2 == playerID) {
                strMakeColorString = GameText.getText(214);
            } else {
                strMakeColorString = PowerString.makeColorString(model2.getName(), 65280);
            }
            if (model == null) {
                strMakeColorString2 = GameText.STR_LEADER;
            } else if (i == playerID) {
                strMakeColorString2 = GameText.getText(214);
            } else {
                strMakeColorString2 = PowerString.makeColorString(model.getName(), 65280);
            }
            ChatMsg.addChatSystemMsg(Utilities.manageString(GameText.STR_LEAVE_TEAM_INFO, new String[]{strMakeColorString, strMakeColorString2}), true);
        }
    }

    private static final void processSelfLeaveTeamMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            setMsgTag(13507, message);
        }
    }

    private static final void processChangeLeaderMsg(Message message) {
        GameWorld.dismissTeam(message.getInt());
        processDataTeamMsg(message);
    }

    private static final void processDismissTeamMsg(Message message) {
        GameWorld.dismissTeam(message.getInt());
    }

    private static final void processTeamSetMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIHandler.EVENT_WARBUFF_LIB2, message);
        }
    }

    private static final void processWorldDataMsg(Message message) {
        byte b = message.getByte();
        if (b < 0) {
            ChatMsg.addChatSystemMsg(message.getString());
            return;
        }
        if (b == 0) {
            processDataBlockFlagMsg(message);
        }
        setMsgTag(message.getType(), message);
    }

    private static final void processJumpMapMsg(Message message) {
        if (message.getByte() != 0) {
            ChatMsg.addChatSystemMsg(message.getString());
            Player player = GameWorld.myPlayer;
            if (player != null) {
                player.clearAutoMoveList();
                return;
            }
            return;
        }
        processDataBlockFlagMsg(message);
        setMsgTag(message.getType(), message);
    }

    private static final void processJumpCityMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            processDataBlockFlagMsg(message);
            setMsgTag(message.getType(), message);
        }
    }

    public static void processDataBlockFlagMsg(Message message) {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        int i = message.getInt();
        GameWorld.orgMapID = (short) (Define.isAllocateMirrorMap(i) ? message.getShort() : i);
        player.setPosition(message.getByte(), message.getByte());
        int i2 = message.getInt();
        boolean z = (i2 & 2) != 0;
        for (int i3 = 0; i3 < 32; i3++) {
            int i4 = (1 << i3) & i2;
            if (i4 != 0) {
                byte[] bArr = null;
                switch (i4) {
                    case 2:
                        processDataPlayerDetail(message, player);
                        break;
                    case 4:
                        player.missionStatus = message.getBytes();
                        break;
                    case 8:
                        processDataPlayerMission(message, player);
                        break;
                    case 16:
                        Vector vectorProcessDataPlayerItemMsg = processDataPlayerItemMsg(message);
                        PlayerBag playerBag = player.bag;
                        if (playerBag == null) {
                            playerBag = new PlayerBag(player);
                            player.setBag(playerBag);
                        } else {
                            playerBag.clearEquipAndBagItem();
                        }
                        playerBag.initBagItem(vectorProcessDataPlayerItemMsg);
                        GameWorld.updateMyMoveSpeed();
                        break;
                    case 32:
                        player.skillList = processDataPlayerSkillMsg(message, true);
                        break;
                    case 64:
                        if (GameWorld.getCurMapID() != i) {
                            GameWorld.allClear();
                        }
                        int i5 = message.getShort();
                        Model[] modelArr = new Model[i5];
                        for (int i6 = 0; i6 < i5; i6++) {
                            modelArr[i6] = processDataPlayerListBase(message, new Model((byte) 3));
                        }
                        handlePlayerListBase(modelArr);
                        player.clearMember();
                        processDataTeamMsg(message);
                        int leaderID = player.getLeaderID();
                        if (leaderID > 0) {
                            Model model = GameWorld.getModel(leaderID);
                            if (model != null && model.isTwoPeopleHouse()) {
                                if (model.getId() == GameWorld.getPlayerID()) {
                                    model.refreshWorldSprite();
                                } else {
                                    Worker.addWork(32, model);
                                }
                            }
                        } else if (player.isTwoPeopleHouse()) {
                            player.refreshWorldSprite();
                        }
                        break;
                    case 256:
                    case 512:
                        GameMap mapData = parseMapData(message.getBytes(), message.getString(), message.getString(), i);
                        Weather.update(message.getByte());
                        if (mapData != null) {
                            mapData.copyOldImage(GameWorld.gameMap);
                        }
                        GameWorld.gameMap = mapData;
                        if (z) {
                            GameWorld.changeStage(16);
                        } else {
                            GameWorld.changeStage(15);
                        }
                        break;
                    case 1024:
                        byte[] bytes = message.getBytes();
                        if (bytes != null) {
                            try {
                                if (bytes.length > 0) {
                                    int length = bytes.length;
                                    bytes = GZIP.inflate(bytes);
                                }
                                break;
                            } catch (Exception unused) {
                            }
                        }
                        bArr = bytes;
                        GameWorld.setNPCList(NPC.parseNPCData(bArr));
                        GameWorld.hideMonsterNearMyPlayer();
                        FragmentData.doMapSpriteRequest(false, true);
                        break;
                    case 2048:
                        processDataMonsterGroupMsg(message);
                        break;
                    case 4096:
                        if (processDataMonsterMsg(message)) {
                            processDataMonsterAIMsg(message);
                        }
                        break;
                    case 8192:
                        processDataMapImageMsg(message);
                        break;
                    case 16384:
                        String string = message.getString();
                        GameMap gameMap = GameWorld.gameMap;
                        if (gameMap != null && string != null) {
                            gameMap.name = string;
                        }
                        GameWorld.cityDegree = message.getInt();
                        GameWorld.cityArmy = message.getInt();
                        break;
                    case 32768:
                        GameWorld.cityMasterId = message.getInt();
                        String string2 = message.getString();
                        GameWorld.cityDegree = message.getInt();
                        GameWorld.cityArmy = message.getInt();
                        GameWorld.cityScale = message.getByte();
                        GameWorld.cityLevel = message.getByte();
                        GameMap gameMap2 = GameWorld.gameMap;
                        if (gameMap2 != null && string2 != null) {
                            gameMap2.name = string2;
                        }
                        break;
                    case 65536:
                        Notice.getInstance().fromBytes(message);
                        break;
                    case 1048576:
                        Vector vectorDoGetFormation = Skill.doGetFormation(message);
                        boolean z2 = message.getBoolean();
                        MyPet myPet = (MyPet) player.getPet();
                        if (z2) {
                            player.formationSkill = Skill.fromByteFormationSkill(message);
                            if (myPet != null) {
                                myPet.formationSkill = player.formationSkill;
                            }
                        } else {
                            player.formationSkill = null;
                            if (myPet != null) {
                                myPet.formationSkill = null;
                            }
                        }
                        player.formationList = vectorDoGetFormation;
                        break;
                    case 4194304:
                        if (message.getBoolean()) {
                            PlayerTurnMonster.doChangeTurnMonsterPush(message);
                        }
                        break;
                    case 16777216:
                        player.talentList = processDataPlayerTalentMsg(message, true);
                        break;
                }
            }
        }
    }

    private static final GameMap parseMapData(byte[] bArr, String str, String str2, int i) {
        GameText.setTip(str2);
        if (bArr == null || bArr.length <= 0) {
            GameMap gameMap = new GameMap();
            gameMap.setMapID(i);
            gameMap.name = str;
            return gameMap;
        }
        try {
            bArr = GZIP.inflate(bArr);
        } catch (Exception unused) {
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            GameMap gameMapLoadMap = GameMap.loadMap(dataInputStream);
            if (gameMapLoadMap != null) {
                gameMapLoadMap.setMapID(i);
                gameMapLoadMap.name = str;
            }
            return gameMapLoadMap;
        } catch (Exception unused2) {
            return null;
        } finally {
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseInputStream(dataInputStream);
        }
    }

    private static final void processDataMapImageMsg(Message message) {
        Message receiveMsg2;
        int i = message.getByte() & 255;
        Vector vector = new Vector();
        for (int i2 = 0; i2 < i; i2++) {
            vector.addElement(new Integer(message.getShort()));
        }
        for (int i3 = 0; i3 < vector.size(); i3++) {
            Object objElementAt = vector.elementAt(i3);
            if (objElementAt != null) {
                int iIntValue = ((Integer) objElementAt).intValue();
                Message message2 = new Message(10536);
                message2.putShort((short) iIntValue);
                if (!waitForRequest(message2) || (receiveMsg2 = getReceiveMsg()) == null) {
                    return;
                }
                short s = receiveMsg2.getShort();
                for (int i4 = 0; i4 < s; i4++) {
                    ResourceHandler.mapImage.put(new Integer(receiveMsg2.getInt() & 65535), receiveMsg2.getBytes());
                }
            }
        }
    }

    public static boolean processDataMonsterMsg(Message message) {
        byte b = message.getByte();
        if (b <= 0) {
            return false;
        }
        for (int i = 0; i < b; i++) {
            GameWorld.addMonster(Monster.fromBytes(message));
        }
        return true;
    }

    public static void processDataMonsterAIMsg(Message message) {
        Monster monster;
        byte b = message.getByte();
        Vector vector = new Vector();
        for (int i = 0; i < b; i++) {
            vector.addElement(Skill.fromBytes(message));
        }
        byte b2 = message.getByte();
        for (int i2 = 0; i2 < b2; i2++) {
            MonsterAI monsterAIFromBytes = MonsterAI.fromBytes(message, vector);
            if (monsterAIFromBytes != null && (monster = GameWorld.getMonster(monsterAIFromBytes.id)) != null) {
                monster.setAI(monsterAIFromBytes);
            }
        }
    }

    public static void processDataMonsterGroupMsg(Message message) {
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            MonsterGroup monsterGroupFromBytes = MonsterGroup.fromBytes(message);
            if (monsterGroupFromBytes != null) {
                GameWorld.addMonsterGroup(monsterGroupFromBytes);
            }
        }
    }

    public static void processDataPlayerDetail(Message message, Player player) {
        if (player == null) {
            player = new Player();
        }
        player.clearData();
        Player.fromBytes(message, player);
        player.setPet(MyPet.fromBytesMyPlayer(message, player));
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            player.addMercenary(Mercenary.fromBytesFull(message));
        }
        if (message.getBoolean()) {
            player.setTabStatus(true, 8192);
        }
        player.refreshPlayerAllSprite();
        UIHandler.updateWorldPlayerInfoUI();
        GameWorld.updateMyMoveSpeed();
    }

    private static final void processDataPlayerMission(Message message, Player player) {
        if (player == null) {
            return;
        }
        player.missionList = new Mission[10];
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            player.addMission(Mission.fromBytes(message.getBytes()));
        }
    }

    public static final Model processDataPlayerListBase(Message message, Model model) {
        if (model == null) {
            return null;
        }
        Model.fromBytes(message, model);
        model.setPet(MyPet.fromBytesOtherPlayer(message, model));
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            model.addMercenary(Mercenary.fromBytesSimple(message));
        }
        model.setRemark(message.getString());
        model.setEnchantValue(message.getInt());
        model.setIconpet1(message.getShort());
        return model;
    }

    private static void handlePlayerListBase(Model[] modelArr) {
        GameSprite playerSprite;
        if (modelArr == null) {
            return;
        }
        Hashtable hashtable = new Hashtable();
        for (Model model : modelArr) {
            if (model != null) {
                Model model2 = GameWorld.getModel(model.getId());
                if (model2 != null) {
                    model.setPlayerSprite(model2.getPlayerSprite());
                    if (model2.getPet() != null && model.getPet() != null && (playerSprite = model2.getPet().getPlayerSprite()) != null && model2.getPet().getIcon1() == model.getPet().getIcon1()) {
                        model.getPet().setPlayerSprite(playerSprite);
                        model.getPet().setSpriteRotateByDir();
                    }
                }
                hashtable.put(new Integer(model.getId()), model);
            }
        }
        GameWorld.otherModels = hashtable;
        for (Model model3 : modelArr) {
            if (model3 != null) {
                if (model3.getPet() != null && model3.getPet().getPlayerSprite() == null) {
                    Worker.addWork(64, model3);
                }
                if (model3.getPlayerSprite() == null) {
                    Worker.addWork(32, model3);
                }
            }
        }
    }

    private static final void processDataTeamMsg(Message message) {
        short s = message.getShort();
        int playerID = GameWorld.getPlayerID();
        boolean z = false;
        for (int i = 0; i < s; i++) {
            int i2 = message.getInt();
            Model model = GameWorld.getModel(i2);
            byte b = message.getByte();
            for (int i3 = 0; i3 < b; i3++) {
                int i4 = message.getInt();
                Model model2 = GameWorld.getModel(i4);
                if (model != null) {
                    model.addMember(model2);
                    if (i2 == playerID || i4 == playerID) {
                        z = true;
                    }
                }
            }
        }
        if (z) {
            UIHandler.updateWorldIconPoint();
        }
    }

    public static Vector processDataPlayerItemMsg(Message message) {
        short s = message.getShort();
        Vector vector = new Vector();
        for (int i = 0; i < s; i++) {
            vector.addElement(Item.fromBytes(message));
        }
        return vector;
    }

    public static Vector processDataPlayerSkillMsg(Message message, boolean z) {
        short s = message.getShort();
        Vector vector = new Vector();
        for (int i = 0; i < s; i++) {
            Skill skillFromBytes = Skill.fromBytes(message);
            if (z) {
                skillFromBytes.addLevel = message.getByte();
            }
            vector.addElement(skillFromBytes);
        }
        return vector;
    }

    private static final void processDelPlayerMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        short s = message.getShort();
        Message message2 = new Message(message.getType());
        message2.putShort(s);
        message2.reset();
        setMsgTag(10003, message2);
    }

    private static final void processCancelDelPlayerMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(10004, message);
        }
    }

    private static ListPlayer getMessagePlayer(Message message) {
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.setId(message.getInt());
        listPlayer.setName(message.getString());
        listPlayer.setSex(message.getByte());
        listPlayer.setRace(message.getByte());
        listPlayer.setJob(message.getByte());
        listPlayer.setLevel(message.getByte());
        listPlayer.setVipLevel2(message.getByte());
        listPlayer.setVipLevel3(message.getByte());
        listPlayer.setMapName(message.getString());
        long j = message.getLong();
        long j2 = message.getLong();
        long j3 = message.getLong();
        listPlayer.setIcon1(j);
        listPlayer.setIcon2(j2);
        listPlayer.setIcon3(j3);
        listPlayer.setStatus(message.getInt());
        if (listPlayer.isStatusBit(4)) {
            listPlayer.setTimes(System.currentTimeMillis() + ((long) (message.getShort() * 60000)));
        }
        if (listPlayer.isStatusBit(512) && !message.getBoolean()) {
            listPlayer.setTabStatus(true, 512);
            listPlayer.setTimes(System.currentTimeMillis() + ((long) (message.getShort() * 60000)));
            listPlayer.setInfo(message.getString());
        }
        if (listPlayer.isStatusBit(1024)) {
            listPlayer.setVipLevel((byte) 1);
        }
        if (listPlayer.isStatusBit(524288)) {
            listPlayer.setSuperQqLevel((byte) 1);
        }
        return listPlayer;
    }

    public static final void processCheatCodeMsg(Message message) {
        byte b = message.getByte();
        Tool.debug("MsgHandler.processCheatCodeMsg() result = ".concat(b == 0 ? "success" : "faile"));
        if (b != 0) {
            UIHandler.errorMessage(message.getString());
        }
    }

    public static Message createSystemHeartMsg() {
        Message message = new Message(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM_WINDOWS);
        message.putShort((short) GameWorld.getCurMapID());
        return message;
    }

    public static Message createCheckEditionMsg(byte b) {
        Message message = new Message(5000);
        message.putShort(GameWorld.GAME_ID);
        message.putInt(GameWorld.VERSION);
        message.putInt(GameWorld.CP_ID);
        message.putByte((byte) 5);
        message.putString(GameWorld.handset);
        message.putByte(b);
        message.putByte((byte) 2);
        return message;
    }

    public static Message createUserLoginMsg(String str, String str2) {
        Message message = new Message(Model.SET_EXPMAX);
        String token = PipActivity.DEFAULT_ACTIVITY.cmnManager.getToken();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = com.lori.common.Tool.getgetDeviceId();
        message.putString(token);
        message.putLong(jCurrentTimeMillis);
        message.putString(IP_TEST);
        message.putString(GameWorld.handset);
        message.putString(str3);
        return message;
    }

    public static Message createAreaLineListMsg() {
        return new Message(5007);
    }

    public static Message createGameLineMsg(long j) {
        Message message = new Message(5006);
        message.putLong(j);
        return message;
    }

    public static Message createFirstGameServerMsg() {
        Message message = new Message(1);
        message.putLong(GameWorld.ukey);
        message.putInt(GameWorld.sessionID);
        message.putByte((byte) 5);
        message.putInt(GameWorld.VERSION);
        message.putByte((byte) 2);
        return message;
    }

    public static Message createPLayerListMsg() {
        return new Message(10001);
    }

    public static Message createAddPlayerMsg(ListPlayer listPlayer) {
        if (listPlayer == null) {
            return null;
        }
        byte sex = listPlayer.getSex();
        byte race = listPlayer.getRace();
        byte job = listPlayer.getJob();
        long icon1 = listPlayer.getIcon1();
        long icon2 = listPlayer.getIcon2();
        long icon3 = listPlayer.getIcon3();
        String name = listPlayer.getName();
        String str = com.lori.common.Tool.getgetDeviceId();
        Message message = new Message(10002);
        message.putByte(sex);
        message.putByte(race);
        message.putByte(job);
        message.putLong(icon1);
        message.putLong(icon2);
        message.putLong(icon3);
        message.putString(name);
        message.putString(str);
        return message;
    }

    public static Message createDelPlayerMsg(int i) {
        Message message = new Message(10003);
        message.putInt(i);
        return message;
    }

    public static Message createCancelDelPlayerMsg(int i) {
        Message message = new Message(10004);
        message.putInt(i);
        return message;
    }

    public static Message createSpecialCodeMsg(String str) {
        Message message = new Message(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM5);
        message.putString(str);
        return message;
    }

    public static Message createPlayerEnterMsg(int i, String str) {
        int loginSetting = GameStore.getLoginSetting();
        Message message = new Message(2);
        message.putInt(i);
        message.putInt(Define.LOGIN_DATA_FLAG);
        message.putInt(loginSetting);
        message.putString("");
        message.putByte((byte) 2);
        message.putString(str);
        String str2 = com.lori.common.Tool.getgetDeviceId();
        String phone = com.lori.common.Tool.getPhone();
        message.putString(str2);
        message.putString(phone);
        return message;
    }

    public static Message createPlayerLoginOutMsg(byte b) {
        Message message = new Message(3);
        message.putByte(b);
        return message;
    }

    public static Message createUserRegisterMsg(String str, String str2, String str3, String str4, String str5, int i) {
        String str6 = com.lori.common.Tool.getgetDeviceId();
        Message message = new Message(Model.SET_EXP);
        message.putString(str);
        message.putString(str2);
        message.putString(str3);
        message.putString(GameWorld.strImgCreate);
        message.putString(str6);
        message.putString(str4);
        message.putString(str5);
        message.putInt(i);
        return message;
    }

    public static Message createMoveMessage(byte b, byte b2) {
        Message message = new Message(UIHandler.EVENT_COUNTRY_MAIN_MENU_LIST_WINDOW);
        message.putByte(b);
        message.putByte(b2);
        return message;
    }

    public static Message createOtherMoveMessage() {
        return new Message(UIHandler.EVENT_COUNTRY_MAIN_MENU_LIB);
    }

    public static Message createWorldDataReflashMsg() {
        return createWorldDataMessage(GameWorld.getNPCList() == null ? 22021246 : Define.REFRESH_DATA_FLAG, true);
    }

    public static Message createWorldDataMessage(int i, boolean z) {
        Message message = new Message(UIHandler.EVENT_COUNTRY_MAIN_MENU_ASSIGN);
        message.putShort((short) GameWorld.getCurMapID());
        message.putBoolean(z);
        message.putInt(i);
        short[] requireMapImageAndPlList = (i & 8192) != 0 ? ResourceHandler.getRequireMapImageAndPlList() : null;
        if (requireMapImageAndPlList == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) requireMapImageAndPlList.length);
            for (short s : requireMapImageAndPlList) {
                message.putShort(s);
            }
        }
        message.putByte((byte) 0);
        return message;
    }

    public static Message createSetRebornMapMsg(int i) {
        Message message = new Message(10517);
        message.putShort((short) i);
        return message;
    }

    private static final void processSetRebornMapMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        }
    }

    public static Message createJumpMapMessage(int i, byte b, byte b2, int i2) {
        Message message = new Message(UIHandler.EVENT_COUNTRY_MAIN_MENU_POINT);
        message.putShort((short) i);
        message.putByte(b);
        message.putByte(b2);
        message.putInt(i2);
        return message;
    }

    public static Message createJumpCityMessage(int i, int i2) {
        Message message = new Message(10510);
        message.putInt(i);
        message.putInt(i2);
        return message;
    }

    public static Message createBrowseCityInfoMsg(int i) {
        Message message = new Message(10511);
        message.putInt(i);
        return message;
    }

    private static final void processBrowseCityInfoMsg(Message message) {
        if (message.getByte() < 0) {
            WorldMessage.addPromptMsg(PowerString.makeColorString(message.getString(), 16711680));
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createModifyCityNameMsg(int i, String str) {
        Message message = new Message(10513);
        message.putInt(i);
        message.putString(str);
        return message;
    }

    public static Message createModifyCitySignMsg(int i, String str) {
        Message message = new Message(10514);
        message.putInt(i);
        message.putString(str);
        return message;
    }

    public static Message createGetCityMoneyMsg(int i) {
        Message message = new Message(10512);
        message.putInt(i);
        return message;
    }

    private static final void processCityHandlerMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    private static final void processCityCountryReflashMsg(Message message) {
        if (GameWorld.getCurMapID() == message.getInt()) {
            worldReflashType = WORLD_REFLASH_BASE;
        }
    }

    private static final void processMapUpdateMsg(Message message) {
        int i = message.getInt();
        byte b = message.getByte();
        byte b2 = message.getByte();
        if (GameWorld.getCurMapID() == i) {
            Player player = GameWorld.myPlayer;
            if (player != null) {
                player.setPosition(b, b2);
                return;
            }
            return;
        }
        worldReflashType = WORLD_REFLASH_BASE;
    }

    public static Message createAttrAddMessage(Vector vector) {
        if (vector == null) {
            return null;
        }
        Message message = new Message(UIHandler.EVENT_ALL_MENU_PK);
        message.putByte((byte) vector.size());
        for (int i = 0; i < vector.size(); i++) {
            short[] sArr = (short[]) vector.elementAt(i);
            if (sArr != null) {
                message.putShort(sArr[0]);
                message.putInt(sArr[1]);
            }
        }
        return message;
    }

    public static Message createPlayerBagMessage(byte b, byte b2, Item item, short s) {
        return createPlayerBagMessage(b, b2, item, s, false);
    }

    public static Message createPlayerBagMessage(byte b, byte b2, Item item, short s, boolean z) {
        return createPlayerBagMessage(b, b2, item, s, z, 1);
    }

    public static Message createPlayerBagMessage(byte b, byte b2, Item item, short s, boolean z, int i) {
        if (item == null) {
            return null;
        }
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_LIST_WINDOW);
        message.putByte(b);
        message.putByte(b2);
        message.putShort(item.slotPos);
        if (b2 == 1) {
            message.putByte((byte) s);
        } else if (b2 == 4) {
            message.putInt(item.id);
        } else if (b2 == 6 || item.isPetCanUseItem()) {
            message.putShort(s);
        }
        message.putBoolean(z);
        if (b2 == 8) {
            message.putInt(i);
        }
        return message;
    }

    public static Message createIdentifyAsk(byte b, short s, int i, boolean z, boolean z2) {
        Message message = new Message(12015);
        message.putByte(b);
        message.putShort(s);
        message.putInt(i);
        message.putBoolean(z);
        message.putBoolean(z2);
        return message;
    }

    private static final void processIdentifyAsk(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createEnterLocalBattle() {
        return new Message(12501);
    }

    public static Message createEnterRemoteBattle(int i) {
        Message message = new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_NAME);
        message.putShort((short) i);
        return message;
    }

    public static Message createFightSeeInterMsg(int i) {
        Message message = new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_COUNT);
        message.putInt(i);
        return message;
    }

    public static Message createFightSeeQuitMsg() {
        return new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_COMMENT);
    }

    public static Message createBattlePlan(byte b, byte[] bArr, byte[] bArr2) {
        Message message = new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_LEVEL);
        message.putByte(b);
        message.putBytes(bArr);
        if (bArr2 == null) {
            message.putBoolean(false);
        } else {
            message.putBoolean(true);
            message.putBytes(bArr2);
        }
        return message;
    }

    public static Message createBattleUpdate(byte b) {
        Message message = new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_JOB);
        message.putByte(b);
        return message;
    }

    public static Message createInviteTeamMsg(byte b, int i) {
        Message message = new Message(UIHandler.EVENT_WARBUFF_LIST_WINDOW);
        message.putInt(i);
        message.putByte(b);
        return message;
    }

    public static Message createPKAskMsg(int i) {
        Message message = new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_DESC);
        message.putInt(i);
        return message;
    }

    public static Message createSelfLeaveTeamMsg() {
        return new Message(13507);
    }

    public static Message createSetTeamMsg(byte b, int i) {
        Message message = new Message(UIHandler.EVENT_WARBUFF_LIB2);
        message.putByte(b);
        if (b == 1) {
            message.putByte((byte) i);
        } else if (b == 2 || b == 4) {
            message.putInt(i);
        }
        return message;
    }

    public static Message createPlayerEvent(int i, byte b) {
        Message message = new Message(UIHandler.EVENT_COUNTRY_MAIN_MENU_LIB_BUTTON);
        message.putInt(i);
        message.putByte(b);
        return message;
    }

    public static Message createChangeSettingMessgae(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_MENU_SEND_MAIL);
        message.putInt(i);
        return message;
    }

    public static Message createBrowseSkillShop(short s) {
        Message message = new Message(UIHandler.EVENT_WARTOP_TAB_WINDOW);
        message.putShort(s);
        return message;
    }

    public static Message createDropSkill(int i, byte b) {
        Message message = new Message(UIHandler.EVENT_WARTOP_TAB_COUNTRYPLAYER);
        message.putInt(i);
        message.putByte(b);
        return message;
    }

    public static Message createDropSkillOneLevel(int i, byte b) {
        Message message = new Message(UIHandler.EVENT_WARTOP_TITLE_PANEL_COUNTRY);
        message.putInt(i);
        message.putByte(b);
        return message;
    }

    private static final void processDropSkill(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createAutoSkillMsg(Player player, int i, boolean z) {
        Message message = new Message(UIHandler.EVENT_WARTOP_TAB_COUNTRY);
        if (!z) {
            message.setType(ProtocolDefine.CG_SKILL_AUTO_INVALID);
        }
        message.putByte((player == null || player.getType() != 4) ? (byte) 0 : (byte) 1);
        message.putInt(i);
        return message;
    }

    private static final void processAutoSkill(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createLearnSkill(short s, Skill skill) {
        if (skill == null) {
            return null;
        }
        boolean zIsCountrySkillShop = Define.isCountrySkillShop(s);
        Message message = new Message(UIHandler.EVENT_WARTOP_TAB_PLAYER);
        message.putShort(s);
        message.putInt(skill.id);
        message.putByte(skill.level);
        message.putBoolean(zIsCountrySkillShop);
        if (zIsCountrySkillShop) {
            message.putInt(skill.money1);
            message.putInt(skill.money2);
            message.putInt(skill.money3);
        }
        return message;
    }

    public static Message createGetMissionDataMsg(short s) {
        Message message = new Message(14501);
        message.putShort(s);
        int size = GameWorld.monsterGroupList.size();
        short[] sArr = new short[size];
        Enumeration enumerationKeys = GameWorld.monsterGroupList.keys();
        int i = 0;
        while (enumerationKeys.hasMoreElements()) {
            sArr[i] = ((Integer) enumerationKeys.nextElement()).shortValue();
            i++;
        }
        message.putByte((byte) size);
        for (int i2 = 0; i2 < size; i2++) {
            message.putShort(sArr[i2]);
        }
        int size2 = GameWorld.monsterList.size();
        short[] sArr2 = new short[size2];
        Enumeration enumerationKeys2 = GameWorld.monsterList.keys();
        int i3 = 0;
        while (enumerationKeys2.hasMoreElements()) {
            sArr2[i3] = ((Integer) enumerationKeys2.nextElement()).shortValue();
            i3++;
        }
        message.putByte((byte) size2);
        for (int i4 = 0; i4 < size2; i4++) {
            message.putShort(sArr2[i4]);
        }
        return message;
    }

    private static final void processGetMissionDataMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            message.reset();
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createTastAcceptMsg(short s, short s2) {
        Message message = new Message(14502);
        message.putShort(s);
        message.putShort(s2);
        return message;
    }

    private static final void processTastAcceptMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            processMissionNPCStatus(message);
            setMsgTag(14502, message);
        }
    }

    public static Message createTaskDeliverMsg(short s, short s2, int i) {
        Message message = new Message(14503);
        message.putShort(s);
        message.putShort(s2);
        message.putInt(i);
        return message;
    }

    private static final void processTaskDeliverMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        processMissionNPCStatus(message);
        processMissionReward(GameWorld.myPlayer, Mission.doingMissionID, message);
        setMsgTag(14503, message);
    }

    private static final void processMissionTeamDeliver(Message message) {
        short s;
        Player player = GameWorld.myPlayer;
        if (player != null && (s = message.getShort()) >= 0) {
            processMissionNPCStatus(message);
            processMissionReward(player, s, message);
            Mission missionById = player.getMissionById(s);
            if (missionById != null) {
                int i = GameCanvas.SCREEN_WIDTH / Utilities.FONT_WIDTH;
                String strManageString = Utilities.manageString(GameText.STR_TEAM_MISSION_TO_MEM, new String[]{missionById.name, missionById.dialogStartFinish});
                int i2 = i * 2;
                if (strManageString.length() > i2) {
                    WorldMessage.addSystemChat(strManageString.substring(0, i2) + "...");
                }
                ChatMsg.addChatMsg(new ChatMsg(6, -1, "", strManageString, (byte) 0), false);
                player.deleteMission(missionById);
            }
            GameWorld.checkNPCRelaMissions(false);
            if (player.isMember()) {
                UIHandler.alertMessage(GameText.STR_MEMBER_MAIL_TASK);
            }
        }
    }

    private static final void processMissionTeamMemberAccept(Message message) {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        processMissionNPCStatus(message);
        if (message.getBoolean()) {
            short s = message.getShort();
            if (s < 0) {
                return;
            } else {
                processMissionReward(player, s, message);
            }
        } else {
            Mission missionFromBytes = Mission.fromBytes(message.getBytes());
            player.addMission(missionFromBytes);
            int i = GameCanvas.SCREEN_WIDTH / Utilities.FONT_WIDTH;
            String strManageString = Utilities.manageString(GameText.STR_TEAM_ACCEPT_MISSION_TO_MEM, new String[]{missionFromBytes.name, missionFromBytes.desc});
            int i2 = i * 2;
            if (strManageString.length() > i2) {
                WorldMessage.addSystemChat(strManageString.substring(0, i2) + "...");
            }
            ChatMsg.addChatMsg(new ChatMsg(6, -1, "", strManageString, (byte) 0), false);
        }
        GameWorld.checkNPCRelaMissions(false);
    }

    private static final void processMissionNPCStatus(Message message) {
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            byte b2 = message.getByte();
            byte b3 = message.getByte();
            NPC npcByID = GameWorld.getNpcByID(b2, false);
            if (npcByID != null) {
                npcByID.setSign(b3);
            }
        }
    }

    public static void processUpLevelMsg(Message message, Player player, StringBuffer stringBuffer) {
        if (message == null || player == null) {
            return;
        }
        int i = message.getInt();
        if (i > 0) {
            player.addValue(0, i);
            stringBuffer.append(Utilities.manageString(GameText.STR_UPDATE_LV_EXP, i + ""));
        }
        byte b = message.getByte();
        if (b > 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONG_UPDATE_LV, ((int) b) + ""));
            player.addValue(106, b);
            int i2 = message.getInt();
            int i3 = message.getInt();
            player.addValue(Model.SET_EXP, i2);
            player.addValue(Model.SET_EXPMAX, i3);
            short s = message.getShort();
            if (s > 0) {
                player.addValue(5, s);
                if (stringBuffer != null) {
                    stringBuffer.append(PowerString.makeColorString(GameText.STR_SP_POINT, 16776960) + ((int) s) + "\n");
                }
            }
            byte b2 = message.getByte();
            if (b2 > 0) {
                player.addValue(4, b2);
                if (stringBuffer != null) {
                    stringBuffer.append(PowerString.makeColorString(GameText.STR_CP_POINT, 16776960) + ((int) b2) + "\n");
                }
                player.setTabStatus(true, 16384);
            }
        }
        int i4 = message.getInt();
        if (i4 > 0) {
            player.addValue(119, i4);
            stringBuffer.append(Utilities.manageString(GameText.STR_UPDATE_LV_EXP2, i4 + ""));
        }
        byte b3 = message.getByte();
        if (b3 > 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONG_UPDATE_LV2, ((int) b3) + ""));
            player.addValue(118, b3);
            int i5 = message.getInt();
            int i6 = message.getInt();
            player.addValue(Model.SET_EXP2, i5);
            player.addValue(Model.SET_EXPMAX2, i6);
        }
        if (b > 0 || b3 > 0) {
            GameView.setLevelUPEffect();
            player.resumeHPMP();
            UIHandler.updateWorldPlayerInfoUI();
            UIHandler.updateWorldIconPoint();
            if (player.getType() == 3 && player.get(106) == 2) {
                if (!GameWorld.isLoginSetting(65536) || GameWorld.isLoginSetting(32)) {
                    return;
                }
                GameWorld.setGuide(20);
                return;
            }
            GameCanvas.setWorldEventFlag(1, true);
            if (player.getLevel() == 3 || player.getLevel() == 5) {
                UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            }
        }
    }

    public static final String processMissionReward(Player player, int i, Message message) {
        return processMissionReward(player, i, message, true);
    }

    public static final String processMissionReward(Player player, int i, Message message, boolean z) {
        if (player == null) {
            return "";
        }
        if (message.getBoolean()) {
            Mission.finishMission(player, (short) i);
        }
        PlayerBag playerBag = player.bag;
        if (playerBag == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        short s = message.getShort();
        int i2 = message.getInt();
        int i3 = message.getInt();
        if (s > 0) {
            player.addValue(11, -s);
        }
        if (i2 > 0) {
            player.addValue(12, -i2);
        }
        if (i3 > 0) {
            player.addValue(13, -i3);
        }
        int i4 = message.getInt();
        if (i4 > 0) {
            player.addValue(12, i4);
            stringBuffer.append(PowerString.makeColorString(Model.getMoneyText(12) + i4 + " ", 16776960));
        }
        int i5 = message.getInt();
        if (i5 > 0) {
            player.addValue(13, i5);
            stringBuffer.append(PowerString.makeColorString(Model.getMoneyText(13) + i5 + " ", 16776960));
        }
        processUpLevelMsg(message, player, stringBuffer);
        if (message.getBoolean()) {
            parsePetReward(message, (Player) GameWorld.myPlayer.getPet(), stringBuffer);
        }
        byte b = message.getByte();
        for (int i6 = 0; i6 < b; i6++) {
            message.getInt();
            playerBag.removeBagItemByPos(Tool.byte2short(message.getByte()), message.getByte());
        }
        processAddItemMsg(message, 1);
        stringBuffer.append(message.getMsgInfo());
        if (message.getBoolean() && player.getId() == GameWorld.cityMasterId) {
            worldReflashType = WORLD_REFLASH_BASE;
        }
        if (message.getBoolean()) {
            int i7 = message.getInt();
            if (i7 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_REWARD_HONOR2, i7 + ""));
            }
            short s2 = message.getShort();
            if (s2 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_REWARD_CITY_PRO, ((int) s2) + ""));
            }
            short s3 = message.getShort();
            if (s3 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_REWARD_CITY_ARMY2, ((int) s3) + ""));
            }
            short s4 = message.getShort();
            if (s4 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_LAND2, ((int) s4) + ""));
            }
            short s5 = message.getShort();
            short s6 = message.getShort();
            if (s5 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_COUNTRY_PROSPERITY, ((int) s5) + (s6 <= 0 ? "" : PowerString.makeColorString("+" + ((int) s6), 65280))));
            }
            short s7 = message.getShort();
            if (s7 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_COUNTRY_PEOPLE, ((int) s7) + ""));
            }
            short s8 = message.getShort();
            if (s8 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_COUNTRY_WOOD, ((int) s8) + ""));
            }
            short s9 = message.getShort();
            if (s9 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_COUNTRY_STONE, ((int) s9) + ""));
            }
            short s10 = message.getShort();
            if (s10 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_COUNTRY_IRON, ((int) s10) + ""));
            }
            short s11 = message.getShort();
            if (s11 > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_COUNTRY_ARMY, ((int) s11) + ""));
            }
        }
        String string = stringBuffer.toString();
        if (z) {
            WorldMessage.addPointMsg(string, 0);
        }
        UIHandler.updateWorldPlayerInfoUI();
        return string;
    }

    public static Message createTaskAbandonMsg(short s) {
        Message message = new Message(14504);
        message.putShort(s);
        return message;
    }

    private static final void processTaskAbandonMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            processMissionNPCStatus(message);
            setMsgTag(14504, message);
        }
    }

    public static Message createBagRefreshMsg() {
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_QUIT);
        message.putInt(16);
        return message;
    }

    public static final void processBagRefreshMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            processDataBlockFlagMsg(message);
            setMsgTag(UIDefine.EVENT_COUNTRYBOSS_QUIT, message);
        }
    }

    public static Message createItemShopListMsg(short s) {
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_TIME);
        message.putShort(s);
        return message;
    }

    public static final void processItemShopListMsg(Message message) {
        if (message.getByte() != 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIDefine.EVENT_COUNTRYBOSS_TIME, message);
        }
    }

    public static Message createItemShopBuy(short s, ShopItem shopItem, int i) {
        boolean zIsCountryShop = Define.isCountryShop(s);
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_IROM);
        message.putShort(s);
        message.putInt(shopItem.id);
        message.putByte((byte) i);
        message.putBoolean(zIsCountryShop);
        if (zIsCountryShop) {
            message.putInt(shopItem.money1);
            message.putInt(shopItem.money2);
            message.putInt(shopItem.money3);
        }
        return message;
    }

    public static Message createItemShopSell(short s, int i, short s2, byte b) {
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_IROM_VALUE);
        message.putShort(s);
        message.putInt(i);
        message.putShort(s2);
        message.putByte(b);
        return message;
    }

    public static final void processItemShopSell(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        int i = message.getInt();
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        player.setMoneyByType(13, i);
        setMsgTag(UIDefine.EVENT_COUNTRYBOSS_IROM_VALUE, message);
    }

    public static Message createChatMsg(int i, String str, int i2) {
        return createChatMsg(i, str, i2, 0);
    }

    public static Message createChatMsg(int i, String str, int i2, int i3) {
        Message message = new Message(13509);
        message.putByte((byte) i);
        message.putString(str);
        message.putByte((byte) i3);
        if (i == 5) {
            message.putInt(i2);
        }
        return message;
    }

    private static final void processChatSubmit(Message message) {
        PlayerBag playerBag;
        Item item;
        short s = message.getShort();
        if (GameWorld.myPlayer == null || (playerBag = GameWorld.myPlayer.bag) == null || !playerBag.isValidBagPos(s) || (item = playerBag.getItem(s)) == null) {
            return;
        }
        if (item.id == 40017 || item.id == 42016) {
            playerBag.removeBagItemByPos(s, 1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x0143  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151 A[LOOP:1: B:49:0x014c->B:51:0x0151, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0166  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182 A[LOOP:2: B:58:0x017d->B:60:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0195  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01af  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00ec, please report this as an issue */
    private static final void processChatMessageReceive(Message message) {
        int i;
        int i2;
        String name;
        short s;
        int i3;
        ChatMsg chatMsg;
        ChatMsg chatMsg2;
        int i4;
        int i5;
        int i6;
        Tool.debug("接收聊天信息");
        int i7 = 0;
        for (int i8 = message.getByte() & 255; i7 < i8; i8 = i8) {
            int i9 = message.getInt();
            String string = message.getString();
            short s2 = message.getShort();
            String string2 = message.getString();
            byte b = message.getByte();
            if (GameWorld.isQQVip) {
                if (b > 50) {
                    i6 = b + 1;
                } else if (b > 0) {
                    i6 = b + 10;
                }
                b = (byte) i6;
            }
            byte b2 = b;
            byte b3 = message.getByte();
            byte b4 = message.getByte();
            byte b5 = message.getByte();
            byte b6 = message.getByte();
            String string3 = message.getString();
            short type = message.getType();
            Tool.debug("接收聊天信息 msgType=" + ((int) type));
            if (type != 13550) {
                if (type != 13554) {
                    i2 = 2;
                    switch (type) {
                        case 13510:
                            if (Tool.isBit(8192, s2)) {
                                i = 11;
                                string = "";
                            } else {
                                name = string;
                                i2 = 1;
                            }
                            break;
                        case 13511:
                            Model model = GameWorld.getModel(i9);
                            name = model != null ? model.getName() : string;
                            break;
                        case 13512:
                            i = 3;
                            break;
                        case 13513:
                            Model model2 = GameWorld.getModel(i9);
                            name = model2 != null ? model2.getName() : string;
                            i2 = 4;
                            break;
                        case 13514:
                            if (i9 != GameWorld.getPlayerID()) {
                                Model model3 = new Model(i9, string);
                                model3.setVipLevel(b2);
                                model3.setVipLevel2(b3);
                                model3.setVipLevel3(b4);
                                model3.setVip2LevelOverdue(b5);
                                model3.setMaxVIP(b6);
                                model3.setRemark(string3);
                                ChatMsg.addTempTalkModel(model3);
                                if (!Tool.isBit(2, s2)) {
                                    GameWorld.setModelSetting(GameWorld.myPlayer, 32768, true);
                                }
                            }
                            i = 5;
                            break;
                        case 13515:
                            i2 = 6;
                            break;
                        default:
                            name = string;
                            i2 = 1;
                            break;
                    }
                } else {
                    name = string;
                    i2 = 8;
                }
                Tool.debug("flag:" + ((int) s2));
                if (string2.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                    i3 = 32768;
                    chatMsg = new ChatMsg(i2, i9, name, PowerString.makeIconString(1, 45) + "语音", b2, string2);
                    s = type;
                } else {
                    s = type;
                    i3 = 32768;
                    chatMsg = new ChatMsg(i2, i9, name, string2, b2);
                }
                chatMsg2 = chatMsg;
                chatMsg2.flag = s2;
                chatMsg2.setVipLevel2(b3);
                chatMsg2.setVipLevel3(b4);
                chatMsg2.setVip2LevelOverdue(b5);
                chatMsg2.setMaxVIP(b6);
                chatMsg2.setRemark(string3);
                if (Tool.isBit(4, s2)) {
                    chatMsg2.itemIDList = new short[message.getByte()];
                    for (i5 = 0; i5 < chatMsg2.itemIDList.length; i5++) {
                        chatMsg2.itemIDList[i5] = Tool.byte2short(message.getByte());
                    }
                }
                if (Tool.isBit(i3, s2)) {
                    chatMsg2.luckMoneyID = message.getLong();
                }
                if (Tool.isBit(8, s2)) {
                    chatMsg2.missionIDList = new short[message.getByte()];
                    for (i4 = 0; i4 < chatMsg2.missionIDList.length; i4++) {
                        chatMsg2.missionIDList[i4] = message.getShort();
                    }
                }
                if (Tool.isBit(128, s2)) {
                    chatMsg2.countryID = message.getInt();
                }
                if (Tool.isBit(64, s2)) {
                    WorldMessage.addNoticeMsg(chatMsg2.getFullText());
                    ChatMsg.addChatMsg(chatMsg2, false);
                } else if (s != 13513 || s == 13514) {
                    WorldMessage.addPromptMsg(chatMsg2.getFullText());
                    ChatMsg.addChatMsg(chatMsg2, false);
                } else {
                    ChatMsg.addChatMsg(chatMsg2);
                }
                i7++;
            } else {
                i = 7;
            }
            i2 = i;
            Tool.debug("flag:" + ((int) s2));
            if (string2.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                i3 = 32768;
                chatMsg = new ChatMsg(i2, i9, name, PowerString.makeIconString(1, 45) + "语音", b2, string2);
                s = type;
            } else {
                s = type;
                i3 = 32768;
                chatMsg = new ChatMsg(i2, i9, name, string2, b2);
            }
            chatMsg2 = chatMsg;
            chatMsg2.flag = s2;
            chatMsg2.setVipLevel2(b3);
            chatMsg2.setVipLevel3(b4);
            chatMsg2.setVip2LevelOverdue(b5);
            chatMsg2.setMaxVIP(b6);
            chatMsg2.setRemark(string3);
            if (Tool.isBit(4, s2)) {
                chatMsg2.itemIDList = new short[message.getByte()];
                while (i5 < chatMsg2.itemIDList.length) {
                    chatMsg2.itemIDList[i5] = Tool.byte2short(message.getByte());
                }
            }
            if (Tool.isBit(i3, s2)) {
                chatMsg2.luckMoneyID = message.getLong();
            }
            if (Tool.isBit(8, s2)) {
                chatMsg2.missionIDList = new short[message.getByte()];
                while (i4 < chatMsg2.missionIDList.length) {
                    chatMsg2.missionIDList[i4] = message.getShort();
                }
            }
            if (Tool.isBit(128, s2)) {
                chatMsg2.countryID = message.getInt();
            }
            if (Tool.isBit(64, s2)) {
                WorldMessage.addNoticeMsg(chatMsg2.getFullText());
                ChatMsg.addChatMsg(chatMsg2, false);
            } else if (s != 13513) {
                WorldMessage.addPromptMsg(chatMsg2.getFullText());
                ChatMsg.addChatMsg(chatMsg2, false);
            } else {
                WorldMessage.addPromptMsg(chatMsg2.getFullText());
                ChatMsg.addChatMsg(chatMsg2, false);
            }
            i7++;
        }
    }

    private static final void processServerChatMessageReceive(Message message) {
        ChatMsg chatMsg;
        int i;
        Tool.debug("接收跨服聊天信息");
        int i2 = message.getByte() & 255;
        for (int i3 = 0; i3 < i2; i3++) {
            String string = message.getString();
            int i4 = message.getInt();
            String string2 = message.getString();
            String string3 = message.getString();
            String string4 = message.getString();
            short s = message.getShort();
            byte b = message.getByte();
            if (GameWorld.isQQVip) {
                if (b > 50) {
                    i = b + 1;
                } else if (b > 0) {
                    i = b + 10;
                }
                b = (byte) i;
            }
            byte b2 = b;
            byte b3 = message.getByte();
            byte b4 = message.getByte();
            byte b5 = message.getByte();
            byte b6 = message.getByte();
            if (string3.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                chatMsg = new ChatMsg(8, i4, string2, PowerString.makeIconString(1, 45) + "语音", b2, string3);
            } else {
                chatMsg = new ChatMsg(8, i4, string2, string3, b2);
            }
            chatMsg.flag = s;
            chatMsg.setRemark(string4);
            chatMsg.serverName = string;
            chatMsg.setVipLevel2(b3);
            chatMsg.setVipLevel3(b4);
            chatMsg.setVip2LevelOverdue(b5);
            chatMsg.setMaxVIP(b6);
            ChatMsg.addChatMsg(chatMsg);
        }
    }

    public static final void processPetChangeNotifyMsg(Message message) {
        Model model = GameWorld.getModel(message.getInt());
        if (model == null || model.getId() == GameWorld.getPlayerID()) {
            return;
        }
        Model modelFromBytesOtherPlayer = MyPet.fromBytesOtherPlayer(message, model);
        if (modelFromBytesOtherPlayer != null) {
            modelFromBytesOtherPlayer.refreshWorldSprite();
        }
        model.setPet(modelFromBytesOtherPlayer);
    }

    public static Message createMailListMsg(int i, byte b, short s) {
        Message message = new Message(UIHandler.EVENT_ALL_MENU_SEE_SHOP);
        message.putByte((byte) i);
        message.putByte(b);
        message.putShort(s);
        return message;
    }

    public static final void processMailListMsg(Message message) {
        if (message.getShort() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            message.reset();
            setMsgTag(UIHandler.EVENT_ALL_MENU_SEE_SHOP, message);
        }
    }

    public static Message createMailDetailMsg(long j) {
        Message message = new Message(UIHandler.EVENT_ALL_MENU_INVITE_TEAM);
        message.putLong(j);
        return message;
    }

    public static final void processMailDetailMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIHandler.EVENT_ALL_MENU_INVITE_TEAM, message);
        }
    }

    public static Message createMailSendByID(Mail mail, int i) {
        return createMailSendMsg(mail, (byte) 1, i, null, null);
    }

    public static Message createMailSendByName(Mail mail, String str) {
        return createMailSendMsg(mail, (byte) 2, -1, str, null);
    }

    public static Message createMailSendByUID(Mail mail, String str) {
        return createMailSendMsg(mail, (byte) 3, -1, null, str);
    }

    public static Message createMailSendMsg(Mail mail, byte b, int i, String str, String str2) {
        byte b2;
        if (mail == null) {
            return null;
        }
        Message message = new Message(UIHandler.EVENT_ALL_MENU_JOIN_TEAM);
        message.putString(mail.getContent());
        message.putInt(mail.money1);
        message.putInt(mail.money2);
        message.putInt(mail.money3);
        message.putInt(mail.reqMoney1);
        message.putInt(mail.reqMoney2);
        message.putInt(mail.reqMoney3);
        Item[] itemArr = mail.attachItem;
        if (itemArr == null || itemArr.length <= 0) {
            b2 = 0;
        } else {
            b2 = 0;
            for (Item item : itemArr) {
                if (item != null) {
                    b2 = (byte) (b2 + 1);
                }
            }
        }
        message.putByte(b2);
        if (b2 > 0) {
            for (Item item2 : itemArr) {
                if (item2 != null) {
                    message.putShort(item2.slotPos);
                    message.putInt(item2.id);
                    message.putByte((byte) item2.quantity);
                }
            }
        }
        if (b == 3) {
            i = Define.getIdByAreaID(str2, GameWorld.getPlayerID());
            b = 1;
        }
        message.putByte(b);
        if (b == 1) {
            message.putInt(i);
        } else if (b == 2) {
            message.putString(str);
        }
        return message;
    }

    public static final void processMailSendMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIHandler.EVENT_ALL_MENU_JOIN_TEAM, message);
        }
    }

    public static final void processMailNotifyMsg(Message message) {
        long j = message.getLong();
        String string = message.getString();
        GameWorld.setModelSetting(GameWorld.myPlayer, 8192, true);
        GameWorld.addPlayerEvent(ObjectData.fromPlayerEventBytes((int) j, 0, (byte) 100, System.currentTimeMillis() + 120000, GameText.getText(86), string, "", ""));
    }

    public static Message createMailSendGMMsg(int i, String str) {
        Message message = new Message(UIHandler.EVENT_ALL_MENU_SEE_INFO);
        message.putByte((byte) i);
        message.putString(str);
        return message;
    }

    public static final void processMailSendGMMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIHandler.EVENT_ALL_MENU_SEE_INFO, message);
        }
    }

    public static Message createMailAttachMsg(Mail mail, int i) {
        if (mail == null) {
            return null;
        }
        Message message = new Message(UIHandler.EVENT_ALL_MENU_DEL_RELATION);
        message.putLong(mail.id);
        message.putBoolean(mail.isTypeBit(64));
        message.putBoolean(true);
        message.putInt(i);
        return message;
    }

    public static final void processMailAttachMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        player.setMoneyByType(11, message.getInt(), stringBuffer);
        player.setMoneyByType(12, message.getInt(), stringBuffer);
        player.setMoneyByType(13, message.getInt(), stringBuffer);
        message.addTempSb(stringBuffer.toString());
        processAddItemMsg(message, 3);
        setMsgTag(UIHandler.EVENT_ALL_MENU_DEL_RELATION, message);
    }

    public static Message createMailBackMsg(long j) {
        Message message = new Message(UIHandler.EVENT_ALL_DEL_TEAM);
        message.putLong(j);
        return message;
    }

    public static final void processMailBackMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIHandler.EVENT_ALL_DEL_TEAM, message);
        }
    }

    public static Message createMailDeleteMsg(long j) {
        Message message = new Message(UIHandler.EVENT_ALL_LEAVE_TEAM);
        message.putLong(j);
        return message;
    }

    public static final void processMailDeleteMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(UIHandler.EVENT_ALL_LEAVE_TEAM, message);
        }
    }

    public static Message createPetSeeMsg(short s) {
        Message message = new Message(15502);
        message.putShort(s);
        return message;
    }

    public static void processPetSeeMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(GameText.getText(14), message.getString(), true);
        } else {
            setMsgTag(15502, message);
        }
    }

    public static Message createMercenaryListMsg(short s, byte b, short s2) {
        Message message = new Message(15503);
        message.putShort(s);
        message.putByte(b);
        message.putShort(s2);
        return message;
    }

    public static final void processMercenaryListMsg(Message message) {
        setMsgTag(15503, message);
    }

    public static Message createMercenaryInfoMsg(short s) {
        Message message = new Message(15504);
        message.putShort(s);
        return message;
    }

    public static final void processMercenaryInfoMsg(Message message) {
        if (message.getInt() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(15504, message);
        }
    }

    public static Message createMercenaryMyInfoMsg(int i, short s) {
        Message message = new Message(15507);
        message.putInt(i);
        message.putShort(s);
        return message;
    }

    public static final void processMercenaryMyInfoMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(15507, message);
        }
    }

    public static Message createMercenaryBuyMsg(short s, Mercenary mercenary, boolean z) {
        boolean zIsCountrySoldierShop = Define.isCountrySoldierShop(s);
        Message message = new Message(15505);
        message.putShort(s);
        message.putShort(mercenary.groupId);
        message.putBoolean(z);
        message.putBoolean(zIsCountrySoldierShop);
        if (zIsCountrySoldierShop) {
            message.putInt(mercenary.money1);
            message.putInt(mercenary.money2);
            message.putInt(mercenary.money3);
        }
        return message;
    }

    public static final void processMercenaryNotifyMsg(Message message) {
        Model model;
        int i = message.getInt();
        if (i == GameWorld.getPlayerID() || (model = GameWorld.getModel(i)) == null) {
            return;
        }
        int i2 = message.getInt();
        if (message.getByte() == 2) {
            Mercenary mercenary = new Mercenary();
            mercenary.groupId = (short) i2;
            Mercenary.fromBytesSimpleData(message, mercenary);
            mercenary.setPlayerSprite(mercenary.createSprite(false));
            model.addMercenary(mercenary);
            return;
        }
        model.removeMercenary(model.getMercenaryById(i2));
    }

    public static Message createMercenaryMyListMsg() {
        return new Message(15506);
    }

    public static final void processMercenaryMyListMsg(Message message) {
        processMyMercenaryCheck(message);
        setMsgTag(15506, message);
    }

    public static final void processMyMercenaryCheck(Message message) {
        Model mercenaryById;
        Player player = GameWorld.myPlayer;
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            message.getBoolean();
            short s = message.getShort();
            String string = message.getString();
            if (player != null && (mercenaryById = player.getMercenaryById(s)) != null) {
                player.removeMercenary(mercenaryById);
                WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_MERCENARY_TIME_OUT, string));
            }
        }
    }

    public static Message createMercenarySetStatusMsg(short s, boolean z, byte b) {
        Message message = new Message(15508);
        message.putShort(s);
        message.putBoolean(z);
        message.putByte(b);
        return message;
    }

    public static final void processMercenarySetStatusMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(15508, message);
        }
    }

    public static Message createMercenaryDelMsg(short s) {
        Message message = new Message(15510);
        message.putShort(s);
        return message;
    }

    public static final void processMercenaryDelMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(15510, message);
        }
    }

    public static final void processPlayerTrunMonsterNotifyMsg(Message message) {
        int i = message.getInt();
        short s = message.getShort();
        Model model = GameWorld.getModel(i);
        if (model == null) {
            return;
        }
        model.setIconpet1(s);
        model.refreshWorldSprite();
    }

    public static Message createPlayerEnchantShopStartMsg(String str, Vector vector) {
        Player player;
        if (vector == null || vector.size() < 0 || (player = GameWorld.myPlayer) == null) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            Item item = (Item) vector.elementAt(i2);
            if (!(item instanceof ShopItem)) {
                return null;
            }
            ShopItem shopItem = (ShopItem) item;
            if (shopItem != null) {
                i += shopItem.powerValue1 * shopItem.quantity;
            }
        }
        if (i > player.getEnchantValue()) {
            UIHandler.alertMessage(GameText2.STR_ENCHANT_START_FAIL);
            return null;
        }
        Message message = new Message(11522);
        message.putString(str);
        message.putInt(player.getEnchantValue() - i);
        byte size = (byte) vector.size();
        message.putByte(size);
        for (int i3 = 0; i3 < size; i3++) {
            ShopItem shopItem2 = (ShopItem) vector.elementAt(i3);
            if (shopItem2 == null) {
                return null;
            }
            message.putInt(shopItem2.id);
            message.putByte((byte) shopItem2.quantity);
            message.putShort(shopItem2.slotPos);
            message.putInt(shopItem2.money1);
            message.putInt(shopItem2.money3);
        }
        return message;
    }

    public static Message createPlayerShopStartMsg(String str, Vector vector) {
        if (vector == null || vector.size() < 0) {
            return null;
        }
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_ROCK);
        message.putString(str);
        byte size = (byte) vector.size();
        message.putByte(size);
        for (int i = 0; i < size; i++) {
            ShopItem shopItem = (ShopItem) vector.elementAt(i);
            if (shopItem == null) {
                return null;
            }
            message.putInt(shopItem.id);
            message.putByte((byte) shopItem.quantity);
            message.putShort(shopItem.slotPos);
            message.putInt(shopItem.money1);
            message.putInt(shopItem.money3);
        }
        return message;
    }

    public static final void processPlayerEnchantShopStartMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(11522, message);
        }
    }

    public static Message createPlayerEnchantShopEndMsg() {
        return new Message(11523);
    }

    public static final void processPlayerEnchantShopEndMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        player.setMoneyByType(11, message.getInt());
        player.setMoneyByType(13, message.getInt());
        StringBuffer stringBuffer = new StringBuffer();
        String strShowPlayerShopRecordMsg = showPlayerShopRecordMsg(message);
        int i = message.getInt();
        if (Tool.isNullText(strShowPlayerShopRecordMsg)) {
            stringBuffer.append(GameText.STR_PLAYER_SHOP_SELL_NULL);
        } else {
            stringBuffer.append(strShowPlayerShopRecordMsg);
        }
        if (i > 0) {
            stringBuffer.append(Utilities.manageString(GameText2.STR_ENCHANT_SHOP_USE_ENCNANT, i + ""));
        }
        player.setShopMode(false);
        PlayerBag.clearBagAllItemStatus(player, 2);
        PlayerBag.clearBagAllItemStatus(player, 0);
        GameWorld.shopList = null;
        UIHandler.alertMessage(GameText.STR_PLAYER_SHOP_OVER, stringBuffer.toString());
        UIHandler.updateWorldIconPoint();
        setMsgTag(11523, message);
    }

    public static Message createPlayerEnchantShopRecordMsg() {
        return new Message(11526);
    }

    public static final void processPlayerEnchantShopRecordMsg(Message message) {
        setMsgTag(11526, message);
    }

    public static final void processPlayerShopStartMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(UIDefine.EVENT_COUNTRYBOSS_ROCK, message);
        }
    }

    public static Message createPlayerShopEndMsg() {
        return new Message(UIDefine.EVENT_COUNTRYBOSS_ROCK_VALUE);
    }

    public static final void processPlayerShopEndMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        player.setMoneyByType(11, message.getInt());
        player.setMoneyByType(13, message.getInt());
        StringBuffer stringBuffer = new StringBuffer();
        String strShowPlayerShopRecordMsg = showPlayerShopRecordMsg(message);
        if (Tool.isNullText(strShowPlayerShopRecordMsg)) {
            stringBuffer.append(GameText.STR_PLAYER_SHOP_SELL_NULL);
        } else {
            stringBuffer.append(strShowPlayerShopRecordMsg);
        }
        player.setShopMode(false);
        PlayerBag.clearBagAllItemStatus(player, 2);
        PlayerBag.clearBagAllItemStatus(player, 0);
        GameWorld.shopList = null;
        UIHandler.alertMessage(GameText.STR_PLAYER_SHOP_OVER, stringBuffer.toString());
        UIHandler.updateWorldIconPoint();
        setMsgTag(UIDefine.EVENT_COUNTRYBOSS_ROCK_VALUE, message);
    }

    public static final void processPlayerEnchantShopItemListMsg(Message message) {
        setMsgTag(11525, message);
    }

    public static Message createPlayerEnchantShopItemListMsg(int i) {
        Message message = new Message(11525);
        message.putInt(i);
        return message;
    }

    public static Message createPlayerShopItemListMsg(int i) {
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_WOOD_VALUE);
        message.putInt(i);
        return message;
    }

    public static final void processPlayerShopItemListMsg(Message message) {
        setMsgTag(UIDefine.EVENT_COUNTRYBOSS_WOOD_VALUE, message);
    }

    public static Message createPlayerShopBuyMsg(int i, Item item) {
        if (item == null) {
            return null;
        }
        Message message = new Message(UIDefine.EVENT_COUNTRYBOSS_MONEY1);
        message.putInt(i);
        message.putShort(item.slotPos);
        message.putByte((byte) item.quantity);
        message.putInt(item.id);
        return message;
    }

    public static final void processPlayerShopBuyMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        player.setMoneyByType(11, message.getInt());
        player.setMoneyByType(13, message.getInt());
        setMsgTag(UIDefine.EVENT_COUNTRYBOSS_MONEY1, message);
    }

    public static final void processPlayerShopNotifyMsg(Message message) {
        PlayerBag playerBag;
        short s = message.getShort();
        message.getInt();
        byte b = message.getByte();
        int i = message.getInt();
        int i2 = message.getInt();
        boolean z = message.getBoolean();
        int i3 = z ? message.getInt() : 0;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return;
        }
        playerBag.removeBagItemByPos(s, b);
        GameWorld.removeShopListItem(GameWorld.shopList, s, b);
        player.addValue(11, i);
        player.addValue(13, i2);
        if (z) {
            player.setEnchantValue(player.getEnchantValue() - i3);
        }
        WorldMessage.addSystemChat(GameText.STR_PLAYER_SHOP_REPLACE);
    }

    public static Message createPlayerShopRecordMsg() {
        return new Message(UIDefine.EVENT_COUNTRYBOSS_MONEY1_VALUE);
    }

    public static final void processPlayerShopRecordMsg(Message message) {
        setMsgTag(UIDefine.EVENT_COUNTRYBOSS_MONEY1_VALUE, message);
    }

    public static String showPlayerShopRecordMsg(Message message) {
        String string;
        String string2;
        String strMakeColorString;
        short s = message.getShort();
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            string = "";
            if (i >= s) {
                break;
            }
            String string3 = message.getString();
            byte b = message.getByte();
            int i4 = message.getInt();
            i2 += i4;
            int i5 = message.getInt();
            i3 += i5;
            String string4 = message.getString();
            String string5 = message.getString();
            String str = string4 + "";
            StringBuilder sb = new StringBuilder();
            if (i4 > 0) {
                strMakeColorString = PowerString.makeColorString(GameText.STR_MONEY1 + i4, 16776960);
            } else {
                strMakeColorString = "";
            }
            sb.append(strMakeColorString);
            if (i5 > 0) {
                string = PowerString.makeColorString(GameText.STR_MONEY3 + i5, Utilities.COLOR_MONEY3);
            }
            sb.append(string);
            stringBuffer.append(Utilities.manageString(GameText.STR_PLAYER_SHOP_COST, new String[]{str, string5, sb.toString(), string3 + " x " + ((int) b)}));
            i++;
        }
        if (i2 > 0 || i3 > 0) {
            StringBuilder sb2 = new StringBuilder();
            if (i2 > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(PowerString.makeColorString(GameText.STR_MONEY1 + i2, 16776960));
                sb3.append(" ");
                string2 = sb3.toString();
            } else {
                string2 = "";
            }
            sb2.append(string2);
            if (i3 > 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(PowerString.makeColorString(GameText.STR_MONEY3 + i3, Utilities.COLOR_MONEY3));
                sb4.append(" ");
                string = sb4.toString();
            }
            sb2.append(string);
            stringBuffer.append(Utilities.manageString(GameText.STR_PLAYER_SHOP_ALL, sb2.toString()));
        }
        return stringBuffer.toString();
    }

    public static final void processPlayerShopHasNotifyMsg(Message message) {
        int i = message.getInt();
        String string = message.getString();
        byte b = message.getByte();
        Model model = GameWorld.getModel(i);
        if (model == null) {
            return;
        }
        model.shopName = string;
        model.setShoptype(b);
        model.setShopMode(true);
    }

    public static Message createGoodsSellSubmit(Item item, byte b, int i, int i2) {
        if (item == null) {
            return null;
        }
        Message message = new Message(13518);
        message.putShort(item.slotPos);
        message.putByte(b);
        message.putInt(item.id);
        message.putInt(i);
        message.putInt(i2);
        return message;
    }

    public static final void processGoodsSellSubmit(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            setMsgTag(13518, message);
        }
    }

    public static Message createGoodsSellRetrieve(long j) {
        Message message = new Message(13519);
        message.putLong(j);
        return message;
    }

    public static final void processGoodsSellRetrieve(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            processAddItemMsg(message);
            setMsgTag(13519, message);
        }
    }

    public static Message createGoodsSellList() {
        return new Message(13520);
    }

    public static final void processGoodsSellList(Message message) {
        setMsgTag(13520, message);
    }

    public static Message createGoodsSellFind(byte b, byte b2, byte b3, byte b4, byte b5, String str, short s, int i) {
        Message message = new Message(13516);
        message.putByte(b);
        message.putByte(b2);
        message.putByte(b3);
        message.putByte(b4);
        message.putByte(b5);
        message.putString(str);
        message.putShort(s);
        message.putInt(i);
        return message;
    }

    public static final void processGoodsSellFind(Message message) {
        if (message.getInt() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(13516, message);
        }
    }

    public static Message createGoodsSellBuy(long j) {
        Message message = new Message(13517);
        message.putLong(j);
        return message;
    }

    public static final void processGoodsSellBuy(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(message.getString());
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        processAddItemMsg(message);
        player.setMoneyByType(11, message.getInt());
        player.setMoneyByType(13, message.getInt());
        setMsgTag(13517, message);
    }

    public static Message createGoodsAutoProvide(Item item, int i, int[] iArr) {
        if (item == null || iArr == null) {
            return null;
        }
        Message message = new Message(13527);
        message.putShort(item.slotPos);
        message.putByte((byte) i);
        message.putInt(item.id);
        message.putInt(iArr[0]);
        message.putInt(iArr[1]);
        message.putByte(MoveWarehouse.currMoveWarehouse);
        return message;
    }

    public static final void processGoodsAutoProvide(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(13527, message);
        }
    }

    public static Message createGoodsProvideMsg(long j, int i) {
        Message message = new Message(13526);
        message.putLong(j);
        message.putShort((short) i);
        return message;
    }

    public static final void processGoodsProvideMsg(Message message) {
        PlayerBag playerBag;
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return;
        }
        byte b = message.getByte();
        short s = 0;
        for (int i = 0; i < b; i++) {
            short s2 = message.getShort();
            byte b2 = message.getByte();
            message.getInt();
            Item item = playerBag.getItem(s2);
            if (item != null) {
                int i2 = item.id;
            }
            s = (short) (s + b2);
            playerBag.removeBagItemByPos(s2, b2);
        }
        int i3 = message.getInt();
        int i4 = message.getInt();
        player.addValue(11, i3);
        player.addValue(13, i4);
        StringBuilder sb = new StringBuilder();
        sb.append((int) s);
        sb.append("");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i3 > 0 ? Model.getMoneyText(11) + i3 + " " : "");
        sb2.append(i4 > 0 ? Model.getMoneyText(13) + i4 + " " : "");
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_GOOD_PROVIDE_SUCCESS_INFO, new String[]{string, sb2.toString()}));
        setMsgTag(13526, message);
    }

    public static Message createGoodsPurchaseList(byte b, int i, byte b2, byte b3, short s, int i2) {
        Message message = new Message(13525);
        message.putByte(b);
        message.putInt(i);
        message.putByte(b2);
        message.putByte(b3);
        message.putShort(s);
        message.putInt(i2);
        return message;
    }

    public static final void processGoodsPurchaseList(Message message) {
        if (message.getInt() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(13525, message);
        }
    }

    public static Message createGoodsPurchaseMyList() {
        return new Message(13524);
    }

    public static final void processGoodsPurchaseMyList(Message message) {
        setMsgTag(13524, message);
    }

    public static Message createGoodsPurchaseGet(long j) {
        Message message = new Message(13523);
        message.putLong(j);
        return message;
    }

    public static final void processGoodsPurchaseGet(Message message) {
        short s = message.getShort();
        if (s < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        processAddItemMsg(message);
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_GOOD_PURCHASE_GET_INFO, ((int) s) + ""));
        setMsgTag(13523, message);
    }

    public static Message createGoodsPurchaseSubmit(int i, short s, int i2, int i3) {
        Message message = new Message(13521);
        message.putInt(i);
        message.putShort(s);
        message.putInt(i2);
        message.putInt(i3);
        return message;
    }

    public static final void processGoodsPurchaseSubmit(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(13521, message);
        }
    }

    public static Message createGoodsPurchaseCancel(long j) {
        Message message = new Message(13522);
        message.putLong(j);
        return message;
    }

    public static final void processGoodsPurchaseCancel(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(13522, message);
        }
    }

    public static Message createGoodsPurchaseTypeList(int i) {
        Message message = new Message(13528);
        message.putByte((byte) i);
        return message;
    }

    public static final void processGoodsPurchaseTypeList(Message message) {
        setMsgTag(13528, message);
    }

    public static Message createRelationList(byte b, byte b2, short s) {
        Message message = new Message(13529);
        message.putByte(b);
        message.putByte(b2);
        message.putShort(s);
        return message;
    }

    public static Message createRelationTutorList() {
        return new Message(UIHandler.EVENT_ALL_MENU_COUNTRY_PUBLISH_TASK);
    }

    public static final void processRelationList(Message message) {
        setMsgTag(13529, message);
    }

    public static final void processRelationTutorList(Message message) {
        setMsgTag(UIHandler.EVENT_ALL_MENU_COUNTRY_PUBLISH_TASK, message);
    }

    public static Message createRelationAddById(byte b, int i) {
        return createRelationAdd(b, (byte) 1, i, null, null);
    }

    public static Message createRelationAddByName(byte b, String str) {
        return createRelationAdd(b, (byte) 2, -1, str, null);
    }

    public static Message createRelationAddByUid(byte b, String str) {
        return createRelationAdd(b, (byte) 3, -1, null, str);
    }

    public static Message createRelationAdd(byte b, byte b2, int i, String str, String str2) {
        Message message = new Message(13530);
        message.putByte(b);
        message.putByte(b2);
        if (b2 == 1) {
            message.putInt(i);
        } else if (b2 == 2) {
            message.putString(str);
        } else if (b2 == 3) {
            message.putString(str2);
        }
        return message;
    }

    public static final void processRelationAdd(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(13530, message);
        }
    }

    public static Message createRelationDel(byte b, int i) {
        Message message = new Message(13531);
        message.putByte(b);
        message.putInt(i);
        return message;
    }

    public static final void processRelationDel(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(13531, message);
        }
    }

    public static Message createPlayerSee(int i) {
        Message message = new Message(13532);
        message.putInt(i);
        return message;
    }

    public static final void processPlayerSee(Message message) {
        setMsgTag(13532, message);
    }

    public static Message createJumpCountryMessage(int i, int i2, int i3, int i4) {
        Message message = new Message(15009);
        message.putInt(i);
        message.putInt(i2);
        message.putInt(i3);
        message.putInt(i4);
        return message;
    }

    public static Message createCountryLeaveMsg() {
        return new Message(15015);
    }

    public static Message createCountryCreateMsg(String str) {
        Message message = new Message(UIHandler.EVENT_GOOD_SEARCH_LIST_WINDOW);
        message.putString(str);
        return message;
    }

    public static Message createCountryActiveMsg(int i) {
        Message message = new Message(UIHandler.EVENT_GOOD_SEARCH_GRADE);
        message.putInt(i);
        return message;
    }

    public static Message createCountryApply(int i) {
        Message message = new Message(15011);
        message.putInt(i);
        return message;
    }

    public static Message createCountryRecruitMsg(int i, boolean z) {
        Message message = new Message(UIHandler.EVENT_GOOD_SEARCH_NAME);
        if (z) {
            message.setType(ProtocolDefine.CG_COUNTRY_RECRUIT_OPEN);
        }
        message.putInt(i);
        return message;
    }

    public static Message createCountrySetOnlineNotify(int i, boolean z) {
        Message message = new Message(15077);
        message.putBoolean(z);
        return message;
    }

    public static Message createCountryTaxRate(int i, short s) {
        Message message = new Message(15007);
        message.putInt(i);
        message.putShort(s);
        return message;
    }

    public static Message createCountryEnterRate(int i, int i2, int i3) {
        Message message = new Message(15008);
        message.putInt(i);
        message.putInt(i2);
        message.putInt(i3);
        return message;
    }

    public static Message createCountryInvite(int i) {
        Message message = new Message(15010);
        message.putInt(i);
        return message;
    }

    public static Message createBrowseCountryInfoMsg(int i, byte b) {
        Message message = new Message(UIHandler.EVENT_GOOD_SEARCH_OK);
        message.putInt(i);
        message.putByte(b);
        return message;
    }

    public static Message createCountryAfficheModifyMsg(String str) {
        Message message = new Message(15034);
        message.putString(str);
        return message;
    }

    public static Message createCountryBuildingUpgradeMsg(int i) {
        Message message = new Message(15020);
        message.putByte((byte) i);
        return message;
    }

    public static Message createCountryBuildingRemoveMsg(int i) {
        Message message = new Message(15021);
        message.putByte((byte) i);
        return message;
    }

    public static Message createCountryMemberListMsg(int i, byte b, short s, int i2, byte b2) {
        Message message = new Message(15016);
        message.putInt(i);
        message.putByte(b);
        message.putShort(s);
        message.putInt(i2);
        message.putByte(b2);
        return message;
    }

    public static Message createCountryMemberAppleListMsg(short s, int i) {
        Message message = new Message(15012);
        message.putShort(s);
        message.putInt(i);
        return message;
    }

    public static Message createCountryApplyDealMsg(int i, boolean z) {
        Message message = new Message(15013);
        message.putInt(i);
        message.putBoolean(z);
        return message;
    }

    public static Message createCountryDelMemMsg(int i) {
        Message message = new Message(15014);
        message.putInt(i);
        return message;
    }

    public static final void processCountryNotify(Message message) {
        String strMakeColorString;
        int i = message.getInt();
        String string = message.getString();
        byte b = message.getByte();
        Player player = GameWorld.myPlayer;
        player.setCountryId(i);
        player.setCountryName(string);
        player.setCountryRank(b);
        if (i > 0) {
            strMakeColorString = PowerString.makeColorString(Utilities.manageString(GameText.STR_COUNTRY_NOTIFY_ADD, string), 65280);
        } else {
            strMakeColorString = PowerString.makeColorString(GameText.STR_COUNTRY_NOTIFY_QUIT, 16711680);
        }
        ChatMsg.addChatSystemMsg(strMakeColorString, true);
    }

    public static Message createCountryListMsg(byte b, short s, int i, String str) {
        Message message = new Message(UIHandler.EVENT_GOOD_SEARCH_LEVEL);
        message.putByte(b);
        message.putShort(s);
        message.putInt(i);
        message.putString(str);
        return message;
    }

    public static Message createCountryChangeName(String str) {
        Message messageCreateCountryBookMsg = createCountryBookMsg((byte) 1);
        messageCreateCountryBookMsg.putString(str);
        return messageCreateCountryBookMsg;
    }

    public static Message createCountryKingCommand(byte b) {
        Message messageCreateCountryBookMsg = createCountryBookMsg((byte) 9);
        messageCreateCountryBookMsg.putByte(b);
        return messageCreateCountryBookMsg;
    }

    public static Message createCountryCreateWarCommand(int i, int i2, int i3, boolean z) {
        Message messageCreateCountryBookMsg = createCountryBookMsg((byte) 10);
        messageCreateCountryBookMsg.putInt(i);
        messageCreateCountryBookMsg.putInt(i2);
        messageCreateCountryBookMsg.putInt(i3);
        messageCreateCountryBookMsg.putBoolean(z);
        return messageCreateCountryBookMsg;
    }

    public static Message createCountryChangeResource(int i, int i2, int i3) {
        Message messageCreateCountryBookMsg = createCountryBookMsg((byte) 3);
        messageCreateCountryBookMsg.putInt(i);
        messageCreateCountryBookMsg.putInt(i2);
        messageCreateCountryBookMsg.putShort((short) i3);
        return messageCreateCountryBookMsg;
    }

    public static Message createCountryBookMsg(byte b) {
        Message message = new Message(15022);
        message.putByte(b);
        return message;
    }

    public static Message createCountryBookMsg(byte b, int i) {
        Message message = new Message(15022);
        message.putByte(b);
        message.putByte((byte) i);
        return message;
    }

    public static final void processCountryHandler(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static final void processCountryListHandler(Message message) {
        if (message.getInt() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createPetChangeName(short s, String str) {
        Message message = new Message(15511);
        message.putShort(s);
        message.putString(str);
        return message;
    }

    public static final void processPetChangeName(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(15511, message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public static Message createPetInfoMsg(int i, Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        Message message = new Message(15512);
        message.putByte((byte) i);
        if (i == 1) {
            message.putInt(((Integer) objArr[0]).intValue());
            message.putShort(((Short) objArr[1]).shortValue());
        } else if (i == 2) {
            message.putLong(((Long) objArr[0]).longValue());
        } else if (i == 3) {
            message.putLong(((Long) objArr[0]).longValue());
            message.putShort(((Short) objArr[1]).shortValue());
        } else if (i == 4) {
            message.putInt(((Integer) objArr[0]).intValue());
        } else if (i == 5) {
            message.putInt(((Integer) objArr[0]).intValue());
            message.putShort(((Short) objArr[1]).shortValue());
        }
        return message;
    }

    public static final void processPetInfoMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(15512, message);
        }
    }

    public static final void processLoginRewardMsg(Message message) {
        if (message.getBoolean()) {
            GameCanvas.setWorldShowLoginRewardMsg(((message.getString() + "\n") + getLoginRewardInfo(message)) + GameText.STR_ACTOR_LOGIN_REWARD_GET_ASK);
        }
    }

    public static String getLoginRewardInfo(Message message) {
        StringBuffer stringBuffer = new StringBuffer();
        if (message == null) {
            return "";
        }
        byte b = message.getByte();
        if (b > 0) {
            for (int i = 0; i < b; i++) {
                if (message.getBoolean()) {
                    Item item = new Item();
                    item.name = message.getString();
                    item.bagIcon = message.getByte();
                    item.grade = message.getByte();
                    item.quantity = message.getShort();
                    stringBuffer.append(item.getRewardDesc() + "\n");
                }
            }
        } else {
            int i2 = message.getInt();
            int i3 = message.getInt();
            if (i2 > 0) {
                stringBuffer.append(i2 + PowerString.makeColorString(GameText.STR_MONEY2, Utilities.COLOR_MONEY2) + "\n");
            }
            if (i3 > 0) {
                stringBuffer.append(i3 + PowerString.makeColorString(GameText.STR_MONEY3, Utilities.COLOR_MONEY3) + "\n");
            }
        }
        return stringBuffer.toString();
    }

    public static Message createMonsterBookList(int i, int i2, int i3) {
        Message message = new Message(UIHandler.EVENT_COUNTRYWAR_BUILD_WINDOW);
        message.putByte((byte) i);
        message.putShort((short) i2);
        message.putInt(i3);
        return message;
    }

    public static Message createMonsterBookDetail(short s) {
        Message message = new Message(13002);
        message.putShort(s);
        return message;
    }

    public static final void processMonsterBookDetailMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createPhotoUpLoad(byte b, int i) {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return null;
        }
        Message message = new Message(1);
        message.putInt(player.getId());
        message.putString(player.getName());
        message.putByte(player.getSex());
        message.putByte(b);
        message.putInt(i);
        message.putShort(ServerInfo.lastLoginLineId);
        return message;
    }

    public static Message createPhotoViewList(int i, boolean z) {
        Message message = new Message(3);
        message.putInt(i);
        message.putBoolean(z);
        return message;
    }

    public static Message createPhotoView(int i) {
        Message message = new Message(4);
        message.putInt(i);
        return message;
    }

    public static Message createPhotoCommentListMsg(int i, int i2, int i3) {
        Message message = new Message(5);
        message.putInt(i);
        message.putInt(i3);
        message.putShort((short) i2);
        message.putBoolean(true);
        message.putInt(GameWorld.VERSION);
        return message;
    }

    public static Message createGetAlbumsListMsg(int i, String str, int i2, int i3, byte b) {
        Message message = new Message(UIHandler.EVENT_ALL_SKILL_DROP);
        message.putByte((byte) i);
        if (i != 0) {
            message.putString(str);
        }
        message.putInt(i3);
        message.putShort((short) i2);
        message.putByte(b);
        return message;
    }

    private static final void processGetAlbumsListMsg(Message message) {
        setMsgTag(message.getType(), message);
    }

    public static Message createPlayerCardGenerateMsg(short s, byte b, byte b2, String str) {
        Message message = new Message(UIHandler.EVENT_ALL_SKILL_LEARN);
        message.putShort(s);
        message.putByte(b);
        message.putByte(b2);
        message.putString(str);
        return message;
    }

    public static Message createPlayerCardViewMsg(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_SKILL_AUTO_SET);
        message.putInt(i);
        return message;
    }

    public static Message createPhotoDel(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_CHANGE_LEADER);
        message.putInt(i);
        return message;
    }

    public static Message createPhotoUpDownMsg(int i, byte b) {
        Message message = new Message(UIHandler.EVENT_ALL_ENTER_COUNTRY);
        message.putInt(i);
        message.putByte(b);
        return message;
    }

    public static Message createPhotoContentMsg(int i, String str) {
        Message message = new Message(UIHandler.EVENT_ALL_APPLY_COUNTRY);
        message.putInt(i);
        message.putString(str);
        return message;
    }

    public static Message createPhotoLoveMsg(int i, boolean z) {
        Message message = new Message(UIHandler.EVENT_ALL_LEAVE_COUNTRY);
        message.putInt(i);
        message.putBoolean(z);
        return message;
    }

    public static Message createPhotoAlbumsMsg(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_SKILL_VIEW);
        message.putInt(i);
        return message;
    }

    public static final void processPhotoHandler(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createItemInfoMsg(int i) {
        Message message = new Message(12016);
        message.putInt(i);
        return message;
    }

    public static final void processItemInfoMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(message.getType(), message);
        }
    }

    public static Message createGetSuitInfoMsg(byte[] bArr) {
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_WINDOW);
        if (bArr == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) bArr.length);
            for (byte b : bArr) {
                message.putByte(b);
            }
        }
        return message;
    }

    public static final void processGetSuitInfoMsg(Message message) {
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            short sByte2short = Tool.byte2short(message.getByte());
            byte b2 = message.getByte();
            short[] sArr = new short[b2 * 5];
            int i2 = 0;
            for (int i3 = 0; i3 < b2; i3++) {
                sArr[i2] = message.getByte();
                sArr[i2 + 1] = Tool.byte2short(message.getByte());
                sArr[i2 + 2] = message.getShort();
                int i4 = i2 + 4;
                sArr[i2 + 3] = message.getByte();
                i2 += 5;
                sArr[i4] = message.getByte();
            }
            GameWorld.addSuit(sByte2short, sArr);
        }
    }

    public static Message createTaskOffLineListMsg() {
        return new Message(14512);
    }

    public static final void processTaskOffLineListMsg(Message message) {
        setMsgTag(message.getType(), message);
    }

    public static Message createTaskOffLineActivateMsg(int i) {
        Message message = new Message(14513);
        message.putShort((short) i);
        return message;
    }

    public static final void processTaskOffLineActivateMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        }
        setMsgTag(message.getType(), message);
    }

    public static final void processBagRepaitByTeam(Message message) {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        int i = message.getInt();
        int i2 = player.money3 - i;
        player.money3 = i;
        player.setMoneyByType(13, i);
        PlayerBag.repairEquip(player, (short) -1, false);
        UIHandler.updateWorldIconPoint();
        String string = GameText.STR_BAG_REPAIT_ITEM_SUCCESS;
        if (i2 >= 0) {
            StringBuilder sb = new StringBuilder(GameText.STR_BAG_REPAIT_ITEM_SUCCESS);
            sb.append(Utilities.manageString(GameText.STR_BAG_REPAIT_ITEM_COST, i2 + ""));
            string = sb.toString();
        }
        WorldMessage.addPromptMsg(string);
    }

    public static final void processEscortStartMsg(Message message) {
        Model model;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        if (GameWorld.gameMap == null) {
            GameWorld.gameMap = new GameMap();
        }
        player.setMoneyByType(11, message.getInt());
        player.setMoneyByType(12, message.getInt());
        player.setMoneyByType(13, message.getInt());
        byte b = message.getByte();
        Escort.escortType = b;
        Escort escortFromBytes = null;
        GameSprite gameSpriteCloneSprite = (!player.isInTeam() || (model = GameWorld.getModel(player.getLeaderID())) == null) ? null : GameSprite.cloneSprite(model.getPlayerSprite());
        if (gameSpriteCloneSprite == null) {
            gameSpriteCloneSprite = GameSprite.cloneSprite(player.getPlayerSprite());
        }
        if (b == 0) {
            escortFromBytes = Escort.fromBytes(message, gameSpriteCloneSprite);
        } else if (b == 1) {
            escortFromBytes = NewEscort.fromBytes(message, gameSpriteCloneSprite);
        }
        GameCanvas.createEscort(escortFromBytes, b);
    }

    public static Message createEscortMoveMsg(int i, int i2) {
        Message message = new Message(14510);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        return message;
    }

    private static final void processEscortMoveMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(14510, message);
        }
    }

    public static Message createEscortRefreshMsg(int i) {
        Message message = new Message(14511);
        message.putShort((short) i);
        return message;
    }

    private static final void processEscortRefreshMsg(Message message) {
        setMsgTag(14511, message);
        Escort.processEscortRefreshMsg(message, GameCanvas.getEscort());
    }

    public static Message createEscortEventMsg(int i) {
        Message message = new Message(14514);
        message.putShort((short) i);
        return message;
    }

    private static final void processEscortEventMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(14514, message);
        }
    }

    public static Message createEscortPostQuit() {
        return new Message(14509);
    }

    private static final void processEscortPostQuit(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(14509, message);
        }
    }

    public static Message createEscortRobList(int i, int i2) {
        Message message = new Message(14515);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createMarryWishList(int i, int i2) {
        Message message = new Message(13555);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createNewEscortRobList(int i, int i2) {
        Message message = new Message(14535);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    private static void processEscortRobList(Message message) {
        setMsgTag(14515, message);
    }

    private static void processMarryWishList(Message message) {
        setMsgTag(13555, message);
    }

    private static void processRedPacket(Message message) {
        setMsgTag(13558, message);
    }

    private static void processWishList(Message message) {
        setMsgTag(13556, message);
    }

    private static void processNewEscortRobList(Message message) {
        setMsgTag(14535, message);
    }

    public static Message createEscortRob(int i) {
        Message message = new Message(14516);
        message.putInt(i);
        return message;
    }

    private static void processEscortRob(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
        } else {
            setMsgTag(14516, message);
        }
    }

    public static Message createAchieveGetInfo() {
        return new Message(UIHandler.EVENT_ALL_TASK_ACCEPT);
    }

    private static void processAchieveGetInfo(Message message) {
        setMsgTag(UIHandler.EVENT_ALL_TASK_ACCEPT, message);
    }

    private static void processMarryList(Message message) {
        setMsgTag(13557, message);
    }

    public static Message createAchieveList(int i, int i2, int i3, int i4) {
        Message message = new Message(UIHandler.EVENT_ALL_TASK_PATH);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        message.putInt(i3);
        message.putShort((short) i4);
        return message;
    }

    public static void processAchieveList(Message message) {
        if (message.getInt() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(UIHandler.EVENT_ALL_TASK_PATH, message);
        }
    }

    public static Message createAchieveGainReward(int i, int i2) {
        Message message = new Message(UIHandler.EVENT_ALL_TASK_DEL);
        message.putShort((short) i);
        message.putByte((byte) i2);
        return message;
    }

    public static void processAchieveGainReward(Message message) {
        byte b = message.getByte();
        if (b < 0) {
            UIHandler.alertMessage(message.getString());
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Utilities.manageString(GameText.STR_ACHIEVE_GAIN_REWARD_NUM, ((int) b) + ""));
        int i = message.getInt();
        if (i > 0) {
            player.addValue(11, i);
            stringBuffer.append(Model.getMoneyText(11) + i + "\n");
        }
        int i2 = message.getInt();
        if (i2 > 0) {
            player.addValue(12, i2);
            stringBuffer.append(Model.getMoneyText(12) + i2 + "\n");
        }
        int i3 = message.getInt();
        if (i3 > 0) {
            player.addValue(13, i3);
            stringBuffer.append(Model.getMoneyText(13) + i3 + "\n");
        }
        processUpLevelMsg(message, player, stringBuffer);
        int i4 = message.getInt();
        if (i4 > 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_ACHIEVE_GAIN_REWARD_SP, i4 + ""));
        }
        byte b2 = message.getByte();
        for (int i5 = 0; i5 < b2; i5++) {
            stringBuffer.append(Utilities.manageString(GameText.STR_ACHIEVE_GAIN_REWARD_TITLE, message.getString()));
        }
        if (message.getBoolean()) {
            stringBuffer.append(GameText.STR_ACHIEVE_GAIN_REWARD_BAG_FULL);
        }
        processAddItemMsg(message, 0);
        stringBuffer.append(message.getMsgInfo());
        UIHandler.alertMessage(GameText.STR_ACHIEVE_GAIN_REWARD, stringBuffer.toString());
        UIHandler.updateWorldPlayerInfoUI();
        setMsgTag(UIHandler.EVENT_ALL_TASK_DEL, message);
    }

    public static Message createAchieveTitleList() {
        return new Message(11026);
    }

    public static void processAchieveTitleList(Message message) {
        setMsgTag(11026, message);
    }

    public static Message createAchieveUseTitle(int i) {
        Message message = new Message(11027);
        message.putShort((short) i);
        return message;
    }

    public static void processAchieveUseTitle(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            setMsgTag(11027, message);
        }
    }

    public static Message createEscortListPlayer() {
        return new Message(14517);
    }

    public static void processEscortListPlayer(Message message) {
        if (message.getByte() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            message.reset();
            setMsgTag(14517, message);
        }
    }

    public static Message createAutoMoveMsg(int i, int i2) {
        Message message = new Message(10518);
        message.putByte((byte) 1);
        message.putShort((short) i);
        message.putByte((byte) i2);
        return message;
    }

    public static Message createAutoMoveMsg(int i) {
        Message message = new Message(10518);
        message.putByte((byte) 2);
        message.putShort((short) i);
        return message;
    }

    public static Message createAutoMoveMsg(Short sh) {
        Message message = new Message(10518);
        message.putByte((byte) 3);
        message.putShort(sh.shortValue());
        return message;
    }

    public static Message createGetNPCData(byte[] bArr) {
        Message message = new Message(10519);
        if (bArr == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) bArr.length);
            for (byte b : bArr) {
                message.putByte(b);
            }
        }
        return message;
    }

    public static Message createGetSpriteMessage(short[] sArr, short[] sArr2) {
        Message message = new Message(10520);
        if (sArr == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) sArr.length);
            for (short s : sArr) {
                message.putShort(s);
            }
        }
        if (sArr2 == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) sArr2.length);
            for (short s2 : sArr2) {
                message.putShort(s2);
            }
        }
        return message;
    }

    private static final void processGetSpriteMessage(Message message) {
        if (message.getBoolean()) {
            FragmentData.fromSimpleData(message);
        } else {
            FragmentData.fromNormalData(message);
        }
    }

    public static Message createVIPStorageListMsg() {
        return new Message(12024);
    }

    public static Message createVIPStorageOperateMsg(int i, int i2) {
        Message message = new Message(12025);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createPlayerMaxVIPMsg() {
        return new Message(12052);
    }

    public static Message createHightVIPStorageListMsg() {
        return new Message(12050);
    }

    public static Message createHightVIPStorageOperateMsg(int i, int i2) {
        Message message = new Message(12051);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createMoveWarehouseStorageListMsg(Player player) {
        Message message = new Message(12053);
        message.putInt(player.getId());
        return message;
    }

    public static Message createBag_MoveWarehouseStorageOperateMsg(int i, int i2) {
        Message message = new Message(12054);
        message.putByte((byte) i);
        message.putShort((short) i2);
        message.putByte(MoveWarehouse.currMoveWarehouse);
        return message;
    }

    public static Message createPersonal_MoveWarehouseStorageOperateMsg(int i, int i2) {
        Message message = new Message(12055);
        message.putByte((byte) i);
        message.putShort((short) i2);
        message.putByte(MoveWarehouse.currMoveWarehouse);
        return message;
    }

    public static Message createVIP_MoveWarehouseStorageOperateMsg(int i, int i2) {
        Message message = new Message(12056);
        message.putByte((byte) i);
        message.putShort((short) i2);
        message.putByte(MoveWarehouse.currMoveWarehouse);
        return message;
    }

    public static Message createHightVIP_MoveWarehouseStorageOperateMsg(int i, int i2) {
        Message message = new Message(12057);
        message.putByte((byte) i);
        message.putShort((short) i2);
        message.putByte(MoveWarehouse.currMoveWarehouse);
        return message;
    }

    public static Message createStorageListMsg() {
        return new Message(12017);
    }

    public static Message createStorageOperateMsg(int i, int i2) {
        Message message = new Message(12018);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createCountryStoragePut(int i, int i2, int i3, int i4) {
        Message message = new Message(15024);
        message.putShort((short) i);
        message.putByte((byte) i2);
        message.putInt(i3);
        message.putInt(i4);
        return message;
    }

    public static Message createCountryStorageDel(long j) {
        Message message = new Message(15025);
        message.putLong(j);
        return message;
    }

    public static Message createCountryStorageList(boolean z) {
        Message message = new Message(15026);
        message.putBoolean(z);
        return message;
    }

    public static Message createCountryStorageGet(boolean z, long j) {
        Message message = new Message(15027);
        message.putBoolean(z);
        message.putLong(j);
        return message;
    }

    private static void processCountryStorageGet(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        processAddItemMsg(message);
        int i = message.getInt();
        Player player = GameWorld.myPlayer;
        if (player != null) {
            player.countryHonor = i;
        }
        setMsgTag(message.getType(), message);
    }

    public static Message createCheckHttpMsg() {
        return new Message(5008);
    }

    private static final void processCheckHttpMsg(Message message) {
        message.getByte();
        setMsgTag(message.getType(), message);
    }

    public static Message createCountryAdjustJobMessage(int i, int i2) {
        Message message = new Message(15018);
        message.putInt(i);
        message.putByte((byte) i2);
        return message;
    }

    public static Message createCountryBecomeKingMessage(int i) {
        Message message = new Message(15019);
        message.putInt(i);
        return message;
    }

    public static Message createCountryGetMission(int i) {
        Message message = new Message(15028);
        message.putByte((byte) i);
        return message;
    }

    public static Message createCountryAssingMission() {
        return new Message(15030);
    }

    public static Message createCountryPublishMission(int i, Vector vector) {
        if (vector == null) {
            return null;
        }
        Message message = new Message(15029);
        message.putByte((byte) i);
        message.putByte((byte) vector.size());
        for (int i2 = 0; i2 < vector.size(); i2++) {
            message.putShort(((Integer) vector.elementAt(i2)).shortValue());
        }
        return message;
    }

    public static Message createCountryAssignMem(int i, int i2, int i3, boolean z) {
        Message message = new Message(15031);
        message.putShort((short) i3);
        message.putShort((short) i);
        message.putInt(i2);
        message.putBoolean(z);
        return message;
    }

    public static Message createCountryAssignMission(int i, Vector vector) {
        if (vector == null) {
            return null;
        }
        Message message = new Message(15032);
        message.putShort((short) i);
        message.putByte((byte) vector.size());
        for (int i2 = 0; i2 < vector.size(); i2++) {
            message.putInt(((Integer) vector.elementAt(i2)).intValue());
        }
        return message;
    }

    public static Message createPayInfoList() {
        Message message = new Message(UIDefine.EVENT_MILESTONE_FRAME);
        message.putInt(1);
        Hashtable hashtable = new Hashtable();
        hashtable.put("edition", GameWorld.buildVersion);
        System.out.println("************ipAddress=");
        hashtable.put("ip", "");
        hashtable.put("os", AppEventsConstants.EVENT_PARAM_VALUE_NO);
        message.putInt(hashtable.size());
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            String str2 = (String) hashtable.get(str);
            message.putString(str);
            message.putString(str2);
        }
        return message;
    }

    public static Message createUCPayInfoList() {
        Message message = new Message(11067);
        message.putByte((byte) 2);
        return message;
    }

    public static Message createPayInfoBill(int i, String str, String str2) {
        Message message = new Message(11029);
        message.putInt(i);
        message.putString(str);
        message.putString(str2);
        return message;
    }

    public static Message createSelectPayType(byte b) {
        Message message = new Message(17002);
        message.putByte(b);
        return message;
    }

    public static Message createCGAMEInGame(String str, String str2, String str3, String str4, String str5) {
        Message message = new Message(17002);
        Hashtable hashtable = new Hashtable();
        hashtable.put("cardNumber", str);
        hashtable.put("cardPassword", str2);
        hashtable.put("clientIP", IP);
        hashtable.put("clientOS", "Android");
        hashtable.put("telco", str4);
        message.putInt(Integer.parseInt(str5));
        hashtable.put("defineId", str3);
        message.putInt(hashtable.size());
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str6 = (String) enumerationKeys.nextElement();
            String str7 = (String) hashtable.get(str6);
            message.putString(str6);
            message.putString(str7);
        }
        return message;
    }

    public static Message createCGAMEBilling(int i) {
        if (i <= 0) {
            return null;
        }
        Message message = new Message(UIDefine.EVENT_MILESTONE_FRAME);
        message.putInt(i);
        message.putInt(0);
        return message;
    }

    public static Message createPayInfoZhiFuBao(int i) {
        Message message = new Message(11030);
        message.putInt(i);
        return message;
    }

    public static Message createQQPay(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_STEP);
        message.putInt(i);
        return message;
    }

    public static Message createAndroidQQPay() {
        return new Message(UIHandler.EVENT_ALL_GOOD_SUPPLY);
    }

    public static Message createQiHooPay(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_GOOD_ORDER_LIST);
        message.putInt(i);
        message.putByte((byte) 0);
        return message;
    }

    public static Message createCountryGetAllMission() {
        return new Message(15036);
    }

    public static Message createCountryPeopleDonate(int i, int i2) {
        Message message = new Message(15023);
        message.putByte((byte) i);
        message.putInt(i2);
        return message;
    }

    public static Message createMailNewNotice() {
        return new Message(11031);
    }

    public static Message createRelationFly(int i) {
        Message message = new Message(13533);
        message.putInt(i);
        message.putInt(64);
        return message;
    }

    public static Message createChatSeeItem(int i, short[] sArr) {
        Message message = new Message(13534);
        message.putInt(i);
        if (sArr == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) sArr.length);
            for (short s : sArr) {
                message.putByte((byte) s);
            }
        }
        return message;
    }

    public static Message createChatSeeMission(int i, short[] sArr) {
        Message message = new Message(13535);
        message.putInt(i);
        if (sArr == null) {
            message.putByte((byte) 0);
        } else {
            message.putByte((byte) sArr.length);
            for (short s : sArr) {
                message.putShort(s);
            }
        }
        return message;
    }

    public static Message createCountryMainMenu() {
        return new Message(15037);
    }

    public static Message createRelationAddMaster(int i) {
        Message message = new Message(13536);
        message.putInt(i);
        return message;
    }

    public static Message createRelationDelMaster(int i) {
        Message message = new Message(13537);
        message.putInt(i);
        return message;
    }

    public static Message createAutoCreatePlayer() {
        String str = com.lori.common.Tool.getgetDeviceId();
        Message message = new Message(Model.SET_EXP2);
        message.putString(GameWorld.handset);
        message.putString(GameWorld.strImgAutoCheck);
        message.putString(str);
        return message;
    }

    public static Message createAutoCreateActor(int i, int i2, int i3) {
        String str = com.lori.common.Tool.getgetDeviceId();
        Message message = new Message(10005);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        message.putInt(GameWorld.VERSION);
        message.putByte((byte) i3);
        message.putString(str);
        return message;
    }

    public static Message createModifyActorName(String str) {
        Message message = new Message(10007);
        message.putString(str);
        return message;
    }

    public static Message createModifyActorNameByItem(String str, int i) {
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_OTHER_VIEW);
        message.putShort((short) i);
        message.putString(str);
        return message;
    }

    public static Message createModifyPlayerName(String str, String str2, String str3, String str4) {
        Message message = new Message(10006);
        message.putString(str);
        message.putString(str2);
        message.putString(str3);
        message.putString(str4);
        return message;
    }

    public static Message createBindPhone(String str, String str2, String str3, boolean z) {
        Message message = new Message(!z ? 10010 : 10008);
        message.putString(str);
        message.putString(str2);
        message.putString(str3);
        return message;
    }

    private static final void processShowMessage(Message message) {
        GameCanvas.setWorldShowMsg(message.getString(), message.getString());
    }

    public static Message createResetPassword(String str, String str2) {
        Message message = new Message(5009);
        message.putString(str);
        message.putString(str2);
        return message;
    }

    public static Message createFindPassword(String str) {
        Message message = new Message(5010);
        message.putString(str);
        return message;
    }

    public static Message createCancelBind(String str, String str2) {
        Message message = new Message(5011);
        message.putString(str);
        message.putString(str2);
        return message;
    }

    public static Message createLockPlayer(boolean z, String str, String str2) {
        Message message = new Message(5012);
        message.putBoolean(z);
        message.putString(str);
        message.putString(str2);
        return message;
    }

    public static Message createCountryExchargeData() {
        return new Message(15038);
    }

    public static Message createCountryValidMission() {
        return new Message(15033);
    }

    public static Message create91Pay(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_LOVE);
        message.putInt(i);
        return message;
    }

    public static Message createUCPay_Java(int i) {
        Message message = new Message(UIHandler.EVENT_ALL_MAIL_REFUSE);
        message.putInt(i);
        return message;
    }

    public static Message createUCPay_Android(int i) {
        Message message = new Message(11072);
        message.putInt(i);
        return message;
    }

    public static Message createUCPay_Android(int i, String str, int i2) {
        Message message = new Message(11066);
        message.putInt(i);
        message.putString(str);
        message.putInt(i2);
        return message;
    }

    public static void processAdvertisement(Message message) {
        Advertisement.doAdvertisementGetData(message);
        setMsgTag(10012, message);
    }

    public static Message createCountryWarEnter(boolean z) {
        Message message = new Message(15039);
        message.putBoolean(z);
        return message;
    }

    public static void processCountryWarEnter(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        CountryWar countryWar = new CountryWar();
        if (!countryWar.fromMsg(message)) {
            UIHandler.errorMessage(GameText.STR_COUNTRY_WAR_ENTER_FAIL);
        } else {
            GameCanvas.countryWar = countryWar;
            GameWorld.changeStage(50);
        }
    }

    public static Message createCountryWarUpdate() {
        return new Message(15040);
    }

    public static Message createCountryWarArmyList(int i, int i2, int i3) {
        Message message = new Message(15041);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        message.putShort((short) i3);
        return message;
    }

    public static Message createCountryWarOperArmy(int i, int i2) {
        Message message = new Message(15042);
        message.putByte((byte) i);
        message.putInt(i2);
        return message;
    }

    public static Message createCountryWarCommandList() {
        return new Message(15044);
    }

    public static Message createCountryWarUseCommand(int i) {
        Message message = new Message(15045);
        message.putShort((short) i);
        return message;
    }

    public static Message createWarDeclareList(int i, int i2, int i3) {
        Message message = new Message(15046);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        message.putShort((short) i3);
        return message;
    }

    public static Message createCommandCreateWarDeclareList(int i, int i2, int i3) {
        Message message = new Message(15076);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        message.putShort((short) i3);
        return message;
    }

    public static Message createWarDeclare(int i, int i2, int i3, boolean z) {
        Message message = new Message(15047);
        message.putInt(i);
        message.putInt(i2);
        message.putInt(i3);
        message.putBoolean(z);
        return message;
    }

    public static Message createWarAnswerInfo() {
        return new Message(15051);
    }

    public static Message createWarDeclareAsk(int i) {
        Message message = new Message(15048);
        message.putByte((byte) i);
        return message;
    }

    public static Message createWarBattleList() {
        return new Message(15052);
    }

    public static Message createWarBuildList() {
        return new Message(15049);
    }

    public static Message createWarBuildLevel(byte b) {
        Message message = new Message(15050);
        message.putByte(b);
        return message;
    }

    public static Message createWorldMapMsg() {
        return new Message(10521);
    }

    public static Message createWorldMapListMsg(int i) {
        Message message = new Message(10522);
        message.putInt(i);
        return message;
    }

    public static Message createWorldMapEnterMsg(int i) {
        Message message = new Message(10523);
        message.putInt(i);
        message.putInt(64);
        return message;
    }

    public static Message createWroldMapVIPEnterMsg(int i) {
        Message message = new Message(10524);
        message.putInt(i);
        message.putInt(64);
        return message;
    }

    public static Message createWarTextInfo(int i) {
        Message message = new Message(15053);
        message.putByte((byte) i);
        return message;
    }

    public static Message createSoldierApply() {
        return new Message(15054);
    }

    public static Message createSoldierList(int i, int i2, int i3, int i4) {
        Message message = new Message(15055);
        message.putByte((byte) i3);
        message.putShort((short) i4);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        return message;
    }

    public static Message createSoldierDealApply(int i, boolean z, byte b) {
        Message message = new Message(15056);
        message.putInt(i);
        message.putBoolean(z);
        message.putByte(b);
        return message;
    }

    public static Message createCampInfo() {
        return new Message(15057);
    }

    public static Message createDeleteSoldier(int i) {
        Message message = new Message(15059);
        message.putInt(i);
        return message;
    }

    public static Message createWinActionInfo() {
        return new Message(15060);
    }

    public static Message createWinActionDo(int i, int i2, int i3) {
        Message message = new Message(15061);
        message.putInt(i);
        message.putByte((byte) i2);
        message.putByte((byte) i3);
        return message;
    }

    public static Message createWarUnionCreate(String str) {
        Message message = new Message(15062);
        message.putString(str);
        return message;
    }

    public static Message createWarUnionList(int i, int i2) {
        Message message = new Message(15063);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createWarUnionMy() {
        return new Message(15064);
    }

    public static Message createWarUnionWarList(int i, int i2, int i3) {
        Message message = new Message(15066);
        message.putByte((byte) i);
        message.putByte((byte) i2);
        message.putShort((short) i3);
        return message;
    }

    public static Message createWarUnionApply(int i) {
        Message message = new Message(15065);
        message.putInt(i);
        return message;
    }

    public static Message createWarUnionDealApply(int i, boolean z) {
        Message message = new Message(15067);
        message.putInt(i);
        message.putBoolean(z);
        return message;
    }

    public static Message createWarUnionDelMember(int i) {
        Message message = new Message(15068);
        message.putInt(i);
        return message;
    }

    public static Message createWarUnionQuit() {
        return new Message(15069);
    }

    public static Message createWarUnionChange(int i) {
        Message message = new Message(15070);
        message.putInt(i);
        return message;
    }

    public static Message createWarUnionApplyHelp(int i) {
        Message message = new Message(15058);
        message.putInt(i);
        return message;
    }

    public static Message createWarTopPlayer(int i, int i2) {
        Message message = new Message(15071);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createWarTopCountryPlayer(int i, int i2) {
        Message message = new Message(15073);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createWarTopCountry(int i, int i2) {
        Message message = new Message(15072);
        message.putByte((byte) i);
        message.putShort((short) i2);
        return message;
    }

    public static Message createMailSeeItem(long j, byte b) {
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_SAY);
        message.putLong(j);
        message.putByte(b);
        return message;
    }

    public static Message createCombinShop(short s) {
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_TITLE);
        message.putShort(s);
        return message;
    }

    public static Message createCombinItem(short s, ShopItem shopItem, short s2, int i) {
        if (shopItem == null) {
            return null;
        }
        int price = shopItem.getPrice();
        int moneyType = shopItem.getMoneyType();
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_ACHIEVE);
        message.putShort(s);
        message.putInt(shopItem.id);
        message.putShort(s2);
        message.putInt(i);
        message.putByte((byte) moneyType);
        message.putInt(price);
        return message;
    }

    public static Message createCombinConfirm(byte b) {
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_ITEM_NAME);
        message.putByte(b);
        return message;
    }

    public static Message createIntegralShop(short s) {
        Message message = new Message(12020);
        message.putShort(s);
        return message;
    }

    public static Message createIntegralBuy(short s, int i, int i2) {
        Message message = new Message(12021);
        message.putShort(s);
        message.putInt(i);
        message.putByte((byte) i2);
        return message;
    }

    public static Message createTeamBossStart() {
        return new Message(14518);
    }

    public static Message createTeamBossRefresh() {
        return new Message(14519);
    }

    public static Message createCountryBossRefresh() {
        return new Message(14542);
    }

    public static Message createPartnerFly() {
        Message message = new Message(13538);
        message.putInt(64);
        return message;
    }

    public static Message createSendLuckMoney(int i, int i2, int i3, int i4, String str) {
        Message message = new Message(13558);
        message.putByte((byte) 1);
        message.putShort((short) i);
        message.putByte((byte) i2);
        message.putByte((byte) i3);
        message.putByte((byte) i4);
        message.putString(str);
        return message;
    }

    public static Message createPartnerAdd() {
        return new Message(13539);
    }

    public static Message createPartnerDel() {
        return new Message(13540);
    }

    public static Message createCountryBossQuit() {
        return new Message(14544);
    }

    public static Message createCountryBossFight(int i) {
        Message message = new Message(14543);
        message.putByte((byte) i);
        return message;
    }

    public static Message createCountryBossNotFight() {
        return new Message(14546);
    }

    public static Message createTeamBossQuit() {
        return new Message(14522);
    }

    public static Message createTeamBossFight(int i) {
        Message message = new Message(14520);
        message.putByte((byte) i);
        return message;
    }

    public static Message createTeamBossNotFight() {
        return new Message(14524);
    }

    public static Message createArenaEnter(int i) {
        Message message = new Message(14525);
        message.putByte((byte) i);
        return message;
    }

    public static Message createArenaRefresh() {
        return new Message(14526);
    }

    public static Message createArenaFight(int i) {
        Message message = new Message(14527);
        message.putByte((byte) i);
        return message;
    }

    public static Message createArenaExit() {
        return new Message(14528);
    }

    public static Message createSkyArenaRefresh() {
        return new Message(UIDefine.EVENT_PLAYER_RAIDERS_LEVEL);
    }

    public static void processBattleSeeExit(Message message) {
        BattleAniEngine battleAniEngine;
        if (message == null || (battleAniEngine = GameCanvas.battleAni) == null) {
            return;
        }
        battleAniEngine.doExit();
    }

    public static Message createGoogleCheck(int i, int i2, int i3, int i4, int i5, int i6, String str) {
        Message message = new Message(17002);
        Hashtable hashtable = new Hashtable();
        hashtable.put("datatype", String.valueOf(i));
        hashtable.put("type", String.valueOf(i2));
        hashtable.put("key", String.valueOf(i3));
        hashtable.put("splitNum", String.valueOf(i4));
        hashtable.put("seqNum", String.valueOf(i5));
        hashtable.put("totleLength", String.valueOf(i6));
        hashtable.put("data", str);
        hashtable.put("chargeType", String.valueOf(56));
        message.putInt(Integer.parseInt(String.valueOf(56)));
        message.putInt(hashtable.size());
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str2 = (String) enumerationKeys.nextElement();
            String str3 = (String) hashtable.get(str2);
            System.out.println("key=" + str2);
            System.out.println("value=" + str3);
            message.putString(str2);
            message.putString(str3);
            hashtable.remove(str2);
        }
        return message;
    }

    public static Message createPayDescribe() {
        return new Message(11078);
    }

    public static Message createCheatCodeMessage(String str) {
        Message message = new Message(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM1);
        message.putString(str);
        return message;
    }

    public static Message changePassword(String str, String str2, String str3, String str4) {
        Message message = new Message(10025);
        message.putString(str);
        message.putString(str2);
        message.putString(str3);
        message.putString(str4);
        return message;
    }

    public static Vector processDataPlayerTalentMsg(Message message, boolean z) {
        short s = message.getShort();
        Vector vector = new Vector();
        for (int i = 0; i < s; i++) {
            vector.addElement(Talent.fromBytes(message));
        }
        return vector;
    }

    public static void processStorageBagReplaceMsg(Message message) {
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        short s = message.getShort();
        short s2 = message.getShort();
        Vector vectorProcessDataPlayerItemMsg = processDataPlayerItemMsg(message);
        Player player = GameWorld.myPlayer;
        PlayerBag playerBag = player.bag;
        if (playerBag == null) {
            playerBag = new PlayerBag(player);
            player.setBag(playerBag);
        } else {
            playerBag.clearItem2(s, s2);
        }
        playerBag.initBagItem(vectorProcessDataPlayerItemMsg);
        GameWorld.updateMyMoveSpeed();
    }
}
