package com.byazt.li;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.common.SocializeConstants;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends RecyclerView.lg implements RecyclerView.q.ix {
    public int c;
    public int eb;
    public l f;
    public boolean g;
    public boolean i;
    public dm ix;
    public boolean jf;
    public int k;
    public boolean l;
    public final st mi;
    public boolean p;
    public boolean q;
    public k re;
    public int st;
    public final ix x;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 789})
    public static class ix {
        public boolean ix;
        public boolean k;
        public boolean l;
        public int st;

        public void st() {
            this.st = 0;
            this.ix = false;
            this.l = false;
            this.k = false;
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2338})
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new Parcelable.Creator<k>() { // from class: com.byazt.li.eb.k.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i) {
                return new k[i];
            }
        };
        public int ix;
        public boolean l;
        public int st;

        public k() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void ix() {
            this.st = -1;
        }

        public boolean st() {
            return this.st >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.st);
            parcel.writeInt(this.ix);
            parcel.writeInt(this.l ? 1 : 0);
        }

        public k(Parcel parcel) {
            this.st = parcel.readInt();
            this.ix = parcel.readInt();
            this.l = parcel.readInt() == 1;
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2323})
    public static class l {
        public int eb;
        public int ix;
        public int k;
        public int l;
        public int m;
        public int mi;
        public int re;
        public boolean sl;
        public boolean st = true;
        public int dm = 0;
        public boolean lg = false;
        public List<RecyclerView.p> v = null;

        private View ix() {
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                View view = this.v.get(i).st;
                RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                if (!mVar.ix() && this.k == mVar.k()) {
                    st(view);
                    return view;
                }
            }
            return null;
        }

        public boolean st(RecyclerView.g gVar) {
            int i = this.k;
            return i >= 0 && i < gVar.k();
        }

        public View st(RecyclerView.e eVar) {
            if (this.v != null) {
                return ix();
            }
            View ix = eVar.ix(this.k);
            this.k += this.eb;
            return ix;
        }

        public View ix(View view) {
            int k;
            int size = this.v.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.v.get(i2).st;
                RecyclerView.m mVar = (RecyclerView.m) view3.getLayoutParams();
                if (view3 != view && !mVar.ix() && (k = (mVar.k() - this.k) * this.eb) >= 0 && k < i) {
                    view2 = view3;
                    if (k == 0) {
                        break;
                    }
                    i = k;
                }
            }
            return view2;
        }

        public void st() {
            st((View) null);
        }

        public void st(View view) {
            View ix = ix(view);
            if (ix == null) {
                this.k = -1;
            } else {
                this.k = ((RecyclerView.m) ix.getLayoutParams()).k();
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 163})
    public static class st {
        public boolean eb;
        public int ix;
        public boolean k;
        public int l;
        public dm st;

        public st() {
            st();
        }

        public void ix() {
            this.l = this.k ? this.st.k() : this.st.l();
        }

        public void st() {
            this.ix = -1;
            this.l = Integer.MIN_VALUE;
            this.k = false;
            this.eb = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.ix + ", mCoordinate=" + this.l + ", mLayoutFromEnd=" + this.k + ", mValid=" + this.eb + '}';
        }

        public void ix(View view, int i) {
            if (this.k) {
                this.l = this.st.ix(view) + this.st.ix();
            } else {
                this.l = this.st.st(view);
            }
            this.ix = i;
        }

        public boolean st(View view, RecyclerView.g gVar) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            return !mVar.ix() && mVar.k() >= 0 && mVar.k() < gVar.k();
        }

        public void st(View view, int i) {
            int ix = this.st.ix();
            if (ix >= 0) {
                ix(view, i);
                return;
            }
            this.ix = i;
            if (this.k) {
                int k = (this.st.k() - ix) - this.st.ix(view);
                this.l = this.st.k() - k;
                if (k > 0) {
                    int eb = this.l - this.st.eb(view);
                    int l = this.st.l();
                    int min = eb - (l + Math.min(this.st.st(view) - l, 0));
                    if (min < 0) {
                        this.l += Math.min(k, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int st = this.st.st(view);
            int l2 = st - this.st.l();
            this.l = st;
            if (l2 > 0) {
                int k2 = (this.st.k() - Math.min(0, (this.st.k() - ix) - this.st.ix(view))) - (st + this.st.eb(view));
                if (k2 < 0) {
                    this.l -= Math.min(l2, -k2);
                }
            }
        }
    }

    public eb(Context context) {
        this(context, 1, false);
    }

    private View by() {
        return dm(this.l ? 0 : q() - 1);
    }

    private int lg(RecyclerView.g gVar) {
        if (q() == 0) {
            return 0;
        }
        re();
        return m.st(gVar, this.ix, st(!this.i, true), ix(!this.i, true), this, this.i, this.l);
    }

    private int m(RecyclerView.g gVar) {
        if (q() == 0) {
            return 0;
        }
        re();
        return m.st(gVar, this.ix, st(!this.i, true), ix(!this.i, true), this, this.i);
    }

    private void mi(int i, int i2) {
        this.f.l = i2 - this.ix.l();
        l lVar = this.f;
        lVar.k = i;
        lVar.eb = this.l ? 1 : -1;
        lVar.re = -1;
        lVar.ix = i2;
        lVar.mi = Integer.MIN_VALUE;
    }

    private void re(int i, int i2) {
        this.f.l = this.ix.k() - i2;
        l lVar = this.f;
        lVar.eb = this.l ? -1 : 1;
        lVar.k = i;
        lVar.re = 1;
        lVar.ix = i2;
        lVar.mi = Integer.MIN_VALUE;
    }

    private View ut() {
        return dm(this.l ? q() - 1 : 0);
    }

    private int v(RecyclerView.g gVar) {
        if (q() == 0) {
            return 0;
        }
        re();
        return m.ix(gVar, this.ix, st(!this.i, true), ix(!this.i, true), this, this.i);
    }

    private void vr() {
        if (this.st == 1 || !eb()) {
            this.l = this.g;
        } else {
            this.l = !this.g;
        }
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int dm(RecyclerView.g gVar) {
        return v(gVar);
    }

    public boolean eb() {
        return iy() == 1;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public RecyclerView.m ix() {
        return new RecyclerView.m(-2, -2);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public boolean k() {
        return this.st == 1;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public boolean l() {
        return this.st == 0;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public boolean sl() {
        return this.re == null && this.q == this.jf;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public boolean st() {
        return true;
    }

    public eb(Context context, int i, boolean z) {
        this.st = 1;
        this.g = false;
        this.l = false;
        this.jf = false;
        this.i = true;
        this.k = -1;
        this.eb = Integer.MIN_VALUE;
        this.re = null;
        this.mi = new st();
        this.x = new ix();
        this.c = 2;
        st(i);
        st(z);
    }

    public boolean dm() {
        return this.ix.dm() == 0 && this.ix.eb() == 0;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int eb(RecyclerView.g gVar) {
        return m(gVar);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public View ix(int i) {
        int q = q();
        if (q == 0) {
            return null;
        }
        int k2 = i - k(dm(0));
        if (k2 >= 0 && k2 < q) {
            View dm = dm(k2);
            if (k(dm) == i) {
                return dm;
            }
        }
        return super.ix(i);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void k(int i) {
        this.k = i;
        this.eb = Integer.MIN_VALUE;
        k kVar = this.re;
        if (kVar != null) {
            kVar.ix();
        }
        t();
    }

    @Override // com.byazt.li.RecyclerView.q.ix
    public PointF l(int i) {
        if (q() == 0) {
            return null;
        }
        int i2 = (i < k(dm(0))) != this.l ? -1 : 1;
        return this.st == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void st(RecyclerView recyclerView, RecyclerView.e eVar) {
        super.st(recyclerView, eVar);
        if (this.p) {
            l(eVar);
            eVar.st();
        }
    }

    private View dm(RecyclerView.e eVar, RecyclerView.g gVar) {
        return st(0, q());
    }

    public int eb(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.st == 1) ? 1 : Integer.MIN_VALUE : this.st == 0 ? 1 : Integer.MIN_VALUE : this.st == 1 ? -1 : Integer.MIN_VALUE : this.st == 0 ? -1 : Integer.MIN_VALUE : (this.st != 1 && eb()) ? -1 : 1 : (this.st != 1 && eb()) ? 1 : -1;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public boolean lg() {
        return (jf() == 1073741824 || g() == 1073741824 || !y()) ? false : true;
    }

    public int m() {
        View st2 = st(0, q(), false, true);
        if (st2 == null) {
            return -1;
        }
        return k(st2);
    }

    public int v() {
        View st2 = st(q() - 1, -1, false, true);
        if (st2 == null) {
            return -1;
        }
        return k(st2);
    }

    private View lg(RecyclerView.e eVar, RecyclerView.g gVar) {
        return st(q() - 1, -1);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int l(RecyclerView.g gVar) {
        return lg(gVar);
    }

    public void st(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:".concat(String.valueOf(i)));
        }
        st((String) null);
        if (i != this.st || this.ix == null) {
            dm st2 = dm.st(this, i);
            this.ix = st2;
            this.mi.st = st2;
            this.st = i;
            t();
        }
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void ix(RecyclerView.g gVar) {
        super.ix(gVar);
        this.re = null;
        this.k = -1;
        this.eb = Integer.MIN_VALUE;
        this.mi.st();
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int k(RecyclerView.g gVar) {
        return lg(gVar);
    }

    public int l(int i, RecyclerView.e eVar, RecyclerView.g gVar) {
        if (q() == 0 || i == 0) {
            return 0;
        }
        this.f.st = true;
        re();
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        st(i2, abs, true, gVar);
        l lVar = this.f;
        int st2 = lVar.mi + st(eVar, lVar, gVar, false);
        if (st2 < 0) {
            return 0;
        }
        if (abs > st2) {
            i = i2 * st2;
        }
        this.ix.st(-i);
        this.f.m = i;
        return i;
    }

    public l mi() {
        return new l();
    }

    public void re() {
        if (this.f == null) {
            this.f = mi();
        }
    }

    private View k(RecyclerView.e eVar, RecyclerView.g gVar) {
        return st(eVar, gVar, 0, q(), gVar.k());
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int mi(RecyclerView.g gVar) {
        return v(gVar);
    }

    private View mi(RecyclerView.e eVar, RecyclerView.g gVar) {
        return this.l ? lg(eVar, gVar) : dm(eVar, gVar);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int re(RecyclerView.g gVar) {
        return m(gVar);
    }

    private View re(RecyclerView.e eVar, RecyclerView.g gVar) {
        return this.l ? dm(eVar, gVar) : lg(eVar, gVar);
    }

    private View eb(RecyclerView.e eVar, RecyclerView.g gVar) {
        return st(eVar, gVar, q() - 1, -1, gVar.k());
    }

    private void ix(RecyclerView.e eVar, RecyclerView.g gVar, int i, int i2) {
        if (!gVar.ix() || q() == 0 || gVar.st() || !sl()) {
            return;
        }
        List<RecyclerView.p> l2 = eVar.l();
        int size = l2.size();
        int k2 = k(dm(0));
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.p pVar = l2.get(i5);
            if (!pVar.iy()) {
                if ((pVar.k() < k2) != this.l) {
                    i3 += this.ix.eb(pVar.st);
                } else {
                    i4 += this.ix.eb(pVar.st);
                }
            }
        }
        this.f.v = l2;
        if (i3 > 0) {
            mi(k(ut()), i);
            l lVar = this.f;
            lVar.dm = i3;
            lVar.l = 0;
            lVar.st();
            st(eVar, this.f, gVar, false);
        }
        if (i4 > 0) {
            re(k(by()), i2);
            l lVar2 = this.f;
            lVar2.dm = i4;
            lVar2.l = 0;
            lVar2.st();
            st(eVar, this.f, gVar, false);
        }
        this.f.v = null;
    }

    public void st(boolean z) {
        st((String) null);
        if (z != this.g) {
            this.g = z;
            t();
        }
    }

    private View l(RecyclerView.e eVar, RecyclerView.g gVar) {
        return this.l ? eb(eVar, gVar) : k(eVar, gVar);
    }

    public int st(RecyclerView.g gVar) {
        if (gVar.l()) {
            return this.ix.re();
        }
        return 0;
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void st(RecyclerView recyclerView, RecyclerView.g gVar, int i) {
        re reVar = new re(recyclerView.getContext());
        reVar.l(i);
        st(reVar);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void st(RecyclerView.e eVar, RecyclerView.g gVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int st2;
        int i6;
        View ix2;
        int st3;
        int i7;
        if ((this.re != null || this.k != -1) && gVar.k() == 0) {
            l(eVar);
            return;
        }
        k kVar = this.re;
        if (kVar != null && kVar.st()) {
            this.k = this.re.st;
        }
        re();
        this.f.st = false;
        vr();
        View qj = qj();
        st stVar = this.mi;
        if (stVar.eb && this.k == -1 && this.re == null) {
            if (qj != null && (this.ix.st(qj) >= this.ix.k() || this.ix.ix(qj) <= this.ix.l())) {
                this.mi.st(qj, k(qj));
            }
        } else {
            stVar.st();
            st stVar2 = this.mi;
            stVar2.k = this.l ^ this.jf;
            st(eVar, gVar, stVar2);
            this.mi.eb = true;
        }
        int st4 = st(gVar);
        if (this.f.m >= 0) {
            i = st4;
            st4 = 0;
        } else {
            i = 0;
        }
        int l2 = st4 + this.ix.l();
        int mi = i + this.ix.mi();
        if (gVar.st() && (i6 = this.k) != -1 && this.eb != Integer.MIN_VALUE && (ix2 = ix(i6)) != null) {
            if (this.l) {
                i7 = this.ix.k() - this.ix.ix(ix2);
                st3 = this.eb;
            } else {
                st3 = this.ix.st(ix2) - this.ix.l();
                i7 = this.eb;
            }
            int i8 = i7 - st3;
            if (i8 > 0) {
                l2 += i8;
            } else {
                mi -= i8;
            }
        }
        st(eVar);
        this.f.sl = dm();
        this.f.lg = gVar.st();
        st stVar3 = this.mi;
        if (stVar3.k) {
            ix(stVar3);
            l lVar = this.f;
            lVar.dm = l2;
            st(eVar, lVar, gVar, false);
            l lVar2 = this.f;
            i3 = lVar2.ix;
            int i9 = lVar2.k;
            int i10 = lVar2.l;
            if (i10 > 0) {
                mi += i10;
            }
            st(this.mi);
            l lVar3 = this.f;
            lVar3.dm = mi;
            lVar3.k += lVar3.eb;
            st(eVar, lVar3, gVar, false);
            l lVar4 = this.f;
            i2 = lVar4.ix;
            int i11 = lVar4.l;
            if (i11 > 0) {
                mi(i9, i3);
                l lVar5 = this.f;
                lVar5.dm = i11;
                st(eVar, lVar5, gVar, false);
                i3 = this.f.ix;
            }
        } else {
            st(stVar3);
            l lVar6 = this.f;
            lVar6.dm = mi;
            st(eVar, lVar6, gVar, false);
            l lVar7 = this.f;
            i2 = lVar7.ix;
            int i12 = lVar7.k;
            int i13 = lVar7.l;
            if (i13 > 0) {
                l2 += i13;
            }
            ix(this.mi);
            l lVar8 = this.f;
            lVar8.dm = l2;
            lVar8.k += lVar8.eb;
            st(eVar, lVar8, gVar, false);
            l lVar9 = this.f;
            i3 = lVar9.ix;
            int i14 = lVar9.l;
            if (i14 > 0) {
                re(i12, i2);
                l lVar10 = this.f;
                lVar10.dm = i14;
                st(eVar, lVar10, gVar, false);
                i2 = this.f.ix;
            }
        }
        if (q() > 0) {
            if (this.l ^ this.jf) {
                int st5 = st(i2, eVar, gVar, true);
                i4 = i3 + st5;
                i5 = i2 + st5;
                st2 = ix(i4, eVar, gVar, false);
            } else {
                int ix3 = ix(i3, eVar, gVar, true);
                i4 = i3 + ix3;
                i5 = i2 + ix3;
                st2 = st(i5, eVar, gVar, false);
            }
            i3 = i4 + st2;
            i2 = i5 + st2;
        }
        ix(eVar, gVar, i3, i2);
        if (!gVar.st()) {
            this.ix.st();
        } else {
            this.mi.st();
        }
        this.q = this.jf;
    }

    private boolean ix(RecyclerView.e eVar, RecyclerView.g gVar, st stVar) {
        if (q() == 0) {
            return false;
        }
        View qj = qj();
        if (qj != null && stVar.st(qj, gVar)) {
            stVar.st(qj, k(qj));
            return true;
        }
        if (this.q != this.jf) {
            return false;
        }
        View ix2 = stVar.k ? ix(eVar, gVar) : l(eVar, gVar);
        if (ix2 == null) {
            return false;
        }
        stVar.ix(ix2, k(ix2));
        if (!gVar.st() && sl() && (this.ix.st(ix2) >= this.ix.k() || this.ix.ix(ix2) < this.ix.l())) {
            stVar.l = stVar.k ? this.ix.k() : this.ix.l();
        }
        return true;
    }

    private int ix(int i, RecyclerView.e eVar, RecyclerView.g gVar, boolean z) {
        int l2;
        int l3 = i - this.ix.l();
        if (l3 <= 0) {
            return 0;
        }
        int i2 = -l(l3, eVar, gVar);
        int i3 = i + i2;
        if (!z || (l2 = i3 - this.ix.l()) <= 0) {
            return i2;
        }
        this.ix.st(-l2);
        return i2 - l2;
    }

    private void ix(st stVar) {
        mi(stVar.ix, stVar.l);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int ix(int i, RecyclerView.e eVar, RecyclerView.g gVar) {
        if (this.st == 0) {
            return 0;
        }
        return l(i, eVar, gVar);
    }

    private void ix(RecyclerView.e eVar, int i) {
        int q = q();
        if (i >= 0) {
            int eb = this.ix.eb() - i;
            if (this.l) {
                for (int i2 = 0; i2 < q; i2++) {
                    View dm = dm(i2);
                    if (this.ix.st(dm) < eb || this.ix.k(dm) < eb) {
                        st(eVar, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = q - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View dm2 = dm(i4);
                if (this.ix.st(dm2) < eb || this.ix.k(dm2) < eb) {
                    st(eVar, i3, i4);
                    return;
                }
            }
        }
    }

    private View ix(boolean z, boolean z2) {
        int q;
        int i;
        if (this.l) {
            q = 0;
            i = q();
        } else {
            q = q() - 1;
            i = -1;
        }
        return st(q, i, z, z2);
    }

    private View ix(RecyclerView.e eVar, RecyclerView.g gVar) {
        return this.l ? k(eVar, gVar) : eb(eVar, gVar);
    }

    private void st(RecyclerView.e eVar, RecyclerView.g gVar, st stVar) {
        if (st(gVar, stVar) || ix(eVar, gVar, stVar)) {
            return;
        }
        stVar.ix();
        stVar.ix = this.jf ? gVar.k() - 1 : 0;
    }

    private boolean st(RecyclerView.g gVar, st stVar) {
        int i;
        if (!gVar.st() && (i = this.k) != -1) {
            if (i >= 0 && i < gVar.k()) {
                stVar.ix = this.k;
                k kVar = this.re;
                if (kVar != null && kVar.st()) {
                    boolean z = this.re.l;
                    stVar.k = z;
                    if (z) {
                        stVar.l = this.ix.k() - this.re.ix;
                    } else {
                        stVar.l = this.ix.l() + this.re.ix;
                    }
                    return true;
                }
                if (this.eb == Integer.MIN_VALUE) {
                    View ix2 = ix(this.k);
                    if (ix2 != null) {
                        if (this.ix.eb(ix2) > this.ix.re()) {
                            stVar.ix();
                            return true;
                        }
                        if (this.ix.st(ix2) - this.ix.l() < 0) {
                            stVar.l = this.ix.l();
                            stVar.k = false;
                            return true;
                        }
                        if (this.ix.k() - this.ix.ix(ix2) < 0) {
                            stVar.l = this.ix.k();
                            stVar.k = true;
                            return true;
                        }
                        stVar.l = stVar.k ? this.ix.ix(ix2) + this.ix.ix() : this.ix.st(ix2);
                    } else {
                        if (q() > 0) {
                            stVar.k = (this.k < k(dm(0))) == this.l;
                        }
                        stVar.ix();
                    }
                    return true;
                }
                boolean z2 = this.l;
                stVar.k = z2;
                if (z2) {
                    stVar.l = this.ix.k() - this.eb;
                } else {
                    stVar.l = this.ix.l() + this.eb;
                }
                return true;
            }
            this.k = -1;
            this.eb = Integer.MIN_VALUE;
        }
        return false;
    }

    private int st(int i, RecyclerView.e eVar, RecyclerView.g gVar, boolean z) {
        int k2;
        int k3 = this.ix.k() - i;
        if (k3 <= 0) {
            return 0;
        }
        int i2 = -l(-k3, eVar, gVar);
        int i3 = i + i2;
        if (!z || (k2 = this.ix.k() - i3) <= 0) {
            return i2;
        }
        this.ix.st(k2);
        return k2 + i2;
    }

    private void st(st stVar) {
        re(stVar.ix, stVar.l);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public int st(int i, RecyclerView.e eVar, RecyclerView.g gVar) {
        if (this.st == 1) {
            return 0;
        }
        return l(i, eVar, gVar);
    }

    private void st(int i, int i2, boolean z, RecyclerView.g gVar) {
        int l2;
        this.f.sl = dm();
        this.f.dm = st(gVar);
        l lVar = this.f;
        lVar.re = i;
        if (i == 1) {
            lVar.dm += this.ix.mi();
            View by = by();
            l lVar2 = this.f;
            lVar2.eb = this.l ? -1 : 1;
            int k2 = k(by);
            l lVar3 = this.f;
            lVar2.k = k2 + lVar3.eb;
            lVar3.ix = this.ix.ix(by);
            l2 = this.ix.ix(by) - this.ix.k();
        } else {
            View ut = ut();
            this.f.dm += this.ix.l();
            l lVar4 = this.f;
            lVar4.eb = this.l ? 1 : -1;
            int k3 = k(ut);
            l lVar5 = this.f;
            lVar4.k = k3 + lVar5.eb;
            lVar5.ix = this.ix.st(ut);
            l2 = (-this.ix.st(ut)) + this.ix.l();
        }
        l lVar6 = this.f;
        lVar6.l = i2;
        if (z) {
            lVar6.l = i2 - l2;
        }
        lVar6.mi = l2;
    }

    public void st(RecyclerView.g gVar, l lVar, RecyclerView.lg.st stVar) {
        int i = lVar.k;
        if (i < 0 || i >= gVar.k()) {
            return;
        }
        stVar.ix(i, Math.max(0, lVar.mi));
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void st(int i, RecyclerView.lg.st stVar) {
        boolean z;
        int i2;
        k kVar = this.re;
        if (kVar != null && kVar.st()) {
            k kVar2 = this.re;
            z = kVar2.l;
            i2 = kVar2.st;
        } else {
            vr();
            z = this.l;
            i2 = this.k;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.c && i2 >= 0 && i2 < i; i4++) {
            stVar.ix(i2, 0);
            i2 += i3;
        }
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void st(int i, int i2, RecyclerView.g gVar, RecyclerView.lg.st stVar) {
        if (this.st != 0) {
            i = i2;
        }
        if (q() == 0 || i == 0) {
            return;
        }
        re();
        st(i > 0 ? 1 : -1, Math.abs(i), true, gVar);
        st(gVar, this.f, stVar);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void st(String str) {
        if (this.re == null) {
            super.st(str);
        }
    }

    private void st(RecyclerView.e eVar, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    st(i, eVar);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    st(i3, eVar);
                }
            }
        }
    }

    private void st(RecyclerView.e eVar, int i) {
        if (i >= 0) {
            int q = q();
            if (!this.l) {
                for (int i2 = 0; i2 < q; i2++) {
                    View dm = dm(i2);
                    if (this.ix.ix(dm) > i || this.ix.l(dm) > i) {
                        st(eVar, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = q - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View dm2 = dm(i4);
                if (this.ix.ix(dm2) > i || this.ix.l(dm2) > i) {
                    st(eVar, i3, i4);
                    return;
                }
            }
        }
    }

    private void st(RecyclerView.e eVar, l lVar) {
        if (!lVar.st || lVar.sl) {
            return;
        }
        if (lVar.re == -1) {
            ix(eVar, lVar.mi);
        } else {
            st(eVar, lVar.mi);
        }
    }

    public int st(RecyclerView.e eVar, l lVar, RecyclerView.g gVar, boolean z) {
        int i = lVar.l;
        int i2 = lVar.mi;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                lVar.mi = i2 + i;
            }
            st(eVar, lVar);
        }
        int i3 = lVar.l + lVar.dm;
        ix ixVar = this.x;
        while (true) {
            if ((!lVar.sl && i3 <= 0) || !lVar.st(gVar)) {
                break;
            }
            ixVar.st();
            st(eVar, gVar, lVar, ixVar);
            if (!ixVar.ix) {
                lVar.ix += ixVar.st * lVar.re;
                if (!ixVar.l || this.f.v != null || !gVar.st()) {
                    int i4 = lVar.l;
                    int i5 = ixVar.st;
                    lVar.l = i4 - i5;
                    i3 -= i5;
                }
                int i6 = lVar.mi;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + ixVar.st;
                    lVar.mi = i7;
                    int i8 = lVar.l;
                    if (i8 < 0) {
                        lVar.mi = i7 + i8;
                    }
                    st(eVar, lVar);
                }
                if (z && ixVar.k) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - lVar.l;
    }

    public void st(RecyclerView.e eVar, RecyclerView.g gVar, l lVar, ix ixVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int re;
        View st2 = lVar.st(eVar);
        if (st2 == null) {
            ixVar.ix = true;
            return;
        }
        RecyclerView.m mVar = (RecyclerView.m) st2.getLayoutParams();
        if (lVar.v == null) {
            if (this.l == (lVar.re == -1)) {
                ix(st2);
            } else {
                ix(st2, 0);
            }
        } else {
            if (this.l == (lVar.re == -1)) {
                st(st2);
            } else {
                st(st2, 0);
            }
        }
        st(st2, 0, 0);
        ixVar.st = this.ix.eb(st2);
        if (this.st == 1) {
            if (eb()) {
                re = i() - dw();
                i4 = re - this.ix.re(st2);
            } else {
                i4 = x();
                re = this.ix.re(st2) + i4;
            }
            if (lVar.re == -1) {
                int i5 = lVar.ix;
                i3 = i5;
                i2 = re;
                i = i5 - ixVar.st;
            } else {
                int i6 = lVar.ix;
                i = i6;
                i2 = re;
                i3 = ixVar.st + i6;
            }
        } else {
            int c = c();
            int re2 = this.ix.re(st2) + c;
            if (lVar.re == -1) {
                int i7 = lVar.ix;
                i2 = i7;
                i = c;
                i3 = re2;
                i4 = i7 - ixVar.st;
            } else {
                int i8 = lVar.ix;
                i = c;
                i2 = ixVar.st + i8;
                i3 = re2;
                i4 = i8;
            }
        }
        st(st2, i4, i, i2, i3);
        if (mVar.ix() || mVar.l()) {
            ixVar.l = true;
        }
        ixVar.k = st2.hasFocusable();
    }

    private View st(boolean z, boolean z2) {
        int i;
        int q;
        if (this.l) {
            i = q() - 1;
            q = -1;
        } else {
            i = 0;
            q = q();
        }
        return st(i, q, z, z2);
    }

    public View st(RecyclerView.e eVar, RecyclerView.g gVar, int i, int i2, int i3) {
        re();
        int l2 = this.ix.l();
        int k2 = this.ix.k();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View dm = dm(i);
            int k3 = k(dm);
            if (k3 >= 0 && k3 < i3) {
                if (((RecyclerView.m) dm.getLayoutParams()).ix()) {
                    if (view2 == null) {
                        view2 = dm;
                    }
                } else {
                    if (this.ix.st(dm) < k2 && this.ix.ix(dm) >= l2) {
                        return dm;
                    }
                    if (view == null) {
                        view = dm;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public View st(int i, int i2, boolean z, boolean z2) {
        re();
        return (this.st == 0 ? this.m : this.v).st(i, i2, z ? SocializeConstants.AUTH_EVENT : 320, z2 ? 320 : 0);
    }

    public View st(int i, int i2) {
        int i3;
        int i4;
        re();
        if (i2 > i || i2 < i) {
            if (this.ix.st(dm(i)) < this.ix.l()) {
                i3 = 16644;
                i4 = 16388;
            } else {
                i3 = 4161;
                i4 = 4097;
            }
            return (this.st == 0 ? this.m : this.v).st(i, i2, i3, i4);
        }
        return dm(i);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public View st(View view, int i, RecyclerView.e eVar, RecyclerView.g gVar) {
        int eb;
        View re;
        View by;
        vr();
        if (q() == 0 || (eb = eb(i)) == Integer.MIN_VALUE) {
            return null;
        }
        re();
        re();
        st(eb, (int) (this.ix.re() * 0.33333334f), false, gVar);
        l lVar = this.f;
        lVar.mi = Integer.MIN_VALUE;
        lVar.st = false;
        st(eVar, lVar, gVar, true);
        if (eb == -1) {
            re = mi(eVar, gVar);
        } else {
            re = re(eVar, gVar);
        }
        if (eb == -1) {
            by = ut();
        } else {
            by = by();
        }
        if (!by.hasFocusable()) {
            return re;
        }
        if (re == null) {
            return null;
        }
        return by;
    }
}
