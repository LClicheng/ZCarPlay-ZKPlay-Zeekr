package com.zcplay.ext.performance;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Results.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007H\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zcplay/ext/performance/Results;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "files", "", "kotlin.jvm.PlatformType", "read", "Lorg/json/JSONObject;", "f", "get", "id", "", "index", "Lorg/json/JSONArray;", "best", "key", "", "save", "", "text", "delete", "", "clearAll", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class Results {
    private final File dir;

    public Results(File file) {
        Intrinsics.checkNotNullParameter(file, "dir");
        this.dir = file;
    }

    private final List<File> files() {
        File[] fileArrListFiles = this.dir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (new Regex("[0-9]{13}\\.json").matches(name)) {
                arrayList.add(file);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.ext.performance.Results$files$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t2).getName(), ((File) t).getName());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject read(File f) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Results results = this;
            obj = Result.constructor-impl(new JSONObject(FilesKt.readText$default(f, (Charset) null, 1, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final JSONObject get(long id) {
        if (id <= 0) {
            return null;
        }
        return read(new File(this.dir, id + ".json"));
    }

    public final JSONArray index() {
        JSONArray jSONArray = new JSONArray();
        for (File file : files()) {
            Intrinsics.checkNotNull(file);
            JSONObject jSONObject = read(file);
            if (jSONObject != null) {
                jSONObject.remove("trace");
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public final JSONObject fpOpBest(final String str) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "key");
        Object next = null;
        if (StringsKt.startsWith$default(str, "5-", false, 2, (Object) null) || Intrinsics.areEqual(str, "4-1-0")) {
            return null;
        }
        Iterator it = SequencesKt.filter(SequencesKt.mapNotNull(CollectionsKt.asSequence(files()), new Results$best$1(this)), new Function1() { // from class: com.zcplay.ext.performance.Results$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Results.best$lambda$6(str, (JSONObject) obj));
            }
        }).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                double d = ((JSONObject) next).getDouble("score");
                do {
                    Object next2 = it.next();
                    double d2 = ((JSONObject) next2).getDouble("score");
                    if (Double.compare(d, d2) > 0) {
                        next = next2;
                        d = d2;
                    }
                } while (it.hasNext());
            }
        }
        return (JSONObject) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean best$lambda$6(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "it");
        return Intrinsics.areEqual(jSONObject.optString("key"), str) && !jSONObject.optBoolean("slow") && jSONObject.optDouble("score") > 0.0d;
    }

    public final void save(String text) throws JSONException {
        Intrinsics.checkNotNullParameter(text, "text");
        JSONObject jSONObject = new JSONObject(text);
        if (!Intrinsics.areEqual(jSONObject.getString("phase"), "DONE") || jSONObject.getJSONArray("trace").length() <= 1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        long j = jSONObject.getLong("id");
        this.dir.mkdirs();
        File file = new File(this.dir, "pending-" + j + ".tmp");
        FilesKt.writeText$default(file, text, (Charset) null, 2, (Object) null);
        File file2 = new File(this.dir, j + ".json");
        if (file2.exists()) {
            file2.delete();
        }
        if (!file.renameTo(file2)) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator it = CollectionsKt.drop(files(), 50).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public final boolean delete(long id) {
        if (id <= 0) {
            return false;
        }
        File file = new File(this.dir, id + ".json");
        return file.isFile() && file.delete();
    }

    public final int clearAll() {
        Iterator<File> it = files().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().delete()) {
                i++;
            }
        }
        return i;
    }
}
