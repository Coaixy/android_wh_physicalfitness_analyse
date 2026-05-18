package com.kwad.sdk.core.video.videoview;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AdVideoPlayerViewCache {
    private HashMap<String, WeakReference<a>> Gi;

    public enum Holder {
        INSTANCE;

        private AdVideoPlayerViewCache mInstance = new AdVideoPlayerViewCache(0);

        Holder() {
        }

        public final AdVideoPlayerViewCache getInstance() {
            return this.mInstance;
        }
    }

    public /* synthetic */ AdVideoPlayerViewCache(byte b) {
        this();
    }

    public static AdVideoPlayerViewCache getInstance() {
        return Holder.INSTANCE.getInstance();
    }

    public final void a(String str, a aVar) {
        this.Gi.put(str, new WeakReference<>(aVar));
    }

    public final a fr(String str) {
        WeakReference<a> weakReference = this.Gi.get(str);
        if (weakReference != null) {
            a aVar = weakReference.get();
            if (aVar != null) {
                return aVar;
            }
            this.Gi.remove(str);
        }
        return null;
    }

    public final void remove(String str) {
        this.Gi.remove(str);
    }

    private AdVideoPlayerViewCache() {
        this.Gi = new HashMap<>(1);
    }
}
