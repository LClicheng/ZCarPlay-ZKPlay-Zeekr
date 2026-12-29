package com.zcplay.ext.blindspot;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotPickerDialogs.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rJ,\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\f\u001a\u00020\rJJ\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001dJ\u0089\u0001\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100 2S\u0010\u001a\u001aO\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100 ¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00140!2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001dJ^\u0010'\u001a\u0016\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020*0(2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u00052\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001dH\u0002J\u008a\u0001\u00101\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001dH\u0002J<\u0010;\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u001bH\u0002J:\u0010?\u001a\u00020*2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\r2\b\b\u0002\u0010B\u001a\u00020\rH\u0002J(\u0010C\u001a\u00020D2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u0010H\u0002¨\u0006I"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotPickerDialogs;", "", "<init>", "()V", "formatCameraBadge", "", "context", "Landroid/content/Context;", "cameraId", "cameras", "", "Lcom/zcplay/ext/blindspot/BlindSpotCameraOption;", "zh", "", "formatDisplayBadge", "displayId", "", "displays", "Lcom/zcplay/ext/blindspot/BlindSpotDisplayOption;", "showCameraPicker", "", "activity", "Landroid/app/Activity;", "title", "currentCameraId", "otherSideCameraId", "onSelected", "Lkotlin/Function1;", "onNoteChanged", "Lkotlin/Function0;", "showDisplayPicker", "currentDisplayIds", "", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "displayIds", "hudFollowTurn", "multiple", "buildHeader", "Lkotlin/Triple;", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "ui", "Lcom/zcplay/ext/blindspot/BlindSpotUiScaler;", "night", "subtitle", "actionLabel", "onActionClick", "buildPickerRow", "selected", "primaryText", "tagText", "tagWarning", "subText", "noteText", "showNoteButton", "onSelect", "onEditNote", "showNoteEditorDialog", "targetLabel", "initialNote", "onSave", "makeActionPill", "label", "primary", "small", "createGlassModalDialog", "Landroid/app/Dialog;", "contentView", "Landroid/view/View;", "screenW", "screenH", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotPickerDialogs {
    public static final BlindSpotPickerDialogs INSTANCE = new BlindSpotPickerDialogs();

    /* JADX INFO: compiled from: BlindSpotPickerDialogs.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlindSpotCameraFacing.values().length];
            try {
                iArr[BlindSpotCameraFacing.BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlindSpotCameraFacing.FRONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlindSpotCameraFacing.EXTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlindSpotCameraFacing.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BlindSpotPickerDialogs() {
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1104)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1058)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final java.lang.String fpShapeLensPill(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1104)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1058)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1104)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1058)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final java.lang.String fpShapePanelPill(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1104)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1058)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showCameraPicker$default(BlindSpotPickerDialogs blindSpotPickerDialogs, Activity activity, String str, String str2, String str3, Function1 function1, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 32) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        blindSpotPickerDialogs.fpPresentLensPicker(activity, str, str2, str3, function1, function0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpPresentLensPicker(final Activity activity, String str, String str2, final String str3, final Function1<? super String, Unit> function1, final Function0<Unit> function0) throws NoWhenBranchMatchedException {
        String str4;
        Ref.ObjectRef objectRef;
        BlindSpotUiScaler blindSpotUiScaler;
        boolean z;
        final String str5;
        Ref.BooleanRef booleanRef;
        final Ref.ObjectRef objectRef2;
        boolean z2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "currentCameraId");
        Intrinsics.checkNotNullParameter(str3, "otherSideCameraId");
        Intrinsics.checkNotNullParameter(function1, "onSelected");
        Intrinsics.checkNotNullParameter(function0, "onNoteChanged");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Activity activity2 = activity;
        final boolean zFpSideZoneChinese = BlindSpotLanguageKt.fpSideZoneChinese(activity2);
        final boolean zIsNight = BlindSpotUiTheme.INSTANCE.isNight(activity2);
        final BlindSpotUiScaler blindSpotUiScaler2 = new BlindSpotUiScaler(activity2, BlindSpotUiTheme.INSTANCE.resolveScale(activity));
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = BlindSpotDeviceScanner.listCameras$default(BlindSpotDeviceScanner.INSTANCE, activity2, false, 2, null);
        final String strFpPullFlipSavedLensUid = BlindSpotPrefs.INSTANCE.fpPullFlipSavedLensUid(activity2);
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = StringsKt.trim(str2).toString();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(BlindSpotUiTheme.INSTANCE.glassCard(blindSpotUiScaler2, zIsNight, 20));
        linearLayout.setPadding(blindSpotUiScaler2.dp(18), blindSpotUiScaler2.dp(14), blindSpotUiScaler2.dp(18), blindSpotUiScaler2.dp(14));
        if (zFpSideZoneChinese) {
            str4 = "已自动置顶环视鱼眼镜头 · 支持自定义备注（与流媒体同步）";
        } else {
            str4 = "Surround fisheye lenses prioritized · Notes sync with Streaming Mirror";
        }
        Triple<LinearLayout, TextView, TextView> tripleFpComposeTop = fpComposeTop(activity, blindSpotUiScaler2, zIsNight, str, str4, zFpSideZoneChinese ? "刷新列表" : "Refresh", null);
        View view = (View) tripleFpComposeTop.getFirst();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = blindSpotUiScaler2.dp(10);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
        final LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(blindSpotUiScaler2.dp(4), blindSpotUiScaler2.dp(2), blindSpotUiScaler2.dp(4), blindSpotUiScaler2.dp(2));
        ScrollView scrollView = new ScrollView(activity2);
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.setBackground(BlindSpotUiTheme.INSTANCE.recessedCard(blindSpotUiScaler2, zIsNight, 14));
        scrollView.setPadding(blindSpotUiScaler2.dp(8), blindSpotUiScaler2.dp(6), blindSpotUiScaler2.dp(8), blindSpotUiScaler2.dp(6));
        scrollView.addView(linearLayout2, new ViewGroup.LayoutParams(-1, -2));
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        TextView textViewMakeActionPill$default = makeActionPill$default(this, activity, blindSpotUiScaler2, zIsNight, zFpSideZoneChinese ? "取消" : "Cancel", false, false, 32, null);
        TextView textViewMakeActionPill$default2 = makeActionPill$default(this, activity, blindSpotUiScaler2, zIsNight, zFpSideZoneChinese ? "保存选择" : "Save", true, false, 32, null);
        LinearLayout linearLayout3 = new LinearLayout(activity2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(8388629);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginEnd(blindSpotUiScaler2.dp(10));
        Unit unit2 = Unit.INSTANCE;
        linearLayout3.addView(textViewMakeActionPill$default, layoutParams2);
        linearLayout3.addView(textViewMakeActionPill$default2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = blindSpotUiScaler2.dp(12);
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(linearLayout3, layoutParams3);
        final Dialog dialogFpSpawnGlassModalModal = fpSpawnGlassModalModal(activity, linearLayout, i, i2);
        TextView textView = (TextView) tripleFpComposeTop.getSecond();
        if (textView != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda5
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws NoWhenBranchMatchedException {
                    BlindSpotPickerDialogs.showCameraPicker$lambda$21(objectRef3, activity, linearLayout2, strFpPullFlipSavedLensUid, str3, booleanRef2, blindSpotUiScaler2, zIsNight, objectRef4, zFpSideZoneChinese, function0, view2);
                }
            };
            objectRef = objectRef3;
            objectRef2 = objectRef4;
            z2 = zFpSideZoneChinese;
            blindSpotUiScaler = blindSpotUiScaler2;
            z = zIsNight;
            str5 = strFpPullFlipSavedLensUid;
            booleanRef = booleanRef2;
            textView.setOnClickListener(onClickListener);
        } else {
            objectRef = objectRef3;
            blindSpotUiScaler = blindSpotUiScaler2;
            z = zIsNight;
            str5 = strFpPullFlipSavedLensUid;
            booleanRef = booleanRef2;
            objectRef2 = objectRef4;
            z2 = zFpSideZoneChinese;
        }
        textViewMakeActionPill$default.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                dialogFpSpawnGlassModalModal.dismiss();
            }
        });
        final boolean z3 = z2;
        textViewMakeActionPill$default2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BlindSpotPickerDialogs.showCameraPicker$lambda$24(objectRef2, str5, activity, z3, function1, dialogFpSpawnGlassModalModal, view2);
            }
        });
        showCameraPicker$rebuildCameraRows(linearLayout2, objectRef, str5, str3, booleanRef, activity, blindSpotUiScaler, z, objectRef2, z2, function0);
        dialogFpSpawnGlassModalModal.show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void showCameraPicker$rebuildCameraRows(final LinearLayout linearLayout, final Ref.ObjectRef<List<BlindSpotCameraOption>> objectRef, final String str, final String str2, final Ref.BooleanRef booleanRef, final Activity activity, final BlindSpotUiScaler blindSpotUiScaler, final boolean z, final Ref.ObjectRef<String> objectRef2, final boolean z2, final Function0<Unit> function0) throws NoWhenBranchMatchedException {
        boolean z3;
        String str3;
        linearLayout.removeAllViews();
        List<BlindSpotCameraOption> listFpRankSideZoneCamerasForPicker = BlindSpotCameraControllerKt.fpRankSideZoneCamerasForPicker((List) objectRef.element, str, str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFpRankSideZoneCamerasForPicker) {
            BlindSpotCameraOption blindSpotCameraOption = (BlindSpotCameraOption) obj;
            if (blindSpotCameraOption.getRole() != BlindSpotCameraRole.PRIMARY_FRONT_OR_REAR && !Intrinsics.areEqual(blindSpotCameraOption.getId(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listFpRankSideZoneCamerasForPicker) {
            BlindSpotCameraOption blindSpotCameraOption2 = (BlindSpotCameraOption) obj2;
            if (blindSpotCameraOption2.getRole() == BlindSpotCameraRole.PRIMARY_FRONT_OR_REAR || Intrinsics.areEqual(blindSpotCameraOption2.getId(), str)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList2.isEmpty()) {
            z3 = true;
        } else {
            ArrayList arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it = arrayList5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((BlindSpotCameraOption) it.next()).getId(), objectRef2.element)) {
                            z3 = true;
                        }
                    }
                }
            }
            z3 = false;
        }
        boolean z4 = booleanRef.element || z3;
        LinearLayout linearLayout2 = linearLayout;
        linearLayout2.addView(buildPickerRow$default(INSTANCE, activity, blindSpotUiScaler, z, ((CharSequence) objectRef2.element).length() == 0, false, z2 ? "未绑定（停用本侧补盲）" : "Unbound (disable side)", null, false, z2 ? "仅需单侧补盲时可留空" : "Leave empty to disable this side", "", false, z2, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda2
            public final Object invoke() {
                return BlindSpotPickerDialogs.showCameraPicker$rebuildCameraRows$lambda$15(objectRef2, linearLayout, objectRef, str, str2, booleanRef, activity, blindSpotUiScaler, z, z2, function0);
            }
        }, null, 16, null), new LinearLayout.LayoutParams(-1, -2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            LinearLayout linearLayout3 = linearLayout2;
            showCameraPicker$rebuildCameraRows$addCameraRow(activity, str, str2, z2, linearLayout3, blindSpotUiScaler, z, objectRef2, objectRef, booleanRef, function0, (BlindSpotCameraOption) it2.next());
            linearLayout2 = linearLayout3;
        }
        final LinearLayout linearLayout4 = linearLayout2;
        if (arrayList4.isEmpty()) {
            return;
        }
        showCameraPicker$rebuildCameraRows$addDivider(linearLayout4, activity, z, blindSpotUiScaler);
        if (z4) {
            if (z2) {
                str3 = "收起更多镜头（" + arrayList4.size() + " 个） ▴";
            } else {
                str3 = "Hide other cameras (" + arrayList4.size() + ") ▴";
            }
        } else if (z2) {
            str3 = "展开更多镜头（含流媒体已用，" + arrayList4.size() + " 个） ▾";
        } else {
            str3 = "Show more cameras (" + arrayList4.size() + ") ▾";
        }
        TextView textView = new TextView(activity);
        textView.setText(str3);
        textView.setTextSize(0, blindSpotUiScaler.spPx(12.5f));
        textView.setTextColor(BlindSpotUiTheme.COPPER_ACCENT);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setGravity(17);
        textView.setPadding(blindSpotUiScaler.dp(12), blindSpotUiScaler.dp(10), blindSpotUiScaler.dp(12), blindSpotUiScaler.dp(10));
        textView.setClickable(true);
        textView.setFocusable(true);
        final boolean z5 = z4;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                BlindSpotPickerDialogs.showCameraPicker$rebuildCameraRows$lambda$20$lambda$19(booleanRef, z5, linearLayout4, objectRef, str, str2, activity, blindSpotUiScaler, z, objectRef2, z2, function0, view);
            }
        };
        LinearLayout linearLayout5 = linearLayout4;
        textView.setOnClickListener(onClickListener);
        linearLayout5.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        if (z5) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                showCameraPicker$rebuildCameraRows$addCameraRow(activity, str, str2, z2, linearLayout5, blindSpotUiScaler, z, objectRef2, objectRef, booleanRef, function0, (BlindSpotCameraOption) it3.next());
                linearLayout5 = linearLayout;
            }
        }
    }

    private static final void showCameraPicker$rebuildCameraRows$addDivider(LinearLayout linearLayout, Activity activity, boolean z, BlindSpotUiScaler blindSpotUiScaler) {
        View view = new View(activity);
        view.setBackgroundColor(z ? 450159604 : 579444920);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, RangesKt.coerceAtLeast(blindSpotUiScaler.dp(1), 1));
        layoutParams.topMargin = blindSpotUiScaler.dp(3);
        layoutParams.bottomMargin = blindSpotUiScaler.dp(3);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit showCameraPicker$rebuildCameraRows$lambda$15(Ref.ObjectRef objectRef, LinearLayout linearLayout, Ref.ObjectRef objectRef2, String str, String str2, Ref.BooleanRef booleanRef, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, boolean z2, Function0 function0) throws NoWhenBranchMatchedException {
        objectRef.element = "";
        showCameraPicker$rebuildCameraRows(linearLayout, objectRef2, str, str2, booleanRef, activity, blindSpotUiScaler, z, objectRef, z2, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void showCameraPicker$rebuildCameraRows$addCameraRow(final Activity activity, final String str, final String str2, final boolean z, final LinearLayout linearLayout, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final Ref.ObjectRef<String> objectRef, final Ref.ObjectRef<List<BlindSpotCameraOption>> objectRef2, final Ref.BooleanRef booleanRef, final Function0<Unit> function0, final BlindSpotCameraOption blindSpotCameraOption) throws NoWhenBranchMatchedException {
        String str3;
        Pair pair;
        StringBuilder sb;
        String str4;
        showCameraPicker$rebuildCameraRows$addDivider(linearLayout, activity, z2, blindSpotUiScaler);
        String strFpPullLensNote = BlindSpotPrefs.INSTANCE.fpPullLensNote(activity, blindSpotCameraOption.getId());
        boolean z3 = false;
        boolean z4 = str.length() > 0 && Intrinsics.areEqual(blindSpotCameraOption.getId(), str);
        if (!StringsKt.isBlank(str2) && Intrinsics.areEqual(blindSpotCameraOption.getId(), str2)) {
            z3 = true;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[blindSpotCameraOption.getFacing().ordinal()];
        if (i == 1) {
            str3 = z ? "后置" : "Rear";
        } else if (i == 2) {
            str3 = z ? "前置" : "Front";
        } else if (i == 3) {
            str3 = z ? "外置" : "External";
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = z ? "未知" : "Unknown";
        }
        if (z4) {
            pair = TuplesKt.to(z ? "流媒体正用" : "Used by Mirror", true);
        } else if (blindSpotCameraOption.getRole() == BlindSpotCameraRole.SURROUND_FISHEYE) {
            pair = TuplesKt.to(z ? "环视鱼眼 · 推荐" : "Surround · Rec", false);
        } else if (blindSpotCameraOption.getRole() == BlindSpotCameraRole.PRIMARY_FRONT_OR_REAR) {
            pair = TuplesKt.to(str3.concat(z ? "主摄" : " Primary"), true);
        } else {
            pair = TuplesKt.to(z ? "外置镜头" : "External", false);
        }
        String str5 = (String) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        ArrayList arrayList = new ArrayList();
        if (blindSpotCameraOption.fpFetchHoldsSpatial43Dim()) {
            arrayList.add(z ? "支持全画幅 4:3/5:4 鱼眼矫正" : "Supports full-frame fisheye dewarp");
        } else {
            ArrayList arrayList2 = arrayList;
            if (z) {
                sb = new StringBuilder("常规镜头（");
                sb.append(str3);
                str4 = "）";
            } else {
                sb = new StringBuilder("Standard lens (");
                sb.append(str3);
                str4 = ")";
            }
            sb.append(str4);
            arrayList2.add(sb.toString());
        }
        if (z3) {
            arrayList.add(z ? "已被另一侧补盲选用" : "Also selected on opposite side");
        }
        if (z4) {
            arrayList.add(z ? "易与流媒体后视镜画面重复" : "Shared with Streaming Mirror");
        }
        String id = blindSpotCameraOption.getId();
        StringBuilder sb2 = z ? new StringBuilder("镜头 #") : new StringBuilder("Camera #");
        sb2.append(id);
        final String string = sb2.toString();
        linearLayout.addView(buildPickerRow$default(INSTANCE, activity, blindSpotUiScaler, z2, Intrinsics.areEqual(objectRef.element, blindSpotCameraOption.getId()), false, string, str5, zBooleanValue, CollectionsKt.joinToString$default(arrayList, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), strFpPullLensNote, true, z, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda10
            public final Object invoke() {
                return BlindSpotPickerDialogs.showCameraPicker$rebuildCameraRows$addCameraRow$lambda$16(objectRef, blindSpotCameraOption, linearLayout, objectRef2, str, str2, booleanRef, activity, blindSpotUiScaler, z2, z, function0);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda11
            public final Object invoke() {
                return BlindSpotPickerDialogs.showCameraPicker$rebuildCameraRows$addCameraRow$lambda$18(activity, string, blindSpotCameraOption, z, function0, linearLayout, objectRef2, str, str2, booleanRef, blindSpotUiScaler, z2, objectRef);
            }
        }, 16, null), new LinearLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit showCameraPicker$rebuildCameraRows$addCameraRow$lambda$16(Ref.ObjectRef objectRef, BlindSpotCameraOption blindSpotCameraOption, LinearLayout linearLayout, Ref.ObjectRef objectRef2, String str, String str2, Ref.BooleanRef booleanRef, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, boolean z2, Function0 function0) throws NoWhenBranchMatchedException {
        objectRef.element = blindSpotCameraOption.getId();
        showCameraPicker$rebuildCameraRows(linearLayout, objectRef2, str, str2, booleanRef, activity, blindSpotUiScaler, z, objectRef, z2, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCameraPicker$rebuildCameraRows$addCameraRow$lambda$18(final Activity activity, String str, final BlindSpotCameraOption blindSpotCameraOption, final boolean z, final Function0 function0, final LinearLayout linearLayout, final Ref.ObjectRef objectRef, final String str2, final String str3, final Ref.BooleanRef booleanRef, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final Ref.ObjectRef objectRef2) {
        INSTANCE.fpPresentNoteEditorModal(activity, str, BlindSpotPrefs.INSTANCE.fpPullLensNote(activity, blindSpotCameraOption.getId()), z, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return BlindSpotPickerDialogs.showCameraPicker$rebuildCameraRows$addCameraRow$lambda$18$lambda$17(activity, blindSpotCameraOption, function0, linearLayout, objectRef, str2, str3, booleanRef, blindSpotUiScaler, z2, objectRef2, z, (String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit showCameraPicker$rebuildCameraRows$addCameraRow$lambda$18$lambda$17(Activity activity, BlindSpotCameraOption blindSpotCameraOption, Function0 function0, LinearLayout linearLayout, Ref.ObjectRef objectRef, String str, String str2, Ref.BooleanRef booleanRef, BlindSpotUiScaler blindSpotUiScaler, boolean z, Ref.ObjectRef objectRef2, boolean z2, String str3) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str3, "newNote");
        BlindSpotPrefs.INSTANCE.fpStoreLensNote(activity, blindSpotCameraOption.getId(), str3);
        function0.invoke();
        showCameraPicker$rebuildCameraRows(linearLayout, objectRef, str, str2, booleanRef, activity, blindSpotUiScaler, z, objectRef2, z2, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void showCameraPicker$rebuildCameraRows$lambda$20$lambda$19(Ref.BooleanRef booleanRef, boolean z, LinearLayout linearLayout, Ref.ObjectRef objectRef, String str, String str2, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef2, boolean z3, Function0 function0, View view) throws NoWhenBranchMatchedException {
        booleanRef.element = !z;
        showCameraPicker$rebuildCameraRows(linearLayout, objectRef, str, str2, booleanRef, activity, blindSpotUiScaler, z2, objectRef2, z3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void showCameraPicker$lambda$21(Ref.ObjectRef objectRef, Activity activity, LinearLayout linearLayout, String str, String str2, Ref.BooleanRef booleanRef, BlindSpotUiScaler blindSpotUiScaler, boolean z, Ref.ObjectRef objectRef2, boolean z2, Function0 function0, View view) throws NoWhenBranchMatchedException {
        objectRef.element = BlindSpotDeviceScanner.INSTANCE.listCameras(activity, true);
        showCameraPicker$rebuildCameraRows(linearLayout, objectRef, str, str2, booleanRef, activity, blindSpotUiScaler, z, objectRef2, z2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCameraPicker$lambda$24(final Ref.ObjectRef objectRef, String str, Activity activity, boolean z, final Function1 function1, final Dialog dialog, View view) {
        String str2;
        if (((CharSequence) objectRef.element).length() > 0 && str.length() > 0 && Intrinsics.areEqual(objectRef.element, str)) {
            AlertDialog.Builder title = new AlertDialog.Builder(activity).setTitle(z ? "与流媒体后视镜镜头重复" : "Shared with Streaming Mirror");
            if (z) {
                str2 = "镜头 #" + objectRef.element + " 正被流媒体后视镜使用。若继续绑定，打转向灯补盲将与后视镜共用同一画面（通常并非侧视盲区）。确定继续吗？";
            } else {
                str2 = "Camera #" + objectRef.element + " is currently used by Streaming Mirror. Binding it to blind-spot will reuse the same feed. Continue anyway?";
            }
            title.setMessage(str2).setPositiveButton(z ? "仍要绑定" : "Bind Anyway", new DialogInterface.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BlindSpotPickerDialogs.showCameraPicker$lambda$24$lambda$23(function1, objectRef, dialog, dialogInterface, i);
                }
            }).setNegativeButton(z ? "重新选择" : "Choose Another", (DialogInterface.OnClickListener) null).show();
            return;
        }
        function1.invoke(objectRef.element);
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCameraPicker$lambda$24$lambda$23(Function1 function1, Ref.ObjectRef objectRef, Dialog dialog, DialogInterface dialogInterface, int i) {
        function1.invoke(objectRef.element);
        dialog.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showDisplayPicker$default(BlindSpotPickerDialogs blindSpotPickerDialogs, Activity activity, String str, Set set, Function3 function3, Function0 function0, int i, Object obj) {
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda22
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        blindSpotPickerDialogs.fpPresentPanelPicker(activity, str, set, function3, function0);
    }

    public final void fpPresentPanelPicker(final Activity activity, String str, Set<Integer> set, final Function3<? super Set<Integer>, ? super Boolean, ? super Boolean, Unit> function3, final Function0<Unit> function0) {
        final boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(set, "currentDisplayIds");
        Intrinsics.checkNotNullParameter(function3, "onSelected");
        Intrinsics.checkNotNullParameter(function0, "onNoteChanged");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Activity activity2 = activity;
        final boolean zFpSideZoneChinese = BlindSpotLanguageKt.fpSideZoneChinese(activity2);
        final boolean zIsNight = BlindSpotUiTheme.INSTANCE.isNight(activity2);
        final BlindSpotUiScaler blindSpotUiScaler = new BlindSpotUiScaler(activity2, BlindSpotUiTheme.INSTANCE.resolveScale(activity));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BlindSpotDeviceScanner.listSecondaryDisplays$default(BlindSpotDeviceScanner.INSTANCE, activity2, false, 2, null);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = BlindSpotPrefs.INSTANCE.fpMultiPanelEnabled(activity2);
        final Ref.IntRef intRef = new Ref.IntRef();
        Integer numValueOf = Integer.valueOf(BlindSpotPrefs.INSTANCE.loadDisplayId(activity2));
        Integer num = set.contains(Integer.valueOf(numValueOf.intValue())) ? numValueOf : null;
        intRef.element = (num == null && (num = (Integer) CollectionsKt.firstOrNull(set)) == null) ? 0 : num.intValue();
        final Set mutableSet = booleanRef.element ? CollectionsKt.toMutableSet(set) : SetsKt.mutableSetOf(new Integer[]{Integer.valueOf(intRef.element)});
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = SetsKt.emptySet();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = BlindSpotPrefs.INSTANCE.fpPullHudFollowTurn(activity2);
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(BlindSpotUiTheme.INSTANCE.glassCard(blindSpotUiScaler, zIsNight, 20));
        linearLayout.setPadding(blindSpotUiScaler.dp(18), blindSpotUiScaler.dp(14), blindSpotUiScaler.dp(18), blindSpotUiScaler.dp(14));
        final Triple<LinearLayout, TextView, TextView> tripleFpComposeTop = fpComposeTop(activity, blindSpotUiScaler, zIsNight, str, "", zFpSideZoneChinese ? "刷新屏幕" : "Refresh", null);
        View view = (View) tripleFpComposeTop.getFirst();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = blindSpotUiScaler.dp(10);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
        final LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(2), blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(2));
        ScrollView scrollView = new ScrollView(activity2);
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.setBackground(BlindSpotUiTheme.INSTANCE.recessedCard(blindSpotUiScaler, zIsNight, 14));
        scrollView.setPadding(blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(6), blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(6));
        scrollView.addView(linearLayout2, new ViewGroup.LayoutParams(-1, -2));
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        TextView textViewMakeActionPill$default = makeActionPill$default(this, activity, blindSpotUiScaler, zIsNight, zFpSideZoneChinese ? "取消" : "Cancel", false, false, 32, null);
        final TextView textViewMakeActionPill$default2 = makeActionPill$default(this, activity, blindSpotUiScaler, zIsNight, zFpSideZoneChinese ? "保存选择" : "Save", true, false, 32, null);
        CheckBox checkBox = new CheckBox(activity2);
        checkBox.setText(zFpSideZoneChinese ? "多屏显示" : "Multi-display");
        checkBox.setTextSize(0, blindSpotUiScaler.spPx(13.0f));
        checkBox.setTextColor(BlindSpotUiTheme.INSTANCE.primaryText(zIsNight));
        checkBox.setTypeface(Typeface.DEFAULT_BOLD);
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{BlindSpotUiTheme.COPPER_ACCENT, BlindSpotUiTheme.INSTANCE.faintText(zIsNight)}));
        checkBox.setPaddingRelative(blindSpotUiScaler.dp(6), 0, blindSpotUiScaler.dp(10), 0);
        checkBox.setMinHeight(blindSpotUiScaler.dp(40));
        checkBox.setChecked(booleanRef.element);
        LinearLayout linearLayout3 = new LinearLayout(activity2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(8388629);
        linearLayout3.addView(checkBox, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(new Space(activity2), new LinearLayout.LayoutParams(0, 0, 1.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginEnd(blindSpotUiScaler.dp(10));
        Unit unit2 = Unit.INSTANCE;
        linearLayout3.addView(textViewMakeActionPill$default, layoutParams2);
        linearLayout3.addView(textViewMakeActionPill$default2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = blindSpotUiScaler.dp(12);
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(linearLayout3, layoutParams3);
        final Dialog dialogFpSpawnGlassModalModal = fpSpawnGlassModalModal(activity, linearLayout, i, i2);
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda12
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                BlindSpotPickerDialogs.showDisplayPicker$lambda$54(booleanRef, mutableSet, objectRef2, intRef, linearLayout2, booleanRef3, textViewMakeActionPill$default2, zFpSideZoneChinese, tripleFpComposeTop, activity, blindSpotUiScaler, zIsNight, objectRef, function0, booleanRef2, compoundButton, z2);
            }
        };
        final Ref.ObjectRef objectRef3 = objectRef;
        final Ref.IntRef intRef2 = intRef;
        final Set set2 = mutableSet;
        final BlindSpotUiScaler blindSpotUiScaler2 = blindSpotUiScaler;
        final Ref.BooleanRef booleanRef4 = booleanRef3;
        checkBox.setOnCheckedChangeListener(onCheckedChangeListener);
        TextView textView = (TextView) tripleFpComposeTop.getSecond();
        if (textView != null) {
            z = zIsNight;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BlindSpotPickerDialogs.showDisplayPicker$lambda$55(objectRef3, activity, linearLayout2, booleanRef4, textViewMakeActionPill$default2, set2, booleanRef, zFpSideZoneChinese, tripleFpComposeTop, blindSpotUiScaler2, z, function0, objectRef2, intRef2, booleanRef2, view2);
                }
            };
            blindSpotUiScaler2 = blindSpotUiScaler2;
            intRef2 = intRef2;
            objectRef3 = objectRef3;
            booleanRef4 = booleanRef4;
            set2 = set2;
            textView.setOnClickListener(onClickListener);
        } else {
            z = zIsNight;
        }
        textViewMakeActionPill$default.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                dialogFpSpawnGlassModalModal.dismiss();
            }
        });
        final Ref.BooleanRef booleanRef5 = booleanRef4;
        r5.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BlindSpotPickerDialogs.showDisplayPicker$lambda$58(set2, function3, booleanRef2, booleanRef, dialogFpSpawnGlassModalModal, booleanRef5, view2);
            }
        });
        showDisplayPicker$rebuildDisplayRows(linearLayout2, booleanRef4, textViewMakeActionPill$default2, set2, booleanRef, zFpSideZoneChinese, tripleFpComposeTop, activity, blindSpotUiScaler2, z, objectRef3, function0, objectRef2, intRef2, booleanRef2);
        dialogFpSpawnGlassModalModal.show();
    }

    private static final void showDisplayPicker$toggle(Ref.BooleanRef booleanRef, Set<Integer> set, Ref.ObjectRef<Set<Integer>> objectRef, Ref.IntRef intRef, int i) {
        if (!booleanRef.element) {
            set.clear();
            objectRef.element = SetsKt.emptySet();
        }
        if (set.add(Integer.valueOf(i))) {
            intRef.element = i;
            return;
        }
        set.remove(Integer.valueOf(i));
        if (i == intRef.element) {
            Integer num = (Integer) CollectionsKt.firstOrNull(set);
            intRef.element = num != null ? num.intValue() : intRef.element;
        }
    }

    private static final void showDisplayPicker$rebuildDisplayRows(final LinearLayout linearLayout, final Ref.BooleanRef booleanRef, final TextView textView, final Set<Integer> set, final Ref.BooleanRef booleanRef2, final boolean z, final Triple<? extends LinearLayout, ? extends TextView, ? extends TextView> triple, final Activity activity, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final Ref.ObjectRef<List<BlindSpotDisplayOption>> objectRef, final Function0<Unit> function0, final Ref.ObjectRef<Set<Integer>> objectRef2, final Ref.IntRef intRef, final Ref.BooleanRef booleanRef3) {
        CharSequence charSequence;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        linearLayout.removeAllViews();
        booleanRef.element = false;
        textView.setEnabled(!set.isEmpty());
        textView.setAlpha(textView.isEnabled() ? 1.0f : 0.45f);
        if (booleanRef2.element && z) {
            charSequence = "保存选择 (" + set.size() + ")";
        } else if (booleanRef2.element) {
            charSequence = "Save (" + set.size() + ")";
        } else {
            charSequence = z ? "保存选择" : "Save";
        }
        textView.setText(charSequence);
        TextView textView2 = (TextView) triple.getThird();
        if (!booleanRef2.element || !z) {
            str = !booleanRef2.element ? z ? "打转向灯时在所选屏幕自动弹出，备注与流媒体同步" : "Opens automatically on the selected screen on turn signal" : "Select one or more screens for simultaneous display.";
        }
        textView2.setText(str);
        Activity activity2 = activity;
        String strFpPullPanelNote = BlindSpotPrefs.INSTANCE.fpPullPanelNote(activity2, 0);
        String str6 = ")";
        Activity activity3 = activity2;
        final Activity activity4 = activity;
        linearLayout = linearLayout;
        blindSpotUiScaler = blindSpotUiScaler;
        z2 = z2;
        byte b = -1;
        byte b2 = -2;
        linearLayout.addView(INSTANCE.fpComposePickerLine(activity4, blindSpotUiScaler, z2, set.contains(0), booleanRef2.element, z ? "车机主屏（CarPlay 自动浮窗）" : "Main Screen (CarPlay Auto Pop-up)", z ? "打灯弹出" : "Auto Pop-up", false, z ? "打左/右转向灯时在 CarPlay 界面自动弹出可拖动浮窗" : "Pops up a draggable window in CarPlay on turn signal", strFpPullPanelNote, true, z, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda16
            public final Object invoke() {
                return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$39(booleanRef2, set, objectRef2, intRef, linearLayout, booleanRef, textView, z, triple, activity, blindSpotUiScaler, z2, objectRef, function0, booleanRef3);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda17
            public final Object invoke() {
                return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$41(activity4, z, function0, linearLayout, booleanRef, textView, set, booleanRef2, triple, blindSpotUiScaler, z2, objectRef, objectRef2, intRef, booleanRef3);
            }
        }), new LinearLayout.LayoutParams(-1, -2));
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue > 0) {
                Iterable iterable = (Iterable) objectRef.element;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (((BlindSpotDisplayOption) it.next()).getDisplayId() != iIntValue);
                }
                arrayList.add(obj);
                break;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            str2 = " ";
            str3 = "#";
            if (!it2.hasNext()) {
                break;
            }
            final int iIntValue2 = ((Number) it2.next()).intValue();
            showDisplayPicker$rebuildDisplayRows$addDivider$38(linearLayout, activity4, z2, blindSpotUiScaler);
            Activity activity5 = activity3;
            final BlindSpotUiScaler blindSpotUiScaler2 = blindSpotUiScaler;
            final LinearLayout linearLayout2 = linearLayout;
            final boolean z3 = z2;
            linearLayout = linearLayout2;
            activity4 = activity;
            blindSpotUiScaler = blindSpotUiScaler;
            z2 = z2;
            linearLayout.addView(INSTANCE.fpComposePickerLine(activity4, blindSpotUiScaler, z2, true, booleanRef2.element, "#" + iIntValue2 + " " + BlindSpotPrefs.INSTANCE.fpPullPanelNote(activity5, iIntValue2), z ? "未连接" : "Offline", true, z ? "重新连接后自动启用" : "Resumes on reconnect.", "", false, z, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda18
                public final Object invoke() {
                    return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$49(iIntValue2, booleanRef2, set, objectRef2, intRef, linearLayout2, booleanRef, textView, z, triple, activity, blindSpotUiScaler2, z3, objectRef, function0, booleanRef3);
                }
            }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda19
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }), new LinearLayout.LayoutParams(-1, -2));
            b2 = -2;
            b = -1;
            activity3 = activity5;
        }
        Activity activity6 = activity3;
        for (final BlindSpotDisplayOption blindSpotDisplayOption : (List) objectRef.element) {
            showDisplayPicker$rebuildDisplayRows$addDivider$38(linearLayout, activity4, z2, blindSpotUiScaler);
            Activity activity7 = activity6;
            String strFpPullPanelNote2 = BlindSpotPrefs.INSTANCE.fpPullPanelNote(activity7, blindSpotDisplayOption.getDisplayId());
            boolean zFpUsesSideZoneHudProjection = BlindSpotHudProjectionLayoutKt.fpUsesSideZoneHudProjection(blindSpotDisplayOption.getDisplayId(), blindSpotDisplayOption.getWidth(), blindSpotDisplayOption.getHeight(), blindSpotDisplayOption.getName(), strFpPullPanelNote2);
            boolean z4 = blindSpotDisplayOption.getWidth() > 0 && blindSpotDisplayOption.getHeight() > 0 && ((float) blindSpotDisplayOption.getWidth()) / ((float) blindSpotDisplayOption.getHeight()) > 2.15f;
            String string = "";
            String str7 = (blindSpotDisplayOption.getWidth() <= 0 || blindSpotDisplayOption.getHeight() <= 0) ? "" : blindSpotDisplayOption.getWidth() + "×" + blindSpotDisplayOption.getHeight();
            int displayId = blindSpotDisplayOption.getDisplayId();
            String name = blindSpotDisplayOption.getName();
            if (str7.length() > 0) {
                StringBuilder sb = new StringBuilder(" (");
                sb.append(str7);
                str4 = str6;
                sb.append(str4);
                string = sb.toString();
            } else {
                str4 = str6;
            }
            String str8 = str3 + displayId + str2 + name + string;
            BlindSpotPickerDialogs blindSpotPickerDialogs = INSTANCE;
            boolean zContains = set.contains(Integer.valueOf(blindSpotDisplayOption.getDisplayId()));
            boolean z5 = booleanRef2.element;
            if (zFpUsesSideZoneHudProjection) {
                str5 = "HUD";
            } else if (z4) {
                str5 = z ? "仪表屏 · 居中适配" : "Cluster · 16:9 Fit";
            } else {
                str5 = z ? "副屏投影" : "Secondary";
            }
            str2 = str2;
            str6 = str4;
            str3 = str3;
            activity6 = activity7;
            final BlindSpotUiScaler blindSpotUiScaler3 = blindSpotUiScaler;
            final boolean z6 = z2;
            final LinearLayout linearLayout3 = linearLayout;
            linearLayout.addView(blindSpotPickerDialogs.fpComposePickerLine(activity, blindSpotUiScaler, z2, zContains, z5, str8, str5, false, "", strFpPullPanelNote2, true, z, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda20
                public final Object invoke() {
                    return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$51(blindSpotDisplayOption, booleanRef2, set, objectRef2, intRef, linearLayout3, booleanRef, textView, z, triple, activity, blindSpotUiScaler3, z6, objectRef, function0, booleanRef3);
                }
            }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda21
                public final Object invoke() {
                    return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$53(activity, blindSpotDisplayOption, z, function0, linearLayout, booleanRef, textView, set, booleanRef2, triple, blindSpotUiScaler, z2, objectRef, objectRef2, intRef, booleanRef3);
                }
            }), new LinearLayout.LayoutParams(-1, -2));
            if (!booleanRef.element && set.contains(Integer.valueOf(blindSpotDisplayOption.getDisplayId())) && zFpUsesSideZoneHudProjection) {
                activity4 = activity;
                showDisplayPicker$rebuildDisplayRows$addHudPositionOptions(booleanRef, activity4, z, linearLayout, blindSpotUiScaler, z2, booleanRef3, textView, set, booleanRef2, triple, objectRef, function0, objectRef2, intRef);
            } else {
                activity4 = activity;
            }
        }
    }

    private static final void showDisplayPicker$rebuildDisplayRows$addDivider$38(LinearLayout linearLayout, Activity activity, boolean z, BlindSpotUiScaler blindSpotUiScaler) {
        View view = new View(activity);
        view.setBackgroundColor(z ? 450159604 : 579444920);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, RangesKt.coerceAtLeast(blindSpotUiScaler.dp(1), 1));
        layoutParams.topMargin = blindSpotUiScaler.dp(3);
        layoutParams.bottomMargin = blindSpotUiScaler.dp(3);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$39(Ref.BooleanRef booleanRef, Set set, Ref.ObjectRef objectRef, Ref.IntRef intRef, LinearLayout linearLayout, Ref.BooleanRef booleanRef2, TextView textView, boolean z, Triple triple, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef2, Function0 function0, Ref.BooleanRef booleanRef3) {
        showDisplayPicker$toggle(booleanRef, set, objectRef, intRef, 0);
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef2, textView, set, booleanRef, z, triple, activity, blindSpotUiScaler, z2, objectRef2, function0, objectRef, intRef, booleanRef3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$41(final Activity activity, final boolean z, final Function0 function0, final LinearLayout linearLayout, final Ref.BooleanRef booleanRef, final TextView textView, final Set set, final Ref.BooleanRef booleanRef2, final Triple triple, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2, final Ref.IntRef intRef, final Ref.BooleanRef booleanRef3) {
        INSTANCE.fpPresentNoteEditorModal(activity, z ? "车机主屏" : "Main Screen", BlindSpotPrefs.INSTANCE.fpPullPanelNote(activity, 0), z, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda26
            public final Object invoke(Object obj) {
                return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$41$lambda$40(activity, function0, linearLayout, booleanRef, textView, set, booleanRef2, z, triple, blindSpotUiScaler, z2, objectRef, objectRef2, intRef, booleanRef3, (String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$41$lambda$40(Activity activity, Function0 function0, LinearLayout linearLayout, Ref.BooleanRef booleanRef, TextView textView, Set set, Ref.BooleanRef booleanRef2, boolean z, Triple triple, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.IntRef intRef, Ref.BooleanRef booleanRef3, String str) {
        Intrinsics.checkNotNullParameter(str, "newNote");
        BlindSpotPrefs.INSTANCE.fpStorePanelNote(activity, 0, str);
        function0.invoke();
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef, textView, set, booleanRef2, z, triple, activity, blindSpotUiScaler, z2, objectRef, function0, objectRef2, intRef, booleanRef3);
        return Unit.INSTANCE;
    }

    private static final void showDisplayPicker$rebuildDisplayRows$addHudPositionOptions(Ref.BooleanRef booleanRef, Activity activity, boolean z, LinearLayout linearLayout, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.BooleanRef booleanRef2, TextView textView, Set<Integer> set, Ref.BooleanRef booleanRef3, Triple<? extends LinearLayout, ? extends TextView, ? extends TextView> triple, Ref.ObjectRef<List<BlindSpotDisplayOption>> objectRef, Function0<Unit> function0, Ref.ObjectRef<Set<Integer>> objectRef2, Ref.IntRef intRef) {
        booleanRef.element = true;
        Activity activity2 = activity;
        final LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(6), blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(4));
        TextView textView2 = new TextView(activity2);
        textView2.setText(z ? "HUD 显示位置" : "HUD position");
        textView2.setTextColor(BlindSpotUiTheme.INSTANCE.primaryText(z2));
        textView2.setTextSize(0, blindSpotUiScaler.spPx(13.0f));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$addMode(booleanRef2, activity, blindSpotUiScaler, z2, linearLayout2, linearLayout, booleanRef, textView, set, booleanRef3, z, triple, objectRef, function0, objectRef2, intRef, z ? "右侧显示" : "Right only", false);
        showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$addMode(booleanRef2, activity, blindSpotUiScaler, z2, linearLayout2, linearLayout, booleanRef, textView, set, booleanRef3, z, triple, objectRef, function0, objectRef2, intRef, z ? "左右显示" : "Follow turn", true);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$lambda$46(linearLayout2);
            }
        });
    }

    private static final void showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$addMode(final Ref.BooleanRef booleanRef, final Activity activity, final BlindSpotUiScaler blindSpotUiScaler, final boolean z, LinearLayout linearLayout, final LinearLayout linearLayout2, final Ref.BooleanRef booleanRef2, final TextView textView, final Set<Integer> set, final Ref.BooleanRef booleanRef3, final boolean z2, final Triple<? extends LinearLayout, ? extends TextView, ? extends TextView> triple, final Ref.ObjectRef<List<BlindSpotDisplayOption>> objectRef, final Function0<Unit> function0, final Ref.ObjectRef<Set<Integer>> objectRef2, final Ref.IntRef intRef, String str, final boolean z3) {
        boolean z4 = booleanRef.element == z3;
        TextView textViewFpCraftOpPill = INSTANCE.fpCraftOpPill(activity, blindSpotUiScaler, z, str, z4, true);
        textViewFpCraftOpPill.setSelected(z4);
        textViewFpCraftOpPill.setFocusable(true);
        textViewFpCraftOpPill.setMinimumHeight(blindSpotUiScaler.dp(40));
        textViewFpCraftOpPill.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$addMode$lambda$44(booleanRef, z3, linearLayout2, booleanRef2, textView, set, booleanRef3, z2, triple, activity, blindSpotUiScaler, z, objectRef, function0, objectRef2, intRef, view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(blindSpotUiScaler.dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textViewFpCraftOpPill, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$addMode$lambda$44(Ref.BooleanRef booleanRef, boolean z, LinearLayout linearLayout, Ref.BooleanRef booleanRef2, TextView textView, Set set, Ref.BooleanRef booleanRef3, boolean z2, Triple triple, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z3, Ref.ObjectRef objectRef, Function0 function0, Ref.ObjectRef objectRef2, Ref.IntRef intRef, View view) {
        if (booleanRef.element != z) {
            booleanRef.element = z;
            showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef2, textView, set, booleanRef3, z2, triple, activity, blindSpotUiScaler, z3, objectRef, function0, objectRef2, intRef, booleanRef);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDisplayPicker$rebuildDisplayRows$addHudPositionOptions$lambda$46(LinearLayout linearLayout) {
        if (linearLayout.isAttachedToWindow()) {
            linearLayout.requestRectangleOnScreen(new Rect(0, 0, linearLayout.getWidth(), linearLayout.getHeight()), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$49(int i, Ref.BooleanRef booleanRef, Set set, Ref.ObjectRef objectRef, Ref.IntRef intRef, LinearLayout linearLayout, Ref.BooleanRef booleanRef2, TextView textView, boolean z, Triple triple, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef2, Function0 function0, Ref.BooleanRef booleanRef3) {
        showDisplayPicker$toggle(booleanRef, set, objectRef, intRef, i);
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef2, textView, set, booleanRef, z, triple, activity, blindSpotUiScaler, z2, objectRef2, function0, objectRef, intRef, booleanRef3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$51(BlindSpotDisplayOption blindSpotDisplayOption, Ref.BooleanRef booleanRef, Set set, Ref.ObjectRef objectRef, Ref.IntRef intRef, LinearLayout linearLayout, Ref.BooleanRef booleanRef2, TextView textView, boolean z, Triple triple, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef2, Function0 function0, Ref.BooleanRef booleanRef3) {
        showDisplayPicker$toggle(booleanRef, set, objectRef, intRef, blindSpotDisplayOption.getDisplayId());
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef2, textView, set, booleanRef, z, triple, activity, blindSpotUiScaler, z2, objectRef2, function0, objectRef, intRef, booleanRef3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$53(final Activity activity, final BlindSpotDisplayOption blindSpotDisplayOption, final boolean z, final Function0 function0, final LinearLayout linearLayout, final Ref.BooleanRef booleanRef, final TextView textView, final Set set, final Ref.BooleanRef booleanRef2, final Triple triple, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2, final Ref.IntRef intRef, final Ref.BooleanRef booleanRef3) {
        INSTANCE.fpPresentNoteEditorModal(activity, "#" + blindSpotDisplayOption.getDisplayId() + " " + blindSpotDisplayOption.getName(), BlindSpotPrefs.INSTANCE.fpPullPanelNote(activity, blindSpotDisplayOption.getDisplayId()), z, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda29
            public final Object invoke(Object obj) {
                return BlindSpotPickerDialogs.showDisplayPicker$rebuildDisplayRows$lambda$53$lambda$52(activity, blindSpotDisplayOption, function0, linearLayout, booleanRef, textView, set, booleanRef2, z, triple, blindSpotUiScaler, z2, objectRef, objectRef2, intRef, booleanRef3, (String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisplayPicker$rebuildDisplayRows$lambda$53$lambda$52(Activity activity, BlindSpotDisplayOption blindSpotDisplayOption, Function0 function0, LinearLayout linearLayout, Ref.BooleanRef booleanRef, TextView textView, Set set, Ref.BooleanRef booleanRef2, boolean z, Triple triple, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.IntRef intRef, Ref.BooleanRef booleanRef3, String str) {
        Intrinsics.checkNotNullParameter(str, "newNote");
        BlindSpotPrefs.INSTANCE.fpStorePanelNote(activity, blindSpotDisplayOption.getDisplayId(), str);
        function0.invoke();
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef, textView, set, booleanRef2, z, triple, activity, blindSpotUiScaler, z2, objectRef, function0, objectRef2, intRef, booleanRef3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDisplayPicker$lambda$54(Ref.BooleanRef booleanRef, Set set, Ref.ObjectRef objectRef, Ref.IntRef intRef, LinearLayout linearLayout, Ref.BooleanRef booleanRef2, TextView textView, boolean z, Triple triple, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Ref.ObjectRef objectRef2, Function0 function0, Ref.BooleanRef booleanRef3, CompoundButton compoundButton, boolean z3) {
        Ref.IntRef intRef2;
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        booleanRef.element = z3;
        if (z3) {
            set.addAll((Collection) objectRef.element);
            intRef2 = intRef;
        } else {
            objectRef.element = CollectionsKt.toSet(set);
            set.clear();
            intRef2 = intRef;
            set.add(Integer.valueOf(intRef2.element));
        }
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef2, textView, set, booleanRef, z, triple, activity, blindSpotUiScaler, z2, objectRef2, function0, objectRef, intRef2, booleanRef3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDisplayPicker$lambda$55(Ref.ObjectRef objectRef, Activity activity, LinearLayout linearLayout, Ref.BooleanRef booleanRef, TextView textView, Set set, Ref.BooleanRef booleanRef2, boolean z, Triple triple, BlindSpotUiScaler blindSpotUiScaler, boolean z2, Function0 function0, Ref.ObjectRef objectRef2, Ref.IntRef intRef, Ref.BooleanRef booleanRef3, View view) {
        objectRef.element = BlindSpotDeviceScanner.INSTANCE.listSecondaryDisplays(activity, true);
        showDisplayPicker$rebuildDisplayRows(linearLayout, booleanRef, textView, set, booleanRef2, z, triple, activity, blindSpotUiScaler, z2, objectRef, function0, objectRef2, intRef, booleanRef3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDisplayPicker$lambda$58(Set set, Function3 function3, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Dialog dialog, Ref.BooleanRef booleanRef3, View view) {
        if (set.isEmpty()) {
            return;
        }
        Set set2 = CollectionsKt.toSet(set);
        Boolean boolValueOf = Boolean.valueOf(booleanRef.element);
        boolValueOf.getClass();
        if (!booleanRef3.element) {
            boolValueOf = null;
        }
        function3.invoke(set2, boolValueOf, Boolean.valueOf(booleanRef2.element));
        dialog.dismiss();
    }

    private final Triple<LinearLayout, TextView, TextView> fpComposeTop(Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, String str, String str2, String str3, final Function0<Unit> function0) {
        TextView textViewFpCraftOpPill;
        Activity activity2 = activity;
        View view = new View(activity2);
        view.setBackground(BlindSpotUiTheme.INSTANCE.sectionAccentBar(blindSpotUiScaler, z));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(20));
        layoutParams.setMarginEnd(blindSpotUiScaler.dp(10));
        view.setLayoutParams(layoutParams);
        TextView textView = new TextView(activity2);
        textView.setText(str);
        textView.setTextSize(0, blindSpotUiScaler.spPx(16.5f));
        textView.setTextColor(BlindSpotUiTheme.INSTANCE.primaryText(z));
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView2 = new TextView(activity2);
        textView2.setText(str2);
        textView2.setTextSize(0, blindSpotUiScaler.spPx(11.5f));
        textView2.setTextColor(BlindSpotUiTheme.INSTANCE.secondaryText(z));
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(blindSpotUiScaler.dp(8));
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        if (str3 != null) {
            textViewFpCraftOpPill = INSTANCE.fpCraftOpPill(activity, blindSpotUiScaler, z, str3, false, true);
            if (function0 != null) {
                textViewFpCraftOpPill.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda25
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        function0.invoke();
                    }
                });
            }
        } else {
            textViewFpCraftOpPill = null;
        }
        LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(view);
        linearLayout2.addView(linearLayout);
        if (textViewFpCraftOpPill != null) {
            linearLayout2.addView(textViewFpCraftOpPill, new LinearLayout.LayoutParams(-2, -2));
        }
        return new Triple<>(linearLayout2, textViewFpCraftOpPill, textView2);
    }

    static /* synthetic */ LinearLayout buildPickerRow$default(BlindSpotPickerDialogs blindSpotPickerDialogs, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, String str3, String str4, boolean z5, boolean z6, Function0 function0, Function0 function1, int i, Object obj) {
        return blindSpotPickerDialogs.fpComposePickerLine(activity, blindSpotUiScaler, z, z2, (i & 16) != 0 ? false : z3, str, str2, z4, str3, str4, z5, z6, function0, function1);
    }

    private final LinearLayout fpComposePickerLine(Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, String str3, String str4, boolean z5, boolean z6, final Function0<Unit> function0, final Function0<Unit> function1) {
        TextView view;
        String str5;
        String str6;
        int i;
        int i2;
        if (z3) {
            TextView textView = new TextView(activity);
            textView.setText(z2 ? "✓" : "");
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            textView.setTextSize(0, blindSpotUiScaler.dpF(16.0f));
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(BlindSpotUiTheme.PRIMARY_CTA_TEXT);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(blindSpotUiScaler.dpF(6.0f));
            gradientDrawable.setColor(z2 ? -1658752 : 0);
            if (!z2) {
                gradientDrawable.setStroke(RangesKt.coerceAtLeast(blindSpotUiScaler.dp(2), 1), BlindSpotUiTheme.INSTANCE.faintText(z));
            }
            textView.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(blindSpotUiScaler.dp(22), blindSpotUiScaler.dp(22));
            layoutParams.setMarginEnd(blindSpotUiScaler.dp(12));
            textView.setLayoutParams(layoutParams);
            view = textView;
        } else {
            view = new View(activity);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            if (z2) {
                gradientDrawable2.setColor(BlindSpotUiTheme.COPPER_ACCENT);
                gradientDrawable2.setStroke(blindSpotUiScaler.dp(3), z ? -14142913 : -1642762);
            } else {
                gradientDrawable2.setColor(0);
                gradientDrawable2.setStroke(RangesKt.coerceAtLeast(blindSpotUiScaler.dp(2), 2), BlindSpotUiTheme.INSTANCE.faintText(z));
            }
            view.setBackground(gradientDrawable2);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(blindSpotUiScaler.dp(18), blindSpotUiScaler.dp(18));
            layoutParams2.setMarginEnd(blindSpotUiScaler.dp(12));
            view.setLayoutParams(layoutParams2);
        }
        Activity activity2 = activity;
        TextView textView2 = new TextView(activity2);
        textView2.setText(str);
        textView2.setTextSize(0, blindSpotUiScaler.spPx(14.5f));
        textView2.setTextColor(z2 ? BlindSpotUiTheme.COPPER_BRIGHT : BlindSpotUiTheme.INSTANCE.primaryText(z));
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        String str7 = str2;
        if (str7 != null && !StringsKt.isBlank(str7)) {
            TextView textView3 = new TextView(activity2);
            textView3.setText(str7);
            textView3.setTextSize(0, blindSpotUiScaler.spPx(10.5f));
            textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
            if (z4) {
                i = -18581;
            } else {
                i = z ? -6363905 : -15046006;
            }
            textView3.setTextColor(i);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(blindSpotUiScaler.dpF(6.0f));
            if (z4) {
                i2 = 872388676;
            } else {
                i2 = z ? 678287359 : 572156554;
            }
            gradientDrawable3.setColor(i2);
            textView3.setBackground(gradientDrawable3);
            textView3.setPadding(blindSpotUiScaler.dp(7), blindSpotUiScaler.dp(2), blindSpotUiScaler.dp(7), blindSpotUiScaler.dp(2));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMarginStart(blindSpotUiScaler.dp(8));
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(textView3, layoutParams3);
        }
        LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(linearLayout);
        String str8 = str4;
        if (!StringsKt.isBlank(str8)) {
            TextView textView4 = new TextView(activity2);
            if (z6) {
                str6 = "备注：" + str4;
            } else {
                str6 = "Note: " + str4;
            }
            textView4.setText(str6);
            textView4.setTextSize(0, blindSpotUiScaler.spPx(12.0f));
            textView4.setTextColor(BlindSpotUiTheme.COPPER_ACCENT);
            textView4.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView4.setSingleLine(true);
            textView4.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = blindSpotUiScaler.dp(2);
            Unit unit2 = Unit.INSTANCE;
            linearLayout2.addView(textView4, layoutParams4);
        }
        String str9 = str3;
        if (!StringsKt.isBlank(str9)) {
            TextView textView5 = new TextView(activity2);
            textView5.setText(str9);
            textView5.setTextSize(0, blindSpotUiScaler.spPx(11.0f));
            textView5.setTextColor(BlindSpotUiTheme.INSTANCE.faintText(z));
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.topMargin = blindSpotUiScaler.dp(2);
            Unit unit3 = Unit.INSTANCE;
            linearLayout2.addView(textView5, layoutParams5);
        }
        LinearLayout linearLayout3 = new LinearLayout(activity2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setClickable(true);
        linearLayout3.setFocusable(true);
        linearLayout3.setPadding(blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(9), blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(9));
        linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                function0.invoke();
            }
        });
        linearLayout3.addView(view);
        linearLayout3.addView(linearLayout2);
        LinearLayout linearLayout4 = new LinearLayout(activity2);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        if (z2) {
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            gradientDrawable4.setCornerRadius(blindSpotUiScaler.dpF(10.0f));
            gradientDrawable4.setColor(z ? 619098240 : 482773589);
            gradientDrawable4.setStroke(RangesKt.coerceAtLeast(blindSpotUiScaler.dp(1), 1), 1155969152);
            linearLayout4.setBackground(gradientDrawable4);
        }
        linearLayout4.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (z5 && function1 != null) {
            if (!StringsKt.isBlank(str8)) {
                str5 = z6 ? "改备注" : "Edit";
            } else {
                str5 = z6 ? "备注" : "Note";
            }
            TextView textViewFpCraftOpPill = INSTANCE.fpCraftOpPill(activity, blindSpotUiScaler, z, str5, false, true);
            textViewFpCraftOpPill.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda28
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    function1.invoke();
                }
            });
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams6.setMarginStart(blindSpotUiScaler.dp(6));
            layoutParams6.setMarginEnd(blindSpotUiScaler.dp(6));
            Unit unit4 = Unit.INSTANCE;
            linearLayout4.addView(textViewFpCraftOpPill, layoutParams6);
        }
        return linearLayout4;
    }

    private final void fpPresentNoteEditorModal(Activity activity, String str, String str2, boolean z, final Function1<? super String, Unit> function1) {
        Activity activity2 = activity;
        BlindSpotUiScaler blindSpotUiScaler = new BlindSpotUiScaler(activity2, BlindSpotUiTheme.INSTANCE.resolveScale(activity));
        final EditText editText = new EditText(activity2);
        editText.setHint(z ? "如：左后视镜 / 右后视镜 / 仪表屏" : "e.g. Left Side / Right Side / Cluster");
        editText.setText(str2);
        Editable text = editText.getText();
        editText.setSelection(text != null ? text.length() : 0);
        editText.setInputType(1);
        editText.setSingleLine(true);
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(24)});
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(blindSpotUiScaler.dp(20), blindSpotUiScaler.dp(12), blindSpotUiScaler.dp(20), blindSpotUiScaler.dp(6));
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        AlertDialog.Builder builder = new AlertDialog.Builder(activity2);
        StringBuilder sb = z ? new StringBuilder("自定义备注 · ") : new StringBuilder("Custom Note · ");
        sb.append(str);
        builder.setTitle(sb.toString()).setView(linearLayout).setPositiveButton(z ? "保存" : "Save", new DialogInterface.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                BlindSpotPickerDialogs.showNoteEditorDialog$lambda$96(function1, editText, dialogInterface, i);
            }
        }).setNeutralButton(z ? "清除备注" : "Clear", new DialogInterface.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotPickerDialogs$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                function1.invoke("");
            }
        }).setNegativeButton(z ? "取消" : "Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNoteEditorDialog$lambda$96(Function1 function1, EditText editText, DialogInterface dialogInterface, int i) {
        String string;
        Editable text = editText.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        function1.invoke(string2);
    }

    static /* synthetic */ TextView makeActionPill$default(BlindSpotPickerDialogs blindSpotPickerDialogs, Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, String str, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 32) != 0) {
            z3 = false;
        }
        return blindSpotPickerDialogs.fpCraftOpPill(activity, blindSpotUiScaler, z, str, z2, z3);
    }

    private final TextView fpCraftOpPill(Activity activity, BlindSpotUiScaler blindSpotUiScaler, boolean z, String str, boolean z2, boolean z3) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(0, blindSpotUiScaler.spPx(z3 ? 11.5f : 13.0f));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(z2 ? BlindSpotUiTheme.PRIMARY_CTA_TEXT : BlindSpotUiTheme.INSTANCE.primaryText(z));
        textView.setGravity(17);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (z2) {
            gradientDrawableSecondaryGlassButton = BlindSpotUiTheme.INSTANCE.primaryCopperButton(blindSpotUiScaler, z3 ? 8 : 10);
        } else {
            gradientDrawableSecondaryGlassButton = BlindSpotUiTheme.INSTANCE.secondaryGlassButton(blindSpotUiScaler, z, z3 ? 8 : 10);
        }
        textView.setBackground(gradientDrawableSecondaryGlassButton);
        int iDp = blindSpotUiScaler.dp(z3 ? 11 : 18);
        int iDp2 = blindSpotUiScaler.dp(z3 ? 6 : 9);
        textView.setPadding(iDp, iDp2, iDp, iDp2);
        return textView;
    }

    private final Dialog fpSpawnGlassModalModal(Activity activity, View view, int i, int i2) {
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            float f = i > i2 ? 0.64f : 0.9f;
            float f2 = i;
            attributes.width = RangesKt.coerceAtLeast(MathKt.roundToInt(f * f2), MathKt.roundToInt(f2 * 0.52f));
            attributes.height = MathKt.roundToInt(i2 * 0.78f);
            attributes.gravity = 17;
            attributes.dimAmount = 0.6f;
            window.addFlags(2);
            window.setAttributes(attributes);
        }
        return dialog;
    }
}
