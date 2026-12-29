package com.zcplay.ext.performance;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Results.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ&\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/performance/CustomStageStore;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "list", "", "Lcom/zcplay/ext/performance/CustomStage;", "find", "id", "", "toJsonArray", "Lorg/json/JSONArray;", "save", "name", "start", "Lcom/zcplay/ext/performance/GateLine;", "finish", "distanceM", "", "delete", "", "persist", "", "stages", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class CustomStageStore {
    private final File file;

    public CustomStageStore(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
    }

    public final List<CustomStage> list() {
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            CustomStageStore customStageStore = this;
            String str = null;
            JSONArray jSONArray = new JSONArray(FilesKt.readText$default(this.file, (Charset) null, 1, (Object) null));
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString = jSONObjectOptJSONObject3.optString("id");
                    Intrinsics.checkNotNull(strOptString);
                    String str2 = !StringsKt.isBlank(strOptString) ? strOptString : str;
                    if (str2 != null) {
                        String strOptString2 = jSONObjectOptJSONObject3.optString("name");
                        Intrinsics.checkNotNull(strOptString2);
                        String str3 = !StringsKt.isBlank(strOptString2) ? strOptString2 : str;
                        if (str3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("start")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("finish")) != null) {
                            listCreateListBuilder.add(new CustomStage(str2, str3, new GateLine(jSONObjectOptJSONObject.getDouble("lat"), jSONObjectOptJSONObject.getDouble("lon"), jSONObjectOptJSONObject.getDouble("bearing"), jSONObjectOptJSONObject.optDouble("halfWidthM", 25.0d)), new GateLine(jSONObjectOptJSONObject2.getDouble("lat"), jSONObjectOptJSONObject2.getDouble("lon"), jSONObjectOptJSONObject2.getDouble("bearing"), jSONObjectOptJSONObject2.optDouble("halfWidthM", 25.0d)), jSONObjectOptJSONObject3.optDouble("distanceM", 0.0d), jSONObjectOptJSONObject3.optLong("createdAtMs", 0L)));
                        }
                    }
                }
                i++;
                str = null;
            }
            obj = Result.constructor-impl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final CustomStage find(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = list().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((CustomStage) next).getId(), id)) {
                return (CustomStage) next;
            }
        }
        next = null;
        return (CustomStage) next;
    }

    public final JSONArray fpOpToJsonArray() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (CustomStage customStage : list()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", customStage.getId());
            jSONObject.put("name", customStage.getName());
            jSONObject.put("distanceM", Math.rint(customStage.fpFetchDistanceM() * 10.0d) / 10.0d);
            jSONObject.put("createdAtMs", customStage.fpFetchCreatedAtMs());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final CustomStage save(String name, GateLine start, GateLine finish, double distanceM) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(finish, "finish");
        String strTake = StringsKt.take(StringsKt.trim(name).toString(), 24);
        if (StringsKt.isBlank(strTake)) {
            strTake = "赛段 " + (list().size() + 1);
        }
        CustomStage customStage = new CustomStage("s" + System.currentTimeMillis(), strTake, start, finish, RangesKt.coerceAtLeast(distanceM, 10.0d), System.currentTimeMillis());
        persist(CollectionsKt.take(CollectionsKt.plus(CollectionsKt.listOf(customStage), list()), 20));
        return customStage;
    }

    public final boolean delete(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        List<CustomStage> list = list();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((CustomStage) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() == list.size()) {
            return false;
        }
        persist(arrayList2);
        return true;
    }

    private final void persist(List<CustomStage> stages) throws JSONException {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JSONArray jSONArray = new JSONArray();
        for (CustomStage customStage : stages) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", customStage.getId());
            jSONObject.put("name", customStage.getName());
            jSONObject.put("distanceM", customStage.fpFetchDistanceM());
            jSONObject.put("createdAtMs", customStage.fpFetchCreatedAtMs());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("lat", customStage.getStart().fpFetchLat());
            jSONObject2.put("lon", customStage.getStart().fpFetchLon());
            jSONObject2.put("bearing", customStage.getStart().getBearing());
            jSONObject2.put("halfWidthM", customStage.getStart().fpFetchHalfSpanM());
            Unit unit = Unit.INSTANCE;
            jSONObject.put("start", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("lat", customStage.fpFetchFinish().fpFetchLat());
            jSONObject3.put("lon", customStage.fpFetchFinish().fpFetchLon());
            jSONObject3.put("bearing", customStage.fpFetchFinish().getBearing());
            jSONObject3.put("halfWidthM", customStage.fpFetchFinish().fpFetchHalfSpanM());
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("finish", jSONObject3);
            jSONArray.put(jSONObject);
        }
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(file, string, (Charset) null, 2, (Object) null);
        if (this.file.exists()) {
            this.file.delete();
        }
        file.renameTo(this.file);
    }
}
