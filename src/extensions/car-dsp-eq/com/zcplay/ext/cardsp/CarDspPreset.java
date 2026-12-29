package com.zcplay.ext.cardsp;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspModels.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001CB¡\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020?J\u0016\u0010@\u001a\u00020\u00032\u0006\u0010>\u001a\u00020?2\u0006\u0010A\u001a\u00020?J\u000e\u0010B\u001a\u00020\u00032\u0006\u0010>\u001a\u00020?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0015\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u0017\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0011\u0010\u0018\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<¨\u0006D"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspPreset;", "", "key", "", "titleZh", "titleEn", "circleZh", "compactZh", "circleEn", "descZh", "descEn", "waveBars", "", "gainsDb", "subBassPercent", "", "vocalClarityPercent", "stageWidthPercent", "hallAmbiencePercent", "preampDb", "", "exciterPercent", "dynamicPolishPercent", "stage3dPercent", "tubeWarmthPercent", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[F[FIIIIFIIII)V", "getKey", "()Ljava/lang/String;", "getTitleZh", "getTitleEn", "getCircleZh", "getCompactZh", "getCircleEn", "getDescZh", "getDescEn", "getWaveBars", "()[F", "getGainsDb", "getSubBassPercent", "()I", "getVocalClarityPercent", "getStageWidthPercent", "getHallAmbiencePercent", "getPreampDb", "()F", "getExciterPercent", "getDynamicPolishPercent", "getStage3dPercent", "getTubeWarmthPercent", "ZEEKR_HARMAN", "LIVE_4D", "VOCAL_CLARITY", "DEEP_BASS", "ANALOG_TUBE", "EDM_PUNCH", "CONCERT_HALL", "STUDIO_PURE", "LATE_NIGHT", "FLAT", "CUSTOM", "label", "isZh", "", "circleLabel", "compact", "description", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum CarDspPreset {
    ZEEKR_HARMAN("zeekr_harman", "哈曼曲线", "Harman Curve", "哈曼曲线", "哈曼", "Harman", "三频微瞬态抛光 + 丝绸高频泛音 + 7.1.4 仪表台齐平全息声场，饱满通透立现旗舰水准（日常首选）", "3-band micro-transient polish, silk HF exciter & elevated holographic front stage (daily reference).", new float[]{0.64f, 0.92f, 0.5f, 0.8f, 0.72f}, new float[]{3.5f, 5.0f, 2.0f, -3.0f, -1.0f, 0.8f, 2.5f, 3.5f, 2.8f, 4.0f}, 52, 42, 124, 12, -0.5f, 64, 72, 60, 20),
    LIVE_4D("live_4d", "4D 现场", "4D Live", "4D现场", "4D", "4D Live", "敞亮体育馆早期反射 + 主唱入厅融合 + 7.1.4 天空穹顶与环绕正交扩散，流行与演唱会如临内场前排", "Bright stadium early reflections, vocal-integrated reverb & 360-degree overhead dome immersion.", new float[]{0.72f, 0.9f, 0.78f, 0.96f, 0.84f}, new float[]{3.0f, 4.5f, 2.0f, -2.5f, -0.5f, 1.5f, 3.0f, 4.2f, 4.8f, 5.8f}, 48, 46, 136, 30, -0.5f, 72, 78, 92, 16),
    VOCAL_CLARITY("vocal_clarity", "人声清透", "Vocal Clarity", "人声清透", "人声", "Vocal", "温润底盘 + 250–500Hz 磁性胸腔共鸣 + 甲类胆机动态泛音，强化中置贴耳结像与呼吸微细节", "Warm chest body, Class-A vocal sheen & focused center-channel spotlight with intimate breath detail.", new float[]{0.38f, 0.72f, 1.0f, 0.76f, 0.44f}, new float[]{-2.5f, -1.8f, -0.5f, 0.8f, 2.2f, 3.2f, 3.8f, 2.2f, 1.5f, 3.2f}, 12, 38, 94, 8, -0.5f, 42, 74, 24, 38),
    DEEP_BASS("deep_bass", "澎湃低音", "Deep Bass", "澎湃低音", "低音", "Bass", "低音炮独立通路与限幅解耦 + 高弹性瞬态重击，胸口下潜翻倍的同时人声与高频纹丝不动", "Decoupled LFE thunder punch with tight transient slam that never ducks vocals or sparkle.", new float[]{1.0f, 0.88f, 0.56f, 0.46f, 0.4f}, new float[]{6.5f, 7.8f, 5.0f, -3.8f, -2.5f, -0.5f, 2.0f, 3.2f, 2.8f, 3.5f}, 85, 30, 118, 6, -1.0f, 48, 80, 48, 24),
    ANALOG_TUBE("analog_tube", "模拟胆机", "Analog Tube", "模拟胆机", "胆机", "Tube", "真·甲类 300B 动态偏置偶次泛音 + 变压器醇厚低频润泽，微开丝绸空气感，经典老歌与爵士极其毒耳", "Dynamic-bias Class-A 300B triode warmth and transformer bass glow with silky upper-air polish.", new float[]{0.74f, 0.86f, 0.76f, 0.62f, 0.56f}, new float[]{3.2f, 4.2f, 3.5f, 2.0f, 1.8f, 1.2f, -0.2f, -1.5f, -0.5f, 2.2f}, 44, 22, 116, 18, -0.5f, 32, 60, 46, 88),
    EDM_PUNCH("edm_punch", "电音燃驱", "EDM Punch", "电音燃驱", "电音", "Punch", "三频全瞬态爆裂弹性 + 独立重炮 + 防混叠丝绸高频与 7.1.4 全场燃动，大音量极爽不炸耳", "Full 3-band transient snap, decoupled sub punch & anti-aliased silk highs built for club energy.", new float[]{0.94f, 0.98f, 0.44f, 0.86f, 0.96f}, new float[]{5.0f, 6.8f, 2.8f, -5.0f, -3.5f, 0.5f, 2.8f, 5.0f, 4.8f, 6.2f}, 70, 42, 132, 6, -1.0f, 82, 95, 72, 10),
    CONCERT_HALL("concert_hall", "柏林音乐厅", "Concert Hall", "音乐厅", "音乐厅", "Hall", "早期侧墙反射 + 正交 FDN 木质大厅 + 7.1.4 挑高天空穹顶与主唱自然入厅，交响与现场纵深磅礴", "Early side-wall reflections, wooden FDN hall & elevated 7.1.4 cathedral dome with integrated soloist.", new float[]{0.54f, 0.78f, 0.96f, 0.78f, 0.54f}, new float[]{2.5f, 3.5f, 2.2f, -1.5f, 1.8f, 1.5f, 1.8f, 4.0f, 5.5f, 6.8f}, 32, 32, 140, 86, -0.5f, 68, 62, 88, 20),
    STUDIO_PURE("studio_pure", "纯净解析", "Hi-Res Studio", "纯净解析", "解析", "Hi-Res", "零混响零染厚，专注中高频微瞬态细节还原与监听级 LCR 精准结像，钢琴拨弦与无损器乐极度犀利", "Zero-reverb mastering precision with crisp micro-transient resolution and laser LCR imaging.", new float[]{0.46f, 0.54f, 0.62f, 0.72f, 0.82f}, new float[]{-0.5f, 0.0f, -0.5f, -2.0f, -0.5f, 0.5f, 1.8f, 2.5f, 2.5f, 3.2f}, 0, 28, 108, 0, 0.0f, 44, 52, 26, 0),
    LATE_NIGHT("late_night", "深夜柔和", "Late Night", "深夜柔和", "深夜", "Night", "低音量等响度自适应暖声补偿 + 甲类胆机丝绒包裹，小音量巡航依然醇厚清晰不发闷", "Fletcher-Munson low-volume warmth & velvet triode sheen for rich effortless night drives.", new float[]{0.76f, 0.68f, 0.52f, 0.36f, 0.3f}, new float[]{5.0f, 5.5f, 3.5f, 1.8f, 0.8f, -1.0f, -3.8f, -6.0f, -6.5f, -3.5f}, 45, 0, 110, 22, 0.0f, 12, 55, 38, 72),
    FLAT("flat", "平直监听", "Flat Reference", "平直监听", "平直", "Flat", "全频段 0 dB 零染色原声基准，适合与各预设进行 A/B 对比试听", "0 dB neutral reference response for direct A/B comparison.", new float[]{0.48f, 0.48f, 0.48f, 0.48f, 0.48f}, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, 0, 0, 100, 0, 0.0f, 0, 0, 0, 0),
    CUSTOM("custom", "自定义方案", "Custom", "自定义", "自定义", "Custom", "实时保存你在声学调音台中手动调节的 10 段均衡器与增强参数", "Your personalized 10-band parametric EQ curve and tuning parameters.", new float[]{0.58f, 0.88f, 0.44f, 0.94f, 0.62f}, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, 30, 30, 110, 10, 0.0f, 45, 55, 40, 12);

    private final String circleEn;
    private final String circleZh;
    private final String compactZh;
    private final String descEn;
    private final String descZh;
    private final int dynamicPolishPercent;
    private final int exciterPercent;
    private final float[] gainsDb;
    private final int hallAmbiencePercent;
    private final String key;
    private final float preampDb;
    private final int stage3dPercent;
    private final int stageWidthPercent;
    private final int subBassPercent;
    private final String titleEn;
    private final String titleZh;
    private final int tubeWarmthPercent;
    private final int vocalClarityPercent;
    private final float[] waveBars;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<CarDspPreset> getEntries() {
        return $ENTRIES;
    }

    CarDspPreset(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, float f, int i5, int i6, int i7, int i8) {
        this.key = str;
        this.titleZh = str2;
        this.titleEn = str3;
        this.circleZh = str4;
        this.compactZh = str5;
        this.circleEn = str6;
        this.descZh = str7;
        this.descEn = str8;
        this.waveBars = fArr;
        this.gainsDb = fArr2;
        this.subBassPercent = i;
        this.vocalClarityPercent = i2;
        this.stageWidthPercent = i3;
        this.hallAmbiencePercent = i4;
        this.preampDb = f;
        this.exciterPercent = i5;
        this.dynamicPolishPercent = i6;
        this.stage3dPercent = i7;
        this.tubeWarmthPercent = i8;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTitleZh() {
        return this.titleZh;
    }

    public final String getTitleEn() {
        return this.titleEn;
    }

    public final String getCircleZh() {
        return this.circleZh;
    }

    public final String getCompactZh() {
        return this.compactZh;
    }

    public final String getCircleEn() {
        return this.circleEn;
    }

    public final String getDescZh() {
        return this.descZh;
    }

    public final String getDescEn() {
        return this.descEn;
    }

    public final float[] getWaveBars() {
        return this.waveBars;
    }

    public final float[] getGainsDb() {
        return this.gainsDb;
    }

    public final int getSubBassPercent() {
        return this.subBassPercent;
    }

    public final int getVocalClarityPercent() {
        return this.vocalClarityPercent;
    }

    public final int getStageWidthPercent() {
        return this.stageWidthPercent;
    }

    public final int getHallAmbiencePercent() {
        return this.hallAmbiencePercent;
    }

    public final float getPreampDb() {
        return this.preampDb;
    }

    public final int getExciterPercent() {
        return this.exciterPercent;
    }

    public final int getDynamicPolishPercent() {
        return this.dynamicPolishPercent;
    }

    public final int getStage3dPercent() {
        return this.stage3dPercent;
    }

    public final int getTubeWarmthPercent() {
        return this.tubeWarmthPercent;
    }

    public final String label(boolean isZh) {
        return isZh ? this.titleZh : this.titleEn;
    }

    public final String circleLabel(boolean isZh, boolean compact) {
        if (!isZh) {
            return this.circleEn;
        }
        if (compact) {
            return this.compactZh;
        }
        return this.circleZh;
    }

    public final String description(boolean isZh) {
        return isZh ? this.descZh : this.descEn;
    }

    /* JADX INFO: compiled from: CarDspModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspPreset$Companion;", "", "<init>", "()V", "fromKey", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "raw", "", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CarDspPreset fromKey(String raw) {
            Object next;
            if (Intrinsics.areEqual(raw, "harman") || Intrinsics.areEqual(raw, "zeekr_harman")) {
                return CarDspPreset.ZEEKR_HARMAN;
            }
            Iterator it = CarDspPreset.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CarDspPreset) next).getKey(), raw));
            CarDspPreset carDspPreset = (CarDspPreset) next;
            return carDspPreset == null ? CarDspPreset.ZEEKR_HARMAN : carDspPreset;
        }
    }
}
