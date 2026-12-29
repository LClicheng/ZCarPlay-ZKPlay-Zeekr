package com.zcplay.plugin.sdk;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fH&J\b\u0010\u0013\u001a\u00020\u000bH&J\b\u0010\u0014\u001a\u00020\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "", TtmlNode.TAG_LAYOUT, "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "getLayout", "()Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "output", "", "getOutput", "()[B", "setLevels", "", "levels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "process", "", "input", "offset", "length", "reset", "diagnosticSummary", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PcmUpmixerSession {
    String diagnosticSummary();

    SurroundLayoutSpec getLayout();

    byte[] getOutput();

    int process(byte[] input, int offset, int length);

    void reset();

    void setLevels(SurroundLevelsSpec levels);

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ int process$default(PcmUpmixerSession pcmUpmixerSession, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: process");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return pcmUpmixerSession.process(bArr, i, i2);
    }
}
