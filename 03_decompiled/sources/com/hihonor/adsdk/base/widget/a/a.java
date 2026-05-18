package com.hihonor.adsdk.base.widget.a;

import android.database.Observable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends Observable<b> {
    public void hnadsa() {
        if (((Observable) this).mObservers == null) {
            return;
        }
        for (int i = 0; i < ((Observable) this).mObservers.size(); i++) {
            ((b) ((Observable) this).mObservers.get(i)).hnadsa();
        }
    }

    public boolean hnadsa(b bVar) {
        return ((Observable) this).mObservers.contains(bVar);
    }
}
