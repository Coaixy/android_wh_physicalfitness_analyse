package com.vivo.push.d;

import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.vivo.push.restructure.request.a.a.b;
import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class j implements b.a<i> {
    private static i b(com.vivo.push.restructure.request.a.a.a aVar) {
        try {
            return new i(aVar);
        } catch (Exception e) {
            t.a(AVMDLDataLoader.KeyIsLiveLoaderP2pEnable, e.getMessage());
            return null;
        }
    }

    @Override // com.vivo.push.restructure.request.a.a.b.a
    public final /* synthetic */ com.vivo.push.restructure.request.a.a.b a(com.vivo.push.restructure.request.a.a.a aVar) {
        return b(aVar);
    }
}
