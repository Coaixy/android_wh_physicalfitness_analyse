package com.huawei.hms.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ek {
    private static ek C = null;
    private static final String Code = "HiAd_def_tpt_sp";
    private static final String D = "show_times_";
    private static final String F = "last_time_";
    private static final byte[] I = new byte[0];
    private static final String L = "last_clean_time";
    private static final long V = 43200000;
    private static final String Z = "TptSpHandler";

    /* renamed from: a, reason: collision with root package name */
    private static final String f5364a = "update_style_fc_flag";
    private static final String b = "update_style_fc_time";
    private final byte[] B = new byte[0];
    private Context S;

    private ek(Context context) {
        this.S = com.huawei.openalliance.ad.utils.q.L(context.getApplicationContext());
    }

    private void Z() {
        com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.ek.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ek.this.B) {
                    try {
                        SharedPreferences I2 = ek.this.I();
                        SharedPreferences.Editor edit = I2.edit();
                        if (System.currentTimeMillis() - I2.getLong(ek.L, 0L) <= 43200000) {
                            fh.V(ek.Z, "less than half day");
                            return;
                        }
                        fh.V(ek.Z, "begin clean");
                        for (Map.Entry<String, ?> entry : I2.getAll().entrySet()) {
                            if (entry != null && entry.getKey() != null) {
                                String key = entry.getKey();
                                if (key.startsWith(ek.F) && (entry.getValue() instanceof Long) && (((Long) entry.getValue()) == null || !com.huawei.openalliance.ad.utils.bi.Code(((Long) entry.getValue()).longValue()))) {
                                    edit.remove(key);
                                    String Code2 = ek.this.Code(key, ek.F);
                                    fh.Code(ek.Z, "slotId = %s", Code2);
                                    if (!TextUtils.isEmpty(Code2)) {
                                        edit.remove(ek.D + Code2);
                                    }
                                }
                            }
                        }
                        edit.putLong(ek.L, System.currentTimeMillis());
                        edit.commit();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public int Code() {
        int i;
        synchronized (this.B) {
            i = I().getInt(f5364a, 0);
        }
        return i;
    }

    public int I(String str) {
        synchronized (this.B) {
            try {
                SharedPreferences I2 = I();
                if (!com.huawei.openalliance.ad.utils.bi.Code(I2.getLong(F + str, 0L))) {
                    return 0;
                }
                return I2.getInt(D + str, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long V() {
        long j;
        synchronized (this.B) {
            j = I().getLong(b, 0L);
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharedPreferences I() {
        return this.S.getSharedPreferences(Code, 0);
    }

    public long Code(String str) {
        long j;
        synchronized (this.B) {
            j = I().getLong(F + str, 0L);
        }
        return j;
    }

    public long V(String str) {
        long j;
        synchronized (this.B) {
            j = I().getInt(D + str, 0);
        }
        return j;
    }

    public static ek Code(Context context) {
        return V(context);
    }

    private static ek V(Context context) {
        ek ekVar;
        synchronized (I) {
            try {
                if (C == null) {
                    C = new ek(context);
                }
                ekVar = C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ekVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Code(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return null;
            }
            int indexOf = str.indexOf(str2);
            int length = str2.length();
            if (indexOf < 0 || indexOf >= str.length() - length) {
                return null;
            }
            return str.substring(indexOf + length);
        } catch (Throwable th) {
            fh.I(Z, "get slotId by prefix err: %s", th.getClass().getSimpleName());
            return null;
        }
    }

    public void Code(int i) {
        synchronized (this.B) {
            SharedPreferences.Editor edit = I().edit();
            edit.putInt(f5364a, i);
            edit.apply();
        }
    }

    public void Code(long j) {
        synchronized (this.B) {
            SharedPreferences.Editor edit = I().edit();
            edit.putLong(b, j);
            edit.apply();
        }
    }

    public void Code(String str, long j) {
        synchronized (this.B) {
            try {
                SharedPreferences I2 = I();
                SharedPreferences.Editor edit = I2.edit();
                long j2 = I2.getLong(F + str, 0L);
                edit.putLong(F + str, j);
                if (com.huawei.openalliance.ad.utils.bi.Code(j2)) {
                    edit.putInt(D + str, I2.getInt(D + str, 0) + 1);
                } else {
                    edit.putInt(D + str, 1);
                }
                edit.commit();
                Z();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
