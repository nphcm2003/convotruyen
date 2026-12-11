package com.lori.common;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import com.lori.app.Permissions.PermissionsManager;
import com.lori.app.PipActivity;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;

/* JADX INFO: loaded from: classes2.dex */
public class Tool {
    private static final String DATABASE_NAME = "sjad.db";
    public static final int JIFENG_CHARGE = 801;
    public static final int JIFENG_PAY = 800;
    public static final int PHOTO_MAX_HEIGHT = 240;
    public static final int PHOTO_MAX_WIDTH = 320;
    public static final int QQ_LOGIN_RESULT = 700;
    public static final int QQ_PAY_QB = 701;
    public static final int QQ_PAY_QBCARD = 702;
    public static final int QQ_PAY_SMS = 704;
    public static final int QQ_PAY_SZF = 703;
    public static final int SELECT_PICTURE_FROM_CAMERA = 600;
    public static final int SELECT_PICTURE_FROM_FILE = 605;
    public static final String TAB = "WORLD";
    private static final String TABLE_CPID = "adcpid";
    private static final String TABLE_DESC = "addesc";
    private static final String TABLE_ID = "_id";
    private static final String TABLE_IMG = "imgdata";
    private static final String TABLE_NAME = "table1";
    private static final String TABLE_SCREEN = "adscreen";
    private static final String TABLE_TYPE = "adtype";
    private static final String TABLE_URL = "adurl";
    public static final int UC_LOGIN = 900;
    public static CameraListener cameraLister;
    public static String cameraPhotoFileName;
    public static String cameraPhotoPath;
    public static GameListener gameListener;
    static ConnectivityManager manager;
    private static Bitmap shotBitmap;
    public static String filePath = Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera/";
    private static SQLiteDatabase mSQLiteDatabase = null;
    public static boolean isconnect = true;

    public static void microBlogShare(int i, String str) {
    }

    public static void setGameListener(GameListener gameListener2) {
        gameListener = gameListener2;
    }

    public static boolean enterCamera(CameraListener cameraListener) {
        if (!isHasCameraPermissions()) {
            return false;
        }
        try {
            cameraLister = cameraListener;
            cameraPhotoPath = null;
            cameraPhotoFileName = null;
            PipActivity.DEFAULT_ACTIVITY.startActivityForResult(new Intent("android.media.action.IMAGE_CAPTURE"), SELECT_PICTURE_FROM_CAMERA);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean enterPictureDir() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            PipActivity.DEFAULT_ACTIVITY.startActivityForResult(intent, SELECT_PICTURE_FROM_FILE);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static byte[] compressImage(Context context, Uri uri) {
        try {
            BitmapFactory.Options sizeOpt = getSizeOpt(uri);
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, sizeOpt);
            inputStreamOpenInputStream.close();
            if (bitmapDecodeStream == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray == null) {
                return null;
            }
            System.out.println("compressImage() " + byteArray.length);
            return byteArray;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static BitmapFactory.Options getSizeOpt(Uri uri) throws IOException {
        Context applicationContext = PipActivity.DEFAULT_ACTIVITY.getApplicationContext();
        InputStream inputStreamOpenInputStream = applicationContext.getContentResolver().openInputStream(uri);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = (int) getOptRatio(inputStreamOpenInputStream);
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream2 = applicationContext.getContentResolver().openInputStream(uri);
        BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
        inputStreamOpenInputStream2.close();
        int i = 320;
        int i2 = 240;
        if (options.outHeight > options.outWidth) {
            i2 = 320;
            i = 240;
        }
        while (true) {
            if (options.outWidth <= i && options.outHeight <= i2) {
                options.inJustDecodeBounds = false;
                return options;
            }
            options.inSampleSize++;
            InputStream inputStreamOpenInputStream3 = applicationContext.getContentResolver().openInputStream(uri);
            BitmapFactory.decodeStream(inputStreamOpenInputStream3, null, options);
            inputStreamOpenInputStream3.close();
        }
    }

    public static double getOptRatio(InputStream inputStream) {
        double d;
        double d2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        try {
            inputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        int i3 = 240;
        int i4 = 320;
        if (i2 <= i) {
            i4 = 240;
            i3 = 320;
        }
        System.out.println("compressImage() displayWidth = " + i3 + ", displayHeight=" + i4);
        System.out.println("compressImage() optionWidth = " + i + ", optionHeight=" + i2);
        if (i <= i3 && i2 <= i4) {
            return 0.0d;
        }
        if (i > i2) {
            d = i / i3;
            d2 = i2 / i4;
        } else {
            d = i2 / i3;
            d2 = i / i4;
        }
        return d != d2 ? d : d2;
    }

    public static void drawZoomImage(Graphics graphics, Image image, int i, int i2, boolean z) {
        graphics.drawZoomImage(image, i, i2, z);
    }

    public static Image zoomImage(Image image, int i, int i2, boolean z) {
        Bitmap bitmap;
        if (image == null || (bitmap = image.getBitmap()) == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f = i / width;
        float f2 = i2 / height;
        if (z) {
            if (f > f2) {
                f = f2;
            }
            if (f2 > f) {
                f2 = f;
            }
        }
        matrix.postScale(f, f2);
        return new Image(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
    }

    public static void distoryBitmap(Image image) {
        if (image == null || image.getBitmap() == null || image.getBitmap().isRecycled()) {
            return;
        }
        image.getBitmap().recycle();
    }

    public static boolean isConnectAble() {
        if (manager == null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) PipActivity.DEFAULT_ACTIVITY.getSystemService("connectivity");
            manager = connectivityManager;
            if (connectivityManager == null) {
                return false;
            }
        }
        boolean zIsConnectedOrConnecting = manager.getNetworkInfo(0).isConnectedOrConnecting();
        boolean zIsConnectedOrConnecting2 = manager.getNetworkInfo(1).isConnectedOrConnecting();
        Log.d(TAB, "Tool.isConnectAble() isMobile=" + zIsConnectedOrConnecting + " isWifi=" + zIsConnectedOrConnecting2);
        return zIsConnectedOrConnecting || zIsConnectedOrConnecting2;
    }

    public static void setTextField(TextField textField, String str) {
        if (textField != null) {
            textField.setThreadString(str);
        }
    }

    public static String dotakeScreenShot(Image image, int i, int i2) {
        if (image == null) {
            return "";
        }
        int height = image.getHeight();
        int width = image.getWidth();
        if (height < i2) {
            i2 = height;
        }
        if (width < i) {
            i = width;
        }
        shotBitmap = Bitmap.createBitmap(image.getBitmap(), 0, 0, i, i2);
        final String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US).format(new Date()) + ".jpg";
        PipActivity.DEFAULT_ACTIVITY.getHandler().post(new Runnable() { // from class: com.lori.common.Tool.1
            @Override // java.lang.Runnable
            public void run() {
                Tool.takeScreenShot(str);
            }
        });
        return filePath + str;
    }

    public static void takeScreenShot(String str) {
        try {
            PipActivity pipActivity = PipActivity.DEFAULT_ACTIVITY;
            if (pipActivity == null) {
                return;
            }
            if (Environment.getExternalStorageState().equals("mounted")) {
                if (savePic(shotBitmap, filePath, str)) {
                    Toast.makeText(pipActivity, "chụp màn hình thành công(path:" + filePath + ")", 1).show();
                } else {
                    Toast.makeText(pipActivity, "Chụp màn hình không thành công", 1).show();
                }
            } else {
                Toast.makeText(pipActivity, "Xin gắn thẻ SD trước khi chụp màn hình", 1).show();
            }
            shotBitmap = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean savePic(Bitmap bitmap, String str, String str2) {
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdir();
        }
        if (!file.exists()) {
            file.mkdir();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str + File.separator + str2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008e A[PHI: r2 r6
  0x008e: PHI (r2v1 java.util.Vector) = (r2v3 java.util.Vector), (r2v4 java.util.Vector) binds: [B:28:0x009d, B:20:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r6v2 android.database.sqlite.SQLiteDatabase) = (r6v3 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:28:0x009d, B:20:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    public static Vector doInitAd(int i, int i2) {
        SQLiteDatabase sQLiteDatabase;
        Vector vector = null;
        try {
            try {
                if (PipActivity.DEFAULT_ACTIVITY != null) {
                    PipActivity pipActivity = PipActivity.DEFAULT_ACTIVITY;
                    PipActivity pipActivity2 = PipActivity.DEFAULT_ACTIVITY;
                    SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = pipActivity.openOrCreateDatabase(DATABASE_NAME, 0, null);
                    mSQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                    if (tabbleIsExist(sQLiteDatabaseOpenOrCreateDatabase, TABLE_NAME)) {
                        Vector vector2 = new Vector();
                        try {
                            Cursor cursorRawQuery = mSQLiteDatabase.rawQuery("SELECT * FROM table1 where adtype = 0 and adcpid = " + i + " and adscreen = " + i2, null);
                            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                                do {
                                    byte[] blob = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex(TABLE_IMG));
                                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TABLE_DESC));
                                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TABLE_URL));
                                    int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(TABLE_TYPE));
                                    if (blob.length > 0) {
                                        AndAdvertisement andAdvertisement = new AndAdvertisement();
                                        andAdvertisement.adImgData = blob;
                                        andAdvertisement.adDesc = string;
                                        andAdvertisement.adUrl = string2;
                                        andAdvertisement.adtype = i3;
                                        vector2.addElement(andAdvertisement);
                                    }
                                } while (cursorRawQuery.moveToNext());
                            }
                            vector = vector2;
                        } catch (SQLException unused) {
                            vector = vector2;
                            sQLiteDatabase = mSQLiteDatabase;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                        }
                    }
                }
                sQLiteDatabase = mSQLiteDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
            } catch (SQLException unused2) {
            }
            return vector;
        } catch (Throwable th) {
            SQLiteDatabase sQLiteDatabase2 = mSQLiteDatabase;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.close();
            }
            throw th;
        }
    }

    public static void delDataTable() {
        SQLiteDatabase sQLiteDatabase;
        if (PipActivity.DEFAULT_ACTIVITY != null) {
            PipActivity pipActivity = PipActivity.DEFAULT_ACTIVITY;
            PipActivity pipActivity2 = PipActivity.DEFAULT_ACTIVITY;
            mSQLiteDatabase = pipActivity.openOrCreateDatabase(DATABASE_NAME, 0, null);
        }
        SQLiteDatabase sQLiteDatabase2 = mSQLiteDatabase;
        if (sQLiteDatabase2 != null) {
            try {
                if (tabbleIsExist(sQLiteDatabase2, TABLE_NAME)) {
                    mSQLiteDatabase.execSQL("drop table table1");
                }
                sQLiteDatabase = mSQLiteDatabase;
                if (sQLiteDatabase == null) {
                    return;
                }
            } catch (SQLException unused) {
                sQLiteDatabase = mSQLiteDatabase;
                if (sQLiteDatabase == null) {
                    return;
                }
            } catch (Throwable th) {
                SQLiteDatabase sQLiteDatabase3 = mSQLiteDatabase;
                if (sQLiteDatabase3 != null) {
                    sQLiteDatabase3.close();
                }
                throw th;
            }
            sQLiteDatabase.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0093 A[PHI: r10
  0x0093: PHI (r10v3 android.database.sqlite.SQLiteDatabase) = (r10v2 android.database.sqlite.SQLiteDatabase), (r10v5 android.database.sqlite.SQLiteDatabase) binds: [B:32:0x0091, B:24:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    public static void doSaveDataToTable(Vector vector) {
        SQLiteDatabase sQLiteDatabase;
        delDataTable();
        if (vector == null || vector.size() <= 0) {
            return;
        }
        if (PipActivity.DEFAULT_ACTIVITY != null) {
            PipActivity pipActivity = PipActivity.DEFAULT_ACTIVITY;
            PipActivity pipActivity2 = PipActivity.DEFAULT_ACTIVITY;
            mSQLiteDatabase = pipActivity.openOrCreateDatabase(DATABASE_NAME, 0, null);
        }
        SQLiteDatabase sQLiteDatabase2 = mSQLiteDatabase;
        if (sQLiteDatabase2 != null) {
            try {
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS table1 (_id INTEGER PRIMARY KEY,imgdata BLOB,addesc TEXT,adurl TEXT,adtype INTERGER,adcpid INTERGER,adscreen INTERGER)");
            } catch (SQLException unused) {
            }
            try {
                if (tabbleIsExist(mSQLiteDatabase, TABLE_NAME)) {
                    for (int i = 0; i < vector.size(); i++) {
                        AndAdvertisement andAdvertisement = (AndAdvertisement) vector.elementAt(i);
                        if (andAdvertisement != null) {
                            mSQLiteDatabase.execSQL("INSERT INTO table1(imgdata, addesc ,adurl ,adtype ,adcpid ,adscreen) values(?,?,?,?,?,?)", new Object[]{andAdvertisement.adImgData, andAdvertisement.adDesc, andAdvertisement.adUrl, Integer.valueOf(andAdvertisement.adtype), Integer.valueOf(andAdvertisement.adcpid), Integer.valueOf(andAdvertisement.adscreen)});
                            Log.i("sjad", "CreateTable iiiiiiii ");
                        }
                    }
                }
                sQLiteDatabase = mSQLiteDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
            } catch (SQLException unused2) {
                sQLiteDatabase = mSQLiteDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
            } catch (Throwable th) {
                SQLiteDatabase sQLiteDatabase3 = mSQLiteDatabase;
                if (sQLiteDatabase3 != null) {
                    sQLiteDatabase3.close();
                }
                throw th;
            }
            Log.i("testSeedDB", "CreateSeedTable");
        }
    }

    public static boolean tabbleIsExist(SQLiteDatabase sQLiteDatabase, String str) {
        if (sQLiteDatabase == null || str == null) {
            return false;
        }
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + str.trim() + "' ", null);
            return cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean doNetWorking() {
        if (PipActivity.DEFAULT_ACTIVITY != null) {
            PipActivity.DEFAULT_ACTIVITY.getHandler().post(new Runnable() { // from class: com.lori.common.Tool.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!Tool.isConnect(PipActivity.DEFAULT_ACTIVITY)) {
                        Tool.isconnect = false;
                    } else {
                        Tool.isconnect = true;
                    }
                }
            });
        }
        return isconnect;
    }

    public static boolean doCheckNetWorking() {
        if (PipActivity.DEFAULT_ACTIVITY != null) {
            if (isConnect(PipActivity.DEFAULT_ACTIVITY)) {
                return true;
            }
            new AlertDialog.Builder(PipActivity.DEFAULT_ACTIVITY).setCancelable(false).setTitle("网络错误").setMessage("网络连接失败，请确认网络连接").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.lori.common.Tool.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i == 84) {
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                    }
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                }
            }).show();
        }
        return false;
    }

    public static boolean isConnect(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
        } catch (Exception e) {
            Log.v("error", e.toString());
            System.out.println(e.toString());
            return false;
        }
    }

    public static String getLocalMacAddress() {
        return ((WifiManager) PipActivity.DEFAULT_ACTIVITY.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
    }

    public static String getgetDeviceId() {
        return Settings.System.getString(PipActivity.DEFAULT_ACTIVITY.getContentResolver(), "android_id");
    }

    public static String getPhone() {
        return "";
    }

    public static String getLocalIpAddress() {
        return "";
    }

    public static String GetNetIp() {
        String line;
        int iIndexOf;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://www.ip.cn/").openConnection();
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line + "\n");
                int iIndexOf2 = sb.indexOf("当");
                if (iIndexOf2 >= 0 && (iIndexOf = sb.indexOf("来")) >= 0) {
                    line = sb.substring(iIndexOf2 + 12, iIndexOf - 13);
                    if (line.indexOf(".") >= 0) {
                        break;
                    }
                }
            }
            inputStream.close();
            return line;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String getPhoneModel() {
        return Build.MODEL;
    }

    public static String getPhoneStatus() {
        return Build.MODEL;
    }

    public static String doCheckHasFold(boolean z) {
        if (PipActivity.DEFAULT_ACTIVITY == null) {
            return null;
        }
        String str = PipActivity.DEFAULT_ACTIVITY.getFilesDir().getAbsolutePath() + "/sjolani/";
        File file = new File(str);
        if (z && file.exists()) {
            doDelFoldFiles(file);
        }
        if (!file.exists()) {
            file.mkdirs();
            System.out.println("Tool.doCheckHasFold()() 此文件夹不存在：" + str);
        } else {
            System.out.println("Tool.doCheckHasFold()() 此文件夹存在：" + str);
        }
        return str;
    }

    public static void doDelFoldFiles(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    file.delete();
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    doDelFoldFiles(file2);
                }
                file.delete();
            }
        }
    }

    public static void doSavedataFile(String str, byte[] bArr) {
        if (str == null || str == "") {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static byte[] doGetDataFromFile(String str, String str2) {
        if (str == null || str == "") {
            System.out.println("Tool.doGetDataFromFile() path=null");
            return null;
        }
        if (PipActivity.DEFAULT_ACTIVITY == null) {
            System.out.println("Tool.doGetDataFromFile() PipActivity.DEFAULT_ACTIVITY == null");
            return null;
        }
        try {
            File file = new File(str, str2);
            if (!file.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                        return byteArray;
                    }
                } catch (IOException e) {
                    System.out.println("Tool.doGetDataFromFile() 读取数据出错：" + e);
                    e.printStackTrace();
                }
            }
        } catch (FileNotFoundException e2) {
            System.out.println("Tool.doGetDataFromFile() 读取文件流出错：" + e2);
            e2.printStackTrace();
        }
        return null;
    }

    public static boolean isHasStoragePermissions() {
        return PermissionsManager.getInstance().isHasPermissions(new String[]{"android.permission.READ_PHONE_STATE"}, "Bạn chưa cấp quyền lấy và lưu trữ thông tin từ điện thoại di dộng. Quyền này được sử dụng cho một số tài nguyên và ghi lại thông tin điện thoại di động, nếu không sẽ không thể chơi game bình thường", 1);
    }

    public static boolean isHasCameraPermissions() {
        return PermissionsManager.getInstance().isHasPermissions(new String[]{"android.permission.CAMERA"}, "Hiện tại bạn chưa cấp quyền truy cập máy ảnh, quyền này dùng cho chức năng album ảnh của game, nếu không sẽ không thể thực hiện được tính năng này\n", 2);
    }
}
