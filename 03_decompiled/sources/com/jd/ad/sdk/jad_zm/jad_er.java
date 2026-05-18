package com.jd.ad.sdk.jad_zm;

import java.nio.charset.Charset;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_er {
    public final byte[] jad_an;

    public jad_er(byte[] bArr) {
        this(bArr, Charset.forName("UTF-8"));
    }

    public jad_er(byte[] bArr, Charset charset) {
        this(bArr, charset, "application/stream");
    }

    public jad_er(byte[] bArr, Charset charset, String str) {
        this.jad_an = bArr;
    }
}
