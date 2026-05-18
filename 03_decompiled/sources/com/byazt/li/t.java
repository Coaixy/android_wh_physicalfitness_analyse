package com.byazt.li;

import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public st ix = new st();
    public final ix st;

    public interface ix {
        int ix();

        int ix(View view);

        int st();

        int st(View view);

        View st(int i);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1038})
    public static class st {
        public int eb;
        public int ix;
        public int k;
        public int l;
        public int st = 0;

        public boolean ix() {
            int i = this.st;
            if ((i & 7) != 0 && (i & st(this.k, this.ix)) == 0) {
                return false;
            }
            int i2 = this.st;
            if ((i2 & 112) != 0 && (i2 & (st(this.k, this.l) << 4)) == 0) {
                return false;
            }
            int i3 = this.st;
            if ((i3 & 1792) != 0 && (i3 & (st(this.eb, this.ix) << 8)) == 0) {
                return false;
            }
            int i4 = this.st;
            return (i4 & 28672) == 0 || (i4 & (st(this.eb, this.l) << 12)) != 0;
        }

        public int st(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        public void st(int i, int i2, int i3, int i4) {
            this.ix = i;
            this.l = i2;
            this.k = i3;
            this.eb = i4;
        }

        public void st(int i) {
            this.st = i | this.st;
        }

        public void st() {
            this.st = 0;
        }
    }

    public t(ix ixVar) {
        this.st = ixVar;
    }

    public View st(int i, int i2, int i3, int i4) {
        int st2 = this.st.st();
        int ix2 = this.st.ix();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View st3 = this.st.st(i);
            this.ix.st(st2, ix2, this.st.st(st3), this.st.ix(st3));
            if (i3 != 0) {
                this.ix.st();
                this.ix.st(i3);
                if (this.ix.ix()) {
                    return st3;
                }
            }
            if (i4 != 0) {
                this.ix.st();
                this.ix.st(i4);
                if (this.ix.ix()) {
                    view = st3;
                }
            }
            i += i5;
        }
        return view;
    }
}
