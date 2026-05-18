package com.opos.exoplayer.core.a;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f7566a = new a().a();
    public final int b;
    public final int c;
    public final int d;
    private AudioAttributes e;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f7567a = 0;
        private int b = 0;
        private int c = 1;

        public b a() {
            return new b(this.f7567a, this.b, this.c);
        }
    }

    private b(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @TargetApi(21)
    public AudioAttributes a() {
        if (this.e == null) {
            this.e = new AudioAttributes.Builder().setContentType(this.b).setFlags(this.c).setUsage(this.d).build();
        }
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
    }

    public int hashCode() {
        return ((((this.b + 527) * 31) + this.c) * 31) + this.d;
    }
}
