package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/sequences/SequenceScope;", "Landroid/view/View;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.shilapi.xcertplay.CarPlayHostActivity$findDescendants$1", f = "CarPlayHostActivity.kt", i = {0, 1, 1}, l = {3456, 3458}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "index"}, s = {"L$0", "L$0", "I$0"})
final class CarPlayHostActivity$findDescendants$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super android.view.View>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.view.View $root;
    int I$0;
    int I$1;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ com.shilapi.xcertplay.CarPlayHostActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarPlayHostActivity$findDescendants$1(android.view.View view, com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivity, kotlin.coroutines.Continuation<? super com.shilapi.xcertplay.CarPlayHostActivity$findDescendants$1> continuation) {
        super(2, continuation);
        this.$root = view;
        this.this$0 = carPlayHostActivity;
    }

    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
        kotlin.coroutines.Continuation<kotlin.Unit> carPlayHostActivity$findDescendants$1 = new com.shilapi.xcertplay.CarPlayHostActivity$findDescendants$1(this.$root, this.this$0, continuation);
        carPlayHostActivity$findDescendants$1.L$0 = obj;
        return carPlayHostActivity$findDescendants$1;
    }

    public final java.lang.Object invoke(kotlin.sequences.SequenceScope<? super android.view.View> sequenceScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        return create(sequenceScope, continuation).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        if (r0.yield(r8.$root, (kotlin.coroutines.Continuation) r8) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
    
        if (r0.yieldAll(r9.fpLookupDescendants(r6), (kotlin.coroutines.Continuation) r8) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006c -> B:20:0x006f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L26
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1a
            int r2 = r8.I$1
            int r5 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6f
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L39
        L26:
            kotlin.ResultKt.throwOnFailure(r9)
            android.view.View r9 = r8.$root
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.L$0 = r0
            r8.label = r4
            java.lang.Object r9 = r0.yield(r9, r2)
            if (r9 != r1) goto L39
            goto L6e
        L39:
            android.view.View r9 = r8.$root
            boolean r2 = r9 instanceof android.view.ViewGroup
            if (r2 == 0) goto L71
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            int r9 = r9.getChildCount()
            r2 = 0
            r5 = r2
            r2 = r9
        L48:
            if (r5 >= r2) goto L71
            com.shilapi.xcertplay.CarPlayHostActivity r9 = r8.this$0
            android.view.View r6 = r8.$root
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r6 = r6.getChildAt(r5)
            java.lang.String r7 = "getChildAt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            kotlin.sequences.Sequence r9 = com.shilapi.xcertplay.CarPlayHostActivity.access$findDescendants(r9, r6)
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.L$0 = r0
            r8.I$0 = r5
            r8.I$1 = r2
            r8.label = r3
            java.lang.Object r9 = r0.yieldAll(r9, r6)
            if (r9 != r1) goto L6f
        L6e:
            return r1
        L6f:
            int r5 = r5 + r4
            goto L48
        L71:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.CarPlayHostActivity$findDescendants$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
