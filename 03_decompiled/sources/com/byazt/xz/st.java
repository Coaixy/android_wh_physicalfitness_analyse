package com.byazt.xz;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.yk.l {
    public static final Map<String, com.byazt.yk.l> ix = new ConcurrentHashMap();
    public String st;

    private st(String str) {
        this.st = str;
    }

    public static com.byazt.yk.l st(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_multi_sp";
        }
        Map<String, com.byazt.yk.l> map = ix;
        com.byazt.yk.l lVar = map.get(str);
        if (lVar != null) {
            return lVar;
        }
        st stVar = new st(str);
        map.put(str, stVar);
        return stVar;
    }

    @Override // com.byazt.yk.l
    public void apply() {
    }

    @Override // com.byazt.yk.l
    public void applySync() {
    }

    @Override // com.byazt.yk.l
    public void clear() {
        ix.st(this.st);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean contains(String str) {
        return ix.st(this.st, str);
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
        return ix.ix(this.st);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return ix.st(this.st, str, z);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return ix.st(this.st, str, f);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return ix.st(this.st, str, i);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return ix.st(this.st, str, j);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return ix.ix(this.st, str, str2);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return ix.ix(this.st, str, set);
    }

    @Override // com.byazt.yk.l
    public void put(String str, int i) {
        ix.st(this.st, str, Integer.valueOf(i));
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.byazt.yk.l
    public void remove(String str) {
        ix.ix(this.st, str);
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
        ix.st(this.st, str, Long.valueOf(j));
    }

    @Override // com.byazt.yk.l
    public float get(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.byazt.yk.l
    public void put(String str, float f) {
        ix.st(this.st, str, Float.valueOf(f));
    }

    @Override // com.byazt.yk.l
    public boolean get(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.byazt.yk.l
    public void put(String str, boolean z) {
        ix.st(this.st, str, Boolean.valueOf(z));
    }

    @Override // com.byazt.yk.l
    public String get(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.byazt.yk.l
    public void put(String str, String str2) {
        ix.st(this.st, str, str2);
    }

    @Override // com.byazt.yk.l
    public Set<String> get(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    @Override // com.byazt.yk.l
    public void put(String str, Set<String> set) {
        ix.st(this.st, str, set);
    }
}
