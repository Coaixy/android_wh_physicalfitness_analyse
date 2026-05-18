package com.zjwh.android_wh_physicalfitness.entity.thirdlogin;

import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/ThirdLoginBean;", "", "userInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "bindingInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "(Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;)V", "getBindingInfo", "()Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "setBindingInfo", "(Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;)V", "getUserInfo", "()Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "setUserInfo", "(Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ThirdLoginBean {

    @Nullable
    private BindInfoBean bindingInfo;

    @Nullable
    private UserInfo userInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdLoginBean() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ThirdLoginBean copy$default(ThirdLoginBean thirdLoginBean, UserInfo userInfo, BindInfoBean bindInfoBean, int i, Object obj) {
        if ((i & 1) != 0) {
            userInfo = thirdLoginBean.userInfo;
        }
        if ((i & 2) != 0) {
            bindInfoBean = thirdLoginBean.bindingInfo;
        }
        return thirdLoginBean.copy(userInfo, bindInfoBean);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final BindInfoBean getBindingInfo() {
        return this.bindingInfo;
    }

    @NotNull
    public final ThirdLoginBean copy(@Nullable UserInfo userInfo, @Nullable BindInfoBean bindingInfo) {
        return new ThirdLoginBean(userInfo, bindingInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThirdLoginBean)) {
            return false;
        }
        ThirdLoginBean thirdLoginBean = (ThirdLoginBean) other;
        return Intrinsics.areEqual(this.userInfo, thirdLoginBean.userInfo) && Intrinsics.areEqual(this.bindingInfo, thirdLoginBean.bindingInfo);
    }

    @Nullable
    public final BindInfoBean getBindingInfo() {
        return this.bindingInfo;
    }

    @Nullable
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        UserInfo userInfo = this.userInfo;
        int hashCode = (userInfo == null ? 0 : userInfo.hashCode()) * 31;
        BindInfoBean bindInfoBean = this.bindingInfo;
        return hashCode + (bindInfoBean != null ? bindInfoBean.hashCode() : 0);
    }

    public final void setBindingInfo(@Nullable BindInfoBean bindInfoBean) {
        this.bindingInfo = bindInfoBean;
    }

    public final void setUserInfo(@Nullable UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    @NotNull
    public String toString() {
        return "ThirdLoginBean(userInfo=" + this.userInfo + ", bindingInfo=" + this.bindingInfo + ")";
    }

    public ThirdLoginBean(@Nullable UserInfo userInfo, @Nullable BindInfoBean bindInfoBean) {
        this.userInfo = userInfo;
        this.bindingInfo = bindInfoBean;
    }

    public /* synthetic */ ThirdLoginBean(UserInfo userInfo, BindInfoBean bindInfoBean, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : userInfo, (i & 2) != 0 ? null : bindInfoBean);
    }
}
