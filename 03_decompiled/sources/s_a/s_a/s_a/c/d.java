package s_a.s_a.s_a.c;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.yfanads.android.model.YFAdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import s_a.s_a.s_a.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12798a = false;
    public static boolean b = false;
    public static boolean c = false;
    public static Context d;

    public static HashMap<String, String> a(int i) {
        int a2 = a.a(i);
        if (a2 != 10000) {
            throw new RuntimeException(a2 + "");
        }
        List<String> b2 = a.b(i);
        if (a()) {
            return b.C1256b.f12795a.a(d, b2);
        }
        HashMap<String, String> hashMap = new HashMap<>();
        Iterator it = ((ArrayList) b2).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            hashMap.put(str, str == "OUID_STATUS" ? "FALSE" : "");
        }
        return hashMap;
    }

    public static boolean a() {
        String str;
        if (!f12798a) {
            str = YFAdError.ERROR_NET_ERROR;
        } else if (!b && !c) {
            str = "1002";
        } else {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return true;
            }
            str = "1003";
        }
        Log.e("IDHelper", str);
        return false;
    }
}
