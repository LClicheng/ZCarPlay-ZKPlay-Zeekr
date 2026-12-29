package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateNotices.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\f¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateNotice;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", "version", "current", "notes", "revision", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getVersion", "getCurrent", "getNotes", "getRevision", "extension", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getExtension", "()Z", "line", "getLine", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateNotice {
    private final java.lang.String current;
    private final java.lang.String id;
    private final java.lang.String name;
    private final java.lang.String notes;
    private final java.lang.String revision;
    private final java.lang.String version;

    public static /* synthetic */ com.shilapi.xcertplay.update.UpdateNotice copy$default(com.shilapi.xcertplay.update.UpdateNotice updateNotice, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = updateNotice.id;
        }
        if ((i & 2) != 0) {
            str2 = updateNotice.name;
        }
        if ((i & 4) != 0) {
            str3 = updateNotice.version;
        }
        if ((i & 8) != 0) {
            str4 = updateNotice.current;
        }
        if ((i & 16) != 0) {
            str5 = updateNotice.notes;
        }
        if ((i & 32) != 0) {
            str6 = updateNotice.revision;
        }
        java.lang.String str7 = str5;
        java.lang.String str8 = str6;
        return updateNotice.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.String getRevision() {
        return this.revision;
    }

    public final com.shilapi.xcertplay.update.UpdateNotice copy(java.lang.String id, java.lang.String name, java.lang.String version, java.lang.String current, java.lang.String notes, java.lang.String revision) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(current, "current");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(notes, "notes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(revision, "revision");
        return new com.shilapi.xcertplay.update.UpdateNotice(id, name, version, current, notes, revision);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.update.UpdateNotice)) {
            return false;
        }
        com.shilapi.xcertplay.update.UpdateNotice updateNotice = (com.shilapi.xcertplay.update.UpdateNotice) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.id, updateNotice.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.name, updateNotice.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, updateNotice.version) && kotlin.jvm.internal.Intrinsics.areEqual(this.current, updateNotice.current) && kotlin.jvm.internal.Intrinsics.areEqual(this.notes, updateNotice.notes) && kotlin.jvm.internal.Intrinsics.areEqual(this.revision, updateNotice.revision);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.version.hashCode()) * 31) + this.current.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.revision.hashCode();
    }

    public java.lang.String toString() {
        return "UpdateNotice(id=" + this.id + ", name=" + this.name + ", version=" + this.version + ", current=" + this.current + ", notes=" + this.notes + ", revision=" + this.revision + ")";
    }

    public UpdateNotice(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "current");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "notes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "revision");
        this.id = str;
        this.name = str2;
        this.version = str3;
        this.current = str4;
        this.notes = str5;
        this.revision = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UpdateNotice(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        java.lang.String str7;
        java.lang.String str8;
        str4 = (i & 8) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str4;
        str5 = (i & 16) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str5;
        if ((i & 32) != 0) {
            str7 = str3;
            str8 = str7;
        } else {
            str7 = str6;
            str8 = str3;
        }
        this(str, str2, str8, str4, str5, str7);
    }

    public final java.lang.String getId() {
        return this.id;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.lang.String getVersion() {
        return this.version;
    }

    public final java.lang.String fpFetchNotes() {
        return this.notes;
    }

    public final java.lang.String getCurrent() {
        return this.current;
    }

    public final java.lang.String getRevision() {
        return this.revision;
    }

    public final boolean getExtension() {
        return kotlin.text.StringsKt.startsWith$default(this.id, "ext:", false, 2, (java.lang.Object) null);
    }

    public final java.lang.String getLine() {
        java.lang.String str;
        java.lang.String str2 = this.name;
        if (this.current.length() == 0) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        } else {
            str = this.current + " → ";
        }
        return str2 + "  " + str + this.version;
    }
}
