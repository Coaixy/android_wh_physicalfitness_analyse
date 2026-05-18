package com.hihonor.push.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a1<TResult> {
    public boolean b;
    public TResult c;
    public Exception d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f5169a = new Object();
    public List<j0<TResult>> e = new ArrayList();

    public final void a() {
        synchronized (this.f5169a) {
            Iterator<j0<TResult>> it = this.e.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.e = null;
        }
    }

    public final Exception b() {
        Exception exc;
        synchronized (this.f5169a) {
            exc = this.d;
        }
        return exc;
    }

    public final TResult c() {
        TResult tresult;
        synchronized (this.f5169a) {
            try {
                if (this.d != null) {
                    throw new RuntimeException(this.d);
                }
                tresult = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    public final boolean d() {
        synchronized (this.f5169a) {
        }
        return false;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.f5169a) {
            try {
                if (this.b) {
                    d();
                    z = this.d == null;
                }
            } finally {
            }
        }
        return z;
    }

    public final a1<TResult> a(j0<TResult> j0Var) {
        synchronized (this.f5169a) {
            try {
                if (!this.b) {
                    this.e.add(j0Var);
                } else {
                    j0Var.a(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }
}
