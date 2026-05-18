package com.kwad.components.core.innerEc.b;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.network.d;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a extends d {
    private Map<String, String> SM;

    public a(Map<String, String> map) {
        this.SM = map;
        rn();
    }

    private static String d(Map<String, String> map) {
        Set<Map.Entry<String, String>> entrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : entrySet) {
            arrayList.add(entry.getKey() + ContainerUtils.KEY_VALUE_DELIMITER + entry.getValue());
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) arrayList.get(i));
            if (i != size - 1) {
                sb.append("; ");
            }
        }
        return sb.toString();
    }

    private void rn() {
        Map<String, String> map = this.SM;
        if (map != null) {
            addHeader(HttpHeaders.COOKIE, d(map));
            return;
        }
        c.w("BaseLoginStatusRequest", "cookieMap is null" + getUrl());
    }
}
