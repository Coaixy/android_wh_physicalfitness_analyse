package com.steven.networkobserver.core;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.amap.api.col.p0003nsl.nt;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.igexin.sdk.PushConsts;
import com.steven.networkobserver.NetworkUtilKt;
import com.steven.networkobserver.bean.NetworkType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B*\b\u0016\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\u0010\tB\u0005¢\u0006\u0002\u0010\nJ\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/steven/networkobserver/core/NetworkReceiver;", "Landroid/content/BroadcastReceiver;", nt.i, "Lkotlin/Function1;", "Lcom/steven/networkobserver/bean/NetworkType;", "Lkotlin/ParameterName;", "name", "type", "", "(Lkotlin/jvm/functions/Function1;)V", "()V", "cache", "onNetworkChange", "onReceive", "context", "Landroid/content/Context;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "networkobserver_release"}, k = 1, mv = {1, 1, 16})
@TargetApi(19)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NetworkReceiver extends BroadcastReceiver {
    private NetworkType cache;
    private Function1<? super NetworkType, Unit> onNetworkChange;

    public NetworkReceiver() {
        this.onNetworkChange = new Function1<NetworkType, Unit>() { // from class: com.steven.networkobserver.core.NetworkReceiver$onNetworkChange$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull NetworkType it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetworkType networkType) {
                invoke2(networkType);
                return Unit.INSTANCE;
            }
        };
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @Nullable Intent intent) {
        NetworkType networkType;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, PushConsts.ACTION_BROADCAST_NETWORK_CHANGE) || this.cache == (networkType = NetworkUtilKt.getNetworkType(context))) {
            return;
        }
        this.cache = networkType;
        this.onNetworkChange.invoke(networkType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkReceiver(@NotNull Function1<? super NetworkType, Unit> f) {
        this();
        Intrinsics.checkParameterIsNotNull(f, "f");
        this.onNetworkChange = f;
    }
}
