package com.hz.main;

import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.common.Tool;
import com.hz.map.GameMap;
import com.hz.map.PlayerLayer;
import com.hz.net.GZIP;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentData {
    public static final int BATTLE_DEFAUT_MONSTER_ID = 1232;
    private static final int MAX_DATA_CACHE = 50000;
    private static final int SPR_FR_START = 20000;
    private static final int SPR_SERVER_START = 4000;
    public static final byte TYPE_FR = 0;
    public static final byte TYPE_SIMPLE_SPR = 2;
    public static final byte TYPE_SPR = 1;
    private static Hashtable frDataHash;
    private static Hashtable sprHash;
    public byte[] data;
    public byte[] pngData;
    public byte type = 0;

    public static boolean isServerFragment(int i) {
        return i >= 20000;
    }

    public static boolean isServerSpr(int i) {
        return i >= 4000;
    }

    public static void checkCache() {
        if (Tool.countByteArrayHashSize(sprHash) + Tool.countByteArrayHashSize(frDataHash) >= 50000) {
            Hashtable hashtable = sprHash;
            if (hashtable != null) {
                hashtable.clear();
            }
            Hashtable hashtable2 = frDataHash;
            if (hashtable2 != null) {
                hashtable2.clear();
            }
        }
    }

    public static FragmentData getSprByID(int i) {
        Hashtable hashtable = sprHash;
        if (hashtable == null) {
            return null;
        }
        return (FragmentData) hashtable.get(new Integer(i));
    }

    public static FragmentData getFrDataByID(int i) {
        Hashtable hashtable = frDataHash;
        if (hashtable == null) {
            return null;
        }
        return (FragmentData) hashtable.get(new Integer(i));
    }

    public static void doMapSpriteRequest(boolean z, boolean z2) {
        Hashtable hashtable = new Hashtable();
        NPC[] nPCList = GameWorld.getNPCList();
        int i = 0;
        if (nPCList != null) {
            int i2 = 0;
            while (i < nPCList.length) {
                NPC npc = nPCList[i];
                if (npc != null) {
                    int icon1 = (int) npc.getIcon1();
                    if (npc.isNeedLoadFromServer(icon1)) {
                        Integer num = new Integer(icon1);
                        Hashtable hashtable2 = sprHash;
                        if (hashtable2 == null || hashtable2.get(num) == null) {
                            hashtable.put(num, num);
                        }
                        i2 = 1;
                    }
                }
                i++;
            }
            i = i2;
        }
        if (hashtable.size() <= 0 && i == 1) {
            Worker.addWork(4, null);
        }
        if (z2) {
            doMapSpriteRequest(hashtable);
        }
        if (hashtable.size() <= 0) {
            return;
        }
        doSpriteRequest(hashtable, z);
    }

    private static final void doMapSpriteRequest(Hashtable hashtable) {
        GameMap gameMap;
        PlayerLayer playerLayer;
        if (hashtable == null || (gameMap = GameWorld.gameMap) == null || (playerLayer = gameMap.getPlayerLayer()) == null) {
            return;
        }
        short[] sArr = playerLayer.mapSpriteIDList;
        GameSprite[] gameSpriteArr = playerLayer.mapSprites;
        if (sArr == null || sArr.length <= 0 || gameSpriteArr == null || gameSpriteArr.length != sArr.length) {
            return;
        }
        for (int i = 0; i < sArr.length; i++) {
            short s = sArr[i];
            if (gameSpriteArr[i] == null) {
                if (!isServerSpr(s)) {
                    gameSpriteArr[i] = GameSprite.createSprite(s);
                } else {
                    Integer num = new Integer(s);
                    Hashtable hashtable2 = sprHash;
                    if (hashtable2 != null && hashtable2.get(num) != null) {
                        gameSpriteArr[i] = GameSprite.createWorkerSprite(s, false);
                        sArr[i] = -1;
                    } else {
                        hashtable.put(num, num);
                    }
                }
            }
        }
    }

    public static void doBattleSpriteRequest() {
        Player[] playerArr;
        GameSprite gameSprite;
        Battle battle = GameCanvas.battle;
        if (battle == null || (playerArr = battle.playerList) == null) {
            return;
        }
        Hashtable hashtable = new Hashtable();
        if (playerArr != null) {
            for (Player player : playerArr) {
                if (player != null && player.getType() == 2) {
                    int icon1 = (int) player.getIcon1();
                    if (isServerSpr(icon1) && ((gameSprite = player.battleSprite) == null || gameSprite.getnameID() == 1232)) {
                        Integer num = new Integer(icon1);
                        Hashtable hashtable2 = sprHash;
                        if (hashtable2 == null || hashtable2.get(num) == null) {
                            hashtable.put(num, num);
                        }
                    }
                }
            }
        }
        if (hashtable.size() <= 0) {
            return;
        }
        doSpriteRequest(hashtable, false);
    }

    private static final void doSpriteRequest(Hashtable hashtable, boolean z) {
        short[] sArr;
        short[] sArr2 = new short[hashtable.size()];
        Enumeration enumerationElements = hashtable.elements();
        int i = 0;
        int i2 = 0;
        while (enumerationElements.hasMoreElements()) {
            sArr2[i2] = ((Integer) enumerationElements.nextElement()).shortValue();
            i2++;
        }
        Hashtable hashtable2 = frDataHash;
        if (hashtable2 != null) {
            sArr = new short[hashtable2.size()];
            Enumeration enumerationKeys = frDataHash.keys();
            while (enumerationKeys.hasMoreElements()) {
                sArr[i] = ((Integer) enumerationKeys.nextElement()).shortValue();
                i++;
            }
        } else {
            sArr = null;
        }
        Message messageCreateGetSpriteMessage = MsgHandler.createGetSpriteMessage(sArr2, sArr);
        if (z) {
            MsgHandler.loadingText = GameText.STR_LOADING;
            MsgHandler.waitForRequest(messageCreateGetSpriteMessage);
        } else {
            MsgHandler.sendRequest(messageCreateGetSpriteMessage);
        }
    }

    public static void fromSimpleData(Message message) {
        int i = message.getByte() & 255;
        if (i <= 0) {
            return;
        }
        if (sprHash == null) {
            sprHash = new Hashtable();
        }
        for (int i2 = 0; i2 < i; i2++) {
            short s = message.getShort();
            byte[] bytes = message.getBytes();
            FragmentData fragmentData = new FragmentData();
            fragmentData.type = (byte) 2;
            fragmentData.data = bytes;
            sprHash.put(new Integer(s), fragmentData);
        }
        Worker.addWork(16, null);
        Worker.addWork(4, null);
        if (GameCanvas.battleAni == null || GameCanvas.battleAni.isTag(256)) {
            return;
        }
        Worker.addWork(8, null);
        GameCanvas.battleAni.setTag(256, true);
    }

    public static void fromNormalData(Message message) {
        byte[] bytes = message.getBytes();
        if (bytes == null || bytes.length <= 0) {
            return;
        }
        try {
            int length = bytes.length;
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(GZIP.inflate(bytes));
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            try {
                fromSpr(dataInputStream);
                fromFr(dataInputStream);
            } catch (Exception unused) {
            } catch (Throwable th) {
                Tool.safeCloseInputStream(byteArrayInputStream);
                Tool.safeCloseInputStream(dataInputStream);
                throw th;
            }
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseInputStream(dataInputStream);
            Worker.addWork(16, null);
            Worker.addWork(4, null);
            if (GameCanvas.battleAni == null || GameCanvas.battleAni.isTag(256)) {
                return;
            }
            Worker.addWork(8, null);
            GameCanvas.battleAni.setTag(256, true);
        } catch (Exception unused2) {
        }
    }

    private static final void fromSpr(DataInputStream dataInputStream) throws Exception {
        int i = dataInputStream.readByte() & 255;
        if (i <= 0) {
            return;
        }
        if (sprHash == null) {
            sprHash = new Hashtable();
        }
        for (int i2 = 0; i2 < i; i2++) {
            short s = dataInputStream.readShort();
            byte[] arrayData = getArrayData(dataInputStream);
            if (arrayData != null) {
                Integer num = new Integer(s);
                FragmentData fragmentData = new FragmentData();
                fragmentData.type = (byte) 1;
                fragmentData.data = arrayData;
                sprHash.put(num, fragmentData);
            }
        }
    }

    private static final void fromFr(DataInputStream dataInputStream) throws Exception {
        int i = dataInputStream.readByte() & 255;
        if (i <= 0) {
            return;
        }
        if (frDataHash == null) {
            frDataHash = new Hashtable();
        }
        for (int i2 = 0; i2 < i; i2++) {
            short s = dataInputStream.readShort();
            FragmentData fragmentData = new FragmentData();
            fragmentData.data = getArrayData(dataInputStream);
            fragmentData.pngData = getArrayData(dataInputStream);
            frDataHash.put(new Integer(s), fragmentData);
        }
    }

    private static final byte[] getArrayData(DataInputStream dataInputStream) throws Exception {
        int i = dataInputStream.readShort();
        if (i <= 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = dataInputStream.readByte();
        }
        return bArr;
    }
}
