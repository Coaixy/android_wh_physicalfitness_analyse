package com.kwad.components.offline.b.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.adLive.IAdLiveOfflineCompo;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.library.solder.lib.a.e;
import com.kwad.library.solder.lib.c.b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.ext.b;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.aj;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static final AtomicBoolean awj = new AtomicBoolean(false);
    private static final String awN = aj.format("lib%s.so", "c++_shared");
    private static final String awO = aj.format("lib%s.so", "kwaiplayer");
    private static final String awP = aj.format("lib%s.so", "kste");
    private static final String awq = aj.format("lib%s.so", "hodor");
    private static final String awk = aj.format("lib%s.so", "aegon");

    public static void a(Context context, @NonNull final SoLoadListener soLoadListener) {
        String str;
        String str2;
        String str3;
        AtomicBoolean atomicBoolean = awj;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        HashMap<String, String> hashMap = new HashMap<>();
        if (AbiUtil.isArm64(context)) {
            hashMap.put(awN, "dcd68cd059cb06a9596ba6839c2e8858");
            hashMap.put(awO, "cf71bcc476b2b25e2e62b541275ad78c");
            hashMap.put(awP, "ebb56fa9c5701350497e281c2446660f");
            hashMap.put(awq, "a61edf93bc5abc7799c5444ccbaf140b");
            hashMap.put(awk, "c256c0d7f79ad4d47db61cb8e8ab142a");
            str = "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/adLive/ks_so-adLiveArm64v8aRelease-3.3.44.2-e8fbb3a5f8-666.apk";
            str2 = "adLive-v8a";
            str3 = "41a4213dcbf3ed262fc69daf7d4a29e5";
        } else {
            hashMap.put(awN, "e3fdbf82716c2cb9b666a3880ab94003");
            hashMap.put(awO, "2ba24f9d0a6e786af477ed1e2dad148b");
            hashMap.put(awP, "71a9baa45905a6f0e527e5a2e06e8808");
            hashMap.put(awq, "d997935a035d00a67dc46e26427b8bf9");
            hashMap.put(awk, "bdac6eea0d25da98061c21234f3b20c5");
            str = "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/adLive/ks_so-adLiveArmeabiv7aRelease-3.3.44.2-e8fbb3a5f8-666.apk";
            str2 = "adLive-v7a";
            str3 = "ceddd5a3aae9148992bee153a29a25fb";
        }
        b bVar = new b();
        com.kwad.library.b.a n = com.kwad.library.solder.a.a.n(context, IAdLiveOfflineCompo.PACKAGE_NAME);
        c.d("AdLiveSoLoadHelper", "adLiveOfflineCompoPlugin: " + n);
        if (n instanceof com.kwad.library.b.a) {
            bVar.aEV = n.DF();
        }
        bVar.aEN = com.kwad.sdk.core.network.idc.a.Mh().eO(str);
        bVar.enable = true;
        bVar.aEM = str2;
        bVar.version = "3.3.44.3";
        bVar.aES = hashMap;
        bVar.aEP = str3;
        bVar.aEQ = true;
        com.kwad.library.solder.a.a.a(context, bVar, new b.c() { // from class: com.kwad.components.offline.b.a.a.1
            private void Al() {
                SoLoadListener.this.onLoaded();
            }

            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            public final /* synthetic */ void a(e eVar, com.kwad.library.solder.lib.a.a aVar) {
                Al();
            }

            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            public final /* bridge */ /* synthetic */ void a(e eVar, PluginError pluginError) {
                a(pluginError);
            }

            private void a(PluginError pluginError) {
                SoLoadListener.this.onFailed(pluginError.getCode(), pluginError);
            }
        });
    }
}
