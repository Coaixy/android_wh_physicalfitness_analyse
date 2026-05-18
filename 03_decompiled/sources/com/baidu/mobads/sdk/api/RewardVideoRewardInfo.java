package com.baidu.mobads.sdk.api;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class RewardVideoRewardInfo {
    private final Builder builder;

    public static class Builder {
        public String advancedReward;
        public String advancedUnit;
        public String basicReward;
        public String basicUnit;
        public String multiple;
        public int rewardType;

        public RewardVideoRewardInfo create() {
            return new RewardVideoRewardInfo(this);
        }

        public Builder setAdvancedReward(String str) {
            this.advancedReward = str;
            return this;
        }

        public Builder setAdvancedUnit(String str) {
            this.advancedUnit = str;
            return this;
        }

        public Builder setBasicReward(String str) {
            this.basicReward = str;
            return this;
        }

        public Builder setBasicUnit(String str) {
            this.basicUnit = str;
            return this;
        }

        public Builder setMultiple(String str) {
            this.multiple = str;
            return this;
        }

        public Builder setRewardType(int i) {
            this.rewardType = i;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Builder getBuilder() {
        return this.builder;
    }

    public String getTwoStageRewardInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediationConstant.KEY_REWARD_TYPE, this.builder.rewardType);
            jSONObject.put("basicReward", this.builder.basicReward);
            jSONObject.put("basicUnit", this.builder.basicUnit);
            jSONObject.put("advancedReward", this.builder.advancedReward);
            jSONObject.put("advancedUnit", this.builder.advancedUnit);
            jSONObject.put("multiple", this.builder.multiple);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    private RewardVideoRewardInfo(Builder builder) {
        this.builder = builder;
    }
}
