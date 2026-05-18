package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Context f12429a;

    /* renamed from: a, reason: collision with other field name */
    private File f1078a;

    /* renamed from: a, reason: collision with other field name */
    private Runnable f1079a;

    private v(Context context, File file) {
        this.f12429a = context;
        this.f1078a = file;
    }

    public static void a(Context context, File file, final Runnable runnable) {
        new v(context, file) { // from class: com.xiaomi.push.v.1
            @Override // com.xiaomi.push.v
            public final void a(Context context2) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }.run();
    }

    public abstract void a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = null;
        try {
            try {
                if (this.f1078a == null) {
                    this.f1078a = new File(this.f12429a.getFilesDir(), "default_locker");
                }
                uVar = u.a(this.f12429a, this.f1078a);
                Runnable runnable = this.f1079a;
                if (runnable != null) {
                    runnable.run();
                }
                a(this.f12429a);
                if (uVar != null) {
                    uVar.a();
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (uVar != null) {
                    uVar.a();
                }
            }
        } catch (Throwable th) {
            if (uVar != null) {
                uVar.a();
            }
            throw th;
        }
    }
}
