package com.zcplay.ext.cinema;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaVideoDecoder.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaDecoderInputPump;", "", "<init>", "()V", "acquire", "", "running", "Lkotlin/Function0;", "", "drain", "", "dequeue", "nanoTime", "", "timeoutNs", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaDecoderInputPump {
    public static final CinemaDecoderInputPump INSTANCE = new CinemaDecoderInputPump();

    private CinemaDecoderInputPump() {
    }

    /* JADX INFO: renamed from: com.zcplay.ext.cinema.CinemaDecoderInputPump$acquire$1, reason: invalid class name */
    /* JADX INFO: compiled from: CinemaVideoDecoder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m14invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int acquire$default(CinemaDecoderInputPump cinemaDecoderInputPump, Function0 function0, Function0 function1, Function0 function2, Function0 function3, long j, int i, Object obj) {
        if ((i & 8) != 0) {
            function3 = AnonymousClass1.INSTANCE;
        }
        Function0 function4 = function3;
        if ((i & 16) != 0) {
            j = TimeUnit.MILLISECONDS.toNanos(1500L);
        }
        return cinemaDecoderInputPump.acquire(function0, function1, function2, function4, j);
    }

    public final int acquire(Function0<Boolean> running, Function0<Unit> drain, Function0<Integer> dequeue, Function0<Long> nanoTime, long timeoutNs) {
        Intrinsics.checkNotNullParameter(running, "running");
        Intrinsics.checkNotNullParameter(drain, "drain");
        Intrinsics.checkNotNullParameter(dequeue, "dequeue");
        Intrinsics.checkNotNullParameter(nanoTime, "nanoTime");
        long jLongValue = ((Number) nanoTime.invoke()).longValue();
        while (((Boolean) running.invoke()).booleanValue()) {
            drain.invoke();
            int iIntValue = ((Number) dequeue.invoke()).intValue();
            if (iIntValue >= 0) {
                return iIntValue;
            }
            if (!((Boolean) running.invoke()).booleanValue() || ((Number) nanoTime.invoke()).longValue() - jLongValue >= timeoutNs) {
                return -1;
            }
        }
        return -1;
    }
}
