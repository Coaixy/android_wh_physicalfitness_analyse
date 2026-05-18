package com.byazt.by;

import com.byazt.ad.ix;
import com.byazt.zx.k;

@com.byazt.od.st(st = {0, 1, 420, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements ix {
    public static volatile st st;

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.ad.ix
    public String ix() {
        return "ugen_render";
    }

    @Override // com.byazt.ad.ix
    public String st(String str) {
        int i = k.st(ix()).get(str, 0);
        if (i == 0 && (str.equals("h5_render_success") || str.equals("h5_render_fail") || str.equals("native_render_success") || str.equals("native_render_fail"))) {
            return "0";
        }
        return String.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0104 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000d, B:6:0x001f, B:9:0x00de, B:11:0x00e6, B:13:0x01a1, B:17:0x00ee, B:19:0x0104, B:20:0x0108, B:22:0x010e, B:44:0x011a, B:25:0x011e, B:27:0x0137, B:30:0x013d, B:41:0x0148, B:33:0x0156, B:36:0x015e, B:47:0x016c, B:49:0x0174, B:50:0x018f, B:51:0x0182, B:52:0x002b, B:54:0x0041, B:55:0x0045, B:57:0x004b, B:79:0x0057, B:60:0x005b, B:62:0x0074, B:65:0x007a, B:76:0x0085, B:68:0x0093, B:71:0x009b, B:82:0x00a9, B:84:0x00b1, B:85:0x00cc, B:86:0x00bf), top: B:3:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0174 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000d, B:6:0x001f, B:9:0x00de, B:11:0x00e6, B:13:0x01a1, B:17:0x00ee, B:19:0x0104, B:20:0x0108, B:22:0x010e, B:44:0x011a, B:25:0x011e, B:27:0x0137, B:30:0x013d, B:41:0x0148, B:33:0x0156, B:36:0x015e, B:47:0x016c, B:49:0x0174, B:50:0x018f, B:51:0x0182, B:52:0x002b, B:54:0x0041, B:55:0x0045, B:57:0x004b, B:79:0x0057, B:60:0x005b, B:62:0x0074, B:65:0x007a, B:76:0x0085, B:68:0x0093, B:71:0x009b, B:82:0x00a9, B:84:0x00b1, B:85:0x00cc, B:86:0x00bf), top: B:3:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0182 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000d, B:6:0x001f, B:9:0x00de, B:11:0x00e6, B:13:0x01a1, B:17:0x00ee, B:19:0x0104, B:20:0x0108, B:22:0x010e, B:44:0x011a, B:25:0x011e, B:27:0x0137, B:30:0x013d, B:41:0x0148, B:33:0x0156, B:36:0x015e, B:47:0x016c, B:49:0x0174, B:50:0x018f, B:51:0x0182, B:52:0x002b, B:54:0x0041, B:55:0x0045, B:57:0x004b, B:79:0x0057, B:60:0x005b, B:62:0x0074, B:65:0x007a, B:76:0x0085, B:68:0x0093, B:71:0x009b, B:82:0x00a9, B:84:0x00b1, B:85:0x00cc, B:86:0x00bf), top: B:3:0x000d }] */
    @Override // com.byazt.ad.ix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.by.st.st(java.lang.String, java.lang.String):void");
    }
}
