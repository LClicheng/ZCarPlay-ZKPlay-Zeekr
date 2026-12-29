package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2Messages.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0086\bø\u0001\u0000J-\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0086\bø\u0001\u0000J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2Messages;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "build", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "endpoint", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoint;", "block", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyBuilder;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/ExtensionFunctionType;", "buildRaw", "messageId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reader", "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;", "frame", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2Messages {
    public static final com.shilapi.xcertplay.iap2.message.Iap2Messages INSTANCE = new com.shilapi.xcertplay.iap2.message.Iap2Messages();

    private Iap2Messages() {
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame build(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint endpoint, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder, kotlin.Unit> block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(endpoint);
        block.invoke(iap2BodyBuilderOf);
        return iap2BodyBuilderOf.build();
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpComposePlain(int i, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "block");
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOpaque = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.opaque(i);
        function1.invoke(iap2BodyBuilderOpaque);
        return iap2BodyBuilderOpaque.build();
    }

    public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader reader(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        return com.shilapi.xcertplay.iap2.body.Iap2BodyReader.INSTANCE.of(frame);
    }
}
