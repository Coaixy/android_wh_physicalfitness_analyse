package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.SchoolListStickyAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.SearchSchoolResultAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySearchSchoolBinding;
import com.zjwh.android_wh_physicalfitness.entity.School;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.SchoolListEvt;
import com.zjwh.android_wh_physicalfitness.mvi.choose.SearchSchoolActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001-B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0014J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u0017H\u0014J0\u0010 \u001a\u00020\u00172\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/SearchSchoolActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivitySearchSchoolBinding;", "Landroid/widget/AdapterView$OnItemClickListener;", "()V", "oeal", "Landroid/widget/TextView$OnEditorActionListener;", "getOeal", "()Landroid/widget/TextView$OnEditorActionListener;", "setOeal", "(Landroid/widget/TextView$OnEditorActionListener;)V", "resultAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SearchSchoolResultAdapter;", "schoollist", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/School;", "Lkotlin/collections/ArrayList;", "searchResult", "stickyAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SchoolListStickyAdapter;", "textWatcher", "Landroid/text/TextWatcher;", "getSchoolList", "", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/SchoolListEvt;", a.c, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onItemClick", "parent", "Landroid/widget/AdapterView;", "view", "Landroid/view/View;", "position", "", "id", "", "refreshSearchResult", "text", "", "searchSchool", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SearchSchoolActivity extends BaseActivity<ActivitySearchSchoolBinding> implements AdapterView.OnItemClickListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private SearchSchoolResultAdapter resultAdapter;

    @Nullable
    private SchoolListStickyAdapter stickyAdapter;

    @NotNull
    private ArrayList<School> schoollist = new ArrayList<>();

    @NotNull
    private ArrayList<School> searchResult = new ArrayList<>();

    @NotNull
    private final TextWatcher textWatcher = new TextWatcher() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.SearchSchoolActivity$textWatcher$1
        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            ActivitySearchSchoolBinding binding;
            ActivitySearchSchoolBinding binding2;
            ActivitySearchSchoolBinding binding3;
            ActivitySearchSchoolBinding binding4;
            ActivitySearchSchoolBinding binding5;
            ActivitySearchSchoolBinding binding6;
            ActivitySearchSchoolBinding binding7;
            Intrinsics.checkNotNullParameter(s, "s");
            binding = SearchSchoolActivity.this.getBinding();
            String obj = StringsKt.trim((CharSequence) String.valueOf(binding.etSearch.getText())).toString();
            if (TextUtils.isEmpty(obj)) {
                binding5 = SearchSchoolActivity.this.getBinding();
                binding5.schoolList.setVisibility(0);
                binding6 = SearchSchoolActivity.this.getBinding();
                binding6.shandle.setVisibility(0);
                binding7 = SearchSchoolActivity.this.getBinding();
                binding7.llSearchResult.setVisibility(4);
                return;
            }
            binding2 = SearchSchoolActivity.this.getBinding();
            binding2.shandle.setVisibility(4);
            binding3 = SearchSchoolActivity.this.getBinding();
            binding3.schoolList.setVisibility(4);
            binding4 = SearchSchoolActivity.this.getBinding();
            binding4.llSearchResult.setVisibility(0);
            SearchSchoolActivity.this.searchSchool(obj);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    };

    @NotNull
    private TextView.OnEditorActionListener oeal = new TextView.OnEditorActionListener() { // from class: zr0
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            boolean oeal$lambda$0;
            oeal$lambda$0 = SearchSchoolActivity.oeal$lambda$0(SearchSchoolActivity.this, textView, i, keyEvent);
            return oeal$lambda$0;
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/SearchSchoolActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean oeal$lambda$0(SearchSchoolActivity searchSchoolActivity, TextView textView, int i, KeyEvent keyEvent);

    private final native void refreshSearchResult(String text);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void searchSchool(String text);

    @NotNull
    public final TextView.OnEditorActionListener getOeal() {
        return this.oeal;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final native void getSchoolList(@Nullable SchoolListEvt evt);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onCreate(@Nullable Bundle savedInstanceState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // android.widget.AdapterView.OnItemClickListener
    public native void onItemClick(@Nullable AdapterView<?> parent, @Nullable View view, int position, long id);

    public final native void setOeal(@NotNull TextView.OnEditorActionListener onEditorActionListener);
}
