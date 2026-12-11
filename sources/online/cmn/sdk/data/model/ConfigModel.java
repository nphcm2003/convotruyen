package online.cmn.sdk.data.model;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.hz.core.Define;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ConfigModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0083\u00012\u00020\u0001:\u0004\u0082\u0001\u0083\u0001B\u0091\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b\u001f\u0010 B¥\u0002\b\u0010\u0012\u0006\u0010!\u001a\u00020\"\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\u001f\u0010%J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\u0093\u0002\u0010t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0001J\u0013\u0010u\u001a\u00020v2\b\u0010w\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010x\u001a\u00020\"HÖ\u0001J\t\u0010y\u001a\u00020\u0003HÖ\u0001J'\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\u00002\u0006\u0010}\u001a\u00020~2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0001¢\u0006\u0003\b\u0081\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010'\u001a\u0004\b-\u0010)R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010'\u001a\u0004\b/\u0010)R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010'\u001a\u0004\b1\u0010)R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010'\u001a\u0004\b3\u0010)R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010'\u001a\u0004\b5\u0010)R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u0010'\u001a\u0004\b7\u0010)R\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010'\u001a\u0004\b9\u0010)R\u001c\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010'\u001a\u0004\b;\u0010)R\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b<\u0010'\u001a\u0004\b=\u0010)R\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b>\u0010'\u001a\u0004\b?\u0010)R\u001c\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b@\u0010'\u001a\u0004\bA\u0010)R\u001c\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bB\u0010'\u001a\u0004\bC\u0010)R\u001c\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bD\u0010'\u001a\u0004\bE\u0010)R\u001c\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bF\u0010'\u001a\u0004\bG\u0010)R\u001c\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bH\u0010'\u001a\u0004\bI\u0010)R\u001c\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bJ\u0010'\u001a\u0004\b\u0014\u0010)R\u001c\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bK\u0010'\u001a\u0004\b\u0015\u0010)R\u001c\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bL\u0010'\u001a\u0004\b\u0016\u0010)R\u001c\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bM\u0010'\u001a\u0004\bN\u0010)R\u001c\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bO\u0010'\u001a\u0004\bP\u0010)R\u001c\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bQ\u0010'\u001a\u0004\bR\u0010)R\u001c\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bS\u0010'\u001a\u0004\bT\u0010)R\u001c\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bU\u0010'\u001a\u0004\bV\u0010)R\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bW\u0010'\u001a\u0004\bX\u0010Y¨\u0006\u0084\u0001"}, d2 = {"Lonline/cmn/sdk/data/model/ConfigModel;", "", "domainApi", "", "urlLogin", "urlLoginQuickDevice", "urlRegister", "urlSynQuickDevice", "urlGetUserToken", "urlLogoutToken", "urlLostPassword", "urlFBAccessToken", "urlGGAccessToken", "urlIAPDefinePackage", "urlIAPCreateTrans", "urlIAPChargeToGame", "urlIAPTrack", "urlLogRoleLogin", "urlLogRoleCreate", "androidPKey", "isShowQuickPlay", "isShowLoginFB", "isShowLoginGG", "forceQuickPlay", "environment", "linkWeb", "dataWeb", "vipMemberLink", "inputRegister", "", "Lonline/cmn/sdk/data/model/InputRegisterModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDomainApi$annotations", "()V", "getDomainApi", "()Ljava/lang/String;", "getUrlLogin$annotations", "getUrlLogin", "getUrlLoginQuickDevice$annotations", "getUrlLoginQuickDevice", "getUrlRegister$annotations", "getUrlRegister", "getUrlSynQuickDevice$annotations", "getUrlSynQuickDevice", "getUrlGetUserToken$annotations", "getUrlGetUserToken", "getUrlLogoutToken$annotations", "getUrlLogoutToken", "getUrlLostPassword$annotations", "getUrlLostPassword", "getUrlFBAccessToken$annotations", "getUrlFBAccessToken", "getUrlGGAccessToken$annotations", "getUrlGGAccessToken", "getUrlIAPDefinePackage$annotations", "getUrlIAPDefinePackage", "getUrlIAPCreateTrans$annotations", "getUrlIAPCreateTrans", "getUrlIAPChargeToGame$annotations", "getUrlIAPChargeToGame", "getUrlIAPTrack$annotations", "getUrlIAPTrack", "getUrlLogRoleLogin$annotations", "getUrlLogRoleLogin", "getUrlLogRoleCreate$annotations", "getUrlLogRoleCreate", "getAndroidPKey$annotations", "getAndroidPKey", "isShowQuickPlay$annotations", "isShowLoginFB$annotations", "isShowLoginGG$annotations", "getForceQuickPlay$annotations", "getForceQuickPlay", "getEnvironment$annotations", "getEnvironment", "getLinkWeb$annotations", "getLinkWeb", "getDataWeb$annotations", "getDataWeb", "getVipMemberLink$annotations", "getVipMemberLink", "getInputRegister$annotations", "getInputRegister", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class ConfigModel {
    private final String androidPKey;
    private final String dataWeb;
    private final String domainApi;
    private final String environment;
    private final String forceQuickPlay;
    private final List<InputRegisterModel> inputRegister;
    private final String isShowLoginFB;
    private final String isShowLoginGG;
    private final String isShowQuickPlay;
    private final String linkWeb;
    private final String urlFBAccessToken;
    private final String urlGGAccessToken;
    private final String urlGetUserToken;
    private final String urlIAPChargeToGame;
    private final String urlIAPCreateTrans;
    private final String urlIAPDefinePackage;
    private final String urlIAPTrack;
    private final String urlLogRoleCreate;
    private final String urlLogRoleLogin;
    private final String urlLogin;
    private final String urlLoginQuickDevice;
    private final String urlLogoutToken;
    private final String urlLostPassword;
    private final String urlRegister;
    private final String urlSynQuickDevice;
    private final String vipMemberLink;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: online.cmn.sdk.data.model.ConfigModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConfigModel._childSerializers$_anonymous_();
        }
    })};

    public ConfigModel() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 67108863, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(InputRegisterModel$$serializer.INSTANCE);
    }

    @SerialName("Android_PKey")
    public static /* synthetic */ void getAndroidPKey$annotations() {
    }

    @SerialName("dataWeb")
    public static /* synthetic */ void getDataWeb$annotations() {
    }

    @SerialName("DomainAPI")
    public static /* synthetic */ void getDomainApi$annotations() {
    }

    @SerialName("environment")
    public static /* synthetic */ void getEnvironment$annotations() {
    }

    @SerialName("force_quick_play")
    public static /* synthetic */ void getForceQuickPlay$annotations() {
    }

    @SerialName("InputRegister")
    public static /* synthetic */ void getInputRegister$annotations() {
    }

    @SerialName("linkWeb")
    public static /* synthetic */ void getLinkWeb$annotations() {
    }

    @SerialName("URL_FBAccessToken")
    public static /* synthetic */ void getUrlFBAccessToken$annotations() {
    }

    @SerialName("URL_GGAccessToken")
    public static /* synthetic */ void getUrlGGAccessToken$annotations() {
    }

    @SerialName("URL_GetUserToken")
    public static /* synthetic */ void getUrlGetUserToken$annotations() {
    }

    @SerialName("URL_IAP_ChargeToGame")
    public static /* synthetic */ void getUrlIAPChargeToGame$annotations() {
    }

    @SerialName("URL_IAP_CreateTrans")
    public static /* synthetic */ void getUrlIAPCreateTrans$annotations() {
    }

    @SerialName("URL_IAP_DefinePackage")
    public static /* synthetic */ void getUrlIAPDefinePackage$annotations() {
    }

    @SerialName("URL_IAP_Track")
    public static /* synthetic */ void getUrlIAPTrack$annotations() {
    }

    @SerialName("URL_LOGSINGAME_Create")
    public static /* synthetic */ void getUrlLogRoleCreate$annotations() {
    }

    @SerialName("URL_LOGSINGAME_Login")
    public static /* synthetic */ void getUrlLogRoleLogin$annotations() {
    }

    @SerialName("URL_Login")
    public static /* synthetic */ void getUrlLogin$annotations() {
    }

    @SerialName("URL_LoginQuickDevice")
    public static /* synthetic */ void getUrlLoginQuickDevice$annotations() {
    }

    @SerialName("URL_LogoutToken")
    public static /* synthetic */ void getUrlLogoutToken$annotations() {
    }

    @SerialName("URL_LostPassword")
    public static /* synthetic */ void getUrlLostPassword$annotations() {
    }

    @SerialName("URL_Register")
    public static /* synthetic */ void getUrlRegister$annotations() {
    }

    @SerialName("URL_SynQuickDevice")
    public static /* synthetic */ void getUrlSynQuickDevice$annotations() {
    }

    @SerialName("vip_member_link")
    public static /* synthetic */ void getVipMemberLink$annotations() {
    }

    @SerialName("show_login_with_FB")
    public static /* synthetic */ void isShowLoginFB$annotations() {
    }

    @SerialName("show_login_with_GG")
    public static /* synthetic */ void isShowLoginGG$annotations() {
    }

    @SerialName("show_quick_play")
    public static /* synthetic */ void isShowQuickPlay$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDomainApi() {
        return this.domainApi;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUrlGGAccessToken() {
        return this.urlGGAccessToken;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUrlIAPDefinePackage() {
        return this.urlIAPDefinePackage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUrlIAPCreateTrans() {
        return this.urlIAPCreateTrans;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUrlIAPChargeToGame() {
        return this.urlIAPChargeToGame;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getUrlIAPTrack() {
        return this.urlIAPTrack;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUrlLogRoleLogin() {
        return this.urlLogRoleLogin;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getUrlLogRoleCreate() {
        return this.urlLogRoleCreate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAndroidPKey() {
        return this.androidPKey;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getIsShowQuickPlay() {
        return this.isShowQuickPlay;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getIsShowLoginFB() {
        return this.isShowLoginFB;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrlLogin() {
        return this.urlLogin;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getIsShowLoginGG() {
        return this.isShowLoginGG;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getForceQuickPlay() {
        return this.forceQuickPlay;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getLinkWeb() {
        return this.linkWeb;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getDataWeb() {
        return this.dataWeb;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getVipMemberLink() {
        return this.vipMemberLink;
    }

    public final List<InputRegisterModel> component26() {
        return this.inputRegister;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrlLoginQuickDevice() {
        return this.urlLoginQuickDevice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrlRegister() {
        return this.urlRegister;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrlSynQuickDevice() {
        return this.urlSynQuickDevice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrlGetUserToken() {
        return this.urlGetUserToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrlLogoutToken() {
        return this.urlLogoutToken;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrlLostPassword() {
        return this.urlLostPassword;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUrlFBAccessToken() {
        return this.urlFBAccessToken;
    }

    public final ConfigModel copy(String domainApi, String urlLogin, String urlLoginQuickDevice, String urlRegister, String urlSynQuickDevice, String urlGetUserToken, String urlLogoutToken, String urlLostPassword, String urlFBAccessToken, String urlGGAccessToken, String urlIAPDefinePackage, String urlIAPCreateTrans, String urlIAPChargeToGame, String urlIAPTrack, String urlLogRoleLogin, String urlLogRoleCreate, String androidPKey, String isShowQuickPlay, String isShowLoginFB, String isShowLoginGG, String forceQuickPlay, String environment, String linkWeb, String dataWeb, String vipMemberLink, List<InputRegisterModel> inputRegister) {
        Intrinsics.checkNotNullParameter(domainApi, "domainApi");
        Intrinsics.checkNotNullParameter(urlLogin, "urlLogin");
        Intrinsics.checkNotNullParameter(urlLoginQuickDevice, "urlLoginQuickDevice");
        Intrinsics.checkNotNullParameter(urlRegister, "urlRegister");
        Intrinsics.checkNotNullParameter(urlSynQuickDevice, "urlSynQuickDevice");
        Intrinsics.checkNotNullParameter(urlGetUserToken, "urlGetUserToken");
        Intrinsics.checkNotNullParameter(urlLogoutToken, "urlLogoutToken");
        Intrinsics.checkNotNullParameter(urlLostPassword, "urlLostPassword");
        Intrinsics.checkNotNullParameter(urlFBAccessToken, "urlFBAccessToken");
        Intrinsics.checkNotNullParameter(urlGGAccessToken, "urlGGAccessToken");
        Intrinsics.checkNotNullParameter(urlIAPDefinePackage, "urlIAPDefinePackage");
        Intrinsics.checkNotNullParameter(urlIAPCreateTrans, "urlIAPCreateTrans");
        Intrinsics.checkNotNullParameter(urlIAPChargeToGame, "urlIAPChargeToGame");
        Intrinsics.checkNotNullParameter(urlIAPTrack, "urlIAPTrack");
        Intrinsics.checkNotNullParameter(urlLogRoleLogin, "urlLogRoleLogin");
        Intrinsics.checkNotNullParameter(urlLogRoleCreate, "urlLogRoleCreate");
        Intrinsics.checkNotNullParameter(androidPKey, "androidPKey");
        Intrinsics.checkNotNullParameter(isShowQuickPlay, "isShowQuickPlay");
        Intrinsics.checkNotNullParameter(isShowLoginFB, "isShowLoginFB");
        Intrinsics.checkNotNullParameter(isShowLoginGG, "isShowLoginGG");
        Intrinsics.checkNotNullParameter(forceQuickPlay, "forceQuickPlay");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(linkWeb, "linkWeb");
        Intrinsics.checkNotNullParameter(dataWeb, "dataWeb");
        Intrinsics.checkNotNullParameter(vipMemberLink, "vipMemberLink");
        Intrinsics.checkNotNullParameter(inputRegister, "inputRegister");
        return new ConfigModel(domainApi, urlLogin, urlLoginQuickDevice, urlRegister, urlSynQuickDevice, urlGetUserToken, urlLogoutToken, urlLostPassword, urlFBAccessToken, urlGGAccessToken, urlIAPDefinePackage, urlIAPCreateTrans, urlIAPChargeToGame, urlIAPTrack, urlLogRoleLogin, urlLogRoleCreate, androidPKey, isShowQuickPlay, isShowLoginFB, isShowLoginGG, forceQuickPlay, environment, linkWeb, dataWeb, vipMemberLink, inputRegister);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigModel)) {
            return false;
        }
        ConfigModel configModel = (ConfigModel) other;
        return Intrinsics.areEqual(this.domainApi, configModel.domainApi) && Intrinsics.areEqual(this.urlLogin, configModel.urlLogin) && Intrinsics.areEqual(this.urlLoginQuickDevice, configModel.urlLoginQuickDevice) && Intrinsics.areEqual(this.urlRegister, configModel.urlRegister) && Intrinsics.areEqual(this.urlSynQuickDevice, configModel.urlSynQuickDevice) && Intrinsics.areEqual(this.urlGetUserToken, configModel.urlGetUserToken) && Intrinsics.areEqual(this.urlLogoutToken, configModel.urlLogoutToken) && Intrinsics.areEqual(this.urlLostPassword, configModel.urlLostPassword) && Intrinsics.areEqual(this.urlFBAccessToken, configModel.urlFBAccessToken) && Intrinsics.areEqual(this.urlGGAccessToken, configModel.urlGGAccessToken) && Intrinsics.areEqual(this.urlIAPDefinePackage, configModel.urlIAPDefinePackage) && Intrinsics.areEqual(this.urlIAPCreateTrans, configModel.urlIAPCreateTrans) && Intrinsics.areEqual(this.urlIAPChargeToGame, configModel.urlIAPChargeToGame) && Intrinsics.areEqual(this.urlIAPTrack, configModel.urlIAPTrack) && Intrinsics.areEqual(this.urlLogRoleLogin, configModel.urlLogRoleLogin) && Intrinsics.areEqual(this.urlLogRoleCreate, configModel.urlLogRoleCreate) && Intrinsics.areEqual(this.androidPKey, configModel.androidPKey) && Intrinsics.areEqual(this.isShowQuickPlay, configModel.isShowQuickPlay) && Intrinsics.areEqual(this.isShowLoginFB, configModel.isShowLoginFB) && Intrinsics.areEqual(this.isShowLoginGG, configModel.isShowLoginGG) && Intrinsics.areEqual(this.forceQuickPlay, configModel.forceQuickPlay) && Intrinsics.areEqual(this.environment, configModel.environment) && Intrinsics.areEqual(this.linkWeb, configModel.linkWeb) && Intrinsics.areEqual(this.dataWeb, configModel.dataWeb) && Intrinsics.areEqual(this.vipMemberLink, configModel.vipMemberLink) && Intrinsics.areEqual(this.inputRegister, configModel.inputRegister);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((this.domainApi.hashCode() * 31) + this.urlLogin.hashCode()) * 31) + this.urlLoginQuickDevice.hashCode()) * 31) + this.urlRegister.hashCode()) * 31) + this.urlSynQuickDevice.hashCode()) * 31) + this.urlGetUserToken.hashCode()) * 31) + this.urlLogoutToken.hashCode()) * 31) + this.urlLostPassword.hashCode()) * 31) + this.urlFBAccessToken.hashCode()) * 31) + this.urlGGAccessToken.hashCode()) * 31) + this.urlIAPDefinePackage.hashCode()) * 31) + this.urlIAPCreateTrans.hashCode()) * 31) + this.urlIAPChargeToGame.hashCode()) * 31) + this.urlIAPTrack.hashCode()) * 31) + this.urlLogRoleLogin.hashCode()) * 31) + this.urlLogRoleCreate.hashCode()) * 31) + this.androidPKey.hashCode()) * 31) + this.isShowQuickPlay.hashCode()) * 31) + this.isShowLoginFB.hashCode()) * 31) + this.isShowLoginGG.hashCode()) * 31) + this.forceQuickPlay.hashCode()) * 31) + this.environment.hashCode()) * 31) + this.linkWeb.hashCode()) * 31) + this.dataWeb.hashCode()) * 31) + this.vipMemberLink.hashCode()) * 31) + this.inputRegister.hashCode();
    }

    public String toString() {
        return "ConfigModel(domainApi=" + this.domainApi + ", urlLogin=" + this.urlLogin + ", urlLoginQuickDevice=" + this.urlLoginQuickDevice + ", urlRegister=" + this.urlRegister + ", urlSynQuickDevice=" + this.urlSynQuickDevice + ", urlGetUserToken=" + this.urlGetUserToken + ", urlLogoutToken=" + this.urlLogoutToken + ", urlLostPassword=" + this.urlLostPassword + ", urlFBAccessToken=" + this.urlFBAccessToken + ", urlGGAccessToken=" + this.urlGGAccessToken + ", urlIAPDefinePackage=" + this.urlIAPDefinePackage + ", urlIAPCreateTrans=" + this.urlIAPCreateTrans + ", urlIAPChargeToGame=" + this.urlIAPChargeToGame + ", urlIAPTrack=" + this.urlIAPTrack + ", urlLogRoleLogin=" + this.urlLogRoleLogin + ", urlLogRoleCreate=" + this.urlLogRoleCreate + ", androidPKey=" + this.androidPKey + ", isShowQuickPlay=" + this.isShowQuickPlay + ", isShowLoginFB=" + this.isShowLoginFB + ", isShowLoginGG=" + this.isShowLoginGG + ", forceQuickPlay=" + this.forceQuickPlay + ", environment=" + this.environment + ", linkWeb=" + this.linkWeb + ", dataWeb=" + this.dataWeb + ", vipMemberLink=" + this.vipMemberLink + ", inputRegister=" + this.inputRegister + ")";
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/ConfigModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/ConfigModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ConfigModel> serializer() {
            return ConfigModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ConfigModel(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.domainApi = "";
        } else {
            this.domainApi = str;
        }
        if ((i & 2) == 0) {
            this.urlLogin = "";
        } else {
            this.urlLogin = str2;
        }
        if ((i & 4) == 0) {
            this.urlLoginQuickDevice = "";
        } else {
            this.urlLoginQuickDevice = str3;
        }
        if ((i & 8) == 0) {
            this.urlRegister = "";
        } else {
            this.urlRegister = str4;
        }
        if ((i & 16) == 0) {
            this.urlSynQuickDevice = "";
        } else {
            this.urlSynQuickDevice = str5;
        }
        if ((i & 32) == 0) {
            this.urlGetUserToken = "";
        } else {
            this.urlGetUserToken = str6;
        }
        if ((i & 64) == 0) {
            this.urlLogoutToken = "";
        } else {
            this.urlLogoutToken = str7;
        }
        if ((i & 128) == 0) {
            this.urlLostPassword = "";
        } else {
            this.urlLostPassword = str8;
        }
        if ((i & 256) == 0) {
            this.urlFBAccessToken = "";
        } else {
            this.urlFBAccessToken = str9;
        }
        if ((i & 512) == 0) {
            this.urlGGAccessToken = "";
        } else {
            this.urlGGAccessToken = str10;
        }
        if ((i & 1024) == 0) {
            this.urlIAPDefinePackage = "";
        } else {
            this.urlIAPDefinePackage = str11;
        }
        if ((i & 2048) == 0) {
            this.urlIAPCreateTrans = "";
        } else {
            this.urlIAPCreateTrans = str12;
        }
        if ((i & 4096) == 0) {
            this.urlIAPChargeToGame = "";
        } else {
            this.urlIAPChargeToGame = str13;
        }
        if ((i & 8192) == 0) {
            this.urlIAPTrack = "";
        } else {
            this.urlIAPTrack = str14;
        }
        if ((i & 16384) == 0) {
            this.urlLogRoleLogin = "";
        } else {
            this.urlLogRoleLogin = str15;
        }
        if ((32768 & i) == 0) {
            this.urlLogRoleCreate = "";
        } else {
            this.urlLogRoleCreate = str16;
        }
        if ((65536 & i) == 0) {
            this.androidPKey = "";
        } else {
            this.androidPKey = str17;
        }
        if ((131072 & i) == 0) {
            this.isShowQuickPlay = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.isShowQuickPlay = str18;
        }
        if ((262144 & i) == 0) {
            this.isShowLoginFB = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.isShowLoginFB = str19;
        }
        if ((524288 & i) == 0) {
            this.isShowLoginGG = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.isShowLoginGG = str20;
        }
        if ((1048576 & i) == 0) {
            this.forceQuickPlay = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.forceQuickPlay = str21;
        }
        if ((2097152 & i) == 0) {
            this.environment = "";
        } else {
            this.environment = str22;
        }
        if ((4194304 & i) == 0) {
            this.linkWeb = "";
        } else {
            this.linkWeb = str23;
        }
        if ((8388608 & i) == 0) {
            this.dataWeb = "";
        } else {
            this.dataWeb = str24;
        }
        if ((16777216 & i) == 0) {
            this.vipMemberLink = "";
        } else {
            this.vipMemberLink = str25;
        }
        this.inputRegister = (i & Define.SETTING_MAP_IMG_MINI) == 0 ? CollectionsKt.emptyList() : list;
    }

    public ConfigModel(String domainApi, String urlLogin, String urlLoginQuickDevice, String urlRegister, String urlSynQuickDevice, String urlGetUserToken, String urlLogoutToken, String urlLostPassword, String urlFBAccessToken, String urlGGAccessToken, String urlIAPDefinePackage, String urlIAPCreateTrans, String urlIAPChargeToGame, String urlIAPTrack, String urlLogRoleLogin, String urlLogRoleCreate, String androidPKey, String isShowQuickPlay, String isShowLoginFB, String isShowLoginGG, String forceQuickPlay, String environment, String linkWeb, String dataWeb, String vipMemberLink, List<InputRegisterModel> inputRegister) {
        Intrinsics.checkNotNullParameter(domainApi, "domainApi");
        Intrinsics.checkNotNullParameter(urlLogin, "urlLogin");
        Intrinsics.checkNotNullParameter(urlLoginQuickDevice, "urlLoginQuickDevice");
        Intrinsics.checkNotNullParameter(urlRegister, "urlRegister");
        Intrinsics.checkNotNullParameter(urlSynQuickDevice, "urlSynQuickDevice");
        Intrinsics.checkNotNullParameter(urlGetUserToken, "urlGetUserToken");
        Intrinsics.checkNotNullParameter(urlLogoutToken, "urlLogoutToken");
        Intrinsics.checkNotNullParameter(urlLostPassword, "urlLostPassword");
        Intrinsics.checkNotNullParameter(urlFBAccessToken, "urlFBAccessToken");
        Intrinsics.checkNotNullParameter(urlGGAccessToken, "urlGGAccessToken");
        Intrinsics.checkNotNullParameter(urlIAPDefinePackage, "urlIAPDefinePackage");
        Intrinsics.checkNotNullParameter(urlIAPCreateTrans, "urlIAPCreateTrans");
        Intrinsics.checkNotNullParameter(urlIAPChargeToGame, "urlIAPChargeToGame");
        Intrinsics.checkNotNullParameter(urlIAPTrack, "urlIAPTrack");
        Intrinsics.checkNotNullParameter(urlLogRoleLogin, "urlLogRoleLogin");
        Intrinsics.checkNotNullParameter(urlLogRoleCreate, "urlLogRoleCreate");
        Intrinsics.checkNotNullParameter(androidPKey, "androidPKey");
        Intrinsics.checkNotNullParameter(isShowQuickPlay, "isShowQuickPlay");
        Intrinsics.checkNotNullParameter(isShowLoginFB, "isShowLoginFB");
        Intrinsics.checkNotNullParameter(isShowLoginGG, "isShowLoginGG");
        Intrinsics.checkNotNullParameter(forceQuickPlay, "forceQuickPlay");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(linkWeb, "linkWeb");
        Intrinsics.checkNotNullParameter(dataWeb, "dataWeb");
        Intrinsics.checkNotNullParameter(vipMemberLink, "vipMemberLink");
        Intrinsics.checkNotNullParameter(inputRegister, "inputRegister");
        this.domainApi = domainApi;
        this.urlLogin = urlLogin;
        this.urlLoginQuickDevice = urlLoginQuickDevice;
        this.urlRegister = urlRegister;
        this.urlSynQuickDevice = urlSynQuickDevice;
        this.urlGetUserToken = urlGetUserToken;
        this.urlLogoutToken = urlLogoutToken;
        this.urlLostPassword = urlLostPassword;
        this.urlFBAccessToken = urlFBAccessToken;
        this.urlGGAccessToken = urlGGAccessToken;
        this.urlIAPDefinePackage = urlIAPDefinePackage;
        this.urlIAPCreateTrans = urlIAPCreateTrans;
        this.urlIAPChargeToGame = urlIAPChargeToGame;
        this.urlIAPTrack = urlIAPTrack;
        this.urlLogRoleLogin = urlLogRoleLogin;
        this.urlLogRoleCreate = urlLogRoleCreate;
        this.androidPKey = androidPKey;
        this.isShowQuickPlay = isShowQuickPlay;
        this.isShowLoginFB = isShowLoginFB;
        this.isShowLoginGG = isShowLoginGG;
        this.forceQuickPlay = forceQuickPlay;
        this.environment = environment;
        this.linkWeb = linkWeb;
        this.dataWeb = dataWeb;
        this.vipMemberLink = vipMemberLink;
        this.inputRegister = inputRegister;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(ConfigModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.domainApi, "")) {
            output.encodeStringElement(serialDesc, 0, self.domainApi);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.urlLogin, "")) {
            output.encodeStringElement(serialDesc, 1, self.urlLogin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.urlLoginQuickDevice, "")) {
            output.encodeStringElement(serialDesc, 2, self.urlLoginQuickDevice);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.urlRegister, "")) {
            output.encodeStringElement(serialDesc, 3, self.urlRegister);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.urlSynQuickDevice, "")) {
            output.encodeStringElement(serialDesc, 4, self.urlSynQuickDevice);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.urlGetUserToken, "")) {
            output.encodeStringElement(serialDesc, 5, self.urlGetUserToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.urlLogoutToken, "")) {
            output.encodeStringElement(serialDesc, 6, self.urlLogoutToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.urlLostPassword, "")) {
            output.encodeStringElement(serialDesc, 7, self.urlLostPassword);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.urlFBAccessToken, "")) {
            output.encodeStringElement(serialDesc, 8, self.urlFBAccessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.urlGGAccessToken, "")) {
            output.encodeStringElement(serialDesc, 9, self.urlGGAccessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.urlIAPDefinePackage, "")) {
            output.encodeStringElement(serialDesc, 10, self.urlIAPDefinePackage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.urlIAPCreateTrans, "")) {
            output.encodeStringElement(serialDesc, 11, self.urlIAPCreateTrans);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.urlIAPChargeToGame, "")) {
            output.encodeStringElement(serialDesc, 12, self.urlIAPChargeToGame);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.urlIAPTrack, "")) {
            output.encodeStringElement(serialDesc, 13, self.urlIAPTrack);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || !Intrinsics.areEqual(self.urlLogRoleLogin, "")) {
            output.encodeStringElement(serialDesc, 14, self.urlLogRoleLogin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.urlLogRoleCreate, "")) {
            output.encodeStringElement(serialDesc, 15, self.urlLogRoleCreate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || !Intrinsics.areEqual(self.androidPKey, "")) {
            output.encodeStringElement(serialDesc, 16, self.androidPKey);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || !Intrinsics.areEqual(self.isShowQuickPlay, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 17, self.isShowQuickPlay);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || !Intrinsics.areEqual(self.isShowLoginFB, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 18, self.isShowLoginFB);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || !Intrinsics.areEqual(self.isShowLoginGG, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 19, self.isShowLoginGG);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || !Intrinsics.areEqual(self.forceQuickPlay, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 20, self.forceQuickPlay);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || !Intrinsics.areEqual(self.environment, "")) {
            output.encodeStringElement(serialDesc, 21, self.environment);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || !Intrinsics.areEqual(self.linkWeb, "")) {
            output.encodeStringElement(serialDesc, 22, self.linkWeb);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || !Intrinsics.areEqual(self.dataWeb, "")) {
            output.encodeStringElement(serialDesc, 23, self.dataWeb);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || !Intrinsics.areEqual(self.vipMemberLink, "")) {
            output.encodeStringElement(serialDesc, 24, self.vipMemberLink);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 25) && Intrinsics.areEqual(self.inputRegister, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 25, lazyArr[25].getValue(), self.inputRegister);
    }

    public /* synthetic */ ConfigModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (i & 32768) != 0 ? "" : str16, (i & 65536) != 0 ? "" : str17, (i & 131072) != 0 ? AppEventsConstants.EVENT_PARAM_VALUE_NO : str18, (i & 262144) != 0 ? AppEventsConstants.EVENT_PARAM_VALUE_NO : str19, (i & 524288) != 0 ? AppEventsConstants.EVENT_PARAM_VALUE_NO : str20, (i & 1048576) == 0 ? str21 : AppEventsConstants.EVENT_PARAM_VALUE_NO, (i & 2097152) != 0 ? "" : str22, (i & 4194304) != 0 ? "" : str23, (i & 8388608) != 0 ? "" : str24, (i & 16777216) != 0 ? "" : str25, (i & Define.SETTING_MAP_IMG_MINI) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getDomainApi() {
        return this.domainApi;
    }

    public final String getUrlLogin() {
        return this.urlLogin;
    }

    public final String getUrlLoginQuickDevice() {
        return this.urlLoginQuickDevice;
    }

    public final String getUrlRegister() {
        return this.urlRegister;
    }

    public final String getUrlSynQuickDevice() {
        return this.urlSynQuickDevice;
    }

    public final String getUrlGetUserToken() {
        return this.urlGetUserToken;
    }

    public final String getUrlLogoutToken() {
        return this.urlLogoutToken;
    }

    public final String getUrlLostPassword() {
        return this.urlLostPassword;
    }

    public final String getUrlFBAccessToken() {
        return this.urlFBAccessToken;
    }

    public final String getUrlGGAccessToken() {
        return this.urlGGAccessToken;
    }

    public final String getUrlIAPDefinePackage() {
        return this.urlIAPDefinePackage;
    }

    public final String getUrlIAPCreateTrans() {
        return this.urlIAPCreateTrans;
    }

    public final String getUrlIAPChargeToGame() {
        return this.urlIAPChargeToGame;
    }

    public final String getUrlIAPTrack() {
        return this.urlIAPTrack;
    }

    public final String getUrlLogRoleLogin() {
        return this.urlLogRoleLogin;
    }

    public final String getUrlLogRoleCreate() {
        return this.urlLogRoleCreate;
    }

    public final String getAndroidPKey() {
        return this.androidPKey;
    }

    public final String isShowQuickPlay() {
        return this.isShowQuickPlay;
    }

    public final String isShowLoginFB() {
        return this.isShowLoginFB;
    }

    public final String isShowLoginGG() {
        return this.isShowLoginGG;
    }

    public final String getForceQuickPlay() {
        return this.forceQuickPlay;
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public final String getLinkWeb() {
        return this.linkWeb;
    }

    public final String getDataWeb() {
        return this.dataWeb;
    }

    public final String getVipMemberLink() {
        return this.vipMemberLink;
    }

    public final List<InputRegisterModel> getInputRegister() {
        return this.inputRegister;
    }
}
