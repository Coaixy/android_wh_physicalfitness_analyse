package com.tianmu.d.a.s;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class e implements com.tianmu.d.a.s.a {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f10839a = Executors.newSingleThreadExecutor();

    public class a implements Callable<Void> {

        /* renamed from: a, reason: collision with root package name */
        private final File f10840a;
        final e b;

        public a(e eVar, File file) {
            this.b = eVar;
            this.f10840a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            this.b.b(this.f10840a);
            return null;
        }
    }

    private long a(List<File> list) {
        Iterator<File> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) {
        d.e(file);
        b(d.a(file.getParentFile()));
    }

    public abstract boolean a(File file, long j, int i);

    private void b(List<File> list) {
        StringBuilder sb;
        String str;
        long a2 = a(list);
        int size = list.size();
        for (File file : list) {
            if (!a(file, a2, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    a2 -= length;
                    sb = new StringBuilder();
                    sb.append("LruDiskUsage Cache file ");
                    sb.append(file);
                    str = " is deleted because it exceeds cache limit";
                } else {
                    sb = new StringBuilder();
                    sb.append("LruDiskUsage Error deleting file ");
                    sb.append(file);
                    str = " for trimming cache";
                }
                sb.append(str);
            }
        }
    }

    @Override // com.tianmu.d.a.s.a
    public void a(File file) {
        this.f10839a.submit(new a(this, file));
    }
}
