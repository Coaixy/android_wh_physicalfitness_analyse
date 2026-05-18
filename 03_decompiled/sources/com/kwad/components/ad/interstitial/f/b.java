package com.kwad.components.ad.interstitial.f;

import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends Presenter {
    public c mp;

    @Override // com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        this.mp = (c) Sr();
    }

    public void dT() {
        List<Presenter> Sq = Sq();
        if (Sq == null) {
            return;
        }
        for (Presenter presenter : Sq) {
            if (presenter instanceof b) {
                ((b) presenter).dT();
            }
        }
    }

    public void dU() {
        List<Presenter> Sq = Sq();
        if (Sq == null) {
            return;
        }
        for (Presenter presenter : Sq) {
            if (presenter instanceof b) {
                ((b) presenter).dU();
            }
        }
    }
}
