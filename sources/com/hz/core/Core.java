package com.hz.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class Core {
    private static List<Point> list = new ArrayList();

    public static List<Point> checkLinked(Chess[][] chessArr, Point point, Point point2) {
        if (chessArr[point.x][point.y].getStatus() != chessArr[point2.x][point2.y].getStatus()) {
            return null;
        }
        list.clear();
        if (noCorner(chessArr, point, point2) != null) {
            return list;
        }
        if (oneCorner(chessArr, point, point2) != null) {
            return list;
        }
        if (twoCorner(chessArr, point, point2) != null) {
            return list;
        }
        return null;
    }

    public static List<Point> noCorner(Chess[][] chessArr, Point point, Point point2) {
        if (!canArrived(chessArr, point, point2)) {
            return null;
        }
        list.add(point);
        list.add(point2);
        return list;
    }

    public static List<Point> oneCorner(Chess[][] chessArr, Point point, Point point2) {
        Point point3 = new Point(point.x, point2.y);
        if (chessArr[point3.x][point3.y].getStatus() == 0 && canArrived(chessArr, point, point3) && canArrived(chessArr, point3, point2)) {
            list.add(point);
            list.add(point3);
            list.add(point2);
            return list;
        }
        Point point4 = new Point(point2.x, point.y);
        if (chessArr[point4.x][point4.y].getStatus() != 0 || !canArrived(chessArr, point, point4) || !canArrived(chessArr, point4, point2)) {
            return null;
        }
        list.add(point);
        list.add(point4);
        list.add(point2);
        return list;
    }

    public static List<Point> twoCorner(Chess[][] chessArr, Point point, Point point2) {
        for (int i = 0; i < chessArr[0].length; i++) {
            Point point3 = new Point(point.x, i);
            if (chessArr[point3.x][point3.y].getStatus() == 0 && canArrived(chessArr, point, point3) && oneCorner(chessArr, point3, point2) != null) {
                list.add(0, point);
                return list;
            }
        }
        for (int i2 = 0; i2 < chessArr.length; i2++) {
            Point point4 = new Point(i2, point.y);
            if (chessArr[point4.x][point4.y].getStatus() == 0 && canArrived(chessArr, point, point4) && oneCorner(chessArr, point4, point2) != null) {
                list.add(0, point);
                return list;
            }
        }
        return null;
    }

    public static boolean canArrived(Chess[][] chessArr, Point point, Point point2) {
        if (point.x == point2.x) {
            for (int iMin = Math.min(point.y, point2.y) + 1; iMin < Math.max(point.y, point2.y); iMin++) {
                if (chessArr[point.x][iMin].getStatus() != 0) {
                    return false;
                }
            }
            return true;
        }
        if (point.y != point2.y) {
            return false;
        }
        for (int iMin2 = Math.min(point.x, point2.x) + 1; iMin2 < Math.max(point.x, point2.x); iMin2++) {
            if (chessArr[iMin2][point.y].getStatus() != 0) {
                return false;
            }
        }
        return true;
    }

    public static void refreshArr(Chess[][] chessArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < chessArr.length; i++) {
            int i2 = 0;
            while (true) {
                Chess[] chessArr2 = chessArr[i];
                if (i2 < chessArr2.length) {
                    if (chessArr2[i2].getStatus() != 0) {
                        arrayList.add(chessArr[i][i2]);
                    }
                    i2++;
                }
            }
        }
        Random random = new Random();
        for (int i3 = 0; i3 < chessArr.length; i3++) {
            int i4 = 0;
            while (true) {
                Chess[] chessArr3 = chessArr[i3];
                if (i4 < chessArr3.length) {
                    if (chessArr3[i4].getStatus() != 0) {
                        int iNextInt = random.nextInt(arrayList.size());
                        chessArr[i3][i4] = (Chess) arrayList.get(iNextInt);
                        arrayList.remove(iNextInt);
                    }
                    i4++;
                }
            }
        }
    }

    public static List<Point> remarkArr(Chess[][] chessArr) {
        for (int i = 0; i < chessArr.length; i++) {
            int i2 = 0;
            while (true) {
                Chess[] chessArr2 = chessArr[i];
                if (i2 < chessArr2.length) {
                    if (chessArr2[i2].getStatus() != 0) {
                        for (int i3 = 0; i3 < chessArr.length; i3++) {
                            for (int i4 = 0; i4 < chessArr.length; i4++) {
                                if (chessArr[i3][i4].getStatus() != 0 && (i != i3 || i2 != i4)) {
                                    Point point = new Point(i, i2);
                                    Point point2 = new Point(i3, i4);
                                    if (checkLinked(chessArr, point, point2) != null) {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(point);
                                        arrayList.add(point2);
                                        return arrayList;
                                    }
                                }
                            }
                        }
                    }
                    i2++;
                }
            }
        }
        return null;
    }
}
