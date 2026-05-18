package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Bundle;
import com.amap.api.col.p0003nsl.bt;
import com.amap.api.col.p0003nsl.bz;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class be extends qd implements bt.a {

    /* renamed from: a, reason: collision with root package name */
    private bt f2486a;
    private bv b;
    private by c;
    private Context d;
    private Bundle e;
    private boolean g;

    private be(by byVar, Context context) {
        this.e = new Bundle();
        this.g = false;
        this.c = byVar;
        this.d = context;
    }

    private String d() {
        return dy.c(this.d);
    }

    private void e() throws IOException {
        bt btVar = new bt(new bu(this.c.getUrl(), d(), this.c.v(), this.c.w()), this.c.getUrl(), this.d, this.c);
        this.f2486a = btVar;
        btVar.a(this);
        by byVar = this.c;
        this.b = new bv(byVar, byVar);
        if (this.g) {
            return;
        }
        this.f2486a.a();
    }

    public final void a() {
        this.g = true;
        bt btVar = this.f2486a;
        if (btVar != null) {
            btVar.b();
        } else {
            cancelTask();
        }
        bv bvVar = this.b;
        if (bvVar != null) {
            bvVar.a();
        }
    }

    public final void b() {
        Bundle bundle = this.e;
        if (bundle != null) {
            bundle.clear();
            this.e = null;
        }
    }

    @Override // com.amap.api.col.3nsl.bt.a
    public final void c() {
        bv bvVar = this.b;
        if (bvVar != null) {
            bvVar.b();
        }
    }

    @Override // com.amap.api.col.p0003nsl.qd
    public final void runTask() {
        if (this.c.u()) {
            this.c.a(bz.a.file_io_exception);
            return;
        }
        try {
            e();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public be(by byVar, Context context, byte b) {
        this(byVar, context);
    }
}
