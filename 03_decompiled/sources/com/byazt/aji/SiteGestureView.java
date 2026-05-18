package com.byazt.aji;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.iv.tp;
import com.byazt.tmb.au;
import com.byazt.tmb.x;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 1496})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SiteGestureView extends View {
    public float eb;
    public au ix;
    public float k;
    public float l;
    public long mi;
    public float re;
    public i st;

    public SiteGestureView(Context context, au auVar, i iVar) {
        super(context);
        this.ix = auVar;
        this.st = iVar;
        setTag(2097610717, "click");
    }

    private void ix(int i, MotionEvent motionEvent) {
        int[] st = tp.st(this);
        com.byazt.tmb.x st2 = new x.st().st("express_gesture_view").k(this.eb).l(this.re).ix(motionEvent.getRawX()).st(motionEvent.getRawY()).ix(this.mi).l(getWidth()).k(getHeight()).st(st == null ? 0 : st[0]).ix(st != null ? st[1] : 0).st(true).st(System.currentTimeMillis()).st();
        this.ix.st(i);
        this.st.st(this, 1, st2, this.ix);
    }

    private boolean st(int i, MotionEvent motionEvent) {
        if (this.ix.st() == 1 && this.st.st()) {
            com.byazt.hd.ax.st("xdy", i + " ad");
            this.st.st(motionEvent);
            return false;
        }
        com.byazt.hd.ax.st("xdy", i + " site");
        ix(i, motionEvent);
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.l = tp.k(getContext(), motionEvent.getX());
            this.k = tp.k(getContext(), motionEvent.getY());
            this.eb = motionEvent.getRawX();
            this.re = motionEvent.getRawY();
            this.mi = System.currentTimeMillis();
            this.st.st(motionEvent);
            if (this.ix.ix() == -1) {
                com.byazt.hd.ax.st("xdy", "nt ad");
                return false;
            }
            if (!this.st.l()) {
                com.byazt.hd.ax.st("xdy", "un ad");
                return false;
            }
        } else {
            if (action == 1) {
                this.st.ix();
                float k = tp.k(getContext(), motionEvent.getX());
                float k2 = tp.k(getContext(), motionEvent.getY());
                if (this.ix.l() == 0.0d) {
                    com.byazt.hd.ax.st("xdy", "nh g");
                    ix(-1, motionEvent);
                    return true;
                }
                float f = k - this.l;
                float f2 = k2 - this.k;
                float abs = Math.abs(f);
                float abs2 = Math.abs(f2);
                if (abs <= 3.0f && abs2 <= 3.0f) {
                    com.byazt.hd.ax.st("xdy", "c ad");
                    this.st.st(motionEvent);
                    return true;
                }
                double l = this.ix.l();
                int k3 = this.ix.k();
                if (abs > abs2) {
                    if (abs > l) {
                        long j = k3;
                        if (com.byazt.sp.ix.st(j, 2L) && f < 0.0f) {
                            return st(2, motionEvent);
                        }
                        if (com.byazt.sp.ix.st(j, 4L) && f > 0.0f) {
                            return st(4, motionEvent);
                        }
                    }
                } else if (abs2 > l) {
                    long j2 = k3;
                    if (com.byazt.sp.ix.st(j2, 8L) && f2 < 0.0f) {
                        return st(8, motionEvent);
                    }
                    if (com.byazt.sp.ix.st(j2, 16L) && f2 > 0.0f) {
                        return st(16, motionEvent);
                    }
                }
                return false;
            }
            if (action == 3) {
                com.byazt.hd.ax.st("xdy", "gesture cancel");
            }
        }
        return true;
    }
}
