package online.cmn.sdk.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: NotificationModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rB[\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0007\u0010\u001cR\u001c\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0013\u001a\u0004\b\t\u0010\u001cR\u001c\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0018R\u001c\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0018¨\u00068"}, d2 = {"Lonline/cmn/sdk/data/model/NotificationModel;", "", "id", "", "title", "", FirebaseAnalytics.Param.CONTENT, "isShowDialog", "", "isDialogMessage", "titleDialog", "messageDialog", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()I", "getTitle$annotations", "getTitle", "()Ljava/lang/String;", "getContent$annotations", "getContent", "isShowDialog$annotations", "()Z", "isDialogMessage$annotations", "getTitleDialog$annotations", "getTitleDialog", "getMessageDialog$annotations", "getMessageDialog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class NotificationModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String content;
    private final int id;
    private final boolean isDialogMessage;
    private final boolean isShowDialog;
    private final String messageDialog;
    private final String title;
    private final String titleDialog;

    public NotificationModel() {
        this(0, (String) null, (String) null, false, false, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ NotificationModel copy$default(NotificationModel notificationModel, int i, String str, String str2, boolean z, boolean z2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = notificationModel.id;
        }
        if ((i2 & 2) != 0) {
            str = notificationModel.title;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = notificationModel.content;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            z = notificationModel.isShowDialog;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            z2 = notificationModel.isDialogMessage;
        }
        boolean z4 = z2;
        if ((i2 & 32) != 0) {
            str3 = notificationModel.titleDialog;
        }
        String str7 = str3;
        if ((i2 & 64) != 0) {
            str4 = notificationModel.messageDialog;
        }
        return notificationModel.copy(i, str5, str6, z3, z4, str7, str4);
    }

    @SerialName(FirebaseAnalytics.Param.CONTENT)
    public static /* synthetic */ void getContent$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("message_dialog")
    public static /* synthetic */ void getMessageDialog$annotations() {
    }

    @SerialName("title")
    public static /* synthetic */ void getTitle$annotations() {
    }

    @SerialName("title_dialog")
    public static /* synthetic */ void getTitleDialog$annotations() {
    }

    @SerialName("is_dialog_message")
    public static /* synthetic */ void isDialogMessage$annotations() {
    }

    @SerialName("is_show_dialog")
    public static /* synthetic */ void isShowDialog$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsShowDialog() {
        return this.isShowDialog;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDialogMessage() {
        return this.isDialogMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitleDialog() {
        return this.titleDialog;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMessageDialog() {
        return this.messageDialog;
    }

    public final NotificationModel copy(int id, String title, String content, boolean isShowDialog, boolean isDialogMessage, String titleDialog, String messageDialog) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(titleDialog, "titleDialog");
        Intrinsics.checkNotNullParameter(messageDialog, "messageDialog");
        return new NotificationModel(id, title, content, isShowDialog, isDialogMessage, titleDialog, messageDialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationModel)) {
            return false;
        }
        NotificationModel notificationModel = (NotificationModel) other;
        return this.id == notificationModel.id && Intrinsics.areEqual(this.title, notificationModel.title) && Intrinsics.areEqual(this.content, notificationModel.content) && this.isShowDialog == notificationModel.isShowDialog && this.isDialogMessage == notificationModel.isDialogMessage && Intrinsics.areEqual(this.titleDialog, notificationModel.titleDialog) && Intrinsics.areEqual(this.messageDialog, notificationModel.messageDialog);
    }

    public int hashCode() {
        return (((((((((((this.id * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isShowDialog)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDialogMessage)) * 31) + this.titleDialog.hashCode()) * 31) + this.messageDialog.hashCode();
    }

    public String toString() {
        return "NotificationModel(id=" + this.id + ", title=" + this.title + ", content=" + this.content + ", isShowDialog=" + this.isShowDialog + ", isDialogMessage=" + this.isDialogMessage + ", titleDialog=" + this.titleDialog + ", messageDialog=" + this.messageDialog + ")";
    }

    /* JADX INFO: compiled from: NotificationModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/NotificationModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/NotificationModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<NotificationModel> serializer() {
            return NotificationModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ NotificationModel(int i, int i2, String str, String str2, boolean z, boolean z2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = 0;
        } else {
            this.id = i2;
        }
        if ((i & 2) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i & 4) == 0) {
            this.content = "";
        } else {
            this.content = str2;
        }
        if ((i & 8) == 0) {
            this.isShowDialog = false;
        } else {
            this.isShowDialog = z;
        }
        if ((i & 16) == 0) {
            this.isDialogMessage = false;
        } else {
            this.isDialogMessage = z2;
        }
        if ((i & 32) == 0) {
            this.titleDialog = "";
        } else {
            this.titleDialog = str3;
        }
        if ((i & 64) == 0) {
            this.messageDialog = "";
        } else {
            this.messageDialog = str4;
        }
    }

    public NotificationModel(int i, String title, String content, boolean z, boolean z2, String titleDialog, String messageDialog) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(titleDialog, "titleDialog");
        Intrinsics.checkNotNullParameter(messageDialog, "messageDialog");
        this.id = i;
        this.title = title;
        this.content = content;
        this.isShowDialog = z;
        this.isDialogMessage = z2;
        this.titleDialog = titleDialog;
        this.messageDialog = messageDialog;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(NotificationModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != 0) {
            output.encodeIntElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.title, "")) {
            output.encodeStringElement(serialDesc, 1, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.content, "")) {
            output.encodeStringElement(serialDesc, 2, self.content);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isShowDialog) {
            output.encodeBooleanElement(serialDesc, 3, self.isShowDialog);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isDialogMessage) {
            output.encodeBooleanElement(serialDesc, 4, self.isDialogMessage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.titleDialog, "")) {
            output.encodeStringElement(serialDesc, 5, self.titleDialog);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && Intrinsics.areEqual(self.messageDialog, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 6, self.messageDialog);
    }

    public /* synthetic */ NotificationModel(int i, String str, String str2, boolean z, boolean z2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? false : z, (i2 & 16) == 0 ? z2 : false, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4);
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean isShowDialog() {
        return this.isShowDialog;
    }

    public final boolean isDialogMessage() {
        return this.isDialogMessage;
    }

    public final String getTitleDialog() {
        return this.titleDialog;
    }

    public final String getMessageDialog() {
        return this.messageDialog;
    }
}
