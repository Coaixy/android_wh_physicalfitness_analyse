package com.byazt.tn;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 290, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.byazt.rf.l] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.byazt.rf.k] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.byazt.rf.eb] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void st(int i, String str, Map<String, Object> map, eb ebVar) {
        ?? l;
        if (i == 0) {
            l = com.byazt.xn.eb.st().ix().l();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    l.st(entry.getKey(), entry.getValue().toString());
                }
            }
        } else if (i != 1) {
            l = 0;
        } else {
            l = com.byazt.xn.eb.st().ix().ix();
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                hashMap.put(entry2.getKey(), entry2.getValue().toString());
            }
            l.st(hashMap);
        }
        if (l != 0) {
            l.st(str);
            st(l.st(), ebVar);
        }
    }

    public static void st(String str, byte[] bArr, String str2, int i, eb ebVar) {
        if (bArr == null) {
            if (ebVar != null) {
                ebVar.st(new Exception("request data is null"));
            }
        } else {
            com.byazt.rf.eb ix = com.byazt.xn.eb.st().ix().ix();
            ix.st(str);
            ix.st(str2, bArr);
            st(ix.st(), ebVar);
        }
    }

    private static void st(com.byazt.kf.ix ixVar, eb ebVar) {
        String valueOf;
        if (ixVar != null && ixVar.lg()) {
            if (ebVar != null) {
                ebVar.st(ixVar.eb());
                return;
            }
            return;
        }
        boolean z = !TextUtils.isEmpty((ixVar == null || ixVar.l() == null) ? null : ixVar.l());
        if (ebVar != null) {
            if (z) {
                valueOf = ixVar.l();
            } else {
                valueOf = ixVar != null ? String.valueOf(ixVar.ix()) : "";
            }
            ebVar.st(new Exception(valueOf));
        }
    }
}
