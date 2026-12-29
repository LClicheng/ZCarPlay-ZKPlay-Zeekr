package com.zcplay.ext.megaphone;

import android.media.AudioTrack;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MegaphoneSpeakerSet.kt */
@Metadata(k = MegaphonePrefs.BOOST_MAX, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
final /* synthetic */ class MegaphoneSpeakerSet$Companion$open$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, AudioTrack> {
    MegaphoneSpeakerSet$Companion$open$1(Object obj) {
        super(2, obj, MegaphoneSpeakerSet.Companion.class, "buildTrack", "buildTrack(II)Landroid/media/AudioTrack;", 0);
    }

    public final AudioTrack invoke(int i, int i2) {
        return ((MegaphoneSpeakerSet.Companion) this.receiver).buildTrack(i, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
    }
}
