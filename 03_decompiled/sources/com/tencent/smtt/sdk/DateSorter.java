package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DateSorter {
    public static int DAY_COUNT;

    /* renamed from: a, reason: collision with root package name */
    private android.webkit.DateSorter f10081a;
    private IX5DateSorter b;

    static {
        a();
        DAY_COUNT = 5;
    }

    public DateSorter(Context context) {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            this.f10081a = new android.webkit.DateSorter(context);
        } else {
            this.b = a2.c().h(context);
        }
    }

    private static boolean a() {
        x a2 = x.a();
        return a2 != null && a2.b();
    }

    public long getBoundary(int i) {
        x a2 = x.a();
        return (a2 == null || !a2.b()) ? this.f10081a.getBoundary(i) : this.b.getBoundary(i);
    }

    public int getIndex(long j) {
        x a2 = x.a();
        return (a2 == null || !a2.b()) ? this.f10081a.getIndex(j) : this.b.getIndex(j);
    }

    public String getLabel(int i) {
        x a2 = x.a();
        return (a2 == null || !a2.b()) ? this.f10081a.getLabel(i) : this.b.getLabel(i);
    }
}
