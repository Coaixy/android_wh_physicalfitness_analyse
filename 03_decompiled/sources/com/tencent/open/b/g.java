package com.tencent.open.b;

import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {
    public static void a(String str) {
    }

    public static List<Serializable> b(String str) {
        return Collections.synchronizedList(new ArrayList());
    }

    public static void a(String str, List<Serializable> list) {
    }

    public static void a() {
        Context a2 = com.tencent.open.utils.h.a();
        if (a2 == null) {
            return;
        }
        a2.deleteDatabase("sdk_report.db");
    }
}
