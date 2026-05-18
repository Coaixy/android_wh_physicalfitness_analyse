package com.amap.api.col.p0003nsl;

import android.util.Base64;
import com.obs.services.internal.utils.Mimetypes;
import com.tianmu.http.constant.HttpConstant;
import java.nio.charset.StandardCharsets;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qo {
    public static boolean a(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        try {
            rv rvVar = new rv();
            rvVar.b.put("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
            rvVar.b.put("aps_c_src", Base64.encodeToString(rv.a().getBytes(), 2));
            rvVar.b.put("aps_c_key", Base64.encodeToString(rv.b().getBytes(), 2));
            rvVar.d = bArr;
            if (qf.f3111a) {
                rvVar.f3131a = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            } else {
                rvVar.f3131a = (qf.b ? HttpConstant.HTTPS : "http://") + "cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            }
            rw a2 = rj.b().a(rvVar);
            byte[] bArr2 = (a2 == null || a2.f3132a != 200) ? null : a2.c;
            if (bArr2 != null) {
                return "true".equals(new String(bArr2, StandardCharsets.UTF_8));
            }
            return false;
        } catch (Exception e) {
            ru.a(e);
            return false;
        }
    }
}
