package com.byazt.fry;

import com.byazt.hd.ax;
import com.byazt.hd.mi;
import com.byazt.id.dm;
import com.byazt.id.lg;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

@com.byazt.od.st(st = {0, 1, 640, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {

    @com.byazt.od.st(st = {0, 1, 640, 230})
    /* renamed from: com.byazt.fry.st$st, reason: collision with other inner class name */
    public class CallableC0154st implements Callable<Void> {
        public final File ix;

        private CallableC0154st(File file) {
            this.ix = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            st.this.ix(this.ix);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(File file) throws IOException {
        try {
            mi.ix(file);
        } catch (Throwable unused) {
        }
        List<File> st = mi.st(file.getParentFile());
        ax.k("splashLoadAd", "LruDiskFile touchInBackground files.size() " + st.size());
        st(st);
    }

    public abstract void st(List<File> list);

    public abstract boolean st(long j, int i);

    public abstract boolean st(File file, long j, int i);

    public void st(File file) throws IOException {
        final dm dmVar = new dm(new CallableC0154st(file), 1, 2);
        com.byazt.id.mi.ix(new lg("touch", dmVar.st()) { // from class: com.byazt.fry.st.1
            @Override // java.lang.Runnable
            public void run() {
                dmVar.run();
            }
        });
    }

    public long ix(List<File> list) {
        Iterator<File> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        return j;
    }
}
