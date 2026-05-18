package com.miui.zeus.mimo.sdk.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.h7;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoVideoTipsView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public AdMarkICP f6936a;
    public BrandICP b;
    public IconICP c;
    public TextView d;
    public SixElementsView e;
    public TextView f;
    public TextView g;
    public ViewGroup h;
    public MimoAdInfo i;
    public d j;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6937a;

        public a(z7 z7Var) {
            this.f6937a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MimoVideoTipsView.this.a();
            z7 z7Var = this.f6937a;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_TIPS_OTHER);
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MimoAdInfo f6938a;

        public b(MimoAdInfo mimoAdInfo) {
            this.f6938a = mimoAdInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MimoVideoTipsView.this.a();
            com.miui.zeus.mimo.sdk.b.a(AdEvent.CONFIRM_POPUP_WINDOW_QUIT, this.f6938a);
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f6939a;

        public c(d dVar) {
            this.f6939a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = this.f6939a;
            if (dVar != null) {
                dVar.a(view, ClickAreaType.TYPE_TIPS_BUTTON);
            }
            MimoVideoTipsView.this.a();
        }
    }

    public interface d {
        void a();

        void a(View view, ClickAreaType clickAreaType);
    }

    public MimoVideoTipsView(Context context) {
        this(context, null);
    }

    public void a() {
        setVisibility(8);
        d dVar = this.j;
        if (dVar != null) {
            dVar.a();
        }
    }

    public final void b() {
        View inflate = LayoutInflater.from(getContext()).inflate(a0.j4, (ViewGroup) this, true);
        this.f6936a = (AdMarkICP) inflate.findViewById(a0.r4);
        this.c = (IconICP) inflate.findViewById(a0.b);
        this.b = (BrandICP) inflate.findViewById(a0.m);
        this.d = (TextView) inflate.findViewById(a0.j1);
        this.e = (SixElementsView) inflate.findViewById(a0.k5);
        this.g = (TextView) inflate.findViewById(a0.Z2);
        this.f = (TextView) inflate.findViewById(a0.x4);
        this.h = (ViewGroup) inflate.findViewById(a0.m0);
        this.e.setTextColor(Color.parseColor(s.d(new byte[]{69, 83, 15, 82, 85, 1, 81, 85, 2}, "fe9be1")));
        setFocusable(true);
        setClickable(true);
    }

    public void c() {
        setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 350.0f), -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        layoutParams.leftMargin = w8.a(getContext(), 21.8f);
        layoutParams.rightMargin = w8.a(getContext(), 21.8f);
        layoutParams.bottomMargin = w8.a(getContext(), 60.0f);
        this.h.setLayoutParams(layoutParams);
        com.miui.zeus.mimo.sdk.b.a(AdEvent.CONFIRM_POPUP_WINDOW_VIEW, this.i);
    }

    public MimoVideoTipsView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(MimoAdInfo mimoAdInfo, SixElementsView.e eVar, z7 z7Var, r3 r3Var, d dVar) {
        if (mimoAdInfo == null) {
            return;
        }
        this.i = mimoAdInfo;
        this.j = dVar;
        this.c.a(com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.b(r3Var)) ? mimoAdInfo.b(r3Var) : mimoAdInfo.A, new h7(this, z7Var));
        AdMarkICP adMarkICP = this.f6936a;
        h7 h7Var = new h7(this, z7Var);
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, h7Var));
        this.b.a(mimoAdInfo.i, new h7(this, z7Var));
        this.e.setVisibility(mimoAdInfo.x() ? 0 : 8);
        this.e.a(null, null, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, true);
        this.d.setText(mimoAdInfo.k);
        this.g.setText(mimoAdInfo.g());
        this.e.setOnItemClickListener(eVar);
        this.h.setOnClickListener(new a(z7Var));
        this.f.setOnClickListener(new b(mimoAdInfo));
        this.g.setOnClickListener(new c(dVar));
    }

    public MimoVideoTipsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }
}
