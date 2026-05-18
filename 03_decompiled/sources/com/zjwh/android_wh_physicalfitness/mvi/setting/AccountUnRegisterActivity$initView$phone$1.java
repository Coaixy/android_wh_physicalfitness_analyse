package com.zjwh.android_wh_physicalfitness.mvi.setting;

import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AccountUnRegisterActivity$initView$phone$1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $userPhone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountUnRegisterActivity$initView$phone$1(String str) {
        super(0);
        this.$userPhone = str;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        if (this.$userPhone.length() > 7) {
            String userPhone = this.$userPhone;
            Intrinsics.checkNotNullExpressionValue(userPhone, "$userPhone");
            String substring = userPhone.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            sb.append(substring);
            sb.append("****");
            String userPhone2 = this.$userPhone;
            Intrinsics.checkNotNullExpressionValue(userPhone2, "$userPhone");
            String substring2 = userPhone2.substring(this.$userPhone.length() - 4, this.$userPhone.length());
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            sb.append(substring2);
        }
        return sb.toString();
    }
}
