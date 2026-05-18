package com.tianmu.biz.widget;

import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.t.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends g {
    private b y;

    public class a implements a.InterfaceC1059a {

        /* renamed from: a, reason: collision with root package name */
        final f f10425a;

        public a(f fVar) {
            this.f10425a = fVar;
        }

        @Override // com.tianmu.biz.widget.t.a.InterfaceC1059a
        public void a(ViewGroup viewGroup, int i, com.tianmu.c.q.e.a aVar) {
            com.tianmu.biz.listener.d dVar = this.f10425a.x;
            if (dVar != null) {
                dVar.onClick(viewGroup, i, aVar);
            }
        }
    }

    public interface b {
        void a();

        void a(boolean z);
    }

    private void s() {
        b bVar = this.y;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // com.tianmu.biz.widget.g
    public void a() {
        int i = this.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    s();
                    a(true);
                } else if (i == 5) {
                    s();
                    if (!this.k) {
                        f();
                    }
                    a(false);
                } else if (i == 6) {
                    b();
                }
            }
            s();
            a(false);
        } else {
            s();
            if (!this.k) {
                d();
            }
            a(false);
        }
        com.tianmu.biz.widget.t.a aVar = this.b;
        if (aVar != null) {
            aVar.setShowActionBarUi(this.i);
            this.b.setConfigRaft(this.j);
            this.b.a(j(), Color.parseColor(h()), o(), i(), k());
            this.b.setBottomMargin(this.m);
            if (this.v) {
                this.b.b();
            }
            this.b.setInteractionListener(new a(this));
            RelativeLayout.LayoutParams a2 = h1.a(-2, -2, z.a(this.b.getBottomMargin()));
            this.c = a2;
            this.f10426a.addView(this.b, a2);
        }
    }

    public void a(b bVar) {
        this.y = bVar;
    }

    private void a(boolean z) {
        b bVar = this.y;
        if (bVar != null) {
            bVar.a(z);
        }
    }
}
