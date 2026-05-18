package com.byazt.gv;

import android.content.SharedPreferences;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 729, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements com.byazt.yk.l {
    public SharedPreferences st;

    public k(SharedPreferences sharedPreferences) {
        this.st = sharedPreferences;
    }

    @Override // com.byazt.yk.l
    public void apply() {
    }

    @Override // com.byazt.yk.l
    public void applySync() {
    }

    @Override // com.byazt.yk.l
    public void clear() {
        try {
            this.st.edit().clear().apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.st.contains(str);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.st.edit();
    }

    @Override // com.byazt.yk.l
    public int get(String str, int i) {
        try {
            return this.st.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        try {
            return this.st.getAll();
        } catch (Exception unused) {
            return Collections.emptyMap();
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        try {
            return this.st.getBoolean(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        try {
            return this.st.getFloat(str, f);
        } catch (Exception unused) {
            return f;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public int getInt(String str, int i) {
        try {
            return this.st.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public long getLong(String str, long j) {
        try {
            return this.st.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            return this.st.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        try {
            return this.st.getStringSet(str, set);
        } catch (Exception unused) {
            return set;
        }
    }

    @Override // com.byazt.yk.l
    public void put(String str, int i) {
        try {
            this.st.edit().putInt(str, i).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.st.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.byazt.yk.l
    public void remove(String str) {
        try {
            this.st.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.st.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.byazt.yk.l
    public long get(String str, long j) {
        try {
            return this.st.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    @Override // com.byazt.yk.l
    public void put(String str, long j) {
        try {
            this.st.edit().putLong(str, j).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l
    public float get(String str, float f) {
        try {
            return this.st.getFloat(str, f);
        } catch (Exception unused) {
            return f;
        }
    }

    @Override // com.byazt.yk.l
    public void put(String str, float f) {
        try {
            this.st.edit().putFloat(str, f).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l
    public boolean get(String str, boolean z) {
        try {
            return this.st.getBoolean(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // com.byazt.yk.l
    public void put(String str, boolean z) {
        try {
            this.st.edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l
    public String get(String str, String str2) {
        try {
            return this.st.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    @Override // com.byazt.yk.l
    public void put(String str, String str2) {
        try {
            this.st.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.yk.l
    public Set<String> get(String str, Set<String> set) {
        try {
            return this.st.getStringSet(str, set);
        } catch (Exception unused) {
            return set;
        }
    }

    @Override // com.byazt.yk.l
    public void put(String str, Set<String> set) {
        try {
            this.st.edit().putStringSet(str, set).apply();
        } catch (Throwable unused) {
        }
    }
}
