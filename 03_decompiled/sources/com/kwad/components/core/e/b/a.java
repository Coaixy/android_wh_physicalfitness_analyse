package com.kwad.components.core.e.b;

import com.huawei.hms.framework.common.ContainerUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: com.kwad.components.core.e.b.a$a, reason: collision with other inner class name */
    public static class C0702a {
        private static final c PD = c.a(new int[]{7, 8, 4, 2, 0, 3, 6, 9, 1, 8});
    }

    public static long ak(String str) {
        return po().al(str);
    }

    private static c po() {
        return C0702a.PD;
    }

    public static String y(long j) {
        String z = po().z(j);
        return z.endsWith(ContainerUtils.KEY_VALUE_DELIMITER) ? z.replace(ContainerUtils.KEY_VALUE_DELIMITER, "") : z;
    }
}
