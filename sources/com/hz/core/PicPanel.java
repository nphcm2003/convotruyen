package com.hz.core;

import com.hz.gui.GGameIcon;
import com.hz.sprite.GameSprite;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class PicPanel {
    private Image bgIcon;
    private Image defaultIcon;
    public GameSprite filpSprite;
    private String name;
    private FilpGame parent;
    public int x;
    public int y;
    private boolean isShow = true;
    private boolean finished = false;
    public GGameIcon icon = null;

    public PicPanel(FilpGame filpGame, String str, Image image, Image image2) {
        this.name = str;
        this.parent = filpGame;
        this.bgIcon = image;
        this.defaultIcon = image2;
    }

    public String getName() {
        return this.name;
    }

    public Image getBgIcon() {
        return this.bgIcon;
    }

    public boolean getShow() {
        return this.isShow;
    }

    public void setFinished(boolean z) {
        this.finished = z;
    }

    public boolean getFinished() {
        return this.finished;
    }

    private void setSpriteData(int i) {
        GameSprite gameSpriteCreateSprite = GameSprite.createSprite(i);
        this.filpSprite = gameSpriteCreateSprite;
        if (gameSpriteCreateSprite == null) {
            return;
        }
        gameSpriteCreateSprite.setMotionAlive(true);
        this.filpSprite.setMotionTurnOff(true);
        this.filpSprite.setCurAnimationLoopTime(1);
    }

    public void playFlopSprite() {
        if (this.icon == null) {
            return;
        }
        setSpriteData(1367);
        this.icon.setSprite(this.filpSprite);
        this.icon.setFocus(false);
    }

    public void playBoomSprite() {
        if (this.icon == null) {
            return;
        }
        setSpriteData(1368);
        this.icon.setSprite(this.filpSprite);
        this.icon.setImage(null);
        this.icon.setUnOperate();
    }

    public void setShowFilp(boolean z) {
        if (this.icon == null) {
            return;
        }
        if (z) {
            playFlopSprite();
            this.icon.setImage(this.bgIcon);
            this.isShow = true;
        } else {
            playFlopSprite();
            this.icon.setImage(this.defaultIcon);
            this.isShow = false;
        }
    }
}
