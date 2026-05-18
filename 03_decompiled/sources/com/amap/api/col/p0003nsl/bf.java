package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bf {

    /* renamed from: a, reason: collision with root package name */
    private Context f2487a;

    public bf(Context context) {
        this.f2487a = context;
    }

    private boolean b(ay ayVar) {
        if (ayVar != null) {
            String pinyin = ayVar.getPinyin();
            boolean a2 = a(pinyin, this.f2487a, "vmap/");
            if (pinyin.equals("quanguogaiyaotu")) {
                pinyin = "quanguo";
            }
            boolean z = true;
            boolean z2 = a(pinyin, this.f2487a, "map/") || a2;
            if (!b(bw.b(ayVar.getUrl()), this.f2487a, "map/") && !z2) {
                z = false;
            }
            if (z) {
                ayVar.i();
                return z;
            }
            ayVar.h();
        }
        return false;
    }

    public final void a(ay ayVar) {
        b(ayVar);
    }

    private static boolean a(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String b = dy.b(context);
        try {
            File file = new File(b + str2 + str + ".dat");
            if (file.exists()) {
                if (!bw.b(file)) {
                    return false;
                }
            }
            try {
                bw.a(b + str2);
                bw.b(str, context);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    private static boolean b(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String a2 = dy.a(context);
        try {
            File file = new File(a2 + str2 + str);
            if (file.exists()) {
                if (!bw.b(file)) {
                    return false;
                }
            }
            try {
                bw.a(a2 + str2);
                bw.b(str, context);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }
}
