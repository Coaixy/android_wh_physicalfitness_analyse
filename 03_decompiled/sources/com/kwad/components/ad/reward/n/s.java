package com.kwad.components.ad.reward.n;

import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.IdRes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class s extends d {
    protected ViewGroup wu;

    public final void a(ViewGroup viewGroup, @IdRes int i, @IdRes int i2) {
        if (this.wu != null) {
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(i);
        if (viewStub != null) {
            this.wu = (ViewGroup) viewStub.inflate();
        } else {
            this.wu = (ViewGroup) viewGroup.findViewById(i2);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public ViewGroup hW() {
        return this.wu;
    }
}
