package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.mspsdk.event.b;
import com.heytap.mspsdk.exception.MspBridgeWrapException;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.exception.MspUnHandledException;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.provider.BridgeException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
class c implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    private final a f4910a;
    private final Object b;
    private final com.heytap.mspsdk.event.b c;
    private final Bundle d;
    private final Parcelable e;

    public c(a aVar, Object obj, Parcelable parcelable, Bundle bundle, com.heytap.mspsdk.event.b bVar) {
        this.f4910a = aVar;
        this.b = obj;
        this.c = bVar;
        this.e = parcelable;
        this.d = bundle;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Throwable cause;
        try {
            com.heytap.mspsdk.event.b bVar = this.c;
            com.heytap.mspsdk.event.a a2 = bVar != null ? bVar.a() : new b.a();
            a2.a();
            com.heytap.mspsdk.core.b a3 = com.heytap.mspsdk.core.b.a(com.heytap.mspsdk.core.e.a().b());
            d dVar = new d(this.b, method, objArr, a3, this.d, a2);
            dVar.a("invokeStart");
            LinkedList linkedList = new LinkedList();
            linkedList.add(new b());
            if (a3.c() && com.heytap.mspsdk.core.b.g()) {
                linkedList.add(new h());
                linkedList.add(new f(this.f4910a));
            }
            linkedList.add((!a3.c() || (this.b instanceof Class)) ? new e(this.e) : new g());
            com.heytap.mspsdk.interceptor.c cVar = new com.heytap.mspsdk.interceptor.c(linkedList, 0, dVar);
            dVar.a("chainProceedStart");
            RESPONSE a4 = cVar.a(dVar);
            dVar.a("chainProceedEnd");
            return a4;
        } catch (Throwable th) {
            MspLog.e(th);
            if (!(th instanceof MspProxyException) || (cause = th.getCause()) == null) {
                if (th instanceof MspSdkException) {
                    throw th;
                }
                throw new MspUnHandledException(th);
            }
            if (cause instanceof BridgeException) {
                throw new MspBridgeWrapException(cause.getMessage(), cause, ((BridgeException) cause).getCode());
            }
            if (cause instanceof MspSdkException) {
                throw cause;
            }
            throw new MspUnHandledException(cause);
        }
    }
}
