package com.byazt.da;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.iv.mi;
import com.byazt.rd.ix;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "cancel_event")
    public String dm;

    @com.byazt.bu.st(st = "app_manage_model")
    public String eb;

    @com.byazt.bu.st(st = "material_meta")
    public zw ix;

    @com.byazt.bu.st(st = "registration_popup_listener")
    public mi.st k;

    @com.byazt.bu.st(st = "ad_id")
    public String l;

    @com.byazt.bu.st(st = "deny_event")
    public String mi;

    @com.byazt.bu.st(st = "confirm_event")
    public String re;

    @com.byazt.bu.st(st = "context")
    public Context st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        com.byazt.iv.mi.st(this.l, st());
        TTDelegateActivity.st(this.st, this.l, this.eb, this.ix);
        stVar.st(map2);
        return true;
    }

    private mi.st st() {
        return new mi.st() { // from class: com.byazt.da.eb.1
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
                if (eb.this.k == null) {
                    return;
                }
                eb.this.k.onDialogBtnNo();
                eb ebVar = eb.this;
                ebVar.st(ebVar.mi);
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                if (eb.this.k == null) {
                    return;
                }
                eb.this.k.onDialogBtnYes();
                eb ebVar = eb.this;
                ebVar.st(ebVar.re);
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
                if (eb.this.k == null) {
                    return;
                }
                eb.this.k.onDialogCancel();
                eb ebVar = eb.this;
                ebVar.st(ebVar.dm);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str) {
        if (this.ix == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("material_meta", this.ix);
        hashMap.put("context", this.st);
        new ix.st(str).st(this.ix.cb()).st(hashMap).st().st();
    }
}
