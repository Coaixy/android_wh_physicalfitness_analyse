package com.opos.process.bridge.server;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.openalliance.ad.constant.ba;
import com.opos.process.bridge.a;
import com.opos.process.bridge.a.d;
import com.opos.process.bridge.a.f;
import com.opos.process.bridge.a.g;
import com.opos.process.bridge.a.h;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends a.AbstractBinderC1016a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f9753a;
    private Map<String, Object> b;

    public b(Context context, Map<String, Object> map) {
        this.f9753a = context;
        this.b = map;
    }

    @Override // com.opos.process.bridge.a
    public Bundle a(Bundle bundle) throws RemoteException {
        String str;
        String[] packagesForUid = this.f9753a.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid == null || packagesForUid.length != 1) {
            ProcessBridgeLog.e("ProcessBridgeBinder", "could not find correct package name");
            str = "";
        } else {
            str = packagesForUid[0];
            ProcessBridgeLog.d("ProcessBridgeBinder", "callingPackage:" + str);
        }
        bundle.setClassLoader(ProcessBridgeProvider.class.getClassLoader());
        Bundle bundle2 = bundle.getBundle(ba.M);
        String decodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(bundle);
        g a2 = new g.a().a(this.f9753a).a(str).b(decodeParamsGetTargetClass).a(bundle2).a(this.b).a();
        for (f fVar : c.a().c()) {
            com.opos.process.bridge.a.b a3 = fVar.a(a2);
            ProcessBridgeLog.d("ProcessBridgeBinder", "ServerInterceptor: " + fVar.getClass().getName() + ", result:" + a3);
            if (a3.c()) {
                c.a().a(str, a3);
                return BundleUtil.makeInterceptorResultBundle(a3.a(), a3.b());
            }
        }
        IBridgeTargetIdentify decodeParamsGetIdentify = BundleUtil.decodeParamsGetIdentify(bundle);
        int decodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(bundle);
        com.opos.process.bridge.a.d a4 = new d.a().a(this.f9753a).a(str).a(bundle2).b(decodeParamsGetTargetClass).a(decodeParamsGetIdentify).a(decodeParamsGetMethodId).a();
        for (h hVar : c.a().d()) {
            com.opos.process.bridge.a.b a5 = hVar.a(a4);
            ProcessBridgeLog.d("ProcessBridgeBinder", "ServerMethodInterceptor: " + hVar.getClass().getName() + ", result:" + a5);
            if (a5.c()) {
                c.a().a(str, a5);
                return BundleUtil.makeInterceptorResultBundle(a5.a(), a5.b());
            }
        }
        try {
            Object[] decodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(bundle);
            ThreadLocalUtil.put(this.b);
            Bundle a6 = com.opos.process.bridge.dispatch.a.a().a(this.f9753a, str, decodeParamsGetTargetClass, decodeParamsGetIdentify, decodeParamsGetMethodId, decodeParamsGetArgs);
            ThreadLocalUtil.remove(this.b.keySet());
            return a6;
        } catch (Exception e) {
            c.a().a(decodeParamsGetTargetClass, str, 101008, e.getMessage());
            return BundleUtil.makeExceptionBundle(e);
        }
    }
}
