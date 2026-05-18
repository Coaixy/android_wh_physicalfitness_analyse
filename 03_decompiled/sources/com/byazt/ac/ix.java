package com.byazt.ac;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.lr.l;
import com.byazt.o.k;
import com.byazt.r.l;
import com.byazt.tmb.ez;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.us.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends l<NativeVideoView> {
    public k dv;
    public st eg;
    public String hu;
    public String nb;
    public zw od;
    public boolean qk;
    public boolean st;
    public String wd;

    public ix(Context context) {
        super(context);
        this.qk = false;
    }

    private void aa() {
        if (!this.st) {
            this.od = new zw();
            this.dv = new k();
            return;
        }
        if (!TextUtils.isEmpty(this.nb)) {
            try {
                this.od = com.byazt.hv.st.st(new JSONObject(this.nb));
                this.nb = null;
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        zw zwVar = this.od;
        if (zwVar == null) {
            this.od = new zw();
            this.dv = new k();
            return;
        }
        k ek = ez.ek(zwVar);
        this.dv = ek;
        if (ek == null) {
            this.dv = new k();
        }
    }

    public void au() {
        T t = this.eb;
        if (t != 0) {
            ((NativeVideoView) t).eb();
            ((NativeVideoView) this.eb).st(this.hu);
        }
    }

    public boolean d() {
        lg iy;
        T t = this.eb;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null || (iy = ((NativeVideoView) this.eb).getNativeVideoController().iy()) == null) {
            return false;
        }
        return iy.isCompleted();
    }

    public boolean dm() {
        T t = this.eb;
        return (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null) ? this.qk : ((NativeVideoView) this.eb).getNativeVideoController().q();
    }

    public boolean ds() {
        lg iy;
        T t = this.eb;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null || (iy = ((NativeVideoView) this.eb).getNativeVideoController().iy()) == null) {
            return false;
        }
        return iy.isPlaying();
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public NativeVideoView st() {
        NativeVideoView nativeVideoView = new NativeVideoView(this.ix);
        nativeVideoView.st(this);
        return nativeVideoView;
    }

    public void o() {
        if (d()) {
            T t = this.eb;
            if (t != 0) {
                ((NativeVideoView) t).q();
                return;
            }
            return;
        }
        if (ds()) {
            px();
        } else {
            sp();
        }
    }

    public void px() {
        T t = this.eb;
        if (t != 0) {
            ((NativeVideoView) t).dm();
            if (this.st) {
                ((NativeVideoView) this.eb).st(true, false);
            } else {
                ((NativeVideoView) this.eb).st(this.hu);
            }
        }
    }

    public void s() {
        st((com.byazt.wy.st) null);
    }

    public void sp() {
        T t = this.eb;
        if (t != 0) {
            ((NativeVideoView) t).M_();
        }
    }

    public void eb(boolean z) {
        T t = this.eb;
        if (t != 0) {
            ((NativeVideoView) t).setNeedNativeVideoPlayBtnVisible(z);
        }
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        aa();
        this.dv.setVideo_url(this.wd);
        this.dv.setResolution(this.t + "x" + this.ax);
        this.dv.setCover_url(this.hu);
        this.od.st(this.dv);
        ((NativeVideoView) this.eb).setMaterialMeta(this.od);
        ((NativeVideoView) this.eb).setIsAutoPlay(true);
        ((NativeVideoView) this.eb).setIsQuiet(this.qk);
        ((NativeVideoView) this.eb).setVisibility(0);
        ((NativeVideoView) this.eb).setEnableAutoCheck(false);
        ((NativeVideoView) this.eb).st(this.ix, 25, this.hu);
        ((NativeVideoView) this.eb).st(0L, true, false);
        ((NativeVideoView) this.eb).st(this.hu);
        com.byazt.r.l nativeVideoController = ((NativeVideoView) this.eb).getNativeVideoController();
        if (nativeVideoController != null) {
            st stVar = new st();
            this.eg = stVar;
            nativeVideoController.st(stVar);
        }
    }

    public void k(boolean z) {
        this.qk = z;
        T t = this.eb;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null) {
            return;
        }
        ((NativeVideoView) this.eb).getNativeVideoController().ix(z);
    }

    public void st(com.byazt.wy.st stVar) {
        zw zwVar;
        if (m() != null && (zwVar = this.od) != null) {
            if (zwVar.lx() == 0) {
                int optInt = m().optInt("image_mode");
                this.od.yq(optInt);
                this.od.st(new yq(m()));
                if (optInt == 166) {
                    this.od.nh(-2);
                    ((NativeVideoView) this.eb).setPlayerType(-2);
                }
            }
        } else {
            ((NativeVideoView) this.eb).setPlayerType(0);
        }
        if (stVar != null) {
            com.byazt.r.l nativeVideoController = ((NativeVideoView) this.eb).getNativeVideoController();
            nativeVideoController.k(stVar.k);
            nativeVideoController.ix(stVar.dm);
            if (stVar.st) {
                nativeVideoController.ix(0L);
            } else {
                nativeVideoController.ix(stVar.mi);
            }
        }
        ((NativeVideoView) this.eb).k();
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 29})
    public class st implements l.st {
        public l.st st;

        private st() {
        }

        @Override // com.byazt.r.l.st
        public void ix(long j, int i) {
            l.st stVar = this.st;
            if (stVar != null) {
                stVar.ix(j, i);
            }
        }

        @Override // com.byazt.r.l.st
        public void st(long j, int i) {
            if (ix.this.st) {
                if (ix.this.eb != null) {
                    ((NativeVideoView) ix.this.eb).setComplete(true);
                }
                if (ix.this.eb != null) {
                    ((NativeVideoView) ix.this.eb).st(true, true);
                }
            }
            l.st stVar = this.st;
            if (stVar != null) {
                stVar.st(j, i);
            }
        }

        @Override // com.byazt.r.l.st
        public void st() {
            l.st stVar = this.st;
            if (stVar != null) {
                stVar.st();
            }
        }

        @Override // com.byazt.r.l.st
        public void st(long j, long j2) {
            l.st stVar = this.st;
            if (stVar != null) {
                stVar.st(j, j2);
            }
        }
    }

    @Override // com.byazt.lr.l
    public void st(JSONObject jSONObject) {
        super.st(jSONObject);
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "coverSrc":
                this.hu = str2;
                break;
            case "src":
                this.wd = str2;
                break;
            case "isLp":
                try {
                    boolean booleanValue = Boolean.valueOf(str2).booleanValue();
                    this.st = booleanValue;
                    T t = this.eb;
                    if (t != 0) {
                        ((NativeVideoView) t).setLp(booleanValue);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case "mate":
                this.nb = str2;
                break;
        }
    }

    public void st(Map<String, Object> map) {
        T t = this.eb;
        if (t != 0) {
            ((NativeVideoView) t).setExtraMap(map);
        }
    }
}
