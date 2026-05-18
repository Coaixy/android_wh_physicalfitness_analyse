package com.byazt.nf;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 788, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static String eb = null;
    public static volatile com.byazt.us.st ix = null;
    public static String k = null;
    public static volatile com.byazt.us.st l = null;
    public static int re = 1;
    public static String st;

    private static com.byazt.us.st dm() {
        if (l == null) {
            synchronized (m.class) {
                try {
                    if (l == null) {
                        com.byazt.us.st createVideoCacheDir = com.byazt.hi.ix.st().createVideoCacheDir();
                        l = createVideoCacheDir;
                        createVideoCacheDir.setRootDir(lg());
                        l.clearCache();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public static String eb() {
        if (k == null) {
            k = st("splash_image");
        }
        return k;
    }

    private static String ix(int i) {
        File st2;
        Context context = jf.getContext();
        if (i == 1) {
            ax.st("CacheDirConstants", "使用内部存储");
            st2 = com.byazt.hd.mi.ix(context, com.byazt.zq.ix.l(), "tt_ad");
        } else {
            ax.st("CacheDirConstants", "使用外部存储");
            st2 = com.byazt.hd.mi.st(context, com.byazt.zq.ix.l(), "tt_ad");
        }
        if (st2.isFile()) {
            st2.delete();
        }
        if (!st2.exists()) {
            st2.mkdirs();
        }
        return st2.getAbsolutePath();
    }

    public static int k() {
        return re;
    }

    public static long[] l() {
        return new long[]{10485760, 20971520, 31457280, 20971520, 10485760, 20971520, 31457280, 20971520};
    }

    private static String lg() {
        if (!TextUtils.isEmpty(st)) {
            return st;
        }
        int jr = jf.ix().jr();
        re = jr;
        String ix2 = ix(jr);
        st = ix2;
        return ix2;
    }

    private static com.byazt.us.st mi() {
        if (ix == null) {
            synchronized (m.class) {
                try {
                    if (ix == null) {
                        com.byazt.d.st stVar = new com.byazt.d.st();
                        ix = stVar;
                        stVar.setRootDir(lg());
                        ix.clearCache();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public static String re() {
        if (eb == null) {
            eb = st("image");
        }
        return eb;
    }

    public static com.byazt.us.st st(int i) {
        return i == 1 ? dm() : mi();
    }

    public static String st() {
        return lg() + File.separator + "video_brand";
    }

    public static String st(String str) {
        return lg() + File.separator + str;
    }

    public static String[] ix() {
        String ix2 = ix(1);
        com.byazt.us.st createVideoCacheDir = com.byazt.hi.ix.st().createVideoCacheDir();
        createVideoCacheDir.setRootDir(ix2);
        String ix3 = ix(0);
        com.byazt.us.st createVideoCacheDir2 = com.byazt.hi.ix.st().createVideoCacheDir();
        createVideoCacheDir2.setRootDir(ix3);
        return new String[]{createVideoCacheDir.getBrandCacheDir(), createVideoCacheDir.getSplashCacheDir(), createVideoCacheDir.getRewardFullCacheDir(), createVideoCacheDir.getOtherCacheDir(), createVideoCacheDir2.getBrandCacheDir(), createVideoCacheDir2.getSplashCacheDir(), createVideoCacheDir2.getRewardFullCacheDir(), createVideoCacheDir2.getOtherCacheDir()};
    }
}
