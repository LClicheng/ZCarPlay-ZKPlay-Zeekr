package com.zcplay.ext.blindspot;

import android.opengl.GLES20;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotGlShaderUtils;", "", "<init>", "()V", "VERTEX_SHADER", "", "HUD_TONE", "FRAGMENT_SHADER_PASSTHROUGH", "VERTEX_SHADER_DEWARP_MESH", "FRAGMENT_SHADER_DEWARP_MESH", "buildProgram", "", "vertexSrc", "fragmentSrc", "compileShader", "type", "src", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotGlShaderUtils {
    public static final String FRAGMENT_SHADER_DEWARP_MESH = "\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES sTexture;\n        \n        uniform vec2 uHudTone;\n        vec3 cameraColor(vec3 rgb) {\n            if (uHudTone.x == 1.0 && uHudTone.y == 1.0) return rgb;\n            float y = dot(rgb, vec3(0.299, 0.587, 0.114));\n            return clamp((mix(vec3(y), rgb, uHudTone.y) - 0.5) * uHudTone.x + 0.5, 0.0, 1.0);\n        }\n    \n        uniform mat4 uTexMatrix;\n        uniform int uIsPip;\n        uniform int uPipHighlight;\n        uniform vec2 uVpSizePx;\n        uniform float uCornerRadiusPx;\n        uniform float uBorderPx;\n        varying vec2 vScreenUv;\n        varying vec2 vImgUv;\n        varying float vValid;\n\n        float roundedBoxSdf(vec2 p, vec2 halfExtents, float radius) {\n            vec2 q = abs(p) - halfExtents + vec2(radius);\n            return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;\n        }\n\n        void main() {\n            float maskAlpha = 1.0;\n            float borderMix = 0.0;\n            if (uIsPip == 1) {\n                vec2 pxPos = (vScreenUv - 0.5) * uVpSizePx;\n                vec2 halfExt = uVpSizePx * 0.5 - vec2(1.0);\n                float d = roundedBoxSdf(pxPos, halfExt, uCornerRadiusPx);\n                if (d > 1.2) {\n                    discard;\n                }\n                maskAlpha = 1.0 - smoothstep(-0.75, 0.75, d);\n                borderMix = smoothstep(-uBorderPx - 0.7, -uBorderPx + 0.5, d);\n            }\n\n            vec3 bg = vec3(0.039, 0.051, 0.071);\n            vec3 color;\n            if (vValid < 0.5 || vImgUv.x < 0.0 || vImgUv.x > 1.0 || vImgUv.y < 0.0 || vImgUv.y > 1.0) {\n                color = bg;\n            } else {\n                vec2 glUv = vec2(vImgUv.x, 1.0 - vImgUv.y);\n                vec2 texUv = (uTexMatrix * vec4(glUv, 0.0, 1.0)).xy;\n                vec3 sampled = cameraColor(texture2D(sTexture, texUv).rgb);\n                float fx = smoothstep(0.0, 0.015, vImgUv.x) * smoothstep(1.0, 0.985, vImgUv.x);\n                float fy = smoothstep(0.0, 0.015, vImgUv.y) * smoothstep(1.0, 0.985, vImgUv.y);\n                color = mix(bg, sampled, fx * fy);\n            }\n\n            if (uIsPip == 1) {\n                vec3 borderCol = (uPipHighlight == 1)\n                    ? vec3(0.95, 0.78, 0.58)\n                    : vec3(0.76, 0.88, 0.98);\n                float borderAlpha = (uPipHighlight == 1) ? 0.96 : 0.72;\n                color = mix(color, borderCol, borderMix * borderAlpha);\n            }\n            if (uIsPip == 0 && uCornerRadiusPx > 0.0) {\n                float d = roundedBoxSdf((vScreenUv - 0.5) * uVpSizePx, uVpSizePx * 0.5, uCornerRadiusPx);\n                maskAlpha = 1.0 - smoothstep(-0.75, 0.75, d);\n                color *= maskAlpha;\n            }\n            gl_FragColor = vec4(color, maskAlpha);\n        }\n    ";
    public static final String FRAGMENT_SHADER_PASSTHROUGH = "\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES sTexture;\n        \n        uniform vec2 uHudTone;\n        vec3 cameraColor(vec3 rgb) {\n            if (uHudTone.x == 1.0 && uHudTone.y == 1.0) return rgb;\n            float y = dot(rgb, vec3(0.299, 0.587, 0.114));\n            return clamp((mix(vec3(y), rgb, uHudTone.y) - 0.5) * uHudTone.x + 0.5, 0.0, 1.0);\n        }\n    \n        uniform mat4 uTexMatrix;\n        uniform vec2 uViewSize;\n        uniform vec2 uDispSize;\n        uniform float uHudRadius;\n        uniform int uRotation;\n        uniform float uFlipX;\n        varying vec2 vScreenUv;\n\n        void main() {\n            vec2 delta = (vScreenUv - 0.5) * uViewSize;\n            float ix = (delta.x / max(uDispSize.x, 1.0)) * uFlipX;\n            float iy = delta.y / max(uDispSize.y, 1.0);\n            if (abs(ix) > 0.5 || abs(iy) > 0.5) {\n                gl_FragColor = vec4(0.039, 0.051, 0.071, 1.0);\n                return;\n            }\n            float sx;\n            float sy;\n            if (uRotation == 90) {\n                sx = iy;\n                sy = -ix;\n            } else if (uRotation == 180) {\n                sx = -ix;\n                sy = -iy;\n            } else if (uRotation == 270) {\n                sx = -iy;\n                sy = ix;\n            } else {\n                sx = ix;\n                sy = iy;\n            }\n            vec2 glUv = vec2(sx + 0.5, 1.0 - (sy + 0.5));\n            vec2 texUv = (uTexMatrix * vec4(glUv, 0.0, 1.0)).xy;\n            vec4 sampleColor = texture2D(sTexture, texUv);\n            sampleColor.rgb = cameraColor(sampleColor.rgb);\n            if (uHudRadius > 0.0) {\n                vec2 q = abs(delta) - 0.5 * uViewSize + vec2(uHudRadius);\n                float d = length(max(q, 0.0)) - uHudRadius;\n                sampleColor *= 1.0 - smoothstep(-0.75, 0.75, d);\n            }\n            gl_FragColor = sampleColor;\n        }\n    ";
    private static final String HUD_TONE = "\n        uniform vec2 uHudTone;\n        vec3 cameraColor(vec3 rgb) {\n            if (uHudTone.x == 1.0 && uHudTone.y == 1.0) return rgb;\n            float y = dot(rgb, vec3(0.299, 0.587, 0.114));\n            return clamp((mix(vec3(y), rgb, uHudTone.y) - 0.5) * uHudTone.x + 0.5, 0.0, 1.0);\n        }\n    ";
    public static final BlindSpotGlShaderUtils INSTANCE = new BlindSpotGlShaderUtils();
    public static final String VERTEX_SHADER = "\n        attribute vec2 aPosition;\n        attribute vec2 aScreenUv;\n        varying vec2 vScreenUv;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vScreenUv = aScreenUv;\n        }\n    ";
    public static final String VERTEX_SHADER_DEWARP_MESH = "\n        attribute vec2 aPosition;\n        attribute vec2 aScreenUv;\n        attribute vec2 aImgUv;\n        attribute float aValid;\n        varying vec2 vScreenUv;\n        varying vec2 vImgUv;\n        varying float vValid;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vScreenUv = aScreenUv;\n            vImgUv = aImgUv;\n            vValid = aValid;\n        }\n    ";

    private BlindSpotGlShaderUtils() {
    }

    public final int fpComposeProgram(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "vertexSrc");
        Intrinsics.checkNotNullParameter(str2, "fragmentSrc");
        int iFpOpCompileShader = fpOpCompileShader(35633, str);
        if (iFpOpCompileShader == 0) {
            return 0;
        }
        int iFpOpCompileShader2 = fpOpCompileShader(35632, str2);
        if (iFpOpCompileShader2 == 0) {
            GLES20.glDeleteShader(iFpOpCompileShader);
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iFpOpCompileShader);
        GLES20.glAttachShader(iGlCreateProgram, iFpOpCompileShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GLES20.glDeleteShader(iFpOpCompileShader);
        GLES20.glDeleteShader(iFpOpCompileShader2);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    private final int fpOpCompileShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
