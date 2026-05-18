package com.byazt.li;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class dm {
    public final Rect ix;
    public int l;
    public final RecyclerView.lg st;

    public abstract int dm();

    public abstract int eb();

    public abstract int eb(View view);

    public int ix() {
        if (Integer.MIN_VALUE == this.l) {
            return 0;
        }
        return re() - this.l;
    }

    public abstract int ix(View view);

    public abstract int k();

    public abstract int k(View view);

    public abstract int l();

    public abstract int l(View view);

    public abstract int mi();

    public abstract int re();

    public abstract int re(View view);

    public abstract int st(View view);

    public void st() {
        this.l = re();
    }

    public abstract void st(int i);

    private dm(RecyclerView.lg lgVar) {
        this.l = Integer.MIN_VALUE;
        this.ix = new Rect();
        this.st = lgVar;
    }

    public static dm ix(RecyclerView.lg lgVar) {
        return new dm(lgVar) { // from class: com.byazt.li.dm.2
            @Override // com.byazt.li.dm
            public int dm() {
                return this.st.jf();
            }

            @Override // com.byazt.li.dm
            public int eb() {
                return this.st.p();
            }

            @Override // com.byazt.li.dm
            public int ix(View view) {
                return this.st.m(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).bottomMargin;
            }

            @Override // com.byazt.li.dm
            public int k() {
                return this.st.p() - this.st.gi();
            }

            @Override // com.byazt.li.dm
            public int l() {
                return this.st.c();
            }

            @Override // com.byazt.li.dm
            public int mi() {
                return this.st.gi();
            }

            @Override // com.byazt.li.dm
            public int re(View view) {
                RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                return this.st.eb(view) + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
            }

            @Override // com.byazt.li.dm
            public void st(int i) {
                this.st.m(i);
            }

            @Override // com.byazt.li.dm
            public int eb(View view) {
                RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                return this.st.re(view) + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
            }

            @Override // com.byazt.li.dm
            public int k(View view) {
                this.st.st(view, true, this.ix);
                return this.ix.top;
            }

            @Override // com.byazt.li.dm
            public int l(View view) {
                this.st.st(view, true, this.ix);
                return this.ix.bottom;
            }

            @Override // com.byazt.li.dm
            public int st(View view) {
                return this.st.dm(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).topMargin;
            }

            @Override // com.byazt.li.dm
            public int re() {
                return (this.st.p() - this.st.c()) - this.st.gi();
            }
        };
    }

    public static dm st(RecyclerView.lg lgVar, int i) {
        if (i == 0) {
            return st(lgVar);
        }
        if (i == 1) {
            return ix(lgVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static dm st(RecyclerView.lg lgVar) {
        return new dm(lgVar) { // from class: com.byazt.li.dm.1
            @Override // com.byazt.li.dm
            public int dm() {
                return this.st.g();
            }

            @Override // com.byazt.li.dm
            public int eb() {
                return this.st.i();
            }

            @Override // com.byazt.li.dm
            public int ix(View view) {
                return this.st.lg(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).rightMargin;
            }

            @Override // com.byazt.li.dm
            public int k() {
                return this.st.i() - this.st.dw();
            }

            @Override // com.byazt.li.dm
            public int l() {
                return this.st.x();
            }

            @Override // com.byazt.li.dm
            public int mi() {
                return this.st.dw();
            }

            @Override // com.byazt.li.dm
            public int re(View view) {
                RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                return this.st.re(view) + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
            }

            @Override // com.byazt.li.dm
            public void st(int i) {
                this.st.lg(i);
            }

            @Override // com.byazt.li.dm
            public int eb(View view) {
                RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                return this.st.eb(view) + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
            }

            @Override // com.byazt.li.dm
            public int k(View view) {
                this.st.st(view, true, this.ix);
                return this.ix.left;
            }

            @Override // com.byazt.li.dm
            public int l(View view) {
                this.st.st(view, true, this.ix);
                return this.ix.right;
            }

            @Override // com.byazt.li.dm
            public int st(View view) {
                return this.st.mi(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).leftMargin;
            }

            @Override // com.byazt.li.dm
            public int re() {
                return (this.st.i() - this.st.x()) - this.st.dw();
            }
        };
    }
}
