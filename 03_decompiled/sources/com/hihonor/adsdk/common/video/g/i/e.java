package com.hihonor.adsdk.common.video.g.i;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class e implements com.hihonor.adsdk.common.video.g.i.a {
    private static final String hnadsb = "LruDiskUsage";
    private final ExecutorService hnadsa = Executors.newSingleThreadExecutor();

    public class a implements Callable<Void> {
        private final File hnadsa;

        public a(File file) {
            this.hnadsa = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: hnadsa, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                e.this.hnadsb(this.hnadsa);
                return null;
            } catch (com.hihonor.adsdk.common.video.g.f e) {
                com.hihonor.adsdk.common.b.b.hnadsb(e.hnadsb, "Touch in background error " + e.getMessage(), new Object[0]);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hnadsb(File file) throws com.hihonor.adsdk.common.video.g.f {
        d.hnadse(file);
        if (file.getParentFile() == null) {
            throw new com.hihonor.adsdk.common.video.g.f(com.hihonor.adsdk.common.video.g.d.hnadsb, "Error touchInBackground parent file is null");
        }
        hnadsb(d.hnadsa(file.getParentFile()));
    }

    public abstract boolean hnadsa(File file, long j, int i);

    @Override // com.hihonor.adsdk.common.video.g.i.a
    public void hnadsa(File file) throws com.hihonor.adsdk.common.video.g.f {
        this.hnadsa.submit(new a(file));
    }

    private long hnadsa(List<File> list) {
        Iterator<File> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        return j;
    }

    private void hnadsb(List<File> list) {
        long hnadsa = hnadsa(list);
        int size = list.size();
        for (File file : list) {
            if (!hnadsa(file, hnadsa, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    hnadsa -= length;
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "Cache file " + file + " is deleted because it exceeds cache limit", new Object[0]);
                } else {
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "Error deleting file " + file + " for trimming cache", new Object[0]);
                }
            }
        }
    }
}
