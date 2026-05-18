package com.byazt.vy;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 778, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    private static void callback(com.byazt.kf.ix ixVar, ITTHttpCallback iTTHttpCallback) {
        if (ixVar != null && ixVar.lg()) {
            if (iTTHttpCallback != null) {
                iTTHttpCallback.onResponse(ixVar.eb());
            }
        } else {
            boolean z = !TextUtils.isEmpty((ixVar == null || ixVar.l() == null) ? null : ixVar.l());
            if (iTTHttpCallback != null) {
                iTTHttpCallback.onError(new Exception(z ? ixVar.l() : ixVar != null ? String.valueOf(ixVar.ix()) : ""));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.byazt.rf.l] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.byazt.rf.k] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.byazt.rf.eb] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void execute(int i, String str, Map<String, Object> map, ITTHttpCallback iTTHttpCallback) {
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
            callback(l.st(), iTTHttpCallback);
        }
    }

    public static void postBody(String str, byte[] bArr, String str2, int i, ITTHttpCallback iTTHttpCallback) {
        if (bArr == null) {
            if (iTTHttpCallback != null) {
                iTTHttpCallback.onError(new Exception("request data is null"));
            }
        } else {
            com.byazt.rf.eb ix = com.byazt.xn.eb.st().ix().ix();
            ix.st(str);
            ix.st(str2, bArr);
            callback(ix.st(), iTTHttpCallback);
        }
    }
}
