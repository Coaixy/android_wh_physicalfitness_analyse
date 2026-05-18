package com.hihonor.push.sdk;

import android.content.Intent;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q0 implements Callable<HonorPushDataMsg> {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f5199a;

    public q0(Intent intent) {
        this.f5199a = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.hihonor.push.sdk.HonorPushDataMsg call() throws java.lang.Exception {
        /*
            r9 = this;
            java.lang.String r0 = "PassByMsgIntentParser"
            android.content.Intent r1 = r9.f5199a
            r2 = 0
            if (r1 == 0) goto L9d
            r3 = 0
            java.lang.String r5 = "msg_id"
            long r3 = r1.getLongExtra(r5, r3)     // Catch: java.lang.Exception -> L10
            goto L16
        L10:
            r1 = move-exception
            java.lang.String r5 = "parserMsgId"
            com.hihonor.push.sdk.c.a(r0, r5, r1)
        L16:
            android.content.Intent r1 = r9.f5199a
            java.lang.String r5 = "msg_content"
            byte[] r0 = r1.getByteArrayExtra(r5)     // Catch: java.lang.Exception -> L1f
            goto L26
        L1f:
            r1 = move-exception
            java.lang.String r5 = "parseMsgContent"
            com.hihonor.push.sdk.c.a(r0, r5, r1)
            r0 = r2
        L26:
            if (r0 == 0) goto L73
            int r1 = r0.length
            if (r1 != 0) goto L2c
            goto L73
        L2c:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r0)
            java.util.zip.InflaterInputStream r0 = new java.util.zip.InflaterInputStream
            java.util.zip.Inflater r5 = new java.util.zip.Inflater
            r5.<init>()
            r0.<init>(r1, r5)
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream
            r5.<init>()
            r6 = 256(0x100, float:3.59E-43)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
        L44:
            int r7 = r0.read(r6)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
            if (r7 <= 0) goto L53
            r8 = 0
            r5.write(r6, r8, r7)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
            goto L44
        L4f:
            r2 = move-exception
            goto L75
        L51:
            r6 = move-exception
            goto L63
        L53:
            java.lang.String r6 = "UTF-8"
            java.lang.String r6 = r5.toString(r6)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
            com.hihonor.push.sdk.b.a(r1)
            com.hihonor.push.sdk.b.a(r0)
            com.hihonor.push.sdk.b.a(r5)
            goto L7f
        L63:
            java.lang.String r7 = "DeflateUtil"
            java.lang.String r8 = "unZipString"
            com.hihonor.push.sdk.c.a(r7, r8, r6)     // Catch: java.lang.Throwable -> L4f
            com.hihonor.push.sdk.b.a(r1)
            com.hihonor.push.sdk.b.a(r0)
            com.hihonor.push.sdk.b.a(r5)
        L73:
            r6 = r2
            goto L7f
        L75:
            com.hihonor.push.sdk.b.a(r1)
            com.hihonor.push.sdk.b.a(r0)
            com.hihonor.push.sdk.b.a(r5)
            throw r2
        L7f:
            if (r6 == 0) goto L9d
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r6)
            java.lang.String r1 = "data"
            java.lang.String r0 = r0.optString(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L9d
            com.hihonor.push.sdk.HonorPushDataMsg r2 = new com.hihonor.push.sdk.HonorPushDataMsg
            r2.<init>()
            r2.setMsgId(r3)
            r2.setData(r0)
        L9d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.push.sdk.q0.call():java.lang.Object");
    }
}
