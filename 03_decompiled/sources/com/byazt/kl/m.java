package com.byazt.kl;

import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1300, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static int eb() {
        JSONObject cz = jf.ix().cz();
        if (cz == null) {
            return 0;
        }
        return cz.optInt("pangle_max_count", 0);
    }

    public static int ix() {
        JSONObject cz = jf.ix().cz();
        if (cz != null && z.k >= 7200) {
            return cz.optInt("live_init_max_count", 0);
        }
        return 0;
    }

    public static boolean k() {
        return ix() > 0;
    }

    public static boolean l() {
        return st() > 0;
    }

    public static boolean re() {
        return eb() > 0;
    }

    public static int st() {
        JSONObject cz = jf.ix().cz();
        if (cz == null) {
            return 0;
        }
        return cz.optInt("live_max_count", 0);
    }

    public static boolean st(String str) {
        if (TextUtils.equals(str, "com.byted.pangle")) {
            return re();
        }
        if (TextUtils.equals(str, "com.byted.live.lite")) {
            return l();
        }
        return false;
    }

    public static int ix(String str) {
        if (TextUtils.equals(str, "com.byted.pangle")) {
            return eb();
        }
        if (TextUtils.equals(str, "com.byted.live.lite")) {
            return st();
        }
        return 0;
    }
}
