package com.hz.main;

import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.core.Advertisement;
import com.hz.map.GameMap;
import com.hz.map.PlayerLayer;
import com.hz.sprite.GameSprite;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Worker implements Runnable {
    public static final int WORK_ALL_DONE = 0;
    public static final int WORK_CREATE_BATTLE_SPRITE = 8;
    public static final int WORK_CREATE_GAME_AD = 256;
    public static final int WORK_CREATE_LOGIN_AD = 128;
    public static final int WORK_CREATE_MAP_SPRITE = 16;
    public static final int WORK_CREATE_NPC_SPRITE = 4;
    public static final int WORK_CREATE_PET_SPRITE = 64;
    public static final int WORK_CREATE_PLAYER_SPRITE = 32;
    public static Worker worker = new Worker();
    int workFlag = 0;
    int addWorkFlag = 0;
    private boolean isRunning = true;
    private boolean sleeping = false;
    Vector battleMonsterList = new Vector();
    Vector mapNPCList = new Vector();
    Vector worldModeIDList = new Vector();
    Vector worldPetModeIDList = new Vector();

    public static void closeWorker() {
        Worker worker2 = worker;
        if (worker2 != null) {
            worker2.isRunning = false;
            worker2.notifyMe();
        }
    }

    public Worker() {
        new Thread(this).start();
    }

    public synchronized void notifyMe() {
        if (this.sleeping) {
            notify();
        }
    }

    private static void sleep(long j) {
        try {
            Thread.sleep(j);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        while (this.isRunning) {
            synchronized (this) {
                while (true) {
                    i = this.workFlag;
                    if (i != 0 || this.addWorkFlag != 0) {
                        break;
                    }
                    try {
                        this.sleeping = true;
                        wait();
                        this.sleeping = false;
                    } catch (Exception unused) {
                    }
                    if (!this.isRunning) {
                        return;
                    }
                }
            }
            if (i != 0 || this.addWorkFlag != 0) {
                checkAddWork();
                if (doWork() == 4) {
                    sleep(10L);
                } else {
                    sleep(30L);
                }
            }
        }
    }

    private final void checkAddWork() {
        int i = this.addWorkFlag;
        if (i == 0) {
            return;
        }
        this.addWorkFlag = 0;
        if ((i & 8) != 0) {
            initCreateBattleMonsterSprite();
        } else if ((i & 4) != 0) {
            initCreateNpcSprite();
        }
        this.workFlag = i | this.workFlag;
    }

    public static void addWork(int i, Object obj) {
        Worker worker2 = worker;
        if (worker2 == null) {
            return;
        }
        if ((i & 64) != 0) {
            worker2.addCreatePetSprite((Model) obj);
        } else if ((i & 32) != 0) {
            worker2.addCreatePlayerSprite((Model) obj);
        }
        Worker worker3 = worker;
        worker3.addWorkFlag = i | worker3.addWorkFlag;
        worker3.notifyMe();
    }

    private final boolean doCreateMapSprites() {
        PlayerLayer playerLayer;
        GameMap gameMap = GameWorld.gameMap;
        if (gameMap == null || (playerLayer = gameMap.getPlayerLayer()) == null) {
            return true;
        }
        short[] sArr = playerLayer.mapSpriteIDList;
        GameSprite[] gameSpriteArr = playerLayer.mapSprites;
        if (sArr == null || sArr.length <= 0 || gameSpriteArr == null || gameSpriteArr.length != sArr.length) {
            return true;
        }
        for (int i = 0; i < sArr.length; i++) {
            short s = sArr[i];
            if (s > 0 && gameSpriteArr[i] == null && FragmentData.isServerSpr(s)) {
                gameSpriteArr[i] = GameSprite.createWorkerSprite(s, false);
                sArr[i] = -1;
                return false;
            }
        }
        return true;
    }

    private final boolean initCreateBattleMonsterSprite() {
        Player[] playerArr;
        GameSprite gameSprite;
        this.battleMonsterList.removeAllElements();
        Battle battle = GameCanvas.battle;
        if (battle == null || (playerArr = battle.playerList) == null) {
            return false;
        }
        for (Player player : playerArr) {
            if (player != null && FragmentData.isServerSpr((int) player.getIcon1()) && player.getType() == 2 && ((gameSprite = player.battleSprite) == null || gameSprite.getnameID() == 1232)) {
                this.battleMonsterList.addElement(player);
            }
        }
        return this.battleMonsterList.size() > 0;
    }

    private final boolean doCreateBattleMonsterSprites() {
        if (this.battleMonsterList.size() <= 0) {
            return true;
        }
        Player player = (Player) this.battleMonsterList.elementAt(0);
        this.battleMonsterList.removeElementAt(0);
        if (player == null) {
            return false;
        }
        GameSprite gameSprite = player.battleSprite;
        GameSprite gameSpriteCreateWorkerSprite = GameSprite.createWorkerSprite((int) player.getIcon1(), true);
        if (gameSpriteCreateWorkerSprite != null) {
            boolean zIsSimpleSprite = gameSpriteCreateWorkerSprite.isSimpleSprite();
            gameSpriteCreateWorkerSprite.updateBattleSpriteStatus(gameSprite);
            gameSpriteCreateWorkerSprite.setSimpleSprite(zIsSimpleSprite);
            player.battleSprite = gameSpriteCreateWorkerSprite;
        }
        return this.battleMonsterList.size() <= 0;
    }

    private final boolean initCreateNpcSprite() {
        this.mapNPCList.removeAllElements();
        NPC[] nPCList = GameWorld.getNPCList();
        if (nPCList == null) {
            return false;
        }
        for (NPC npc : nPCList) {
            if (npc != null && npc.isNeedLoadFromServer((int) npc.getIcon1())) {
                this.mapNPCList.addElement(npc);
            }
        }
        return this.mapNPCList.size() > 0;
    }

    private final boolean doCreateNpcSprites() {
        if (this.mapNPCList.size() <= 0) {
            return true;
        }
        NPC npc = (NPC) this.mapNPCList.elementAt(0);
        this.mapNPCList.removeElementAt(0);
        if (npc == null) {
            return false;
        }
        npc.setPlayerSprite(GameSprite.createWorkerSprite((int) npc.getIcon1(), false));
        npc.setVisible(npc.isVisible());
        npc.setAnimationByDir(false);
        npc.setTabStatus(false, 65536);
        return this.mapNPCList.size() <= 0;
    }

    private final boolean doCreatePlayerSprites() {
        if (this.worldModeIDList.size() <= 0) {
            return true;
        }
        Integer num = (Integer) this.worldModeIDList.elementAt(0);
        int iIntValue = num != null ? num.intValue() : -1;
        this.worldModeIDList.removeElementAt(0);
        Model model = GameWorld.getModel(iIntValue);
        if (model == null) {
            return false;
        }
        model.refreshWorldSprite();
        Model[] merList = model.getMerList();
        if (merList != null) {
            for (Model model2 : merList) {
                if (model2 != null) {
                    model2.refreshWorldSprite();
                }
            }
        }
        return this.worldModeIDList.size() <= 0;
    }

    private final void addCreatePlayerSprite(Model model) {
        if (model == null) {
            return;
        }
        this.worldModeIDList.addElement(new Integer(model.getId()));
    }

    private final boolean doCreatePetSprites() {
        if (this.worldPetModeIDList.size() <= 0) {
            return true;
        }
        Integer num = (Integer) this.worldPetModeIDList.elementAt(0);
        this.worldPetModeIDList.removeElementAt(0);
        Model model = GameWorld.getModel(num != null ? num.intValue() : -1);
        if (model == null || model.getPet() == null) {
            return false;
        }
        Model pet = model.getPet();
        if (pet.getPlayerSprite() == null) {
            pet.setPlayerSprite(pet.createSprite(false));
            pet.setSpriteRotateByDir();
        }
        return this.worldPetModeIDList.size() <= 0;
    }

    private final void addCreatePetSprite(Model model) {
        if (model == null) {
            return;
        }
        this.worldPetModeIDList.addElement(new Integer(model.getId()));
    }

    private final int doWork() {
        if ((this.workFlag & 128) != 0) {
            Advertisement.doAdvertisementSendData((byte) 0);
            this.workFlag ^= 128;
        }
        if ((this.workFlag & 256) != 0) {
            Advertisement.doAdvertisementSendData((byte) 1);
            this.workFlag ^= 256;
        }
        if ((this.workFlag & 8) != 0) {
            if (!doCreateBattleMonsterSprites()) {
                return 8;
            }
            this.workFlag ^= 8;
        }
        if ((this.workFlag & 4) != 0) {
            if (!doCreateNpcSprites()) {
                return 4;
            }
            this.workFlag ^= 4;
        }
        if ((this.workFlag & 16) != 0) {
            if (!doCreateMapSprites()) {
                return 16;
            }
            this.workFlag ^= 16;
        }
        if ((this.workFlag & 64) != 0) {
            if (!doCreatePetSprites()) {
                return 64;
            }
            this.workFlag ^= 64;
        }
        if ((this.workFlag & 32) != 0) {
            if (!doCreatePlayerSprites()) {
                return 32;
            }
            this.workFlag ^= 32;
        }
        return 0;
    }
}
