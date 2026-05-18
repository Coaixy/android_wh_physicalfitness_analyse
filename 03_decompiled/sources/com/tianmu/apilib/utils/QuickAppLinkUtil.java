package com.tianmu.apilib.utils;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.c.j.j;
import com.tianmu.c.p.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class QuickAppLinkUtil {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f10330a = Pattern.compile("(thefatherofsalmon|hybrid\\.vivo\\.com|hapjs\\.org|statres\\.quickapp\\.cn|hap://|hwfastapp://|fastappjump-drcn|fastapprouter|com\\.vivo\\.hybrid|rpkkuai\\.com|qallzmx\\.quicklyopen\\.com|hnquick://|hnquickapp://|higame://|hiapp://|hww://)");
    private static List<String> b;

    private static List<String> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    public static boolean isFilterLandingPageQuickLink(String str) {
        if (r.L().D()) {
            return isFilterQuickAppLink(str);
        }
        return false;
    }

    public static boolean isFilterQuickAppLink(String str) {
        j d;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List<String> list = b;
        if ((list == null || list.isEmpty()) && (d = r.L().d()) != null) {
            b = a(d.g());
        }
        List<String> list2 = b;
        if (list2 == null || list2.isEmpty()) {
            return f10330a.matcher(str).find();
        }
        Iterator<String> it = b.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static void reportAppLink(List<String> list) {
        if (TianmuSDK.getInstance().getContext() != null && a()) {
            com.tianmu.h.a.a(list);
        }
    }

    private static boolean a() {
        j d = r.L().d();
        if (d != null) {
            return d.m();
        }
        return false;
    }
}
