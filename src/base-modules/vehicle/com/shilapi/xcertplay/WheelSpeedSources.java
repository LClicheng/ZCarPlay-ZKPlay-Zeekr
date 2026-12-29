package com.shilapi.xcertplay;

import android.content.Context;
import com.shilapi.xcertplay.transport.VehicleSpeedReading;
import com.shilapi.xcertplay.transport.VehicleSpeedSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AaosWheelSpeed.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R \u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/WheelSpeedSources;", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;", "sources", "", "Lkotlin/Pair;", "", "<init>", "(Ljava/util/List;)V", "start", "", "stop", "drain", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "status", "latest", "", "()Ljava/lang/Double;", "pendingSampleCount", "", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelSpeedSources implements VehicleSpeedSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Pair<String, VehicleSpeedSource>> sources;

    public WheelSpeedSources(List<? extends Pair<String, ? extends VehicleSpeedSource>> list) {
        Intrinsics.checkNotNullParameter(list, "sources");
        this.sources = list;
    }

    public void start() {
        Iterator<T> it = this.sources.iterator();
        while (it.hasNext()) {
            ((VehicleSpeedSource) ((Pair) it.next()).getSecond()).start();
        }
    }

    public void stop() {
        Iterator<T> it = this.sources.iterator();
        while (it.hasNext()) {
            ((VehicleSpeedSource) ((Pair) it.next()).getSecond()).stop();
        }
    }

    public VehicleSpeedReading drain() {
        Object next;
        List<Pair<String, VehicleSpeedSource>> list = this.sources;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((VehicleSpeedSource) ((Pair) it.next()).getSecond()).drain());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (((VehicleSpeedReading) next) != null) {
                return (VehicleSpeedReading) next;
            }
        }
        next = null;
        return (VehicleSpeedReading) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence status$lambda$4(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str = (String) pair.component1();
        String strStatus = ((VehicleSpeedSource) pair.component2()).status();
        if (strStatus == null) {
            strStatus = "none";
        }
        return str + "=[" + strStatus + "]";
    }

    public String status() {
        return CollectionsKt.joinToString$default(this.sources, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.WheelSpeedSources$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return WheelSpeedSources.status$lambda$4((Pair) obj);
            }
        }, 30, (Object) null);
    }

    public Double latest() {
        Iterator<T> it = this.sources.iterator();
        while (it.hasNext()) {
            Double dLatest = ((VehicleSpeedSource) ((Pair) it.next()).getSecond()).latest();
            if (dLatest != null) {
                return dLatest;
            }
        }
        return null;
    }

    public int pendingSampleCount() {
        Integer num;
        Iterator<T> it = this.sources.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((VehicleSpeedSource) ((Pair) it.next()).getSecond()).pendingSampleCount());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((VehicleSpeedSource) ((Pair) it.next()).getSecond()).pendingSampleCount());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    /* JADX INFO: compiled from: AaosWheelSpeed.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/WheelSpeedSources$Companion;", "", "<init>", "()V", "present", "", "of", "Lcom/shilapi/xcertplay/WheelSpeedSources;", "context", "Landroid/content/Context;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean present() {
            return AaosWheelSpeed.INSTANCE.present() || EcarxWheelSpeed.INSTANCE.present();
        }

        public final WheelSpeedSources of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Pair[] pairArr = new Pair[3];
            Pair pair = TuplesKt.to("zeekr", ZeekrWheelSpeed.INSTANCE.attach(context));
            if (!ZeekrVehicleSignals.INSTANCE.present(context)) {
                pair = null;
            }
            pairArr[0] = pair;
            Pair pair2 = TuplesKt.to("aaos", AaosWheelSpeed.INSTANCE.attach(context));
            if (!AaosWheelSpeed.INSTANCE.present()) {
                pair2 = null;
            }
            pairArr[1] = pair2;
            pairArr[2] = EcarxWheelSpeed.INSTANCE.present() ? TuplesKt.to("ecarx", EcarxWheelSpeed.INSTANCE.attach(context)) : null;
            return new WheelSpeedSources(CollectionsKt.listOfNotNull(pairArr));
        }
    }
}
