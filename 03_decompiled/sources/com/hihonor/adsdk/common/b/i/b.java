package com.hihonor.adsdk.common.b.i;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.common.b.g;
import com.hihonor.adsdk.common.b.i.b;
import com.hihonor.adsdk.common.f.a0;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b implements g {
    private static final String hnadsc = "b";
    private static final int hnadsd = 65536;
    private static final int hnadse = 30;
    private volatile int hnadsa = 0;
    private final CopyOnWriteArrayList<String> hnadsb = new CopyOnWriteArrayList<>();

    public static class a implements Runnable {
        private final CopyOnWriteArrayList<String> hnadsd;

        public a(CopyOnWriteArrayList<String> copyOnWriteArrayList) {
            this.hnadsd = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }

        @Override // java.lang.Runnable
        public void run() {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.hnadsd;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
                String unused = b.hnadsc;
            } else if (com.hihonor.adsdk.common.b.j.a.hnadsa((String[]) this.hnadsd.toArray(new String[0]))) {
                this.hnadsd.clear();
            }
        }
    }

    public b() {
        com.hihonor.adsdk.common.d.b.hnadsa().hnadsa(new Runnable() { // from class: ng1
            @Override // java.lang.Runnable
            public final void run() {
                b.this.hnadsb();
            }
        }, 30L, 30L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsb() {
        if (this.hnadsb.isEmpty()) {
            return;
        }
        hnadsc();
    }

    private synchronized void hnadsc() {
        StringBuilder sb = new StringBuilder();
        sb.append("DiskLogStrategy#current bucket size is ");
        sb.append(this.hnadsa / 1024);
        sb.append("kb");
        a0.hnadsb(new a(this.hnadsb));
        this.hnadsa = 0;
        this.hnadsb.clear();
    }

    @Override // com.hihonor.adsdk.common.b.g
    public void hnadsa(int i, @Nullable String str, @NonNull String str2) {
        int length = this.hnadsa + str2.getBytes().length;
        if (length >= 65536) {
            hnadsc();
        }
        this.hnadsb.add(str2);
        this.hnadsa = length;
    }
}
