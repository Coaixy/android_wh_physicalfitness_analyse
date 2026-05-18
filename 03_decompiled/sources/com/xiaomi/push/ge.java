package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ge {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ge f12232a;

    /* renamed from: a, reason: collision with other field name */
    private final Context f529a;

    /* renamed from: a, reason: collision with other field name */
    private Map<String, gf> f530a = new HashMap();

    private ge(Context context) {
        this.f529a = context;
    }

    public static ge a(Context context) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f12232a == null) {
            synchronized (ge.class) {
                try {
                    if (f12232a == null) {
                        f12232a = new ge(context);
                    }
                } finally {
                }
            }
        }
        return f12232a;
    }

    public gf a() {
        gf gfVar = this.f530a.get("UPLOADER_PUSH_CHANNEL");
        if (gfVar != null) {
            return gfVar;
        }
        gf gfVar2 = this.f530a.get("UPLOADER_HTTP");
        if (gfVar2 != null) {
            return gfVar2;
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, gf> m541a() {
        return this.f530a;
    }

    public void a(gf gfVar, String str) {
        if (gfVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m541a().put(str, gfVar);
        }
    }

    public boolean a(gk gkVar, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        }
        if (com.xiaomi.push.service.az.a(gkVar, false)) {
            return false;
        }
        if (TextUtils.isEmpty(gkVar.d())) {
            gkVar.f(com.xiaomi.push.service.az.a());
        }
        gkVar.g(str);
        com.xiaomi.push.service.ba.a(this.f529a, gkVar);
        return true;
    }
}
