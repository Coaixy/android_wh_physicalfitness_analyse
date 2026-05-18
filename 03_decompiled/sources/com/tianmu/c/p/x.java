package com.tianmu.c.p;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10781a;
    private IWXAPI b;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final x f10782a = new x();
    }

    private x() {
        this.f10781a = false;
    }

    public static x d() {
        return b.f10782a;
    }

    public boolean a() {
        return this.f10781a;
    }

    public boolean b() {
        Context context = TianmuSDK.getInstance().getContext();
        String l = r.L().l();
        if (context != null && !TextUtils.isEmpty(l) && c() && !a()) {
            try {
                if (this.b == null) {
                    this.b = WXAPIFactory.createWXAPI(context, l);
                }
                return this.b.isWXAppInstalled();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public boolean c() {
        return com.tianmu.biz.utils.o.c();
    }

    public boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && c() && !a()) {
            try {
                if (this.b == null) {
                    Context context = TianmuSDK.getInstance().getContext();
                    String l = r.L().l();
                    if (context != null && !TextUtils.isEmpty(l)) {
                        this.b = WXAPIFactory.createWXAPI(context, l);
                    }
                }
                IWXAPI iwxapi = this.b;
                if (iwxapi != null && iwxapi.isWXAppInstalled()) {
                    WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                    req.userName = str;
                    if (!TextUtils.isEmpty(str2)) {
                        req.path = str2;
                    }
                    this.b.sendReq(req);
                    com.tianmu.c.j.c b2 = q.b().b(str3);
                    if (b2 == null) {
                        return true;
                    }
                    b2.l0();
                    return true;
                }
            } catch (Throwable unused) {
                this.f10781a = true;
            }
        }
        return false;
    }
}
