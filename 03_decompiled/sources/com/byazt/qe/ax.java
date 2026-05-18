package com.byazt.qe;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.OapsKey;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax extends com.byazt.lr.l<InteractWebView> {
    public String st;
    public Map<String, Object> wd;

    public ax(Context context) {
        super(context);
    }

    public void dm() {
        if (TextUtils.isEmpty(this.st)) {
            this.st = "https://cdn-tos-cn.bytedance.net/obj/archi/ad/play-comp/playable-component-sdk/dev/index.ecommerce.html";
        }
        ((InteractWebView) this.eb).loadUrl(this.st);
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        Map<String, Object> ix = this.lg.ix();
        this.wd = ix;
        ((InteractWebView) this.eb).setUGenExtraMap(ix);
        ((InteractWebView) this.eb).setUGenContext(this.lg);
        ((InteractWebView) this.eb).re();
        ((InteractWebView) this.eb).mi();
        JSONObject m = m();
        if (m != null) {
            com.byazt.lc.st stVar = new com.byazt.lc.st();
            stVar.st(m.optInt("meta_hashcode", 0));
            ((InteractWebView) this.eb).setMaterialMeta(stVar);
        }
        dm();
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public InteractWebView st() {
        InteractWebView interactWebView = new InteractWebView(this.ix);
        this.eb = interactWebView;
        return interactWebView;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        if (str.equals(OapsKey.KEY_SRC)) {
            if (TextUtils.isEmpty(this.st) || !this.st.startsWith("http")) {
                this.st = "https://cdn-tos-cn.bytedance.net/obj/archi/ad/play-comp/playable-component-sdk/dev/index.ecommerce.html";
            } else {
                this.st = str2;
            }
        }
    }
}
