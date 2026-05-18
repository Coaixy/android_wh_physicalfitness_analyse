package com.getui.gs.e;

import android.util.Base64;
import com.getui.gs.h.b;
import com.getui.gtc.base.crypt.CryptTools;
import com.getui.gtc.base.http.Interceptor;
import com.getui.gtc.base.http.Request;
import com.getui.gtc.base.http.RequestBody;
import com.getui.gtc.base.http.Response;
import com.getui.gtc.base.http.ResponseBody;
import com.getui.gtc.base.http.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.util.HashMap;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    private String f4585a;
    private SecretKey b;
    private String c;

    public e(String str, String str2) {
        this.f4585a = str;
        try {
            PublicKey parsePublicKey = CryptTools.parsePublicKey("RSA", str2);
            SecretKey generateKey = CryptTools.generateKey("AES", 128);
            this.b = generateKey;
            this.c = Base64.encodeToString(CryptTools.encrypt("RSA/NONE/OAEPWithSHA1AndMGF1Padding", parsePublicKey, generateKey.getEncoded()), 2);
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    @Override // com.getui.gtc.base.http.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder newBuilder = request.newBuilder();
        RequestBody body = request.body();
        if (body == null) {
            throw new RuntimeException("PtRASCryptoInterceptor Error: request body is null");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        body.writeTo(byteArrayOutputStream);
        Util.closeQuietly(byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String str = new String(byteArray, body.contentType().charset());
        try {
            boolean startsWith = request.url().toString().toLowerCase().startsWith("https");
            newBuilder.addHeader("X-TP", startsWith ? "4" : "3").addHeader("X-KD", this.f4585a).addHeader("X-V", "1.0.1.0").addHeader("X-NT", com.getui.gs.h.a.a.c()).addHeader("X-SV", com.getui.gs.a.d.j());
            if (!startsWith) {
                newBuilder.addHeader("X-TL", "10");
            }
            newBuilder.addHeader("X-AK", this.c);
            String encodeToString = Base64.encodeToString(CryptTools.digest("SHA256", (this.f4585a + Base64.encodeToString(this.b.getEncoded(), 2) + str).getBytes()), 2);
            newBuilder.addHeader("X-SG", encodeToString);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(CryptTools.digest("md5", encodeToString.getBytes()));
            newBuilder.body(RequestBody.create(body.contentType(), CryptTools.encrypt("AES/CFB/NoPadding", this.b, ivParameterSpec, byteArray)));
            Request build = newBuilder.build();
            b.a.f4600a.f4599a.d(new HashMap(build.headers()).toString());
            Response proceed = chain.proceed(build);
            Response.Builder request2 = proceed.newBuilder().request(request);
            request2.body(ResponseBody.create(proceed.body().contentType(), CryptTools.decrypt("AES/CFB/NoPadding", this.b, ivParameterSpec, proceed.body().bytes())));
            return request2.build();
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("PtRASCryptoInterceptor Error", e);
        }
    }
}
