package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RewardActionBarControl {
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private g tM;

    @Nullable
    private d yB;

    @Nullable
    private c yC;
    private final long yE;
    private b yx;

    @NonNull
    private a yD = new a(0);
    private Handler iS = new Handler(Looper.getMainLooper());
    private boolean yF = false;
    private boolean yG = false;

    public enum ShowActionBarResult {
        SHOW_NATIVE_DEFAULT,
        SHOW_H5_SUCCESS,
        SHOW_H5_FAILURE,
        SHOW_ORDER,
        SHOW_NATIVE_ORDER,
        SHOW_NATIVE_JINNIU,
        SHOW_NATIVE_PLAYABLE_PORTRAIT,
        SHOW_NATIVE_LIVE_SUBSCRIBE,
        SHOW_NATIVE_ORIGIN_LIVE
    }

    public static class a implements com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {
        private List<com.kwad.components.ad.reward.presenter.platdetail.actionbar.a> yL;
        private ShowActionBarResult yM;

        private a() {
            this.yL = new CopyOnWriteArrayList();
        }

        public final void c(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
            this.yL.add(aVar);
        }

        public final void d(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
            this.yL.remove(aVar);
        }

        @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
        public final void a(ShowActionBarResult showActionBarResult, View view) {
            com.kwad.sdk.core.d.c.d("ActionBarControl", "onActionBarShown result: " + showActionBarResult);
            this.yM = showActionBarResult;
            Iterator<com.kwad.components.ad.reward.presenter.platdetail.actionbar.a> it = this.yL.iterator();
            while (it.hasNext()) {
                it.next().a(showActionBarResult, view);
            }
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public interface b {
        void a(boolean z, com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    public interface c {
        void e(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    public interface d {
        boolean f(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    public RewardActionBarControl(g gVar, Context context, AdTemplate adTemplate) {
        this.tM = gVar;
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        long cR = com.kwad.sdk.core.response.b.b.cR(adTemplate) > 0 ? com.kwad.sdk.core.response.b.b.cR(adTemplate) : 1000L;
        this.yE = cR > 0 ? cR : 1000L;
    }

    private ShowActionBarResult R(boolean z) {
        c cVar;
        if (com.kwad.components.ad.reward.a.b.j(this.mAdInfo) && (cVar = this.yC) != null) {
            cVar.e(this.yD);
            return ShowActionBarResult.SHOW_ORDER;
        }
        if (!com.kwad.sdk.core.response.b.b.cS(this.mAdTemplate) || com.kwad.sdk.core.response.b.a.bh(this.mAdInfo) || this.yB == null) {
            S(z);
            return ShowActionBarResult.SHOW_NATIVE_DEFAULT;
        }
        com.kwad.sdk.core.d.c.d("ActionBarControl", "showWebActionBar success in " + this.yE);
        return this.yB.f(this.yD) ? ShowActionBarResult.SHOW_H5_SUCCESS : ShowActionBarResult.SHOW_H5_FAILURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(boolean z) {
        if (this.yx != null) {
            com.kwad.sdk.core.d.c.d("ActionBarControl", "showNativeActionBar");
            this.yG = true;
            this.yx.a(z, this.yD);
        }
    }

    public final void Q(boolean z) {
        ShowActionBarResult R = R(z);
        com.kwad.sdk.core.d.c.d("ActionBarControl", "showActionBarOnVideoStart result: " + R);
        if (R != ShowActionBarResult.SHOW_H5_FAILURE) {
            return;
        }
        this.iS.postDelayed(new bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                RewardActionBarControl.a(RewardActionBarControl.this, true);
                com.kwad.sdk.core.d.c.d("ActionBarControl", "mHasOutTime");
                if (RewardActionBarControl.this.yB != null && !RewardActionBarControl.this.yG && RewardActionBarControl.this.yB.f(RewardActionBarControl.this.yD)) {
                    com.kwad.sdk.core.d.c.d("ActionBarControl", "showWebActionBar success on " + RewardActionBarControl.this.yE);
                } else {
                    com.kwad.sdk.core.d.c.d("ActionBarControl", "showWebActionBar out " + RewardActionBarControl.this.yE);
                    com.kwad.components.core.p.a.vK().j(RewardActionBarControl.this.mAdTemplate, RewardActionBarControl.this.yE);
                    com.kwad.components.ad.reward.monitor.d.a(RewardActionBarControl.this.tM.mAdTemplate, RewardActionBarControl.this.tM.sr, "play_card", com.kwad.sdk.core.response.b.b.cQ(RewardActionBarControl.this.tM.mAdTemplate), RewardActionBarControl.this.yE, 1);
                    RewardActionBarControl.this.S(true);
                }
            }
        }, this.yE);
    }

    public final void jx() {
        if (this.yF) {
            com.kwad.sdk.core.d.c.i("ActionBarControl", "showWebActionBar time out on pageStatus");
        } else {
            this.iS.removeCallbacksAndMessages(null);
            R(true);
        }
    }

    @Nullable
    public final ShowActionBarResult jy() {
        return this.yD.yM;
    }

    public static /* synthetic */ boolean a(RewardActionBarControl rewardActionBarControl, boolean z) {
        rewardActionBarControl.yF = true;
        return true;
    }

    @MainThread
    public final void a(b bVar) {
        this.yx = bVar;
    }

    public final void b(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
        this.yD.d(aVar);
    }

    @MainThread
    public final void a(d dVar) {
        this.yB = dVar;
    }

    @MainThread
    public final void a(@Nullable c cVar) {
        this.yC = cVar;
    }

    public final void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
        this.yD.c(aVar);
    }

    public static void a(final com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar, final View view, final ShowActionBarResult showActionBarResult) {
        if (aVar != null) {
            view.post(new bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    com.kwad.components.ad.reward.presenter.platdetail.actionbar.a.this.a(showActionBarResult, view);
                }
            });
        }
    }
}
