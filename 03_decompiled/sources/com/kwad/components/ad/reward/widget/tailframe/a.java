package com.kwad.components.ad.reward.widget.tailframe;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.d;
import com.kwad.sdk.widget.h;
import com.kwad.sdk.wrapper.m;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a implements d {
    private TailFrameBarH5View FA;
    private b FB;
    private TextProgressBar FC;
    private View FD;
    private int FE;
    protected View Fx;
    protected ImageView Fy;
    private com.kwad.components.ad.widget.tailframe.appbar.a Fz;
    private TextView gK;
    protected AdInfo mAdInfo;
    protected AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    protected KsLogoView mLogoView;
    private JSONObject mReportExtData;
    private g tM;

    public a(int i) {
        this.FE = i;
    }

    private void bindDownloadListener() {
        this.mApkDownloadHelper = new com.kwad.components.core.e.d.d(this.mAdTemplate, this.mReportExtData, new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.ad.reward.widget.tailframe.a.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                a.this.Fz.E(a.this.mAdInfo);
                a.this.FC.e(com.kwad.sdk.core.response.b.a.aI(a.this.mAdInfo), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                a.this.Fz.E(a.this.mAdInfo);
                a.this.FC.e(com.kwad.sdk.core.response.b.a.cF(a.this.mAdTemplate), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                a.this.Fz.E(a.this.mAdInfo);
                a.this.FC.e(com.kwad.sdk.core.response.b.a.aI(a.this.mAdInfo), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                a.this.Fz.E(a.this.mAdInfo);
                a.this.FC.e(com.kwad.sdk.core.response.b.a.af(a.this.mAdInfo), 0);
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                a.this.Fz.E(a.this.mAdInfo);
                a.this.FC.e(com.kwad.sdk.core.response.b.a.ew(i), i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                a.this.Fz.E(a.this.mAdInfo);
                a.this.FC.e(com.kwad.sdk.core.response.b.a.ev(i), i);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(android.view.View r6, final boolean r7) {
        /*
            r5 = this;
            com.kwad.sdk.core.response.model.AdTemplate r0 = r5.mAdTemplate
            boolean r0 = com.kwad.sdk.core.response.b.e.O(r0)
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L21
            if (r7 == 0) goto Le
            r7 = r2
            goto L10
        Le:
            r7 = 153(0x99, float:2.14E-43)
        L10:
            com.kwad.components.ad.reward.g r0 = r5.tM
            android.view.View r3 = r5.Fx
            android.content.Context r3 = r3.getContext()
            android.view.View r4 = r5.FD
            if (r6 != r4) goto L1d
            r1 = r2
        L1d:
            r0.a(r2, r3, r7, r1)
            return
        L21:
            com.kwad.sdk.core.response.model.AdInfo r0 = r5.mAdInfo
            boolean r0 = com.kwad.sdk.core.response.b.a.aJ(r0)
            if (r0 == 0) goto L2f
            com.kwad.components.core.page.widget.TextProgressBar r0 = r5.FC
            if (r6 != r0) goto L34
        L2d:
            r1 = r2
            goto L34
        L2f:
            android.widget.TextView r0 = r5.gK
            if (r6 != r0) goto L34
            goto L2d
        L34:
            com.kwad.components.core.e.d.a$a r0 = new com.kwad.components.core.e.d.a$a
            android.content.Context r3 = r6.getContext()
            r0.<init>(r3)
            com.kwad.sdk.core.response.model.AdTemplate r3 = r5.mAdTemplate
            com.kwad.components.core.e.d.a$a r0 = r0.aF(r3)
            com.kwad.components.core.e.d.d r3 = r5.mApkDownloadHelper
            com.kwad.components.core.e.d.a$a r0 = r0.b(r3)
            r3 = 0
            if (r1 != r2) goto L4e
            r4 = r2
            goto L4f
        L4e:
            r4 = r3
        L4f:
            com.kwad.components.core.e.d.a$a r0 = r0.aC(r4)
            com.kwad.components.core.e.d.a$a r0 = r0.aB(r2)
            com.kwad.components.core.page.widget.TextProgressBar r4 = r5.FC
            if (r6 != r4) goto L5c
            goto L5d
        L5c:
            r2 = r3
        L5d:
            com.kwad.components.core.e.d.a$a r6 = r0.as(r2)
            com.kwad.components.core.e.d.a$a r6 = r6.aD(r1)
            com.kwad.components.ad.reward.widget.tailframe.a$2 r0 = new com.kwad.components.ad.reward.widget.tailframe.a$2
            r0.<init>()
            com.kwad.components.core.e.d.a$a r6 = r6.a(r0)
            com.kwad.components.core.e.d.a.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.reward.widget.tailframe.a.d(android.view.View, boolean):void");
    }

    private void lI() {
        this.Fx.setOnClickListener(null);
        this.mApkDownloadHelper = null;
    }

    private void lK() {
        if (!com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo) && !e.O(this.mAdTemplate)) {
            this.FA.j(this.mAdTemplate);
            TextView h5OpenBtn = this.FA.getH5OpenBtn();
            this.gK = h5OpenBtn;
            h5OpenBtn.setClickable(true);
            this.FA.setVisibility(0);
            new h(this.gK, this);
            return;
        }
        this.Fz.j(this.mAdTemplate);
        this.Fz.setVisibility(0);
        this.FC = this.Fz.getTextProgressBar();
        if (!e.O(this.mAdTemplate)) {
            this.FC.setClickable(true);
            new h(this.FC, this);
            bindDownloadListener();
        } else {
            View btnInstallContainer = this.Fz.getBtnInstallContainer();
            this.FD = btnInstallContainer;
            btnInstallContainer.setClickable(true);
            new h(this.FD, this);
        }
    }

    public void B(Context context) {
        View a2 = m.a(context, this.FE, null, false);
        this.Fx = a2;
        this.Fy = (ImageView) a2.findViewById(R.id.ksad_video_thumb_img);
        this.mLogoView = (KsLogoView) this.Fx.findViewById(R.id.ksad_video_tf_logo);
        this.Fz = (com.kwad.components.ad.widget.tailframe.appbar.a) this.Fx.findViewById(R.id.ksad_video_app_tail_frame);
        this.FA = (TailFrameBarH5View) this.Fx.findViewById(R.id.ksad_video_h5_tail_frame);
    }

    public final void destroy() {
        com.kwad.components.ad.widget.tailframe.appbar.a aVar = this.Fz;
        if (aVar != null) {
            aVar.lM();
            this.Fz.setVisibility(8);
        }
        TailFrameBarH5View tailFrameBarH5View = this.FA;
        if (tailFrameBarH5View != null) {
            tailFrameBarH5View.lM();
            this.FA.setVisibility(8);
        }
        lI();
    }

    public final void g(boolean z, boolean z2) {
        this.FA.h(z, z2);
    }

    public final View lJ() {
        return this.Fx;
    }

    public final void lr() {
        com.kwad.components.ad.widget.tailframe.appbar.a aVar = this.Fz;
        if (aVar != null) {
            aVar.lM();
        }
        TailFrameBarH5View tailFrameBarH5View = this.FA;
        if (tailFrameBarH5View != null) {
            tailFrameBarH5View.lM();
        }
    }

    public final void setCallerContext(g gVar) {
        this.tM = gVar;
    }

    public void a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, b bVar) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        this.mReportExtData = jSONObject;
        this.FB = bVar;
        this.mLogoView.bh(this.mAdTemplate);
        lK();
        this.Fx.setClickable(true);
        new h(this.Fx, this);
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            d(view, false);
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        d(view, true);
    }
}
