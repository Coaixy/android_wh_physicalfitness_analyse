package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.mine.ClassBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nJ\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mDepartId", "", "mDepartName", "", "mSchoolName", "mUnId", "mView", "Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChangeClassContract;", "getData", "", "initExtra", "bundle", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "setChangeClassView", "view", "submitInfo", "weakReference", "Landroid/content/Context;", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ClassBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseClassViewModel extends ViewModel {
    private int mDepartId;

    @Nullable
    private String mDepartName;

    @Nullable
    private String mSchoolName;
    private int mUnId;

    @Nullable
    private ChangeClassContract mView;

    /* JADX WARN: Multi-variable type inference failed */
    public final void getData() {
        ChangeClassContract changeClassContract = this.mView;
        Intrinsics.checkNotNull(changeClassContract);
        changeClassContract.showPerData();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("depart", this.mDepartName);
            jSONObject.put("departId", this.mDepartId);
            jSONObject.put("unid", this.mUnId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getGradeClass(jSONObject2, new HttpCallback<List<? extends ClassBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ChangeClassContract changeClassContract2;
                ChangeClassContract changeClassContract3;
                changeClassContract2 = ChooseClassViewModel.this.mView;
                if (changeClassContract2 == null) {
                    return;
                }
                changeClassContract3 = ChooseClassViewModel.this.mView;
                Intrinsics.checkNotNull(changeClassContract3);
                if (message == null) {
                    message = "获取失败";
                }
                changeClassContract3.showError(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                ChangeClassContract changeClassContract2;
                ChangeClassContract changeClassContract3;
                changeClassContract2 = ChooseClassViewModel.this.mView;
                if (changeClassContract2 == null) {
                    return;
                }
                changeClassContract3 = ChooseClassViewModel.this.mView;
                Intrinsics.checkNotNull(changeClassContract3);
                changeClassContract3.showFinish();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable List<? extends ClassBean> result) {
                ChangeClassContract changeClassContract2;
                List<? extends ClassBean> list = result;
                if (list == null || list.isEmpty()) {
                    return;
                }
                changeClassContract2 = ChooseClassViewModel.this.mView;
                Intrinsics.checkNotNull(changeClassContract2);
                changeClassContract2.showView(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void initExtra(@Nullable Bundle bundle) {
        if (bundle == null) {
            ChangeClassContract changeClassContract = this.mView;
            if (changeClassContract != null) {
                changeClassContract.showExtraError();
                return;
            }
            return;
        }
        this.mDepartName = bundle.getString(SpKey.EXTRA_DEPART_NAME, "");
        this.mDepartId = bundle.getInt(SpKey.EXTRA_DEPART_ID, -1);
        this.mUnId = bundle.getInt("extra_unid", -1);
        String string = bundle.getString("extra_school_name", "");
        this.mSchoolName = string;
        ChangeClassContract changeClassContract2 = this.mView;
        if (changeClassContract2 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%s-%s", Arrays.copyOf(new Object[]{string, this.mDepartName}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            changeClassContract2.showCheckedView(format);
        }
    }

    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString(SpKey.EXTRA_DEPART_NAME, this.mDepartName);
        outState.putInt(SpKey.EXTRA_DEPART_ID, this.mDepartId);
        outState.putInt("extra_unid", this.mUnId);
    }

    public final void setChangeClassView(@NotNull ChangeClassContract view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    public final void submitInfo(@NotNull ClassBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intent intent = new Intent();
        intent.putExtra(SpKey.EXTRA_DEPART_ID, this.mDepartId);
        intent.putExtra(SpKey.EXTRA_DEPART_NAME, this.mDepartName);
        intent.putExtra(SpKey.EXTRA_CLASS_ID, bean.getClassId());
        intent.putExtra("extra_class_name", bean.getClassName());
        ChangeClassContract changeClassContract = this.mView;
        if (changeClassContract != null) {
            changeClassContract.changeSuccess(intent);
        }
    }

    public final void submitInfo(@NotNull Context weakReference, @Nullable final ClassBean bean) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        if (bean == null || ((Context) new WeakReference(weakReference).get()) == null) {
            return;
        }
        ChangeClassContract changeClassContract = this.mView;
        if (changeClassContract != null) {
            changeClassContract.showPerData();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("depart", this.mDepartName);
            jSONObject.put("departId", this.mDepartId);
            jSONObject.put("classId", bean.getClassId());
            jSONObject.put("gradeClass", bean.getClassName());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getUpdateClass(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel$submitInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "修改失败";
                }
                toastUtil.show(message);
            }

            /* JADX WARN: Code restructure failed: missing block: B:5:0x0009, code lost:
            
                r0 = r1.this$0.mView;
             */
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onFinished() {
                /*
                    r1 = this;
                    com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel r0 = com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel.this
                    com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract r0 = com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel.access$getMView$p(r0)
                    if (r0 != 0) goto L9
                    return
                L9:
                    com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel r0 = com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel.this
                    com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract r0 = com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel.access$getMView$p(r0)
                    if (r0 == 0) goto L14
                    r0.showFinish()
                L14:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel$submitInfo$1.onFinished():void");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                int i;
                String str;
                ChangeClassContract changeClassContract2;
                Intent intent = new Intent();
                i = ChooseClassViewModel.this.mDepartId;
                intent.putExtra(SpKey.EXTRA_DEPART_ID, i);
                str = ChooseClassViewModel.this.mDepartName;
                intent.putExtra(SpKey.EXTRA_DEPART_NAME, str);
                intent.putExtra(SpKey.EXTRA_CLASS_ID, bean.getClassId());
                intent.putExtra("extra_class_name", bean.getClassName());
                changeClassContract2 = ChooseClassViewModel.this.mView;
                if (changeClassContract2 != null) {
                    changeClassContract2.changeSuccess(intent);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
