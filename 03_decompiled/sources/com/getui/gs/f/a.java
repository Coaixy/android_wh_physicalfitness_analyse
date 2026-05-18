package com.getui.gs.f;

import com.getui.gs.h.b;
import com.getui.gtc.base.util.NetworkUtil;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class a implements c {

    /* renamed from: a, reason: collision with root package name */
    final AtomicBoolean f4586a = new AtomicBoolean(false);
    protected long b;

    @Override // com.getui.gs.f.c
    public final void a() {
        if (!NetworkUtil.isNetWorkAvailable(com.getui.gs.a.d.a())) {
            com.getui.gs.h.a.a(String.format("%s upload task is waiting for network", this));
            return;
        }
        if (b() <= 0) {
            b.a.f4600a.f4599a.d(String.format("%s upload task failed: invalid patch size %s", this, Integer.valueOf(b())));
        } else {
            if (this.f4586a.getAndSet(true)) {
                return;
            }
            com.getui.gs.h.c.b().execute(new Runnable() { // from class: com.getui.gs.f.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (a.this.c()) {
                            int b = a.this.b();
                            int d = a.this.d();
                            int i = 0;
                            while (i < d) {
                                int i2 = i + b;
                                try {
                                    a.this.a(i, Math.min(i2, d) - 1);
                                    a.this.b = System.currentTimeMillis();
                                    Thread.sleep(new SecureRandom().nextInt(1000) + 500);
                                } catch (Throwable th) {
                                    String format = String.format("upload %s error", a.this);
                                    com.getui.gs.h.a.c(format + th);
                                    com.getui.gs.h.b.a(format, th);
                                }
                                i = i2;
                            }
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }
    }

    public abstract void a(int i, int i2) throws Throwable;

    public int b() {
        return 1;
    }

    public boolean c() {
        return true;
    }

    public abstract int d();
}
