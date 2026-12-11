package com.hz.main;

import com.google.android.gms.common.ConnectionResult;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.map.GameMap;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class Weather {
    private static final byte FIRE_RAIN_POINT_COUNT = 2;
    private static final byte FLASH_NONE = 0;
    private static final byte FLASH_RAIN = 1;
    private static final byte FLOWER_HEIGHT = 6;
    private static final byte FLOWER_IMG_NUM = 3;
    private static final int FLOWER_NUM = 15;
    private static final int MAX_RANGE = 16;
    private static final byte RAIN_POINT_COUNT = 4;
    private static final byte RAIN_SPEED_X = -2;
    private static final byte RAIN_SPEED_Y = 10;
    private static final byte RAIN_X_OFFSET = 2;
    private static final int SAND_COLOR = 1;
    private static final int SAND_SIZE = 2;
    private static final byte SAND_SPEED_Y = 12;
    private static final int SAND_TOP_OFFSET_WIDTH = 30;
    private static final int SNOW_COLUMN = 4;
    private static final int SNOW_NUM = 40;
    private static final int SNOW_ROW = 4;
    private static final byte SNOW_SPEED_Y = 2;
    private static final int SNOW_TOP_OFFSET_HEIGHT = 30;
    private static final byte WEATHER_BLACK_RAIN = 4;
    private static final byte WEATHER_COLOUR_BAR = 7;
    private static final byte WEATHER_FIRE_RAIN = 3;
    private static final byte WEATHER_FLOWER = 6;
    private static final short WEATHER_INTERVAL = 1500;
    private static final short WEATHER_INTERVAL_TITLE = 4000;
    private static final byte WEATHER_NONE = 0;
    private static final byte WEATHER_RAIN = 2;
    private static final byte WEATHER_SAND_RAIN = 5;
    private static final byte WEATHER_SNOW = 1;
    private static final short WEATHER_START_INTERVAL = 300;
    private static byte WeatherType = 0;
    private static Weather[] addWeather = null;
    private static short endTime = 0;
    static short flashInterval = -1;
    static byte flashTime;
    private static byte flashType;
    static int pieHeight;
    static int pieWidth;
    private static byte snowCreateIndex;
    private static short startTime;
    private static byte subWeatherType;
    static int weatherHeight;
    private static Vector weatherVector;
    short distance;
    short px;
    short py;
    byte rainPointCount = -1;
    byte speedX;
    byte speedY;
    short targetPy;
    byte type;
    private static final byte[] RAIN_POINT_ROUND_X = {16, 10, 6, 2};
    private static final byte[] RAIN_POINT_ROUND_Y = {8, 6, 4, 2};
    static Image flowerImg = null;

    protected Weather(byte b, short s, short s2, byte b2, byte b3, short s3) {
        this.type = b;
        this.px = s;
        this.py = s2;
        this.distance = s3;
        if (s3 < 0) {
            this.distance = (short) (-s3);
        }
        updateTargetPy();
        this.speedX = b2;
        this.speedY = b3;
    }

    void updateTargetPy() {
        this.targetPy = (short) (this.py + this.distance + (GameCanvas.SCREEN_HALF_HEIGHT >> 2));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    protected boolean logic() {
        short s;
        short s2;
        short s3;
        byte b = this.type;
        if (b == 1) {
            s = (short) (this.px + this.speedX);
            this.px = s;
            s2 = (short) (this.py + this.speedY);
            this.py = s2;
            if (s2 >= this.targetPy) {
                return true;
            }
            int i = s + GameMap.offsetX;
            return this.py + GameMap.offsetY < GameCanvas.SCREEN_HEIGHT ? true : true;
        }
        if (b == 2) {
            int i2 = this.py + GameMap.offsetY;
            int i3 = this.px + GameMap.offsetX;
            if (i2 >= GameCanvas.SCREEN_HEIGHT) {
                return true;
            }
            if (subWeatherType == 5) {
                if (i3 < -10 || (s3 = this.py) >= this.targetPy) {
                    return true;
                }
                short s4 = this.px;
                byte b2 = this.speedX;
                this.px = (short) (s4 - b2);
                byte b3 = this.speedY;
                this.py = (short) (s3 + b3);
                if (b2 < 100) {
                    this.speedX = (byte) (b2 + 2);
                }
                byte b4 = (byte) (b3 - 2);
                this.speedY = b4;
                if (b4 <= 0) {
                    this.speedY = (byte) 1;
                }
            } else {
                if (i3 < -10 || i3 >= GameCanvas.SCREEN_WIDTH + 10) {
                    return true;
                }
                byte b5 = this.rainPointCount;
                if (b5 < 0) {
                    this.px = (short) (this.px - 2);
                    this.py = (short) (this.py + this.speedY);
                }
                if (this.py >= this.targetPy) {
                    byte b6 = subWeatherType != 3 ? (byte) 4 : (byte) 2;
                    byte b7 = (byte) (b5 + 1);
                    this.rainPointCount = b7;
                    if (b7 >= b6) {
                        this.rainPointCount = (byte) -1;
                        updateTargetPy();
                    }
                }
            }
        } else if (b == 6) {
            s = (short) (this.px + this.speedX);
            this.px = s;
            s2 = (short) (this.py + this.speedY);
            this.py = s2;
            if (s2 >= this.targetPy) {
                return true;
            }
            int i4 = s + GameMap.offsetX;
            if (this.py + GameMap.offsetY < GameCanvas.SCREEN_HEIGHT || i4 < 0 || i4 >= GameCanvas.SCREEN_WIDTH) {
                return true;
            }
        }
        return false;
    }

    protected void draw(Graphics graphics) {
        byte b;
        byte b2;
        Image image;
        int i = this.px + GameMap.offsetX;
        int i2 = this.py + GameMap.offsetY;
        byte b3 = this.type;
        if (b3 == 1) {
            if (subWeatherType == 7) {
                graphics.setColor(16580518);
                byte b4 = this.rainPointCount;
                if (b4 == 0) {
                    graphics.setColor(8089087);
                } else if (b4 == 1) {
                    graphics.setColor(16757473);
                } else if (b4 == 2) {
                    graphics.setColor(9305928);
                }
                graphics.fillRect(i, i2, 4, 4);
                return;
            }
            graphics.setColor(16711679);
            graphics.fillRect(i - 1, i2 - 1, 4, 4);
            graphics.fillRect(i, i2 - 2, 2, 6);
            graphics.fillRect(i - 2, i2, 6, 2);
            return;
        }
        int i3 = 0;
        if (b3 != 2) {
            if (b3 == 6 && (image = flowerImg) != null) {
                Utilities.drawGameRegion(graphics, image, 0, this.rainPointCount * 6, image.getWidth(), 6, Utilities.getTranslate((byte) 0), i, i2, 20);
                return;
            }
            return;
        }
        byte b5 = this.rainPointCount;
        graphics.setColor(16777215);
        byte b6 = subWeatherType;
        if (b6 == 5) {
            if ((this.rainPointCount & 1) != 0) {
                graphics.setColor(16776108);
            } else {
                graphics.setColor(15512626);
            }
            graphics.fillRect(i, i2, 2, 2);
            return;
        }
        int i4 = i - 2;
        int i5 = this.speedX + i2;
        if (b5 >= 0) {
            byte[] bArr = RAIN_POINT_ROUND_X;
            if (b5 < bArr.length) {
                b = bArr[b5];
                b2 = RAIN_POINT_ROUND_Y[b5];
            } else {
                b = 18;
                b2 = 18;
            }
            int i6 = i4 - (b >> 1);
            int i7 = i5 - (b2 >> 1);
            if (b6 == 3) {
                graphics.setColor(13589023);
                graphics.fillRect(i - 3, i5 - 2, 3, 3);
                graphics.setColor(16377233);
                graphics.fillRect(i + 1, i5 - 4, 3, 3);
                return;
            }
            if (b6 == 4) {
                graphics.setColor(664401);
                graphics.fillRect(i - 3, i5 - 2, 3, 3);
                graphics.setColor(4814208);
                graphics.fillRect(i + 1, i5 - 4, 3, 3);
                return;
            }
            graphics.drawArc(i6, i7, b, b2, 0, 360);
            return;
        }
        if (b6 != 3) {
            if (b6 == 4) {
                graphics.setColor(1452095);
                graphics.drawLine(i, i2, i4, i5);
                graphics.setColor(3105197);
                graphics.drawLine(i + 1, i2, i - 1, i5);
                return;
            }
            graphics.drawLine(i, i2, i4, i5);
            return;
        }
        int i8 = ((i5 - i2) / 3) + 1;
        while (i3 < 3) {
            int i9 = i - 1;
            int i10 = i2 + i8;
            if (i3 == 0) {
                graphics.setColor(15492622);
            } else if (i3 == 1) {
                graphics.setColor(16427796);
            } else {
                graphics.setColor(16376975);
            }
            graphics.drawLine(i, i2, i9, i10);
            graphics.drawLine(i + 1, i2, i, i10);
            i3++;
            i = i9;
            i2 = i10;
        }
    }

    static void setFlash(byte b, int i) {
        flashType = b;
        flashTime = (byte) i;
    }

    private static void makeWeather() {
        Weather weatherCreateSnow;
        Weather weatherCreateSnow2;
        byte b = WeatherType;
        if (b != 1 && b != 2) {
            if (b != 6) {
                return;
            }
            flashInterval = (short) (flashInterval - 1);
            if (weatherVector.size() >= 15 || flashInterval >= 0) {
                return;
            }
            weatherVector.addElement(createFlower());
            flashInterval = (byte) Tool.rand(3, 8);
            return;
        }
        if (weatherVector.size() < 40) {
            int size = 40 - weatherVector.size();
            for (int i = 0; i < size; i++) {
                byte b2 = snowCreateIndex;
                int i2 = b2 / 4;
                int i3 = b2 % 4;
                if (WeatherType == 2) {
                    weatherCreateSnow = createRain(i2, i3);
                } else {
                    weatherCreateSnow = createSnow(i2, i3);
                }
                weatherVector.addElement(weatherCreateSnow);
                byte b3 = (byte) (snowCreateIndex + 1);
                snowCreateIndex = b3;
                if (b3 >= 16) {
                    snowCreateIndex = (byte) 0;
                }
                if (i2 == 2) {
                    if (WeatherType == 2) {
                        weatherCreateSnow2 = createRain(0, i3);
                    } else {
                        weatherCreateSnow2 = createSnow(0, i3);
                    }
                    Weather[] weatherArr = addWeather;
                    if (weatherArr[i3] == null) {
                        weatherArr[i3] = weatherCreateSnow2;
                    }
                }
            }
        }
    }

    private static Weather createSnow(int i, int i2) {
        int i3 = pieWidth;
        int i4 = i2 * i3;
        int i5 = (pieHeight * i) - 30;
        short sRand = (short) Tool.rand(i4, i3 + i4);
        short sRand2 = (short) Tool.rand(i5, pieHeight + i5);
        Weather weather = new Weather((byte) 1, (short) (sRand - GameMap.offsetX), (short) (sRand2 - GameMap.offsetY), (byte) Tool.rand(-1, 1), (byte) 2, sRand2);
        if (subWeatherType == 7) {
            weather.rainPointCount = (byte) (snowCreateIndex & 3);
        }
        return weather;
    }

    private static Weather createRain(int i, int i2) {
        int i3 = pieWidth;
        int i4 = i2 * i3;
        int i5 = pieHeight * i;
        int i6 = i5 - 30;
        if (subWeatherType == 5) {
            i4 += 30;
        } else {
            i5 = i6;
        }
        short sRand = (short) Tool.rand(i4, i3 + i4);
        short sRand2 = (short) Tool.rand(i5, pieHeight + i5);
        Weather weather = new Weather((byte) 2, (short) (sRand - GameMap.offsetX), (short) (sRand2 - GameMap.offsetY), subWeatherType == 5 ? (byte) 3 : (byte) Tool.rand(10, 15), (byte) 10, sRand2);
        if (subWeatherType == 5) {
            weather.rainPointCount = (byte) 0;
            if ((endTime & 1) == 0) {
                weather.rainPointCount = (byte) 1;
            }
        }
        return weather;
    }

    private static Weather createFlower() {
        short sRand = (short) Tool.rand(0, GameCanvas.SCREEN_WIDTH);
        short sRand2 = (short) Tool.rand(0, GameCanvas.SCREEN_HALF_HEIGHT);
        Weather weather = new Weather((byte) 6, (short) (sRand - GameMap.offsetX), (short) (sRand2 - GameMap.offsetY), (byte) Tool.rand(-1, 1), (byte) 2, sRand2);
        weather.rainPointCount = (byte) Tool.rand(0, 2);
        return weather;
    }

    public static void update(byte b) {
        WeatherType = b;
        weatherVector = null;
        addWeather = null;
        subWeatherType = (byte) 0;
        if (b == 3 || b == 4 || b == 5) {
            subWeatherType = b;
            WeatherType = (byte) 2;
        } else if (b == 7) {
            subWeatherType = b;
            WeatherType = (byte) 1;
        }
        byte b2 = WeatherType;
        if (b2 == 0) {
            flowerImg = null;
            return;
        }
        if (b2 == 6 && flowerImg == null) {
            flowerImg = Utilities.readPNGFile("/common/flow.png");
        }
        startTime = (short) 300;
        endTime = WEATHER_INTERVAL;
        if (WeatherType == 2) {
            endTime = (short) (ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED * 2);
        }
        if (subWeatherType == 7) {
            startTime = (short) 0;
            endTime = (short) 4000;
        }
        int i = GameCanvas.SCREEN_HALF_HEIGHT + (GameCanvas.SCREEN_HALF_HEIGHT / 2) + 30;
        weatherHeight = i;
        pieHeight = i / 4;
        pieWidth = GameCanvas.SCREEN_WIDTH / 4;
    }

    public static void run(Graphics graphics) {
        int i;
        int i2;
        byte b = WeatherType;
        if (b == 0 || b > 7) {
            return;
        }
        short s = (short) (startTime - 1);
        startTime = s;
        if (s > 0) {
            return;
        }
        short s2 = (short) (endTime - 1);
        endTime = s2;
        int i3 = 0;
        if (s2 < 0) {
            Vector vector = weatherVector;
            if (vector != null) {
                vector.removeAllElements();
            }
            addWeather = null;
            WeatherType = (byte) 0;
            return;
        }
        if (weatherVector == null) {
            weatherVector = new Vector();
        }
        if (addWeather == null) {
            addWeather = new Weather[4];
        }
        if (flashType != 0) {
            if (subWeatherType == 3) {
                i = 16445611;
                i2 = 13843202;
            } else {
                i = 16777215;
                i2 = 0;
            }
            if ((flashTime & 1) == 0) {
                graphics.setColor(i2);
            } else {
                graphics.setColor(i);
            }
            graphics.fillRect(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
            byte b2 = (byte) (flashTime - 1);
            flashTime = b2;
            if (b2 <= 0) {
                flashType = (byte) 0;
                return;
            }
            return;
        }
        for (int size = weatherVector.size() - 1; size >= 0; size--) {
            Weather weather = (Weather) weatherVector.elementAt(size);
            boolean zLogic = weather.logic();
            weather.draw(graphics);
            if (zLogic) {
                weatherVector.removeElementAt(size);
            }
        }
        while (true) {
            Weather[] weatherArr = addWeather;
            if (i3 < weatherArr.length) {
                Weather weather2 = weatherArr[i3];
                if (weather2 != null) {
                    boolean zLogic2 = weather2.logic();
                    weather2.draw(graphics);
                    if (zLogic2) {
                        addWeather[i3] = null;
                    }
                }
                i3++;
            } else {
                makeWeather();
                return;
            }
        }
    }
}
