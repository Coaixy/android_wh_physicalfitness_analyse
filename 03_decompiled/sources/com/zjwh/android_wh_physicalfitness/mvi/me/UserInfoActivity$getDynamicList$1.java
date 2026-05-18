package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityUserInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/UserInfoActivity$getDynamicList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UserInfoActivity$getDynamicList$1 implements HttpCallback<List<? extends DynamicBean>> {
    final /* synthetic */ UserInfoActivity this$0;

    public UserInfoActivity$getDynamicList$1(UserInfoActivity userInfoActivity) {
        this.this$0 = userInfoActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityUserInfoBinding binding;
        ActivityUserInfoBinding binding2;
        binding = this.this$0.getBinding();
        binding.userSmart.finishRefresh();
        binding2 = this.this$0.getBinding();
        binding2.userSmart.finishLoadMore();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable List<? extends DynamicBean> result) {
        int i;
        DynamicAdapter dynamicAdapter;
        ActivityUserInfoBinding binding;
        DynamicAdapter dynamicAdapter2;
        i = this.this$0.mPageNum;
        if (i <= 1) {
            if (result != null) {
                dynamicAdapter = this.this$0.mDynamicAdapter;
                dynamicAdapter.setData(result, false);
                return;
            }
            return;
        }
        if (result != null) {
            dynamicAdapter2 = this.this$0.mDynamicAdapter;
            dynamicAdapter2.setData(result, true);
        } else {
            binding = this.this$0.getBinding();
            binding.userSmart.finishLoadMoreWithNoMoreData();
        }
    }
}
