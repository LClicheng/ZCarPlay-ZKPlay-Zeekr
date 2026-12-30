import com.freeplay.analytics.AnalyticsPolicy;
import com.shilapi.xcertplay.SplitScreenPolicy;

/**
 * Pure JVM unit tests covering Zeekr 8295 full, 2/3 split, and 1/3 split viewports
 * (at 160dpi and 240dpi), scaling consistency, density rescale loop prevention,
 * HeroActionsRow stacking, CarPlay aspect matching, and dialog bounds.
 */
public final class SplitScreenLayoutTests {
    private static int passed = 0;

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("Assertion failed: " + msg);
        }
        passed++;
    }

    private static void checkClose(double expected, double actual, double eps, String msg) {
        if (Math.abs(expected - actual) > eps) {
            throw new AssertionError("Assertion failed: " + msg + " | expected=" + expected + ", actual=" + actual);
        }
        passed++;
    }

    public static void main(String[] args) {
        // 1. Auto scaling on Zeekr 8295 (2560x1464 @ 160dpi): NO integer-division jump, 2/3 <= full
        float fullScale1340 = SplitScreenPolicy.fpComputeScale(0, 1340);
        float fullScale1464 = SplitScreenPolicy.fpComputeScale(0, 1464);
        float twoThirds1340 = SplitScreenPolicy.fpComputeScale(0, 1340);
        float twoThirds1300 = SplitScreenPolicy.fpComputeScale(0, 1300);
        float twoThirds1464 = SplitScreenPolicy.fpComputeScale(0, 1464);
        float oneThird850 = SplitScreenPolicy.fpComputeScale(0, 850);
        float oneThird820 = SplitScreenPolicy.fpComputeScale(0, 820);
        float oneThird780 = SplitScreenPolicy.fpComputeScale(0, 780);
        float oneThird900 = SplitScreenPolicy.fpComputeScale(0, 900);

        checkClose(1.5, fullScale1340, 1e-4, "full 2560x1340 auto scale capped at 1.5");
        checkClose(1.5, fullScale1464, 1e-4, "full 2560x1464 auto scale stays 1.5 (no 2x jump)");
        checkClose(fullScale1340, twoThirds1340, 1e-4, "2/3 1700x1340 scale equals full screen");
        checkClose(1.5, twoThirds1300, 1e-4, "2/3 1680x1300 scale stays 1.5");
        checkClose(fullScale1464, twoThirds1464, 1e-4, "2/3 1700x1464 never scales bigger than full screen");
        check(twoThirds1464 <= fullScale1340 + 1e-4, "2/3 with hidden bars never zooms larger than full screen");
        checkClose(850.0 / 720.0, oneThird850, 1e-4, "1/3 850x1340 continuous scale");
        checkClose(820.0 / 720.0, oneThird820, 1e-4, "1/3 820x1300 continuous scale");
        checkClose(780.0 / 720.0, oneThird780, 1e-4, "1/3 780x1260 continuous scale");
        checkClose(900.0 / 720.0, oneThird900, 1e-4, "1/3 900x1464 continuous scale");
        checkClose(1.0, SplitScreenPolicy.fpComputeScale(0, 720), 1e-4, "sw=720 stays 1.0");
        checkClose(1.0, SplitScreenPolicy.fpComputeScale(0, 480), 1e-4, "sw=480 stays 1.0");
        checkClose(1.25, SplitScreenPolicy.fpComputeScale(125, 1340), 1e-4, "explicit 125% honored");
        checkClose(1.0, SplitScreenPolicy.fpComputeScale(100, 1464), 1e-4, "explicit 100% honored");

        // 2. Window auto scale for extensions (full, 2/3, 1/3 at 160dpi & 240dpi)
        checkClose(1.5, SplitScreenPolicy.fpComputeWindowAutoScale(0, 2560, 1340, 1.0f), 1e-4, "ext full 2560x1340");
        checkClose(1.5, SplitScreenPolicy.fpComputeWindowAutoScale(0, 1650, 1464, 1.0f), 1e-4, "ext 2/3 1650x1464 <= full");
        checkClose(1.5, SplitScreenPolicy.fpComputeWindowAutoScale(0, 1680, 1300, 1.0f), 1e-4, "ext 2/3 1680x1300");
        check(SplitScreenPolicy.fpComputeWindowAutoScale(0, 1700, 1464, 1.0f)
                <= SplitScreenPolicy.fpComputeWindowAutoScale(0, 2560, 1464, 1.0f), "ext 2/3 never exceeds full (160dpi)");
        checkClose(850.0 / 720.0, SplitScreenPolicy.fpComputeWindowAutoScale(0, 850, 1340, 1.0f), 1e-4, "ext 1/3 850x1340");
        checkClose(1.0, SplitScreenPolicy.fpComputeWindowAutoScale(0, 850, 1340, 1.5f), 1e-4, "ext 1/3 850x1340 @ 240dpi");
        checkClose(893.3333 / 720.0, SplitScreenPolicy.fpComputeWindowAutoScale(0, 1700, 1340, 1.5f), 1e-3, "ext 2/3 @ 240dpi");

        // 2b. Verify 4-arg fpComputeScale matches fpComputeWindowAutoScale across 160dpi & 240dpi full/2/3/1/3
        int[][] twoThirdsWidthsHeights = {
                { 1650, 1260 }, { 1650, 1464 }, { 1680, 1300 }, { 1680, 1464 },
                { 1700, 1340 }, { 1700, 1464 }, { 1750, 1464 }
        };
        float[] densities = { 1.0f, 1.5f };
        for (float d : densities) {
            int dpiTag = Math.round(d * 160);
            int fullWdp1464 = Math.round(2560 / d);
            int fullHdp1464 = Math.round(1464 / d);
            float fullScaleSameBars = SplitScreenPolicy.fpComputeScale(0, Math.min(fullWdp1464, fullHdp1464), fullWdp1464, fullHdp1464);
            for (int[] wh : twoThirdsWidthsHeights) {
                int wPx = wh[0];
                int hPx = wh[1];
                int wDp = Math.round(wPx / d);
                int hDp = Math.round(hPx / d);
                int swDp = Math.min(wDp, hDp);
                float cfgScale = SplitScreenPolicy.fpComputeScale(0, swDp, wDp, hDp);
                float winScale = SplitScreenPolicy.fpComputeWindowAutoScale(0, wPx, hPx, d);
                checkClose(cfgScale, winScale, 0.005,
                        "scale parity " + wPx + "x" + hPx + "@" + dpiTag + "dpi");
                check(cfgScale <= fullScaleSameBars + 1e-4,
                        "2/3 scale <= full same-bar scale " + wPx + "x" + hPx + "@" + dpiTag + "dpi");
                int effW = Math.round(wPx / (d * cfgScale));
                int effH = Math.round(hPx / (d * cfgScale));
                check(SplitScreenPolicy.fpIsExpanded(effW, effH, 1.0f),
                        "2/3 stays expanded " + wPx + "x" + hPx + "@" + dpiTag + "dpi (effW=" + effW + ", effH=" + effH + ")");
                check(effW >= 840,
                        "2/3 effective width >= 840dp " + wPx + "x" + hPx + "@" + dpiTag + "dpi");
                // Rescale oscillation check at this dpi
                int overrideDpi = Math.round(dpiTag * cfgScale);
                int[] back = SplitScreenPolicy.fpRescaleDpToSystemDensity(effW, effH, Math.min(effW, effH), overrideDpi, dpiTag);
                float nextScale = SplitScreenPolicy.fpComputeScale(0, back[2], back[0], back[1]);
                checkClose(cfgScale, nextScale, 0.01,
                        "no rescale oscillation " + wPx + "x" + hPx + "@" + dpiTag + "dpi");
            }
        }

        // 3. Rescale Configuration dp back to system density to eliminate densityDpi oscillation
        int[] rescaled = SplitScreenPolicy.fpRescaleDpToSystemDensity(1133, 893, 893, 240, 160);
        check(Math.abs(rescaled[0] - 1700) <= 1, "rescaled widthDp back to system 160dpi");
        check(Math.abs(rescaled[1] - 1340) <= 1, "rescaled heightDp back to system 160dpi");
        check(Math.abs(rescaled[2] - 1340) <= 1, "rescaled swDp back to system 160dpi");
        checkClose(1.5, SplitScreenPolicy.fpComputeScale(0, rescaled[2], rescaled[0], rescaled[1]), 1e-4, "rescaled 2/3 keeps stable 1.5x (no oscillation)");

        int[] unchanged = SplitScreenPolicy.fpRescaleDpToSystemDensity(850, 1340, 850, 160, 160);
        check(unchanged[0] == 850 && unchanged[1] == 1340 && unchanged[2] == 850, "same density unchanged");

        // 4. Expanded vs compact layout across all 3 tiers (Auto AND forced 100%)
        // Full 2560x1340 @ Auto 1.5x -> 1707x893dp
        check(SplitScreenPolicy.fpIsExpanded(Math.round(2560 / fullScale1340), Math.round(1340 / fullScale1340), 1.0f),
                "full 2560x1340 expanded");
        // 2/3 1700x1340 @ Auto 1.5x -> 1133x893dp
        int w23a = Math.round(1700 / twoThirds1340);
        int h23a = Math.round(1340 / twoThirds1340);
        check(SplitScreenPolicy.fpIsExpanded(w23a, h23a, 1.0f), "2/3 1700x1340 expanded (with rail)");
        check(w23a - 224 - 72 >= 720, "2/3 1700x1340 home content keeps 2-column (>=720dp)");
        // 2/3 1680x1300 @ Auto 1.5x -> 1120x867dp
        int w23b = Math.round(1680 / twoThirds1300);
        int h23b = Math.round(1300 / twoThirds1300);
        check(SplitScreenPolicy.fpIsExpanded(w23b, h23b, 1.0f), "2/3 1680x1300 expanded");
        check(w23b - 224 - 72 >= 720, "2/3 1680x1300 home content keeps 2-column");
        // 2/3 1650x1260 @ Auto 1.5x -> 1100x840dp
        check(SplitScreenPolicy.fpIsExpanded(Math.round(1650 / 1.5f), Math.round(1260 / 1.5f), 1.0f),
                "2/3 1650x1260 expanded");
        // 2/3 1700x1340 @ 240dpi Auto -> 914x720dp
        float s23_240 = SplitScreenPolicy.fpComputeWindowAutoScale(0, 1700, 1340, 1.5f);
        check(SplitScreenPolicy.fpIsExpanded(Math.round(1700 / (1.5f * s23_240)), Math.round(1340 / (1.5f * s23_240)), 1.0f),
                "2/3 1700x1340 @ 240dpi stays expanded");

        // 1/3 viewports MUST be compact single-column (both Auto and forced 100%)
        check(!SplitScreenPolicy.fpIsExpanded(Math.round(850 / oneThird850), Math.round(1340 / oneThird850), 1.0f),
                "1/3 850x1340 Auto is compact single-column");
        check(!SplitScreenPolicy.fpIsExpanded(Math.round(820 / oneThird820), Math.round(1300 / oneThird820), 1.0f),
                "1/3 820x1300 Auto is compact single-column");
        check(!SplitScreenPolicy.fpIsExpanded(Math.round(780 / oneThird780), Math.round(1260 / oneThird780), 1.0f),
                "1/3 780x1260 Auto is compact single-column");
        check(!SplitScreenPolicy.fpIsExpanded(850, 1340, 1.0f), "1/3 850x1340 forced 100% stays compact single-column");
        check(!SplitScreenPolicy.fpIsExpanded(900, 1464, 1.0f), "1/3 900x1464 forced 100% stays compact single-column");
        check(!SplitScreenPolicy.fpIsExpanded(820, 1300, 1.0f), "1/3 820x1300 forced 100% stays compact single-column");
        // Landscape compact phone/window 840x400 remains expanded
        check(SplitScreenPolicy.fpIsExpanded(840, 400, 1.0f), "landscape 840x400 stays expanded");

        // 5. Extension breakpoints (Acoustic EQ & Cinema)
        check(2560 >= SplitScreenPolicy.DSP_WIDE_MIN_WIDTH_DP, "DSP full is 2-col");
        check(1680 >= SplitScreenPolicy.DSP_WIDE_MIN_WIDTH_DP, "DSP 2/3 1680 is 2-col");
        check(1650 >= SplitScreenPolicy.DSP_WIDE_MIN_WIDTH_DP, "DSP 2/3 1650 is 2-col");
        check(850 < SplitScreenPolicy.DSP_WIDE_MIN_WIDTH_DP, "DSP 1/3 850 is compact 1-col");
        check(900 < SplitScreenPolicy.DSP_WIDE_MIN_WIDTH_DP, "DSP 1/3 900 is compact 1-col");

        check(Math.round(2560 / fullScale1340) >= SplitScreenPolicy.CINEMA_WIDE_MIN_WIDTH_DP, "Cinema full is 2-col");
        check(Math.round(1700 / twoThirds1340) >= SplitScreenPolicy.CINEMA_WIDE_MIN_WIDTH_DP, "Cinema 2/3 1700 is 2-col");
        check(Math.round(1650 / twoThirds1464) >= SplitScreenPolicy.CINEMA_WIDE_MIN_WIDTH_DP, "Cinema 2/3 1650x1464 is 2-col");
        check(Math.round(850 / oneThird850) < SplitScreenPolicy.CINEMA_WIDE_MIN_WIDTH_DP, "Cinema 1/3 850 is 1-col");
        check(Math.round(820 / oneThird820) < SplitScreenPolicy.CINEMA_WIDE_MIN_WIDTH_DP, "Cinema 1/3 820 is 1-col");

        // 6. HeroActionsRow stacking on narrow 1/3 widths
        check(SplitScreenPolicy.fpShouldStackHeroActions(false, 310, 160, 160, 10), "HeroActions stacks when two buttons overflow");
        check(!SplitScreenPolicy.fpShouldStackHeroActions(false, 680, 180, 160, 10), "HeroActions stays horizontal when roomy");
        check(!SplitScreenPolicy.fpShouldStackHeroActions(true, 310, 180, 160, 12), "HeroActions wide/art keeps horizontal");

        // 7. CarPlayViewAreas aspect matching for 2/3 (1706x1464) and 1/3 (852x1464) split areas
        check(SplitScreenPolicy.fpAspectFitsCarPlay(1706, 1464, 1700, 1340), "CarPlay 2/3 matches 1700x1340");
        check(SplitScreenPolicy.fpAspectFitsCarPlay(1706, 1464, 1680, 1300), "CarPlay 2/3 matches 1680x1300");
        check(SplitScreenPolicy.fpAspectFitsCarPlay(1706, 1464, 1650, 1260), "CarPlay 2/3 matches 1650x1260");
        check(SplitScreenPolicy.fpAspectFitsCarPlay(852, 1464, 850, 1340), "CarPlay 1/3 matches 850x1340");
        check(SplitScreenPolicy.fpAspectFitsCarPlay(852, 1464, 820, 1300), "CarPlay 1/3 matches 820x1300");
        check(SplitScreenPolicy.fpAspectFitsCarPlay(852, 1464, 780, 1260), "CarPlay 1/3 matches 780x1260");
        check(!SplitScreenPolicy.fpAspectFitsCarPlay(2560, 1464, 850, 1340), "CarPlay full does NOT falsely match 1/3");

        // 8. Adaptive dialog bounds across full, 2/3, and 1/3
        int[] dFull = AnalyticsPolicy.fpComputeAdaptiveDialogBoundsPx(2560, 1340, 1.5f, 640, 0.86f);
        int[] dTwoThirds = AnalyticsPolicy.fpComputeAdaptiveDialogBoundsPx(1700, 1340, 1.5f, 640, 0.86f);
        int[] dOneThird = AnalyticsPolicy.fpComputeAdaptiveDialogBoundsPx(850, 1340, oneThird850, 640, 0.86f);
        check(dFull[0] > 0 && dFull[0] <= Math.round(2560 * 0.94f), "Aurora dialog fits full width");
        check(dTwoThirds[0] > 0 && dTwoThirds[0] <= Math.round(1700 * 0.94f), "Aurora dialog fits 2/3 width");
        check(dOneThird[0] > 0 && dOneThird[0] <= Math.round(850 * 0.94f), "Aurora dialog fits 1/3 width");
        check(dOneThird[0] >= Math.round(280 * oneThird850), "Aurora dialog 1/3 remains legible");

        int[] hudFull = SplitScreenPolicy.fpComputeDialogSizePx(2560, 1340, 1.0f, 0.96f, 0.96f, 1240, 0.94f);
        int[] hud23 = SplitScreenPolicy.fpComputeDialogSizePx(1700, 1340, 1.0f, 0.96f, 0.96f, 1240, 0.94f);
        int[] hud13 = SplitScreenPolicy.fpComputeDialogSizePx(850, 1340, 1.0f, 0.96f, 0.96f, 1240, 0.94f);
        check(hudFull[0] == 1240 && hud23[0] == 1240 && hud13[0] == Math.round(850 * 0.96f),
                "HUD calibration dialog respects maxWidthDp and shrinks cleanly on 1/3");

        System.out.println("SplitScreenLayoutTests PASS (" + passed + " checks)");
    }
}
