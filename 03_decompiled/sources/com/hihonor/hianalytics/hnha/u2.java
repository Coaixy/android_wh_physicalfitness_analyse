package com.hihonor.hianalytics.hnha;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class u2 {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final p0 f5131a;
    private int b = 0;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int i = 0;

    public u2(String str, int i) {
        this.f5131a = j.a(str, i);
    }

    public void a(boolean z) {
        if (z) {
            this.b = -1;
        } else {
            this.f = -1;
        }
    }

    @NonNull
    public String toString() {
        return "KVMigrationDesc#" + hashCode() + "{tag=" + this.f5131a.b + ",type=" + this.f5131a.c + ",spState=(" + this.b + "," + this.c + "," + this.d + "," + this.e + "),mmkvState=(" + this.f + "," + this.g + "," + this.h + "," + this.i + ")}";
    }

    public void a(boolean z, int i, int i2, int i3) {
        if (z) {
            this.b = 1;
            this.c = i;
            this.d = i2;
            this.e = i3;
            return;
        }
        this.f = 1;
        this.g = i;
        this.h = i2;
        this.i = i3;
    }
}
