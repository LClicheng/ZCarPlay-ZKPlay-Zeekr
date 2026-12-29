package com.shilapi.xcertplay.media;

import com.zcplay.plugin.sdk.GenericPcmProcessor;
import com.zcplay.plugin.sdk.PluginRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusicPcmInsert.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u001e\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ0\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\b\u0010!\u001a\u00020\rH\u0002J\b\u0010\"\u001a\u00020\rH\u0016R&\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/media/MusicPcmInsert;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "create", "Lkotlin/Function2;", "", "", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "onDiagnostic", "Lkotlin/Function1;", "", "", "getOnDiagnostic", "()Lkotlin/jvm/functions/Function1;", "setOnDiagnostic", "(Lkotlin/jvm/functions/Function1;)V", "dirty", "Ljava/util/concurrent/atomic/AtomicBoolean;", "listener", "Lkotlin/Function0;", "rate", "channels", "processors", "scratch", "", "alternate", "process", "data", "offset", "bytes", "sampleRate", "releaseProcessors", "close", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MusicPcmInsert implements AutoCloseable {
    private byte[] alternate;
    private int channels;
    private final Function2<Integer, Integer, List<GenericPcmProcessor>> create;
    private final AtomicBoolean dirty;
    private final Function0<Unit> listener;
    private Function1<? super String, Unit> onDiagnostic;
    private List<? extends GenericPcmProcessor> processors;
    private int rate;
    private byte[] scratch;

    /* JADX WARN: Multi-variable type inference failed */
    public MusicPcmInsert(Function2<? super Integer, ? super Integer, ? extends List<? extends GenericPcmProcessor>> function2) {
        Intrinsics.checkNotNullParameter(function2, "create");
        this.create = function2;
        this.dirty = new AtomicBoolean(true);
        Function0<Unit> function0 = new Function0() { // from class: com.shilapi.xcertplay.media.MusicPcmInsert$$ExternalSyntheticLambda0
            public final Object invoke() {
                return MusicPcmInsert.listener$lambda$0(this.f$0);
            }
        };
        this.listener = function0;
        this.processors = CollectionsKt.emptyList();
        this.scratch = new byte[0];
        this.alternate = new byte[0];
        try {
            PluginRegistry.INSTANCE.addPluginLifecycleListener(function0);
        } catch (NoSuchMethodError unused) {
            PluginRegistry.INSTANCE.addChangeListener(this.listener);
        }
    }

    public final void fpAssignOnDiag(Function1<? super String, Unit> function1) {
        this.onDiagnostic = function1;
    }

    public final Function1<String, Unit> fpFetchOnDiag() {
        return this.onDiagnostic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listener$lambda$0(MusicPcmInsert musicPcmInsert) {
        musicPcmInsert.dirty.set(true);
        return Unit.INSTANCE;
    }

    public final byte[] process(byte[] data, int offset, int bytes, int sampleRate, int channels) {
        Object obj;
        bytes = bytes;
        sampleRate = sampleRate;
        channels = channels;
        Intrinsics.checkNotNullParameter(data, "data");
        if (bytes <= 0 || channels <= 0 || bytes % (channels * 2) != 0) {
            return null;
        }
        if (this.dirty.getAndSet(false) || this.rate != sampleRate || this.channels != channels) {
            releaseProcessors();
            this.rate = sampleRate;
            this.channels = channels;
            List<? extends GenericPcmProcessor> list = (List) this.create.invoke(Integer.valueOf(sampleRate), Integer.valueOf(channels));
            this.processors = list;
            Function1<? super String, Unit> function1 = this.onDiagnostic;
            if (function1 != null) {
                function1.invoke("MusicPcmInsert: bound count=" + list.size() + " ids=" + CollectionsKt.joinToString$default(this.processors, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.media.MusicPcmInsert$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj2) {
                        return MusicPcmInsert.process$lambda$1((GenericPcmProcessor) obj2);
                    }
                }, 30, (Object) null) + " rate=" + sampleRate + " ch=" + channels);
            }
        }
        if (this.processors.isEmpty()) {
            return null;
        }
        if (this.scratch.length < bytes) {
            this.scratch = new byte[bytes];
        }
        if (this.processors.size() > 1 && this.alternate.length < bytes) {
            this.alternate = new byte[bytes];
        }
        int i = offset;
        byte[] bArr = data;
        for (GenericPcmProcessor genericPcmProcessor : this.processors) {
            byte[] bArr2 = this.scratch;
            if (bArr == bArr2) {
                bArr2 = this.alternate;
            }
            byte[] bArr3 = bArr2;
            ArraysKt.copyInto$default(bArr, bArr3, 0, i, i + bytes, 2, (Object) null);
            try {
                Result.Companion companion = Result.Companion;
                MusicPcmInsert musicPcmInsert = this;
                try {
                    genericPcmProcessor.processInPlace(bArr3, 0, bytes, sampleRate, channels);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    bArr3 = bArr3;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                Function1<? super String, Unit> function2 = this.onDiagnostic;
                if (function2 != null) {
                    function2.invoke("MusicPcmInsert: dropped " + genericPcmProcessor.getPluginId() + " error=" + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                }
                List<? extends GenericPcmProcessor> list2 = this.processors;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (((GenericPcmProcessor) obj2) != genericPcmProcessor) {
                        arrayList.add(obj2);
                    }
                }
                this.processors = arrayList;
                try {
                    Result.Companion companion3 = Result.Companion;
                    MusicPcmInsert musicPcmInsert2 = this;
                    genericPcmProcessor.close();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th4));
                }
            } else {
                i = 0;
                bArr = bArr3;
            }
        }
        if (bArr == data) {
            return null;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence process$lambda$1(GenericPcmProcessor genericPcmProcessor) {
        Intrinsics.checkNotNullParameter(genericPcmProcessor, "it");
        return genericPcmProcessor.getPluginId();
    }

    private final void releaseProcessors() {
        for (GenericPcmProcessor genericPcmProcessor : this.processors) {
            try {
                Result.Companion companion = Result.Companion;
                MusicPcmInsert musicPcmInsert = this;
                genericPcmProcessor.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.processors = CollectionsKt.emptyList();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            PluginRegistry.INSTANCE.removePluginLifecycleListener(this.listener);
        } catch (NoSuchMethodError unused) {
            PluginRegistry.INSTANCE.removeChangeListener(this.listener);
        }
        releaseProcessors();
    }
}
