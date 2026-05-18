package com.opos.cmn.module.ui.b.b;

import android.animation.ObjectAnimator;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends a {
    private ObjectAnimator b;

    public b(View view) {
        super(view);
        c();
    }

    private void c() {
        try {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7528a, "rotation", 0.0f, 360.0f);
            this.b = ofFloat;
            ofFloat.setDuration(1000L);
            this.b.setRepeatMode(1);
            this.b.setRepeatCount(-1);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("LoadingAnimCreative", "", (Throwable) e);
        }
    }

    @Override // com.opos.cmn.module.ui.b.b.a
    public void a() {
        try {
            this.b.start();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("LoadingAnimCreative", "", (Throwable) e);
        }
    }

    @Override // com.opos.cmn.module.ui.b.b.a
    public void b() {
        try {
            this.b.cancel();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("LoadingAnimCreative", "", (Throwable) e);
        }
    }
}
