package com.zjwh.android_wh_physicalfitness.mvi.extra;

import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointRecordListActivity$requestData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointRecordListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointRecordListActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointRecordListActivity$requestData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointRecordListActivity$requestData$1 implements HttpCallback<ExtraPointListEntity> {
    final /* synthetic */ Function0<Unit> $failListener;
    final /* synthetic */ Function1<ExtraPointListEntity, Unit> $successListener;
    final /* synthetic */ ExtraPointRecordListActivity this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public ExtraPointRecordListActivity$requestData$1(ExtraPointRecordListActivity extraPointRecordListActivity, Function1<? super ExtraPointListEntity, Unit> function1, Function0<Unit> function0) {
        this.this$0 = extraPointRecordListActivity;
        this.$successListener = function1;
        this.$failListener = function0;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ToastUtil.INSTANCE.showToast("信息获取失败");
        this.$failListener.invoke();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ExtraPointListEntity result) {
        Unit unit;
        if (result != null) {
            this.$successListener.invoke(result);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.this$0.isRvEmpty();
        }
    }
}
