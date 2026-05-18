package com.kwad.sdk.core.report;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.report.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m<T extends e> implements l<T> {
    private final Map<String, T> aUD = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized void o(@NonNull T t) {
        this.aUD.put(t.actionId, t);
    }

    @Override // com.kwad.sdk.core.report.l
    public final synchronized void H(List<T> list) {
        for (T t : list) {
            if (t != null) {
                this.aUD.remove(t.actionId);
            }
        }
    }

    @Override // com.kwad.sdk.core.report.l
    public final synchronized List<T> eu(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList(Math.min(this.aUD.size(), 200));
        Iterator<Map.Entry<String, T>> it = this.aUD.entrySet().iterator();
        for (int i2 = 0; i2 < 200; i2++) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.core.report.l
    public final synchronized long size() {
        int size;
        size = this.aUD.size();
        com.kwad.sdk.core.d.c.d("MemReportCache", "size() = " + size);
        return size;
    }
}
