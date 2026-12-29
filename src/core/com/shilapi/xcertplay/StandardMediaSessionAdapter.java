package com.shilapi.xcertplay;

/* JADX INFO: compiled from: StandardMediaSessionAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 Ì\u00012\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0004Ë\u0001Ì\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010p\u001a\u0004\u0018\u00010-2\u0006\u0010q\u001a\u00020\u001fH\u0002J\b\u0010r\u001a\u00020\nH\u0002J\u000e\u0010s\u001a\u00020\n2\u0006\u0010t\u001a\u00020\u0019J\u000e\u0010u\u001a\u00020\u00192\u0006\u0010v\u001a\u00020\bJ\u0006\u0010w\u001a\u00020\nJ\u000e\u0010x\u001a\u00020\u00192\u0006\u0010y\u001a\u00020\tJ\u000e\u0010z\u001a\u00020\u00192\u0006\u0010y\u001a\u00020\tJ\u0010\u0010{\u001a\u00020\u00192\b\b\u0002\u0010|\u001a\u00020\u0019J/\u0010}\u001a\u00020\u00192\u0006\u0010y\u001a\u00020\t2\b\b\u0002\u0010~\u001a\u00020\u001f2\b\b\u0002\u0010\u007f\u001a\u00020\u00192\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u0019H\u0002J\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0003\u0010\u0082\u0001J\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010TJ\u0010\u0010\u0084\u0001\u001a\u00020\u00192\u0007\u0010\u0085\u0001\u001a\u00020TJ,\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010\u0085\u0001\u001a\u00020T2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00192\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0019¢\u0006\u0003\u0010\u0089\u0001J\u0012\u0010\u008a\u0001\u001a\u00020\n2\u0007\u0010\u0085\u0001\u001a\u00020TH\u0002J\t\u0010\u008b\u0001\u001a\u00020\u0019H\u0002J\t\u0010\u008c\u0001\u001a\u00020\u0019H\u0002J\t\u0010\u008d\u0001\u001a\u00020\nH\u0002J\u0007\u0010\u008e\u0001\u001a\u00020\u0019J\t\u0010\u008f\u0001\u001a\u00020\u0019H\u0002J\t\u0010\u0090\u0001\u001a\u00020\u0019H\u0002J\u0010\u0010\u0091\u0001\u001a\u00020\u00192\u0007\u0010\u0092\u0001\u001a\u00020\u001fJ\u001c\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u001f2\u000b\b\u0002\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u001f¢\u0006\u0003\u0010\u0095\u0001J\t\u0010\u0096\u0001\u001a\u00020\u0019H\u0016J\u0007\u0010\u0097\u0001\u001a\u00020\nJ\u0010\u0010\u0098\u0001\u001a\u00020\n2\u0007\u0010\u0099\u0001\u001a\u00020\u0019J(\u0010\u009a\u0001\u001a\u00020\n2\t\b\u0002\u0010\u009b\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0099\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u009c\u0001\u001a\u00020\u0019J\u0010\u0010\u009d\u0001\u001a\u00020\n2\u0007\u0010\u009e\u0001\u001a\u00020\tJ\u0013\u0010\u009f\u0001\u001a\u00020\u00192\b\u0010 \u0001\u001a\u00030¡\u0001H\u0016J\t\u0010¢\u0001\u001a\u00020\nH\u0016J\t\u0010£\u0001\u001a\u00020\nH\u0002J\t\u0010¤\u0001\u001a\u00020\nH\u0016J\u0011\u0010¥\u0001\u001a\u00020\n2\u0006\u0010t\u001a\u00020\u0019H\u0016J\t\u0010¦\u0001\u001a\u00020\nH\u0002J\u001c\u0010§\u0001\u001a\u0004\u0018\u00010\b2\t\u0010¨\u0001\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0003\u0010©\u0001J\t\u0010ª\u0001\u001a\u00020\nH\u0002J\t\u0010«\u0001\u001a\u00020\nH\u0002J\u0012\u0010¬\u0001\u001a\u00020\n2\u0007\u0010\u0092\u0001\u001a\u00020\u001fH\u0002J\t\u0010\u00ad\u0001\u001a\u00020\nH\u0002J\u001b\u0010®\u0001\u001a\u00020\n2\u0007\u0010¯\u0001\u001a\u00020\b2\u0007\u0010°\u0001\u001a\u00020\u001fH\u0002J\t\u0010±\u0001\u001a\u00020\nH\u0002J$\u0010²\u0001\u001a\u00020\n2\u0007\u0010\u0092\u0001\u001a\u00020\u001f2\u0007\u0010³\u0001\u001a\u00020\u001f2\u0007\u0010´\u0001\u001a\u00020\u001fH\u0002J\u001b\u0010µ\u0001\u001a\u00020\n2\u0007\u0010¶\u0001\u001a\u00020\u001f2\u0007\u0010°\u0001\u001a\u00020\u001fH\u0002J\u0010\u0010·\u0001\u001a\u00020\n2\u0007\u0010¸\u0001\u001a\u00020\u0019J\u0014\u0010¹\u0001\u001a\u00020\n2\t\b\u0002\u0010º\u0001\u001a\u00020\u0019H\u0002J!\u0010»\u0001\u001a\u00020\n2\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u001f2\u0007\u0010½\u0001\u001a\u00020\u001f¢\u0006\u0003\u0010¾\u0001J\u0019\u0010¿\u0001\u001a\u00020\n2\u0007\u0010À\u0001\u001a\u00020\t2\u0007\u0010Á\u0001\u001a\u00020\tJ\u001d\u0010¿\u0001\u001a\u00020\n2\b\u0010Â\u0001\u001a\u00030Ã\u00012\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Å\u0001J\u0007\u0010Æ\u0001\u001a\u00020\nJ\u0011\u0010Ç\u0001\u001a\u00020\n2\b\u0010È\u0001\u001a\u00030É\u0001J\t\u0010Ê\u0001\u001a\u00020\nH\u0016R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0013*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`3X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020-0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010A\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010BR\u0012\u0010C\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010BR\u000e\u0010D\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u000e\u0010K\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010U\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010VR\u000e\u0010W\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Z\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010BR\u000e\u0010[\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010`\u001a\u00020aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0014\u0010d\u001a\u00020eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u000e\u0010h\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010i\u001a\u00020\u00198@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\"\u0010m\u001a\u0004\u0018\u00010-2\b\u0010l\u001a\u0004\u0018\u00010-@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bn\u0010o¨\u0006Í\u0001"}, d2 = {"Lcom/shilapi/xcertplay/StandardMediaSessionAdapter;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/shilapi/xcertplay/media/NavigationFocusOwner;", "context", "Landroid/content/Context;", "command", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "focusChanged", "Lkotlin/Function1;", "sourceType", "onVoiceMediaResume", "Lkotlin/Function0;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function0;)V", "app", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "audio", "Landroid/media/AudioManager;", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "focusHeld", "interrupted", "ducked", "lastFocusChange", "lastFocusChangeAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "priorityVoiceActive", "priorityVoicePreparingUntil", "priorityVoiceRecoveryPending", "voiceEndedDuringPendingLoss", "permanentLossPending", "revision", "focusRequestId", "nextFocusRequestId", "navigationActive", "navigationRequesting", "musicRequesting", "navigationEndPending", "cachedNavigationRequest", "Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat;", "cachedNavigationRequestId", "navigationFocusHeld", "navigationRestoreTasks", "Ljava/util/ArrayList;", "Ljava/lang/Runnable;", "Lkotlin/collections/ArrayList;", "retainedMusicRequest", "retainedMusicId", "retainedMusicWasHeld", "retainedMusicInvalidated", "retainedMusicWasPlaying", "mediaPcmActive", "retainedMediaPcmActive", "resumeMediaAfterNavigation", "delayedPreviousRequest", "registeredFocusRequests", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "playing", "bufferedPhonePaused", "mediaHandoffStartedAt", "Ljava/lang/Long;", "mediaHandoffExpiresAt", "mediaHandoffRequireConfirmedSelf", "mediaHandoffId", "systemVoiceOrCallActiveOverrideForTest", "getSystemVoiceOrCallActiveOverrideForTest$common", "()Lkotlin/jvm/functions/Function0;", "setSystemVoiceOrCallActiveOverrideForTest$common", "(Lkotlin/jvm/functions/Function0;)V", "mediaHandoffRecoveryUsed", "postHandoffRecoveryUsed", "postHandoffRecoveryTask", "transientLossRecoveryTask", "transientLossRecoveryAttempts", "requestingHandoffRecovery", "requestingTransientWatchdog", "restoringAfterNavigation", "handoffLoss", "Lcom/shilapi/xcertplay/StandardMediaSessionAdapter$MusicHandoffLoss;", "handoffOwner", "Ljava/lang/Boolean;", "handoffOwnerConfirmed", "focusLossDeadline", "sourceCheckRequired", "focusPauseRevision", "musicLeaseWasPaused", "position", "updatedAt", "metadata", "Landroid/support/v4/media/MediaMetadataCompat;", "mediaButtonPendingIntent", "Landroid/app/PendingIntent;", "getMediaButtonPendingIntent$common", "()Landroid/app/PendingIntent;", "session", "Landroid/support/v4/media/session/MediaSessionCompat;", "getSession$common", "()Landroid/support/v4/media/session/MediaSessionCompat;", "focusEnabled", "navigationFocusSupported", "getNavigationFocusSupported$common", "()Z", "value", "focusRequest", "getFocusRequest$common", "()Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat;", "newFocusRequest", "id", "syncAudioCoexistenceBridge", "onMediaPcmActivity", "active", "onBufferedMediaRate", "rate", "onExplicitPause", "onBufferedMediaTransition", "reason", "onAudioTrackReleasing", "onMediaPlaybackStarting", "firstPcm", "startMusicHandoff", "windowMillis", "requireConfirmedSelf", "replaceConsumed", "currentMusicHandoff", "()Ljava/lang/Long;", "pendingMusicHandoffLoss", "isMusicHandoffLossCurrent", "loss", "confirmMusicHandoffOwner", "ownsSource", "confirmed", "(Lcom/shilapi/xcertplay/StandardMediaSessionAdapter$MusicHandoffLoss;Ljava/lang/Boolean;Z)V", "tryRecoverMusicHandoff", "isSystemVoiceOrCallActive", "musicBlockedByVoice", "cancelDelayedMusicRequest", "canDispatchFocusPause", "voiceOwnsPause", "staleDeferredNavigationEnd", "isPhoneResumeCheckCurrent", "expectedRevision", "onPhoneResume", "verifiedRevision", "(Ljava/lang/Long;)Ljava/lang/Long;", "isNavigationFocusActive", "onPhoneResumeWithoutVendorCheck", "requestFocusFromPlay", "newPlayback", "requestFocus", "explicitResume", "recoverInterruptedPlayback", "recoverMutedMusic", "source", "beginNavigationFocus", "attributes", "Landroid/media/AudioAttributes;", "endNavigationFocus", "restoreMusicAfterNavigation", "onPriorityVoicePreparing", "onPriorityVoiceChanged", "abandonNavigationFocus", "abandonFocusRequest", "request", "(Lcom/shilapi/xcertplay/compat/AudioFocusRequestCompat;)Ljava/lang/Integer;", "cancelNavigationRestoreRetries", "cancelTransientLossRecovery", "scheduleTransientLossRecovery", "scheduleNavigationRestoreRetries", "onFocusChanged", "change", "requestId", "cancelPostHandoffRecovery", "schedulePostHandoffRecovery", "handoffId", "delayMillis", "finishFocusLoss", "eventRevision", "setPlayingState", "isPlaying", "publishSourceStatus", "connected", "updatePosition", "millis", "timestamp", "(Ljava/lang/Long;J)V", "updateMetadata", "title", "artist", "info", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "artwork", "Landroid/graphics/Bitmap;", "refresh", "handleMediaButton", "intent", "Landroid/content/Intent;", "close", "MusicHandoffLoss", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StandardMediaSessionAdapter implements java.lang.AutoCloseable, com.shilapi.xcertplay.media.NavigationFocusOwner {

    @java.lang.Deprecated
    public static final long HANDOFF_OWNER_CONFIRM_MAX_MILLIS = 800;

    @java.lang.Deprecated
    public static final long LATE_HANDOFF_MAX_MILLIS = 650;

    @java.lang.Deprecated
    public static final long LOSS_CONFIRM_MILLIS = 350;

    @java.lang.Deprecated
    public static final long MUSIC_HANDOFF_WINDOW_MILLIS = 2000;

    @java.lang.Deprecated
    public static final long MUTED_RECOVERY_MILLIS = 3000;

    @java.lang.Deprecated
    public static final long OWNER_CONFIRM_GRACE_MILLIS = 250;

    @java.lang.Deprecated
    public static final long POST_HANDOFF_MIN_DELAY_MILLIS = 500;

    @java.lang.Deprecated
    public static final long POST_HANDOFF_SETTLE_MARGIN_MILLIS = 100;

    @java.lang.Deprecated
    public static final long TRACK_RELEASE_HANDOFF_WINDOW_MILLIS = 600;

    @java.lang.Deprecated
    public static final long TRANSIENT_LOSS_RECOVERY_MIN_MUTED_MS = 5500;

    @java.lang.Deprecated
    public static final long VOICE_SETUP_GRACE_MILLIS = 1500;
    private final android.content.Context app;
    private final android.media.AudioManager audio;
    private boolean bufferedPhonePaused;
    private com.shilapi.xcertplay.compat.AudioFocusRequestCompat cachedNavigationRequest;
    private long cachedNavigationRequestId;
    private volatile boolean closed;
    private final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> command;
    private com.shilapi.xcertplay.compat.AudioFocusRequestCompat delayedPreviousRequest;
    private boolean ducked;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> focusChanged;
    private final boolean focusEnabled;
    private boolean focusHeld;
    private long focusLossDeadline;
    private java.lang.Long focusPauseRevision;
    private com.shilapi.xcertplay.compat.AudioFocusRequestCompat focusRequest;
    private long focusRequestId;
    private com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss handoffLoss;
    private java.lang.Boolean handoffOwner;
    private boolean handoffOwnerConfirmed;
    private boolean interrupted;
    private int lastFocusChange;
    private long lastFocusChangeAt;
    private final android.os.Handler main;
    private final android.app.PendingIntent mediaButtonPendingIntent;
    private java.lang.Long mediaHandoffExpiresAt;
    private long mediaHandoffId;
    private boolean mediaHandoffRecoveryUsed;
    private boolean mediaHandoffRequireConfirmedSelf;
    private java.lang.Long mediaHandoffStartedAt;
    private boolean mediaPcmActive;
    private android.support.v4.media.MediaMetadataCompat metadata;
    private boolean musicLeaseWasPaused;
    private boolean musicRequesting;
    private boolean navigationActive;
    private boolean navigationEndPending;
    private boolean navigationFocusHeld;
    private boolean navigationRequesting;
    private final java.util.ArrayList<java.lang.Runnable> navigationRestoreTasks;
    private long nextFocusRequestId;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onVoiceMediaResume;
    private boolean permanentLossPending;
    private boolean playing;
    private long position;
    private java.lang.Runnable postHandoffRecoveryTask;
    private boolean postHandoffRecoveryUsed;
    private boolean priorityVoiceActive;
    private long priorityVoicePreparingUntil;
    private boolean priorityVoiceRecoveryPending;
    private final java.util.Set<com.shilapi.xcertplay.compat.AudioFocusRequestCompat> registeredFocusRequests;
    private boolean requestingHandoffRecovery;
    private boolean requestingTransientWatchdog;
    private boolean restoringAfterNavigation;
    private boolean resumeMediaAfterNavigation;
    private boolean retainedMediaPcmActive;
    private long retainedMusicId;
    private boolean retainedMusicInvalidated;
    private com.shilapi.xcertplay.compat.AudioFocusRequestCompat retainedMusicRequest;
    private boolean retainedMusicWasHeld;
    private boolean retainedMusicWasPlaying;
    private long revision;
    private final android.support.v4.media.session.MediaSessionCompat session;
    private boolean sourceCheckRequired;
    private final int sourceType;
    private volatile kotlin.jvm.functions.Function0<java.lang.Boolean> systemVoiceOrCallActiveOverrideForTest;
    private int transientLossRecoveryAttempts;
    private java.lang.Runnable transientLossRecoveryTask;
    private long updatedAt;
    private boolean voiceEndedDuringPendingLoss;
    private static final com.shilapi.xcertplay.StandardMediaSessionAdapter.Companion Companion = new com.shilapi.xcertplay.StandardMediaSessionAdapter.Companion(null);
    private static final long[] TRANSIENT_LOSS_RECOVERY_DELAYS_MS = {com.shilapi.xcertplay.LrcParser.MIN_SPAN_MILLIS, com.shilapi.xcertplay.transport.BluetoothLinkCheck.SILENCE_MILLIS, 24000};

    /* JADX WARN: Code duplicated, block: B:11:0x00d9  */
    /* JADX WARN: Multi-variable type inference failed */
    public StandardMediaSessionAdapter(android.content.Context context, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> function2, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function1, int i, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "command");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "focusChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onVoiceMediaResume");
        this.command = function2;
        this.focusChanged = function1;
        this.sourceType = i;
        this.onVoiceMediaResume = function0;
        android.content.Context applicationContext = context.getApplicationContext();
        this.app = applicationContext;
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.main = handler;
        this.audio = (android.media.AudioManager) applicationContext.getSystemService(android.media.AudioManager.class);
        this.navigationRestoreTasks = new java.util.ArrayList<>();
        this.registeredFocusRequests = new java.util.LinkedHashSet();
        this.position = -1L;
        this.updatedAt = android.os.SystemClock.elapsedRealtime();
        android.app.PendingIntent broadcast = android.app.PendingIntent.getBroadcast(applicationContext, 0, new android.content.Intent("android.intent.action.MEDIA_BUTTON").setComponent(new android.content.ComponentName(applicationContext, (java.lang.Class<?>) com.shilapi.xcertplay.CarPlayMediaButtonReceiver.class)), (android.os.Build.VERSION.SDK_INT >= 31 ? 33554432 : 0) | 134217728);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        this.mediaButtonPendingIntent = broadcast;
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = new android.support.v4.media.session.MediaSessionCompat(applicationContext, "ZCarPlay CarPlay", new android.content.ComponentName(applicationContext, (java.lang.Class<?>) com.shilapi.xcertplay.CarPlayMediaButtonReceiver.class), broadcast);
        mediaSessionCompat.setMediaButtonReceiver(broadcast);
        mediaSessionCompat.setFlags(3);
        mediaSessionCompat.setCallback(new com.shilapi.xcertplay.CarPlayMediaCallback(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.StandardMediaSessionAdapter.session$lambda$4$lambda$1((java.lang.String) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.StandardMediaSessionAdapter.session$lambda$4$lambda$2(this.f$0, (java.lang.String) obj, (android.os.Bundle) obj2));
            }
        }, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.StandardMediaSessionAdapter.session$lambda$4$lambda$3(this.f$0, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2);
            }
        }), handler);
        mediaSessionCompat.setActive(true);
        this.session = mediaSessionCompat;
        com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "app");
        if (airPlayPersistence.fpPullSoundSelEnabled(applicationContext)) {
            com.shilapi.xcertplay.AirPlayPersistence airPlayPersistence2 = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "app");
            if (airPlayPersistence2.fpPullSuspendMediaTokSoundSel(applicationContext)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        this.focusEnabled = z;
        this.focusRequest = fpNewSelReq(this.focusRequestId);
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard", "active focusEnabled=" + (this.focusRequest != null) + " source=" + i, null, 4, null);
        fpAssignPlayingPhase(false);
        fpPatchMetadata(new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null), null);
        publishSourceStatus$default(this, false, 1, null);
    }

    public /* synthetic */ StandardMediaSessionAdapter(android.content.Context context, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.functions.Function0 function0, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function2, function1, (i2 & 8) != 0 ? com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.loadZeekrMediaSource(context) : i, (i2 & 16) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda14
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function0);
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getSystemVoiceOrCallActiveOverrideForTest$common() {
        return this.systemVoiceOrCallActiveOverrideForTest;
    }

    public final void setSystemVoiceOrCallActiveOverrideForTest$common(kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        this.systemVoiceOrCallActiveOverrideForTest = function0;
    }

    /* JADX INFO: compiled from: StandardMediaSessionAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/StandardMediaSessionAdapter$MusicHandoffLoss;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "revision", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requestId", "handoffId", "<init>", "(JJJ)V", "getRevision", "()J", "getRequestId", "getHandoffId", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MusicHandoffLoss {
        private final long handoffId;
        private final long requestId;
        private final long revision;

        public static /* synthetic */ com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss copy$default(com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss, long j, long j2, long j3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                j = musicHandoffLoss.revision;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = musicHandoffLoss.requestId;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = musicHandoffLoss.handoffId;
            }
            return musicHandoffLoss.copy(j4, j5, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getRevision() {
            return this.revision;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getRequestId() {
            return this.requestId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getHandoffId() {
            return this.handoffId;
        }

        public final com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss copy(long revision, long requestId, long handoffId) {
            return new com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss(revision, requestId, handoffId);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss)) {
                return false;
            }
            com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss = (com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss) other;
            return this.revision == musicHandoffLoss.revision && this.requestId == musicHandoffLoss.requestId && this.handoffId == musicHandoffLoss.handoffId;
        }

        public int hashCode() {
            return (((java.lang.Long.hashCode(this.revision) * 31) + java.lang.Long.hashCode(this.requestId)) * 31) + java.lang.Long.hashCode(this.handoffId);
        }

        public java.lang.String toString() {
            return "MusicHandoffLoss(revision=" + this.revision + ", requestId=" + this.requestId + ", handoffId=" + this.handoffId + ")";
        }

        public MusicHandoffLoss(long j, long j2, long j3) {
            this.revision = j;
            this.requestId = j2;
            this.handoffId = j3;
        }

        public final long fpFetchHandoffUid() {
            return this.handoffId;
        }

        public final long getRequestId() {
            return this.requestId;
        }

        public final long getRevision() {
            return this.revision;
        }
    }

    /* JADX INFO: renamed from: getMediaButtonPendingIntent$common, reason: from getter */
    public final android.app.PendingIntent getMediaButtonPendingIntent() {
        return this.mediaButtonPendingIntent;
    }

    /* JADX INFO: renamed from: getSession$common, reason: from getter */
    public final android.support.v4.media.session.MediaSessionCompat getSession() {
        return this.session;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit session$lambda$4$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.WheelKeyLog.note$default(com.shilapi.xcertplay.WheelKeyLog.INSTANCE, "media key " + str + " not used by CarPlay", 0L, 2, (java.lang.Object) null);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean session$lambda$4$lambda$2(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, java.lang.String str, android.os.Bundle bundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "action");
        if (standardMediaSessionAdapter.closed) {
            return false;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, "requestUpdateAppStatus")) {
            standardMediaSessionAdapter.refresh();
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "onSourceSelected")) {
            return false;
        }
        standardMediaSessionAdapter.command.invoke(1, "source-select");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit session$lambda$4$lambda$3(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "source");
        if (!standardMediaSessionAdapter.closed) {
            standardMediaSessionAdapter.command.invoke(java.lang.Integer.valueOf(i), str);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getNavigationFocusSupported$common, reason: from getter */
    public final boolean getFocusEnabled() {
        return this.focusEnabled;
    }

    /* JADX INFO: renamed from: getFocusRequest$common, reason: from getter */
    public final com.shilapi.xcertplay.compat.AudioFocusRequestCompat getFocusRequest() {
        return this.focusRequest;
    }

    private final com.shilapi.xcertplay.compat.AudioFocusRequestCompat fpNewSelReq(final long j) {
        if (!this.focusEnabled) {
            return null;
        }
        android.media.AudioAttributes audioAttributesBuild = new android.media.AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        return new com.shilapi.xcertplay.compat.AudioFocusRequestCompat(1, audioAttributesBuild, new android.media.AudioManager.OnAudioFocusChangeListener() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda12
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                this.f$0.onFocusChanged(i, j);
            }
        }, this.main, true, true);
    }

    private final void fpReconcileSoundCoexistenceRelay() {
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.carPlayMediaActive = !this.closed && (this.playing || this.mediaPcmActive || this.resumeMediaAfterNavigation || this.musicRequesting);
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge2 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.carPlayNavigationActive = !this.closed && (this.navigationRequesting || this.navigationActive);
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge3 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.carPlayPriorityVoiceActive = !this.closed && this.priorityVoiceActive;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000b  */
    public final synchronized void onMediaPcmActivity(boolean active) {
        boolean z;
        if (active) {
            try {
                if (this.bufferedPhonePaused) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        if (z == this.mediaPcmActive) {
            return;
        }
        this.mediaPcmActive = z;
        fpReconcileSoundCoexistenceRelay();
        if (z && this.handoffOwnerConfirmed && this.permanentLossPending) {
            final com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss = this.handoffLoss;
            if (musicHandoffLoss == null) {
            } else {
                this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.StandardMediaSessionAdapter.onMediaPcmActivity$lambda$7(this.f$0, musicHandoffLoss);
                    }
                });
            }
        } else if (z && this.interrupted && !this.permanentLossPending && !this.priorityVoiceActive && ((!this.navigationActive || this.navigationEndPending) && this.transientLossRecoveryTask == null)) {
            fpQueueTransientLossRescue(this.revision);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaPcmActivity$lambda$7(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss) {
        synchronized (standardMediaSessionAdapter) {
            standardMediaSessionAdapter.fpAttemptRestoreTrackHandoff(musicHandoffLoss);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final synchronized boolean onBufferedMediaRate(int rate) {
        boolean z = false;
        if (this.closed || rate < 0 || rate >= 2) {
            return false;
        }
        boolean z2 = rate == 0;
        boolean z3 = this.bufferedPhonePaused != z2;
        this.bufferedPhonePaused = z2;
        if (z2 || z3) {
            this.revision++;
            this.permanentLossPending = false;
            this.handoffLoss = null;
        }
        if (z2) {
            this.mediaPcmActive = false;
            this.retainedMediaPcmActive = false;
            this.resumeMediaAfterNavigation = false;
            this.mediaHandoffStartedAt = null;
            this.mediaHandoffExpiresAt = null;
            this.mediaHandoffRequireConfirmedSelf = false;
            fpAbortEnqueueHandoffRescue();
            fpAbortTransientLossRescue();
            fpAbortNavRecoverRetries();
            fpAbortDelayedTrackReq();
            fpReconcileSoundCoexistenceRelay();
        }
        if (z3 || z2) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "buffered-rate", "rate=" + rate, null, 4, null);
        }
        if (z3 && !z2) {
            z = true;
        }
        return z;
    }

    public final synchronized void onExplicitPause() {
        this.musicLeaseWasPaused = true;
        this.revision++;
        this.permanentLossPending = false;
        this.handoffLoss = null;
        this.mediaHandoffStartedAt = null;
        this.mediaHandoffExpiresAt = null;
        this.mediaHandoffRequireConfirmedSelf = false;
        this.mediaHandoffRecoveryUsed = false;
        this.postHandoffRecoveryUsed = false;
        fpAbortEnqueueHandoffRescue();
        fpAbortTransientLossRescue();
        this.mediaPcmActive = false;
        this.retainedMediaPcmActive = false;
        this.resumeMediaAfterNavigation = false;
        fpAbortNavRecoverRetries();
        fpAbortDelayedTrackReq();
        fpReconcileSoundCoexistenceRelay();
    }

    public final synchronized boolean onBufferedMediaTransition(java.lang.String reason) throws java.lang.Throwable {
        try {
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
                if (!this.closed && !this.bufferedPhonePaused) {
                    this.mediaPcmActive = false;
                    fpReconcileSoundCoexistenceRelay();
                    return startMusicHandoff$default(this, reason, 0L, false, false, 14, null);
                }
                return false;
            } catch (java.lang.Throwable th) {
                th = th;
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    public final synchronized boolean onAudioTrackReleasing(java.lang.String reason) throws java.lang.Throwable {
        java.lang.Throwable th;
        try {
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
                if (!this.closed && this.focusEnabled && !this.bufferedPhonePaused) {
                    if (this.focusHeld && !this.interrupted && !this.permanentLossPending && !this.sourceCheckRequired) {
                        if (!this.playing) {
                            try {
                                if (!this.mediaPcmActive) {
                                    return false;
                                }
                            } catch (java.lang.Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        if (!this.navigationRequesting && !this.navigationActive) {
                            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                            if (this.priorityVoiceActive || jElapsedRealtime < this.priorityVoicePreparingUntil || com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive() || fpVerifySysSpeechOrCallLive()) {
                                return false;
                            }
                            return fpLaunchTrackHandoff(reason, 600L, true, true);
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            } catch (java.lang.Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            th = th4;
        }
    }

    public static /* synthetic */ boolean onMediaPlaybackStarting$default(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return standardMediaSessionAdapter.onMediaPlaybackStarting(z);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:37:0x0048
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final synchronized boolean onMediaPlaybackStarting(boolean r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.closed     // Catch: java.lang.Throwable -> L43
            r1 = 0
            if (r0 != 0) goto L40
            if (r10 == 0) goto L15
            boolean r0 = r9.bufferedPhonePaused     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L40
            boolean r0 = r9.mediaPcmActive     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L15
            goto L40
        L11:
            r0 = move-exception
            r10 = r0
            r2 = r9
            goto L46
        L15:
            if (r10 != 0) goto L26
            boolean r0 = r9.bufferedPhonePaused     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L26
            r9.bufferedPhonePaused = r1     // Catch: java.lang.Throwable -> L11
            r9.permanentLossPending = r1     // Catch: java.lang.Throwable -> L11
            long r0 = r9.revision     // Catch: java.lang.Throwable -> L11
            r2 = 1
            long r0 = r0 + r2
            r9.revision = r0     // Catch: java.lang.Throwable -> L11
        L26:
            if (r10 == 0) goto L2b
            java.lang.String r10 = "first-pcm"
            goto L2d
        L2b:
            java.lang.String r10 = "renderer-start"
        L2d:
            r2 = r10
            r7 = 14
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            boolean r10 = startMusicHandoff$default(r1, r2, r3, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3d
            r2 = r1
            monitor-exit(r9)
            return r10
        L3d:
            r0 = move-exception
            r2 = r1
            goto L45
        L40:
            r2 = r9
            monitor-exit(r9)
            return r1
        L43:
            r0 = move-exception
            r2 = r9
        L45:
            r10 = r0
        L46:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L48
            throw r10
        L48:
            r0 = move-exception
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.StandardMediaSessionAdapter.onMediaPlaybackStarting(boolean):boolean");
    }

    static /* synthetic */ boolean startMusicHandoff$default(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, java.lang.String str, long j, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 2000;
        }
        return standardMediaSessionAdapter.fpLaunchTrackHandoff(str, j, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }

    private final boolean fpLaunchTrackHandoff(java.lang.String str, long j, boolean z, boolean z2) {
        long jLongValue;
        long jLongValue2;
        if (!this.focusEnabled) {
            return false;
        }
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (fpActiveTrackHandoff() == null || (z2 && this.mediaHandoffRecoveryUsed)) {
            this.mediaHandoffStartedAt = java.lang.Long.valueOf(jElapsedRealtime);
            this.mediaHandoffExpiresAt = java.lang.Long.valueOf(jElapsedRealtime + j);
            this.mediaHandoffRequireConfirmedSelf = z;
            this.mediaHandoffId++;
            this.mediaHandoffRecoveryUsed = false;
            this.postHandoffRecoveryUsed = false;
            fpAbortEnqueueHandoffRescue();
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "music-handoff", "id=" + this.mediaHandoffId + " start=" + str, null, 4, null);
        } else if (z2) {
            long j2 = jElapsedRealtime + j;
            java.lang.Long l = this.mediaHandoffExpiresAt;
            if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                java.lang.Long l2 = this.mediaHandoffStartedAt;
                jLongValue2 = 2000 + (l2 != null ? l2.longValue() : jElapsedRealtime);
            }
            if (j2 > jLongValue2) {
                this.mediaHandoffExpiresAt = java.lang.Long.valueOf(j2);
            }
        } else if (this.mediaHandoffRequireConfirmedSelf && !z) {
            long j3 = jElapsedRealtime + j;
            java.lang.Long l3 = this.mediaHandoffExpiresAt;
            if (l3 != null) {
                jLongValue = l3.longValue();
            } else {
                java.lang.Long l4 = this.mediaHandoffStartedAt;
                jLongValue = 2000 + (l4 != null ? l4.longValue() : jElapsedRealtime);
            }
            if (j3 > jLongValue) {
                this.mediaHandoffExpiresAt = java.lang.Long.valueOf(j3);
            }
            this.mediaHandoffRequireConfirmedSelf = false;
        }
        if (!this.permanentLossPending || this.handoffLoss != null || jElapsedRealtime >= this.focusLossDeadline) {
            return false;
        }
        this.handoffLoss = new com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss(this.revision, this.focusRequestId, this.mediaHandoffId);
        this.focusLossDeadline = java.lang.Math.min(jElapsedRealtime + 350, this.lastFocusChangeAt + 650);
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "music-handoff", "id=" + this.mediaHandoffId + " late=" + str + " request=" + this.focusRequestId, null, 4, null);
        return true;
    }

    private final java.lang.Long fpActiveTrackHandoff() {
        java.lang.Long l = this.mediaHandoffStartedAt;
        if (l != null) {
            long jLongValue = l.longValue();
            java.lang.Long l2 = this.mediaHandoffExpiresAt;
            long jLongValue2 = l2 != null ? l2.longValue() : 2000 + jLongValue;
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            java.lang.Long lValueOf = java.lang.Long.valueOf(this.mediaHandoffId);
            lValueOf.longValue();
            if (jLongValue <= jElapsedRealtime && jElapsedRealtime <= jLongValue2) {
                return lValueOf;
            }
        }
        return null;
    }

    public final synchronized com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss fpQueuedTrackHandoffLoss() {
        com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss = null;
        if (!this.closed && !this.bufferedPhonePaused && this.permanentLossPending && !this.focusHeld) {
            com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss2 = this.handoffLoss;
            if (musicHandoffLoss2 != null && musicHandoffLoss2.getRevision() == this.revision && musicHandoffLoss2.getRequestId() == this.focusRequestId) {
                musicHandoffLoss = musicHandoffLoss2;
            }
            return musicHandoffLoss;
        }
        return null;
    }

    public final synchronized boolean fpVerifyTrackHandoffLossActive(com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(musicHandoffLoss, "loss");
        return kotlin.jvm.internal.Intrinsics.areEqual(fpQueuedTrackHandoffLoss(), musicHandoffLoss);
    }

    public static /* synthetic */ void confirmMusicHandoffOwner$default(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss, java.lang.Boolean bool, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        standardMediaSessionAdapter.fpConfirmTrackHandoffOwner(musicHandoffLoss, bool, z);
    }

    public final void fpConfirmTrackHandoffOwner(final com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss, final java.lang.Boolean bool, final boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(musicHandoffLoss, "loss");
        this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.StandardMediaSessionAdapter.confirmMusicHandoffOwner$lambda$11(this.f$0, musicHandoffLoss, bool, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmMusicHandoffOwner$lambda$11(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss, java.lang.Boolean bool, boolean z) {
        synchronized (standardMediaSessionAdapter) {
            if (standardMediaSessionAdapter.fpVerifyTrackHandoffLossActive(musicHandoffLoss)) {
                standardMediaSessionAdapter.handoffOwner = bool;
                standardMediaSessionAdapter.handoffOwnerConfirmed = kotlin.jvm.internal.Intrinsics.areEqual(bool, true) && z;
                if (kotlin.jvm.internal.Intrinsics.areEqual(bool, true) && !z) {
                    long jMin = java.lang.Math.min(java.lang.Math.max(standardMediaSessionAdapter.focusLossDeadline, android.os.SystemClock.elapsedRealtime() + 250), standardMediaSessionAdapter.lastFocusChangeAt + 800);
                    if (jMin > standardMediaSessionAdapter.focusLossDeadline) {
                        standardMediaSessionAdapter.focusLossDeadline = jMin;
                    }
                } else if (kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
                    standardMediaSessionAdapter.focusLossDeadline = java.lang.Math.min(standardMediaSessionAdapter.focusLossDeadline, standardMediaSessionAdapter.lastFocusChangeAt + 350);
                }
                standardMediaSessionAdapter.fpAttemptRestoreTrackHandoff(musicHandoffLoss);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpAttemptRestoreTrackHandoff(com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss) {
        if (fpVerifyTrackHandoffLossActive(musicHandoffLoss) && this.handoffOwnerConfirmed && this.mediaPcmActive) {
            java.lang.Long lFpActiveTrackHandoff = fpActiveTrackHandoff();
            long jFpFetchHandoffUid = musicHandoffLoss.fpFetchHandoffUid();
            if (lFpActiveTrackHandoff != null && lFpActiveTrackHandoff.longValue() == jFpFetchHandoffUid && !this.mediaHandoffRecoveryUsed && !fpTrackBlockedBySpeech() && !fpVerifySysSpeechOrCallLive()) {
                this.mediaHandoffRecoveryUsed = true;
                this.requestingHandoffRecovery = true;
                try {
                    requestFocus$default(this, true, true, false, 4, null);
                    this.requestingHandoffRecovery = false;
                    com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics = com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE;
                    long jFpFetchHandoffUid2 = musicHandoffLoss.fpFetchHandoffUid();
                    java.lang.String str = this.focusHeld ? "granted" : "denied";
                    com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "music-handoff", "id=" + jFpFetchHandoffUid2 + " owner=self recovery=" + str + " request=" + this.focusRequestId, null, 4, null);
                } catch (java.lang.Throwable th) {
                    this.requestingHandoffRecovery = false;
                    throw th;
                }
            }
        }
    }

    private final boolean fpVerifySysSpeechOrCallLive() {
        java.lang.Object obj;
        java.lang.Object obj2;
        boolean z;
        kotlin.jvm.functions.Function0<java.lang.Boolean> function0 = this.systemVoiceOrCallActiveOverrideForTest;
        if (function0 != null) {
            return ((java.lang.Boolean) function0.invoke()).booleanValue();
        }
        android.media.AudioManager audioManager = this.audio;
        if (audioManager == null) {
            return false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter = this;
            int mode = audioManager.getMode();
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(mode == 2 || mode == 3 || mode == 1));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((java.lang.Boolean) obj).booleanValue()) {
            return true;
        }
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter2 = this;
                java.util.List<android.media.AudioPlaybackConfiguration> activePlaybackConfigurations = audioManager.getActivePlaybackConfigurations();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(activePlaybackConfigurations, "getActivePlaybackConfigurations(...)");
                java.util.List<android.media.AudioPlaybackConfiguration> list = activePlaybackConfigurations;
                if ((list instanceof java.util.Collection) && list.isEmpty()) {
                    z = false;
                } else {
                    java.util.Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            android.media.AudioAttributes audioAttributes = ((android.media.AudioPlaybackConfiguration) it.next()).getAudioAttributes();
                            java.lang.Integer numValueOf = audioAttributes != null ? java.lang.Integer.valueOf(audioAttributes.getUsage()) : null;
                            if (numValueOf == null || numValueOf.intValue() != 2) {
                                if (numValueOf == null || numValueOf.intValue() != 3) {
                                    if (numValueOf == null || numValueOf.intValue() != 16) {
                                        if (numValueOf != null && numValueOf.intValue() == 6) {
                                        }
                                    }
                                }
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
                obj2 = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            if (((java.lang.Boolean) obj2).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private final boolean fpTrackBlockedBySpeech() {
        com.shilapi.xcertplay.media.NavigationPlaybackSnapshot navigationPlaybackSnapshotSnapshot = com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot();
        if (this.priorityVoiceActive || this.navigationRequesting) {
            return true;
        }
        return (this.navigationActive && !this.navigationEndPending) || navigationPlaybackSnapshotSnapshot.getActive() || navigationPlaybackSnapshotSnapshot.getPriorityVoiceActive();
    }

    private final void fpAbortDelayedTrackReq() {
        final com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.delayedPreviousRequest;
        if (audioFocusRequestCompat == null || this.navigationRequesting || this.navigationActive) {
            return;
        }
        final com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat2 = this.focusRequest;
        this.delayedPreviousRequest = null;
        long j = this.nextFocusRequestId + 1;
        this.nextFocusRequestId = j;
        this.focusRequestId = j;
        this.focusRequest = fpNewSelReq(j);
        this.interrupted = false;
        this.focusHeld = false;
        this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.StandardMediaSessionAdapter.cancelDelayedMusicRequest$lambda$17(this.f$0, audioFocusRequestCompat2, audioFocusRequestCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancelDelayedMusicRequest$lambda$17(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat, com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat2) {
        synchronized (standardMediaSessionAdapter) {
            standardMediaSessionAdapter.fpAbandonSelReq(audioFocusRequestCompat);
            standardMediaSessionAdapter.fpAbandonSelReq(audioFocusRequestCompat2);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0028  */
    public final synchronized boolean fpCanRouteSelHold() {
        boolean z;
        if (this.closed) {
            z = false;
        } else {
            java.lang.Long l = this.focusPauseRevision;
            long j = this.revision;
            if (l == null || l.longValue() != j || this.focusHeld || !this.playing || this.bufferedPhonePaused || fpSpeechOwnsHold()) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    private final boolean fpSpeechOwnsHold() {
        return !kotlin.jvm.internal.Intrinsics.areEqual(this.handoffOwner, false) && android.os.SystemClock.elapsedRealtime() < this.priorityVoicePreparingUntil;
    }

    private final boolean fpStaleDeferredNavEnd() {
        return this.navigationEndPending && this.interrupted && !this.permanentLossPending && android.os.SystemClock.elapsedRealtime() - this.lastFocusChangeAt >= 3000;
    }

    public final synchronized boolean fpVerifyHandsetContinueAuditActive(long j) {
        return !this.closed && this.revision == j && this.sourceCheckRequired && !((this.focusHeld && !fpStaleDeferredNavEnd()) || this.permanentLossPending || this.bufferedPhonePaused || fpTrackBlockedBySpeech());
    }

    public static /* synthetic */ java.lang.Long onPhoneResume$default(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, java.lang.Long l, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        return standardMediaSessionAdapter.onPhoneResume(l);
    }

    public final synchronized java.lang.Long onPhoneResume(java.lang.Long verifiedRevision) {
        if (!this.closed && !this.bufferedPhonePaused && !fpTrackBlockedBySpeech()) {
            if (verifiedRevision != null) {
                if (verifiedRevision.longValue() != this.revision) {
                }
            }
            if (this.sourceCheckRequired) {
                if (!this.permanentLossPending && (fpActiveTrackHandoff() == null || !this.mediaHandoffRecoveryUsed)) {
                    if (verifiedRevision == null) {
                        return java.lang.Long.valueOf(this.revision);
                    }
                    if (!fpVerifyHandsetContinueAuditActive(verifiedRevision.longValue())) {
                        return null;
                    }
                    if (fpStaleDeferredNavEnd()) {
                        this.navigationActive = false;
                        this.navigationEndPending = false;
                        this.priorityVoiceRecoveryPending = false;
                        this.focusHeld = false;
                        this.interrupted = false;
                        com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.retainedMusicRequest;
                        this.retainedMusicRequest = null;
                        this.retainedMusicWasPlaying = false;
                        this.retainedMediaPcmActive = false;
                        fpAbandonNavSel();
                        fpAbandonSelReq(audioFocusRequestCompat);
                    }
                }
                return null;
            }
            if (fpStaleDeferredNavEnd()) {
                fpRestoreMutedTrack("phone-resume");
                return null;
            }
            if (!this.focusHeld) {
                startMusicHandoff$default(this, "phone-resume", 0L, false, false, 14, null);
            }
            requestFocus$default(this, true, false, true, 2, null);
            return null;
        }
        return null;
    }

    public synchronized boolean isNavigationFocusActive() {
        return this.navigationActive && !this.navigationEndPending;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void onPhoneResumeWithoutVendorCheck() throws java.lang.Throwable {
        /*
            r15 = this;
            monitor-enter(r15)
            boolean r0 = r15.closed     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L48
            boolean r0 = r15.bufferedPhonePaused     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L48
            boolean r0 = r15.fpTrackBlockedBySpeech()     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L48
            boolean r0 = r15.permanentLossPending     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L14
            goto L48
        L14:
            boolean r0 = r15.fpStaleDeferredNavEnd()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L21
            java.lang.String r0 = "phone-resume"
            r15.fpRestoreMutedTrack(r0)     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r15)
            return
        L21:
            boolean r0 = r15.sourceCheckRequired     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L28
            r0 = 0
            r15.sourceCheckRequired = r0     // Catch: java.lang.Throwable -> L4b
        L28:
            boolean r0 = r15.focusHeld     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L39
            java.lang.String r2 = "phone-resume"
            r7 = 14
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r15
            startMusicHandoff$default(r1, r2, r3, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L4b
        L39:
            r13 = 2
            r14 = 0
            r10 = 1
            r11 = 0
            r12 = 1
            r9 = r15
            requestFocus$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L45
            r1 = r9
            monitor-exit(r15)
            return
        L45:
            r0 = move-exception
            r1 = r9
            goto L4d
        L48:
            r1 = r15
            monitor-exit(r15)
            return
        L4b:
            r0 = move-exception
            r1 = r15
        L4d:
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L4f
            throw r0
        L4f:
            r0 = move-exception
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.StandardMediaSessionAdapter.onPhoneResumeWithoutVendorCheck():void");
    }

    public final synchronized void fpReqSelFromStream(boolean z) {
        if (fpTrackBlockedBySpeech()) {
            return;
        }
        if (this.navigationEndPending || (this.delayedPreviousRequest != null && android.os.SystemClock.elapsedRealtime() - this.lastFocusChangeAt >= 3000)) {
            fpRestoreMutedTrack("play");
        } else {
            requestFocus(true, z, true);
        }
    }

    public static /* synthetic */ void requestFocus$default(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, boolean z, boolean z2, boolean z3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        standardMediaSessionAdapter.requestFocus(z, z2, z3);
    }

    public final synchronized void requestFocus(boolean explicitResume, boolean newPlayback, boolean recoverInterruptedPlayback) {
        boolean z;
        java.lang.Object obj;
        java.lang.String str;
        int i;
        com.shilapi.xcertplay.media.NavigationPlaybackSnapshot navigationPlaybackSnapshotSnapshot = com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot();
        boolean z2 = recoverInterruptedPlayback && explicitResume && !(((i = this.lastFocusChange) != -2 && i != -3) || navigationPlaybackSnapshotSnapshot.getActive() || navigationPlaybackSnapshotSnapshot.getPriorityVoiceActive());
        if (!this.closed && ((!this.bufferedPhonePaused || explicitResume) && !this.priorityVoiceActive && !navigationPlaybackSnapshotSnapshot.getPriorityVoiceActive() && !this.navigationRequesting && !this.navigationActive && (((!(z = this.interrupted) && !this.ducked) || !this.focusHeld || z2) && (((!z && !this.permanentLossPending) || explicitResume) && ((!this.sourceCheckRequired || explicitResume) && this.delayedPreviousRequest == null && (!this.focusHeld || z || this.ducked || (explicitResume && newPlayback && this.musicLeaseWasPaused))))))) {
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.focusRequest;
            if (audioFocusRequestCompat == null) {
                return;
            }
            long j = this.focusRequestId;
            final long j2 = this.nextFocusRequestId + 1;
            this.nextFocusRequestId = j2;
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompatFpNewSelReq = fpNewSelReq(j2);
            if (audioFocusRequestCompatFpNewSelReq == null) {
                throw new java.lang.IllegalStateException("Required value was null.".toString());
            }
            this.focusRequest = audioFocusRequestCompatFpNewSelReq;
            this.focusRequestId = j2;
            this.musicRequesting = true;
            fpReconcileSoundCoexistenceRelay();
            try {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter = this;
                    android.media.AudioManager audioManager = this.audio;
                    obj = kotlin.Result.constructor-impl(audioManager != null ? java.lang.Integer.valueOf(audioFocusRequestCompatFpNewSelReq.request(audioManager)) : null);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                java.lang.Integer num = (java.lang.Integer) obj;
                this.musicRequesting = false;
                if (num != null && num.intValue() == 1) {
                    com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
                    com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.lastCarPlayMusicGrantedAtMs = java.lang.System.currentTimeMillis();
                }
                fpReconcileSoundCoexistenceRelay();
                com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics = com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE;
                java.lang.String strFpSelRes = Companion.fpSelRes(num);
                if (this.requestingTransientWatchdog) {
                    str = "transient-watchdog";
                } else if (this.requestingHandoffRecovery) {
                    str = "handoff";
                } else if (newPlayback) {
                    str = "new-playback";
                } else if (explicitResume) {
                    str = "resume";
                } else {
                    str = "first-pcm";
                }
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "focus", "music request=" + j2 + " result=" + strFpSelRes + " reason=" + str, null, 4, null);
                if (num != null && num.intValue() == 1) {
                    this.registeredFocusRequests.add(audioFocusRequestCompatFpNewSelReq);
                    fpAbortEnqueueHandoffRescue();
                    fpAbortTransientLossRescue();
                    fpAbortNavRecoverRetries();
                    this.revision++;
                    this.focusHeld = true;
                    this.interrupted = false;
                    this.ducked = false;
                    this.priorityVoiceRecoveryPending = false;
                    this.voiceEndedDuringPendingLoss = false;
                    this.permanentLossPending = false;
                    this.handoffLoss = null;
                    this.sourceCheckRequired = false;
                    this.musicLeaseWasPaused = false;
                    com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat2 = this.delayedPreviousRequest;
                    this.delayedPreviousRequest = null;
                    fpAbandonSelReq(audioFocusRequestCompat);
                    if (audioFocusRequestCompat2 != audioFocusRequestCompat) {
                        fpAbandonSelReq(audioFocusRequestCompat2);
                    }
                    this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.StandardMediaSessionAdapter.requestFocus$lambda$20(this.f$0, j2);
                        }
                    });
                } else if (num != null && num.intValue() == 2 && (this.requestingHandoffRecovery || this.requestingTransientWatchdog)) {
                    this.registeredFocusRequests.add(audioFocusRequestCompatFpNewSelReq);
                    fpAbandonSelReq(audioFocusRequestCompatFpNewSelReq);
                    this.focusRequest = audioFocusRequestCompat;
                    this.focusRequestId = j;
                } else if (num != null && num.intValue() == 2) {
                    this.registeredFocusRequests.add(audioFocusRequestCompatFpNewSelReq);
                    fpAbortEnqueueHandoffRescue();
                    fpAbortNavRecoverRetries();
                    this.revision++;
                    this.focusHeld = false;
                    this.interrupted = true;
                    this.ducked = false;
                    this.permanentLossPending = false;
                    this.lastFocusChange = -2;
                    this.lastFocusChangeAt = android.os.SystemClock.elapsedRealtime();
                    fpAbandonSelReq(this.delayedPreviousRequest);
                    this.delayedPreviousRequest = audioFocusRequestCompat;
                    if (!this.restoringAfterNavigation) {
                        this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.StandardMediaSessionAdapter.requestFocus$lambda$22(this.f$0, j2);
                            }
                        });
                    }
                } else {
                    this.focusRequest = audioFocusRequestCompat;
                    this.focusRequestId = j;
                    fpAbandonSelReq(audioFocusRequestCompatFpNewSelReq);
                }
            } catch (java.lang.Throwable th2) {
                this.musicRequesting = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocus$lambda$20(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        java.lang.Integer num;
        synchronized (standardMediaSessionAdapter) {
            if (standardMediaSessionAdapter.closed || standardMediaSessionAdapter.focusRequestId != j || !standardMediaSessionAdapter.focusHeld || standardMediaSessionAdapter.interrupted) {
                num = null;
            } else if (standardMediaSessionAdapter.priorityVoiceActive || com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive()) {
                standardMediaSessionAdapter.interrupted = true;
                num = -2;
            } else {
                num = 1;
            }
        }
        if (num != null) {
            standardMediaSessionAdapter.focusChanged.invoke(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocus$lambda$22(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = !standardMediaSessionAdapter.closed && standardMediaSessionAdapter.focusRequestId == j && !standardMediaSessionAdapter.focusHeld && standardMediaSessionAdapter.interrupted;
        }
        if (z) {
            standardMediaSessionAdapter.focusChanged.invoke(-2);
        }
    }

    public final synchronized void fpRestoreMutedTrack(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "source");
        if (!this.closed && this.focusEnabled && !fpTrackBlockedBySpeech()) {
            if (this.sourceCheckRequired && !this.focusHeld && !this.permanentLossPending && this.delayedPreviousRequest == null) {
                requestFocus$default(this, true, false, true, 2, null);
                return;
            }
            if ((this.interrupted || this.ducked || this.delayedPreviousRequest != null) && !this.permanentLossPending) {
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - this.lastFocusChangeAt;
                if (jElapsedRealtime < 3000) {
                    return;
                }
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "focus", "muted-recovery source=" + str + " mutedMs=" + jElapsedRealtime + " lastChange=" + this.lastFocusChange + " navigationPending=" + this.navigationEndPending + " delayed=" + (this.delayedPreviousRequest != null), null, 4, null);
                if (this.delayedPreviousRequest != null) {
                    fpAbortDelayedTrackReq();
                }
                if (this.navigationEndPending) {
                    fpRecoverTrackAfterNav();
                    if (!this.focusHeld && !this.interrupted) {
                        requestFocus$default(this, true, true, false, 4, null);
                        if (!this.focusHeld && !this.interrupted) {
                            fpQueueNavRecoverRetries();
                        }
                    }
                } else {
                    this.interrupted = false;
                    this.ducked = false;
                    this.focusHeld = false;
                    requestFocus$default(this, true, true, false, 4, null);
                    if (!this.focusHeld && !this.interrupted) {
                        fpQueueNavRecoverRetries();
                    }
                }
            }
        }
    }

    public synchronized boolean beginNavigationFocus(android.media.AudioAttributes attributes) {
        boolean z;
        boolean z2;
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(attributes, "attributes");
        fpAbortNavRecoverRetries();
        if (!this.closed && this.focusEnabled && !this.priorityVoiceActive && !this.interrupted && !this.permanentLossPending) {
            if (this.navigationActive) {
                return this.focusHeld;
            }
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.focusRequest;
            if (audioFocusRequestCompat == null) {
                return false;
            }
            long j = this.focusRequestId;
            boolean z3 = this.playing;
            boolean z4 = this.focusHeld && this.registeredFocusRequests.contains(audioFocusRequestCompat);
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat2 = this.cachedNavigationRequest;
            if (audioFocusRequestCompat2 == null) {
                final long j2 = this.nextFocusRequestId + 1;
                this.nextFocusRequestId = j2;
                this.cachedNavigationRequestId = j2;
                z = true;
                z2 = z4;
                this.cachedNavigationRequest = new com.shilapi.xcertplay.compat.AudioFocusRequestCompat(3, attributes, new android.media.AudioManager.OnAudioFocusChangeListener() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda5
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i) {
                        this.f$0.onFocusChanged(i, j2);
                    }
                }, this.main, false, false, 48, null);
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(audioFocusRequestCompat2 != null ? audioFocusRequestCompat2.getAttributes() : null, attributes)) {
                    z2 = z4;
                    z = true;
                } else {
                    final long j3 = this.nextFocusRequestId + 1;
                    this.nextFocusRequestId = j3;
                    this.cachedNavigationRequestId = j3;
                    z = true;
                    z2 = z4;
                    this.cachedNavigationRequest = new com.shilapi.xcertplay.compat.AudioFocusRequestCompat(3, attributes, new android.media.AudioManager.OnAudioFocusChangeListener() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda5
                        @Override // android.media.AudioManager.OnAudioFocusChangeListener
                        public final void onAudioFocusChange(int i) {
                            this.f$0.onFocusChanged(i, j3);
                        }
                    }, this.main, false, false, 48, null);
                }
            }
            final long j4 = this.cachedNavigationRequestId;
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat3 = this.cachedNavigationRequest;
            if (audioFocusRequestCompat3 == null) {
                throw new java.lang.IllegalStateException("Required value was null.".toString());
            }
            this.navigationRequesting = z;
            fpReconcileSoundCoexistenceRelay();
            this.retainedMusicRequest = audioFocusRequestCompat;
            this.retainedMusicId = j;
            this.retainedMusicWasHeld = z2;
            this.retainedMusicInvalidated = false;
            this.retainedMusicWasPlaying = z3;
            this.retainedMediaPcmActive = this.mediaPcmActive;
            this.focusRequest = audioFocusRequestCompat3;
            this.focusRequestId = j4;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter = this;
                android.media.AudioManager audioManager = this.audio;
                obj = kotlin.Result.constructor-impl(audioManager != null ? java.lang.Integer.valueOf(audioFocusRequestCompat3.request(audioManager)) : null);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Object obj2 = obj;
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            java.lang.Integer num = (java.lang.Integer) obj2;
            this.navigationRequesting = false;
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "begin result=" + num + " requestId=" + j4 + " gain=" + audioFocusRequestCompat3.getGain() + " usage=" + attributes.getUsage() + " contentType=" + attributes.getContentType() + " listener=" + audioFocusRequestCompat3.fpFetchSinkIdentity(), null, 4, null);
            if (num != null && num.intValue() == z) {
                this.navigationFocusHeld = z;
                this.registeredFocusRequests.add(audioFocusRequestCompat3);
                this.revision++;
                this.navigationActive = z;
                this.navigationEndPending = false;
                this.focusHeld = z;
                this.interrupted = false;
                this.ducked = z;
                this.permanentLossPending = false;
                fpReconcileSoundCoexistenceRelay();
                this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.StandardMediaSessionAdapter.beginNavigationFocus$lambda$27(this.f$0, j4);
                    }
                });
                return z;
            }
            this.retainedMusicRequest = null;
            this.retainedMusicWasHeld = false;
            this.retainedMusicInvalidated = false;
            this.retainedMusicWasPlaying = false;
            this.focusRequest = audioFocusRequestCompat;
            this.focusRequestId = j;
            fpAbandonSelReq(audioFocusRequestCompat3);
            fpReconcileSoundCoexistenceRelay();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginNavigationFocus$lambda$27(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = !standardMediaSessionAdapter.closed && standardMediaSessionAdapter.navigationActive && standardMediaSessionAdapter.focusRequestId == j;
        }
        if (z) {
            standardMediaSessionAdapter.focusChanged.invoke(-3);
        }
    }

    public synchronized void endNavigationFocus() {
        if (this.closed) {
            return;
        }
        if (!this.navigationActive) {
            fpAbandonNavSel();
            return;
        }
        boolean z = false;
        this.navigationActive = false;
        this.navigationEndPending = false;
        boolean z2 = this.interrupted;
        if (z2 && !this.permanentLossPending) {
            boolean z3 = !this.priorityVoiceActive && (this.priorityVoiceRecoveryPending || this.lastFocusChange == 1);
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.retainedMusicRequest;
            if (audioFocusRequestCompat != null && kotlin.collections.CollectionsKt.contains(this.registeredFocusRequests, audioFocusRequestCompat)) {
                z = true;
            }
            if (!z3 && (this.priorityVoiceActive || z)) {
                this.navigationActive = true;
                this.navigationEndPending = true;
                fpAbandonNavSel();
                fpQueueTransientLossRescue(this.revision);
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "end deferred until external transient focus returns", null, 4, null);
                return;
            }
            fpRecoverTrackAfterNav();
            return;
        }
        if (!this.permanentLossPending && !z2 && this.focusHeld) {
            fpRecoverTrackAfterNav();
            return;
        }
        fpAbandonNavSel();
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.lastCarPlayNavEndedAtMs = java.lang.System.currentTimeMillis();
        fpReconcileSoundCoexistenceRelay();
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "end external-interruption; no music reclaim", null, 4, null);
    }

    private final void fpRecoverTrackAfterNav() {
        boolean z;
        this.navigationActive = false;
        this.navigationEndPending = false;
        this.priorityVoiceRecoveryPending = false;
        com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.retainedMusicRequest;
        final long j = this.retainedMusicId;
        boolean z2 = this.retainedMusicWasHeld;
        boolean z3 = this.retainedMusicInvalidated;
        boolean z4 = this.retainedMediaPcmActive || this.mediaPcmActive;
        this.resumeMediaAfterNavigation = z4;
        this.retainedMediaPcmActive = false;
        boolean z5 = this.retainedMusicWasPlaying || this.playing || z4;
        this.retainedMusicRequest = null;
        this.retainedMusicWasHeld = false;
        this.retainedMusicInvalidated = false;
        this.retainedMusicWasPlaying = false;
        this.revision++;
        boolean z6 = this.ducked;
        this.ducked = false;
        if (audioFocusRequestCompat != null && z2 && !z3 && this.registeredFocusRequests.contains(audioFocusRequestCompat) && !this.sourceCheckRequired && !this.bufferedPhonePaused && !this.musicLeaseWasPaused && !this.permanentLossPending && (this.playing || this.resumeMediaAfterNavigation)) {
            fpAbandonNavSel();
            com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
            com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.lastCarPlayNavEndedAtMs = java.lang.System.currentTimeMillis();
            fpReconcileSoundCoexistenceRelay();
            this.focusRequest = audioFocusRequestCompat;
            this.focusRequestId = j;
            this.focusHeld = true;
            this.interrupted = false;
            fpAbortTransientLossRescue();
            fpAbortNavRecoverRetries();
            z = android.os.SystemClock.elapsedRealtime() < this.priorityVoicePreparingUntil;
            if (!z && !this.priorityVoiceActive) {
                this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.StandardMediaSessionAdapter.restoreMusicAfterNavigation$lambda$29(this.f$0, j);
                    }
                });
            }
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "end media-keep-retained held=true requestId=" + j + " voicePreparing=" + z, null, 4, null);
            return;
        }
        long j2 = this.nextFocusRequestId + 1;
        this.nextFocusRequestId = j2;
        this.focusRequestId = j2;
        this.focusRequest = fpNewSelReq(j2);
        this.focusHeld = false;
        this.interrupted = false;
        fpAbandonNavSel();
        fpAbandonSelReq(audioFocusRequestCompat);
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge2 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.lastCarPlayNavEndedAtMs = java.lang.System.currentTimeMillis();
        fpReconcileSoundCoexistenceRelay();
        if (android.os.SystemClock.elapsedRealtime() < this.priorityVoicePreparingUntil && !this.sourceCheckRequired && (this.playing || this.resumeMediaAfterNavigation)) {
            this.priorityVoiceRecoveryPending = true;
            com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics = com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE;
            z = audioFocusRequestCompat != null;
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "navigation-focus", "end deferred-for-voice-setup retained=" + z + " requestId=" + this.focusRequestId, null, 4, null);
            return;
        }
        boolean z7 = this.sourceCheckRequired;
        if (!z7 && (this.playing || this.resumeMediaAfterNavigation)) {
            this.restoringAfterNavigation = true;
            try {
                requestFocus$default(this, true, true, false, 4, null);
                this.restoringAfterNavigation = false;
                if (z5 && !this.focusHeld && !this.interrupted) {
                    fpQueueNavRecoverRetries();
                }
                com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics2 = com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE;
                boolean z8 = this.focusHeld;
                boolean z9 = this.interrupted;
                z = audioFocusRequestCompat != null;
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics2, "navigation-focus", "end media-restore held=" + z8 + " delayed=" + z9 + " retained=" + z + " requestId=" + this.focusRequestId, null, 4, null);
                return;
            } catch (java.lang.Throwable th) {
                this.restoringAfterNavigation = false;
                throw th;
            }
        }
        if (z7 && ((this.playing || this.resumeMediaAfterNavigation) && !this.bufferedPhonePaused)) {
            android.os.Handler handler = this.main;
            final kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onVoiceMediaResume;
            handler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "end source-check-resume playing=" + this.playing + " pcm=" + this.resumeMediaAfterNavigation + " retained=" + (audioFocusRequestCompat != null), null, 4, null);
            return;
        }
        if ((z6 || this.lastFocusChange == -3) && !this.priorityVoiceActive && !this.permanentLossPending) {
            final long j3 = this.focusRequestId;
            this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.StandardMediaSessionAdapter.restoreMusicAfterNavigation$lambda$32(this.f$0, j3);
                }
            });
        }
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "end released without media PCM or music", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreMusicAfterNavigation$lambda$29(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = (standardMediaSessionAdapter.closed || standardMediaSessionAdapter.navigationActive || standardMediaSessionAdapter.priorityVoiceActive || !standardMediaSessionAdapter.focusHeld || standardMediaSessionAdapter.interrupted || standardMediaSessionAdapter.permanentLossPending || standardMediaSessionAdapter.focusRequestId != j) ? false : true;
        }
        if (z) {
            standardMediaSessionAdapter.focusChanged.invoke(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreMusicAfterNavigation$lambda$32(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = (standardMediaSessionAdapter.closed || standardMediaSessionAdapter.navigationActive || standardMediaSessionAdapter.priorityVoiceActive || standardMediaSessionAdapter.interrupted || standardMediaSessionAdapter.permanentLossPending || standardMediaSessionAdapter.focusRequestId != j) ? false : true;
        }
        if (z) {
            standardMediaSessionAdapter.focusChanged.invoke(1);
        }
    }

    public synchronized void onPriorityVoicePreparing() {
        if (!this.closed) {
            this.priorityVoicePreparingUntil = android.os.SystemClock.elapsedRealtime() + 1500;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    public synchronized void onPriorityVoiceChanged(boolean active) throws java.lang.Throwable {
        java.lang.Throwable th;
        try {
            try {
                if (!this.closed && this.priorityVoiceActive != active) {
                    this.priorityVoiceActive = active;
                    fpReconcileSoundCoexistenceRelay();
                    if (active) {
                        try {
                            this.voiceEndedDuringPendingLoss = false;
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                        }
                    }
                    com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "voice-focus", "active=" + active + " interrupted=" + this.interrupted + " navigationPending=" + this.navigationEndPending, null, 4, null);
                    if (active) {
                        return;
                    }
                    if (this.permanentLossPending) {
                        this.voiceEndedDuringPendingLoss = true;
                        return;
                    }
                    boolean z = this.focusHeld;
                    if (!z || this.interrupted) {
                        this.priorityVoiceRecoveryPending = true;
                        if (this.navigationEndPending) {
                            fpRecoverTrackAfterNav();
                            return;
                        }
                        if (this.navigationActive) {
                            if (this.interrupted && this.lastFocusChange == 1) {
                                this.interrupted = false;
                                this.ducked = true;
                                this.priorityVoiceRecoveryPending = false;
                                fpAbortTransientLossRescue();
                                final long j = this.focusRequestId;
                                this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        com.shilapi.xcertplay.StandardMediaSessionAdapter.onPriorityVoiceChanged$lambda$34(this.f$0, j);
                                    }
                                });
                            }
                            return;
                        }
                        if (this.sourceCheckRequired) {
                            this.interrupted = false;
                            this.focusHeld = false;
                            if (this.mediaPcmActive && !this.bufferedPhonePaused) {
                                android.os.Handler handler = this.main;
                                final kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onVoiceMediaResume;
                                handler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        function0.invoke();
                                    }
                                });
                            }
                            return;
                        }
                        if (!this.navigationRequesting) {
                            if (z && this.interrupted && this.lastFocusChange == 1) {
                                this.interrupted = false;
                                this.priorityVoiceRecoveryPending = false;
                                final long j2 = this.focusRequestId;
                                this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        com.shilapi.xcertplay.StandardMediaSessionAdapter.onPriorityVoiceChanged$lambda$37(this.f$0, j2);
                                    }
                                });
                                return;
                            }
                            this.interrupted = false;
                            this.focusHeld = false;
                            if (this.playing || this.mediaPcmActive) {
                                requestFocus$default(this, true, true, false, 4, null);
                                if (!this.focusHeld && !this.interrupted) {
                                    fpQueueNavRecoverRetries();
                                }
                            }
                        }
                        return;
                    }
                    return;
                    throw th;
                }
            } catch (java.lang.Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (java.lang.Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPriorityVoiceChanged$lambda$34(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = (standardMediaSessionAdapter.closed || !standardMediaSessionAdapter.navigationActive || standardMediaSessionAdapter.priorityVoiceActive || standardMediaSessionAdapter.interrupted || standardMediaSessionAdapter.focusRequestId != j) ? false : true;
        }
        if (z) {
            standardMediaSessionAdapter.focusChanged.invoke(-3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPriorityVoiceChanged$lambda$37(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = (standardMediaSessionAdapter.closed || standardMediaSessionAdapter.navigationActive || standardMediaSessionAdapter.priorityVoiceActive || !standardMediaSessionAdapter.focusHeld || standardMediaSessionAdapter.interrupted || standardMediaSessionAdapter.permanentLossPending || standardMediaSessionAdapter.focusRequestId != j) ? false : true;
        }
        if (z) {
            standardMediaSessionAdapter.focusChanged.invoke(1);
        }
    }

    private final void fpAbandonNavSel() {
        if (this.navigationFocusHeld) {
            this.navigationFocusHeld = false;
            java.lang.Integer numFpAbandonSelReq = fpAbandonSelReq(this.cachedNavigationRequest);
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-release", "requestId=" + this.cachedNavigationRequestId + " result=" + numFpAbandonSelReq, null, 4, null);
        }
    }

    private final java.lang.Integer fpAbandonSelReq(com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat) {
        java.lang.Object obj;
        if (audioFocusRequestCompat == null || !this.registeredFocusRequests.remove(audioFocusRequestCompat)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter = this;
            android.media.AudioManager audioManager = this.audio;
            obj = kotlin.Result.constructor-impl(audioManager != null ? java.lang.Integer.valueOf(audioFocusRequestCompat.abandon(audioManager)) : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (java.lang.Integer) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    private final void fpAbortNavRecoverRetries() {
        java.util.ArrayList<java.lang.Runnable> arrayList = this.navigationRestoreTasks;
        android.os.Handler handler = this.main;
        java.util.Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            handler.removeCallbacks((java.lang.Runnable) it.next());
        }
        this.navigationRestoreTasks.clear();
    }

    private final void fpAbortTransientLossRescue() {
        java.lang.Runnable runnable = this.transientLossRecoveryTask;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
        }
        this.transientLossRecoveryTask = null;
        this.transientLossRecoveryAttempts = 0;
    }

    private final void fpQueueTransientLossRescue(final long j) {
        if (this.closed || !this.focusEnabled || this.permanentLossPending || this.bufferedPhonePaused) {
            return;
        }
        int i = this.transientLossRecoveryAttempts;
        long[] jArr = TRANSIENT_LOSS_RECOVERY_DELAYS_MS;
        if (i >= jArr.length) {
            return;
        }
        java.lang.Runnable runnable = this.transientLossRecoveryTask;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
        }
        final int i2 = this.transientLossRecoveryAttempts;
        long j2 = jArr[i2];
        java.lang.Runnable runnable2 = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.StandardMediaSessionAdapter.scheduleTransientLossRecovery$lambda$44(this.f$0, j, i2);
            }
        };
        this.transientLossRecoveryTask = runnable2;
        this.main.postDelayed(runnable2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleTransientLossRecovery$lambda$44(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j, int i) {
        synchronized (standardMediaSessionAdapter) {
            if (standardMediaSessionAdapter.transientLossRecoveryTask != null && !standardMediaSessionAdapter.closed && standardMediaSessionAdapter.revision == j) {
                standardMediaSessionAdapter.transientLossRecoveryTask = null;
                if (standardMediaSessionAdapter.interrupted && !standardMediaSessionAdapter.permanentLossPending && !standardMediaSessionAdapter.bufferedPhonePaused && !standardMediaSessionAdapter.sourceCheckRequired && standardMediaSessionAdapter.delayedPreviousRequest == null) {
                    if (standardMediaSessionAdapter.priorityVoiceActive || com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive() || standardMediaSessionAdapter.navigationRequesting || (standardMediaSessionAdapter.navigationActive && !standardMediaSessionAdapter.navigationEndPending)) {
                        standardMediaSessionAdapter.fpQueueTransientLossRescue(standardMediaSessionAdapter.revision);
                    } else if (standardMediaSessionAdapter.playing || standardMediaSessionAdapter.mediaPcmActive) {
                        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - standardMediaSessionAdapter.lastFocusChangeAt;
                        if (jElapsedRealtime < TRANSIENT_LOSS_RECOVERY_MIN_MUTED_MS) {
                            standardMediaSessionAdapter.fpQueueTransientLossRescue(standardMediaSessionAdapter.revision);
                        } else {
                            standardMediaSessionAdapter.transientLossRecoveryAttempts = i + 1;
                            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "focus", "transient-loss-watchdog attempt=" + standardMediaSessionAdapter.transientLossRecoveryAttempts + " mutedMs=" + jElapsedRealtime + " navigationPending=" + standardMediaSessionAdapter.navigationEndPending + " delayed=" + (standardMediaSessionAdapter.delayedPreviousRequest != null), null, 4, null);
                            boolean z = standardMediaSessionAdapter.navigationEndPending;
                            boolean z2 = standardMediaSessionAdapter.focusHeld;
                            boolean z3 = standardMediaSessionAdapter.interrupted;
                            boolean z4 = standardMediaSessionAdapter.ducked;
                            boolean z5 = standardMediaSessionAdapter.navigationActive;
                            if (z) {
                                standardMediaSessionAdapter.navigationActive = false;
                                standardMediaSessionAdapter.navigationEndPending = false;
                                standardMediaSessionAdapter.fpReconcileSoundCoexistenceRelay();
                            }
                            standardMediaSessionAdapter.interrupted = false;
                            standardMediaSessionAdapter.ducked = false;
                            standardMediaSessionAdapter.focusHeld = false;
                            standardMediaSessionAdapter.requestingTransientWatchdog = true;
                            try {
                                requestFocus$default(standardMediaSessionAdapter, true, true, false, 4, null);
                                standardMediaSessionAdapter.requestingTransientWatchdog = false;
                                if (!standardMediaSessionAdapter.focusHeld) {
                                    standardMediaSessionAdapter.focusHeld = z2;
                                    standardMediaSessionAdapter.interrupted = z3;
                                    standardMediaSessionAdapter.ducked = z4;
                                    standardMediaSessionAdapter.navigationActive = z5;
                                    standardMediaSessionAdapter.navigationEndPending = z;
                                    if (standardMediaSessionAdapter.transientLossRecoveryAttempts < TRANSIENT_LOSS_RECOVERY_DELAYS_MS.length) {
                                        standardMediaSessionAdapter.fpQueueTransientLossRescue(standardMediaSessionAdapter.revision);
                                    }
                                } else if (z) {
                                    com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = standardMediaSessionAdapter.retainedMusicRequest;
                                    standardMediaSessionAdapter.retainedMusicRequest = null;
                                    standardMediaSessionAdapter.retainedMusicWasHeld = false;
                                    standardMediaSessionAdapter.retainedMusicInvalidated = false;
                                    standardMediaSessionAdapter.retainedMusicWasPlaying = false;
                                    standardMediaSessionAdapter.retainedMediaPcmActive = false;
                                    standardMediaSessionAdapter.fpAbandonNavSel();
                                    standardMediaSessionAdapter.fpAbandonSelReq(audioFocusRequestCompat);
                                }
                            } catch (java.lang.Throwable th) {
                                standardMediaSessionAdapter.requestingTransientWatchdog = false;
                                throw th;
                            }
                        }
                    }
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpQueueNavRecoverRetries() {
        fpAbortNavRecoverRetries();
        final long j = this.revision;
        final com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.focusRequest;
        long[] jArr = {50, 150, 500, 1200};
        for (int i = 0; i < 4; i++) {
            final long j2 = jArr[i];
            java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda23
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.StandardMediaSessionAdapter.scheduleNavigationRestoreRetries$lambda$46(this.f$0, j, audioFocusRequestCompat, j2);
                }
            };
            this.navigationRestoreTasks.add(runnable);
            this.main.postDelayed(runnable, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleNavigationRestoreRetries$lambda$46(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j, com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat, long j2) {
        synchronized (standardMediaSessionAdapter) {
            if (!standardMediaSessionAdapter.closed && ((standardMediaSessionAdapter.playing || standardMediaSessionAdapter.mediaPcmActive || standardMediaSessionAdapter.resumeMediaAfterNavigation) && !standardMediaSessionAdapter.navigationRequesting && !standardMediaSessionAdapter.navigationActive && !standardMediaSessionAdapter.focusHeld && !standardMediaSessionAdapter.interrupted && !standardMediaSessionAdapter.permanentLossPending && !standardMediaSessionAdapter.sourceCheckRequired && standardMediaSessionAdapter.revision == j && standardMediaSessionAdapter.focusRequest == audioFocusRequestCompat)) {
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "navigation-focus", "retry-music-after-release delayMs=" + j2, null, 4, null);
                requestFocus$default(standardMediaSessionAdapter, true, true, false, 4, null);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:122:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x0235  */
    public final void onFocusChanged(int change, long requestId) {
        java.lang.Boolean bool;
        com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss;
        com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss2;
        java.lang.String str;
        int i;
        boolean z;
        boolean z2;
        java.lang.Long lFpActiveTrackHandoff;
        final long j = requestId;
        synchronized (this) {
            if (this.closed) {
                return;
            }
            if (j == this.cachedNavigationRequestId && this.cachedNavigationRequest != null && !this.navigationFocusHeld && !this.navigationRequesting && !this.navigationActive) {
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "focus", "released-navigation change=" + change + " requestId=" + j + " ignored", null, 4, null);
                return;
            }
            if ((this.navigationRequesting || this.navigationActive) && this.retainedMusicRequest != null && j == this.retainedMusicId) {
                if (change == -3 || change == -2 || change == -1) {
                    this.retainedMusicInvalidated = true;
                }
                if (this.navigationEndPending && change == 1) {
                    if (this.priorityVoiceActive || com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive()) {
                        this.priorityVoiceRecoveryPending = true;
                    } else {
                        this.interrupted = false;
                        this.ducked = false;
                        this.focusHeld = true;
                        this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda20
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.StandardMediaSessionAdapter.onFocusChanged$lambda$51$lambda$48(this.f$0);
                            }
                        });
                    }
                }
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "focus", "own-navigation music-change=" + change + " requestId=" + j + " navigationRequestId=" + this.focusRequestId + "; no phone pause", null, 4, null);
                return;
            }
            if (j != this.focusRequestId) {
                return;
            }
            if (change == -1 && this.permanentLossPending && this.lastFocusChange == change) {
                return;
            }
            com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat = this.focusRequest;
            java.lang.String str2 = (audioFocusRequestCompat == null || audioFocusRequestCompat.getGain() != 3) ? "music" : "navigation";
            boolean z3 = change == 1 && (this.priorityVoiceActive || com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive());
            this.lastFocusChange = change;
            this.lastFocusChangeAt = android.os.SystemClock.elapsedRealtime();
            this.revision++;
            if (change == -1 || change == 1) {
                fpAbortEnqueueHandoffRescue();
                fpAbortTransientLossRescue();
                com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat2 = this.delayedPreviousRequest;
                this.delayedPreviousRequest = null;
                fpAbandonSelReq(audioFocusRequestCompat2);
            }
            if (change == -1) {
                com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat3 = this.focusRequest;
                if (audioFocusRequestCompat3 != null) {
                    this.registeredFocusRequests.remove(audioFocusRequestCompat3);
                }
                this.resumeMediaAfterNavigation = false;
                this.retainedMediaPcmActive = false;
                fpAbortNavRecoverRetries();
                fpAbandonNavSel();
                com.shilapi.xcertplay.compat.AudioFocusRequestCompat audioFocusRequestCompat4 = this.retainedMusicRequest;
                this.retainedMusicRequest = null;
                this.retainedMusicWasHeld = false;
                this.retainedMusicInvalidated = false;
                fpAbandonSelReq(audioFocusRequestCompat4);
            }
            if (change == -3) {
                this.ducked = true;
                this.permanentLossPending = false;
            } else if (change == -2) {
                this.interrupted = true;
                this.ducked = false;
                this.permanentLossPending = false;
                fpQueueTransientLossRescue(this.revision);
            } else if (change == -1) {
                this.focusHeld = false;
                this.interrupted = false;
                this.ducked = false;
                this.voiceEndedDuringPendingLoss = false;
                this.permanentLossPending = true;
                this.sourceCheckRequired = true;
                this.navigationActive = false;
                this.navigationEndPending = false;
                fpReconcileSoundCoexistenceRelay();
            } else if (change == 1) {
                this.focusHeld = true;
                this.interrupted = z3;
                this.ducked = !z3 && this.navigationActive;
                this.permanentLossPending = false;
                if (kotlin.jvm.internal.Intrinsics.areEqual(str2, "music")) {
                    this.sourceCheckRequired = false;
                }
            }
            boolean z4 = this.permanentLossPending;
            this.focusLossDeadline = z4 ? this.lastFocusChangeAt + 350 : 0L;
            if (!z4 || (lFpActiveTrackHandoff = fpActiveTrackHandoff()) == null) {
                bool = null;
                musicHandoffLoss = null;
            } else {
                bool = null;
                musicHandoffLoss = new com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss(this.revision, requestId, lFpActiveTrackHandoff.longValue());
                j = requestId;
            }
            this.handoffLoss = musicHandoffLoss;
            this.handoffOwner = bool;
            this.handoffOwnerConfirmed = false;
            if (change == -1) {
                this.priorityVoiceRecoveryPending = false;
            }
            final long j2 = this.revision;
            synchronized (this) {
                musicHandoffLoss2 = this.handoffLoss;
            }
            com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics = com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE;
            java.lang.String strFpSelEvt = Companion.fpSelEvt(change);
            if (musicHandoffLoss2 != null) {
                str = " handoff=" + musicHandoffLoss2.fpFetchHandoffUid();
                if (str == null) {
                    str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
            } else {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "focus", ((java.lang.Object) str2) + " event=" + strFpSelEvt + " request=" + j + str + (z3 ? " muted=voice" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO), null, 4, null);
            if (z3) {
                i = -2;
            } else if (change == 1) {
                synchronized (this) {
                    z = this.navigationActive;
                }
                if (z) {
                    i = -3;
                } else {
                    i = change;
                }
            } else {
                i = change;
            }
            this.focusChanged.invoke(java.lang.Integer.valueOf(i));
            if (change == 1 && !z3) {
                synchronized (this) {
                    z2 = this.navigationEndPending;
                }
                if (z2) {
                    endNavigationFocus();
                }
            }
            if (change == -1) {
                this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda21
                    @Override // java.lang.Runnable
                    public final void run() throws java.lang.Throwable {
                        this.f$0.fpFinishSelLoss(j2, j);
                    }
                }, 350L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFocusChanged$lambda$51$lambda$48(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter) {
        synchronized (standardMediaSessionAdapter) {
            if (standardMediaSessionAdapter.navigationEndPending && !standardMediaSessionAdapter.closed) {
                standardMediaSessionAdapter.endNavigationFocus();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpAbortEnqueueHandoffRescue() {
        java.lang.Runnable runnable = this.postHandoffRecoveryTask;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
        }
        this.postHandoffRecoveryTask = null;
    }

    private final void fpQueueEnqueueHandoffRescue(final long j, final long j2, long j3) throws java.lang.Throwable {
        synchronized (this) {
            try {
                if (!this.closed && this.revision == j && !this.focusHeld && !this.interrupted && !this.permanentLossPending) {
                    fpAbortEnqueueHandoffRescue();
                    try {
                        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda13
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.StandardMediaSessionAdapter.schedulePostHandoffRecovery$lambda$60$lambda$59(this.f$0, j2, j);
                            }
                        };
                        this.postHandoffRecoveryTask = runnable;
                        this.main.postDelayed(runnable, j3);
                    } catch (java.lang.Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void schedulePostHandoffRecovery$lambda$60$lambda$59(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, long j, long j2) {
        boolean z;
        synchronized (standardMediaSessionAdapter) {
            z = false;
            if (standardMediaSessionAdapter.postHandoffRecoveryTask != null) {
                standardMediaSessionAdapter.postHandoffRecoveryTask = null;
                if (!standardMediaSessionAdapter.closed && standardMediaSessionAdapter.revision == j2 && !standardMediaSessionAdapter.focusHeld && !standardMediaSessionAdapter.interrupted && !standardMediaSessionAdapter.permanentLossPending && standardMediaSessionAdapter.sourceCheckRequired && !standardMediaSessionAdapter.bufferedPhonePaused && ((standardMediaSessionAdapter.playing || standardMediaSessionAdapter.mediaPcmActive) && !standardMediaSessionAdapter.fpTrackBlockedBySpeech())) {
                    z = true;
                }
            }
        }
        if (z) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "music-handoff", "id=" + j + " post-hold-recheck", null, 4, null);
            standardMediaSessionAdapter.onVoiceMediaResume.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    public final void fpFinishSelLoss(final long j, final long j2) throws java.lang.Throwable {
        java.lang.String str;
        java.lang.String str2;
        long jLongValue;
        synchronized (this) {
            if (!this.closed && this.revision == j && this.focusRequestId == j2 && !this.focusHeld && this.permanentLossPending) {
                long jElapsedRealtime = this.focusLossDeadline - android.os.SystemClock.elapsedRealtime();
                if (jElapsedRealtime > 0) {
                    this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.StandardMediaSessionAdapter$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() throws java.lang.Throwable {
                            this.f$0.fpFinishSelLoss(j, j2);
                        }
                    }, jElapsedRealtime);
                    return;
                }
                com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss = this.handoffLoss;
                this.permanentLossPending = false;
                java.lang.Long lValueOf = null;
                this.handoffLoss = null;
                if (this.bufferedPhonePaused) {
                    str = "phone-already-stopped";
                } else if (!this.playing) {
                    str = "already-paused";
                } else if (fpSpeechOwnsHold()) {
                    str = "hold-priority-voice";
                } else if (musicHandoffLoss != null && !kotlin.jvm.internal.Intrinsics.areEqual(this.handoffOwner, false) && (!this.mediaHandoffRequireConfirmedSelf || kotlin.jvm.internal.Intrinsics.areEqual(this.handoffOwner, true))) {
                    str = kotlin.jvm.internal.Intrinsics.areEqual(this.handoffOwner, true) ? "hold-source-self" : "hold-source-unknown";
                } else {
                    str = "pause-phone";
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, "pause-phone")) {
                    this.focusPauseRevision = java.lang.Long.valueOf(j);
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, "hold-source-self") && musicHandoffLoss != null && !this.postHandoffRecoveryUsed && !fpTrackBlockedBySpeech() && !fpVerifySysSpeechOrCallLive()) {
                    this.postHandoffRecoveryUsed = true;
                    long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
                    java.lang.Long l = this.mediaHandoffExpiresAt;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        java.lang.Long l2 = this.mediaHandoffStartedAt;
                        jLongValue = (l2 != null ? l2.longValue() : jElapsedRealtime2) + 2000;
                    }
                    lValueOf = java.lang.Long.valueOf(java.lang.Math.max(500L, (jLongValue + 100) - jElapsedRealtime2));
                } else if (kotlin.jvm.internal.Intrinsics.areEqual(str, "hold-priority-voice") && !this.postHandoffRecoveryUsed && (this.voiceEndedDuringPendingLoss || (!this.priorityVoiceActive && !com.shilapi.xcertplay.media.NavigationPlayback.INSTANCE.snapshot().getPriorityVoiceActive()))) {
                    this.postHandoffRecoveryUsed = true;
                    this.voiceEndedDuringPendingLoss = false;
                    lValueOf = java.lang.Long.valueOf(java.lang.Math.max(500L, this.priorityVoicePreparingUntil - android.os.SystemClock.elapsedRealtime()));
                }
                com.shilapi.xcertplay.MediaIntegrationDiagnostics mediaIntegrationDiagnostics = com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE;
                if (musicHandoffLoss != null) {
                    str2 = " handoff=" + musicHandoffLoss.fpFetchHandoffUid();
                    if (str2 == null) {
                        str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                } else {
                    str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "focus", "music decision=" + str + " request=" + j2 + str2, null, 4, null);
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, "pause-phone")) {
                    this.command.invoke(2, "focus-loss");
                }
                if (lValueOf != null) {
                    fpQueueEnqueueHandoffRescue(j, musicHandoffLoss != null ? musicHandoffLoss.fpFetchHandoffUid() : 0L, lValueOf.longValue());
                }
            }
        }
    }

    public final synchronized void fpAssignPlayingPhase(boolean z) {
        if (this.closed) {
            return;
        }
        boolean z2 = this.playing != z;
        this.playing = z;
        fpReconcileSoundCoexistenceRelay();
        if (z && !this.session.isActive()) {
            this.session.setActive(true);
        }
        if (z2 && !z) {
            this.musicLeaseWasPaused = true;
            this.mediaHandoffStartedAt = null;
            this.mediaHandoffExpiresAt = null;
            this.mediaHandoffRequireConfirmedSelf = false;
            fpAbortEnqueueHandoffRescue();
            fpAbortTransientLossRescue();
            fpAbortNavRecoverRetries();
            this.revision++;
            this.permanentLossPending = false;
            this.handoffLoss = null;
            fpAbortDelayedTrackReq();
        }
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = this.session;
        android.support.v4.media.session.PlaybackStateCompat.Builder actions = new android.support.v4.media.session.PlaybackStateCompat.Builder().setActions(639L);
        boolean z3 = this.playing;
        mediaSessionCompat.setPlaybackState(actions.setState(z3 ? 3 : 2, this.position, z3 ? 1.0f : 0.0f, this.updatedAt).build());
        if (z2) {
            publishSourceStatus$default(this, false, 1, null);
        }
    }

    static /* synthetic */ void publishSourceStatus$default(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        standardMediaSessionAdapter.fpPublishOriginState(z);
    }

    private final void fpPublishOriginState(boolean z) {
        if (this.closed) {
            return;
        }
        com.shilapi.xcertplay.ZeekrSessionProtocol zeekrSessionProtocol = com.shilapi.xcertplay.ZeekrSessionProtocol.INSTANCE;
        java.lang.String packageName = this.app.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        android.os.Bundle bundleStatus = zeekrSessionProtocol.status(packageName, com.shilapi.xcertplay.host.R.drawable.ic_zeekr_media_source, this.playing, z, this.sourceType);
        this.session.setExtras(bundleStatus);
        this.session.sendSessionEvent("updateAppStatus", bundleStatus);
    }

    public final synchronized void fpPatchPos(java.lang.Long l, long j) {
        long jLongValue;
        if (l != null) {
            try {
                jLongValue = l.longValue();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        } else {
            jLongValue = -1;
        }
        this.position = jLongValue;
        this.updatedAt = j;
        fpAssignPlayingPhase(this.playing);
    }

    public final void fpPatchMetadataCore(java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "artist");
        fpPatchMetadata(new com.shilapi.xcertplay.media.CarPlayNowPlaying(str, null, str2, null, null, null, null, false, null, 506, null), null);
    }

    public final synchronized void fpPatchMetadata(com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying, "info");
        if (this.closed) {
            return;
        }
        java.lang.String uri = new android.content.Intent("com.shilapi.xcertplay.CARPLAY_SOURCE").setPackage(this.app.getPackageName()).toUri(0);
        com.shilapi.xcertplay.ZeekrSessionProtocol zeekrSessionProtocol = com.shilapi.xcertplay.ZeekrSessionProtocol.INSTANCE;
        android.support.v4.media.MediaMetadataCompat mediaMetadataCompatFromMediaMetadata = android.support.v4.media.MediaMetadataCompat.fromMediaMetadata(com.shilapi.xcertplay.CarPlayMediaKeys.INSTANCE.androidMetadata$common(carPlayNowPlaying, bitmap));
        java.lang.String packageName = this.app.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        kotlin.jvm.internal.Intrinsics.checkNotNull(uri);
        android.support.v4.media.MediaMetadataCompat mediaMetadataCompatMetadata = zeekrSessionProtocol.metadata(mediaMetadataCompatFromMediaMetadata, packageName, uri, this.sourceType);
        this.metadata = mediaMetadataCompatMetadata;
        this.session.setMetadata(mediaMetadataCompatMetadata);
    }

    public final synchronized void refresh() {
        if (this.closed) {
            return;
        }
        fpAssignPlayingPhase(this.playing);
        publishSourceStatus$default(this, false, 1, null);
    }

    public final void fpProcessMediaCtrl(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (this.closed) {
            return;
        }
        androidx.media.session.MediaButtonReceiver.handleIntent(this.session, intent);
    }

    /* JADX INFO: compiled from: StandardMediaSessionAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/StandardMediaSessionAdapter$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LOSS_CONFIRM_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "LATE_HANDOFF_MAX_MILLIS", "OWNER_CONFIRM_GRACE_MILLIS", "HANDOFF_OWNER_CONFIRM_MAX_MILLIS", "VOICE_SETUP_GRACE_MILLIS", "MUSIC_HANDOFF_WINDOW_MILLIS", "TRACK_RELEASE_HANDOFF_WINDOW_MILLIS", "POST_HANDOFF_SETTLE_MARGIN_MILLIS", "POST_HANDOFF_MIN_DELAY_MILLIS", "MUTED_RECOVERY_MILLIS", "TRANSIENT_LOSS_RECOVERY_MIN_MUTED_MS", "TRANSIENT_LOSS_RECOVERY_DELAYS_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getTRANSIENT_LOSS_RECOVERY_DELAYS_MS", "()[J", "focusResult", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "result", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Integer;)Ljava/lang/String;", "focusEvent", "change", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long[] fpFetchMs() {
            return com.shilapi.xcertplay.StandardMediaSessionAdapter.TRANSIENT_LOSS_RECOVERY_DELAYS_MS;
        }

        public final java.lang.String fpSelRes(java.lang.Integer num) {
            if (num != null && num.intValue() == 1) {
                return "granted";
            }
            if (num != null && num.intValue() == 2) {
                return "delayed";
            }
            return (num != null && num.intValue() == 0) ? "denied" : "unavailable";
        }

        public final java.lang.String fpSelEvt(int i) {
            if (i == -3) {
                return "duck";
            }
            if (i == -2) {
                return "transient-loss";
            }
            if (i == -1) {
                return "loss";
            }
            if (i == 1) {
                return "gain";
            }
            return java.lang.String.valueOf(i);
        }
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (this.closed) {
            return;
        }
        fpPublishOriginState(false);
        this.closed = true;
        this.mediaHandoffStartedAt = null;
        this.mediaHandoffExpiresAt = null;
        this.mediaHandoffRequireConfirmedSelf = false;
        fpAbortEnqueueHandoffRescue();
        fpAbortTransientLossRescue();
        fpAbortNavRecoverRetries();
        fpAbandonNavSel();
        this.navigationRequesting = false;
        this.revision++;
        this.session.setActive(false);
        this.session.release();
        java.util.Iterator it = kotlin.collections.CollectionsKt.toList(this.registeredFocusRequests).iterator();
        while (it.hasNext()) {
            fpAbandonSelReq((com.shilapi.xcertplay.compat.AudioFocusRequestCompat) it.next());
        }
        this.retainedMusicRequest = null;
        this.retainedMusicWasHeld = false;
        this.retainedMusicInvalidated = false;
        this.delayedPreviousRequest = null;
        this.focusHeld = false;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.carPlayMediaActive = false;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge2 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.carPlayNavigationActive = false;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge3 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.carPlayPriorityVoiceActive = false;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge4 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.lastCarPlayMusicGrantedAtMs = 0L;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge carPlayAudioCoexistenceBridge5 = com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.INSTANCE;
        com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge.lastCarPlayNavEndedAtMs = 0L;
    }
}
