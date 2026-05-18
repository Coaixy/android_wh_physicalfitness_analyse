package com.byazt.j;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 172, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public com.byazt.ku.eb ix;
    public Map<String, Object> l;
    public Context st;

    public st(@NonNull Context context, @NonNull com.byazt.ku.eb ebVar) {
        this.st = context;
        this.ix = ebVar;
    }

    public String eb() {
        return this.ix.ix();
    }

    @Nullable
    public Map<String, Object> ix() {
        if (this.l == null) {
            this.l = this.ix.mi();
        }
        return this.l;
    }

    public String k() {
        return com.byazt.xe.st.k(this.st);
    }

    @NonNull
    public com.byazt.ku.eb l() {
        return this.ix;
    }

    @Nullable
    public Map<String, Object> st() {
        Map<String, Object> st = this.ix.st();
        if (st == null) {
            st = new HashMap<>(4);
        }
        if (st(st)) {
            try {
                PackageInfo packageInfo = this.st.getPackageManager().getPackageInfo(this.st.getPackageName(), 128);
                st.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, packageInfo.versionName);
                st.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (st.get("update_version_code") == null) {
                    Bundle bundle = packageInfo.applicationInfo.metaData;
                    Object obj = bundle != null ? bundle.get("UPDATE_VERSION_CODE") : null;
                    if (obj == null) {
                        obj = st.get("version_code");
                    }
                    st.put("update_version_code", obj);
                }
            } catch (Throwable unused) {
                st.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, com.byazt.xe.st.eb(this.st));
                st.put("version_code", Integer.valueOf(com.byazt.xe.st.re(this.st)));
                if (st.get("update_version_code") == null) {
                    st.put("update_version_code", st.get("version_code"));
                }
            }
        }
        return st;
    }

    public static boolean st(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return true;
        }
        return ((map.containsKey("app_version") || map.containsKey(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) && map.containsKey("version_code") && map.containsKey("update_version_code")) ? false : true;
    }
}
