package online.cmn.sdk.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import online.cmn.sdk.data.model.ButtonCheckUpdateModel;
import online.cmn.sdk.databinding.DialogCheckUpdateSdkBinding;
import online.cmn.sdk.databinding.DialogMessageConfirmSdkBinding;
import online.cmn.sdk.databinding.DialogMessageSdkBinding;
import online.cmn.sdk.databinding.ItemButtonSdkBinding;

/* JADX INFO: compiled from: AppMessageSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage;", "", "<init>", "()V", "EventMessage", "EventPopup", "ShowMessage", "ShowMessageConfirm", "ShowPopupCheckUpdate", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AppMessage {

    /* JADX INFO: compiled from: AppMessageSDK.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$EventMessage;", "", "onClickConfirm", "", "onClickCancel", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventMessage {
        void onClickCancel();

        void onClickConfirm();

        /* JADX INFO: renamed from: online.cmn.sdk.utils.AppMessage$EventMessage$-CC, reason: invalid class name */
        /* JADX INFO: compiled from: AppMessageSDK.kt */
        public final /* synthetic */ class CC {
            public static void $default$onClickCancel(EventMessage _this) {
            }

            public static void $default$onClickConfirm(EventMessage _this) {
            }
        }

        /* JADX INFO: compiled from: AppMessageSDK.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onClickConfirm(EventMessage eventMessage) {
                CC.$default$onClickConfirm(eventMessage);
            }

            @Deprecated
            public static void onClickCancel(EventMessage eventMessage) {
                CC.$default$onClickCancel(eventMessage);
            }
        }
    }

    /* JADX INFO: compiled from: AppMessageSDK.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$EventPopup;", "", "onClick", "", "isUpdate", "", "onClosePopup", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventPopup {
        void onClick(boolean isUpdate);

        void onClosePopup();

        /* JADX INFO: renamed from: online.cmn.sdk.utils.AppMessage$EventPopup$-CC, reason: invalid class name */
        /* JADX INFO: compiled from: AppMessageSDK.kt */
        public final /* synthetic */ class CC {
            public static void $default$onClick(EventPopup _this, boolean z) {
            }

            public static void $default$onClosePopup(EventPopup _this) {
            }
        }

        /* JADX INFO: compiled from: AppMessageSDK.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onClick(EventPopup eventPopup, boolean z) {
                CC.$default$onClick(eventPopup, z);
            }

            @Deprecated
            public static void onClosePopup(EventPopup eventPopup) {
                CC.$default$onClosePopup(eventPopup);
            }
        }
    }

    /* JADX INFO: compiled from: AppMessageSDK.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001'B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010#\u001a\u00020$H\u0002J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$ShowMessage;", "", "activity", "Landroid/app/Activity;", "message", "", "title", "textConfirm", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/utils/AppMessage$EventMessage;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lonline/cmn/sdk/utils/AppMessage$EventMessage;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getTextConfirm", "setTextConfirm", "getListener", "()Lonline/cmn/sdk/utils/AppMessage$EventMessage;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lonline/cmn/sdk/utils/AppMessage$EventMessage;)V", "dialog", "Landroid/app/Dialog;", "_binding", "Lonline/cmn/sdk/databinding/DialogMessageSdkBinding;", "binding", "getBinding", "()Lonline/cmn/sdk/databinding/DialogMessageSdkBinding;", "init", "", "show", "closeDialog", "Builder", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowMessage {
        private DialogMessageSdkBinding _binding;
        private Activity activity;
        private Dialog dialog;
        private EventMessage listener;
        private String message;
        private String textConfirm;
        private String title;

        public ShowMessage() {
            this(null, null, null, null, null, 31, null);
        }

        public ShowMessage(Activity activity, String message, String title, String textConfirm, EventMessage eventMessage) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
            this.activity = activity;
            this.message = message;
            this.title = title;
            this.textConfirm = textConfirm;
            this.listener = eventMessage;
        }

        public /* synthetic */ ShowMessage(Activity activity, String str, String str2, String str3, EventMessage eventMessage, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : activity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) == 0 ? str3 : "", (i & 16) != 0 ? null : eventMessage);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final void setActivity(Activity activity) {
            this.activity = activity;
        }

        public final String getMessage() {
            return this.message;
        }

        public final void setMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.message = str;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final String getTextConfirm() {
            return this.textConfirm;
        }

        /* JADX INFO: renamed from: setTextConfirm, reason: collision with other method in class */
        public final void m2361setTextConfirm(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.textConfirm = str;
        }

        public final EventMessage getListener() {
            return this.listener;
        }

        public final void setListener(EventMessage eventMessage) {
            this.listener = eventMessage;
        }

        private final DialogMessageSdkBinding getBinding() {
            DialogMessageSdkBinding dialogMessageSdkBinding = this._binding;
            Intrinsics.checkNotNull(dialogMessageSdkBinding);
            return dialogMessageSdkBinding;
        }

        private final void init() {
            Activity activity = this.activity;
            if (activity != null) {
                this._binding = DialogMessageSdkBinding.inflate(activity.getLayoutInflater(), null, false);
                LinearLayout root = getBinding().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                Activity activity2 = activity;
                final Dialog dialog = new Dialog(activity2);
                this.dialog = dialog;
                dialog.setContentView(root);
                dialog.setCancelable(false);
                InsetDrawable insetDrawable = new InsetDrawable((Drawable) new ColorDrawable(0), (int) AppFuncSDKKt.dpFromPx(activity2, 16.0f));
                Window window = dialog.getWindow();
                Intrinsics.checkNotNull(window);
                window.setBackgroundDrawable(insetDrawable);
                Window window2 = dialog.getWindow();
                Intrinsics.checkNotNull(window2);
                window2.setLayout(-1, -2);
                if (this.textConfirm.length() > 0) {
                    getBinding().btnConfirm.setText(this.textConfirm);
                }
                if (this.title.length() > 0) {
                    getBinding().tvTitle.setText(this.title);
                    getBinding().tvTitle.setVisibility(0);
                } else {
                    getBinding().tvTitle.setVisibility(8);
                }
                if (this.message.length() > 0) {
                    getBinding().tvMessage.setText(this.message);
                }
                getBinding().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.utils.AppMessage$ShowMessage$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AppMessage.ShowMessage.init$lambda$0$0$0$0(this.f$0, dialog, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void init$lambda$0$0$0$0(ShowMessage showMessage, Dialog dialog, View view) {
            EventMessage eventMessage = showMessage.listener;
            if (eventMessage != null) {
                eventMessage.onClickConfirm();
            }
            dialog.dismiss();
        }

        public final void show() {
            init();
            Dialog dialog = this.dialog;
            if (dialog != null) {
                dialog.show();
            }
        }

        public final void closeDialog() {
            Dialog dialog = this.dialog;
            if (dialog != null) {
                dialog.dismiss();
            }
        }

        public final ShowMessage setTextConfirm(String textConfirm) {
            Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
            getBinding().btnConfirm.setText(textConfirm);
            return this;
        }

        /* JADX INFO: compiled from: AppMessageSDK.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÂ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÂ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$ShowMessage$Builder;", "", "activity", "Landroid/app/Activity;", "message", "", "title", "textConfirm", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/utils/AppMessage$EventMessage;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lonline/cmn/sdk/utils/AppMessage$EventMessage;)V", "setMessage", "setTitle", "setTextConfirm", InAppPurchaseConstants.METHOD_SET_LISTENER, InAppPurchaseConstants.METHOD_BUILD, "", "buildNotShow", "Lonline/cmn/sdk/utils/AppMessage$ShowMessage;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Builder {
            private final Activity activity;
            private EventMessage listener;
            private String message;
            private String textConfirm;
            private String title;

            /* JADX INFO: renamed from: component1, reason: from getter */
            private final Activity getActivity() {
                return this.activity;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            private final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            private final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            private final String getTextConfirm() {
                return this.textConfirm;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            private final EventMessage getListener() {
                return this.listener;
            }

            public static /* synthetic */ Builder copy$default(Builder builder, Activity activity, String str, String str2, String str3, EventMessage eventMessage, int i, Object obj) {
                if ((i & 1) != 0) {
                    activity = builder.activity;
                }
                if ((i & 2) != 0) {
                    str = builder.message;
                }
                String str4 = str;
                if ((i & 4) != 0) {
                    str2 = builder.title;
                }
                String str5 = str2;
                if ((i & 8) != 0) {
                    str3 = builder.textConfirm;
                }
                String str6 = str3;
                if ((i & 16) != 0) {
                    eventMessage = builder.listener;
                }
                return builder.copy(activity, str4, str5, str6, eventMessage);
            }

            public final Builder copy(Activity activity, String message, String title, String textConfirm, EventMessage listener) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
                return new Builder(activity, message, title, textConfirm, listener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Builder)) {
                    return false;
                }
                Builder builder = (Builder) other;
                return Intrinsics.areEqual(this.activity, builder.activity) && Intrinsics.areEqual(this.message, builder.message) && Intrinsics.areEqual(this.title, builder.title) && Intrinsics.areEqual(this.textConfirm, builder.textConfirm) && Intrinsics.areEqual(this.listener, builder.listener);
            }

            public int hashCode() {
                int iHashCode = ((((((this.activity.hashCode() * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31) + this.textConfirm.hashCode()) * 31;
                EventMessage eventMessage = this.listener;
                return iHashCode + (eventMessage == null ? 0 : eventMessage.hashCode());
            }

            public String toString() {
                return "Builder(activity=" + this.activity + ", message=" + this.message + ", title=" + this.title + ", textConfirm=" + this.textConfirm + ", listener=" + this.listener + ")";
            }

            public Builder(Activity activity, String message, String title, String textConfirm, EventMessage eventMessage) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
                this.activity = activity;
                this.message = message;
                this.title = title;
                this.textConfirm = textConfirm;
                this.listener = eventMessage;
            }

            public /* synthetic */ Builder(Activity activity, String str, String str2, String str3, EventMessage eventMessage, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : eventMessage);
            }

            public final Builder setMessage(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
                return this;
            }

            public final Builder setTitle(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
                return this;
            }

            public final Builder setTextConfirm(String textConfirm) {
                Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
                this.textConfirm = textConfirm;
                return this;
            }

            public final Builder setListener(EventMessage listener) {
                this.listener = listener;
                return this;
            }

            public final void build() {
                new ShowMessage(this.activity, this.message, this.title, this.textConfirm, this.listener).show();
            }

            public final ShowMessage buildNotShow() {
                return new ShowMessage(this.activity, this.message, this.title, this.textConfirm, this.listener);
            }
        }
    }

    /* JADX INFO: compiled from: AppMessageSDK.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001*BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010&\u001a\u00020'H\u0002J\u0006\u0010(\u001a\u00020'J\u0006\u0010)\u001a\u00020'R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$ShowMessageConfirm;", "", "activity", "Landroid/app/Activity;", "message", "", "title", "textConfirm", "textCancel", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/utils/AppMessage$EventMessage;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lonline/cmn/sdk/utils/AppMessage$EventMessage;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getTextConfirm", "setTextConfirm", "getTextCancel", "setTextCancel", "getListener", "()Lonline/cmn/sdk/utils/AppMessage$EventMessage;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lonline/cmn/sdk/utils/AppMessage$EventMessage;)V", "dialog", "Landroid/app/Dialog;", "_binding", "Lonline/cmn/sdk/databinding/DialogMessageConfirmSdkBinding;", "binding", "getBinding", "()Lonline/cmn/sdk/databinding/DialogMessageConfirmSdkBinding;", "init", "", "show", "closeDialog", "Builder", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ShowMessageConfirm {
        private DialogMessageConfirmSdkBinding _binding;
        private Activity activity;
        private Dialog dialog;
        private EventMessage listener;
        private String message;
        private String textCancel;
        private String textConfirm;
        private String title;

        public ShowMessageConfirm() {
            this(null, null, null, null, null, null, 63, null);
        }

        public ShowMessageConfirm(Activity activity, String message, String title, String textConfirm, String textCancel, EventMessage eventMessage) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
            Intrinsics.checkNotNullParameter(textCancel, "textCancel");
            this.activity = activity;
            this.message = message;
            this.title = title;
            this.textConfirm = textConfirm;
            this.textCancel = textCancel;
            this.listener = eventMessage;
        }

        public /* synthetic */ ShowMessageConfirm(Activity activity, String str, String str2, String str3, String str4, EventMessage eventMessage, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : activity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) == 0 ? str4 : "", (i & 32) != 0 ? null : eventMessage);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final void setActivity(Activity activity) {
            this.activity = activity;
        }

        public final String getMessage() {
            return this.message;
        }

        public final void setMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.message = str;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final String getTextConfirm() {
            return this.textConfirm;
        }

        public final void setTextConfirm(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.textConfirm = str;
        }

        public final String getTextCancel() {
            return this.textCancel;
        }

        public final void setTextCancel(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.textCancel = str;
        }

        public final EventMessage getListener() {
            return this.listener;
        }

        public final void setListener(EventMessage eventMessage) {
            this.listener = eventMessage;
        }

        private final DialogMessageConfirmSdkBinding getBinding() {
            DialogMessageConfirmSdkBinding dialogMessageConfirmSdkBinding = this._binding;
            Intrinsics.checkNotNull(dialogMessageConfirmSdkBinding);
            return dialogMessageConfirmSdkBinding;
        }

        private final void init() {
            Activity activity = this.activity;
            if (activity != null) {
                this._binding = DialogMessageConfirmSdkBinding.inflate(activity.getLayoutInflater(), null, false);
                LinearLayout root = getBinding().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                Activity activity2 = activity;
                final Dialog dialog = new Dialog(activity2);
                this.dialog = dialog;
                dialog.setContentView(root);
                dialog.setCancelable(false);
                InsetDrawable insetDrawable = new InsetDrawable((Drawable) new ColorDrawable(0), (int) AppFuncSDKKt.dpFromPx(activity2, 16.0f));
                Window window = dialog.getWindow();
                Intrinsics.checkNotNull(window);
                window.setBackgroundDrawable(insetDrawable);
                Window window2 = dialog.getWindow();
                Intrinsics.checkNotNull(window2);
                window2.setLayout(-1, -2);
                if (this.textConfirm.length() > 0) {
                    getBinding().btnConfirm.setText(this.textConfirm);
                }
                if (this.textCancel.length() > 0) {
                    getBinding().btnCancel.setText(this.textCancel);
                }
                if (this.title.length() > 0) {
                    getBinding().tvTitle.setText(this.title);
                    getBinding().tvTitle.setVisibility(0);
                } else {
                    getBinding().tvTitle.setVisibility(8);
                }
                if (this.message.length() > 0) {
                    getBinding().tvMessage.setText(this.message);
                }
                getBinding().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.utils.AppMessage$ShowMessageConfirm$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AppMessage.ShowMessageConfirm.init$lambda$0$0$0(this.f$0, dialog, view);
                    }
                });
                getBinding().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.utils.AppMessage$ShowMessageConfirm$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AppMessage.ShowMessageConfirm.init$lambda$0$0$1(this.f$0, dialog, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void init$lambda$0$0$0(ShowMessageConfirm showMessageConfirm, Dialog dialog, View view) {
            EventMessage eventMessage = showMessageConfirm.listener;
            if (eventMessage != null) {
                eventMessage.onClickConfirm();
            }
            dialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void init$lambda$0$0$1(ShowMessageConfirm showMessageConfirm, Dialog dialog, View view) {
            EventMessage eventMessage = showMessageConfirm.listener;
            if (eventMessage != null) {
                eventMessage.onClickCancel();
            }
            dialog.dismiss();
        }

        public final void show() {
            Dialog dialog;
            init();
            Activity activity = this.activity;
            if (activity != null) {
                if ((activity.isFinishing() && activity.isDestroyed()) || (dialog = this.dialog) == null) {
                    return;
                }
                dialog.show();
            }
        }

        public final void closeDialog() {
            Dialog dialog = this.dialog;
            if (dialog != null) {
                dialog.dismiss();
            }
        }

        /* JADX INFO: compiled from: AppMessageSDK.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0019\u001a\u00020\bHÂ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÂ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÂ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÂ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$ShowMessageConfirm$Builder;", "", "activity", "Landroid/app/Activity;", "message", "", "title", "isShowButtonCancel", "", "textConfirm", "textCancel", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/utils/AppMessage$EventMessage;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lonline/cmn/sdk/utils/AppMessage$EventMessage;)V", "setMessage", "setTitle", "setTextConfirm", "setTextCancel", InAppPurchaseConstants.METHOD_SET_LISTENER, InAppPurchaseConstants.METHOD_BUILD, "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Builder {
            private final Activity activity;
            private boolean isShowButtonCancel;
            private EventMessage listener;
            private String message;
            private String textCancel;
            private String textConfirm;
            private String title;

            /* JADX INFO: renamed from: component1, reason: from getter */
            private final Activity getActivity() {
                return this.activity;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            private final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            private final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            private final boolean getIsShowButtonCancel() {
                return this.isShowButtonCancel;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            private final String getTextConfirm() {
                return this.textConfirm;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            private final String getTextCancel() {
                return this.textCancel;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            private final EventMessage getListener() {
                return this.listener;
            }

            public static /* synthetic */ Builder copy$default(Builder builder, Activity activity, String str, String str2, boolean z, String str3, String str4, EventMessage eventMessage, int i, Object obj) {
                if ((i & 1) != 0) {
                    activity = builder.activity;
                }
                if ((i & 2) != 0) {
                    str = builder.message;
                }
                String str5 = str;
                if ((i & 4) != 0) {
                    str2 = builder.title;
                }
                String str6 = str2;
                if ((i & 8) != 0) {
                    z = builder.isShowButtonCancel;
                }
                boolean z2 = z;
                if ((i & 16) != 0) {
                    str3 = builder.textConfirm;
                }
                String str7 = str3;
                if ((i & 32) != 0) {
                    str4 = builder.textCancel;
                }
                String str8 = str4;
                if ((i & 64) != 0) {
                    eventMessage = builder.listener;
                }
                return builder.copy(activity, str5, str6, z2, str7, str8, eventMessage);
            }

            public final Builder copy(Activity activity, String message, String title, boolean isShowButtonCancel, String textConfirm, String textCancel, EventMessage listener) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
                Intrinsics.checkNotNullParameter(textCancel, "textCancel");
                return new Builder(activity, message, title, isShowButtonCancel, textConfirm, textCancel, listener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Builder)) {
                    return false;
                }
                Builder builder = (Builder) other;
                return Intrinsics.areEqual(this.activity, builder.activity) && Intrinsics.areEqual(this.message, builder.message) && Intrinsics.areEqual(this.title, builder.title) && this.isShowButtonCancel == builder.isShowButtonCancel && Intrinsics.areEqual(this.textConfirm, builder.textConfirm) && Intrinsics.areEqual(this.textCancel, builder.textCancel) && Intrinsics.areEqual(this.listener, builder.listener);
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.activity.hashCode() * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isShowButtonCancel)) * 31) + this.textConfirm.hashCode()) * 31) + this.textCancel.hashCode()) * 31;
                EventMessage eventMessage = this.listener;
                return iHashCode + (eventMessage == null ? 0 : eventMessage.hashCode());
            }

            public String toString() {
                return "Builder(activity=" + this.activity + ", message=" + this.message + ", title=" + this.title + ", isShowButtonCancel=" + this.isShowButtonCancel + ", textConfirm=" + this.textConfirm + ", textCancel=" + this.textCancel + ", listener=" + this.listener + ")";
            }

            public Builder(Activity activity, String message, String title, boolean z, String textConfirm, String textCancel, EventMessage eventMessage) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
                Intrinsics.checkNotNullParameter(textCancel, "textCancel");
                this.activity = activity;
                this.message = message;
                this.title = title;
                this.isShowButtonCancel = z;
                this.textConfirm = textConfirm;
                this.textCancel = textCancel;
                this.listener = eventMessage;
            }

            public /* synthetic */ Builder(Activity activity, String str, String str2, boolean z, String str3, String str4, EventMessage eventMessage, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? true : z, (i & 16) != 0 ? "" : str3, (i & 32) == 0 ? str4 : "", (i & 64) != 0 ? null : eventMessage);
            }

            public final Builder setMessage(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
                return this;
            }

            public final Builder setTitle(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
                return this;
            }

            public final Builder setTextConfirm(String textConfirm) {
                Intrinsics.checkNotNullParameter(textConfirm, "textConfirm");
                this.textConfirm = textConfirm;
                return this;
            }

            public final Builder setTextCancel(String textCancel) {
                Intrinsics.checkNotNullParameter(textCancel, "textCancel");
                this.textCancel = textCancel;
                return this;
            }

            public final Builder setListener(EventMessage listener) {
                this.listener = listener;
                return this;
            }

            public final void build() {
                new ShowMessageConfirm(this.activity, this.message, this.title, this.textConfirm, this.textCancel, this.listener).show();
            }
        }
    }

    /* JADX INFO: compiled from: AppMessageSDK.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0019BA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$ShowPopupCheckUpdate;", "", "activity", "Landroid/app/Activity;", "message", "", "title", "listButton", "", "Lonline/cmn/sdk/data/model/ButtonCheckUpdateModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/utils/AppMessage$EventPopup;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lonline/cmn/sdk/utils/AppMessage$EventPopup;)V", "getListener", "()Lonline/cmn/sdk/utils/AppMessage$EventPopup;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lonline/cmn/sdk/utils/AppMessage$EventPopup;)V", "dialog", "Landroid/app/Dialog;", "_binding", "Lonline/cmn/sdk/databinding/DialogCheckUpdateSdkBinding;", "binding", "getBinding", "()Lonline/cmn/sdk/databinding/DialogCheckUpdateSdkBinding;", "Builder", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowPopupCheckUpdate {
        private DialogCheckUpdateSdkBinding _binding;
        private Dialog dialog;
        private final List<ButtonCheckUpdateModel> listButton;
        private EventPopup listener;
        private final String message;
        private final String title;

        public /* synthetic */ ShowPopupCheckUpdate(Activity activity, String str, String str2, List list, EventPopup eventPopup, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, str, str2, list, eventPopup);
        }

        private ShowPopupCheckUpdate(final Activity activity, String str, String str2, List<ButtonCheckUpdateModel> list, EventPopup eventPopup) {
            this.message = str;
            this.title = str2;
            this.listButton = list;
            this.listener = eventPopup;
            if (activity != null) {
                this._binding = DialogCheckUpdateSdkBinding.inflate(activity.getLayoutInflater(), null, false);
                ConstraintLayout root = getBinding().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                Activity activity2 = activity;
                final Dialog dialog = new Dialog(activity2);
                this.dialog = dialog;
                dialog.setContentView(root);
                dialog.setCancelable(false);
                if (activity.getResources().getConfiguration().orientation == 2) {
                    int deviceWidth = (AppFuncSDKKt.getDeviceWidth(activity) * 16) / 100;
                    InsetDrawable insetDrawable = new InsetDrawable((Drawable) new ColorDrawable(0), deviceWidth, 0, deviceWidth, 0);
                    Window window = dialog.getWindow();
                    Intrinsics.checkNotNull(window);
                    window.setBackgroundDrawable(insetDrawable);
                } else {
                    InsetDrawable insetDrawable2 = new InsetDrawable((Drawable) new ColorDrawable(0), (int) AppFuncSDKKt.dpFromPx(activity2, 12.0f));
                    Window window2 = dialog.getWindow();
                    Intrinsics.checkNotNull(window2);
                    window2.setBackgroundDrawable(insetDrawable2);
                }
                Window window3 = dialog.getWindow();
                Intrinsics.checkNotNull(window3);
                window3.setLayout(-1, -2);
                if (str2.length() > 0) {
                    getBinding().tvTitle.setText(str2);
                    getBinding().tvTitle.setVisibility(0);
                } else {
                    getBinding().tvTitle.setVisibility(8);
                }
                if (str.length() > 0) {
                    getBinding().tvMessage.setText(StringsKt.replace$default(str, "|", "\n", false, 4, (Object) null));
                }
                getBinding().layoutButton.removeAllViews();
                if (list != null) {
                    for (final ButtonCheckUpdateModel buttonCheckUpdateModel : list) {
                        ItemButtonSdkBinding itemButtonSdkBindingInflate = ItemButtonSdkBinding.inflate(activity.getLayoutInflater(), null, false);
                        Intrinsics.checkNotNullExpressionValue(itemButtonSdkBindingInflate, "inflate(...)");
                        RelativeLayout root2 = itemButtonSdkBindingInflate.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                        itemButtonSdkBindingInflate.button.setText(buttonCheckUpdateModel.getLabel());
                        itemButtonSdkBindingInflate.button.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.utils.AppMessage$ShowPopupCheckUpdate$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                AppMessage.ShowPopupCheckUpdate.lambda$0$0$0$0(buttonCheckUpdateModel, activity, this, dialog, view);
                            }
                        });
                        getBinding().layoutButton.addView(root2);
                    }
                }
                dialog.show();
            }
        }

        /* synthetic */ ShowPopupCheckUpdate(Activity activity, String str, String str2, List list, EventPopup eventPopup, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? null : eventPopup);
        }

        public final EventPopup getListener() {
            return this.listener;
        }

        public final void setListener(EventPopup eventPopup) {
            this.listener = eventPopup;
        }

        private final DialogCheckUpdateSdkBinding getBinding() {
            DialogCheckUpdateSdkBinding dialogCheckUpdateSdkBinding = this._binding;
            Intrinsics.checkNotNull(dialogCheckUpdateSdkBinding);
            return dialogCheckUpdateSdkBinding;
        }

        static final void lambda$0$0$0$0(ButtonCheckUpdateModel buttonCheckUpdateModel, Activity activity, ShowPopupCheckUpdate showPopupCheckUpdate, Dialog dialog, View view) {
            if (buttonCheckUpdateModel.getLink().length() > 0) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(buttonCheckUpdateModel.getLink()));
                intent.addFlags(268435456);
                activity.startActivity(intent);
            }
            EventPopup eventPopup = showPopupCheckUpdate.listener;
            if (eventPopup != null) {
                eventPopup.onClick(buttonCheckUpdateModel.getLink().length() > 0);
            }
            dialog.dismiss();
        }

        /* JADX INFO: compiled from: AppMessageSDK.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\"\u001a\u00020\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u0010\u0010 \u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010#\u001a\u00020$J\t\u0010%\u001a\u00020\u0003HÂ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00063"}, d2 = {"Lonline/cmn/sdk/utils/AppMessage$ShowPopupCheckUpdate$Builder;", "", "activity", "Landroid/app/Activity;", "dataWeb", "", "linkWeb", "message", "title", "listButton", "", "Lonline/cmn/sdk/data/model/ButtonCheckUpdateModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/utils/AppMessage$EventPopup;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lonline/cmn/sdk/utils/AppMessage$EventPopup;)V", "getDataWeb", "()Ljava/lang/String;", "setDataWeb", "(Ljava/lang/String;)V", "getLinkWeb", "setLinkWeb", "getMessage", "setMessage", "getTitle", "setTitle", "getListButton", "()Ljava/util/List;", "setListButton", "(Ljava/util/List;)V", "getListener", "()Lonline/cmn/sdk/utils/AppMessage$EventPopup;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lonline/cmn/sdk/utils/AppMessage$EventPopup;)V", "setListButtonAction", InAppPurchaseConstants.METHOD_BUILD, "Lonline/cmn/sdk/utils/AppMessage$ShowPopupCheckUpdate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Builder {
            private final Activity activity;
            private String dataWeb;
            private String linkWeb;
            private List<ButtonCheckUpdateModel> listButton;
            private EventPopup listener;
            private String message;
            private String title;

            /* JADX INFO: renamed from: component1, reason: from getter */
            private final Activity getActivity() {
                return this.activity;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Builder copy$default(Builder builder, Activity activity, String str, String str2, String str3, String str4, List list, EventPopup eventPopup, int i, Object obj) {
                if ((i & 1) != 0) {
                    activity = builder.activity;
                }
                if ((i & 2) != 0) {
                    str = builder.dataWeb;
                }
                String str5 = str;
                if ((i & 4) != 0) {
                    str2 = builder.linkWeb;
                }
                String str6 = str2;
                if ((i & 8) != 0) {
                    str3 = builder.message;
                }
                String str7 = str3;
                if ((i & 16) != 0) {
                    str4 = builder.title;
                }
                String str8 = str4;
                if ((i & 32) != 0) {
                    list = builder.listButton;
                }
                List list2 = list;
                if ((i & 64) != 0) {
                    eventPopup = builder.listener;
                }
                return builder.copy(activity, str5, str6, str7, str8, list2, eventPopup);
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDataWeb() {
                return this.dataWeb;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLinkWeb() {
                return this.linkWeb;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final List<ButtonCheckUpdateModel> component6() {
                return this.listButton;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final EventPopup getListener() {
                return this.listener;
            }

            public final Builder copy(Activity activity, String dataWeb, String linkWeb, String message, String title, List<ButtonCheckUpdateModel> listButton, EventPopup listener) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(dataWeb, "dataWeb");
                Intrinsics.checkNotNullParameter(linkWeb, "linkWeb");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(listButton, "listButton");
                return new Builder(activity, dataWeb, linkWeb, message, title, listButton, listener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Builder)) {
                    return false;
                }
                Builder builder = (Builder) other;
                return Intrinsics.areEqual(this.activity, builder.activity) && Intrinsics.areEqual(this.dataWeb, builder.dataWeb) && Intrinsics.areEqual(this.linkWeb, builder.linkWeb) && Intrinsics.areEqual(this.message, builder.message) && Intrinsics.areEqual(this.title, builder.title) && Intrinsics.areEqual(this.listButton, builder.listButton) && Intrinsics.areEqual(this.listener, builder.listener);
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.activity.hashCode() * 31) + this.dataWeb.hashCode()) * 31) + this.linkWeb.hashCode()) * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31) + this.listButton.hashCode()) * 31;
                EventPopup eventPopup = this.listener;
                return iHashCode + (eventPopup == null ? 0 : eventPopup.hashCode());
            }

            public String toString() {
                return "Builder(activity=" + this.activity + ", dataWeb=" + this.dataWeb + ", linkWeb=" + this.linkWeb + ", message=" + this.message + ", title=" + this.title + ", listButton=" + this.listButton + ", listener=" + this.listener + ")";
            }

            public Builder(Activity activity, String dataWeb, String linkWeb, String message, String title, List<ButtonCheckUpdateModel> listButton, EventPopup eventPopup) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(dataWeb, "dataWeb");
                Intrinsics.checkNotNullParameter(linkWeb, "linkWeb");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(listButton, "listButton");
                this.activity = activity;
                this.dataWeb = dataWeb;
                this.linkWeb = linkWeb;
                this.message = message;
                this.title = title;
                this.listButton = listButton;
                this.listener = eventPopup;
            }

            public /* synthetic */ Builder(Activity activity, String str, String str2, String str3, String str4, List list, EventPopup eventPopup, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) == 0 ? str4 : "", (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? null : eventPopup);
            }

            public final String getDataWeb() {
                return this.dataWeb;
            }

            public final void setDataWeb(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.dataWeb = str;
            }

            public final String getLinkWeb() {
                return this.linkWeb;
            }

            public final void setLinkWeb(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.linkWeb = str;
            }

            public final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: setMessage, reason: collision with other method in class */
            public final void m2364setMessage(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.message = str;
            }

            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: setTitle, reason: collision with other method in class */
            public final void m2365setTitle(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.title = str;
            }

            public final List<ButtonCheckUpdateModel> getListButton() {
                return this.listButton;
            }

            public final void setListButton(List<ButtonCheckUpdateModel> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.listButton = list;
            }

            public final EventPopup getListener() {
                return this.listener;
            }

            /* JADX INFO: renamed from: setListener, reason: collision with other method in class */
            public final void m2363setListener(EventPopup eventPopup) {
                this.listener = eventPopup;
            }

            public final Builder setMessage(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
                return this;
            }

            public final Builder setTitle(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
                return this;
            }

            public final Builder setListButtonAction(List<ButtonCheckUpdateModel> listButton) {
                if (listButton != null) {
                    this.listButton = listButton;
                }
                return this;
            }

            public final Builder setListener(EventPopup listener) {
                this.listener = listener;
                return this;
            }

            public final ShowPopupCheckUpdate build() {
                return new ShowPopupCheckUpdate(this.activity, this.message, this.title, this.listButton, this.listener, null);
            }
        }
    }
}
