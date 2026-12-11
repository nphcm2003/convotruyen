package online.cmn.sdk.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Patterns;
import android.util.TypedValue;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareConstants;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.hz.main.GameText2;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Currency;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import org.apache.http.cookie.ClientCookie;
import org.koin.core.context.GlobalContext;

/* JADX INFO: compiled from: AppFuncSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001aI\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\fH\u0086\bø\u0001\u0000\u001aI\u0010\r\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\fH\u0086\bø\u0001\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u000fH\u0007\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012\u001a\n\u0010\u0013\u001a\u00020\u0011*\u00020\u0012\u001a\u0012\u0010\u0014\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0007\u001a\u0014\u0010\u0016\u001a\u00020\u0004*\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u0011\u001a\u0014\u0010\u0018\u001a\u00020\u0004*\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u0004\u001a=\u0010\u001f\u001a\u0004\u0018\u0001H \"\u0004\b\u0000\u0010 \"\u0004\b\u0001\u0010!2\b\u0010\"\u001a\u0004\u0018\u0001H!2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H!\u0012\u0004\u0012\u0002H 0\nH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010$\u001a7\u0010%\u001a\u0004\u0018\u0001H \"\u0004\b\u0000\u0010 \"\u0004\b\u0001\u0010!2\b\u0010\"\u001a\u0004\u0018\u0001H!2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H 0&H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010'\u001aI\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 \"\u0004\b\u0001\u0010!2\b\u0010\"\u001a\u0004\u0018\u0001H!2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u0002H!\u0012\u0004\u0012\u0002H 0\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H 0&H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010*\u001aI\u0010+\u001a\u0002H \"\u0004\b\u0000\u0010 \"\b\b\u0001\u0010!*\u00020,*\u0004\u0018\u0001H!2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u0002H!\u0012\u0004\u0012\u0002H 0\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H 0&H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010*\u001a\u001c\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00072\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000701\u001a\u000e\u00102\u001a\u00020.2\u0006\u00103\u001a\u00020\u0007\u001a\n\u00104\u001a\u00020.*\u00020\u0007\u001a\u0016\u00105\u001a\u0002062\u0006\u0010/\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0007\u001a\u0006\u00108\u001a\u00020\u0007\u001a\"\u00109\u001a\u00020\u0001*\u00020\u00122\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0007\u001a\u0018\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u0007H\u0002\u001a\f\u0010@\u001a\u00020\u0007*\u0004\u0018\u00010\u0007\u001a\u0012\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010\u0007\u001a\u0012\u0010D\u001a\u00020E*\u00020\u000f2\u0006\u0010F\u001a\u00020E\u001a\u0012\u0010G\u001a\u00020E*\u00020\u000f2\u0006\u0010H\u001a\u00020E\u001a\f\u0010I\u001a\u00020\u0007*\u00020\u000fH\u0007\u001a\u0012\u0010J\u001a\u00020\u0001*\u00020\u001a2\u0006\u0010K\u001a\u00020\u0007\u001a\u001c\u0010L\u001a\u00020\u0001*\u00020\u001a2\u0006\u0010M\u001a\u00020\u00072\b\b\u0002\u0010N\u001a\u00020\u0004\u001a\u001c\u0010L\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010M\u001a\u00020\u00072\b\b\u0002\u0010N\u001a\u00020\u0004\u001a$\u0010O\u001a\u00020\b*\u00020\u000f2\u0006\u0010P\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0004\u001a\u0012\u0010R\u001a\u00020\u0001*\u00020\u00122\u0006\u0010S\u001a\u00020\u0007\u001a\u0012\u0010R\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010S\u001a\u00020\u0007\u001a\n\u0010T\u001a\u00020\u0007*\u00020\u0007\u001aA\u0010U\u001a\u0004\u0018\u0001H \"\b\b\u0000\u0010V*\u00020,\"\u0004\b\u0001\u0010 2\b\u0010W\u001a\u0004\u0018\u0001HV2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u0002HV\u0012\u0004\u0012\u0002H 0\nH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010$\u001a\n\u0010Y\u001a\u00020Z*\u00020\u0012\u001a\f\u0010[\u001a\u00020\u0001*\u0004\u0018\u00010\u0012\u001a\u000e\u0010\\\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u000f\u001a\f\u0010^\u001a\u00020\u0001*\u0004\u0018\u00010\u0012\u001a\u0006\u0010_\u001a\u00020\u0007\u001aD\u0010`\u001a\u00020\u0001*\u00020\u00122\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00072\b\b\u0002\u0010d\u001a\u00020\u00072\b\b\u0002\u0010e\u001a\u00020\u00042\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00010&\u001a\u0012\u0010f\u001a\u00020E*\u00020E2\u0006\u0010]\u001a\u00020\u000f\u001a\u001a\u0010g\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020k\u001a\n\u0010l\u001a\u00020\u0004*\u00020\u000f\u001a\u000e\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u0007\u001a\u0012\u0010o\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010p\u001a\u00020\u0007\u001a\u0012\u0010q\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010r\u001a\u00020\u0007\u001a\n\u0010s\u001a\u00020\u0004*\u00020\u0007\u001a\n\u0010t\u001a\u00020\u0004*\u00020\u0007\u001a \u0010u\u001a\u00020\u00012\u0006\u0010v\u001a\u00020\b2\u0006\u0010w\u001a\u00020\u00112\b\b\u0002\u0010x\u001a\u00020\u0007\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020y2\u0006\u0010z\u001a\u00020\u0007\u001a\u0012\u0010{\u001a\u00020\u0001*\u00020\u00122\u0006\u0010|\u001a\u00020\u0007\u001a\u0012\u0010}\u001a\u00020\u0001*\u00020\u00122\u0006\u0010|\u001a\u00020\u0007\u001a\u0012\u0010}\u001a\u00020\u0001*\u00020\u001a2\u0006\u0010|\u001a\u00020\u0007\u001a\u0019\u0010~\u001a\u0004\u0018\u00010\u007f2\u0006\u0010]\u001a\u00020\u000f2\u0007\u0010\u0080\u0001\u001a\u00020\u0007\u001a\u0016\u0010\u0081\u0001\u001a\u00020\u0007*\u00020\u00072\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u0007\u001a\u0010\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0006\u0010W\u001a\u00020\u0007\u001a\u0007\u0010\u0085\u0001\u001a\u00020\u0004\u001a\u000b\u0010\u0086\u0001\u001a\u00020\u0001*\u00020\u000f\u001a\u0018\u0010\u0087\u0001\u001a\u00020\u00042\u0007\u0010\u0088\u0001\u001a\u00020\u00072\u0006\u0010|\u001a\u00020\u0007\u001a\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u008b\u0001"}, d2 = {"loadFragment", "", "Landroidx/appcompat/app/AppCompatActivity;", "isAddToBackStack", "", "transitionPairs", "", "", "Landroid/view/View;", "transaction", "Lkotlin/Function1;", "Landroidx/fragment/app/FragmentTransaction;", "Lkotlin/ExtensionFunctionType;", "loadFragmentAnim", "getHashKey", "Landroid/content/Context;", "getDeviceWidth", "", "Landroid/app/Activity;", "getDeviceHeight", "removeFragmentByTag", ViewHierarchyConstants.TAG_KEY, "removeFragmentByID", "containerID", "removeFragment", "fragment", "Landroidx/fragment/app/Fragment;", "inflate", "Landroid/view/ViewGroup;", "layoutId", "attachToRoot", "ifIsNotNull", "R", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "block", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ifIsNull", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNotNull", "isNull", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "checkNotNull", "", "convertRequestBodyImages", "Lokhttp3/RequestBody;", "partName", "images", "", "convertRequestBody", "value", "convertToRequestBody", "convertRequestBodyImage", "Lokhttp3/MultipartBody$Part;", ClientCookie.PATH_ATTR, "getTimeStamp", "openMaps", "lat", "lng", "name", "appInstalledOrNot", "activity", ShareConstants.MEDIA_URI, "checkNull", "stringToHtml", "Landroid/text/Spanned;", "string", "dpFromPx", "", "dp", "convertPixelsToDp", "px", "getMyDeviceId", "wellComeUser", "userName", "toast", "message", "isLong", "inflateView", "layout", "parent", "setClipBoard", "text", "hidePassWord", "ifNotNull", ExifInterface.GPS_DIRECTION_TRUE, "input", "callback", "showLoadingDialog", "Landroid/app/Dialog;", "handleSizeContent", "isTablet", "context", "handleSizeContentTabEvent", "getLocalIpAddress", "showPopupMessage", "handler", "Landroid/os/Handler;", "title", "textButton", "isAutoClose", "dpToPx", "handleHideShowPassword", "textLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "textInput", "Lcom/google/android/material/textfield/TextInputEditText;", "isNotificationPermissionGranted", "logMsg", NotificationCompat.CATEGORY_MESSAGE, "makeCallPhone", "phone", "sendMail", "mail", "isPhoneNumber", "isEmail", "countdownUnLockView", ViewHierarchyConstants.VIEW_KEY, "second", "stringAfterUnlock", "Landroid/webkit/WebView;", "str", "deepLink", "url", "navigateToUrl", "getAppIcon", "Landroid/graphics/drawable/Drawable;", "packageName", "formatMoney", "prefix", "removeNonNumeric", "", "isKoinStarted", "checkKoin", "filterParamsAPI", "appKey", "getJsonParser", "Lkotlinx/serialization/json/Json;", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AppFuncSDKKt {
    public static /* synthetic */ void loadFragment$default(AppCompatActivity appCompatActivity, boolean z, Map transitionPairs, Function1 transaction, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            transitionPairs = MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(transitionPairs, "transitionPairs");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_up, R.anim.slide_down, R.anim.slide_up, R.anim.slide_down);
        transaction.invoke(fragmentTransactionBeginTransaction);
        for (Map.Entry entry : transitionPairs.entrySet()) {
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ViewCompat.setTransitionName(view, str);
            fragmentTransactionBeginTransaction.addSharedElement(view, str);
        }
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public static final void loadFragment(AppCompatActivity appCompatActivity, boolean z, Map<String, ? extends View> transitionPairs, Function1<? super FragmentTransaction, Unit> transaction) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(transitionPairs, "transitionPairs");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_up, R.anim.slide_down, R.anim.slide_up, R.anim.slide_down);
        transaction.invoke(fragmentTransactionBeginTransaction);
        for (Map.Entry<String, ? extends View> entry : transitionPairs.entrySet()) {
            String key = entry.getKey();
            View value = entry.getValue();
            ViewCompat.setTransitionName(value, key);
            fragmentTransactionBeginTransaction.addSharedElement(value, key);
        }
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public static /* synthetic */ void loadFragmentAnim$default(AppCompatActivity appCompatActivity, boolean z, Map transitionPairs, Function1 transaction, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            transitionPairs = MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(transitionPairs, "transitionPairs");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.open_screen_anim, R.anim.close_screen_anim, R.anim.open_screen_anim, R.anim.close_screen_anim);
        transaction.invoke(fragmentTransactionBeginTransaction);
        for (Map.Entry entry : transitionPairs.entrySet()) {
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ViewCompat.setTransitionName(view, str);
            fragmentTransactionBeginTransaction.addSharedElement(view, str);
        }
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public static final void loadFragmentAnim(AppCompatActivity appCompatActivity, boolean z, Map<String, ? extends View> transitionPairs, Function1<? super FragmentTransaction, Unit> transaction) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(transitionPairs, "transitionPairs");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.open_screen_anim, R.anim.close_screen_anim, R.anim.open_screen_anim, R.anim.close_screen_anim);
        transaction.invoke(fragmentTransactionBeginTransaction);
        for (Map.Entry<String, ? extends View> entry : transitionPairs.entrySet()) {
            String key = entry.getKey();
            View value = entry.getValue();
            ViewCompat.setTransitionName(value, key);
            fragmentTransactionBeginTransaction.addSharedElement(value, key);
        }
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public static final void getHashKey(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
                Signature[] signatureArr = packageInfo.signatures;
                Intrinsics.checkNotNull(signatureArr);
                for (Signature signature : signatureArr) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                    Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
                    messageDigest.update(signature.toByteArray());
                    byte[] bArrEncode = Base64.encode(messageDigest.digest(), 0);
                    Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
                    Log.d("KeyHash:", new String(bArrEncode, Charsets.UTF_8));
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("name not found", e.toString());
        } catch (NoSuchAlgorithmException e2) {
            Log.e("no such an algorithm", e2.toString());
        } catch (Exception e3) {
            Log.e("exception", e3.toString());
        }
    }

    public static final int getDeviceWidth(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = activity.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics);
            }
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    public static final int getDeviceHeight(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static final boolean removeFragmentByTag(AppCompatActivity appCompatActivity, String tag) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return removeFragment(appCompatActivity, appCompatActivity.getSupportFragmentManager().findFragmentByTag(tag));
    }

    public static final boolean removeFragmentByID(AppCompatActivity appCompatActivity, int i) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        return removeFragment(appCompatActivity, appCompatActivity.getSupportFragmentManager().findFragmentById(i));
    }

    public static final boolean removeFragment(AppCompatActivity appCompatActivity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        if (fragment == null) {
            return false;
        }
        appCompatActivity.getSupportFragmentManager().beginTransaction().remove(fragment).commit();
        return true;
    }

    public static /* synthetic */ View inflate$default(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return inflate(viewGroup, i, z);
    }

    public static final View inflate(ViewGroup viewGroup, int i, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final <R, A> R ifIsNotNull(A a, Function1<? super A, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (a != null) {
            return block.invoke(a);
        }
        return null;
    }

    public static final <R, A> R ifIsNull(A a, Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (a == null) {
            return block.invoke();
        }
        return null;
    }

    public static final <R, A> R ifIsNotNull(A a, Function1<? super A, ? extends R> isNotNull, Function0<? extends R> isNull) {
        Intrinsics.checkNotNullParameter(isNotNull, "isNotNull");
        Intrinsics.checkNotNullParameter(isNull, "isNull");
        if (a != null) {
            return isNotNull.invoke(a);
        }
        return isNull.invoke();
    }

    public static final <R, A> R checkNotNull(A a, Function1<? super A, ? extends R> isNotNull, Function0<? extends R> isNull) {
        Intrinsics.checkNotNullParameter(isNotNull, "isNotNull");
        Intrinsics.checkNotNullParameter(isNull, "isNull");
        if (a != null) {
            return isNotNull.invoke(a);
        }
        return isNull.invoke();
    }

    public static final RequestBody convertRequestBodyImages(String partName, List<String> images) {
        Intrinsics.checkNotNullParameter(partName, "partName");
        Intrinsics.checkNotNullParameter(images, "images");
        MultipartBody.Builder builder = new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0);
        builder.setType(MultipartBody.FORM);
        int size = images.size();
        for (int i = 0; i < size; i++) {
            File file = new File(images.get(i));
            builder.addFormDataPart(partName, file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse("image/*")));
        }
        return builder.build();
    }

    public static final RequestBody convertRequestBody(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return RequestBody.INSTANCE.create(value, MediaType.INSTANCE.parse("text/plain"));
    }

    public static final RequestBody convertToRequestBody(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return RequestBody.INSTANCE.create(str, MediaType.INSTANCE.parse("text/plain"));
    }

    public static final MultipartBody.Part convertRequestBodyImage(String partName, String path) {
        Intrinsics.checkNotNullParameter(partName, "partName");
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        return MultipartBody.Part.INSTANCE.createFormData(partName, file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse("multipart/form-data")));
    }

    public static final String getTimeStamp() {
        return String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
    }

    public static final void openMaps(Activity activity, String lat, String lng, String name) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(lat, "lat");
        Intrinsics.checkNotNullParameter(lng, "lng");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:<" + lat + ">,<" + lng + ">?q=<" + lat + ">,<" + lng + ">(" + name + ")"));
            intent.setPackage("com.google.android.apps.maps");
            if (intent.resolveActivity(((Activity) Objects.requireNonNull(activity)).getPackageManager()) != null) {
                activity.startActivity(intent);
            }
        } catch (Exception unused) {
        }
    }

    private static final boolean appInstalledOrNot(Activity activity, String str) {
        try {
            activity.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static final String checkNull(String str) {
        String str2 = str;
        return (str2 == null || str2.length() == 0) ? "" : str;
    }

    public static final Spanned stringToHtml(String str) {
        return Html.fromHtml(str);
    }

    public static final float dpFromPx(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return f * (context.getResources().getDisplayMetrics().densityDpi / 160);
    }

    public static final float convertPixelsToDp(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return f / (context.getResources().getDisplayMetrics().densityDpi / 160);
    }

    public static final String getMyDeviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final void wellComeUser(Fragment fragment, String userName) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(userName, "userName");
        try {
            toast$default(fragment, fragment.getString(R.string.well_come) + " " + userName, false, 2, (Object) null);
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void toast$default(Fragment fragment, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        toast(fragment, str, z);
    }

    public static final void toast(Fragment fragment, String message, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Toast.makeText(fragment.getActivity(), message, z ? 1 : 0).show();
    }

    public static /* synthetic */ void toast$default(Context context, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        toast(context, str, z);
    }

    public static final void toast(Context context, String message, boolean z) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Toast.makeText(context, message, z ? 1 : 0).show();
    }

    public static /* synthetic */ View inflateView$default(Context context, int i, ViewGroup viewGroup, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return inflateView(context, i, viewGroup, z);
    }

    public static final View inflateView(Context context, int i, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(i, parent, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final void setClipBoard(Activity activity, String text) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Object systemService = activity.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipData clipDataNewPlainText = ClipData.newPlainText("Copied Text", text);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
            toast$default((Context) activity, "Copied Text", false, 2, (Object) null);
        } catch (Exception unused) {
        }
    }

    public static final void setClipBoard(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipData clipDataNewPlainText = ClipData.newPlainText("Copied Text", text);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
            toast$default(context, "Copied Text", false, 2, (Object) null);
        } catch (Exception unused) {
        }
    }

    public static final String hidePassWord(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[a-z 0-9]").replace(new Regex("[^a-zA-Z0-9]").replace(str, "*"), "*");
    }

    public static final <T, R> R ifNotNull(T t, Function1<? super T, ? extends R> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (t != null) {
            return callback.invoke(t);
        }
        return null;
    }

    public static final Dialog showLoadingDialog(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Dialog dialog = new Dialog(activity);
        dialog.show();
        if (dialog.getWindow() != null) {
            Window window = dialog.getWindow();
            Intrinsics.checkNotNull(window);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        dialog.setContentView(R.layout.progress_dialog_sdk);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }

    public static final void handleSizeContent(Activity activity) {
        WindowManager.LayoutParams attributes;
        if (activity != null) {
            if ((activity != null ? activity.getWindow() : null) != null) {
                if (activity.getResources().getConfiguration().orientation == 2) {
                    int deviceWidth = getDeviceWidth(activity);
                    Activity activity2 = activity;
                    int iDpFromPx = (int) dpFromPx(activity2, 20.0f);
                    int i = (deviceWidth * 10) / 100;
                    InsetDrawable insetDrawable = new InsetDrawable((Drawable) new ColorDrawable(0), iDpFromPx, iDpFromPx, iDpFromPx, iDpFromPx);
                    Window window = activity.getWindow();
                    Intrinsics.checkNotNull(window);
                    window.setBackgroundDrawable(insetDrawable);
                    if (isTablet(activity2)) {
                        int iDpFromPx2 = (int) dpFromPx(activity2, 400.0f);
                        Window window2 = activity.getWindow();
                        attributes = window2 != null ? window2.getAttributes() : null;
                        if (attributes != null) {
                            attributes.width = iDpFromPx2;
                        }
                        if (attributes != null) {
                            attributes.height = iDpFromPx2;
                        }
                        if (attributes != null) {
                            attributes.gravity = 17;
                        }
                        Window window3 = activity.getWindow();
                        if (window3 != null) {
                            window3.setAttributes(attributes);
                            return;
                        }
                        return;
                    }
                    Window window4 = activity.getWindow();
                    attributes = window4 != null ? window4.getAttributes() : null;
                    if (attributes != null) {
                        attributes.width = getDeviceHeight(activity);
                    }
                    if (attributes != null) {
                        attributes.height = getDeviceHeight(activity);
                    }
                    if (attributes != null) {
                        attributes.gravity = 17;
                    }
                    Window window5 = activity.getWindow();
                    if (window5 != null) {
                        window5.setAttributes(attributes);
                        return;
                    }
                    return;
                }
                Activity activity3 = activity;
                int iDpFromPx3 = (int) dpFromPx(activity3, 20.0f);
                InsetDrawable insetDrawable2 = new InsetDrawable((Drawable) new ColorDrawable(0), iDpFromPx3, iDpFromPx3, iDpFromPx3, iDpFromPx3);
                Window window6 = activity.getWindow();
                Intrinsics.checkNotNull(window6);
                window6.setBackgroundDrawable(insetDrawable2);
                if (isTablet(activity3)) {
                    int iDpFromPx4 = (int) dpFromPx(activity3, 400.0f);
                    Window window7 = activity.getWindow();
                    attributes = window7 != null ? window7.getAttributes() : null;
                    if (attributes != null) {
                        attributes.width = iDpFromPx4;
                    }
                    if (attributes != null) {
                        attributes.height = iDpFromPx4;
                    }
                    if (attributes != null) {
                        attributes.gravity = 17;
                    }
                    Window window8 = activity.getWindow();
                    if (window8 != null) {
                        window8.setAttributes(attributes);
                        return;
                    }
                    return;
                }
                Window window9 = activity.getWindow();
                attributes = window9 != null ? window9.getAttributes() : null;
                if (attributes != null) {
                    attributes.width = getDeviceWidth(activity);
                }
                if (attributes != null) {
                    attributes.height = getDeviceWidth(activity);
                }
                if (attributes != null) {
                    attributes.gravity = 17;
                }
                Window window10 = activity.getWindow();
                if (window10 != null) {
                    window10.setAttributes(attributes);
                }
            }
        }
    }

    public static final boolean isTablet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static final void handleSizeContentTabEvent(Activity activity) {
        WindowManager.LayoutParams attributes;
        if (activity != null) {
            if ((activity != null ? activity.getWindow() : null) != null) {
                if (activity.getResources().getConfiguration().orientation == 2) {
                    InsetDrawable insetDrawable = new InsetDrawable((Drawable) new ColorDrawable(0), 0, 0, 0, 0);
                    Window window = activity.getWindow();
                    Intrinsics.checkNotNull(window);
                    window.setBackgroundDrawable(insetDrawable);
                    if (activity.getResources().getBoolean(R.bool.isTablet)) {
                        int iDpFromPx = (int) dpFromPx(activity, 600.0f);
                        Window window2 = activity.getWindow();
                        attributes = window2 != null ? window2.getAttributes() : null;
                        if (attributes != null) {
                            attributes.width = -1;
                        }
                        if (attributes != null) {
                            attributes.height = iDpFromPx;
                        }
                        if (attributes != null) {
                            attributes.gravity = 17;
                        }
                        Window window3 = activity.getWindow();
                        if (window3 != null) {
                            window3.setAttributes(attributes);
                            return;
                        }
                        return;
                    }
                    Window window4 = activity.getWindow();
                    attributes = window4 != null ? window4.getAttributes() : null;
                    if (attributes != null) {
                        attributes.width = -1;
                    }
                    if (attributes != null) {
                        attributes.height = -1;
                    }
                    if (attributes != null) {
                        attributes.gravity = 17;
                    }
                    Window window5 = activity.getWindow();
                    if (window5 != null) {
                        window5.setAttributes(attributes);
                        return;
                    }
                    return;
                }
                if (activity.getResources().getBoolean(R.bool.isTablet)) {
                    int iDpFromPx2 = (int) dpFromPx(activity, 16.0f);
                    InsetDrawable insetDrawable2 = new InsetDrawable((Drawable) new ColorDrawable(0), iDpFromPx2, iDpFromPx2, iDpFromPx2, iDpFromPx2);
                    Window window6 = activity.getWindow();
                    Intrinsics.checkNotNull(window6);
                    window6.setBackgroundDrawable(insetDrawable2);
                } else {
                    InsetDrawable insetDrawable3 = new InsetDrawable((Drawable) new ColorDrawable(0), 0, 0, 0, 0);
                    Window window7 = activity.getWindow();
                    Intrinsics.checkNotNull(window7);
                    window7.setBackgroundDrawable(insetDrawable3);
                }
                Window window8 = activity.getWindow();
                attributes = window8 != null ? window8.getAttributes() : null;
                if (attributes != null) {
                    attributes.width = -1;
                }
                if (attributes != null) {
                    attributes.height = -1;
                }
                if (attributes != null) {
                    attributes.gravity = 17;
                }
                Window window9 = activity.getWindow();
                if (window9 != null) {
                    window9.setAttributes(attributes);
                }
            }
        }
    }

    public static final String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                Intrinsics.checkNotNullExpressionValue(networkInterfaceNextElement, "nextElement(...)");
                Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    Intrinsics.checkNotNullExpressionValue(inetAddressNextElement, "nextElement(...)");
                    InetAddress inetAddress = inetAddressNextElement;
                    if (!inetAddress.isLoopbackAddress()) {
                        return inetAddress.getHostAddress().toString();
                    }
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static /* synthetic */ void showPopupMessage$default(Activity activity, Handler handler, String str, String str2, String str3, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = GameText2.STR_SURE;
        }
        String str4 = str3;
        if ((i & 16) != 0) {
            z = true;
        }
        showPopupMessage(activity, handler, str, str2, str4, z, function0);
    }

    public static final void showPopupMessage(Activity activity, final Handler handler, String title, String message, final String textButton, boolean z, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(textButton, "textButton");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 3;
            final AppMessage.ShowMessage showMessageBuildNotShow = new AppMessage.ShowMessage.Builder(activity, null, null, null, null, 30, null).setTitle(title).setMessage(message).setTextConfirm(textButton + " (" + intRef.element + ")").setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.utils.AppFuncSDKKt$showPopupMessage$dialog$1
                @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                public /* bridge */ void onClickCancel() {
                    AppMessage.EventMessage.CC.$default$onClickCancel(this);
                }

                @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                public void onClickConfirm() {
                    AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                    handler.removeCallbacksAndMessages(null);
                    callback.invoke();
                }
            }).buildNotShow();
            handler.removeCallbacksAndMessages(null);
            Runnable runnable = new Runnable() { // from class: online.cmn.sdk.utils.AppFuncSDKKt$showPopupMessage$runnable$1
                @Override // java.lang.Runnable
                public void run() {
                    intRef.element--;
                    if (intRef.element == 0) {
                        handler.removeCallbacksAndMessages(null);
                        callback.invoke();
                        showMessageBuildNotShow.closeDialog();
                        return;
                    }
                    showMessageBuildNotShow.setTextConfirm(textButton + " (" + intRef.element + ")");
                    handler.postDelayed(this, 1000L);
                }
            };
            showMessageBuildNotShow.show();
            handler.postDelayed(runnable, 1000L);
            return;
        }
        new AppMessage.ShowMessage.Builder(activity, null, null, null, null, 30, null).setTitle(title).setMessage(message).setTextConfirm(textButton).setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.utils.AppFuncSDKKt.showPopupMessage.1
            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public /* bridge */ void onClickCancel() {
                AppMessage.EventMessage.CC.$default$onClickCancel(this);
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickConfirm() {
                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                handler.removeCallbacksAndMessages(null);
                callback.invoke();
            }
        }).build();
    }

    public static final float dpToPx(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static final void handleHideShowPassword(Context context, TextInputLayout textLayout, final TextInputEditText textInput) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(textLayout, "textLayout");
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        textLayout.setEndIconOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.utils.AppFuncSDKKt$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppFuncSDKKt.handleHideShowPassword$lambda$0(booleanRef, textInput, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleHideShowPassword$lambda$0(Ref.BooleanRef booleanRef, TextInputEditText textInputEditText, View view) {
        try {
            booleanRef.element = !booleanRef.element;
            if (booleanRef.element) {
                textInputEditText.setInputType(129);
            } else {
                textInputEditText.setInputType(1);
            }
            textInputEditText.setSelection(textInputEditText.length());
        } catch (Exception unused) {
        }
    }

    public static final boolean isNotificationPermissionGranted(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public static final void logMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
                Log.d(ConstantSDK.LOG_TAG, msg);
            }
        } catch (Exception e) {
            String message = e.getMessage();
            Intrinsics.checkNotNull(message);
            Log.e(ConstantSDK.LOG_TAG_ERROR, message);
        }
    }

    public static final void makeCallPhone(Context context, String phone) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:" + phone));
        context.startActivity(intent);
    }

    public static final void sendMail(Context context, String mail) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(mail, "mail");
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setType("message/rfc822");
        intent.putExtra("android.intent.extra.SUBJECT", context.getString(R.string.title_support_account));
        intent.putExtra("android.intent.extra.TEXT", "");
        intent.addFlags(268435456);
        intent.setData(Uri.parse("mailto:" + mail));
        try {
            context.startActivity(Intent.createChooser(intent, "Send mail..."));
        } catch (ActivityNotFoundException unused) {
        }
    }

    public static final boolean isPhoneNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Patterns.PHONE.matcher(str).matches();
    }

    public static final boolean isEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }

    public static /* synthetic */ void countdownUnLockView$default(View view, int i, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = "";
        }
        countdownUnLockView(view, i, str);
    }

    public static final void countdownUnLockView(final View view, int i, final String stringAfterUnlock) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(stringAfterUnlock, "stringAfterUnlock");
        view.setClickable(false);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        if (view instanceof TextView) {
            ((TextView) view).setText(stringAfterUnlock + " (" + intRef.element + ")");
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: online.cmn.sdk.utils.AppFuncSDKKt$countdownUnLockView$runnable$1
            @Override // java.lang.Runnable
            public void run() {
                intRef.element--;
                if (intRef.element == 0) {
                    handler.removeCallbacks(this);
                    view.setClickable(true);
                    View view2 = view;
                    if (view2 instanceof TextView) {
                        ((TextView) view2).setText(stringAfterUnlock);
                    }
                    view.setVisibility(0);
                    return;
                }
                View view3 = view;
                if (view3 instanceof TextView) {
                    ((TextView) view3).setText(stringAfterUnlock + " (" + intRef.element + ")");
                }
                handler.postDelayed(this, 1000L);
            }
        }, 1000L);
    }

    public static final void loadFragment(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(str, "str");
        webView.loadUrl(str);
    }

    public static final void deepLink(Activity activity, String url) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            activity.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(activity, "Không tìm thấy ứng dụng xử lý link này", 0).show();
        }
    }

    public static final void navigateToUrl(Activity activity, String url) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "navigateToUrl: " + checkNull(e.getMessage()));
        }
    }

    public static final void navigateToUrl(Fragment fragment, String url) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            fragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "navigateToUrl: " + checkNull(e.getMessage()));
        }
    }

    public static final Drawable getAppIcon(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            return packageManager.getApplicationIcon(packageName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static /* synthetic */ String formatMoney$default(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        return formatMoney(str, str2);
    }

    public static final String formatMoney(String str, String prefix) {
        int iLastIndexOf$default;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        decimalFormat.setCurrency(Currency.getInstance(Locale.US));
        if (TextUtils.isEmpty(str)) {
            str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        String str2 = str;
        int length = str2.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String str3 = decimalFormat.format(Double.parseDouble(str2.subSequence(i, length + 1).toString()));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String strReplace = new Regex(",").replace(str3, "\\.");
        if (StringsKt.endsWith$default(strReplace, ".00", false, 2, (Object) null) && (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strReplace, ".00", 0, false, 6, (Object) null)) != -1) {
            strReplace = strReplace.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strReplace, "substring(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str4 = String.format("%s" + prefix, Arrays.copyOf(new Object[]{strReplace}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return StringsKt.replace$default(str4, ".", ",", false, 4, (Object) null);
    }

    public static final long removeNonNumeric(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return Long.parseLong(checkNull(new Regex("[^0-9]").replace(input, "")));
    }

    public static final boolean isKoinStarted() {
        try {
            GlobalContext.get();
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public static final void checkKoin(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (isKoinStarted()) {
            return;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268468224);
        }
        context.startActivity(launchIntentForPackage);
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static final boolean filterParamsAPI(String appKey, String url) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(url, "url");
        if (appKey.length() > 0 && url.length() > 0) {
            return true;
        }
        Log.d(ConstantSDK.LOG_TAG_ERROR, "Error: API filter failed");
        return false;
    }

    public static final Json getJsonParser() {
        return JsonKt.Json$default(null, new Function1() { // from class: online.cmn.sdk.utils.AppFuncSDKKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppFuncSDKKt.getJsonParser$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getJsonParser$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        Json.setLenient(true);
        Json.setCoerceInputValues(true);
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
