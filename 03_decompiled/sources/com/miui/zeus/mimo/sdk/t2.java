package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPHRightView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t2 extends f2 {
    public m8 G;
    public RewardPHRightView H;
    public FrameLayout I;
    public ImageView J;
    public View K;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t2 t2Var = t2.this;
            t2Var.onClick(t2Var.K, ClickAreaType.TYPE_PICTURE);
        }
    }

    public t2(@NonNull Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(View view) {
        super.a(view);
        RewardPHRightView rewardPHRightView = (RewardPHRightView) view.findViewById(a0.i1);
        this.H = rewardPHRightView;
        rewardPHRightView.setVisibility(0);
        this.c.setVisibility(0);
        this.c.setShowGravity(17);
        this.J = (ImageView) view.findViewById(a0.q0);
        int d = w8.d(getContext());
        int c = w8.c(getContext());
        if (d < c) {
            c = d;
            d = c;
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(a0.l5);
        this.I = frameLayout;
        frameLayout.getLayoutParams().width = (int) (d * 0.59f);
        this.I.getLayoutParams().height = c;
        this.K = view.findViewById(a0.r);
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
        m8 m8Var = this.G;
        if (m8Var != null) {
            m8Var.b();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View[] getDownloadViews() {
        return new View[]{this.H.getDownloadButton()};
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View getGuideTargetView() {
        return this.H.getDownloadButton();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public int getLayoutId() {
        return a0.o;
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        int e;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        getVideoView().setVisibility(8);
        Context context = getContext();
        int i = m8.j;
        m8 m8Var = new m8(context, null, 0);
        m8Var.f6804a = i;
        this.G = m8Var;
        this.H.setVisibility(0);
        this.H.a(mimoAdInfo, r3Var, this);
        this.I.addView(this.G, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        String c = mimoAdInfo.c(r3Var);
        List<String> a2 = this.f.a(r3Var);
        int i2 = mimoAdInfo.f0;
        if (i2 == -1 && !((ArrayList) a2).isEmpty()) {
            i2 = b.a(a2);
        }
        boolean z = (i2 == 0 || i2 == 1) ? false : true;
        if (b.h(mimoAdInfo.I)) {
            if (!ijiami_1011.s.s.s.d(new byte[]{65, 85, Ascii.ETB, 17, 94, 86, 0, 9}, "70ee75").equals(mimoAdInfo.I)) {
                e = 1;
            }
            e = 0;
        } else {
            if (b.h(c)) {
                e = b.e(c);
            }
            e = 0;
        }
        if (z) {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (((ArrayList) a2).isEmpty() || z) {
            i2 = e;
            a2 = arrayList;
        }
        if (i2 == e && c != null) {
            a2.add(c);
        }
        if (!a2.isEmpty()) {
            this.G.a(a2, i2);
            Glide.with(p8.f6839a).asBitmap().transform(new l6(25, 8, true, false)).load(a2.get(0)).into(this.J);
        }
        this.K.setOnClickListener(new a());
    }
}
