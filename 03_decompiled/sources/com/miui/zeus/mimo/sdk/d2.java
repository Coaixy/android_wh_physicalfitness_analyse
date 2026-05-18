package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.MimoScoreView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.CloseICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d2 extends RootICP implements IBindDataView, z7 {
    public static final /* synthetic */ int r = 0;

    /* renamed from: a, reason: collision with root package name */
    public ImageICP f6674a;
    public ViewGroup b;
    public IconICP c;
    public BrandICP d;
    public AdMarkICP e;
    public MimoScoreView f;
    public SummaryICP g;
    public DownloadButtonICP h;
    public SixElementsView i;
    public Activity j;
    public CloseICP k;
    public MimoAdInfo l;
    public CommonActionHandler m;
    public r3 n;
    public boolean o;
    public boolean p;
    public LinearLayout q;

    public class a implements SixElementsView.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r3 f6675a;

        public a(d2 d2Var, r3 r3Var) {
            this.f6675a = r3Var;
        }

        @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
        public void a(String str) {
            this.f6675a.onJumpWebView(str);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d2 d2Var = d2.this;
            ClickAreaType clickAreaType = ClickAreaType.TYPE_CLOSE;
            int i = d2.r;
            d2Var.a(view, clickAreaType);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d2.this.onClick(view, ClickAreaType.TYPE_END_CARD);
        }
    }

    public class d implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ClickAreaType f6678a;
        public final /* synthetic */ View b;

        public d(ClickAreaType clickAreaType, View view) {
            this.f6678a = clickAreaType;
            this.b = view;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            AdEvent adEvent = AdEvent.CLICK;
            d2 d2Var = d2.this;
            com.miui.zeus.mimo.sdk.b.a(adEvent, d2Var.l, d2Var.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{117}, "0ff96c"), z ? ClickAreaType.TYPE_CPM_BUTTON : this.f6678a, d2Var.getClickViewInfo(this.b), null));
            r3 r3Var = d2.this.n;
            if (r3Var != null) {
                r3Var.onClicked();
            }
        }
    }

    public d2(@NonNull Context context) {
        this(context, null);
    }

    public void a(View view) {
        this.f6674a = (ImageICP) view.findViewById(a0.W3);
        this.b = (ViewGroup) view.findViewById(a0.B1);
        IconICP iconICP = (IconICP) view.findViewById(a0.u2);
        this.c = iconICP;
        iconICP.setClickAreaType(ClickAreaType.TYPE_END_ICON);
        this.d = (BrandICP) view.findViewById(a0.b3);
        this.e = (AdMarkICP) view.findViewById(a0.d0);
        this.f = (MimoScoreView) view.findViewById(a0.r2);
        this.g = (SummaryICP) view.findViewById(a0.Y);
        this.h = (DownloadButtonICP) view.findViewById(a0.M0);
        this.i = (SixElementsView) view.findViewById(a0.h);
        this.k = (CloseICP) view.findViewById(a0.d2);
        this.q = (LinearLayout) view.findViewById(a0.l3);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        CommonActionHandler commonActionHandler = this.m;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
        DownloadButtonICP downloadButtonICP = this.h;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
        }
    }

    public final e6 getClickViewInfo(View view) {
        return new x5(view, this, this.k, null, new View[]{this.h}, this.mViewEventInfo, false, false).f6987a;
    }

    public abstract int getLayoutId();

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.l, this.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{118}, "3a80f1"), null, null));
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
            a(view, clickAreaType);
            return;
        }
        CommonActionHandler commonActionHandler = this.m;
        if (commonActionHandler != null) {
            commonActionHandler.b = new d(clickAreaType, view);
            commonActionHandler.a(this.l, clickAreaType);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        MimoAdInfo mimoAdInfo;
        super.onVisibilityChanged(view, i);
        if (i != 0 || this.p || (mimoAdInfo = this.l) == null) {
            return;
        }
        this.p = true;
        com.miui.zeus.mimo.sdk.b.a(AdEvent.END_PAGE_VIEW, mimoAdInfo);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        this.l = mimoAdInfo;
        this.j = activity;
        this.n = r3Var;
        setCLickAreaListener(this);
        a(LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true));
        this.m = new CommonActionHandler(getContext(), activity, r3Var);
        r3 r3Var2 = this.n;
        String f = TextUtils.isEmpty(mimoAdInfo.c(r3Var2)) ? mimoAdInfo.f() : mimoAdInfo.c(r3Var2);
        if (TextUtils.isEmpty(f)) {
            Bitmap videoBitmap = r3Var2.getVideoBitmap();
            if (videoBitmap != null) {
                this.f6674a.a(videoBitmap, this.o, this);
            }
        } else {
            Glide.with(p8.f6839a).asBitmap().load(f).into((RequestBuilder<Bitmap>) new e2(this));
        }
        this.c.a(com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.b(this.n)) ? mimoAdInfo.b(this.n) : mimoAdInfo.A, this);
        this.d.setVisibility(com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.n()) ? 0 : 8);
        this.d.a(mimoAdInfo.n(), this);
        AdMarkICP adMarkICP = this.e;
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, this));
        this.f.a(mimoAdInfo.o, mimoAdInfo.b(), this);
        this.g.a(mimoAdInfo.l(), this);
        this.h.a(mimoAdInfo, false, true, this);
        this.h.setClickAreaType(ClickAreaType.TYPE_END_BUTTON);
        this.i.a(mimoAdInfo.i, mimoAdInfo.k, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, false);
        this.i.setVisibility(mimoAdInfo.x() ? 0 : 4);
        this.i.setOnItemClickListener(new a(this, r3Var));
        this.k.setOnClickListener(new b());
        this.b.setOnClickListener(new c());
        com.miui.zeus.mimo.sdk.b.a(this.q, this.e, this.d);
    }

    public d2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public final void a(View view, ClickAreaType clickAreaType) {
        com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.l, this.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{115}, "6419be"), getClickViewInfo(view), clickAreaType));
        r3 r3Var = this.n;
        if (r3Var != null) {
            r3Var.onClickCloseView();
        }
        Activity activity = this.j;
        if (activity != null) {
            activity.finish();
        }
    }

    public d2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = false;
        this.p = false;
    }
}
