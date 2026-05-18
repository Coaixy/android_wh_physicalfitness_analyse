package com.opos.cmn.e;

import android.content.Context;
import com.heytap.msp.opos.sv.api.CommonAdModuleManager;
import com.heytap.msp.opos.sv.api.MSPSvSDK;
import com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkRequest;
import com.opos.cmn.i.h;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f7387a;
    private Context b;
    private AtomicBoolean c = new AtomicBoolean(false);

    private a() {
    }

    public static a a() {
        a aVar = f7387a;
        if (aVar == null) {
            synchronized (a.class) {
                try {
                    aVar = f7387a;
                    if (aVar == null) {
                        aVar = new a();
                        f7387a = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    private void b(Context context) {
        try {
            if (this.c.compareAndSet(false, true)) {
                a(context);
            }
            com.opos.cmn.an.f.a.b("MspServiceManager", "initIfNeed() hasInitialized=", this.c);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("MspServiceManager", "initIfNeed() fail", th);
        }
    }

    public void a(Context context) {
        MSPSvSDK.getInstance().init(context);
        if (context != null) {
            this.b = context.getApplicationContext();
        }
    }

    public boolean a(Context context, Map<String, String> map) {
        try {
            b(context);
            DeepLinkRequest deepLinkRequest = new DeepLinkRequest();
            deepLinkRequest.setDeepLinkUrl(h.a(map, "dpUrl"));
            deepLinkRequest.setDpToken(h.a(map, "dpToken"));
            deepLinkRequest.setReqId(h.a(map, "reqId"));
            deepLinkRequest.setPkgName(h.a(map, "appPackageName"));
            deepLinkRequest.setDpRequestId(h.a(map, "dpRequestId"));
            return CommonAdModuleManager.getInstance().executeDeepLink(this.b, deepLinkRequest).getCode() == 0;
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("MspServiceManager", "executeDeepLink() fail", th);
            return false;
        }
    }
}
