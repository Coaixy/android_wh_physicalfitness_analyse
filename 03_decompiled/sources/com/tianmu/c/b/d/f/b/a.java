package com.tianmu.c.b.d.f.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.ad.model.INativeBase;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.biz.utils.b1;
import com.tianmu.biz.utils.c0;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.m;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.biz.widget.s.b;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.i1;
import com.tianmu.e.u.g;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends RelativeLayout implements INativeBase, com.tianmu.biz.listener.b {
    private View A;
    private boolean B;

    /* renamed from: a, reason: collision with root package name */
    protected RelativeLayout f10528a;
    protected RelativeLayout b;
    protected FrameLayout c;
    protected FrameLayout d;
    protected ImageView e;
    protected AdTargetView f;
    protected TextView g;
    protected TextView h;
    protected TextView i;
    protected TextView j;
    protected ImageView k;
    protected ImageView l;
    protected Context m;
    protected com.tianmu.c.b.d.f.a.a n;
    protected NativeExpressAdInfo o;
    protected View p;
    private com.tianmu.listener.b q;
    private boolean r;
    private com.tianmu.biz.widget.interaction.slideanimalview.a s;
    private com.tianmu.biz.widget.t.e.b t;
    protected com.tianmu.biz.widget.s.b u;
    protected ImageView v;
    protected int w;
    protected int x;
    private IViewLifecycleCallbacks y;
    private boolean z;

    /* renamed from: com.tianmu.c.b.d.f.b.a$a, reason: collision with other inner class name */
    public class ViewOnLongClickListenerC1075a implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10529a;

        public ViewOnLongClickListenerC1075a(a aVar) {
            this.f10529a = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NativeExpressAdInfo nativeExpressAdInfo = this.f10529a.o;
            if (nativeExpressAdInfo != null && nativeExpressAdInfo.getAdData() != null) {
                String Q = this.f10529a.o.getAdData().Q();
                if (!TextUtils.isEmpty(Q)) {
                    TargetViewFeedbackActivity.startActivity(this.f10529a.m, Q);
                    return true;
                }
            }
            return false;
        }
    }

    public class b extends com.tianmu.biz.listener.a {
        final a d;

        public b(a aVar) {
            this.d = aVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            com.tianmu.c.r.a.e.a videoStatusBean;
            boolean z;
            NativeExpressAdInfo nativeExpressAdInfo = this.d.o;
            if (nativeExpressAdInfo == null || nativeExpressAdInfo.getVideoStatusBean() == null) {
                return;
            }
            if (this.d.o.getVideoStatusBean().c()) {
                this.d.l.setImageResource(com.tianmu.c.g.b.f);
                videoStatusBean = this.d.o.getVideoStatusBean();
                z = false;
            } else {
                this.d.l.setImageResource(com.tianmu.c.g.b.e);
                videoStatusBean = this.d.o.getVideoStatusBean();
                z = true;
            }
            videoStatusBean.a(z);
            NativeExpressAdInfo nativeExpressAdInfo2 = this.d.o;
            nativeExpressAdInfo2.setMute(nativeExpressAdInfo2.getVideoStatusBean().c());
        }
    }

    public class c implements a.InterfaceC1059a {

        /* renamed from: a, reason: collision with root package name */
        final a f10530a;

        public c(a aVar) {
            this.f10530a = aVar;
        }

        @Override // com.tianmu.biz.widget.t.a.InterfaceC1059a
        public void a(ViewGroup viewGroup, int i, com.tianmu.c.q.e.a aVar) {
            NativeExpressAdInfo nativeExpressAdInfo = this.f10530a.o;
            if (nativeExpressAdInfo != null) {
                nativeExpressAdInfo.onAdSlideClick(viewGroup);
            }
        }
    }

    public class d implements a.InterfaceC1059a {

        /* renamed from: a, reason: collision with root package name */
        final a f10531a;

        public d(a aVar) {
            this.f10531a = aVar;
        }

        @Override // com.tianmu.biz.widget.t.a.InterfaceC1059a
        public void a(ViewGroup viewGroup, int i, com.tianmu.c.q.e.a aVar) {
            NativeExpressAdInfo nativeExpressAdInfo = this.f10531a.o;
            if (nativeExpressAdInfo != null) {
                nativeExpressAdInfo.onAdSlideClick(viewGroup);
            }
        }
    }

    public class e implements com.tianmu.listener.c {

        /* renamed from: a, reason: collision with root package name */
        final a f10532a;

        /* renamed from: com.tianmu.c.b.d.f.b.a$e$a, reason: collision with other inner class name */
        public class C1076a implements b.InterfaceC1057b {

            /* renamed from: a, reason: collision with root package name */
            final e f10533a;

            public C1076a(e eVar) {
                this.f10533a = eVar;
            }

            @Override // com.tianmu.biz.widget.s.b.InterfaceC1057b
            public void a(ViewGroup viewGroup) {
                NativeExpressAdInfo nativeExpressAdInfo = this.f10533a.f10532a.o;
                if (nativeExpressAdInfo != null) {
                    nativeExpressAdInfo.onAdSlideClick(viewGroup);
                }
            }
        }

        public e(a aVar) {
            this.f10532a = aVar;
        }

        @Override // com.tianmu.listener.c
        public void a(Bitmap bitmap) {
            if (this.f10532a.q != null) {
                this.f10532a.q.onSuccess();
            }
            ImageView imageView = this.f10532a.v;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            try {
                a aVar = this.f10532a;
                com.tianmu.biz.widget.s.b bVar = aVar.u;
                if (bVar == null || aVar.d == null) {
                    return;
                }
                Bitmap a2 = m.a(bitmap, 0.2f, 10, aVar.w, aVar.x, true);
                a aVar2 = this.f10532a;
                bVar.a(a2, aVar2.w, aVar2.x, new C1076a(this));
                a aVar3 = this.f10532a;
                h1.a(aVar3.d, aVar3.u);
            } catch (Exception unused) {
            }
        }

        @Override // com.tianmu.listener.c
        public void a(Drawable drawable) {
            if (this.f10532a.q != null) {
                this.f10532a.q.onError();
            }
        }
    }

    public a(Context context, com.tianmu.c.b.d.f.a.a aVar, NativeExpressAdInfo nativeExpressAdInfo) {
        super(context);
        this.z = false;
        this.B = false;
        this.n = aVar;
        this.o = nativeExpressAdInfo;
        this.m = context;
        f();
        getNativeView();
    }

    @SuppressLint({"WrongConstant"})
    public GradientDrawable a(int i, String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadius(i);
        gradientDrawable.setColor(Color.parseColor(str));
        return gradientDrawable;
    }

    @Override // com.tianmu.biz.listener.ILifecycleMonitor
    public void addLifecycleMonitor(IViewLifecycleCallbacks iViewLifecycleCallbacks) {
        this.y = iViewLifecycleCallbacks;
    }

    public void b() {
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.y;
        if (iViewLifecycleCallbacks != null) {
            iViewLifecycleCallbacks.onViewRefreshed();
        }
    }

    public void c() {
        this.z = true;
        com.tianmu.biz.widget.interaction.slideanimalview.a aVar = this.s;
        if (aVar != null) {
            aVar.a();
            this.s = null;
        }
        com.tianmu.biz.widget.t.e.b bVar = this.t;
        if (bVar != null) {
            bVar.a();
            this.t = null;
        }
        com.tianmu.biz.widget.s.b bVar2 = this.u;
        if (bVar2 != null) {
            bVar2.a();
            this.u = null;
        }
        this.v = null;
        this.q = null;
        if (this.y != null) {
            this.y = null;
        }
    }

    public void d() {
        ImageView imageView;
        int i;
        NativeExpressAdInfo nativeExpressAdInfo = this.o;
        if (nativeExpressAdInfo != null) {
            String title = nativeExpressAdInfo.getTitle();
            String desc = this.o.getDesc();
            if (TextUtils.isEmpty(title) && !TextUtils.isEmpty(desc)) {
                title = desc;
            } else if (!TextUtils.isEmpty(title) && TextUtils.isEmpty(desc)) {
                desc = title;
            }
            a(this.h, title, this.i, desc);
            if (this.e != null && TianmuSDK.getInstance().getContext() != null) {
                TianmuSDK.getInstance().getImageLoader().loadImage(TianmuSDK.getInstance().getContext(), this.o.getImageUrl(), this.e, this.q);
            }
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                this.o.registerCloseView(imageView2);
            }
            this.o.onAdContainerClick(this);
            if (this.f != null && this.o.getAdData() != null) {
                this.f.setText(this.o.getAdData().h());
                this.f.setOnLongClickListener(new ViewOnLongClickListenerC1075a(this));
            }
            if (this.g != null && this.o.getAdData() != null && !TextUtils.isEmpty(this.o.getAdData().f())) {
                this.g.setText(this.o.getAdData().f());
                this.g.setVisibility(0);
            }
            TextView textView = this.j;
            if (textView != null) {
                textView.setText(this.o.getAction());
            }
            if (this.l == null || !this.o.isVideo() || this.o.getVideoStatusBean() == null) {
                return;
            }
            this.l.setVisibility(0);
            if (this.o.getVideoStatusBean().c()) {
                imageView = this.l;
                i = com.tianmu.c.g.b.e;
            } else {
                imageView = this.l;
                i = com.tianmu.c.g.b.f;
            }
            imageView.setImageResource(i);
            this.l.setOnClickListener(new b(this));
        }
    }

    public abstract void e();

    public abstract void f();

    public void g() {
        com.tianmu.biz.widget.interaction.slideanimalview.a aVar = this.s;
        if (aVar != null) {
            aVar.setVisibility(8);
            this.s.d();
        }
        View view = this.A;
        if (view != null) {
            view.setVisibility(8);
        }
        com.tianmu.biz.widget.t.e.b bVar = this.t;
        if (bVar != null) {
            bVar.setVisibility(8);
            this.t.a(this.d);
        }
    }

    public com.tianmu.listener.b getADImageLoaderCallback() {
        return this.q;
    }

    public SpannableStringBuilder getDownloadInfoTextStyle() {
        com.tianmu.c.j.a j;
        try {
            NativeExpressAdInfo nativeExpressAdInfo = this.o;
            if (nativeExpressAdInfo == null || nativeExpressAdInfo.getAdData() == null || !this.o.getAdData().a0() || (j = this.o.getAdData().j()) == null || j.o()) {
                return null;
            }
            return b1.a(getContext(), j, true, (b1.e) null, false);
        } catch (Exception unused) {
            return null;
        }
    }

    public void h() {
        com.tianmu.biz.widget.interaction.slideanimalview.a aVar = this.s;
        if (aVar != null) {
            aVar.setVisibility(0);
            this.s.g();
        }
        View view = this.A;
        if (view != null) {
            view.setVisibility(0);
        }
        com.tianmu.biz.widget.t.e.b bVar = this.t;
        if (bVar != null) {
            bVar.setVisibility(0);
            this.t.a((View) this.d, true);
        }
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        NativeExpressAdInfo nativeExpressAdInfo;
        if (this.z || (nativeExpressAdInfo = this.o) == null || nativeExpressAdInfo.getAdInfoStatus() == null) {
            return true;
        }
        return this.o.getAdInfoStatus().a();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        NativeExpressAdInfo nativeExpressAdInfo;
        if (this.z || (nativeExpressAdInfo = this.o) == null || nativeExpressAdInfo.getAdInfoStatus() == null) {
            return true;
        }
        return this.o.getAdInfoStatus().b();
    }

    @Override // com.tianmu.ad.model.IInteractionListener
    public void onInteract(int i, Map<Object, Object> map) {
        NativeExpressAdInfo nativeExpressAdInfo;
        if (this.z) {
            return;
        }
        if (i == -2 && (nativeExpressAdInfo = this.o) != null && nativeExpressAdInfo.getAdData() != null) {
            this.o.getAdData().j(1);
            return;
        }
        NativeExpressAdInfo nativeExpressAdInfo2 = this.o;
        if (nativeExpressAdInfo2 != null) {
            nativeExpressAdInfo2.onAdSlideClick(i, map);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.B) {
            return;
        }
        if (this.n != null && this.m != null) {
            a(measuredWidth, measuredHeight);
        }
        this.B = true;
    }

    public void setAdImageLoaderCallback(com.tianmu.listener.b bVar) {
        this.q = bVar;
    }

    public void setIsSupportOptimize(boolean z) {
        this.r = z;
    }

    public static a a(Context context, String str, com.tianmu.c.b.d.f.a.a aVar, NativeExpressAdInfo nativeExpressAdInfo, com.tianmu.listener.b bVar, boolean z) {
        a dVar;
        str.hashCode();
        switch (str) {
            case "HORIZON_PIC":
                dVar = new com.tianmu.c.b.d.f.b.d(context, aVar, nativeExpressAdInfo);
                break;
            case "RIGHT_PIC_FLOW":
                dVar = new com.tianmu.c.b.d.f.b.e(context, aVar, nativeExpressAdInfo);
                break;
            case "LEFT_PIC_FLOW":
                dVar = new com.tianmu.c.b.d.f.b.c(context, aVar, nativeExpressAdInfo);
                break;
            case "TOP_PIC_FLOW":
                dVar = new f(context, aVar, nativeExpressAdInfo);
                break;
            case "BOTTOM_PIC_FLOW":
                dVar = new com.tianmu.c.b.d.f.b.b(context, aVar, nativeExpressAdInfo);
                break;
            default:
                dVar = new f(context, aVar, nativeExpressAdInfo);
                break;
        }
        f0.d("setAdImageLoaderCallback base " + bVar);
        dVar.setAdImageLoaderCallback(bVar);
        dVar.setIsSupportOptimize(z);
        dVar.d();
        return dVar;
    }

    private void d(int i, int i2) {
        if (this.d == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.t == null || this.A == null) {
            View view = new View(getContext());
            this.A = view;
            view.setBackgroundColor(Color.parseColor("#4D000000"));
            this.d.addView(this.A, new ViewGroup.LayoutParams(i, i2));
            this.t = new com.tianmu.biz.widget.t.e.b(this.d.getContext(), true, AdType.TYPE_FLOW);
            int a2 = z.a(100);
            this.t.a(a2, a2);
            int a3 = z.a(20);
            this.t.b(a3, a3);
            this.t.a((View) this.d, true);
            this.t.setTips(c0.a(getContext(), 2, 22, AdType.TYPE_FLOW, i1.i));
            this.t.a(14.0f, Color.parseColor("#ffffff"), false, z.a(0), Typeface.DEFAULT);
            this.t.setInteractionTipsShowBg(false);
            this.t.setInterceptScroll(true);
            this.t.setInteractionListener(new d(this));
            layoutParams.gravity = 17;
        } else {
            this.d.removeAllViews();
            this.d.addView(this.A, new ViewGroup.LayoutParams(i, i2));
        }
        this.d.addView(this.t, layoutParams);
    }

    public void b(int i, int i2) {
        if (i <= 0) {
            i = z.d();
        }
        if (i2 <= 0) {
            i2 = (i * 9) / 16;
        }
        NativeExpressAdInfo nativeExpressAdInfo = this.o;
        if (nativeExpressAdInfo == null || nativeExpressAdInfo.isVideo() || this.v == null) {
            return;
        }
        this.u = new com.tianmu.biz.widget.s.b(getContext(), AdType.TYPE_FLOW);
        TianmuSDK.getInstance().getImageLoader().loadImageBitmap(getContext(), this.o.getImageUrl(), new g().d().a(i, i2).a(com.tianmu.e.r.b.PREFER_RGB_565), new e(this));
    }

    public void c(int i, int i2) {
        if (this.d == null || this.o.getAdData() == null) {
            return;
        }
        int C = this.o.getAdData().C();
        int D = this.o.getAdData().D();
        if (C != 2) {
            if (C == 4 && !TianmuSDK.getInstance().isFlutter()) {
                b(i, i2);
                return;
            }
            return;
        }
        if (D == 23) {
            a(i, i2, D);
        } else {
            d(i, i2);
        }
    }

    public void a() {
        com.tianmu.biz.widget.s.b bVar = this.u;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void a(int i, int i2) {
    }

    public void a(int i, int i2, int i3) {
        if (this.d == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (i3 == 23) {
            layoutParams.gravity = 17;
        } else {
            layoutParams.gravity = 5;
            layoutParams.topMargin = i2 / 2;
        }
        if (this.s == null || this.A == null) {
            View view = new View(getContext());
            this.A = view;
            view.setBackgroundColor(Color.parseColor("#4D000000"));
            this.d.addView(this.A, new ViewGroup.LayoutParams(i, i2));
            com.tianmu.biz.widget.interaction.slideanimalview.a aVar = new com.tianmu.biz.widget.interaction.slideanimalview.a(this.d.getContext(), i / 2, i3, i1.h, 0, this.d, true, new com.tianmu.biz.widget.interaction.slideanimalview.b.a(), AdType.TYPE_FLOW);
            this.s = aVar;
            aVar.setInteractionListener(new c(this));
            if (this.o.isVideo()) {
                g();
            }
            if (this.r) {
                this.s.setTransverseStrikeDistance(0.0f);
            }
        } else {
            this.d.removeAllViews();
            this.d.addView(this.A, new ViewGroup.LayoutParams(i, i2));
        }
        this.d.addView(this.s, layoutParams);
    }

    public void a(TextView textView, String str, TextView textView2, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (!str.equals(str2)) {
            if (textView != null) {
                textView.setText(str);
            }
            if (textView2 != null) {
                textView2.setText(str2);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setMaxLines(2);
            textView.setText(str);
        }
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
    }
}
