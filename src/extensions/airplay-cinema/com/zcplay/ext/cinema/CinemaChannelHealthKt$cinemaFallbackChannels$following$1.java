package com.zcplay.ext.cinema;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lcom/zcplay/ext/cinema/CinemaChannel;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.zcplay.ext.cinema.CinemaChannelHealthKt$cinemaFallbackChannels$following$1", f = "CinemaChannelHealth.kt", i = {0, 0}, l = {162}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
final class CinemaChannelHealthKt$cinemaFallbackChannels$following$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super CinemaChannel>, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ List<CinemaChannel> $visibleChannels;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CinemaChannelHealthKt$cinemaFallbackChannels$following$1(List<CinemaChannel> list, int i, Continuation<? super CinemaChannelHealthKt$cinemaFallbackChannels$following$1> continuation) {
        super(2, continuation);
        this.$visibleChannels = list;
        this.$index = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> cinemaChannelHealthKt$cinemaFallbackChannels$following$1 = new CinemaChannelHealthKt$cinemaFallbackChannels$following$1(this.$visibleChannels, this.$index, continuation);
        cinemaChannelHealthKt$cinemaFallbackChannels$following$1.L$0 = obj;
        return cinemaChannelHealthKt$cinemaFallbackChannels$following$1;
    }

    public final Object invoke(SequenceScope<? super CinemaChannel> sequenceScope, Continuation<? super Unit> continuation) {
        return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x004b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0049 -> B:13:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 1
            if (r2 == 0) goto L1f
            if (r2 != r3) goto L17
            int r2 = r7.I$1
            int r4 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List<com.zcplay.ext.cinema.CinemaChannel> r8 = r7.$visibleChannels
            int r8 = r8.size()
            r2 = r8
            r4 = r3
        L2a:
            if (r4 >= r2) goto L4e
            java.util.List<com.zcplay.ext.cinema.CinemaChannel> r8 = r7.$visibleChannels
            int r5 = r7.$index
            int r5 = r5 + r4
            int r6 = r8.size()
            int r5 = r5 % r6
            java.lang.Object r8 = r8.get(r5)
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r0
            r7.I$0 = r4
            r7.I$1 = r2
            r7.label = r3
            java.lang.Object r8 = r0.yield(r8, r5)
            if (r8 != r1) goto L4c
            return r1
        L4c:
            int r4 = r4 + r3
            goto L2a
        L4e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zcplay.ext.cinema.CinemaChannelHealthKt$cinemaFallbackChannels$following$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
