package com.byazt.q;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.k.l;
import com.byazt.o.re;
import com.byazt.t.k;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@com.byazt.od.st(st = {0, 1, 105, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final boolean st = l.ix();
    public HashMap<String, Boolean> ix;
    public C0255st l;

    @com.byazt.od.st(st = {0, 1, 105, 100})
    public static class ix {
        public static final st st = new st();
    }

    private static com.byazt.v.l l() {
        com.byazt.v.l lVar;
        File file = new File(com.byazt.nt.ix.ix(com.byazt.fo.ix.getContext()), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        com.byazt.v.l lVar2 = null;
        try {
            lVar = new com.byazt.v.l(file);
        } catch (IOException e) {
            e = e;
        }
        try {
            lVar.st(104857600L);
            return lVar;
        } catch (IOException e2) {
            e = e2;
            lVar2 = lVar;
            ax.st(e);
            return lVar2;
        }
    }

    public static st st() {
        return ix.st;
    }

    public boolean ix() {
        if (this.l != null) {
            return true;
        }
        com.byazt.v.l l = l();
        if (l == null) {
            return false;
        }
        k.st(true);
        k.st(1);
        try {
            C0255st c0255st = new C0255st();
            this.l = c0255st;
            c0255st.setName("csj_video_cache_preloader");
            this.l.start();
            k.st(l, com.byazt.fo.ix.getContext());
            com.byazt.t.l.st();
            com.byazt.t.l.st().st(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private st() {
        this.ix = new HashMap<>();
        ix();
    }

    public boolean st(re reVar) {
        if (!ix()) {
            return false;
        }
        this.l.st(reVar);
        return true;
    }

    @com.byazt.od.st(st = {0, 1, 105, 230})
    /* renamed from: com.byazt.q.st$st, reason: collision with other inner class name */
    public class C0255st extends com.byazt.yo.l {
        public Queue<C0256st> eb;
        public Queue<C0256st> ix;
        public final Queue<C0256st> k;
        public boolean l;

        @com.byazt.od.st(st = {0, 1, 105, 1270})
        /* renamed from: com.byazt.q.st$st$st, reason: collision with other inner class name */
        public class C0256st {
            public String eb;
            public String ix;
            public int k;
            public String[] l;
            public re re;
            public int st;

            public C0256st() {
            }
        }

        public C0255st() {
            super("VideoCachePreloader$PreLoadThread");
            this.k = new ArrayBlockingQueue(10);
            this.ix = new LinkedBlockingQueue();
            this.l = true;
            this.eb = new LinkedBlockingQueue();
        }

        private synchronized void ix(C0256st c0256st) {
            this.eb.add(c0256st);
            notify();
        }

        private void l(C0256st c0256st) {
            if (c0256st == null) {
                return;
            }
            this.ix.offer(c0256st);
            notify();
        }

        private C0256st st(int i, re reVar) {
            this.k.size();
            C0256st poll = this.k.poll();
            if (poll == null) {
                poll = new C0256st();
            }
            poll.st = i;
            poll.re = reVar;
            return poll;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.l) {
                synchronized (this) {
                    try {
                        if (!this.eb.isEmpty()) {
                            st();
                        }
                        while (!this.ix.isEmpty()) {
                            C0256st poll = this.ix.poll();
                            if (poll != null) {
                                int i = poll.st;
                                if (i == 0) {
                                    String[] strArr = poll.l;
                                    if (strArr != null && strArr.length > 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : poll.l) {
                                            if (com.byazt.s.st.st(str)) {
                                                arrayList.add(str);
                                            }
                                        }
                                        com.byazt.t.l.st().st(false, !TextUtils.isEmpty(poll.eb), poll.k, poll.ix, (String[]) arrayList.toArray(new String[arrayList.size()]));
                                    }
                                } else if (i == 1) {
                                    com.byazt.t.l.st().st(poll.ix);
                                } else if (i == 2) {
                                    com.byazt.t.l.st().ix();
                                } else if (i == 3) {
                                    com.byazt.t.l.st().ix();
                                    if (k.ix() != null) {
                                        k.ix().st();
                                    }
                                    if (k.st() != null) {
                                        k.st().st();
                                    }
                                } else if (i == 4) {
                                    com.byazt.t.l.st().ix();
                                    this.l = false;
                                }
                                st(poll);
                            }
                        }
                        try {
                            wait();
                        } catch (InterruptedException e) {
                            ax.st(e);
                        }
                    } finally {
                    }
                }
            }
        }

        private void st(C0256st c0256st) {
            c0256st.l = null;
            c0256st.ix = null;
            c0256st.st = -1;
            c0256st.re = null;
            this.k.offer(c0256st);
        }

        private void st() {
            while (true) {
                C0256st poll = this.eb.poll();
                if (poll == null) {
                    return;
                }
                poll.ix = poll.re.getUrl();
                poll.l = new String[]{poll.re.getUrl()};
                int pitayaCacheSize = poll.re.getPitayaCacheSize();
                if (pitayaCacheSize <= 0) {
                    pitayaCacheSize = poll.re.getPreloadSize();
                }
                poll.k = pitayaCacheSize;
                poll.eb = poll.re.getFileNameKey();
                if (!TextUtils.isEmpty(poll.re.getFileNameKey())) {
                    poll.ix = poll.re.getFileNameKey();
                }
                poll.re = null;
                l(poll);
            }
        }

        public void st(re reVar) {
            ix(st(0, reVar));
        }
    }
}
