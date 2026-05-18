package com.byazt.xn;

import android.os.SystemClock;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.iy;
import com.byazt.lx.lg;
import com.heytap.mcssdk.constant.a;
import com.huawei.hms.utils.FileUtil;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 937, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile String ix = "0";
    public static volatile long st;

    @com.byazt.od.st(st = {0, 1, 937, 230})
    /* renamed from: com.byazt.xn.st$st, reason: collision with other inner class name */
    public static class C0312st implements lg {
        @Override // com.byazt.lx.lg
        public e st(lg.st stVar) throws IOException {
            iy re;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ax st = stVar.st();
            e st2 = stVar.st(st);
            if (!"GET".equalsIgnoreCase(st.l()) || (re = st2.re()) == null) {
                return st2;
            }
            long st3 = re.st();
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            if (elapsedRealtime2 > 0 && st3 > FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                String unused = st.ix = String.format("%.2f", Double.valueOf(((st3 / 1024.0d) / elapsedRealtime2) * 1000.0d));
                long unused2 = st.st = System.currentTimeMillis();
                String unused3 = st.ix;
            }
            return st2;
        }
    }

    public static String st() {
        if (System.currentTimeMillis() - st < a.n) {
            return ix;
        }
        return "0";
    }
}
