package com.opos.cmn.func.dl.base.b;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    private d f7446a;
    private Executor b;
    private ThreadPoolExecutor c;
    private ThreadPoolExecutor d;
    private ThreadPoolExecutor e;

    public c(d dVar) {
        this.f7446a = dVar;
        this.b = dVar.a();
    }

    @Override // com.opos.cmn.func.dl.base.b.d
    public final synchronized Executor a() {
        return this.b;
    }

    @Override // com.opos.cmn.func.dl.base.b.d
    public final synchronized ThreadPoolExecutor b() {
        try {
            if (this.c == null) {
                this.c = this.f7446a.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    @Override // com.opos.cmn.func.dl.base.b.d
    public final synchronized ThreadPoolExecutor c() {
        try {
            if (this.d == null) {
                this.d = this.f7446a.c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    @Override // com.opos.cmn.func.dl.base.b.d
    public final synchronized ThreadPoolExecutor d() {
        try {
            if (this.e == null) {
                this.e = this.f7446a.d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
