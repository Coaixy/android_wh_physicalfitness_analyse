package com.kwad.components.core.innerEc.followuser;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import com.kwad.sdk.h;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.sdk.core.network.d {
    private Map<String, String> SM;
    private a SN;

    public c(Map<String, String> map, a aVar) {
        this.SM = map;
        this.SN = aVar;
        rn();
        ro();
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
        addHeader(HttpHeaders.COOKIE, d(this.SM));
    }

    private void ro() {
        putBody("toUserId", this.SN.SI);
        putBody("fType", this.SN.SJ);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return h.EL();
    }
}
