package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindAccountBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$checkInterface$2", f = "BindAccountActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$checkInterface$2 extends SuspendLambda implements Function2<HttpResult<? extends UserInfo>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$checkInterface$2(BindAccountActivity bindAccountActivity, Continuation<? super BindAccountActivity$checkInterface$2> continuation) {
        super(2, continuation);
        this.this$0 = bindAccountActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        BindAccountActivity$checkInterface$2 bindAccountActivity$checkInterface$2 = new BindAccountActivity$checkInterface$2(this.this$0, continuation);
        bindAccountActivity$checkInterface$2.L$0 = obj;
        return bindAccountActivity$checkInterface$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends UserInfo> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((BindAccountActivity$checkInterface$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ActivityBindAccountBinding binding;
        ActivityBindAccountBinding binding2;
        ActivityBindAccountBinding binding3;
        ActivityBindAccountBinding binding4;
        ActivityBindAccountBinding binding5;
        ActivityBindAccountBinding binding6;
        ActivityBindAccountBinding binding7;
        ActivityBindAccountBinding binding8;
        UserInfo userInfo;
        UserInfo userInfo2;
        UserInfo userInfo3;
        UserInfo userInfo4;
        UserInfo userInfo5;
        UserInfo userInfo6;
        UserInfo userInfo7;
        UserInfo userInfo8;
        UserInfo userInfo9;
        UserInfo userInfo10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            if (this.this$0.isFinishing()) {
                return Unit.INSTANCE;
            }
            binding4 = this.this$0.getBinding();
            binding4.linInfo.setVisibility(0);
            try {
                UserInfo userInfo11 = (UserInfo) ((HttpResult.Success) httpResult).getResult();
                if (userInfo11 != null) {
                    this.this$0.mDepartmentId = userInfo11.getDepartmentId();
                    this.this$0.mDepartment = userInfo11.getDepart();
                    this.this$0.mClassId = userInfo11.getClassId();
                    this.this$0.mSex = userInfo11.getSex();
                    binding5 = this.this$0.getBinding();
                    binding5.edtDepart.setFocusableInTouchMode(TextUtils.isEmpty(userInfo11.getDepart()) && !userInfo11.isHasEnum());
                    binding6 = this.this$0.getBinding();
                    binding6.rlDepart.setClickable(TextUtils.isEmpty(userInfo11.getDepart()) && userInfo11.isHasEnum());
                    binding7 = this.this$0.getBinding();
                    binding7.tvSex.setClickable(userInfo11.getSex() == -1);
                    binding8 = this.this$0.getBinding();
                    binding8.tvEnterYear.setClickable(true ^ userInfo11.isHasGrade());
                    userInfo = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo);
                    String str = "";
                    userInfo.setName(TextUtils.isEmpty(userInfo11.getName()) ? "" : userInfo11.getName());
                    userInfo2 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo2);
                    userInfo2.setSex(userInfo11.getSex());
                    userInfo3 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo3);
                    userInfo3.setCampusId(TextUtils.isEmpty(userInfo11.getCampusId()) ? "" : userInfo11.getCampusId());
                    userInfo4 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo4);
                    if (!TextUtils.isEmpty(userInfo11.getDepart())) {
                        str = userInfo11.getDepart();
                    }
                    userInfo4.setDepart(str);
                    userInfo5 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo5);
                    userInfo5.setHasEnum(userInfo11.isHasEnum());
                    userInfo6 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo6);
                    userInfo6.setDepartmentId(userInfo11.getDepartmentId());
                    userInfo7 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo7);
                    userInfo7.setGiven(userInfo11.isGiven());
                    userInfo8 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo8);
                    userInfo8.setShowClassEnum(userInfo11.isShowClassEnum());
                    userInfo9 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo9);
                    userInfo9.setClassId(userInfo11.getClassId());
                    userInfo10 = this.this$0.mUserInfo;
                    Intrinsics.checkNotNull(userInfo10);
                    userInfo10.setGradeClass(userInfo11.getGradeClass());
                    this.this$0.setCheckLayoutState(userInfo11);
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.this$0.showToast(R.string.msg_check_failure);
            }
        } else if (httpResult instanceof HttpResult.Error) {
            if (this.this$0.isFinishing()) {
                return Unit.INSTANCE;
            }
            BindAccountActivity bindAccountActivity = this.this$0;
            String message = ((HttpResult.Error) httpResult).getException().getMessage();
            if (message == null) {
                message = this.this$0.getString(R.string.msg_check_failure);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            }
            bindAccountActivity.showToast(message);
            this.this$0.setUserInfoInvalid();
            binding3 = this.this$0.getBinding();
            binding3.linInfo.setVisibility(8);
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading()) {
            binding = this.this$0.getBinding();
            LeapInputField leapInputField = binding.edtName;
            String string = this.this$0.getString(R.string.txt_check);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            leapInputField.setRightText(string, Boxing.boxInt(ContextCompat.getColor(this.this$0, R.color.text_color_major)));
            binding2 = this.this$0.getBinding();
            binding2.edtName.getRightText().setEnabled(true);
        }
        return Unit.INSTANCE;
    }
}
