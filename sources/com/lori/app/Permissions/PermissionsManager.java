package com.lori.app.Permissions;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import com.hz.core.Photo;
import com.hz.main.GameText;
import com.lori.app.PipActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class PermissionsManager {
    private static volatile PermissionsManager INSTANCE = null;
    public static final int REQUEST_CAMERA = 2;
    public static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static final String TAG = "GDPermissionsManager";
    private static Context context;
    private static Permission permission;
    private boolean IsDebug = false;

    public static PermissionsManager getInstance() {
        if (INSTANCE == null) {
            synchronized (PermissionsManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new PermissionsManager();
                }
            }
        }
        return INSTANCE;
    }

    public static void init(Context context2) {
        context = context2;
        permission = new Permission();
    }

    private void dLog(String str) {
        if (this.IsDebug) {
            Log.d(TAG, str);
        }
    }

    public boolean isHasPermissions(final String[] strArr, final String str, final int i) {
        boolean zCheckPermissions = checkPermissions(strArr);
        if (zCheckPermissions) {
            return zCheckPermissions;
        }
        boolean zShouldShowRequestPermissionRationale = false;
        for (String str2 : strArr) {
            zShouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale((Activity) context, str2);
            if (zShouldShowRequestPermissionRationale) {
                break;
            }
        }
        if (zShouldShowRequestPermissionRationale) {
            PipActivity.DEFAULT_ACTIVITY.runOnUiThread(new Runnable() { // from class: com.lori.app.Permissions.PermissionsManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$isHasPermissions$0(str);
                }
            });
        } else {
            PipActivity.DEFAULT_ACTIVITY.runOnUiThread(new Runnable() { // from class: com.lori.app.Permissions.PermissionsManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PermissionsManager.lambda$isHasPermissions$1(strArr, i);
                }
            });
        }
        return false;
    }

    static /* synthetic */ void lambda$isHasPermissions$1(String[] strArr, int i) {
        getInstance();
        permission.requestPermissions(context, strArr, i);
    }

    public ArrayList<String> checkPermissionsAndReturn(String[] strArr) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < strArr.length; i++) {
            if (!permission.checkPermissions(context, strArr[i])) {
                arrayList.add(strArr[i]);
            }
        }
        return arrayList;
    }

    public boolean checkPermissions(String[] strArr) {
        for (String str : strArr) {
            if (!permission.checkPermissions(context, str)) {
                return false;
            }
        }
        return true;
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] == -1) {
                    lambda$isHasPermissions$0("Bạn chưa cấp quyền lấy và lưu trữ thông tin từ điện thoại di dộng. Quyền này được sử dụng cho một số tài nguyên và ghi lại thông tin điện thoại di động, nếu không sẽ không thể chơi game bình thường");
                    return;
                }
            }
            return;
        }
        if (i == 2) {
            for (int i3 = 0; i3 < strArr.length; i3++) {
                int i4 = iArr[i3];
                if (i4 == -1) {
                    lambda$isHasPermissions$0("Hiện tại bạn chưa cấp quyền truy cập máy ảnh, quyền này dùng cho chức năng album ảnh của game, nếu không sẽ không thể thực hiện được tính năng này\n");
                    return;
                } else {
                    if (i4 == 0) {
                        Photo.enterCamera((byte) 0);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$isHasPermissions$0(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, 5);
        builder.setTitle("Nhắc nhở");
        builder.setMessage(str);
        builder.setPositiveButton(GameText.STR_ON, new DialogInterface.OnClickListener() { // from class: com.lori.app.Permissions.PermissionsManager.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Permission unused = PermissionsManager.permission;
                Permission.simpleSetting(PermissionsManager.context);
            }
        });
        builder.setNegativeButton("Hủy", new DialogInterface.OnClickListener() { // from class: com.lori.app.Permissions.PermissionsManager.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.lori.app.Permissions.PermissionsManager.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        builder.show().setCanceledOnTouchOutside(false);
    }
}
