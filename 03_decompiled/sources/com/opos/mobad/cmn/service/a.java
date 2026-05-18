package com.opos.mobad.cmn.service;

import android.content.Context;
import com.opos.mobad.ui.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f8173a;
    private volatile com.opos.mobad.cmn.func.a b;
    private volatile com.opos.mobad.activity.webview.a c;

    public static final a a() {
        a aVar;
        a aVar2 = f8173a;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (a.class) {
            try {
                aVar = f8173a;
                if (aVar == null) {
                    aVar = new a();
                    f8173a = aVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public com.opos.mobad.cmn.func.a b() {
        return this.b;
    }

    public com.opos.mobad.activity.webview.a c() {
        return this.c;
    }

    public void d() {
        this.b = null;
        this.c = null;
    }

    public void a(Context context, b.a aVar) {
        b.a().a(aVar);
    }

    public void a(com.opos.mobad.cmn.func.a aVar, com.opos.mobad.activity.webview.a aVar2) {
        this.b = aVar;
        this.c = aVar2;
    }
}
