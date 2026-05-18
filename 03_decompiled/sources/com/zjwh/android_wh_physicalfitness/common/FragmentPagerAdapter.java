package com.zjwh.android_wh_physicalfitness.common;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ!\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00028\u00002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0002\u0010\u001aJ)\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00028\u00002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001cH\u0016J\u001c\u0010\u001f\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0002\u0018\u00010!H\u0016J\u0015\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00020\u001cH\u0016¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001cH\u0016J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016J\u0012\u0010+\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\u001cH\u0016J\u000f\u0010,\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u0018H\u0002J\b\u0010/\u001a\u00020\u0018H\u0016J\u0010\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0011H\u0016J\b\u00102\u001a\u00020\u0018H\u0016J \u00103\u001a\u00020\u00182\u0006\u00104\u001a\u0002052\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u00106\u001a\u00020\u00182\u0006\u00104\u001a\u000205H\u0016R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter;", "F", "Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/FragmentPagerAdapter;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "fragment", "(Landroidx/fragment/app/Fragment;)V", "manager", "Landroidx/fragment/app/FragmentManager;", "(Landroidx/fragment/app/FragmentManager;)V", "fragmentSet", "", "fragmentTitle", "", "lazyMode", "", "modeNone", "showFragment", "Landroidx/fragment/app/Fragment;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "addFragment", "", "title", "(Landroidx/fragment/app/Fragment;Ljava/lang/CharSequence;)V", "index", "", "(Landroidx/fragment/app/Fragment;Ljava/lang/CharSequence;I)V", "getCount", "getFragmentIndex", "clazz", "Ljava/lang/Class;", "getItem", "position", "(I)Landroidx/fragment/app/Fragment;", "getItemId", "", "getItemPosition", "object", "", "getListFragment", "getPageTitle", "getShowFragment", "()Landroidx/fragment/app/Fragment;", "refreshLazyMode", "removeFragment", "setLazyMode", "lazy", "setModeNone", "setPrimaryItem", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "startUpdate", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFragmentPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentPagerAdapter.kt\ncom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1864#2,3:176\n*S KotlinDebug\n*F\n+ 1 FragmentPagerAdapter.kt\ncom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter\n*L\n100#1:176,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class FragmentPagerAdapter<F extends Fragment> extends androidx.fragment.app.FragmentPagerAdapter {

    @NotNull
    private final List<F> fragmentSet;

    @NotNull
    private final List<CharSequence> fragmentTitle;
    private boolean lazyMode;
    private boolean modeNone;

    @Nullable
    private F showFragment;

    @Nullable
    private ViewPager viewPager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentPagerAdapter(@NotNull FragmentManager manager) {
        super(manager, 1);
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.fragmentSet = new ArrayList();
        this.fragmentTitle = new ArrayList();
        this.lazyMode = true;
        this.modeNone = true;
    }

    public static /* synthetic */ void addFragment$default(FragmentPagerAdapter fragmentPagerAdapter, Fragment fragment, CharSequence charSequence, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFragment");
        }
        if ((i & 2) != 0) {
            charSequence = null;
        }
        fragmentPagerAdapter.addFragment((FragmentPagerAdapter) fragment, charSequence);
    }

    private final void refreshLazyMode() {
        ViewPager viewPager = this.viewPager;
        if (viewPager == null || viewPager == null) {
            return;
        }
        viewPager.setOffscreenPageLimit(this.lazyMode ? getCount() : 1);
    }

    @JvmOverloads
    public final void addFragment(@NotNull F fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        addFragment$default(this, fragment, null, 2, null);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.fragmentSet.size();
    }

    public int getFragmentIndex(@Nullable Class<? extends Fragment> clazz) {
        if (clazz == null) {
            return -1;
        }
        int size = this.fragmentSet.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(clazz.getName(), this.fragmentSet.get(i).getClass().getName())) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    @NotNull
    public F getItem(int position) {
        return this.fragmentSet.get(position);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public long getItemId(int position) {
        return getItem(position).hashCode();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return this.modeNone ? -1 : -2;
    }

    @NotNull
    public List<F> getListFragment() {
        return this.fragmentSet;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        return this.fragmentTitle.get(position);
    }

    @Nullable
    public F getShowFragment() {
        return this.showFragment;
    }

    public void removeFragment() {
        if (this.fragmentSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : this.fragmentSet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add((Fragment) obj);
            i = i2;
        }
        this.fragmentSet.removeAll(arrayList);
    }

    public void setLazyMode(boolean lazy) {
        this.lazyMode = lazy;
        refreshLazyMode();
    }

    public void setModeNone() {
        this.modeNone = false;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.setPrimaryItem(container, position, object);
        if (getShowFragment() != object) {
            this.showFragment = (F) object;
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void startUpdate(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.startUpdate(container);
        if (container instanceof ViewPager) {
            this.viewPager = (ViewPager) container;
            refreshLazyMode();
        }
    }

    public static /* synthetic */ void addFragment$default(FragmentPagerAdapter fragmentPagerAdapter, Fragment fragment, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFragment");
        }
        if ((i2 & 2) != 0) {
            charSequence = null;
        }
        fragmentPagerAdapter.addFragment(fragment, charSequence, i);
    }

    @JvmOverloads
    public final void addFragment(@NotNull F fragment, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        addFragment$default(this, fragment, null, i, 2, null);
    }

    @JvmOverloads
    public void addFragment(@NotNull F fragment, @Nullable CharSequence title) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragmentSet.add(fragment);
        List<CharSequence> list = this.fragmentTitle;
        if (title == null) {
            title = "";
        }
        list.add(title);
        if (this.viewPager == null) {
            return;
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FragmentPagerAdapter(@org.jetbrains.annotations.NotNull androidx.fragment.app.FragmentActivity r2) {
        /*
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.fragment.app.FragmentManager r2 = r2.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter.<init>(androidx.fragment.app.FragmentActivity):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FragmentPagerAdapter(@org.jetbrains.annotations.NotNull androidx.fragment.app.Fragment r2) {
        /*
            r1 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.fragment.app.FragmentManager r2 = r2.getChildFragmentManager()
            java.lang.String r0 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter.<init>(androidx.fragment.app.Fragment):void");
    }

    @JvmOverloads
    public void addFragment(@NotNull F fragment, @Nullable CharSequence title, int index) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragmentSet.add(index, fragment);
        List<CharSequence> list = this.fragmentTitle;
        if (title == null) {
            title = "";
        }
        list.add(index, title);
        if (this.viewPager == null) {
            return;
        }
        notifyDataSetChanged();
    }
}
