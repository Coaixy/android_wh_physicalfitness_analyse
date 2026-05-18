package com.kwad.components.core.page.d.a;

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.b.h;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends a {
    private LinearLayout adF;
    private TextView adG;
    private TextView adH;
    private TextView adI;
    private TextView adJ;
    private int adK;
    private boolean adL = false;
    private boolean adM = false;
    private Runnable adN = new Runnable() { // from class: com.kwad.components.core.page.d.a.c.1
        @Override // java.lang.Runnable
        public final void run() {
            if (c.this.adL) {
                by.runOnUiThreadDelay(this, 500L);
                return;
            }
            if (c.this.adK <= 0) {
                c.this.adG.setText("任务已完成");
                c.this.adH.setVisibility(8);
                c.this.adI.setVisibility(8);
                c.this.adJ.setVisibility(8);
                h hVar = (h) com.kwad.sdk.components.d.f(h.class);
                if (hVar != null && !c.this.adM) {
                    hVar.notifyRewardVerify();
                }
            } else {
                c.this.un();
                by.runOnUiThreadDelay(this, 1000L);
            }
            c.i(c.this);
        }
    };
    private final com.kwad.sdk.core.c.c AR = new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.core.page.d.a.c.2
        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        /* renamed from: onActivityPaused */
        public final void c(Activity activity) {
            super.c(activity);
            c.this.adL = true;
        }

        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        /* renamed from: onActivityResumed */
        public final void d(Activity activity) {
            super.d(activity);
            c.this.adL = false;
        }
    };

    public static /* synthetic */ int i(c cVar) {
        int i = cVar.adK;
        cVar.adK = i - 1;
        return i;
    }

    private void um() {
        this.adF.setVisibility(0);
        if (!this.adv.mAdTemplate.mRewardVerifyCalled) {
            un();
            by.runOnUiThreadDelay(this.adN, 1000L);
        } else {
            this.adG.setText("任务已完成");
            this.adH.setVisibility(8);
            this.adI.setVisibility(8);
            this.adJ.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void un() {
        this.adH.setText(uo());
        this.adJ.setText(up());
    }

    private String uo() {
        int i = this.adK / 60;
        if (i >= 10) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            return sb.toString();
        }
        return "0" + i;
    }

    private String up() {
        int i = this.adK % 60;
        if (i >= 10) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            return sb.toString();
        }
        return "0" + i;
    }

    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(this.AR);
        this.adK = com.kwad.sdk.core.config.e.JT();
        um();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.adF = (LinearLayout) findViewById(R.id.ksad_reward_land_page_open_tip);
        this.adG = (TextView) findViewById(R.id.ksad_reward_land_page_open_desc);
        this.adH = (TextView) findViewById(R.id.ksad_reward_land_page_open_minute);
        this.adI = (TextView) findViewById(R.id.ksad_reward_land_page_open_colon);
        this.adJ = (TextView) findViewById(R.id.ksad_reward_land_page_open_second);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.b(this.AR);
        by.c(this.adN);
    }
}
