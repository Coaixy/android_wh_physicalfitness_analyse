package com.kwad.framework.filedownloader;

import android.os.Handler;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class ab implements w {
    private final SparseArray<Handler> azK = new SparseArray<>();

    private static void b(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    private static void c(Handler handler) {
        handler.sendEmptyMessage(3);
    }

    @Override // com.kwad.framework.filedownloader.w
    public final void BL() {
        for (int i = 0; i < this.azK.size(); i++) {
            b(this.azK.get(this.azK.keyAt(i)));
        }
    }

    @Override // com.kwad.framework.filedownloader.w
    public final int BM() {
        return this.azK.size();
    }

    @Override // com.kwad.framework.filedownloader.w
    public final boolean cp(int i) {
        return this.azK.get(i) != null;
    }

    @Override // com.kwad.framework.filedownloader.w
    public final void w(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            c(this.azK.get(it.next().intValue()));
        }
    }
}
