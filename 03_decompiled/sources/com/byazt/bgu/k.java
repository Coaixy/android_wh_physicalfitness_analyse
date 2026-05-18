package com.byazt.bgu;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.yyx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.updater.installsdk.api.DIResultCode;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.LinkedList;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static volatile k st;
    public final LinkedList<st> ix = new LinkedList<>();
    public static final String[] l = {"com", "android", "ss"};
    public static final int[] k = {DIResultCode.UNSUPPORTED_ACTION, DIResultCode.AGREEMENT_NOT_AGREED, 3103, 3201, 3202, 3203};

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public final long eb;
        public final int ix;
        public final String k;
        public final String l;
        public final String st;

        private st(String str, int i, String str2, String str3, long j) {
            this.st = str;
            this.ix = i;
            this.l = str2 != null ? str2.toLowerCase() : null;
            this.k = str3 != null ? str3.toLowerCase() : null;
            this.eb = j;
        }
    }

    private k() {
    }

    private st l(String str) {
        try {
            PackageManager packageManager = sl.getContext().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return new st(str, packageInfo.versionCode, packageInfo.versionName, (String) packageManager.getApplicationLabel(packageInfo.applicationInfo), System.currentTimeMillis());
            }
            return null;
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void ix(String str) {
        ix();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.ix) {
            try {
                Iterator<st> it = this.ix.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().st)) {
                        it.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(String str) {
        st l2;
        ix();
        if (TextUtils.isEmpty(str) || (l2 = l(str)) == null) {
            return;
        }
        synchronized (this.ix) {
            this.ix.add(l2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        r7[1] = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Pair<com.byazt.bgu.k.st, java.lang.Integer> ix(com.byazt.js.ix r18) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgu.k.ix(com.byazt.js.ix):android.util.Pair");
    }

    public st st(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return null;
        }
        ix();
        synchronized (this.ix) {
            try {
                Iterator<st> it = this.ix.iterator();
                while (it.hasNext()) {
                    st next = it.next();
                    if (next.eb > ixVar.z()) {
                        return next;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean st(String str, String str2) {
        String[] split;
        String[] split2;
        boolean z;
        try {
            split = str.split("\\.");
            split2 = str2.split("\\.");
        } catch (Throwable th) {
            ax.st(th);
        }
        if (split.length != 0 && split2.length != 0) {
            int i = 0;
            int i2 = 0;
            for (String str3 : split) {
                String[] strArr = l;
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    String str4 = strArr[i3];
                    if (str4.equals(str3)) {
                        if (i < split2.length && str4.equals(split2[i])) {
                            i++;
                        }
                        z = true;
                    } else {
                        i3++;
                    }
                }
                if (!z) {
                    int i4 = i2;
                    int i5 = i;
                    while (i < split2.length) {
                        if (str3.equals(split2[i])) {
                            if (i == i5) {
                                i5++;
                            }
                            i4++;
                            if (i4 >= 2) {
                                return true;
                            }
                        }
                        i++;
                    }
                    i = i5;
                    i2 = i4;
                }
            }
            return false;
        }
        return false;
    }

    private void ix() {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.ix) {
            try {
                Iterator<st> it = this.ix.iterator();
                while (it.hasNext() && currentTimeMillis - it.next().eb > 1800000) {
                    it.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
