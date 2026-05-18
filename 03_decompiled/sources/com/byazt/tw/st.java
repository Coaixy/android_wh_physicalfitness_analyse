package com.byazt.tw;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.yk.l;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.keva.KevaMonitor;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 1216, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements l {
    public Keva st;
    public static final Map<String, l> ix = new HashMap();
    public static volatile boolean l = false;
    public static volatile boolean k = true;

    private st(String str, boolean z, int i) {
        if (i != 1) {
            ix(str, z);
        } else {
            st(str, z);
        }
    }

    private void ix(String str, boolean z) {
        if (z) {
            this.st = Keva.getRepoSync(str, 1);
        } else {
            this.st = Keva.getRepoSync(str, 0);
        }
    }

    public static l st(Context context, String str, boolean z, int i) {
        if (!k) {
            return null;
        }
        try {
            if (!l) {
                l = st(context);
            }
            if (TextUtils.isEmpty(str)) {
                str = "tt_ad_sdk_keva";
            }
            if (!k) {
                return null;
            }
            Map<String, l> map = ix;
            l lVar = map.get(str);
            if (lVar == null) {
                lVar = new st(str, z, i);
                if (k) {
                    map.put(str, lVar);
                }
            }
            if (k) {
                return lVar;
            }
            return null;
        } catch (Throwable unused) {
            k = false;
            return null;
        }
    }

    @Override // com.byazt.yk.l
    public void apply() {
    }

    @Override // com.byazt.yk.l
    public void applySync() {
    }

    @Override // com.byazt.yk.l
    public void clear() {
        this.st.clear();
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.st.contains(str);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return null;
    }

    @Override // com.byazt.yk.l
    public int get(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.st.getAll();
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.st.getBoolean(str, z);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.st.getFloat(str, f);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.st.getInt(str, i);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.st.getLong(str, j);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.st.getString(str, str2);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.st.getStringSet(str, set);
    }

    @Override // com.byazt.yk.l
    public void put(String str, int i) {
        this.st.storeInt(str, i);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.byazt.yk.l
    public void remove(String str) {
        this.st.erase(str);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.byazt.yk.l
    public long get(String str, long j) {
        return getLong(str, j);
    }

    @Override // com.byazt.yk.l
    public void put(String str, long j) {
        this.st.storeLong(str, j);
    }

    @Override // com.byazt.yk.l
    public float get(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.byazt.yk.l
    public void put(String str, float f) {
        this.st.storeFloat(str, f);
    }

    @Override // com.byazt.yk.l
    public boolean get(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.byazt.yk.l
    public void put(String str, boolean z) {
        this.st.storeBoolean(str, z);
    }

    @Override // com.byazt.yk.l
    public String get(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.byazt.yk.l
    public void put(String str, String str2) {
        this.st.storeString(str, str2);
    }

    @Override // com.byazt.yk.l
    public Set<String> get(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    @Override // com.byazt.yk.l
    public void put(String str, Set<String> set) {
        this.st.getStringSet(str, set);
    }

    private static boolean st(Context context) {
        if (context == null) {
            return false;
        }
        KevaBuilder kevaBuilder = KevaBuilder.getInstance();
        kevaBuilder.setMonitor(new KevaMonitor() { // from class: com.byazt.tw.st.1
        });
        kevaBuilder.setContext(context);
        return true;
    }

    private void st(String str, boolean z) {
        if (z) {
            this.st = Keva.getRepo(str, 1);
        } else {
            this.st = Keva.getRepo(str, 0);
        }
    }
}
