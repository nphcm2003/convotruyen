package com.lori.app.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.lori.app.PipActivity;

/* JADX INFO: loaded from: classes2.dex */
public class DialogManager {
    public static void UserNoticeDialog(final Context context) {
        PipActivity.DEFAULT_ACTIVITY.runOnUiThread(new Runnable() { // from class: com.lori.app.dialog.DialogManager.1
            @Override // java.lang.Runnable
            public void run() {
                final CommonDialog commonDialog = new CommonDialog(context);
                commonDialog.setUrl("file:///android_asset/UserNotice.html").setSingle(false).setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.lori.app.dialog.DialogManager.1.1
                    @Override // com.lori.app.dialog.CommonDialog.OnClickBottomListener
                    public void onPositiveClick() {
                        commonDialog.dismiss();
                    }

                    @Override // com.lori.app.dialog.CommonDialog.OnClickBottomListener
                    public void onNegtiveClick() {
                        DialogManager.showDialog(PipActivity.DEFAULT_ACTIVITY);
                    }
                }).show();
            }
        });
    }

    public static void showDialog(Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, 5);
        builder.setTitle("友情提示");
        builder.setMessage("您需要同意本服务协议和隐私政策才能继续游戏，若您不同意，我们将无法为您提供服务。");
        builder.setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.lori.app.dialog.DialogManager.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.lori.app.dialog.DialogManager.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
        builder.show().setCanceledOnTouchOutside(false);
    }
}
