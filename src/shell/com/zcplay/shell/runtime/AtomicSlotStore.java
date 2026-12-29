package com.zcplay.shell.runtime;

import androidx.core.os.EnvironmentCompat;
import com.zcplay.shell.api.ModuleCategory;
import com.zcplay.shell.api.ModuleDescriptor;
import com.zcplay.shell.api.ModuleReloadMode;
import com.zcplay.shell.api.ModuleSlotStatus;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AtomicSlotStore.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\u0018\u0000 =2\u00020\u0001:\u0003;<=B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\f\u001a\u00020\rJ!\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000fJ$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000bH\u0002J(\u0010\u0017\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u0012J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000bJ)\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010 \u001a\u00020\u0012H\u0000¢\u0006\u0002\b!J\u0018\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u000e\u0010&\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000bJ\u001f\u0010&\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b'J\u0006\u0010(\u001a\u00020\u0014J\u000e\u0010)\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000bJ\u0010\u0010*\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010+\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000bJ\u001c\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u000bJ\u0010\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001d\u001a\u00020\u000bJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100J\u001a\u00102\u001a\u0004\u0018\u00010.2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0010\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0003H\u0002J\u001e\u00105\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000b2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b07H\u0002J\u0012\u00108\u001a\u0004\u0018\u00010$2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J\u0010\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/zcplay/shell/runtime/AtomicSlotStore;", "", "runtimeRootDir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "storeRoot", "stateRoot", "lock", "stageVerifiedPackage", "Lkotlin/Pair;", "", "pkg", "Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;", "stageFoundationPackage", "stageFoundationPackage$shell_runtime", "stage", "foundation", "", "verifyFoundationDigest", "", "directory", "expected", "activateSlot", "slotKey", "sourceLabel", "markConfirmedImmediately", "beginBoot", "Lcom/zcplay/shell/runtime/AtomicSlotStore$BootDecision;", "moduleId", "recordCrashAndMaybeRollback", "bootedKey", "loadFailed", "recordCrashAndMaybeRollback$shell_runtime", "rollBackFailedBoot", "state", "Lcom/zcplay/shell/runtime/AtomicSlotStore$SlotStateRecord;", "failedKey", "markHealthy", "markHealthy$shell_runtime", "markAllActiveHealthy", "rollback", "activePackageSha256", "remove", "activeSlotDir", "activeDescriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "listStatuses", "", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "readSlotDescriptor", "enforceImmutablePermissions", "slotDir", "gcOldSlots", "keepKeys", "", "readState", "writeStateAtomic", "record", "BootDecision", "SlotStateRecord", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AtomicSlotStore {
    public static final int MAX_BOOT_CRASHES = 2;
    private final Object lock;
    private final File runtimeRootDir;
    private final File stateRoot;
    private final File storeRoot;

    public AtomicSlotStore(File runtimeRootDir) {
        Intrinsics.checkNotNullParameter(runtimeRootDir, "runtimeRootDir");
        this.runtimeRootDir = runtimeRootDir;
        this.storeRoot = new File(runtimeRootDir, "store");
        this.stateRoot = new File(runtimeRootDir, "state");
        this.lock = new Object();
    }

    /* JADX INFO: compiled from: AtomicSlotStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/zcplay/shell/runtime/AtomicSlotStore$BootDecision;", "", "moduleId", "", "activeSlotKey", "activeSlotDir", "Ljava/io/File;", "rolledBackFrom", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)V", "getModuleId", "()Ljava/lang/String;", "getActiveSlotKey", "getActiveSlotDir", "()Ljava/io/File;", "getRolledBackFrom", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BootDecision {
        private final File activeSlotDir;
        private final String activeSlotKey;
        private final String moduleId;
        private final String rolledBackFrom;

        public static /* synthetic */ BootDecision copy$default(BootDecision bootDecision, String str, String str2, File file, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bootDecision.moduleId;
            }
            if ((i & 2) != 0) {
                str2 = bootDecision.activeSlotKey;
            }
            if ((i & 4) != 0) {
                file = bootDecision.activeSlotDir;
            }
            if ((i & 8) != 0) {
                str3 = bootDecision.rolledBackFrom;
            }
            return bootDecision.copy(str, str2, file, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModuleId() {
            return this.moduleId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getActiveSlotKey() {
            return this.activeSlotKey;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final File getActiveSlotDir() {
            return this.activeSlotDir;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRolledBackFrom() {
            return this.rolledBackFrom;
        }

        public final BootDecision copy(String moduleId, String activeSlotKey, File activeSlotDir, String rolledBackFrom) {
            Intrinsics.checkNotNullParameter(moduleId, "moduleId");
            return new BootDecision(moduleId, activeSlotKey, activeSlotDir, rolledBackFrom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BootDecision)) {
                return false;
            }
            BootDecision bootDecision = (BootDecision) other;
            return Intrinsics.areEqual(this.moduleId, bootDecision.moduleId) && Intrinsics.areEqual(this.activeSlotKey, bootDecision.activeSlotKey) && Intrinsics.areEqual(this.activeSlotDir, bootDecision.activeSlotDir) && Intrinsics.areEqual(this.rolledBackFrom, bootDecision.rolledBackFrom);
        }

        public int hashCode() {
            int iHashCode = this.moduleId.hashCode() * 31;
            String str = this.activeSlotKey;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            File file = this.activeSlotDir;
            int iHashCode3 = (iHashCode2 + (file == null ? 0 : file.hashCode())) * 31;
            String str2 = this.rolledBackFrom;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "BootDecision(moduleId=" + this.moduleId + ", activeSlotKey=" + this.activeSlotKey + ", activeSlotDir=" + this.activeSlotDir + ", rolledBackFrom=" + this.rolledBackFrom + ")";
        }

        public BootDecision(String moduleId, String str, File file, String str2) {
            Intrinsics.checkNotNullParameter(moduleId, "moduleId");
            this.moduleId = moduleId;
            this.activeSlotKey = str;
            this.activeSlotDir = file;
            this.rolledBackFrom = str2;
        }

        public /* synthetic */ BootDecision(String str, String str2, File file, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, file, (i & 8) != 0 ? null : str3);
        }

        public final String getModuleId() {
            return this.moduleId;
        }

        public final String getActiveSlotKey() {
            return this.activeSlotKey;
        }

        public final File getActiveSlotDir() {
            return this.activeSlotDir;
        }

        public final String getRolledBackFrom() {
            return this.rolledBackFrom;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AtomicSlotStore.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b/\b\u0082\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u000fHÆ\u0003J\t\u0010<\u001a\u00020\tHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\t\u0010@\u001a\u00020\u000fHÆ\u0003J\t\u0010A\u001a\u00020\u0018HÆ\u0003J»\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010C\u001a\u00020\u000f2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\tHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006G"}, d2 = {"Lcom/zcplay/shell/runtime/AtomicSlotStore$SlotStateRecord;", "", "moduleId", "", "category", "Lcom/zcplay/shell/api/ModuleCategory;", "activeSlotKey", "activeVersion", "activeVersionCode", "", "activeSha256", "previousSlotKey", "previousVersion", "pendingSlotKey", "confirmed", "", "crashCount", "blacklistedSlotKeys", "", "source", "reloadMode", "Lcom/zcplay/shell/api/ModuleReloadMode;", "licenseRequired", "updatedAtMs", "", "<init>", "(Ljava/lang/String;Lcom/zcplay/shell/api/ModuleCategory;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/util/Set;Ljava/lang/String;Lcom/zcplay/shell/api/ModuleReloadMode;ZJ)V", "getModuleId", "()Ljava/lang/String;", "getCategory", "()Lcom/zcplay/shell/api/ModuleCategory;", "getActiveSlotKey", "getActiveVersion", "getActiveVersionCode", "()I", "getActiveSha256", "getPreviousSlotKey", "getPreviousVersion", "getPendingSlotKey", "getConfirmed", "()Z", "getCrashCount", "getBlacklistedSlotKeys", "()Ljava/util/Set;", "getSource", "getReloadMode", "()Lcom/zcplay/shell/api/ModuleReloadMode;", "getLicenseRequired", "getUpdatedAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class SlotStateRecord {
        private final String activeSha256;
        private final String activeSlotKey;
        private final String activeVersion;
        private final int activeVersionCode;
        private final Set<String> blacklistedSlotKeys;
        private final ModuleCategory category;
        private final boolean confirmed;
        private final int crashCount;
        private final boolean licenseRequired;
        private final String moduleId;
        private final String pendingSlotKey;
        private final String previousSlotKey;
        private final String previousVersion;
        private final ModuleReloadMode reloadMode;
        private final String source;
        private final long updatedAtMs;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SlotStateRecord copy$default(SlotStateRecord slotStateRecord, String str, ModuleCategory moduleCategory, String str2, String str3, int i, String str4, String str5, String str6, String str7, boolean z, int i2, Set set, String str8, ModuleReloadMode moduleReloadMode, boolean z2, long j, int i3, Object obj) {
            long j2;
            boolean z3;
            String str9 = (i3 & 1) != 0 ? slotStateRecord.moduleId : str;
            ModuleCategory moduleCategory2 = (i3 & 2) != 0 ? slotStateRecord.category : moduleCategory;
            String str10 = (i3 & 4) != 0 ? slotStateRecord.activeSlotKey : str2;
            String str11 = (i3 & 8) != 0 ? slotStateRecord.activeVersion : str3;
            int i4 = (i3 & 16) != 0 ? slotStateRecord.activeVersionCode : i;
            String str12 = (i3 & 32) != 0 ? slotStateRecord.activeSha256 : str4;
            String str13 = (i3 & 64) != 0 ? slotStateRecord.previousSlotKey : str5;
            String str14 = (i3 & 128) != 0 ? slotStateRecord.previousVersion : str6;
            String str15 = (i3 & 256) != 0 ? slotStateRecord.pendingSlotKey : str7;
            boolean z4 = (i3 & 512) != 0 ? slotStateRecord.confirmed : z;
            int i5 = (i3 & 1024) != 0 ? slotStateRecord.crashCount : i2;
            Set set2 = (i3 & 2048) != 0 ? slotStateRecord.blacklistedSlotKeys : set;
            String str16 = (i3 & 4096) != 0 ? slotStateRecord.source : str8;
            ModuleReloadMode moduleReloadMode2 = (i3 & 8192) != 0 ? slotStateRecord.reloadMode : moduleReloadMode;
            String str17 = str9;
            boolean z5 = (i3 & 16384) != 0 ? slotStateRecord.licenseRequired : z2;
            if ((i3 & 32768) != 0) {
                z3 = z5;
                j2 = slotStateRecord.updatedAtMs;
            } else {
                j2 = j;
                z3 = z5;
            }
            return slotStateRecord.copy(str17, moduleCategory2, str10, str11, i4, str12, str13, str14, str15, z4, i5, set2, str16, moduleReloadMode2, z3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModuleId() {
            return this.moduleId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getConfirmed() {
            return this.confirmed;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final int getCrashCount() {
            return this.crashCount;
        }

        public final Set<String> component12() {
            return this.blacklistedSlotKeys;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final ModuleReloadMode getReloadMode() {
            return this.reloadMode;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getLicenseRequired() {
            return this.licenseRequired;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final long getUpdatedAtMs() {
            return this.updatedAtMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ModuleCategory getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getActiveSlotKey() {
            return this.activeSlotKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getActiveVersion() {
            return this.activeVersion;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getActiveVersionCode() {
            return this.activeVersionCode;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getActiveSha256() {
            return this.activeSha256;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPreviousSlotKey() {
            return this.previousSlotKey;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPreviousVersion() {
            return this.previousVersion;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getPendingSlotKey() {
            return this.pendingSlotKey;
        }

        public final SlotStateRecord copy(String moduleId, ModuleCategory category, String activeSlotKey, String activeVersion, int activeVersionCode, String activeSha256, String previousSlotKey, String previousVersion, String pendingSlotKey, boolean confirmed, int crashCount, Set<String> blacklistedSlotKeys, String source, ModuleReloadMode reloadMode, boolean licenseRequired, long updatedAtMs) {
            Intrinsics.checkNotNullParameter(moduleId, "moduleId");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(blacklistedSlotKeys, "blacklistedSlotKeys");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
            return new SlotStateRecord(moduleId, category, activeSlotKey, activeVersion, activeVersionCode, activeSha256, previousSlotKey, previousVersion, pendingSlotKey, confirmed, crashCount, blacklistedSlotKeys, source, reloadMode, licenseRequired, updatedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotStateRecord)) {
                return false;
            }
            SlotStateRecord slotStateRecord = (SlotStateRecord) other;
            return Intrinsics.areEqual(this.moduleId, slotStateRecord.moduleId) && this.category == slotStateRecord.category && Intrinsics.areEqual(this.activeSlotKey, slotStateRecord.activeSlotKey) && Intrinsics.areEqual(this.activeVersion, slotStateRecord.activeVersion) && this.activeVersionCode == slotStateRecord.activeVersionCode && Intrinsics.areEqual(this.activeSha256, slotStateRecord.activeSha256) && Intrinsics.areEqual(this.previousSlotKey, slotStateRecord.previousSlotKey) && Intrinsics.areEqual(this.previousVersion, slotStateRecord.previousVersion) && Intrinsics.areEqual(this.pendingSlotKey, slotStateRecord.pendingSlotKey) && this.confirmed == slotStateRecord.confirmed && this.crashCount == slotStateRecord.crashCount && Intrinsics.areEqual(this.blacklistedSlotKeys, slotStateRecord.blacklistedSlotKeys) && Intrinsics.areEqual(this.source, slotStateRecord.source) && this.reloadMode == slotStateRecord.reloadMode && this.licenseRequired == slotStateRecord.licenseRequired && this.updatedAtMs == slotStateRecord.updatedAtMs;
        }

        public int hashCode() {
            int iHashCode = ((this.moduleId.hashCode() * 31) + this.category.hashCode()) * 31;
            String str = this.activeSlotKey;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.activeVersion;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.activeVersionCode)) * 31;
            String str3 = this.activeSha256;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.previousSlotKey;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.previousVersion;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.pendingSlotKey;
            return ((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.confirmed)) * 31) + Integer.hashCode(this.crashCount)) * 31) + this.blacklistedSlotKeys.hashCode()) * 31) + this.source.hashCode()) * 31) + this.reloadMode.hashCode()) * 31) + Boolean.hashCode(this.licenseRequired)) * 31) + Long.hashCode(this.updatedAtMs);
        }

        public String toString() {
            return "SlotStateRecord(moduleId=" + this.moduleId + ", category=" + this.category + ", activeSlotKey=" + this.activeSlotKey + ", activeVersion=" + this.activeVersion + ", activeVersionCode=" + this.activeVersionCode + ", activeSha256=" + this.activeSha256 + ", previousSlotKey=" + this.previousSlotKey + ", previousVersion=" + this.previousVersion + ", pendingSlotKey=" + this.pendingSlotKey + ", confirmed=" + this.confirmed + ", crashCount=" + this.crashCount + ", blacklistedSlotKeys=" + this.blacklistedSlotKeys + ", source=" + this.source + ", reloadMode=" + this.reloadMode + ", licenseRequired=" + this.licenseRequired + ", updatedAtMs=" + this.updatedAtMs + ")";
        }

        public SlotStateRecord(String moduleId, ModuleCategory category, String str, String str2, int i, String str3, String str4, String str5, String str6, boolean z, int i2, Set<String> blacklistedSlotKeys, String source, ModuleReloadMode reloadMode, boolean z2, long j) {
            Intrinsics.checkNotNullParameter(moduleId, "moduleId");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(blacklistedSlotKeys, "blacklistedSlotKeys");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(reloadMode, "reloadMode");
            this.moduleId = moduleId;
            this.category = category;
            this.activeSlotKey = str;
            this.activeVersion = str2;
            this.activeVersionCode = i;
            this.activeSha256 = str3;
            this.previousSlotKey = str4;
            this.previousVersion = str5;
            this.pendingSlotKey = str6;
            this.confirmed = z;
            this.crashCount = i2;
            this.blacklistedSlotKeys = blacklistedSlotKeys;
            this.source = source;
            this.reloadMode = reloadMode;
            this.licenseRequired = z2;
            this.updatedAtMs = j;
        }

        public /* synthetic */ SlotStateRecord(String str, ModuleCategory moduleCategory, String str2, String str3, int i, String str4, String str5, String str6, String str7, boolean z, int i2, Set set, String str8, ModuleReloadMode moduleReloadMode, boolean z2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, moduleCategory, str2, str3, i, (i3 & 32) != 0 ? null : str4, str5, str6, str7, z, i2, set, str8, moduleReloadMode, z2, j);
        }

        public final String getModuleId() {
            return this.moduleId;
        }

        public final ModuleCategory getCategory() {
            return this.category;
        }

        public final String getActiveSlotKey() {
            return this.activeSlotKey;
        }

        public final String getActiveVersion() {
            return this.activeVersion;
        }

        public final int getActiveVersionCode() {
            return this.activeVersionCode;
        }

        public final String getActiveSha256() {
            return this.activeSha256;
        }

        public final String getPreviousSlotKey() {
            return this.previousSlotKey;
        }

        public final String getPreviousVersion() {
            return this.previousVersion;
        }

        public final String getPendingSlotKey() {
            return this.pendingSlotKey;
        }

        public final boolean getConfirmed() {
            return this.confirmed;
        }

        public final int getCrashCount() {
            return this.crashCount;
        }

        public final Set<String> getBlacklistedSlotKeys() {
            return this.blacklistedSlotKeys;
        }

        public final String getSource() {
            return this.source;
        }

        public final ModuleReloadMode getReloadMode() {
            return this.reloadMode;
        }

        public final boolean getLicenseRequired() {
            return this.licenseRequired;
        }

        public final long getUpdatedAtMs() {
            return this.updatedAtMs;
        }
    }

    public final Pair<String, File> stageVerifiedPackage(ZkModPackageParser.VerifiedPackage pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return stage(pkg, false);
    }

    public final Pair<String, File> stageFoundationPackage$shell_runtime(ZkModPackageParser.VerifiedPackage pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return stage(pkg, true);
    }

    private final Pair<String, File> stage(ZkModPackageParser.VerifiedPackage pkg, boolean foundation) {
        ModuleDescriptor descriptor = pkg.getDescriptor();
        File file = new File(this.storeRoot, descriptor.getId());
        String str = descriptor.getVersionCode() + "_" + StringsKt.take(pkg.getPackageSha256(), 8);
        File file2 = new File(file, str);
        if (foundation && file2.exists()) {
            File file3 = new File(file2, "archive.sha256");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (!Intrinsics.areEqual(file3 != null ? FilesKt.readText(file3, Charsets.UTF_8) : null, pkg.getPackageSha256())) {
                str = descriptor.getVersionCode() + "_" + pkg.getPackageSha256();
            }
        }
        File file4 = new File(file, str);
        if (file4.isDirectory() && new File(file4, ZkModPackageParser.MANIFEST_ENTRY).isFile()) {
            if (foundation) {
                fpConfirmFoundationDigest(file4, pkg.getPackageSha256());
            }
            fpEnforceImmutableGrants(file4);
            return TuplesKt.to(str, file4);
        }
        File file5 = new File(file, str + ".tmp." + System.nanoTime());
        if (!file5.mkdirs()) {
            throw new IllegalStateException("Cannot create staging dir: " + file5);
        }
        try {
            for (Map.Entry<String, byte[]> entry : pkg.getEntries().entrySet()) {
                String key = entry.getKey();
                byte[] value = entry.getValue();
                File file6 = new File(file5, key);
                File parentFile = file6.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                FilesKt.writeBytes(file6, value);
                if (StringsKt.endsWith$default(key, ".dex", false, 2, (Object) null) || StringsKt.endsWith$default(key, ".so", false, 2, (Object) null)) {
                    file6.setWritable(false, false);
                    file6.setReadable(true, true);
                }
            }
            if (foundation) {
                FilesKt.writeText(new File(file5, "archive.sha256"), pkg.getPackageSha256(), Charsets.UTF_8);
            }
            if (!file5.renameTo(file4)) {
                if (!file4.isDirectory()) {
                    throw new IllegalStateException("Atomic rename failed: " + file5 + " -> " + file4);
                }
                if (foundation) {
                    fpConfirmFoundationDigest(file4, pkg.getPackageSha256());
                }
                FilesKt.deleteRecursively(file5);
            }
            fpEnforceImmutableGrants(file4);
            return TuplesKt.to(str, file4);
        } catch (Throwable th) {
            FilesKt.deleteRecursively(file5);
            throw th;
        }
    }

    private final void fpConfirmFoundationDigest(File file, String str) {
        if (Intrinsics.areEqual(FilesKt.readText(new File(file, "archive.sha256"), Charsets.UTF_8), str)) {
            return;
        }
        throw new IllegalStateException(("foundation-slot-digest-mismatch:" + file.getName()).toString());
    }

    public static /* synthetic */ boolean activateSlot$default(AtomicSlotStore atomicSlotStore, ZkModPackageParser.VerifiedPackage verifiedPackage, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return atomicSlotStore.activateSlot(verifiedPackage, str, str2, z);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 A[Catch: all -> 0x00a0, TryCatch #1 {all -> 0x00a0, blocks: (B:38:0x009b, B:42:0x00a6, B:43:0x00aa), top: B:58:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean activateSlot(ZkModPackageParser.VerifiedPackage pkg, String slotKey, String sourceLabel, boolean markConfirmedImmediately) throws Throwable {
        Object obj;
        String previousSlotKey;
        String previousVersion;
        String str;
        Set<String> blacklistedSlotKeys;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        Object obj2 = this.lock;
        synchronized (obj2) {
            try {
                ModuleDescriptor descriptor = pkg.getDescriptor();
                SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(descriptor.getId());
                if (slotStateRecordFpScanPhase == null || !slotStateRecordFpScanPhase.getBlacklistedSlotKeys().contains(slotKey) || markConfirmedImmediately) {
                    if (slotStateRecordFpScanPhase != null && slotStateRecordFpScanPhase.getConfirmed() && !Intrinsics.areEqual(slotStateRecordFpScanPhase.getActiveSlotKey(), slotKey)) {
                        previousSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
                    } else {
                        previousSlotKey = slotStateRecordFpScanPhase != null ? slotStateRecordFpScanPhase.getPreviousSlotKey() : null;
                    }
                    try {
                        try {
                            if (slotStateRecordFpScanPhase != null && slotStateRecordFpScanPhase.getConfirmed() && !Intrinsics.areEqual(slotStateRecordFpScanPhase.getActiveSlotKey(), slotKey)) {
                                previousVersion = slotStateRecordFpScanPhase.getActiveVersion();
                            } else {
                                if (slotStateRecordFpScanPhase != null) {
                                    previousVersion = slotStateRecordFpScanPhase.getPreviousVersion();
                                } else {
                                    previousVersion = null;
                                }
                                String id = descriptor.getId();
                                ModuleCategory category = descriptor.getCategory();
                                String version = descriptor.getVersion();
                                int versionCode = descriptor.getVersionCode();
                                String packageSha256 = pkg.getPackageSha256();
                                if (markConfirmedImmediately) {
                                    str = null;
                                } else {
                                    str = slotKey;
                                }
                                if (slotStateRecordFpScanPhase != null) {
                                    try {
                                    } catch (Throwable th) {
                                        th = th;
                                        obj = obj2;
                                        throw th;
                                    }
                                }
                                if (blacklistedSlotKeys == null) {
                                    blacklistedSlotKeys = SetsKt.emptySet();
                                }
                                obj = obj2;
                                fpEmitPhaseAtomic(new SlotStateRecord(id, category, slotKey, version, versionCode, packageSha256, previousSlotKey, previousVersion, str, markConfirmedImmediately, 0, SetsKt.minus(blacklistedSlotKeys, slotKey), sourceLabel, descriptor.getReloadMode(), descriptor.getLicenseRequired(), System.currentTimeMillis()));
                                return true;
                            }
                            fpEmitPhaseAtomic(new SlotStateRecord(id, category, slotKey, version, versionCode, packageSha256, previousSlotKey, previousVersion, str, markConfirmedImmediately, 0, SetsKt.minus(blacklistedSlotKeys, slotKey), sourceLabel, descriptor.getReloadMode(), descriptor.getLicenseRequired(), System.currentTimeMillis()));
                            return true;
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                        String id2 = descriptor.getId();
                        ModuleCategory category2 = descriptor.getCategory();
                        String version2 = descriptor.getVersion();
                        int versionCode2 = descriptor.getVersionCode();
                        String packageSha257 = pkg.getPackageSha256();
                        if (markConfirmedImmediately) {
                            str = null;
                        } else {
                            str = slotKey;
                        }
                        blacklistedSlotKeys = slotStateRecordFpScanPhase != null ? slotStateRecordFpScanPhase.getBlacklistedSlotKeys() : null;
                        if (blacklistedSlotKeys == null) {
                            blacklistedSlotKeys = SetsKt.emptySet();
                        }
                        obj = obj2;
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
        return false;
    }

    public final BootDecision beginBoot(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(moduleId);
            if (slotStateRecordFpScanPhase == null) {
                return new BootDecision(moduleId, null, null, null, 8, null);
            }
            String activeSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
            if (activeSlotKey == null) {
                return new BootDecision(moduleId, null, null, null, 8, null);
            }
            if (!slotStateRecordFpScanPhase.getConfirmed() && Intrinsics.areEqual(slotStateRecordFpScanPhase.getPendingSlotKey(), activeSlotKey) && slotStateRecordFpScanPhase.getCrashCount() >= 2) {
                return fpOpRollBackFailedBoot(slotStateRecordFpScanPhase, activeSlotKey);
            }
            if (!slotStateRecordFpScanPhase.getConfirmed() && Intrinsics.areEqual(slotStateRecordFpScanPhase.getPendingSlotKey(), activeSlotKey)) {
                fpEmitPhaseAtomic(SlotStateRecord.copy$default(slotStateRecordFpScanPhase, null, null, null, null, 0, null, null, null, null, false, slotStateRecordFpScanPhase.getCrashCount() + 1, null, null, null, false, System.currentTimeMillis(), 31743, null));
            }
            File file = new File(new File(this.storeRoot, moduleId), activeSlotKey);
            if (!file.isDirectory()) {
                file = null;
            }
            if (file == null) {
                activeSlotKey = null;
            }
            return new BootDecision(moduleId, activeSlotKey, file, null, 8, null);
        }
    }

    public final boolean recordCrashAndMaybeRollback(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        return recordCrashAndMaybeRollback$shell_runtime$default(this, moduleId, null, false, 4, null);
    }

    public static /* synthetic */ boolean recordCrashAndMaybeRollback$shell_runtime$default(AtomicSlotStore atomicSlotStore, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return atomicSlotStore.recordCrashAndMaybeRollback$shell_runtime(str, str2, z);
    }

    public final boolean recordCrashAndMaybeRollback$shell_runtime(String moduleId, String bootedKey, boolean loadFailed) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(moduleId);
            if (slotStateRecordFpScanPhase == null) {
                return false;
            }
            String activeSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
            if (activeSlotKey == null) {
                return false;
            }
            if (bootedKey != null && !Intrinsics.areEqual(bootedKey, activeSlotKey)) {
                return false;
            }
            if (slotStateRecordFpScanPhase.getConfirmed()) {
                if (!loadFailed || slotStateRecordFpScanPhase.getPreviousSlotKey() == null) {
                    return false;
                }
            } else {
                if (Intrinsics.areEqual(slotStateRecordFpScanPhase.getPendingSlotKey(), activeSlotKey)) {
                    if (slotStateRecordFpScanPhase.getCrashCount() < 2) {
                    }
                }
                return false;
            }
            return fpOpRollBackFailedBoot(slotStateRecordFpScanPhase, activeSlotKey).getActiveSlotKey() != null;
        }
    }

    private final BootDecision fpOpRollBackFailedBoot(SlotStateRecord slotStateRecord, String str) throws JSONException {
        String moduleId = slotStateRecord.getModuleId();
        String previousSlotKey = slotStateRecord.getPreviousSlotKey();
        if (previousSlotKey == null || Intrinsics.areEqual(previousSlotKey, str) || slotStateRecord.getBlacklistedSlotKeys().contains(previousSlotKey)) {
            previousSlotKey = null;
        }
        ModuleDescriptor moduleDescriptorFpScanSlotDescriptor = previousSlotKey != null ? fpScanSlotDescriptor(moduleId, previousSlotKey) : null;
        String str2 = moduleDescriptorFpScanSlotDescriptor != null ? previousSlotKey : null;
        fpEmitPhaseAtomic(SlotStateRecord.copy$default(slotStateRecord, null, null, str2, moduleDescriptorFpScanSlotDescriptor != null ? moduleDescriptorFpScanSlotDescriptor.getVersion() : null, moduleDescriptorFpScanSlotDescriptor != null ? moduleDescriptorFpScanSlotDescriptor.getVersionCode() : 0, str2 != null ? StringsKt.substringAfter$default(str2, '_', (String) null, 2, (Object) null) : null, null, null, null, str2 != null, 0, SetsKt.plus(slotStateRecord.getBlacklistedSlotKeys(), str), null, null, false, System.currentTimeMillis(), 28675, null));
        return new BootDecision(moduleId, str2, str2 != null ? new File(new File(this.storeRoot, moduleId), str2) : null, str);
    }

    public final void markHealthy(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        markHealthy$shell_runtime(moduleId, null);
    }

    public final void markHealthy$shell_runtime(String moduleId, String bootedKey) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(moduleId);
            if (slotStateRecordFpScanPhase == null) {
                return;
            }
            if (slotStateRecordFpScanPhase.getActiveSlotKey() != null && (bootedKey == null || Intrinsics.areEqual(slotStateRecordFpScanPhase.getActiveSlotKey(), bootedKey))) {
                if (!slotStateRecordFpScanPhase.getConfirmed() || slotStateRecordFpScanPhase.getCrashCount() != 0 || slotStateRecordFpScanPhase.getPendingSlotKey() != null) {
                    fpEmitPhaseAtomic(SlotStateRecord.copy$default(slotStateRecordFpScanPhase, null, null, null, null, 0, null, null, null, null, true, 0, null, null, null, false, System.currentTimeMillis(), 30975, null));
                }
                fpOpGcOldSlots(moduleId, SetsKt.setOfNotNull((Object[]) new String[]{slotStateRecordFpScanPhase.getActiveSlotKey(), slotStateRecordFpScanPhase.getPreviousSlotKey()}));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void markAllActiveHealthy() {
        synchronized (this.lock) {
            File[] fileArrListFiles = this.stateRoot.listFiles(new FileFilter() { // from class: com.zcplay.shell.runtime.AtomicSlotStore$$ExternalSyntheticLambda0
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return AtomicSlotStore.markAllActiveHealthy$lambda$14$lambda$12(file);
                }
            });
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                markHealthy(StringsKt.removeSuffix(name, (CharSequence) ".json"));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    static final boolean markAllActiveHealthy$lambda$14$lambda$12(File file) {
        if (file.isFile()) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.endsWith$default(name, ".json", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean rollback(String moduleId) {
        String previousVersion;
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(moduleId);
            if (slotStateRecordFpScanPhase == null) {
                return false;
            }
            String previousSlotKey = slotStateRecordFpScanPhase.getPreviousSlotKey();
            if (previousSlotKey == null) {
                return false;
            }
            if (!new File(new File(this.storeRoot, moduleId), previousSlotKey).isDirectory()) {
                return false;
            }
            ModuleDescriptor moduleDescriptorFpScanSlotDescriptor = fpScanSlotDescriptor(moduleId, previousSlotKey);
            String activeSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
            if (moduleDescriptorFpScanSlotDescriptor == null || (previousVersion = moduleDescriptorFpScanSlotDescriptor.getVersion()) == null) {
                previousVersion = slotStateRecordFpScanPhase.getPreviousVersion();
            }
            String str = previousVersion;
            int versionCode = moduleDescriptorFpScanSlotDescriptor != null ? moduleDescriptorFpScanSlotDescriptor.getVersionCode() : 0;
            String strSubstringAfter = StringsKt.substringAfter(previousSlotKey, '_', "");
            if (StringsKt.isBlank(strSubstringAfter)) {
                strSubstringAfter = null;
            }
            fpEmitPhaseAtomic(SlotStateRecord.copy$default(slotStateRecordFpScanPhase, null, null, previousSlotKey, str, versionCode, strSubstringAfter, activeSlotKey, slotStateRecordFpScanPhase.getActiveVersion(), null, true, 0, null, null, null, false, System.currentTimeMillis(), 30723, null));
            return true;
        }
    }

    public final String activePackageSha256(String moduleId) {
        String activeSlotKey;
        String strSubstringAfter;
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(moduleId);
            String str = null;
            if (slotStateRecordFpScanPhase == null) {
                return null;
            }
            String activeSha256 = slotStateRecordFpScanPhase.getActiveSha256();
            if (activeSha256 == null) {
                activeSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
                if (activeSlotKey != null && (strSubstringAfter = StringsKt.substringAfter(activeSlotKey, '_', "")) != null && !StringsKt.isBlank(strSubstringAfter)) {
                    str = strSubstringAfter;
                }
            } else {
                if (StringsKt.isBlank(activeSha256)) {
                    activeSha256 = null;
                }
                if (activeSha256 == null) {
                    activeSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
                    if (activeSlotKey != null) {
                        str = strSubstringAfter;
                    }
                } else {
                    str = activeSha256;
                }
            }
            return str;
        }
    }

    public final boolean remove(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            File file = new File(this.stateRoot, moduleId + ".json");
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(this.storeRoot, moduleId);
            if (file2.exists()) {
                FilesKt.deleteRecursively(file2);
            }
        }
        return true;
    }

    public final Pair<String, File> activeSlotDir(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(moduleId);
            Pair<String, File> pair = null;
            if (slotStateRecordFpScanPhase == null) {
                return null;
            }
            String activeSlotKey = slotStateRecordFpScanPhase.getActiveSlotKey();
            if (activeSlotKey == null) {
                return null;
            }
            File file = new File(new File(this.storeRoot, moduleId), activeSlotKey);
            if (file.isDirectory()) {
                pair = TuplesKt.to(activeSlotKey, file);
            }
            return pair;
        }
    }

    public final ModuleDescriptor activeDescriptor(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.lock) {
            Pair<String, File> pairActiveSlotDir = activeSlotDir(moduleId);
            if (pairActiveSlotDir == null) {
                return null;
            }
            File file = new File(pairActiveSlotDir.component2(), ZkModPackageParser.MANIFEST_ENTRY);
            if (!file.isFile()) {
                return null;
            }
            return ZkModPackageParser.INSTANCE.parseManifest(FilesKt.readBytes(file));
        }
    }

    public final List<ModuleSlotStatus> listStatuses() {
        ArrayList arrayList;
        synchronized (this.lock) {
            File[] fileArrListFiles = this.stateRoot.listFiles(new FileFilter() { // from class: com.zcplay.shell.runtime.AtomicSlotStore$$ExternalSyntheticLambda1
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return AtomicSlotStore.listStatuses$lambda$27$lambda$23(file);
                }
            });
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            ArrayList arrayList2 = new ArrayList();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                SlotStateRecord slotStateRecordFpScanPhase = fpScanPhase(StringsKt.removeSuffix(name, (CharSequence) ".json"));
                if (slotStateRecordFpScanPhase != null) {
                    arrayList2.add(slotStateRecordFpScanPhase);
                }
            }
            List<SlotStateRecord> listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.zcplay.shell.runtime.AtomicSlotStore$listStatuses$lambda$27$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((AtomicSlotStore.SlotStateRecord) t).getModuleId(), ((AtomicSlotStore.SlotStateRecord) t2).getModuleId());
                }
            });
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (SlotStateRecord slotStateRecord : listSortedWith) {
                arrayList3.add(new ModuleSlotStatus(slotStateRecord.getModuleId(), slotStateRecord.getCategory(), slotStateRecord.getActiveVersion(), slotStateRecord.getActiveVersionCode(), slotStateRecord.getActiveSlotKey(), slotStateRecord.getPreviousVersion(), slotStateRecord.getPreviousSlotKey(), slotStateRecord.getPendingSlotKey(), slotStateRecord.getConfirmed(), slotStateRecord.getCrashCount(), slotStateRecord.getBlacklistedSlotKeys(), slotStateRecord.getSource(), slotStateRecord.getReloadMode(), slotStateRecord.getLicenseRequired(), slotStateRecord.getUpdatedAtMs()));
            }
            arrayList = arrayList3;
        }
        return arrayList;
    }

    static final boolean listStatuses$lambda$27$lambda$23(File file) {
        if (file.isFile()) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.endsWith$default(name, ".json", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final ModuleDescriptor fpScanSlotDescriptor(String str, String str2) {
        File file = new File(new File(new File(this.storeRoot, str), str2), ZkModPackageParser.MANIFEST_ENTRY);
        if (file.isFile()) {
            return ZkModPackageParser.INSTANCE.parseManifest(FilesKt.readBytes(file));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final void fpEnforceImmutableGrants(File file) {
        for (File file2 : FilesKt.walkTopDown(file)) {
            if (file2.isFile()) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, ".dex", false, 2, (Object) null)) {
                    Result.Companion companion = Result.INSTANCE;
                    AtomicSlotStore atomicSlotStore = this;
                    file2.setWritable(false, false);
                    Result.m511constructorimpl(Boolean.valueOf(file2.setReadable(true, true)));
                } else {
                    String name2 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (StringsKt.endsWith$default(name2, ".so", false, 2, (Object) null)) {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            AtomicSlotStore atomicSlotStore2 = this;
                            file2.setWritable(false, false);
                            Result.m511constructorimpl(Boolean.valueOf(file2.setReadable(true, true)));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m511constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        }
    }

    private final void fpOpGcOldSlots(String str, Set<String> set) {
        File[] fileArrListFiles = new File(this.storeRoot, str).listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            if (file.isDirectory() && !set.contains(file.getName())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AtomicSlotStore atomicSlotStore = this;
                    Intrinsics.checkNotNull(file);
                    Result.m511constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(file)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    private final SlotStateRecord fpScanPhase(String str) {
        Object objM511constructorimpl;
        File file = new File(this.stateRoot, str + ".json");
        if (!file.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AtomicSlotStore atomicSlotStore = this;
            JSONObject jSONObject = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("blacklistedSlotKeys");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String string = StringsKt.trim((CharSequence) strOptString).toString();
                    if (string.length() > 0) {
                        linkedHashSet.add(string);
                    }
                }
            }
            String strOptString2 = jSONObject.optString("moduleId", str);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            ModuleCategory moduleCategoryFromWire = ModuleCategory.INSTANCE.fromWire(jSONObject.optString("category"));
            String strOptString3 = jSONObject.optString("activeSlotKey");
            if (strOptString3.length() == 0) {
                strOptString3 = null;
            }
            String str2 = strOptString3;
            String strOptString4 = jSONObject.optString("activeVersion");
            if (strOptString4.length() == 0) {
                strOptString4 = null;
            }
            String str3 = strOptString4;
            int iOptInt = jSONObject.optInt("activeVersionCode", 0);
            String strOptString5 = jSONObject.optString("activeSha256");
            if (strOptString5.length() == 0) {
                strOptString5 = null;
            }
            String str4 = strOptString5;
            String strOptString6 = jSONObject.optString("previousSlotKey");
            if (strOptString6.length() == 0) {
                strOptString6 = null;
            }
            String str5 = strOptString6;
            String strOptString7 = jSONObject.optString("previousVersion");
            if (strOptString7.length() == 0) {
                strOptString7 = null;
            }
            String str6 = strOptString7;
            String strOptString8 = jSONObject.optString("pendingSlotKey");
            if (strOptString8.length() == 0) {
                strOptString8 = null;
            }
            String str7 = strOptString8;
            boolean zOptBoolean = jSONObject.optBoolean("confirmed", false);
            int iOptInt2 = jSONObject.optInt("crashCount", 0);
            String strOptString9 = jSONObject.optString("source", EnvironmentCompat.MEDIA_UNKNOWN);
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            objM511constructorimpl = Result.m511constructorimpl(new SlotStateRecord(strOptString2, moduleCategoryFromWire, str2, str3, iOptInt, str4, str5, str6, str7, zOptBoolean, iOptInt2, linkedHashSet, strOptString9, ModuleReloadMode.INSTANCE.fromWire(jSONObject.optString("reloadMode")), jSONObject.optBoolean("licenseRequired", false), jSONObject.optLong("updatedAtMs", 0L)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (SlotStateRecord) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    private final void fpEmitPhaseAtomic(SlotStateRecord slotStateRecord) throws JSONException {
        if (!this.stateRoot.exists()) {
            this.stateRoot.mkdirs();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("moduleId", slotStateRecord.getModuleId());
        jSONObject.put("category", slotStateRecord.getCategory().name());
        if (slotStateRecord.getActiveSlotKey() != null) {
            jSONObject.put("activeSlotKey", slotStateRecord.getActiveSlotKey());
        }
        if (slotStateRecord.getActiveVersion() != null) {
            jSONObject.put("activeVersion", slotStateRecord.getActiveVersion());
        }
        jSONObject.put("activeVersionCode", slotStateRecord.getActiveVersionCode());
        if (slotStateRecord.getActiveSha256() != null) {
            jSONObject.put("activeSha256", slotStateRecord.getActiveSha256());
        }
        if (slotStateRecord.getPreviousSlotKey() != null) {
            jSONObject.put("previousSlotKey", slotStateRecord.getPreviousSlotKey());
        }
        if (slotStateRecord.getPreviousVersion() != null) {
            jSONObject.put("previousVersion", slotStateRecord.getPreviousVersion());
        }
        if (slotStateRecord.getPendingSlotKey() != null) {
            jSONObject.put("pendingSlotKey", slotStateRecord.getPendingSlotKey());
        }
        jSONObject.put("confirmed", slotStateRecord.getConfirmed());
        jSONObject.put("crashCount", slotStateRecord.getCrashCount());
        jSONObject.put("blacklistedSlotKeys", new JSONArray((Collection) CollectionsKt.toList(slotStateRecord.getBlacklistedSlotKeys())));
        jSONObject.put("source", slotStateRecord.getSource());
        jSONObject.put("reloadMode", slotStateRecord.getReloadMode().name());
        jSONObject.put("licenseRequired", slotStateRecord.getLicenseRequired());
        jSONObject.put("updatedAtMs", slotStateRecord.getUpdatedAtMs());
        File file = new File(this.stateRoot, slotStateRecord.getModuleId() + ".json");
        File file2 = new File(this.stateRoot, slotStateRecord.getModuleId() + ".json.tmp");
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(file2, string, Charsets.UTF_8);
        if (file2.renameTo(file)) {
            return;
        }
        String string2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        FilesKt.writeText(file, string2, Charsets.UTF_8);
        file2.delete();
    }
}
