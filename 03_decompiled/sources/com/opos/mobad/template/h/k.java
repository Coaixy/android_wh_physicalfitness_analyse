package com.opos.mobad.template.h;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.alibaba.idst.nui.FileUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.template.a;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k extends d {
    private TextView A;
    private TextView B;
    private TextView C;
    private a.InterfaceC0977a D;
    protected Context f;
    protected LinearLayout g;
    protected TextView h;
    com.opos.mobad.template.cmn.p i;
    private com.opos.mobad.d.a j;
    private int l;
    private LinearLayout m;
    private com.opos.mobad.template.cmn.w n;
    private LinearLayout o;
    private TextView p;
    private TextView q;
    private com.opos.mobad.template.cmn.w r;
    private TextView s;
    private ImageView t;
    private com.opos.mobad.template.cmn.w u;
    private com.opos.mobad.template.k.c v;
    private TextView w;
    private com.opos.mobad.template.a.c x;
    private com.opos.mobad.template.cmn.q y;
    private RelativeLayout z;

    public k(Context context, com.opos.mobad.d.a aVar) {
        super(context);
        this.l = -16777216;
        this.i = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.k.2
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                k kVar = k.this;
                if (kVar.e || kVar.D == null) {
                    return;
                }
                k.this.D.a(6, iArr);
            }
        };
        this.f = context.getApplicationContext();
        this.j = aVar;
        this.d = Color.parseColor("#EB493D");
        f();
        g();
        d();
        b(context);
        d(context);
        c(context);
        e();
        a(context);
        i();
    }

    private void i() {
        com.opos.mobad.template.a.c cVar = new com.opos.mobad.template.a.c(getContext());
        this.x = cVar;
        cVar.setGravity(3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 8.0f);
        this.g.addView(this.x, layoutParams);
    }

    private void j() {
        this.A.setTextSize(1, 18.0f);
        this.A.setLetterSpacing(0.1f);
        this.A.setText("**");
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 12.0f);
        layoutParams.removeRule(15);
        this.z.updateViewLayout(this.A, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.B.getLayoutParams();
        layoutParams2.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 13.0f);
        this.z.updateViewLayout(this.B, layoutParams2);
    }

    public void d() {
        LinearLayout linearLayout = new LinearLayout(this.f);
        this.g = linearLayout;
        linearLayout.setOrientation(1);
        this.n = new com.opos.mobad.template.cmn.w(this.f);
        this.n.a(com.opos.cmn.an.h.f.a.a(this.f, 12.0f));
        this.n.setBackgroundColor(Color.argb(138, 66, 70, 76));
        this.g.addView(this.n, new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f, 258.0f), com.opos.cmn.an.h.f.a.a(this.f, 108.0f)));
        int a2 = com.opos.cmn.an.h.f.a.a(getContext(), 8.0f);
        com.opos.mobad.template.cmn.e eVar = new com.opos.mobad.template.cmn.e(this.f, Color.argb(255, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 73, 61));
        float f = a2;
        eVar.a(f, 0.0f, 0.0f, f);
        eVar.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f, 59.0f), com.opos.cmn.an.h.f.a.a(this.f, 40.0f));
        layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 56.0f);
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(this.f, 12.0f);
        this.n.addView(eVar, layoutParams);
        Context context = this.f;
        com.opos.mobad.template.cmn.u uVar = new com.opos.mobad.template.cmn.u(context, com.opos.cmn.an.h.f.a.a(context, 7.0f));
        uVar.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f, 10.0f), com.opos.cmn.an.h.f.a.a(this.f, 54.0f));
        layoutParams2.addRule(1, eVar.getId());
        layoutParams2.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 49.0f);
        this.n.addView(uVar, layoutParams2);
        com.opos.mobad.template.cmn.e eVar2 = new com.opos.mobad.template.cmn.e(this.f, Color.argb(255, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 73, 61));
        eVar2.a(0.0f, f, f, 0.0f);
        eVar2.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f, 165.0f), com.opos.cmn.an.h.f.a.a(this.f, 40.0f));
        layoutParams3.addRule(1, uVar.getId());
        layoutParams3.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 56.0f);
        this.n.addView(eVar2, layoutParams3);
        RelativeLayout relativeLayout = new RelativeLayout(this.f);
        int a3 = com.opos.cmn.an.h.f.a.a(this.f, 12.0f);
        relativeLayout.setPadding(a3, a3, a3, a3);
        this.n.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        com.opos.mobad.template.cmn.x xVar = new com.opos.mobad.template.cmn.x(this.f);
        xVar.setId(View.generateViewId());
        xVar.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.f, 40.0f));
        layoutParams4.addRule(12);
        relativeLayout.addView(xVar, layoutParams4);
        com.opos.mobad.template.cmn.p.a(xVar, this.i);
        LinearLayout linearLayout2 = new LinearLayout(this.f);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f, 64.0f), -1);
        linearLayout2.setGravity(17);
        xVar.addView(linearLayout2, layoutParams5);
        this.z = new RelativeLayout(this.f);
        linearLayout2.addView(this.z, new LinearLayout.LayoutParams(-2, -2));
        TextView textView = new TextView(this.f);
        this.A = textView;
        textView.setId(View.generateViewId());
        this.A.setTextColor(-1);
        this.A.setTextSize(1, 18.0f);
        TextPaint paint = this.A.getPaint();
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        this.z.addView(this.A, layoutParams6);
        TextView textView2 = new TextView(this.f);
        this.B = textView2;
        textView2.setTextColor(-1);
        this.B.setTextSize(1, 12.0f);
        this.B.setText("元");
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams7.leftMargin = com.opos.cmn.an.h.f.a.a(this.f, 1.0f);
        layoutParams7.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 14.0f);
        layoutParams7.addRule(1, this.A.getId());
        this.z.addView(this.B, layoutParams7);
        View view = new View(this.f);
        view.setBackgroundResource(R.drawable.opos_mobad_coupons_v_line2);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f, 1.0f), com.opos.cmn.an.h.f.a.a(this.f, 24.0f));
        layoutParams8.gravity = 16;
        xVar.addView(view, layoutParams8);
        this.C = new TextView(this.f);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        this.C.setPadding(a3, a3, a3, a3);
        this.C.setTextSize(1, 12.0f);
        this.C.setLines(1);
        this.C.setSingleLine(true);
        this.C.setGravity(16);
        this.C.setEllipsize(TextUtils.TruncateAt.END);
        this.C.setTextColor(-1);
        xVar.addView(this.C, layoutParams9);
        LinearLayout linearLayout3 = new LinearLayout(this.f);
        this.m = linearLayout3;
        linearLayout3.setOrientation(0);
        relativeLayout.addView(this.m, new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.f, 36.0f)));
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(12);
        layoutParams10.bottomMargin = com.opos.cmn.an.h.f.a.a(this.f, 42.0f);
        addView(this.g, layoutParams10);
        this.n.setVisibility(4);
    }

    public void e() {
        LinearLayout linearLayout = new LinearLayout(this.f);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = h();
        linearLayout.setGravity(16);
        TextView textView = new TextView(this.f);
        this.h = textView;
        textView.setTextColor(-1);
        this.h.setTextSize(1, 14.0f);
        this.h.setMaxEms(7);
        this.h.setLines(1);
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        TextPaint paint = this.h.getPaint();
        paint.setStrokeWidth(0.8f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        linearLayout.addView(this.h);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams2.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.0f);
        com.opos.mobad.template.k.c a2 = com.opos.mobad.template.k.c.a(getContext(), 0, 0, this.j);
        this.v = a2;
        linearLayout.addView(a2, layoutParams2);
        this.g.addView(linearLayout, layoutParams);
    }

    public void f() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.f, 280.0f));
        int a2 = com.opos.cmn.an.h.f.a.a(this.f, 16.0f);
        setPadding(a2, 0, a2, 0);
        layoutParams.addRule(12);
        setLayoutParams(layoutParams);
    }

    public void g() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ColorUtils.setAlphaComponent(this.l, 255), ColorUtils.setAlphaComponent(this.l, 255), ColorUtils.setAlphaComponent(this.l, 200), ColorUtils.setAlphaComponent(this.l, 160), ColorUtils.setAlphaComponent(this.l, 0)});
        gradientDrawable.setShape(0);
        setBackground(gradientDrawable);
    }

    public int h() {
        return com.opos.cmn.an.h.f.a.a(this.f, 16.0f);
    }

    @Override // com.opos.mobad.template.h.d, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.u.clearAnimation();
        this.n.clearAnimation();
        super.onDetachedFromWindow();
    }

    private void d(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.o = linearLayout;
        linearLayout.setId(View.generateViewId());
        this.o.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(this.f, 36.0f));
        layoutParams.setMarginEnd(com.opos.cmn.an.h.f.a.a(context, 6.0f));
        layoutParams.weight = 1.0f;
        this.o.setGravity(16);
        this.m.addView(this.o, layoutParams);
        TextView textView = new TextView(context);
        this.p = textView;
        textView.setGravity(3);
        this.p.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.p.setTextColor(Color.argb(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 255, 255, 255));
        com.opos.mobad.template.h.a(this.p);
        this.p.setLines(1);
        TextView textView2 = this.p;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.p.setTextSize(1, 14.0f);
        this.o.addView(this.p);
        TextView textView3 = new TextView(context);
        this.q = textView3;
        textView3.setGravity(3);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 1.0f);
        this.q.setLayoutParams(layoutParams2);
        this.q.setLines(1);
        this.q.setEllipsize(truncateAt);
        this.q.setTextColor(Color.argb(102, 255, 255, 255));
        this.q.setTextSize(1, 10.0f);
        this.o.addView(this.q);
    }

    @Override // com.opos.mobad.template.h.d
    public void a() {
        Interpolator create = PathInterpolatorCompat.create(0.3f, 0.0f, 0.2f, 1.0f);
        this.n.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(500L);
        animatorSet.setInterpolator(create);
        animatorSet.play(ObjectAnimator.ofFloat(this.n, "alpha", 0.0f, 1.0f)).with(ObjectAnimator.ofFloat(this.n, "translationX", -(this.n.getWidth() - com.opos.cmn.an.h.f.a.a(this.f, 200.0f)), 0.0f));
        animatorSet.start();
    }

    @Override // com.opos.mobad.template.h.d
    public void b() {
        com.opos.mobad.template.cmn.q qVar = this.y;
        if (qVar != null) {
            qVar.a(this.d);
        }
        this.u.setBackgroundColor(this.d);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.u, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, this.c, this.d);
        ofInt.setDuration(350L);
        ofInt.setEvaluator(new ArgbEvaluator());
        ofInt.start();
    }

    @Override // com.opos.mobad.template.h.d
    public void c() {
        com.opos.mobad.template.cmn.q qVar = this.y;
        if (qVar != null) {
            qVar.a(this.d);
        }
        if (this.b) {
            b();
        }
    }

    private void a(Context context) {
        this.w = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.f, 8.0f);
        this.w.setTextSize(1, 14.0f);
        this.w.setMaxLines(2);
        this.w.setEllipsize(TextUtils.TruncateAt.END);
        this.w.setTextColor(ColorUtils.setAlphaComponent(-1, TbsListener.ErrorCode.INSTALL_FROM_UNZIP));
        this.g.addView(this.w, layoutParams);
    }

    private void b(Context context) {
        com.opos.mobad.template.cmn.w wVar = new com.opos.mobad.template.cmn.w(context);
        this.r = wVar;
        wVar.a(com.opos.cmn.an.h.f.a.a(context, 8.0f));
        this.r.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(context, 6.0f);
        this.m.addView(this.r, layoutParams);
        ImageView imageView = new ImageView(context);
        this.t = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        int a2 = com.opos.cmn.an.h.f.a.a(context, 36.0f);
        this.r.addView(this.t, new RelativeLayout.LayoutParams(a2, a2));
    }

    private void c(final Context context) {
        com.opos.mobad.template.cmn.w wVar = new com.opos.mobad.template.cmn.w(context);
        this.u = wVar;
        wVar.setId(View.generateViewId());
        this.u.setBackgroundColor(this.c);
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
        this.s.setLayoutParams(new RelativeLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(context, 28.0f)));
        this.s.setTextSize(1, 12.0f);
        this.s.setGravity(17);
        int a2 = com.opos.cmn.an.h.f.a.a(context, 10.0f);
        this.s.setPadding(a2, 0, a2, 0);
        com.opos.mobad.template.h.a(this.s);
        this.s.setTextColor(-1);
        this.u.addView(this.s);
        this.s.post(new Runnable() { // from class: com.opos.mobad.template.h.k.1
            @Override // java.lang.Runnable
            public void run() {
                k kVar = k.this;
                if (kVar.e) {
                    return;
                }
                k.this.u.a(kVar.s.getHeight() > 0 ? k.this.s.getHeight() / 2 : com.opos.cmn.an.h.f.a.a(context, 16.0f));
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        this.m.addView(this.u, layoutParams);
    }

    @Override // com.opos.mobad.template.h.d
    public void a(Bitmap bitmap) {
        if (bitmap == null) {
            this.r.setVisibility(8);
        } else {
            this.r.setVisibility(0);
            this.t.setImageBitmap(bitmap);
        }
    }

    @Override // com.opos.mobad.template.h.d
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.v.a(interfaceC0977a);
        this.x.a(interfaceC0977a);
        this.D = interfaceC0977a;
    }

    @Override // com.opos.mobad.template.h.d
    public void a(com.opos.mobad.template.cmn.q qVar) {
        if (qVar != null) {
            this.y = qVar;
            com.opos.mobad.template.cmn.p.a(this.u, qVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0097 A[ORIG_RETURN, RETURN] */
    @Override // com.opos.mobad.template.h.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.opos.mobad.template.d.b r6) {
        /*
            r5 = this;
            android.widget.TextView r0 = r5.p
            java.lang.String r1 = r6.b
            r0.setText(r1)
            android.widget.TextView r0 = r5.h
            java.lang.String r1 = r6.b
            r0.setText(r1)
            android.widget.TextView r0 = r5.q
            java.lang.String r1 = r6.f8864a
            r0.setText(r1)
            android.widget.TextView r0 = r5.s
            java.lang.String r1 = r6.j
            r0.setText(r1)
            android.widget.TextView r0 = r5.w
            java.lang.String r1 = r6.f8864a
            r0.setText(r1)
            com.opos.mobad.template.k.c r0 = r5.v
            boolean r1 = r6.p
            boolean r2 = r6.e
            com.opos.mobad.template.d.e r3 = r6.g
            java.lang.String r4 = r6.i
            r0.a(r1, r2, r3, r4)
            com.opos.mobad.template.d.a r0 = r6.u
            if (r0 == 0) goto L46
            com.opos.mobad.template.a.c r0 = r5.x
            r1 = 0
            r0.setVisibility(r1)
            com.opos.mobad.template.a.c r0 = r5.x
            com.opos.mobad.template.d.a r1 = r6.u
            java.lang.String r2 = r1.f8863a
            java.lang.String r1 = r1.b
            r0.a(r2, r1)
            goto L4d
        L46:
            com.opos.mobad.template.a.c r0 = r5.x
            r1 = 8
            r0.setVisibility(r1)
        L4d:
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.J
            java.lang.String r1 = "EXT_PARAM_KEY_QPON_VALUE"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L6d
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.J
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L6d
            java.lang.String r0 = com.opos.mobad.template.h.a(r0)
            r5.a(r0)
            goto L70
        L6d:
            r5.j()
        L70:
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.J
            java.lang.String r1 = "EXT_PARAM_KEY_TYPE_DOWNLOAD"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L97
            java.util.Map<java.lang.String, java.lang.String> r6 = r6.J
            java.lang.Object r6 = r6.get(r1)
            java.lang.String r0 = "1"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L91
            android.widget.TextView r6 = r5.C
            java.lang.String r0 = "下载领专属优惠券"
        L8d:
            r6.setText(r0)
            goto L97
        L91:
            android.widget.TextView r6 = r5.C
            java.lang.String r0 = "打开领专属优惠券"
            goto L8d
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.h.k.a(com.opos.mobad.template.d.b):void");
    }

    private void a(String str) {
        float f;
        Context context;
        int a2;
        boolean contains = str.contains(FileUtil.FILE_EXTENSION_SEPARATOR);
        this.A.setText(str);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.B.getLayoutParams();
        if (str.length() < (contains ? 1 : 0) + 4) {
            this.A.setTextSize(1, 18.0f);
            a2 = com.opos.cmn.an.h.f.a.a(this.f, 14.0f);
        } else {
            if (str.length() < (contains ? 1 : 0) + 5) {
                this.A.setTextSize(1, 14.0f);
                context = this.f;
                f = 13.0f;
            } else if (str.length() >= (contains ? 1 : 0) + 6) {
                j();
                return;
            } else {
                f = 12.0f;
                this.A.setTextSize(1, 12.0f);
                context = this.f;
            }
            a2 = com.opos.cmn.an.h.f.a.a(context, f);
        }
        layoutParams.topMargin = a2;
        this.z.updateViewLayout(this.B, layoutParams);
    }
}
