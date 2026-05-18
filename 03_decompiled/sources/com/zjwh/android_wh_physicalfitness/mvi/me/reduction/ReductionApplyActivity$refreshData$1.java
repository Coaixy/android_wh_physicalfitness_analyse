package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReduceBtnStatus;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReduceBtnStatus;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionApplyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionApplyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity$refreshData$1\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,307:1\n325#2,4:308\n329#2,11:313\n340#2,2:325\n13309#3:312\n13310#3:324\n*S KotlinDebug\n*F\n+ 1 ReductionApplyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity$refreshData$1\n*L\n294#1:308,4\n294#1:313,11\n294#1:325,2\n294#1:312\n294#1:324\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyActivity$refreshData$1 extends Lambda implements Function1<ReduceBtnStatus, Unit> {
    final /* synthetic */ Function0<Unit> $step2;
    final /* synthetic */ ReductionApplyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionApplyActivity$refreshData$1(ReductionApplyActivity reductionApplyActivity, Function0<Unit> function0) {
        super(1);
        this.this$0 = reductionApplyActivity;
        this.$step2 = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(final ReductionApplyActivity this$0, View view) {
        boolean satisfyCondition;
        ActivityReductionApplyBinding binding;
        ReductionAdapter reductionAdapter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        satisfyCondition = this$0.satisfyCondition(true);
        if (satisfyCondition) {
            binding = this$0.getBinding();
            binding.tvCommit.setEnabled(false);
            reductionAdapter = this$0.adapter;
            if (reductionAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                reductionAdapter = null;
            }
            ReductionApplyActivity.upImg$default(this$0, reductionAdapter.realData(), null, 0, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$refreshData$1$1$1

                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$refreshData$1$1$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends Lambda implements Function1<String, Unit> {
                    final /* synthetic */ ReductionApplyActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(ReductionApplyActivity reductionApplyActivity) {
                        super(1);
                        this.this$0 = reductionApplyActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$lambda$0(ReductionApplyActivity this$0, View view) {
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.refreshData();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String launchReduction) {
                        ActivityReductionApplyBinding binding;
                        Intrinsics.checkNotNullParameter(launchReduction, "$this$launchReduction");
                        this.this$0.refreshData();
                        binding = this.this$0.getBinding();
                        TextView textView = binding.tvCommit;
                        final ReductionApplyActivity reductionApplyActivity = this.this$0;
                        textView.setOnClickListener(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0019: INVOKE 
                              (r3v4 'textView' android.widget.TextView)
                              (wrap:android.view.View$OnClickListener:0x0016: CONSTRUCTOR 
                              (r0v1 'reductionApplyActivity' com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity A[DONT_INLINE])
                             A[MD:(com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity):void (m), WRAPPED] call: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooO0O0.<init>(com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity):void type: CONSTRUCTOR)
                             VIRTUAL call: android.view.View.setOnClickListener(android.view.View$OnClickListener):void A[MD:(android.view.View$OnClickListener):void (c)] in method: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$refreshData$1$1$1.2.invoke(java.lang.String):void, file: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                            	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:310)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooO0O0, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:305)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 94 more
                            */
                        /*
                            this = this;
                            java.lang.String r0 = "$this$launchReduction"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity r3 = r2.this$0
                            com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity.access$refreshData(r3)
                            com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity r3 = r2.this$0
                            com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyBinding r3 = com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity.access$getBinding(r3)
                            android.widget.TextView r3 = r3.tvCommit
                            com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity r0 = r2.this$0
                            com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooO0O0 r1 = new com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooO0O0
                            r1.<init>(r0)
                            r3.setOnClickListener(r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$refreshData$1$1$1.AnonymousClass2.invoke2(java.lang.String):void");
                    }
                }

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String images) {
                    ReductionApplyViewModel viewModel;
                    ActivityReductionApplyBinding binding2;
                    Intrinsics.checkNotNullParameter(images, "images");
                    viewModel = ReductionApplyActivity.this.getViewModel();
                    binding2 = ReductionApplyActivity.this.getBinding();
                    String obj = binding2.etInput.getText().toString();
                    final ReductionApplyActivity reductionApplyActivity = ReductionApplyActivity.this;
                    viewModel.launchReduction(obj, images, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$refreshData$1$1$1.1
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
                            ActivityReductionApplyBinding binding3;
                            binding3 = ReductionApplyActivity.this.getBinding();
                            binding3.tvCommit.setEnabled(true);
                        }
                    }, new AnonymousClass2(ReductionApplyActivity.this));
                }
            }, 6, null);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ReduceBtnStatus reduceBtnStatus) {
        invoke2(reduceBtnStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ReduceBtnStatus btnReductionStatus) {
        ActivityReductionApplyBinding binding;
        ActivityReductionApplyBinding binding2;
        ActivityReductionApplyBinding binding3;
        ActivityReductionApplyBinding binding4;
        Intrinsics.checkNotNullParameter(btnReductionStatus, "$this$btnReductionStatus");
        binding = this.this$0.getBinding();
        binding.vReductionIcon.setVisibility(btnReductionStatus.wholeReduction() ? 0 : 8);
        binding2 = this.this$0.getBinding();
        binding2.applyReductionParent.setVisibility(!btnReductionStatus.isCommitCan() ? 8 : 0);
        binding3 = this.this$0.getBinding();
        binding3.bottomView.setVisibility(btnReductionStatus.isCommitCan() ? 0 : 8);
        if (btnReductionStatus.isCommitCan()) {
            binding4 = this.this$0.getBinding();
            TextView textView = binding4.tvCommit;
            final ReductionApplyActivity reductionApplyActivity = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooO00o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReductionApplyActivity$refreshData$1.invoke$lambda$0(ReductionApplyActivity.this, view);
                }
            });
        }
        if (!btnReductionStatus.isGoReductionListActivity()) {
            this.$step2.invoke();
            return;
        }
        ReductionApplyActivity reductionApplyActivity2 = this.this$0;
        reductionApplyActivity2.startActivity(new Intent(reductionApplyActivity2, (Class<?>) ReductionCommitRecordListActivity.class));
        this.this$0.finish();
    }
}
