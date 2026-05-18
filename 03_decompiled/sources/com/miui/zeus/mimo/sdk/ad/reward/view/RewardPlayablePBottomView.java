package com.miui.zeus.mimo.sdk.ad.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPlayablePBottomView extends RewardPBottomView {
    public boolean h;
    public boolean i;
    public ImageView j;
    public TextView k;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RewardPlayablePBottomView.this.setDrawerViewExpanded(!r2.h);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardPlayablePBottomView.this.h = false;
            RewardPlayablePBottomView.this.j.setRotation(180.0f);
            RewardPlayablePBottomView.this.i = false;
            RewardPlayablePBottomView.this.d.setVisibility(4);
            RewardPlayablePBottomView.this.c.setVisibility(4);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardPlayablePBottomView.this.k.setVisibility(0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardPlayablePBottomView.this.k.setVisibility(8);
        }
    }

    public RewardPlayablePBottomView(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.view.RewardPBottomView
    public View a(Context context, MimoAdInfo mimoAdInfo) {
        return LayoutInflater.from(context).inflate(a0.t5, (ViewGroup) this, true);
    }

    public void setDrawerViewExpanded(boolean z) {
        ViewPropertyAnimator withStartAction;
        Runnable lambdaFactory$;
        if (this.i) {
            return;
        }
        this.i = true;
        float width = getWidth() - w8.a(getContext(), 79.0f);
        if (z) {
            withStartAction = animate().translationX(0.0f).setDuration(300L).withStartAction(new d());
            lambdaFactory$ = RewardPlayablePBottomView$$Lambda$1.lambdaFactory$(this);
        } else {
            withStartAction = animate().translationX(width).setDuration(300L).withStartAction(new c());
            lambdaFactory$ = new b();
        }
        withStartAction.withEndAction(lambdaFactory$).start();
    }

    public RewardPlayablePBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        this.h = true;
        this.j.setRotation(0.0f);
        this.i = false;
        this.d.setVisibility(0);
        this.c.setVisibility(0);
    }

    public RewardPlayablePBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = true;
        this.i = false;
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.view.RewardPBottomView
    public void a(MimoAdInfo mimoAdInfo, r3 r3Var, z7 z7Var) {
        super.a(mimoAdInfo, r3Var, z7Var);
        this.j = (ImageView) findViewById(a0.w0);
        this.k = (TextView) findViewById(a0.q5);
        this.j.setOnClickListener(new a());
    }
}
