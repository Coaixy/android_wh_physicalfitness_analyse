package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.mvi.me.ChangeMyClassActivity;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersonalInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$onOnclick$1$9\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,680:1\n731#2,9:681\n37#3,2:690\n*S KotlinDebug\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$onOnclick$1$9\n*L\n464#1:681,9\n465#1:690,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PersonalInfoActivity$onOnclick$1$9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PersonalInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalInfoActivity$onOnclick$1$9(PersonalInfoActivity personalInfoActivity) {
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
        UserInfo userInfo;
        UserInfo userInfo2;
        UserInfo userInfo3;
        UserInfo userInfo4;
        List emptyList;
        ChangeMyClassActivity.Companion companion = ChangeMyClassActivity.INSTANCE;
        PersonalInfoActivity personalInfoActivity = this.this$0;
        userInfo = personalInfoActivity.user;
        Intrinsics.checkNotNull(userInfo);
        int departmentId = userInfo.getDepartmentId();
        userInfo2 = this.this$0.user;
        Intrinsics.checkNotNull(userInfo2);
        String depart = userInfo2.getDepart();
        userInfo3 = this.this$0.user;
        Intrinsics.checkNotNull(userInfo3);
        int unid = userInfo3.getUnid();
        userInfo4 = this.this$0.user;
        Intrinsics.checkNotNull(userInfo4);
        String campusName = userInfo4.getCampusName();
        Intrinsics.checkNotNullExpressionValue(campusName, "getCampusName(...)");
        List<String> split = new Regex(PPSLabelView.Code).split(campusName, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        emptyList = CollectionsKt.emptyList();
        companion.start(personalInfoActivity, departmentId, depart, unid, ((String[]) emptyList.toArray(new String[0]))[0]);
    }
}
