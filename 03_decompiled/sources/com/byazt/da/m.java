package com.byazt.da;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hd.ix;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "pip_controller")
    public com.byazt.jx.ix dm;

    @com.byazt.bu.st(st = "activity_type")
    public int eb;

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "interaction_type")
    public int k;

    @com.byazt.bu.st(st = "url")
    public String l;

    @com.byazt.bu.st(st = "convert_from_landing_page")
    public boolean mi;

    @com.byazt.bu.st(st = "is_open_web_page")
    public boolean re;

    @com.byazt.bu.st(st = "material_meta")
    public zw st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, final Map<String, Object> map2, final com.byazt.rd.st stVar) {
        if (this.re) {
            return true;
        }
        if (this.mi) {
            stVar.ix(map2);
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, this.st.oe());
            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.st.tj()));
            jSONObject.putOpt("req_id", this.st.kr());
            jSONObject.putOpt("uchain", Boolean.TRUE);
        } catch (JSONException unused) {
        }
        com.byazt.vl.ax.st().st("landing_page", "native", 0, jSONObject);
        if (this.k == 2) {
            boolean st = st();
            if (st) {
                stVar.st(map2);
            } else {
                stVar.ix(map2);
            }
            return st;
        }
        com.byazt.jx.ix ixVar = this.dm;
        if (ixVar != null && new com.byazt.yfb.ix(ixVar).st(new HashMap())) {
            stVar.st(map2);
            return true;
        }
        Intent intent = new Intent(this.ix, (Class<?>) uh.re(this.eb));
        if (!(this.ix instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("is_outer_click", true);
        zw zwVar = this.st;
        if (zwVar != null) {
            intent.putExtra("get_phone_num_status", zwVar.re());
        }
        if (map == null) {
            com.byazt.hd.ax.k("UChain_LP", "param == null");
            stVar.ix(map2);
        }
        map.putAll(map2);
        map.remove("context");
        map.remove("activity_type");
        Object remove = map.remove("source");
        uh.st(map, this.st);
        int i = -1;
        if (remove != null && !TextUtils.isEmpty(remove.toString())) {
            try {
                i = Integer.parseInt(remove.toString());
            } catch (Exception unused2) {
            }
        }
        intent.putExtra("source", i);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                intent.putExtra(entry.getKey(), value.toString());
            }
        }
        intent.putExtra("web_dl_factors", com.byazt.cg.st.ix(map2));
        com.byazt.hd.ix.st(this.ix, intent, new ix.st() { // from class: com.byazt.da.m.1
            @Override // com.byazt.hd.ix.st
            public void st() {
                stVar.st(map2);
                map2.put("is_open_web_page", Boolean.TRUE);
            }

            @Override // com.byazt.hd.ix.st
            public void st(Throwable th) {
                stVar.ix(map2);
            }
        });
        return true;
    }

    private boolean st() {
        if (!com.byazt.hd.e.st(this.l)) {
            return false;
        }
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        try {
            intent.setData(Uri.parse(this.l));
            if (!(this.ix instanceof Activity)) {
                intent.addFlags(268435456);
            }
            com.byazt.hd.ix.st(this.ix, intent, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
