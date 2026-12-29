package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayTouchSlots.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayTouchSlots;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "slots", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "pointers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "[Ljava/lang/Integer;", "held", "Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "[Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "assign", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "contacts", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayTouchSlots {
    private final com.shilapi.xcertplay.airplay.AirPlayContact[] held;
    private final java.lang.Integer[] pointers;
    private final int slots;

    public AirPlayTouchSlots(int i) {
        this.slots = i;
        this.pointers = new java.lang.Integer[i];
        this.held = new com.shilapi.xcertplay.airplay.AirPlayContact[i];
    }

    public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> assign(java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> contacts) {
        int iIntValue;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contacts, "contacts");
        com.shilapi.xcertplay.airplay.AirPlayContact[] airPlayContactArr = new com.shilapi.xcertplay.airplay.AirPlayContact[this.slots];
        java.util.Iterator<com.shilapi.xcertplay.airplay.AirPlayContact> it = contacts.iterator();
        while (true) {
            java.lang.Integer num = null;
            if (!it.hasNext()) {
                break;
            }
            com.shilapi.xcertplay.airplay.AirPlayContact next = it.next();
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(kotlin.collections.ArraysKt.indexOf(this.pointers, java.lang.Integer.valueOf(next.getId())));
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(kotlin.collections.ArraysKt.indexOf(this.pointers, (java.lang.Object) null));
                if (numValueOf2.intValue() >= 0 && next.fpFetchDown()) {
                    num = numValueOf2;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                }
            }
            int i = iIntValue;
            this.pointers[i] = java.lang.Integer.valueOf(next.getId());
            airPlayContactArr[i] = com.shilapi.xcertplay.airplay.AirPlayContact.copy$default(next, i, 0.0d, 0.0d, false, 14, null);
        }
        int i2 = this.slots;
        for (int i3 = 0; i3 < i2; i3++) {
            if (airPlayContactArr[i3] == null) {
                com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact = this.held[i3];
                airPlayContactArr[i3] = airPlayContact != null ? com.shilapi.xcertplay.airplay.AirPlayContact.copy$default(airPlayContact, 0, 0.0d, 0.0d, false, 7, null) : null;
            }
            com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact2 = airPlayContactArr[i3];
            if (airPlayContact2 != null && airPlayContact2.fpFetchDown()) {
                this.held[i3] = airPlayContact2;
            } else {
                this.held[i3] = null;
                this.pointers[i3] = null;
            }
        }
        return kotlin.collections.ArraysKt.filterNotNull(airPlayContactArr);
    }
}
