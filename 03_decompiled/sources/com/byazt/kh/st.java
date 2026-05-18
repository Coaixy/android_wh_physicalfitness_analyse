package com.byazt.kh;

import com.byazt.fj.ix;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 2234, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    @DungeonFlag
    private static com.byazt.fj.st ix(ByteBuffer byteBuffer) throws Exception {
        ByteBuffer st = com.byazt.vk.st.st(byteBuffer);
        st.get(new byte[st.remaining()]);
        st.flip();
        st.position(0);
        com.byazt.vk.st.st(st);
        byte[] ix = com.byazt.vk.st.ix(com.byazt.vk.st.st(st));
        try {
            return new com.byazt.fj.st(String.valueOf(((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(ix))).getSubjectDN()), ix);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List<com.byazt.fj.st> st(ix ixVar, com.byazt.sg.ix ixVar2) throws Exception {
        return st(com.byazt.vk.st.st(ixVar, ixVar2, 1896449818).st);
    }

    public static List<com.byazt.fj.st> st(ByteBuffer byteBuffer) {
        try {
            ByteBuffer st = com.byazt.vk.st.st(byteBuffer);
            if (!st.hasRemaining()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (st.hasRemaining()) {
                try {
                    arrayList.add(ix(com.byazt.vk.st.st(st)));
                } catch (Exception unused) {
                    return null;
                }
            }
            return arrayList;
        } catch (Exception unused2) {
            return null;
        }
    }
}
