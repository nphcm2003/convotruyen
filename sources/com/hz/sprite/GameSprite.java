package com.hz.sprite;

import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.AniResourceSave;
import com.hz.main.FragmentData;
import com.hz.main.GameCanvas;
import com.hz.main.GameStore;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.ResourceHandler;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class GameSprite {
    public static final byte ANIMATION_ARROW_DOWN = 2;
    public static final byte ANIMATION_ARROW_LEFT = 3;
    public static final byte ANIMATION_ARROW_LEFT_DOWN = 0;
    public static final byte ANIMATION_ARROW_RIGHT_UP = 1;
    public static final byte ANIMATION_ARROW_UP = 4;
    public static final byte ANIMATION_BATTLE_ATTACK_ACTION = 7;
    public static final byte ANIMATION_BATTLE_ATTACK_DEF = 11;
    public static final byte ANIMATION_BATTLE_ATTACK_FALLBACK = 8;
    public static final byte ANIMATION_BATTLE_ATTACK_GUN = 15;
    public static final byte ANIMATION_BATTLE_ATTACK_HURT = 12;
    public static final byte ANIMATION_BATTLE_ATTACK_MOVE = 6;
    public static final byte ANIMATION_BATTLE_ATTACK_SKILL = 13;
    public static final byte ANIMATION_BATTLE_ATTACK_START = 5;
    public static final byte ANIMATION_BATTLE_ATTACK_THROW = 10;
    public static final byte ANIMATION_BATTLE_ATTACK_USE = 9;
    public static final byte ANIMATION_BATTLE_BONES = 2;
    public static final byte ANIMATION_BATTLE_CURSOR = 0;
    public static final byte ANIMATION_BATTLE_CURSOR_CANNOT = 3;
    public static final byte ANIMATION_BATTLE_CURSOR_RANGE = 4;
    public static final byte ANIMATION_BATTLE_DEF_START = 14;
    public static final byte ANIMATION_BATTLE_DIE = 1;
    public static final byte ANIMATION_BATTLE_STAND = 4;
    public static final byte ANIMATION_MAP_POINTER_PRESS = 0;
    public static final byte ANIMATION_MOVE = 2;
    public static final byte ANIMATION_MOVE_BACK = 3;
    public static final byte ANIMATION_NONE = -99;
    public static final byte ANIMATION_STAND = 0;
    public static final byte ANIMATION_STAND_BACK = 1;
    public static final byte ANIMATION_UI_POINTER_PRESS = 1;
    public static final int ANI_BATTLE_CUR = 1207;
    public static final short EFF_HIT = 1303;
    public static final short EFF_RANGE = 1;
    private static final byte FLAG_FRONT = 64;
    private static final byte FLAG_HASH_DATA = 1;
    private static final short FLAG_HIGH_TRANSPORT = 256;
    private static final byte FLAG_LOAD_PNG = 32;
    private static final byte FLAG_MOTION_ALIVE = 4;
    private static final byte FLAG_MOTION_TURN_OFF = 2;
    private static final byte FLAG_ROTATE = 16;
    private static final short FLAG_SIMPLE_SPRITE = 128;
    private static final byte FLAG_SPRITE_VISIBLE = 8;
    private static final short FLAG_SUPERQQ = 1024;
    private static final short FLAG_VIP = 512;
    public static final byte HOUSE_NUM_S40 = 6;
    public static final byte HOUSE_TWO_PEOPLE = 11;
    public static final int HOUSE_TWO_PEOPLE_SPRITE = 790;
    public static final int PNG_BACK = 5;
    public static final int PNG_CLOTHES = 6;
    public static final int PNG_EQUIP_OTHER = 11;
    public static final int PNG_FACE = 1;
    public static final int PNG_FEET = 3;
    public static final int PNG_HAIR = 0;
    public static final int PNG_HAND = 2;
    public static final int PNG_HELMET = 10;
    public static final int PNG_MINI = 16;
    public static final int PNG_PET = 12;
    public static final int PNG_PET_ORHTER = 13;
    public static final int PNG_SHOULDER = 4;
    public static final int PNG_TRANSPORT = 14;
    public static final int PNG_TROUSERS = 7;
    public static final int PNG_WEAPON = 8;
    public static final int PNG_WEAPON_FLASH = 15;
    public static final int SPRITE_BATTLE_LOADING = 1232;
    public static final int SPRITE_CURSOR = 1209;
    public static final int SPRITE_DEF_FIELD = 1225;
    public static final int SPRITE_GUIDE_ARROW = 1221;
    public static final int SPRITE_HEIGHT = 60;
    public static final int SPRITE_HLIGHT = 1212;
    public static final int SPRITE_ITEM_SUIT = 6001;
    public static final int SPRITE_JUMP_MAP = 1338;
    public static final int SPRITE_LEVUP_UP = 1217;
    public static final int SPRITE_MAN_HEAD = 1213;
    public static final int SPRITE_MYPLAYER_POS = 1231;
    public static final int SPRITE_PLAYER_FOCUS = 6002;
    public static final int SPRITE_POINTER_EFFECT = 1216;
    public static final int SPRITE_REDPACKET = 6004;
    public static final int SPRITE_REDPACKET_OPEN = 6003;
    public static final int SPRITE_SUPER_QQ = 1227;
    public static final int SPRITE_USE_ITEM_EFFECT = 1215;
    public static final int SPRITE_VIP = 1228;
    public static final int SPRITE_VIP_VIP1_4 = 1360;
    public static final int SPRITE_VIP_VIP5 = 1361;
    public static final int SPRITE_VIP_VIP6 = 1362;
    public static final int SPRITE_VIP_VIP7 = 1363;
    public static final int SPRITE_VIP_VIP8 = 1364;
    public static final int SPRITE_VIP_VIP9 = 1365;
    public static final int SPRITE_WOMAN_HEAD = 1214;
    public static final short SPR_INDEX_CLOAK_START = 1100;
    public static final short SPR_INDEX_EFF_START = 1300;
    public static final short SPR_INDEX_MAN_BATTLE_MINI = 11;
    public static final short SPR_INDEX_MAN_BATTLE_START = 200;
    public static final short SPR_INDEX_MAN_HOUSE_WORLD_START = 700;
    public static final short SPR_INDEX_MAN_WORLD_MINI = 1;
    public static final short SPR_INDEX_MAN_WORLD_START = 100;
    public static final short SPR_INDEX_PET_BATTLE_MINI = 13;
    public static final short SPR_INDEX_PET_BATTLE_START = 600;
    public static final short SPR_INDEX_PET_WORLD_MINI = 3;
    public static final short SPR_INDEX_PET_WORLD_START = 500;
    public static final short SPR_INDEX_WEAPON_HOUSE_ADD_DIS = 26000;
    public static final short SPR_INDEX_WEAPON_HOUSE_END = 4000;
    public static final short SPR_INDEX_WEAPON_HOUSE_START = 2000;
    public static final short SPR_INDEX_WEAPON_HOUSE_START_ADD = 30000;
    public static final short SPR_INDEX_WOMAN_BATTLE_MINI = 12;
    public static final short SPR_INDEX_WOMAN_BATTLE_START = 400;
    public static final short SPR_INDEX_WOMAN_HOUSE_WORLD_START = 900;
    public static final short SPR_INDEX_WOMAN_WORLD_MINI = 2;
    public static final short SPR_INDEX_WOMAN_WORLD_START = 300;
    static long randIcon1;
    static long randIcon2;
    static long randIcon3;
    GameSprite cloakSprite;
    private Animation curAnimation;
    public GameSprite innerSprite;
    int nameID;
    public Image simplePng;
    private int spriteStatusFlag;
    public short spriteX;
    public short spriteY;
    int widthAndHeight;
    public AnimationCallback aniCallback = null;
    FragmentFile[] fragmentFiles = null;
    Frame[] frames = null;
    Animation[] animations = null;
    public int VipIndex = -1;

    private static final int getDefaultMiniSprNameID(int i, boolean z) {
        if (i == 0) {
            return z ? 11 : 1;
        }
        return z ? 12 : 2;
    }

    private static final int getDefaultSprNameID(int i, boolean z) {
        if (i == 0) {
            return z ? 200 : 100;
        }
        return z ? 400 : 300;
    }

    private static final int getHorseSpriteNameIDByWeapon(int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6 = i3;
        int i7 = i4;
        if (i6 > 500) {
            i6 -= 500;
        }
        int i8 = 34;
        if (i6 > 0) {
            i5 = ((i6 - 1) >> 4) + 13;
            if (i5 == 25) {
                i5 = 34;
            } else if (i5 == 26) {
                i5 = 35;
            } else if (i5 == 27) {
                i5 = 36;
            } else if (i5 == 28) {
                i5 = 37;
            } else if (i5 == 29) {
                i5 = 38;
            } else if (i5 == 30) {
                i5 = 39;
            }
        } else {
            i5 = 0;
        }
        if (i7 > 500) {
            i7 -= 500;
        }
        if (i7 > 0) {
            int i9 = ((i7 - 1) >> 4) + 13;
            if (i9 != 25) {
                if (i9 == 26) {
                    i8 = 35;
                } else if (i9 == 27) {
                    i8 = 36;
                } else if (i9 == 28) {
                    i8 = 37;
                } else if (i9 == 29) {
                    i8 = 38;
                } else {
                    i8 = i9 == 30 ? 39 : i9;
                }
            }
        } else {
            i8 = 0;
        }
        if (i8 != 0) {
            i5 = i8;
        }
        int i10 = (i2 - 1) * 100;
        int i11 = i10 + 2000;
        if (i11 >= 4000) {
            i11 = i10 + 28000;
        }
        if (i == 1) {
            i11 += 50;
        }
        if (i5 != 0) {
            if (i5 == 13) {
                return z ? i11 + 33 : i11 + 13;
            }
            int i12 = 15;
            if (i5 != 15) {
                if (i5 != 17) {
                    i12 = 21;
                    if (i5 != 21) {
                        i12 = 24;
                        if (i5 != 24) {
                            switch (i5) {
                                case 35:
                                    return i11 + 42;
                                case 36:
                                    return i11 + 43;
                                case 37:
                                    if (z) {
                                        return i11 + 44;
                                    }
                                    break;
                                case 38:
                                    return i11 + 36;
                                case 39:
                                    return i11 + 37;
                                default:
                                    return i11 + i5;
                            }
                        }
                    } else if (z) {
                        return i11 + 41;
                    }
                }
            } else if (z) {
                return i11 + 35;
            }
            return i11 + i12;
        }
        return i == 0 ? i2 + 700 : i2 + 900;
    }

    private static final int getSpriteNameIDByWeapon(int i, int i2, int i3, boolean z, boolean z2) {
        int i4;
        int i5;
        int i6 = i2;
        int i7 = i3;
        if (i6 > 500) {
            i6 -= 500;
        }
        int i8 = 0;
        if (i6 <= 0 || (i4 = ((i6 - 1) >> 4) + 13) == 24) {
            i4 = 0;
        } else if (i4 == 25) {
            i4 = 34;
        } else if (i4 == 26) {
            i4 = 35;
        } else if (i4 == 27) {
            i4 = 36;
        } else if (i4 == 28) {
            i4 = 37;
        } else if (i4 == 29) {
            i4 = 38;
        } else if (i4 == 30) {
            i4 = 39;
        }
        if (i7 > 500) {
            i7 -= 500;
        }
        if (i7 > 0 && (i5 = ((i7 - 1) >> 4) + 13) != 24) {
            if (i5 == 25) {
                i8 = 34;
            } else if (i5 == 26) {
                i8 = 35;
            } else if (i5 == 27) {
                i8 = 36;
            } else if (i5 == 28) {
                i8 = 37;
            } else if (i5 == 29) {
                i8 = 38;
            } else {
                i8 = i5 == 30 ? 39 : i5;
            }
        }
        if (i8 != 0) {
            i4 = i8;
        }
        if (i4 != 0) {
            if (i4 == 13) {
                return z ? i + 63 : i + 13;
            }
            if (i4 == 15) {
                return z ? i + 65 : i + 15;
            }
            if (i4 != 17) {
                if (i4 == 21) {
                    return z ? i + 71 : i + 21;
                }
                if (i4 != 24) {
                    switch (i4) {
                        case 35:
                            return z ? i + 72 : i + 24;
                        case 36:
                            return i + 73;
                        case 37:
                            return z ? i + 74 : i + 44;
                        case 38:
                            return i + 36;
                        case 39:
                            return i + 37;
                        default:
                            return i + i4;
                    }
                }
            }
        }
        return i;
    }

    public static int getSpriteToStyle(int i) {
        if (i == 11) {
            return HOUSE_TWO_PEOPLE_SPRITE;
        }
        switch (i) {
            case 54:
                return ResourceHandler.MAX_MAP_CACHE;
            case 55:
                return 50001;
            case 56:
                return 50002;
            case 57:
                return 50003;
            case 58:
                return 50004;
            case 59:
                return 50005;
            case 60:
                return 50006;
            case 61:
                return 50007;
            case 62:
                return 50008;
            case 63:
                return 50009;
            default:
                return HOUSE_TWO_PEOPLE_SPRITE;
        }
    }

    private static final int getWeaponIcon(int i, int i2) {
        return (i > 500 ? ((i - 500) << 2) + 29997 : (i << 2) + 7997) + i2;
    }

    public static boolean isTwoPeopleSprite(int i) {
        if (i == 790) {
            return true;
        }
        return i >= 50000 && i < 50010;
    }

    public static boolean isTwoPeopleStyle(int i) {
        if (i == 11) {
            return true;
        }
        return i >= 54 && i < 64;
    }

    public Animation getCurAnimation() {
        return this.curAnimation;
    }

    public int getCurAniID() {
        Animation curAnimation = getCurAnimation();
        if (curAnimation != null) {
            return curAnimation.getAnimationID();
        }
        return -1;
    }

    public boolean setCurAnimation(Animation animation) {
        if (animation == null) {
            Image image = this.simplePng;
            if (image == null) {
                return false;
            }
            initWidthAndHeight(image.getWidth(), this.simplePng.getHeight());
            return false;
        }
        if (getCurAnimation() == animation) {
            return true;
        }
        this.curAnimation = animation;
        initWidthAndHeight(animation.getWidth(), this.curAnimation.getHeight());
        this.curAnimation.loopTime = (byte) -1;
        this.curAnimation.init();
        return true;
    }

    private final void initWidthAndHeight(int i, int i2) {
        int width = getWidth();
        if (width != 0) {
            i = width;
        }
        int height = getHeight();
        if (height != 0) {
            i2 = height;
        } else if (this.nameID == 1338) {
            i2 = 40;
        }
        this.widthAndHeight = Tool.setKeyXY(i, i2);
    }

    public void setFirstAnimation() {
        Animation[] animationArr = this.animations;
        if (animationArr != null && animationArr.length > 0) {
            setCurAnimation(animationArr[0]);
        }
    }

    public boolean setCurAnimation(int i) {
        return setCurAnimation(getAnimation(i));
    }

    public void setCurAnimation(int i, int i2) {
        setCurAnimation(i);
        setCurAnimationLoopTime(i2);
    }

    public void setCurAnimationLoopTime(int i) {
        Animation curAnimation = getCurAnimation();
        if (curAnimation != null) {
            curAnimation.setLoopTime(i);
        }
    }

    public int getCurAnimationLoopTime() {
        Animation curAnimation = getCurAnimation();
        if (curAnimation != null) {
            return curAnimation.getLoopTime();
        }
        return -1;
    }

    private final Animation getAnimation(int i) {
        if (this.animations == null) {
            return null;
        }
        int i2 = 0;
        while (true) {
            Animation[] animationArr = this.animations;
            if (i2 >= animationArr.length) {
                return null;
            }
            Animation animation = animationArr[i2];
            if (animation != null && animation.animationID == i) {
                return animation;
            }
            i2++;
        }
    }

    public int getWidth() {
        return Tool.getXKey(this.widthAndHeight);
    }

    public int getHeight() {
        return Tool.getYKey(this.widthAndHeight);
    }

    public int getnameID() {
        return this.nameID;
    }

    private GameSprite(int i) {
        this.nameID = i;
        setSpriteVisible(true);
        setMotionAlive(true);
    }

    public static GameSprite createSimplePngSprite(Image image) {
        GameSprite gameSprite = new GameSprite(0);
        gameSprite.setSimpleSprite(true);
        gameSprite.simplePng = image;
        return gameSprite;
    }

    public static GameSprite createSprite(int i) {
        return createSprite(i, false);
    }

    public static GameSprite createBattleEffSprite(int i) {
        return createSprite(i, true);
    }

    public static GameSprite createSprite(int i, boolean z) {
        return createSprite(i, true, false, z);
    }

    public static GameSprite createWorkerSprite(int i, boolean z) {
        return createSprite(i, true, true, z);
    }

    private static final GameSprite createSprite(int i, boolean z, boolean z2, boolean z3) {
        return createSprite(i, z, z2, z3, -1);
    }

    private static final GameSprite createSprite(int i, boolean z, boolean z2, boolean z3, int i2) {
        DataInputStream dataInputStream;
        FragmentData sprByID;
        if (i <= 0) {
            return null;
        }
        try {
            GameSprite spriteByName = getSpriteByName(i, z3);
            if (spriteByName != null) {
                spriteByName.setLoadPngFromByte(z);
                spriteByName.setHashData(z2);
                return spriteByName;
            }
            GameSprite gameSprite = new GameSprite(i);
            gameSprite.setLoadPngFromByte(z);
            gameSprite.setHashData(z2);
            if (!z2 || (sprByID = FragmentData.getSprByID(i)) == null) {
                dataInputStream = null;
            } else {
                byte[] bArr = sprByID.data;
                if (sprByID.type == 2) {
                    gameSprite.setSimpleSprite(true);
                    gameSprite.simplePng = Utilities.loadColorImage(bArr, null);
                    return gameSprite;
                }
                dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            }
            if (dataInputStream == null) {
                byte[] bArrDoGetAniResourceFromBytes = AniResourceSave.doGetAniResourceFromBytes("sprite_" + i + Utilities.NAME_SUFFIX_SPRITE);
                if (bArrDoGetAniResourceFromBytes == null) {
                    bArrDoGetAniResourceFromBytes = Utilities.getFileByte("/ani/ani2/sprite_" + i + Utilities.NAME_SUFFIX_SPRITE);
                }
                if (bArrDoGetAniResourceFromBytes == null) {
                    bArrDoGetAniResourceFromBytes = ResourceHandler.getAniSprDataInPack(i);
                }
                if (bArrDoGetAniResourceFromBytes == null) {
                    if (i >= 500 && i < 700) {
                        bArrDoGetAniResourceFromBytes = z3 ? ResourceHandler.getAniSprDataInPack(com.lori.common.Tool.SELECT_PICTURE_FROM_CAMERA) : ResourceHandler.getAniSprDataInPack(500);
                    }
                    if ((i >= 700 && i <= 999) || ((i >= 2000 && i < 4000) || (i >= 30000 && i <= 39999))) {
                        bArrDoGetAniResourceFromBytes = i2 == 0 ? ResourceHandler.getAniSprDataInPack(com.lori.common.Tool.QQ_PAY_QB) : ResourceHandler.getAniSprDataInPack(901);
                    }
                }
                if (bArrDoGetAniResourceFromBytes != null) {
                    dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrDoGetAniResourceFromBytes));
                }
            }
            if (dataInputStream == null) {
                return null;
            }
            gameSprite.fromBytes(dataInputStream, z3);
            return gameSprite;
        } catch (Exception unused) {
            return null;
        }
    }

    public static GameSprite createHeadSpriteByIcon(long j) {
        int i = (int) (j & 1);
        int i2 = i == 0 ? SPRITE_MAN_HEAD : SPRITE_WOMAN_HEAD;
        GameSprite gameSpriteCreateSprite = Model.myHeadSprite;
        if (gameSpriteCreateSprite == null || gameSpriteCreateSprite.nameID != i2) {
            gameSpriteCreateSprite = createSprite(i2);
        }
        if (gameSpriteCreateSprite == null) {
            return gameSpriteCreateSprite;
        }
        gameSpriteCreateSprite.doChangeSpriteIcon(j, 0L, 0L, i, 0, 0, 0, 0, false, false);
        return gameSpriteCreateSprite;
    }

    public static GameSprite createOtherHeadSpriteByIcon(long j) {
        int i = (int) (j & 1);
        GameSprite gameSpriteCreateSprite = createSprite(i == 0 ? SPRITE_MAN_HEAD : SPRITE_WOMAN_HEAD);
        if (gameSpriteCreateSprite == null) {
            return gameSpriteCreateSprite;
        }
        gameSpriteCreateSprite.doChangeSpriteIcon(j, 0L, 0L, i, 0, 0, 0, 0, false, false);
        return gameSpriteCreateSprite;
    }

    public static GameSprite createPetSpriteByIcon(long j, boolean z) {
        int i;
        int i2 = (int) (63 & j);
        int i3 = (int) ((j >> 6) & 3);
        if (i2 <= 0) {
            return null;
        }
        boolean z2 = true;
        if (GameStore.isGameSetting(268435456)) {
            i = z ? 13 : 3;
        } else {
            i = z ? i2 + 599 : i2 + 499;
            z2 = false;
        }
        GameSprite gameSpriteCreateSprite = createSprite(i, z2, false, z);
        if (gameSpriteCreateSprite != null && !z2) {
            gameSpriteCreateSprite.doChangeSpriteIcon(j, 0L, 0L, 0, 0, -99, i3, i2, false, z);
        }
        return gameSpriteCreateSprite;
    }

    public static GameSprite createRandomSprite() {
        GameSprite gameSpriteCreateSpriteByIcon = createSpriteByIcon(randIcon1, randIcon2, randIcon3, false);
        if (gameSpriteCreateSpriteByIcon != null) {
            gameSpriteCreateSpriteByIcon.setCurAnimation(2);
        }
        return gameSpriteCreateSpriteByIcon;
    }

    private static GameSprite createMiniSpriteByIcon(long j, long j2, long j3, boolean z) {
        int i = (int) (1 & j);
        GameSprite gameSpriteCreateSprite = createSprite(getDefaultMiniSprNameID(i, z), false, false, z, i);
        if (gameSpriteCreateSprite == null) {
            return gameSpriteCreateSprite;
        }
        int bitNum = (int) ((j2 >> 6) & 255);
        int i2 = (int) ((j2 >> 32) & 3);
        if (i2 > 0) {
            bitNum += i2 << Tool.getBitNum(255);
        }
        int bitNum2 = (int) ((j2 >> 16) & 255);
        int i3 = (int) ((j2 >> 34) & 3);
        if (i3 > 0) {
            bitNum2 += i3 << Tool.getBitNum(255);
        }
        if (bitNum > 192) {
            bitNum -= 96;
        }
        int i4 = bitNum;
        if (bitNum2 > 192) {
            bitNum2 -= 96;
        }
        gameSpriteCreateSprite.doChangeSpriteIcon(j, j2, j3, i, i4, bitNum2, 0, 0, false, z);
        return gameSpriteCreateSprite;
    }

    public static GameSprite createHouseTwoPeopleSprite(Model model, Model model2) {
        if (model == null || model2 == null) {
            return null;
        }
        int icon3 = (int) ((model.getIcon3() >> 22) & 15);
        int icon4 = (int) ((model.getIcon3() >> 29) & 1);
        if (icon4 > 0) {
            icon3 += icon4 << Tool.getBitNum(15);
        }
        int icon5 = (int) ((model.getIcon3() >> 31) & 1);
        if (icon5 > 0) {
            icon3 += icon5 << (Tool.getBitNum(15) + 1);
        }
        int icon6 = (int) (1 & (model.getIcon3() >> 36));
        if (icon6 > 0) {
            icon3 += icon6 << (Tool.getBitNum(15) + 2);
        }
        int i = icon3;
        int spriteToStyle = getSpriteToStyle(i);
        GameSprite gameSpriteCreateSprite = createSprite(spriteToStyle, false, false, false);
        if (gameSpriteCreateSprite == null) {
            Tool.debug("GameSprite.createHouseTwoPeopleSprite() sprite == null");
            return gameSpriteCreateSprite;
        }
        Tool.debug("GameSprite.createHouseTwoPeopleSprite() spriteNameID=" + spriteToStyle);
        gameSpriteCreateSprite.doChangeSpriteIcon(model.getIcon1(), model.getIcon2(), model.getIcon3(), model.getSex(), 0, 0, HOUSE_TWO_PEOPLE_SPRITE, i, false, false);
        gameSpriteCreateSprite.doChangeSpriteIcon(model2.getIcon1(), model2.getIcon2(), model2.getIcon3(), model2.getSex(), 0, 0, HOUSE_TWO_PEOPLE_SPRITE, 0, false, false);
        model.setTabStatus(false, 524288);
        model2.setTabStatus(true, 524288);
        return gameSpriteCreateSprite;
    }

    public static GameSprite createSpriteByIcon(long j, long j2, long j3, boolean z) {
        int spriteNameIDByWeapon;
        boolean z2;
        GameSprite gameSprite;
        randIcon1 = j;
        randIcon2 = j2;
        randIcon3 = j3;
        if (GameStore.isGameSetting(268435456)) {
            return createMiniSpriteByIcon(j, j2, j3, z);
        }
        int i = (int) (j & 1);
        Tool.debug("GameSprite.createSpriteByIcon() icon1=" + j + ", icon2=" + j2 + ", icon3=" + j3);
        int bitNum = (int) ((j2 >> 6) & 255);
        int i2 = (int) ((j2 >> 32) & 3);
        if (i2 > 0) {
            bitNum += i2 << Tool.getBitNum(255);
        }
        int i3 = bitNum;
        int bitNum2 = (int) ((j2 >> 16) & 255);
        int i4 = (int) ((j2 >> 34) & 3);
        if (i4 > 0) {
            bitNum2 += i4 << Tool.getBitNum(255);
        }
        int i5 = bitNum2;
        int bitNum3 = (int) (j3 & 15);
        int i6 = (int) ((j3 >> 28) & 1);
        if (i6 > 0) {
            bitNum3 += i6 << Tool.getBitNum(15);
        }
        int i7 = (int) ((j3 >> 32) & 3);
        if (i7 > 0) {
            bitNum3 += i7 << (Tool.getBitNum(15) + 1);
        }
        int bitNum4 = (int) ((j3 >> 22) & 15);
        int i8 = (int) ((j3 >> 29) & 1);
        if (i8 > 0) {
            bitNum4 += i8 << Tool.getBitNum(15);
        }
        int i9 = (int) ((j3 >> 31) & 1);
        if (i9 > 0) {
            bitNum4 += i9 << (Tool.getBitNum(15) + 1);
        }
        int i10 = (int) ((j3 >> 36) & 1);
        if (i10 > 0) {
            bitNum4 += i10 << (Tool.getBitNum(15) + 2);
        }
        int i11 = bitNum4;
        boolean z3 = i3 > 0 && i5 > 0;
        if (i11 > 0 && !z) {
            if (isTwoPeopleStyle(i11)) {
                spriteNameIDByWeapon = i == 0 ? i11 + 700 : i11 + 900;
            } else {
                spriteNameIDByWeapon = getHorseSpriteNameIDByWeapon(i, i11, i3, i5, z3);
            }
        } else {
            spriteNameIDByWeapon = getSpriteNameIDByWeapon(getDefaultSprNameID(i, z), i3, i5, z3, z);
        }
        GameSprite gameSpriteCreateSprite = createSprite(spriteNameIDByWeapon, false, false, z, i);
        if (gameSpriteCreateSprite == null) {
            return gameSpriteCreateSprite;
        }
        Tool.debug("GameSprite.createSpriteByIcon()spriteNameID：" + spriteNameIDByWeapon);
        if (i11 > 0) {
            int i12 = 0;
            while (true) {
                FragmentFile[] fragmentFileArr = gameSpriteCreateSprite.fragmentFiles;
                if (i12 >= fragmentFileArr.length) {
                    break;
                }
                FragmentFile fragmentFile = fragmentFileArr[i12];
                if (fragmentFile != null) {
                    int nameID = fragmentFile.getNameID();
                    Tool.debug("GameSprite.createSpriteByIcon()nameID：" + nameID);
                    if (nameID / 1000 == 5) {
                        bitNum3 = 31;
                    }
                }
                i12++;
            }
        }
        int i13 = bitNum3;
        boolean z4 = z3;
        gameSpriteCreateSprite.doChangeSpriteIcon(j, j2, j3, i, i3, i5, i13, i11, z4, z);
        Tool.debug("GameSprite.createSpriteByIcon()backStyle：" + i13);
        if (i13 <= 0 || i13 == 31) {
            z2 = z;
            gameSprite = gameSpriteCreateSprite;
        } else {
            z2 = z;
            GameSprite gameSpriteCreateSprite2 = createSprite(i13 + 1100, z2);
            gameSpriteCreateSprite.cloakSprite = gameSpriteCreateSprite2;
            if (gameSpriteCreateSprite2 != null) {
                gameSprite = gameSpriteCreateSprite;
                gameSpriteCreateSprite2.doChangeSpriteIcon(j, j2, j3, i, i3, i5, i13, i11, z4, z);
            } else {
                gameSprite = gameSpriteCreateSprite;
            }
        }
        if ((i11 == 2 || i11 == 4) && !z2) {
            gameSprite.setHighTransport(true);
        }
        return gameSprite;
    }

    /* JADX WARN: Code duplicated, block: B:278:0x076e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0776 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:281:0x0778  */
    /* JADX WARN: Code duplicated, block: B:283:0x077b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:291:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:292:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:293:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:295:0x07be  */
    /* JADX WARN: Code duplicated, block: B:309:0x07c8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x027a  */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x067b, code lost:
    
        if (r53 == (-99)) goto L244;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void doChangeSpriteIcon(long r45, long r47, long r49, int r51, int r52, int r53, int r54, int r55, boolean r56, boolean r57) {
        /*
            Method dump skipped, instruction units count: 2086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hz.sprite.GameSprite.doChangeSpriteIcon(long, long, long, int, int, int, int, int, boolean, boolean):void");
    }

    private final FragmentFile updateFragmentByPngName(String str, short s, boolean z) {
        FragmentFile fragmentByName = getFragmentByName(s, z);
        if (fragmentByName == null) {
            return FragmentFile.createFragmentFile(str, s, true, null, null);
        }
        if (!fragmentByName.isNullImage()) {
            return fragmentByName;
        }
        fragmentByName.loadImage(str, s);
        return fragmentByName;
    }

    private static final GameSprite getSpriteInModel(Model model, int i) {
        GameSprite playerSprite;
        if (model == null) {
            return null;
        }
        GameSprite playerSprite2 = model.getPlayerSprite();
        if (playerSprite2 != null) {
            if (playerSprite2.nameID == i) {
                return cloneSprite(playerSprite2, false);
            }
            GameSprite gameSprite = playerSprite2.cloakSprite;
            if (gameSprite != null && gameSprite.nameID == i) {
                return cloneSprite(gameSprite, false);
            }
        }
        Model pet = model.getPet();
        if (pet == null || (playerSprite = pet.getPlayerSprite()) == null || playerSprite.nameID != i) {
            return null;
        }
        return cloneSprite(playerSprite, false);
    }

    private static final FragmentFile getFragmentInModel(Model model, short s) {
        GameSprite playerSprite;
        FragmentFile fragmentFileByNameID;
        FragmentFile fragmentFileByNameID2;
        if (model == null) {
            return null;
        }
        GameSprite playerSprite2 = model.getPlayerSprite();
        if (playerSprite2 != null) {
            FragmentFile fragmentFileByNameID3 = playerSprite2.getFragmentFileByNameID(s);
            if (fragmentFileByNameID3 != null) {
                return FragmentFile.cloneFragmentFile(fragmentFileByNameID3);
            }
            GameSprite gameSprite = playerSprite2.cloakSprite;
            if (gameSprite != null && (fragmentFileByNameID2 = gameSprite.getFragmentFileByNameID(s)) != null) {
                return FragmentFile.cloneFragmentFile(fragmentFileByNameID2);
            }
        }
        Model pet = model.getPet();
        if (pet == null || (playerSprite = pet.getPlayerSprite()) == null || (fragmentFileByNameID = playerSprite.getFragmentFileByNameID(s)) == null) {
            return null;
        }
        return FragmentFile.cloneFragmentFile(fragmentFileByNameID);
    }

    private static final GameSprite getSpriteInAllModelList(int i) {
        Hashtable hashtable = GameWorld.otherModels;
        if (hashtable == null) {
            return null;
        }
        GameSprite spriteInModel = getSpriteInModel(GameWorld.myPlayer, i);
        if (spriteInModel != null) {
            return spriteInModel;
        }
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            GameSprite spriteInModel2 = getSpriteInModel((Model) enumerationElements.nextElement(), i);
            if (spriteInModel2 != null) {
                return spriteInModel2;
            }
        }
        return null;
    }

    private static final FragmentFile getFragmentInAllModelList(short s) {
        Hashtable hashtable = GameWorld.otherModels;
        if (hashtable == null) {
            return null;
        }
        FragmentFile fragmentInModel = getFragmentInModel(GameWorld.myPlayer, s);
        if (fragmentInModel != null) {
            return fragmentInModel;
        }
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            FragmentFile fragmentInModel2 = getFragmentInModel((Model) enumerationElements.nextElement(), s);
            if (fragmentInModel2 != null) {
                return fragmentInModel2;
            }
        }
        return null;
    }

    private static final GameSprite getSpriteInNPCList(int i) {
        GameSprite playerSprite;
        NPC[] nPCList = GameWorld.getNPCList();
        if (nPCList == null) {
            return null;
        }
        for (NPC npc : nPCList) {
            if (npc != null && (playerSprite = npc.getPlayerSprite()) != null && playerSprite.nameID == i) {
                return cloneSprite(playerSprite, false);
            }
        }
        return null;
    }

    private static final FragmentFile getFragmentInNPCList(short s) {
        FragmentFile fragmentInModel;
        NPC[] nPCList = GameWorld.getNPCList();
        if (nPCList == null) {
            return null;
        }
        for (NPC npc : nPCList) {
            if (npc != null && (fragmentInModel = getFragmentInModel(npc, s)) != null) {
                return fragmentInModel;
            }
        }
        return null;
    }

    private static final GameSprite getSpriteInBattle(int i) {
        Player[] playerArr;
        GameSprite gameSprite;
        if (GameCanvas.battle == null || (playerArr = GameCanvas.battle.playerList) == null) {
            return null;
        }
        for (Player player : playerArr) {
            if (player != null && (gameSprite = player.battleSprite) != null && gameSprite.nameID == i) {
                return cloneSprite(gameSprite, false);
            }
        }
        return null;
    }

    private static final FragmentFile getFragmentInBattle(short s) {
        Player[] playerArr;
        GameSprite gameSprite;
        FragmentFile fragmentFileByNameID;
        if (GameCanvas.battle == null || (playerArr = GameCanvas.battle.playerList) == null) {
            return null;
        }
        for (Player player : playerArr) {
            if (player != null && (gameSprite = player.battleSprite) != null && (fragmentFileByNameID = gameSprite.getFragmentFileByNameID(s)) != null) {
                return FragmentFile.cloneFragmentFile(fragmentFileByNameID);
            }
        }
        return null;
    }

    private static final GameSprite getSpriteByName(int i, boolean z) {
        if (z) {
            GameSprite spriteInBattle = getSpriteInBattle(i);
            if (spriteInBattle != null) {
                return spriteInBattle;
            }
            GameSprite spriteInNPCList = getSpriteInNPCList(i);
            if (spriteInNPCList != null) {
                return spriteInNPCList;
            }
            return null;
        }
        GameSprite spriteInAllModelList = getSpriteInAllModelList(i);
        if (spriteInAllModelList != null) {
            return spriteInAllModelList;
        }
        GameSprite spriteInNPCList2 = getSpriteInNPCList(i);
        if (spriteInNPCList2 != null) {
            return spriteInNPCList2;
        }
        return null;
    }

    public static FragmentFile getFragmentByName(short s, boolean z) {
        FragmentFile fragmentInBattle;
        if (z && (fragmentInBattle = getFragmentInBattle(s)) != null) {
            return fragmentInBattle;
        }
        FragmentFile fragmentInAllModelList = getFragmentInAllModelList(s);
        if (fragmentInAllModelList != null) {
            return fragmentInAllModelList;
        }
        FragmentFile fragmentInNPCList = getFragmentInNPCList(s);
        if (fragmentInNPCList != null) {
            return fragmentInNPCList;
        }
        return null;
    }

    public static GameSprite cloneSprite(GameSprite gameSprite) {
        return cloneSprite(gameSprite, true);
    }

    public static GameSprite cloneSprite(GameSprite gameSprite, boolean z) {
        GameSprite gameSprite2;
        if (gameSprite == null) {
            return null;
        }
        GameSprite gameSprite3 = new GameSprite(gameSprite.nameID);
        gameSprite3.simplePng = gameSprite.simplePng;
        gameSprite3.setSimpleSprite(gameSprite.isSimpleSprite());
        gameSprite3.setHighTransport(gameSprite.isHighTransport());
        gameSprite3.setVipDraw(gameSprite.isVipDraw());
        gameSprite3.setVipIndex(gameSprite.getVipIndex());
        gameSprite3.setSuperQQDraw(gameSprite.isSuperQQDraw());
        gameSprite3.frames = gameSprite.frames;
        FragmentFile[] fragmentFileArr = gameSprite.fragmentFiles;
        if (fragmentFileArr != null) {
            int length = fragmentFileArr.length;
            gameSprite3.fragmentFiles = new FragmentFile[length];
            for (int i = 0; i < length; i++) {
                gameSprite3.fragmentFiles[i] = FragmentFile.cloneFragmentFile(gameSprite.fragmentFiles[i]);
            }
        }
        Animation[] animationArr = gameSprite.animations;
        if (animationArr != null) {
            int length2 = animationArr.length;
            gameSprite3.animations = new Animation[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                gameSprite3.animations[i2] = Animation.cloneAnimation(gameSprite.animations[i2], gameSprite3);
            }
            gameSprite3.setFirstAnimation();
        }
        if (z && (gameSprite2 = gameSprite.cloakSprite) != null) {
            gameSprite3.cloakSprite = cloneSprite(gameSprite2, false);
        }
        return gameSprite3;
    }

    private final void fromBytes(DataInputStream dataInputStream, boolean z) throws Exception {
        fromFrameBytes(dataInputStream, fromFragmentFileBytes(dataInputStream, z, isLoadPngFromByte(), isHashData()));
        fromAnimationBytes(dataInputStream);
        setFirstAnimation();
    }

    private final byte[] fromFragmentFileBytes(DataInputStream dataInputStream, boolean z, boolean z2, boolean z3) throws Exception {
        byte[] bArr;
        byte[] bArr2;
        FragmentData frDataByID;
        int iByte2short = Tool.byte2short(dataInputStream.readByte());
        if (iByte2short <= 0) {
            return null;
        }
        this.fragmentFiles = new FragmentFile[iByte2short];
        byte[] bArr3 = new byte[iByte2short];
        for (int i = 0; i < iByte2short; i++) {
            bArr3[i] = dataInputStream.readByte();
            short s = dataInputStream.readShort();
            if (!z3 || (frDataByID = FragmentData.getFrDataByID(s)) == null) {
                bArr = null;
                bArr2 = null;
            } else {
                bArr2 = frDataByID.data;
                bArr = frDataByID.pngData;
            }
            FragmentFile fragmentByName = getFragmentByName(s, z);
            if (fragmentByName != null) {
                if (fragmentByName.isNullImage() && z2) {
                    fragmentByName.loadImage(Utilities.PATH_ANI, s, bArr);
                }
                this.fragmentFiles[i] = fragmentByName;
            } else {
                this.fragmentFiles[i] = FragmentFile.createFragmentFile(Utilities.PATH_ANI, s, z2, bArr2, bArr);
            }
        }
        return bArr3;
    }

    private final void fromFrameBytes(DataInputStream dataInputStream, byte[] bArr) throws Exception {
        int iByte2short = Tool.byte2short(dataInputStream.readByte());
        if (iByte2short <= 0) {
            return;
        }
        this.frames = new Frame[iByte2short];
        for (int i = 0; i < iByte2short; i++) {
            Frame frame = new Frame();
            frame.fromBytes(dataInputStream, bArr, this);
            this.frames[i] = frame;
        }
    }

    private final void fromAnimationBytes(DataInputStream dataInputStream) throws Exception {
        int iByte2short = Tool.byte2short(dataInputStream.readByte());
        if (iByte2short <= 0) {
            return;
        }
        this.animations = new Animation[iByte2short];
        for (int i = 0; i < iByte2short; i++) {
            Animation animation = new Animation();
            animation.fromBytes(dataInputStream, this);
            this.animations[i] = animation;
        }
    }

    protected FragmentFile getFragmentFileByNameID(short s) {
        FragmentFile[] fragmentFileArr = this.fragmentFiles;
        if (fragmentFileArr == null) {
            return null;
        }
        int length = fragmentFileArr.length;
        for (byte b = 0; b < length; b = (byte) (b + 1)) {
            FragmentFile fragmentFile = this.fragmentFiles[b];
            if (fragmentFile != null && fragmentFile.gameImage != null && fragmentFile.getNameID() == s) {
                return fragmentFile;
            }
        }
        return null;
    }

    protected static byte getFragmentFileIndex(byte[] bArr, byte b) {
        if (bArr == null) {
            return (byte) -1;
        }
        int length = bArr.length;
        for (byte b2 = 0; b2 < length; b2 = (byte) (b2 + 1)) {
            if (bArr[b2] == b) {
                return b2;
            }
        }
        return (byte) -1;
    }

    protected byte getFragmentIndexById(byte b, byte b2) {
        FragmentFile fragmentFile;
        FragmentFile[] fragmentFileArr = this.fragmentFiles;
        if (fragmentFileArr != null && b >= 0 && b < fragmentFileArr.length && (fragmentFile = fragmentFileArr[b]) != null) {
            return fragmentFile.getIndexById(b2);
        }
        return (byte) -1;
    }

    public void updateBattleSpriteStatus(GameSprite gameSprite) {
        if (gameSprite == null) {
            return;
        }
        this.spriteStatusFlag = gameSprite.spriteStatusFlag;
        this.spriteX = gameSprite.spriteX;
        this.spriteY = gameSprite.spriteY;
    }

    public void setSimpleSprite(boolean z) {
        int i = this.spriteStatusFlag & (-129);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 128;
        }
    }

    public boolean isSimpleSprite() {
        return (this.spriteStatusFlag & 128) != 0;
    }

    public void setHashData(boolean z) {
        int i = this.spriteStatusFlag & (-2);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 1;
        }
    }

    public boolean isHashData() {
        return (this.spriteStatusFlag & 1) != 0;
    }

    public void setMotionTurnOff(boolean z) {
        int i = this.spriteStatusFlag & (-3);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 2;
        }
    }

    public boolean isMotionTurnOff() {
        return (this.spriteStatusFlag & 2) != 0;
    }

    public void setMotionAlive(boolean z) {
        int i = this.spriteStatusFlag & (-5);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 4;
        }
    }

    public boolean isMotionAlive() {
        return (this.spriteStatusFlag & 4) != 0;
    }

    public void setSpriteVisible(boolean z) {
        int i = this.spriteStatusFlag & (-9);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 8;
        }
    }

    public boolean isSpriteVisible() {
        return (this.spriteStatusFlag & 8) != 0;
    }

    public void setVipDraw(boolean z) {
        int i = this.spriteStatusFlag & (-513);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 512;
        }
    }

    public boolean isVipDraw() {
        return (this.spriteStatusFlag & 512) != 0;
    }

    public void setVipIndex(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.VipIndex = i;
    }

    public int getVipIndex() {
        return this.VipIndex;
    }

    public void setSuperQQDraw(boolean z) {
        int i = this.spriteStatusFlag & (-1025);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 1024;
        }
    }

    public boolean isSuperQQDraw() {
        return (this.spriteStatusFlag & 1024) != 0;
    }

    public void setRotate(boolean z) {
        int i = this.spriteStatusFlag & (-17);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 16;
        }
    }

    public boolean getRotate() {
        return (this.spriteStatusFlag & 16) != 0;
    }

    public void setFront(boolean z) {
        int i = this.spriteStatusFlag & (-65);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 64;
        }
    }

    public boolean isFront() {
        return (this.spriteStatusFlag & 64) != 0;
    }

    public void setLoadPngFromByte(boolean z) {
        int i = this.spriteStatusFlag & (-33);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 32;
        }
    }

    public boolean isLoadPngFromByte() {
        return (this.spriteStatusFlag & 32) != 0;
    }

    public void setHighTransport(boolean z) {
        int i = this.spriteStatusFlag & (-257);
        this.spriteStatusFlag = i;
        if (z) {
            this.spriteStatusFlag = i | 256;
        }
    }

    public boolean isHighTransport() {
        return (this.spriteStatusFlag & 256) != 0;
    }

    public void setSpritePosition(int i, int i2) {
        this.spriteX = (short) i;
        this.spriteY = (short) i2;
    }

    public void action() {
        Animation curAnimation;
        if (isMotionAlive() && (curAnimation = getCurAnimation()) != null) {
            curAnimation.action();
            GameSprite gameSprite = this.cloakSprite;
            if (gameSprite != null) {
                gameSprite.action();
            }
        }
    }

    private final void drawSimple(Graphics graphics, int i, int i2) {
        if (this.simplePng == null) {
            return;
        }
        boolean rotate = getRotate();
        Utilities.drawGameImage(graphics, this.simplePng, i + this.spriteX, i2 + this.spriteY, 33, rotate ? 1 : 0);
    }

    public void draw(Graphics graphics, int i, int i2) {
        Animation curAnimation;
        Animation curAnimation2;
        if (isSpriteVisible() && isMotionAlive()) {
            Animation curAnimation3 = getCurAnimation();
            if (curAnimation3 == null) {
                if (isSimpleSprite()) {
                    drawSimple(graphics, i, i2);
                    return;
                }
                return;
            }
            boolean rotate = getRotate();
            int i3 = i + this.spriteX;
            int i4 = i2 + this.spriteY;
            GameSprite gameSprite = this.cloakSprite;
            if (gameSprite != null && (curAnimation2 = gameSprite.getCurAnimation()) != null) {
                curAnimation3.draw(graphics, i3, i4, rotate, true);
                GameSprite gameSprite2 = this.cloakSprite;
                curAnimation2.draw(graphics, gameSprite2.spriteX, gameSprite2.spriteY, rotate, false);
            }
            GameSprite gameSprite3 = this.innerSprite;
            if (gameSprite3 != null && (curAnimation = gameSprite3.getCurAnimation()) != null) {
                curAnimation3.draw(graphics, i3, i4, rotate, true);
                GameSprite gameSprite4 = this.innerSprite;
                curAnimation.draw(graphics, gameSprite4.spriteX, gameSprite4.spriteY, rotate, false);
            }
            curAnimation3.draw(graphics, i3, i4, rotate, false);
            if (isVipDraw()) {
                GameView.drawVipSprite(graphics, rotate ? i3 - 20 : i3 + 20, i4 - (getHeight() - 10), this.VipIndex);
            } else if (isSuperQQDraw()) {
                GameView.drawSuperQQSprite(graphics, rotate ? i3 - 20 : i3 + 20, i4 - (getHeight() - 10));
            }
        }
    }
}
