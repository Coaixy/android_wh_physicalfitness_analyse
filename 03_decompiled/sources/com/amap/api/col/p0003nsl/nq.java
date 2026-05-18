package com.amap.api.col.p0003nsl;

import android.os.Build;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum nq {
    MIUI(ms.c("IeGlhb21p")),
    Flyme(ms.c("IbWVpenU")),
    RH(ms.c("IaHVhd2Vp")),
    ColorOS(ms.c("Ib3Bwbw")),
    FuntouchOS(ms.c("Idml2bw")),
    SmartisanOS(ms.c("Mc21hcnRpc2Fu")),
    AmigoOS(ms.c("IYW1pZ28")),
    EUI(ms.c("IbGV0dg")),
    Sense(ms.c("EaHRj")),
    LG(ms.c("EbGdl")),
    Google(ms.c("IZ29vZ2xl")),
    NubiaUI(ms.c("IbnViaWE")),
    Other("");

    private String n;
    private int o;
    private String p;
    private String q;
    private String r = Build.MANUFACTURER;

    nq(String str) {
        this.n = str;
    }

    public final String a() {
        return this.n;
    }

    public final String b() {
        return this.p;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "ROM{name='" + name() + "',versionCode=" + this.o + ", versionName='" + this.q + "',ma=" + this.n + "',manufacturer=" + this.r + "'}";
    }

    public final void a(int i) {
        this.o = i;
    }

    public final void b(String str) {
        this.q = str;
    }

    public final void a(String str) {
        this.p = str;
    }
}
