package com.zjwh.android_wh_physicalfitness.entity.umengpush;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UmengPushBean {
    private UmengPushBodyBean body;
    private String display_type;
    private PushMessageBean extra;
    private String msg_id;

    public UmengPushBodyBean getBody() {
        return this.body;
    }

    public String getDisplay_type() {
        return this.display_type;
    }

    public PushMessageBean getExtra() {
        return this.extra;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public void setBody(UmengPushBodyBean body) {
        this.body = body;
    }

    public void setDisplay_type(String display_type) {
        this.display_type = display_type;
    }

    public void setExtra(PushMessageBean extra) {
        this.extra = extra;
    }

    public void setMsg_id(String msg_id) {
        this.msg_id = msg_id;
    }
}
