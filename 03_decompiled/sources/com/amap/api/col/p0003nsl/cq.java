package com.amap.api.col.p0003nsl;

import android.opengl.GLES20;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class cq {

    /* renamed from: a, reason: collision with root package name */
    public int f2513a;
    public int b;
    public int c;
    private boolean d;

    public final void a() {
        int i = this.f2513a;
        if (i >= 0) {
            GLES20.glDeleteProgram(i);
        }
        int i2 = this.b;
        if (i2 >= 0) {
            GLES20.glDeleteShader(i2);
        }
        int i3 = this.c;
        if (i3 >= 0) {
            GLES20.glDeleteShader(i3);
        }
        this.d = true;
    }
}
