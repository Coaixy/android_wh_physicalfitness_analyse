package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class po extends ps {

    /* renamed from: a, reason: collision with root package name */
    private Context f3097a;
    private String b;
    private om e;
    private Object[] f;

    public po(Context context, ps psVar, om omVar, String str, Object... objArr) {
        super(psVar);
        this.f3097a = context;
        this.b = str;
        this.e = omVar;
        this.f = objArr;
    }

    private String b() {
        try {
            return String.format(ms.c(this.b), this.f);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final byte[] a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        String a2 = ms.a(bArr);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        return ms.a("{\"pinfo\":\"" + ms.a(this.e.b(ms.a(b()))) + "\",\"els\":[" + a2 + "]}");
    }
}
