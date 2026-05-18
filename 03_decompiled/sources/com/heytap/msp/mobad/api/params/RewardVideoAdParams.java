package com.heytap.msp.mobad.api.params;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardVideoAdParams {
    public final long fetchTimeout;

    public static class Builder {
        private static final long DEFAULT_FETCH_TIMEOUT = 5000;
        private static final long MIX_FETCH_TIMEOUT = 1000;
        private long fetchTimeout = 5000;

        public RewardVideoAdParams build() {
            return new RewardVideoAdParams(this);
        }

        public Builder setFetchTimeout(long j) {
            if (j >= 1000) {
                this.fetchTimeout = j;
            }
            return this;
        }
    }

    public RewardVideoAdParams(Builder builder) {
        this.fetchTimeout = builder.fetchTimeout;
    }
}
