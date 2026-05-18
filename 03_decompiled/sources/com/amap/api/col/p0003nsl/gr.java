package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.amap.api.navi.AMapNavi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gr {

    /* renamed from: a, reason: collision with root package name */
    protected static gl f2675a;
    private static gr b;
    private boolean c = false;
    private int d = 0;

    private gr(Context context) {
        try {
            AMapNavi.getInstance(context);
        } catch (AMapException e) {
            e.printStackTrace();
        }
    }

    public static gr a(Context context) {
        if (b == null) {
            synchronized (gr.class) {
                try {
                    if (b == null) {
                        b = new gr(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private void d() {
        f2675a = null;
        this.c = false;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final void a() {
        d();
        b = null;
    }
}
