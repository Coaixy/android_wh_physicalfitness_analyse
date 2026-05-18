package com.zjwh.android_wh_physicalfitness.utils;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.viewbinding.ViewBinding;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ?\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u000fJ+\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0015J+\u0010\u0016\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BindingReflex;", "", "()V", "reflexViewBinding", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroidx/viewbinding/ViewBinding;", "aClass", "Ljava/lang/Class;", "from", "Landroid/view/LayoutInflater;", "(Ljava/lang/Class;Landroid/view/LayoutInflater;)Landroidx/viewbinding/ViewBinding;", "viewGroup", "Landroid/view/ViewGroup;", "b", "", "(Ljava/lang/Class;Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Landroidx/viewbinding/ViewBinding;", "reflexViewModel", "VM", "Landroidx/lifecycle/ViewModel;", "owner", "Landroidx/lifecycle/ViewModelStoreOwner;", "(Ljava/lang/Class;Landroidx/lifecycle/ViewModelStoreOwner;)Landroidx/lifecycle/ViewModel;", "reflexViewModelShared", "fragment", "Landroidx/fragment/app/Fragment;", "(Ljava/lang/Class;Landroidx/fragment/app/Fragment;)Landroidx/lifecycle/ViewModel;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindingReflex {

    @NotNull
    public static final BindingReflex INSTANCE = new BindingReflex();

    private BindingReflex() {
    }

    private final <VM extends ViewModel> VM reflexViewModel(Class<?> aClass, ViewModelStoreOwner owner) {
        Class cls;
        try {
            Type genericSuperclass = aClass.getGenericSuperclass();
            Objects.requireNonNull(genericSuperclass);
            Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                try {
                    Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
                    cls = (Class) type;
                } catch (Exception unused) {
                }
                if (ViewModel.class.isAssignableFrom(cls)) {
                    return (VM) new ViewModelProvider(owner).get(cls);
                }
            }
            Class<? super Object> superclass = aClass.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
            return (VM) reflexViewModel(superclass, owner);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("ViewModel初始化失败");
        }
    }

    private final <VM extends ViewModel> VM reflexViewModelShared(Class<?> aClass, Fragment fragment) {
        Class cls;
        try {
            Type genericSuperclass = aClass.getGenericSuperclass();
            Objects.requireNonNull(genericSuperclass);
            Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                try {
                    Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
                    cls = (Class) type;
                } catch (Exception unused) {
                }
                if (ViewModel.class.isAssignableFrom(cls)) {
                    FragmentActivity requireActivity = fragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    return (VM) new ViewModelProvider(requireActivity).get(cls);
                }
            }
            Class<? super Object> superclass = aClass.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
            return (VM) reflexViewModelShared(superclass, fragment);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("ViewModel初始化失败");
        }
    }

    @NotNull
    public final <V extends ViewBinding> V reflexViewBinding(@NotNull Class<?> aClass, @Nullable LayoutInflater from) {
        Class cls;
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        try {
            Type genericSuperclass = aClass.getGenericSuperclass();
            for (Class<? super Object> superclass = aClass.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
                if (genericSuperclass instanceof ParameterizedType) {
                    for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                        try {
                            Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
                            cls = (Class) type;
                        } catch (Exception unused) {
                        }
                        if (ViewBinding.class.isAssignableFrom(cls)) {
                            Object invoke = cls.getMethod("inflate", LayoutInflater.class).invoke(null, from);
                            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type V of com.zjwh.android_wh_physicalfitness.utils.BindingReflex.reflexViewBinding");
                            return (V) invoke;
                        }
                    }
                }
                genericSuperclass = superclass.getGenericSuperclass();
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
        throw new RuntimeException("ViewBinding reflection failed");
    }

    private final <V extends ViewBinding> V reflexViewBinding(Class<?> aClass, LayoutInflater from, ViewGroup viewGroup, boolean b) {
        Class cls;
        try {
            Type genericSuperclass = aClass.getGenericSuperclass();
            Objects.requireNonNull(genericSuperclass);
            Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                try {
                    Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
                    cls = (Class) type;
                } catch (Exception unused) {
                }
                if (ViewBinding.class.isAssignableFrom(cls)) {
                    Object invoke = cls.getDeclaredMethod("inflate", LayoutInflater.class, ViewGroup.class, Boolean.TYPE).invoke(null, from, viewGroup, Boolean.valueOf(b));
                    Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type V of com.zjwh.android_wh_physicalfitness.utils.BindingReflex.reflexViewBinding");
                    return (V) invoke;
                }
            }
            Class<? super Object> superclass = aClass.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
            V v = (V) reflexViewBinding(superclass, from, viewGroup, b);
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type V of com.zjwh.android_wh_physicalfitness.utils.BindingReflex.reflexViewBinding");
            return v;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            throw new RuntimeException("ViewBinding初始化失败");
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            throw new RuntimeException("ViewBinding初始化失败");
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            throw new RuntimeException("ViewBinding初始化失败");
        }
    }
}
