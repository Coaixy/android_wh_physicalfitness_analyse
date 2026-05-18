package com.opos.mobad.service.tasks;

import android.content.Context;
import com.omes.scorpion.OmasStub;
import com.opos.cmn.i.n;
import com.opos.mobad.c.d;
import com.opos.mobad.service.tasks.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    private Context b;
    private d g;
    private boolean c = false;
    private a.InterfaceC0971a d = null;
    private int e = 0;
    private b f = new b();

    /* renamed from: a, reason: collision with root package name */
    private n f8722a = new n(com.opos.mobad.service.c.a(), new Runnable() { // from class: com.opos.mobad.service.tasks.c.1

        /* renamed from: com.opos.mobad.service.tasks.c$1$1, reason: invalid class name and collision with other inner class name */
        public class RunnableC09721 implements Runnable {
            public RunnableC09721() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OmasStub.omasVoid(29, new Object[]{this});
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            OmasStub.omasVoid(1, new Object[]{this});
        }
    });

    public c(d dVar) {
        this.g = dVar;
    }

    public static /* synthetic */ Context a(c cVar) {
        return (Context) OmasStub.omasObject(30, new Object[]{cVar});
    }

    private boolean b() {
        return OmasStub.omasBoolean(31, new Object[]{this});
    }

    public static /* synthetic */ a.InterfaceC0971a d(c cVar) {
        return (a.InterfaceC0971a) OmasStub.omasObject(34, new Object[]{cVar});
    }

    public static /* synthetic */ b f(c cVar) {
        return (b) OmasStub.omasObject(36, new Object[]{cVar});
    }

    public static /* synthetic */ d g(c cVar) {
        return (d) OmasStub.omasObject(37, new Object[]{cVar});
    }

    public static /* synthetic */ n h(c cVar) {
        return (n) OmasStub.omasObject(38, new Object[]{cVar});
    }

    public void a() {
        OmasStub.omasVoid(39, new Object[]{this});
    }

    public void a(Context context, boolean z, int i, a.InterfaceC0971a interfaceC0971a) {
        OmasStub.omasVoid(40, new Object[]{this, context, Boolean.valueOf(z), Integer.valueOf(i), interfaceC0971a});
    }
}
