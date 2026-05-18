package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.DialogExamUploadBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J$\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010(\u001a\u00020\u0007H\u0016J\u001a\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0010H\u0016J\u0016\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020+2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000b¨\u00060"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogExamUploadBinding;", "confirmClickListener", "Lkotlin/Function0;", "", "getConfirmClickListener", "()Lkotlin/jvm/functions/Function0;", "setConfirmClickListener", "(Lkotlin/jvm/functions/Function0;)V", "examUpload", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog$ExamUploadDialogParam;", "scoreLevel", "", "", "[Ljava/lang/String;", "uploadClickListener", "getUploadClickListener", "setUploadClickListener", "getScoreStatue", "", "score", "totalScore", "levelMap", "", "getUnExamTitle", "Landroid/text/SpannableStringBuilder;", "title", "leg", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onStart", br.b.V, "manager", "Landroidx/fragment/app/FragmentManager;", "tag", "showDialog", "fm", "ExamUploadDialogParam", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamUploadDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamUploadDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,124:1\n215#2,2:125\n*S KotlinDebug\n*F\n+ 1 ExamUploadDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog\n*L\n100#1:125,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamUploadDialog extends DialogFragment {
    private DialogExamUploadBinding binding;

    @Nullable
    private ExamUploadDialogParam examUpload;

    @NotNull
    private String[] scoreLevel = {"不及格", "及格", "良", "优秀"};

    @NotNull
    private Function0<Unit> confirmClickListener = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog$confirmClickListener$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    };

    @NotNull
    private Function0<Unit> uploadClickListener = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog$uploadClickListener$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    };

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog$ExamUploadDialogParam;", "", "totalScore", "", "score", "unExamNum", "levelMap", "", "", "isFinish", "", "(IIILjava/util/Map;Z)V", "()Z", "getLevelMap", "()Ljava/util/Map;", "getScore", "()I", "getTotalScore", "getUnExamNum", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ExamUploadDialogParam {
        private final boolean isFinish;

        @NotNull
        private final Map<String, Integer> levelMap;
        private final int score;
        private final int totalScore;
        private final int unExamNum;

        public ExamUploadDialogParam(int i, int i2, int i3, @NotNull Map<String, Integer> levelMap, boolean z) {
            Intrinsics.checkNotNullParameter(levelMap, "levelMap");
            this.totalScore = i;
            this.score = i2;
            this.unExamNum = i3;
            this.levelMap = levelMap;
            this.isFinish = z;
        }

        public static /* synthetic */ ExamUploadDialogParam copy$default(ExamUploadDialogParam examUploadDialogParam, int i, int i2, int i3, Map map, boolean z, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = examUploadDialogParam.totalScore;
            }
            if ((i4 & 2) != 0) {
                i2 = examUploadDialogParam.score;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = examUploadDialogParam.unExamNum;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                map = examUploadDialogParam.levelMap;
            }
            Map map2 = map;
            if ((i4 & 16) != 0) {
                z = examUploadDialogParam.isFinish;
            }
            return examUploadDialogParam.copy(i, i5, i6, map2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final int getTotalScore() {
            return this.totalScore;
        }

        /* renamed from: component2, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* renamed from: component3, reason: from getter */
        public final int getUnExamNum() {
            return this.unExamNum;
        }

        @NotNull
        public final Map<String, Integer> component4() {
            return this.levelMap;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getIsFinish() {
            return this.isFinish;
        }

        @NotNull
        public final ExamUploadDialogParam copy(int totalScore, int score, int unExamNum, @NotNull Map<String, Integer> levelMap, boolean isFinish) {
            Intrinsics.checkNotNullParameter(levelMap, "levelMap");
            return new ExamUploadDialogParam(totalScore, score, unExamNum, levelMap, isFinish);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExamUploadDialogParam)) {
                return false;
            }
            ExamUploadDialogParam examUploadDialogParam = (ExamUploadDialogParam) other;
            return this.totalScore == examUploadDialogParam.totalScore && this.score == examUploadDialogParam.score && this.unExamNum == examUploadDialogParam.unExamNum && Intrinsics.areEqual(this.levelMap, examUploadDialogParam.levelMap) && this.isFinish == examUploadDialogParam.isFinish;
        }

        @NotNull
        public final Map<String, Integer> getLevelMap() {
            return this.levelMap;
        }

        public final int getScore() {
            return this.score;
        }

        public final int getTotalScore() {
            return this.totalScore;
        }

        public final int getUnExamNum() {
            return this.unExamNum;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.totalScore) * 31) + Integer.hashCode(this.score)) * 31) + Integer.hashCode(this.unExamNum)) * 31) + this.levelMap.hashCode()) * 31) + Boolean.hashCode(this.isFinish);
        }

        public final boolean isFinish() {
            return this.isFinish;
        }

        @NotNull
        public String toString() {
            return "ExamUploadDialogParam(totalScore=" + this.totalScore + ", score=" + this.score + ", unExamNum=" + this.unExamNum + ", levelMap=" + this.levelMap + ", isFinish=" + this.isFinish + ")";
        }
    }

    private final int getScoreStatue(int score, int totalScore, Map<String, Integer> levelMap) {
        if (score >= totalScore) {
            return 3;
        }
        for (Map.Entry<String, Integer> entry : levelMap.entrySet()) {
            List split$default = StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"-"}, false, 0, 6, (Object) null);
            if (split$default.size() == 2) {
                int parseInt = Integer.parseInt((String) split$default.get(0));
                if (score < Integer.parseInt((String) split$default.get(1)) && parseInt <= score) {
                    return entry.getValue().intValue();
                }
            }
        }
        return 0;
    }

    private final SpannableStringBuilder getUnExamTitle(String title, int leg) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(title);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFE7154")), 3, leg + 3, 33);
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1$lambda$0(ExamUploadDialogParam this_apply, ExamUploadDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this_apply.isFinish()) {
            this$0.confirmClickListener.invoke();
        }
        this$0.dismiss();
    }

    @NotNull
    public final Function0<Unit> getConfirmClickListener() {
        return this.confirmClickListener;
    }

    @NotNull
    public final Function0<Unit> getUploadClickListener() {
        return this.uploadClickListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.BaseDialog);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        CharSequence unExamTitle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogExamUploadBinding bind = DialogExamUploadBinding.bind(inflater.inflate(R.layout.dialog_exam_upload, container, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        final ExamUploadDialogParam examUploadDialogParam = this.examUpload;
        DialogExamUploadBinding dialogExamUploadBinding = null;
        if (examUploadDialogParam != null) {
            if (bind == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bind = null;
            }
            TextView textView = bind.tvTitle;
            if (examUploadDialogParam.isFinish()) {
                unExamTitle = "考核结束，您的分数";
            } else {
                unExamTitle = getUnExamTitle("您还有" + examUploadDialogParam.getUnExamNum() + "题未做，当前成绩为", String.valueOf(examUploadDialogParam.getUnExamNum()).length());
            }
            textView.setText(unExamTitle);
            DialogExamUploadBinding dialogExamUploadBinding2 = this.binding;
            if (dialogExamUploadBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding2 = null;
            }
            dialogExamUploadBinding2.tvScore.setText(String.valueOf(examUploadDialogParam.getScore()));
            int scoreStatue = getScoreStatue(examUploadDialogParam.getScore(), examUploadDialogParam.getTotalScore(), examUploadDialogParam.getLevelMap());
            DialogExamUploadBinding dialogExamUploadBinding3 = this.binding;
            if (dialogExamUploadBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding3 = null;
            }
            dialogExamUploadBinding3.tvScore.setTextColor(Color.parseColor(scoreStatue > 0 ? "#FF15CD85" : "#FFFE7154"));
            DialogExamUploadBinding dialogExamUploadBinding4 = this.binding;
            if (dialogExamUploadBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding4 = null;
            }
            dialogExamUploadBinding4.tvState.setText(this.scoreLevel[scoreStatue]);
            DialogExamUploadBinding dialogExamUploadBinding5 = this.binding;
            if (dialogExamUploadBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding5 = null;
            }
            dialogExamUploadBinding5.tvState.setBackgroundResource(scoreStatue > 0 ? R.drawable.shape_exam_score_green : R.drawable.shape_exam_score_red);
            DialogExamUploadBinding dialogExamUploadBinding6 = this.binding;
            if (dialogExamUploadBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding6 = null;
            }
            dialogExamUploadBinding6.tvState.setTextColor(Color.parseColor(scoreStatue > 0 ? "#FF15CD85" : "#FFFE7154"));
            DialogExamUploadBinding dialogExamUploadBinding7 = this.binding;
            if (dialogExamUploadBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding7 = null;
            }
            dialogExamUploadBinding7.tvLeft.setVisibility(examUploadDialogParam.isFinish() ? 8 : 0);
            DialogExamUploadBinding dialogExamUploadBinding8 = this.binding;
            if (dialogExamUploadBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding8 = null;
            }
            View view = dialogExamUploadBinding8.tvLine2;
            DialogExamUploadBinding dialogExamUploadBinding9 = this.binding;
            if (dialogExamUploadBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding9 = null;
            }
            view.setVisibility(dialogExamUploadBinding9.tvLeft.getVisibility());
            DialogExamUploadBinding dialogExamUploadBinding10 = this.binding;
            if (dialogExamUploadBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding10 = null;
            }
            dialogExamUploadBinding10.tvRight.setText(examUploadDialogParam.isFinish() ? "确认" : "继续答题");
            DialogExamUploadBinding dialogExamUploadBinding11 = this.binding;
            if (dialogExamUploadBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding11 = null;
            }
            dialogExamUploadBinding11.tvRight.setOnClickListener(new View.OnClickListener() { // from class: sk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ExamUploadDialog.onCreateView$lambda$1$lambda$0(ExamUploadDialog.ExamUploadDialogParam.this, this, view2);
                }
            });
            DialogExamUploadBinding dialogExamUploadBinding12 = this.binding;
            if (dialogExamUploadBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExamUploadBinding12 = null;
            }
            TextView tvLeft = dialogExamUploadBinding12.tvLeft;
            Intrinsics.checkNotNullExpressionValue(tvLeft, "tvLeft");
            AppExtendKt.setOnClickListen$default(tvLeft, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog$onCreateView$1$2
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
                    ExamUploadDialog.this.getUploadClickListener().invoke();
                    ExamUploadDialog.this.dismiss();
                }
            }, 1, null);
        }
        DialogExamUploadBinding dialogExamUploadBinding13 = this.binding;
        if (dialogExamUploadBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogExamUploadBinding = dialogExamUploadBinding13;
        }
        RelativeLayout root = dialogExamUploadBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        int i = requireContext().getResources().getDisplayMetrics().widthPixels;
        int i2 = requireContext().getResources().getDisplayMetrics().heightPixels;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(i, i2);
    }

    public final void setConfirmClickListener(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.confirmClickListener = function0;
    }

    public final void setUploadClickListener(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.uploadClickListener = function0;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(@NotNull FragmentManager manager, @Nullable String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            manager.beginTransaction().remove(this).commit();
            super.show(manager, tag);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void showDialog(@NotNull FragmentManager fm, @NotNull ExamUploadDialogParam examUpload) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(examUpload, "examUpload");
        this.examUpload = examUpload;
        setCancelable(!examUpload.isFinish());
        show(fm, ExamUploadDialog.class.getSimpleName());
    }
}
