package com.byazt.aji;

import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl implements v {
    public Queue<Runnable> ix = new LinkedList();
    public WeakReference<v> st;

    @Override // com.byazt.aji.v
    public void dm() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.14
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).dm();
                }
            });
        } else {
            this.st.get().dm();
        }
    }

    @Override // com.byazt.aji.v
    public void eb(final int i) {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.17
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).eb(i);
                }
            });
        } else {
            this.st.get().eb(i);
        }
    }

    @Override // com.byazt.aji.v
    public int ix() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return 0;
        }
        return this.st.get().ix();
    }

    @Override // com.byazt.aji.v
    public void k() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.2
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).k();
                }
            });
        } else {
            this.st.get().k();
        }
    }

    @Override // com.byazt.aji.v
    public int l() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return 0;
        }
        return this.st.get().l();
    }

    @Override // com.byazt.aji.v
    public void lg() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.15
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).lg();
                }
            });
        } else {
            this.st.get().lg();
        }
    }

    @Override // com.byazt.aji.v
    public void m() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.16
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).m();
                }
            });
        } else {
            this.st.get().m();
        }
    }

    @Override // com.byazt.aji.v
    public void mi() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.12
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).mi();
                }
            });
        } else {
            this.st.get().mi();
        }
    }

    @Override // com.byazt.aji.v
    public void re() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.11
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).re();
                }
            });
        } else {
            this.st.get().re();
        }
    }

    @Override // com.byazt.aji.v
    public void setPauseFromExpressView(final boolean z) {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.6
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).setPauseFromExpressView(z);
                }
            });
        } else {
            this.st.get().setPauseFromExpressView(z);
        }
    }

    public v v() {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void st(v vVar) {
        this.st = new WeakReference<>(vVar);
        while (!this.ix.isEmpty()) {
            try {
                Runnable poll = this.ix.poll();
                if (poll != null) {
                    poll.run();
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.byazt.aji.v
    public void ix(final int i) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().ix(i);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.3
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).ix(i);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void l(final int i) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().l(i);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.8
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).l(i);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void eb() {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().eb();
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.4
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).eb();
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void k(final int i) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().k(i);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.9
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).k(i);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void st(final boolean z) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().st(z);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.1
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).st(z);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void st(final int i) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().st(i);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.13
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).st(i);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public long st() {
        WeakReference<v> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return 0L;
        }
        return this.st.get().st();
    }

    @Override // com.byazt.aji.v
    public void st(final float f, final float f2, final float f3, final float f4, final int i) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().st(f, f2, f3, f4, i);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.18
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).st(f, f2, f3, f4, i);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void st(final int i, final String str) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().st(i, str);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.5
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).st(i, str);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void st(final float f) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().st(f);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.7
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).st(f);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void st(final zw zwVar) {
        WeakReference<v> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            this.st.get().st(zwVar);
        } else {
            this.ix.add(new Runnable() { // from class: com.byazt.aji.sl.10
                @Override // java.lang.Runnable
                public void run() {
                    if (sl.this.st == null || sl.this.st.get() == null) {
                        return;
                    }
                    ((v) sl.this.st.get()).st(zwVar);
                }
            });
        }
    }
}
