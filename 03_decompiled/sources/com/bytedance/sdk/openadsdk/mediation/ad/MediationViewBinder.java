package com.bytedance.sdk.openadsdk.mediation.ad;

import com.byazt.od.st;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@st(st = {0, 86, 87, 88, 89, 730, 1441})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationViewBinder implements IMediationViewBinder {
    public final int callToActionId;
    public final int decriptionTextId;
    public final Map<String, Integer> extras;
    public final int groupImage1Id;
    public final int groupImage2Id;
    public final int groupImage3Id;
    public final int iconImageId;
    public final int layoutId;
    public final int logoLayoutId;
    public final int mainImageId;
    public final int mediaViewId;
    public final int shakeViewContainerId;
    public final int sourceId;
    public final int titleId;

    @st(st = {0, 86, 87, 88, 89, 730, 1561})
    public static class Builder {
        protected Map<String, Integer> ax;
        protected int dm;
        protected int eb;
        protected int ix;
        protected int k;
        protected int l;
        protected int lg;
        protected int m;
        protected int mi;
        protected int re;
        protected int sl;
        protected int st;
        protected int t;
        protected int v;

        public Builder(int i) {
            this.ax = Collections.emptyMap();
            this.st = i;
            this.ax = new HashMap();
        }

        public Builder addExtra(String str, int i) {
            this.ax.put(str, Integer.valueOf(i));
            return this;
        }

        public Builder addExtras(Map<String, Integer> map) {
            this.ax = new HashMap(map);
            return this;
        }

        public MediationViewBinder build() {
            return new MediationViewBinder(this);
        }

        public Builder callToActionId(int i) {
            this.k = i;
            return this;
        }

        public Builder descriptionTextId(int i) {
            this.l = i;
            return this;
        }

        public Builder groupImage1Id(int i) {
            this.m = i;
            return this;
        }

        public Builder groupImage2Id(int i) {
            this.v = i;
            return this;
        }

        public Builder groupImage3Id(int i) {
            this.sl = i;
            return this;
        }

        public Builder iconImageId(int i) {
            this.eb = i;
            return this;
        }

        public Builder logoLayoutId(int i) {
            this.lg = i;
            return this;
        }

        public Builder mainImageId(int i) {
            this.re = i;
            return this;
        }

        public Builder mediaViewIdId(int i) {
            this.mi = i;
            return this;
        }

        public Builder shakeViewContainerId(int i) {
            this.t = i;
            return this;
        }

        public Builder sourceId(int i) {
            this.dm = i;
            return this;
        }

        public Builder titleId(int i) {
            this.ix = i;
            return this;
        }
    }

    public MediationViewBinder(Builder builder) {
        this.layoutId = builder.st;
        this.titleId = builder.ix;
        this.decriptionTextId = builder.l;
        this.callToActionId = builder.k;
        this.iconImageId = builder.eb;
        this.mainImageId = builder.re;
        this.mediaViewId = builder.mi;
        this.sourceId = builder.dm;
        this.extras = builder.ax;
        this.groupImage1Id = builder.m;
        this.groupImage2Id = builder.v;
        this.groupImage3Id = builder.sl;
        this.logoLayoutId = builder.lg;
        this.shakeViewContainerId = builder.t;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getCallToActionId() {
        return this.callToActionId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getDecriptionTextId() {
        return this.decriptionTextId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public Map<String, Integer> getExtras() {
        return this.extras;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getGroupImage1Id() {
        return this.groupImage1Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getGroupImage2Id() {
        return this.groupImage2Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getGroupImage3Id() {
        return this.groupImage3Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getIconImageId() {
        return this.iconImageId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getLogoLayoutId() {
        return this.logoLayoutId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getMainImageId() {
        return this.mainImageId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getMediaViewId() {
        return this.mediaViewId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getShakeViewContainerId() {
        return this.shakeViewContainerId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getSourceId() {
        return this.sourceId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getTitleId() {
        return this.titleId;
    }
}
