package com.heytap.msp.mobad.api.listener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IBaseAdListener {
    void onAdClick();

    void onAdFailed(int i, String str);

    @Deprecated
    void onAdFailed(String str);

    void onAdShow();
}
