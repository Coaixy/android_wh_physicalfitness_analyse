package a.a.a.a.b;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import androidx.fragment.app.Fragment;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static Typeface f1092a;
    public static boolean b;
    public static SharedPreferences c;

    public static int a(int i) {
        return Math.round(i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static String b(Object obj) {
        return obj == null ? "" : String.valueOf(obj.hashCode());
    }

    public static Activity a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        if (obj instanceof Fragment) {
            return ((Fragment) obj).getActivity();
        }
        return null;
    }

    public static boolean b(CharSequence charSequence) {
        return !a(charSequence);
    }

    public static String a(String str) {
        String str2 = str;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                try {
                    str2 = str2.replace(String.valueOf(charAt), URLEncoder.encode(String.valueOf(charAt), "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        return str2;
    }

    public static boolean b() {
        return c.getBoolean("KEY_ASSETS_EYE", true);
    }

    public static void a(View view, boolean z) {
        if (view != null) {
            view.setSystemUiVisibility(z ? view.getSystemUiVisibility() | 8192 : view.getSystemUiVisibility() & (-8193));
        }
    }

    public static void a(String str, String str2) {
        if (!b || TextUtils.isEmpty(str2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("LuAssetServer——");
        sb.append(str);
    }

    public static boolean a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static Typeface a() {
        Activity activity;
        if (f1092a == null && (activity = a.f1088a) != null) {
            f1092a = Typeface.createFromAsset(activity.getResources().getAssets(), "iconfont/lu_number.ttf");
        }
        return f1092a;
    }

    public static synchronized void a(String str, List<Cookie> list) {
        synchronized (d.class) {
            if (str != null && list != null) {
                Iterator<Cookie> it = list.iterator();
                while (it.hasNext()) {
                    String cookie = it.next().toString();
                    synchronized (d.class) {
                        synchronized (d.class) {
                            try {
                                CookieManager.getInstance().setCookie(str, cookie);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                synchronized (d.class) {
                    CookieManager.getInstance().flush();
                }
            }
        }
    }
}
