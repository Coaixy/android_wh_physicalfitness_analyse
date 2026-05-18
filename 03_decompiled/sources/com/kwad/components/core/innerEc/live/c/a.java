package com.kwad.components.core.innerEc.live.c;

import android.app.Activity;
import android.text.TextUtils;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.core.innerEc.live.b.a.b;
import com.kwad.components.core.innerEc.live.end.LiveAudienceEndReason;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PBHelper;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private final b TC;
    private final com.kwad.components.core.innerEc.live.video.a.b Uk;
    private boolean WC;
    private boolean WD;
    private Runnable WE;
    private boolean WF;
    private final com.kwad.components.core.innerEc.live.video.a.a WG = new com.kwad.components.core.innerEc.live.video.a.a() { // from class: com.kwad.components.core.innerEc.live.c.a.1
        @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerCompleteListener
        public final void onLiveComplete() {
            a.a(a.this, true);
            a.this.sE();
        }
    };
    private final Activity mActivity;

    public a(Activity activity, b bVar) {
        this.mActivity = activity;
        this.TC = bVar;
        this.Uk = bVar.Uk;
        init();
    }

    private void aK(final String str) {
        com.kwad.components.core.innerEc.live.a aVar = com.kwad.components.core.innerEc.live.b.ST;
        if (aVar != null) {
            aVar.rs();
        }
        by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.live.c.a.3
            @Override // java.lang.Runnable
            public final void run() {
                ae.V(a.this.mActivity, str);
                a.this.mActivity.finish();
            }
        });
    }

    private void i(Throwable th) {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        j(th);
    }

    private void init() {
        this.TC.Uk.a(this.WG);
        this.WF = false;
    }

    private void j(Throwable th) {
        ServerException l = com.kwad.components.core.innerEc.live.i.a.l(th);
        int i = l.errorCode;
        c.i("LiveExceptionService", "handleServerException errorCode: " + i + ", subCode" + l.subCode);
        PBHelper qU = f.qU();
        if (i == 601) {
            if (l.subCode == 611) {
                c.d("LiveExceptionService", "LIVE_NEW_ONE_OPENED");
                return;
            }
            this.WC = true;
            c.i("LiveExceptionService", "LIVE_AUDIENCE_END handleServerException");
            sE();
            return;
        }
        if (i == 603) {
            this.WC = true;
            if (this.TC.Ue.isAdded()) {
                this.TC.Uk.setPlayerReleaseReason(qU.getPbClientStat().getLiveEndByAdmin());
                this.TC.Um.a(LiveAudienceEndReason.LIVE_BANNED);
                return;
            }
            return;
        }
        if (i == 607) {
            this.WD = true;
            c.i("LiveExceptionService", "LIVE_KICKED_OUT_ROOM" + l.errorMessage);
            this.Uk.setPlayerReleaseReason(qU.getPbClientStat().getBannedByAnchor());
            aK(l.errorMessage);
            return;
        }
        if (i == 80216) {
            c.i("LiveExceptionService", "LIVE_START_PLAY_OVER_LOAD" + l.errorMessage);
            aK(l.errorMessage);
            return;
        }
        if (i < 600 || i == 608 || TextUtils.isEmpty(l.errorMessage)) {
            return;
        }
        c.i("LiveExceptionService", "LIVE_START_PLAY_OVER_LOAD" + l.errorMessage);
    }

    private boolean sD() {
        return this.WC;
    }

    private void sF() {
        if (this.WE == null) {
            bi biVar = new bi() { // from class: com.kwad.components.core.innerEc.live.c.a.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    a.a(a.this, true);
                    a.this.sE();
                }
            };
            this.WE = biVar;
            by.a(biVar, this, 5000L);
        }
    }

    private void sG() {
        Runnable runnable = this.WE;
        if (runnable != null) {
            by.c(runnable);
            this.WE = null;
        }
    }

    public final void destroy() {
        by.t(this);
        this.TC.Uk.b(this.WG);
    }

    public final void h(Throwable th) {
        i(th);
    }

    public final void sE() {
        if (this.TC.Ue.isAdded() && this.TC.Ul.sD()) {
            if (!this.WF && !this.Uk.isBuffering() && this.Uk.isPlaying()) {
                sF();
                return;
            }
            sG();
            this.Uk.setPlayerReleaseReason(f.qU().getPbClientStat().getLiveEndByAnchor());
            this.TC.Um.a(LiveAudienceEndReason.ANCHOR_CLOSE);
        }
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.WF = true;
        return true;
    }
}
