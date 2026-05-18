package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.x;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class q {
    private final b azy = new b();

    public static class a {
        private static final q azz = new q();

        static {
            com.kwad.framework.filedownloader.message.e.CQ().a(new aa());
        }
    }

    public static class b {
        private ThreadPoolExecutor azA;
        private LinkedBlockingQueue<Runnable> azB;

        public b() {
            init();
        }

        private void init() {
            LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<>();
            this.azB = linkedBlockingQueue;
            this.azA = com.kwad.framework.filedownloader.f.b.a(3, linkedBlockingQueue, "LauncherTask");
        }

        public final void b(x.b bVar) {
            this.azB.remove(bVar);
        }

        public final void c(x.b bVar) {
            this.azA.execute(new c(bVar));
        }
    }

    public static class c implements Runnable {
        private final x.b azC;
        private boolean azD = false;

        public c(x.b bVar) {
            this.azC = bVar;
        }

        public final boolean equals(Object obj) {
            return super.equals(obj) || obj == this.azC;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.azD) {
                return;
            }
            this.azC.start();
        }
    }

    public static q BD() {
        return a.azz;
    }

    public final synchronized void a(x.b bVar) {
        this.azy.c(bVar);
    }

    public final synchronized void b(x.b bVar) {
        this.azy.b(bVar);
    }
}
