package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.MimoMarkView;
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
public class r0 extends RootICP implements IBindDataView, SixElementsView.e, z7 {
    public static final /* synthetic */ int p = 0;

    /* renamed from: a, reason: collision with root package name */
    public ImageICP f6849a;
    public SixElementsView b;
    public CloseICP c;
    public IconICP d;
    public BrandICP e;
    public AdMarkICP f;
    public MimoScoreView g;
    public MimoMarkView h;
    public SummaryICP i;
    public DownloadButtonICP j;
    public MimoAdInfo k;
    public r3 l;
    public CommonActionHandler m;
    public LinearLayout n;
    public boolean o;

    public class a implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6850a;
        public final /* synthetic */ ClickAreaType b;

        public a(View view, ClickAreaType clickAreaType) {
            this.f6850a = view;
            this.b = clickAreaType;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            r0 r0Var = r0.this;
            View view = this.f6850a;
            int i = r0.p;
            x5 a2 = r0Var.a(view);
            AdEvent adEvent = AdEvent.CLICK;
            r0 r0Var2 = r0.this;
            b.a(adEvent, r0Var2.k, r0Var2.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{114}, "7db841"), z ? ClickAreaType.TYPE_CPM_BUTTON : this.b, a2.f6987a, null));
            r3 r3Var = r0.this.l;
            if (r3Var != null) {
                r3Var.onClicked();
            }
        }
    }

    public r0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
    public void a(String str) {
        r3 r3Var = this.l;
        if (r3Var != null) {
            r3Var.onJumpWebView(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        CommonActionHandler commonActionHandler = this.m;
        if (commonActionHandler != null) {
            commonActionHandler.a();
            this.m = null;
        }
        DownloadButtonICP downloadButtonICP = this.j;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        CommonActionHandler commonActionHandler;
        ClickEventType a2 = this.k.a(clickAreaType);
        if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
            b.a(AdEvent.CLOSE, this.k, this.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{119}, "2fbc55"), a(view).f6987a, clickAreaType));
            r3 r3Var = this.l;
            if (r3Var != null) {
                r3Var.onClickCloseView();
                return;
            }
            return;
        }
        if (a2 == ClickEventType.CLICK_DISABLE || (commonActionHandler = this.m) == null) {
            return;
        }
        commonActionHandler.b = new a(view, clickAreaType);
        commonActionHandler.a(this.k, clickAreaType);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0 || this.o) {
            return;
        }
        this.o = true;
        b.a(AdEvent.END_PAGE_VIEW, this.k);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        SixElementsView sixElementsView;
        this.k = mimoAdInfo;
        this.l = r3Var;
        setCLickAreaListener(this);
        this.m = new CommonActionHandler(getContext(), activity, r3Var);
        View inflate = LayoutInflater.from(getContext()).inflate(activity.getResources().getConfiguration().orientation == 2 ? a0.C0 : a0.j, (ViewGroup) this, true);
        int i = a0.i4;
        this.n = (LinearLayout) inflate.findViewById(i);
        this.f6849a = (ImageICP) inflate.findViewById(a0.d3);
        this.b = (SixElementsView) inflate.findViewById(a0.f6541a);
        this.d = (IconICP) inflate.findViewById(a0.U2);
        this.c = (CloseICP) inflate.findViewById(a0.P0);
        this.e = (BrandICP) inflate.findViewById(a0.p3);
        this.f = (AdMarkICP) inflate.findViewById(a0.M1);
        this.g = (MimoScoreView) inflate.findViewById(a0.Q1);
        this.h = (MimoMarkView) inflate.findViewById(a0.U4);
        this.i = (SummaryICP) inflate.findViewById(a0.a2);
        this.j = (DownloadButtonICP) inflate.findViewById(a0.Y0);
        this.c.setClickAreaListener(this);
        if (w8.b(getContext()) > 100 && (sixElementsView = this.b) != null) {
            ((RelativeLayout.LayoutParams) sixElementsView.getLayoutParams()).bottomMargin = w8.b(getContext());
        }
        findViewById(a0.B).setOnClickListener(new q0(this));
        this.f6849a.a(this.k, r3Var, this);
        this.b.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 115, 113, 37, 35, 36, 39}, "557ceb")));
        this.b.a(mimoAdInfo.i, mimoAdInfo.k, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, false);
        this.b.setVisibility(mimoAdInfo.x() ? 0 : 4);
        this.b.setOnItemClickListener(this);
        String cachedResource = r3Var.getCachedResource(mimoAdInfo.A, false);
        if (b.g(cachedResource)) {
            cachedResource = mimoAdInfo.A;
        }
        this.d.setVisibility(mimoAdInfo.o() ? 0 : 8);
        this.d.a(cachedResource, this);
        AdMarkICP adMarkICP = this.f;
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, this));
        int a2 = this.f.a(mimoAdInfo.a().toString());
        this.e.setVisibility(b.g(mimoAdInfo.n()) ? 8 : 0);
        this.e.a(mimoAdInfo.n(), this);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.n.measure(makeMeasureSpec, makeMeasureSpec);
        this.e.setMaxWidth(this.n.getMeasuredWidth() - a2);
        this.g.setVisibility(mimoAdInfo.o() ? 0 : 8);
        this.g.a(mimoAdInfo.o, mimoAdInfo.b(), this);
        this.h.a(mimoAdInfo.d(), this);
        this.i.setVisibility(b.g(mimoAdInfo.l()) ? 8 : 0);
        this.i.a(mimoAdInfo.l(), this);
        this.j.a(mimoAdInfo, false, true, this);
        b.a((LinearLayout) inflate.findViewById(i), this.f, this.e);
    }

    public r0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = false;
    }

    public final x5 a(View view) {
        return new x5(view, getRootView(), this.c, null, new View[]{this.j}, this.mViewEventInfo, false, false);
    }
}
