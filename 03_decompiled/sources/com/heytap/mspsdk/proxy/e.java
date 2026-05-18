package com.heytap.mspsdk.proxy;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.heytap.msp.ipc.a.l;
import com.heytap.msp.ipc.a.m;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements m, com.heytap.msp.ipc.c.a, com.heytap.mspsdk.interceptor.b<d, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final Parcelable f4912a;
    private com.heytap.mspsdk.core.b b;

    public e(Parcelable parcelable) {
        this.f4912a = parcelable;
    }

    @Override // com.heytap.msp.ipc.a.m
    public l a(Context context, l lVar) {
        String a2 = lVar.a();
        com.heytap.mspsdk.core.b bVar = this.b;
        if (bVar != null) {
            a2 = bVar.f();
        }
        String b = lVar.b();
        String c = lVar.c();
        if (!TextUtils.isEmpty(b) && b.contains("${applicationId}")) {
            String replace = b.replace("${applicationId}", a2);
            MspLog.v("PackageReplace", "replace package = " + replace);
            return l.a(a2, replace);
        }
        if (TextUtils.isEmpty(c)) {
            return lVar;
        }
        if (c.contains("${applicationId}")) {
            c = c.replace("${applicationId}", a2);
            MspLog.v("PackageReplace", "replace package = " + c);
        }
        return l.b(a2, c);
    }

    @Override // com.heytap.msp.ipc.c.a
    public l a(Context context, List<l> list) {
        if (list != null && !list.isEmpty()) {
            for (l lVar : list) {
                if (TextUtils.equals(lVar.a(), this.b.f())) {
                    MspLog.iIgnore("PackageReplace", "filter target = " + lVar);
                    return lVar;
                }
            }
        }
        return null;
    }

    @Override // com.heytap.mspsdk.interceptor.b
    public Object a(com.heytap.mspsdk.interceptor.a<d, Object> aVar) {
        Object obj;
        Object a2;
        d a3 = aVar.a();
        this.b = a3.d;
        Bundle bundle = a3.f;
        Object obj2 = a3.f4911a;
        Class cls = obj2 instanceof Class ? (Class) obj2 : null;
        if (cls == null || !cls.isInterface()) {
            throw new MspSdkException(2007, MspSdkCode.EXCEPTION_MSG_2007_INTERFACE_ERROR);
        }
        com.heytap.msp.ipc.annotation.a aVar2 = (com.heytap.msp.ipc.annotation.a) a3.b.getAnnotation(com.heytap.msp.ipc.annotation.a.class);
        if (aVar2 == null) {
            throw new MspSdkException(2008, MspSdkCode.EXCEPTION_MSG_2008_METHOD_NO_ANNOTATION);
        }
        com.heytap.msp.ipc.a.g a4 = com.heytap.mspsdk.core.c.a(com.heytap.mspsdk.core.e.a().b(), cls, this.f4912a, bundle);
        a4.a(this);
        try {
            if (a4 instanceof com.heytap.msp.ipc.a.d) {
                ((com.heytap.msp.ipc.a.d) a4).a(aVar2.a(), a3.c);
                return null;
            }
            Class<?> returnType = a3.b.getReturnType();
            if (a4 instanceof com.heytap.msp.ipc.a.e) {
                com.heytap.msp.ipc.a.e eVar = (com.heytap.msp.ipc.a.e) a4;
                eVar.a((com.heytap.msp.ipc.c.a) this);
                obj = eVar.a(aVar2.a(), a3.c);
            } else if (a4 instanceof com.heytap.msp.ipc.a.f) {
                com.heytap.msp.ipc.a.f fVar = (com.heytap.msp.ipc.a.f) a4;
                fVar.a((com.heytap.msp.ipc.c.a) this);
                obj = fVar.a(aVar2.a(), a3.c);
            } else {
                obj = null;
            }
            if (returnType == Void.TYPE) {
                return null;
            }
            return (returnType.isPrimitive() && obj == null && (a2 = com.heytap.mspsdk.util.d.a(returnType)) != null) ? a2 : obj;
        } catch (IPCBridgeException e) {
            throw new MspProxyException(e);
        }
    }
}
