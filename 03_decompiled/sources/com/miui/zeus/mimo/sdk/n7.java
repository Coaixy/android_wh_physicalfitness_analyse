package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class n7 extends RelativeLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public ValueAnimator f6812a;
    public final List<ImageICP> b;
    public int c;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            n7.this.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public n7(@NonNull Context context, int i) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = i;
        setBackgroundColor(0);
        a(arrayList);
        a();
    }

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f6812a = ofFloat;
        ofFloat.setDuration(1000L);
        this.f6812a.setRepeatMode(2);
        this.f6812a.setRepeatCount(-1);
        this.f6812a.addUpdateListener(new a());
        this.f6812a.start();
    }

    public abstract void a(float f);

    public abstract void a(List<ImageICP> list);

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_MOD;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f6812a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f6812a.removeAllUpdateListeners();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            ValueAnimator valueAnimator = this.f6812a;
            if (valueAnimator == null || !valueAnimator.isPaused()) {
                return;
            }
            this.f6812a.resume();
            return;
        }
        ValueAnimator valueAnimator2 = this.f6812a;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.f6812a.pause();
    }

    public void a(List<String> list, z7 z7Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            if (i < this.b.size()) {
                ImageICP imageICP = this.b.get(i);
                String str = list.get(i);
                if (b.g(str)) {
                    imageICP.setVisibility(8);
                } else {
                    imageICP.setVisibility(0);
                    imageICP.setClickAreaType(getClickAreaType());
                    imageICP.a(str, z7Var);
                }
            }
        }
    }
}
