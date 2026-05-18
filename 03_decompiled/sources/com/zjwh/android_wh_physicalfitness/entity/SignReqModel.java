package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SignReqModel {
    public int cid;
    public List<SignResModel> stuSignReqModels;

    public SignReqModel() {
    }

    public String toString() {
        return "SignReqModel{cid=" + this.cid + ", signResModels=" + this.stuSignReqModels + '}';
    }

    public SignReqModel(int cid, List<SignResModel> signResModels) {
        this.cid = cid;
        this.stuSignReqModels = signResModels;
    }
}
