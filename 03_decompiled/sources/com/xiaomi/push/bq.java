package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.bx;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bq implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private String f12085a;

    /* renamed from: a, reason: collision with other field name */
    private WeakReference<Context> f198a;

    public bq(String str, WeakReference<Context> weakReference) {
        this.f12085a = str;
        this.f198a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f198a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (cb.a(this.f12085a) <= bp.f196a) {
            com.xiaomi.channel.commonutils.logger.b.b("=====> do not need clean db");
            return;
        }
        bt a2 = bt.a(this.f12085a);
        bs a3 = bs.a(this.f12085a);
        a2.a(a3);
        a3.a(br.a(context, this.f12085a, 1000));
        bx.a(context).a((bx.a) a2);
    }
}
