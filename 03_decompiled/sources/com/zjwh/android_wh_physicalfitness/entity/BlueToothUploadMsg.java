package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BlueToothUploadMsg {
    private List<String> msg;

    public BlueToothUploadMsg(List<String> msg) {
        this.msg = msg;
    }

    public List<String> getMsg() {
        return this.msg;
    }

    public void setMsg(List<String> msg) {
        this.msg = msg;
    }

    public String toString() {
        return "BlueToothUploadMsg{msg=" + this.msg + '}';
    }
}
