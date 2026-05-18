package com.cmic.tyrz_android_common.http;

import android.net.Network;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.o;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static String f4030a = "HttpEngine";

    public class a extends o.a {
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ Map e;
        final /* synthetic */ g f;

        public a(String str, Map map, Map map2, g gVar) {
            this.c = str;
            this.d = map;
            this.e = map2;
            this.f = gVar;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            e eVar = new e(this.c, this.d, this.e, "POST");
            RzLogUtils.d(c.f4030a, "url：" + this.c + ",header: " + com.cmic.tyrz_android_common.utils.d.a(this.d) + ",body: " + com.cmic.tyrz_android_common.utils.d.a(this.e));
            new b().a(eVar, this.f, null);
        }
    }

    public void b(String str, Map<String, Object> map, Map<String, Object> map2, g gVar) {
        e eVar = new e(str, map, map2, "POST");
        RzLogUtils.d(f4030a, "url：" + str + ",header: " + com.cmic.tyrz_android_common.utils.d.a(map) + ",body: " + com.cmic.tyrz_android_common.utils.d.a(map2));
        new b().a(eVar, gVar, null);
    }

    public void a(String str, Map<String, Object> map, Map<String, Object> map2, Network network, g gVar) {
        b bVar = new b();
        e eVar = new e(str, map, map2, "POST");
        eVar.a(network);
        bVar.a(eVar, gVar, null);
    }

    public void a(String str, Map<String, Object> map, Map<String, Object> map2, g gVar) {
        o.a(new a(str, map, map2, gVar));
    }
}
