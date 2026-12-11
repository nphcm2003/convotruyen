package com.hz.main;

import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.map.GameMap;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class WorldPanel {
    public static UIHandler gameworldPanelUI;
    public static Vector myMoveVector = new Vector();
    private static short pointNpcId = -1;
    private static final byte[][] POINTER_NEARFY = {new byte[]{0, 0}, new byte[]{-1, 0}, new byte[]{1, 0}, new byte[]{0, -1}, new byte[]{0, 1}, new byte[]{-1, -1}, new byte[]{1, -1}, new byte[]{-1, 1}, new byte[]{1, 1}, new byte[]{-2, 2}, new byte[]{-2, 1}, new byte[]{-2, 0}, new byte[]{-2, -1}, new byte[]{-2, -2}, new byte[]{-1, -2}, new byte[]{0, -2}, new byte[]{1, -2}, new byte[]{2, -2}, new byte[]{2, -1}, new byte[]{2, 0}, new byte[]{2, 1}, new byte[]{2, 2}, new byte[]{1, 2}, new byte[]{0, 2}, new byte[]{-1, 2}};

    public static byte getDirByKeyPressed(int i) {
        if (i == 50) {
            return (byte) 3;
        }
        if (i == 52) {
            return (byte) 1;
        }
        if (i != 54) {
            return i != 56 ? (byte) 8 : (byte) 2;
        }
        return (byte) 0;
    }

    public static byte getDirByMovePixels(int i, int i2, boolean z) {
        if (i > 0) {
            if (!z) {
                return (byte) 0;
            }
            if (i2 > 0) {
                return (byte) 7;
            }
            return i2 < 0 ? (byte) 6 : (byte) 0;
        }
        if (i >= 0) {
            if (i2 > 0) {
                return (byte) 2;
            }
            return i2 < 0 ? (byte) 3 : (byte) 8;
        }
        if (z) {
            if (i2 > 0) {
                return (byte) 5;
            }
            if (i2 < 0) {
                return (byte) 4;
            }
        }
        return (byte) 1;
    }

    public static int getMoveXByDir(byte b, int i) {
        if (b == 0) {
            return i;
        }
        if (b != 1) {
            return 0;
        }
        return -i;
    }

    public static int getMoveYByDir(byte b, int i) {
        if (b == 2) {
            return i;
        }
        if (b != 3) {
            return 0;
        }
        return -i;
    }

    public static byte getReverseDir(int i) {
        if (i == 0) {
            return (byte) 1;
        }
        if (i == 1) {
            return (byte) 0;
        }
        if (i != 2) {
            return i != 3 ? (byte) 8 : (byte) 2;
        }
        return (byte) 3;
    }

    public static void clearMyMove() {
        Vector vector = myMoveVector;
        if (vector == null) {
            return;
        }
        vector.removeAllElements();
    }

    private static short getPointNpcId() {
        return pointNpcId;
    }

    public static void setPointNpc(int i) {
        pointNpcId = (short) i;
    }

    private static final boolean handleWorldPanelMouse(int i, int i2) {
        GContainer frameContainer;
        GWidget gWidgetSearchPressGWidget;
        UIHandler uIHandler = gameworldPanelUI;
        if (uIHandler == null || (frameContainer = uIHandler.getFrameContainer()) == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(i, i2)) == null) {
            return false;
        }
        GameView.setPointer(i, i2, 1);
        gameworldPanelUI.setActionGWidget(gWidgetSearchPressGWidget);
        gameworldPanelUI.notifyLayerAction(0);
        return true;
    }

    private static final void handleWorldPointer(Player player, int i, int i2, int i3) {
        if (i == -1 || i2 == -1) {
            return;
        }
        if (GameCanvas.isEscortStatus()) {
            GameWorld.gameMap.handleEscortMouse(i, i2);
            return;
        }
        if (handleWorldPanelMouse(i, i2)) {
            myMoveVector.removeAllElements();
            return;
        }
        GameView.setPointer(i, i2, 0);
        if (player.isCanMove()) {
            if (GameWorld.myPlayer.isAutoMove()) {
                doAskCancelAutoMove();
            } else {
                updatePointerMoveVector(player, i, i2, i3);
            }
        }
    }

    private static void doAskCancelAutoMove() {
        if (UIHandler.waitForTwiceSureUI(GameText.STR_GIVE_UP_PATHFINDING, GameText.STR_GIVE_UP_PATHFINDING_ASK, 17) == 10) {
            GameWorld.myPlayer.clearAutoMoveList();
        }
    }

    public static void handleKey(int i, int i2) {
        if (i2 > 0 && GameWorld.myPlayer.isAutoMove()) {
            doAskCancelAutoMove();
            return;
        }
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        byte speed = GameWorld.getSpeed(player);
        if (!UIHandler.hasUI()) {
            handleWorldPointer(player, GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag), GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag), speed);
        }
        if (player.isControlListEmpty()) {
            byte dirByKeyPressed = getDirByKeyPressed(i2);
            int iCorrectMoveDis = 0;
            if (dirByKeyPressed == 8) {
                if (myMoveVector.size() > 0) {
                    int iIntValue = ((Integer) myMoveVector.elementAt(0)).intValue();
                    myMoveVector.removeElementAt(0);
                    iCorrectMoveDis = iIntValue;
                }
            } else {
                myMoveVector.removeAllElements();
            }
            if (!(dirByKeyPressed == 8 && iCorrectMoveDis == 0) && player.isCanMove()) {
                if (UIHandler.hasUI()) {
                    myMoveVector.removeAllElements();
                    return;
                }
                if (iCorrectMoveDis == 0) {
                    iCorrectMoveDis = correctMoveDis(player.getPx(), player.getPy(), getMoveXByDir(dirByKeyPressed, speed), getMoveYByDir(dirByKeyPressed, speed), speed);
                }
                if (iCorrectMoveDis != 0) {
                    handleMoveKey(player, (short) Tool.getXKey(iCorrectMoveDis), (short) Tool.getYKey(iCorrectMoveDis), dirByKeyPressed);
                }
            }
        }
    }

    private static final void updatePointerMoveVector(Player player, int i, int i2, int i3) {
        int i4;
        int i5;
        NPC npcByID;
        if (GameWorld.gameMap == null) {
            return;
        }
        int i6 = i - GameMap.offsetLeftX;
        int i7 = i2 - GameMap.offsetTopY;
        int gx = i6 / 24;
        int gy = i7 / 24;
        if (gx >= GameWorld.gameMap.mapColumns) {
            gx = GameWorld.gameMap.mapColumns - 1;
        }
        if (gy >= GameWorld.gameMap.mapRows) {
            gy = GameWorld.gameMap.mapRows - 1;
        }
        boolean zCheckNpc = checkNpc(player, i6, i7, true);
        if (zCheckNpc && (npcByID = GameWorld.getNpcByID(getPointNpcId())) != null) {
            gx = npcByID.getGx();
            gy = npcByID.getGy();
        }
        int i8 = 0;
        int i9 = gx;
        int i10 = gy;
        while (true) {
            byte[][] bArr = POINTER_NEARFY;
            if (i8 >= bArr.length) {
                i4 = i9;
                i5 = i10;
                break;
            }
            byte[] bArr2 = bArr[i8];
            int i11 = bArr2[0] + gx;
            int i12 = bArr2[1] + gy;
            if (GameWorld.gameMap.isCanPass(i11, i12) || (i8 == 0 && zCheckNpc)) {
                i5 = i12;
                i4 = i11;
                break;
            } else {
                if (i8 == bArr.length - 1) {
                    return;
                }
                i8++;
                i10 = i12;
                i9 = i11;
            }
        }
        myMoveVector = changeDirMoveVectorToPixelMove(player, i3, GameWorld.gameMap.findPath(player.getGx(), player.getGy(), i4, i5, 24));
    }

    public static Vector changeDirMoveVectorToPixelMove(Model model, int i, Vector vector) {
        GameMap gameMap;
        int iAbs;
        int iAbs2;
        Vector vector2 = vector;
        Vector vector3 = new Vector();
        if (vector2 == null || (gameMap = GameWorld.gameMap) == null) {
            return vector3;
        }
        int px = model.getPx();
        int py = model.getPy();
        int gx = model.getGx();
        int gy = model.getGy();
        int i2 = gx * 24;
        int i3 = gy * 24;
        int iAbs3 = Math.abs(px - i2) + Math.abs(py - i3);
        int size = vector.size();
        int i4 = i3;
        int i5 = iAbs3;
        int i6 = 0;
        int i7 = i2;
        int i8 = i4;
        while (true) {
            if (i6 >= size) {
                break;
            }
            byte bByteValue = ((Byte) vector2.elementAt(i6)).byteValue();
            int i9 = i7;
            int i10 = i6 + 1;
            int i11 = i4;
            if (bByteValue == 8) {
                i6 = i10;
                i7 = i9;
                i4 = i11;
            } else {
                byte bByteValue2 = i10 < size ? ((Byte) vector2.elementAt(i10)).byteValue() : (byte) 8;
                boolean z = (bByteValue2 == 8 || bByteValue2 == bByteValue) ? false : true;
                int faceXY = getFaceXY(gx, gy, bByteValue2);
                if (!gameMap.isCanPass(Tool.getXKey(faceXY), Tool.getYKey(faceXY))) {
                    z = false;
                }
                int i12 = 24;
                if (!z) {
                    i4 = i11;
                    while (i12 > 0) {
                        int iMin = Math.min(i12, i);
                        int moveXByDir = getMoveXByDir(bByteValue, iMin);
                        int moveYByDir = getMoveYByDir(bByteValue, iMin);
                        GameMap gameMap2 = gameMap;
                        int i13 = i2;
                        vector3.addElement(new Integer(Tool.setKeyXY(moveXByDir, moveYByDir)));
                        i9 += moveXByDir;
                        i4 += moveYByDir;
                        if (i5 <= 0 || (iAbs = Math.abs(px - i9) + Math.abs(py - i4)) > i5) {
                            i2 = i13;
                        } else {
                            vector3.removeAllElements();
                            i5 = iAbs;
                            i8 = i4;
                            i2 = i9;
                        }
                        i12 -= i;
                        gameMap = gameMap2;
                    }
                    int faceXY2 = getFaceXY(gx, gy, bByteValue);
                    gx = Tool.getXKey(faceXY2);
                    gy = Tool.getYKey(faceXY2);
                    vector2 = vector;
                    i7 = i9;
                    i6 = i10;
                } else {
                    GameMap gameMap3 = gameMap;
                    i4 = i11;
                    while (i12 > 0) {
                        int iMin2 = Math.min(i12, i);
                        int moveXByDir2 = getMoveXByDir(bByteValue, iMin2);
                        int moveYByDir2 = getMoveYByDir(bByteValue, iMin2);
                        int i14 = i2;
                        int moveXByDir3 = moveXByDir2 + getMoveXByDir(bByteValue2, iMin2);
                        int moveYByDir3 = moveYByDir2 + getMoveYByDir(bByteValue2, iMin2);
                        int i15 = i8;
                        int i16 = size;
                        vector3.addElement(new Integer(Tool.setKeyXY(moveXByDir3, moveYByDir3)));
                        i9 += moveXByDir3;
                        i4 += moveYByDir3;
                        if (i5 <= 0 || (iAbs2 = Math.abs(px - i9) + Math.abs(py - i4)) > i5) {
                            i8 = i15;
                            i2 = i14;
                        } else {
                            vector3.removeAllElements();
                            i5 = iAbs2;
                            i8 = i4;
                            i2 = i9;
                        }
                        i12 -= i;
                        size = i16;
                    }
                    int faceXY3 = getFaceXY(gx, gy, bByteValue);
                    int faceXY4 = getFaceXY(Tool.getXKey(faceXY3), Tool.getYKey(faceXY3), bByteValue2);
                    gx = Tool.getXKey(faceXY4);
                    gy = Tool.getYKey(faceXY4);
                    i6 += 2;
                    vector2 = vector;
                    i7 = i9;
                    gameMap = gameMap3;
                }
            }
        }
        Vector vector4 = new Vector();
        if (i2 != px) {
            if (i2 > px) {
                int i17 = i2 - px;
                while (i17 > 0) {
                    vector4.addElement(new Integer(Tool.setKeyXY(Math.min(i17, i), 0)));
                    i17 -= i;
                }
            } else {
                int i18 = px - i2;
                while (i18 > 0) {
                    vector4.addElement(new Integer(Tool.setKeyXY(-Math.min(i18, i), 0)));
                    i18 -= i;
                }
            }
        }
        if (i8 != py) {
            if (i8 > py) {
                int i19 = i8 - py;
                while (i19 > 0) {
                    vector4.addElement(new Integer(Tool.setKeyXY(0, Math.min(i19, i))));
                    i19 -= i;
                }
            } else {
                int i20 = py - i8;
                while (i20 > 0) {
                    vector4.addElement(new Integer(Tool.setKeyXY(0, -Math.min(i20, i))));
                    i20 -= i;
                }
            }
        }
        for (int size2 = vector4.size() - 1; size2 >= 0; size2--) {
            vector3.insertElementAt(vector4.elementAt(size2), 0);
        }
        return vector3;
    }

    public static void handleMoveKey(Player player, int i, int i2, byte b) {
        if ((i == 0 && i2 == 0) || checkNpc(player, i, i2, false)) {
            return;
        }
        player.addControl(Control.createPixelMove(player.getId(), i, i2, player.getType()));
    }

    public static boolean checkNpc(Player player, int i, int i2, boolean z) {
        int[][] nextMovePos;
        NPC npc;
        if (z) {
            setPointNpc(-1);
            nextMovePos = new int[][]{new int[]{i, i2}};
        } else {
            nextMovePos = player.getNextMovePos(i, i2);
        }
        if (nextMovePos == null) {
            return false;
        }
        for (int i3 = 0; i3 < nextMovePos.length; i3++) {
            if (z) {
                int[] iArr = nextMovePos[i3];
                npc = GameWorld.getPointCheckNPC(iArr[0], iArr[1]);
            } else {
                int[] iArr2 = nextMovePos[i3];
                npc = GameWorld.getNPC(iArr2[0], iArr2[1]);
            }
            if (npc != null && npc.npcType != 1 && npc.npcType != 4 && npc.isEnable()) {
                if (z) {
                    setPointNpc(npc.getId());
                    return true;
                }
                if (myMoveVector.size() <= 0 || getPointNpcId() == npc.getId()) {
                    return NPC.doNpc(npc);
                }
            }
        }
        return false;
    }

    public static int correctMoveDis(int i, int i2, int i3, int i4, int i5) {
        int canMoveDisX = i3 != 0 ? getCanMoveDisX(i, i2, i3) : 0;
        int canMoveDisY = i4 != 0 ? getCanMoveDisY(i, i2, i4) : 0;
        if (canMoveDisX == 0 && canMoveDisY == 0) {
            return findMoveDis(i, i2, i3, i4, i5);
        }
        return Tool.setKeyXY(canMoveDisX, canMoveDisY);
    }

    public static int getCanMoveDisX(int i, int i2, int i3) {
        GameMap gameMap = GameWorld.gameMap;
        int i4 = 0;
        if (gameMap == null) {
            return 0;
        }
        int i5 = i / 24;
        int i6 = i % 24;
        int i7 = i2 / 24;
        int i8 = (i2 + 23) / 24;
        if (i3 < 0) {
            if (i6 != 0 && (i4 = 0 - i6) <= i3) {
                return i3;
            }
            do {
                i5--;
                if (i5 >= 0) {
                    if (!gameMap.isCanPass(i5, i7)) {
                        return i4;
                    }
                    if (i8 != i7 && !gameMap.isCanPass(i5, i8)) {
                        return i4;
                    }
                    i4 -= 24;
                }
            } while (i4 > i3);
            return i3;
        }
        int i9 = (i + 23) / 24;
        if (i6 != 0 && (i4 = 24 - i6) >= i3) {
            return i3;
        }
        do {
            i9++;
            if (i9 < gameMap.mapColumns) {
                if (!gameMap.isCanPass(i9, i7)) {
                    return i4;
                }
                if (i8 != i7 && !gameMap.isCanPass(i9, i8)) {
                    return i4;
                }
                i4 += 24;
            }
        } while (i4 < i3);
        return i3;
        return i4;
    }

    public static int getCanMoveDisY(int i, int i2, int i3) {
        GameMap gameMap = GameWorld.gameMap;
        int i4 = 0;
        if (gameMap == null) {
            return 0;
        }
        int i5 = i2 / 24;
        int i6 = i2 % 24;
        int i7 = i / 24;
        int i8 = (i + 23) / 24;
        if (i3 < 0) {
            if (i6 != 0 && (i4 = 0 - i6) <= i3) {
                return i3;
            }
            do {
                i5--;
                if (i5 >= 0) {
                    if (!gameMap.isCanPass(i7, i5)) {
                        return i4;
                    }
                    if (i8 != i7 && !gameMap.isCanPass(i8, i5)) {
                        return i4;
                    }
                    i4 -= 24;
                }
            } while (i4 > i3);
            return i3;
        }
        int i9 = (i2 + 23) / 24;
        if (i6 != 0 && (i4 = 24 - i6) >= i3) {
            return i3;
        }
        do {
            i9++;
            if (i9 < gameMap.mapRows) {
                if (!gameMap.isCanPass(i7, i9)) {
                    return i4;
                }
                if (i8 != i7 && !gameMap.isCanPass(i8, i9)) {
                    return i4;
                }
                i4 += 24;
            }
        } while (i4 < i3);
        return i3;
        return i4;
    }

    private static int getCanNotMoveDisX(int i, int i2, byte b) {
        GameMap gameMap = GameWorld.gameMap;
        int i3 = 0;
        if (gameMap == null) {
            return 0;
        }
        int i4 = i / 24;
        int i5 = i % 24;
        int i6 = (i + 23) / 24;
        int i7 = i2 / 24;
        if (i7 >= 0 && i7 < gameMap.mapRows) {
            if (b == 1) {
                if (i5 != 0) {
                    if (gameMap.isCanPass(i4, i7) && gameMap.isCanPass(i6, i7)) {
                        return 0;
                    }
                    i3 = i5;
                }
                for (int i8 = (i - i3) / 24; i8 >= 0; i8--) {
                    if (gameMap.isCanPass(i8, i7)) {
                        return i3;
                    }
                    i3 += 24;
                }
                return -1;
            }
            if (b == 0) {
                if (i5 != 0) {
                    if (gameMap.isCanPass(i4, i7) && gameMap.isCanPass(i6, i7)) {
                        return 0;
                    }
                    i3 = 24 - i5;
                }
                for (int i9 = (i + i3) / 24; i9 < gameMap.mapColumns; i9++) {
                    if (gameMap.isCanPass(i9, i7)) {
                        return i3;
                    }
                    i3 += 24;
                }
            }
        }
        return -1;
    }

    private static int getCanNotMoveDisY(int i, int i2, byte b) {
        GameMap gameMap = GameWorld.gameMap;
        int i3 = 0;
        if (gameMap == null) {
            return 0;
        }
        int i4 = i2 / 24;
        int i5 = i2 % 24;
        int i6 = (i2 + 23) / 24;
        int i7 = i / 24;
        if (i7 >= 0 && i7 < gameMap.mapColumns) {
            if (b == 3) {
                if (i5 != 0) {
                    if (gameMap.isCanPass(i7, i4) && gameMap.isCanPass(i7, i6)) {
                        return 0;
                    }
                    i3 = i5;
                }
                for (int i8 = (i2 - i3) / 24; i8 >= 0; i8--) {
                    if (gameMap.isCanPass(i7, i8)) {
                        return i3;
                    }
                    i3 += 24;
                }
                return -1;
            }
            if (b == 2) {
                if (i5 != 0) {
                    if (gameMap.isCanPass(i7, i4) && gameMap.isCanPass(i7, i6)) {
                        return 0;
                    }
                    i3 = 24 - i5;
                }
                for (int i9 = (i2 + i3) / 24; i9 < gameMap.mapRows; i9++) {
                    if (gameMap.isCanPass(i7, i9)) {
                        return i3;
                    }
                    i3 += 24;
                }
            }
        }
        return -1;
    }

    private static int findMoveDis(int i, int i2, int i3, int i4, int i5) {
        int canMoveDisX;
        int i6;
        int canMoveDisY;
        int i7;
        if (GameWorld.gameMap == null) {
            return 0;
        }
        if (Math.abs(i3) > Math.abs(i4)) {
            if (i3 == 0) {
                return 0;
            }
            int i8 = (i3 >= 0 ? 24 : -24) + i;
            int canNotMoveDisY = getCanNotMoveDisY(i8, i2, (byte) 3);
            if (canNotMoveDisY != -1 && ((i7 = -getCanMoveDisY(i, i2, -canNotMoveDisY)) == 0 || i7 < canNotMoveDisY)) {
                canNotMoveDisY = -1;
            }
            int canNotMoveDisY2 = getCanNotMoveDisY(i8, i2, (byte) 2);
            if (canNotMoveDisY2 != -1 && ((canMoveDisY = getCanMoveDisY(i, i2, canNotMoveDisY2)) == 0 || canMoveDisY < canNotMoveDisY2)) {
                canNotMoveDisY2 = -1;
            }
            if (canNotMoveDisY == -1 && canNotMoveDisY2 == -1) {
                return 0;
            }
            if ((canNotMoveDisY != -1 && canNotMoveDisY < canNotMoveDisY2) || canNotMoveDisY2 == -1) {
                return Tool.setKeyXY(0, -Math.min(i5, canNotMoveDisY));
            }
            return Tool.setKeyXY(0, Math.min(i5, canNotMoveDisY2));
        }
        if (i4 == 0) {
            return 0;
        }
        int i9 = (i4 >= 0 ? 24 : -24) + i2;
        int canNotMoveDisX = getCanNotMoveDisX(i, i9, (byte) 1);
        if (canNotMoveDisX != -1 && ((i6 = -getCanMoveDisX(i, i2, -canNotMoveDisX)) == 0 || i6 < canNotMoveDisX)) {
            canNotMoveDisX = -1;
        }
        int canNotMoveDisX2 = getCanNotMoveDisX(i, i9, (byte) 0);
        if (canNotMoveDisX2 != -1 && ((canMoveDisX = getCanMoveDisX(i, i2, canNotMoveDisX2)) == 0 || canMoveDisX < canNotMoveDisX2)) {
            canNotMoveDisX2 = -1;
        }
        if (canNotMoveDisX == -1 && canNotMoveDisX2 == -1) {
            return 0;
        }
        if ((canNotMoveDisX != -1 && canNotMoveDisX < canNotMoveDisX2) || canNotMoveDisX2 == -1) {
            return Tool.setKeyXY(-Math.min(i5, canNotMoveDisX), 0);
        }
        return Tool.setKeyXY(Math.min(i5, canNotMoveDisX2), 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int getFaceXY(int i, int i2, int i3) {
        switch (i3) {
            case 0:
                i++;
                break;
            case 1:
                i--;
                break;
            case 2:
                i2++;
                break;
            case 3:
                i2--;
                break;
            case 4:
                i--;
                i2--;
                break;
            case 5:
                i--;
                i2++;
                break;
            case 6:
                i++;
                i2--;
                break;
            case 7:
                i++;
                i2++;
                break;
        }
        return Tool.setKeyXY(i, i2);
    }
}
