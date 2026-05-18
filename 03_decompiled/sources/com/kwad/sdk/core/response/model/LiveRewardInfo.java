package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import java.io.Serializable;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LiveRewardInfo extends com.kwad.sdk.core.response.a.a implements Serializable {
    private static final long serialVersionUID = 3720115328871870367L;
    public long rewardTimeSecond = 0;
    public long rewardAmount = 0;
    public int rewardType = 0;
    public boolean rewardVerified = false;

    public boolean isValid() {
        return this.rewardTimeSecond > 0 && this.rewardAmount > 0;
    }
}
