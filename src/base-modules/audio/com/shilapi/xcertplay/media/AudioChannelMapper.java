package com.shilapi.xcertplay.media;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioChannelMapping.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bJ \u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J \u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioChannelMapper;", "", "<init>", "()V", "STREAM_TYPE_MAIN_HIGH_AUDIO", "", "DEFAULT_NAVIGATION_STREAM_TYPE", "map", "Lcom/shilapi/xcertplay/media/AudioChannelSelection;", "audioType", "", "payloadType", "mode", "Lcom/shilapi/xcertplay/media/AudioChannelMappingMode;", "navigationStreamType", "usesNavigationStream", "", "advanced", "playCallOnSpeaker", "selection", "mapMobileCompatible", "mapAutomotiveBus", "mainHighAudioOrNavigation", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioChannelMapper {
    public static final int DEFAULT_NAVIGATION_STREAM_TYPE = 14;
    public static final AudioChannelMapper INSTANCE = new AudioChannelMapper();
    public static final int STREAM_TYPE_MAIN_HIGH_AUDIO = 102;

    /* JADX INFO: compiled from: AudioChannelMapping.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioChannelMappingMode.values().length];
            try {
                iArr[AudioChannelMappingMode.MOBILE_COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioChannelMappingMode.AUTOMOTIVE_BUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AudioChannelMapper() {
    }

    public static /* synthetic */ AudioChannelSelection map$default(AudioChannelMapper audioChannelMapper, String str, int i, AudioChannelMappingMode audioChannelMappingMode, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 14;
        }
        return audioChannelMapper.map(str, i, audioChannelMappingMode, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final AudioChannelSelection map(String audioType, int payloadType, AudioChannelMappingMode mode, int navigationStreamType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        Intrinsics.checkNotNullParameter(mode, "mode");
        String lowerCase = audioType.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return fpAtlasMobileCompatible(lowerCase, payloadType, navigationStreamType);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return fpAtlasAutomotiveBus(lowerCase, payloadType, navigationStreamType);
    }

    public final boolean fpUsesNavStream(String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "audioType");
        return !z && map$default(this, str, i, AudioChannelMappingMode.MOBILE_COMPATIBLE, 0, 8, null).getChannel() == AudioChannel.NAVIGATION;
    }

    public final AudioChannelSelection fpStreamCallOnOut(AudioChannelSelection audioChannelSelection) {
        Intrinsics.checkNotNullParameter(audioChannelSelection, "selection");
        return audioChannelSelection.getChannel() == AudioChannel.PHONE ? new AudioChannelSelection(AudioChannel.MEDIA, AudioContentType.SPEECH, audioChannelSelection.getStreamType()) : audioChannelSelection;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r7.equals("alert") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        return new com.shilapi.xcertplay.media.AudioChannelSelection(com.shilapi.xcertplay.media.AudioChannel.NAVIGATION, com.shilapi.xcertplay.media.AudioContentType.SPEECH, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r7.equals("compatibility") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r7.equals("default") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.shilapi.xcertplay.media.AudioChannelSelection fpAtlasMobileCompatible(java.lang.String r7, int r8, int r9) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            switch(r0) {
                case -213420651: goto L59;
                case 92899676: goto L46;
                case 103772132: goto L30;
                case 783201304: goto L1a;
                case 1544803905: goto L11;
                case 2009974128: goto L8;
                default: goto L7;
            }
        L7:
            goto L6f
        L8:
            java.lang.String r0 = "compatibility"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L4f
            goto L6f
        L11:
            java.lang.String r0 = "default"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L4f
            goto L6f
        L1a:
            java.lang.String r0 = "telephony"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L23
            goto L6f
        L23:
            com.shilapi.xcertplay.media.AudioChannelSelection r0 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r1 = com.shilapi.xcertplay.media.AudioChannel.PHONE
            com.shilapi.xcertplay.media.AudioContentType r2 = com.shilapi.xcertplay.media.AudioContentType.SPEECH
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L30:
            java.lang.String r0 = "media"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L39
            goto L6f
        L39:
            com.shilapi.xcertplay.media.AudioChannelSelection r0 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r1 = com.shilapi.xcertplay.media.AudioChannel.MEDIA
            com.shilapi.xcertplay.media.AudioContentType r2 = com.shilapi.xcertplay.media.AudioContentType.MUSIC
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L46:
            java.lang.String r0 = "alert"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L4f
            goto L6f
        L4f:
            com.shilapi.xcertplay.media.AudioChannelSelection r7 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r8 = com.shilapi.xcertplay.media.AudioChannel.NAVIGATION
            com.shilapi.xcertplay.media.AudioContentType r0 = com.shilapi.xcertplay.media.AudioContentType.SPEECH
            r7.<init>(r8, r0, r9)
            return r7
        L59:
            java.lang.String r0 = "speechrecognition"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L62
            goto L6f
        L62:
            com.shilapi.xcertplay.media.AudioChannelSelection r0 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r1 = com.shilapi.xcertplay.media.AudioChannel.ASSISTANT
            com.shilapi.xcertplay.media.AudioContentType r2 = com.shilapi.xcertplay.media.AudioContentType.SPEECH
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L6f:
            com.shilapi.xcertplay.media.AudioChannelSelection r7 = r6.fpMainHighSoundOrNav(r8, r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.media.AudioChannelMapper.fpAtlasMobileCompatible(java.lang.String, int, int):com.shilapi.xcertplay.media.AudioChannelSelection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r7.equals("media") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        return new com.shilapi.xcertplay.media.AudioChannelSelection(com.shilapi.xcertplay.media.AudioChannel.MEDIA, com.shilapi.xcertplay.media.AudioContentType.MUSIC, 0, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r7.equals("alert") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        return new com.shilapi.xcertplay.media.AudioChannelSelection(com.shilapi.xcertplay.media.AudioChannel.NAVIGATION, com.shilapi.xcertplay.media.AudioContentType.SPEECH, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r7.equals("compatibility") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r7.equals("default") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.shilapi.xcertplay.media.AudioChannelSelection fpAtlasAutomotiveBus(java.lang.String r7, int r8, int r9) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            switch(r0) {
                case -213420651: goto L59;
                case 92899676: goto L46;
                case 103772132: goto L30;
                case 783201304: goto L1a;
                case 1544803905: goto L11;
                case 2009974128: goto L8;
                default: goto L7;
            }
        L7:
            goto L6f
        L8:
            java.lang.String r0 = "compatibility"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L39
            goto L6f
        L11:
            java.lang.String r0 = "default"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L4f
            goto L6f
        L1a:
            java.lang.String r0 = "telephony"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L23
            goto L6f
        L23:
            com.shilapi.xcertplay.media.AudioChannelSelection r0 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r1 = com.shilapi.xcertplay.media.AudioChannel.PHONE
            com.shilapi.xcertplay.media.AudioContentType r2 = com.shilapi.xcertplay.media.AudioContentType.SPEECH
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L30:
            java.lang.String r0 = "media"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L39
            goto L6f
        L39:
            com.shilapi.xcertplay.media.AudioChannelSelection r0 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r1 = com.shilapi.xcertplay.media.AudioChannel.MEDIA
            com.shilapi.xcertplay.media.AudioContentType r2 = com.shilapi.xcertplay.media.AudioContentType.MUSIC
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L46:
            java.lang.String r0 = "alert"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L4f
            goto L6f
        L4f:
            com.shilapi.xcertplay.media.AudioChannelSelection r7 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r8 = com.shilapi.xcertplay.media.AudioChannel.NAVIGATION
            com.shilapi.xcertplay.media.AudioContentType r0 = com.shilapi.xcertplay.media.AudioContentType.SPEECH
            r7.<init>(r8, r0, r9)
            return r7
        L59:
            java.lang.String r0 = "speechrecognition"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L62
            goto L6f
        L62:
            com.shilapi.xcertplay.media.AudioChannelSelection r0 = new com.shilapi.xcertplay.media.AudioChannelSelection
            com.shilapi.xcertplay.media.AudioChannel r1 = com.shilapi.xcertplay.media.AudioChannel.ASSISTANT
            com.shilapi.xcertplay.media.AudioContentType r2 = com.shilapi.xcertplay.media.AudioContentType.SPEECH
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L6f:
            com.shilapi.xcertplay.media.AudioChannelSelection r7 = r6.fpMainHighSoundOrNav(r8, r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.media.AudioChannelMapper.fpAtlasAutomotiveBus(java.lang.String, int, int):com.shilapi.xcertplay.media.AudioChannelSelection");
    }

    private final AudioChannelSelection fpMainHighSoundOrNav(int i, int i2) {
        if (i == 102) {
            return new AudioChannelSelection(AudioChannel.MEDIA, AudioContentType.MUSIC, 0, 4, null);
        }
        return new AudioChannelSelection(AudioChannel.NAVIGATION, AudioContentType.SPEECH, i2);
    }
}
