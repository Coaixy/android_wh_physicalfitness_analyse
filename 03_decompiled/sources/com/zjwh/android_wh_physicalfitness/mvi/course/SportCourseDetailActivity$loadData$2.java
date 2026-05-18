package com.zjwh.android_wh_physicalfitness.mvi.course;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportCourseDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.course.CourseEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.course.SportCourseDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.course.SportCourseDetailActivity$loadData$2;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/course/SportCourseDetailActivity$loadData$2", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/course/CourseEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCourseDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCourseDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/course/SportCourseDetailActivity$loadData$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,148:1\n256#2,2:149\n256#2,2:151\n*S KotlinDebug\n*F\n+ 1 SportCourseDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/course/SportCourseDetailActivity$loadData$2\n*L\n56#1:149,2\n57#1:151,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportCourseDetailActivity$loadData$2 implements HttpCallback<CourseEntity> {
    final /* synthetic */ SportCourseDetailActivity this$0;

    public SportCourseDetailActivity$loadData$2(SportCourseDetailActivity sportCourseDetailActivity) {
        this.this$0 = sportCourseDetailActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$1$lambda$0(final SportCourseDetailActivity this$0, final CourseEntity item) {
        ActivitySportCourseDetailBinding binding;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        binding = this$0.getBinding();
        AppCompatImageView ivPlay = binding.ivPlay;
        Intrinsics.checkNotNullExpressionValue(ivPlay, "ivPlay");
        AppExtendKt.setOnClickListen$default(ivPlay, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.course.SportCourseDetailActivity$loadData$2$onSuccess$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                boolean isPrivilegeUser = UserManager.getInstance().getUserInfo().isPrivilegeUser();
                Integer courseType = CourseEntity.this.getCourseType();
                int intValue = courseType != null ? courseType.intValue() : 1;
                String videoUrl = CourseEntity.this.getVideoUrl();
                if (videoUrl == null || videoUrl.length() == 0) {
                    return;
                }
                if (isPrivilegeUser) {
                    this$0.startVideoPlay(CourseEntity.this.getVideoUrl());
                    return;
                }
                if (intValue == 1) {
                    this$0.startVideoPlay(CourseEntity.this.getVideoUrl());
                } else if (intValue == 2) {
                    this$0.showVipDialog();
                } else {
                    this$0.startVideoPlay(CourseEntity.this.getVideoUrl());
                }
            }
        }, 1, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable final CourseEntity result) {
        ActivitySportCourseDetailBinding binding;
        ActivitySportCourseDetailBinding binding2;
        ActivitySportCourseDetailBinding binding3;
        ActivitySportCourseDetailBinding binding4;
        ActivitySportCourseDetailBinding binding5;
        ActivitySportCourseDetailBinding binding6;
        ActivitySportCourseDetailBinding binding7;
        ActivitySportCourseDetailBinding binding8;
        if (result != null) {
            final SportCourseDetailActivity sportCourseDetailActivity = this.this$0;
            binding = sportCourseDetailActivity.getBinding();
            ImageView ivCourseBackground = binding.ivCourseBackground;
            Intrinsics.checkNotNullExpressionValue(ivCourseBackground, "ivCourseBackground");
            GlideExtKt.loadEngine(ivCourseBackground, result.getPictureUrl()).load();
            binding2 = sportCourseDetailActivity.getBinding();
            TextView textView = binding2.tvTargetPeople;
            Integer targetPeople = result.getTargetPeople();
            String str = "零基础";
            if (targetPeople == null || targetPeople.intValue() != 1) {
                if (targetPeople != null && targetPeople.intValue() == 2) {
                    str = "运动小白";
                } else if (targetPeople != null && targetPeople.intValue() == 3) {
                    str = "初级运动者";
                } else if (targetPeople != null && targetPeople.intValue() == 4) {
                    str = "中级运动者";
                } else if (targetPeople != null && targetPeople.intValue() == 5) {
                    str = "高级运动者";
                }
            }
            textView.setText(str);
            binding3 = sportCourseDetailActivity.getBinding();
            TextView textView2 = binding3.tvExerciseDurationSec;
            Integer exerciseDurationSec = result.getExerciseDurationSec();
            textView2.setText(String.valueOf(exerciseDurationSec != null ? exerciseDurationSec.intValue() : 0));
            binding4 = sportCourseDetailActivity.getBinding();
            TextView textView3 = binding4.tvTargetBodyParts;
            String targetBodyParts = result.getTargetBodyParts();
            if (targetBodyParts == null) {
                targetBodyParts = "";
            }
            textView3.setText(targetBodyParts);
            binding5 = sportCourseDetailActivity.getBinding();
            ImageView ivVipIcon = binding5.ivVipIcon;
            Intrinsics.checkNotNullExpressionValue(ivVipIcon, "ivVipIcon");
            Integer courseType = result.getCourseType();
            ivVipIcon.setVisibility(courseType != null && courseType.intValue() == 2 ? 0 : 8);
            binding6 = sportCourseDetailActivity.getBinding();
            TextView tvCourseType = binding6.tvCourseType;
            Intrinsics.checkNotNullExpressionValue(tvCourseType, "tvCourseType");
            Integer courseType2 = result.getCourseType();
            tvCourseType.setVisibility(courseType2 != null && courseType2.intValue() == 1 ? 0 : 8);
            binding7 = sportCourseDetailActivity.getBinding();
            TextView textView4 = binding7.tvCourseTitle;
            String name = result.getName();
            if (name == null) {
                name = "";
            }
            textView4.setText(name);
            binding8 = sportCourseDetailActivity.getBinding();
            TextView textView5 = binding8.tvCourseContent;
            String introduce = result.getIntroduce();
            textView5.setText(introduce != null ? introduce : "");
            sportCourseDetailActivity.runOnUiThread(new Runnable() { // from class: jv0
                @Override // java.lang.Runnable
                public final void run() {
                    SportCourseDetailActivity$loadData$2.onSuccess$lambda$1$lambda$0(SportCourseDetailActivity.this, result);
                }
            });
        }
    }
}
