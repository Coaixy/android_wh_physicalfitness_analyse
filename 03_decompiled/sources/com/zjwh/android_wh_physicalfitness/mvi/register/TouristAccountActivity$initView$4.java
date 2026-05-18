package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.text.TextUtils;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityTouristAccountBinding;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TouristAccountActivity$initView$4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TouristAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouristAccountActivity$initView$4(TouristAccountActivity touristAccountActivity) {
        super(0);
        this.this$0 = touristAccountActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivityTouristAccountBinding binding;
        TouristAccountViewModel myViewModel;
        TouristAccountViewModel myViewModel2;
        TouristAccountViewModel myViewModel3;
        TouristAccountViewModel myViewModel4;
        TouristAccountViewModel myViewModel5;
        TouristAccountViewModel myViewModel6;
        binding = this.this$0.getBinding();
        final String obj = StringsKt.trim((CharSequence) binding.inputUserName.getText()).toString();
        if (TextUtils.isEmpty(obj)) {
            Utils.showNifty(this.this$0, R.string.msg_invalid_name);
            return;
        }
        if (Utils.containsEmoji(obj)) {
            Utils.showNifty(this.this$0, R.string.txt_no_emoji);
            return;
        }
        myViewModel = this.this$0.getMyViewModel();
        if (myViewModel.getMImgPath() != null) {
            myViewModel4 = this.this$0.getMyViewModel();
            if (!Intrinsics.areEqual(myViewModel4.getMImgPath(), "")) {
                myViewModel5 = this.this$0.getMyViewModel();
                myViewModel6 = this.this$0.getMyViewModel();
                String mImgPath = myViewModel6.getMImgPath();
                Intrinsics.checkNotNull(mImgPath);
                File file = new File(mImgPath);
                final TouristAccountActivity touristAccountActivity = this.this$0;
                myViewModel5.uploadFile(file, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountActivity$initView$4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable String str) {
                        TouristAccountViewModel myViewModel7;
                        TouristAccountViewModel myViewModel8;
                        myViewModel7 = TouristAccountActivity.this.getMyViewModel();
                        String str2 = obj;
                        myViewModel8 = TouristAccountActivity.this.getMyViewModel();
                        String valueOf = String.valueOf(myViewModel8.getMSex());
                        final TouristAccountActivity touristAccountActivity2 = TouristAccountActivity.this;
                        myViewModel7.getVisitorUserinfo(str2, valueOf, touristAccountActivity2, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountActivity.initView.4.1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                                invoke2(str3);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@Nullable String str3) {
                                UserManager.getInstance().logoutUser();
                                ActivityStack.INSTANCE.returnToLogin(TouristAccountActivity.this);
                            }
                        });
                    }
                }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountActivity$initView$4.2
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        myViewModel2 = this.this$0.getMyViewModel();
        myViewModel3 = this.this$0.getMyViewModel();
        String valueOf = String.valueOf(myViewModel3.getMSex());
        final TouristAccountActivity touristAccountActivity2 = this.this$0;
        myViewModel2.getVisitorUserinfo(obj, valueOf, touristAccountActivity2, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountActivity$initView$4.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                UserManager.getInstance().logoutUser();
                ActivityStack.INSTANCE.returnToLogin(TouristAccountActivity.this);
            }
        });
    }
}
