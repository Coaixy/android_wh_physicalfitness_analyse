package com.uyumao;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.umeng.analytics.pro.bm;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public static volatile o f11593a;
    public final Context b;
    public final a c = new a(this, "AZX");

    public o(Context context) {
        this.b = context.getApplicationContext();
    }

    public void a(long j) {
        this.c.b(com.umeng.socialize.a.a.f + bm.aY, j);
        this.c.b(com.umeng.socialize.a.a.f + "ts", System.currentTimeMillis());
    }

    public final boolean a(String str) {
        long a2 = this.c.a(str + bm.aY, 0L);
        if (a2 <= 0) {
            return true;
        }
        a aVar = this.c;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("ts");
        return Math.abs(System.currentTimeMillis() - aVar.a(sb.toString(), 0L)) / 1000 >= a2;
    }

    public long a() {
        return this.c.a(com.umeng.socialize.a.a.e, 0L);
    }

    public class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f11594a;

        public a(o oVar, String str) {
            if (!TextUtils.isEmpty(str)) {
                str = str + BundleUtil.UNDERLINE_TAG;
            }
            this.f11594a = str;
        }

        public final void a(String str, String str2) {
            try {
                if (n.c(e.f11583a)) {
                    m a2 = m.a();
                    a2.getClass();
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    a2.b.edit().putString(str, str2).apply();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void b(String str, long j) {
            a(this.f11594a + str, String.valueOf(j));
        }

        public long a(String str, long j) {
            String str2 = this.f11594a + str;
            String valueOf = String.valueOf(j);
            try {
                if (n.c(e.f11583a)) {
                    valueOf = m.a().b.getString(str2, valueOf);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                return Long.parseLong(valueOf);
            } catch (Exception unused) {
                return j;
            }
        }
    }
}
