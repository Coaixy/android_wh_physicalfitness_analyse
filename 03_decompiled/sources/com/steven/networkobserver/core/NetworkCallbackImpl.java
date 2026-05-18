package com.steven.networkobserver.core;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.RequiresApi;
import com.amap.api.col.p0003nsl.nt;
import com.steven.networkobserver.bean.NetworkType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@RequiresApi(api = 21)
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B*\b\u0002\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\u0010\tJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/steven/networkobserver/core/NetworkCallbackImpl;", "Landroid/net/ConnectivityManager$NetworkCallback;", "onNetworkChange", "Lkotlin/Function1;", "Lcom/steven/networkobserver/bean/NetworkType;", "Lkotlin/ParameterName;", "name", "type", "", "(Lkotlin/jvm/functions/Function1;)V", "cache", "onCapabilitiesChanged", "network", "Landroid/net/Network;", "networkCapabilities", "Landroid/net/NetworkCapabilities;", "onLost", "Companion", "networkobserver_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NetworkCallbackImpl extends ConnectivityManager.NetworkCallback {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile NetworkCallbackImpl instance;
    private NetworkType cache;
    private final Function1<NetworkType, Unit> onNetworkChange;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0005\u001a\u00020\u00042!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/steven/networkobserver/core/NetworkCallbackImpl$Companion;", "", "()V", "instance", "Lcom/steven/networkobserver/core/NetworkCallbackImpl;", "getDefault", nt.i, "Lkotlin/Function1;", "Lcom/steven/networkobserver/bean/NetworkType;", "Lkotlin/ParameterName;", "name", "type", "", "networkobserver_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final NetworkCallbackImpl getDefault(@NotNull Function1<? super NetworkType, Unit> f) {
            Intrinsics.checkParameterIsNotNull(f, "f");
            NetworkCallbackImpl networkCallbackImpl = NetworkCallbackImpl.instance;
            if (networkCallbackImpl == null) {
                synchronized (this) {
                    networkCallbackImpl = NetworkCallbackImpl.instance;
                    if (networkCallbackImpl == null) {
                        networkCallbackImpl = new NetworkCallbackImpl(f, null);
                        NetworkCallbackImpl.instance = networkCallbackImpl;
                    }
                }
            }
            return networkCallbackImpl;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ NetworkCallbackImpl(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
        Intrinsics.checkParameterIsNotNull(network, "network");
        Intrinsics.checkParameterIsNotNull(networkCapabilities, "networkCapabilities");
        super.onCapabilitiesChanged(network, networkCapabilities);
        if (networkCapabilities.hasCapability(16)) {
            if (networkCapabilities.hasTransport(1)) {
                NetworkType networkType = this.cache;
                NetworkType networkType2 = NetworkType.WIFI;
                if (networkType != networkType2) {
                    this.cache = networkType2;
                    this.onNetworkChange.invoke(networkType2);
                    return;
                }
                return;
            }
            NetworkType networkType3 = this.cache;
            NetworkType networkType4 = NetworkType.MOBILE;
            if (networkType3 != networkType4) {
                this.cache = networkType4;
                this.onNetworkChange.invoke(networkType4);
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(@NotNull Network network) {
        Intrinsics.checkParameterIsNotNull(network, "network");
        super.onLost(network);
        NetworkType networkType = this.cache;
        NetworkType networkType2 = NetworkType.NONE;
        if (networkType != networkType2) {
            this.cache = networkType2;
            this.onNetworkChange.invoke(networkType2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NetworkCallbackImpl(Function1<? super NetworkType, Unit> function1) {
        this.onNetworkChange = function1;
    }
}
