package com.tianmu.c.p;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tianmu.nis.sdkwrapper.Utils;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {
    private static h h;
    private String b;
    private long d;
    private long e;

    /* renamed from: a, reason: collision with root package name */
    private Handler f10750a = new Handler(Looper.getMainLooper());
    private int c = -1;
    private String f = "";
    private Runnable g = new a(this);

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final h f10751a;

        public a(h hVar) {
            this.f10751a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Utils.rL(new Object[]{this, 20, 1774515193271L});
        }
    }

    private h() {
    }

    public static h a() {
        Object[] objArr = new Object[3];
        objArr[1] = 22;
        objArr[2] = 1774515193273L;
        return (h) Utils.rL(objArr);
    }

    private void c() {
        Utils.rL(new Object[]{this, 26, 1774515193277L});
    }

    public List<Float> b(String str) {
        return (List) Utils.rL(new Object[]{this, str, 32, 1774515193283L});
    }

    private void b() {
        Utils.rL(new Object[]{this, 25, 1774515193276L});
    }

    public void a(com.tianmu.c.j.j jVar) {
        Utils.rL(new Object[]{this, jVar, 27, 1774515193278L});
    }

    public void c(String str) {
        Utils.rL(new Object[]{this, str, 33, 1774515193284L});
    }

    public void a(String str, double d) {
        Utils.rL(new Object[]{this, str, Double.valueOf(d), 28, 1774515193279L});
    }

    public void a(boolean z) {
        Utils.rL(new Object[]{this, Boolean.valueOf(z), 29, 1774515193280L});
    }

    public boolean a(Context context, String str) {
        return ((Boolean) Utils.rL(new Object[]{this, context, str, 30, 1774515193281L})).booleanValue();
    }

    public static /* synthetic */ boolean a(h hVar, String str, boolean z) {
        Object[] objArr = new Object[6];
        objArr[1] = hVar;
        objArr[2] = str;
        objArr[3] = Boolean.valueOf(z);
        objArr[4] = 23;
        objArr[5] = 1774515193274L;
        return ((Boolean) Utils.rL(objArr)).booleanValue();
    }

    public boolean a(String str) {
        return ((Boolean) Utils.rL(new Object[]{this, str, 31, 1774515193282L})).booleanValue();
    }

    private boolean a(String str, boolean z) {
        return ((Boolean) Utils.rL(new Object[]{this, str, Boolean.valueOf(z), 24, 1774515193275L})).booleanValue();
    }
}
