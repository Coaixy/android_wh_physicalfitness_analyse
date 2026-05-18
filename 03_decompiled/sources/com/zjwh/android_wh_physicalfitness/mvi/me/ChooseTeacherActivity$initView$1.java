package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.zjwh.android_wh_physicalfitness.adapter.ChooseTeacherAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityChooseTeacherBinding;
import com.zjwh.android_wh_physicalfitness.entity.TeacherResModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/ChooseTeacherActivity$initView$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", a.Q0, TtmlNode.ANNOTATION_POSITION_AFTER, "onTextChanged", TtmlNode.ANNOTATION_POSITION_BEFORE, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChooseTeacherActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseTeacherActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/ChooseTeacherActivity$initView$1\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,172:1\n107#2:173\n79#2,22:174\n*S KotlinDebug\n*F\n+ 1 ChooseTeacherActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/ChooseTeacherActivity$initView$1\n*L\n48#1:173\n48#1:174,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseTeacherActivity$initView$1 implements TextWatcher {
    final /* synthetic */ ChooseTeacherActivity this$0;

    public ChooseTeacherActivity$initView$1(ChooseTeacherActivity chooseTeacherActivity) {
        this.this$0 = chooseTeacherActivity;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@NotNull Editable s) {
        List list;
        ActivityChooseTeacherBinding binding;
        List list2;
        List<TeacherResModel> list3;
        ChooseTeacherAdapter chooseTeacherAdapter;
        List list4;
        List list5;
        TeacherResModel addEmptyTeacherBean;
        Intrinsics.checkNotNullParameter(s, "s");
        list = this.this$0.mShowList;
        list.clear();
        binding = this.this$0.getBinding();
        String valueOf = String.valueOf(binding.etSearch.getText());
        int length = valueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) valueOf.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String obj = valueOf.subSequence(i, length + 1).toString();
        list2 = this.this$0.teacherResModels;
        if (list2 != null) {
            if (TextUtils.isEmpty(obj)) {
                list5 = this.this$0.mShowList;
                addEmptyTeacherBean = this.this$0.addEmptyTeacherBean();
                list5.add(addEmptyTeacherBean);
            }
            list3 = this.this$0.teacherResModels;
            Intrinsics.checkNotNull(list3);
            for (TeacherResModel teacherResModel : list3) {
                String teacherName = teacherResModel.getTeacherName();
                Intrinsics.checkNotNull(teacherName);
                if (StringsKt.startsWith$default(teacherName, obj, false, 2, (Object) null)) {
                    list4 = this.this$0.mShowList;
                    list4.add(teacherResModel);
                }
                chooseTeacherAdapter = this.this$0.mAdapter;
                if (chooseTeacherAdapter != null) {
                    chooseTeacherAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@NotNull CharSequence s, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s, "s");
    }
}
