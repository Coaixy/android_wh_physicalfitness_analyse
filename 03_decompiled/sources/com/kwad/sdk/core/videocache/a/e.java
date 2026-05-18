package com.kwad.sdk.core.videocache.a;

import com.kwad.sdk.core.threads.GlobalThreadPools;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class e implements com.kwad.sdk.core.videocache.a.a {
    private final ExecutorService aZG = GlobalThreadPools.NM();

    public class a implements Callable<Void> {
        private final File file;

        public a(File file) {
            this.file = file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
        public Void call() {
            e.this.z(this.file);
            return null;
        }
    }

    private void K(List<File> list) {
        long L = L(list);
        list.size();
        for (File file : list) {
            if (!aN(L)) {
                long length = file.length();
                if (file.delete()) {
                    L -= length;
                } else {
                    com.kwad.sdk.core.d.c.e("LruDiskUsage", "Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    private static long L(List<File> list) {
        Iterator<File> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(File file) {
        d.w(file);
        K(d.v(file.getParentFile()));
    }

    public abstract boolean aN(long j);

    @Override // com.kwad.sdk.core.videocache.a.a
    public final void s(File file) {
        this.aZG.submit(new a(file));
    }
}
