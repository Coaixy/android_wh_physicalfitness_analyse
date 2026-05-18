package com.opos.mobad.g.a;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f8319a;
        public final String b;

        public a(int i) {
            this.f8319a = i;
            this.b = null;
        }

        public a(String str) {
            this.f8319a = 0;
            this.b = str;
        }
    }

    public static final a a(List<String> list) {
        String str;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    String str2 = list.get(0);
                    if (TextUtils.isEmpty(str2)) {
                        com.opos.cmn.an.f.a.b("RequestIdParser", "empty tag");
                        return new a(2);
                    }
                    try {
                        str = com.opos.cmn.an.b.b.a(str2);
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.d("RequestIdParser", "", e);
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        com.opos.cmn.an.f.a.b("RequestIdParser", "error decode base64 tag");
                        return new a(3);
                    }
                    int indexOf = str.indexOf(BundleUtil.UNDERLINE_TAG);
                    if (indexOf > 0 && indexOf < str.length()) {
                        return new a(str.substring(0, indexOf));
                    }
                    com.opos.cmn.an.f.a.b("RequestIdParser", "error decode base64 tag:" + str);
                    return new a(4);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.d("RequestIdParser", "", e2);
                return new a(1);
            }
        }
        com.opos.cmn.an.f.a.b("RequestIdParser", "empty list");
        return new a(2);
    }
}
