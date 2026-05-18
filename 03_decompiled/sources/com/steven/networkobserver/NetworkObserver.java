package com.steven.networkobserver;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresPermission;
import androidx.fragment.app.Fragment;
import com.kuaishou.weapon.p0.g;
import com.steven.networkobserver.bean.NetworkMethod;
import com.steven.networkobserver.bean.NetworkType;
import com.steven.networkobserver.core.NetworkCallbackImpl;
import com.steven.networkobserver.core.NetworkReceiver;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0001H\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001c\u001a\u00020\u0001H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0001J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0007J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0001J\u000e\u0010'\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000RC\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006j\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Lcom/steven/networkobserver/NetworkObserver;", "", "()V", "mHandler", "Landroid/os/Handler;", "mMap", "Ljava/util/HashMap;", "", "Lcom/steven/networkobserver/bean/NetworkMethod;", "Lkotlin/collections/HashMap;", "getMMap", "()Ljava/util/HashMap;", "mMap$delegate", "Lkotlin/Lazy;", "mNetworkCallbackImpl", "Lcom/steven/networkobserver/core/NetworkCallbackImpl;", "getMNetworkCallbackImpl", "()Lcom/steven/networkobserver/core/NetworkCallbackImpl;", "mNetworkCallbackImpl$delegate", "mReceiver", "Lcom/steven/networkobserver/core/NetworkReceiver;", "getMReceiver", "()Lcom/steven/networkobserver/core/NetworkReceiver;", "mReceiver$delegate", "checkObserver", "", "observer", "findAnnotationMethods", "obj", "getConnectivityManager", "Landroid/net/ConnectivityManager;", "context", "Landroid/content/Context;", "post", "networkType", "Lcom/steven/networkobserver/bean/NetworkType;", MiPushClient.COMMAND_REGISTER, "subscribe", MiPushClient.COMMAND_UNREGISTER, "unsubscribe", "Companion", "networkobserver_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NetworkObserver {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NetworkObserver.class), "mMap", "getMMap()Ljava/util/HashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NetworkObserver.class), "mReceiver", "getMReceiver()Lcom/steven/networkobserver/core/NetworkReceiver;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NetworkObserver.class), "mNetworkCallbackImpl", "getMNetworkCallbackImpl()Lcom/steven/networkobserver/core/NetworkCallbackImpl;"))};

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile NetworkObserver instance;
    private final Handler mHandler;

    /* renamed from: mMap$delegate, reason: from kotlin metadata */
    private final Lazy mMap;

    /* renamed from: mNetworkCallbackImpl$delegate, reason: from kotlin metadata */
    private final Lazy mNetworkCallbackImpl;

    /* renamed from: mReceiver$delegate, reason: from kotlin metadata */
    private final Lazy mReceiver;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/steven/networkobserver/NetworkObserver$Companion;", "", "()V", "instance", "Lcom/steven/networkobserver/NetworkObserver;", "getDefault", "networkobserver_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final NetworkObserver getDefault() {
            NetworkObserver networkObserver = NetworkObserver.instance;
            if (networkObserver == null) {
                synchronized (this) {
                    networkObserver = NetworkObserver.instance;
                    if (networkObserver == null) {
                        networkObserver = new NetworkObserver(null);
                        NetworkObserver.instance = networkObserver;
                    }
                }
            }
            return networkObserver;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private NetworkObserver() {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mMap = LazyKt.lazy(new Function0<HashMap<Object, List<NetworkMethod>>>() { // from class: com.steven.networkobserver.NetworkObserver$mMap$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<Object, List<NetworkMethod>> invoke() {
                return new HashMap<>();
            }
        });
        this.mReceiver = LazyKt.lazy(new Function0<NetworkReceiver>() { // from class: com.steven.networkobserver.NetworkObserver$mReceiver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final NetworkReceiver invoke() {
                return new NetworkReceiver(new Function1<NetworkType, Unit>() { // from class: com.steven.networkobserver.NetworkObserver$mReceiver$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(NetworkType networkType) {
                        invoke2(networkType);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull NetworkType it) {
                        Intrinsics.checkParameterIsNotNull(it, "it");
                        NetworkObserver.this.post(it);
                    }
                });
            }
        });
        this.mNetworkCallbackImpl = LazyKt.lazy(new Function0<NetworkCallbackImpl>() { // from class: com.steven.networkobserver.NetworkObserver$mNetworkCallbackImpl$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final NetworkCallbackImpl invoke() {
                return NetworkCallbackImpl.INSTANCE.getDefault(new Function1<NetworkType, Unit>() { // from class: com.steven.networkobserver.NetworkObserver$mNetworkCallbackImpl$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(NetworkType networkType) {
                        invoke2(networkType);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull NetworkType it) {
                        Intrinsics.checkParameterIsNotNull(it, "it");
                        NetworkObserver.this.post(it);
                    }
                });
            }
        });
    }

    private final void checkObserver(Object observer) {
        if (!(observer instanceof Activity) && !(observer instanceof Fragment)) {
            throw new IllegalArgumentException("Observer must be one of Activity or Fragment.");
        }
    }

    private final List<NetworkMethod> findAnnotationMethods(Object obj) {
        Method[] methods = obj.getClass().getMethods();
        Intrinsics.checkExpressionValueIsNotNull(methods, "clazz.methods");
        ArrayList arrayList = new ArrayList();
        for (Method method : methods) {
            if (((OnNetworkChange) method.getAnnotation(OnNetworkChange.class)) != null) {
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                Intrinsics.checkExpressionValueIsNotNull(method.getGenericReturnType(), "method.genericReturnType");
                if (!Intrinsics.areEqual(r5.toString(), "void")) {
                    throw new RuntimeException(method.getName() + " shouldn't return a non void type.");
                }
                Class<?>[] parameterTypes = method.getParameterTypes();
                Intrinsics.checkExpressionValueIsNotNull(parameterTypes, "method.parameterTypes");
                if (parameterTypes.length != 1) {
                    throw new RuntimeException(method.getName() + " must only have a parameter.");
                }
                Class<?> cls = parameterTypes[0];
                Intrinsics.checkExpressionValueIsNotNull(cls, "parameterTypes[0]");
                arrayList.add(new NetworkMethod(cls, method));
            }
        }
        return arrayList;
    }

    private final ConnectivityManager getConnectivityManager(Context context) {
        Object systemService = context.getSystemService("connectivity");
        if (systemService != null) {
            return (ConnectivityManager) systemService;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
    }

    private final HashMap<Object, List<NetworkMethod>> getMMap() {
        Lazy lazy = this.mMap;
        KProperty kProperty = $$delegatedProperties[0];
        return (HashMap) lazy.getValue();
    }

    private final NetworkCallbackImpl getMNetworkCallbackImpl() {
        Lazy lazy = this.mNetworkCallbackImpl;
        KProperty kProperty = $$delegatedProperties[2];
        return (NetworkCallbackImpl) lazy.getValue();
    }

    private final NetworkReceiver getMReceiver() {
        Lazy lazy = this.mReceiver;
        KProperty kProperty = $$delegatedProperties[1];
        return (NetworkReceiver) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void post(final NetworkType networkType) {
        for (final Object obj : getMMap().keySet()) {
            List<NetworkMethod> list = getMMap().get(obj);
            if (list != null) {
                for (final NetworkMethod networkMethod : list) {
                    if (networkMethod.getType().isAssignableFrom(networkType.getClass())) {
                        this.mHandler.post(new Runnable() { // from class: com.steven.networkobserver.NetworkObserver$post$$inlined$forEach$lambda$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                NetworkMethod.this.getMethod().invoke(obj, networkType);
                            }
                        });
                    }
                }
            }
        }
    }

    public final void register(@NotNull Object observer) {
        Intrinsics.checkParameterIsNotNull(observer, "observer");
        checkObserver(observer);
        if (getMMap().get(observer) == null) {
            getMMap().put(observer, findAnnotationMethods(observer));
        }
    }

    @RequiresPermission(g.b)
    public final void subscribe(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        getConnectivityManager(context).registerNetworkCallback(new NetworkRequest.Builder().build(), getMNetworkCallbackImpl());
    }

    public final void unregister(@NotNull Object observer) {
        Intrinsics.checkParameterIsNotNull(observer, "observer");
        checkObserver(observer);
        if (!getMMap().isEmpty()) {
            getMMap().remove(observer);
        }
    }

    public final void unsubscribe(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        getConnectivityManager(context).unregisterNetworkCallback(getMNetworkCallbackImpl());
    }

    public /* synthetic */ NetworkObserver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
