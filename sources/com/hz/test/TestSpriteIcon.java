package com.hz.test;

import androidx.core.app.NotificationManagerCompat;
import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.core.Item;
import com.hz.core.PlayerBag;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class TestSpriteIcon {
    private static int index = 0;
    private static int maxPage = 0;
    private static int pageNum = 6;
    private static int spriteHeight;
    private static Vector spriteModelList;

    public static void init() {
        index = 0;
        spriteHeight = (GameCanvas.SCREEN_HEIGHT - 20) / pageNum;
        maxPage = 0;
        spriteModelList = new Vector();
    }

    public static String[][] makeSpriteIcon(String[][] strArr, Vector vector) {
        char c = 1;
        int i = 1;
        while (i < strArr.length) {
            Tool.parseInt(strArr[i][0], 0);
            Tool.parseInt(strArr[i][c], 0);
            Tool.parseInt(strArr[i][2], 0);
            byte b = (byte) Tool.parseInt(strArr[i][3], 0);
            byte b2 = (byte) Tool.parseInt(strArr[i][4], 0);
            byte b3 = (byte) Tool.parseInt(strArr[i][5], 0);
            short s = (short) Tool.parseInt(strArr[i][6], 0);
            short s2 = (short) Tool.parseInt(strArr[i][7], 0);
            short s3 = (short) Tool.parseInt(strArr[i][8], 0);
            short s4 = (short) Tool.parseInt(strArr[i][9], 0);
            short s5 = (short) Tool.parseInt(strArr[i][10], 0);
            short s6 = (short) Tool.parseInt(strArr[i][11], 0);
            short s7 = (short) Tool.parseInt(strArr[i][12], 0);
            short s8 = (short) Tool.parseInt(strArr[i][13], 0);
            short s9 = (short) Tool.parseInt(strArr[i][14], 0);
            short s10 = (short) Tool.parseInt(strArr[i][15], 0);
            short s11 = (short) Tool.parseInt(strArr[i][16], 0);
            short s12 = (short) Tool.parseInt(strArr[i][17], 0);
            short s13 = (short) Tool.parseInt(strArr[i][18], 0);
            short s14 = (short) Tool.parseInt(strArr[i][19], 0);
            Player player = new Player();
            player.setId(i);
            player.setSex(b);
            player.setRace(b2);
            player.setJob(b3);
            int i2 = i;
            player.setIcon1((int) (((long) ((int) (((long) ((int) (((long) 0) | (((long) b) & 1)))) | ((((long) b2) & 3) << 1)))) | ((((long) b3) & 15) << 3)));
            getIcon1(player, s, s2, s3, s4);
            PlayerBag playerBag = new PlayerBag(player);
            Item item = new Item();
            item.icon = s11;
            playerBag.setItem(item, (short) 7);
            Item item2 = new Item();
            item2.icon = s5;
            playerBag.setItem(item2, (short) 13);
            Item item3 = new Item();
            item3.icon = s6;
            playerBag.setItem(item3, (short) 4);
            Item item4 = new Item();
            item4.icon = s7;
            playerBag.setItem(item4, (short) 5);
            Item item5 = new Item();
            item5.icon = s8;
            playerBag.setItem(item5, (short) 12);
            Item item6 = new Item();
            item6.icon = s9;
            if (s12 > 0) {
                item6.attachDone = (byte) 10;
            }
            playerBag.setItem(item6, (short) 8);
            Item item7 = new Item();
            item7.icon = s10;
            if (s13 > 0) {
                item7.attachDone = (byte) 10;
            }
            playerBag.setItem(item7, (short) 10);
            Item item8 = new Item();
            item8.icon = s14;
            playerBag.setItem(item8, (short) 15);
            player.setBag(playerBag);
            player.updateIcon(true);
            player.setPlayerSprite(player.createSprite(false));
            if (vector != null) {
                vector.addElement(player);
            }
            strArr[i2][0] = "" + player.getIcon1();
            strArr[i2][1] = "" + player.getIcon2();
            strArr[i2][2] = "" + player.getIcon3();
            i = i2 + 1;
            c = (char) 1;
        }
        return strArr;
    }

    public static void getIcon1(Model model, int i, int i2, int i3, int i4) {
        if (model == null) {
            return;
        }
        long icon1 = model.getIcon1();
        if (i > 0) {
            long j = i;
            if (j > 0) {
                long j2 = j - 1;
                long j3 = (j2 / 8) + 1;
                icon1 = icon1 | ((j3 & 15) << 7) | (((j2 % 8) & 3) << 11) | (((j3 >> Tool.getBitNum(15)) & 7) << 32);
            }
        }
        if (i2 > 0) {
            long j4 = i2 + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
            if (j4 > 0) {
                long j5 = ((j4 - 1) / 8) + 1;
                icon1 = icon1 | ((j5 & 15) << 13) | (((j5 >> Tool.getBitNum(15)) & 1) << 35);
            }
        }
        if (i3 > 0) {
            long j6 = i3 - 2000;
            if (j6 > 0) {
                long j7 = j6 - 1;
                long j8 = (j7 / 8) + 1;
                icon1 = (((j8 >> Tool.getBitNum(3)) & 15) << 36) | (((j7 % 8) & 3) << 19) | icon1 | ((j8 & 3) << 17);
            }
        }
        if (i4 > 0) {
            long j9 = i4 - 3000;
            if (j9 > 0) {
                long j10 = j9 - 1;
                long j11 = (j10 / 8) + 1;
                icon1 = (((j10 % 8) & 3) << 23) | icon1 | ((j11 & 3) << 21) | (((j11 >> Tool.getBitNum(3)) & 15) << 40);
            }
        }
        model.setIcon1(icon1);
    }

    public static void logic(int i) {
        int i2;
        if (i == -7) {
            spriteModelList = null;
            GameWorld.changeStage(20);
            return;
        }
        if (i != 52) {
            if (i == 54 && (i2 = maxPage) > 0) {
                int i3 = index + 1;
                index = i3;
                if (i3 >= i2) {
                    index = 0;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = maxPage;
        if (i4 > 0) {
            int i5 = index - 1;
            index = i5;
            if (i5 < 0) {
                index = i4 - 1;
            }
        }
    }

    public static void draw(Graphics graphics) {
        GameSprite playerSprite;
        GameView.clearScreen(graphics);
        graphics.setColor(16776960);
        graphics.drawString("按左右翻页(" + (index + 1) + "/" + maxPage + ")", 0, 0, 0);
        graphics.drawString("按右键回到游戏", GameCanvas.SCREEN_WIDTH, 0, 24);
        if (spriteModelList == null) {
            return;
        }
        int i = spriteHeight + 20;
        for (int i2 = index * pageNum; i2 < spriteModelList.size(); i2++) {
            Model model = (Model) spriteModelList.elementAt(i2);
            if (model != null && (playerSprite = model.getPlayerSprite()) != null) {
                playerSprite.action();
                playerSprite.draw(graphics, GameCanvas.SCREEN_HALF_WIDTH, i);
                graphics.setColor(16777215);
                int i3 = i - spriteHeight;
                graphics.drawString("序号：" + model.getId(), 0, i3, 20);
                graphics.drawString("icon1：" + model.getIcon1(), 0, i3 + 15, 20);
                graphics.drawString("icon2：" + model.getIcon2(), 0, i3 + 30, 20);
                graphics.drawString("icon3：" + model.getIcon3(), 0, i3 + 45, 20);
                i += spriteHeight;
            }
        }
    }
}
