package com.opos.mobad.video.player.g;

import android.content.Context;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends View {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC1015a f9733a;
    private boolean b;
    private volatile boolean c;

    /* renamed from: com.opos.mobad.video.player.g.a$a, reason: collision with other inner class name */
    public interface InterfaceC1015a {
        void a();

        void a(boolean z);

        void b();
    }

    public a(Context context) {
        super(context);
        this.b = false;
        this.c = false;
    }

    public void a() {
        if (this.f9733a != null) {
            this.f9733a = null;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        InterfaceC1015a interfaceC1015a = this.f9733a;
        if (interfaceC1015a != null) {
            interfaceC1015a.b();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        InterfaceC1015a interfaceC1015a = this.f9733a;
        if (interfaceC1015a != null) {
            interfaceC1015a.a();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        a(i == 0);
    }

    public void a(InterfaceC1015a interfaceC1015a) {
        this.f9733a = interfaceC1015a;
        if (!this.b || interfaceC1015a == null) {
            return;
        }
        interfaceC1015a.b();
    }

    public void a(boolean z) {
        if (this.c == (!z)) {
            this.c = z;
            InterfaceC1015a interfaceC1015a = this.f9733a;
            if (interfaceC1015a != null) {
                interfaceC1015a.a(z);
            }
        }
    }
}
