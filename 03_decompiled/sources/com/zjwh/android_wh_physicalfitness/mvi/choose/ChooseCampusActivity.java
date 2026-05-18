package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.app.Activity;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.TextView;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityChooseSchoolBinding;
import com.zjwh.android_wh_physicalfitness.entity.School;
import com.zjwh.android_wh_physicalfitness.view.MyLetterListView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import se.emilsjolander.stickylistheaders.StickyListHeadersAdapter;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0014J\b\u0010\u001d\u001a\u00020\u0019H\u0014J\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0006\u0010!\u001a\u00020\u0019R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityChooseSchoolBinding;", "()V", "adapter", "Lse/emilsjolander/stickylistheaders/StickyListHeadersAdapter;", "alphaIndexer", "Landroid/util/ArrayMap;", "", "", "handler", "Landroid/os/Handler;", "overlay", "Landroid/widget/TextView;", "overlayThread", "Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity$OverlayThread;", "schoolList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/School;", "Lkotlin/collections/ArrayList;", "windowManager", "Landroid/view/WindowManager;", "getAlpha", "str", "getSchoolList", "", a.c, "initOverlay", "initView", "onDestroy", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", com.hihonor.adsdk.base.g.j.e.a.N0, "Companion", "LetterListViewListener", "OverlayThread", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChooseCampusActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseCampusActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,221:1\n107#2:222\n79#2,22:223\n107#2:245\n79#2,22:246\n*S KotlinDebug\n*F\n+ 1 ChooseCampusActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity\n*L\n127#1:222\n127#1:223,22\n130#1:245\n130#1:246,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseCampusActivity extends BaseActivity<ActivityChooseSchoolBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private StickyListHeadersAdapter adapter;

    @Nullable
    private ArrayMap<String, Integer> alphaIndexer;

    @Nullable
    private Handler handler;

    @Nullable
    private TextView overlay;

    @Nullable
    private OverlayThread overlayThread;

    @Nullable
    private ArrayList<School> schoolList;

    @Nullable
    private WindowManager windowManager;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity$LetterListViewListener;", "Lcom/zjwh/android_wh_physicalfitness/view/MyLetterListView$OnTouchingLetterChangedListener;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity;)V", "onTouchingLetterChanged", "", "s", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class LetterListViewListener implements MyLetterListView.OnTouchingLetterChangedListener {
        public LetterListViewListener() {
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.MyLetterListView.OnTouchingLetterChangedListener
        public void onTouchingLetterChanged(@NotNull String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            ArrayMap arrayMap = ChooseCampusActivity.this.alphaIndexer;
            Intrinsics.checkNotNull(arrayMap);
            if (arrayMap.get(s) != null) {
                ArrayMap arrayMap2 = ChooseCampusActivity.this.alphaIndexer;
                Intrinsics.checkNotNull(arrayMap2);
                Object obj = arrayMap2.get(s);
                Intrinsics.checkNotNull(obj);
                ChooseCampusActivity.access$getBinding(ChooseCampusActivity.this).schoolList.setSelection(((Number) obj).intValue());
                TextView textView = ChooseCampusActivity.this.overlay;
                Intrinsics.checkNotNull(textView);
                textView.setText(s);
                TextView textView2 = ChooseCampusActivity.this.overlay;
                Intrinsics.checkNotNull(textView2);
                textView2.setVisibility(0);
                Handler handler = ChooseCampusActivity.this.handler;
                Intrinsics.checkNotNull(handler);
                OverlayThread overlayThread = ChooseCampusActivity.this.overlayThread;
                Intrinsics.checkNotNull(overlayThread);
                handler.removeCallbacks(overlayThread);
                Handler handler2 = ChooseCampusActivity.this.handler;
                Intrinsics.checkNotNull(handler2);
                OverlayThread overlayThread2 = ChooseCampusActivity.this.overlayThread;
                Intrinsics.checkNotNull(overlayThread2);
                handler2.postDelayed(overlayThread2, 1500L);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity$OverlayThread;", "Ljava/lang/Runnable;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity;)V", "run", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class OverlayThread implements Runnable {
        public OverlayThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = ChooseCampusActivity.this.overlay;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public static final /* synthetic */ ActivityChooseSchoolBinding access$getBinding(ChooseCampusActivity chooseCampusActivity) {
        return chooseCampusActivity.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native String getAlpha(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getSchoolList();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(ChooseCampusActivity chooseCampusActivity, AdapterView adapterView, View view, int i, long j);

    private final native void initOverlay();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int sort$lambda$3(Function2 function2, Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int sort$lambda$5$lambda$4(School school, School school2);

    @JvmStatic
    public static final native void start(@NotNull Activity activity);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    public final native void sort();
}
