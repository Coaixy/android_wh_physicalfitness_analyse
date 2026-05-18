package com.tianmu.c.b.d.e;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.listener.d;
import com.tianmu.biz.utils.e1;
import com.tianmu.biz.widget.h;
import com.tianmu.c.b.b.e;
import com.tianmu.c.j.f;
import com.tianmu.c.p.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.tianmu.c.b.d.e.b.c {
    private final com.tianmu.c.j.c q;
    private final h r;
    private com.tianmu.c.b.d.e.c.a s;
    private ViewGroup t;
    private int u;
    private int v;
    private com.tianmu.biz.listener.a w;
    private d x;
    private final View.OnLongClickListener y;

    /* renamed from: com.tianmu.c.b.d.e.a$a, reason: collision with other inner class name */
    public class C1071a extends com.tianmu.biz.listener.a {
        final a d;

        public C1071a(a aVar) {
            this.d = aVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.a(view);
        }
    }

    public class b implements d {

        /* renamed from: a, reason: collision with root package name */
        final a f10508a;

        public b(a aVar) {
            this.f10508a = aVar;
        }

        @Override // com.tianmu.biz.listener.d
        public void onClick(View view, int i, com.tianmu.c.q.e.a aVar) {
            if (this.f10508a.s != null) {
                this.f10508a.s.c();
            }
            if (this.f10508a.r == null || this.f10508a.r.getInteractClickListener() == null) {
                return;
            }
            this.f10508a.r.getInteractClickListener().onClick(view, i, aVar);
        }
    }

    public class c implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10509a;

        public c(a aVar) {
            this.f10509a = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (((e) this.f10509a).n != null) {
                String Q = ((InterstitialAdInfo) ((e) this.f10509a).n).getAdData().Q();
                if (!TextUtils.isEmpty(Q)) {
                    TargetViewFeedbackActivity.startActivity(this.f10509a.getContext(), Q);
                    return true;
                }
            }
            return false;
        }
    }

    public a(@NonNull InterstitialAd interstitialAd, @NonNull InterstitialAdInfo interstitialAdInfo, @NonNull com.tianmu.c.j.c cVar, @NonNull h hVar) {
        super(interstitialAd);
        this.w = new C1071a(this);
        this.x = new b(this);
        this.y = new c(this);
        setAdInfo(interstitialAdInfo);
        this.q = cVar;
        this.r = hVar;
        j();
    }

    private int getMaterialType() {
        try {
            return this.q.G();
        } catch (Exception unused) {
            return 2;
        }
    }

    private int getStyleDefault() {
        return getMaterialType() != 4 ? 1 : 2;
    }

    private int getStyleEnvelope() {
        return getMaterialType() != 4 ? 6 : 7;
    }

    private String getStyleId() {
        try {
            return this.q.g().a();
        } catch (Exception unused) {
            return "0001";
        }
    }

    private int getStyleSecondJump() {
        return getMaterialType() != 4 ? 9 : 8;
    }

    private void l() {
        boolean z;
        String styleId = getStyleId();
        int hashCode = styleId.hashCode();
        if (hashCode != 1477634) {
            if (hashCode == 1477635 && styleId.equals("0003")) {
                z = true;
            }
            z = -1;
        } else {
            if (styleId.equals("0002")) {
                z = false;
            }
            z = -1;
        }
        com.tianmu.c.b.d.e.c.a a2 = com.tianmu.c.b.d.e.c.a.a(this, z ? !z ? getStyleDefault() : getStyleSecondJump() : getStyleEnvelope(), getAdInfo(), this.o, this.r.l(), this.u);
        this.s = a2;
        a2.b(this.w);
        this.s.a(this.x);
        this.s.a(this.r.getCloseListener());
        this.s.a(this.y);
        this.s.e(getAdInfo().getShowType());
        this.s.b(this.v);
        this.s.n();
        this.s.z();
        addView(this.s.m(), new RelativeLayout.LayoutParams(-1, -1));
        this.s.b(e1.c(getContext()), e1.b(getContext()));
        this.t = this.s.h();
        n();
        if (this.s.f() != null) {
            for (int i = 0; i < this.s.f().size(); i++) {
                this.s.f().get(i).setOnClickListener(this.w);
            }
        }
    }

    private void m() {
    }

    private void n() {
        com.tianmu.c.b.d.e.c.a aVar;
        ViewGroup viewGroup;
        T t = this.m;
        if (t != 0) {
            f a2 = r.L().a(((InterstitialAd) t).getPosId());
            if (a2 == null || a2.l() || (aVar = this.s) == null || (viewGroup = this.t) == null) {
                return;
            }
            aVar.a((View) viewGroup);
        }
    }

    @Override // com.tianmu.c.b.d.e.b.c, com.tianmu.c.b.b.e
    public void e() {
        super.e();
        h hVar = this.r;
        if (hVar != null) {
            hVar.m();
        }
    }

    @Override // com.tianmu.c.b.d.e.b.c, com.tianmu.c.b.b.e
    public void f() {
        super.f();
        com.tianmu.c.b.d.e.c.a aVar = this.s;
        if (aVar != null) {
            aVar.t();
            this.s = null;
        }
    }

    public com.tianmu.c.b.d.e.c.a getInterstitialBase() {
        return this.s;
    }

    public void i() {
        l();
    }

    public void j() {
        m();
    }

    public void k() {
        g();
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.k.b
    public void onViewExpose() {
        super.onViewExpose();
        com.tianmu.c.b.d.e.c.a aVar = this.s;
        if (aVar != null) {
            aVar.B();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            com.tianmu.c.b.d.e.c.a aVar = this.s;
            if (aVar != null) {
                aVar.w();
                return;
            }
            return;
        }
        com.tianmu.c.b.d.e.c.a aVar2 = this.s;
        if (aVar2 != null) {
            aVar2.s();
        }
    }

    public void setClosePosition(int i) {
        this.v = i;
    }

    public void setCountdownRemainTime(int i) {
        this.u = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        com.tianmu.c.b.d.e.c.a aVar = this.s;
        if (aVar != null) {
            aVar.c();
        }
        h hVar = this.r;
        if (hVar == null || hVar.getClickListener() == null) {
            return;
        }
        this.r.getClickListener().onSingleClick(view);
    }
}
