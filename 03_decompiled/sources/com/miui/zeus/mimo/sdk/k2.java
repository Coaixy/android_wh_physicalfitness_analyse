package com.miui.zeus.mimo.sdk;

import android.widget.RelativeLayout;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.j7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6774a;
    public final /* synthetic */ f2 b;

    public class a implements j7.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j7 f6775a;

        public a(j7 j7Var) {
            this.f6775a = j7Var;
        }

        @Override // com.miui.zeus.mimo.sdk.j7.d
        public void a(ClickAreaType clickAreaType, i6 i6Var) {
            f2 f2Var = k2.this.b;
            String str = f2.F;
            f2Var.mViewEventInfo = i6Var;
            f2Var.onClick(this.f6775a, clickAreaType);
            this.f6775a.b();
            this.f6775a.setVisibility(8);
            k2.this.b.removeView(this.f6775a);
        }
    }

    public k2(f2 f2Var, MimoAdInfo mimoAdInfo) {
        this.b = f2Var;
        this.f6774a = mimoAdInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        j7 j7Var = new j7(this.b.getContext(), null);
        j7Var.setDuration(this.f6774a.J0 * 1000);
        j7Var.setImages(this.f6774a.L0);
        j7Var.setRedPacketItemClickListener(new a(j7Var));
        j7Var.a();
        this.b.addView(j7Var, new RelativeLayout.LayoutParams(-1, -1));
    }
}
