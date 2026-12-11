package com.hz.map;

import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Escort;
import com.hz.core.Mission;
import com.hz.core.NewEscort;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.image.GameImage;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.ResourceHandler;
import com.hz.main.WorldMessage;
import com.hz.main.WorldPanel;
import com.hz.net.GZIP;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class GameMap {
    private static final byte DRAW_BATTLE_BUFFER = 3;
    private static final byte DRAW_MAP_CLOSE = 1;
    private static final byte DRAW_NORMAL_MAP = 2;
    public static final int GRID_HALF_HALF_WIDTH = 6;
    public static final int GRID_HALF_HEIGHT = 12;
    public static final int GRID_HALF_WIDTH = 12;
    public static final int GRID_HEIGHT = 24;
    public static final int GRID_WIDTH = 24;
    public static final int INDEX_COST = 2;
    public static final int INDEX_DIR = 3;
    public static final int INDEX_X = 0;
    public static final int INDEX_Y = 1;
    private static final byte MAP_ALL = 1;
    private static final byte MAP_OFF = 2;
    private static final byte MAP_SIMPLE = 0;
    private static int MAP_X = -1;
    private static int MAP_Y = -1;
    public static final int MAX_INDEX = 4;
    public static final int NPC_HEIGHT = 50;
    public static final int NPC_WIDTH = 36;
    protected static final int SMALL_MAP_SCALE = 12;
    protected static final int SMALL_MAP_SMAPLING_HEIGHT = 2;
    protected static final int SMALL_MAP_SMAPLING_WIDTH = 2;
    private static final int SMALL_MAP_SPACE = 2;
    public static int SMALL_SHOW_MAP_WIDTH = 30;
    public static final byte TAG_FORCE_PAINT = 2;
    public static final byte TAG_IS_INIT = 1;
    public static final byte TAG_MAP_IMG_OFF = 4;
    public static final byte TAG_MAP_STAGE_INIT = 8;
    public static final int TILES_NONE = 255;
    public static final int TRANS_MIRROR = 2;
    public static final int TRANS_MIRROR_ROT180 = 1;
    public static final int TRANS_MIRROR_ROT270 = 4;
    public static final int TRANS_MIRROR_ROT90 = 7;
    public static final int TRANS_NONE = 0;
    public static final int TRANS_ROT180 = 3;
    public static final int TRANS_ROT270 = 6;
    public static final int TRANS_ROT90 = 5;
    public static int offsetLeftX = 0;
    public static int offsetTopY = 0;
    public static int offsetX = 0;
    public static int offsetY = 0;
    public static int oldOffsetX = 0;
    public static int oldOffsetY = 0;
    public static int screenHeight = 0;
    public static int screenHeightC = 0;
    public static int screenWidth = 0;
    public static int screenWidthC = 0;
    public static boolean superWalk = false;
    private int[] crossData;
    private UIHandler escortUI;
    private MapLayer[] layers;
    public int m_bbx;
    public int m_bby;
    public int m_mov_x;
    public int m_mov_y;
    public int m_x;
    public int m_y;
    public int mapColumns;
    protected int mapEndGx;
    protected int mapEndGy;
    protected int mapHeight;
    int mapID;
    protected GameImage[] mapImages;
    public int mapRows;
    protected int mapStartGx;
    protected int mapStartGy;
    protected int mapWidth;
    public byte[] nextSearchPosX;
    public byte[] nextSearchPosY;
    byte playerLayerIndex;
    public byte[][] searchStep;
    private byte tagValue;
    protected short[] tileCoordXs;
    protected short[] tileCoordYs;
    protected short[] tileMapImgIndexs;
    protected byte[] tileTransforms;
    public Vector arrowGuideList = new Vector();
    public String name = "";
    private Image smallMap = null;
    private int mapSpaceX = 0;
    private int mapSpaceY = 0;
    public Image m_bbImage = null;
    public Graphics m_bbGraphics = null;
    public boolean[] m_bbColRepaint = null;
    public boolean[] m_bbRowRepaint = null;
    public int m_bbNumCols = 0;
    public int m_bbNumRows = 0;
    public int m_bbWidth = 0;
    public int m_bbHeight = 0;
    public int m_bbScreenWidth = 0;
    public int m_bbScreenHeight = 0;

    private final boolean isRotateRowColumn(byte b) {
        return b == 7 || b == 4 || b == 5 || b == 6;
    }

    public void logic() {
    }

    public void setTag(byte b, boolean z) {
        if (z) {
            this.tagValue = (byte) (b | this.tagValue);
        } else {
            this.tagValue = (byte) ((~b) & this.tagValue);
        }
    }

    public boolean isTag(byte b) {
        return (b & this.tagValue) != 0;
    }

    public UIHandler getEscortUI() {
        return this.escortUI;
    }

    public void setMapID(int i) {
        this.mapID = i;
    }

    public int getMapID() {
        return this.mapID;
    }

    public boolean isCanPass(int i, int i2) {
        int i3;
        int[] iArr = this.crossData;
        if (iArr == null) {
            return true;
        }
        if (i < 0 || i2 < 0 || i >= (i3 = this.mapColumns) || i2 >= this.mapRows) {
            return false;
        }
        int i4 = (i3 * i2) + i;
        int i5 = i4 >> 5;
        return i5 < 0 || i5 >= iArr.length || (iArr[i5] & (1 << (i4 & 31))) == 0;
    }

    public PlayerLayer getPlayerLayer() {
        byte b;
        MapLayer mapLayer;
        MapLayer[] mapLayerArr = this.layers;
        if (mapLayerArr != null && (b = this.playerLayerIndex) >= 0 && b < mapLayerArr.length && (mapLayer = mapLayerArr[b]) != null && (mapLayer instanceof PlayerLayer)) {
            return (PlayerLayer) mapLayer;
        }
        return null;
    }

    public void clearSearchTable() {
        for (int i = 0; i < this.mapColumns; i++) {
            for (int i2 = 0; i2 < this.mapRows; i2++) {
                this.searchStep[i2][i] = -1;
            }
        }
    }

    public static void initGameMapData() {
        screenWidth = GameCanvas.SCREEN_WIDTH;
        int i = (GameCanvas.SCREEN_HEIGHT - GameView.topImgHeight) - GameView.bottomImgHeight;
        screenHeight = i;
        screenWidthC = screenWidth >> 1;
        screenHeightC = i >> 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void makeArrowGuide(Model model, int i, int i2, int i3, int i4, int i5) {
        Vector vectorChangeDirMoveVectorToPixelMove = WorldPanel.changeDirMoveVectorToPixelMove(model, 6, GameWorld.gameMap.findPath(i, i2, i3, i4, 24));
        if (vectorChangeDirMoveVectorToPixelMove == null) {
            return;
        }
        this.arrowGuideList = new Vector();
        GameSprite gameSpriteCreateSprite = GameSprite.createSprite(GameSprite.SPRITE_GUIDE_ARROW);
        int px = model.getPx();
        int py = model.getPy();
        int i6 = 0;
        for (int i7 = 0; i7 < vectorChangeDirMoveVectorToPixelMove.size(); i7++) {
            int iIntValue = ((Integer) vectorChangeDirMoveVectorToPixelMove.elementAt(i7)).intValue();
            short xKey = (short) Tool.getXKey(iIntValue);
            short yKey = (short) Tool.getYKey(iIntValue);
            px += xKey;
            py += yKey;
            if (i6 < i5) {
                i6++;
            } else {
                byte dirByMovePixels = WorldPanel.getDirByMovePixels(xKey, yKey, true);
                if (dirByMovePixels != 8) {
                    GameSprite gameSpriteCloneSprite = GameSprite.cloneSprite(gameSpriteCreateSprite);
                    switch (dirByMovePixels) {
                        case 0:
                            gameSpriteCloneSprite.setRotate(true);
                            gameSpriteCloneSprite.setCurAnimation(3);
                            break;
                        case 1:
                            gameSpriteCloneSprite.setCurAnimation(3);
                            break;
                        case 2:
                            gameSpriteCloneSprite.setCurAnimation(2);
                            break;
                        case 3:
                            gameSpriteCloneSprite.setCurAnimation(4);
                            break;
                        case 4:
                            gameSpriteCloneSprite.setRotate(true);
                            gameSpriteCloneSprite.setCurAnimation(1);
                            break;
                        case 5:
                            gameSpriteCloneSprite.setCurAnimation(0);
                            break;
                        case 6:
                            gameSpriteCloneSprite.setCurAnimation(1);
                            break;
                        case 7:
                            gameSpriteCloneSprite.setRotate(true);
                            gameSpriteCloneSprite.setCurAnimation(0);
                            break;
                    }
                    gameSpriteCloneSprite.setSpritePosition(px, py);
                    this.arrowGuideList.addElement(gameSpriteCloneSprite);
                }
                i6 = 0;
            }
        }
    }

    private final void drawArrowGuide(Graphics graphics) {
        int size;
        Player player;
        GameSprite gameSprite;
        Vector vector = this.arrowGuideList;
        if (vector == null || (size = vector.size()) <= 0 || (player = GameWorld.myPlayer) == null || (gameSprite = (GameSprite) this.arrowGuideList.elementAt(size - 1)) == null) {
            return;
        }
        if (Tool.isColliding(player.getPx(), player.getPy(), 24, 24, gameSprite.spriteX - 12, gameSprite.spriteY - 12, 24, 24)) {
            this.arrowGuideList = null;
            return;
        }
        for (int i = 0; i < size; i++) {
            GameSprite gameSprite2 = (GameSprite) this.arrowGuideList.elementAt(i);
            if (gameSprite2 != null) {
                gameSprite2.action();
                gameSprite2.draw(graphics, offsetLeftX, offsetTopY);
            }
        }
    }

    public void setCameraToPlayer(Player player) {
        if (player != null) {
            setPos(Tool.getOffsetValue(player.getPx(), this.mapWidth, screenWidth, screenWidthC), Tool.getOffsetValue(player.getPy(), this.mapHeight, screenHeight, screenHeightC));
        }
        updateRectange(offsetX, offsetY);
    }

    private final void updateRectange(int i, int i2) {
        int i3 = (-i) / 24;
        this.mapStartGx = i3;
        if (i3 < 0) {
            this.mapStartGx = 0;
        }
        int i4 = ((screenWidth - i) - 1) / 24;
        this.mapEndGx = i4;
        int i5 = this.mapColumns;
        if (i4 >= i5) {
            this.mapEndGx = i5 - 1;
        }
        int i6 = (-i2) / 24;
        this.mapStartGy = i6;
        if (i6 < 0) {
            this.mapStartGy = 0;
        }
        int i7 = ((screenHeight - i2) - 1) / 24;
        this.mapEndGy = i7;
        int i8 = this.mapRows;
        if (i7 >= i8) {
            this.mapEndGy = i8 - 1;
        }
    }

    public static void setPos(int i, int i2) {
        offsetX = i;
        offsetY = i2;
        offsetLeftX = i;
        offsetTopY = i2 + GameView.topImgHeight;
    }

    private final void fromTileSetBytes(DataInputStream dataInputStream) {
        try {
            int iByte2short = Tool.byte2short(dataInputStream.readByte());
            int i = dataInputStream.readByte();
            byte[] bArr = new byte[i];
            byte[] bArr2 = new byte[i];
            short[] sArr = new short[i];
            byte[] bArr3 = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                sArr[i2] = Tool.byte2short(dataInputStream.readByte());
                bArr3[i2] = dataInputStream.readByte();
                bArr[i2] = dataInputStream.readByte();
                bArr2[i2] = dataInputStream.readByte();
            }
            this.tileMapImgIndexs = new short[iByte2short];
            this.tileCoordXs = new short[iByte2short];
            this.tileCoordYs = new short[iByte2short];
            this.tileTransforms = new byte[iByte2short];
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                byte b2 = bArr2[i4];
                int i5 = b2 * b;
                short s = sArr[i4];
                byte b3 = bArr3[i4];
                for (int i6 = 0; i6 < i5; i6++) {
                    this.tileMapImgIndexs[i3] = s;
                    if (isRotateRowColumn(b3)) {
                        this.tileCoordXs[i3] = (short) ((i6 % b2) * 24);
                        this.tileCoordYs[i3] = (short) ((i6 / b2) * 24);
                    } else {
                        this.tileCoordXs[i3] = (short) ((i6 % b) * 24);
                        this.tileCoordYs[i3] = (short) ((i6 / b) * 24);
                    }
                    this.tileTransforms[i3] = b3;
                    i3++;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static GameMap loadLocalMap(int i, boolean z) {
        String str;
        String str2 = Utilities.PATH_MAP + i;
        if (z) {
            str = str2 + Utilities.NAME_SUFFIX_MAP_MINI;
        } else {
            str = str2 + Utilities.NAME_SUFFIX_MAP;
        }
        byte[] fileByte = Utilities.getFileByte(str);
        try {
            fileByte = GZIP.inflate(fileByte);
        } catch (Exception e) {
            e.printStackTrace();
        }
        GameMap gameMapLoadMap = loadMap(new DataInputStream(new ByteArrayInputStream(fileByte)));
        if (gameMapLoadMap != null) {
            gameMapLoadMap.setMapID(i);
        }
        return gameMapLoadMap;
    }

    public void init() {
        loadMapPalette();
        initMapBuffer();
        setTag((byte) 8, true);
    }

    public void loadMapPalette() {
        if (this.mapImages == null) {
            return;
        }
        if (GameWorld.myPlayer != null && GameWorld.myPlayer.isSettingBit(67108864)) {
            setTag((byte) 4, true);
            return;
        }
        int length = this.mapImages.length;
        for (int i = 0; i < length; i++) {
            GameImage gameImage = this.mapImages[i];
            if (gameImage != null && gameImage.getImage() == null) {
                int nameID = gameImage.getNameID();
                byte[] packImageData = (byte[]) ResourceHandler.mapImage.get(new Integer(nameID));
                int palID = gameImage.getPalID();
                byte[] bArr = palID > 0 ? (byte[]) ResourceHandler.mapImage.get(new Integer(Utilities.setPlKey(nameID, palID) + 10000)) : null;
                if (packImageData == null) {
                    packImageData = ResourceHandler.getPackImageData(ResourceHandler.packImgData, ResourceHandler.packImgIDList, (short) nameID);
                }
                gameImage.loadImage(packImageData, bArr);
            }
        }
    }

    private static byte getSettingMap() {
        Player player = GameWorld.myPlayer;
        if (player == null || player.isSettingBit(524288)) {
            return (byte) 2;
        }
        return player.isSettingBit(262144) ? (byte) 1 : (byte) 0;
    }

    public static final void initSmallMapWidth(UIHandler uIHandler) {
        if (uIHandler == null) {
            MAP_X = (GameCanvas.SCREEN_WIDTH - SMALL_SHOW_MAP_WIDTH) - 2;
            MAP_Y = 2;
        } else {
            GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_SMALL_MAP);
            if (gWidgetByEventType != null) {
                SMALL_SHOW_MAP_WIDTH = gWidgetByEventType.getW();
                MAP_X = gWidgetByEventType.getAbsX();
                MAP_Y = gWidgetByEventType.getAbsY();
            }
        }
        if (GameWorld.gameMap != null) {
            GameWorld.gameMap.initSmallMap();
        }
    }

    private void initSmallMap() {
        Image image;
        if (this.layers == null || this.mapImages == null) {
            return;
        }
        if (this.smallMap == null || (image = this.m_bbImage) == null || this.m_bbWidth != image.getWidth() || this.m_bbHeight != this.m_bbImage.getHeight()) {
            this.smallMap = createSimpleSamllMap((this.mapColumns * 2) + 4, (this.mapRows * 2) + 4);
        }
    }

    private Image createSimpleSamllMap(int i, int i2) {
        try {
            this.mapSpaceY = 2;
            this.mapSpaceX = 2;
            int i3 = SMALL_SHOW_MAP_WIDTH;
            if (i < i3) {
                this.mapSpaceX = ((i3 - i) / 2) + 2;
                i = i3;
            }
            if (i2 < i3) {
                this.mapSpaceY = ((i3 - i2) / 2) + 2;
                i2 = i3;
            }
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i);
            for (int[] iArr2 : iArr) {
                int i4 = 0;
                while (true) {
                    if (i4 < iArr2.length) {
                        iArr2[i4] = -714911416;
                        i4++;
                    }
                }
            }
            for (int i5 = 0; i5 < this.mapRows; i5++) {
                for (int i6 = 0; i6 < this.mapColumns; i6++) {
                    if (isCanPass(i6, i5)) {
                        for (int i7 = 0; i7 < 2; i7++) {
                            for (int i8 = 0; i8 < 2; i8++) {
                                iArr[this.mapSpaceY + (i5 * 2) + i7][this.mapSpaceX + (i6 * 2) + i8] = -711423127;
                            }
                        }
                    }
                }
            }
            int[] iArr3 = new int[i * i2];
            int i9 = 0;
            for (int[] iArr4 : iArr) {
                int i10 = 0;
                while (true) {
                    if (i10 < iArr4.length) {
                        iArr3[i9] = iArr4[i10];
                        i10++;
                        i9++;
                    }
                }
            }
            return Utilities.createRGBImage(iArr3, i, i2);
        } catch (Exception unused) {
            return null;
        }
    }

    private void drawSmallMap(Graphics graphics) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int width;
        int height;
        int i6;
        int i7;
        int i8;
        int i9;
        NPC[] npcArr;
        int i10;
        int i11;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        int gx = player.getGx();
        int gy = player.getGy();
        byte settingMap = getSettingMap();
        if (settingMap == 2) {
            return;
        }
        ImageSet imageSet = GameView.mapSet;
        int i12 = MAP_X;
        int i13 = MAP_Y;
        Image image = this.smallMap;
        boolean z = (image == null || imageSet == null) ? false : true;
        if (z) {
            int height2 = SMALL_SHOW_MAP_WIDTH;
            int width2 = height2 > 0 ? height2 : image.getWidth();
            if (height2 <= 0) {
                height2 = this.smallMap.getHeight();
            }
            graphics.setColor(0);
            graphics.drawRect(i12 - 2, i13 - 2, width2 + 3, height2 + 3);
            graphics.setColor(16777215);
            graphics.drawRect(i12 - 1, i13 - 1, width2 + 1, height2 + 1);
            graphics.setClip(i12, i13, width2, height2);
            int i14 = gx * 2;
            int i15 = gy * 2;
            int i16 = this.mapSpaceX + i14;
            int i17 = this.mapSpaceY + i15;
            int i18 = width2 / 2;
            if (i16 > i18) {
                width = i12 - (i16 + i18 >= this.smallMap.getWidth() ? this.smallMap.getWidth() - width2 : i16 - i18);
            } else {
                width = i12;
            }
            int i19 = height2 / 2;
            if (i17 > i19) {
                height = i13 - (i17 + i19 >= this.smallMap.getHeight() ? this.smallMap.getHeight() - height2 : i17 - i19);
            } else {
                height = i13;
            }
            graphics.drawImage(this.smallMap, width, height, 20);
            int i20 = width + this.mapSpaceX;
            int i21 = height + this.mapSpaceY;
            NPC[] nPCList = GameWorld.getNPCList();
            if (nPCList != null && nPCList.length > 0) {
                int i22 = 0;
                while (i22 < nPCList.length) {
                    NPC npc = nPCList[i22];
                    if (npc == null || !npc.isVisible()) {
                        i7 = width2;
                        i8 = height2;
                        i9 = i22;
                        npcArr = nPCList;
                        i10 = i13;
                        i11 = i12;
                    } else {
                        int gx2 = i20 + (npc.getGx() * 2);
                        int gy2 = i21 + (npc.getGy() * 2);
                        i7 = width2;
                        i8 = height2;
                        i10 = i13;
                        i11 = i12;
                        i9 = i22;
                        npcArr = nPCList;
                        if (Tool.rectIn(i12, i13, i7, i8, gx2, gy2)) {
                            byte b = npc.npcType;
                            if (b == 1) {
                                i10 = i10;
                                if (settingMap == 1) {
                                    imageSet.drawFrame(graphics, 3, gx2, gy2, 0, 3);
                                }
                            } else if (b == 3 || b == 8) {
                                i10 = i10;
                                imageSet.drawFrame(graphics, 4, gx2, gy2, 0, 3);
                            } else {
                                if (npc.isJumpIcon()) {
                                    imageSet.drawFrame(graphics, 4, gx2, gy2, 0, 3);
                                } else {
                                    imageSet.drawFrame(graphics, 7, gx2, gy2, 0, 3);
                                }
                                int sign = npc.getSign();
                                if (sign == 1) {
                                    imageSet.drawFrame(graphics, 0, gx2, gy2, 0, 3);
                                } else if (sign == 2) {
                                    imageSet.drawFrame(graphics, 5, gx2, gy2, 0, 3);
                                } else if (sign == 3) {
                                    imageSet.drawFrame(graphics, 1, gx2, gy2, 0, 3);
                                }
                            }
                        } else {
                            i10 = i10;
                        }
                    }
                    i22 = i9 + 1;
                    i13 = i10;
                    nPCList = npcArr;
                    i12 = i11;
                    width2 = i7;
                    height2 = i8;
                }
            }
            i3 = width2;
            i4 = height2;
            if (Mission.newRadarMapID == this.mapID) {
                int i23 = i20 + (Mission.newRadarGx * 2);
                int i24 = i21 + (Mission.newRadarGy * 2);
                if (GameCanvas.isMotion == 1) {
                    imageSet.drawFrame(graphics, 6, i23, i24, 0, 3);
                }
            }
            byte dir = player.getDir();
            if (dir == 0) {
                i2 = 3;
                i6 = 5;
            } else if (dir != 1) {
                if (dir != 2) {
                    i2 = 3;
                    if (dir == 3) {
                        i6 = 4;
                    }
                } else {
                    i2 = 3;
                }
                i6 = 0;
            } else {
                i2 = 3;
                i6 = 3;
            }
            imageSet.drawFrame(graphics, 2, i20 + i14, i21 + i15, i6, 3);
            i = 0;
            graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        } else {
            i = 0;
            gy = gy;
            i2 = 3;
            i3 = 0;
            i4 = 0;
        }
        if (GameView.smallNumSet != null) {
            int frameWidth = GameView.smallNumSet.getFrameWidth(i);
            int frameHeight = GameView.smallNumSet.getFrameHeight(i);
            int i25 = frameWidth * 5;
            int i26 = i25 >> 1;
            int i27 = MAP_Y - (frameHeight >> 1);
            int i28 = (MAP_X + (i3 / 2)) - i26;
            graphics.setColor(16777215);
            graphics.fillRect(i28 - 1, i27, i25 + 2, frameHeight + 2);
            int i29 = i27 + 1;
            graphics.setColor(i);
            graphics.fillRect(i28, i29, i25, frameHeight);
            GameView.drawImageNumber(graphics, GameView.smallNumSet, 0, gx + " " + gy, i28 + i26, i29, 0, 17);
            i5 = frameHeight;
        } else {
            i5 = i;
        }
        int i30 = MAP_X + i3;
        int i31 = !z ? i5 + i2 : MAP_Y + i4;
        String str2 = this.name;
        if (str2 != null && !"".equals(str2)) {
            str = this.name;
        } else {
            str = "--";
        }
        GameView.drawBorderString(graphics, 16777215, 789517, str, i30, i31, 24);
    }

    public static GameMap loadMap(DataInputStream dataInputStream) {
        GameMap gameMap = new GameMap();
        try {
            gameMap.fromBytes(dataInputStream);
            return gameMap;
        } catch (Exception unused) {
            return null;
        }
    }

    private final void fromBytes(DataInputStream dataInputStream) throws IOException {
        this.name = dataInputStream.readUTF();
        this.mapColumns = Tool.byte2short(dataInputStream.readByte());
        short sByte2short = Tool.byte2short(dataInputStream.readByte());
        this.mapRows = sByte2short;
        int i = this.mapColumns;
        this.mapWidth = i * 24;
        this.mapHeight = sByte2short * 24;
        int[] iArr = {sByte2short, i};
        this.searchStep = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, iArr);
        int i2 = this.mapRows;
        int i3 = this.mapColumns;
        this.nextSearchPosX = new byte[i2 * i3];
        this.nextSearchPosY = new byte[i2 * i3];
        this.mapImages = new GameImage[Tool.byte2short(dataInputStream.readByte())];
        for (int i4 = 0; i4 < this.mapImages.length; i4++) {
            this.mapImages[i4] = new GameImage(dataInputStream.readShort(), dataInputStream.readByte());
        }
        fromTileSetBytes(dataInputStream);
        this.crossData = new int[dataInputStream.readByte()];
        int i5 = 0;
        while (true) {
            int[] iArr2 = this.crossData;
            if (i5 >= iArr2.length) {
                break;
            }
            iArr2[i5] = dataInputStream.readInt();
            i5++;
        }
        this.layers = new MapLayer[dataInputStream.readByte()];
        MapLayer tileLayer = null;
        for (int i6 = 0; i6 < this.layers.length; i6++) {
            byte b = dataInputStream.readByte();
            if (b == 2) {
                tileLayer = new TileLayer(this);
            } else if (b == 3) {
                tileLayer = new PixelLayer(this);
            } else if (b == 4) {
                tileLayer = new PlayerLayer(this);
                this.playerLayerIndex = (byte) i6;
            }
            tileLayer.fromBytes(dataInputStream);
            this.layers[i6] = tileLayer;
        }
    }

    public void initBattleBuffer() {
        Graphics graphics;
        if (this.m_bbImage == null || (graphics = this.m_bbGraphics) == null || this.layers == null) {
            return;
        }
        graphics.setClip(0, 0, this.m_bbWidth, this.m_bbHeight);
        drawLayers(this.m_bbGraphics, 0, this.layers.length, false, (byte) 3);
        GameView.fillAlphaRect(this.m_bbGraphics, -1677721600, 0, 0, this.m_bbWidth, this.m_bbHeight);
        this.m_bbGraphics.setColor(0);
    }

    public void drawLayers(Graphics graphics, int i, int i2, boolean z, byte b) {
        int i3;
        int i4;
        int i5;
        if (b == 3) {
            i3 = offsetX;
            i4 = offsetY;
        } else {
            i3 = offsetLeftX;
            i4 = offsetTopY;
        }
        int i6 = i3;
        int i7 = i4;
        while (i < i2) {
            MapLayer mapLayer = this.layers[i];
            if (mapLayer != null) {
                if (mapLayer instanceof TileLayer) {
                    TileLayer tileLayer = (TileLayer) mapLayer;
                    if (b == 2) {
                        i6 = offsetX;
                        i7 = offsetY;
                        i5 = GameView.topImgHeight;
                    } else {
                        i5 = 0;
                    }
                    tileLayer.drawTileLayer(graphics, i6, i7, i5);
                } else {
                    mapLayer.draw(graphics, i6, i7, screenWidth, screenHeight, z);
                }
            }
            i++;
        }
    }

    public void draw(Graphics graphics, boolean z) {
        UIHandler uIHandler = this.escortUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
            return;
        }
        if (this.layers == null || this.mapImages == null || !isTag((byte) 1)) {
            return;
        }
        if (isTag((byte) 4)) {
            drawOFFMap(graphics);
            drawArrowGuide(graphics);
            byte b = this.playerLayerIndex;
            drawLayers(graphics, b, b + 1, z, (byte) 1);
        } else {
            if (isTag((byte) 2)) {
                initMapBuffer();
                setTag((byte) 2, false);
            }
            int i = oldOffsetX;
            int i2 = offsetX;
            if (i != i2 || oldOffsetY != offsetY) {
                updateMapBuffer(i2, offsetY);
            }
            oldOffsetX = offsetX;
            oldOffsetY = offsetY;
            drawMapBuffer(graphics, GameView.topImgHeight);
            drawArrowGuide(graphics);
            drawLayers(graphics, this.playerLayerIndex, this.layers.length, z, (byte) 2);
        }
        Utilities.drawGameImage(graphics, GameView.topViewImg, 0, 0, 0);
        if (z) {
            drawSmallMap(graphics);
        }
    }

    public void drawOFFMap(Graphics graphics) {
        graphics.setColor(9997161);
        graphics.fillRect(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        int i = offsetLeftX;
        int i2 = offsetTopY;
        for (int i3 = this.mapStartGy; i3 <= this.mapEndGy; i3++) {
            for (int i4 = this.mapStartGx; i4 <= this.mapEndGx; i4++) {
                if (!isCanPass(i4, i3)) {
                    graphics.setColor(6508872);
                    graphics.fillRect((i4 * 24) + i, (i3 * 24) + i2, 24, 24);
                }
            }
        }
    }

    private final void drawBlockText(Graphics graphics) {
        graphics.setColor(0);
        graphics.fillRect(0, 0, 50, 20);
        graphics.setColor(16777215);
        graphics.drawString("无视 ON", 0, 0, 20);
    }

    public Vector findPath(int i, int i2, int i3, int i4, int i5) {
        int i6;
        if (i == i3 && i2 == i4) {
            return null;
        }
        int i7 = i * 24;
        int i8 = i2 * 24;
        int i9 = i3 * 24;
        int i10 = i4 * 24;
        clearSearchTable();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        int[] iArrFindLessCostPos = {i7, i8, Tool.getCost(i7, i8, i9, i10), 8};
        vector2.addElement(iArrFindLessCostPos);
        this.searchStep[i2][i] = 1;
        while (true) {
            Vector vector3 = vector2;
            Vector vector4 = vector;
            int i11 = i10;
            int i12 = i9;
            int i13 = i8;
            int i14 = i7;
            findAndCalculate(iArrFindLessCostPos[0], iArrFindLessCostPos[1], i7, i8, i9, i10, i3, i4, vector4, vector3, i5);
            iArrFindLessCostPos = findLessCostPos(vector4);
            if (iArrFindLessCostPos == null) {
                return null;
            }
            vector4.removeElement(iArrFindLessCostPos);
            vector3.addElement(iArrFindLessCostPos);
            byte[][] bArr = this.searchStep;
            int i15 = iArrFindLessCostPos[1];
            byte[] bArr2 = bArr[i15 / 24];
            int i16 = iArrFindLessCostPos[0];
            bArr2[i16 / 24] = 1;
            if (i16 == i12) {
                i6 = i11;
                if (i15 == i6) {
                    return getPath(vector3, iArrFindLessCostPos, i14, i13, i5);
                }
            } else {
                i6 = i11;
            }
            vector = vector4;
            vector2 = vector3;
            i9 = i12;
            i10 = i6;
            i8 = i13;
            i7 = i14;
        }
    }

    protected void findAndCalculate(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Vector vector, Vector vector2, int i9) {
        calculateCost(i, i2 - i9, i3, i4, i5, i6, i7, i8, vector, vector2, 2);
        calculateCost(i, i2 + i9, i3, i4, i5, i6, i7, i8, vector, vector2, 3);
        calculateCost(i - i9, i2, i3, i4, i5, i6, i7, i8, vector, vector2, 0);
        calculateCost(i + i9, i2, i3, i4, i5, i6, i7, i8, vector, vector2, 1);
    }

    protected void calculateCost(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Vector vector, Vector vector2, int i9) {
        int i10 = i / 24;
        int i11 = i2 / 24;
        if (i10 < 0 || i10 >= this.mapColumns || i11 < 0 || i11 >= this.mapRows) {
            return;
        }
        if ((isCanPass(i10, i11) || (i10 == i7 && i11 == i8 && GameWorld.getNPC(i7, i8) != null)) && this.searchStep[i11][i10] <= 0) {
            vector.addElement(new int[]{i, i2, Tool.getCost(i, i2, i3, i4) + Tool.getCost(i, i2, i5, i6), i9});
            this.searchStep[i11][i10] = 1;
        }
    }

    protected int[] findLessCostPos(Vector vector) {
        if (vector.size() == 0) {
            return null;
        }
        int[] iArr = (int[]) vector.elementAt(0);
        for (int i = 1; i < vector.size(); i++) {
            int[] iArr2 = (int[]) vector.elementAt(i);
            if (iArr2[2] < iArr[2]) {
                iArr = iArr2;
            }
        }
        return iArr;
    }

    protected Vector getPath(Vector vector, int[] iArr, int i, int i2, int i3) {
        if (iArr == null || (iArr[0] == i && iArr[1] == i2)) {
            return null;
        }
        Vector vector2 = new Vector();
        int keyXY = Tool.setKeyXY(iArr[0] + WorldPanel.getMoveXByDir((byte) iArr[3], i3), iArr[1] + WorldPanel.getMoveYByDir((byte) iArr[3], i3));
        vector2.insertElementAt(new Byte(WorldPanel.getReverseDir(iArr[3])), 0);
        while (true) {
            short xKey = (short) Tool.getXKey(keyXY);
            short yKey = (short) Tool.getYKey(keyXY);
            if (xKey == i && yKey == i2) {
                return vector2;
            }
            int[] pathInfoByPos = getPathInfoByPos(xKey, yKey, vector);
            if (pathInfoByPos == null) {
                return null;
            }
            vector.removeElement(pathInfoByPos);
            keyXY = Tool.setKeyXY(pathInfoByPos[0] + WorldPanel.getMoveXByDir((byte) pathInfoByPos[3], i3), pathInfoByPos[1] + WorldPanel.getMoveYByDir((byte) pathInfoByPos[3], i3));
            vector2.insertElementAt(new Byte(WorldPanel.getReverseDir(pathInfoByPos[3])), 0);
        }
    }

    protected int[] getPathInfoByPos(int i, int i2, Vector vector) {
        for (int size = vector.size() - 1; size >= 0; size--) {
            int[] iArr = (int[]) vector.elementAt(size);
            if (iArr[0] == i && iArr[1] == i2) {
                return iArr;
            }
        }
        return null;
    }

    public void initMapBuffer() {
        int i;
        setTag((byte) 1, false);
        setCameraToPlayer(GameWorld.myPlayer);
        this.m_x = (-offsetX) / 24;
        this.m_y = (-offsetY) / 24;
        this.m_bbx = 0;
        this.m_bby = 0;
        this.m_bbScreenWidth = GameCanvas.SCREEN_WIDTH;
        this.m_bbScreenHeight = screenHeight;
        int i2 = ((GameCanvas.SCREEN_WIDTH + 23) / 24) + 1;
        this.m_bbNumCols = i2;
        int i3 = screenHeight;
        int i4 = ((i3 + 23) / 24) + 1;
        this.m_bbNumRows = i4;
        int i5 = i2 * 24;
        this.m_bbWidth = i5;
        this.m_bbHeight = i4 * 24;
        int i6 = this.mapHeight;
        if (i6 <= i3) {
            this.m_y = 0;
            this.m_bbNumRows = this.mapRows;
            this.m_bbHeight = i6;
            this.m_bbScreenHeight = i6;
        }
        Image image = this.m_bbImage;
        if (image == null || i5 != image.getWidth() || this.m_bbHeight != this.m_bbImage.getHeight()) {
            this.m_bbColRepaint = new boolean[this.m_bbNumCols];
            this.m_bbRowRepaint = new boolean[this.m_bbNumRows];
            if (this.m_bbImage != null) {
                this.m_bbImage = null;
                this.m_bbGraphics = null;
                System.gc();
            }
            int i7 = this.m_bbWidth;
            if (i7 == 0 || (i = this.m_bbHeight) == 0) {
                return;
            }
            Image imageCreateImage = Image.createImage(i7, i);
            this.m_bbImage = imageCreateImage;
            Graphics graphics = imageCreateImage.getGraphics();
            this.m_bbGraphics = graphics;
            graphics.setColor(0);
            this.m_bbGraphics.fillRect(0, 0, this.m_bbWidth, this.m_bbHeight);
        }
        initDrawBuffer();
        oldOffsetX = offsetX;
        oldOffsetY = offsetY;
        setTag((byte) 1, true);
    }

    private final void initDrawBuffer() {
        int i = this.m_bbNumCols;
        while (true) {
            i--;
            if (i < 0) {
                break;
            } else {
                fillCol(this.m_x + i, this.m_y, i, 0);
            }
        }
        for (int i2 = this.m_bbNumRows - 1; i2 >= 0; i2--) {
            this.m_bbRowRepaint[i2] = false;
        }
    }

    private final void fillCol(int i, int i2, int i3, int i4) {
        int i5 = i3 * 24;
        this.m_bbGraphics.setClip(i5, 0, 24, this.m_bbHeight);
        this.m_bbColRepaint[i3] = false;
        for (int i6 = 0; i6 < this.playerLayerIndex; i6++) {
            MapLayer mapLayer = this.layers[i6];
            if (mapLayer != null) {
                if (mapLayer instanceof PixelLayer) {
                    ((PixelLayer) mapLayer).drawColObject(this.m_bbGraphics, i5, i4 * 24, this.m_bbHeight, i * 24, i2 * 24);
                } else if (mapLayer instanceof TileLayer) {
                    int i7 = i2;
                    int i8 = this.m_bbNumRows - 1;
                    int i9 = i4;
                    while (i8 >= 0) {
                        int i10 = i9 >= this.m_bbNumRows ? 0 : i9;
                        ((TileLayer) mapLayer).drawTiteObject(this.m_bbGraphics, i, i7, i5, i10 * 24);
                        i8--;
                        i7++;
                        i9 = i10 + 1;
                    }
                }
            }
        }
    }

    private final void fillRow(int i, int i2, int i3, int i4) {
        int i5 = i4 * 24;
        this.m_bbGraphics.setClip(0, i5, this.m_bbWidth, 24);
        this.m_bbRowRepaint[i4] = false;
        for (int i6 = 0; i6 < this.playerLayerIndex; i6++) {
            MapLayer mapLayer = this.layers[i6];
            if (mapLayer != null) {
                if (mapLayer instanceof PixelLayer) {
                    ((PixelLayer) mapLayer).drawRowObject(this.m_bbGraphics, i3 * 24, i5, this.m_bbWidth, i * 24, i2 * 24);
                } else if (mapLayer instanceof TileLayer) {
                    int i7 = i;
                    int i8 = this.m_bbNumCols - 1;
                    int i9 = i3;
                    while (i8 >= 0) {
                        int i10 = i9 >= this.m_bbNumCols ? 0 : i9;
                        ((TileLayer) mapLayer).drawTiteObject(this.m_bbGraphics, i7, i2, i10 * 24, i5);
                        i8--;
                        i7++;
                        i9 = i10 + 1;
                    }
                }
            }
        }
    }

    public void drawMapBuffer(Graphics graphics, int i) {
        if (this.m_bbImage == null) {
            return;
        }
        int i2 = (-offsetX) % 24;
        int i3 = offsetY;
        int i4 = this.m_bbx * 24;
        int i5 = i4 + i2;
        int i6 = (this.m_bby * 24) + ((-i3) % 24);
        if (this.mapHeight <= screenHeight) {
            i6 = -i3;
            graphics.setClip(0, (-i6) + i, this.m_bbScreenWidth, this.m_bbScreenHeight);
        } else {
            graphics.setClip(0, i, this.m_bbScreenWidth, this.m_bbScreenHeight);
        }
        int i7 = -i5;
        int i8 = this.m_bbWidth - i5;
        int i9 = (-i6) + i;
        int i10 = (this.m_bbHeight - i6) + i;
        graphics.drawImage(this.m_bbImage, i7, i9, 0);
        graphics.drawImage(this.m_bbImage, i7, i10, 0);
        graphics.drawImage(this.m_bbImage, i8, i9, 0);
        graphics.drawImage(this.m_bbImage, i8, i10, 0);
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
    }

    private final void updateMapBuffer(int i, int i2) {
        int i3 = (-i) - (this.m_x * 24);
        int i4 = (-i2) - (this.m_y * 24);
        int i5 = 0;
        if (this.mapHeight <= screenHeight) {
            i4 = 0;
        }
        this.m_mov_x = 0;
        this.m_mov_y = 0;
        while (i3 < 0) {
            this.m_x--;
            int i6 = this.m_bbx - 1;
            this.m_bbx = i6;
            this.m_mov_x--;
            if (i6 < 0) {
                this.m_bbx = this.m_bbNumCols - 1;
            }
            this.m_bbColRepaint[this.m_bbx] = true;
            i3 += 24;
        }
        while (i3 >= 24) {
            this.m_x++;
            int i7 = this.m_bbx;
            int i8 = i7 + 1;
            this.m_bbx = i8;
            this.m_mov_x++;
            int i9 = this.m_bbNumCols;
            if (i8 >= i9) {
                this.m_bbx = 0;
                this.m_bbColRepaint[i9 - 1] = true;
            } else {
                this.m_bbColRepaint[i7] = true;
            }
            i3 -= 24;
        }
        int i10 = this.m_bbx;
        int i11 = 0;
        while (true) {
            int i12 = this.m_bbNumCols;
            if (i11 >= i12) {
                break;
            }
            if (i10 >= i12) {
                i10 -= i12;
            }
            if (this.m_bbColRepaint[i10]) {
                fillCol(this.m_x + i11, this.m_y, i10, this.m_bby);
            }
            i11++;
            i10++;
        }
        while (i4 < 0) {
            this.m_y--;
            int i13 = this.m_bby - 1;
            this.m_bby = i13;
            this.m_mov_y--;
            if (i13 < 0) {
                this.m_bby = this.m_bbNumRows - 1;
            }
            this.m_bbRowRepaint[this.m_bby] = true;
            i4 += 24;
        }
        while (i4 >= 24) {
            this.m_y++;
            int i14 = this.m_bby;
            int i15 = i14 + 1;
            this.m_bby = i15;
            this.m_mov_y++;
            int i16 = this.m_bbNumRows;
            if (i15 >= i16) {
                this.m_bby = 0;
                this.m_bbRowRepaint[i16 - 1] = true;
            } else {
                this.m_bbRowRepaint[i14] = true;
            }
            i4 -= 24;
        }
        int i17 = this.m_bby;
        while (true) {
            int i18 = this.m_bbNumRows;
            if (i5 >= i18) {
                return;
            }
            if (i17 >= i18) {
                i17 -= i18;
            }
            if (this.m_bbRowRepaint[i17]) {
                fillRow(this.m_x, this.m_y + i5, this.m_bbx, i17);
            }
            i5++;
            i17++;
        }
    }

    public void copyOldImage(GameMap gameMap) {
        GameImage[] gameImageArr;
        GameImage[] gameImageArr2;
        if (gameMap == null || (gameImageArr = this.mapImages) == null || (gameImageArr2 = gameMap.mapImages) == null) {
            return;
        }
        int length = gameImageArr.length;
        int length2 = gameImageArr2.length;
        for (int i = 0; i < length; i++) {
            GameImage gameImage = this.mapImages[i];
            if (gameImage != null && gameImage.getImage() == null) {
                for (int i2 = 0; i2 < length2; i2++) {
                    GameImage gameImage2 = gameMap.mapImages[i2];
                    if (gameImage2 != null && gameImage.isEquals(gameImage2)) {
                        this.mapImages[i] = gameImage2;
                        break;
                    }
                }
            }
        }
    }

    public short[] getReqImageAndPlList() {
        GameImage[] gameImageArr = this.mapImages;
        if (gameImageArr == null) {
            return null;
        }
        int length = gameImageArr.length;
        Hashtable hashtable = new Hashtable();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            GameImage gameImage = this.mapImages[i2];
            if (gameImage != null && gameImage.getImage() == null) {
                int nameID = gameImage.getNameID();
                Integer num = new Integer(nameID);
                if (ResourceHandler.mapImage.get(num) == null && !ResourceHandler.isMapImageInPack((short) nameID)) {
                    hashtable.put(num, num);
                }
                int palID = gameImage.getPalID();
                if (palID > 0) {
                    Integer num2 = new Integer(Utilities.setPlKey(nameID, palID) + 10000);
                    if (ResourceHandler.mapImage.get(num2) == null) {
                        hashtable.put(num2, num2);
                    }
                }
            }
        }
        short[] sArr = new short[hashtable.size()];
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            sArr[i] = ((Integer) enumerationElements.nextElement()).shortValue();
            i++;
        }
        return sArr;
    }

    public void createNewEscortUI(Escort escort) {
        if (escort == null) {
            return;
        }
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(111);
        this.escortUI = uIHandlerCreateUIFromXML;
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setEscort(escort);
        this.escortUI.setDefaultListener();
        this.escortUI.show();
        WorldMessage.initWorldShowLocation(this.escortUI, false);
        UIHandler.updateDataToNewEscortUI(true);
        NewEscort newEscort = (NewEscort) escort;
        newEscort.setMyposXY();
        newEscort.setHunposXY();
    }

    public void createEscortUI(Escort escort) {
        if (escort == null) {
            return;
        }
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(90);
        this.escortUI = uIHandlerCreateUIFromXML;
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setEscort(escort);
        this.escortUI.setDefaultListener();
        this.escortUI.show();
        WorldMessage.initWorldShowLocation(this.escortUI, false);
        UIHandler.updateDataToEscortUI(true);
    }

    public void clearEscortUI() {
        this.escortUI = null;
    }

    public boolean handleEscortMouse(int i, int i2) {
        GWidget gWidgetSearchPressGWidget;
        if (this.escortUI == null) {
            return false;
        }
        GameView.setPointer(i, i2, 1);
        GContainer frameContainer = this.escortUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(i, i2)) == null) {
            return false;
        }
        this.escortUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.escortUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleEscortKey(int i) {
        UIHandler uIHandler = this.escortUI;
        if (uIHandler == null) {
            return false;
        }
        if (uIHandler.getType() == 111) {
            UIObject uIObject = this.escortUI.getUIObject();
            if (uIObject == null) {
                return false;
            }
            NewEscort newEscort = (NewEscort) uIObject.getEscort();
            if (newEscort != null) {
                newEscort.handleKey(i);
            }
            return true;
        }
        this.escortUI.handleKey(i);
        return true;
    }
}
