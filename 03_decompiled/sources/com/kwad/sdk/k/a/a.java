package com.kwad.sdk.k.a;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a implements c {
    protected List<c> blu;
    protected boolean enabled;

    public a(boolean z) {
        this.enabled = z;
    }

    private List<c> getChildren() {
        return this.blu;
    }

    @Override // com.kwad.sdk.k.a.c
    public final boolean cF(Context context) {
        if (!this.enabled) {
            return false;
        }
        List<c> children = getChildren();
        if (children == null || children.size() <= 0) {
            try {
                return cG(context);
            } catch (Throwable unused) {
                return false;
            }
        }
        Iterator<c> it = children.iterator();
        while (it.hasNext()) {
            if (it.next().cF(context)) {
                return true;
            }
        }
        return false;
    }

    public boolean cG(Context context) {
        return false;
    }

    public a() {
        this.enabled = true;
    }
}
