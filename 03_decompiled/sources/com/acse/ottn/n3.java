package com.acse.ottn;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.acse.ottn.util.HelpShopAppUtil;
import com.opos.acs.st.STManager;
import com.tencent.mmkv.MMKV;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class n3 {
    public static n3 b;

    /* renamed from: a, reason: collision with root package name */
    public MMKV f2075a;

    public n3(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(HelpShopAppUtil.getContext().getPackageName() + "_info", 0);
        if (this.f2075a == null) {
            this.f2075a = MMKV.mmkvWithID(STManager.REGION_OF_ID, 2);
        }
        if (sharedPreferences.getAll().isEmpty()) {
            return;
        }
        this.f2075a.importFromSharedPreferences(sharedPreferences);
        sharedPreferences.edit().clear().apply();
    }

    public static synchronized n3 a() {
        synchronized (n3.class) {
            try {
                if (HelpShopAppUtil.getContext() == null) {
                    return null;
                }
                if (b == null) {
                    b = new n3(HelpShopAppUtil.getContext());
                }
                return b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str, String str2) {
        this.f2075a.encode(str, str2);
    }

    public int c(String str) {
        return this.f2075a.decodeInt(str, 0);
    }

    public long d(String str) {
        return this.f2075a.decodeLong(str, 0L);
    }

    public String e(String str) {
        return this.f2075a.decodeString(str, "");
    }

    public String[] f(String str) {
        String decodeString = this.f2075a.decodeString(str, "");
        if (TextUtils.isEmpty(decodeString)) {
            return null;
        }
        return decodeString.substring(1, decodeString.length() - 1).split(",");
    }

    public float b(String str) {
        return this.f2075a.decodeFloat(str, 0.0f);
    }

    public String a(String str, String str2) {
        return this.f2075a.decodeString(str, str2);
    }

    public void a(String str, int i) {
        this.f2075a.encode(str, i);
    }

    public void a(String str, long j) {
        this.f2075a.encode(str, j);
    }

    public long a(String str, Long l) {
        return this.f2075a.decodeLong(str, l.longValue());
    }

    public void a(String str, Boolean bool) {
        this.f2075a.encode(str, bool.booleanValue());
    }

    public boolean a(String str) {
        return this.f2075a.decodeBool(str, false);
    }

    public void a(String str, Float f) {
        this.f2075a.encode(str, f.floatValue());
    }

    public void a(String str, String[] strArr) {
        this.f2075a.encode(str, Arrays.toString(strArr));
    }
}
