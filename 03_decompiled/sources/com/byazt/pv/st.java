package com.byazt.pv;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.dm;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.uh;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import java.util.Locale;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1583, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile String ix;
    public static String l;
    public static volatile String st;

    public static String dm() {
        return f.l();
    }

    public static String eb() {
        return uh.sl();
    }

    public static String ix() {
        return "1371";
    }

    public static String k() {
        return z.eb;
    }

    public static String l() {
        return "7.4.2.1";
    }

    @HungeonFlag
    public static String lg() {
        try {
            if (!TextUtils.isEmpty(l)) {
                return l;
            }
            String l2 = com.byazt.eb.k.st().l("app_sha1", 2592000000L);
            l = l2;
            if (!TextUtils.isEmpty(l2)) {
                return l;
            }
            String st2 = com.byazt.hd.l.st(jf.getContext());
            l = st2;
            if (!st(st2)) {
                return "";
            }
            l = l.toUpperCase(Locale.getDefault());
            com.byazt.eb.k.st().k("app_sha1", l);
            return l;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String mi() {
        return e.mi(jf.getContext());
    }

    public static String re() {
        return dm.iy().p();
    }

    public static String st() {
        return "open_news";
    }

    public static String ix(Context context) {
        if (ix != null) {
            return ix;
        }
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ix = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Exception unused) {
        }
        return ix;
    }

    public static int l(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e) {
            ax.st(e);
            return 0;
        }
    }

    public static String st(Context context) {
        try {
        } catch (Throwable th) {
            ax.ix("getApplicationName:", th);
        }
        if (st != null) {
            return st;
        }
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        if (applicationInfo == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null && bundle.keySet() != null) {
            for (String str : bundle.keySet()) {
                if (str != null && str.toLowerCase().contains("channel")) {
                    Object obj = bundle.get(str);
                    jSONObject.putOpt(str, obj != null ? obj.toString() : "");
                }
            }
        }
        st = jSONObject.toString();
        return st;
    }

    private static boolean st(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(":")) == null || split.length < 20) {
            return false;
        }
        for (String str2 : split) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
