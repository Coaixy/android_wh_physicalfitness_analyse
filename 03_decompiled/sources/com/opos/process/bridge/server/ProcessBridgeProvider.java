package com.opos.process.bridge.server;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.huawei.openalliance.ad.constant.ba;
import com.opos.process.bridge.a.d;
import com.opos.process.bridge.a.f;
import com.opos.process.bridge.a.g;
import com.opos.process.bridge.a.h;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import java.util.HashMap;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ProcessBridgeProvider extends ContentProvider {
    private static final String TAG = "ProcessBridgeProvider";

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        bundle.setClassLoader(ProcessBridgeProvider.class.getClassLoader());
        String decodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(bundle);
        Bundle bundle2 = bundle.getBundle(ba.M);
        HashMap hashMap = new HashMap();
        if (!"dispatch".equals(str)) {
            c.a().a(decodeParamsGetTargetClass, getCallingPackage(), 102000, "only support method [dispatch]");
            return BundleUtil.makeBundle(102000, "only support method [dispatch]");
        }
        g a2 = new g.a().a(getContext()).a(getCallingPackage()).b(decodeParamsGetTargetClass).a(bundle2).a(hashMap).a();
        for (f fVar : c.a().c()) {
            com.opos.process.bridge.a.b a3 = fVar.a(a2);
            ProcessBridgeLog.d(TAG, "ServerInterceptor: " + fVar.getClass().getName() + ", result:" + a3);
            if (a3.c()) {
                c.a().a(getCallingPackage(), a3);
                return BundleUtil.makeInterceptorResultBundle(a3.a(), a3.b());
            }
        }
        IBridgeTargetIdentify decodeParamsGetIdentify = BundleUtil.decodeParamsGetIdentify(bundle);
        int decodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(bundle);
        com.opos.process.bridge.a.d a4 = new d.a().a(getContext()).a(getCallingPackage()).a(bundle2).b(decodeParamsGetTargetClass).a(decodeParamsGetIdentify).a(decodeParamsGetMethodId).a();
        for (h hVar : c.a().d()) {
            com.opos.process.bridge.a.b a5 = hVar.a(a4);
            ProcessBridgeLog.d(TAG, "ServerMethodInterceptor: " + hVar.getClass().getName() + ", result:" + a5);
            if (a5.c()) {
                c.a().a(getCallingPackage(), a5);
                return BundleUtil.makeInterceptorResultBundle(a5.a(), a5.b());
            }
        }
        try {
            Object[] decodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(bundle);
            ThreadLocalUtil.put(hashMap);
            Bundle a6 = com.opos.process.bridge.dispatch.a.a().a(getContext(), getCallingPackage(), decodeParamsGetTargetClass, decodeParamsGetIdentify, decodeParamsGetMethodId, decodeParamsGetArgs);
            ThreadLocalUtil.remove((Set<String>) hashMap.keySet());
            return a6;
        } catch (Exception e) {
            c.a().a(decodeParamsGetTargetClass, getCallingPackage(), 101008, e.getMessage());
            return BundleUtil.makeExceptionBundle(e);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
