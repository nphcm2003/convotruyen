package com.hz.core;

import com.hz.common.Utilities;
import java.lang.reflect.Array;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class Param {
    public static Image[] ImageIcon = null;
    public static int ResolutionMigration = 132;
    public static int chessHeight = 42;
    public static int chessWidth = 42;
    public static int cols = 7;
    public static int marginHight = 84;
    public static int marginWidth = 13;
    public static int rows = 8;
    public static Image[] chessImageIcon = new Image[14];
    public static Image[][] chessImage = (Image[][]) Array.newInstance((Class<?>) Image.class, 3, 14);
    public static Image[] diffchessImageIcon = new Image[18];
    public static Image[][] diffchessImage = (Image[][]) Array.newInstance((Class<?>) Image.class, 3, 18);
    public static int nowindex = 0;
    public static int gameStatus = 0;
    public static int refreshCountConstant = 3;
    public static int timeCount = 100;
    public static int refreshcount = 0;
    public static int score = 0;
    public static int ChessCount = 56;

    static {
        initImage();
    }

    public static void initImage() {
        int i = 0;
        while (true) {
            Image[] imageArr = chessImageIcon;
            if (i >= imageArr.length) {
                break;
            }
            StringBuilder sb = new StringBuilder("/common/Linkup/1/linkup");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(Utilities.NAME_SUFFIX_PNG);
            imageArr[i] = Utilities.readPNGFile(sb.toString());
            chessImage[0][i] = Utilities.readPNGFile("/common/Linkup/1/linkup" + i2 + Utilities.NAME_SUFFIX_PNG);
            chessImage[1][i] = Utilities.readPNGFile("/common/Linkup/2/linkup" + i2 + Utilities.NAME_SUFFIX_PNG);
            chessImage[2][i] = Utilities.readPNGFile("/common/Linkup/3/linkup" + i2 + Utilities.NAME_SUFFIX_PNG);
            i = i2;
        }
        int i3 = 0;
        while (true) {
            Image[] imageArr2 = diffchessImageIcon;
            if (i3 >= imageArr2.length) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("/common/Linkup/4/linkup");
            int i4 = i3 + 1;
            sb2.append(i4);
            sb2.append(Utilities.NAME_SUFFIX_PNG);
            imageArr2[i3] = Utilities.readPNGFile(sb2.toString());
            diffchessImage[0][i3] = Utilities.readPNGFile("/common/Linkup/4/linkup" + i4 + Utilities.NAME_SUFFIX_PNG);
            diffchessImage[1][i3] = Utilities.readPNGFile("/common/Linkup/5/linkup" + i4 + Utilities.NAME_SUFFIX_PNG);
            diffchessImage[2][i3] = Utilities.readPNGFile("/common/Linkup/6/linkup" + i4 + Utilities.NAME_SUFFIX_PNG);
            i3 = i4;
        }
    }
}
