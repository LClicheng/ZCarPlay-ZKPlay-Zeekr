package com.zcplay.ext.cinema;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaPlaylistDocumentDelegate.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"cinemaPlaylistDocumentIntent", "Landroid/content/Intent;", "importCinemaPlaylistDocument", "Lcom/zcplay/ext/cinema/CinemaDocumentImport;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaPlaylistDocumentDelegateKt {
    public static final Intent fpTheaterPlaylistDocumentAct() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    public static final CinemaDocumentImport fpIngestTheaterPlaylistDocument(Context context, Uri uri) throws FileNotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getScheme(), "content")) {
            throw new IllegalArgumentException((CinemaLanguageKt.fpTheaterChinese(context) ? "无法读取此文件" : "Cannot read file").toString());
        }
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                CloseableKt.closeFinally(cursor, (Throwable) null);
                if (string == null) {
                    if (CinemaLanguageKt.fpTheaterChinese(context)) {
                        string = "本地 M3U";
                    } else {
                        string = "Local M3U";
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } else if (CinemaLanguageKt.fpTheaterChinese(context)) {
            string = "本地 M3U";
        } else {
            string = "Local M3U";
        }
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            InputStream inputStream = inputStreamOpenInputStream;
            try {
                CinemaPlaylist cinemaPlaylist = CinemaPlaylistReader.parse$default(CinemaPlaylistReader.INSTANCE, CinemaPlaylistReader.INSTANCE.readText(inputStream), null, 2, null);
                CloseableKt.closeFinally(inputStream, (Throwable) null);
                if (cinemaPlaylist != null) {
                    if (cinemaPlaylist.fpVerifyHls()) {
                        throw new IllegalArgumentException((CinemaLanguageKt.fpTheaterChinese(context) ? "这是 HLS 播放清单，请用「播放链接」打开网络地址" : "This is an HLS playlist. Use Open URL to play the stream.").toString());
                    }
                    if (cinemaPlaylist.getChannels().isEmpty()) {
                        throw new IllegalArgumentException((CinemaLanguageKt.fpTheaterChinese(context) ? "此列表没有可导入的 HTTP / HTTPS 频道" : "No HTTP or HTTPS channels found").toString());
                    }
                    return new CinemaDocumentImport(new CinemaSourceLibrary(context).m102import(string, null, cinemaPlaylist.getChannels()), cinemaPlaylist.getSkipped());
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStream, th3);
                    throw th4;
                }
            }
        }
        throw new IllegalStateException((CinemaLanguageKt.fpTheaterChinese(context) ? "无法读取此文件" : "Cannot read file").toString());
    }
}
