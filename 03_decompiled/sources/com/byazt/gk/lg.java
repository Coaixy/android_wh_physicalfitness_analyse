package com.byazt.gk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public static final String[] re = {"channel", "package", "app_version"};
    public final Context ix;
    public final dm l;
    public final SharedPreferences mi;
    public boolean st;
    public final ArrayList<l> eb = new ArrayList<>(32);
    public int dm = 0;

    @NonNull
    public JSONObject k = new JSONObject();

    public lg(Context context, dm dmVar) {
        this.ix = context;
        this.l = dmVar;
        this.mi = dmVar.eb();
        if (com.byazt.un.st.ix) {
            com.byazt.wax.mi.st(context);
        }
    }

    @NonNull
    private JSONObject ek() {
        return this.k;
    }

    public String ax() {
        return ek().optString("ab_sdk_version", "");
    }

    public String dm() {
        return ek().optString("aid", "");
    }

    public void eb() {
        try {
            new ax(this.ix, this.l).st(this.k);
        } catch (Exception e) {
            com.byazt.hd.ax.l("od", "e:" + e.getMessage(), e);
        }
    }

    public int ix() {
        int optInt = this.st ? ek().optInt("version_code", -1) : -1;
        for (int i = 0; i < 3 && optInt == -1; i++) {
            re();
            optInt = this.st ? ek().optInt("version_code", -1) : -1;
        }
        return optInt;
    }

    public void k() {
        com.byazt.yw.k.eb().dm();
    }

    public String l() {
        String optString = this.st ? ek().optString("app_version", null) : null;
        for (int i = 0; i < 3 && optString == null; i++) {
            re();
            optString = this.st ? ek().optString("app_version", null) : null;
        }
        return optString;
    }

    public String lg() {
        return ek().optString("install_id", "");
    }

    public String m() {
        return ek().optString("ssid", "");
    }

    public String mi() {
        return ek().optString("device_id", "");
    }

    public boolean re() {
        synchronized (this.eb) {
            try {
                if (this.eb.size() == 0) {
                    this.eb.add(new k(this.ix, this.l));
                    this.eb.add(new re(this.ix));
                    this.eb.add(new mi(this.ix, this.l));
                    this.eb.add(new m(this.ix));
                    this.eb.add(new v(this.ix));
                    this.eb.add(new sl(this.ix, this.l));
                    this.eb.add(new t(this.ix));
                    this.eb.add(new ek(this.ix, this.l));
                    this.eb.add(new e(this.ix, this.l));
                    this.eb.add(new iy());
                    this.eb.add(new f(this.l));
                    this.eb.add(new q(this.ix));
                    this.eb.add(new g(this.ix));
                    this.eb.add(new jf(this.ix, this.l));
                    this.eb.add(new st(this.ix, this.l));
                    this.eb.add(new ax(this.ix, this.l));
                    this.eb.add(new eb(this.ix, this.l));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        JSONObject ek = ek();
        JSONObject jSONObject = new JSONObject();
        com.byazt.oeb.t.ix(jSONObject, ek);
        Iterator<l> it = this.eb.iterator();
        int i = 0;
        int i2 = 0;
        boolean z = true;
        while (it.hasNext()) {
            l next = it.next();
            if (!next.st || next.l || st(next)) {
                try {
                    next.st = next.st(jSONObject);
                } catch (SecurityException e) {
                    if (!next.ix) {
                        i++;
                        com.byazt.oeb.m.ix("loadHeader, " + this.dm, e);
                        if (!next.st && this.dm > 10) {
                            next.st = true;
                        }
                    }
                } catch (JSONException e2) {
                    com.byazt.oeb.m.ix(e2);
                }
                if (!next.st && !next.ix) {
                    i2++;
                }
            }
            z &= next.st || next.ix;
        }
        if (z) {
            int length = re.length;
            for (int i3 = 0; i3 < length; i3++) {
                z &= !TextUtils.isEmpty(jSONObject.optString(r7[i3]));
            }
            String optString = jSONObject.optString("user_unique_id", null);
            if (!TextUtils.isEmpty(optString)) {
                try {
                    jSONObject.put("user_unique_id", optString);
                } catch (JSONException unused) {
                }
            }
        }
        this.k = jSONObject;
        this.st = z;
        if (com.byazt.oeb.m.ix) {
            com.byazt.oeb.m.st("loadHeader, " + this.st + ", " + this.dm + ", " + this.k.toString(), null);
        } else {
            com.byazt.oeb.m.k("loadHeader, " + this.st + ", " + this.dm, null);
        }
        if (i > 0 && i == i2) {
            this.dm++;
            if (sl() != 0) {
                this.dm += 10;
            }
        }
        if (this.st) {
            com.byazt.un.st.sl().st(mi(), lg(), m());
        }
        return this.st;
    }

    public int sl() {
        String optString = ek().optString("device_id", "");
        ek().optString("install_id", "");
        if (ix(optString)) {
            return this.mi.getInt("version_code", 0) == ek().optInt("version_code", -1) ? 1 : 2;
        }
        return 0;
    }

    @Nullable
    public JSONObject st() {
        if (this.st) {
            return ek();
        }
        return null;
    }

    public long t() {
        return ek().optLong("register_time", 0L);
    }

    public String v() {
        return ek().optString("user_unique_id", "");
    }

    @Nullable
    public <T> T st(String str, T t) {
        Object obj;
        JSONObject ek = ek();
        if (ek == null || (obj = ek.opt(str)) == null) {
            obj = null;
        }
        return obj == null ? t : (T) obj;
    }

    private synchronized void ix(JSONObject jSONObject) {
        if (jSONObject == null) {
            com.byazt.oeb.m.ix("null abconfig", null);
            return;
        }
        String optString = ek().optString("ab_version");
        if (!TextUtils.isEmpty(optString)) {
            String[] split = optString.split(",");
            Set<String> hashSet = new HashSet<>();
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            Iterator<String> keys = jSONObject.keys();
            HashSet hashSet2 = new HashSet();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next instanceof String) {
                    String str2 = next;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            hashSet2.add(jSONObject.getJSONObject(str2).optString(OapsKey.KEY_VERID));
                        } catch (JSONException e) {
                            com.byazt.oeb.m.ix(e);
                        }
                    }
                }
            }
            hashSet.retainAll(hashSet2);
            ix("ab_version", st(hashSet));
        }
    }

    private boolean st(l lVar) {
        boolean z = !this.l.f() && lVar.k;
        if (com.byazt.oeb.m.ix) {
            com.byazt.oeb.m.st("needSyncFromSub " + lVar + PPSLabelView.Code + z, null);
        }
        return z;
    }

    public void st(JSONObject jSONObject) {
        this.l.l(jSONObject);
        ix(jSONObject);
    }

    private String st(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public void st(HashMap<String, Object> hashMap) {
        JSONObject jSONObject = null;
        if (hashMap != null && !hashMap.isEmpty()) {
            try {
                jSONObject = ek().optJSONObject("custom");
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                com.byazt.oeb.m.ix(e);
            }
        }
        if (ix("custom", jSONObject)) {
            this.l.ix(jSONObject);
        }
    }

    public static void st(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private boolean ix(String str, Object obj) {
        boolean z;
        Object opt = ek().opt(str);
        if ((obj == null || obj.equals(opt)) && (obj != null || opt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.k;
                    JSONObject jSONObject2 = new JSONObject();
                    com.byazt.oeb.t.ix(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.k = jSONObject2;
                } catch (JSONException e) {
                    com.byazt.oeb.m.ix(e);
                }
            }
            z = true;
        }
        com.byazt.oeb.m.st("updateHeader, " + str + ", " + opt + ", " + obj, null);
        return z;
    }

    public static boolean st(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'f') && ((charAt < 'A' || charAt > 'F') && charAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    public boolean st(JSONObject jSONObject, String str, String str2, String str3) {
        boolean ix;
        SharedPreferences.Editor edit;
        String optString;
        boolean z;
        String optString2;
        String optString3;
        boolean z2;
        if (com.byazt.oeb.m.ix) {
            com.byazt.oeb.m.st("saveRegisterInfo, " + str + ", " + str2 + ", " + str3 + ", " + jSONObject, null);
        }
        boolean ix2 = ix(str);
        boolean ix3 = ix(str2);
        try {
            ix = ix(str3);
            int i = this.mi.getInt("version_code", 0);
            int optInt = ek().optInt("version_code", 0);
            edit = this.mi.edit();
            if (i != optInt) {
                edit.putInt("version_code", optInt);
            }
            if (ix2) {
                long currentTimeMillis = System.currentTimeMillis();
                edit.putLong("register_time", currentTimeMillis);
                ix("register_time", Long.valueOf(currentTimeMillis));
            } else if (!ix2) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", jSONObject);
                com.byazt.un.st.st("tt_fetch_did_error", jSONObject2);
            }
            optString = ek().optString("device_id", "");
            if (ix2 && ix("device_id", str)) {
                edit.putString("device_id", str);
                z = true;
            } else {
                z = false;
            }
            optString2 = ek().optString("install_id", "");
            if (ix3 && ix("install_id", str2)) {
                edit.putString("install_id", str2);
                z = true;
            }
            optString3 = ek().optString("ssid", "");
        } catch (JSONException e) {
            com.byazt.oeb.m.ix(e);
        }
        if (ix && ix("ssid", str3)) {
            edit.putString("ssid", str3);
            z2 = true;
            com.byazt.un.st.sl().st(z2, optString, str, optString2, str2, optString3, str3);
            edit.apply();
            return ix2 && ix3;
        }
        z2 = z;
        com.byazt.un.st.sl().st(z2, optString, str, optString2, str2, optString3, str3);
        edit.apply();
        if (ix2) {
            return false;
        }
    }

    public static boolean ix(String str) {
        if (!TextUtils.isEmpty(str) && !"unknown".equalsIgnoreCase(str) && !"Null".equalsIgnoreCase(str)) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) != '0') {
                    return true;
                }
            }
        }
        return false;
    }
}
