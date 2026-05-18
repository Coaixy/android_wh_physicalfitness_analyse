package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.MimoScoreView;
import com.miui.zeus.mimo.sdk.view.component.IconICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d7 extends c7 {
    public final r3 g;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = d7.this.c;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_RETENTION_DETAIL);
            }
        }
    }

    public d7(@NonNull Activity activity, Context context, r3 r3Var, MimoAdInfo mimoAdInfo, int i) {
        super(activity, context, mimoAdInfo, i);
        this.g = r3Var;
    }

    @Override // com.miui.zeus.mimo.sdk.c7
    public int a() {
        return a0.h4;
    }

    @Override // com.miui.zeus.mimo.sdk.c7, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(a0.s5);
        textView.setVisibility(b.g(this.f.n()) ? 8 : 0);
        textView.setText(this.f.n());
        TextView textView2 = (TextView) findViewById(a0.z4);
        textView2.setVisibility(b.g(this.f.l()) ? 8 : 0);
        textView2.setText(this.f.l());
        findViewById(a0.l4).setOnClickListener(new a());
        MimoScoreView mimoScoreView = (MimoScoreView) findViewById(a0.H1);
        IconICP iconICP = (IconICP) findViewById(a0.r0);
        if (!this.f.o()) {
            mimoScoreView.setVisibility(8);
            iconICP.setVisibility(8);
            return;
        }
        mimoScoreView.a(r2.o, this.f.b(), null);
        iconICP.a(b.h(this.f.b(this.g)) ? this.f.b(this.g) : this.f.A, (z7) null);
        mimoScoreView.setVisibility(0);
        iconICP.setVisibility(0);
    }
}
