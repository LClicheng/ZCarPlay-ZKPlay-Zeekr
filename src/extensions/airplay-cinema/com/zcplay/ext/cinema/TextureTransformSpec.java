package com.zcplay.ext.cinema;

import kotlin.Metadata;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/cinema/TextureTransformSpec;", "", "rotationDegrees", "", "postScaleX", "", "postScaleY", "displayedWidth", "displayedHeight", "<init>", "(IFFFF)V", "getRotationDegrees", "()I", "getPostScaleX", "()F", "getPostScaleY", "getDisplayedWidth", "getDisplayedHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TextureTransformSpec {
    private final float displayedHeight;
    private final float displayedWidth;
    private final float postScaleX;
    private final float postScaleY;
    private final int rotationDegrees;

    public static /* synthetic */ TextureTransformSpec copy$default(TextureTransformSpec textureTransformSpec, int i, float f, float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = textureTransformSpec.rotationDegrees;
        }
        if ((i2 & 2) != 0) {
            f = textureTransformSpec.postScaleX;
        }
        if ((i2 & 4) != 0) {
            f2 = textureTransformSpec.postScaleY;
        }
        if ((i2 & 8) != 0) {
            f3 = textureTransformSpec.displayedWidth;
        }
        if ((i2 & 16) != 0) {
            f4 = textureTransformSpec.displayedHeight;
        }
        float f5 = f4;
        float f6 = f2;
        return textureTransformSpec.copy(i, f, f6, f3, f5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPostScaleX() {
        return this.postScaleX;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getPostScaleY() {
        return this.postScaleY;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getDisplayedWidth() {
        return this.displayedWidth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getDisplayedHeight() {
        return this.displayedHeight;
    }

    public final TextureTransformSpec copy(int rotationDegrees, float postScaleX, float postScaleY, float displayedWidth, float displayedHeight) {
        return new TextureTransformSpec(rotationDegrees, postScaleX, postScaleY, displayedWidth, displayedHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextureTransformSpec)) {
            return false;
        }
        TextureTransformSpec textureTransformSpec = (TextureTransformSpec) other;
        return this.rotationDegrees == textureTransformSpec.rotationDegrees && Float.compare(this.postScaleX, textureTransformSpec.postScaleX) == 0 && Float.compare(this.postScaleY, textureTransformSpec.postScaleY) == 0 && Float.compare(this.displayedWidth, textureTransformSpec.displayedWidth) == 0 && Float.compare(this.displayedHeight, textureTransformSpec.displayedHeight) == 0;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.rotationDegrees) * 31) + Float.hashCode(this.postScaleX)) * 31) + Float.hashCode(this.postScaleY)) * 31) + Float.hashCode(this.displayedWidth)) * 31) + Float.hashCode(this.displayedHeight);
    }

    public String toString() {
        return "TextureTransformSpec(rotationDegrees=" + this.rotationDegrees + ", postScaleX=" + this.postScaleX + ", postScaleY=" + this.postScaleY + ", displayedWidth=" + this.displayedWidth + ", displayedHeight=" + this.displayedHeight + ")";
    }

    public TextureTransformSpec(int i, float f, float f2, float f3, float f4) {
        this.rotationDegrees = i;
        this.postScaleX = f;
        this.postScaleY = f2;
        this.displayedWidth = f3;
        this.displayedHeight = f4;
    }

    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    public final float getPostScaleX() {
        return this.postScaleX;
    }

    public final float getPostScaleY() {
        return this.postScaleY;
    }

    public final float fpFetchDisplayedSpan() {
        return this.displayedWidth;
    }

    public final float fpFetchDisplayedTall() {
        return this.displayedHeight;
    }
}
