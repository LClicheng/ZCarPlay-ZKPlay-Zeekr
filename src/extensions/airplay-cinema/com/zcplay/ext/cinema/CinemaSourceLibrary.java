package com.zcplay.ext.cinema;

import android.content.Context;
import android.os.Build;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CinemaSourceLibrary.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J$\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u000fJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0013J\b\u0010\u001c\u001a\u00020\u000bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u000bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002J,\u0010#\u001a\b\u0012\u0004\u0012\u0002H$0\u0012\"\u0004\b\u0000\u0010$*\u00020%2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u0002H$0&H\u0002J,\u0010'\u001a\u00020%\"\u0004\b\u0000\u0010$*\b\u0012\u0004\u0012\u0002H$0\u00122\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u0002H$\u0012\u0004\u0012\u00020!0&H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourceLibrary;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "target", "Ljava/io/File;", "file", "Landroid/util/AtomicFile;", "snapshot", "Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;", "import", "Lcom/zcplay/ext/cinema/CinemaSource;", "name", "", "remoteUrl", "channels", "", "Lcom/zcplay/ext/cinema/CinemaChannel;", "refresh", "id", "address", "rename", "", "remove", "toggleFavorite", "channel", "read", "save", "state", "decodeChannel", "obj", "Lorg/json/JSONObject;", "encodeChannel", "decode", "T", "Lorg/json/JSONArray;", "Lkotlin/Function1;", "encode", "write", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSourceLibrary {
    private static final Object lock = new Object();
    private final AtomicFile file;
    private final File target;

    public CinemaSourceLibrary(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), "zk_airplay_sources.json");
        this.target = file;
        this.file = new AtomicFile(file);
    }

    public final CinemaSourceSnapshot snapshot() {
        CinemaSourceSnapshot cinemaSourceSnapshot;
        synchronized (lock) {
            cinemaSourceSnapshot = read();
        }
        return cinemaSourceSnapshot;
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final CinemaSource m102import(String name, String remoteUrl, List<CinemaChannel> channels) {
        Object next;
        CinemaSource cinemaSource;
        String string;
        String strTake;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channels, "channels");
        synchronized (lock) {
            CinemaSourceSnapshot cinemaSourceSnapshot = read();
            Iterator<T> it = cinemaSourceSnapshot.getSources().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                CinemaSource cinemaSource2 = (CinemaSource) next;
                if (remoteUrl != null && Intrinsics.areEqual(cinemaSource2.fpFetchPeerUri(), remoteUrl)) {
                    break;
                }
            }
            CinemaSource cinemaSource3 = (CinemaSource) next;
            if (cinemaSource3 == null && cinemaSourceSnapshot.getSources().size() >= 20) {
                throw new IllegalArgumentException("最多可保存 20 个源列表".toString());
            }
            if (cinemaSource3 == null || (string = cinemaSource3.getId()) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            if (cinemaSource3 == null || (strTake = cinemaSource3.getName()) == null) {
                strTake = StringsKt.take(name, 80);
            }
            cinemaSource = new CinemaSource(string, strTake, remoteUrl, channels);
            save(CinemaSourceLibraryKt.fpOpReplacing(cinemaSourceSnapshot, cinemaSource));
        }
        return cinemaSource;
    }

    public final CinemaSource refresh(String id, List<CinemaChannel> channels, String address) {
        Object next;
        CinemaSource cinemaSourceCopy$default;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(address, "address");
        synchronized (lock) {
            CinemaSourceSnapshot cinemaSourceSnapshot = read();
            Iterator<T> it = cinemaSourceSnapshot.getSources().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CinemaSource) next).getId(), id));
            if (next == null) {
                throw new IllegalStateException("该源已删除".toString());
            }
            CinemaSource cinemaSource = (CinemaSource) next;
            if (channels.isEmpty()) {
                throw new IllegalArgumentException("新列表为空，已保留原列表".toString());
            }
            List<CinemaSource> sources = cinemaSourceSnapshot.getSources();
            if (!(sources instanceof Collection) || !sources.isEmpty()) {
                for (CinemaSource cinemaSource2 : sources) {
                    if (!Intrinsics.areEqual(cinemaSource2.getId(), id) && Intrinsics.areEqual(cinemaSource2.fpFetchPeerUri(), address)) {
                        throw new IllegalArgumentException("该订阅已存在".toString());
                    }
                }
            }
            cinemaSourceCopy$default = CinemaSource.copy$default(cinemaSource, null, null, address, channels, 3, null);
            save(CinemaSourceLibraryKt.fpOpReplacing(cinemaSourceSnapshot, cinemaSourceCopy$default));
        }
        return cinemaSourceCopy$default;
    }

    public final void rename(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        synchronized (lock) {
            CinemaSourceSnapshot cinemaSourceSnapshot = read();
            List<CinemaSource> sources = cinemaSourceSnapshot.getSources();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sources, 10));
            for (CinemaSource cinemaSourceCopy$default : sources) {
                if (Intrinsics.areEqual(cinemaSourceCopy$default.getId(), id)) {
                    cinemaSourceCopy$default = CinemaSource.copy$default(cinemaSourceCopy$default, null, StringsKt.take(name, 80), null, null, 13, null);
                }
                arrayList.add(cinemaSourceCopy$default);
            }
            save(CinemaSourceSnapshot.copy$default(cinemaSourceSnapshot, arrayList, null, 2, null));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (lock) {
            CinemaSourceSnapshot cinemaSourceSnapshot = read();
            List<CinemaSource> sources = cinemaSourceSnapshot.getSources();
            ArrayList arrayList = new ArrayList();
            for (Object obj : sources) {
                if (!Intrinsics.areEqual(((CinemaSource) obj).getId(), id)) {
                    arrayList.add(obj);
                }
            }
            save(CinemaSourceSnapshot.copy$default(cinemaSourceSnapshot, arrayList, null, 2, null));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void fpFlipFavorite(CinemaChannel cinemaChannel) {
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(cinemaChannel, "channel");
        synchronized (lock) {
            CinemaSourceSnapshot cinemaSourceSnapshot = read();
            List<CinemaChannel> listFpFetchFavorites = cinemaSourceSnapshot.fpFetchFavorites();
            if (!(listFpFetchFavorites instanceof Collection) || !listFpFetchFavorites.isEmpty()) {
                Iterator<T> it = listFpFetchFavorites.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((CinemaChannel) it.next()).fpFetchBookmarkTok(), cinemaChannel.fpFetchBookmarkTok())) {
                            List<CinemaChannel> listFpFetchFavorites2 = cinemaSourceSnapshot.fpFetchFavorites();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listFpFetchFavorites2) {
                                if (!Intrinsics.areEqual(((CinemaChannel) obj).fpFetchBookmarkTok(), cinemaChannel.fpFetchBookmarkTok())) {
                                    arrayList.add(obj);
                                }
                            }
                            arrayListPlus = arrayList;
                        }
                    }
                    save(CinemaSourceSnapshot.copy$default(cinemaSourceSnapshot, null, arrayListPlus, 1, null));
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (cinemaSourceSnapshot.fpFetchFavorites().size() >= 500) {
                throw new IllegalArgumentException("最多可收藏 500 个频道".toString());
            }
            arrayListPlus = CollectionsKt.plus(cinemaSourceSnapshot.fpFetchFavorites(), cinemaChannel);
            save(CinemaSourceSnapshot.copy$default(cinemaSourceSnapshot, null, arrayListPlus, 1, null));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    private final CinemaSourceSnapshot read() throws JSONException, IOException {
        try {
            byte[] fully = this.file.readFully();
            Intrinsics.checkNotNullExpressionValue(fully, "readFully(...)");
            JSONObject jSONObject = new JSONObject(new String(fully, Charsets.UTF_8));
            JSONArray jSONArray = jSONObject.getJSONArray("sources");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            List listDecode = decode(jSONArray, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourceLibrary$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return CinemaSourceLibrary.read$lambda$19(this.f$0, (JSONObject) obj);
                }
            });
            JSONArray jSONArray2 = jSONObject.getJSONArray("favorites");
            Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
            return new CinemaSourceSnapshot(listDecode, decode(jSONArray2, new AnonymousClass1(this)));
        } catch (FileNotFoundException unused) {
            return new CinemaSourceSnapshot(null, null, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaSource read$lambda$19(CinemaSourceLibrary cinemaSourceLibrary, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "obj");
        String string = jSONObject.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = jSONObject.getString("name");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strOptString = jSONObject.optString("remoteUrl");
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("channels");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        return new CinemaSource(string, string2, strOptString, cinemaSourceLibrary.decode(jSONArray, new CinemaSourceLibrary$read$sources$1$2(cinemaSourceLibrary)));
    }

    /* JADX INFO: renamed from: com.zcplay.ext.cinema.CinemaSourceLibrary$read$1, reason: invalid class name */
    /* JADX INFO: compiled from: CinemaSourceLibrary.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<JSONObject, CinemaChannel> {
        AnonymousClass1(Object obj) {
            super(1, obj, CinemaSourceLibrary.class, "decodeChannel", "decodeChannel(Lorg/json/JSONObject;)Lcom/zcplay/ext/cinema/CinemaChannel;", 0);
        }

        public final CinemaChannel invoke(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "p0");
            return ((CinemaSourceLibrary) this.receiver).decodeChannel(jSONObject);
        }
    }

    private final void save(CinemaSourceSnapshot state) throws Exception {
        Iterator<T> it = state.getSources().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((CinemaSource) it.next()).getChannels().size();
        }
        if (size > 10000) {
            throw new IllegalArgumentException("频道总数超过 10,000，请先移除不使用的源".toString());
        }
        String string = new JSONObject().put("sources", encode(state.getSources(), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourceLibrary$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return CinemaSourceLibrary.save$lambda$22(this.f$0, (CinemaSource) obj);
            }
        })).put("favorites", encode(state.fpFetchFavorites(), new CinemaSourceLibrary$save$payload$2(this))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 8388608) {
            throw new IllegalArgumentException("源列表存储已满，请先移除不使用的源".toString());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            File file = new File(this.target.getParentFile(), this.target.getName() + ".pending");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.getFD().sync();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                    Files.move(file.toPath(), this.target.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                    file.delete();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                file.delete();
                throw th3;
            }
        }
        FileOutputStream fileOutputStreamStartWrite = this.file.startWrite();
        try {
            fileOutputStreamStartWrite.write(bytes);
            this.file.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            this.file.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject save$lambda$22(CinemaSourceLibrary cinemaSourceLibrary, CinemaSource cinemaSource) throws JSONException {
        Intrinsics.checkNotNullParameter(cinemaSource, "it");
        JSONObject jSONObjectPut = new JSONObject().put("id", cinemaSource.getId()).put("name", cinemaSource.getName());
        String strFpFetchPeerUri = cinemaSource.fpFetchPeerUri();
        if (strFpFetchPeerUri == null) {
            strFpFetchPeerUri = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("remoteUrl", strFpFetchPeerUri).put("channels", cinemaSourceLibrary.encode(cinemaSource.getChannels(), new CinemaSourceLibrary$save$payload$1$1(cinemaSourceLibrary)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CinemaChannel decodeChannel(JSONObject obj) throws JSONException {
        JSONObject jSONObject = obj.getJSONObject("headers");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : sequenceAsSequence) {
            linkedHashMap.put(obj2, jSONObject.getString((String) obj2));
        }
        String string = obj.getString("url");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = obj.getString("title");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = obj.getString("group");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new CinemaChannel(string, string2, string3, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject encodeChannel(CinemaChannel channel) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("url", channel.getUrl()).put("title", channel.getTitle()).put("group", channel.getGroup()).put("headers", new JSONObject(channel.getHeaders()));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final <T> List<T> decode(JSONArray jSONArray, Function1<? super JSONObject, ? extends T> function1) throws JSONException {
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            arrayList.add(function1.invoke(jSONObject));
        }
        return arrayList;
    }

    private final <T> JSONArray encode(List<? extends T> list, Function1<? super T, ? extends JSONObject> function1) {
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(function1.invoke(it.next()));
        }
        return jSONArray;
    }
}
