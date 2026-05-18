package com.byazt.ys;

@com.byazt.od.st(st = {0, 1, 999, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public static boolean st = true;

    static {
        try {
            com.byazt.nf.re.st("tobEmbedEncrypt");
        } catch (UnsatisfiedLinkError unused) {
            st = false;
        }
    }

    public static byte[] st(byte[] bArr, int i) {
        com.byazt.ze.mi miVar = (com.byazt.ze.mi) com.byazt.zx.l.st("embed_applog");
        return miVar != null ? miVar.encrypt(bArr, i) : new byte[0];
    }

    public static boolean st() {
        com.byazt.orw.ix.ix("TMe", "applogSOLoadSuccess = " + st);
        return st;
    }
}
