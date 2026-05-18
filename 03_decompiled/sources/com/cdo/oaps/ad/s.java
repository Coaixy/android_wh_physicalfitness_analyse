package com.cdo.oaps.ad;

import android.content.Context;
import com.cdo.oaps.ad.Launcher;
import com.cdo.oaps.ad.wrapper.ResourceWrapper;
import com.cdo.oaps.ad.wrapper.SearchWrapper;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class s {
    private static int a(String str) {
        if ("4".equals(str)) {
            return 1607;
        }
        if ("6".equals(str)) {
            return 1609;
        }
        if ("8".equals(str)) {
            return 1611;
        }
        if ("7".equals(str)) {
            return 1610;
        }
        return "5".equals(str) ? 1608 : 1607;
    }

    private static boolean b(Context context, Map<String, Object> map) {
        OapsWrapper wrapper = OapsWrapper.wrapper(map);
        if (wrapper.getPath().equals(Launcher.Path.DETAIL)) {
            ResourceWrapper wrapper2 = ResourceWrapper.wrapper(wrapper.getParams());
            if (u.a(context, a.b(a.f3958a), 1)) {
                long id = wrapper2.getId();
                String pkgName = wrapper2.getPkgName();
                boolean autoDown = wrapper2.getAutoDown();
                boolean equals = "1".equals(wrapper2.getGoBack());
                int a2 = a(wrapper2.getEnterId());
                if (id > 0) {
                    return q.a(context, id, autoDown, equals, a2);
                }
                if (!r.a(pkgName)) {
                    return q.a(context, pkgName, autoDown, equals, a2);
                }
            }
        }
        if (wrapper.getPath().equals(Launcher.Path.SEARCH)) {
            SearchWrapper wrapper3 = SearchWrapper.wrapper(wrapper.getParams());
            if (u.a(context, a.b(a.f3958a), 1)) {
                return q.a(context, wrapper3.getKeyword(), wrapper3.getPkgName(), a(wrapper3.getEnterId()));
            }
        }
        if (wrapper.getPath().equals(Launcher.Path.HOME) && u.a(context, a.b(a.f3958a), 1)) {
            return q.a(context);
        }
        return false;
    }

    public static boolean a(Context context, String str) {
        if (u.a(context, a.b(a.f3958a), 2000000)) {
            return true;
        }
        if (u.a(context, a.b(a.f3958a), 1)) {
            for (String str2 : u.c) {
                if (str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean a(Context context, Map<String, Object> map) {
        return b(context, map);
    }
}
