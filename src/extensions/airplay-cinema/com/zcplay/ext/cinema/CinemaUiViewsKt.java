package com.zcplay.ext.cinema;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a<\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000\u001a,\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a8\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0018*\u00020\u0019H\u0000¨\u0006\u001a"}, d2 = {"normalizeCinemaRotationDegrees", "", "degrees", "computeRotatedAspectSize", "Lkotlin/Pair;", "videoW", "videoH", "rotationDegrees", "availW", "availH", "computeRotatedTexturePostScale", "", "viewW", "viewH", "computeTextureTransformSpec", "Lcom/zcplay/ext/cinema/TextureTransformSpec;", "scaleMode", "Lcom/zcplay/ext/cinema/CinemaVideoScaleMode;", "mirrorConnectionLabel", "", "Lcom/zcplay/ext/cinema/CinemaUiState;", "chinese", "", "enableMirrorDiagnostics", "", "Landroid/widget/TextView;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaUiViewsKt {

    /* JADX INFO: compiled from: CinemaUiViews.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CinemaVideoScaleMode.values().length];
            try {
                iArr[CinemaVideoScaleMode.FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CinemaVideoScaleMode.FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int fpCanonTheaterRotationDegrees(int i) {
        int i2 = ((i % 360) + 360) % 360;
        if (45 <= i2 && i2 < 135) {
            return 90;
        }
        if (135 > i2 || i2 >= 225) {
            return (225 > i2 || i2 >= 315) ? 0 : 270;
        }
        return 180;
    }

    public static final Pair<Integer, Integer> fpDeriveRotatedAspectDim(int i, int i2, int i3, int i4, int i5) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i4, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i5, 1);
        int iFpCanonTheaterRotationDegrees = fpCanonTheaterRotationDegrees(i3);
        float fCoerceAtLeast = ((iFpCanonTheaterRotationDegrees == 90 || iFpCanonTheaterRotationDegrees == 270) ? RangesKt.coerceAtLeast(i2, 1) : RangesKt.coerceAtLeast(i, 1)) / ((iFpCanonTheaterRotationDegrees == 90 || iFpCanonTheaterRotationDegrees == 270) ? RangesKt.coerceAtLeast(i, 1) : RangesKt.coerceAtLeast(i2, 1));
        float f = iCoerceAtLeast;
        float f2 = iCoerceAtLeast2;
        if (fCoerceAtLeast > f / f2) {
            return TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(f / fCoerceAtLeast), 1)));
        }
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(f2 * fCoerceAtLeast), 1)), Integer.valueOf(iCoerceAtLeast2));
    }

    public static final Pair<Float, Float> fpDeriveRotatedTextureEnqueueScale(int i, int i2, int i3) {
        int iFpCanonTheaterRotationDegrees = fpCanonTheaterRotationDegrees(i3);
        if ((iFpCanonTheaterRotationDegrees == 90 || iFpCanonTheaterRotationDegrees == 270) && i > 0 && i2 > 0) {
            float f = i;
            float f2 = i2;
            return TuplesKt.to(Float.valueOf(f / f2), Float.valueOf(f2 / f));
        }
        return TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.0f));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    public static final TextureTransformSpec fpDeriveTextureTransformSpec(int i, int i2, int i3, int i4, int i5, CinemaVideoScaleMode cinemaVideoScaleMode) throws NoWhenBranchMatchedException {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(cinemaVideoScaleMode, "scaleMode");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        int iFpCanonTheaterRotationDegrees = fpCanonTheaterRotationDegrees(i5);
        boolean z = iFpCanonTheaterRotationDegrees == 90 || iFpCanonTheaterRotationDegrees == 270;
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(z ? i4 : i3, 1);
        if (!z) {
            i3 = i4;
        }
        float fCoerceAtLeast4 = fCoerceAtLeast3 / RangesKt.coerceAtLeast(i3, 1);
        float f3 = fCoerceAtLeast / fCoerceAtLeast2;
        int i6 = WhenMappings.$EnumSwitchMapping$0[cinemaVideoScaleMode.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (fCoerceAtLeast4 > f3) {
                f = fCoerceAtLeast2;
                f2 = fCoerceAtLeast4 * fCoerceAtLeast2;
            } else {
                f2 = fCoerceAtLeast;
                f = fCoerceAtLeast / fCoerceAtLeast4;
            }
        } else if (fCoerceAtLeast4 > f3) {
            f2 = fCoerceAtLeast;
            f = fCoerceAtLeast / fCoerceAtLeast4;
        } else {
            f = fCoerceAtLeast2;
            f2 = fCoerceAtLeast4 * fCoerceAtLeast2;
        }
        float f4 = z ? fCoerceAtLeast2 : fCoerceAtLeast;
        if (!z) {
            fCoerceAtLeast = fCoerceAtLeast2;
        }
        return new TextureTransformSpec(iFpCanonTheaterRotationDegrees, f2 / f4, f / fCoerceAtLeast, f2, f);
    }

    public static /* synthetic */ String mirrorConnectionLabel$default(CinemaUiState cinemaUiState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return fpFlipConnCaption(cinemaUiState, z);
    }

    public static final String fpFlipConnCaption(CinemaUiState cinemaUiState, boolean z) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "<this>");
        if (cinemaUiState.fpFetchFlipLibrary() != MirrorLibraryState.READY) {
            return CinemaLanguageKt.fpTheaterState(cinemaUiState.fpFetchFlipLibrary().getMessage(), z);
        }
        if (!cinemaUiState.fpFetchAirplayListening() && !StringsKt.isBlank(cinemaUiState.fpFetchAirplayWireFault())) {
            return (z ? "端口监听失败：" : "Could not open port · ") + CinemaLanguageKt.fpTheaterState(cinemaUiState.fpFetchAirplayWireFault(), z);
        }
        if (!StringsKt.isBlank(cinemaUiState.fpFetchHandshakeHint())) {
            return CinemaLanguageKt.fpTheaterState(cinemaUiState.fpFetchHandshakeHint(), z);
        }
        if (!cinemaUiState.fpFetchAirplayListening() || cinemaUiState.fpFetchAirplayEp() <= 0) {
            return z ? "镜像引擎就绪 · 等待广播" : "Mirroring ready · Waiting for discovery";
        }
        return (z ? "端口 " : "Port ") + cinemaUiState.fpFetchAirplayEp() + (z ? " 就绪 · 等待连接" : " ready · Waiting for connection");
    }

    public static final void fpActivateFlipDiag(final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaUiViewsKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaUiViewsKt.enableMirrorDiagnostics$lambda$1(textView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableMirrorDiagnostics$lambda$1(TextView textView, View view) {
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        String loadDetail$ext_airplay_cinema = uiState.fpFetchFlipLibrary() == MirrorLibraryState.READY ? "" : FairPlayNative.INSTANCE.getLoadDetail$ext_airplay_cinema();
        Context context = textView.getContext();
        List listListOf = CollectionsKt.listOf(new String[]{fpFlipConnCaption(uiState, CinemaLanguageKt.fpTheaterChinese(textView.getContext())), loadDetail$ext_airplay_cinema});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        Toast.makeText(context, CollectionsKt.joinToString$default(arrayList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), 1).show();
    }
}
