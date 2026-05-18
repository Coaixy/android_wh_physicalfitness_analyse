package com.tianmu.c.b.d.h.a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.a0;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.b.d.f.c.f;
import com.tianmu.c.g.z0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends e {
    private ImageView o;
    private String p;
    private String q;
    private int r;
    private int s;
    private int t;

    /* renamed from: com.tianmu.c.b.d.h.a.a$a, reason: collision with other inner class name */
    public class C1079a extends com.tianmu.listener.b {

        /* renamed from: a, reason: collision with root package name */
        final a f10553a;

        public C1079a(a aVar) {
            this.f10553a = aVar;
        }

        @Override // com.tianmu.listener.b
        public void onError() {
            this.f10553a.e();
        }
    }

    public class b extends com.tianmu.listener.b {

        /* renamed from: a, reason: collision with root package name */
        final a f10554a;

        public b(a aVar) {
            this.f10554a = aVar;
        }

        @Override // com.tianmu.listener.b
        public void onError() {
            this.f10554a.d();
        }
    }

    public a(Context context) {
        super(context);
        this.t = 15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.o != null) {
            TianmuSDK.getInstance().getImageLoader().loadRoundResImage(this.t, com.tianmu.c.g.b.z, this.o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        a(this.p, this.t, new b(this));
    }

    private void f() {
        a(this.q, this.t, new C1079a(this));
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void a() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(z0.f10632a, (ViewGroup) this, false);
        this.f10555a = viewGroup;
        this.i = (RelativeLayout) viewGroup.findViewById(z0.b);
        this.o = (ImageView) this.f10555a.findViewById(z0.c);
        AdTargetView adTargetView = (AdTargetView) this.f10555a.findViewById(z0.e);
        this.c = adTargetView;
        adTargetView.setRadio(10);
        this.d = (ImageView) this.f10555a.findViewById(z0.f);
        this.j = (TextView) this.f10555a.findViewById(z0.d);
    }

    @Override // com.tianmu.c.b.d.h.a.e
    public boolean c() {
        return true;
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void setContainerPadding(com.tianmu.c.b.d.f.c.e eVar) {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout == null || eVar == null) {
            return;
        }
        relativeLayout.setPadding(eVar.b(), eVar.d(), eVar.c(), eVar.a());
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void a(int i, int i2) {
        this.r = i;
        this.s = i2;
        a(this.i, i);
    }

    @Override // com.tianmu.c.b.d.h.a.e
    public void a(f fVar) {
        GradientDrawable a2;
        RelativeLayout relativeLayout;
        if (fVar == null) {
            int i = this.s;
            if (i > 0) {
                float f = (i / 3) * 2;
                float f2 = i / 2;
                if (this.r == i) {
                    f2 = f;
                }
                a2 = a0.a(getContext(), this.m, f, f2);
            } else {
                a2 = a0.a(getContext(), this.m, 15.0f, 10.0f);
            }
        } else {
            a2 = a0.a(getContext(), this.m, fVar.b(), fVar.d(), fVar.c(), fVar.a());
        }
        if (a2 == null || (relativeLayout = this.i) == null) {
            return;
        }
        relativeLayout.setBackground(a2);
    }

    private void a(String str, int i, com.tianmu.listener.b bVar) {
        if (!TextUtils.isEmpty(str)) {
            TianmuSDK.getInstance().getImageLoader().loadRoundImage(TianmuSDK.getInstance().getContext(), i, str, this.o, bVar);
        } else if (bVar != null) {
            bVar.onError();
        }
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void a(String str, String str2, String str3, String str4, String str5, String str6) {
        ImageView imageView;
        super.a(str, str2, str3, str4, str5, str6);
        this.p = str;
        this.q = str6;
        if (this.s > 0 && (imageView = this.o) != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i = this.s;
            layoutParams.width = i;
            layoutParams.height = i;
            this.o.setLayoutParams(layoutParams);
            this.t = this.s / 2;
        }
        if (!TextUtils.isEmpty(this.q)) {
            f();
        } else if (TextUtils.isEmpty(this.p)) {
            d();
        } else {
            e();
        }
    }
}
