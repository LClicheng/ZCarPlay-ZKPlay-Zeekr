package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: ManualHotspotValidation.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0007J\u0018\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ManualHotspotValidation;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "securityFor", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "passphrase", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/orchestration/ManualHotspotValidation$Error;", "ssid", "nameMayNotReachIphone", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "validate", "Error", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotValidation {
    public static final com.shilapi.xcertplay.orchestration.ManualHotspotValidation INSTANCE = new com.shilapi.xcertplay.orchestration.ManualHotspotValidation();

    private ManualHotspotValidation() {
    }

    public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity fpOpSecurityFor(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "passphrase");
        return str.length() == 0 ? com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN : com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
    }

    /* JADX INFO: compiled from: ManualHotspotValidation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ManualHotspotValidation$Error;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "EMPTY_NAME", "LONG_NAME", "INVALID_CHARACTER", "PASSWORD_LENGTH", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Error {
        EMPTY_NAME("Enter the car hotspot name"),
        LONG_NAME("The hotspot name must be at most 32 bytes"),
        INVALID_CHARACTER("The name or password contains an invalid character"),
        PASSWORD_LENGTH("The hotspot password must be 8–63 characters");

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
        private final java.lang.String message;

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error> getEntries() {
            return $ENTRIES;
        }

        Error(java.lang.String str) {
            this.message = str;
        }

        public final java.lang.String getMessage() {
            return this.message;
        }
    }

    public final com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error error(java.lang.String ssid, java.lang.String passphrase) {
        int length;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        java.lang.String str = ssid;
        if (kotlin.text.StringsKt.isBlank(str)) {
            return com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.EMPTY_NAME;
        }
        if (kotlin.text.StringsKt.encodeToByteArray(ssid).length > 32) {
            return com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.LONG_NAME;
        }
        if (!kotlin.text.StringsKt.contains$default(str, (char) 0, false, 2, (java.lang.Object) null)) {
            java.lang.String str2 = passphrase;
            if (!kotlin.text.StringsKt.contains$default(str2, (char) 0, false, 2, (java.lang.Object) null)) {
                if (str2.length() <= 0 || (8 <= (length = passphrase.length()) && length < 64)) {
                    return null;
                }
                return com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.PASSWORD_LENGTH;
            }
        }
        return com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.INVALID_CHARACTER;
    }

    public final boolean fpTagMayNotReachHandset(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        java.lang.String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            if (str2.charAt(i) > '~') {
                return true;
            }
        }
        return false;
    }

    public final java.lang.String validate(java.lang.String ssid, java.lang.String passphrase) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error error = error(ssid, passphrase);
        if (error != null) {
            return error.getMessage();
        }
        return null;
    }
}
