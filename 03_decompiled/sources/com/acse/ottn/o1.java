package com.acse.ottn;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.acse.ottn.util.HelpShopAppUtil;
import com.igexin.assist.util.AssistUtils;
import java.io.ObjectStreamException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class o1 {
    public static o1 b;

    /* renamed from: a, reason: collision with root package name */
    public List<HashMap<String, String>> f2090a = new ArrayList();

    public static o1 c() {
        if (b == null) {
            synchronized (o1.class) {
                try {
                    if (b == null) {
                        b = new o1();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(List<HashMap<String, String>> list) {
        this.f2090a = list;
    }

    public String b() {
        try {
            if (HelpShopAppUtil.getContext() == null) {
                return "demo";
            }
            PackageManager packageManager = HelpShopAppUtil.getContext().getPackageManager();
            return packageManager.getPackageInfo(HelpShopAppUtil.getContext().getPackageName(), 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<HashMap<String, String>> d() {
        return this.f2090a;
    }

    public boolean e() {
        String b2 = n4.b();
        return AssistUtils.BRAND_HW.equals(b2) || AssistUtils.BRAND_HON.equals(b2) || "tdtech".equals(b2) || "ptac".equals(b2) || "tyh612m".equals(b2) || n4.t();
    }

    public boolean f() {
        String b2 = n4.b();
        return e() || AssistUtils.BRAND_OPPO.equals(b2) || AssistUtils.BRAND_VIVO.equals(b2) || "xiaomi".equals(b2) || "redmi".equals(b2) || "realme".equals(b2) || "oneplus".equals(b2) || "blackshark".equals(b2) || "samsung".equals(b2);
    }

    public final Object g() throws ObjectStreamException {
        return b;
    }

    public void a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (n3.a() != null) {
            n3.a().a("screenWidth", i);
            n3.a().a("screenHight", i2);
        }
    }

    public void a(String str) {
        if (n3.a() == null) {
            return;
        }
        n3.a().b("accessiblity_state", str);
    }

    public String a() {
        if (n3.a() == null) {
            return l0.i;
        }
        String e = n3.a().e("accessiblity_state");
        return TextUtils.isEmpty(e) ? l0.i : e;
    }
}
