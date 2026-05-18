package com.opos.videocache.a;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class d implements com.opos.videocache.a.a {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f9757a = Executors.newSingleThreadExecutor();

    public class a implements Callable<Void> {
        private final File b;

        public a(File file) {
            this.b = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            d.this.b(this.b);
            return null;
        }
    }

    private long b(List<File> list) {
        Iterator<File> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        return j;
    }

    public abstract boolean a(File file, long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) {
        h.c(file);
        a(h.b(file.getParentFile()));
    }

    @Override // com.opos.videocache.a.a
    public void a(File file) {
        this.f9757a.submit(new a(file));
    }

    private void a(List<File> list) {
        long b = b(list);
        int size = list.size();
        for (File file : list) {
            if (!a(file, b, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    b -= length;
                    com.opos.cmn.an.f.a.a("LruDiskUsage", "Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    com.opos.cmn.an.f.a.d("LruDiskUsage", "Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
