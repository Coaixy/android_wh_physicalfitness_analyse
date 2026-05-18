package com.hihonor.adsdk.base.i.i;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.i.i.b;
import com.hihonor.adsdk.common.f.m;
import com.hihonor.id.router.Router;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsa = "RouterUtils";
    private static final String hnadsb = "deeplinkStart";
    private static final String hnadsc = "openApp";
    private static final String hnadsd = "content://com.hihonor.mms.ads.remote";

    @NonNull
    public static b hnadsa(String str, String str2) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "call remote start deeplink packageName:" + str2, new Object[0]);
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("call remote start deeplink deeplinkUrl:" + str));
        Uri parse = Uri.parse("content://com.hihonor.mms.ads.remote/deeplinkStart");
        HashMap hashMap = new HashMap(2);
        hashMap.put(c.r1.hnadsd, str);
        hashMap.put("pkgName", str2);
        return hnadsa(hashMap, parse, 1001);
    }

    @NonNull
    private static b hnadsa(Map<String, Object> map, Uri uri, int i) {
        try {
            try {
                Set<String> keySet = map.keySet();
                a aVar = new a();
                for (String str : keySet) {
                    aVar.hnadsa(str, map.get(str));
                }
                Cursor query = Router.query(HnAds.get().getContext(), uri, null, aVar.toString(), null, null);
                if (Objects.isNull(query)) {
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "call remote start fail.cause by cursor is null.command=" + i, new Object[0]);
                    b hnadsa2 = new b.a().hnadsa(1000).hnadsc(1).hnadsa("query provide,but cursor is null.").hnadsa();
                    m.hnadsa(query);
                    return hnadsa2;
                }
                Bundle extras = query.getExtras();
                if (Objects.isNull(extras)) {
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "call remote start fail.cause by extras is null.command=" + i, new Object[0]);
                    b hnadsa3 = new b.a().hnadsa(1001).hnadsc(1).hnadsa("query provide,but bundle is null.").hnadsa();
                    m.hnadsa(query);
                    return hnadsa3;
                }
                b hnadsa4 = new b.a().hnadsb(extras.getInt("command")).hnadsa(extras.getInt("code")).hnadsc(1).hnadsa(extras.getString("msg")).hnadsa();
                m.hnadsa(query);
                return hnadsa4;
            } catch (Exception e) {
                String str2 = "Router query exception " + e.getMessage();
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, str2, new Object[0]);
                b hnadsa5 = new b.a().hnadsa(1002).hnadsc(1).hnadsa(str2).hnadsa();
                m.hnadsa(null);
                return hnadsa5;
            }
        } catch (Throwable th) {
            m.hnadsa(null);
            throw th;
        }
    }

    @NonNull
    public static b hnadsa(String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "call remote start activity packageName:" + str, new Object[0]);
        Uri parse = Uri.parse("content://com.hihonor.mms.ads.remote/openApp");
        HashMap hashMap = new HashMap(1);
        hashMap.put("pkgName", str);
        return hnadsa(hashMap, parse, 1002);
    }
}
