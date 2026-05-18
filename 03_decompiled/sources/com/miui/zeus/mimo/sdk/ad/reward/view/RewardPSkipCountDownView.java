package com.miui.zeus.mimo.sdk.ad.reward.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.c7;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.f2;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPSkipCountDownView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f6584a;
    public final ViewGroup b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final View g;
    public boolean h;
    public c i;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = RewardPSkipCountDownView.this.i;
            if (cVar != null) {
                ClickAreaType clickAreaType = ClickAreaType.TYPE_COUNTDOWN;
                f2 f2Var = f2.this;
                f2Var.onClick(f2Var.i, clickAreaType);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = RewardPSkipCountDownView.this.i;
            if (cVar != null) {
                f2.j jVar = (f2.j) cVar;
                if (f2.a(f2.this)) {
                    f2 f2Var = f2.this;
                    int k = f2Var.f.k();
                    if (k == 0 || (k == 2 && f2Var.y)) {
                        f2Var.a(AdEvent.CLOSE, f6.a(s.d(new byte[]{98}, "25cc47"), f2Var.getClickViewInfo(view), null));
                        f2Var.a();
                        return;
                    }
                    if (k == 2) {
                        AdEvent adEvent = AdEvent.SKIP;
                        long j = f2Var.j;
                        f6 f6Var = new f6();
                        f6Var.g = String.valueOf(j);
                        f2Var.a(adEvent, f6Var);
                        f2Var.j();
                        return;
                    }
                    if (!f2Var.y && ((!f2Var.l && f2Var.k == 1) || (!f2Var.m && f2Var.k == 2))) {
                        AdEvent adEvent2 = AdEvent.SKIP;
                        long j2 = f2Var.j;
                        f6 f6Var2 = new f6();
                        f6Var2.g = String.valueOf(j2);
                        f2Var.a(adEvent2, f6Var2);
                        r3 r3Var = f2Var.g;
                        if (r3Var != null) {
                            r3Var.onVideoSkip();
                        }
                    }
                    f2Var.b();
                    c7 c7Var = f2Var.n;
                    if (c7Var != null && c7Var.isShowing()) {
                        f2Var.n.dismiss();
                    }
                    MimoVideoTipsView mimoVideoTipsView = f2Var.d;
                    if (mimoVideoTipsView == null || mimoVideoTipsView.getVisibility() != 0) {
                        return;
                    }
                    f2Var.d.a();
                }
            }
        }
    }

    public interface c {
    }

    public RewardPSkipCountDownView(Context context) {
        this(context, null);
    }

    public void a() {
        if (this.h) {
            return;
        }
        this.f6584a.setVisibility(0);
        this.b.setVisibility(8);
    }

    public View getSkipView() {
        return this.d;
    }

    public void setOnItemClickListener(c cVar) {
        this.i = cVar;
    }

    public RewardPSkipCountDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(String str) {
        if (this.h) {
            return;
        }
        this.f6584a.setVisibility(8);
        this.b.setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            this.c.setText(String.valueOf(0));
        } else {
            this.c.setText(str);
        }
    }

    public RewardPSkipCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(a0.j3, (ViewGroup) this, true);
        this.f6584a = (ViewGroup) inflate.findViewById(a0.F0);
        this.e = (TextView) inflate.findViewById(a0.X1);
        this.f = (TextView) inflate.findViewById(a0.o5);
        this.b = (ViewGroup) inflate.findViewById(a0.H4);
        this.c = (TextView) inflate.findViewById(a0.r3);
        TextView textView = (TextView) inflate.findViewById(a0.p5);
        this.d = textView;
        this.g = inflate.findViewById(a0.T1);
        ((ViewGroup) inflate.findViewById(a0.n2)).setOnClickListener(new a());
        textView.setOnClickListener(new b());
    }
}
