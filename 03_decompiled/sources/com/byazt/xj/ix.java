package com.byazt.xj;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;
    public LruCache<String, com.byazt.rb.st> ix;
    public int k;
    public final long l;
    public CopyOnWriteArrayList<String> eb = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<String> re = new CopyOnWriteArrayList<>();
    public ConcurrentHashMap<String, WeakReference<com.byazt.ww.k>> mi = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Long> dm = new ConcurrentHashMap<>();
    public final Object lg = new Object();

    private ix() {
        int lx = jf.ix().lx();
        this.k = lx;
        if (lx > 30) {
            this.k = 30;
        } else if (lx < 0) {
            this.k = 5;
        }
        this.l = jf.ix().sn() * 1000;
        this.ix = new LruCache<String, com.byazt.rb.st>(this.k) { // from class: com.byazt.xj.ix.1
            @Override // android.util.LruCache
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, com.byazt.rb.st stVar) {
                return 1;
            }
        };
    }

    public static /* synthetic */ void st(ix ixVar, String str) {
    }

    private void k(final zw zwVar) {
        if (TextUtils.isEmpty(zwVar.zv())) {
            return;
        }
        final String zv = zwVar.zv();
        if (this.eb.contains(zv) || this.re.contains(zv) || this.ix.get(zv) != null) {
            return;
        }
        this.eb.add(zv);
        this.dm.put(zv, Long.valueOf(System.currentTimeMillis()));
        mi.ix(new lg("playable_prefetch") { // from class: com.byazt.xj.ix.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ix.this.st(zwVar, zv);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void ix(zw zwVar) {
        if (zwVar != null) {
            try {
                if (TextUtils.isEmpty(zwVar.zv())) {
                    return;
                }
                String zv = zwVar.zv();
                this.re.add(zv);
                this.ix.remove(zv);
                this.eb.remove(zv);
                this.mi.remove(zv);
                this.dm.remove(zv);
                this.ix.size();
                this.eb.size();
                this.re.size();
            } catch (Exception unused) {
            }
        }
    }

    public long l(zw zwVar) {
        try {
            if (this.dm == null || zwVar == null || TextUtils.isEmpty(zwVar.zv())) {
                return 0L;
            }
            return this.dm.get(zwVar.zv()).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(zw zwVar) {
        if (zwVar != null) {
            try {
                if (zwVar.ng() == 3) {
                    k(zwVar);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(zw zwVar, final String str) {
        com.byazt.xn.ix.st(zwVar, zwVar == null ? null : zwVar.we(), new com.byazt.ww.k() { // from class: com.byazt.xj.ix.3
            @Override // com.byazt.ww.k
            public void st(boolean z, List<zw> list, boolean z2) {
                try {
                    if (ix.this.re != null && ix.this.re.contains(str)) {
                        ix.st(ix.this, "prefetchCache-onAdLoaded.. discardTask. key: " + str);
                        return;
                    }
                    ix.st(ix.this, "prefetchCache-onAdLoaded.. success: ".concat(String.valueOf(z)));
                    synchronized (ix.this.lg) {
                        if (z && list != null) {
                            try {
                                if (list.size() > 0) {
                                    com.byazt.rb.st stVar = new com.byazt.rb.st();
                                    stVar.st = list;
                                    stVar.ix = z;
                                    stVar.l = SystemClock.elapsedRealtime();
                                    ix.this.ix.put(str, stVar);
                                    ix.st(ix.this, "prefetchCache-onAdLoaded.. 缓存save  key: " + str);
                                }
                            } finally {
                            }
                        }
                        ix.this.eb.remove(str);
                    }
                    WeakReference weakReference = (WeakReference) ix.this.mi.get(str);
                    com.byazt.ww.k kVar = weakReference == null ? null : (com.byazt.ww.k) weakReference.get();
                    if (kVar != null) {
                        kVar.st(z, list, true);
                        ix.this.mi.remove(str);
                        ix.st(ix.this, "prefetchCache-onAdLoaded..callback invoke key: " + str);
                    }
                } catch (Exception unused) {
                }
            }
        }, (com.byazt.cy.ix) null);
    }

    public boolean st(zw zwVar, com.byazt.ww.k kVar) {
        if (zwVar != null && !TextUtils.isEmpty(zwVar.zv())) {
            String zv = zwVar.zv();
            try {
                synchronized (this.lg) {
                    try {
                        if (this.eb.contains(zv)) {
                            this.mi.put(zv, new WeakReference<>(kVar));
                            return true;
                        }
                        com.byazt.rb.st stVar = this.ix.get(zv);
                        if (stVar == null) {
                            return false;
                        }
                        if (st(stVar)) {
                            ix(zwVar);
                            return false;
                        }
                        if (kVar != null) {
                            kVar.st(stVar.ix, stVar.st, true);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private boolean st(com.byazt.rb.st stVar) {
        return this.l > 0 && stVar != null && SystemClock.elapsedRealtime() - stVar.l > this.l;
    }
}
