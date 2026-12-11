package com.lori.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.lori.android.io.LogOutputStream;
import com.lori.android.lcdui.Toolkit;
import com.lori.app.Permissions.PermissionsManager;
import com.lori.app.dialog.ShowInfoDialog;
import com.lori.common.CMNManager;
import com.lori.common.Tool;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;
import java.util.Vector;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Form;
import javax.microedition.midlet.MIDlet;
import vn.cmn.bokinhvan.R;

/* JADX INFO: loaded from: classes2.dex */
public class PipActivity extends AppCompatActivity implements Toolkit, ActivityCompat.OnRequestPermissionsResultCallback {
    public static PipActivity DEFAULT_ACTIVITY = null;
    private static final String JAD_PROPERTIES = "jad.properties";
    private static final String MIDLET_PROPERTY = "MIDlet-Class";
    private static final String SYSTEM_ERR = "System.err";
    private static final String SYSTEM_OUT = "System.out";
    public static File baseDir;
    public static Activity context;
    public static View defaultView;
    public static int disHeight;
    public static int disWidth;
    public static int displayHeight;
    public static int displayWidth;
    public static boolean isActive;
    public static int maxVolume;
    public static int orientation;
    public AudioManager audioMgr;
    public CMNManager cmnManager;
    public Displayable curDisplay;
    private Thread eventThread;
    private Handler handler;
    private boolean isAppForeground = true;
    private boolean isFirst = true;
    private Object lock = new Object();
    private Menu menu;
    private MIDlet midlet;
    private Bundle scicle;
    boolean screenChanged;
    private static final Font DEFAULT_FONT = Font.getDefaultFont();
    private static String SCREEN_CHANGED = "screenChanged";
    private static String HAS_START = "HasStart";
    public static Handler mHandler = null;
    public static Handler AlixHandler = null;
    public static String[] permissionsREAD = {"android.permission.READ_PHONE_STATE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    public static TextView splash_text = null;
    private static String TAG = "PipActivity";
    private static boolean IsDebug = false;

    private static void DLog(String str) {
        if (IsDebug) {
            Log.d(TAG, str);
        }
    }

    public PipActivity() {
        DEFAULT_ACTIVITY = this;
        this.cmnManager = new CMNManager();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        DLog("onCreate()");
        context = this;
        this.cmnManager.Init(getApplication());
        PermissionsManager.init(context);
        this.scicle = bundle;
        if (bundle != null) {
            DLog("再次创建PipActivity icicle=" + this.scicle.getBoolean(HAS_START));
            if (this.scicle.getBoolean(HAS_START)) {
                DLog(" back form View Pause!!!!!!!!");
                DLog(" 恢复之前PipActivity的数据");
                super.onCreate(this.scicle);
                return;
            }
            this.screenChanged = this.scicle.getBoolean(SCREEN_CHANGED);
            DLog("icicle: screenChanged=" + this.screenChanged);
            if (this.screenChanged) {
                DLog("screenChanged have change!");
                initScreen();
                this.screenChanged = false;
                return;
            }
        }
        super.onCreate(this.scicle);
        Handler handler = new Handler();
        this.handler = handler;
        CMNManager.handler = handler;
        this.cmnManager.CheckUpdate(this);
        this.eventThread = Thread.currentThread();
        baseDir = getBaseContext().getFilesDir();
        System.setErr(new PrintStream(new LogOutputStream(SYSTEM_ERR)));
        System.setOut(new PrintStream(new LogOutputStream(SYSTEM_OUT)));
        getWindow().setFlags(1024, 1024);
        requestWindowFeature(1);
        View viewInflate = getLayoutInflater().inflate(R.layout.splash, (ViewGroup) null, false);
        defaultView = viewInflate;
        setContentView(viewInflate);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        DLog("onRestart()");
        DLog("screenChanged=" + this.screenChanged);
        Bundle bundle = this.scicle;
        if (bundle != null) {
            bundle.putBoolean(HAS_START, false);
            DLog("set has_start = false!!");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        DLog("onResume()");
        if (!this.isAppForeground) {
            this.isAppForeground = true;
        }
        isActive = true;
        Bundle bundle = this.scicle;
        if (bundle != null && bundle.getBoolean(HAS_START)) {
            DLog("Back form View Pause!!!!!!!!!");
            super.onCreate(this.scicle);
        } else if (this.midlet == null && !this.screenChanged) {
            new Thread() { // from class: com.lori.app.PipActivity.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    MIDlet mIDletCreateMIDlet = PipActivity.this.createMIDlet();
                    PipActivity.this.midlet = mIDletCreateMIDlet;
                    if (mIDletCreateMIDlet != null) {
                        try {
                            mIDletCreateMIDlet.doStartApp();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }.start();
            return;
        }
        try {
            this.midlet.doStartApp();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("couldn't start MIDlet");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        DLog("onPause()");
        DLog("screenChanged = " + this.screenChanged);
        try {
            MIDlet mIDlet = this.midlet;
            if (mIDlet != null) {
                mIDlet.doPauseApp();
            }
            super.onPause();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("unable to freeze app", e);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        DLog("onStart()");
        DLog("screenChanged=" + this.screenChanged);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        DLog("onStop()");
        if (!isAppOnForeground()) {
            this.isAppForeground = false;
        }
        DLog("screenChanged=" + this.screenChanged + ",set isActive=false");
        isActive = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        DLog("onDestroy()");
        try {
            MIDlet mIDlet = this.midlet;
            if (mIDlet != null && !this.screenChanged) {
                mIDlet.doDestroyApp(true);
                this.midlet = null;
            }
            super.onDestroy();
            DLog("screenChanged=" + this.screenChanged);
            System.exit(0);
        } catch (Exception e) {
            throw new RuntimeException("unable to destroy", e);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        byte[] byteArray;
        if (i2 == -1 && i == 600) {
            try {
                if (Tool.cameraPhotoFileName != null) {
                    byteArray = Tool.compressImage(DEFAULT_ACTIVITY.getApplicationContext(), Uri.fromFile(new File(Tool.cameraPhotoFileName)));
                } else {
                    Bitmap bitmap = (Bitmap) intent.getExtras().get("data");
                    if (bitmap != null) {
                        System.out.println("onActivityResult: " + bitmap.getWidth() + "," + bitmap.getHeight());
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    } else {
                        byteArray = null;
                    }
                }
                if (Tool.cameraLister != null) {
                    Tool.cameraLister.onPhotoBack(byteArray);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MIDlet createMIDlet() {
        DLog("createMIDlet()");
        initScreen();
        Properties properties = new Properties();
        try {
            properties.load(DEFAULT_ACTIVITY.getClass().getClassLoader().getResourceAsStream("assets/jad.properties"));
            Properties properties2 = System.getProperties();
            Enumeration enumerationKeys = properties.keys();
            while (enumerationKeys.hasMoreElements()) {
                Object objNextElement = enumerationKeys.nextElement();
                properties2.put(objNextElement, properties.get(objNextElement));
            }
            properties2.put("microedition.platform", "Android." + Build.MODEL + "-" + Build.VERSION.RELEASE);
            PrintStream printStream = System.out;
            StringBuilder sb = new StringBuilder("microedition.platform=");
            sb.append(properties2.getProperty("microedition.platform"));
            printStream.println(sb.toString());
            String property = properties.getProperty(MIDLET_PROPERTY);
            ClassLoader classLoader = getClassLoader();
            MIDlet.DEFAULT_ACTIVITY = this;
            MIDlet.DEFAULT_TOOLKIT = this;
            MIDlet.DEFAULT_APPLICATION_PROPERTIES = properties;
            try {
                MIDlet mIDlet = (MIDlet) Class.forName(property, true, classLoader).newInstance();
                Menu menu = this.menu;
                if (menu != null) {
                    mIDlet.setMenu(menu);
                    this.menu = null;
                }
                Log.v("createMIDlet()", "midletClassName=" + property);
                this.isFirst = false;
                return mIDlet;
            } catch (Exception e) {
                throw new RuntimeException("unable to load class " + property, e);
            }
        } catch (Exception e2) {
            throw new RuntimeException("error loading jad.properties", e2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        DLog("onWindowFocusChanged");
        initScreen();
    }

    public static int getContentViewHeight(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().findViewById(android.R.id.content).getDrawingRect(rect);
        return rect.height();
    }

    private void initScreen() {
        Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        orientation = defaultDisplay.getOrientation();
        disWidth = defaultDisplay.getWidth();
        disHeight = defaultDisplay.getHeight();
        int contentViewHeight = getContentViewHeight(DEFAULT_ACTIVITY);
        DLog("应用区高度:" + contentViewHeight);
        if (contentViewHeight > 0) {
            disHeight = contentViewHeight;
        }
        displayWidth = 320;
        displayHeight = 0;
        displayHeight = (disHeight * 320) / disWidth;
    }

    private void list(String str, AssetManager assetManager) throws IOException {
        String[] list = assetManager.list(str);
        Log.v(getClass().getName(), "found " + list.length + " assets for " + str);
        for (int i = 0; i < list.length; i++) {
            String str2 = list[i];
            Log.v(getClass().getName(), "asset " + i + "=" + str2);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str2);
            list(sb.toString(), assetManager);
        }
    }

    public View getDefaultView() {
        return defaultView;
    }

    @Override // com.lori.android.lcdui.Toolkit
    public Handler getHandler() {
        return this.handler;
    }

    public MIDlet getMIDlet() {
        return this.midlet;
    }

    @Override // com.lori.android.lcdui.Toolkit
    public int getResourceId(String str) {
        DLog("getResourceId(): " + str);
        String[] strArrSplit = str.split("\\.");
        Class<?> cls = R.class;
        int i = 0;
        while (i < strArrSplit.length) {
            String str2 = strArrSplit[i];
            Class<?> cls2 = null;
            if (i < strArrSplit.length - 1) {
                for (Class<?> cls3 : cls.getDeclaredClasses()) {
                    if (cls3.getName().endsWith("$" + str2)) {
                        cls2 = cls3;
                        break;
                    }
                }
                if (cls2 == null) {
                    throw new RuntimeException("no class " + str + "(" + str2 + ") in " + cls.getName());
                }
                i++;
                cls = cls2;
            } else {
                try {
                    return cls.getField(str2).getInt(null);
                } catch (Exception unused) {
                    throw new RuntimeException("no field " + str2 + " in " + cls.getName());
                }
            }
        }
        throw new RuntimeException("no resource " + str);
    }

    @Override // com.lori.android.lcdui.Toolkit
    public int getScreenHeight() {
        return defaultView.getHeight();
    }

    @Override // com.lori.android.lcdui.Toolkit
    public int getScreenWidth() {
        return defaultView.getWidth();
    }

    @Override // com.lori.android.lcdui.Toolkit
    public View inflate(int i) {
        return getLayoutInflater().inflate(i, (ViewGroup) null, false);
    }

    @Override // com.lori.android.lcdui.Toolkit
    public void invokeAndWait(final Runnable runnable) {
        if (Thread.currentThread() == this.eventThread) {
            runnable.run();
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: com.lori.app.PipActivity.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (PipActivity.this.lock) {
                    runnable.run();
                    PipActivity.this.lock.notify();
                }
            }
        };
        synchronized (this.lock) {
            this.handler.post(runnable2);
            try {
                this.lock.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        DLog("onConfigurationChanged()");
        if (getResources().getConfiguration().orientation != 1) {
            if (getResources().getConfiguration().orientation == 2) {
                DLog("this is a landscape *************");
            }
        } else {
            DLog("********this is a portrait");
        }
        this.screenChanged = true;
        initScreen();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MIDlet mIDlet = this.midlet;
        if (mIDlet != null) {
            mIDlet.setMenu(menu);
        } else {
            this.menu = menu;
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.midlet == null) {
            finish();
            return true;
        }
        Displayable displayable = this.curDisplay;
        if (displayable instanceof Form) {
            Displayable displayable2 = (Form) displayable;
            Vector commands = displayable2.getCommands();
            for (int i2 = 0; i2 < commands.size(); i2++) {
                String label = ((Command) commands.elementAt(i2)).getLabel();
                if (label.equals("Trở về") || label.equals("Hủy")) {
                    displayable2.getCommandListener().commandAction((Command) commands.elementAt(i2), displayable2);
                    return true;
                }
            }
            return super.onKeyDown(i, keyEvent);
        }
        if (Tool.gameListener != null && Tool.gameListener.isHasUI()) {
            Tool.gameListener.setAndroidBackListener();
            return true;
        }
        CMNManager cMNManager = this.cmnManager;
        if (cMNManager != null) {
            cMNManager.Logout(context);
            return true;
        }
        Alert alert = new Alert("nhắc", "Bạn có chắc bạn muốn thoát khỏi trò chơi？", null, AlertType.INFO);
        alert.setCommandListener(new CommandListener() { // from class: com.lori.app.PipActivity.3
            @Override // javax.microedition.lcdui.CommandListener
            public void commandAction(Command command, Displayable displayable3) {
                if ("xác nhận".equals(command.getLabel())) {
                    PipActivity.this.finish();
                }
            }
        });
        alert.addCommand(new Command("xác nhận", 6, 0));
        alert.addCommand(new Command("hủy bỏ", 2, 0));
        javax.microedition.lcdui.Display.getDisplay(this.midlet).setCurrent(alert);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        DLog("onSaveInstanceState()");
        super.onSaveInstanceState(bundle);
        DLog("screenChanged=" + this.screenChanged);
        bundle.putBoolean(SCREEN_CHANGED, this.screenChanged);
        bundle.putBoolean(HAS_START, true);
    }

    @Override // com.lori.android.lcdui.Toolkit
    public void sendBackKeyDown() {
        invokeAndWait(new Runnable() { // from class: com.lori.app.PipActivity.4
            @Override // java.lang.Runnable
            public void run() {
                PipActivity.this.dispatchKeyEvent(new KeyEvent(0, 4));
            }
        });
    }

    public void setCurrentDisplay(Displayable displayable) {
        this.curDisplay = displayable;
        setContentView(displayable.getView());
    }

    @Override // com.lori.android.lcdui.Toolkit
    public void setDefualTypeface(TextView textView) {
        textView.setTypeface(DEFAULT_FONT.getTypefacePaint().getTypeface());
        textView.setTextSize(15.0f);
    }

    public boolean isAppOnForeground() {
        ActivityManager activityManager = (ActivityManager) getApplicationContext().getSystemService("activity");
        String packageName = getApplicationContext().getPackageName();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static void showUserTerms(final String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        DEFAULT_ACTIVITY.runOnUiThread(new Runnable() { // from class: com.lori.app.PipActivity.5
            @Override // java.lang.Runnable
            public void run() {
                new ShowInfoDialog(PipActivity.DEFAULT_ACTIVITY, str, str2).show();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionsManager.getInstance().onRequestPermissionsResult(i, strArr, iArr);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
