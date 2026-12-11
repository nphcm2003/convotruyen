package com.lori.app.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class ShowInfoDialog extends Dialog implements View.OnClickListener {
    private Button bun_close;
    private Context context;
    private String title;
    private TextView tv_title;
    private String url;
    private WebView webView;

    public ShowInfoDialog(Context context, String str, String str2) {
        super(context, ResUtil.getStyleId(context, "MyDialogTheme"));
        this.context = context;
        this.url = str;
        this.title = str2;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ResUtil.getLayoutId(this.context, "dialog_view"));
        initView();
        setDialogWindow();
    }

    public void initView() {
        TextView textView = (TextView) findViewById(ResUtil.getId(this.context, "tv_title"));
        this.tv_title = textView;
        textView.setText(this.title);
        Button button = (Button) findViewById(ResUtil.getId(this.context, "bun_close"));
        this.bun_close = button;
        button.setOnClickListener(this);
        initWebView();
        this.webView.loadUrl(this.url);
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
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.lori.app.dialog.ShowInfoDialog.1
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

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !this.webView.canGoBack()) {
            Log.d("LGQ", "退出H5界面");
            return super.onKeyDown(i, keyEvent);
        }
        this.webView.goBack();
        Log.d("LGQ", "返回上个页面");
        return true;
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
            attributes.height = (int) (((double) defaultDisplay.getHeight()) * 0.7d);
        }
        attributes.dimAmount = 0.6f;
        window.setAttributes(attributes);
        attributes.flags = 2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ResUtil.getId(this.context, "bun_close")) {
            dismiss();
        }
    }
}
