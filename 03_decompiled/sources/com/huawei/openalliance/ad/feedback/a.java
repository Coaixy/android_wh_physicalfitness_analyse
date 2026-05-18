package com.huawei.openalliance.ad.feedback;

import android.view.View;
import com.huawei.hms.ads.AdFeedbackListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private View Code;
    private AdFeedbackListener I;
    private AdFeedbackListener V;

    public View Code() {
        return this.Code;
    }

    public AdFeedbackListener I() {
        return this.I;
    }

    public AdFeedbackListener V() {
        return this.V;
    }

    public void Code(View view) {
        this.Code = view;
    }

    public void V(AdFeedbackListener adFeedbackListener) {
        this.I = adFeedbackListener;
    }

    public void Code(AdFeedbackListener adFeedbackListener) {
        this.V = adFeedbackListener;
    }
}
