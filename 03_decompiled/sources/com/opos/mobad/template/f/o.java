package com.opos.mobad.template.f;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.opos.mobad.template.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o extends com.opos.mobad.template.cmn.baseview.c implements e {

    /* renamed from: a, reason: collision with root package name */
    private a.InterfaceC0977a f9021a;
    private AnimatorSet b;
    private com.opos.mobad.template.d.b c;

    public o(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
    }

    private void c() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.1f, 0.0f, 0.1f, 1.0f));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 0.8f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "scaleX", 0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        this.b.setDuration(250L);
        this.b.start();
    }

    @Override // com.opos.mobad.template.f.e
    public ViewGroup a() {
        return this;
    }

    @Override // com.opos.mobad.template.f.e
    public void b() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.end();
        }
        this.c = null;
    }

    @Override // com.opos.mobad.template.f.e
    public void a(View view) {
        addView(view);
    }

    @Override // com.opos.mobad.template.f.e
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.f9021a = interfaceC0977a;
    }

    @Override // com.opos.mobad.template.f.e
    public void a(com.opos.mobad.template.d.f fVar) {
        com.opos.mobad.template.d.b a2 = fVar.a();
        if (a2 != null) {
            if (this.c == null) {
                c();
            }
            this.c = a2;
        } else {
            com.opos.cmn.an.f.a.d("InterstitialFullScreenViewFrame", "render with data null");
            a.InterfaceC0977a interfaceC0977a = this.f9021a;
            if (interfaceC0977a != null) {
                interfaceC0977a.a(1);
            }
        }
    }
}
