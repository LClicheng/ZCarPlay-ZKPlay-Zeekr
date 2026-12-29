package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: AndroidMediaSink.kt */
@kotlin.Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u008b\u00022\u00020\u0001:\u0004\u008a\u0002\u008b\u0002BÑ\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\b\u0012\b\b\u0002\u0010!\u001a\u00020\b\u0012\b\b\u0002\u0010\"\u001a\u00020\b\u0012\b\b\u0002\u0010#\u001a\u00020\b\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d\u0012\u0012\b\u0002\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u001d\u0012\b\b\u0002\u0010'\u001a\u00020\b\u0012\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0017\u0012\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017\u0012\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u0017\u0012\b\b\u0002\u0010+\u001a\u00020,\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017¢\u0006\u0004\b/\u00100J\u000e\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020\u0005J \u0010O\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020\bH\u0002J\u0010\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020UH\u0002J\b\u0010V\u001a\u00020\bH\u0002J\u0018\u0010W\u001a\u00020\u00142\u0006\u0010T\u001a\u00020U2\u0006\u0010X\u001a\u00020\bH\u0002J\u0018\u0010Y\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\bH\u0002J\b\u0010[\u001a\u00020\u0014H\u0002J\u0010\u0010^\u001a\u00020\u00142\u0006\u0010_\u001a\u00020\bH\u0016J\u000e\u0010`\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u0005J\u0007\u0010\u0088\u0001\u001a\u00020UJ\u0010\u0010\u0089\u0001\u001a\u00020\u00142\u0007\u0010\u008a\u0001\u001a\u00020\bJ\u0011\u0010\u008b\u0001\u001a\u00020\u00142\b\u0010\u008c\u0001\u001a\u00030\u0084\u0001J\u0010\u0010\u008d\u0001\u001a\u00020\u00142\u0007\u0010\u008a\u0001\u001a\u00020\bJ\u0010\u0010\u008e\u0001\u001a\u00020\u00142\u0007\u0010\u008a\u0001\u001a\u00020\bJ\u0010\u0010\u008f\u0001\u001a\u00020\u00142\u0007\u0010\u0090\u0001\u001a\u00020\u0005J\u0014\u0010¨\u0001\u001a\u0004\u0018\u00010\u00032\u0007\u0010©\u0001\u001a\u00020\u0005H\u0002J\u0012\u0010ª\u0001\u001a\u00020\b2\u0007\u0010©\u0001\u001a\u00020\u0005H\u0002J\u001d\u0010«\u0001\u001a\u00020\u00142\u0007\u0010¬\u0001\u001a\u00020U2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010®\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u0005H\u0002J!\u0010º\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\r\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u001dH\u0016J'\u0010¼\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\u0013\u0010»\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017H\u0016J\u0012\u0010½\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u0005H\u0002J\u0018\u0010¾\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003J\u0018\u0010¿\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010À\u0001\u001a\u00020\b2\u0007\u0010©\u0001\u001a\u00020\u0005J\u0019\u0010Á\u0001\u001a\u00030Â\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0007\u0010Ã\u0001\u001a\u00020\bJ.\u0010Ä\u0001\u001a\u00020\b2\u0007\u0010©\u0001\u001a\u00020\u00052\u0007\u0010Å\u0001\u001a\u00020j2\b\u0010Æ\u0001\u001a\u00030Ç\u00012\u0007\u0010È\u0001\u001a\u00020UH\u0002J\u001b\u0010É\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\u0007\u0010Å\u0001\u001a\u00020jH\u0002J\u0010\u0010Ê\u0001\u001a\u00020\b2\u0007\u0010Ë\u0001\u001a\u00020UJ\u0016\u0010Ì\u0001\u001a\u00020\u00142\r\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u001dJ\u0012\u0010Î\u0001\u001a\u00020\u00142\u0007\u0010Å\u0001\u001a\u00020jH\u0002J\u0016\u0010Ï\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0Ð\u0001H\u0002J\n\u0010×\u0001\u001a\u0005\u0018\u00010Ø\u0001J\u0010\u0010Ù\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u0005J#\u0010Ú\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\u0007\u0010Û\u0001\u001a\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0019\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020j0Ð\u00012\u0007\u0010©\u0001\u001a\u00020\u0005H\u0002J$\u0010Ü\u0001\u001a\u00020\u00142\u001b\u0010Ý\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\u001c\u0010Þ\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\b\u0010ß\u0001\u001a\u00030\u0099\u0001H\u0016J\u001c\u0010à\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\b\u0010á\u0001\u001a\u00030·\u0001H\u0016J\u001c\u0010â\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\b\u0010ã\u0001\u001a\u00030·\u0001H\u0016J.\u0010â\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\b\u0010ã\u0001\u001a\u00030·\u00012\u0007\u0010ä\u0001\u001a\u00020U2\u0007\u0010å\u0001\u001a\u00020UH\u0016J\u001a\u0010æ\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\bH\u0016J\u0012\u0010ç\u0001\u001a\u00020\u00142\u0007\u0010è\u0001\u001a\u00020\u0018H\u0016J%\u0010é\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u0002032\b\u0010ë\u0001\u001a\u00030ì\u00012\u0007\u0010í\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010î\u0001\u001a\u00020\u00142\u0007\u0010ï\u0001\u001a\u00020\bH\u0016J\u0012\u0010ð\u0001\u001a\u00020\u00142\u0007\u0010ñ\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010ò\u0001\u001a\u00020\u00142\u0007\u0010\u00ad\u0001\u001a\u00020\u0018H\u0016J/\u0010ó\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u0002032\b\u0010ë\u0001\u001a\u00030ì\u00012\b\u0010ô\u0001\u001a\u00030·\u00012\u0007\u0010õ\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010ö\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u000203H\u0016J\u0012\u0010÷\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u000203H\u0016J\t\u0010ø\u0001\u001a\u00020\u0014H\u0002J\u001a\u0010ù\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u0002032\u0006\u0010P\u001a\u00020\bH\u0002J\u001c\u0010ú\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u0002032\b\u0010û\u0001\u001a\u00030ü\u0001H\u0016J\u0012\u0010ý\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u000203H\u0016J\u0012\u0010þ\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u000203H\u0002J\u0012\u0010ÿ\u0001\u001a\u00020\u00142\u0007\u0010ê\u0001\u001a\u000203H\u0002J\u0014\u0010\u0080\u0002\u001a\u00020\u00142\t\u0010ê\u0001\u001a\u0004\u0018\u000103H\u0002J\u001b\u0010\u0081\u0002\u001a\u00020\u00142\u0007\u0010\u0082\u0002\u001a\u0002032\u0007\u0010\u00ad\u0001\u001a\u00020\u0018H\u0002J\u0012\u0010\u0083\u0002\u001a\u00020\u00142\u0007\u0010\u0082\u0002\u001a\u000203H\u0002J\u0007\u0010\u0084\u0002\u001a\u00020\u0014J\u0012\u0010\u0085\u0002\u001a\u00020j2\u0007\u0010©\u0001\u001a\u00020\u0005H\u0002J4\u0010\u0086\u0002\u001a\u00020j2\u0007\u0010©\u0001\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000b\b\u0002\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u00182\t\b\u0002\u0010\u0088\u0002\u001a\u00020\bH\u0002J\u001e\u0010\u0089\u0002\u001a\u0004\u0018\u00010}2\u0007\u0010ê\u0001\u001a\u0002032\b\u0010ë\u0001\u001a\u00030ì\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020402X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020602X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010E\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bG\u0010HR\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020]X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010g\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000302X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020j02X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010m\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d`oX\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010p\u001aB\u0012\f\u0012\n r*\u0004\u0018\u00010j0j\u0012\f\u0012\n r*\u0004\u0018\u00010\b0\b r* \u0012\f\u0012\n r*\u0004\u0018\u00010j0j\u0012\f\u0012\n r*\u0004\u0018\u00010\b0\b\u0018\u00010q0qX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010s\u001a\u00020UX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001a\u0010x\u001a\u00020UX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010u\"\u0004\bz\u0010wR\u0014\u0010{\u001a\b\u0012\u0004\u0012\u0002030eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010|\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020}02X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010~\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u007f02X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u007fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0081\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010}0\u0082\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0083\u0001\u001a\u00030\u0084\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0091\u0001\u001a\u000f\u0012\u0004\u0012\u000203\u0012\u0005\u0012\u00030\u0092\u000102X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0094\u0001\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0098\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u0099\u000102X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u009a\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d02X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u009b\u0001\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u001702X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010£\u0001\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000RG\u0010°\u0001\u001a:\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180²\u0001\u0012\u0004\u0012\u00020\u00030±\u0001j\u001c\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180²\u0001\u0012\u0004\u0012\u00020\u0003`³\u0001X\u0082\u0004¢\u0006\u0002\n\u0000RG\u0010´\u0001\u001a:\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180²\u0001\u0012\u0004\u0012\u00020j0±\u0001j\u001c\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180²\u0001\u0012\u0004\u0012\u00020j`³\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010¶\u0001\u001a\u001d\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0005\u0012\u00030·\u00010²\u000102X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010¸\u0001\u001a\f r*\u0005\u0018\u00010¹\u00010¹\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010Ñ\u0001\u001a\u00020\b8F¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001R\"\u0010Õ\u0001\u001a\u00020\b2\u0007\u0010Ô\u0001\u001a\u00020\b@BX\u0086\u000e¢\u0006\n\n\u0000\u001a\u0006\bÖ\u0001\u0010Ó\u0001¨\u0006\u008c\u0002"}, d2 = {"Lcom/shilapi/xcertplay/media/AndroidMediaSink;", "Lcom/shilapi/xcertplay/airplay/MediaSink;", "surface", "Landroid/view/Surface;", "videoWidth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "videoHeight", "preferSoftwareHevcDecoder", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "advancedAudioChannelMapping", "audioFocusEnabled", "audioFocusAutoYield", "mediaChannel", "navigationChannel", "navigationAttenuationDb", "context", "Landroid/content/Context;", "navigationStreamType", "onScreenStreamActiveChanged", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mediaBufferMillis", "onAudioDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onMediaAudioChanged", "callEchoCancellation", "callVoiceFilter", "callSpeakerphone", "Lkotlin/Function0;", "videoPacingDelayMillis", "mainVideoFrameRate", "vendorLowLatencyDecoder", "mtkDecoderTuningEnabled", "navigationPromptAudioFocus", "mediaFocusManagedExternally", "onMediaPcmStarted", "navigationFocusOwner", "Lcom/shilapi/xcertplay/media/NavigationFocusOwner;", "musicSurroundEnabled", "onBufferedMediaRate", "onBufferedMediaTransition", "onBufferedMediaPlayback", "upmixOutput", "Lcom/shilapi/xcertplay/media/MusicOutputSelection;", "dolbyOutput", "onAudioTrackReleasing", "<init>", "(Landroid/view/Surface;IIZZZZIIILandroid/content/Context;ILkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function0;IIZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/shilapi/xcertplay/media/MusicOutputSelection;Lcom/shilapi/xcertplay/media/MusicOutputSelection;Lkotlin/jvm/functions/Function1;)V", "callEchoReferences", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/shilapi/xcertplay/airplay/AudioStreamId;", "Lcom/shilapi/xcertplay/media/EchoReference;", "callFarEndWindows", "Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow;", "appContext", "audioManager", "Landroid/media/AudioManager;", "carMicrophoneRoute", "Lcom/shilapi/xcertplay/media/CarMicrophoneRoute;", "mediaBusLayouts", "Lcom/shilapi/xcertplay/media/MediaBusLayouts;", "priorityVoiceRevision", "Ljava/util/concurrent/atomic/AtomicLong;", "pendingMediaSpeechRelease", "lastPriorityVoiceSetupNs", "priorityVoiceClosed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "notifiedPriorityVoiceActive", "priorityVoiceHandler", "Landroid/os/Handler;", "getPriorityVoiceHandler", "()Landroid/os/Handler;", "priorityVoiceHandler$delegate", "Lkotlin/Lazy;", "audioFocusCoordinator", "Lcom/shilapi/xcertplay/media/AudioFocusCoordinator;", "setMusicDuckPercent", "percent", "priorityVoiceChanged", "active", "mediaSpeechReleased", "mediaAvailable", "deferPriorityVoiceReleaseIfBusy", "revision", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasActivePriorityVoiceEndpoint", "finishMediaSpeechRelease", "handoff", "notifyPriorityVoice", "mediaSpeechHandoff", "reconcilePriorityVoiceIfIdle", "navigationPromptFocus", "Lcom/shilapi/xcertplay/media/NavigationPromptFocus;", "onAudioDuck", "ducked", "onMediaAudioFocusChanged", "change", "screenStateLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeScreenTypes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "defaultSurface", "screenStreamActiveChanged", "surfaces", "videoDecoders", "Lcom/shilapi/xcertplay/media/VideoDecoder;", "videoOwnershipLock", "videoClosed", "videoReleasedListeners", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "closingVideoDecoders", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "detachTimeoutNanos", "getDetachTimeoutNanos$shared", "()J", "setDetachTimeoutNanos$shared", "(J)V", "detachGraceNanos", "getDetachGraceNanos$shared", "setDetachGraceNanos$shared", "mediaAudioTypes", "audioRenderers", "Lcom/shilapi/xcertplay/media/AudioRenderer;", "mediaRendererLocks", "Ljava/util/concurrent/locks/ReentrantLock;", "assistantRendererLock", "finishingAssistant", "Ljava/util/concurrent/atomic/AtomicReference;", "musicSurroundLevels", "Lcom/shilapi/xcertplay/media/MusicSurroundLevels;", "musicSurroundSoftLimiter", "musicSurroundCleanBass", "audioClosed", "mediaOutputLatencyMillis", "setMusicSurroundEnabled", "enabled", "setMusicSurroundLevels", "levels", "setMusicSurroundSoftLimiter", "setMusicSurroundCleanBass", "setNavigationAttenuationDb", "db", "microphoneUplinks", "Lcom/shilapi/xcertplay/media/MicrophoneUplink;", "audioModeLock", "communicationModeStream", "callSpeaker", "Lcom/shilapi/xcertplay/media/CallSpeaker;", "earpieceFallbackTried", "pendingVideoCodec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "videoRecoveryHandlers", "videoDiagnosticHandlers", "recoveryPending", "mapThread", "Landroid/os/HandlerThread;", "mapShutdown", "Ljava/util/concurrent/CountDownLatch;", "sharedMap", "Lcom/shilapi/xcertplay/media/SharedMapOutput;", "mapInput", "sharedDisabled", "mapRouting", "mapEpoch", "mapFirstPacket", "visibleTarget", "type", "routeMap", "fallBackMap", "epoch", "reason", "observeMap", "mirrorLock", "mirrorSurfaces", "Ljava/util/HashMap;", "Lkotlin/Pair;", "Lkotlin/collections/HashMap;", "mirrorDecoders", "hasMirrorSurfaces", "lastVideoConfig", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recoveryExecutor", "Ljava/util/concurrent/ExecutorService;", "setVideoRecoveryHandler", "handler", "setVideoDiagnosticHandler", "requestVideoRecovery", "setSurface", "clearSurface", "releaseIfDetached", "beginSurfaceDetach", "Lcom/shilapi/xcertplay/media/AndroidMediaSink$SurfaceDetach;", "parkMain", "settleDetach", "decoder", "request", "Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;", "deadline", "retire", "awaitVideoReleased", "timeoutMillis", "whenVideoReleased", "onReleased", "onVideoDecoderExit", "releasedListeners", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "videoPacingEnabled", "getVideoPacingEnabled", "()Z", "value", "mainVideoReceived", "getMainVideoReceived", "liveVideoCounters", "Lcom/shilapi/xcertplay/media/LiveVideoCounters;", "refreshPicture", "setMirrorSurface", "key", "setScreenStreamActiveChangedListener", "listener", "onVideoCodec", "codec", "onVideoConfig", "codecData", "onVideoFrame", "naluBytes", "senderNanos", "arrivalNanos", "onScreenStreamActive", "onPriorityVoiceStreamSetup", "audioType", "onAudioStarted", "id", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "firstSample", "onBufferedAudioPlayback", "playing", "onBufferedAudioRateChanged", "rate", "onBufferedAudioTransition", "onAudioRtp", "rtp", "sample", "onAudioStopped", "onAssistantAudioFinished", "onRegularMediaPcm", "updateMediaAudio", "onMicrophoneStarted", "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "onMicrophoneStopped", "enterCommunicationMode", "moveCallToLoudspeaker", "restoreAudioMode", "verifyAudioModeRestored", "stream", "scheduleAudioModeRestoreVerification", "close", "videoDecoder", "newVideoDecoder", "statsLabel", "startImmediately", "audioRenderer", "SurfaceDetach", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidMediaSink implements com.shilapi.xcertplay.airplay.MediaSink {
    private static final com.shilapi.xcertplay.media.AndroidMediaSink.Companion Companion = new com.shilapi.xcertplay.media.AndroidMediaSink.Companion(null);

    @java.lang.Deprecated
    public static final int MAP_STREAM = 111;

    @java.lang.Deprecated
    public static final long PRIORITY_VOICE_SETUP_GRACE_NS = 600000000;

    @java.lang.Deprecated
    public static final java.lang.String TELEPHONY_AUDIO_TYPE = "telephony";
    private final java.util.Set<java.lang.Integer> activeScreenTypes;
    private final boolean advancedAudioChannelMapping;
    private final android.content.Context appContext;
    private final java.util.concurrent.locks.ReentrantLock assistantRendererLock;
    private volatile boolean audioClosed;
    private final boolean audioFocusAutoYield;
    private final com.shilapi.xcertplay.media.AudioFocusCoordinator audioFocusCoordinator;
    private final boolean audioFocusEnabled;
    private final android.media.AudioManager audioManager;
    private final java.lang.Object audioModeLock;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.AudioRenderer> audioRenderers;
    private final boolean callEchoCancellation;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.EchoReference> callEchoReferences;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.FarEndPlayoutWindow> callFarEndWindows;
    private com.shilapi.xcertplay.media.CallSpeaker callSpeaker;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> callSpeakerphone;
    private final boolean callVoiceFilter;
    private final com.shilapi.xcertplay.media.CarMicrophoneRoute carMicrophoneRoute;
    private final java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> closingVideoDecoders;
    private com.shilapi.xcertplay.airplay.AudioStreamId communicationModeStream;
    private android.view.Surface defaultSurface;
    private long detachGraceNanos;
    private long detachTimeoutNanos;
    private final com.shilapi.xcertplay.media.MusicOutputSelection dolbyOutput;
    private boolean earpieceFallbackTried;
    private final java.util.concurrent.atomic.AtomicReference<com.shilapi.xcertplay.media.AudioRenderer> finishingAssistant;
    private volatile boolean hasMirrorSurfaces;
    private final java.util.concurrent.atomic.AtomicLong lastPriorityVoiceSetupNs;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.Pair<com.shilapi.xcertplay.airplay.VideoCodec, byte[]>> lastVideoConfig;
    private final int mainVideoFrameRate;
    private volatile boolean mainVideoReceived;
    private long mapEpoch;
    private long mapFirstPacket;
    private android.view.Surface mapInput;
    private boolean mapRouting;
    private java.util.concurrent.CountDownLatch mapShutdown;
    private android.os.HandlerThread mapThread;
    private final java.util.Set<com.shilapi.xcertplay.airplay.AudioStreamId> mediaAudioTypes;
    private final int mediaBufferMillis;
    private final com.shilapi.xcertplay.media.MediaBusLayouts mediaBusLayouts;
    private final int mediaChannel;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, java.util.concurrent.locks.ReentrantLock> mediaRendererLocks;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.MicrophoneUplink> microphoneUplinks;
    private final java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, com.shilapi.xcertplay.media.VideoDecoder> mirrorDecoders;
    private final java.lang.Object mirrorLock;
    private final java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> mirrorSurfaces;
    private final boolean mtkDecoderTuningEnabled;
    private boolean musicSurroundCleanBass;
    private boolean musicSurroundEnabled;
    private com.shilapi.xcertplay.media.MusicSurroundLevels musicSurroundLevels;
    private boolean musicSurroundSoftLimiter;
    private volatile int navigationAttenuationDb;
    private final int navigationChannel;
    private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.NavigationFocusOwner> navigationFocusOwner;
    private final com.shilapi.xcertplay.media.NavigationPromptFocus navigationPromptFocus;
    private final int navigationStreamType;
    private volatile boolean notifiedPriorityVoiceActive;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onAudioDiagnostic;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onAudioTrackReleasing;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onBufferedMediaPlayback;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> onBufferedMediaRate;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onBufferedMediaTransition;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onMediaAudioChanged;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onMediaPcmStarted;
    private final java.util.concurrent.atomic.AtomicLong pendingMediaSpeechRelease;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.shilapi.xcertplay.airplay.VideoCodec> pendingVideoCodec;
    private final boolean preferSoftwareHevcDecoder;
    private final java.util.concurrent.atomic.AtomicBoolean priorityVoiceClosed;

    /* JADX INFO: renamed from: priorityVoiceHandler$delegate, reason: from kotlin metadata */
    private final kotlin.Lazy priorityVoiceHandler;
    private final java.util.concurrent.atomic.AtomicLong priorityVoiceRevision;
    private final java.util.concurrent.ExecutorService recoveryExecutor;
    private final java.util.concurrent.atomic.AtomicBoolean recoveryPending;
    private final java.lang.Object screenStateLock;
    private volatile kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> screenStreamActiveChanged;
    private boolean sharedDisabled;
    private com.shilapi.xcertplay.media.SharedMapOutput sharedMap;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.view.Surface> surfaces;
    private final com.shilapi.xcertplay.media.MusicOutputSelection upmixOutput;
    private final boolean vendorLowLatencyDecoder;
    private boolean videoClosed;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.shilapi.xcertplay.media.VideoDecoder> videoDecoders;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>> videoDiagnosticHandlers;
    private final int videoHeight;
    private final java.lang.Object videoOwnershipLock;
    private final int videoPacingDelayMillis;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.jvm.functions.Function0<kotlin.Unit>> videoRecoveryHandlers;
    private final java.util.ArrayList<kotlin.jvm.functions.Function0<kotlin.Unit>> videoReleasedListeners;
    private final int videoWidth;

    public AndroidMediaSink() {
        this(null, 0, 0, false, false, false, false, 0, 0, 0, null, 0, null, 0, null, null, false, false, null, 0, 0, false, false, false, false, null, null, false, null, null, null, null, null, null, -1, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidMediaSink(android.view.Surface surface, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, int i3, int i4, int i5, android.content.Context context, int i6, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> function2, int i7, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function3, boolean z5, boolean z6, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, int i8, int i9, boolean z7, boolean z8, boolean z9, boolean z10, kotlin.jvm.functions.Function0<kotlin.Unit> function4, kotlin.jvm.functions.Function0<? extends com.shilapi.xcertplay.media.NavigationFocusOwner> function5, boolean z11, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function6, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function7, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function8, com.shilapi.xcertplay.media.MusicOutputSelection musicOutputSelection, com.shilapi.xcertplay.media.MusicOutputSelection musicOutputSelection2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onAudioDiagnostic");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "onMediaAudioChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "callSpeakerphone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "onMediaPcmStarted");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function6, "onBufferedMediaRate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function7, "onBufferedMediaTransition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function8, "onBufferedMediaPlayback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(musicOutputSelection, "upmixOutput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(musicOutputSelection2, "dolbyOutput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function9, "onAudioTrackReleasing");
        this.videoWidth = i;
        this.videoHeight = i2;
        this.preferSoftwareHevcDecoder = z;
        this.advancedAudioChannelMapping = z2;
        this.audioFocusEnabled = z3;
        this.audioFocusAutoYield = z4;
        this.mediaChannel = i3;
        this.navigationChannel = i4;
        this.navigationStreamType = i6;
        this.mediaBufferMillis = i7;
        this.onAudioDiagnostic = function1;
        this.onMediaAudioChanged = function3;
        this.callEchoCancellation = z5;
        this.callVoiceFilter = z6;
        this.callSpeakerphone = function0;
        this.videoPacingDelayMillis = i8;
        this.mainVideoFrameRate = i9;
        this.vendorLowLatencyDecoder = z7;
        this.mtkDecoderTuningEnabled = z8;
        this.onMediaPcmStarted = function4;
        this.navigationFocusOwner = function5;
        this.onBufferedMediaRate = function6;
        this.onBufferedMediaTransition = function7;
        this.onBufferedMediaPlayback = function8;
        this.upmixOutput = musicOutputSelection;
        this.dolbyOutput = musicOutputSelection2;
        this.onAudioTrackReleasing = function9;
        this.callEchoReferences = new java.util.concurrent.ConcurrentHashMap<>();
        this.callFarEndWindows = new java.util.concurrent.ConcurrentHashMap<>();
        android.content.Context applicationContext = context != null ? context.getApplicationContext() : null;
        this.appContext = applicationContext;
        this.audioManager = applicationContext != null ? (android.media.AudioManager) applicationContext.getSystemService(android.media.AudioManager.class) : null;
        this.carMicrophoneRoute = new com.shilapi.xcertplay.media.CarMicrophoneRoute(applicationContext, function1);
        this.mediaBusLayouts = new com.shilapi.xcertplay.media.MediaBusLayouts();
        this.priorityVoiceRevision = new java.util.concurrent.atomic.AtomicLong();
        this.pendingMediaSpeechRelease = new java.util.concurrent.atomic.AtomicLong();
        this.lastPriorityVoiceSetupNs = new java.util.concurrent.atomic.AtomicLong();
        this.priorityVoiceClosed = new java.util.concurrent.atomic.AtomicBoolean();
        this.priorityVoiceHandler = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda31
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.priorityVoiceHandler_delegate$lambda$8();
            }
        });
        android.content.Context context2 = applicationContext;
        this.audioFocusCoordinator = new com.shilapi.xcertplay.media.AudioFocusCoordinator(context2, z3, z4, function1, z10, new com.shilapi.xcertplay.media.AndroidMediaSink$audioFocusCoordinator$1(this));
        this.navigationPromptFocus = new com.shilapi.xcertplay.media.NavigationPromptFocus(context2, z9, z3, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda32
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.navigationPromptFocus$lambda$18(this.f$0);
            }
        }, function1, 0L, 0L, function5, 96, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        this.screenStateLock = new java.lang.Object();
        this.activeScreenTypes = new java.util.LinkedHashSet();
        this.defaultSurface = surface;
        this.screenStreamActiveChanged = function2;
        this.surfaces = new java.util.concurrent.ConcurrentHashMap<>();
        this.videoDecoders = new java.util.concurrent.ConcurrentHashMap<>();
        this.videoOwnershipLock = new java.lang.Object();
        this.videoReleasedListeners = new java.util.ArrayList<>();
        this.closingVideoDecoders = java.util.concurrent.ConcurrentHashMap.newKeySet();
        this.detachTimeoutNanos = 2000000000L;
        this.detachGraceNanos = 500000000L;
        this.mediaAudioTypes = new java.util.LinkedHashSet();
        this.audioRenderers = new java.util.concurrent.ConcurrentHashMap<>();
        this.mediaRendererLocks = new java.util.concurrent.ConcurrentHashMap<>();
        this.assistantRendererLock = new java.util.concurrent.locks.ReentrantLock(true);
        this.finishingAssistant = new java.util.concurrent.atomic.AtomicReference<>();
        this.musicSurroundEnabled = z11;
        this.musicSurroundLevels = com.shilapi.xcertplay.media.MusicSurroundLevels.Companion.getSTANDARD();
        this.musicSurroundSoftLimiter = true;
        this.navigationAttenuationDb = com.shilapi.xcertplay.media.NavigationAudioGain.INSTANCE.clamp(i5);
        this.microphoneUplinks = new java.util.concurrent.ConcurrentHashMap<>();
        this.audioModeLock = new java.lang.Object();
        this.pendingVideoCodec = new java.util.concurrent.ConcurrentHashMap<>();
        this.videoRecoveryHandlers = new java.util.concurrent.ConcurrentHashMap<>();
        this.videoDiagnosticHandlers = new java.util.concurrent.ConcurrentHashMap<>();
        this.recoveryPending = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.mirrorLock = new java.lang.Object();
        this.mirrorSurfaces = new java.util.HashMap<>();
        this.mirrorDecoders = new java.util.HashMap<>();
        this.lastVideoConfig = new java.util.concurrent.ConcurrentHashMap<>();
        this.recoveryExecutor = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda33
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.media.AndroidMediaSink.recoveryExecutor$lambda$46(runnable);
            }
        });
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onBufferedAudioDrained(boolean z) {
        super.onBufferedAudioDrained(z);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onIapMessage(byte[] bArr) {
        super.onIapMessage(bArr);
    }

    public /* synthetic */ AndroidMediaSink(android.view.Surface surface, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, int i3, int i4, int i5, android.content.Context context, int i6, kotlin.jvm.functions.Function2 function2, int i7, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function3, boolean z5, boolean z6, kotlin.jvm.functions.Function0 function0, int i8, int i9, boolean z7, boolean z8, boolean z9, boolean z10, kotlin.jvm.functions.Function0 function4, kotlin.jvm.functions.Function0 function5, boolean z11, kotlin.jvm.functions.Function1 function6, kotlin.jvm.functions.Function1 function7, kotlin.jvm.functions.Function1 function8, com.shilapi.xcertplay.media.MusicOutputSelection musicOutputSelection, com.shilapi.xcertplay.media.MusicOutputSelection musicOutputSelection2, kotlin.jvm.functions.Function1 function9, int i10, int i11, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker2;
        int i12;
        com.shilapi.xcertplay.media.MusicOutputSelection musicOutputSelection3;
        android.view.Surface surface2 = (i10 & 1) != 0 ? null : surface;
        int i13 = (i10 & 2) != 0 ? 1280 : i;
        int i14 = (i10 & 4) != 0 ? 720 : i2;
        boolean z12 = (i10 & 8) != 0 ? false : z;
        boolean z13 = (i10 & 16) != 0 ? false : z2;
        boolean z14 = (i10 & 32) != 0 ? false : z3;
        boolean z15 = (i10 & 64) != 0 ? true : z4;
        int i15 = (i10 & 128) != 0 ? 0 : i3;
        int i16 = (i10 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? 0 : i4;
        int i17 = (i10 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? 0 : i5;
        android.content.Context context2 = (i10 & 1024) != 0 ? null : context;
        int i18 = (i10 & 2048) != 0 ? 14 : i6;
        kotlin.jvm.functions.Function2 function10 = (i10 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? null : function2;
        int i19 = (i10 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? 300 : i7;
        kotlin.jvm.functions.Function1 function11 = (i10 & 16384) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda36
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$0((java.lang.String) obj);
            }
        } : function1;
        kotlin.jvm.functions.Function1 function12 = (i10 & 32768) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda37
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$1(((java.lang.Boolean) obj).booleanValue());
            }
        } : function3;
        boolean z16 = (i10 & 65536) != 0 ? false : z5;
        boolean z17 = (i10 & 131072) != 0 ? false : z6;
        kotlin.jvm.functions.Function0 function13 = (i10 & 262144) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda38
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$2());
            }
        } : function0;
        int i20 = (i10 & 524288) != 0 ? 0 : i8;
        int i21 = (i10 & 1048576) != 0 ? 0 : i9;
        boolean z18 = (i10 & com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.DEFAULT_MAXIMUM_ARTWORK_BYTES) != 0 ? false : z7;
        boolean z19 = (i10 & 4194304) != 0 ? false : z8;
        boolean z20 = (i10 & 8388608) != 0 ? false : z9;
        boolean z21 = (i10 & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0 ? false : z10;
        kotlin.jvm.functions.Function0 function14 = (i10 & 33554432) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda39
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function4;
        kotlin.jvm.functions.Function0 function15 = (i10 & 67108864) != 0 ? null : function5;
        boolean z22 = (i10 & 134217728) != 0 ? false : z11;
        kotlin.jvm.functions.Function1 function16 = (i10 & 268435456) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda40
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$4(((java.lang.Integer) obj).intValue());
            }
        } : function6;
        kotlin.jvm.functions.Function1 function17 = (i10 & 536870912) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda41
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$5((java.lang.String) obj);
            }
        } : function7;
        kotlin.jvm.functions.Function1 function18 = (i10 & 1073741824) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda42
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$6(((java.lang.Boolean) obj).booleanValue());
            }
        } : function8;
        android.view.Surface surface3 = surface2;
        if ((i10 & Integer.MIN_VALUE) != 0) {
            defaultConstructorMarker2 = null;
            i12 = 0;
            musicOutputSelection3 = new com.shilapi.xcertplay.media.MusicOutputSelection(com.shilapi.xcertplay.media.MusicOutputMode.PLAYBACK_ROUTE, 0, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        } else {
            defaultConstructorMarker2 = null;
            i12 = 0;
            musicOutputSelection3 = musicOutputSelection;
        }
        int i22 = i13;
        this(surface3, i22, i14, z12, z13, z14, z15, i15, i16, i17, context2, i18, function10, i19, function11, function12, z16, z17, function13, i20, i21, z18, z19, z20, z21, function14, function15, z22, function16, function17, function18, musicOutputSelection3, (i11 & 1) != 0 ? new com.shilapi.xcertplay.media.MusicOutputSelection(com.shilapi.xcertplay.media.MusicOutputMode.AUDIO_TRACK, i12, 2, defaultConstructorMarker2) : musicOutputSelection2, (i11 & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda43
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink._init_$lambda$7((java.lang.String) obj);
            }
        } : function9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$1(boolean z) {
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$4(int i) {
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$5(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$6(boolean z) {
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$7(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    private final android.os.Handler fpFetchPrioritySpeechProc() {
        return (android.os.Handler) this.priorityVoiceHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.os.Handler priorityVoiceHandler_delegate$lambda$8() {
        return new android.os.Handler(android.os.Looper.getMainLooper());
    }

    public final void fpAssignTrackDuckPercent(int i) {
        this.audioFocusCoordinator.setMusicDuckPercent(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void priorityVoiceChanged(final boolean active, final boolean mediaSpeechReleased, boolean mediaAvailable) {
        final long jIncrementAndGet = this.priorityVoiceRevision.incrementAndGet();
        long j = 0;
        this.pendingMediaSpeechRelease.set(0L);
        if (active) {
            this.lastPriorityVoiceSetupNs.set(0L);
        }
        if (mediaSpeechReleased && !mediaAvailable) {
            this.pendingMediaSpeechRelease.set(jIncrementAndGet);
            fpFetchPrioritySpeechProc().postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda44
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpFinishMediaSpeechDrop(jIncrementAndGet, false);
                }
            }, 250L);
            return;
        }
        android.os.Handler handlerFpFetchPrioritySpeechProc = fpFetchPrioritySpeechProc();
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.AndroidMediaSink.priorityVoiceChanged$lambda$10(this.f$0, active, mediaSpeechReleased, jIncrementAndGet);
            }
        };
        if (!active && !mediaSpeechReleased) {
            j = 250;
        }
        handlerFpFetchPrioritySpeechProc.postDelayed(runnable, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void priorityVoiceChanged$lambda$10(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, boolean z, boolean z2, long j) {
        if (androidMediaSink.priorityVoiceClosed.get()) {
            return;
        }
        if (z) {
            androidMediaSink.fpSignalPrioritySpeech(true, z2);
        } else {
            if (androidMediaSink.priorityVoiceRevision.get() != j) {
                return;
            }
            if (z2 || !androidMediaSink.fpDeferPrioritySpeechDropIfBusy(j)) {
                androidMediaSink.fpSignalPrioritySpeech(false, z2);
            }
        }
    }

    private final boolean fpDeferPrioritySpeechDropIfBusy(final long j) {
        if (fpHoldsLivePrioritySpeechEndpoint()) {
            return true;
        }
        final long j2 = this.lastPriorityVoiceSetupNs.get();
        if (j2 == 0) {
            return false;
        }
        long jNanoTime = PRIORITY_VOICE_SETUP_GRACE_NS - (java.lang.System.nanoTime() - j2);
        if (jNanoTime <= 0) {
            this.lastPriorityVoiceSetupNs.compareAndSet(j2, 0L);
            return false;
        }
        fpFetchPrioritySpeechProc().postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.AndroidMediaSink.deferPriorityVoiceReleaseIfBusy$lambda$11(this.f$0, j, j2);
            }
        }, kotlin.ranges.RangesKt.coerceAtLeast(jNanoTime / 1000000, 20L));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deferPriorityVoiceReleaseIfBusy$lambda$11(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, long j, long j2) {
        if (androidMediaSink.priorityVoiceClosed.get() || androidMediaSink.priorityVoiceRevision.get() != j || androidMediaSink.fpHoldsLivePrioritySpeechEndpoint()) {
            return;
        }
        androidMediaSink.lastPriorityVoiceSetupNs.compareAndSet(j2, 0L);
        androidMediaSink.fpSignalPrioritySpeech(false, false);
    }

    private final boolean fpHoldsLivePrioritySpeechEndpoint() {
        boolean z;
        boolean z2;
        synchronized (this) {
            java.util.Set<com.shilapi.xcertplay.airplay.AudioStreamId> setKeySet = this.audioRenderers.keySet();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            java.util.Set<com.shilapi.xcertplay.airplay.AudioStreamId> set = setKeySet;
            if (!(set instanceof java.util.Collection) || !set.isEmpty()) {
                java.util.Iterator<T> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = (com.shilapi.xcertplay.airplay.AudioStreamId) it.next();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(audioStreamId.getAudioType(), "speechrecognition") && !kotlin.jvm.internal.Intrinsics.areEqual(audioStreamId.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                        }
                    }
                }
            }
            z = this.finishingAssistant.get() != null;
        }
        java.util.Set<com.shilapi.xcertplay.airplay.AudioStreamId> setKeySet2 = this.microphoneUplinks.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        java.util.Set<com.shilapi.xcertplay.airplay.AudioStreamId> set2 = setKeySet2;
        if ((set2 instanceof java.util.Collection) && set2.isEmpty()) {
            z2 = false;
        } else {
            java.util.Iterator<T> it2 = set2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId2 = (com.shilapi.xcertplay.airplay.AudioStreamId) it2.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(audioStreamId2.getAudioType(), "speechrecognition") || kotlin.jvm.internal.Intrinsics.areEqual(audioStreamId2.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        }
        return z || z2 || this.audioFocusCoordinator.hasPriorityVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpFinishMediaSpeechDrop(long j, boolean z) {
        if (!this.priorityVoiceClosed.get() && this.priorityVoiceRevision.get() == j && this.pendingMediaSpeechRelease.compareAndSet(j, 0L)) {
            fpSignalPrioritySpeech(false, z);
        }
    }

    private final void fpSignalPrioritySpeech(boolean z, boolean z2) {
        kotlin.Unit unit;
        com.shilapi.xcertplay.media.NavigationFocusOwner navigationFocusOwner;
        this.notifiedPriorityVoiceActive = z;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
            this.onAudioDiagnostic.invoke("Audio: priority voice active=" + z + (z2 ? " reason=media-speech-handoff" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO));
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (z) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink2 = this;
                this.navigationPromptFocus.preemptForPriorityVoice();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink3 = this;
            kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.NavigationFocusOwner> function0 = this.navigationFocusOwner;
            if (function0 == null || (navigationFocusOwner = (com.shilapi.xcertplay.media.NavigationFocusOwner) function0.invoke()) == null) {
                unit = null;
            } else {
                navigationFocusOwner.onPriorityVoiceChanged(z);
                unit = kotlin.Unit.INSTANCE;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    private final void fpReconcilePrioritySpeechIfIdle() {
        if (this.priorityVoiceClosed.get() || !this.notifiedPriorityVoiceActive || fpHoldsLivePrioritySpeechEndpoint()) {
            return;
        }
        this.lastPriorityVoiceSetupNs.set(0L);
        priorityVoiceChanged(false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.media.AudioAttributes navigationPromptFocus$lambda$18(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink) {
        return com.shilapi.xcertplay.media.NavigationPromptFocusKt.navigationRouteAttributes(androidMediaSink.navigationChannel);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onAudioDuck(boolean ducked) {
        if (ducked) {
            this.navigationPromptFocus.onDuck();
        } else {
            this.navigationPromptFocus.onUnduck();
        }
    }

    public final void fpOnMediaSoundSelChanged(int i) {
        this.audioFocusCoordinator.onExternalFocusChange(i);
    }

    /* JADX INFO: renamed from: getDetachTimeoutNanos$shared, reason: from getter */
    public final long getDetachTimeoutNanos() {
        return this.detachTimeoutNanos;
    }

    public final void setDetachTimeoutNanos$shared(long j) {
        this.detachTimeoutNanos = j;
    }

    /* JADX INFO: renamed from: getDetachGraceNanos$shared, reason: from getter */
    public final long getDetachGraceNanos() {
        return this.detachGraceNanos;
    }

    public final void setDetachGraceNanos$shared(long j) {
        this.detachGraceNanos = j;
    }

    public final long fpMediaOutLatencyMs() {
        for (java.util.Map.Entry<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.AudioRenderer> entry : this.audioRenderers.entrySet()) {
            com.shilapi.xcertplay.airplay.AudioStreamId key = entry.getKey();
            com.shilapi.xcertplay.media.AudioRenderer value = entry.getValue();
            if (kotlin.jvm.internal.Intrinsics.areEqual(key.getAudioType(), "media")) {
                long jEstimatedOutputLatencyMillis = value.estimatedOutputLatencyMillis();
                if (jEstimatedOutputLatencyMillis > 0) {
                    return jEstimatedOutputLatencyMillis;
                }
            }
        }
        return 0L;
    }

    public final synchronized void fpAssignTrackSpatialEnabled(boolean z) {
        this.musicSurroundEnabled = z;
        java.util.Collection<com.shilapi.xcertplay.media.AudioRenderer> collectionValues = this.audioRenderers.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.media.AudioRenderer) it.next()).configureMusicSurround(z);
        }
    }

    public final synchronized void fpAssignTrackSpatialLevels(com.shilapi.xcertplay.media.MusicSurroundLevels musicSurroundLevels) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(musicSurroundLevels, "levels");
        this.musicSurroundLevels = musicSurroundLevels;
        java.util.Collection<com.shilapi.xcertplay.media.AudioRenderer> collectionValues = this.audioRenderers.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.media.AudioRenderer) it.next()).configureMusicSurroundLevels(musicSurroundLevels);
        }
    }

    public final synchronized void fpAssignTrackSpatialSoftLimiter(boolean z) {
        this.musicSurroundSoftLimiter = z;
        java.util.Collection<com.shilapi.xcertplay.media.AudioRenderer> collectionValues = this.audioRenderers.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.media.AudioRenderer) it.next()).configureMusicSurroundSoftLimiter(z);
        }
    }

    public final synchronized void fpAssignTrackSpatialTidyBass(boolean z) {
        this.musicSurroundCleanBass = z;
        java.util.Collection<com.shilapi.xcertplay.media.AudioRenderer> collectionValues = this.audioRenderers.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.media.AudioRenderer) it.next()).configureMusicSurroundCleanBass(z);
        }
    }

    public final void fpAssignNavAttenuationDb(int i) {
        this.navigationAttenuationDb = com.shilapi.xcertplay.media.NavigationAudioGain.INSTANCE.clamp(i);
        java.util.Collection<com.shilapi.xcertplay.media.AudioRenderer> collectionValues = this.audioRenderers.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.media.AudioRenderer) it.next()).setNavigationAttenuationDb(this.navigationAttenuationDb);
        }
    }

    private final android.view.Surface fpVisibleDest(int i) {
        if (i == 111 && this.mapRouting) {
            return this.mapInput;
        }
        android.view.Surface surface = this.surfaces.get(java.lang.Integer.valueOf(i));
        return surface == null ? this.defaultSurface : surface;
    }

    private final boolean fpCourseAtlas(final int i) {
        final boolean z;
        if (i != 111 || this.videoClosed) {
            return false;
        }
        java.util.List listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(this.surfaces.get(java.lang.Integer.valueOf(i)));
        java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> map = this.mirrorSurfaces;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> entry : map.entrySet()) {
            if (((java.lang.Number) entry.getKey().getFirst()).intValue() == i) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        final java.util.List listDistinct = kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(listListOfNotNull, linkedHashMap.values()));
        if (this.sharedDisabled || !this.lastVideoConfig.containsKey(java.lang.Integer.valueOf(i)) || listDistinct.size() < 2 || android.os.Build.VERSION.SDK_INT < 29 || this.preferSoftwareHevcDecoder || this.appContext == null) {
            z = false;
        } else {
            java.util.List list = listDistinct;
            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                java.util.Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((android.view.Surface) it.next()).isValid()) {
                            z = false;
                        }
                    }
                }
            }
            z = true;
        }
        if (!z && !this.mapRouting) {
            return false;
        }
        android.os.HandlerThread handlerThread = this.mapThread;
        if (handlerThread == null) {
            handlerThread = new android.os.HandlerThread("ZCarPlay-map-egl");
            handlerThread.start();
            this.mapThread = handlerThread;
        }
        final android.os.Handler handler = new android.os.Handler(handlerThread.getLooper());
        final long j = this.mapEpoch + 1;
        this.mapEpoch = j;
        this.mapRouting = true;
        this.mapFirstPacket = 0L;
        this.mapInput = null;
        final com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput = this.sharedMap;
        this.sharedMap = null;
        com.shilapi.xcertplay.media.VideoDecoder videoDecoder = this.videoDecoders.get(java.lang.Integer.valueOf(i));
        if (videoDecoder != null) {
            fpOpRetire(i, videoDecoder);
        }
        java.util.Set<kotlin.Pair<java.lang.Integer, java.lang.String>> setKeySet = this.mirrorDecoders.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : setKeySet) {
            if (((java.lang.Number) ((kotlin.Pair) obj).getFirst()).intValue() == i) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.shilapi.xcertplay.media.VideoDecoder videoDecoderRemove = this.mirrorDecoders.remove((kotlin.Pair) it2.next());
            if (videoDecoderRemove != null) {
                this.closingVideoDecoders.add(videoDecoderRemove);
                videoDecoderRemove.close();
            }
        }
        java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
        final java.util.List list2 = kotlin.collections.CollectionsKt.toList(keySetView);
        handler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.AndroidMediaSink.routeMap$lambda$44(list2, this, z, handler, sharedMapOutput, j, listDistinct, i);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void routeMap$lambda$44(java.util.List list, final com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, boolean z, android.os.Handler handler, com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput, final long j, java.util.List list2, int i) {
        java.lang.Object obj;
        boolean z2;
        java.lang.Object obj2;
        kotlin.Unit unit;
        kotlin.Unit unit2;
        long jNanoTime = java.lang.System.nanoTime() + 750000000;
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.media.VideoDecoder) it.next()).awaitExitUntil(jNanoTime);
        }
        com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput2 = null;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            if (sharedMapOutput != null) {
                sharedMapOutput.close();
                unit2 = kotlin.Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            obj = kotlin.Result.constructor-impl(unit2);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Map output release failed", th2);
        }
        synchronized (androidMediaSink.videoOwnershipLock) {
            z2 = androidMediaSink.videoClosed || j != androidMediaSink.mapEpoch;
        }
        if (z2) {
            return;
        }
        com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput3 = z ? new com.shilapi.xcertplay.media.SharedMapOutput(handler, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj3) {
                return com.shilapi.xcertplay.media.AndroidMediaSink.routeMap$lambda$44$lambda$36(this.f$0, j, (java.lang.Throwable) obj3);
            }
        }) : null;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(sharedMapOutput3 != null ? sharedMapOutput3.open(list2) : null);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        java.lang.Throwable th4 = kotlin.Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            try {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                if (sharedMapOutput3 != null) {
                    sharedMapOutput3.close();
                    unit = kotlin.Unit.INSTANCE;
                } else {
                    unit = null;
                }
                kotlin.Result.constructor-impl(unit);
            } catch (java.lang.Throwable th5) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
            }
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Unable to share map output", th4);
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        android.view.Surface surface = (android.view.Surface) obj2;
        synchronized (androidMediaSink.videoOwnershipLock) {
            if (!androidMediaSink.videoClosed && j == androidMediaSink.mapEpoch) {
                if (z && surface == null) {
                    androidMediaSink.sharedDisabled = true;
                }
                androidMediaSink.mapRouting = surface != null;
                if (sharedMapOutput3 != null) {
                    boolean z3 = surface != null;
                    java.lang.Boolean.valueOf(z3).getClass();
                    if (z3) {
                        sharedMapOutput2 = sharedMapOutput3;
                    }
                }
                androidMediaSink.sharedMap = sharedMapOutput2;
                androidMediaSink.mapInput = surface;
                kotlin.Pair<com.shilapi.xcertplay.airplay.VideoCodec, byte[]> pair = androidMediaSink.lastVideoConfig.get(java.lang.Integer.valueOf(i));
                if (pair != null) {
                    com.shilapi.xcertplay.airplay.VideoCodec videoCodec = (com.shilapi.xcertplay.airplay.VideoCodec) pair.component1();
                    byte[] bArr = (byte[]) pair.component2();
                    androidMediaSink.fpVisualUnpacker(i);
                    java.util.Iterator<T> it2 = androidMediaSink.fpFlipDecoders(i).iterator();
                    while (it2.hasNext()) {
                        ((com.shilapi.xcertplay.media.VideoDecoder) it2.next()).configure(videoCodec, bArr);
                    }
                    androidMediaSink.fpReqVisualRescue(i);
                }
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = androidMediaSink.videoDiagnosticHandlers.get(java.lang.Integer.valueOf(i));
                if (function1 != null) {
                    function1.invoke("map outputs=" + list2.size() + " shared=" + androidMediaSink.mapRouting);
                }
            } else if (surface != null && sharedMapOutput3 != null) {
                sharedMapOutput3.close();
            }
            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit routeMap$lambda$44$lambda$36(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, long j, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        synchronized (androidMediaSink.videoOwnershipLock) {
            androidMediaSink.fpFallBackAtlas(j, th.getMessage());
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void fpFallBackAtlas(long j, java.lang.String str) {
        if (!this.videoClosed && j == this.mapEpoch && this.mapRouting) {
            this.sharedDisabled = true;
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Map sharing disabled for this session: " + str);
            fpCourseAtlas(111);
        }
    }

    private final void fpTrackAtlas(int i) {
        if (i == 111 && this.mapRouting && this.mapInput != null) {
            long jNanoTime = java.lang.System.nanoTime();
            com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput = this.sharedMap;
            if (sharedMapOutput != null) {
                long lastDrawNs = sharedMapOutput.getLastDrawNs();
                if (lastDrawNs != 0 && lastDrawNs >= this.mapFirstPacket) {
                    this.mapFirstPacket = 0L;
                }
                if (this.mapFirstPacket == 0) {
                    this.mapFirstPacket = jNanoTime;
                }
                if (jNanoTime - this.mapFirstPacket > 2000000000) {
                    fpFallBackAtlas(this.mapEpoch, "no rendered map frame");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread recoveryExecutor$lambda$46(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "carplay-video-recovery");
        thread.setDaemon(true);
        return thread;
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void setVideoRecoveryHandler(int type, kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        this.videoRecoveryHandlers.put(java.lang.Integer.valueOf(type), handler);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void setVideoDiagnosticHandler(int type, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> handler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        this.videoDiagnosticHandlers.put(java.lang.Integer.valueOf(type), handler);
    }

    private final void fpReqVisualRescue(final int i) {
        if (this.recoveryPending.compareAndSet(false, true)) {
            try {
                this.recoveryExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.media.AndroidMediaSink.requestVideoRecovery$lambda$47(this.f$0, i);
                    }
                });
            } catch (java.util.concurrent.RejectedExecutionException unused) {
                this.recoveryPending.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestVideoRecovery$lambda$47(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, int i) {
        try {
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = androidMediaSink.videoRecoveryHandlers.get(java.lang.Integer.valueOf(i));
            if (function0 != null) {
                function0.invoke();
            }
        } catch (java.lang.Exception e) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Video keyframe request failed", e);
        } finally {
            androidMediaSink.recoveryPending.set(false);
        }
    }

    public final void setSurface(int type, android.view.Surface surface) {
        com.shilapi.xcertplay.media.VideoDecoder videoDecoder;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return;
            }
            if (this.surfaces.put(java.lang.Integer.valueOf(type), surface) == surface) {
                return;
            }
            if (!fpCourseAtlas(type) && (videoDecoder = this.videoDecoders.get(java.lang.Integer.valueOf(type))) != null) {
                videoDecoder.setSurface(surface);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void fpPurgeSurface(int i, android.view.Surface surface) {
        com.shilapi.xcertplay.media.VideoDecoder videoDecoder;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.videoOwnershipLock) {
            if (this.surfaces.remove(java.lang.Integer.valueOf(i), surface) && !fpCourseAtlas(i) && (videoDecoder = this.videoDecoders.get(java.lang.Integer.valueOf(i))) != null) {
                videoDecoder.setSurface((android.view.Surface) null);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final boolean fpDropIfDetached(int i) {
        synchronized (this.videoOwnershipLock) {
            if (!this.videoClosed && !this.surfaces.containsKey(java.lang.Integer.valueOf(i)) && (i != 111 || !this.mapRouting)) {
                com.shilapi.xcertplay.media.VideoDecoder videoDecoder = this.videoDecoders.get(java.lang.Integer.valueOf(i));
                if (videoDecoder == null) {
                    return false;
                }
                videoDecoder.setSurface((android.view.Surface) null);
                return true;
            }
            return false;
        }
    }

    public final com.shilapi.xcertplay.media.AndroidMediaSink.SurfaceDetach fpBeginSurfaceUnmount(final android.view.Surface surface, boolean z) {
        boolean z2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(surface, "surface");
        final long jNanoTime = java.lang.System.nanoTime() + this.detachTimeoutNanos;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        synchronized (this.videoOwnershipLock) {
            if (this.surfaces.get(111) != surface) {
                java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> map = this.mirrorSurfaces;
                if (!map.isEmpty()) {
                    java.util.Iterator<java.util.Map.Entry<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface>> it = map.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            java.util.Map.Entry<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> next = it.next();
                            if (((java.lang.Number) next.getKey().getFirst()).intValue() == 111 && next.getValue() == surface) {
                                z2 = true;
                            }
                        }
                    }
                }
                z2 = false;
            } else {
                z2 = true;
            }
            java.util.Set<java.util.Map.Entry<java.lang.Integer, android.view.Surface>> setEntrySet = this.surfaces.entrySet();
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda17
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.AndroidMediaSink.beginSurfaceDetach$lambda$64$lambda$52(surface, (java.util.Map.Entry) obj));
                }
            };
            setEntrySet.removeIf(new java.util.function.Predicate() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda18
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.beginSurfaceDetach$lambda$64$lambda$53(function1, obj);
                }
            });
            java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> map2 = this.mirrorSurfaces;
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            for (java.util.Map.Entry<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> entry : map2.entrySet()) {
                if (entry.getValue() == surface) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (kotlin.Pair pair : linkedHashMap.keySet()) {
                this.mirrorSurfaces.remove(pair);
                com.shilapi.xcertplay.media.VideoDecoder videoDecoderRemove = this.mirrorDecoders.remove(pair);
                if (videoDecoderRemove != null) {
                    java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
                    keySetView.add(videoDecoderRemove);
                    videoDecoderRemove.close();
                }
            }
            this.hasMirrorSurfaces = !this.mirrorSurfaces.isEmpty();
            if (z2 && fpCourseAtlas(111)) {
                final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                android.os.HandlerThread handlerThread = this.mapThread;
                if (handlerThread != null) {
                    new android.os.Handler(handlerThread.getLooper()).post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda19
                        @Override // java.lang.Runnable
                        public final void run() {
                            countDownLatch.countDown();
                        }
                    });
                    arrayList2.add(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda20
                        public final java.lang.Object invoke() {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.AndroidMediaSink.beginSurfaceDetach$lambda$64$lambda$58(countDownLatch, jNanoTime, this));
                        }
                    });
                } else {
                    throw new java.lang.IllegalStateException("Required value was null.".toString());
                }
            }
            if (this.defaultSurface == surface) {
                this.defaultSurface = null;
            }
            java.util.Set<java.util.Map.Entry<java.lang.Integer, com.shilapi.xcertplay.media.VideoDecoder>> setEntrySet2 = this.videoDecoders.entrySet();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            for (java.lang.Object obj : kotlin.collections.CollectionsKt.toList(setEntrySet2)) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                java.util.Map.Entry entry2 = (java.util.Map.Entry) obj;
                java.lang.Object key = entry2.getKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                final java.lang.Integer num = (java.lang.Integer) key;
                java.lang.Object value = entry2.getValue();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                final com.shilapi.xcertplay.media.VideoDecoder videoDecoder = (com.shilapi.xcertplay.media.VideoDecoder) value;
                final com.shilapi.xcertplay.media.SurfaceDetachRequest surfaceDetachRequestRequestDetach = videoDecoder.requestDetach(surface, z && num != null && num.intValue() == 110);
                arrayList.add(surfaceDetachRequestRequestDetach);
                arrayList2.add(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda21
                    public final java.lang.Object invoke() {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.AndroidMediaSink.beginSurfaceDetach$lambda$64$lambda$59(this.f$0, num, videoDecoder, surfaceDetachRequestRequestDetach, jNanoTime));
                    }
                });
            }
            java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView2 = this.closingVideoDecoders;
            final kotlin.jvm.functions.Function1 function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda22
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.media.VideoDecoder) obj2).getExited());
                }
            };
            keySetView2.removeIf(new java.util.function.Predicate() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda23
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.beginSurfaceDetach$lambda$64$lambda$61(function2, obj2);
                }
            });
            java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView3 = this.closingVideoDecoders;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView3, "closingVideoDecoders");
            for (final com.shilapi.xcertplay.media.VideoDecoder videoDecoder2 : kotlin.collections.CollectionsKt.toList(keySetView3)) {
                arrayList2.add(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda24
                    public final java.lang.Object invoke() {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.AndroidMediaSink.beginSurfaceDetach$lambda$64$lambda$63$lambda$62(videoDecoder2, jNanoTime, this));
                    }
                });
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return new com.shilapi.xcertplay.media.AndroidMediaSink.SurfaceDetach(arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beginSurfaceDetach$lambda$64$lambda$52(android.view.Surface surface, java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return entry.getValue() == surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beginSurfaceDetach$lambda$64$lambda$53(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return ((java.lang.Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beginSurfaceDetach$lambda$64$lambda$58(java.util.concurrent.CountDownLatch countDownLatch, long j, com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink) {
        return countDownLatch.await((j + androidMediaSink.detachGraceNanos) - java.lang.System.nanoTime(), java.util.concurrent.TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beginSurfaceDetach$lambda$64$lambda$59(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.Integer num, com.shilapi.xcertplay.media.VideoDecoder videoDecoder, com.shilapi.xcertplay.media.SurfaceDetachRequest surfaceDetachRequest, long j) {
        return androidMediaSink.fpSettleUnmount(num.intValue(), videoDecoder, surfaceDetachRequest, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beginSurfaceDetach$lambda$64$lambda$61(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return ((java.lang.Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beginSurfaceDetach$lambda$64$lambda$63$lambda$62(com.shilapi.xcertplay.media.VideoDecoder videoDecoder, long j, com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink) {
        return videoDecoder.awaitExitUntil(j + androidMediaSink.detachGraceNanos);
    }

    /* JADX INFO: compiled from: AndroidMediaSink.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\f\u001a\u00020\u0007R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/media/AndroidMediaSink$SurfaceDetach;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requests", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;", "steps", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getRequests$shared", "()Ljava/util/List;", "await", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SurfaceDetach {
        private final java.util.List<com.shilapi.xcertplay.media.SurfaceDetachRequest> requests;
        private final java.util.List<kotlin.jvm.functions.Function0<java.lang.Boolean>> steps;

        public SurfaceDetach(java.util.List<com.shilapi.xcertplay.media.SurfaceDetachRequest> list, java.util.List<? extends kotlin.jvm.functions.Function0<java.lang.Boolean>> list2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "requests");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list2, "steps");
            this.requests = list;
            this.steps = list2;
        }

        public final java.util.List<com.shilapi.xcertplay.media.SurfaceDetachRequest> getRequests$shared() {
            return this.requests;
        }

        public final boolean await() {
            java.util.List<kotlin.jvm.functions.Function0<java.lang.Boolean>> list = this.steps;
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                java.lang.Boolean bool = (java.lang.Boolean) ((kotlin.jvm.functions.Function0) it.next()).invoke();
                bool.booleanValue();
                arrayList.add(bool);
            }
            java.util.ArrayList arrayList2 = arrayList;
            if ((arrayList2 instanceof java.util.Collection) && arrayList2.isEmpty()) {
                return true;
            }
            java.util.Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!((java.lang.Boolean) it2.next()).booleanValue()) {
                    return false;
                }
            }
            return true;
        }
    }

    private final boolean fpSettleUnmount(int i, com.shilapi.xcertplay.media.VideoDecoder videoDecoder, com.shilapi.xcertplay.media.SurfaceDetachRequest surfaceDetachRequest, long j) {
        if (videoDecoder.awaitDetach(surfaceDetachRequest, j)) {
            return true;
        }
        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Video detach not confirmed in time type=" + i + "; closing that decoder");
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.videoDiagnosticHandlers.get(java.lang.Integer.valueOf(i));
        if (function1 != null) {
            function1.invoke("surface detach not confirmed; decoder closed");
        }
        fpOpRetire(i, videoDecoder);
        return videoDecoder.awaitExitUntil(j + this.detachGraceNanos);
    }

    private final void fpOpRetire(int i, com.shilapi.xcertplay.media.VideoDecoder videoDecoder) {
        synchronized (this.videoOwnershipLock) {
            if (this.videoDecoders.get(java.lang.Integer.valueOf(i)) == videoDecoder || this.closingVideoDecoders.contains(videoDecoder)) {
                java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
                keySetView.add(videoDecoder);
                this.videoDecoders.remove(java.lang.Integer.valueOf(i), videoDecoder);
                videoDecoder.close();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    public final boolean fpAwaitVisualReleased(long j) {
        kotlin.Pair pair;
        long jNanoTime = java.lang.System.nanoTime() + (j * 1000000);
        synchronized (this.videoOwnershipLock) {
            java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
            pair = kotlin.TuplesKt.to(kotlin.collections.CollectionsKt.toList(keySetView), this.mapShutdown);
        }
        java.util.List list = (java.util.List) pair.component1();
        java.util.concurrent.CountDownLatch countDownLatch = (java.util.concurrent.CountDownLatch) pair.component2();
        java.util.List list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
        java.util.Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(java.lang.Boolean.valueOf(((com.shilapi.xcertplay.media.VideoDecoder) it.next()).awaitExitUntil(jNanoTime)));
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (!(arrayList2 instanceof java.util.Collection) || !arrayList2.isEmpty()) {
            java.util.Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!((java.lang.Boolean) it2.next()).booleanValue()) {
                    return false;
                }
            }
        }
        return countDownLatch == null || countDownLatch.await(jNanoTime - java.lang.System.nanoTime(), java.util.concurrent.TimeUnit.NANOSECONDS);
    }

    public final void fpWhenVisualReleased(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onReleased");
        synchronized (this.videoOwnershipLock) {
            if (!this.videoClosed) {
                throw new java.lang.IllegalStateException("close before observing video release".toString());
            }
            if (this.videoDecoders.isEmpty() && this.closingVideoDecoders.isEmpty() && this.mapShutdown == null) {
                z = true;
            } else {
                this.videoReleasedListeners.add(function0);
                z = false;
            }
        }
        if (z) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(function0.invoke());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVideoDecoderExit(final com.shilapi.xcertplay.media.VideoDecoder decoder) {
        java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> listFpOpReleasedListeners;
        synchronized (this.videoOwnershipLock) {
            java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
            keySetView.remove(decoder);
            java.util.Set<java.util.Map.Entry<java.lang.Integer, com.shilapi.xcertplay.media.VideoDecoder>> setEntrySet = this.videoDecoders.entrySet();
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda48
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.AndroidMediaSink.onVideoDecoderExit$lambda$73$lambda$71(decoder, (java.util.Map.Entry) obj));
                }
            };
            setEntrySet.removeIf(new java.util.function.Predicate() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda49
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.onVideoDecoderExit$lambda$73$lambda$72(function1, obj);
                }
            });
            listFpOpReleasedListeners = fpOpReleasedListeners();
        }
        java.util.Iterator<T> it = listFpOpReleasedListeners.iterator();
        while (it.hasNext()) {
            kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) it.next();
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(function0.invoke());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onVideoDecoderExit$lambda$73$lambda$71(com.shilapi.xcertplay.media.VideoDecoder videoDecoder, java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return entry.getValue() == videoDecoder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onVideoDecoderExit$lambda$73$lambda$72(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return ((java.lang.Boolean) function1.invoke(obj)).booleanValue();
    }

    private final java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> fpOpReleasedListeners() {
        if (this.videoClosed && this.videoDecoders.isEmpty()) {
            java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
            if (keySetView.isEmpty() && this.mapShutdown == null) {
                java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> list = kotlin.collections.CollectionsKt.toList(this.videoReleasedListeners);
                this.videoReleasedListeners.clear();
                return list;
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public final boolean fpFetchVisualPacingEnabled() {
        return this.videoPacingDelayMillis > 0;
    }

    /* JADX INFO: renamed from: fpFetchMainVisualReceived, reason: from getter */
    public final boolean getMainVideoReceived() {
        return this.mainVideoReceived;
    }

    public final com.shilapi.xcertplay.media.LiveVideoCounters fpLiveVisualCounters() {
        com.shilapi.xcertplay.media.VideoDecoder videoDecoder = this.videoDecoders.get(110);
        if (videoDecoder != null) {
            return videoDecoder.liveCounters();
        }
        return null;
    }

    public final void fpSyncImg(int i) {
        com.shilapi.xcertplay.media.VideoDecoder videoDecoder = this.videoDecoders.get(java.lang.Integer.valueOf(i));
        if (videoDecoder != null) {
            videoDecoder.refreshPicture();
        }
    }

    public final void fpAssignFlipSurface(int i, java.lang.String str, android.view.Surface surface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "key");
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return;
            }
            kotlin.Pair<java.lang.Integer, java.lang.String> pair = kotlin.TuplesKt.to(java.lang.Integer.valueOf(i), str);
            synchronized (this.mirrorLock) {
                if (this.mirrorSurfaces.get(pair) == surface) {
                    return;
                }
                com.shilapi.xcertplay.media.VideoDecoder videoDecoderRemove = this.mirrorDecoders.remove(pair);
                if (videoDecoderRemove != null) {
                    java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
                    keySetView.add(videoDecoderRemove);
                    videoDecoderRemove.close();
                }
                if (surface == null) {
                    this.mirrorSurfaces.remove(pair);
                    this.hasMirrorSurfaces = !this.mirrorSurfaces.isEmpty();
                    fpCourseAtlas(i);
                    return;
                }
                this.mirrorSurfaces.put(pair, surface);
                this.hasMirrorSurfaces = true;
                if (fpCourseAtlas(i)) {
                    return;
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.Pair<com.shilapi.xcertplay.airplay.VideoCodec, byte[]> pair2 = this.lastVideoConfig.get(java.lang.Integer.valueOf(i));
                if (pair2 != null) {
                    com.shilapi.xcertplay.airplay.VideoCodec videoCodec = (com.shilapi.xcertplay.airplay.VideoCodec) pair2.component1();
                    byte[] bArr = (byte[]) pair2.component2();
                    java.util.Iterator<T> it = fpFlipDecoders(i).iterator();
                    while (it.hasNext()) {
                        ((com.shilapi.xcertplay.media.VideoDecoder) it.next()).configure(videoCodec, bArr);
                    }
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                }
            }
        }
    }

    private final java.util.List<com.shilapi.xcertplay.media.VideoDecoder> fpFlipDecoders(int i) {
        int i2;
        if (!this.hasMirrorSurfaces || (i == 111 && this.mapRouting)) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return kotlin.collections.CollectionsKt.emptyList();
            }
            synchronized (this.mirrorLock) {
                if (this.mirrorSurfaces.isEmpty()) {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
                java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> map = this.mirrorSurfaces;
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                for (java.util.Map.Entry<kotlin.Pair<java.lang.Integer, java.lang.String>, android.view.Surface> entry : map.entrySet()) {
                    if (((java.lang.Number) entry.getKey().getFirst()).intValue() == i) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                java.util.LinkedHashMap linkedHashMap2 = linkedHashMap;
                java.util.ArrayList arrayList = new java.util.ArrayList(linkedHashMap2.size());
                for (java.util.Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    kotlin.Pair<java.lang.Integer, java.lang.String> pair = (kotlin.Pair) entry2.getKey();
                    android.view.Surface surface = (android.view.Surface) entry2.getValue();
                    java.util.HashMap<kotlin.Pair<java.lang.Integer, java.lang.String>, com.shilapi.xcertplay.media.VideoDecoder> map2 = this.mirrorDecoders;
                    com.shilapi.xcertplay.media.VideoDecoder videoDecoder = map2.get(pair);
                    if (videoDecoder == null) {
                        i2 = i;
                        com.shilapi.xcertplay.media.VideoDecoder videoDecoderNewVideoDecoder$default = newVideoDecoder$default(this, i2, surface, " stream=" + i + " mirror=" + pair.getSecond(), false, 8, null);
                        map2.put(pair, videoDecoderNewVideoDecoder$default);
                        videoDecoder = videoDecoderNewVideoDecoder$default;
                    } else {
                        i2 = i;
                    }
                    arrayList.add(videoDecoder);
                    i = i2;
                }
                return arrayList;
            }
        }
    }

    public final void fpAssignSurfaceStreamLiveChangedSink(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> function2) {
        synchronized (this.screenStateLock) {
            this.screenStreamActiveChanged = function2;
            java.util.Iterator<T> it = this.activeScreenTypes.iterator();
            while (it.hasNext()) {
                int iIntValue = ((java.lang.Number) it.next()).intValue();
                if (function2 != null) {
                    function2.invoke(java.lang.Integer.valueOf(iIntValue), true);
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoCodec(int type, com.shilapi.xcertplay.airplay.VideoCodec codec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        synchronized (this.videoOwnershipLock) {
            if (!this.videoClosed) {
                this.pendingVideoCodec.put(java.lang.Integer.valueOf(type), codec);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoConfig(int type, byte[] codecData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return;
            }
            com.shilapi.xcertplay.airplay.VideoCodec videoCodec = this.pendingVideoCodec.get(java.lang.Integer.valueOf(type));
            if (videoCodec == null) {
                videoCodec = com.shilapi.xcertplay.airplay.VideoCodec.H264;
            }
            boolean z = this.lastVideoConfig.put(java.lang.Integer.valueOf(type), kotlin.TuplesKt.to(videoCodec, codecData)) == null;
            if (type == 111 && ((z && fpCourseAtlas(type)) || (this.mapRouting && this.mapInput == null))) {
                return;
            }
            fpVisualUnpacker(type).configure(videoCodec, codecData);
            if (this.hasMirrorSurfaces) {
                java.util.Iterator<T> it = fpFlipDecoders(type).iterator();
                while (it.hasNext()) {
                    ((com.shilapi.xcertplay.media.VideoDecoder) it.next()).configure(videoCodec, codecData);
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoFrame(int type, byte[] naluBytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        if (type == 110) {
            this.mainVideoReceived = true;
        }
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return;
            }
            fpTrackAtlas(type);
            if (type == 111 && this.mapRouting && this.mapInput == null) {
                return;
            }
            com.shilapi.xcertplay.media.VideoDecoder.submit$default(fpVisualUnpacker(type), naluBytes, 0L, 0L, 6, (java.lang.Object) null);
            if (this.hasMirrorSurfaces) {
                java.util.Iterator<T> it = fpFlipDecoders(type).iterator();
                while (it.hasNext()) {
                    com.shilapi.xcertplay.media.VideoDecoder.submit$default((com.shilapi.xcertplay.media.VideoDecoder) it.next(), naluBytes, 0L, 0L, 6, (java.lang.Object) null);
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onVideoFrame(int type, byte[] naluBytes, long senderNanos, long arrivalNanos) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        if (type == 110) {
            this.mainVideoReceived = true;
        }
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return;
            }
            fpTrackAtlas(type);
            if (type == 111 && this.mapRouting && this.mapInput == null) {
                return;
            }
            fpVisualUnpacker(type).submit(naluBytes, senderNanos, arrivalNanos);
            if (this.hasMirrorSurfaces) {
                java.util.Iterator<T> it = fpFlipDecoders(type).iterator();
                while (it.hasNext()) {
                    com.shilapi.xcertplay.media.VideoDecoder.submit$default((com.shilapi.xcertplay.media.VideoDecoder) it.next(), naluBytes, 0L, 0L, 6, (java.lang.Object) null);
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onScreenStreamActive(int type, boolean active) {
        synchronized (this.videoOwnershipLock) {
            if (this.videoClosed) {
                return;
            }
            if (!active) {
                this.videoRecoveryHandlers.remove(java.lang.Integer.valueOf(type));
                this.videoDiagnosticHandlers.remove(java.lang.Integer.valueOf(type));
                com.shilapi.xcertplay.media.VideoDecoder videoDecoder = this.videoDecoders.get(java.lang.Integer.valueOf(type));
                if (videoDecoder != null) {
                    fpOpRetire(type, videoDecoder);
                }
                synchronized (this.mirrorLock) {
                    java.util.Set<kotlin.Pair<java.lang.Integer, java.lang.String>> setKeySet = this.mirrorDecoders.keySet();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    java.util.ArrayList arrayList = new java.util.ArrayList();
                    for (java.lang.Object obj : setKeySet) {
                        if (((java.lang.Number) ((kotlin.Pair) obj).getFirst()).intValue() == type) {
                            arrayList.add(obj);
                        }
                    }
                    java.util.Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        com.shilapi.xcertplay.media.VideoDecoder videoDecoderRemove = this.mirrorDecoders.remove((kotlin.Pair) it.next());
                        if (videoDecoderRemove != null) {
                            java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
                            keySetView.add(videoDecoderRemove);
                            videoDecoderRemove.close();
                        }
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                this.lastVideoConfig.remove(java.lang.Integer.valueOf(type));
                this.pendingVideoCodec.remove(java.lang.Integer.valueOf(type));
                if (type == 111 && this.mapRouting) {
                    fpCourseAtlas(type);
                }
            }
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            synchronized (this.screenStateLock) {
                try {
                    if (active) {
                        this.activeScreenTypes.add(java.lang.Integer.valueOf(type));
                    } else {
                        this.activeScreenTypes.remove(java.lang.Integer.valueOf(type));
                    }
                    kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> function2 = this.screenStreamActiveChanged;
                    if (function2 != null) {
                        function2.invoke(java.lang.Integer.valueOf(type), java.lang.Boolean.valueOf(active));
                        kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onPriorityVoiceStreamSetup(final java.lang.String audioType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
        this.lastPriorityVoiceSetupNs.set(java.lang.System.nanoTime());
        this.priorityVoiceRevision.incrementAndGet();
        this.pendingMediaSpeechRelease.set(0L);
        fpFetchPrioritySpeechProc().post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda46
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.AndroidMediaSink.onPriorityVoiceStreamSetup$lambda$102(this.f$0, audioType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPriorityVoiceStreamSetup$lambda$102(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.String str) {
        com.shilapi.xcertplay.media.NavigationFocusOwner navigationFocusOwner;
        if (androidMediaSink.priorityVoiceClosed.get()) {
            return;
        }
        androidMediaSink.onAudioDiagnostic.invoke("Audio: priority voice stream setup type=" + str);
        kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.NavigationFocusOwner> function0 = androidMediaSink.navigationFocusOwner;
        if (function0 != null && (navigationFocusOwner = (com.shilapi.xcertplay.media.NavigationFocusOwner) function0.invoke()) != null) {
            navigationFocusOwner.onPriorityVoicePreparing();
        }
        androidMediaSink.navigationPromptFocus.preemptForPriorityVoice();
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onAudioStarted(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.AudioFormat format, int firstSample) {
        android.content.Context context;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
        if (this.audioClosed) {
            return;
        }
        if ((format.getCodec().getDolby() || format.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.APAC) && !kotlin.jvm.internal.Intrinsics.areEqual(format.getAudioType(), "media")) {
            this.onAudioDiagnostic.invoke("Dolby: rejected non-media stream audioType=" + format.getAudioType() + "; voice path unchanged");
            return;
        }
        if (format.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.APAC && (context = this.appContext) != null) {
            com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.ensureLoaded(context, this.onAudioDiagnostic);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(format.getAudioType(), "media")) {
            fpPatchMediaSound(id, true);
        }
        com.shilapi.xcertplay.media.AudioRenderer audioRendererFpSoundRenderer = fpSoundRenderer(id, format);
        if (audioRendererFpSoundRenderer != null) {
            audioRendererFpSoundRenderer.start();
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onBufferedAudioPlayback(boolean playing) {
        if (this.audioClosed) {
            return;
        }
        this.onBufferedMediaPlayback.invoke(java.lang.Boolean.valueOf(playing));
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onBufferedAudioRateChanged(int rate) {
        if (this.audioClosed) {
            return;
        }
        this.onBufferedMediaRate.invoke(java.lang.Integer.valueOf(rate));
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onBufferedAudioTransition(java.lang.String reason) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.audioClosed) {
            return;
        }
        this.onAudioDiagnostic.invoke("Buffered transition: reason=" + reason + " before-renderer-release");
        this.onBufferedMediaTransition.invoke(reason);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onAudioRtp(com.shilapi.xcertplay.airplay.AudioStreamId id, com.shilapi.xcertplay.airplay.AudioFormat format, byte[] rtp, int sample) {
        com.shilapi.xcertplay.media.AudioRenderer audioRendererFpSoundRenderer;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rtp, "rtp");
        if (((format.getCodec().getDolby() || format.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.APAC) && !kotlin.jvm.internal.Intrinsics.areEqual(format.getAudioType(), "media")) || (audioRendererFpSoundRenderer = fpSoundRenderer(id, format)) == null) {
            return;
        }
        audioRendererFpSoundRenderer.submit(rtp, sample);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onAudioStopped(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        com.shilapi.xcertplay.media.AudioRenderer andSet;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this) {
            com.shilapi.xcertplay.media.AudioRenderer audioRendererRemove = this.audioRenderers.remove(id);
            if (audioRendererRemove != null) {
                audioRendererRemove.close();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(id.getAudioType(), "speechrecognition") && (andSet = this.finishingAssistant.getAndSet(null)) != null) {
                andSet.close();
            }
            this.callEchoReferences.remove(id);
            if (!this.microphoneUplinks.containsKey(id)) {
                this.callFarEndWindows.remove(id);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        fpPatchMediaSound(id, false);
        if (kotlin.jvm.internal.Intrinsics.areEqual(id.getAudioType(), "speechrecognition") || kotlin.jvm.internal.Intrinsics.areEqual(id.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
            fpReconcilePrioritySpeechIfIdle();
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public synchronized void onAssistantAudioFinished(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        final com.shilapi.xcertplay.media.AudioRenderer audioRendererRemove = this.audioRenderers.remove(id);
        if (audioRendererRemove == null) {
            fpReconcilePrioritySpeechIfIdle();
            return;
        }
        com.shilapi.xcertplay.media.AudioRenderer andSet = this.finishingAssistant.getAndSet(audioRendererRemove);
        if (andSet != null) {
            andSet.close();
        }
        if (!audioRendererRemove.finishAssistant(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda34
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.onAssistantAudioFinished$lambda$105(this.f$0, audioRendererRemove);
            }
        })) {
            com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(this.finishingAssistant, audioRendererRemove, null);
            audioRendererRemove.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAssistantAudioFinished$lambda$105(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, com.shilapi.xcertplay.media.AudioRenderer audioRenderer) {
        com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(androidMediaSink.finishingAssistant, audioRenderer, null);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRegularMediaPcm() {
        com.shilapi.xcertplay.media.AudioRenderer audioRenderer = this.finishingAssistant.get();
        if (audioRenderer != null) {
            audioRenderer.shortenMediaSpeechDrain();
        }
        final long j = this.pendingMediaSpeechRelease.get();
        if (j != 0) {
            fpFetchPrioritySpeechProc().post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpFinishMediaSpeechDrop(j, true);
                }
            });
        }
        this.onMediaPcmStarted.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017 A[Catch: all -> 0x0055, TryCatch #0 {, blocks: (B:5:0x0005, B:9:0x000b, B:11:0x0017, B:13:0x0022, B:12:0x001d), top: B:22:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x001d A[Catch: all -> 0x0055, TryCatch #0 {, blocks: (B:5:0x0005, B:9:0x000b, B:11:0x0017, B:13:0x0022, B:12:0x001d), top: B:22:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    private final void fpPatchMediaSound(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, boolean z) {
        boolean zBooleanValue;
        java.lang.Boolean bool;
        synchronized (this.mediaAudioTypes) {
            if (z) {
                if (this.audioClosed) {
                    return;
                }
                boolean z2 = !this.mediaAudioTypes.isEmpty();
                if (z) {
                    this.mediaAudioTypes.add(audioStreamId);
                } else {
                    this.mediaAudioTypes.remove(audioStreamId);
                }
                kotlin.Pair pair = kotlin.TuplesKt.to(java.lang.Boolean.valueOf(z2), java.lang.Boolean.valueOf(!this.mediaAudioTypes.isEmpty()));
                zBooleanValue = ((java.lang.Boolean) pair.component1()).booleanValue();
                bool = (java.lang.Boolean) pair.component2();
                if (zBooleanValue != bool.booleanValue()) {
                    this.onMediaAudioChanged.invoke(bool);
                    return;
                }
                return;
            }
            boolean z3 = !this.mediaAudioTypes.isEmpty();
            if (z) {
                this.mediaAudioTypes.add(audioStreamId);
            } else {
                this.mediaAudioTypes.remove(audioStreamId);
            }
            kotlin.Pair pair2 = kotlin.TuplesKt.to(java.lang.Boolean.valueOf(z3), java.lang.Boolean.valueOf(!this.mediaAudioTypes.isEmpty()));
            zBooleanValue = ((java.lang.Boolean) pair2.component1()).booleanValue();
            bool = (java.lang.Boolean) pair2.component2();
            if (zBooleanValue != bool.booleanValue()) {
                this.onMediaAudioChanged.invoke(bool);
                return;
            }
            return;
            throw th;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onMicrophoneStarted(com.shilapi.xcertplay.airplay.AudioStreamId id, final com.shilapi.xcertplay.airplay.MicrophoneConfig config) {
        final com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink;
        final com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig;
        final com.shilapi.xcertplay.media.EchoReference echoReferenceComputeIfAbsent;
        boolean zContainsKey;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        try {
            final boolean z = kotlin.jvm.internal.Intrinsics.areEqual(config.getAudioType(), TELEPHONY_AUDIO_TYPE) && this.appContext != null && com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE.fpVerifySuspendedByUs(this.appContext);
            if (kotlin.jvm.internal.Intrinsics.areEqual(config.getAudioType(), TELEPHONY_AUDIO_TYPE) && !z) {
                fpEnterCommunicationProfile(id);
            }
            com.shilapi.xcertplay.media.FarEndPlayoutWindow farEndPlayoutWindowComputeIfAbsent = null;
            if (this.callEchoCancellation && kotlin.jvm.internal.Intrinsics.areEqual(config.getAudioType(), TELEPHONY_AUDIO_TYPE) && !com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio()) {
                java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.EchoReference> concurrentHashMap = this.callEchoReferences;
                final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda25
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.onMicrophoneStarted$lambda$108(config, (com.shilapi.xcertplay.airplay.AudioStreamId) obj);
                    }
                };
                echoReferenceComputeIfAbsent = concurrentHashMap.computeIfAbsent(id, new java.util.function.Function() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda26
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.onMicrophoneStarted$lambda$109(function1, obj);
                    }
                });
            } else {
                echoReferenceComputeIfAbsent = null;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(config.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.FarEndPlayoutWindow> concurrentHashMap2 = this.callFarEndWindows;
                final kotlin.jvm.functions.Function1 function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda27
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.onMicrophoneStarted$lambda$110((com.shilapi.xcertplay.airplay.AudioStreamId) obj);
                    }
                };
                farEndPlayoutWindowComputeIfAbsent = concurrentHashMap2.computeIfAbsent(id, new java.util.function.Function() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda28
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.onMicrophoneStarted$lambda$111(function2, obj);
                    }
                });
            }
            final com.shilapi.xcertplay.media.FarEndPlayoutWindow farEndPlayoutWindow = farEndPlayoutWindowComputeIfAbsent;
            java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.MicrophoneUplink> concurrentHashMap3 = this.microphoneUplinks;
            androidMediaSink = this;
            microphoneConfig = config;
            try {
                final kotlin.jvm.functions.Function1 function3 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda29
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.onMicrophoneStarted$lambda$114(microphoneConfig, androidMediaSink, z, echoReferenceComputeIfAbsent, farEndPlayoutWindow, (com.shilapi.xcertplay.airplay.AudioStreamId) obj);
                    }
                };
                com.shilapi.xcertplay.media.MicrophoneUplink microphoneUplinkComputeIfAbsent = concurrentHashMap3.computeIfAbsent(id, new java.util.function.Function() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda30
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.onMicrophoneStarted$lambda$115(function3, obj);
                    }
                });
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(microphoneUplinkComputeIfAbsent, "computeIfAbsent(...)");
                com.shilapi.xcertplay.media.MicrophoneUplink microphoneUplink = microphoneUplinkComputeIfAbsent;
                if (microphoneUplink.start()) {
                    return;
                }
                androidMediaSink.microphoneUplinks.remove(id, microphoneUplink);
                synchronized (this) {
                    zContainsKey = androidMediaSink.audioRenderers.containsKey(id);
                }
                if (!zContainsKey) {
                    androidMediaSink.callFarEndWindows.remove(id);
                }
                fpRecoverSoundProfile(id);
            } catch (java.lang.Exception e) {
                e = e;
                java.lang.Exception exc = e;
                com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "microphone start failed stream=" + id, exc);
                com.shilapi.xcertplay.media.MicrophoneCaptureStats.Companion.reportStartFailure(microphoneConfig, exc, androidMediaSink.onAudioDiagnostic);
                onMicrophoneStopped(id);
            }
        } catch (java.lang.Exception e2) {
            e = e2;
            androidMediaSink = this;
            microphoneConfig = config;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.EchoReference onMicrophoneStarted$lambda$108(com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return new com.shilapi.xcertplay.media.EchoReference(microphoneConfig.getSampleRate(), 0, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.EchoReference onMicrophoneStarted$lambda$109(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return (com.shilapi.xcertplay.media.EchoReference) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.FarEndPlayoutWindow onMicrophoneStarted$lambda$110(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return new com.shilapi.xcertplay.media.FarEndPlayoutWindow(0L, 0L, 3, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.FarEndPlayoutWindow onMicrophoneStarted$lambda$111(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return (com.shilapi.xcertplay.media.FarEndPlayoutWindow) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.MicrophoneUplink onMicrophoneStarted$lambda$115(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return (com.shilapi.xcertplay.media.MicrophoneUplink) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    public static final com.shilapi.xcertplay.media.MicrophoneUplink onMicrophoneStarted$lambda$114(com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, boolean z, com.shilapi.xcertplay.media.EchoReference echoReference, com.shilapi.xcertplay.media.FarEndPlayoutWindow farEndPlayoutWindow, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, com.shilapi.xcertplay.AppLocale.ITALIAN);
        android.media.AudioDeviceInfo audioDeviceInfoCabinInput = (kotlin.jvm.internal.Intrinsics.areEqual(microphoneConfig.getAudioType(), TELEPHONY_AUDIO_TYPE) || kotlin.jvm.internal.Intrinsics.areEqual(microphoneConfig.getAudioType(), "speechrecognition")) ? androidMediaSink.carMicrophoneRoute.cabinInput(microphoneConfig.getAudioType()) : null;
        boolean z2 = androidMediaSink.carMicrophoneRoute.getZeekr() && kotlin.jvm.internal.Intrinsics.areEqual(microphoneConfig.getAudioType(), "speechrecognition");
        boolean z3 = androidMediaSink.carMicrophoneRoute.getZeekr() && !com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio();
        if (z2) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                if (audioDeviceInfoCabinInput != null) {
                    str = audioDeviceInfoCabinInput.getId() + ":" + audioDeviceInfoCabinInput.getType();
                    if (str == null) {
                        str = "automatic";
                    }
                } else {
                    str = "automatic";
                }
                androidMediaSink.onAudioDiagnostic.invoke("Microphone: Siri capture policy=vehicle-cabin inputDevice=" + str + " sourceFallback=1,6,0,7");
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
        return new com.shilapi.xcertplay.media.MicrophoneUplink(microphoneConfig, androidMediaSink.onAudioDiagnostic, z, echoReference, (kotlin.jvm.functions.Function3) null, androidMediaSink.carMicrophoneRoute.getZeekr() && (kotlin.jvm.internal.Intrinsics.areEqual(microphoneConfig.getAudioType(), "speechrecognition") || kotlin.jvm.internal.Intrinsics.areEqual(microphoneConfig.getAudioType(), TELEPHONY_AUDIO_TYPE)), (kotlin.jvm.functions.Function1) null, 0L, androidMediaSink.audioManager, audioDeviceInfoCabinInput, androidMediaSink.carMicrophoneRoute.getSupportsVoiceLevelCompensation(), z2, z2, androidMediaSink.carMicrophoneRoute.getZeekr(), z3, farEndPlayoutWindow, z3 && !z, androidMediaSink.carMicrophoneRoute.getZeekr(), com.shilapi.xcertplay.CarPlayHostActivity.SWIPE_CATEGORY_RAIL_WIDTH_DP, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    @Override // com.shilapi.xcertplay.airplay.MediaSink
    public void onMicrophoneStopped(com.shilapi.xcertplay.airplay.AudioStreamId id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        try {
            com.shilapi.xcertplay.media.MicrophoneUplink microphoneUplinkRemove = this.microphoneUplinks.remove(id);
            if (microphoneUplinkRemove != null) {
                microphoneUplinkRemove.close();
            }
            synchronized (this) {
                boolean zContainsKey = this.audioRenderers.containsKey(id);
            }
        } finally {
            synchronized (this) {
                if (!this.audioRenderers.containsKey(id)) {
                    this.callFarEndWindows.remove(id);
                }
                fpRecoverSoundProfile(id);
                if (kotlin.jvm.internal.Intrinsics.areEqual(id.getAudioType(), "speechrecognition") || kotlin.jvm.internal.Intrinsics.areEqual(id.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                    fpReconcilePrioritySpeechIfIdle();
                }
            }
        }
    }

    private final void fpEnterCommunicationProfile(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        java.lang.Object obj;
        java.lang.String str;
        android.media.AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return;
        }
        synchronized (this.audioModeLock) {
            if (this.communicationModeStream != null) {
                return;
            }
            int mode = audioManager.getMode();
            audioManager.setMode(3);
            this.communicationModeStream = audioStreamId;
            this.earpieceFallbackTried = false;
            kotlin.jvm.functions.Function0<java.lang.Boolean> function0 = this.callSpeakerphone;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(function0.invoke());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = false;
            }
            boolean z = ((java.lang.Boolean) obj).booleanValue() || this.carMicrophoneRoute.communicationInputNeedsCabinRoute();
            if (z) {
                this.callSpeaker = com.shilapi.xcertplay.media.CallSpeaker.Companion.on$default(com.shilapi.xcertplay.media.CallSpeaker.Companion, audioManager, 0, 2, (java.lang.Object) null);
            }
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "audio mode " + mode + " -> " + audioManager.getMode() + " for telephony stream=" + audioStreamId);
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.onAudioDiagnostic;
                int mode2 = audioManager.getMode();
                if (z) {
                    str = " loudspeaker=" + (this.callSpeaker != null);
                } else {
                    str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                function1.invoke("Audio: mode entered communication from=" + mode + " now=" + mode2 + " stream=" + audioStreamId + str);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
        }
    }

    private final void fpOpMoveCallToLoudspeaker(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        android.media.AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return;
        }
        synchronized (this.audioModeLock) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.communicationModeStream, audioStreamId) && this.callSpeaker == null && !this.earpieceFallbackTried) {
                boolean z = true;
                this.earpieceFallbackTried = true;
                com.shilapi.xcertplay.media.CallSpeaker callSpeakerOn$default = com.shilapi.xcertplay.media.CallSpeaker.Companion.on$default(com.shilapi.xcertplay.media.CallSpeaker.Companion, audioManager, 0, 2, (java.lang.Object) null);
                this.callSpeaker = callSpeakerOn$default;
                if (callSpeakerOn$default == null) {
                    z = false;
                }
                java.lang.String str = "Audio: call routed to the earpiece; loudspeaker=" + z + " stream=" + audioStreamId;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
                    this.onAudioDiagnostic.invoke(str);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            }
        }
    }

    private final void fpRecoverSoundProfile(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        java.lang.Object obj;
        java.lang.String str;
        android.media.AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return;
        }
        synchronized (this.audioModeLock) {
            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId2 = this.communicationModeStream;
            if (audioStreamId2 == null) {
                return;
            }
            if (audioStreamId == null || kotlin.jvm.internal.Intrinsics.areEqual(audioStreamId, audioStreamId2)) {
                this.communicationModeStream = null;
                com.shilapi.xcertplay.media.CallSpeaker callSpeaker = this.callSpeaker;
                if (callSpeaker != null) {
                    callSpeaker.restore();
                }
                this.callSpeaker = null;
                boolean z = false;
                try {
                    audioManager.setMode(0);
                    int mode = audioManager.getMode();
                    z = mode == 3;
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "audio mode restored to " + mode);
                    str = "Audio: mode restored requested=0 now=" + mode + " stream=" + audioStreamId2;
                } catch (java.lang.RuntimeException e) {
                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "could not restore audio mode", e);
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.Companion;
                        obj = kotlin.Result.constructor-impl(java.lang.String.valueOf(audioManager.getMode()));
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    if (kotlin.Result.isFailure-impl(obj)) {
                        obj = "unknown";
                    }
                    str = "Audio: mode restore failed requested=0 now=" + ((java.lang.String) obj) + " error=" + e.getClass().getSimpleName();
                }
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
                    this.onAudioDiagnostic.invoke(str);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                if (z && !this.audioClosed) {
                    fpQueueSoundProfileRecoverVerification(audioStreamId2);
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    private final void fpConfirmSoundProfileRestored(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, java.lang.String str) {
        java.lang.Object obj;
        java.lang.String str2;
        android.media.AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return;
        }
        synchronized (this.audioModeLock) {
            if (this.communicationModeStream != null || this.audioClosed) {
                return;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
                obj = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(audioManager.getMode()));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            java.lang.Integer num = (java.lang.Integer) obj;
            if (num != null) {
                if (num.intValue() != 3) {
                    return;
                }
                try {
                    audioManager.setMode(0);
                    str2 = "Audio: mode restore verify reason=" + str + " requested=0 now=" + audioManager.getMode() + " stream=" + audioStreamId;
                } catch (java.lang.RuntimeException e) {
                    str2 = "Audio: mode restore verify failed reason=" + str + " error=" + e.getClass().getSimpleName() + " stream=" + audioStreamId;
                }
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink2 = this;
                    this.onAudioDiagnostic.invoke(str2);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
            }
        }
    }

    private final void fpQueueSoundProfileRecoverVerification(final com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        long[] jArr = {100, 300, 800};
        for (int i = 0; i < 3; i++) {
            final long j = jArr[i];
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
                kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(fpFetchPrioritySpeechProc().postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda51
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.media.AndroidMediaSink.scheduleAudioModeRestoreVerification$lambda$129$lambda$128(this.f$0, audioStreamId, j);
                    }
                }, j)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleAudioModeRestoreVerification$lambda$129$lambda$128(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, long j) {
        androidMediaSink.fpConfirmSoundProfileRestored(audioStreamId, "delay-" + j + "ms");
    }

    public final void close() {
        final com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink;
        boolean zIsEmpty;
        this.priorityVoiceClosed.set(true);
        synchronized (this) {
            this.audioClosed = true;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        synchronized (this.videoOwnershipLock) {
            try {
                this.videoClosed = true;
                this.mapEpoch++;
                final com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput = this.sharedMap;
                this.sharedMap = null;
                this.mapInput = null;
                java.util.Set<java.util.Map.Entry<java.lang.Integer, com.shilapi.xcertplay.media.VideoDecoder>> setEntrySet = this.videoDecoders.entrySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                for (java.util.Map.Entry entry : kotlin.collections.CollectionsKt.toList(setEntrySet)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(entry);
                    java.lang.Object key = entry.getKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                    java.lang.Object value = entry.getValue();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                    fpOpRetire(((java.lang.Integer) key).intValue(), (com.shilapi.xcertplay.media.VideoDecoder) value);
                }
                synchronized (this.mirrorLock) {
                    try {
                        this.closingVideoDecoders.addAll(this.mirrorDecoders.values());
                        java.util.Collection<com.shilapi.xcertplay.media.VideoDecoder> collectionValues = this.mirrorDecoders.values();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        java.util.Iterator<T> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            ((com.shilapi.xcertplay.media.VideoDecoder) it.next()).close();
                        }
                        this.mirrorDecoders.clear();
                        this.mirrorSurfaces.clear();
                        this.hasMirrorSurfaces = false;
                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    } catch (java.lang.Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                final android.os.HandlerThread handlerThread = this.mapThread;
                if (handlerThread != null) {
                    java.util.concurrent.ConcurrentHashMap.KeySetView<com.shilapi.xcertplay.media.VideoDecoder, java.lang.Boolean> keySetView = this.closingVideoDecoders;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "closingVideoDecoders");
                    final java.util.List list = kotlin.collections.CollectionsKt.toList(keySetView);
                    final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                    this.mapShutdown = countDownLatch;
                    androidMediaSink = this;
                    new android.os.Handler(handlerThread.getLooper()).post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda50
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.media.AndroidMediaSink.close$lambda$140$lambda$139$lambda$138(list, androidMediaSink, handlerThread, sharedMapOutput, countDownLatch);
                        }
                    });
                    androidMediaSink.mapThread = null;
                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                } else {
                    androidMediaSink = this;
                }
                synchronized (androidMediaSink.screenStateLock) {
                    java.util.Iterator<T> it2 = androidMediaSink.activeScreenTypes.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((java.lang.Number) it2.next()).intValue();
                        kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> function2 = androidMediaSink.screenStreamActiveChanged;
                        if (function2 != null) {
                            function2.invoke(java.lang.Integer.valueOf(iIntValue), false);
                        }
                    }
                    androidMediaSink.activeScreenTypes.clear();
                    androidMediaSink.screenStreamActiveChanged = null;
                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                }
                androidMediaSink.videoRecoveryHandlers.clear();
                androidMediaSink.videoDiagnosticHandlers.clear();
                androidMediaSink.recoveryExecutor.shutdownNow();
                androidMediaSink.audioFocusCoordinator.close();
                androidMediaSink.navigationPromptFocus.close();
                synchronized (this) {
                    com.shilapi.xcertplay.media.AudioRenderer andSet = androidMediaSink.finishingAssistant.getAndSet(null);
                    if (andSet != null) {
                        andSet.close();
                    }
                    java.util.Collection<com.shilapi.xcertplay.media.AudioRenderer> collectionValues2 = androidMediaSink.audioRenderers.values();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                    java.util.Iterator<T> it3 = collectionValues2.iterator();
                    while (it3.hasNext()) {
                        ((com.shilapi.xcertplay.media.AudioRenderer) it3.next()).close();
                    }
                    androidMediaSink.audioRenderers.clear();
                    kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                }
                androidMediaSink.callEchoReferences.clear();
                androidMediaSink.callFarEndWindows.clear();
                synchronized (androidMediaSink.mediaAudioTypes) {
                    zIsEmpty = androidMediaSink.mediaAudioTypes.isEmpty();
                    androidMediaSink.mediaAudioTypes.clear();
                }
                if (!zIsEmpty) {
                    androidMediaSink.onMediaAudioChanged.invoke(false);
                }
                try {
                    java.util.Collection<com.shilapi.xcertplay.media.MicrophoneUplink> collectionValues3 = androidMediaSink.microphoneUplinks.values();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                    java.util.Iterator<T> it4 = collectionValues3.iterator();
                    while (it4.hasNext()) {
                        ((com.shilapi.xcertplay.media.MicrophoneUplink) it4.next()).close();
                    }
                    androidMediaSink.microphoneUplinks.clear();
                    fpRecoverSoundProfile(null);
                } catch (java.lang.Throwable th2) {
                    androidMediaSink.microphoneUplinks.clear();
                    fpRecoverSoundProfile(null);
                    throw th2;
                }
            } catch (java.lang.Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$140$lambda$139$lambda$138(java.util.List list, com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, android.os.HandlerThread handlerThread, com.shilapi.xcertplay.media.SharedMapOutput sharedMapOutput, java.util.concurrent.CountDownLatch countDownLatch) {
        java.lang.Object obj;
        java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> listFpOpReleasedListeners;
        kotlin.Unit unit;
        try {
            long jNanoTime = java.lang.System.nanoTime() + 750000000;
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                ((com.shilapi.xcertplay.media.VideoDecoder) it.next()).awaitExitUntil(jNanoTime);
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                if (sharedMapOutput != null) {
                    sharedMapOutput.close();
                    unit = kotlin.Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = kotlin.Result.constructor-impl(unit);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Map shutdown failed", th2);
            }
            handlerThread.quitSafely();
            synchronized (androidMediaSink.videoOwnershipLock) {
                androidMediaSink.mapShutdown = null;
                countDownLatch.countDown();
                listFpOpReleasedListeners = androidMediaSink.fpOpReleasedListeners();
            }
            java.util.Iterator<T> it2 = listFpOpReleasedListeners.iterator();
            while (it2.hasNext()) {
                kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) it2.next();
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(function0.invoke());
                } catch (java.lang.Throwable th3) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                }
            }
        } catch (java.lang.Throwable th4) {
            handlerThread.quitSafely();
            synchronized (androidMediaSink.videoOwnershipLock) {
                androidMediaSink.mapShutdown = null;
                countDownLatch.countDown();
                java.util.Iterator<T> it3 = androidMediaSink.fpOpReleasedListeners().iterator();
                while (it3.hasNext()) {
                    kotlin.jvm.functions.Function0 function1 = (kotlin.jvm.functions.Function0) it3.next();
                    try {
                        kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(function1.invoke());
                    } catch (java.lang.Throwable th5) {
                        kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
                    }
                }
                throw th4;
            }
        }
    }

    private final com.shilapi.xcertplay.media.VideoDecoder fpVisualUnpacker(int i) throws java.lang.Throwable {
        synchronized (this.videoOwnershipLock) {
            try {
                com.shilapi.xcertplay.media.VideoDecoder videoDecoderNewVideoDecoder$default = this.videoDecoders.get(java.lang.Integer.valueOf(i));
                if (videoDecoderNewVideoDecoder$default == null) {
                    com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this;
                    try {
                        videoDecoderNewVideoDecoder$default = newVideoDecoder$default(this, i, fpVisibleDest(i), null, false, 4, null);
                        this.videoDecoders.put(java.lang.Integer.valueOf(i), videoDecoderNewVideoDecoder$default);
                        kotlin.Pair<com.shilapi.xcertplay.airplay.VideoCodec, byte[]> pair = this.lastVideoConfig.get(java.lang.Integer.valueOf(i));
                        if (pair != null) {
                            videoDecoderNewVideoDecoder$default.configure((com.shilapi.xcertplay.airplay.VideoCodec) pair.component1(), (byte[]) pair.component2());
                        }
                        videoDecoderNewVideoDecoder$default.start();
                    } catch (java.lang.Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                return videoDecoderNewVideoDecoder$default;
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        }
    }

    static /* synthetic */ com.shilapi.xcertplay.media.VideoDecoder newVideoDecoder$default(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, int i, android.view.Surface surface, java.lang.String str, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        return androidMediaSink.fpNewVisualUnpacker(i, surface, str, z);
    }

    private final com.shilapi.xcertplay.media.VideoDecoder fpNewVisualUnpacker(final int i, android.view.Surface surface, java.lang.String str, boolean z) {
        int i2 = this.videoWidth;
        int i3 = this.videoHeight;
        boolean z2 = this.preferSoftwareHevcDecoder;
        kotlin.jvm.functions.Function1 function1 = (kotlin.reflect.KFunction) new com.shilapi.xcertplay.media.AndroidMediaSink$newVideoDecoder$1(this);
        long j = (i == 110 && str == null) ? ((long) this.videoPacingDelayMillis) * 1000000 : 0L;
        int iVideoOperatingRate = com.shilapi.xcertplay.media.VideoDecoderKt.videoOperatingRate(i, str, this.mainVideoFrameRate);
        boolean z3 = this.vendorLowLatencyDecoder;
        com.shilapi.xcertplay.media.VideoDecoder videoDecoder = new com.shilapi.xcertplay.media.VideoDecoder(i, surface, i2, i3, z2, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.newVideoDecoder$lambda$151(this.f$0, i);
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.AndroidMediaSink.newVideoDecoder$lambda$152(this.f$0, i, (java.lang.String) obj);
            }
        }, str, j, function1, iVideoOperatingRate, z3, z3, i == 110 && str == null && this.videoPacingDelayMillis > 0, i == 110 && str == null && z3, this.mtkDecoderTuningEnabled && i == 110 && str == null);
        if (z) {
            videoDecoder.start();
        }
        return videoDecoder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit newVideoDecoder$lambda$151(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, int i) {
        androidMediaSink.fpReqVisualRescue(i);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit newVideoDecoder$lambda$152(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = androidMediaSink.videoDiagnosticHandlers.get(java.lang.Integer.valueOf(i));
        if (function1 != null) {
            function1.invoke(str);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01a4 A[Catch: all -> 0x0254, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x000e, B:11:0x0018, B:13:0x001e, B:16:0x0028, B:20:0x0030, B:22:0x003a, B:25:0x004d, B:30:0x0067, B:31:0x006a, B:33:0x006f, B:35:0x007b, B:37:0x0081, B:40:0x008b, B:42:0x0095, B:47:0x00a3, B:48:0x00ad, B:50:0x00be, B:52:0x00ca, B:54:0x00df, B:55:0x00e2, B:57:0x00eb, B:59:0x013f, B:61:0x0143, B:65:0x0166, B:67:0x016a, B:72:0x017f, B:74:0x01a4, B:75:0x01af, B:77:0x01bb, B:78:0x01e4, B:80:0x01f0, B:82:0x01fb, B:83:0x01fe, B:85:0x020b, B:87:0x0211, B:88:0x0214, B:90:0x0239, B:91:0x0241, B:93:0x024a, B:94:0x024d, B:56:0x00e5, B:49:0x00b7), top: B:100:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb A[Catch: all -> 0x0254, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x000e, B:11:0x0018, B:13:0x001e, B:16:0x0028, B:20:0x0030, B:22:0x003a, B:25:0x004d, B:30:0x0067, B:31:0x006a, B:33:0x006f, B:35:0x007b, B:37:0x0081, B:40:0x008b, B:42:0x0095, B:47:0x00a3, B:48:0x00ad, B:50:0x00be, B:52:0x00ca, B:54:0x00df, B:55:0x00e2, B:57:0x00eb, B:59:0x013f, B:61:0x0143, B:65:0x0166, B:67:0x016a, B:72:0x017f, B:74:0x01a4, B:75:0x01af, B:77:0x01bb, B:78:0x01e4, B:80:0x01f0, B:82:0x01fb, B:83:0x01fe, B:85:0x020b, B:87:0x0211, B:88:0x0214, B:90:0x0239, B:91:0x0241, B:93:0x024a, B:94:0x024d, B:56:0x00e5, B:49:0x00b7), top: B:100:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f0 A[Catch: all -> 0x0254, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x000e, B:11:0x0018, B:13:0x001e, B:16:0x0028, B:20:0x0030, B:22:0x003a, B:25:0x004d, B:30:0x0067, B:31:0x006a, B:33:0x006f, B:35:0x007b, B:37:0x0081, B:40:0x008b, B:42:0x0095, B:47:0x00a3, B:48:0x00ad, B:50:0x00be, B:52:0x00ca, B:54:0x00df, B:55:0x00e2, B:57:0x00eb, B:59:0x013f, B:61:0x0143, B:65:0x0166, B:67:0x016a, B:72:0x017f, B:74:0x01a4, B:75:0x01af, B:77:0x01bb, B:78:0x01e4, B:80:0x01f0, B:82:0x01fb, B:83:0x01fe, B:85:0x020b, B:87:0x0211, B:88:0x0214, B:90:0x0239, B:91:0x0241, B:93:0x024a, B:94:0x024d, B:56:0x00e5, B:49:0x00b7), top: B:100:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01fb A[Catch: all -> 0x0254, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x000e, B:11:0x0018, B:13:0x001e, B:16:0x0028, B:20:0x0030, B:22:0x003a, B:25:0x004d, B:30:0x0067, B:31:0x006a, B:33:0x006f, B:35:0x007b, B:37:0x0081, B:40:0x008b, B:42:0x0095, B:47:0x00a3, B:48:0x00ad, B:50:0x00be, B:52:0x00ca, B:54:0x00df, B:55:0x00e2, B:57:0x00eb, B:59:0x013f, B:61:0x0143, B:65:0x0166, B:67:0x016a, B:72:0x017f, B:74:0x01a4, B:75:0x01af, B:77:0x01bb, B:78:0x01e4, B:80:0x01f0, B:82:0x01fb, B:83:0x01fe, B:85:0x020b, B:87:0x0211, B:88:0x0214, B:90:0x0239, B:91:0x0241, B:93:0x024a, B:94:0x024d, B:56:0x00e5, B:49:0x00b7), top: B:100:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0239 A[Catch: all -> 0x0254, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x000e, B:11:0x0018, B:13:0x001e, B:16:0x0028, B:20:0x0030, B:22:0x003a, B:25:0x004d, B:30:0x0067, B:31:0x006a, B:33:0x006f, B:35:0x007b, B:37:0x0081, B:40:0x008b, B:42:0x0095, B:47:0x00a3, B:48:0x00ad, B:50:0x00be, B:52:0x00ca, B:54:0x00df, B:55:0x00e2, B:57:0x00eb, B:59:0x013f, B:61:0x0143, B:65:0x0166, B:67:0x016a, B:72:0x017f, B:74:0x01a4, B:75:0x01af, B:77:0x01bb, B:78:0x01e4, B:80:0x01f0, B:82:0x01fb, B:83:0x01fe, B:85:0x020b, B:87:0x0211, B:88:0x0214, B:90:0x0239, B:91:0x0241, B:93:0x024a, B:94:0x024d, B:56:0x00e5, B:49:0x00b7), top: B:100:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x024a A[Catch: all -> 0x0254, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x000e, B:11:0x0018, B:13:0x001e, B:16:0x0028, B:20:0x0030, B:22:0x003a, B:25:0x004d, B:30:0x0067, B:31:0x006a, B:33:0x006f, B:35:0x007b, B:37:0x0081, B:40:0x008b, B:42:0x0095, B:47:0x00a3, B:48:0x00ad, B:50:0x00be, B:52:0x00ca, B:54:0x00df, B:55:0x00e2, B:57:0x00eb, B:59:0x013f, B:61:0x0143, B:65:0x0166, B:67:0x016a, B:72:0x017f, B:74:0x01a4, B:75:0x01af, B:77:0x01bb, B:78:0x01e4, B:80:0x01f0, B:82:0x01fb, B:83:0x01fe, B:85:0x020b, B:87:0x0211, B:88:0x0214, B:90:0x0239, B:91:0x0241, B:93:0x024a, B:94:0x024d, B:56:0x00e5, B:49:0x00b7), top: B:100:0x0007 }] */
    private final synchronized com.shilapi.xcertplay.media.AudioRenderer fpSoundRenderer(final com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.AudioFormat audioFormat) {
        com.shilapi.xcertplay.media.EchoReference echoReference;
        com.shilapi.xcertplay.media.FarEndPlayoutWindow farEndPlayoutWindow;
        com.shilapi.xcertplay.media.AudioRenderer audioRenderer;
        com.shilapi.xcertplay.media.AndroidMediaSink$audioRenderer$1 androidMediaSink$audioRenderer$1;
        boolean z;
        com.shilapi.xcertplay.media.AudioRenderer andSet;
        com.shilapi.xcertplay.media.EchoReference echoReference2;
        if (this.audioClosed) {
            return null;
        }
        com.shilapi.xcertplay.media.AudioRenderer audioRenderer2 = this.audioRenderers.get(audioStreamId);
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(audioRenderer2 != null ? audioRenderer2.getFormat() : null, audioFormat);
        if (audioRenderer2 != null && zAreEqual) {
            if (audioRenderer2.getAcceptingPackets$shared()) {
                return audioRenderer2;
            }
            if (audioRenderer2.getStoppedNs$shared() != 0 && java.lang.System.nanoTime() - audioRenderer2.getStoppedNs$shared() >= 3000000000L) {
                this.onAudioDiagnostic.invoke("Audio: replacing failed renderer type=" + audioFormat.getAudioType());
            }
            return null;
        }
        if (audioRenderer2 != null) {
            audioRenderer2.close();
        }
        if (!this.callEchoCancellation || !kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE) || audioFormat.getSampleRate() <= 0 || com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio()) {
            this.callEchoReferences.remove(audioStreamId);
            echoReference = null;
        } else {
            if (audioRenderer2 != null || (echoReference2 = this.callEchoReferences.get(audioStreamId)) == null || echoReference2.getSampleRate() != audioFormat.getSampleRate()) {
                echoReference2 = null;
            }
            if (echoReference2 == null) {
                echoReference2 = new com.shilapi.xcertplay.media.EchoReference(audioFormat.getSampleRate(), 0, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            }
            this.callEchoReferences.put(audioStreamId, echoReference2);
            echoReference = echoReference2;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
            java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, com.shilapi.xcertplay.media.FarEndPlayoutWindow> concurrentHashMap = this.callFarEndWindows;
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda5
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$156((com.shilapi.xcertplay.airplay.AudioStreamId) obj);
                }
            };
            com.shilapi.xcertplay.media.FarEndPlayoutWindow farEndPlayoutWindowComputeIfAbsent = concurrentHashMap.computeIfAbsent(audioStreamId, new java.util.function.Function() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda8
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$157(function1, obj);
                }
            });
            com.shilapi.xcertplay.media.FarEndPlayoutWindow farEndPlayoutWindow2 = farEndPlayoutWindowComputeIfAbsent;
            if (audioRenderer2 != null) {
                farEndPlayoutWindow2.reset();
            }
            farEndPlayoutWindow = farEndPlayoutWindowComputeIfAbsent;
        } else {
            this.callFarEndWindows.remove(audioStreamId);
            farEndPlayoutWindow = null;
        }
        final java.lang.Object obj = new java.lang.Object();
        boolean z2 = this.advancedAudioChannelMapping;
        boolean z3 = this.audioFocusEnabled;
        int i = this.mediaChannel;
        int i2 = this.navigationChannel;
        com.shilapi.xcertplay.media.AudioFocusCoordinator audioFocusCoordinator = this.audioFocusCoordinator;
        int i3 = this.navigationStreamType;
        int i4 = this.mediaBufferMillis;
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = this.onAudioDiagnostic;
        com.shilapi.xcertplay.media.AndroidMediaSink$audioRenderer$1 androidMediaSink$audioRenderer$2 = new com.shilapi.xcertplay.media.AndroidMediaSink$audioRenderer$1(this);
        kotlin.jvm.functions.Function0 function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda9
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$159(this.f$0, obj);
            }
        };
        kotlin.jvm.functions.Function0 function3 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda10
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$160(this.f$0, obj);
            }
        };
        kotlin.jvm.functions.Function1 function4 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda11
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$161(this.f$0, obj, ((java.lang.Long) obj2).longValue());
            }
        };
        kotlin.jvm.functions.Function0 function5 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda12
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$162(this.f$0, obj);
            }
        };
        boolean z4 = kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE) && this.appContext != null && com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE.fpVerifySuspendedByUs(this.appContext);
        if (this.callVoiceFilter) {
            androidMediaSink$audioRenderer$1 = androidMediaSink$audioRenderer$2;
            if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                z = true;
            }
            audioRenderer = new com.shilapi.xcertplay.media.AudioRenderer(audioFormat, z2, z3, i, i2, audioFocusCoordinator, i3, i4, function2, androidMediaSink$audioRenderer$1, function0, function3, function4, function5, z4, echoReference, z, this.appContext);
            audioRenderer.setOnNavigationPlaybackProgressAudible(new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda13
                public final java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$163(this.f$0, obj, ((java.lang.Long) obj2).longValue(), ((java.lang.Boolean) obj3).booleanValue());
                }
            });
            audioRenderer.setOnTrackReleasing(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda14
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$164(this.f$0, (java.lang.String) obj2);
                }
            });
            if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                audioRenderer.setFarEndPlayoutWindow$shared(farEndPlayoutWindow);
                audioRenderer.setOnReleased(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda15
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$165(this.f$0, audioStreamId);
                    }
                });
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), "media")) {
                java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, java.util.concurrent.locks.ReentrantLock> concurrentHashMap2 = this.mediaRendererLocks;
                final kotlin.jvm.functions.Function1 function6 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda16
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$166((com.shilapi.xcertplay.airplay.AudioStreamId) obj2);
                    }
                };
                java.util.concurrent.locks.ReentrantLock reentrantLockComputeIfAbsent = concurrentHashMap2.computeIfAbsent(audioStreamId, new java.util.function.Function() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda6
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$167(function6, obj2);
                    }
                });
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(reentrantLockComputeIfAbsent, "computeIfAbsent(...)");
                audioRenderer.configureLifecycleLock(reentrantLockComputeIfAbsent);
                audioRenderer.configureMusicOutput(this.mediaBusLayouts, this.carMicrophoneRoute.getZeekr(), this.upmixOutput, this.dolbyOutput);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), "speechrecognition")) {
                andSet = this.finishingAssistant.getAndSet(null);
                if (andSet != null) {
                    andSet.close();
                }
                audioRenderer.configureLifecycleLock(this.assistantRendererLock);
                if (this.carMicrophoneRoute.getZeekr() && !audioFormat.getSpeechUsesMediaOutput()) {
                    audioRenderer.routeAssistantToVoiceCommunication();
                }
            }
            audioRenderer.configureMusicSurround(this.musicSurroundEnabled);
            audioRenderer.configureMusicSurroundLevels(this.musicSurroundLevels);
            audioRenderer.configureMusicSurroundSoftLimiter(this.musicSurroundSoftLimiter);
            audioRenderer.configureMusicSurroundCleanBass(this.musicSurroundCleanBass);
            audioRenderer.setNavigationAttenuationDb(this.navigationAttenuationDb);
            if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
                audioRenderer.setOnRoutedToEarpiece(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda7
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$168(this.f$0, audioStreamId);
                    }
                });
            }
            this.audioRenderers.put(audioStreamId, audioRenderer);
            if (zAreEqual) {
                audioRenderer.start();
            }
            audioRenderer.setNavigationAttenuationDb(this.navigationAttenuationDb);
            return audioRenderer;
        }
        androidMediaSink$audioRenderer$1 = r17;
        z = false;
        audioRenderer = new com.shilapi.xcertplay.media.AudioRenderer(audioFormat, z2, z3, i, i2, audioFocusCoordinator, i3, i4, function2, androidMediaSink$audioRenderer$1, function0, function3, function4, function5, z4, echoReference, z, this.appContext);
        audioRenderer.setOnNavigationPlaybackProgressAudible(new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda13
            public final java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$163(this.f$0, obj, ((java.lang.Long) obj2).longValue(), ((java.lang.Boolean) obj3).booleanValue());
            }
        });
        audioRenderer.setOnTrackReleasing(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda14
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$164(this.f$0, (java.lang.String) obj2);
            }
        });
        if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
            audioRenderer.setFarEndPlayoutWindow$shared(farEndPlayoutWindow);
            audioRenderer.setOnReleased(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda15
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$165(this.f$0, audioStreamId);
                }
            });
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), "media")) {
            java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AudioStreamId, java.util.concurrent.locks.ReentrantLock> concurrentHashMap3 = this.mediaRendererLocks;
            final kotlin.jvm.functions.Function1 function7 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda16
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$166((com.shilapi.xcertplay.airplay.AudioStreamId) obj2);
                }
            };
            java.util.concurrent.locks.ReentrantLock reentrantLockComputeIfAbsent2 = concurrentHashMap3.computeIfAbsent(audioStreamId, new java.util.function.Function() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda6
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$167(function7, obj2);
                }
            });
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(reentrantLockComputeIfAbsent2, "computeIfAbsent(...)");
            audioRenderer.configureLifecycleLock(reentrantLockComputeIfAbsent2);
            audioRenderer.configureMusicOutput(this.mediaBusLayouts, this.carMicrophoneRoute.getZeekr(), this.upmixOutput, this.dolbyOutput);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), "speechrecognition")) {
            andSet = this.finishingAssistant.getAndSet(null);
            if (andSet != null) {
                andSet.close();
            }
            audioRenderer.configureLifecycleLock(this.assistantRendererLock);
            if (this.carMicrophoneRoute.getZeekr()) {
                audioRenderer.routeAssistantToVoiceCommunication();
            }
        }
        audioRenderer.configureMusicSurround(this.musicSurroundEnabled);
        audioRenderer.configureMusicSurroundLevels(this.musicSurroundLevels);
        audioRenderer.configureMusicSurroundSoftLimiter(this.musicSurroundSoftLimiter);
        audioRenderer.configureMusicSurroundCleanBass(this.musicSurroundCleanBass);
        audioRenderer.setNavigationAttenuationDb(this.navigationAttenuationDb);
        if (kotlin.jvm.internal.Intrinsics.areEqual(audioFormat.getAudioType(), TELEPHONY_AUDIO_TYPE)) {
            audioRenderer.setOnRoutedToEarpiece(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.AndroidMediaSink$$ExternalSyntheticLambda7
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.media.AndroidMediaSink.audioRenderer$lambda$169$lambda$168(this.f$0, audioStreamId);
                }
            });
        }
        this.audioRenderers.put(audioStreamId, audioRenderer);
        if (zAreEqual) {
            audioRenderer.start();
        }
        audioRenderer.setNavigationAttenuationDb(this.navigationAttenuationDb);
        return audioRenderer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.FarEndPlayoutWindow audioRenderer$lambda$156(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return new com.shilapi.xcertplay.media.FarEndPlayoutWindow(0L, 0L, 3, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.FarEndPlayoutWindow audioRenderer$lambda$157(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return (com.shilapi.xcertplay.media.FarEndPlayoutWindow) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$159(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.Object obj) {
        androidMediaSink.navigationPromptFocus.onAudioData(obj);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$160(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.Object obj) {
        androidMediaSink.navigationPromptFocus.onPlaybackStarted(obj);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$161(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.Object obj, long j) {
        androidMediaSink.navigationPromptFocus.onPlaybackProgress(obj, j, true);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$162(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.Object obj) {
        androidMediaSink.navigationPromptFocus.onPlaybackEnded(obj);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$169$lambda$163(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.Object obj, long j, boolean z) {
        androidMediaSink.navigationPromptFocus.onPlaybackProgress(obj, j, z);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$169$lambda$164(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
        if (!androidMediaSink.audioClosed) {
            androidMediaSink.onAudioTrackReleasing.invoke(str);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$169$lambda$165(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        androidMediaSink.fpConfirmSoundProfileRestored(audioStreamId, "telephony-track-released");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.concurrent.locks.ReentrantLock audioRenderer$lambda$169$lambda$166(com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioStreamId, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return new java.util.concurrent.locks.ReentrantLock(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.concurrent.locks.ReentrantLock audioRenderer$lambda$169$lambda$167(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        return (java.util.concurrent.locks.ReentrantLock) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit audioRenderer$lambda$169$lambda$168(com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId) {
        androidMediaSink.fpOpMoveCallToLoudspeaker(audioStreamId);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AndroidMediaSink.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/media/AndroidMediaSink$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAP_STREAM", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TELEPHONY_AUDIO_TYPE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PRIORITY_VOICE_SETUP_GRACE_NS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
