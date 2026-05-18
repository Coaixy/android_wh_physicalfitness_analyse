package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pv extends py {
    private Context b;
    private boolean d;
    private int e;
    private int f;

    /* renamed from: a, reason: collision with root package name */
    private String f3101a = "iKey";
    private int g = 0;

    public pv(Context context, boolean z, int i, int i2, String str) {
        a(context, z, i, i2, str, 0);
    }

    private void a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.b = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.f3101a = str;
        this.g = i3;
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final void a_(int i) {
        if (mj.j(this.b) == 1) {
            return;
        }
        String a2 = ms.a(System.currentTimeMillis(), "yyyyMMdd");
        String a3 = nt.a(this.b, this.f3101a);
        if (!TextUtils.isEmpty(a3)) {
            String[] split = a3.split("\\|");
            if (split == null || split.length < 2) {
                nt.b(this.b, this.f3101a);
            } else if (a2.equals(split[0])) {
                i += Integer.parseInt(split[1]);
            }
        }
        nt.a(this.b, this.f3101a, a2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i);
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final boolean c() {
        if (mj.j(this.b) == 1) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        String a2 = nt.a(this.b, this.f3101a);
        if (TextUtils.isEmpty(a2)) {
            return true;
        }
        String[] split = a2.split("\\|");
        if (split != null && split.length >= 2) {
            return !ms.a(System.currentTimeMillis(), "yyyyMMdd").equals(split[0]) || Integer.parseInt(split[1]) < this.f;
        }
        nt.b(this.b, this.f3101a);
        return true;
    }

    public pv(Context context, boolean z, int i, int i2, String str, int i3) {
        a(context, z, i, i2, str, i3);
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final int a() {
        int i;
        if ((mj.j(this.b) == 1 || (i = this.e) <= 0) && ((i = this.g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = Integer.MAX_VALUE;
        }
        py pyVar = this.c;
        return pyVar != null ? Math.max(i, pyVar.a()) : i;
    }
}
