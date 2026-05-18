package com.byazt.tj;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.byazt.kx.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

@com.byazt.od.st(st = {0, 1, 184, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
@TargetApi(19)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements m, t {
    public final String k;
    public final com.byazt.kx.lg re;
    public final Path st = new Path();
    public final Path ix = new Path();
    public final Path l = new Path();
    public final List<t> eb = new ArrayList();

    @com.byazt.od.st(st = {0, 1, 184, 430})
    /* renamed from: com.byazt.tj.sl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[lg.st.values().length];
            st = iArr;
            try {
                iArr[lg.st.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[lg.st.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[lg.st.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[lg.st.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[lg.st.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public sl(com.byazt.kx.lg lgVar) {
        this.k = lgVar.st();
        this.re = lgVar;
    }

    @Override // com.byazt.tj.t
    public Path k() {
        this.l.reset();
        if (this.re.l()) {
            return this.l;
        }
        int i = AnonymousClass1.st[this.re.ix().ordinal()];
        if (i == 1) {
            st();
        } else if (i == 2) {
            st(Path.Op.UNION);
        } else if (i == 3) {
            st(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            st(Path.Op.INTERSECT);
        } else if (i == 5) {
            st(Path.Op.XOR);
        }
        return this.l;
    }

    @Override // com.byazt.tj.m
    public void st(ListIterator<l> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            l previous = listIterator.previous();
            if (previous instanceof t) {
                this.eb.add((t) previous);
                listIterator.remove();
            }
        }
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        for (int i = 0; i < this.eb.size(); i++) {
            this.eb.get(i).st(list, list2);
        }
    }

    private void st() {
        for (int i = 0; i < this.eb.size(); i++) {
            this.l.addPath(this.eb.get(i).k());
        }
    }

    @TargetApi(19)
    private void st(Path.Op op) {
        this.ix.reset();
        this.st.reset();
        for (int size = this.eb.size() - 1; size > 0; size--) {
            t tVar = this.eb.get(size);
            if (tVar instanceof k) {
                k kVar = (k) tVar;
                List<t> ix = kVar.ix();
                for (int size2 = ix.size() - 1; size2 >= 0; size2--) {
                    Path k = ix.get(size2).k();
                    k.transform(kVar.l());
                    this.ix.addPath(k);
                }
            } else {
                this.ix.addPath(tVar.k());
            }
        }
        t tVar2 = this.eb.get(0);
        if (tVar2 instanceof k) {
            k kVar2 = (k) tVar2;
            List<t> ix2 = kVar2.ix();
            for (int i = 0; i < ix2.size(); i++) {
                Path k2 = ix2.get(i).k();
                k2.transform(kVar2.l());
                this.st.addPath(k2);
            }
        } else {
            this.st.set(tVar2.k());
        }
        this.l.op(this.st, this.ix, op);
    }
}
