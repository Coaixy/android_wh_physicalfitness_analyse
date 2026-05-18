package com.byazt.wax;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.wax.c;
import com.byazt.wax.iy;
import com.byazt.wax.p;
import com.huawei.openalliance.ad.constant.ai;

@com.byazt.od.st(st = {0, 1, 201, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class lg implements iy {
    public static final ix<Boolean> ix = new ix<Boolean>() { // from class: com.byazt.wax.lg.1
        @Override // com.byazt.wax.ix
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Boolean st(Object... objArr) {
            return Boolean.valueOf(dm.st((Context) objArr[0]));
        }
    };
    public String st;

    @com.byazt.od.st(st = {0, 1, 201, ai.s})
    public static class st extends iy.st {
        public long st = 0;
    }

    private boolean eb(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.st = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.st = "com.huawei.hwid.tv";
            } else {
                this.st = "com.huawei.hms";
                if (packageManager.getPackageInfo("com.huawei.hms", 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    @Nullable
    private Pair<String, Boolean> re(Context context) {
        if (TextUtils.isEmpty(this.st)) {
            return null;
        }
        return (Pair) new c(context, new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(this.st), new c.ix<p, Pair<String, Boolean>>() { // from class: com.byazt.wax.lg.2
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public p ix(IBinder iBinder) {
                return p.st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public Pair<String, Boolean> st(p pVar) throws Exception {
                if (pVar == null) {
                    return null;
                }
                return new Pair<>(pVar.st(), Boolean.valueOf(pVar.ix()));
            }
        }).st();
    }

    public static boolean st(Context context) {
        if (context == null) {
            return false;
        }
        return ix.ix(context).booleanValue();
    }

    @Override // com.byazt.wax.iy
    public boolean ix(Context context) {
        return eb(context);
    }

    @Override // com.byazt.wax.iy
    @Nullable
    @WorkerThread
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public st l(Context context) {
        st stVar = new st();
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            String string2 = Settings.Global.getString(context.getContentResolver(), "pps_track_limit");
            if (!TextUtils.isEmpty(string)) {
                stVar.ix = string;
                stVar.l = Boolean.parseBoolean(string2);
                stVar.st = 202003021704L;
                return stVar;
            }
        } catch (Throwable th) {
            com.byazt.oeb.m.st(th);
        }
        Pair<String, Boolean> re = re(context);
        if (re != null) {
            stVar.ix = (String) re.first;
            stVar.l = ((Boolean) re.second).booleanValue();
            stVar.st = st(context, this.st);
        }
        return stVar;
    }

    private static int st(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            com.byazt.oeb.m.st(e);
            return 0;
        }
    }
}
