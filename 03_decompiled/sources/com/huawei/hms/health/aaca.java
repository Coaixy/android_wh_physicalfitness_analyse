package com.huawei.hms.health;

import android.content.Context;
import com.yfanads.android.custom.view.NewCustomStyleDialog;
import com.yfanads.android.utils.YFAdsConst;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class aaca {
    private static int aab = -1;
    private static final aaba[] aaba;
    private static final List<Integer> aabb = Arrays.asList(0, 1, 2);

    public static final class aaba {
        private int aab;
        private String aaba;
        private boolean aabb;
        private String aabc;
        private String aabd;

        public /* synthetic */ aaba(int i, String str, boolean z, String str2, String str3, aab aabVar) {
            this.aab = i;
            this.aaba = str;
            this.aabb = z;
            this.aabc = str2;
            this.aabd = str3;
        }
    }

    static {
        String str = null;
        aab aabVar = null;
        boolean z = false;
        aab aabVar2 = null;
        boolean z2 = true;
        aaba = new aaba[]{new aaba(0, "handset", false, "default", null, null), new aaba(1, "pad", z, NewCustomStyleDialog.TYPE_ID, str, aabVar), new aaba(2, "watch", z2, "watch", "watch", aabVar2), new aaba(3, "kidwatch", z, "kidwatch", str, aabVar), new aaba(4, "tv", z2, "tv", "television", aabVar2), new aaba(5, "mobiletv", z, "mobiletv", str, aabVar), new aaba(6, "glass", false, null, null, aabVar2), new aaba(7, "earphone", z, null, str, aabVar), new aaba(8, YFAdsConst.CAR, false, YFAdsConst.CAR, "automotive", null)};
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
    
        if (r7 != 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0126, code lost:
    
        if (r9 != 0) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int aab(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.health.aaca.aab(android.content.Context):int");
    }

    public static boolean aaba(Context context) {
        int aab2 = aab(context);
        return aabb.contains(Integer.valueOf(aab2)) || aab2 == -1;
    }

    public static int aabb(Context context) {
        return aab(context);
    }
}
