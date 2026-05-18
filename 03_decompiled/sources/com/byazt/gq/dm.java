package com.byazt.gq;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@com.byazt.od.st(st = {0, 1, 277, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dm {
    public static final dm ax;
    public static final dm dm;
    public static final dm e;
    public static final dm eb;
    public static final dm ek;
    public static final Map<String, dm> f;
    public static final dm ix;
    public static final dm k;
    public static final dm l;
    public static final dm lg;
    public static final dm m;
    public static final dm mi;
    public static final dm re;
    public static final dm sl;
    public static final Comparator<String> st;
    public static final dm t;
    public static final dm v;
    public final String iy;

    static {
        Comparator<String> comparator = new Comparator<String>() { // from class: com.byazt.gq.dm.1
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(String str, String str2) {
                int min = Math.min(str.length(), str2.length());
                for (int i = 4; i < min; i++) {
                    char charAt = str.charAt(i);
                    char charAt2 = str2.charAt(i);
                    if (charAt != charAt2) {
                        return charAt < charAt2 ? -1 : 1;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length != length2) {
                    return length < length2 ? -1 : 1;
                }
                return 0;
            }
        };
        st = comparator;
        f = new TreeMap(comparator);
        ix = st("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        l = st("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        k = st("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        eb = st("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        re = st("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        mi = st("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        dm = st("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        lg = st("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        m = st("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        v = st("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        sl = st("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        t = st("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        ax = st("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        ek = st("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        e = st("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    }

    private dm(String str) {
        str.getClass();
        this.iy = str;
    }

    public static synchronized dm st(String str) {
        dm dmVar;
        synchronized (dm.class) {
            Map<String, dm> map = f;
            dmVar = map.get(str);
            if (dmVar == null) {
                dmVar = new dm(str);
                map.put(str, dmVar);
            }
        }
        return dmVar;
    }

    public String toString() {
        return this.iy;
    }

    public static List<dm> st(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(st(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static dm st(String str, int i) {
        return st(str);
    }

    public String st() {
        return this.iy;
    }
}
