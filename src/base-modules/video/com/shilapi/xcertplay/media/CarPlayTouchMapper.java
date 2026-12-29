package com.shilapi.xcertplay.media;

import android.view.MotionEvent;
import com.shilapi.xcertplay.airplay.AirPlayContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarPlayTouchMapper.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/media/CarPlayTouchMapper;", "", "<init>", "()V", "contacts", "", "Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "event", "Landroid/view/MotionEvent;", "viewWidth", "", "viewHeight", "content", "Lcom/shilapi/xcertplay/media/CarPlayVideoLayout;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayTouchMapper {
    public static final CarPlayTouchMapper INSTANCE = new CarPlayTouchMapper();

    private CarPlayTouchMapper() {
    }

    public final List<AirPlayContact> contacts(MotionEvent event, int viewWidth, int viewHeight) {
        Intrinsics.checkNotNullParameter(event, "event");
        return contacts(event, new CarPlayVideoLayout(0.0f, 0.0f, viewWidth, viewHeight));
    }

    public final List<AirPlayContact> contacts(MotionEvent event, CarPlayVideoLayout content) {
        MotionEvent motionEvent = event;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        Intrinsics.checkNotNullParameter(content, "content");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(content.getWidth(), 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(content.getHeight(), 1.0f);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = actionMasked == 6 ? motionEvent.getActionIndex() : -1;
        boolean z = actionMasked == 1 || actionMasked == 3;
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = new ArrayList(pointerCount);
        int i = 0;
        while (i < pointerCount) {
            float f = fCoerceAtLeast;
            arrayList.add(new AirPlayContact(motionEvent.getPointerId(i), RangesKt.coerceIn(((double) (motionEvent.getX(i) - content.getLeft())) / ((double) fCoerceAtLeast), 0.0d, 1.0d), RangesKt.coerceIn(((double) (motionEvent.getY(i) - content.getTop())) / ((double) fCoerceAtLeast2), 0.0d, 1.0d), (z || i == actionIndex) ? false : true));
            i++;
            motionEvent = event;
            fCoerceAtLeast = f;
        }
        return arrayList;
    }
}
