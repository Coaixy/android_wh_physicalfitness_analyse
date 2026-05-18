package com.kwad.components.ad.reward.e;

import androidx.annotation.Nullable;
import com.kwad.sdk.api.KsRewardVideoAd;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private static final HashMap<String, f> uR = new HashMap<>();
    private KsRewardVideoAd.RewardAdInteractionListener mInteractionListener;
    private com.kwad.components.core.j.d rP;
    private KsRewardVideoAd.RewardAdInteractionListener uS;

    @Nullable
    private static f L(String str) {
        return uR.get(str);
    }

    public static KsRewardVideoAd.RewardAdInteractionListener M(String str) {
        f L = L(str);
        if (L != null) {
            return L.uS;
        }
        return null;
    }

    public static void N(String str) {
        f L = L(str);
        if (L != null) {
            L.uS = L.mInteractionListener;
        }
    }

    public static com.kwad.components.core.j.d O(String str) {
        f L = L(str);
        if (L != null) {
            return L.rP;
        }
        return null;
    }

    public static void P(String str) {
        f L = L(str);
        if (L != null) {
            L.destroy();
            uR.put(str, null);
        }
    }

    public static void a(String str, KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener, com.kwad.components.core.j.d dVar) {
        f fVar = new f();
        fVar.mInteractionListener = rewardAdInteractionListener;
        fVar.rP = dVar;
        fVar.uS = rewardAdInteractionListener;
        uR.put(str, fVar);
    }

    private void destroy() {
        this.mInteractionListener = null;
        this.uS = null;
        com.kwad.components.core.j.d dVar = this.rP;
        if (dVar != null) {
            dVar.destroy();
            this.rP = null;
        }
    }
}
