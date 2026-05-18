package com.huawei.hms.support.feature.service;

import android.content.Intent;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.common.HuaweiApiInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface AuthService extends HuaweiApiInterface {
    Task<Void> cancelAuthorization();

    Intent getSignInIntent();

    Task<Void> signOut();
}
