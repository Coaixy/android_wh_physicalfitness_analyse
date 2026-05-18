package com.igexin.sdk.message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class SetFenceLabelMessage extends GTCmdMessage {
    private String code;

    public SetFenceLabelMessage() {
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public SetFenceLabelMessage(String str, int i) {
        super(i);
        this.code = str;
    }
}
