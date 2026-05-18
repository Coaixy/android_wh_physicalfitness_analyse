package com.amap.api.col.p0003nsl;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pn extends ps {

    /* renamed from: a, reason: collision with root package name */
    private om f3096a;

    public pn() {
        this.f3096a = new oo();
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final byte[] a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return this.f3096a.b(bArr);
    }

    public pn(ps psVar) {
        super(psVar);
        this.f3096a = new oo();
    }
}
