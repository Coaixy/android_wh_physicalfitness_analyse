package com.kwad.components.core.page.d.a;

import android.view.View;
import android.widget.TextView;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends a {
    private View adP;
    private TextView adQ;
    private int adR;
    private Runnable adS = new Runnable() { // from class: com.kwad.components.core.page.d.a.d.1
        @Override // java.lang.Runnable
        public final void run() {
            if (com.kwad.components.core.r.a.wl().wo()) {
                by.runOnUiThreadDelay(this, 500L);
                return;
            }
            if (d.this.adR <= 0) {
                d.this.adQ.setText("已获得权益");
                by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.page.d.a.d.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.this.adP.setVisibility(8);
                    }
                }, 500L);
                com.kwad.components.core.r.a.wl().ba(true);
            } else {
                d.this.adQ.setText(String.format("倒计时%d秒", Integer.valueOf(d.this.adR)));
                d.c(d.this);
                com.kwad.components.core.r.a.wl().bM(d.this.adR);
                by.runOnUiThreadDelay(this, 1000L);
            }
        }
    };

    public static /* synthetic */ int c(d dVar) {
        int i = dVar.adR;
        dVar.adR = i - 1;
        return i;
    }

    private void uq() {
        TextView textView;
        if (this.adP == null || (textView = this.adQ) == null) {
            return;
        }
        textView.setText(String.format("倒计时%d秒", Integer.valueOf(this.adR)));
        this.adP.setVisibility(0);
        by.runOnUiThreadDelay(this.adS, 1000L);
    }

    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.adR = com.kwad.sdk.core.response.b.a.aQ(com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate));
        com.kwad.components.core.r.a.wl().bM(this.adR);
        uq();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.adP = findViewById(R.id.ksad_web_reward_task_layout);
        this.adQ = (TextView) findViewById(R.id.ksad_web_reward_task_text);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        by.c(this.adS);
    }
}
