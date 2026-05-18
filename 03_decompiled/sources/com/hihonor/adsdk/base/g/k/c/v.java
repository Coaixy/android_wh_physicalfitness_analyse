package com.hihonor.adsdk.base.g.k.c;

import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.net.request.TrackAdRequest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class v extends m0 {
    public v(@NonNull TrackAdRequest trackAdRequest) {
        this.hnadsd.setScene(c.e2.hnadsc);
        this.hnadsd.setRequestId(trackAdRequest.getRequestId());
        hnadsa(trackAdRequest);
    }

    @Override // com.hihonor.adsdk.base.g.k.c.k0
    public int hnadsb() {
        return 37;
    }
}
