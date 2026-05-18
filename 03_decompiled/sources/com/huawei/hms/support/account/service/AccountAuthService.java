package com.huawei.hms.support.account.service;

import android.content.Intent;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.support.account.result.AccountIcon;
import com.huawei.hms.support.account.result.AssistTokenResult;
import com.huawei.hms.support.account.result.AuthAccount;
import com.huawei.hms.support.api.entity.account.GetAssistTokenRequest;
import com.huawei.hms.support.feature.service.AuthService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface AccountAuthService extends AuthService {
    Task<AssistTokenResult> getAssistToken(GetAssistTokenRequest getAssistTokenRequest);

    Task<AccountIcon> getChannel();

    Intent getIndependentSignInIntent(String str);

    Task<Void> logout();

    Task<AuthAccount> silentSignIn();

    Task<Void> startAssistLogin(String str);
}
