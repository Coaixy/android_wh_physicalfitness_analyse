package com.hihonor.adsdk.base.net.n;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.j.e;
import com.hihonor.adsdk.base.net.o.b;
import java.io.IOException;
import java.util.Objects;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a implements Interceptor {
    private static final String hnadsa = "UserAgentInterceptor";
    private static final String hnadsb = "User-Agent";
    private static final String hnadsc = "{\"code\": 30143,\"message\": chain is null.}";

    private boolean hnadsa(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(c.h2.hnadsc);
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        ResponseBody create = ResponseBody.create(MediaType.parse("application/json; charset=utf-8"), hnadsc);
        try {
            if (!Objects.nonNull(chain)) {
                return new Response.Builder().protocol(Protocol.HTTP_1_1).code(ErrorCode.AD_HTTP_EXCEPTION_chain_NULL).request(chain.request()).body(create).message("call chain proceed exception.").build();
            }
            Request build = chain.request().newBuilder().removeHeader("User-Agent").addHeader("User-Agent", e.hnadsb().hnadsj()).build();
            if (!Objects.nonNull(build) || !Objects.nonNull(build.url()) || !Objects.nonNull(build.url().url()) || !hnadsa(build.url().url().getPath())) {
                return chain.proceed(build);
            }
            String header = build.header(c.m0.hnadsg);
            b.hnadsa().hnadsa(header, 20);
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("intercept request sta." + header));
            Response proceed = chain.proceed(build);
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("intercept request end." + header));
            b.hnadsa().hnadsa(header, 21);
            return proceed;
        } catch (Exception e) {
            String str = "call chain proceed exception." + e.getMessage();
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, str, new Object[0]);
            return new Response.Builder().protocol(Protocol.HTTP_1_1).code(ErrorCode.AD_HTTP_EXCEPTION_chain_NULL).request(chain.request()).body(create).message(str).build();
        }
    }
}
