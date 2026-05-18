package com.hihonor.adsdk.common.f;

import android.os.SystemClock;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class p implements View.OnClickListener {
    final int hnadsa = 800;
    private final Map<Integer, Long> hnadsb = new HashMap();

    public abstract void hnadsa(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == -1) {
            hnadsa(view);
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.hnadsb.get(Integer.valueOf(id));
        if (l == null || Math.abs(elapsedRealtime - l.longValue()) > 800) {
            this.hnadsb.put(Integer.valueOf(id), Long.valueOf(elapsedRealtime));
            hnadsa(view);
        }
    }
}
