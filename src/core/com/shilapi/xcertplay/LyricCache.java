package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayLyrics.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/LyricCache;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "directory", "Ljava/io/File;", "now", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "read", "Lcom/shilapi/xcertplay/LyricCache$Entry;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "write", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lrc", "Entry", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LyricCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.LyricCache.Companion INSTANCE = new com.shilapi.xcertplay.LyricCache.Companion(null);
    public static final int MAX_FILES = 200;
    public static final long MISSING_MILLIS = 600000;
    private final java.io.File directory;
    private final kotlin.jvm.functions.Function0<java.lang.Long> now;

    /* JADX INFO: renamed from: com.shilapi.xcertplay.LyricCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayLyrics.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.LyricCache.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.LyricCache.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m441invoke() {
            return java.lang.Long.valueOf(java.lang.System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: CarPlayLyrics.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/LyricCache$Entry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Found", "Missing", "Lcom/shilapi/xcertplay/LyricCache$Entry$Found;", "Lcom/shilapi/xcertplay/LyricCache$Entry$Missing;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Entry {

        /* JADX INFO: compiled from: CarPlayLyrics.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/LyricCache$Entry$Found;", "Lcom/shilapi/xcertplay/LyricCache$Entry;", "lrc", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getLrc", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Found implements com.shilapi.xcertplay.LyricCache.Entry {
            private final java.lang.String lrc;

            public static /* synthetic */ com.shilapi.xcertplay.LyricCache.Entry.Found copy$default(com.shilapi.xcertplay.LyricCache.Entry.Found found, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = found.lrc;
                }
                return found.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getLrc() {
                return this.lrc;
            }

            public final com.shilapi.xcertplay.LyricCache.Entry.Found copy(java.lang.String lrc) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lrc, "lrc");
                return new com.shilapi.xcertplay.LyricCache.Entry.Found(lrc);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.LyricCache.Entry.Found) && kotlin.jvm.internal.Intrinsics.areEqual(this.lrc, ((com.shilapi.xcertplay.LyricCache.Entry.Found) other).lrc);
            }

            public int hashCode() {
                return this.lrc.hashCode();
            }

            public java.lang.String toString() {
                return "Found(lrc=" + this.lrc + ")";
            }

            public Found(java.lang.String str) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "lrc");
                this.lrc = str;
            }

            public final java.lang.String fpFetchLrc() {
                return this.lrc;
            }
        }

        /* JADX INFO: compiled from: CarPlayLyrics.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/LyricCache$Entry$Missing;", "Lcom/shilapi/xcertplay/LyricCache$Entry;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Missing implements com.shilapi.xcertplay.LyricCache.Entry {
            public static final com.shilapi.xcertplay.LyricCache.Entry.Missing INSTANCE = new com.shilapi.xcertplay.LyricCache.Entry.Missing();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.LyricCache.Entry.Missing)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 796187382;
            }

            public java.lang.String toString() {
                return "Missing";
            }

            private Missing() {
            }
        }
    }

    public LyricCache(java.io.File file, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "directory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "now");
        this.directory = file;
        this.now = function0;
    }

    public /* synthetic */ LyricCache(java.io.File file, com.shilapi.xcertplay.LyricCache.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? com.shilapi.xcertplay.LyricCache.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final com.shilapi.xcertplay.LyricCache.Entry read(java.lang.String key) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.io.File file = new java.io.File(this.directory, key);
        if (!file.isFile()) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.LyricCache lyricCache = this;
            obj = kotlin.Result.constructor-impl(kotlin.io.FilesKt.readText$default(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        if (str == null) {
            return null;
        }
        if (str.length() > 0) {
            return new com.shilapi.xcertplay.LyricCache.Entry.Found(str);
        }
        if (((java.lang.Number) this.now.invoke()).longValue() - file.lastModified() < MISSING_MILLIS) {
            return com.shilapi.xcertplay.LyricCache.Entry.Missing.INSTANCE;
        }
        return null;
    }

    public final void write(java.lang.String key, java.lang.String lrc) {
        java.util.List listSortedWith;
        java.util.List listDrop;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.LyricCache lyricCache = this;
            if (!this.directory.isDirectory() && !this.directory.mkdirs()) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            java.io.File file = new java.io.File(this.directory, key);
            if (lrc == null) {
                lrc = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            kotlin.Unit unit = null;
            kotlin.io.FilesKt.writeText$default(file, lrc, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
            java.io.File[] fileArrListFiles = this.directory.listFiles();
            if (fileArrListFiles != null && (listSortedWith = kotlin.collections.ArraysKt.sortedWith(fileArrListFiles, new java.util.Comparator() { // from class: com.shilapi.xcertplay.LyricCache$write$lambda$3$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((java.io.File) t2).lastModified()), java.lang.Long.valueOf(((java.io.File) t).lastModified()));
                }
            })) != null && (listDrop = kotlin.collections.CollectionsKt.drop(listSortedWith, 200)) != null) {
                java.util.Iterator it = listDrop.iterator();
                while (it.hasNext()) {
                    ((java.io.File) it.next()).delete();
                }
                unit = kotlin.Unit.INSTANCE;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: CarPlayLyrics.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/LyricCache$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_FILES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MISSING_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "title", "artist", "durationMillis", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/String;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ java.lang.String key$default(com.shilapi.xcertplay.LyricCache.Companion companion, java.lang.String str, java.lang.String str2, java.lang.Long l, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                l = null;
            }
            return companion.key(str, str2, l);
        }

        public final java.lang.String key(java.lang.String title, java.lang.String artist, java.lang.Long durationMillis) throws java.security.NoSuchAlgorithmException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(title, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artist, "artist");
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            java.lang.String string = kotlin.text.StringsKt.trim(title).toString();
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            java.lang.String lowerCase = string.toLowerCase(locale);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            java.lang.String string2 = kotlin.text.StringsKt.trim(artist).toString();
            java.util.Locale locale2 = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
            java.lang.String lowerCase2 = string2.toLowerCase(locale2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            long jLongValue = 0;
            if (durationMillis != null) {
                if (durationMillis.longValue() <= 0) {
                    durationMillis = null;
                }
                if (durationMillis != null) {
                    jLongValue = (durationMillis.longValue() + ((long) com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP)) / ((long) 1000);
                }
            }
            byte[] bytes = ("v4\n" + lowerCase + "\n" + lowerCase2 + "\n" + jLongValue).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return kotlin.collections.ArraysKt.joinToString$default(bArrDigest, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.LyricCache$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.LyricCache.Companion.key$lambda$2(((java.lang.Byte) obj).byteValue());
                }
            }, 30, (java.lang.Object) null) + ".lrc";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.CharSequence key$lambda$2(byte b) {
            java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
