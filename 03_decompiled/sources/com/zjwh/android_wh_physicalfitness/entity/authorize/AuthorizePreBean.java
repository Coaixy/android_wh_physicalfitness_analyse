package com.zjwh.android_wh_physicalfitness.entity.authorize;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizePreBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeBean;", "()V", "authorizer", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeInfo;", "getAuthorizer", "()Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeInfo;", "setAuthorizer", "(Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeInfo;)V", "code", "", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AuthorizePreBean extends AuthorizeBean {

    @Nullable
    private AuthorizeInfo authorizer;

    @Nullable
    private String code;

    @Nullable
    public final AuthorizeInfo getAuthorizer() {
        return this.authorizer;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    public final void setAuthorizer(@Nullable AuthorizeInfo authorizeInfo) {
        this.authorizer = authorizeInfo;
    }

    public final void setCode(@Nullable String str) {
        this.code = str;
    }
}
