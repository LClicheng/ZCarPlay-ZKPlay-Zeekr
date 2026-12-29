package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0000\u001a4\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0006H\u0000\u001aF\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001aR\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00182\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0000\u001aD\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u000bH\u0000\u001ah\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u0003H\u0000\u001a\b\u00104\u001a\u000205H\u0000\u001a\f\u00106\u001a\u000207*\u000208H\u0000\"\u000e\u0010 \u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"computeEffectiveStageViewport", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "viewW", "", "viewH", "clusterCenterFit169", "", "computeBlindSpotPipRect", "Lcom/zcplay/ext/blindspot/BlindSpotPipRect;", "viewport", "pipNormX", "", "pipNormY", "pipWidthFraction", "hudProjection", "isRight", "computeDraggedPipNormPos", "Lkotlin/Pair;", "startNormX", "startNormY", "dxPx", "dyPx", "isBlindSpotPipResizeGripOnRight", "computeResizedBlindSpotPip", "Lkotlin/Triple;", "startWidthFraction", "gripOnRight", "computeRawDisplaySize", "previewW", "previewH", "rotationDegrees", "zoom", "DEWARP_MESH_COLS", "DEWARP_MESH_ROWS", "DEWARP_MESH_VERTEX_STRIDE_FLOATS", "DEWARP_MESH_VERTEX_COUNT", "DEWARP_MESH_INDEX_COUNT", "fillDewarpMeshVertices", "", "out", "", "cosYaw", "sinYaw", "cosP0", "sinP0", "tanHalfH", "halfDy", "dyCenter", "mirrorX", "fNormX", "fNormY", "sensorRot", "buildDewarpMeshIndices", "", "toGlVisualKey", "Lcom/zcplay/ext/blindspot/BlindSpotGlVisualKey;", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotDewarpGlViewKt {
    public static final int DEWARP_MESH_COLS = 32;
    public static final int DEWARP_MESH_INDEX_COUNT = 3840;
    public static final int DEWARP_MESH_ROWS = 20;
    public static final int DEWARP_MESH_VERTEX_COUNT = 693;
    public static final int DEWARP_MESH_VERTEX_STRIDE_FLOATS = 7;

    public static final boolean fpVerifySideZonePipScaleGripOnRh(float f) {
        return f <= 0.5f;
    }

    public static /* synthetic */ BlindSpotViewportRect computeEffectiveStageViewport$default(int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return fpDeriveEffectiveStageViewport(i, i2, z);
    }

    public static final BlindSpotViewportRect fpDeriveEffectiveStageViewport(int i, int i2, boolean z) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        float f = iCoerceAtLeast2;
        float f2 = iCoerceAtLeast / f;
        if (z && f2 > 2.15f) {
            int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(f * 1.7777778f), 1, iCoerceAtLeast);
            return new BlindSpotViewportRect(RangesKt.coerceAtLeast((iCoerceAtLeast - iCoerceIn) / 2, 0), 0, iCoerceIn, iCoerceAtLeast2);
        }
        return new BlindSpotViewportRect(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
    }

    public static /* synthetic */ BlindSpotPipRect computeBlindSpotPipRect$default(BlindSpotViewportRect blindSpotViewportRect, float f, float f2, float f3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            f3 = 0.3f;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        return fpDeriveSideZonePipRect(blindSpotViewportRect, f, f2, f3, z);
    }

    public static final BlindSpotPipRect fpDeriveSideZonePipRect(BlindSpotViewportRect blindSpotViewportRect, float f, float f2, float f3, boolean z) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "viewport");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(blindSpotViewportRect.getWidth(), 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(blindSpotViewportRect.getHeight(), 1);
        float fMin = z ? Math.min(1.0f, Math.min(fCoerceAtLeast / 500.0f, fCoerceAtLeast2 / 300.0f)) : 1.0f;
        float fCoerceIn = RangesKt.coerceIn(Math.min(fCoerceAtLeast, fCoerceAtLeast2) * 0.026f, 8.0f * fMin, 20.0f * fMin);
        float f4 = 2.0f * fCoerceIn;
        float f5 = fCoerceAtLeast - f4;
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(f5, 1.0f);
        float f6 = fCoerceAtLeast2 - f4;
        float fCoerceAtLeast4 = RangesKt.coerceAtLeast(f6, 1.0f);
        float fCoerceIn2 = RangesKt.coerceIn(f3, 0.22f, 0.52f);
        float fMin2 = Math.min(0.56f * fCoerceAtLeast, fCoerceAtLeast3);
        float fMin3 = Math.min(fCoerceAtLeast2 * 0.54f, fCoerceAtLeast4);
        float fCoerceIn3 = RangesKt.coerceIn(fCoerceAtLeast * fCoerceIn2, Math.min(110.0f * fMin, fMin2), fMin2);
        float fCoerceIn4 = RangesKt.coerceIn(fCoerceIn3 / 1.52f, Math.min(fMin * 72.0f, fMin3), fMin3);
        float fCoerceAtLeast5 = RangesKt.coerceAtLeast(f5 - fCoerceIn3, 0.0f);
        float fCoerceAtLeast6 = RangesKt.coerceAtLeast(f6 - fCoerceIn4, 0.0f);
        float left = blindSpotViewportRect.getLeft() + fCoerceIn + (RangesKt.coerceIn(f, 0.0f, 1.0f) * fCoerceAtLeast5);
        float top = blindSpotViewportRect.getTop() + fCoerceIn + (RangesKt.coerceIn(f2, 0.0f, 1.0f) * fCoerceAtLeast6);
        return new BlindSpotPipRect(left, top, fCoerceIn3 + left, fCoerceIn4 + top);
    }

    public static final BlindSpotPipRect fpDeriveSideZonePipRectCore(BlindSpotViewportRect blindSpotViewportRect, boolean z) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "viewport");
        Pair<Float, Float> pairFpBaseSideZonePipNormPos = BlindSpotPrefsKt.fpBaseSideZonePipNormPos(z);
        return computeBlindSpotPipRect$default(blindSpotViewportRect, ((Number) pairFpBaseSideZonePipNormPos.component1()).floatValue(), ((Number) pairFpBaseSideZonePipNormPos.component2()).floatValue(), 0.3f, false, 16, null);
    }

    public static /* synthetic */ Pair computeDraggedPipNormPos$default(BlindSpotViewportRect blindSpotViewportRect, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 32) != 0) {
            f5 = 0.3f;
        }
        return fpDeriveDraggedPipNormPos(blindSpotViewportRect, f, f2, f3, f4, f5);
    }

    public static final Pair<Float, Float> fpDeriveDraggedPipNormPos(BlindSpotViewportRect blindSpotViewportRect, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "viewport");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(blindSpotViewportRect.getWidth(), 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(blindSpotViewportRect.getHeight(), 1);
        float fCoerceIn = RangesKt.coerceIn(Math.min(fCoerceAtLeast, fCoerceAtLeast2) * 0.026f, 8.0f, 20.0f);
        BlindSpotPipRect blindSpotPipRectComputeBlindSpotPipRect$default = computeBlindSpotPipRect$default(blindSpotViewportRect, f, f2, f5, false, 16, null);
        float f6 = fCoerceIn * 2.0f;
        return TuplesKt.to(Float.valueOf(RangesKt.coerceIn(f + (f3 / RangesKt.coerceAtLeast((fCoerceAtLeast - f6) - blindSpotPipRectComputeBlindSpotPipRect$default.width(), 1.0f)), 0.0f, 1.0f)), Float.valueOf(RangesKt.coerceIn(f2 + (f4 / RangesKt.coerceAtLeast((fCoerceAtLeast2 - f6) - blindSpotPipRectComputeBlindSpotPipRect$default.height(), 1.0f)), 0.0f, 1.0f)));
    }

    public static final Triple<Float, Float, Float> fpDeriveResizedSideZonePip(BlindSpotViewportRect blindSpotViewportRect, float f, float f2, float f3, boolean z, float f4, float f5) {
        float right;
        float top;
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "viewport");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(blindSpotViewportRect.getWidth(), 1);
        float fCoerceIn = RangesKt.coerceIn(Math.min(fCoerceAtLeast, RangesKt.coerceAtLeast(blindSpotViewportRect.getHeight(), 1)) * 0.026f, 8.0f, 20.0f);
        BlindSpotPipRect blindSpotPipRectComputeBlindSpotPipRect$default = computeBlindSpotPipRect$default(blindSpotViewportRect, f, f2, f3, false, 16, null);
        if (!z) {
            f4 = -f4;
        }
        if (f2 > 0.65f) {
            f5 = -f5;
        }
        float f6 = f5 * 1.52f;
        if (Math.abs(f4) < Math.abs(f6)) {
            f4 = f6;
        }
        float fCoerceIn2 = RangesKt.coerceIn((blindSpotPipRectComputeBlindSpotPipRect$default.width() + f4) / fCoerceAtLeast, 0.22f, 0.52f);
        BlindSpotPipRect blindSpotPipRectComputeBlindSpotPipRect$default2 = computeBlindSpotPipRect$default(blindSpotViewportRect, 0.0f, 0.0f, fCoerceIn2, false, 16, null);
        float fWidth = blindSpotPipRectComputeBlindSpotPipRect$default2.width();
        float fHeight = blindSpotPipRectComputeBlindSpotPipRect$default2.height();
        float left = blindSpotViewportRect.getLeft() + fCoerceIn;
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast((blindSpotViewportRect.getRight() - fCoerceIn) - fWidth, left);
        float top2 = blindSpotViewportRect.getTop() + fCoerceIn;
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast((blindSpotViewportRect.getBottom() - fCoerceIn) - fHeight, top2);
        if (z) {
            right = blindSpotPipRectComputeBlindSpotPipRect$default.getLeft();
        } else {
            right = blindSpotPipRectComputeBlindSpotPipRect$default.getRight() - fWidth;
        }
        float fCoerceIn3 = RangesKt.coerceIn(right, left, fCoerceAtLeast2);
        if (f2 > 0.65f) {
            top = blindSpotPipRectComputeBlindSpotPipRect$default.getBottom() - fHeight;
        } else {
            top = blindSpotPipRectComputeBlindSpotPipRect$default.getTop();
        }
        float fCoerceIn4 = RangesKt.coerceIn(top, top2, fCoerceAtLeast3);
        float f7 = fCoerceAtLeast2 - left;
        float f8 = fCoerceAtLeast3 - top2;
        if (f7 > 0.5f) {
            f = RangesKt.coerceIn((fCoerceIn3 - left) / f7, 0.0f, 1.0f);
        }
        if (f8 > 0.5f) {
            f2 = RangesKt.coerceIn((fCoerceIn4 - top2) / f8, 0.0f, 1.0f);
        }
        return new Triple<>(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(fCoerceIn2));
    }

    public static final Pair<Float, Float> fpDerivePlainPanelDim(int i, int i2, int i3, int i4, int i5, float f) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        int iFpCanonSideZoneRotationDegrees = BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(i5);
        boolean z = iFpCanonSideZoneRotationDegrees == 90 || iFpCanonSideZoneRotationDegrees == 270;
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(z ? i4 : i3, 1);
        if (!z) {
            i3 = i4;
        }
        float fCoerceAtLeast4 = RangesKt.coerceAtLeast(i3, 1);
        float fMax = Math.max(fCoerceAtLeast / fCoerceAtLeast3, fCoerceAtLeast2 / fCoerceAtLeast4) * RangesKt.coerceIn(f, 1.0f, 1.6f);
        return TuplesKt.to(Float.valueOf(Math.max(fCoerceAtLeast, fCoerceAtLeast3 * fMax)), Float.valueOf(Math.max(fCoerceAtLeast2, fCoerceAtLeast4 * fMax)));
    }

    public static final void fpOpFillDewarpMeshVertices(float[] fArr, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i) {
        float f11;
        Intrinsics.checkNotNullParameter(fArr, "out");
        int i2 = 0;
        int i3 = 0;
        while (i2 < 21) {
            float f12 = i2 / 20.0f;
            float f13 = 2.0f;
            float f14 = f12 * 2.0f;
            float f15 = 1.0f;
            float f16 = 1.0f - f14;
            float f17 = f7 + ((f14 - 1.0f) * f6);
            int i4 = 0;
            while (i4 < 33) {
                float f18 = i4 / 32.0f;
                float f19 = (f18 * f13) - f15;
                float f20 = f19 * f8 * f5;
                float f21 = (f * f20) + f2;
                float f22 = ((-f2) * f20) + f;
                float f23 = (f3 * f17) - (f4 * f22);
                float f24 = (f4 * f17) + (f22 * f3);
                if (i == 90) {
                    f11 = -f21;
                    f21 = f23;
                } else if (i == 180) {
                    f21 = -f21;
                    f11 = -f23;
                } else if (i != 270) {
                    f11 = f23;
                } else {
                    f21 = -f23;
                    f11 = f21;
                }
                float f25 = f16;
                float fSqrt = (float) Math.sqrt((f21 * f21) + (f11 * f11));
                int i5 = i2;
                int i6 = i3;
                float f26 = 0.0f;
                float fAtan2 = fSqrt > 1.0E-5f ? ((float) Math.atan2(fSqrt, f24)) / fSqrt : 0.0f;
                float f27 = (f21 * fAtan2 * f9) + 0.5f;
                float f28 = (f11 * fAtan2 * f10) + 0.5f;
                if (f24 >= -0.45f) {
                    f26 = 1.0f;
                }
                fArr[i6] = f19;
                fArr[i6 + 1] = f25;
                fArr[i6 + 2] = f18;
                fArr[i6 + 3] = f12;
                fArr[i6 + 4] = f27;
                fArr[i6 + 5] = f28;
                i3 = i6 + 7;
                fArr[i6 + 6] = f26;
                i4++;
                f2 = f2;
                i2 = i5;
                f16 = f25;
                f13 = 2.0f;
                f15 = 1.0f;
            }
            i2++;
        }
    }

    public static final short[] fpComposeDewarpMeshIndices() {
        short[] sArr = new short[DEWARP_MESH_INDEX_COUNT];
        int i = 0;
        int i2 = 0;
        while (i < 20) {
            int i3 = i * 33;
            i++;
            int i4 = i * 33;
            for (int i5 = 0; i5 < 32; i5++) {
                int i6 = i3 + i5;
                short s = (short) i6;
                short s2 = (short) (i6 + 1);
                int i7 = i4 + i5;
                short s3 = (short) i7;
                sArr[i2] = s;
                sArr[i2 + 1] = s3;
                sArr[i2 + 2] = s2;
                sArr[i2 + 3] = s2;
                int i8 = i2 + 5;
                sArr[i2 + 4] = s3;
                i2 += 6;
                sArr[i8] = (short) (i7 + 1);
            }
        }
        return sArr;
    }

    public static final BlindSpotGlVisualKey fpToGlVisualTok(BlindSpotRenderSpec blindSpotRenderSpec) {
        Intrinsics.checkNotNullParameter(blindSpotRenderSpec, "<this>");
        return new BlindSpotGlVisualKey(blindSpotRenderSpec.fpFetchLiveSide(), blindSpotRenderSpec.fpFetchFisheyeDewarpEnabled(), blindSpotRenderSpec.fpFetchEffectivePipVisible(), blindSpotRenderSpec.fpFetchDashCenterFit169(), blindSpotRenderSpec.fpFetchCalibration(), blindSpotRenderSpec.fpFetchPipDragHighlight(), blindSpotRenderSpec.fpFetchHudProjection(), blindSpotRenderSpec.fpFetchOutTone());
    }
}
