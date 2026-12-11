package online.cmn.sdk.utils.internet;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0014\u001a\u00020\rH\u0014J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\rH\u0003J\b\u0010\u0017\u001a\u00020\rH\u0003J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lonline/cmn/sdk/utils/internet/ConnectionLiveData;", "Landroidx/lifecycle/LiveData;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "networkReceiver", "online/cmn/sdk/utils/internet/ConnectionLiveData$networkReceiver$1", "Lonline/cmn/sdk/utils/internet/ConnectionLiveData$networkReceiver$1;", "updateConnection", "", "connectivityManager", "Landroid/net/ConnectivityManager;", "connectivityManagerCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkRequestBuilder", "Landroid/net/NetworkRequest$Builder;", "onActive", "onInactive", "lollipopNetworkAvailableRequest", "marshmallowNetworkAvailableRequest", "getConnectivityLollipopManagerCallback", "getConnectivityMarshmallowManagerCallback", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionLiveData extends LiveData<Boolean> {
    private ConnectivityManager connectivityManager;
    private ConnectivityManager.NetworkCallback connectivityManagerCallback;
    private final Context context;
    private final ConnectionLiveData$networkReceiver$1 networkReceiver;
    private final NetworkRequest.Builder networkRequestBuilder;

    /* JADX WARN: Type inference failed for: r0v1, types: [online.cmn.sdk.utils.internet.ConnectionLiveData$networkReceiver$1] */
    public ConnectionLiveData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.networkReceiver = new BroadcastReceiver() { // from class: online.cmn.sdk.utils.internet.ConnectionLiveData$networkReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.this$0.updateConnection();
            }
        };
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        NetworkRequest.Builder builderAddTransportType = new NetworkRequest.Builder().addTransportType(0).addTransportType(1);
        Intrinsics.checkNotNullExpressionValue(builderAddTransportType, "addTransportType(...)");
        this.networkRequestBuilder = builderAddTransportType;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void updateConnection() {
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        boolean z = false;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z = true;
        }
        postValue(Boolean.valueOf(z));
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        super.onActive();
        updateConnection();
        if (Build.VERSION.SDK_INT >= 24) {
            this.connectivityManager.registerDefaultNetworkCallback(getConnectivityMarshmallowManagerCallback());
        } else {
            marshmallowNetworkAvailableRequest();
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void onInactive() {
        super.onInactive();
        ConnectivityManager connectivityManager = this.connectivityManager;
        ConnectivityManager.NetworkCallback networkCallback = this.connectivityManagerCallback;
        if (networkCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectivityManagerCallback");
            networkCallback = null;
        }
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }

    private final void lollipopNetworkAvailableRequest() {
        this.connectivityManager.registerNetworkCallback(this.networkRequestBuilder.build(), getConnectivityLollipopManagerCallback());
    }

    private final void marshmallowNetworkAvailableRequest() {
        this.connectivityManager.registerNetworkCallback(this.networkRequestBuilder.build(), getConnectivityMarshmallowManagerCallback());
    }

    private final ConnectivityManager.NetworkCallback getConnectivityLollipopManagerCallback() {
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: online.cmn.sdk.utils.internet.ConnectionLiveData.getConnectivityLollipopManagerCallback.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                ConnectionLiveData.this.postValue(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                ConnectionLiveData.this.postValue(false);
            }
        };
        this.connectivityManagerCallback = networkCallback;
        return networkCallback;
    }

    private final ConnectivityManager.NetworkCallback getConnectivityMarshmallowManagerCallback() {
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: online.cmn.sdk.utils.internet.ConnectionLiveData.getConnectivityMarshmallowManagerCallback.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                Intrinsics.checkNotNullParameter(network, "network");
                Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                ConnectionLiveData connectionLiveData = ConnectionLiveData.this;
                if (networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                    connectionLiveData.postValue(true);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                ConnectionLiveData.this.postValue(false);
            }
        };
        this.connectivityManagerCallback = networkCallback;
        return networkCallback;
    }
}
