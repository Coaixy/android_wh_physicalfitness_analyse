package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.cdo.oaps.ad.Launcher;
import com.google.zxing.client.result.ExpandedProductParsedResult;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityPersonalInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersonalInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$onOnclick$1$5\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,680:1\n107#2:681\n79#2,22:682\n*S KotlinDebug\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$onOnclick$1$5\n*L\n423#1:681\n423#1:682,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PersonalInfoActivity$onOnclick$1$5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PersonalInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalInfoActivity$onOnclick$1$5(PersonalInfoActivity personalInfoActivity) {
        super(0);
        this.this$0 = personalInfoActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivityPersonalInfoBinding binding;
        UserInfo userInfo;
        String str;
        try {
            final ArrayList arrayList = new ArrayList();
            for (int i = 1; i <= 200; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                arrayList.add(sb.toString());
            }
            binding = this.this$0.getBinding();
            String valueOf = String.valueOf(binding.tvWeight.getRightText());
            int length = valueOf.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.compare((int) valueOf.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String obj = valueOf.subSequence(i2, length + 1).toString();
            userInfo = this.this$0.user;
            Intrinsics.checkNotNull(userInfo);
            String str2 = (String) (userInfo.getSex() == 0 ? arrayList.get(49) : arrayList.get(59));
            Intrinsics.checkNotNull(str2);
            if (StringsKt.contains$default((CharSequence) obj, (CharSequence) ExpandedProductParsedResult.KILOGRAM, false, 2, (Object) null)) {
                String substring = obj.substring(0, StringsKt.indexOf$default((CharSequence) obj, ExpandedProductParsedResult.KILOGRAM, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                str = substring;
            } else {
                str = str2;
            }
            PersonalInfoActivity personalInfoActivity = this.this$0;
            String string = personalInfoActivity.getString(R.string.txt_sel_weight);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            final PersonalInfoActivity personalInfoActivity2 = this.this$0;
            new RollSelectDialog.Builder(personalInfoActivity, string, arrayList, str, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.PersonalInfoActivity$onOnclick$1$5.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(int i3) {
                    ActivityPersonalInfoBinding binding2;
                    binding2 = PersonalInfoActivity.this.getBinding();
                    SettingBar settingBar = binding2.tvWeight;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String format = String.format("%sCM", Arrays.copyOf(new Object[]{arrayList.get(i3)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    settingBar.setRightText(format);
                    try {
                        PersonalInfoActivity.this.changeHeightAndWeight(i3 + 1, 2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }
            }).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
