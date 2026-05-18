package com.tianmu.apilib.adapter.a;

import android.content.Context;
import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.apilib.adapter.iiterface.IAdapterApiLoader;
import com.tianmu.apilib.utils.TianmuStateUtil;
import com.tianmu.apilib.utils.g;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.o;
import com.tianmu.c.j.j;
import com.tianmu.c.p.h;
import com.tianmu.c.p.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements IAdapterApiLoader {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10325a;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final a f10326a = new a();
    }

    private a() {
    }

    public static a b() {
        return b.f10326a;
    }

    public boolean a() {
        return this.f10325a;
    }

    @Override // com.tianmu.apilib.adapter.iiterface.IAdapterApiLoader
    public boolean apiLoad(String str) {
        try {
            boolean a2 = o.a();
            boolean a3 = g.a().a("admobilePlatformEmpty");
            if ((!a2 || a3) && o.b()) {
                Context context = TianmuSDK.getInstance().getContext();
                j d = r.L().d();
                if (d != null && TianmuStateUtil.checkPool()) {
                    String d2 = d.d();
                    if (context != null && !TextUtils.isEmpty(d2)) {
                        if (!this.f10325a) {
                            this.f10325a = true;
                        }
                        f0.d("res_nsend", "proc 0x0002");
                        if (com.tianmu.b.a.a().a(context, str, d2)) {
                            h.a().a(true);
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
