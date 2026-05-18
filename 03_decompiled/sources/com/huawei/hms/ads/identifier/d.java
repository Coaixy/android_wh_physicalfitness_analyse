package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.SoftReference;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f5380a = new byte[0];
    private static final byte[] b = new byte[0];
    private static SoftReference<byte[]> c;

    /* renamed from: com.huawei.hms.ads.identifier.d$1, reason: invalid class name */
    public static class AnonymousClass1 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f5381a;
        public final /* synthetic */ String b;

        public AnonymousClass1(a aVar, String str) {
            this.f5381a = aVar;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final Long f5382a = Long.valueOf(com.igexin.push.config.c.l);
        private static final byte[] h = new byte[0];
        private static volatile a i;
        private SharedPreferences b;
        private SharedPreferences c;
        private SharedPreferences d;
        private final byte[] e = new byte[0];
        private final byte[] f = new byte[0];
        private final byte[] g = new byte[0];
        private Context j;

        private a(Context context) {
            this.b = null;
            this.c = null;
            this.d = null;
            try {
                this.j = context.getApplicationContext();
                Context a2 = e.a(context);
                this.b = a2.getSharedPreferences("identifier_sp_story_book_file", 4);
                this.c = a2.getSharedPreferences("identifier_hiad_sp_bed_rock_file", 4);
                this.d = a2.getSharedPreferences("identifier_hiad_sp_red_stone_file", 4);
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("get SharedPreference error: ");
                sb.append(th.getClass().getSimpleName());
            }
        }

        public static a a(Context context) {
            a aVar;
            if (i != null) {
                return i;
            }
            synchronized (h) {
                try {
                    if (i == null) {
                        i = new a(context);
                    }
                    aVar = i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public void b() {
            synchronized (this.g) {
                try {
                    SharedPreferences sharedPreferences = this.b;
                    if (sharedPreferences == null) {
                        return;
                    }
                    sharedPreferences.edit().putLong("read_first_chapter_time", System.currentTimeMillis()).apply();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c(String str) {
            synchronized (this.g) {
                try {
                    SharedPreferences sharedPreferences = this.b;
                    if (sharedPreferences == null) {
                        return;
                    }
                    sharedPreferences.edit().putString("catch_a_cat", str).commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void d() {
            synchronized (this.g) {
                try {
                    SharedPreferences sharedPreferences = this.b;
                    if (sharedPreferences == null) {
                        return;
                    }
                    sharedPreferences.edit().putBoolean("has_read_first_chapter", true).apply();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean e() {
            synchronized (this.g) {
                try {
                    SharedPreferences sharedPreferences = this.b;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    return sharedPreferences.getBoolean("has_read_first_chapter", false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public String f() {
            synchronized (this.e) {
                try {
                    SharedPreferences sharedPreferences = this.c;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    return sharedPreferences.getString("get_a_book", null);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public String g() {
            synchronized (this.g) {
                try {
                    SharedPreferences sharedPreferences = this.b;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    String string = sharedPreferences.getString("catch_a_cat", null);
                    if (string == null) {
                        string = d.a(d.a());
                        c(string);
                    }
                    return string;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public String h() {
            String string;
            synchronized (this.g) {
                string = this.b.getString("read_second_chapter", "");
            }
            return string;
        }

        public String a() {
            synchronized (this.f) {
                try {
                    SharedPreferences sharedPreferences = this.d;
                    if (sharedPreferences == null) {
                        return "";
                    }
                    String string = sharedPreferences.getString("read_first_chapter", "");
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    return d.a(string, d.a(this.j));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(String str) {
            synchronized (this.e) {
                try {
                    SharedPreferences sharedPreferences = this.c;
                    if (sharedPreferences == null) {
                        return;
                    }
                    sharedPreferences.edit().putString("get_a_book", str).commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean c() {
            synchronized (this.g) {
                try {
                    SharedPreferences sharedPreferences = this.b;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    long j = sharedPreferences.getLong("read_first_chapter_time", -1L);
                    if (j < 0) {
                        return false;
                    }
                    return j + f5382a.longValue() > System.currentTimeMillis();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void d(String str) {
            synchronized (this.g) {
                this.b.edit().putString("read_second_chapter", str).apply();
            }
        }

        public void a(String str) {
            synchronized (this.f) {
                try {
                    if (this.d == null) {
                        return;
                    }
                    byte[] a2 = d.a(this.j);
                    this.d.edit().putString("read_first_chapter", d.b(str, a2)).apply();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static native String a(Context context, a aVar);

    public static native String a(String str, String str2);

    public static native String a(String str, byte[] bArr);

    public static native String a(byte[] bArr);

    public static native byte[] a();

    public static native byte[] a(int i);

    public static native byte[] a(Context context);

    private static native byte[] a(Context context, String str);

    public static native byte[] a(String str);

    private static native byte[] a(String str, String str2, String str3);

    private static native byte[] a(String str, byte[] bArr, byte[] bArr2);

    private static native byte[] a(byte[] bArr, byte[] bArr2);

    public static native byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native byte[] a(char[] cArr, byte[] bArr);

    private static native String b(int i);

    private static native String b(Context context);

    public static native String b(String str, byte[] bArr);

    private static native boolean b(byte[] bArr);

    public static native byte[] b();

    public static native byte[] b(String str);

    private static native String c(String str);

    private static native String c(String str, byte[] bArr);

    private static native SecureRandom c();

    private static native boolean c(byte[] bArr);

    private static native byte[] c(Context context);

    private static native String d(String str);

    private static native String d(String str, byte[] bArr);

    private static native AlgorithmParameterSpec d(byte[] bArr);

    private static native boolean d();

    private static native byte[] d(Context context);

    private static native byte[] e(Context context);

    private static native String f(Context context);
}
