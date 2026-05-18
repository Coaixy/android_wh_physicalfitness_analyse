package com.byazt.qw;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.brl.dm;
import com.byazt.brl.lg;
import com.byazt.dn.ax;
import com.byazt.dn.re;
import com.byazt.dn.t;
import com.byazt.dn.v;
import com.byazt.hv.jf;
import com.byazt.pvb.ek;
import com.byazt.tmb.a;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 650, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static void ix(zw zwVar, ek ekVar, int i, AtomicBoolean atomicBoolean) {
        int i2;
        boolean z;
        if (zwVar == null || ekVar == null) {
            return;
        }
        JSONObject t = a.t(zwVar);
        int i3 = -1;
        if (t == null || i != 1) {
            i2 = -1;
        } else {
            try {
                int optInt = t.optInt("slide_ignore_up", -1);
                try {
                    i2 = t.optInt("slide_min_threshold", -1);
                    i3 = optInt;
                } catch (Exception unused) {
                    i2 = -1;
                    i3 = optInt;
                    z = false;
                    ekVar.st(new st(i3, i2, z, atomicBoolean));
                }
            } catch (Exception unused2) {
                i2 = -1;
            }
        }
        try {
            z = jf.ix().cb();
        } catch (Exception unused3) {
            z = false;
            ekVar.st(new st(i3, i2, z, atomicBoolean));
        }
        ekVar.st(new st(i3, i2, z, atomicBoolean));
    }

    public static void st(zw zwVar, ek ekVar, int i, AtomicBoolean atomicBoolean) {
        if (zwVar == null || ekVar == null || i != 1) {
            return;
        }
        JSONObject t = a.t(zwVar);
        int i2 = 0;
        if (t != null) {
            try {
                i2 = t.optInt("tap_min_duration_threshold", 0);
            } catch (Exception unused) {
            }
        }
        if (i2 <= 0) {
            return;
        }
        ekVar.st(new ix(i2, atomicBoolean));
    }

    @com.byazt.od.st(st = {0, 1, 650, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st implements t {
        public float ix;
        public final AtomicBoolean l;
        public int m;
        public AtomicInteger re;
        public boolean sl;
        public float st;
        public int v;
        public final Map<Integer, C0261st> k = new HashMap();
        public int eb = 0;
        public AtomicBoolean mi = new AtomicBoolean(true);
        public int dm = 0;
        public String lg = f.R;
        public boolean t = true;

        @com.byazt.od.st(st = {0, 1, 650, 779})
        /* renamed from: com.byazt.qw.k$st$st, reason: collision with other inner class name */
        public static class C0261st {
            public com.byazt.mjh.ix eb;
            public float ix;
            public com.byazt.lr.l k;
            public boolean l;
            public v re;
            public float st;

            private C0261st() {
            }
        }

        public st(int i, int i2, boolean z, AtomicBoolean atomicBoolean) {
            this.m = i;
            this.v = i2;
            this.sl = z;
            this.l = atomicBoolean;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        
            if (r1 != 6) goto L67;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private boolean ix(com.byazt.lr.l r9, android.view.MotionEvent r10, com.byazt.mjh.ix r11, com.byazt.dn.v r12, boolean r13) {
            /*
                Method dump skipped, instructions count: 331
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.qw.k.st.ix(com.byazt.lr.l, android.view.MotionEvent, com.byazt.mjh.ix, com.byazt.dn.v, boolean):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        
            if (r0 != 3) goto L38;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private boolean l(com.byazt.lr.l r11, android.view.MotionEvent r12, com.byazt.mjh.ix r13, com.byazt.dn.v r14, boolean r15) {
            /*
                r10 = this;
                int r0 = r12.getAction()
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L88
                r3 = 0
                if (r0 == r2) goto L3e
                r4 = 2
                if (r0 == r4) goto L13
                r15 = 3
                if (r0 == r15) goto L3e
                goto L99
            L13:
                if (r15 == 0) goto L99
                java.util.concurrent.atomic.AtomicBoolean r15 = r10.l
                boolean r15 = r15.get()
                if (r15 != 0) goto L99
                float r8 = r12.getX()
                float r9 = r12.getY()
                float r12 = r10.st
                float r15 = r10.ix
                boolean r12 = r10.st(r8, r9, r12, r15)
                if (r12 == 0) goto L99
                if (r14 == 0) goto L99
                r10.st = r3
                r10.ix = r3
                r4 = r10
                r5 = r11
                r6 = r14
                r7 = r13
                boolean r11 = r4.st(r5, r6, r7, r8, r9)
                return r11
            L3e:
                java.util.concurrent.atomic.AtomicBoolean r15 = r10.l
                boolean r15 = r15.get()
                if (r15 == 0) goto L47
                return r2
            L47:
                float r8 = r12.getX()
                float r9 = r12.getY()
                int r12 = r10.eb
                if (r12 != 0) goto L66
                if (r14 == 0) goto L66
                java.util.concurrent.atomic.AtomicBoolean r12 = r10.l
                boolean r12 = r12.get()
                if (r12 != 0) goto L66
                r4 = r10
                r5 = r11
                r6 = r14
                r7 = r13
                boolean r11 = r4.st(r5, r6, r7, r8, r9)
                return r11
            L66:
                float r12 = r10.st
                float r15 = r10.ix
                boolean r12 = r10.st(r8, r9, r12, r15)
                if (r12 == 0) goto L87
                if (r14 == 0) goto L99
                java.util.concurrent.atomic.AtomicBoolean r12 = r10.l
                boolean r12 = r12.get()
                if (r12 != 0) goto L99
                r10.st = r3
                r10.ix = r3
                r4 = r10
                r5 = r11
                r6 = r14
                r7 = r13
                boolean r11 = r4.st(r5, r6, r7, r8, r9)
                return r11
            L87:
                return r1
            L88:
                java.util.concurrent.atomic.AtomicBoolean r11 = r10.l
                r11.set(r1)
                float r11 = r12.getX()
                r10.st = r11
                float r11 = r12.getY()
                r10.ix = r11
            L99:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.qw.k.st.l(com.byazt.lr.l, android.view.MotionEvent, com.byazt.mjh.ix, com.byazt.dn.v, boolean):boolean");
        }

        @Override // com.byazt.dn.t
        public void st(String str, Object obj) {
            try {
                if (str.hashCode() == 2001723438 && str.equals("lastEventInView")) {
                    this.t = ((Boolean) obj).booleanValue();
                }
            } catch (Exception unused) {
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r6.m == 1) goto L13;
         */
        @Override // com.byazt.dn.t
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean st(com.byazt.lr.l r7, android.view.MotionEvent r8, com.byazt.dn.v r9, com.byazt.mjh.ix r10, java.lang.String r11, int r12, java.util.concurrent.atomic.AtomicInteger r13, int r14, boolean r15) {
            /*
                r6 = this;
                r6.lg = r11
                r6.eb = r12
                r6.re = r13
                r6.dm = r14
                java.util.concurrent.atomic.AtomicBoolean r11 = r6.mi
                r11.set(r15)
                com.byazt.dn.re r11 = r10.lg()
                if (r11 == 0) goto L44
                java.util.List r12 = r11.ix()
                boolean r12 = r12.isEmpty()
                if (r12 != 0) goto L44
                java.util.List r11 = r11.ix()
                java.util.Iterator r11 = r11.iterator()
            L25:
                boolean r12 = r11.hasNext()
                if (r12 == 0) goto L44
                java.lang.Object r12 = r11.next()
                com.byazt.dn.re$st r12 = (com.byazt.dn.re.st) r12
                java.lang.String r12 = r12.ix()
                java.lang.String r13 = "convert"
                boolean r12 = android.text.TextUtils.equals(r12, r13)
                if (r12 == 0) goto L25
                int r11 = r6.m
                r12 = 1
                if (r11 != r12) goto L44
            L42:
                r5 = r12
                goto L46
            L44:
                r12 = 0
                goto L42
            L46:
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r10
                r4 = r9
                boolean r7 = r0.st(r1, r2, r3, r4, r5)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.qw.k.st.st(com.byazt.lr.l, android.view.MotionEvent, com.byazt.dn.v, com.byazt.mjh.ix, java.lang.String, int, java.util.concurrent.atomic.AtomicInteger, int, boolean):boolean");
        }

        public boolean st(com.byazt.lr.l lVar, MotionEvent motionEvent, com.byazt.mjh.ix ixVar, v vVar, boolean z) {
            if (this.sl) {
                return ix(lVar, motionEvent, ixVar, vVar, z);
            }
            return l(lVar, motionEvent, ixVar, vVar, z);
        }

        private boolean st(View view, float f, float f2) {
            return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
        }

        private boolean st(com.byazt.lr.l lVar, v vVar, com.byazt.mjh.ix ixVar, float f, float f2) {
            AtomicInteger atomicInteger = this.re;
            if ((atomicInteger != null && atomicInteger.get() <= 0) || !this.mi.get()) {
                return false;
            }
            if (this.dm == 1 && (!st(lVar.lg(), f, f2) || !this.t)) {
                return false;
            }
            this.l.set(true);
            vVar.st(lVar, ixVar.mi(), ixVar.lg().ix());
            AtomicInteger atomicInteger2 = this.re;
            if (atomicInteger2 != null && atomicInteger2.get() != Integer.MAX_VALUE) {
                this.re.decrementAndGet();
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private boolean st(float f, float f2, float f3, float f4) {
            char c;
            int ix = dm.ix(jf.getContext(), f - f3);
            int ix2 = dm.ix(jf.getContext(), f2 - f4);
            String str = this.lg;
            switch (str.hashCode()) {
                case 3739:
                    if (str.equals(f.R)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3317767:
                    if (str.equals(TtmlNode.LEFT)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                ix = -ix2;
            } else if (c == 1) {
                ix = ix2;
            } else if (c == 2) {
                ix = -ix;
            } else if (c != 3) {
                ix = (int) Math.abs(Math.sqrt(Math.pow(ix, 2.0d) + Math.pow(ix2, 2.0d)));
            }
            int i = this.v;
            return i >= 0 ? ix >= i : ix >= this.eb;
        }
    }

    @com.byazt.od.st(st = {0, 1, 650, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix implements ax, lg.st {
        public final AtomicBoolean dm;
        public com.byazt.lr.l eb;
        public float ix;
        public final int k;
        public boolean l;
        public final Handler lg = new lg(Looper.getMainLooper(), this);
        public v mi;
        public com.byazt.mjh.ix re;
        public float st;

        public ix(int i, AtomicBoolean atomicBoolean) {
            this.k = i;
            this.dm = atomicBoolean;
        }

        @Override // com.byazt.dn.ax
        public boolean st(com.byazt.lr.l lVar, MotionEvent motionEvent, v vVar, com.byazt.mjh.ix ixVar) {
            boolean z;
            com.byazt.dn.re lg = ixVar.lg();
            if (lg != null && !lg.ix().isEmpty()) {
                Iterator<re.st> it = lg.ix().iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().ix(), "convert")) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            return st(lVar, motionEvent, ixVar, vVar, z);
        }

        public boolean st(com.byazt.lr.l lVar, MotionEvent motionEvent, com.byazt.mjh.ix ixVar, v vVar, boolean z) {
            int i;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        if (Math.abs(rawX - this.st) >= 15.0f || Math.abs(rawY - this.ix) >= 15.0f) {
                            this.l = true;
                        }
                    } else if (action == 3) {
                        this.l = false;
                    }
                }
                this.lg.removeMessages(1);
                this.eb = null;
                this.re = null;
                this.mi = null;
                if (this.l) {
                    this.l = false;
                    this.st = 0.0f;
                    this.ix = 0.0f;
                    return false;
                }
                float rawX2 = motionEvent.getRawX();
                float rawY2 = motionEvent.getRawY();
                if (Math.abs(rawX2 - this.st) < 15.0f && Math.abs(rawY2 - this.ix) < 15.0f) {
                    if (!this.dm.get()) {
                        this.dm.set(true);
                        if (vVar != null) {
                            vVar.st(lVar, ixVar.mi(), ixVar.lg().ix());
                            this.st = 0.0f;
                            this.ix = 0.0f;
                            return true;
                        }
                    }
                } else {
                    this.l = false;
                    return false;
                }
            } else {
                this.dm.set(false);
                this.st = motionEvent.getRawX();
                this.ix = motionEvent.getRawY();
                this.eb = lVar;
                this.re = ixVar;
                this.mi = vVar;
                if (z && (i = this.k) > 0) {
                    this.lg.sendEmptyMessageDelayed(1, i);
                }
            }
            return true;
        }

        @Override // com.byazt.brl.lg.st
        public void st(Message message) {
            if (this.mi == null || this.eb == null || this.re == null || this.l) {
                return;
            }
            if (!this.dm.get()) {
                this.dm.set(true);
                this.mi.st(this.eb, this.re.mi(), this.re.lg().ix());
            }
            this.eb = null;
            this.re = null;
            this.mi = null;
        }
    }
}
