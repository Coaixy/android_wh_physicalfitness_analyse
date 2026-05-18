package com.zx.a.I8b7;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class b0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f12611a;
    public final /* synthetic */ String b;
    public final /* synthetic */ File c;
    public final /* synthetic */ File d;

    public b0(c0 c0Var, File file, String str, File file2, File file3) {
        this.f12611a = file;
        this.b = str;
        this.c = file2;
        this.d = file3;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(1000L);
            this.f12611a.delete();
            new File(this.b).delete();
            this.c.delete();
            this.d.delete();
            t0.a(this.d);
        } catch (Throwable th) {
            c3.a(th);
        }
    }
}
