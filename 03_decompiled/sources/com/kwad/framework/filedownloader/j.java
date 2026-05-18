package com.kwad.framework.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j {
    static int azj = 10;
    static int azk = 5;
    private final Executor azf;
    private final LinkedBlockingQueue<t> azg;
    private final Object azh;
    private final ArrayList<t> azi;
    private final Handler handler;

    public static final class a {
        private static final j azn = new j(0);
    }

    public static class b implements Handler.Callback {
        private b() {
        }

        private static void a(ArrayList<t> arrayList) {
            Iterator<t> it = arrayList.iterator();
            while (it.hasNext()) {
                t next = it.next();
                if (next != null) {
                    next.Bs();
                }
            }
            arrayList.clear();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ((t) message.obj).Bs();
            } else if (i == 2) {
                a((ArrayList) message.obj);
                j.Bo().push();
            }
            return true;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public /* synthetic */ j(byte b2) {
        this();
    }

    public static j Bo() {
        return a.azn;
    }

    private static boolean Bp() {
        return azj > 0;
    }

    private void b(t tVar) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(1, tVar));
    }

    private void c(t tVar) {
        synchronized (this.azh) {
            this.azg.offer(tVar);
        }
        push();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void push() {
        synchronized (this.azh) {
            try {
                if (this.azi.isEmpty()) {
                    if (this.azg.isEmpty()) {
                        return;
                    }
                    int i = 0;
                    if (Bp()) {
                        int i2 = azj;
                        int min = Math.min(this.azg.size(), azk);
                        while (i < min) {
                            this.azi.add(this.azg.remove());
                            i++;
                        }
                        i = i2;
                    } else {
                        this.azg.drainTo(this.azi);
                    }
                    Handler handler = this.handler;
                    handler.sendMessageDelayed(handler.obtainMessage(2, this.azi), i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private j() {
        this.azf = com.kwad.framework.filedownloader.f.b.v(5, "BlockCompleted");
        this.azh = new Object();
        this.azi = new ArrayList<>();
        this.handler = new Handler(Looper.getMainLooper(), new b((byte) 0));
        this.azg = new LinkedBlockingQueue<>();
    }

    public final void a(t tVar) {
        a(tVar, false);
    }

    private void a(final t tVar, boolean z) {
        if (tVar.Bt()) {
            tVar.Bs();
            return;
        }
        if (tVar.Bu()) {
            this.azf.execute(new Runnable() { // from class: com.kwad.framework.filedownloader.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    tVar.Bs();
                }
            });
            return;
        }
        if (!Bp() && !this.azg.isEmpty()) {
            synchronized (this.azh) {
                try {
                    if (!this.azg.isEmpty()) {
                        Iterator<t> it = this.azg.iterator();
                        while (it.hasNext()) {
                            b(it.next());
                        }
                    }
                    this.azg.clear();
                } finally {
                }
            }
        }
        if (!Bp()) {
            b(tVar);
        } else {
            c(tVar);
        }
    }
}
