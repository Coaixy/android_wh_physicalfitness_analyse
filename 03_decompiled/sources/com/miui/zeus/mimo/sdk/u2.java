package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class u2 extends x2 {
    public m8 I;
    public ImageView J;
    public View K;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u2 u2Var = u2.this;
            u2Var.onClick(u2Var.K, ClickAreaType.TYPE_PICTURE);
        }
    }

    public u2(@NonNull Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.x2, com.miui.zeus.mimo.sdk.f2
    public void a(View view) {
        super.a(view);
        this.J = (ImageView) view.findViewById(a0.q0);
        this.K = view.findViewById(a0.r);
    }

    @Override // com.miui.zeus.mimo.sdk.x2, com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
        m8 m8Var = this.I;
        if (m8Var != null) {
            m8Var.b();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.x2, com.miui.zeus.mimo.sdk.f2
    public View getGuideTargetView() {
        return this.H.getCardView();
    }

    @Override // com.miui.zeus.mimo.sdk.x2, com.miui.zeus.mimo.sdk.f2
    public int getLayoutId() {
        return a0.M2;
    }

    @Override // com.miui.zeus.mimo.sdk.x2, com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        int e;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        getVideoView().setVisibility(8);
        Context context = getContext();
        int i = m8.i;
        m8 m8Var = new m8(context, null, 0);
        m8Var.f6804a = 0;
        this.I = m8Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (getVideoViewContainer() != null) {
            getVideoViewContainer().addView(this.I, 0, layoutParams);
        }
        String c = mimoAdInfo.c(r3Var);
        List<String> a2 = mimoAdInfo.a(r3Var);
        int i2 = mimoAdInfo.f0;
        if (i2 == -1 && !((ArrayList) a2).isEmpty()) {
            i2 = b.a(a2);
        }
        boolean z = (i2 == 0 || i2 == 1) ? false : true;
        if (b.h(mimoAdInfo.I)) {
            if (!ijiami_1011.s.s.s.d(new byte[]{65, 87, 16, 16, 15, 90, 0, 9}, "72bdf9").equals(mimoAdInfo.I)) {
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
            this.I.a(a2, i2);
            Glide.with(p8.f6839a).asBitmap().transform(new l6(25, 8, true, false)).load(a2.get(0)).into(this.J);
        }
        this.K.setOnClickListener(new a());
    }
}
