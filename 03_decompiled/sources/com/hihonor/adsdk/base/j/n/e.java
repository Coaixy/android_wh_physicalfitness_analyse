package com.hihonor.adsdk.base.j.n;

import android.location.Location;
import androidx.annotation.NonNull;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.hihonor.adsdk.base.j.n.a;
import com.hihonor.adsdk.base.j.n.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e extends a {
    private static final String hnadsf = "LocationHandlerImp";
    private final a.C0468a hnadsd = new a.C0468a("network");
    private final a.C0468a hnadse = new a.C0468a(GeocodeSearch.GPS);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadse() {
        hnadsa(this.hnadsa, this.hnadse, this.hnadsd);
    }

    @Override // com.hihonor.adsdk.base.j.n.a
    public void hnadsa(Location location) {
        hnadsa(this.hnadsa, this.hnadse, this.hnadsd);
    }

    @Override // com.hihonor.adsdk.base.j.n.a
    @NonNull
    public String hnadsc() {
        return hnadsf;
    }

    @Override // com.hihonor.adsdk.base.j.n.b
    public void startLocation() {
        hnadsa(this.hnadse, this.hnadsd);
    }

    @Override // com.hihonor.adsdk.base.j.n.b
    public void stopLocation(long j) {
        hnadsa(j, new Runnable() { // from class: xm1
            @Override // java.lang.Runnable
            public final void run() {
                e.this.hnadse();
            }
        });
    }
}
