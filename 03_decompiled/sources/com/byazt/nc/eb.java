package com.byazt.nc;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.byazt.hd.ax;
import com.byazt.hd.ix;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.tmb.id;
import com.byazt.tmb.zw;
import com.byazt.zc.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static volatile boolean dm = false;
    public String eb;
    public final zw ix;
    public int k;
    public final Context l;
    public id mi;
    public boolean re;
    public Toast st;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 789})
    public class ix implements x.l<JSONObject> {
        public final id ix;
        public final Toast k;
        public final st st;

        public ix(st stVar, id idVar, Toast toast) {
            this.st = stVar;
            this.ix = idVar;
            this.k = toast;
        }

        @Override // com.byazt.hv.x.l
        public void st(int i, String str) {
            ax.ix("WechatClickHandler", "getWechatLink failed:" + i + ", " + str);
            this.ix.ix(0);
            Toast toast = this.k;
            if (toast != null) {
                toast.cancel();
            }
            st stVar = this.st;
            if (stVar != null) {
                stVar.ix();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.byazt.hv.x.l
        public void st(JSONObject jSONObject) {
            String optString = jSONObject.optString("scheme");
            if (!TextUtils.isEmpty(optString)) {
                eb.this.st(optString, this.ix, this.st);
            } else {
                st(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, " scheme is null!");
            }
        }
    }

    public interface st {
        void ix();

        void st();
    }

    public eb(zw zwVar, Context context) {
        this.ix = zwVar;
        this.l = context;
    }

    public eb ix(boolean z) {
        this.re = z;
        return this;
    }

    private int ix(st stVar) {
        id xv;
        zw zwVar = this.ix;
        if (zwVar == null || (xv = zwVar.xv()) == null) {
            return 0;
        }
        if (xv.re() != 1 || !k.l().st()) {
            return 1;
        }
        if (TextUtils.isEmpty(xv.mi())) {
            return 0;
        }
        st(stVar, xv);
        return 2;
    }

    public static boolean st() {
        return dm;
    }

    public static void st(boolean z) {
        dm = z;
    }

    public eb st(String str) {
        this.eb = str;
        return this;
    }

    public eb st(int i) {
        this.k = i;
        return this;
    }

    public boolean st(st stVar) {
        int ix2;
        if (this.mi == null) {
            zw zwVar = this.ix;
            this.mi = zwVar != null ? zwVar.xv() : null;
        }
        id idVar = this.mi;
        if (idVar == null) {
            return false;
        }
        int ix3 = idVar.ix();
        if (ix3 != 1) {
            if (ix3 != 2 || (ix2 = ix(stVar)) == 0) {
                return false;
            }
            if (ix2 == 2) {
                return true;
            }
            if (TextUtils.isEmpty(this.mi.st())) {
                return false;
            }
            st(stVar, this.mi, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            return true;
        }
        if (this.re && (TextUtils.isEmpty(this.mi.dm()) || ix(stVar) == 2)) {
            return true;
        }
        return false;
    }

    private void ix() {
        mi.st(new Runnable() { // from class: com.byazt.nc.eb.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (eb.this.st != null) {
                        eb.this.st.cancel();
                    }
                    eb ebVar = eb.this;
                    ebVar.st = z.st(ebVar.l, "即将跳转微信...", 1, 17, 0, 0);
                    eb.this.st.show();
                } catch (Throwable th) {
                    ax.l("toast error:" + th.getMessage());
                }
            }
        });
    }

    private void st(final st stVar, id idVar) {
        ix();
        jf.st().st(idVar, this.ix.oc(), this.ix.oe(), new ix(stVar, idVar, this.st) { // from class: com.byazt.nc.eb.1
            @Override // com.byazt.nc.eb.ix, com.byazt.hv.x.l
            public void st(JSONObject jSONObject) {
                String optString = jSONObject.optString("userName");
                String optString2 = jSONObject.optString("path");
                if (TextUtils.isEmpty(optString)) {
                    st(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, " userName or path is null!");
                    return;
                }
                if (eb.this.st != null) {
                    eb.this.st.cancel();
                }
                k.l().st(eb.this.ix, optString, optString2, stVar, eb.this.eb, eb.this.re);
            }
        }, 1, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    private void st(st stVar, id idVar, long j) {
        ix();
        jf.st().st(idVar, this.ix.oc(), this.ix.oe(), new ix(stVar, idVar, this.st), 2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, final id idVar, final st stVar) {
        Toast toast = this.st;
        if (toast != null) {
            toast.cancel();
        }
        Uri parse = Uri.parse(str);
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(parse);
        intent.addFlags(268435456);
        final String st2 = com.byazt.iv.x.ix(this.ix) ? this.eb : uh.st(this.k);
        com.byazt.hd.ix.st(this.l, intent, new ix.st() { // from class: com.byazt.nc.eb.3
            @Override // com.byazt.hd.ix.st
            public void st() {
                idVar.ix(1);
                com.byazt.zc.k.st(eb.this.ix, st2, "deeplink_success_realtime", (Throwable) null);
                HashMap hashMap = new HashMap();
                hashMap.put("source", "WechatClickProcesser");
                com.byazt.zc.k.dm(eb.this.ix, st2, "open_url_app", hashMap);
                dm.st().st(eb.this.ix, st2, false, false);
                st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st();
                }
            }

            @Override // com.byazt.hd.ix.st
            public void st(Throwable th) {
                idVar.ix(0);
                st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.ix();
                }
            }
        }, TextUtils.equals("main", UMModuleRegister.INNER));
    }
}
