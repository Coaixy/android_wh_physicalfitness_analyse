package com.kwad.components.offline.a.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.library.solder.lib.a.e;
import com.kwad.library.solder.lib.c.b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.ext.b;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.aj;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static final AtomicBoolean awj = new AtomicBoolean(false);
    private static final String awk = aj.format("lib%s.so", "aegon");
    private static final String awl = aj.format("lib%s.so", "AemonPlayer");
    private static final String awm = aj.format("lib%s.so", "cjson");
    private static final String awn = aj.format("lib%s.so", "cpu-info");
    private static final String awo = aj.format("lib%s.so", "cpu-monitor");
    private static final String awp = aj.format("lib%s.so", "godzilla");
    private static final String awq = aj.format("lib%s.so", "hodor");
    private static final String awr = aj.format("lib%s.so", "kpwebrtc");
    private static final String aws = aj.format("lib%s.so", "ksp2p");
    private static final String awt = aj.format("lib%s.so", "kwaiplayer_dva");
    private static final String awu = aj.format("lib%s.so", "magtsdk");
    private static final String awv = aj.format("lib%s.so", "native-filters");
    private static final String aww = aj.format("lib%s.so", "RtcMediaTransport");
    private static final String awx = aj.format("lib%s.so", "slp2p");
    private static final String awy = aj.format("lib%s.so", "snow");
    private static final String awz = aj.format("lib%s.so", "xyvodsdk");
    private static final String awA = aj.format("lib%s.so", "gifimage");
    private static final String awB = aj.format("lib%s.so", "imagepipeline");
    private static final String awC = aj.format("lib%s.so", "mmkv");
    private static final String awD = aj.format("lib%s.so", "static-webp");
    private static final String awE = aj.format("lib%s.so", "c++_shared");
    private static final String awF = aj.format("lib%s.so", "ksse");
    private static final String awG = aj.format("lib%s.so", "kwsgmain");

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
            hashMap.put(awk, "db684e5c8fd0e749d13583f702df0d17");
            hashMap.put(awl, "115b42443fa44dca2c81dd12bbada5bc");
            hashMap.put(awm, "c776ddaa8d6e4bdc42051fa566df692d");
            hashMap.put(awn, "cd610ff8f53feff53eff772480f0534b");
            hashMap.put(awo, "1812b2b17d5b0e9153ebcdd85ed73a5c");
            hashMap.put(awp, "8c560e11bec1ccdf178e4737b9ae2a81");
            hashMap.put(awq, "a127cd07c0727a365098b9ff95b0ebdb");
            hashMap.put(awr, "ed70abdb329f52256e4f8e5cd0b9f8ac");
            hashMap.put(aws, "7e86a5b800f7799a2e8f3edd1e3a46fd");
            hashMap.put(awt, "ff3eed56b0da912d7287196cd200637b");
            hashMap.put(awu, "651f41323daa61f6d7096691d7614ded");
            hashMap.put(awv, "355cc1c5a90f79225116e5f1486876d6");
            hashMap.put(aww, "5fcb2ca4dfeb0e4d0e5343e66edb7d0a");
            hashMap.put(awx, "1be34a5640da785cb7a99a8e457a5370");
            hashMap.put(awy, "c779f4622b43cea18d7d91c1b85dd0df");
            hashMap.put(awz, "3e376cbc66cbc489f92c90518177ba5d");
            hashMap.put(awA, "67aef3cf1b63f99176b2e6c7a419c962");
            hashMap.put(awB, "4886944eb1b799bae7fa6465321a85d6");
            hashMap.put(awC, "42524ab638b269f0cc3aefd8f4087e96");
            hashMap.put(awD, "d9cfe52877b24f60ab826758ce88020d");
            hashMap.put(awE, "5fb2bd6653d0f3e74745fb74d24b4047");
            hashMap.put(awF, "6430d71e66d372f48aa2032fce7d26cc");
            hashMap.put(awG, "21f950215f13f748bc8f8bed33601026");
            str = "https://p2-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/adInnerEc/4.10.30.2/ks_so-adInnerEcSoArm64v8aRelease-4.10.30.2-4a9af8acf6-0.apk";
            str2 = "adInnerEc-v8a";
            str3 = "a700769b6913b295f574c95e16d21c07";
        } else {
            hashMap.put(awk, "41fa3c05f100f88ac32bb097f07e93ba");
            hashMap.put(awl, "71380bbaaf229d6e12b68541b22fdadc");
            hashMap.put(awm, "547873311402f6dfc28bd27f310ab680");
            hashMap.put(awn, "e48777ac3caae5dbccf4c25469793732");
            hashMap.put(awo, "d04a923cd7391845106aa007b1821b78");
            hashMap.put(awp, "ca5a42e46c44e57c3275a519b7ca8874");
            hashMap.put(awq, "db09ff30053b458b966d03475175caff");
            hashMap.put(awr, "27457ffda99e662dde5e13b7c8b40938");
            hashMap.put(aws, "722371b2d3caca321c6d0a3ec1b6b4ff");
            hashMap.put(awt, "44e41fac26d1123dd8e8500c22cd4f1d");
            hashMap.put(awu, "6fc9e26478610245f6b2e39c9b763813");
            hashMap.put(awv, "620de13329bc28f975ce26e2f8befada");
            hashMap.put(aww, "cfc492113e7dd7b377dde2e94ad3675f");
            hashMap.put(awx, "dafb194f4e5ab3a797aaf61933d8f05e");
            hashMap.put(awy, "235d0c1e6759f9bf40eb20eb18c5d76d");
            hashMap.put(awz, "2744330ddd8fcf3e83766adcaf04d23b");
            hashMap.put(awA, "5c7b8a85dbfbee253ec04d07e75880c7");
            hashMap.put(awB, "4ba340a75b0e883cdfead457ebfb5b69");
            hashMap.put(awC, "245b72502250816158f1637413079189");
            hashMap.put(awD, "ce708c75001ab2b97526b391163eb10e");
            hashMap.put(awE, "bf209aecc73c55eb87318d5a64c76478");
            hashMap.put(awF, "028f3cd812b77d1d789dce7f8d6b22f0");
            hashMap.put(awG, "c7b223cacabb4726c9222c0708175450");
            str = "https://p2-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/adInnerEc/4.10.30.2/ks_so-adInnerEcSoArmeabiv7aRelease-4.10.30.2-4a9af8acf6-0.apk";
            str2 = "adInnerEc-v7a";
            str3 = "2c94576d61b23eaa8b7e88bc7490eb50";
        }
        b bVar = new b();
        com.kwad.library.b.a n = com.kwad.library.solder.a.a.n(context, IAdInnerEcOfflineCompo.PACKAGE_NAME);
        if (n instanceof com.kwad.library.b.a) {
            bVar.aEV = n.DF();
        }
        bVar.aEN = com.kwad.sdk.core.network.idc.a.Mh().eO(str);
        bVar.enable = true;
        bVar.aEM = str2;
        bVar.version = "4.10.30.2";
        bVar.aES = hashMap;
        bVar.aEP = str3;
        bVar.aEQ = true;
        com.kwad.library.solder.a.a.a(context, bVar, new b.c() { // from class: com.kwad.components.offline.a.a.a.1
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
