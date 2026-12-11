package com.lori.app.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CommonDialog extends Dialog {
    private View columnLineView;
    private Context context;
    private ImageView imageIv;
    private int imageResId;
    private boolean isSingle;
    private String message;
    private TextView messageTv;
    private String negtive;
    private Button negtiveBn;
    public OnClickBottomListener onClickBottomListener;
    private String positive;
    private Button positiveBn;
    private String title;
    private TextView titleTv;
    private String url;
    private WebView webView;

    public interface OnClickBottomListener {
        void onNegtiveClick();

        void onPositiveClick();
    }

    public CommonDialog(Context context) {
        super(context, ResUtil.getStyleId(context, "CustomDialog"));
        this.imageResId = -1;
        this.isSingle = false;
        this.context = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ResUtil.getLayoutId(this.context, "common_dialog_layout"));
        setCanceledOnTouchOutside(false);
        initView();
        refreshView();
        initEvent();
    }

    private void initEvent() {
        this.positiveBn.setOnClickListener(new View.OnClickListener() { // from class: com.lori.app.dialog.CommonDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonDialog.this.onClickBottomListener != null) {
                    CommonDialog.this.onClickBottomListener.onPositiveClick();
                }
            }
        });
        this.negtiveBn.setOnClickListener(new View.OnClickListener() { // from class: com.lori.app.dialog.CommonDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonDialog.this.onClickBottomListener != null) {
                    CommonDialog.this.onClickBottomListener.onNegtiveClick();
                }
            }
        });
    }

    private void refreshView() {
        if (!TextUtils.isEmpty(this.title)) {
            this.titleTv.setText(this.title);
            this.titleTv.setVisibility(0);
        } else {
            this.titleTv.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.message)) {
            this.messageTv.setText(this.message);
            this.messageTv.setVisibility(0);
        } else {
            this.messageTv.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.url)) {
            this.webView.loadUrl(this.url);
            this.webView.setVisibility(0);
        } else {
            this.webView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.positive)) {
            this.positiveBn.setText(this.positive);
        } else {
            this.positiveBn.setText("同意");
        }
        if (!TextUtils.isEmpty(this.negtive)) {
            this.negtiveBn.setText(this.negtive);
        } else {
            this.negtiveBn.setText("不同意");
        }
        int i = this.imageResId;
        if (i != -1) {
            this.imageIv.setImageResource(i);
            this.imageIv.setVisibility(0);
        } else {
            this.imageIv.setVisibility(8);
        }
        if (this.isSingle) {
            this.columnLineView.setVisibility(8);
            this.negtiveBn.setVisibility(8);
        } else {
            this.negtiveBn.setVisibility(0);
            this.columnLineView.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        refreshView();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !this.webView.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    private void initView() {
        this.negtiveBn = (Button) findViewById(ResUtil.getId(this.context, "negtive"));
        this.positiveBn = (Button) findViewById(ResUtil.getId(this.context, "positive"));
        this.titleTv = (TextView) findViewById(ResUtil.getId(this.context, "title"));
        this.messageTv = (TextView) findViewById(ResUtil.getId(this.context, "message"));
        this.imageIv = (ImageView) findViewById(ResUtil.getId(this.context, "image"));
        this.columnLineView = findViewById(ResUtil.getId(this.context, "column_line"));
        initWebView();
        setDialogWindow();
    }

    public void setDialogWindow() {
        setCancelable(true);
        Window window = getWindow();
        Display defaultDisplay = ((Activity) this.context).getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (ResUtil.isLand(this.context)) {
            attributes.width = (int) (((double) defaultDisplay.getWidth()) * 0.6d);
            attributes.height = (int) (((double) defaultDisplay.getHeight()) * 0.75d);
        } else {
            attributes.width = (int) (((double) defaultDisplay.getWidth()) * 0.85d);
            attributes.height = (int) (((double) defaultDisplay.getHeight()) * 0.5d);
        }
        attributes.dimAmount = 0.6f;
        window.setAttributes(attributes);
        attributes.flags = 2;
    }

    private void initWebView() {
        WebView webView = (WebView) findViewById(ResUtil.getId(this.context, "webView"));
        this.webView = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setCacheMode(2);
        this.webView.getSettings().setSupportZoom(true);
        this.webView.getSettings().setBuiltInZoomControls(false);
        this.webView.getSettings().setUseWideViewPort(true);
        this.webView.setInitialScale(25);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.lori.app.dialog.CommonDialog.3
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                webView2.loadUrl(str);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                super.onPageStarted(webView2, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
            }
        });
    }

    public CommonDialog setOnClickBottomListener(OnClickBottomListener onClickBottomListener) {
        this.onClickBottomListener = onClickBottomListener;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public CommonDialog setMessage(String str) {
        this.message = str;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public CommonDialog setTitle(String str) {
        this.title = str;
        return this;
    }

    public String getPositive() {
        return this.positive;
    }

    public CommonDialog setPositive(String str) {
        this.positive = str;
        return this;
    }

    public String getNegtive() {
        return this.negtive;
    }

    public CommonDialog setNegtive(String str) {
        this.negtive = str;
        return this;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public CommonDialog setImageResId(int i) {
        this.imageResId = i;
        return this;
    }

    public String getUrl() {
        return this.url;
    }

    public CommonDialog setUrl(String str) {
        this.url = str;
        return this;
    }

    public boolean isSingle() {
        return this.isSingle;
    }

    public CommonDialog setSingle(boolean z) {
        this.isSingle = z;
        return this;
    }
}
