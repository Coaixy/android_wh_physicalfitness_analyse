package com.byazt.cy;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 388, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public final PluginValueSet ix;

    @com.byazt.od.st(st = {0, 1, 388, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public final com.byazt.n.st st = com.byazt.n.st.st();

        public st eb(boolean z) {
            this.st.st(262108, z);
            return this;
        }

        public st ix(boolean z) {
            this.st.st(262103, z);
            return this;
        }

        public st k(boolean z) {
            this.st.st(262106, z);
            return this;
        }

        public st l(boolean z) {
            this.st.st(262104, z);
            return this;
        }

        public st mi(boolean z) {
            this.st.st(262111, z);
            return this;
        }

        public st re(boolean z) {
            this.st.st(262110, z);
            return this;
        }

        public st st(boolean z) {
            this.st.st(262101, z);
            return this;
        }

        public st ix(String str) {
            this.st.st(262107, str);
            return this;
        }

        public st k(String str) {
            this.st.st(262112, str);
            return this;
        }

        public st l(String str) {
            this.st.st(262109, str);
            return this;
        }

        public st st(l lVar) {
            this.st.st(262102, lVar);
            return this;
        }

        public st st(String str) {
            this.st.st(262105, str);
            return this;
        }

        public k st() {
            return new k(this.st.ix().sparseArray());
        }
    }

    public k(SparseArray<Object> sparseArray) {
        this.ix = com.byazt.n.st.st(sparseArray).ix();
    }

    public String ax() {
        return (String) this.ix.objectValue(262112, String.class);
    }

    public boolean dm() {
        return this.ix.booleanValue(262120);
    }

    public com.byazt.ek.ix e() {
        SparseArray sparseArray = (SparseArray) this.ix.objectValue(262113, SparseArray.class);
        if (sparseArray != null) {
            return new com.byazt.ek.ix(sparseArray);
        }
        return null;
    }

    public boolean eb() {
        return this.ix.booleanValue(262108);
    }

    public Map<String, Object> ek() {
        return (Map) this.ix.objectValue(262119, Map.class);
    }

    public boolean ix() {
        return this.ix.booleanValue(262103);
    }

    public boolean k() {
        return this.ix.booleanValue(262106);
    }

    public boolean l() {
        return this.ix.booleanValue(262104);
    }

    public l lg() {
        SparseArray sparseArray = (SparseArray) this.ix.objectValue(262102, SparseArray.class);
        if (sparseArray != null) {
            return new l(sparseArray);
        }
        return null;
    }

    public String m() {
        return (String) this.ix.objectValue(262105, String.class);
    }

    public boolean mi() {
        return this.ix.booleanValue(262111);
    }

    public boolean re() {
        return this.ix.booleanValue(262110);
    }

    public String sl() {
        return (String) this.ix.objectValue(262109, String.class);
    }

    public boolean st() {
        return this.ix.booleanValue(262101);
    }

    public boolean t() {
        return this.ix.booleanValue(262121);
    }

    public String v() {
        return (String) this.ix.objectValue(262107, String.class);
    }
}
