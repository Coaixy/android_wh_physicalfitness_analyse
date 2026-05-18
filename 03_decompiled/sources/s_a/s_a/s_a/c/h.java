package s_a.s_a.s_a.c;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12801a = false;

    public static void a(String str) {
    }

    public static void b(String str) {
        Log.e("IDHelper", str);
    }

    public static void a(String str, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":");
        sb.append(exc.getMessage() != null ? exc.getMessage() : exc.getLocalizedMessage());
        Log.e("IDHelper", sb.toString());
    }
}
