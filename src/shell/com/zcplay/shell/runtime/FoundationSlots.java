package com.zcplay.shell.runtime;

import android.util.AtomicFile;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.shell.api.ModuleCategory;
import com.zcplay.shell.api.ModuleDescriptor;
import com.zcplay.shell.api.ModuleInstallResult;
import com.zcplay.shell.api.ModuleReloadMode;
import com.zcplay.shell.api.ModuleSlotStatus;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FoundationSlots.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 D2\u00020\u0001:\u0005@ABCDB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u001e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rJ\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\r¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001bJ\u0014\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ8\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u000f2\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020\rJ\u0014\u0010,\u001a\u00020\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010-\u001a\u00020)2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010.\u001a\u00020\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)J\u0006\u00101\u001a\u00020)J\f\u00102\u001a\b\u0012\u0004\u0012\u0002030\u000fJ\"\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002J\"\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0018\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\rH\u0002J\u0010\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010>\u001a\u00020<H\u0002J\u0010\u0010?\u001a\u00020\u00142\u0006\u0010;\u001a\u00020<H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/zcplay/shell/runtime/FoundationSlots;", "", "rootDir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "root", "staging", "Lcom/zcplay/shell/runtime/AtomicSlotStore;", "pointer", "Landroid/util/AtomicFile;", "attemptedSelection", "", "", "selected", "", "Lcom/zcplay/shell/runtime/FoundationSlots$Slot;", "remoteReceipts", "Lorg/json/JSONArray;", "acknowledgeReceipts", "", "delivered", "recordRemoteFailure", "attempt", NotificationCompat.CATEGORY_STATUS, "detail", "verifiedSeedVersion", "", "identity", "(Ljava/lang/String;)Ljava/lang/Integer;", "rememberVerifiedSeed", "coreVersionCode", "releaseSha256", "loaded", "selectForBoot", "install", "Lcom/zcplay/shell/api/ModuleInstallResult;", "packages", "Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;", "source", "bundle", "", "seed", "bundleSha256", "markHealthy", "recordCrash", "rejectFailedBoot", "rollback", "allowLegacy", "reset", "statuses", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "resolve", "selection", "resolveSlots", "slotDirectory", TtmlNode.ATTR_ID, "key", "prune", "state", "Lcom/zcplay/shell/runtime/FoundationSlots$State;", "failureState", "read", "write", "Slot", "VerifiedSeed", "Receipt", "State", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FoundationSlots {
    public static final String CORE = "zcplay-core";
    private Map<String, String> attemptedSelection;
    private final AtomicFile pointer;
    private final File root;
    private final AtomicSlotStore staging;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LinkedHashMap<String, ModuleCategory> MODULES = MapsKt.linkedMapOf(TuplesKt.to("zcplay-core", ModuleCategory.CORE), TuplesKt.to("zcplay-audio", ModuleCategory.AUDIO), TuplesKt.to("zcplay-video", ModuleCategory.VIDEO), TuplesKt.to("zcplay-vehicle", ModuleCategory.VEHICLE));
    private static final Regex SLOT_KEY = new Regex("[1-9][0-9]*_(?:[0-9a-f]{8}|[0-9a-f]{64})");
    private static final Regex RELEASE_SHA = new Regex("[0-9a-f]{64}");
    private static final Regex ATTEMPT = new Regex("[0-9a-f]{32}");
    private static final Set<String> FAILURE_STAGES = SetsKt.setOf((Object[]) new String[]{"download_failed", "failed", "rejected"});

    /* JADX INFO: compiled from: FoundationSlots.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006!"}, d2 = {"Lcom/zcplay/shell/runtime/FoundationSlots$Slot;", "", "key", "", "directory", "Ljava/io/File;", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "abi", "", "archiveSha256", "<init>", "(Ljava/lang/String;Ljava/io/File;Lcom/zcplay/shell/api/ModuleDescriptor;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getDirectory", "()Ljava/io/File;", "getDescriptor", "()Lcom/zcplay/shell/api/ModuleDescriptor;", "getAbi", "()I", "getArchiveSha256", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Slot {
        private final int abi;
        private final String archiveSha256;
        private final ModuleDescriptor descriptor;
        private final File directory;
        private final String key;

        public static /* synthetic */ Slot copy$default(Slot slot, String str, File file, ModuleDescriptor moduleDescriptor, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = slot.key;
            }
            if ((i2 & 2) != 0) {
                file = slot.directory;
            }
            if ((i2 & 4) != 0) {
                moduleDescriptor = slot.descriptor;
            }
            if ((i2 & 8) != 0) {
                i = slot.abi;
            }
            if ((i2 & 16) != 0) {
                str2 = slot.archiveSha256;
            }
            String str3 = str2;
            ModuleDescriptor moduleDescriptor2 = moduleDescriptor;
            return slot.copy(str, file, moduleDescriptor2, i, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getDirectory() {
            return this.directory;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAbi() {
            return this.abi;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getArchiveSha256() {
            return this.archiveSha256;
        }

        public final Slot copy(String key, File directory, ModuleDescriptor descriptor, int abi, String archiveSha256) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(directory, "directory");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(archiveSha256, "archiveSha256");
            return new Slot(key, directory, descriptor, abi, archiveSha256);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Slot)) {
                return false;
            }
            Slot slot = (Slot) other;
            return Intrinsics.areEqual(this.key, slot.key) && Intrinsics.areEqual(this.directory, slot.directory) && Intrinsics.areEqual(this.descriptor, slot.descriptor) && this.abi == slot.abi && Intrinsics.areEqual(this.archiveSha256, slot.archiveSha256);
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.directory.hashCode()) * 31) + this.descriptor.hashCode()) * 31) + Integer.hashCode(this.abi)) * 31) + this.archiveSha256.hashCode();
        }

        public String toString() {
            return "Slot(key=" + this.key + ", directory=" + this.directory + ", descriptor=" + this.descriptor + ", abi=" + this.abi + ", archiveSha256=" + this.archiveSha256 + ")";
        }

        public Slot(String key, File directory, ModuleDescriptor descriptor, int i, String archiveSha256) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(directory, "directory");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(archiveSha256, "archiveSha256");
            this.key = key;
            this.directory = directory;
            this.descriptor = descriptor;
            this.abi = i;
            this.archiveSha256 = archiveSha256;
        }

        public final int getAbi() {
            return this.abi;
        }

        public final String getArchiveSha256() {
            return this.archiveSha256;
        }

        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final File getDirectory() {
            return this.directory;
        }

        public final String getKey() {
            return this.key;
        }
    }

    public FoundationSlots(File rootDir) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        File file = new File(rootDir, "foundation");
        file.mkdirs();
        this.root = file;
        this.staging = new AtomicSlotStore(file);
        this.pointer = new AtomicFile(new File(file, "selection.json"));
        this.attemptedSelection = MapsKt.emptyMap();
    }

    /* JADX INFO: compiled from: FoundationSlots.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/zcplay/shell/runtime/FoundationSlots$VerifiedSeed;", "", "identity", "", "coreVersionCode", "", "<init>", "(Ljava/lang/String;I)V", "getIdentity", "()Ljava/lang/String;", "getCoreVersionCode", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class VerifiedSeed {
        private final int coreVersionCode;
        private final String identity;

        public static /* synthetic */ VerifiedSeed copy$default(VerifiedSeed verifiedSeed, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = verifiedSeed.identity;
            }
            if ((i2 & 2) != 0) {
                i = verifiedSeed.coreVersionCode;
            }
            return verifiedSeed.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentity() {
            return this.identity;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCoreVersionCode() {
            return this.coreVersionCode;
        }

        public final VerifiedSeed copy(String identity, int coreVersionCode) {
            Intrinsics.checkNotNullParameter(identity, "identity");
            return new VerifiedSeed(identity, coreVersionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedSeed)) {
                return false;
            }
            VerifiedSeed verifiedSeed = (VerifiedSeed) other;
            return Intrinsics.areEqual(this.identity, verifiedSeed.identity) && this.coreVersionCode == verifiedSeed.coreVersionCode;
        }

        public int hashCode() {
            return (this.identity.hashCode() * 31) + Integer.hashCode(this.coreVersionCode);
        }

        public String toString() {
            return "VerifiedSeed(identity=" + this.identity + ", coreVersionCode=" + this.coreVersionCode + ")";
        }

        public VerifiedSeed(String identity, int i) {
            Intrinsics.checkNotNullParameter(identity, "identity");
            this.identity = identity;
            this.coreVersionCode = i;
        }

        public final int getCoreVersionCode() {
            return this.coreVersionCode;
        }

        public final String getIdentity() {
            return this.identity;
        }
    }

    /* JADX INFO: compiled from: FoundationSlots.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/zcplay/shell/runtime/FoundationSlots$Receipt;", "", "attempt", "", NotificationCompat.CATEGORY_STATUS, "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttempt", "()Ljava/lang/String;", "getStatus", "getDetail", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Receipt {
        private final String attempt;
        private final String detail;
        private final String status;

        public static /* synthetic */ Receipt copy$default(Receipt receipt, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = receipt.attempt;
            }
            if ((i & 2) != 0) {
                str2 = receipt.status;
            }
            if ((i & 4) != 0) {
                str3 = receipt.detail;
            }
            return receipt.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAttempt() {
            return this.attempt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Receipt copy(String attempt, String status, String detail) {
            Intrinsics.checkNotNullParameter(attempt, "attempt");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Receipt(attempt, status, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Receipt)) {
                return false;
            }
            Receipt receipt = (Receipt) other;
            return Intrinsics.areEqual(this.attempt, receipt.attempt) && Intrinsics.areEqual(this.status, receipt.status) && Intrinsics.areEqual(this.detail, receipt.detail);
        }

        public int hashCode() {
            return (((this.attempt.hashCode() * 31) + this.status.hashCode()) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Receipt(attempt=" + this.attempt + ", status=" + this.status + ", detail=" + this.detail + ")";
        }

        public Receipt(String attempt, String status, String detail) {
            Intrinsics.checkNotNullParameter(attempt, "attempt");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.attempt = attempt;
            this.status = status;
            this.detail = detail;
        }

        public /* synthetic */ Receipt(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? "" : str3);
        }

        public final String getAttempt() {
            return this.attempt;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getStatus() {
            return this.status;
        }

        public final JSONObject json() {
            return new JSONObject().put("attempt", this.attempt).put(NotificationCompat.CATEGORY_STATUS, this.status).put("detail", this.detail);
        }
    }

    /* JADX INFO: compiled from: FoundationSlots.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b'\b\u0082\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0004HÆ\u0003J\t\u0010.\u001a\u00020\u0004HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\rHÆ\u0003J\t\u00102\u001a\u00020\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00104\u001a\u00020\u0004HÆ\u0003J\t\u00105\u001a\u00020\u0004HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J§\u0001\u00107\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0001J\u0013\u00108\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000bHÖ\u0001J\t\u0010;\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006<"}, d2 = {"Lcom/zcplay/shell/runtime/FoundationSlots$State;", "", "active", "", "", "previous", "activeReleaseSha256", "previousReleaseSha256", "confirmed", "", "crashes", "", "rejected", "", "source", "verifiedSeed", "Lcom/zcplay/shell/runtime/FoundationSlots$VerifiedSeed;", "pendingAttempt", "activeAttempt", "receipts", "", "Lcom/zcplay/shell/runtime/FoundationSlots$Receipt;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ZILjava/util/Set;Ljava/lang/String;Lcom/zcplay/shell/runtime/FoundationSlots$VerifiedSeed;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getActive", "()Ljava/util/Map;", "getPrevious", "getActiveReleaseSha256", "()Ljava/lang/String;", "getPreviousReleaseSha256", "getConfirmed", "()Z", "getCrashes", "()I", "getRejected", "()Ljava/util/Set;", "getSource", "getVerifiedSeed", "()Lcom/zcplay/shell/runtime/FoundationSlots$VerifiedSeed;", "getPendingAttempt", "getActiveAttempt", "getReceipts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class State {
        private final Map<String, String> active;
        private final String activeAttempt;
        private final String activeReleaseSha256;
        private final boolean confirmed;
        private final int crashes;
        private final String pendingAttempt;
        private final Map<String, String> previous;
        private final String previousReleaseSha256;
        private final List<Receipt> receipts;
        private final Set<String> rejected;
        private final String source;
        private final VerifiedSeed verifiedSeed;

        public State() {
            this(null, null, null, null, false, 0, null, null, null, null, null, null, 4095, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, Map map, Map map2, String str, String str2, boolean z, int i, Set set, String str3, VerifiedSeed verifiedSeed, String str4, String str5, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = state.active;
            }
            if ((i2 & 2) != 0) {
                map2 = state.previous;
            }
            if ((i2 & 4) != 0) {
                str = state.activeReleaseSha256;
            }
            if ((i2 & 8) != 0) {
                str2 = state.previousReleaseSha256;
            }
            if ((i2 & 16) != 0) {
                z = state.confirmed;
            }
            if ((i2 & 32) != 0) {
                i = state.crashes;
            }
            if ((i2 & 64) != 0) {
                set = state.rejected;
            }
            if ((i2 & 128) != 0) {
                str3 = state.source;
            }
            if ((i2 & 256) != 0) {
                verifiedSeed = state.verifiedSeed;
            }
            if ((i2 & 512) != 0) {
                str4 = state.pendingAttempt;
            }
            if ((i2 & 1024) != 0) {
                str5 = state.activeAttempt;
            }
            if ((i2 & 2048) != 0) {
                list = state.receipts;
            }
            String str6 = str5;
            List list2 = list;
            VerifiedSeed verifiedSeed2 = verifiedSeed;
            String str7 = str4;
            Set set2 = set;
            String str8 = str3;
            boolean z2 = z;
            int i3 = i;
            return state.copy(map, map2, str, str2, z2, i3, set2, str8, verifiedSeed2, str7, str6, list2);
        }

        public final Map<String, String> component1() {
            return this.active;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getPendingAttempt() {
            return this.pendingAttempt;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getActiveAttempt() {
            return this.activeAttempt;
        }

        public final List<Receipt> component12() {
            return this.receipts;
        }

        public final Map<String, String> component2() {
            return this.previous;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getActiveReleaseSha256() {
            return this.activeReleaseSha256;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPreviousReleaseSha256() {
            return this.previousReleaseSha256;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getConfirmed() {
            return this.confirmed;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getCrashes() {
            return this.crashes;
        }

        public final Set<String> component7() {
            return this.rejected;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final VerifiedSeed getVerifiedSeed() {
            return this.verifiedSeed;
        }

        public final State copy(Map<String, String> active, Map<String, String> previous, String activeReleaseSha256, String previousReleaseSha256, boolean confirmed, int crashes, Set<String> rejected, String source, VerifiedSeed verifiedSeed, String pendingAttempt, String activeAttempt, List<Receipt> receipts) {
            Intrinsics.checkNotNullParameter(active, "active");
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(activeReleaseSha256, "activeReleaseSha256");
            Intrinsics.checkNotNullParameter(previousReleaseSha256, "previousReleaseSha256");
            Intrinsics.checkNotNullParameter(rejected, "rejected");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(pendingAttempt, "pendingAttempt");
            Intrinsics.checkNotNullParameter(activeAttempt, "activeAttempt");
            Intrinsics.checkNotNullParameter(receipts, "receipts");
            return new State(active, previous, activeReleaseSha256, previousReleaseSha256, confirmed, crashes, rejected, source, verifiedSeed, pendingAttempt, activeAttempt, receipts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.active, state.active) && Intrinsics.areEqual(this.previous, state.previous) && Intrinsics.areEqual(this.activeReleaseSha256, state.activeReleaseSha256) && Intrinsics.areEqual(this.previousReleaseSha256, state.previousReleaseSha256) && this.confirmed == state.confirmed && this.crashes == state.crashes && Intrinsics.areEqual(this.rejected, state.rejected) && Intrinsics.areEqual(this.source, state.source) && Intrinsics.areEqual(this.verifiedSeed, state.verifiedSeed) && Intrinsics.areEqual(this.pendingAttempt, state.pendingAttempt) && Intrinsics.areEqual(this.activeAttempt, state.activeAttempt) && Intrinsics.areEqual(this.receipts, state.receipts);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.active.hashCode() * 31) + this.previous.hashCode()) * 31) + this.activeReleaseSha256.hashCode()) * 31) + this.previousReleaseSha256.hashCode()) * 31) + Boolean.hashCode(this.confirmed)) * 31) + Integer.hashCode(this.crashes)) * 31) + this.rejected.hashCode()) * 31) + this.source.hashCode()) * 31;
            VerifiedSeed verifiedSeed = this.verifiedSeed;
            return ((((((iHashCode + (verifiedSeed == null ? 0 : verifiedSeed.hashCode())) * 31) + this.pendingAttempt.hashCode()) * 31) + this.activeAttempt.hashCode()) * 31) + this.receipts.hashCode();
        }

        public String toString() {
            return "State(active=" + this.active + ", previous=" + this.previous + ", activeReleaseSha256=" + this.activeReleaseSha256 + ", previousReleaseSha256=" + this.previousReleaseSha256 + ", confirmed=" + this.confirmed + ", crashes=" + this.crashes + ", rejected=" + this.rejected + ", source=" + this.source + ", verifiedSeed=" + this.verifiedSeed + ", pendingAttempt=" + this.pendingAttempt + ", activeAttempt=" + this.activeAttempt + ", receipts=" + this.receipts + ")";
        }

        public State(Map<String, String> active, Map<String, String> previous, String activeReleaseSha256, String previousReleaseSha256, boolean z, int i, Set<String> rejected, String source, VerifiedSeed verifiedSeed, String pendingAttempt, String activeAttempt, List<Receipt> receipts) {
            Intrinsics.checkNotNullParameter(active, "active");
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(activeReleaseSha256, "activeReleaseSha256");
            Intrinsics.checkNotNullParameter(previousReleaseSha256, "previousReleaseSha256");
            Intrinsics.checkNotNullParameter(rejected, "rejected");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(pendingAttempt, "pendingAttempt");
            Intrinsics.checkNotNullParameter(activeAttempt, "activeAttempt");
            Intrinsics.checkNotNullParameter(receipts, "receipts");
            this.active = active;
            this.previous = previous;
            this.activeReleaseSha256 = activeReleaseSha256;
            this.previousReleaseSha256 = previousReleaseSha256;
            this.confirmed = z;
            this.crashes = i;
            this.rejected = rejected;
            this.source = source;
            this.verifiedSeed = verifiedSeed;
            this.pendingAttempt = pendingAttempt;
            this.activeAttempt = activeAttempt;
            this.receipts = receipts;
        }

        public /* synthetic */ State(Map map, Map map2, String str, String str2, boolean z, int i, Set set, String str3, VerifiedSeed verifiedSeed, String str4, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? MapsKt.emptyMap() : map, (i2 & 2) != 0 ? MapsKt.emptyMap() : map2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? SetsKt.emptySet() : set, (i2 & 128) != 0 ? "" : str3, (i2 & 256) != 0 ? null : verifiedSeed, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? "" : str5, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final Map<String, String> getActive() {
            return this.active;
        }

        public final Map<String, String> getPrevious() {
            return this.previous;
        }

        public final String getActiveReleaseSha256() {
            return this.activeReleaseSha256;
        }

        public final String getPreviousReleaseSha256() {
            return this.previousReleaseSha256;
        }

        public final boolean getConfirmed() {
            return this.confirmed;
        }

        public final int getCrashes() {
            return this.crashes;
        }

        public final Set<String> getRejected() {
            return this.rejected;
        }

        public final String getSource() {
            return this.source;
        }

        public final VerifiedSeed getVerifiedSeed() {
            return this.verifiedSeed;
        }

        public final String getPendingAttempt() {
            return this.pendingAttempt;
        }

        public final String getActiveAttempt() {
            return this.activeAttempt;
        }

        public final List<Receipt> getReceipts() {
            return this.receipts;
        }
    }

    public final synchronized List<Slot> selected() {
        return resolve(read().getActive());
    }

    public final synchronized JSONArray remoteReceipts() {
        ArrayList arrayList;
        List<Receipt> receipts = read().getReceipts();
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(receipts, 10));
        Iterator<T> it = receipts.iterator();
        while (it.hasNext()) {
            arrayList.add(((Receipt) it.next()).json());
        }
        return new JSONArray((Collection) arrayList);
    }

    public final synchronized void acknowledgeReceipts(JSONArray delivered) {
        Intrinsics.checkNotNullParameter(delivered, "delivered");
        IntRange intRangeUntil = RangesKt.until(0, delivered.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Receipt receiptFpScanReceipt = INSTANCE.fpScanReceipt(delivered.optJSONObject(((IntIterator) it).nextInt()));
            if (receiptFpScanReceipt != null) {
                arrayList.add(receiptFpScanReceipt);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        State state = read();
        List<Receipt> receipts = state.getReceipts();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : receipts) {
            if (!set.contains((Receipt) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (!Intrinsics.areEqual(arrayList3, state.getReceipts())) {
            write(State.copy$default(state, null, null, null, null, false, 0, null, null, null, null, null, arrayList3, 2047, null));
        }
    }

    public final synchronized void recordRemoteFailure(String attempt, String status, String detail) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (ATTEMPT.matches(attempt) && FAILURE_STAGES.contains(status)) {
            write(INSTANCE.fpOpWithReceipt(read(), attempt, status, StringsKt.take(detail, 180)));
        }
    }

    public final synchronized Integer verifiedSeedVersion(String identity) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        State state = read();
        VerifiedSeed verifiedSeed = state.getVerifiedSeed();
        if (verifiedSeed == null) {
            return null;
        }
        if (Intrinsics.areEqual(verifiedSeed.getIdentity(), identity) && Intrinsics.areEqual(state.getActive().keySet(), MODULES.keySet())) {
            for (Map.Entry<String, String> entry : state.getActive().entrySet()) {
                File fileFpSlotFolder = fpSlotFolder(entry.getKey(), entry.getValue());
                if (!new File(fileFpSlotFolder, ZkModPackageParser.MANIFEST_ENTRY).isFile() || !new File(fileFpSlotFolder, "archive.sha256").isFile() || !new File(fileFpSlotFolder, "classes.dex").isFile()) {
                    return null;
                }
            }
            return Integer.valueOf(verifiedSeed.getCoreVersionCode());
        }
        return null;
    }

    public final synchronized void rememberVerifiedSeed(String identity, int coreVersionCode) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        State state = read();
        VerifiedSeed verifiedSeed = new VerifiedSeed(identity, coreVersionCode);
        if (coreVersionCode > 0 && Intrinsics.areEqual(state.getActive().keySet(), MODULES.keySet()) && !Intrinsics.areEqual(state.getVerifiedSeed(), verifiedSeed)) {
            write(State.copy$default(state, null, null, null, null, false, 0, null, null, verifiedSeed, null, null, null, 3839, null));
        }
    }

    public final synchronized String releaseSha256(List<Slot> loaded) {
        String activeReleaseSha256;
        Intrinsics.checkNotNullParameter(loaded, "loaded");
        State state = read();
        activeReleaseSha256 = state.getActiveReleaseSha256();
        if (loaded.isEmpty() || !Intrinsics.areEqual(state.getActive(), INSTANCE.keys(loaded))) {
            activeReleaseSha256 = null;
        }
        if (activeReleaseSha256 == null) {
            activeReleaseSha256 = "";
        }
        return activeReleaseSha256;
    }

    public final synchronized List<Slot> selectForBoot() {
        State stateFpFailurePhase = read();
        if (stateFpFailurePhase.getActive().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (!stateFpFailurePhase.getConfirmed() && !Intrinsics.areEqual(stateFpFailurePhase.getActive(), this.attemptedSelection) && stateFpFailurePhase.getCrashes() >= 2) {
            stateFpFailurePhase = fpFailurePhase(stateFpFailurePhase);
            write(stateFpFailurePhase);
        }
        State state = stateFpFailurePhase;
        List<Slot> listResolve = resolve(state.getActive());
        if (!listResolve.isEmpty()) {
            if (!state.getConfirmed() && !Intrinsics.areEqual(state.getActive(), this.attemptedSelection)) {
                write(State.copy$default(state, null, null, null, null, false, state.getCrashes() + 1, null, null, null, null, null, null, 4063, null));
                this.attemptedSelection = state.getActive();
            }
            return listResolve;
        }
        if (state.getActive().isEmpty()) {
            return listResolve;
        }
        State stateFpFailurePhase2 = fpFailurePhase(state);
        write(stateFpFailurePhase2);
        return resolve(stateFpFailurePhase2.getActive());
    }

    public static /* synthetic */ ModuleInstallResult install$default(FoundationSlots foundationSlots, List list, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        if ((i & 16) != 0) {
            str2 = "";
        }
        return foundationSlots.install(list, str, z, z3, str2);
    }

    public final synchronized ModuleInstallResult install(List<ZkModPackageParser.VerifiedPackage> packages, String source, boolean bundle, boolean seed, String bundleSha256) {
        State state;
        Map map;
        State stateCopy$default;
        State state2;
        State stateWithReceipt$default;
        String source2 = source;
        synchronized (this) {
            Intrinsics.checkNotNullParameter(packages, "packages");
            Intrinsics.checkNotNullParameter(source2, "source");
            Intrinsics.checkNotNullParameter(bundleSha256, "bundleSha256");
            List<ZkModPackageParser.VerifiedPackage> list = packages;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((ZkModPackageParser.VerifiedPackage) obj).getDescriptor().getId(), obj);
            }
            String activeReleaseSha256 = null;
            if (!bundle && packages.size() != 1) {
                return new ModuleInstallResult.Rejected("expected-one-foundation-module", null, 2, null);
            }
            if (!linkedHashMap.isEmpty() && linkedHashMap.size() == packages.size() && (!bundle || Intrinsics.areEqual(linkedHashMap.keySet(), MODULES.keySet()))) {
                State state3 = read();
                String strRemovePrefix = StringsKt.removePrefix(source2, (CharSequence) "ota:");
                if (!StringsKt.startsWith$default(source2, "ota:", false, 2, (Object) null) || !ATTEMPT.matches(strRemovePrefix)) {
                    strRemovePrefix = null;
                }
                if (strRemovePrefix == null) {
                    strRemovePrefix = "";
                }
                String str = strRemovePrefix;
                List<Slot> listResolve = resolve(state3.getActive());
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listResolve, 10)), 16));
                for (Object obj2 : listResolve) {
                    linkedHashMap2.put(((Slot) obj2).getDescriptor().getId(), obj2);
                }
                Map mapEmptyMap = bundle ? MapsKt.emptyMap() : linkedHashMap2;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(mapEmptyMap.size()));
                for (Object obj3 : mapEmptyMap.entrySet()) {
                    linkedHashMap3.put(((Map.Entry) obj3).getKey(), ((Slot) ((Map.Entry) obj3).getValue()).getDescriptor());
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Object obj4 : linkedHashMap.entrySet()) {
                    linkedHashMap4.put(((Map.Entry) obj4).getKey(), ((ZkModPackageParser.VerifiedPackage) ((Map.Entry) obj4).getValue()).getDescriptor());
                }
                Map<String, ModuleDescriptor> mapPlus = MapsKt.plus(linkedHashMap3, linkedHashMap4);
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt.mapCapacity(mapEmptyMap.size()));
                for (Object obj5 : mapEmptyMap.entrySet()) {
                    linkedHashMap5.put(((Map.Entry) obj5).getKey(), Integer.valueOf(((Slot) ((Map.Entry) obj5).getValue()).getAbi()));
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Object obj6 : linkedHashMap.entrySet()) {
                    linkedHashMap6.put(((Map.Entry) obj6).getKey(), Integer.valueOf(INSTANCE.readAbi(((ZkModPackageParser.VerifiedPackage) ((Map.Entry) obj6).getValue()).getManifestRawBytes())));
                }
                String strCompatibilityProblem = INSTANCE.compatibilityProblem(mapPlus, MapsKt.plus(linkedHashMap5, linkedHashMap6));
                if (strCompatibilityProblem != null) {
                    return new ModuleInstallResult.Rejected(strCompatibilityProblem, null, 2, null);
                }
                ModuleDescriptor descriptor = bundle ? (ModuleDescriptor) MapsKt.getValue(mapPlus, "zcplay-core") : ((ZkModPackageParser.VerifiedPackage) CollectionsKt.single((List) packages)).getDescriptor();
                if (!linkedHashMap.isEmpty()) {
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        String str2 = (String) entry.getKey();
                        ZkModPackageParser.VerifiedPackage verifiedPackage = (ZkModPackageParser.VerifiedPackage) entry.getValue();
                        Slot slot = (Slot) linkedHashMap2.get(str2);
                        if (!Intrinsics.areEqual(slot != null ? slot.getArchiveSha256() : null, verifiedPackage.getPackageSha256())) {
                            if (seed && !linkedHashMap2.isEmpty()) {
                                if (!linkedHashMap.isEmpty()) {
                                    Iterator it = linkedHashMap.entrySet().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Map.Entry entry2 = (Map.Entry) it.next();
                                            if (((ZkModPackageParser.VerifiedPackage) entry2.getValue()).getDescriptor().getVersionCode() > ((Slot) MapsKt.getValue(linkedHashMap2, (String) entry2.getKey())).getDescriptor().getVersionCode()) {
                                            }
                                        }
                                    }
                                }
                                return new ModuleInstallResult.Rejected("bundled-foundation-is-not-newer", null, 2, null);
                            }
                            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                                String str3 = (String) entry3.getKey();
                                ZkModPackageParser.VerifiedPackage verifiedPackage2 = (ZkModPackageParser.VerifiedPackage) entry3.getValue();
                                Slot slot2 = (Slot) linkedHashMap2.get(str3);
                                if (slot2 != null && verifiedPackage2.getDescriptor().getVersionCode() < slot2.getDescriptor().getVersionCode()) {
                                    return new ModuleInstallResult.Rejected("foundation-downgrade-use-rollback", str3);
                                }
                            }
                            LinkedHashMap linkedHashMap7 = new LinkedHashMap(MapsKt.mapCapacity(mapEmptyMap.size()));
                            for (Object obj7 : mapEmptyMap.entrySet()) {
                                linkedHashMap7.put(((Map.Entry) obj7).getKey(), ((Slot) ((Map.Entry) obj7).getValue()).getKey());
                            }
                            Map mutableMap = MapsKt.toMutableMap(linkedHashMap7);
                            for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                                mutableMap.put((String) entry4.getKey(), this.staging.stageFoundationPackage$shell_runtime((ZkModPackageParser.VerifiedPackage) entry4.getValue()).component1());
                            }
                            if (seed && Intrinsics.areEqual(mutableMap, state3.getPrevious())) {
                                return new ModuleInstallResult.Rejected("bundled-foundation-rolled-back", null, 2, null);
                            }
                            Set<String> rejected = state3.getRejected();
                            Companion companion = INSTANCE;
                            if (rejected.contains(companion.fingerprint(mutableMap))) {
                                return new ModuleInstallResult.Rejected("foundation-version-blacklisted", null, 2, null);
                            }
                            if (!Intrinsics.areEqual(mutableMap, state3.getActive())) {
                                State stateWithReceipt$default2 = Companion.withReceipt$default(companion, companion.fpOpSupersede(state3, str), str, "staged", null, 4, null);
                                Map<String, String> active = state3.getConfirmed() ? state3.getActive() : state3.getPrevious();
                                if (bundle) {
                                    activeReleaseSha256 = RELEASE_SHA.matches(bundleSha256) ? bundleSha256 : null;
                                    if (activeReleaseSha256 == null) {
                                        activeReleaseSha256 = "";
                                    }
                                } else {
                                    activeReleaseSha256 = linkedHashMap.containsKey("zcplay-core") ? "" : state3.getActiveReleaseSha256();
                                }
                                write(new State(mutableMap, active, activeReleaseSha256, state3.getConfirmed() ? state3.getActiveReleaseSha256() : state3.getPreviousReleaseSha256(), false, 0, state3.getRejected(), source2, state3.getVerifiedSeed(), str, str, stateWithReceipt$default2.getReceipts(), 32, null));
                                this.attemptedSelection = MapsKt.emptyMap();
                            }
                            return new ModuleInstallResult.Installed(descriptor, (String) MapsKt.getValue(mutableMap, descriptor.getId()), ModuleReloadMode.RESTART_PROCESS, false);
                        }
                        source2 = source;
                    }
                }
                if (bundle && RELEASE_SHA.matches(bundleSha256)) {
                    activeReleaseSha256 = bundleSha256;
                }
                if (activeReleaseSha256 == null || Intrinsics.areEqual(state3.getActiveReleaseSha256(), activeReleaseSha256) || (seed && state3.getActiveReleaseSha256().length() != 0)) {
                    state = state3;
                    map = linkedHashMap2;
                    stateCopy$default = state;
                } else {
                    map = linkedHashMap2;
                    stateCopy$default = State.copy$default(state3, null, null, activeReleaseSha256, null, false, 0, null, null, null, null, null, null, 4091, null);
                    state = state3;
                }
                if (str.length() > 0) {
                    if (stateCopy$default.getConfirmed()) {
                        stateWithReceipt$default = Companion.withReceipt$default(INSTANCE, stateCopy$default, str, "already_installed", null, 4, null);
                        state2 = state;
                    } else {
                        Companion companion2 = INSTANCE;
                        state2 = state;
                        stateWithReceipt$default = Companion.withReceipt$default(companion2, State.copy$default(companion2.fpOpSupersede(stateCopy$default, str), null, null, null, null, false, 0, null, null, null, str, str, null, 2559, null), str, "staged", null, 4, null);
                    }
                    stateCopy$default = stateWithReceipt$default;
                } else {
                    map = map;
                    state2 = state;
                }
                if (!Intrinsics.areEqual(stateCopy$default, state2)) {
                    write(stateCopy$default);
                }
                return new ModuleInstallResult.Installed(descriptor, ((Slot) MapsKt.getValue(map, descriptor.getId())).getKey(), ModuleReloadMode.RESTART_PROCESS, false);
            }
            return new ModuleInstallResult.Rejected("foundation-bundle-requires-four-unique-modules", null, 2, null);
        }
    }

    public final synchronized void markHealthy(List<Slot> loaded) {
        Intrinsics.checkNotNullParameter(loaded, "loaded");
        State state = read();
        if (!loaded.isEmpty()) {
            Map<String, String> active = state.getActive();
            Companion companion = INSTANCE;
            if (Intrinsics.areEqual(active, companion.keys(loaded)) && !state.getConfirmed()) {
                write(State.copy$default(Companion.withReceipt$default(companion, state, state.getPendingAttempt(), "boot_confirmed", null, 4, null), null, null, null, null, true, 0, null, null, null, "", null, null, 3535, null));
                fpOpPrune(state);
            }
        }
    }

    public final synchronized boolean recordCrash(List<Slot> loaded) {
        Intrinsics.checkNotNullParameter(loaded, "loaded");
        State state = read();
        if (!loaded.isEmpty() && Intrinsics.areEqual(state.getActive(), INSTANCE.keys(loaded)) && !state.getConfirmed()) {
            boolean z = state.getCrashes() >= 2;
            if (z) {
                write(fpFailurePhase(state));
            }
            return z;
        }
        return false;
    }

    public final synchronized void rejectFailedBoot(List<Slot> loaded) {
        Intrinsics.checkNotNullParameter(loaded, "loaded");
        State state = read();
        if (!loaded.isEmpty() && Intrinsics.areEqual(state.getActive(), INSTANCE.keys(loaded))) {
            write(fpFailurePhase(state));
        }
    }

    public final synchronized boolean rollback(boolean allowLegacy) {
        State state = read();
        if (state.getActive().isEmpty()) {
            return false;
        }
        List<Slot> listResolve = resolve(state.getPrevious());
        if (listResolve.isEmpty() && !allowLegacy) {
            return false;
        }
        Companion companion = INSTANCE;
        String activeAttempt = state.getActiveAttempt();
        if (activeAttempt.length() == 0) {
            activeAttempt = state.getPendingAttempt();
        }
        State stateFpOpWithReceipt = companion.fpOpWithReceipt(state, activeAttempt, "rolled_back", "manual");
        Map mapKeys = companion.keys(listResolve);
        Map<String, String> active = state.getActive();
        if (!state.getConfirmed()) {
            active = null;
        }
        if (active == null) {
            active = MapsKt.emptyMap();
        }
        Map<String, String> map = active;
        String previousReleaseSha256 = state.getPreviousReleaseSha256();
        if (listResolve.isEmpty()) {
            previousReleaseSha256 = null;
        }
        if (previousReleaseSha256 == null) {
            previousReleaseSha256 = "";
        }
        String str = previousReleaseSha256;
        String activeReleaseSha256 = state.getConfirmed() ? state.getActiveReleaseSha256() : null;
        if (activeReleaseSha256 == null) {
            activeReleaseSha256 = "";
        }
        write(State.copy$default(stateFpOpWithReceipt, mapKeys, map, str, activeReleaseSha256, true, 0, state.getConfirmed() ? state.getRejected() : companion.fpTakeFinalBounded(SetsKt.plus(state.getRejected(), companion.fingerprint(state.getActive()))), null, null, "", "", null, 2432, null));
        this.attemptedSelection = MapsKt.emptyMap();
        return true;
    }

    public final synchronized boolean reset() {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            FoundationSlots foundationSlots = this;
            objM511constructorimpl = Result.m511constructorimpl(read());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        State state = new State(null, null, null, null, false, 0, null, null, null, null, null, null, 4095, null);
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = state;
        }
        State state2 = (State) objM511constructorimpl;
        List<Receipt> receipts = INSTANCE.fpOpWithReceipt(state2, state2.getPendingAttempt(), "superseded", "reset").getReceipts();
        if (receipts.isEmpty()) {
            this.pointer.delete();
        } else {
            write(new State(null, null, null, null, false, 0, null, null, null, null, null, receipts, 2047, null));
        }
        this.attemptedSelection = MapsKt.emptyMap();
        return true;
    }

    public final synchronized List<ModuleSlotStatus> statuses() {
        ArrayList arrayList;
        ModuleDescriptor descriptor;
        State state = read();
        List<Slot> listResolve = resolve(state.getPrevious());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listResolve, 10)), 16));
        for (Object obj : listResolve) {
            linkedHashMap.put(((Slot) obj).getDescriptor().getId(), obj);
        }
        List<Slot> listResolve2 = resolve(state.getActive());
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listResolve2, 10));
        for (Slot slot : listResolve2) {
            ModuleDescriptor descriptor2 = slot.getDescriptor();
            String id = descriptor2.getId();
            ModuleCategory category = descriptor2.getCategory();
            String version = descriptor2.getVersion();
            int versionCode = descriptor2.getVersionCode();
            String key = slot.getKey();
            Slot slot2 = (Slot) linkedHashMap.get(descriptor2.getId());
            String version2 = (slot2 == null || (descriptor = slot2.getDescriptor()) == null) ? null : descriptor.getVersion();
            Slot slot3 = (Slot) linkedHashMap.get(descriptor2.getId());
            arrayList.add(new ModuleSlotStatus(id, category, version, versionCode, key, version2, slot3 != null ? slot3.getKey() : null, !state.getConfirmed() ? slot.getKey() : null, state.getConfirmed(), state.getCrashes(), SetsKt.emptySet(), state.getSource(), descriptor2.getReloadMode(), false, 0L));
        }
        return arrayList;
    }

    private final List<Slot> resolve(Map<String, String> selection) {
        try {
            return fpLocateSlots(selection);
        } catch (IOException unused) {
            return CollectionsKt.emptyList();
        }
    }

    private final List<Slot> fpLocateSlots(Map<String, String> map) {
        byte[] bytes;
        Set<String> setKeySet = map.keySet();
        LinkedHashMap<String, ModuleCategory> linkedHashMap = MODULES;
        if (!Intrinsics.areEqual(setKeySet, linkedHashMap.keySet())) {
            return CollectionsKt.emptyList();
        }
        Set<String> setKeySet2 = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Set<String> set = setKeySet2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            String str2 = (String) MapsKt.getValue(map, str);
            if (!SLOT_KEY.matches(str2)) {
                return CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNull(str);
            File fileFpSlotFolder = fpSlotFolder(str, str2);
            File file = new File(fileFpSlotFolder, ZkModPackageParser.MANIFEST_ENTRY);
            if (!file.isFile()) {
                file = null;
            }
            if (file == null || (bytes = FilesKt.readBytes(file)) == null) {
                return CollectionsKt.emptyList();
            }
            ModuleDescriptor manifest = ZkModPackageParser.INSTANCE.parseManifest(bytes);
            if (manifest != null && Intrinsics.areEqual(manifest.getId(), str)) {
                File file2 = new File(fileFpSlotFolder, "archive.sha256");
                if (!file2.isFile()) {
                    file2 = null;
                }
                String text = file2 != null ? FilesKt.readText(file2, Charsets.UTF_8) : null;
                if (text == null) {
                    text = "";
                }
                String str3 = text;
                if (!RELEASE_SHA.matches(str3) || !StringsKt.startsWith$default(str3, StringsKt.substringAfter$default(str2, '_', (String) null, 2, (Object) null), false, 2, (Object) null)) {
                    return CollectionsKt.emptyList();
                }
                arrayList.add(new Slot(str2, fileFpSlotFolder, manifest, INSTANCE.readAbi(bytes), str3));
            }
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = arrayList;
        Companion companion = INSTANCE;
        ArrayList<Slot> arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (Slot slot : arrayList3) {
            Pair pair = TuplesKt.to(slot.getDescriptor().getId(), slot.getDescriptor());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (Slot slot2 : arrayList3) {
            Pair pair2 = TuplesKt.to(slot2.getDescriptor().getId(), Integer.valueOf(slot2.getAbi()));
            linkedHashMap3.put(pair2.getFirst(), pair2.getSecond());
        }
        return companion.compatibilityProblem(linkedHashMap2, linkedHashMap3) == null ? arrayList2 : CollectionsKt.emptyList();
    }

    private final File fpSlotFolder(String str, String str2) {
        return new File(this.root, "store/" + str + "/" + str2);
    }

    private final void fpOpPrune(State state) {
        for (String str : MODULES.keySet()) {
            Set ofNotNull = SetsKt.setOfNotNull((Object[]) new String[]{state.getActive().get(str), state.getPrevious().get(str)});
            File[] fileArrListFiles = new File(this.root, "store/" + str).listFiles();
            if (fileArrListFiles != null) {
                ArrayList<File> arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    Regex regex = SLOT_KEY;
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (regex.matches(name) && !ofNotNull.contains(file.getName())) {
                        arrayList.add(file);
                    }
                }
                for (File file2 : arrayList) {
                    Intrinsics.checkNotNull(file2);
                    FilesKt.deleteRecursively(file2);
                }
            }
        }
    }

    private final State fpFailurePhase(State state) {
        Companion companion = INSTANCE;
        String activeAttempt = state.getActiveAttempt();
        if (activeAttempt.length() == 0) {
            activeAttempt = state.getPendingAttempt();
        }
        return State.copy$default(companion.fpOpWithReceipt(state, activeAttempt, "rolled_back", "startup"), state.getPrevious(), MapsKt.emptyMap(), state.getPreviousReleaseSha256(), "", true, 0, companion.fpTakeFinalBounded(SetsKt.plus(state.getRejected(), companion.fingerprint(state.getActive()))), null, null, "", "", null, 2432, null);
    }

    private final State read() throws IOException {
        VerifiedSeed verifiedSeed;
        try {
            byte[] fully = this.pointer.readFully();
            Intrinsics.checkNotNull(fully);
            JSONObject jSONObject = new JSONObject(new String(fully, Charsets.UTF_8));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rejected");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verifiedSeed");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("identity");
                int iOptInt = jSONObjectOptJSONObject.optInt("coreVersionCode");
                Regex regex = RELEASE_SHA;
                Intrinsics.checkNotNull(strOptString);
                verifiedSeed = (!regex.matches(strOptString) || iOptInt <= 0) ? null : new VerifiedSeed(strOptString, iOptInt);
            } else {
                verifiedSeed = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("receipts");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            Companion companion = INSTANCE;
            Map mapFpScanSelection = companion.fpScanSelection(jSONObject.optJSONObject("active"));
            Map mapFpScanSelection2 = companion.fpScanSelection(jSONObject.optJSONObject("previous"));
            String strOptString2 = jSONObject.optString("activeReleaseSha256");
            Regex regex2 = RELEASE_SHA;
            Intrinsics.checkNotNull(strOptString2);
            if (!regex2.matches(strOptString2)) {
                strOptString2 = null;
            }
            String str = strOptString2 == null ? "" : strOptString2;
            String strOptString3 = jSONObject.optString("previousReleaseSha256");
            Intrinsics.checkNotNull(strOptString3);
            if (!regex2.matches(strOptString3)) {
                strOptString3 = null;
            }
            String str2 = strOptString3 == null ? "" : strOptString3;
            boolean zOptBoolean = jSONObject.optBoolean("confirmed", true);
            int iOptInt2 = jSONObject.optInt("crashes");
            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(jSONArrayOptJSONArray.getString(((IntIterator) it).nextInt()));
            }
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            String strOptString4 = jSONObject.optString("source");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = jSONObject.optString("pendingAttempt");
            Regex regex3 = ATTEMPT;
            Intrinsics.checkNotNull(strOptString5);
            if (!regex3.matches(strOptString5)) {
                strOptString5 = null;
            }
            String str3 = strOptString5 == null ? "" : strOptString5;
            String strOptString6 = jSONObject.optString("activeAttempt");
            Intrinsics.checkNotNull(strOptString6);
            String str4 = regex3.matches(strOptString6) ? strOptString6 : null;
            String str5 = str4 == null ? "" : str4;
            IntRange intRangeUntil2 = RangesKt.until(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it2 = intRangeUntil2.iterator();
            while (it2.hasNext()) {
                Receipt receiptFpScanReceipt = INSTANCE.fpScanReceipt(jSONArrayOptJSONArray2.optJSONObject(((IntIterator) it2).nextInt()));
                if (receiptFpScanReceipt != null) {
                    arrayList.add(receiptFpScanReceipt);
                }
            }
            return new State(mapFpScanSelection, mapFpScanSelection2, str, str2, zOptBoolean, iOptInt2, linkedHashSet2, strOptString4, verifiedSeed, str3, str5, CollectionsKt.takeLast(arrayList, 32));
        } catch (FileNotFoundException unused) {
            return new State(null, null, null, null, false, 0, null, null, null, null, null, null, 4095, null);
        }
    }

    private final void write(State state) throws JSONException, IOException {
        JSONObject jSONObjectPut = new JSONObject().put("active", new JSONObject(state.getActive())).put("previous", new JSONObject(state.getPrevious())).put("activeReleaseSha256", state.getActiveReleaseSha256()).put("previousReleaseSha256", state.getPreviousReleaseSha256()).put("confirmed", state.getConfirmed()).put("crashes", state.getCrashes()).put("rejected", new JSONArray((Collection) CollectionsKt.toList(state.getRejected()))).put("source", state.getSource()).put("pendingAttempt", state.getPendingAttempt()).put("activeAttempt", state.getActiveAttempt());
        List<Receipt> receipts = state.getReceipts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(receipts, 10));
        Iterator<T> it = receipts.iterator();
        while (it.hasNext()) {
            arrayList.add(((Receipt) it.next()).json());
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("receipts", new JSONArray((Collection) arrayList));
        VerifiedSeed verifiedSeed = state.getVerifiedSeed();
        if (verifiedSeed != null) {
            jSONObjectPut2.put("verifiedSeed", new JSONObject().put("identity", verifiedSeed.getIdentity()).put("coreVersionCode", verifiedSeed.getCoreVersionCode()));
        }
        FileOutputStream fileOutputStreamStartWrite = this.pointer.startWrite();
        try {
            String string = jSONObjectPut2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            this.pointer.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            this.pointer.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    /* JADX INFO: compiled from: FoundationSlots.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J&\u0010\u0016\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0002J\u0014\u0010\u001b\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J0\u0010!\u001a\u0004\u0018\u00010\u00052\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0#J\u001e\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\"\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002J\u001c\u0010+\u001a\u00020\u00052\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#H\u0002J\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011*\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R-\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/zcplay/shell/runtime/FoundationSlots$Companion;", "", "<init>", "()V", "CORE", "", "MODULES", "Ljava/util/LinkedHashMap;", "Lcom/zcplay/shell/api/ModuleCategory;", "Lkotlin/collections/LinkedHashMap;", "getMODULES", "()Ljava/util/LinkedHashMap;", "SLOT_KEY", "Lkotlin/text/Regex;", "RELEASE_SHA", "ATTEMPT", "FAILURE_STAGES", "", "readReceipt", "Lcom/zcplay/shell/runtime/FoundationSlots$Receipt;", "json", "Lorg/json/JSONObject;", "withReceipt", "Lcom/zcplay/shell/runtime/FoundationSlots$State;", "attempt", NotificationCompat.CATEGORY_STATUS, "detail", "supersede", "nextAttempt", "readAbi", "", "manifest", "", "compatibilityProblem", "descriptors", "", "Lcom/zcplay/shell/api/ModuleDescriptor;", "abis", "readSelection", "keys", "slots", "", "Lcom/zcplay/shell/runtime/FoundationSlots$Slot;", "fingerprint", "takeLastBounded", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LinkedHashMap<String, ModuleCategory> getMODULES() {
            return FoundationSlots.MODULES;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Receipt fpScanReceipt(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("attempt");
            String strOptString2 = jSONObject.optString(NotificationCompat.CATEGORY_STATUS);
            Regex regex = FoundationSlots.ATTEMPT;
            Intrinsics.checkNotNull(strOptString);
            if (!regex.matches(strOptString)) {
                return null;
            }
            Intrinsics.checkNotNull(strOptString2);
            if (StringsKt.isBlank(strOptString2)) {
                return null;
            }
            String strOptString3 = jSONObject.optString("detail");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            return new Receipt(strOptString, strOptString2, StringsKt.take(strOptString3, 180));
        }

        static /* synthetic */ State withReceipt$default(Companion companion, State state, String str, String str2, String str3, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = "";
            }
            return companion.fpOpWithReceipt(state, str, str2, str3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final State fpOpWithReceipt(State state, String str, String str2, String str3) {
            if (str.length() == 0) {
                return state;
            }
            List<Receipt> receipts = state.getReceipts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : receipts) {
                if (!Intrinsics.areEqual(((Receipt) obj).getAttempt(), str)) {
                    arrayList.add(obj);
                }
            }
            return State.copy$default(state, null, null, null, null, false, 0, null, null, null, null, null, CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends Receipt>) arrayList, new Receipt(str, str2, str3)), 32), 2047, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final State fpOpSupersede(State state, String str) {
            return Intrinsics.areEqual(state.getPendingAttempt(), str) ? state : withReceipt$default(this, state, state.getPendingAttempt(), "superseded", null, 4, null);
        }

        public final int readAbi(byte[] manifest) {
            Object objM511constructorimpl;
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM511constructorimpl = Result.m511constructorimpl(Integer.valueOf(new JSONObject(new String(manifest, Charsets.UTF_8)).optInt("foundationApi")));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = 0;
            }
            return ((Number) objM511constructorimpl).intValue();
        }

        public final String compatibilityProblem(Map<String, ModuleDescriptor> descriptors, Map<String, Integer> abis) {
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            Intrinsics.checkNotNullParameter(abis, "abis");
            if (!Intrinsics.areEqual(descriptors.keySet(), getMODULES().keySet())) {
                Set<String> setKeySet = getMODULES().keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                return "foundation-module-missing:" + CollectionsKt.joinToString$default(SetsKt.minus((Set) setKeySet, (Iterable) descriptors.keySet()), null, null, null, 0, null, null, 63, null);
            }
            if (!Intrinsics.areEqual(CollectionsKt.toSet(abis.values()), SetsKt.setOf(1)) || !Intrinsics.areEqual(abis.keySet(), getMODULES().keySet())) {
                return "foundation-api-incompatible";
            }
            for (Map.Entry<String, ModuleDescriptor> entry : descriptors.entrySet()) {
                String key = entry.getKey();
                ModuleDescriptor value = entry.getValue();
                if (Intrinsics.areEqual(value.getId(), key) && value.getCategory() == getMODULES().get(key) && !value.getLicenseRequired()) {
                    Set<String> setKeySet2 = value.getFilesSha256().keySet();
                    if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
                        Iterator<T> it = setKeySet2.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (!Intrinsics.areEqual((String) it.next(), "classes.dex"));
                        for (Map.Entry<String, Integer> entry2 : value.getDependsOn().entrySet()) {
                            String key2 = entry2.getKey();
                            int iIntValue = entry2.getValue().intValue();
                            ModuleDescriptor moduleDescriptor = descriptors.get(key2);
                            if ((moduleDescriptor != null ? moduleDescriptor.getVersionCode() : 0) < iIntValue) {
                                return "foundation-dependency:" + key + ":" + key2 + ":" + iIntValue;
                            }
                        }
                    }
                }
                return "foundation-module-invalid:" + key;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> fpScanSelection(JSONObject jSONObject) {
            if (jSONObject == null) {
                return MapsKt.emptyMap();
            }
            Set<String> setKeySet = getMODULES().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            ArrayList arrayList = new ArrayList();
            for (String str : setKeySet) {
                String strOptString = jSONObject.optString(str);
                Regex regex = FoundationSlots.SLOT_KEY;
                Intrinsics.checkNotNull(strOptString);
                if (!regex.matches(strOptString)) {
                    strOptString = null;
                }
                Pair pair = strOptString != null ? TuplesKt.to(str, strOptString) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return MapsKt.toMap(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> keys(List<Slot> slots) {
            List<Slot> list = slots;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Slot slot : list) {
                Pair pair = TuplesKt.to(slot.getDescriptor().getId(), slot.getKey());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String fingerprint(final Map<String, String> keys) {
            Set<String> setKeySet = getMODULES().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            return CollectionsKt.joinToString$default(setKeySet, "|", null, null, 0, null, new Function1() { // from class: com.zcplay.shell.runtime.FoundationSlots$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FoundationSlots.Companion.fingerprint$lambda$7(keys, (String) obj);
                }
            }, 30, null);
        }

        static final CharSequence fingerprint$lambda$7(Map map, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = (String) map.get(it);
            if (str == null) {
                str = "";
            }
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set<String> fpTakeFinalBounded(Set<String> set) {
            return CollectionsKt.toSet(CollectionsKt.takeLast(CollectionsKt.toList(set), 32));
        }
    }
}
