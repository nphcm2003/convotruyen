package com.hz.battle;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.core.Item;
import com.hz.core.Skill;

/* JADX INFO: loaded from: classes2.dex */
public class TargetSelectPanel {
    private static final int INIT_FAIL = -1;
    private static final int INIT_SUCCESS = 1;
    private static final int MAX_SIDE_ROW = 2;
    private static final int MOVE_DOWN = 1;
    private static final int MOVE_LEFT = 2;
    private static final int MOVE_RIGHT = 3;
    private static final int MOVE_UP = 0;
    BattleAniEngine aniEngnie;
    private byte areaType;
    Battle battle;
    private boolean isFinshSelect;
    BattlePanel parentBattlePanel;
    Item selectItem;
    Skill selectSkill;
    private byte[] targetPos;

    public void logic() {
    }

    public byte[] getTargetPos() {
        return this.targetPos;
    }

    public void setTargetPos(byte[] bArr) {
        this.targetPos = bArr;
    }

    public boolean isFinshSelect() {
        return this.isFinshSelect;
    }

    public void setFinshSelect(boolean z) {
        this.isFinshSelect = z;
    }

    public void setSelectItem(Item item) {
        this.selectItem = item;
    }

    public void setSelectSkill(Skill skill) {
        this.selectSkill = skill;
    }

    public TargetSelectPanel(BattlePanel battlePanel, byte b) {
        this.parentBattlePanel = battlePanel;
        if (battlePanel != null) {
            this.aniEngnie = battlePanel.battleAni;
            this.battle = battlePanel.battle;
        }
        this.areaType = b;
    }

    public void init() {
        Battle battle;
        if (initCursor(this.parentBattlePanel.getCursor(), this.areaType, true) == 1) {
            return;
        }
        Player orderPlayer = this.parentBattlePanel.getOrderPlayer();
        initCursor((this.parentBattlePanel == null || orderPlayer == null || (battle = this.battle) == null) ? 0 : battle.searchAICursor(orderPlayer, this.areaType), this.areaType, false);
    }

    private final void moveKeyCursor(int i) {
        int i2;
        byte b;
        int i3;
        byte cursor = this.parentBattlePanel.getCursor();
        int positionSide = Battle.getPositionSide(cursor);
        byte b2 = 20;
        int i4 = 0;
        if (positionSide == 1) {
            i2 = this.battle.rowLeft;
            b = 0;
        } else {
            i2 = this.battle.rowRight;
            b = 20;
        }
        int i5 = cursor - b;
        int i6 = i5 / 2;
        int i7 = i5 % 2;
        if (i == 0) {
            i4 = i6 - 1;
            if (i4 < 0) {
                i4 = i2 - 1;
            }
        } else if (i != 1) {
            if (i == 2) {
                i7--;
                if (i7 < 0) {
                    if (positionSide == 1) {
                        if (i6 >= this.battle.rowRight) {
                            i3 = this.battle.rowRight - 1;
                            i4 = i3;
                        } else {
                            i4 = i6;
                        }
                    } else if (i6 >= this.battle.rowLeft) {
                        i3 = this.battle.rowLeft - 1;
                        b2 = 0;
                        i4 = i3;
                    } else {
                        b2 = 0;
                        i4 = i6;
                    }
                    b = b2;
                    i7 = 1;
                }
            } else if (i == 3 && (i7 = i7 + 1) >= 2) {
                if (positionSide == 1) {
                    if (i6 >= this.battle.rowRight) {
                        i6 = this.battle.rowRight - 1;
                    }
                } else {
                    if (i6 >= this.battle.rowLeft) {
                        i6 = this.battle.rowLeft - 1;
                    }
                    b2 = 0;
                }
                b = b2;
                i7 = 0;
            }
            i4 = i6;
        } else {
            i6++;
            if (i6 < i2) {
                i4 = i6;
            }
        }
        dealCursorLogic((i4 * 2) + i7 + b);
    }

    public void handleKey(int i) {
        if (i == -7) {
            BattleAniEngine battleAniEngine = this.aniEngnie;
            if (battleAniEngine != null && battleAniEngine.isTag(2048)) {
                this.parentBattlePanel.cleanTargetSelect();
                this.parentBattlePanel.gotoPopMenu();
                return;
            } else {
                this.parentBattlePanel.gotoBattleMenu();
            }
        }
        if (i == 35) {
            this.parentBattlePanel.doBattleChat();
            return;
        }
        if (i == 50) {
            moveKeyCursor(0);
            return;
        }
        if (i == 56) {
            moveKeyCursor(1);
            return;
        }
        switch (i) {
            case 52:
                moveKeyCursor(2);
                break;
            case 53:
                dealCursorLogic(this.parentBattlePanel.getCursor());
                break;
            case 54:
                moveKeyCursor(3);
                break;
        }
    }

    public void handlerMouse(int i, int i2) {
        int posData;
        int posData2;
        if (i == -1 || i2 == -1) {
            return;
        }
        for (byte b = 0; b < 34; b = (byte) (b + 1)) {
            short position = this.aniEngnie.getPosition(b, 0);
            short position2 = this.aniEngnie.getPosition(b, 1);
            if (Battle.isLeftSide(b)) {
                posData2 = this.aniEngnie.getPosData(2) + 30;
                posData = this.aniEngnie.getPosData(0);
            } else {
                int posData3 = this.aniEngnie.getPosData(3) + 30;
                posData = this.aniEngnie.getPosData(1);
                posData2 = posData3;
            }
            if (Tool.rectIn(position - (posData2 / 2), position2 - posData, posData2, posData, i, i2)) {
                dealCursorLogic(b);
                return;
            }
        }
    }

    public void dealCursorLogic(int i) {
        if (this.parentBattlePanel.getCursor() == i) {
            if (this.parentBattlePanel.isCursorEnable()) {
                setFinshSelect(true);
                return;
            }
            return;
        }
        initCursor(i, this.areaType, false);
    }

    public int initCursor(int i, byte b, boolean z) {
        Player orderPlayer = this.parentBattlePanel.getOrderPlayer();
        if (orderPlayer == null) {
            return -1;
        }
        Battle battle = this.battle;
        byte[] selectArea = null;
        if (battle != null) {
            if (b == 35) {
                int petOwnerPos = Battle.getPetOwnerPos(orderPlayer);
                if (petOwnerPos >= 0) {
                    selectArea = new byte[]{(byte) petOwnerPos};
                }
            } else {
                selectArea = battle.getSelectArea(orderPlayer.position, i, b);
            }
        }
        boolean zIsCursorEnable = isCursorEnable(selectArea);
        if (z && !zIsCursorEnable) {
            return -1;
        }
        this.parentBattlePanel.setCursorEnable(zIsCursorEnable);
        this.parentBattlePanel.setCursor((byte) i);
        setTargetPos(selectArea);
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    private final boolean isCursorEnable(byte[] bArr) {
        Player orderPlayer;
        if (bArr == null) {
            return false;
        }
        byte orderIndex = this.parentBattlePanel.getOrderIndex();
        int i = 0;
        for (byte b : bArr) {
            Player playerByPos = this.battle.getPlayerByPos(b);
            if (playerByPos != null) {
                if (this.selectItem != null && orderIndex == 3) {
                    if (!playerByPos.isDead() || this.selectItem.isRebornItem()) {
                        i++;
                    }
                } else if (this.selectSkill == null || orderIndex != 2) {
                    if (orderIndex == 1) {
                        if (this.battle.isValidBattlePlayer(playerByPos) && ((orderPlayer = this.parentBattlePanel.getOrderPlayer()) == null || playerByPos.position != orderPlayer.position)) {
                            i++;
                        }
                    } else if (orderIndex != 5 || this.battle.isValidBattlePlayer(playerByPos)) {
                        i++;
                    }
                } else if (Skill.isCanUse(this.parentBattlePanel.getOrderPlayer(), this.selectSkill, null) && !playerByPos.isBattleStatus(1L) && (!playerByPos.isDead() || this.selectSkill.isRebornSkill())) {
                    i++;
                }
            }
        }
        return i > 0;
    }
}
