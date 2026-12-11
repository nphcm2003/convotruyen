package com.hz.actor;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.Mail;
import com.hz.core.MessageFrame;
import com.hz.core.Mission;
import com.hz.core.RandomMission;
import com.hz.main.Control;
import com.hz.main.FragmentData;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldPanel;
import com.hz.map.GameMap;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class NPC extends Model {
    public static final byte CHOICE_TYPE_JUMP_MAP = 3;
    public static final byte CHOICE_TYPE_MISSION = 1;
    public static final byte CHOICE_TYPE_POWERNPC = 2;
    public static final byte CHOICE_TYPE_QUIT = 7;
    public static final byte CHOICE_TYPE_SHOP = 4;
    public static final byte CHOICE_TYPE_SKILL_SHOP = 5;
    public static final byte CHOICE_TYPE_STRING = 0;
    public static final byte CHOICE_TYPE_TRADE = 6;
    public static final byte CHOICE_TYPE_TRADE_OLD = 8;
    public static final int MOVE_MAX_INTERVAL = 5;
    public static final int MOVE_MIN_INTERVAL = 2;
    public static final byte NPC_BUILDING = 11;
    public static final byte NPC_GIFT = 6;
    public static final byte NPC_GUILD = 10;
    public static final byte NPC_JUMP_MAP = 3;
    public static final byte NPC_JUMP_MAP_AREA = 8;
    public static final byte NPC_MISSION = 0;
    public static final byte NPC_MONSTER = 1;
    public static final byte NPC_MSS_ACCEPT = 3;
    public static final byte NPC_MSS_NONE = 0;
    public static final byte NPC_MSS_NOT_ACCEPT = 4;
    public static final byte NPC_MSS_NOT_SUBMIT = 2;
    public static final byte NPC_MSS_SUBMIT = 1;
    public static final byte NPC_PET_RECOVER = 12;
    public static final byte NPC_POWER = 5;
    public static final byte NPC_SHOP = 2;
    public static final byte NPC_SIGN = 4;
    public static final byte NPC_TEACHER = 7;
    public static final byte NPC_TRADE = 9;
    public static final byte POWER_NPC_BATTLE = 1;
    public static final byte POWER_NPC_JUMPMAP = 0;
    public static final byte POWER_NPC_SHOP = 2;
    public static final byte POWER_NPC_TEACHER = 3;
    private static final byte SHOW_PLAYER_GRID = 72;
    public static final int SHOW_WELCOME_RANGE = 48;
    public static final byte STATUS_ENABLE = 2;
    public static final short STATUS_GUIDE_NPC = 128;
    public static final byte STATUS_HIDE_PLAYER = 64;
    public static final short STATUS_INIT_ENABLE = 2048;
    public static final short STATUS_INIT_VISIBLE = 1024;
    public static final byte STATUS_JUMP_ICON = 32;
    public static final byte STATUS_MISSION_DATA_USE = 8;
    public static final byte STATUS_MISSION_LOAD_EVERY_TIME = 16;
    public static final byte STATUS_PASSABLE = 4;
    public static final byte STATUS_VISIBLE = 1;
    public static NPC hideCheckNPC1;
    public static NPC hideCheckNPC2;
    public static NPC hideCheckNPC3;
    public short[] battleID;
    public short[] battleReqMissionID;
    public byte[] battleReqMissionState;
    public short businessIcon;
    short comeOutCounter;
    private short comeOutTime;
    public byte[] jumpMapGx;
    public byte[] jumpMapGy;
    public short[] jumpMapID;
    public short[] jumpMapReqMissionID;
    public byte[] jumpMapReqMissionState;
    public String[] menuBattle;
    public String[] menuJumpMap;
    public String[] menuShop;
    public String[] menuTeacher;
    public short[] missionData;
    public byte missionGroupID;
    public Vector missions;
    private long nextMoveTime;
    public byte npcType;
    public byte rangeX;
    public byte rangeY;
    public short[] shopID;
    public short[] shopReqMissionID;
    public byte[] shopReqMissionState;
    public int sourceGx;
    public int sourceGy;
    public String talkDetail;
    public short[] teacherId;
    public short[] teacherReqMissionID;
    public byte[] teacherReqMissionState;
    public String topic;
    public String welcome;
    public MessageFrame welcomeFrame;

    public static void readMissionNPCData(NPC npc, DataInputStream dataInputStream) throws Exception {
    }

    public void checkRelaMissionVisible() {
        if (this.missionData == null) {
            return;
        }
        if (!isTabStatus(1024) && this.missionData[0] > 0) {
            Player player = GameWorld.myPlayer;
            short[] sArr = this.missionData;
            if (Mission.checkPlayerMissionStatus(player, sArr[0], (byte) sArr[1])) {
                setTabStatus(true, 1024);
                setVisible(true);
                setEnable(true);
            }
        }
        if (isTabStatus(2048) || this.missionData[2] <= 0) {
            return;
        }
        Player player2 = GameWorld.myPlayer;
        short[] sArr2 = this.missionData;
        if (Mission.checkPlayerMissionStatus(player2, sArr2[2], (byte) sArr2[3])) {
            setTabStatus(true, 2048);
            setVisible(false);
            setEnable(false);
            this.comeOutCounter = (short) -1;
        }
    }

    public boolean isNeedLoadFromServer(int i) {
        if (!FragmentData.isServerSpr(i) || getPlayerSprite() != null) {
            return false;
        }
        if (this.missionData != null && !isVisible() && (this.npcType != 1 || !isTabStatus(1024) || isTabStatus(2048))) {
            return false;
        }
        setTabStatus(true, 65536);
        return true;
    }

    public void resetVisibleData() {
        setTabStatus(false, 1024);
        setTabStatus(false, 2048);
        setVisible(isInitVisible());
        setEnable(isInitEnable());
        this.comeOutCounter = (short) -1;
    }

    public Mission getMissonById(short s) {
        if (this.missions == null) {
            return null;
        }
        for (int i = 0; i < this.missions.size(); i++) {
            Mission mission = (Mission) this.missions.elementAt(i);
            if (mission != null && mission.getId() == s) {
                return mission;
            }
        }
        return null;
    }

    public NPC() {
        super((byte) 1);
        this.rangeX = (byte) 0;
        this.rangeY = (byte) 0;
        this.sourceGx = 0;
        this.sourceGy = 0;
        this.missions = null;
        this.comeOutCounter = (short) -1;
        this.nextMoveTime = 0L;
    }

    public void hide(boolean z) {
        if (isVisible()) {
            setVisible(false);
            setEnable(false);
            if (z) {
                this.comeOutCounter = (short) (this.comeOutTime * 10);
            } else {
                this.comeOutCounter = (short) 150;
            }
        }
    }

    @Override // com.hz.actor.Model
    public void logic() {
        short s = this.comeOutCounter;
        if (s > 0) {
            short s2 = (short) (s - 1);
            this.comeOutCounter = s2;
            if (s2 <= 0) {
                setVisible(true);
                setEnable(true);
                return;
            }
            return;
        }
        super.logic();
        if (this.controlList.isEmpty() && System.currentTimeMillis() > this.nextMoveTime && isNPCInScreen(GameMap.offsetX, GameMap.offsetY)) {
            createMoveControl();
        }
    }

    private void createMoveControl() {
        GameMap gameMap;
        if (isVisible() && isEnable() && this.npcType != 8 && this.rangeX > 0 && this.rangeY > 0 && (gameMap = GameWorld.gameMap) != null) {
            updateNextMoveTime();
            int iRand = Tool.rand(0, 7);
            int gx = getGx();
            int gy = getGy();
            for (int i = 0; i < 7; i++) {
                iRand = (iRand + 1) % 8;
                if (iRand != 8) {
                    int faceXY = WorldPanel.getFaceXY(gx, gy, iRand);
                    int xKey = Tool.getXKey(faceXY);
                    int yKey = Tool.getYKey(faceXY);
                    if (xKey >= 0 && xKey < gameMap.mapColumns && yKey >= 0 && yKey < gameMap.mapRows && gameMap.isCanPass(xKey, yKey) && Math.abs(xKey - this.sourceGx) <= this.rangeX && Math.abs(yKey - this.sourceGy) <= this.rangeY) {
                        this.controlList.addElement(Control.createMove(this.id, (byte) iRand, (byte) 2, getType()));
                        return;
                    }
                }
            }
        }
    }

    protected void createMoveControlOld() {
        GameMap gameMap;
        if (isVisible() && isEnable() && this.rangeX > 0 && this.rangeY > 0 && (gameMap = GameWorld.gameMap) != null) {
            updateNextMoveTime();
            int iRand = Tool.rand(1, 3);
            int gx = getGx();
            int gy = getGy();
            for (int i = 0; i < iRand; i++) {
                int iRand2 = Tool.rand(0, 7);
                if (iRand2 != 8) {
                    int faceXY = WorldPanel.getFaceXY(gx, gy, iRand2);
                    int xKey = Tool.getXKey(faceXY);
                    int yKey = Tool.getYKey(faceXY);
                    if (xKey >= 0 && xKey < gameMap.mapColumns && yKey >= 0 && yKey < gameMap.mapRows && gameMap.isCanPass(xKey, yKey) && Math.abs(xKey - this.sourceGx) <= this.rangeX && Math.abs(yKey - this.sourceGy) <= this.rangeY) {
                        this.controlList.addElement(Control.createMove(this.id, (byte) iRand2, (byte) 2, getType()));
                        gy = yKey;
                        gx = xKey;
                    }
                }
            }
        }
    }

    private void updateNextMoveTime() {
        this.nextMoveTime = System.currentTimeMillis() + ((long) (Tool.rand(2, 5) * 1000));
    }

    private boolean isNPCInScreen(int i, int i2) {
        return Tool.isColliding((getPx() + i) - 6, (getPy() + i2) - 26, 36, 50, 0, 0, GameMap.screenWidth, GameMap.screenHeight);
    }

    private final void readNPCSign(DataInputStream dataInputStream) throws Exception {
        setSign(dataInputStream.readByte());
    }

    public int getSign() {
        return (int) this.icon2;
    }

    public void setSign(byte b) {
        if (b < 0 || b > 4) {
            this.icon2 = 0L;
        } else {
            this.icon2 = b;
        }
    }

    public void copyCountryBuildingNPCData(NPC npc) {
        if (npc == null) {
            return;
        }
        this.missionData = npc.missionData;
        this.comeOutTime = npc.comeOutTime;
        this.menuJumpMap = npc.menuJumpMap;
        this.jumpMapID = npc.jumpMapID;
        this.jumpMapGx = npc.jumpMapGx;
        this.jumpMapGy = npc.jumpMapGy;
        this.jumpMapReqMissionID = npc.jumpMapReqMissionID;
        this.jumpMapReqMissionState = npc.jumpMapReqMissionState;
        this.menuBattle = npc.menuBattle;
        this.battleID = npc.battleID;
        this.battleReqMissionID = npc.battleReqMissionID;
        this.battleReqMissionState = npc.battleReqMissionState;
        this.menuShop = npc.menuShop;
        this.shopID = npc.shopID;
        this.shopReqMissionID = npc.shopReqMissionID;
        this.shopReqMissionState = npc.shopReqMissionState;
        this.menuTeacher = npc.menuTeacher;
        this.teacherId = npc.teacherId;
        this.teacherReqMissionID = npc.teacherReqMissionID;
        this.teacherReqMissionState = npc.teacherReqMissionState;
        this.missionGroupID = npc.missionGroupID;
        this.npcType = npc.npcType;
        this.talkDetail = npc.talkDetail;
        this.topic = npc.topic;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c5 A[Catch: Exception -> 0x0118, TryCatch #0 {Exception -> 0x0118, blocks: (B:2:0x0000, B:4:0x006b, B:5:0x0090, B:26:0x0113, B:19:0x00a9, B:20:0x00b0, B:21:0x00c1, B:22:0x00c5, B:23:0x00ea, B:24:0x00fb, B:25:0x0110), top: B:30:0x0000 }] */
    public static NPC fromBytes(DataInputStream dataInputStream) {
        try {
            NPC npc = new NPC();
            npc.readNPCSign(dataInputStream);
            npc.id = dataInputStream.readByte();
            npc.missionGroupID = dataInputStream.readByte();
            npc.npcType = dataInputStream.readByte();
            npc.icon1 = dataInputStream.readShort();
            npc.businessIcon = dataInputStream.readShort();
            npc.name = dataInputStream.readUTF();
            npc.welcome = dataInputStream.readUTF();
            npc.talkDetail = dataInputStream.readUTF();
            npc.status = Tool.byte2short(dataInputStream.readByte());
            npc.setDir(dataInputStream.readByte());
            byte b = dataInputStream.readByte();
            byte b2 = dataInputStream.readByte();
            npc.setPosition(b, b2);
            npc.rangeX = dataInputStream.readByte();
            npc.rangeY = dataInputStream.readByte();
            if (npc.isUseMissionData()) {
                short[] sArr = new short[4];
                npc.missionData = sArr;
                sArr[0] = dataInputStream.readShort();
                npc.missionData[1] = dataInputStream.readByte();
                npc.missionData[2] = dataInputStream.readShort();
                npc.missionData[3] = dataInputStream.readByte();
            }
            byte b3 = npc.npcType;
            if (b3 == 0) {
                readMissionNPCData(npc, dataInputStream);
            } else if (b3 == 1) {
                npc.battleID = new short[]{dataInputStream.readShort()};
                npc.comeOutTime = Tool.byte2short(dataInputStream.readByte());
            } else if (b3 == 2) {
                npc.topic = dataInputStream.readUTF();
                npc.shopID = new short[]{dataInputStream.readShort()};
            } else if (b3 == 3) {
                npc.topic = dataInputStream.readUTF();
                npc.jumpMapID = new short[]{dataInputStream.readShort()};
                npc.jumpMapGx = new byte[]{dataInputStream.readByte()};
                npc.jumpMapGy = new byte[]{dataInputStream.readByte()};
            } else if (b3 == 5) {
                readPowerNPCData(npc, dataInputStream);
            } else if (b3 == 7) {
                npc.topic = dataInputStream.readUTF();
                npc.teacherId = new short[]{dataInputStream.readShort()};
            } else if (b3 == 8) {
                npc.topic = dataInputStream.readUTF();
                npc.jumpMapID = new short[]{dataInputStream.readShort()};
                npc.jumpMapGx = new byte[]{dataInputStream.readByte()};
                npc.jumpMapGy = new byte[]{dataInputStream.readByte()};
            } else if (b3 == 9) {
                npc.topic = dataInputStream.readUTF();
            }
            npc.sourceGx = b;
            npc.sourceGy = b2;
            return npc;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void readPowerNPCData(NPC npc, DataInputStream dataInputStream) throws Exception {
        if (npc == null) {
            return;
        }
        readMissionNPCData(npc, dataInputStream);
        int i = dataInputStream.readByte();
        if (i > 0) {
            npc.menuJumpMap = new String[i];
            npc.jumpMapID = new short[i];
            npc.jumpMapGx = new byte[i];
            npc.jumpMapGy = new byte[i];
            npc.jumpMapReqMissionID = new short[i];
            npc.jumpMapReqMissionState = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                npc.menuJumpMap[i2] = dataInputStream.readUTF();
                npc.jumpMapID[i2] = dataInputStream.readShort();
                npc.jumpMapGx[i2] = dataInputStream.readByte();
                npc.jumpMapGy[i2] = dataInputStream.readByte();
                npc.jumpMapReqMissionID[i2] = dataInputStream.readShort();
                npc.jumpMapReqMissionState[i2] = dataInputStream.readByte();
            }
        }
        int i3 = dataInputStream.readByte();
        if (i3 > 0) {
            npc.menuBattle = new String[i3];
            npc.battleID = new short[i3];
            npc.battleReqMissionID = new short[i3];
            npc.battleReqMissionState = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                npc.menuBattle[i4] = dataInputStream.readUTF();
                npc.battleID[i4] = dataInputStream.readShort();
                npc.battleReqMissionID[i4] = dataInputStream.readShort();
                npc.battleReqMissionState[i4] = dataInputStream.readByte();
            }
        }
        int i5 = dataInputStream.readByte();
        if (i5 > 0) {
            npc.menuShop = new String[i5];
            npc.shopID = new short[i5];
            npc.shopReqMissionID = new short[i5];
            npc.shopReqMissionState = new byte[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                npc.menuShop[i6] = dataInputStream.readUTF();
                npc.shopID[i6] = dataInputStream.readShort();
                npc.shopReqMissionID[i6] = dataInputStream.readShort();
                npc.shopReqMissionState[i6] = dataInputStream.readByte();
            }
        }
        int i7 = dataInputStream.readByte();
        if (i7 > 0) {
            npc.menuTeacher = new String[i7];
            npc.teacherId = new short[i7];
            npc.teacherReqMissionID = new short[i7];
            npc.teacherReqMissionState = new byte[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                npc.menuTeacher[i8] = dataInputStream.readUTF();
                npc.teacherId[i8] = dataInputStream.readShort();
                npc.teacherReqMissionID[i8] = dataInputStream.readShort();
                npc.teacherReqMissionState[i8] = dataInputStream.readByte();
            }
        }
    }

    public boolean isGuide() {
        return (this.status & 128) != 0;
    }

    public void clearGuide() {
        this.status &= -129;
    }

    public boolean isEnable() {
        return (this.status & 2) != 0;
    }

    public void setEnable(boolean z) {
        if (z) {
            this.status |= 2;
        } else {
            this.status &= -3;
        }
    }

    public void setVisible(boolean z) {
        if (z) {
            this.status |= 1;
        } else {
            this.status &= -2;
        }
        if (this.playerSprite != null) {
            this.playerSprite.setSpriteVisible(z);
        }
    }

    public boolean isPassble() {
        return (this.status & 4) != 0;
    }

    public void setPassable(boolean z) {
        if (z) {
            this.status |= 4;
        } else {
            this.status &= -5;
        }
    }

    public boolean isVisible() {
        return (this.status & 1) != 0;
    }

    public boolean isInitVisible() {
        return (this.status & 1024) != 0;
    }

    public void setInitVisible(boolean z) {
        if (z) {
            this.status |= 1024;
        } else {
            this.status &= -1025;
        }
    }

    public boolean isInitEnable() {
        return (this.status & 2048) != 0;
    }

    public void setInitEnable(boolean z) {
        if (z) {
            this.status |= 2048;
        } else {
            this.status &= -2049;
        }
    }

    public boolean isUseMissionData() {
        return (this.status & 8) != 0;
    }

    public boolean isMissionLoadEveryTime() {
        return (this.status & 16) != 0;
    }

    public boolean isJumpIcon() {
        return (this.status & 32) != 0;
    }

    public static void clearHideNPCs() {
        hideCheckNPC1 = null;
        hideCheckNPC2 = null;
        hideCheckNPC3 = null;
    }

    private boolean isHidePlayer() {
        return (this.status & 64) != 0;
    }

    public void checkSetHidePlayer() {
        if (isVisible() && isHidePlayer()) {
            if (hideCheckNPC1 == null) {
                hideCheckNPC1 = this;
            } else if (hideCheckNPC2 == null) {
                hideCheckNPC2 = this;
            } else if (hideCheckNPC3 == null) {
                hideCheckNPC3 = this;
            }
        }
    }

    public static boolean isPlayerSHow(Model model) {
        return (model == null || isNear(hideCheckNPC1, model) || isNear(hideCheckNPC2, model) || isNear(hideCheckNPC3, model)) ? false : true;
    }

    private static boolean isNear(NPC npc, Model model) {
        if (npc != null && npc.isVisible() && npc.isHidePlayer()) {
            return Math.abs(npc.getPx() - model.getPx()) <= 72 && Math.abs(npc.getPy() - model.getPy()) <= 72;
        }
        return false;
    }

    private void init() {
        this.talkDetail = Mission.convertDesc(this.talkDetail);
        this.welcome = Mission.convertDesc(this.welcome);
        setInitVisible(isVisible());
        setInitEnable(isEnable());
        initWelcomeFrame();
        checkRelaMissionVisible();
    }

    private void initSprite() {
        if (this.icon1 > 0 && !FragmentData.isServerSpr((int) this.icon1)) {
            this.playerSprite = GameSprite.createSprite((int) this.icon1);
            if (this.playerSprite != null) {
                this.playerSprite.setSpriteVisible(isVisible());
            }
            setAnimationByDir(false);
        }
    }

    private void initWelcomeFrame() {
        if (Tool.isNullText(this.welcome) || this.npcType == 1) {
            return;
        }
        this.welcomeFrame = new MessageFrame(this.welcome, GameCanvas.SCREEN_WIDTH / 3, 1, 1, true);
        setTabStatus(true, 8);
    }

    public static void initNPCListData(NPC[] npcArr) {
        clearHideNPCs();
        if (npcArr == null) {
            return;
        }
        GameWorld.setLoginSetting(false, 65536);
        for (NPC npc : npcArr) {
            if (npc == null) {
                return;
            }
            npc.initSprite();
            npc.checkSetHidePlayer();
            if (npc.npcType != 1 && npc.isGuide() && npc.getSign() == 3) {
                GameWorld.setGuide(1);
                GameWorld.setLoginSetting(true, 65536);
            }
        }
    }

    public static NPC[] loadNPC(DataInputStream dataInputStream) throws Exception {
        int iByte2short = Tool.byte2short(dataInputStream.readByte());
        NPC[] npcArr = new NPC[iByte2short];
        for (int i = 0; i < iByte2short; i++) {
            NPC npcFromBytes = fromBytes(dataInputStream);
            npcFromBytes.init();
            npcArr[i] = npcFromBytes;
        }
        return npcArr;
    }

    public static final NPC[] parseNPCData(byte[] bArr) {
        NPC[] npcArrLoadNPC = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            npcArrLoadNPC = loadNPC(dataInputStream);
        } catch (Exception unused) {
        } finally {
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseInputStream(dataInputStream);
        }
        return npcArrLoadNPC;
    }

    private static void doGetMissionData(NPC npc) {
        Message receiveMsg;
        if (npc == null) {
            return;
        }
        GameWorld.npcid = npc.id;
        if (MsgHandler.waitForRequest(MsgHandler.createGetMissionDataMsg((short) npc.id)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                vector.addElement(Mission.fromBytes(receiveMsg.getBytes()));
            }
            npc.missions = vector;
            MsgHandler.processDataMonsterGroupMsg(receiveMsg);
            if (MsgHandler.processDataMonsterMsg(receiveMsg)) {
                MsgHandler.processDataMonsterAIMsg(receiveMsg);
            }
        }
    }

    public static void doGetCountryBuildingNPC(NPC npc) {
        int id;
        NPC[] npcArrDoGetNPCData;
        if (npc == null || npc.isTabStatus(4096)) {
            return;
        }
        npc.setTabStatus(true, 4096);
        if (Define.isAllocateCountryMap(GameWorld.getCurMapID()) && (id = npc.getId()) >= 1 && id <= 13 && (npcArrDoGetNPCData = doGetNPCData(new byte[]{(byte) id})) != null && npcArrDoGetNPCData.length > 0) {
            npc.copyCountryBuildingNPCData(npcArrDoGetNPCData[0]);
        }
    }

    public static NPC[] doGetNPCData(byte[] bArr) {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createGetNPCData(bArr)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            return parseNPCData(receiveMsg.getBytes());
        }
        return null;
    }

    public static boolean doNpc(NPC npc) {
        Player player;
        Vector vector;
        if (npc == null || !npc.isEnable() || (player = GameWorld.myPlayer) == null) {
            return false;
        }
        player.setAnimationByDir(false);
        doGetCountryBuildingNPC(npc);
        byte b = npc.npcType;
        if ((b == 0 || b == 5) && (npc.isMissionLoadEveryTime() || !npc.isTabStatus(4))) {
            doGetMissionData(npc);
            npc.setTabStatus(true, 4);
        }
        if (Mission.isHaveSubmitMission(player, npc)) {
            doMissionNpc(player, npc);
            return true;
        }
        if (doSpecialNpc(player, npc)) {
            return true;
        }
        if (npc.talkDetail == null && ((vector = npc.missions) == null || vector.size() <= 0)) {
            return true;
        }
        doMissionNpc(player, npc);
        return true;
    }

    private static boolean doSpecialNpc(Player player, NPC npc) {
        if (npc == null) {
            return false;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        byte b = npc.npcType;
        int i = 3;
        if (b != 3 && b != 8) {
            if (b == 7) {
                i = 5;
            } else if (b == 2) {
                i = 4;
            } else {
                i = b == 9 ? 6 : -1;
            }
        }
        if (i < 0) {
            return false;
        }
        vector.addElement(new Object[]{npc.topic});
        vector2.addElement(new Object[]{new Integer(i), npc});
        if (npc.npcType == 9) {
            vector.addElement(new Object[]{npc.topic + "(Bản cũ)"});
            vector2.addElement(new Object[]{new Integer(8), npc});
        }
        vector.addElement(new Object[]{GameText.getText(GameText.TI_QUIT)});
        vector2.addElement(new Object[]{new Integer(7)});
        UIObject uIObject = new UIObject(null);
        uIObject.setPlayer(player);
        uIObject.setNpc(npc);
        UIHandler.createMissionUI(npc.name, npc.talkDetail, vector, vector2, null, (byte) 1, uIObject);
        return true;
    }

    public static void handleChoiceMissionAction(Mission mission, NPC npc) {
        byte b;
        Player player = GameWorld.myPlayer;
        if (player == null || mission == null || npc == null) {
            return;
        }
        if (player.getMissionById(mission.getId()) != null) {
            if (mission.isComplete(player) && mission.isVisibleAndSubmit(npc, GameWorld.getCurMapID())) {
                doMissionInfoView(player, mission, npc, (byte) 10);
                return;
            } else {
                doMissionInfoView(player, mission, npc, (byte) 8);
                return;
            }
        }
        if (mission.isCanAccept(player)) {
            if (mission.isEscort()) {
                b = 4;
            } else {
                b = mission.isDirectSubmit() ? (byte) 5 : (byte) 7;
            }
            doMissionInfoView(player, mission, npc, b);
            return;
        }
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_NPC_MISSION_NOT_READY, PowerString.makeColorString(mission.name, 16776960)) + "\n" + mission.dialogNotStartNotReady);
    }

    public static void doMissionInfoView(Mail mail) {
        UIObject uIObject = new UIObject(null);
        uIObject.setMail(mail);
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        String text = GameText.getText(67);
        if (mail.isTabStatus(1)) {
            text = GameText.getText(4);
        }
        vector.addElement(new Object[]{text});
        vector2.addElement(new Integer(UIHandler.EVENT_ALL_MAIL_PICK));
        UIHandler.createMissionUI(mail.title, mail.getMissionRewardDesc(), vector, vector2, mail.selectItem, (byte) 11, uIObject);
    }

    public static void doMissionInfoView(Player player, Mission mission, NPC npc, byte b) {
        doMissionInfoView(player, mission, npc, b, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x02e4  */
    public static void doMissionInfoView(Player player, Mission mission, NPC npc, byte b, UIHandler uIHandler) {
        String offsetLineDesc;
        String doingDesc;
        Item[] itemArr;
        UIObject uIObject = new UIObject(null);
        uIObject.setPlayer(player);
        uIObject.setMission(mission);
        uIObject.setNpc(npc);
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        switch (b) {
            case 3:
                offsetLineDesc = mission.getOffsetLineDesc();
                vector.addElement(new Object[]{GameText.getText(27)});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_OFF_ACTIVATE));
                itemArr = null;
                break;
            case 4:
                offsetLineDesc = mission.getEscortDesc();
                vector.addElement(new Object[]{GameText.STR_NPC_MISSION_ESCORT});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_ACCEPT));
                itemArr = null;
                break;
            case 5:
                offsetLineDesc = mission.desc;
                if (!Tool.isNullText(mission.dialogStartFinish)) {
                    vector.addElement(new Object[]{GameText.STR_NPC_MISSION_ASK});
                    vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_DIRECT_STEP2));
                } else {
                    vector.addElement(new Object[]{"Chọn"});
                    vector2.addElement(new Integer(11026));
                }
                itemArr = null;
                break;
            case 6:
                offsetLineDesc = mission.dialogStartFinish;
                vector.addElement(new Object[]{"Chọn"});
                vector2.addElement(new Integer(11026));
                itemArr = null;
                break;
            case 7:
                offsetLineDesc = mission.getDetails(false);
                if (mission.isRandomMission()) {
                    offsetLineDesc = RandomMission.getRandomMissionDoingDesc((RandomMission) mission) + mission.getDetails(false);
                }
                vector.addElement(new Object[]{GameText.getText(27)});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_ACCEPT));
                itemArr = null;
                break;
            case 8:
                doingDesc = mission.getDoingDesc(false);
                if (mission.acceptBattleID > 0) {
                    vector.addElement(new Object[]{GameText.STR_NPC_MISSION_CONTINUE});
                    vector2.addElement(new Integer(1000));
                }
                vector.addElement(new Object[]{GameText.getText(65)});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_PATH));
                vector.addElement(new Object[]{GameText.getText(29)});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_DEL));
                offsetLineDesc = doingDesc;
                itemArr = null;
                break;
            case 9:
                String details = mission.getDetails(true);
                if (mission.isRandomMission()) {
                    RandomMission randomMission = (RandomMission) mission;
                    details = RandomMission.getRandomMissionDoingDesc(randomMission) + mission.getDetails(true);
                    vector.addElement(new Object[]{GameText.getText(4)});
                    vector2.addElement(new Integer(-1));
                    byte b2 = randomMission.rmissionStatus;
                    String text = GameText.getText(169);
                    if (b2 == 1) {
                        vector.addElement(new Object[]{GameText.getText(171)});
                        vector2.addElement(new Integer(11026));
                        text = GameText.getText(173);
                    }
                    vector.addElement(new Object[]{GameText.getText(29)});
                    vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_DEL));
                    vector.addElement(new Object[]{text});
                    vector2.addElement(new Integer(11030));
                } else {
                    vector.addElement(new Object[]{GameText.getText(65)});
                    vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_PATH));
                    vector.addElement(new Object[]{GameText.getText(29)});
                    vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_DEL));
                }
                offsetLineDesc = details;
                itemArr = null;
                break;
            case 10:
                offsetLineDesc = mission.getSubmitDetails();
                vector.addElement(new Object[]{GameText.getText(28)});
                vector2.addElement(new Integer(11026));
                itemArr = mission.selectItems;
                break;
            case 11:
            default:
                offsetLineDesc = "";
                itemArr = null;
                break;
            case 12:
                String strManageString = mission.simpleDesc;
                if (Tool.isNullText(strManageString)) {
                    strManageString = Utilities.manageString(GameText.STR_NPC_MISSION_ACCEPT, PowerString.makeColorString(mission.name, 16776960));
                }
                String conditionDesc = mission.getConditionDesc(mission.submitCondition);
                if (!Tool.isNullText(conditionDesc)) {
                    strManageString = strManageString + "\n" + PowerString.makeColorString(GameText.STR_NPC_MISSION_DEST, 16776960) + conditionDesc;
                }
                doingDesc = strManageString + "\nCó dùng tự động tìm đường không?";
                vector.addElement(new Object[]{GameText.getText(65)});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_PATH));
                vector.addElement(new Object[]{GameText.getText(4)});
                vector2.addElement(new Integer(-1));
                offsetLineDesc = doingDesc;
                itemArr = null;
                break;
            case 13:
                doingDesc = Utilities.manageString(GameText.STR_NPC_MISSION_FINISH, PowerString.makeColorString(mission.name, 16776960)) + "\nCó dùng tự động tìm đường không?";
                vector.addElement(new Object[]{GameText.getText(65)});
                vector2.addElement(new Integer(UIHandler.EVENT_ALL_TASK_PATH));
                vector.addElement(new Object[]{GameText.getText(4)});
                vector2.addElement(new Integer(-1));
                offsetLineDesc = doingDesc;
                itemArr = null;
                break;
            case 14:
                if (mission.isRandomMission()) {
                    offsetLineDesc = ((RandomMission) mission).getRandomMissionTime();
                    vector.addElement(new Object[]{GameText.getText(4)});
                    vector2.addElement(new Integer(-1));
                    vector.addElement(new Object[]{GameText.getText(169)});
                    vector2.addElement(new Integer(11030));
                } else {
                    offsetLineDesc = "";
                }
                itemArr = null;
                break;
        }
        UIHandler.createMissionUI(mission.name, offsetLineDesc, vector, vector2, itemArr, b, uIObject, uIHandler);
    }

    public static void handlerMissionNPCAction(NPC npc, Object[] objArr) {
        int iIntValue = ((Integer) objArr[0]).intValue();
        switch (iIntValue) {
            case 0:
                UIHandler.alertMessage((String) objArr[1]);
                break;
            case 1:
                handleChoiceMissionAction((Mission) objArr[1], npc);
                break;
            case 2:
                byte bByteValue = ((Integer) objArr[1]).byteValue();
                byte bByteValue2 = ((Integer) objArr[2]).byteValue();
                if (bByteValue == 0) {
                    GameWorld.doJumpMap(npc.jumpMapID[bByteValue2], npc.jumpMapGx[bByteValue2], npc.jumpMapGy[bByteValue2]);
                    break;
                } else if (bByteValue == 1) {
                    GameWorld.toBattle(npc.battleID[bByteValue2]);
                    break;
                } else if (bByteValue == 2) {
                    GameWorld.doBrowseShop(npc.shopID[bByteValue2], npc);
                    break;
                } else if (bByteValue == 3) {
                    GameWorld.openShopSkill(npc.teacherId[bByteValue2]);
                    break;
                }
                break;
            case 3:
                GameWorld.doJumpMap(npc.jumpMapID[0], npc.jumpMapGx[0], npc.jumpMapGy[0]);
                break;
            case 4:
                GameWorld.doBrowseShop(npc.shopID[0], npc);
                break;
            case 5:
                GameWorld.openShopSkill(npc.teacherId[0]);
                break;
            case 6:
            case 8:
                Player player = GameWorld.myPlayer;
                if (player != null && !player.isShopMode()) {
                    UIHandler.closeAllUI();
                    UIHandler.createGoodsUI(iIntValue == 6);
                    break;
                }
                break;
            case 7:
                UIHandler.closeAllUI();
                break;
        }
    }

    private static void doMissionNpc(Player player, NPC npc) {
        byte b;
        byte missionStatus;
        if (player == null || npc == null || (b = npc.npcType) == 1 || b == 4) {
            return;
        }
        int curMapID = GameWorld.getCurMapID();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        Mission[] missionArr = player.missionList;
        if (missionArr != null && missionArr.length > 0) {
            for (Mission mission : missionArr) {
                if (mission != null && mission.isVisibleAndSubmit(npc, curMapID)) {
                    byte missionStatus2 = mission.getMissionStatus(player);
                    vector.addElement(new Object[]{mission.name, new Integer(missionStatus2)});
                    Object[] objArr = {new Integer(1), mission};
                    vector2.addElement(objArr);
                    if (missionStatus2 == 0) {
                        vector3.addElement(objArr);
                    }
                }
            }
        }
        Vector vector4 = npc.missions;
        if (vector4 != null && vector4.size() > 0) {
            for (int i = 0; i < vector4.size(); i++) {
                Mission mission2 = (Mission) vector4.elementAt(i);
                if (mission2 != null && player.getMissionById(mission2.getId()) == null && !Mission.isMissionFinish(player, mission2.getId()) && ((missionStatus = mission2.getMissionStatus(player)) != 3 || mission2.isShowNotAcceptMission(player))) {
                    vector.addElement(new Object[]{mission2.name, new Integer(missionStatus)});
                    Object[] objArr2 = {new Integer(1), mission2};
                    vector2.addElement(objArr2);
                    if (missionStatus == 0) {
                        vector3.addElement(objArr2);
                    }
                }
            }
        }
        if (npc.npcType == 5) {
            addPowerNPCChoice(player, npc, vector, vector2);
        }
        if (vector.size() == 1 && vector2.size() == 1) {
            Object[] objArr3 = (Object[]) vector2.elementAt(0);
            if (objArr3 != null && ((Integer) objArr3[0]).intValue() == 1) {
                handlerMissionNPCAction(npc, objArr3);
                return;
            }
        } else if (vector3.size() == 1 && npc.npcType == 0) {
            handlerMissionNPCAction(npc, (Object[]) vector3.elementAt(0));
            return;
        }
        vector.addElement(new Object[]{GameText.getText(GameText.TI_QUIT)});
        vector2.addElement(new Object[]{new Integer(7)});
        UIObject uIObject = new UIObject(null);
        uIObject.setPlayer(player);
        uIObject.setNpc(npc);
        UIHandler.createMissionUI(npc.name, npc.talkDetail, vector, vector2, null, (byte) 1, uIObject);
    }

    private static void addPowerNPCChoice(Player player, NPC npc, Vector vector, Vector vector2) {
        if (npc == null || vector == null || vector2 == null) {
            return;
        }
        String[] strArr = npc.menuJumpMap;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < npc.menuJumpMap.length; i++) {
                if (Mission.checkPlayerMissionStatus(player, npc.jumpMapReqMissionID[i], npc.jumpMapReqMissionState[i])) {
                    vector.addElement(new Object[]{npc.menuJumpMap[i]});
                    vector2.addElement(new Object[]{new Integer(2), new Integer(0), new Integer((byte) i)});
                }
            }
        }
        String[] strArr2 = npc.menuBattle;
        if (strArr2 != null && strArr2.length > 0) {
            for (int i2 = 0; i2 < npc.menuBattle.length; i2++) {
                if (Mission.checkPlayerMissionStatus(player, npc.battleReqMissionID[i2], npc.battleReqMissionState[i2])) {
                    vector.addElement(new Object[]{npc.menuBattle[i2]});
                    vector2.addElement(new Object[]{new Integer(2), new Integer(1), new Integer((byte) i2)});
                }
            }
        }
        String[] strArr3 = npc.menuShop;
        if (strArr3 != null && strArr3.length > 0) {
            for (int i3 = 0; i3 < npc.menuShop.length; i3++) {
                if (Mission.checkPlayerMissionStatus(player, npc.shopReqMissionID[i3], npc.shopReqMissionState[i3])) {
                    vector.addElement(new Object[]{npc.menuShop[i3]});
                    vector2.addElement(new Object[]{new Integer(2), new Integer(2), new Integer((byte) i3)});
                }
            }
        }
        String[] strArr4 = npc.menuTeacher;
        if (strArr4 == null || strArr4.length <= 0) {
            return;
        }
        for (int i4 = 0; i4 < npc.menuTeacher.length; i4++) {
            if (Mission.checkPlayerMissionStatus(player, npc.teacherReqMissionID[i4], npc.teacherReqMissionState[i4])) {
                vector.addElement(new Object[]{npc.menuTeacher[i4]});
                vector2.addElement(new Object[]{new Integer(2), new Integer(3), new Integer((byte) i4)});
            }
        }
    }

    public boolean isInJumpMapArea(int i, int i2) {
        int i3 = this.sourceGx;
        byte b = this.rangeX;
        if (i < i3 - b || i > i3 + b) {
            return false;
        }
        int i4 = this.sourceGy;
        byte b2 = this.rangeY;
        return i2 >= i4 - b2 && i2 <= i4 + b2;
    }
}
