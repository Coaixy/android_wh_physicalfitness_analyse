package com.igexin.push.c;

import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d {
    private static final String f = "DT_DetectResult";

    /* renamed from: a, reason: collision with root package name */
    String f6031a;
    int b;
    private String g;
    private int h;
    private int i;
    long c = 2147483647L;
    long d = -1;
    boolean e = true;
    private final int j = 1;

    public d() {
    }

    private String g() {
        return this.f6031a;
    }

    private int h() {
        return this.b;
    }

    private void i() {
        this.f6031a = null;
        this.h = 0;
        this.e = true;
    }

    private boolean j() {
        return this.f6031a != null && System.currentTimeMillis() - this.d <= b.d && this.h <= 0;
    }

    public final synchronized String a() {
        return this.g;
    }

    public final synchronized void b() {
        this.f6031a = null;
        this.c = 2147483647L;
        this.d = -1L;
        this.e = true;
        this.h = 0;
    }

    public final synchronized long c() {
        return this.c;
    }

    public final synchronized boolean d() {
        if (j()) {
            return true;
        }
        if (this.i <= 0) {
            return true;
        }
        this.i = 0;
        return false;
    }

    public final synchronized void e() {
        this.h = 0;
        this.i = 0;
    }

    public final JSONObject f() {
        if (this.g != null && this.f6031a != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("domain", this.g);
                jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f6031a);
                long j = this.c;
                if (j != 2147483647L) {
                    jSONObject.put("consumeTime", j);
                }
                jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, this.b);
                long j2 = this.d;
                if (j2 != -1) {
                    jSONObject.put("detectSuccessTime", j2);
                }
                jSONObject.put("isDomain", this.e);
                jSONObject.put("connectTryCnt", 1);
                return jSONObject;
            } catch (JSONException e) {
                com.igexin.c.a.c.a.a(f, e.toString());
            }
        }
        return null;
    }

    public d(String str, int i) {
        this.g = str;
        this.b = i;
    }

    private void b(long j) {
        this.d = j;
    }

    public final synchronized String a(boolean z) {
        try {
            if (j()) {
                if (z) {
                    this.h++;
                }
                this.e = false;
                return this.f6031a;
            }
            this.f6031a = null;
            this.h = 0;
            this.e = true;
            com.igexin.c.a.c.a.a("DT_DetectResult|disc, ip is invalid, use domain = " + this.g, new Object[0]);
            if (z) {
                this.i++;
            }
            return this.g;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(int i) {
        this.b = i;
    }

    private void b(String str) {
        this.f6031a = str;
    }

    private void a(long j) {
        this.c = j;
    }

    private void b(boolean z) {
        this.e = z;
    }

    public final synchronized void a(String str) {
        this.g = str;
    }

    public final synchronized void a(String str, long j, long j2) {
        this.f6031a = str;
        this.c = j;
        this.d = j2;
        this.h = 0;
        this.i = 0;
        this.e = false;
    }
}
