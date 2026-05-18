package com.kwad.sdk.mobileid.a;

import android.annotation.SuppressLint;
import com.kwad.sdk.core.network.d;
import com.kwad.sdk.h;
import com.kwad.sdk.utils.an;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends d {
    private static String bhZ;

    private static String Si() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String Sj() {
        return new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
    }

    private static String Sk() {
        return "300012755841";
    }

    private static String Sl() {
        return "CB607A51A7A639E532D288AB8C963DB6";
    }

    private static String an(String str, String str2) {
        return an.md5(Sk() + str + str2 + "2.0" + Sl());
    }

    @Override // com.kwad.sdk.core.network.d, com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final JSONObject getBody() {
        try {
            bhZ = Si();
            String Sj = Sj();
            String an = an(Sj, bhZ);
            putBody("timestamp", Sj);
            putBody("sign", an);
            putBody("traceId", bhZ);
            putBody("appId", Sk());
            putBody("interfaceVersion", "2.0");
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
        return this.mBodyParams;
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return h.Fd();
    }
}
