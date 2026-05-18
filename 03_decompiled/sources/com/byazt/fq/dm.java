package com.byazt.fq;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.tmb.ds;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.us.ek;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 268, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public static boolean ix(com.byazt.tmb.st stVar) {
        return (stVar == null || stVar.ix() == null || stVar.ix().isEmpty() || stVar.ix().get(0) == null) ? false : true;
    }

    public static int l(com.byazt.tmb.st stVar) {
        if (stVar != null) {
            return stVar.st();
        }
        return 0;
    }

    public static void st(long j, boolean z, boolean z2, zw zwVar, long j2, String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        String str2 = z ? z2 ? "load_video_success" : "load_video_error" : z2 ? "download_video_image_success" : "download_video_image_fail";
        if (z) {
            Map<String, Object> st = uh.st(z2, zwVar, elapsedRealtime, j2, str);
            st.put("splash_show_type", 1);
            com.byazt.zc.k.eb(zwVar, "splash_ad", str2, st);
        } else {
            Map<String, Object> ix = uh.ix(z2, zwVar, elapsedRealtime, j2, str);
            ix.put("splash_show_type", 2);
            com.byazt.zc.k.k(zwVar, "splash_ad", str2, ix);
        }
    }

    public static boolean ix(zw zwVar) {
        if (zwVar == null || zwVar.wg() == 1 || ez.ek(zwVar) == null || TextUtils.isEmpty(ez.st(zwVar))) {
            return true;
        }
        zwVar.lg(true);
        return false;
    }

    public static void st(com.byazt.tmb.st stVar) {
        com.byazt.o.re st;
        if (ix(stVar)) {
            zw zwVar = stVar.ix().get(0);
            int sl = uh.sl(zwVar);
            com.byazt.o.k ek = ez.ek(zwVar);
            if (ek != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                String video_url = ek.getVideo_url();
                if (TextUtils.isEmpty(video_url)) {
                    st(elapsedRealtime, true, false, zwVar, -1L, "preLoadVideo videoUrl is null");
                    return;
                }
                if (TextUtils.isEmpty(ek.getFileHash())) {
                    com.byazt.hd.re.ix(video_url);
                }
                if (zwVar.zg()) {
                    st = ez.st(2, zwVar);
                } else {
                    st = ez.st(3, zwVar);
                }
                st.putExtra("material_meta", zwVar);
                if (!jf.ix().mi(String.valueOf(sl)) || e.k(jf.getContext())) {
                    ek.setRewardVideoCachedType(0);
                    com.byazt.x.st.st();
                    com.byazt.hi.l.st(st, new com.byazt.rz.st() { // from class: com.byazt.fq.dm.1
                        @Override // com.byazt.us.sl.st
                        public void onVideoPreloadFail(ek ekVar, int i, String str) {
                        }

                        @Override // com.byazt.us.sl.st
                        public void onVideoPreloadSuccess(ek ekVar, int i) {
                        }
                    });
                }
            }
        }
    }

    public static int st(ds dsVar) {
        if (dsVar == null) {
            return 0;
        }
        int l = l(dsVar.ix());
        return l <= 0 ? st(dsVar.st()) : l;
    }

    public static int st(zw zwVar) {
        if (zwVar != null) {
            return uh.sl(zwVar);
        }
        return 0;
    }
}
