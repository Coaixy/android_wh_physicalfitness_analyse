package com.kwad.framework.filedownloader.a;

import com.kwad.framework.filedownloader.f.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {
    public static b a(Map<String, List<String>> map, b bVar, List<String> list) {
        int responseCode = bVar.getResponseCode();
        String bU = bVar.bU("Location");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (cq(responseCode)) {
            if (bU == null) {
                throw new IllegalAccessException(f.c("receive %d (redirect) but the location is null with response [%s]", Integer.valueOf(responseCode), bVar.BO()));
            }
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(d.class, "redirect to %s with %d, %s", bU, Integer.valueOf(responseCode), arrayList);
            }
            bVar.BP();
            bVar = a(map, bU);
            arrayList.add(bU);
            bVar.execute();
            responseCode = bVar.getResponseCode();
            bU = bVar.bU("Location");
            i++;
            if (i >= 10) {
                throw new IllegalAccessException(f.c("redirect too many times! %s", arrayList));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return bVar;
    }

    private static boolean cq(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    private static b a(Map<String, List<String>> map, String str) {
        b bY = com.kwad.framework.filedownloader.download.b.BZ().bY(str);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    bY.addHeader(key, it.next());
                }
            }
        }
        return bY;
    }
}
