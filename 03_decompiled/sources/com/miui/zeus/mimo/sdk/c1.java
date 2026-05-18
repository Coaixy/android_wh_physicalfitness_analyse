package com.miui.zeus.mimo.sdk;

import android.widget.RelativeLayout;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.j7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6650a;
    public final /* synthetic */ a1 b;

    public class a implements j7.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j7 f6651a;

        public a(j7 j7Var) {
            this.f6651a = j7Var;
        }

        @Override // com.miui.zeus.mimo.sdk.j7.d
        public void a(ClickAreaType clickAreaType, i6 i6Var) {
            a1 a1Var = c1.this.b;
            int i = a1.v;
            a1Var.mViewEventInfo = i6Var;
            a1Var.onClick(this.f6651a, clickAreaType);
            this.f6651a.b();
            this.f6651a.setVisibility(8);
            c1.this.b.removeView(this.f6651a);
        }
    }

    public c1(a1 a1Var, MimoAdInfo mimoAdInfo) {
        this.b = a1Var;
        this.f6650a = mimoAdInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        j7 j7Var = new j7(this.b.getContext(), null);
        j7Var.setDuration(this.f6650a.J0 * 1000);
        j7Var.setImages(this.f6650a.L0);
        j7Var.setRedPacketItemClickListener(new a(j7Var));
        j7Var.a();
        this.b.addView(j7Var, new RelativeLayout.LayoutParams(-1, -1));
    }
}
