package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o0 extends m0 {
    public SixElementsView k;

    public class a implements SixElementsView.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r3 f6817a;

        public a(o0 o0Var, r3 r3Var) {
            this.f6817a = r3Var;
        }

        @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
        public void a(String str) {
            this.f6817a.onJumpWebView(str);
        }
    }

    public o0(@NonNull Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.m0, com.miui.zeus.mimo.sdk.i0
    public void a(View view) {
        super.a(view);
        this.g = false;
        this.k = (SixElementsView) view.findViewById(a0.P);
    }

    @Override // com.miui.zeus.mimo.sdk.m0, com.miui.zeus.mimo.sdk.i0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
    }

    @Override // com.miui.zeus.mimo.sdk.m0, com.miui.zeus.mimo.sdk.i0
    public int getLayoutId() {
        return a0.c4;
    }

    @Override // com.miui.zeus.mimo.sdk.m0, com.miui.zeus.mimo.sdk.i0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        if (activity.getResources().getConfiguration().orientation == 1) {
            this.k.setVisibility(8);
            setPadding(0, 0, 0, mimoAdInfo.o() ? w8.a(getContext(), 40.0f) : w8.a(getContext(), 11.0f));
            return;
        }
        setPadding(0, 0, 0, w8.a(getContext(), 11.0f));
        this.k.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{70, 9, 95, 35, 35, 119, 39, 35, 116}, "e0fee1")));
        this.k.a(mimoAdInfo.i, mimoAdInfo.k, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, false);
        this.k.setVisibility(mimoAdInfo.x() ? 0 : 4);
        this.k.setOnItemClickListener(new a(this, r3Var));
    }
}
