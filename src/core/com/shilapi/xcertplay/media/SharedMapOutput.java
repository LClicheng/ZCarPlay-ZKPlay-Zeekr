package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: SharedMapOutput.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010&\u001a\u00020\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160(J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0012H\u0002J\u0018\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0014H\u0002J\b\u00101\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u000f0\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n \r*\u0004\u0018\u00010\u001f0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00062"}, d2 = {"Lcom/shilapi/xcertplay/media/SharedMapOutput;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "handler", "Landroid/os/Handler;", "failed", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/os/Handler;Lkotlin/jvm/functions/Function1;)V", "display", "Landroid/opengl/EGLDisplay;", "kotlin.jvm.PlatformType", "context", "Landroid/opengl/EGLContext;", "windows", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/opengl/EGLSurface;", "source", "Landroid/graphics/SurfaceTexture;", "input", "Landroid/view/Surface;", "program", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "matrix", "transform", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dimensions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "quad", "Ljava/nio/FloatBuffer;", "slowFrames", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastDrawNs", "getLastDrawNs", "()J", "open", "targets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bind", "window", "shader", "type", "code", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "draw", "st", "close", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SharedMapOutput implements java.lang.AutoCloseable {
    private android.opengl.EGLContext context;
    private final int[] dimensions;
    private boolean eglInitialized;
    private final android.opengl.EGLDisplay display;
    private final kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> failed;
    private final android.os.Handler handler;
    private android.view.Surface input;
    private volatile long lastDrawNs;
    private int matrix;
    private int program;
    private final java.nio.FloatBuffer quad;
    private int slowFrames;
    private android.graphics.SurfaceTexture source;
    private final float[] transform;
    private final java.util.List<android.opengl.EGLSurface> windows;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedMapOutput(android.os.Handler handler, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "failed");
        this.handler = handler;
        this.failed = function1;
        this.display = android.opengl.EGL14.eglGetDisplay(0);
        this.context = android.opengl.EGL14.EGL_NO_CONTEXT;
        this.windows = new java.util.ArrayList();
        this.transform = new float[16];
        this.dimensions = new int[2];
        java.nio.FloatBuffer floatBufferAsFloatBuffer = java.nio.ByteBuffer.allocateDirect(32).order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        this.quad = floatBufferAsFloatBuffer;
    }

    /* JADX INFO: renamed from: fpFetchFinalSketchNs, reason: from getter */
    public final long getLastDrawNs() {
        return this.lastDrawNs;
    }

    public final android.view.Surface open(java.util.List<? extends android.view.Surface> targets) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(targets, "targets");
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.display, android.opengl.EGL14.EGL_NO_DISPLAY) || !android.opengl.EGL14.eglInitialize(this.display, null, 0, null, 0)) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        this.eglInitialized = true;
        android.opengl.EGLConfig[] eGLConfigArr = new android.opengl.EGLConfig[1];
        if (!android.opengl.EGL14.eglChooseConfig(this.display, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12339, 4, 12344}, 0, eGLConfigArr, 0, 1, this.dimensions, 0) || this.dimensions[0] <= 0) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        android.opengl.EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig == null) {
            throw new java.lang.IllegalStateException("Required value was null.".toString());
        }
        android.opengl.EGLContext eGLContextEglCreateContext = android.opengl.EGL14.eglCreateContext(this.display, eGLConfig, android.opengl.EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        this.context = eGLContextEglCreateContext;
        if (kotlin.jvm.internal.Intrinsics.areEqual(eGLContextEglCreateContext, android.opengl.EGL14.EGL_NO_CONTEXT)) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        for (android.view.Surface surface : targets) {
            if (!surface.isValid()) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            android.opengl.EGLSurface eGLSurfaceEglCreateWindowSurface = android.opengl.EGL14.eglCreateWindowSurface(this.display, eGLConfig, surface, new int[]{12344}, 0);
            if (kotlin.jvm.internal.Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, android.opengl.EGL14.EGL_NO_SURFACE)) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            java.util.List<android.opengl.EGLSurface> list = this.windows;
            kotlin.jvm.internal.Intrinsics.checkNotNull(eGLSurfaceEglCreateWindowSurface);
            list.add(eGLSurfaceEglCreateWindowSurface);
        }
        bind((android.opengl.EGLSurface) kotlin.collections.CollectionsKt.first(this.windows));
        this.program = android.opengl.GLES20.glCreateProgram();
        fpOpShader(35633, "attribute vec2 p; uniform mat4 m; varying vec2 uv; void main(){ gl_Position=vec4(p,0.,1.); uv=(m*vec4(p*.5+.5,0.,1.)).xy; }");
        fpOpShader(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float; varying vec2 uv; uniform samplerExternalOES tex; void main(){ gl_FragColor=texture2D(tex,uv); }");
        android.opengl.GLES20.glBindAttribLocation(this.program, 0, "p");
        android.opengl.GLES20.glLinkProgram(this.program);
        android.opengl.GLES20.glGetProgramiv(this.program, 35714, this.dimensions, 0);
        if (this.dimensions[0] == 0) {
            java.lang.String strGlGetProgramInfoLog = android.opengl.GLES20.glGetProgramInfoLog(this.program);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strGlGetProgramInfoLog, "glGetProgramInfoLog(...)");
            throw new java.lang.IllegalStateException(strGlGetProgramInfoLog.toString());
        }
        android.opengl.GLES20.glUseProgram(this.program);
        this.matrix = android.opengl.GLES20.glGetUniformLocation(this.program, "m");
        android.opengl.GLES20.glEnableVertexAttribArray(0);
        android.opengl.GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (java.nio.Buffer) this.quad);
        android.opengl.GLES20.glGenTextures(1, this.dimensions, 0);
        int i = this.dimensions[0];
        android.opengl.GLES20.glBindTexture(36197, i);
        android.opengl.GLES20.glTexParameteri(36197, 10241, 9729);
        android.opengl.GLES20.glTexParameteri(36197, 10240, 9729);
        android.opengl.GLES20.glTexParameteri(36197, 10242, 33071);
        android.opengl.GLES20.glTexParameteri(36197, 10243, 33071);
        if (android.opengl.GLES20.glGetError() != 0) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        android.graphics.SurfaceTexture surfaceTexture = new android.graphics.SurfaceTexture(i);
        this.source = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new android.graphics.SurfaceTexture.OnFrameAvailableListener() { // from class: com.shilapi.xcertplay.media.SharedMapOutput$$ExternalSyntheticLambda0
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(android.graphics.SurfaceTexture surfaceTexture2) {
                com.shilapi.xcertplay.media.SharedMapOutput.open$lambda$3(this.f$0, surfaceTexture2);
            }
        }, this.handler);
        android.view.Surface surface2 = new android.view.Surface(surfaceTexture);
        this.input = surface2;
        return surface2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$3(com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput, android.graphics.SurfaceTexture surfaceTexture) {
        java.lang.Object obj;
        if (sharedMapOutput.source == surfaceTexture) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                kotlin.jvm.internal.Intrinsics.checkNotNull(surfaceTexture);
                sharedMapOutput.draw(surfaceTexture);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> function1 = sharedMapOutput.failed;
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                function1.invoke(th2);
            }
        }
    }

    private final void bind(android.opengl.EGLSurface window) {
        if (!android.opengl.EGL14.eglMakeCurrent(this.display, window, window, this.context)) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
    }

    private final void fpOpShader(int i, java.lang.String str) {
        int iGlCreateShader = android.opengl.GLES20.glCreateShader(i);
        android.opengl.GLES20.glShaderSource(iGlCreateShader, str);
        android.opengl.GLES20.glCompileShader(iGlCreateShader);
        android.opengl.GLES20.glGetShaderiv(iGlCreateShader, 35713, this.dimensions, 0);
        if (this.dimensions[0] == 0) {
            java.lang.String strGlGetShaderInfoLog = android.opengl.GLES20.glGetShaderInfoLog(iGlCreateShader);
            android.opengl.GLES20.glDeleteShader(iGlCreateShader);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strGlGetShaderInfoLog, "glGetShaderInfoLog(...)");
            throw new java.lang.IllegalStateException(strGlGetShaderInfoLog.toString());
        }
        android.opengl.GLES20.glAttachShader(this.program, iGlCreateShader);
        android.opengl.GLES20.glDeleteShader(iGlCreateShader);
    }

    private final void draw(android.graphics.SurfaceTexture st) {
        long jNanoTime = java.lang.System.nanoTime();
        st.updateTexImage();
        st.getTransformMatrix(this.transform);
        android.opengl.GLES20.glUniformMatrix4fv(this.matrix, 1, false, this.transform, 0);
        for (android.opengl.EGLSurface eGLSurface : this.windows) {
            bind(eGLSurface);
            if (!android.opengl.EGL14.eglQuerySurface(this.display, eGLSurface, 12375, this.dimensions, 0)) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            if (!android.opengl.EGL14.eglQuerySurface(this.display, eGLSurface, 12374, this.dimensions, 1)) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            int[] iArr = this.dimensions;
            android.opengl.GLES20.glViewport(0, 0, iArr[0], iArr[1]);
            android.opengl.GLES20.glDrawArrays(5, 0, 4);
            if (android.opengl.GLES20.glGetError() != 0 || !android.opengl.EGL14.eglSwapBuffers(this.display, eGLSurface)) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
        }
        this.lastDrawNs = java.lang.System.nanoTime();
        int i = this.lastDrawNs - jNanoTime > 55000000 ? this.slowFrames + 1 : 0;
        this.slowFrames = i;
        if (i >= 12) {
            throw new java.lang.IllegalStateException("map compositor slow".toString());
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        android.graphics.SurfaceTexture surfaceTexture = this.source;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        android.view.Surface surface = this.input;
        if (surface != null) {
            surface.release();
        }
        android.graphics.SurfaceTexture surfaceTexture2 = this.source;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        this.source = null;
        this.input = null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.display, android.opengl.EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        android.opengl.EGL14.eglMakeCurrent(this.display, android.opengl.EGL14.EGL_NO_SURFACE, android.opengl.EGL14.EGL_NO_SURFACE, android.opengl.EGL14.EGL_NO_CONTEXT);
        java.util.Iterator<T> it = this.windows.iterator();
        while (it.hasNext()) {
            android.opengl.EGL14.eglDestroySurface(this.display, (android.opengl.EGLSurface) it.next());
        }
        this.windows.clear();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.context, android.opengl.EGL14.EGL_NO_CONTEXT)) {
            android.opengl.EGL14.eglDestroyContext(this.display, this.context);
        }
        this.context = android.opengl.EGL14.EGL_NO_CONTEXT;
        this.program = 0;
        android.opengl.EGL14.eglReleaseThread();
        if (this.eglInitialized) {
            this.eglInitialized = false;
            android.opengl.EGL14.eglTerminate(this.display);
        }
    }
}
