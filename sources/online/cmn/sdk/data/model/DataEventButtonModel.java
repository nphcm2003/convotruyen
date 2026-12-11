package online.cmn.sdk.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: DataEventButtonModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002?@Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003Jc\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u000fHÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001J%\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\b>R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016¨\u0006A"}, d2 = {"Lonline/cmn/sdk/data/model/DataEventButtonModel;", "", "notifications", "Lonline/cmn/sdk/data/model/ButtonEventModel;", "events", "vip", "kul", "trangchu", "fanpage", "group", "chat_admin", "contact", "<init>", "(Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lonline/cmn/sdk/data/model/ButtonEventModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNotifications$annotations", "()V", "getNotifications", "()Lonline/cmn/sdk/data/model/ButtonEventModel;", "getEvents$annotations", "getEvents", "getVip$annotations", "getVip", "getKul$annotations", "getKul", "getTrangchu$annotations", "getTrangchu", "getFanpage$annotations", "getFanpage", "getGroup$annotations", "getGroup", "getChat_admin$annotations", "getChat_admin", "getContact$annotations", "getContact", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class DataEventButtonModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ButtonEventModel chat_admin;
    private final ButtonEventModel contact;
    private final ButtonEventModel events;
    private final ButtonEventModel fanpage;
    private final ButtonEventModel group;
    private final ButtonEventModel kul;
    private final ButtonEventModel notifications;
    private final ButtonEventModel trangchu;
    private final ButtonEventModel vip;

    public DataEventButtonModel() {
        this((ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, (ButtonEventModel) null, 511, (DefaultConstructorMarker) null);
    }

    @SerialName("chat_admin")
    public static /* synthetic */ void getChat_admin$annotations() {
    }

    @SerialName("contact")
    public static /* synthetic */ void getContact$annotations() {
    }

    @SerialName("events")
    public static /* synthetic */ void getEvents$annotations() {
    }

    @SerialName("fanpage")
    public static /* synthetic */ void getFanpage$annotations() {
    }

    @SerialName("group")
    public static /* synthetic */ void getGroup$annotations() {
    }

    @SerialName("kul")
    public static /* synthetic */ void getKul$annotations() {
    }

    @SerialName("notifications")
    public static /* synthetic */ void getNotifications$annotations() {
    }

    @SerialName("trangchu")
    public static /* synthetic */ void getTrangchu$annotations() {
    }

    @SerialName("vip")
    public static /* synthetic */ void getVip$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ButtonEventModel getNotifications() {
        return this.notifications;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ButtonEventModel getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ButtonEventModel getVip() {
        return this.vip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ButtonEventModel getKul() {
        return this.kul;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ButtonEventModel getTrangchu() {
        return this.trangchu;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ButtonEventModel getFanpage() {
        return this.fanpage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ButtonEventModel getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ButtonEventModel getChat_admin() {
        return this.chat_admin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ButtonEventModel getContact() {
        return this.contact;
    }

    public final DataEventButtonModel copy(ButtonEventModel notifications, ButtonEventModel events, ButtonEventModel vip, ButtonEventModel kul, ButtonEventModel trangchu, ButtonEventModel fanpage, ButtonEventModel group, ButtonEventModel chat_admin, ButtonEventModel contact) {
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(vip, "vip");
        Intrinsics.checkNotNullParameter(kul, "kul");
        Intrinsics.checkNotNullParameter(trangchu, "trangchu");
        Intrinsics.checkNotNullParameter(fanpage, "fanpage");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(chat_admin, "chat_admin");
        Intrinsics.checkNotNullParameter(contact, "contact");
        return new DataEventButtonModel(notifications, events, vip, kul, trangchu, fanpage, group, chat_admin, contact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataEventButtonModel)) {
            return false;
        }
        DataEventButtonModel dataEventButtonModel = (DataEventButtonModel) other;
        return Intrinsics.areEqual(this.notifications, dataEventButtonModel.notifications) && Intrinsics.areEqual(this.events, dataEventButtonModel.events) && Intrinsics.areEqual(this.vip, dataEventButtonModel.vip) && Intrinsics.areEqual(this.kul, dataEventButtonModel.kul) && Intrinsics.areEqual(this.trangchu, dataEventButtonModel.trangchu) && Intrinsics.areEqual(this.fanpage, dataEventButtonModel.fanpage) && Intrinsics.areEqual(this.group, dataEventButtonModel.group) && Intrinsics.areEqual(this.chat_admin, dataEventButtonModel.chat_admin) && Intrinsics.areEqual(this.contact, dataEventButtonModel.contact);
    }

    public int hashCode() {
        return (((((((((((((((this.notifications.hashCode() * 31) + this.events.hashCode()) * 31) + this.vip.hashCode()) * 31) + this.kul.hashCode()) * 31) + this.trangchu.hashCode()) * 31) + this.fanpage.hashCode()) * 31) + this.group.hashCode()) * 31) + this.chat_admin.hashCode()) * 31) + this.contact.hashCode();
    }

    public String toString() {
        return "DataEventButtonModel(notifications=" + this.notifications + ", events=" + this.events + ", vip=" + this.vip + ", kul=" + this.kul + ", trangchu=" + this.trangchu + ", fanpage=" + this.fanpage + ", group=" + this.group + ", chat_admin=" + this.chat_admin + ", contact=" + this.contact + ")";
    }

    /* JADX INFO: compiled from: DataEventButtonModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/DataEventButtonModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/DataEventButtonModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DataEventButtonModel> serializer() {
            return DataEventButtonModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DataEventButtonModel(int i, ButtonEventModel buttonEventModel, ButtonEventModel buttonEventModel2, ButtonEventModel buttonEventModel3, ButtonEventModel buttonEventModel4, ButtonEventModel buttonEventModel5, ButtonEventModel buttonEventModel6, ButtonEventModel buttonEventModel7, ButtonEventModel buttonEventModel8, ButtonEventModel buttonEventModel9, SerializationConstructorMarker serializationConstructorMarker) {
        this.notifications = (i & 1) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel;
        this.events = (i & 2) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel2;
        this.vip = (i & 4) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel3;
        this.kul = (i & 8) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel4;
        this.trangchu = (i & 16) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel5;
        this.fanpage = (i & 32) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel6;
        this.group = (i & 64) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel7;
        this.chat_admin = (i & 128) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel8;
        this.contact = (i & 256) == 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel9;
    }

    public DataEventButtonModel(ButtonEventModel notifications, ButtonEventModel events, ButtonEventModel vip, ButtonEventModel kul, ButtonEventModel trangchu, ButtonEventModel fanpage, ButtonEventModel group, ButtonEventModel chat_admin, ButtonEventModel contact) {
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(vip, "vip");
        Intrinsics.checkNotNullParameter(kul, "kul");
        Intrinsics.checkNotNullParameter(trangchu, "trangchu");
        Intrinsics.checkNotNullParameter(fanpage, "fanpage");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(chat_admin, "chat_admin");
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.notifications = notifications;
        this.events = events;
        this.vip = vip;
        this.kul = kul;
        this.trangchu = trangchu;
        this.fanpage = fanpage;
        this.group = group;
        this.chat_admin = chat_admin;
        this.contact = contact;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(DataEventButtonModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.notifications, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 0, ButtonEventModel$$serializer.INSTANCE, self.notifications);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.events, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 1, ButtonEventModel$$serializer.INSTANCE, self.events);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.vip, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 2, ButtonEventModel$$serializer.INSTANCE, self.vip);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.kul, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 3, ButtonEventModel$$serializer.INSTANCE, self.kul);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.trangchu, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 4, ButtonEventModel$$serializer.INSTANCE, self.trangchu);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.fanpage, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 5, ButtonEventModel$$serializer.INSTANCE, self.fanpage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.group, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 6, ButtonEventModel$$serializer.INSTANCE, self.group);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.chat_admin, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 7, ButtonEventModel$$serializer.INSTANCE, self.chat_admin);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && Intrinsics.areEqual(self.contact, new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null))) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 8, ButtonEventModel$$serializer.INSTANCE, self.contact);
    }

    public /* synthetic */ DataEventButtonModel(ButtonEventModel buttonEventModel, ButtonEventModel buttonEventModel2, ButtonEventModel buttonEventModel3, ButtonEventModel buttonEventModel4, ButtonEventModel buttonEventModel5, ButtonEventModel buttonEventModel6, ButtonEventModel buttonEventModel7, ButtonEventModel buttonEventModel8, ButtonEventModel buttonEventModel9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel, (i & 2) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel2, (i & 4) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel3, (i & 8) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel4, (i & 16) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel5, (i & 32) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel6, (i & 64) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel7, (i & 128) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel8, (i & 256) != 0 ? new ButtonEventModel((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : buttonEventModel9);
    }

    public final ButtonEventModel getNotifications() {
        return this.notifications;
    }

    public final ButtonEventModel getEvents() {
        return this.events;
    }

    public final ButtonEventModel getVip() {
        return this.vip;
    }

    public final ButtonEventModel getKul() {
        return this.kul;
    }

    public final ButtonEventModel getTrangchu() {
        return this.trangchu;
    }

    public final ButtonEventModel getFanpage() {
        return this.fanpage;
    }

    public final ButtonEventModel getGroup() {
        return this.group;
    }

    public final ButtonEventModel getChat_admin() {
        return this.chat_admin;
    }

    public final ButtonEventModel getContact() {
        return this.contact;
    }
}
