package com.hz.map;

import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Enumeration;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class PlayerLayer extends MapLayer {
    private static final byte DRAW_GRID_Y_OFFSET = 5;
    public static final int MAP_SPRITE_ROTATE_NO = -2;
    public static final int MAP_SPRITE_ROTATE_YES = -1;
    private static final byte MAX_PLAYER_SHOW = 20;
    private static final byte SHOW_SIMPLE_PLAYER_GRID = 72;
    public short[][] bottomYs;
    public short[][] centerXs;
    public short[][] imagesIndex;
    public short[] mapSpriteIDList;
    public GameSprite[] mapSprites;
    public byte[][] transforms;

    @Override // com.hz.map.MapLayer
    public void drawSmallMap(Graphics graphics) {
    }

    public PlayerLayer(GameMap gameMap) {
        super(4, gameMap);
        this.centerXs = null;
        this.bottomYs = null;
        this.imagesIndex = null;
        this.transforms = null;
        this.mapSprites = null;
        this.mapSpriteIDList = null;
    }

    private static final boolean isShowOtherPlayer(Model model) {
        Player player = GameWorld.myPlayer;
        if (model == null || player == null || player.isSettingBit(16777216)) {
            return false;
        }
        if (!player.isSettingBit(8388608)) {
            int iAbs = Math.abs(player.getPx() - model.getPx());
            int iAbs2 = Math.abs(player.getPy() - model.getPy());
            if (iAbs > 72 || iAbs2 > 72) {
                return false;
            }
        }
        return true;
    }

    @Override // com.hz.map.MapLayer
    public void draw(Graphics graphics, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6;
        boolean z2;
        int gx;
        int i7;
        int i8;
        Player player = GameWorld.myPlayer;
        int i9 = this.map.mapStartGy;
        int i10 = this.map.mapEndGy + 5;
        int i11 = 1;
        if (i10 >= this.map.mapRows) {
            i10 = this.map.mapRows - 1;
        }
        int i12 = i10;
        int i13 = this.map.mapStartGx;
        int i14 = this.map.mapEndGx;
        int i15 = z ? GameView.topImgHeight : 0;
        int i16 = i9;
        int i17 = 0;
        while (i16 <= i12) {
            int i18 = i16;
            int i19 = i14;
            int i20 = i13;
            drawRowObjecct(graphics, i16, i, i2, i3, i4, i15);
            if (z) {
                i5 = i18;
                if (i5 < this.map.mapEndGy + i11) {
                    Enumeration enumerationElements = GameWorld.otherModels.elements();
                    int i21 = i17;
                    while (enumerationElements.hasMoreElements()) {
                        Model model = (Model) enumerationElements.nextElement();
                        if (model == null) {
                            i8 = i19;
                            i7 = i20;
                        } else {
                            int gx2 = model.getGx();
                            i7 = i20;
                            i8 = i19;
                            if (gx2 >= i7 && gx2 <= i8 && model.getGy() == i5 && (Model.isSameTeam(model, GameWorld.myPlayer) || (i21 < 20 && isShowOtherPlayer(model) && NPC.isPlayerSHow(model)))) {
                                i21++;
                                drawPlayerModel(graphics, i, i2, model, false);
                            }
                            i20 = i7;
                            i19 = i8;
                        }
                        i20 = i7;
                        i19 = i8;
                    }
                    i14 = i19;
                    i6 = i20;
                    z2 = false;
                    NPC[] nPCList = GameWorld.getNPCList();
                    if (nPCList != null) {
                        for (NPC npc : nPCList) {
                            if (npc != null && (gx = npc.getGx()) >= i6 && gx <= i14 && npc.getGy() == i5) {
                                drawModel(graphics, i, i2, npc, false);
                            }
                        }
                    }
                    if (player.getGy() == i5) {
                        i11 = 1;
                        drawPlayerModel(graphics, i, i2, player, true);
                    } else {
                        i11 = 1;
                    }
                    i17 = i21;
                }
                i11 = i11;
                i13 = i6;
                i16 = i5 + 1;
            } else {
                i5 = i18;
            }
            i14 = i19;
            i6 = i20;
            z2 = false;
            i11 = i11;
            i13 = i6;
            i16 = i5 + 1;
        }
    }

    private static final void drawPlayerModel(Graphics graphics, int i, int i2, Model model, boolean z) {
        Model[] merList = model.getMerList();
        if (merList != null && merList.length > 0) {
            for (Model model2 : merList) {
                if (model2 != null) {
                    drawModel(graphics, i, i2, model2, z);
                }
            }
        }
        Model pet = model.getPet();
        if (pet != null && !model.isTabStatus(256)) {
            if (pet.getPy() > model.getPy()) {
                drawModel(graphics, i, i2, model, z);
                drawModel(graphics, i, i2, pet, z);
                return;
            } else {
                drawModel(graphics, i, i2, pet, z);
                drawModel(graphics, i, i2, model, z);
                return;
            }
        }
        drawModel(graphics, i, i2, model, z);
    }

    private static final void drawModel(Graphics graphics, int i, int i2, Model model, boolean z) {
        GameSprite playerSprite;
        int height;
        int px = model.getPx() + i;
        int py = model.getPy() + i2;
        int i3 = px + 12;
        int i4 = py + 24;
        if (model instanceof NPC) {
            NPC npc = (NPC) model;
            if (npc.isVisible()) {
                GameSprite playerSprite2 = model.getPlayerSprite();
                if (playerSprite2 == null) {
                    if (npc.npcType == 1 || !npc.isTabStatus(65536) || GameView.defaultNpcImg == null) {
                        return;
                    }
                    Utilities.drawGameImage(graphics, GameView.defaultNpcImg, i3, i4, 33);
                    height = GameView.defaultNpcImg.getHeight();
                } else {
                    playerSprite2.draw(graphics, i3, i4);
                    height = playerSprite2.getHeight();
                }
                int i5 = i4 - height;
                String name = model.getName();
                if (name != null && !name.equals("")) {
                    if (npc.npcType == 1) {
                        GameView.drawSimpleBorderString(graphics, 1380111, 16716288, name, i3, i5, 33);
                    } else {
                        GameView.drawBorderString(graphics, 0, 1900540, name, i3, i5, 33);
                    }
                }
                GameView.drawNPCSign(graphics, npc, i3, i5);
                if (npc.welcomeFrame != null) {
                    npc.welcomeFrame.doUpdate(i3, i5, 2);
                    return;
                }
                return;
            }
            return;
        }
        if (model.isTabStatus(524288) || (playerSprite = model.getPlayerSprite()) == null || !playerSprite.isSpriteVisible()) {
            return;
        }
        playerSprite.draw(graphics, i3, i4);
        if (model instanceof Mercenary) {
            return;
        }
        int height2 = playerSprite.getHeight();
        int i6 = i4 - height2;
        drawModelName(graphics, model, i3, i6, z);
        drawModelIcon(graphics, model, i3, i6, height2, playerSprite.getRotate());
    }

    private static final void drawModelIcon(Graphics graphics, Model model, int i, int i2, int i3, boolean z) {
        byte mode = model.getMode();
        if (mode == 1) {
            Utilities.drawGameImage(graphics, GameView.stallImg, i, i2 + i3, 3, z ? 1 : 0);
        }
        switch (mode) {
            case 50:
            case 51:
            case 52:
                Utilities.drawGameImage(graphics, GameView.fightImg, i, i2, 17);
                break;
        }
    }

    private static final void drawModelName(Graphics graphics, Model model, int i, int i2, boolean z) {
        if (z || model.getName() == null || GameWorld.myPlayer.isSettingBit(2097152)) {
            return;
        }
        if (model.isShopMode()) {
            GameView.drawBorderString(graphics, 16737038, 16777215, model.shopName, i, i2, 33);
            return;
        }
        if (GameWorld.myPlayer.isSettingBit(1048576)) {
            GameView.drawBorderString(graphics, 5263183, 16777215, model.getName(), i, i2, 33);
            if (Tool.isNullText(model.getTitle())) {
                return;
            }
            GameView.drawBorderString(graphics, 0, 16711926, model.getTitle(), i, i2 - Utilities.FONT_HEIGHT, 33);
            return;
        }
        GameView.drawSimpleBorderString(graphics, 5263183, 16777215, model.getName(), i, i2, 33);
    }

    private final void drawRowObjecct(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.map.isTag((byte) 4)) {
            return;
        }
        int i7 = i6 + i5;
        short[] sArr = this.imagesIndex[i];
        byte[] bArr = this.transforms[i];
        for (int i8 = 0; i8 < sArr.length; i8++) {
            short s = sArr[i8];
            byte b = bArr[i8];
            int i9 = this.centerXs[i][i8] + i2;
            int i10 = this.bottomYs[i][i8] + i3;
            if (b < 0) {
                GameSprite gameSprite = this.mapSprites[s];
                if (gameSprite != null) {
                    if (b == -1) {
                        gameSprite.setRotate(true);
                    }
                    gameSprite.action();
                    gameSprite.draw(graphics, i9, i10);
                }
            } else {
                Image image = this.map.mapImages[s].getImage();
                if (image != null) {
                    int width = image.getWidth() >> 1;
                    int height = image.getHeight();
                    if (i9 + width > 0 && i9 - width < i4 && i10 > i6 && i10 - height < i7) {
                        Utilities.drawGameRegion(graphics, image, 0, 0, image.getWidth(), image.getHeight(), b, i9, i10, 33);
                    }
                }
            }
        }
    }

    @Override // com.hz.map.MapLayer
    public void fromBytes(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readByte();
        this.mapSprites = new GameSprite[i];
        this.mapSpriteIDList = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.mapSpriteIDList[i2] = dataInputStream.readShort();
        }
        int i3 = dataInputStream.readShort();
        short[] sArr = new short[i3];
        short[] sArr2 = new short[i3];
        short[] sArr3 = new short[i3];
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            sArr[i4] = dataInputStream.readShort();
            sArr2[i4] = dataInputStream.readShort();
            sArr3[i4] = Tool.byte2short(dataInputStream.readByte());
            bArr[i4] = dataInputStream.readByte();
        }
        int i5 = this.map.mapRows;
        this.centerXs = new short[i5][];
        this.bottomYs = new short[i5][];
        this.imagesIndex = new short[i5][];
        this.transforms = new byte[i5][];
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i3; i8++) {
                if (sArr2[i8] / 24 == i6) {
                    i7++;
                }
            }
            this.centerXs[i6] = new short[i7];
            this.bottomYs[i6] = new short[i7];
            this.imagesIndex[i6] = new short[i7];
            this.transforms[i6] = new byte[i7];
        }
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                if (sArr2[i11] / 24 == i9) {
                    this.centerXs[i9][i10] = sArr[i11];
                    this.bottomYs[i9][i10] = sArr2[i11];
                    this.imagesIndex[i9][i10] = sArr3[i11];
                    this.transforms[i9][i10] = bArr[i11];
                    i10++;
                }
            }
        }
    }
}
