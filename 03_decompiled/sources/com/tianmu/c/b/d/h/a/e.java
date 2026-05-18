package com.tianmu.c.b.d.h.a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.biz.utils.a0;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.b.d.f.c.f;
import com.tianmu.c.g.c1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends b {
    protected RelativeLayout i;
    protected TextView j;
    private FrameLayout k;
    protected boolean l;
    protected String m;
    protected f n;

    public e(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(c1.f10575a, (ViewGroup) this, false);
        this.f10555a = viewGroup;
        this.i = (RelativeLayout) viewGroup.findViewById(c1.b);
        this.j = (TextView) this.f10555a.findViewById(c1.c);
        this.k = (FrameLayout) this.f10555a.findViewById(c1.d);
        AdTargetView adTargetView = (AdTargetView) this.f10555a.findViewById(c1.e);
        this.c = adTargetView;
        adTargetView.setRadio(3);
        this.d = (ImageView) this.f10555a.findViewById(c1.f);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void b() {
        super.b();
    }

    public boolean c() {
        return true;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public View getClickView() {
        return this.f10555a;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public View getView() {
        return this.f10555a;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void setColorString(String str) {
        this.m = str;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void setContainerPadding(com.tianmu.c.b.d.f.c.e eVar) {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout == null || eVar == null) {
            return;
        }
        relativeLayout.setPadding(eVar.b(), eVar.d(), eVar.c(), eVar.a());
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void setContainerRadius(f fVar) {
        this.n = fVar;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void setHideBackground(boolean z) {
        this.l = z;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void setTextAutoScroll(boolean z) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r6 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
    
        r3 = r2.j;
        r4 = android.text.TextUtils.TruncateAt.END;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
    
        r3 = r2.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (r6 != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // com.tianmu.c.b.d.h.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(float r3, java.lang.String r4, boolean r5, boolean r6, com.tianmu.c.b.d.f.c.e r7) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.j
            if (r0 == 0) goto L4c
            r1 = 0
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto Lc
            r0.setTextSize(r3)
        Lc:
            android.widget.TextView r3 = r2.j     // Catch: java.lang.Exception -> L15
            int r4 = android.graphics.Color.parseColor(r4)     // Catch: java.lang.Exception -> L15
            r3.setTextColor(r4)     // Catch: java.lang.Exception -> L15
        L15:
            boolean r3 = r2.c()
            r4 = 0
            if (r3 == 0) goto L32
            if (r5 == 0) goto L25
            android.widget.TextView r3 = r2.j
            r4 = 1
            r3.setSelected(r4)
            goto L35
        L25:
            if (r6 == 0) goto L2f
        L27:
            android.widget.TextView r3 = r2.j
            android.text.TextUtils$TruncateAt r4 = android.text.TextUtils.TruncateAt.END
        L2b:
            r3.setEllipsize(r4)
            goto L35
        L2f:
            android.widget.TextView r3 = r2.j
            goto L2b
        L32:
            if (r6 == 0) goto L2f
            goto L27
        L35:
            if (r7 == 0) goto L4c
            android.widget.TextView r3 = r2.j
            int r4 = r7.b()
            int r5 = r7.d()
            int r6 = r7.c()
            int r7 = r7.a()
            r3.setPadding(r4, r5, r6, r7)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.b.d.h.a.e.a(float, java.lang.String, boolean, boolean, com.tianmu.c.b.d.f.c.e):void");
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void b(int i, int i2, boolean z) {
        AdTargetView adTargetView;
        if (z && this.d != null) {
            this.c.setVisibility(8);
            return;
        }
        if (i <= 0 || i2 <= 0 || (adTargetView = this.c) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = adTargetView.getLayoutParams();
        layoutParams.width = z.a(i);
        layoutParams.height = z.a(i2);
        this.c.setLayoutParams(layoutParams);
        this.c.a(layoutParams.width, layoutParams.height);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a(int i, int i2) {
        a(this.i, i);
        if (i2 > 0) {
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            layoutParams.height = i2 - (this.i.getPaddingTop() + this.i.getPaddingBottom());
            this.k.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a(int i, int i2, boolean z) {
        ImageView imageView;
        ImageView imageView2;
        if (z && (imageView2 = this.d) != null) {
            imageView2.setVisibility(8);
            return;
        }
        if (i <= 0 || i2 <= 0 || (imageView = this.d) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = z.a(i);
        layoutParams.height = z.a(i2);
        this.d.setLayoutParams(layoutParams);
    }

    public void a(View view, int i) {
        if (view != null && i > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            view.setLayoutParams(layoutParams);
            int paddingLeft = i - (view.getPaddingLeft() + view.getPaddingRight());
            if (paddingLeft > 0) {
                ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
                layoutParams2.width = paddingLeft;
                this.j.setLayoutParams(layoutParams2);
            }
        }
    }

    public void a(f fVar) {
        RelativeLayout relativeLayout;
        GradientDrawable a2 = fVar == null ? a0.a(getContext(), this.m) : a0.a(getContext(), this.m, fVar.b(), fVar.d(), fVar.c(), fVar.a());
        if (a2 == null || (relativeLayout = this.i) == null) {
            return;
        }
        relativeLayout.setBackground(a2);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a(String str, String str2, String str3, String str4, String str5, String str6) {
        super.a(str, str2, str3, str4, str5, str6);
        if (this.j != null) {
            this.j.setText(getContent());
        }
        if (this.l) {
            return;
        }
        a(this.n);
    }
}
