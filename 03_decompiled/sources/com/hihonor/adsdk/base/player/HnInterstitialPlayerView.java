package com.hihonor.adsdk.base.player;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.common.f.j;
import com.hihonor.adsdk.common.f.u;
import com.hihonor.adsdk.common.video.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class HnInterstitialPlayerView extends HnBasePlayerView {
    private static final String LOG_TAG = "HnInterstitialPlayerView";

    public HnInterstitialPlayerView(@NonNull Context context) {
        super(context);
    }

    @Override // com.hihonor.adsdk.base.player.HnBasePlayerView
    public String getLogTag() {
        return LOG_TAG + hashCode();
    }

    @Override // com.hihonor.adsdk.base.player.HnBasePlayerView
    public boolean isKeepScreenOn() {
        return true;
    }

    @Override // com.hihonor.adsdk.base.player.HnBasePlayerView
    public boolean isSupportCorner() {
        return true;
    }

    @Override // com.hihonor.adsdk.base.player.HnBasePlayerView
    public boolean isSupportLoading() {
        return true;
    }

    @Override // com.hihonor.adsdk.base.player.HnBasePlayerView
    public boolean isSupportReplay() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        resume();
    }

    @Override // com.hihonor.adsdk.base.player.HnBasePlayerView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.hihonor.adsdk.common.b.b.hnadsc(LOG_TAG, "onWindowFocusChanged hasWindowFocus: " + z, new Object[0]);
        if (z) {
            if (!hasAdapter()) {
                connect();
            }
            c cVar = this.mPlayerAdapter;
            if (cVar == null || cVar.hnadse() == null) {
                return;
            }
            this.mPlayerAdapter.hnadse().disConnect();
        }
    }

    public void setPartCornerRadius(Boolean[] boolArr) {
        this.mPartCornerRadius = boolArr;
    }

    public void setPlayerViewCornersByLand(int i) {
        if (i > 0) {
            float hnadsa = j.hnadsa(this.mContext, i);
            this.cornerRadius = hnadsa;
            if (u.hnadsk()) {
                this.mAdPlayerContentView.setRightRadius(hnadsa);
            } else {
                this.mAdPlayerContentView.setLeftRadius(hnadsa);
            }
        }
    }

    public void setPlayerViewCornersByPortrait(int i) {
        if (i > 0) {
            float hnadsa = j.hnadsa(this.mContext, i);
            this.cornerRadius = hnadsa;
            this.mAdPlayerContentView.setTopRadius(hnadsa);
        }
    }

    public HnInterstitialPlayerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HnInterstitialPlayerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
