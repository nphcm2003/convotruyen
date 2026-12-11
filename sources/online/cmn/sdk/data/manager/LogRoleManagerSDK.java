package online.cmn.sdk.data.manager;

import android.content.Context;
import android.util.Log;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataLogRolePostAPI;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;

/* JADX INFO: compiled from: LogRoleManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t¨\u0006\r"}, d2 = {"Lonline/cmn/sdk/data/manager/LogRoleManagerSDK;", "", "<init>", "()V", "postLogRole", "", "context", "Landroid/content/Context;", "url", "", "roleId", "roleName", "serverId", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LogRoleManagerSDK {
    public static final LogRoleManagerSDK INSTANCE = new LogRoleManagerSDK();

    private LogRoleManagerSDK() {
    }

    public final void postLogRole(Context context, String url, String roleId, String roleName, String serverId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        try {
            UserModel user = new UserManagerSDK(context).getUser();
            if (user != null) {
                String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                String string = context.getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new LogRoleManagerSDK$postLogRole$1$1(new DataLogRolePostAPI(url, string, user.getUserId(), roleId, roleName, serverId, "android", AppFuncSDKKt.getMyDeviceId(context), timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeLogRole(context, AppFuncSDKKt.checkNull(user.getUserId()), AppFuncSDKKt.getMyDeviceId(context), timeToNumber)), null), 3, null) != null) {
                    return;
                }
            }
            LogRoleManagerSDK logRoleManagerSDK = this;
            Integer.valueOf(Log.e(ConstantSDK.LOG_TAG_ERROR, "getUser = null"));
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }
}
