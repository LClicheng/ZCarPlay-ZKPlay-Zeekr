package com.zcplay.ext.cardsp;

import com.zcplay.plugin.sdk.GenericPcmProcessor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspEngine.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\bN\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0016\n\u0002\bL\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\bV\b\u0000\u0018\u0000 ¾\u00022\u00020\u0001:\u0002¾\u0002Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010æ\u0001\u001a\u00030ç\u00012\b\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ê\u0001\u001a\u00020\u00032\u0007\u0010ë\u0001\u001a\u00020\u00032\u0007\u0010ì\u0001\u001a\u00020\u00032\u0007\u0010í\u0001\u001a\u00020\u0003H\u0016J-\u0010î\u0001\u001a\u00020.2\u0007\u0010ï\u0001\u001a\u00020\u00072\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010ñ\u0001\u001a\u00020.2\u0007\u0010ò\u0001\u001a\u00020\u0003H\u0002JR\u0010ó\u0001\u001a\u00020\t2\b\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ô\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010ö\u0001\u001a\u00020\u00032\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010÷\u0001\u001a\u00020.2\u0007\u0010ø\u0001\u001a\u00020.2\u0007\u0010ù\u0001\u001a\u00020\tH\u0002J7\u0010ú\u0001\u001a\u00030ç\u00012\u0007\u0010ï\u0001\u001a\u00020\u00072\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010û\u0001\u001a\u00020\t2\u0007\u0010ü\u0001\u001a\u00020\tH\u0002J\u0012\u0010ý\u0001\u001a\u00020\u001f2\u0007\u0010þ\u0001\u001a\u00020\u0003H\u0002J[\u0010ÿ\u0001\u001a\u00030ç\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u00032\u0007\u0010\u0081\u0002\u001a\u00020\u00032\u0007\u0010\u0082\u0002\u001a\u00020\u00032\u0007\u0010\u0083\u0002\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010\u0084\u0002\u001a\u00020\u00032\u0007\u0010\u0085\u0002\u001a\u00020\t2\u0007\u0010\u0086\u0002\u001a\u00020\t2\u0007\u0010\u0087\u0002\u001a\u00020\tH\u0002JI\u0010\u0088\u0002\u001a\u00030ç\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u00032\u0007\u0010\u0081\u0002\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010\u0084\u0002\u001a\u00020\u00032\u0007\u0010\u0085\u0002\u001a\u00020\t2\u0007\u0010\u0086\u0002\u001a\u00020\t2\u0007\u0010\u0087\u0002\u001a\u00020\tH\u0002J@\u0010\u0089\u0002\u001a\u00030ç\u00012\u0007\u0010\u008a\u0002\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010\u0084\u0002\u001a\u00020\u00032\u0007\u0010\u0085\u0002\u001a\u00020\t2\u0007\u0010\u0086\u0002\u001a\u00020\t2\u0007\u0010\u0087\u0002\u001a\u00020\tH\u0002J@\u0010\u008b\u0002\u001a\u00030ç\u00012\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010û\u0001\u001a\u00020\t2\u0007\u0010\u008c\u0002\u001a\u00020\t2\u0007\u0010\u008d\u0002\u001a\u00020.2\u0007\u0010\u008e\u0002\u001a\u00020\tH\u0002J7\u0010\u008f\u0002\u001a\u00030ç\u00012\u0007\u0010\u0090\u0002\u001a\u00020(2\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010û\u0001\u001a\u00020\t2\u0007\u0010\u0091\u0002\u001a\u00020.H\u0002JI\u0010\u0092\u0002\u001a\u00030ç\u00012\u0007\u0010\u0093\u0002\u001a\u00020\u00032\u0007\u0010\u0094\u0002\u001a\u00020\u00032\u0007\u0010\u0095\u0002\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010\u0096\u0002\u001a\u00020.2\u0007\u0010\u0097\u0002\u001a\u00020.2\u0007\u0010\u0098\u0002\u001a\u00020.H\u0002JI\u0010\u0099\u0002\u001a\u00030ç\u00012\u0007\u0010\u0093\u0002\u001a\u00020\u00032\u0007\u0010þ\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010\u009a\u0002\u001a\u00020\t2\u0007\u0010\u0096\u0002\u001a\u00020.2\u0007\u0010\u0097\u0002\u001a\u00020.2\u0007\u0010\u0098\u0002\u001a\u00020.H\u0002J.\u0010\u009b\u0002\u001a\u00030ç\u00012\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010û\u0001\u001a\u00020\t2\u0007\u0010\u009c\u0002\u001a\u00020.H\u0002J.\u0010\u009d\u0002\u001a\u00030ç\u00012\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010û\u0001\u001a\u00020\t2\u0007\u0010\u009e\u0002\u001a\u00020.H\u0002J.\u0010\u009f\u0002\u001a\u00030ç\u00012\u0007\u0010\u0090\u0002\u001a\u00020(2\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010 \u0002\u001a\u00020.H\u0002J.\u0010¡\u0002\u001a\u00030ç\u00012\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010¢\u0002\u001a\u00020.2\u0007\u0010£\u0002\u001a\u00020.H\u0002J\u001c\u0010¤\u0002\u001a\u00030ç\u00012\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u0003H\u0002JS\u0010¥\u0002\u001a\u00030ç\u00012\b\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ô\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010ö\u0001\u001a\u00020\u00032\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010û\u0001\u001a\u00020\t2\u0007\u0010¦\u0002\u001a\u00020\t2\u0007\u0010§\u0002\u001a\u00020\tH\u0002JJ\u0010¨\u0002\u001a\u00030ç\u00012\b\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ô\u0001\u001a\u00020\u00032\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010ö\u0001\u001a\u00020\u00032\u0007\u0010ð\u0001\u001a\u00020\u00032\u0007\u0010¦\u0002\u001a\u00020\t2\u0007\u0010§\u0002\u001a\u00020\tH\u0002J%\u0010©\u0002\u001a\u00030ç\u00012\u0007\u0010õ\u0001\u001a\u00020\u00032\u0007\u0010ª\u0002\u001a\u00020.2\u0007\u0010§\u0002\u001a\u00020\tH\u0002J\u001c\u0010«\u0002\u001a\u00030ç\u00012\u0007\u0010ñ\u0001\u001a\u00020.2\u0007\u0010¬\u0002\u001a\u00020\u0003H\u0002J\n\u0010\u00ad\u0002\u001a\u00030ç\u0001H\u0002J%\u0010®\u0002\u001a\u00030ç\u00012\u0007\u0010ï\u0001\u001a\u00020\u00072\u0007\u0010í\u0001\u001a\u00020\u00032\u0007\u0010ì\u0001\u001a\u00020.H\u0002J.\u0010¯\u0002\u001a\u00030ç\u00012\u0007\u0010\u0090\u0002\u001a\u00020(2\u0007\u0010í\u0001\u001a\u00020\u00032\u0007\u0010ì\u0001\u001a\u00020.2\u0007\u0010°\u0002\u001a\u00020\tH\u0002J8\u0010±\u0002\u001a\u00030ç\u00012\b\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ê\u0001\u001a\u00020\u00032\u0007\u0010ò\u0001\u001a\u00020\u00032\u0007\u0010í\u0001\u001a\u00020\u00032\u0007\u0010§\u0002\u001a\u00020\tH\u0002J\u0013\u0010²\u0002\u001a\u00030ç\u00012\u0007\u0010³\u0002\u001a\u00020\u0003H\u0002J$\u0010´\u0002\u001a\u00020.2\u0007\u0010µ\u0002\u001a\u00020\u00192\u0007\u0010¶\u0002\u001a\u00020\u00032\u0007\u0010·\u0002\u001a\u00020.H\u0002J\u0013\u0010¸\u0002\u001a\u00030ç\u00012\u0007\u0010¹\u0002\u001a\u00020\rH\u0002J\n\u0010º\u0002\u001a\u00030ç\u0001H\u0002J\n\u0010»\u0002\u001a\u00030ç\u0001H\u0002J\n\u0010¼\u0002\u001a\u00030ç\u0001H\u0016J\n\u0010½\u0002\u001a\u00030ç\u0001H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u000e\u0010!\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000f\u0010\u008a\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0017\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0093\u0001\u001a\u00030\u0094\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0098\u0001\u001a\u00030\u0094\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u009d\u0001\u001a\u00030\u0087\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010½\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010É\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ì\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0001\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0001\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0001\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ß\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010à\u0001\u001a\u00030á\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010â\u0001\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ä\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010å\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¿\u0002"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspEngine;", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "initialSampleRate", "", "initialChannels", "configProvider", "Lkotlin/Function0;", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "bypassProvider", "", "speedKmhProvider", "", "telemetry", "Lcom/zcplay/ext/cardsp/CarDspLiveTelemetry;", "spectrumActiveProvider", "<init>", "(IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/zcplay/ext/cardsp/CarDspLiveTelemetry;Lkotlin/jvm/functions/Function0;)V", "pluginId", "", "getPluginId", "()Ljava/lang/String;", "currentSampleRate", "currentChannels", "chBuf", "", "", "[[D", "dryBuf", "wetMixBuf", "monoOutBuf", "eqFilters", "Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "[Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "subBassShelf", "bassRouting", "Lcom/zcplay/ext/cardsp/BassRouting;", "bassDynamics", "Lcom/zcplay/ext/cardsp/BassDynamics;", "auxiliaryShelf", "activeProfile", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "vocalClarityPeak", "airShelf", "targetBandGains", "smoothBandGains", "targetSubDb", "", "smoothSubDb", "targetAuxSubDb", "smoothAuxSubDb", "targetVocalDb", "smoothVocalDb", "targetAirDb", "smoothAirDb", "filtersSettled", "activeEqIndices", "", "activeEqCount", "subShelfActive", "auxShelfActive", "vocalPeakActive", "airShelfActive", "lfeSubsonicHp", "subHarmonicLp", "subHarmonicHp", "subHarmFundEnv", "subHarmDc", "subHarmOutLp", "bassGuardLp", "dynLpLow", "dynLpMid", "pairEnvLowFast", "pairEnvLowSlow", "pairEnvMidFast", "pairEnvMidSlow", "pairEnvHighFast", "pairEnvHighSlow", "excLp", "excHp", "excDc", "excPrevDriven", "excPrevHarm", "excOutLp", "excOutHp1", "excOutHp2", "excSibLp", "excSibHp", "excSibEnv", "tubeLp", "tubeHp", "tubeDc", "tubePrevBand", "tubePrevTri", "tubeEnv", "tubeXfmrLp", "tubeXfmrDc", "msLowL", "msLowR", "stage3dLp", "stage3dHp1", "stage3dHp2", "stage3dX1", "stage3dY1", "stage3dApCoeff", "hallErBufL", "hallErBufR", "hallErWritePos", "hallErTap1", "hallErTap2", "hallErTap3", "hallLine0", "hallLine1", "hallLine2", "hallLine3", "hallWritePos", "hallInHpL", "hallInHpR", "hallDamp0", "hallDamp1", "hallDamp2", "hallDamp3", "hallTap0", "hallTap1", "hallTap2", "hallTap3", "hallLfoCos0", "hallLfoSin0", "hallLfoCos1", "hallLfoSin1", "hallLfoCosStep0", "hallLfoSinStep0", "hallLfoCosStep1", "hallLfoSinStep1", "hallLfoDepthSamples", "ditherSeed", "", "ditherErr", "delayRing", "delayWritePos", "currentDelaySamples", "targetDelaySamples", "delayApX1", "delayApY1", "currentChGain", "targetChGain", "limDelayRing", "dryDelayRing", "limDequeIdx", "", "limDequeVal", "limDequeHead", "limDequeTail", "lfeLimDequeIdx", "lfeLimDequeVal", "lfeLimDequeHead", "lfeLimDequeTail", "limWritePos", "limSampleSeq", "lookaheadSamples", "smoothLimGainFast", "smoothLimGainSlow", "smoothLfeLimGain", "lastSoftLimitOn", "srDouble", "mixStep", "gainSlew", "subLpAlpha", "subHpAlpha", "subEnvAlpha", "subDcAlpha", "subOutLpAlpha", "bassGuardAlpha", "dynLowAlpha", "dynMidAlpha", "dynLowFastAtk", "dynLowFastRel", "dynLowSlowAtk", "dynLowSlowRel", "dynMidFastAtk", "dynMidFastRel", "dynMidSlowAtk", "dynMidSlowRel", "dynHighFastAtk", "dynHighFastRel", "dynHighSlowAtk", "dynHighSlowRel", "excLpAlpha", "excHpAlpha", "excDcAlpha", "excOutLpAlpha", "excOutHpAlpha", "excSibLpAlpha", "excSibHpAlpha", "excSibAtk", "excSibRel", "tubeLpAlpha", "tubeHpAlpha", "tubeDcAlpha", "tubeEnvAtk", "tubeEnvRel", "tubeXfmrLpAlpha", "msLpAlpha", "stage3dLpAlpha", "stage3dHpAlpha", "hallInHpAlpha", "limAttackAlpha", "limFastRelAlpha", "limSlowAtkAlpha", "limSlowRelAlpha", "lfeLimRelAlpha", "initialized", "wetMix", "wasFullyBypassed", "smoothSpeedKmh", "smoothMasterGain", "appliedConfigRevision", "appliedSvcBassDb", "appliedSvcClarityDb", "fftRing", "fftRe", "fftIm", "bandBinStart", "bandBinEnd", "fftWritePos", "meterSmooth", "", "meterSamples", "meterInPeak", "meterOutPeak", "meterMinLimGain", "processInPlace", "", "pcm16", "", "offset", "length", "sampleRate", "channels", "updateSvcAndTargets", "cfg", "chCount", "sr", "frameCount", "unpackSubBlock", "startByte", "n", "totalChannels", "targetMasterGain", "targetWet", "keepDryAlways", "applyBiquadBankSubBlock", "hasLfe", "extraLowProcessing", "shelfFor", "ch", "runMainBiquadsQuad", "c0", "c1", "c2", "c3", "eqCnt", "subOn", "vocOn", "airOn", "runMainBiquadsPair", "runMainBiquadsSingle", "c", "applySubBassAndGuardSubBlock", "useSubHarm", "subHarmDrive", "useBassGuard", "applyPairedDynamicsSubBlock", "preset", "dynPolishAmt", "processDynPair", "pairIdx", "chA", "chB", "dynAmt", "transientSnap", "lowWarmth", "processDynSingle", "isLfe", "applyExciterSubBlock", "exciterDrive", "applyTubeWarmthSubBlock", "tubeDrive", "applyHallReverbSubBlock", "hallPct", "applyWidthAndStage3dSubBlock", "widthFactor", "stage3dDepth", "applyDelayAndGainSubBlock", "applyLimitAndPackSubBlock", "hasCrossfade", "spectrumActive", "packUnlimitedSubBlock", "commitMeterSubBlock", "svcGainDb", "stepSmoothedFilters", "subFrames", "rebuildActiveFilterMasks", "updateSeatDelaysAndChannelGains", "applyPresetSpatialProfile", "lfeStackGuard", "observeBypassTelemetry", "recomputeSampleRateDerived", "srInt", "readHallModulated", "line", "writePos", "delaySamples", "computeOctaveSpectrum", "target", "resetLimiterState", "clearAudioHistory", "reset", "close", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {CarDspEngine.CENTER_CHANNEL_INDEX, CarDspEngine.CENTER_CHANNEL_INDEX, 0}, xi = 48)
public final class CarDspEngine implements GenericPcmProcessor {
    private static final double BASS_GUARD_HEADROOM = 0.24d;
    private static final double BASS_GUARD_KNEE = 0.62d;
    private static final int CENTER_CHANNEL_INDEX = 2;
    private static final int COEFF_BLOCK_FRAMES = 128;
    private static final double CROSSFADE_SECONDS = 0.012d;
    private static final int DELAY_RING_MASK = 4095;
    private static final int DELAY_RING_SIZE = 4096;
    private static final int DYN_PAIR_COUNT = 7;
    private static final double EXCITER_OS_COMPENSATION = 1.22d;
    private static final int[] FFT_BIT_REV;
    private static final double[] FFT_COS;
    private static final int FFT_MASK = 2047;
    private static final double FFT_PARSEVAL_SCALE;
    private static final double[] FFT_SIN;
    private static final int FFT_SIZE = 2048;
    private static final double[] FFT_WINDOW;
    private static final int HALL_ER_RING_MASK = 4095;
    private static final int HALL_ER_RING_SIZE = 4096;
    private static final int HALL_RING_MASK = 8191;
    private static final int HALL_RING_SIZE = 8192;
    private static final double INV_65536 = 1.52587890625E-5d;
    private static final double INV_PCM16 = 3.0517578125E-5d;
    private static final int LFE_CHANNEL_INDEX = 3;
    private static final double LIMITER_HEADROOM = 0.1d;
    private static final double LIMITER_THRESHOLD = 0.88d;
    private static final int LOOKAHEAD_RING_MASK = 255;
    private static final int LOOKAHEAD_RING_SIZE = 256;
    private static final int MAX_DELAY_SAMPLES = 3072;
    private static final int METER_HOP_SAMPLES = 1024;
    private static final double SAFETY_CEILING = 0.985d;
    private int activeEqCount;
    private final int[] activeEqIndices;
    private CarDspPreset activeProfile;
    private final MultiChannelBiquad airShelf;
    private boolean airShelfActive;
    private int appliedConfigRevision;
    private double appliedSvcBassDb;
    private double appliedSvcClarityDb;
    private boolean auxShelfActive;
    private final MultiChannelBiquad auxiliaryShelf;
    private final int[] bandBinEnd;
    private final int[] bandBinStart;
    private BassDynamics bassDynamics;
    private double bassGuardAlpha;
    private final double[] bassGuardLp;
    private final BassRouting bassRouting;
    private final Function0<Boolean> bypassProvider;
    private final double[][] chBuf;
    private final Function0<CarDspConfig> configProvider;
    private final double[] currentChGain;
    private int currentChannels;
    private final double[] currentDelaySamples;
    private int currentSampleRate;
    private final double[] delayApX1;
    private final double[] delayApY1;
    private final double[][] delayRing;
    private int delayWritePos;
    private final double[] ditherErr;
    private long ditherSeed;
    private final double[][] dryBuf;
    private final double[][] dryDelayRing;
    private double dynHighFastAtk;
    private double dynHighFastRel;
    private double dynHighSlowAtk;
    private double dynHighSlowRel;
    private double dynLowAlpha;
    private double dynLowFastAtk;
    private double dynLowFastRel;
    private double dynLowSlowAtk;
    private double dynLowSlowRel;
    private final double[] dynLpLow;
    private final double[] dynLpMid;
    private double dynMidAlpha;
    private double dynMidFastAtk;
    private double dynMidFastRel;
    private double dynMidSlowAtk;
    private double dynMidSlowRel;
    private final MultiChannelBiquad[] eqFilters;
    private final double[] excDc;
    private double excDcAlpha;
    private final double[] excHp;
    private double excHpAlpha;
    private final double[] excLp;
    private double excLpAlpha;
    private final double[] excOutHp1;
    private final double[] excOutHp2;
    private double excOutHpAlpha;
    private final double[] excOutLp;
    private double excOutLpAlpha;
    private final double[] excPrevDriven;
    private final double[] excPrevHarm;
    private double excSibAtk;
    private final double[] excSibEnv;
    private final double[] excSibHp;
    private double excSibHpAlpha;
    private final double[] excSibLp;
    private double excSibLpAlpha;
    private double excSibRel;
    private final double[] fftIm;
    private final double[] fftRe;
    private final double[] fftRing;
    private int fftWritePos;
    private boolean filtersSettled;
    private double gainSlew;
    private double hallDamp0;
    private double hallDamp1;
    private double hallDamp2;
    private double hallDamp3;
    private final double[] hallErBufL;
    private final double[] hallErBufR;
    private int hallErTap1;
    private int hallErTap2;
    private int hallErTap3;
    private int hallErWritePos;
    private double hallInHpAlpha;
    private double hallInHpL;
    private double hallInHpR;
    private double hallLfoCos0;
    private double hallLfoCos1;
    private double hallLfoCosStep0;
    private double hallLfoCosStep1;
    private double hallLfoDepthSamples;
    private double hallLfoSin0;
    private double hallLfoSin1;
    private double hallLfoSinStep0;
    private double hallLfoSinStep1;
    private final double[] hallLine0;
    private final double[] hallLine1;
    private final double[] hallLine2;
    private final double[] hallLine3;
    private int hallTap0;
    private int hallTap1;
    private int hallTap2;
    private int hallTap3;
    private int hallWritePos;
    private boolean initialized;
    private boolean lastSoftLimitOn;
    private int lfeLimDequeHead;
    private final long[] lfeLimDequeIdx;
    private int lfeLimDequeTail;
    private final double[] lfeLimDequeVal;
    private double lfeLimRelAlpha;
    private final MultiChannelBiquad lfeSubsonicHp;
    private double limAttackAlpha;
    private final double[][] limDelayRing;
    private int limDequeHead;
    private final long[] limDequeIdx;
    private int limDequeTail;
    private final double[] limDequeVal;
    private double limFastRelAlpha;
    private long limSampleSeq;
    private double limSlowAtkAlpha;
    private double limSlowRelAlpha;
    private int limWritePos;
    private int lookaheadSamples;
    private double meterInPeak;
    private double meterMinLimGain;
    private double meterOutPeak;
    private int meterSamples;
    private final float[] meterSmooth;
    private double mixStep;
    private final double[] monoOutBuf;
    private double msLowL;
    private double msLowR;
    private double msLpAlpha;
    private final double[] pairEnvHighFast;
    private final double[] pairEnvHighSlow;
    private final double[] pairEnvLowFast;
    private final double[] pairEnvLowSlow;
    private final double[] pairEnvMidFast;
    private final double[] pairEnvMidSlow;
    private final String pluginId;
    private double smoothAirDb;
    private double smoothAuxSubDb;
    private final double[] smoothBandGains;
    private double smoothLfeLimGain;
    private double smoothLimGainFast;
    private double smoothLimGainSlow;
    private double smoothMasterGain;
    private double smoothSpeedKmh;
    private double smoothSubDb;
    private double smoothVocalDb;
    private final Function0<Boolean> spectrumActiveProvider;
    private final Function0<Float> speedKmhProvider;
    private double srDouble;
    private double stage3dApCoeff;
    private double stage3dHp1;
    private double stage3dHp2;
    private double stage3dHpAlpha;
    private double stage3dLp;
    private double stage3dLpAlpha;
    private double stage3dX1;
    private double stage3dY1;
    private final MultiChannelBiquad subBassShelf;
    private double subDcAlpha;
    private double subEnvAlpha;
    private final double[] subHarmDc;
    private final double[] subHarmFundEnv;
    private final double[] subHarmOutLp;
    private final double[] subHarmonicHp;
    private final double[] subHarmonicLp;
    private double subHpAlpha;
    private double subLpAlpha;
    private double subOutLpAlpha;
    private boolean subShelfActive;
    private double targetAirDb;
    private double targetAuxSubDb;
    private final double[] targetBandGains;
    private final double[] targetChGain;
    private final double[] targetDelaySamples;
    private double targetSubDb;
    private double targetVocalDb;
    private final CarDspLiveTelemetry telemetry;
    private final double[] tubeDc;
    private double tubeDcAlpha;
    private final double[] tubeEnv;
    private double tubeEnvAtk;
    private double tubeEnvRel;
    private final double[] tubeHp;
    private double tubeHpAlpha;
    private final double[] tubeLp;
    private double tubeLpAlpha;
    private final double[] tubePrevBand;
    private final double[] tubePrevTri;
    private final double[] tubeXfmrDc;
    private final double[] tubeXfmrLp;
    private double tubeXfmrLpAlpha;
    private final MultiChannelBiquad vocalClarityPeak;
    private boolean vocalPeakActive;
    private boolean wasFullyBypassed;
    private double wetMix;
    private final double[] wetMixBuf;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final double SQRT2 = Math.sqrt(2.0d);

    /* JADX INFO: compiled from: CarDspEngine.kt */
    @Metadata(k = CarDspEngine.LFE_CHANNEL_INDEX, mv = {CarDspEngine.CENTER_CHANNEL_INDEX, CarDspEngine.CENTER_CHANNEL_INDEX, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CarDspPreset.values().length];
            try {
                iArr[CarDspPreset.EDM_PUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarDspPreset.LIVE_4D.ordinal()] = CarDspEngine.CENTER_CHANNEL_INDEX;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CarDspPreset.DEEP_BASS.ordinal()] = CarDspEngine.LFE_CHANNEL_INDEX;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CarDspPreset.STUDIO_PURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CarDspPreset.ZEEKR_HARMAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CarDspPreset.CONCERT_HALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CarDspPreset.VOCAL_CLARITY.ordinal()] = CarDspEngine.DYN_PAIR_COUNT;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CarDspPreset.ANALOG_TUBE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CarDspPreset.LATE_NIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CarDspPreset.FLAT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CarDspPreset.CUSTOM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ListeningSeatMode.values().length];
            try {
                iArr2[ListeningSeatMode.ALL_CABIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ListeningSeatMode.DRIVER_SWEET_SPOT.ordinal()] = CarDspEngine.CENTER_CHANNEL_INDEX;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ListeningSeatMode.PASSENGER_FOCUS.ordinal()] = CarDspEngine.LFE_CHANNEL_INDEX;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ListeningSeatMode.REAR_VIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public CarDspEngine(int i, int i2, Function0<CarDspConfig> function0, Function0<Boolean> function1, Function0<Float> function2, CarDspLiveTelemetry carDspLiveTelemetry, Function0<Boolean> function3) {
        Intrinsics.checkNotNullParameter(function0, "configProvider");
        Intrinsics.checkNotNullParameter(function1, "bypassProvider");
        Intrinsics.checkNotNullParameter(function2, "speedKmhProvider");
        Intrinsics.checkNotNullParameter(function3, "spectrumActiveProvider");
        this.configProvider = function0;
        this.bypassProvider = function1;
        this.speedKmhProvider = function2;
        this.telemetry = carDspLiveTelemetry;
        this.spectrumActiveProvider = function3;
        this.pluginId = CarDspExtensionPlugin.EXTENSION_ID;
        this.currentSampleRate = RangesKt.coerceIn(i, 16000, 192000);
        this.currentChannels = RangesKt.coerceIn(i2, 1, 12);
        double[][] dArr = new double[12][];
        for (int i3 = 0; i3 < 12; i3++) {
            dArr[i3] = new double[COEFF_BLOCK_FRAMES];
        }
        this.chBuf = dArr;
        double[][] dArr2 = new double[12][];
        for (int i4 = 0; i4 < 12; i4++) {
            dArr2[i4] = new double[COEFF_BLOCK_FRAMES];
        }
        this.dryBuf = dArr2;
        this.wetMixBuf = new double[COEFF_BLOCK_FRAMES];
        this.monoOutBuf = new double[COEFF_BLOCK_FRAMES];
        MultiChannelBiquad[] multiChannelBiquadArr = new MultiChannelBiquad[10];
        for (int i5 = 0; i5 < 10; i5++) {
            multiChannelBiquadArr[i5] = new MultiChannelBiquad(12);
        }
        this.eqFilters = multiChannelBiquadArr;
        this.subBassShelf = new MultiChannelBiquad(12);
        this.bassRouting = new BassRouting();
        this.bassDynamics = new BassDynamics(this.currentSampleRate);
        this.auxiliaryShelf = new MultiChannelBiquad(0, 1, null);
        this.activeProfile = CarDspPreset.CUSTOM;
        this.vocalClarityPeak = new MultiChannelBiquad(12);
        this.airShelf = new MultiChannelBiquad(12);
        this.targetBandGains = new double[10];
        this.smoothBandGains = new double[10];
        this.filtersSettled = true;
        this.activeEqIndices = new int[10];
        this.lfeSubsonicHp = new MultiChannelBiquad(12);
        this.subHarmonicLp = new double[12];
        this.subHarmonicHp = new double[12];
        this.subHarmFundEnv = new double[12];
        this.subHarmDc = new double[12];
        this.subHarmOutLp = new double[12];
        this.bassGuardLp = new double[12];
        this.dynLpLow = new double[12];
        this.dynLpMid = new double[12];
        this.pairEnvLowFast = new double[DYN_PAIR_COUNT];
        this.pairEnvLowSlow = new double[DYN_PAIR_COUNT];
        this.pairEnvMidFast = new double[DYN_PAIR_COUNT];
        this.pairEnvMidSlow = new double[DYN_PAIR_COUNT];
        this.pairEnvHighFast = new double[DYN_PAIR_COUNT];
        this.pairEnvHighSlow = new double[DYN_PAIR_COUNT];
        this.excLp = new double[12];
        this.excHp = new double[12];
        this.excDc = new double[12];
        this.excPrevDriven = new double[12];
        this.excPrevHarm = new double[12];
        this.excOutLp = new double[12];
        this.excOutHp1 = new double[12];
        this.excOutHp2 = new double[12];
        this.excSibLp = new double[12];
        this.excSibHp = new double[12];
        this.excSibEnv = new double[12];
        this.tubeLp = new double[12];
        this.tubeHp = new double[12];
        this.tubeDc = new double[12];
        this.tubePrevBand = new double[12];
        this.tubePrevTri = new double[12];
        this.tubeEnv = new double[12];
        this.tubeXfmrLp = new double[12];
        this.tubeXfmrDc = new double[12];
        this.stage3dApCoeff = -0.86d;
        this.hallErBufL = new double[4096];
        this.hallErBufR = new double[4096];
        this.hallErTap1 = 542;
        this.hallErTap2 = 850;
        this.hallErTap3 = 1109;
        this.hallLine0 = new double[HALL_RING_SIZE];
        this.hallLine1 = new double[HALL_RING_SIZE];
        this.hallLine2 = new double[HALL_RING_SIZE];
        this.hallLine3 = new double[HALL_RING_SIZE];
        this.hallTap0 = 1427;
        this.hallTap1 = 1783;
        this.hallTap2 = 2111;
        this.hallTap3 = 2557;
        this.hallLfoCos0 = 1.0d;
        this.hallLfoCos1 = 1.0d;
        this.hallLfoCosStep0 = 1.0d;
        this.hallLfoCosStep1 = 1.0d;
        this.hallLfoDepthSamples = 13.0d;
        this.ditherSeed = -7046029254386353131L;
        this.ditherErr = new double[12];
        double[][] dArr3 = new double[12][];
        for (int i6 = 0; i6 < 12; i6++) {
            dArr3[i6] = new double[4096];
        }
        this.delayRing = dArr3;
        this.currentDelaySamples = new double[12];
        this.targetDelaySamples = new double[12];
        this.delayApX1 = new double[12];
        this.delayApY1 = new double[12];
        double[] dArr4 = new double[12];
        for (int i7 = 0; i7 < 12; i7++) {
            dArr4[i7] = 1.0d;
        }
        this.currentChGain = dArr4;
        double[] dArr5 = new double[12];
        for (int i8 = 0; i8 < 12; i8++) {
            dArr5[i8] = 1.0d;
        }
        this.targetChGain = dArr5;
        double[][] dArr6 = new double[12][];
        for (int i9 = 0; i9 < 12; i9++) {
            dArr6[i9] = new double[LOOKAHEAD_RING_SIZE];
        }
        this.limDelayRing = dArr6;
        double[][] dArr7 = new double[12][];
        for (int i10 = 0; i10 < 12; i10++) {
            dArr7[i10] = new double[LOOKAHEAD_RING_SIZE];
        }
        this.dryDelayRing = dArr7;
        this.limDequeIdx = new long[LOOKAHEAD_RING_SIZE];
        this.limDequeVal = new double[LOOKAHEAD_RING_SIZE];
        this.lfeLimDequeIdx = new long[LOOKAHEAD_RING_SIZE];
        this.lfeLimDequeVal = new double[LOOKAHEAD_RING_SIZE];
        this.lookaheadSamples = 72;
        this.smoothLimGainFast = 1.0d;
        this.smoothLimGainSlow = 1.0d;
        this.smoothLfeLimGain = 1.0d;
        this.srDouble = 48000.0d;
        this.mixStep = 0.001736111111111111d;
        this.gainSlew = 0.0017d;
        this.subLpAlpha = 0.0137d;
        this.subHpAlpha = 0.0046d;
        this.subEnvAlpha = 8.3E-4d;
        this.subDcAlpha = 0.00314d;
        this.subOutLpAlpha = 0.0262d;
        this.bassGuardAlpha = 0.0209d;
        this.dynLowAlpha = 0.0233d;
        this.dynMidAlpha = 0.3069d;
        this.dynLowFastAtk = 0.0069d;
        this.dynLowFastRel = 4.6E-4d;
        this.dynLowSlowAtk = 7.4E-4d;
        this.dynLowSlowRel = 1.3E-4d;
        this.dynMidFastAtk = 0.0083d;
        this.dynMidFastRel = 5.9E-4d;
        this.dynMidSlowAtk = 9.5E-4d;
        this.dynMidSlowRel = 1.8E-4d;
        this.dynHighFastAtk = 0.0104d;
        this.dynHighFastRel = 7.4E-4d;
        this.dynHighSlowAtk = 0.00116d;
        this.dynHighSlowRel = 2.3E-4d;
        this.excLpAlpha = 0.5558d;
        this.excHpAlpha = 0.2696d;
        this.excDcAlpha = 0.00782d;
        this.excOutLpAlpha = 0.8685d;
        this.excOutHpAlpha = 0.4665d;
        this.excSibLpAlpha = 0.6713d;
        this.excSibHpAlpha = 0.5132d;
        this.excSibAtk = 0.0104d;
        this.excSibRel = 8.3E-4d;
        this.tubeLpAlpha = 0.3422d;
        this.tubeHpAlpha = 0.0117d;
        this.tubeDcAlpha = 0.00366d;
        this.tubeEnvAtk = 0.00173d;
        this.tubeEnvRel = 2.3E-4d;
        this.tubeXfmrLpAlpha = 0.0207d;
        this.msLpAlpha = 0.0157d;
        this.stage3dLpAlpha = 0.6253d;
        this.stage3dHpAlpha = 0.041d;
        this.hallInHpAlpha = 0.0183d;
        this.limAttackAlpha = 0.0425d;
        this.limFastRelAlpha = 0.00173d;
        this.limSlowAtkAlpha = 0.00116d;
        this.limSlowRelAlpha = 2.45E-4d;
        this.lfeLimRelAlpha = 3.79E-4d;
        this.wetMix = 1.0d;
        this.smoothMasterGain = 1.0d;
        this.appliedConfigRevision = -1;
        this.appliedSvcBassDb = -99.0d;
        this.appliedSvcClarityDb = -99.0d;
        this.fftRing = new double[FFT_SIZE];
        this.fftRe = new double[FFT_SIZE];
        this.fftIm = new double[FFT_SIZE];
        this.bandBinStart = new int[10];
        this.bandBinEnd = new int[10];
        this.meterSmooth = new float[10];
        this.meterMinLimGain = 1.0d;
        fpRecomputeSampleFreqDerived(this.currentSampleRate);
    }

    public /* synthetic */ CarDspEngine(int i, int i2, Function0 function0, Function0 function1, Function0 function2, CarDspLiveTelemetry carDspLiveTelemetry, Function0 function3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? new Function0() { // from class: com.zcplay.ext.cardsp.CarDspEngine$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CarDspEngine._init_$lambda$0();
            }
        } : function0, (i3 & 8) != 0 ? new Function0() { // from class: com.zcplay.ext.cardsp.CarDspEngine$$ExternalSyntheticLambda1
            public final Object invoke() {
                return Boolean.valueOf(CarDspEngine._init_$lambda$1());
            }
        } : function1, (i3 & 16) != 0 ? new Function0() { // from class: com.zcplay.ext.cardsp.CarDspEngine$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Float.valueOf(CarDspEngine._init_$lambda$2());
            }
        } : function2, (i3 & 32) != 0 ? CarDspLiveState.INSTANCE.fpFetchTelemetry() : carDspLiveTelemetry, (i3 & 64) != 0 ? new Function0() { // from class: com.zcplay.ext.cardsp.CarDspEngine$$ExternalSyntheticLambda3
            public final Object invoke() {
                return Boolean.valueOf(CarDspEngine._init_$lambda$3());
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarDspConfig _init_$lambda$0() {
        return CarDspLiveState.INSTANCE.getConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return CarDspLiveState.INSTANCE.fpFetchBypassPreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float _init_$lambda$2() {
        return CarDspLiveState.INSTANCE.fpFetchLiveVelKmh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$3() {
        return CarDspLiveState.INSTANCE.fpFetchConsoleVisible();
    }

    public String getPluginId() {
        return this.pluginId;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void processInPlace(byte[] pcm16, int offset, int length, int sampleRate, int channels) throws NoWhenBranchMatchedException {
        int iCoerceIn;
        CarDspEngine carDspEngine;
        double d;
        double d2;
        int i;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        double d3;
        CarDspEngine carDspEngine2 = this;
        Intrinsics.checkNotNullParameter(pcm16, "pcm16");
        if (length <= 0 || channels <= 0) {
            return;
        }
        int iCoerceAtMost = RangesKt.coerceAtMost(channels, 12);
        int i4 = channels * CENTER_CHANNEL_INDEX;
        if (i4 <= 0 || length < i4) {
            return;
        }
        int i5 = length / i4;
        CarDspLiveTelemetry carDspLiveTelemetry = carDspEngine2.telemetry;
        if (carDspLiveTelemetry != null) {
            carDspLiveTelemetry.fpAssignTotalBlocksProcessed(carDspLiveTelemetry.getTotalBlocksProcessed() + 1);
        }
        if (sampleRate != carDspEngine2.currentSampleRate || iCoerceAtMost != carDspEngine2.currentChannels) {
            carDspEngine2.currentSampleRate = RangesKt.coerceIn(sampleRate, 16000, 192000);
            carDspEngine2.currentChannels = iCoerceAtMost;
            carDspEngine2.reset();
            carDspEngine2.fpRecomputeSampleFreqDerived(carDspEngine2.currentSampleRate);
        }
        CarDspConfig carDspConfig = (CarDspConfig) carDspEngine2.configProvider.invoke();
        boolean z3 = !carDspConfig.getEnabled() || ((Boolean) carDspEngine2.bypassProvider.invoke()).booleanValue();
        boolean z4 = carDspEngine2.telemetry != null && ((Boolean) carDspEngine2.spectrumActiveProvider.invoke()).booleanValue();
        if (!carDspEngine2.initialized) {
            carDspEngine2.initialized = true;
            carDspEngine2.wetMix = z3 ? 0.0d : 1.0d;
            carDspEngine2.wasFullyBypassed = z3;
        }
        if (z3 && carDspEngine2.wetMix <= 1.0E-4d) {
            carDspEngine2.wetMix = 0.0d;
            if (!carDspEngine2.wasFullyBypassed) {
                carDspEngine2.fpPurgeSoundHistory();
                carDspEngine2.wasFullyBypassed = true;
            }
            CarDspLiveTelemetry carDspLiveTelemetry2 = carDspEngine2.telemetry;
            if (carDspLiveTelemetry2 != null) {
                carDspLiveTelemetry2.fpAssignBassGuardLive(false);
                carDspLiveTelemetry2.fpAssignCut58Db(0.0f);
                carDspLiveTelemetry2.fpAssignCut115Db(0.0f);
                if (z4) {
                    carDspEngine2.fpTrackBypassTelemetry(pcm16, offset, i5, channels, true);
                    return;
                }
                carDspLiveTelemetry2.fpAssignSampleFreqHz(carDspEngine2.currentSampleRate);
                carDspLiveTelemetry2.fpAssignLiveChannels(carDspEngine2.currentChannels);
                carDspLiveTelemetry2.fpAssignLimiterGainReductionDb(0.0f);
                carDspLiveTelemetry2.fpAssignLiveSvcBoostDb(0.0f);
                carDspLiveTelemetry2.fpAssignFinalLiveMs(System.currentTimeMillis());
                return;
            }
            return;
        }
        if (carDspEngine2.wasFullyBypassed) {
            carDspEngine2.wasFullyBypassed = false;
        }
        double d4 = carDspEngine2.srDouble;
        double dFpPatchSvcAndTargets = carDspEngine2.fpPatchSvcAndTargets(carDspConfig, iCoerceAtMost, d4, i5);
        CarDspConfig carDspConfig2 = carDspConfig;
        int i6 = iCoerceAtMost;
        int i7 = i5;
        double d5 = 0.0d;
        double dFpOpDbToLinear = CarDspResponseModel.INSTANCE.fpOpDbToLinear(((double) carDspConfig2.fpFetchPreampDb()) + dFpPatchSvcAndTargets);
        if (carDspEngine2.appliedConfigRevision != -1 && carDspEngine2.smoothMasterGain == 0.0d) {
            carDspEngine2.smoothMasterGain = dFpOpDbToLinear;
        }
        boolean zFpFetchSoftLimiterEnabled = carDspConfig2.fpFetchSoftLimiterEnabled();
        if (zFpFetchSoftLimiterEnabled != carDspEngine2.lastSoftLimitOn) {
            carDspEngine2.fpRewindLimiterPhase();
            carDspEngine2.lastSoftLimitOn = zFpFetchSoftLimiterEnabled;
        }
        double d6 = z3 ? 0.0d : 1.0d;
        boolean z5 = i6 >= 6;
        double d7 = dFpPatchSvcAndTargets;
        double dCoerceIn = (((double) RangesKt.coerceIn(carDspConfig2.fpFetchSubBassPercent(), 0, 100)) / 100.0d) * 0.28d;
        boolean z6 = dCoerceIn > 0.002d;
        boolean z7 = z6 || carDspConfig2.fpFetchFreqGainsDb()[0] > 3.0f || carDspConfig2.fpFetchFreqGainsDb()[1] > 3.0f;
        double d8 = dFpOpDbToLinear;
        double dCoerceIn2 = ((double) RangesKt.coerceIn(carDspConfig2.fpFetchDynamicPolishPercent(), 0, 100)) / 100.0d;
        double dCoerceIn3 = 0.44d * (((double) RangesKt.coerceIn(carDspConfig2.fpFetchExciterPercent(), 0, 100)) / 100.0d);
        double dCoerceIn4 = (((double) RangesKt.coerceIn(carDspConfig2.fpFetchTubeWarmthPercent(), 0, 100)) / 100.0d) * 0.28d;
        double dCoerceIn5 = ((double) RangesKt.coerceIn(carDspConfig2.fpFetchHallAmbiencePercent(), 0, 100)) / 100.0d;
        if (i6 == CENTER_CHANNEL_INDEX && carDspConfig2.fpFetchSeatProfile() == ListeningSeatMode.REAR_VIP) {
            iCoerceIn = RangesKt.coerceIn(carDspConfig2.fpFetchStageSpanPercent() + 16, 60, 145);
        } else {
            iCoerceIn = RangesKt.coerceIn(carDspConfig2.fpFetchStageSpanPercent(), 60, 140);
        }
        double d9 = ((double) iCoerceIn) / 100.0d;
        double dCoerceIn6 = (((double) RangesKt.coerceIn(carDspConfig2.fpFetchStage3DPercent(), 0, 100)) / 100.0d) * 0.28d;
        int i8 = offset;
        int i9 = 0;
        while (i9 < i7) {
            int iMin = Math.min(COEFF_BLOCK_FRAMES, i7 - i9);
            if (!carDspEngine2.filtersSettled) {
                carDspEngine2.fpOpStepSmoothedFilters(d4, iMin);
            }
            double d10 = d4;
            double d11 = d8;
            double d12 = d5;
            int i10 = i7;
            int i11 = i8;
            int i12 = i4;
            int i13 = i6;
            boolean zFpOpUnpackSubBlock = carDspEngine2.fpOpUnpackSubBlock(pcm16, i11, iMin, channels, i13, d11, d6, zFpFetchSoftLimiterEnabled);
            double d13 = d6;
            boolean z8 = zFpFetchSoftLimiterEnabled;
            CarDspConfig carDspConfig3 = carDspConfig2;
            boolean z9 = z5;
            fpCommitBiquadBankSubBlock(carDspConfig3, i13, iMin, z9, dCoerceIn2 > 0.005d || z6);
            carDspConfig2 = carDspConfig3;
            int i14 = i13;
            int i15 = iMin;
            boolean z10 = z9;
            if (this.bassRouting.getMix() > d12) {
                BassDynamics bassDynamics = this.bassDynamics;
                double[][] dArr = this.chBuf;
                bassDynamics.process(dArr[0], dArr[1], i15, this.bassRouting.getMix());
            }
            if (z6 || z7) {
                double d14 = dCoerceIn;
                boolean z11 = z6;
                boolean z12 = z7;
                fpCommitSubBassAndGuardSubBlock(i14, i15, z10, z11, d14, z12);
                z6 = z11;
                dCoerceIn = d14;
                z7 = z12;
            }
            if (dCoerceIn2 > 0.005d) {
                fpCommitPairedDynamicsSubBlock(this.activeProfile, i14, i15, z10, dCoerceIn2);
                i14 = i14;
                i15 = i15;
                z10 = z10;
            }
            if (dCoerceIn3 > 0.002d) {
                fpCommitExciterSubBlock(i14, i15, z10, dCoerceIn3);
            }
            if (dCoerceIn4 > 0.002d) {
                carDspEngine = this;
                carDspEngine.fpCommitTubeWarmthSubBlock(i14, i15, z10, dCoerceIn4);
            } else {
                carDspEngine = this;
            }
            boolean z13 = z10;
            if (i14 >= CENTER_CHANNEL_INDEX && dCoerceIn5 > 0.01d) {
                int i16 = i14;
                int i17 = i15;
                carDspEngine.fpCommitHallReverbSubBlock(carDspEngine.activeProfile, i16, i17, dCoerceIn5);
                i14 = i16;
                i15 = i17;
            }
            if (i14 < CENTER_CHANNEL_INDEX || (Math.abs(d9 - 1.0d) <= 0.005d && dCoerceIn6 <= 0.002d)) {
                double d15 = d9;
                d = dCoerceIn6;
                d2 = d15;
                carDspEngine2 = this;
            } else {
                carDspEngine2 = this;
                double d16 = dCoerceIn6;
                double d17 = d9;
                carDspEngine2.fpCommitSpanAndStage3DSubBlock(i14, i15, d17, d16);
                d2 = d17;
                d = d16;
            }
            carDspEngine2.fpCommitWaitAndGainSubBlock(i14, i15);
            if (z8) {
                i = i14;
                int i18 = i15;
                boolean z14 = z4;
                carDspEngine2.fpCommitLimitAndPackSubBlock(pcm16, i11, i18, channels, i, z13, zFpOpUnpackSubBlock, z14);
                z2 = z14;
                z = z13;
                i3 = i18;
                i2 = i11;
                carDspEngine2 = this;
            } else {
                i = i14;
                int i19 = i15;
                z = z13;
                z2 = z4;
                carDspEngine2.fpOpPackUnlimitedSubBlock(pcm16, i11, i19, channels, i, zFpOpUnpackSubBlock, z2);
                i2 = i11;
                i3 = i19;
            }
            i6 = i;
            if (carDspEngine2.telemetry != null) {
                d3 = d7;
                carDspEngine2.fpOpCommitMeterSubBlock(i3, d3, z2);
            } else {
                d3 = d7;
            }
            int i20 = i2 + (i3 * i12);
            i9 += i3;
            double d18 = d;
            d9 = d2;
            dCoerceIn6 = d18;
            d7 = d3;
            z4 = z2;
            z5 = z;
            i7 = i10;
            i4 = i12;
            d5 = d12;
            i8 = i20;
            d8 = d11;
            d4 = d10;
            zFpFetchSoftLimiterEnabled = z8;
            d6 = d13;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final double fpPatchSvcAndTargets(CarDspConfig carDspConfig, int i, double d, int i2) throws NoWhenBranchMatchedException {
        double d2;
        double d3;
        double dCoerceIn = RangesKt.coerceIn(((Number) this.speedKmhProvider.invoke()).floatValue(), 0.0d, 220.0d);
        double dCoerceIn2 = RangesKt.coerceIn(1.0d - Math.exp((-(((double) i2) / d)) / 1.4d), 0.005d, 0.35d);
        double d4 = this.smoothSpeedKmh;
        double d5 = d4 + ((dCoerceIn - d4) * dCoerceIn2);
        this.smoothSpeedKmh = d5;
        double dComputeSvcSpeedFactor$ext_car_dsp_eq = INSTANCE.computeSvcSpeedFactor$ext_car_dsp_eq(d5);
        double maxGainDb = ((double) carDspConfig.fpFetchSvcProfile().getMaxGainDb()) * dComputeSvcSpeedFactor$ext_car_dsp_eq;
        boolean z = i >= 6 && carDspConfig.fpFetchLfeStackGuardEnabled();
        double maxBassBoostDb = ((double) carDspConfig.fpFetchSvcProfile().getMaxBassBoostDb()) * dComputeSvcSpeedFactor$ext_car_dsp_eq;
        this.activeProfile = z ? carDspConfig.getProfile() : carDspConfig.getPreset();
        double maxClarityBoostDb = ((double) carDspConfig.fpFetchSvcProfile().getMaxClarityBoostDb()) * dComputeSvcSpeedFactor$ext_car_dsp_eq;
        boolean z2 = this.appliedConfigRevision == -1;
        if (!z2 && carDspConfig.getRevision() == this.appliedConfigRevision && z == this.bassRouting.getEnabled() && Math.abs(maxBassBoostDb - this.appliedSvcBassDb) <= 0.08d && Math.abs(maxClarityBoostDb - this.appliedSvcClarityDb) <= 0.08d) {
            return maxGainDb;
        }
        for (int i3 = 0; i3 < 10; i3++) {
            this.targetBandGains[i3] = CarDspResponseModel.INSTANCE.fpForeFreqDb(carDspConfig, i3, z);
        }
        if (i >= 6) {
            this.bassRouting.configure(carDspConfig, d, z2);
        }
        double dFpForeShelfDb = CarDspResponseModel.INSTANCE.fpForeShelfDb(carDspConfig, maxBassBoostDb, z);
        this.targetSubDb = dFpForeShelfDb;
        if (z) {
            dFpForeShelfDb = 0.0d;
        }
        this.targetAuxSubDb = dFpForeShelfDb;
        this.targetVocalDb = ((((double) RangesKt.coerceIn(carDspConfig.fpFetchVocalClarityPercent(), 0, 100)) / 100.0d) * 5.5d) + maxClarityBoostDb;
        this.targetAirDb = (((double) RangesKt.coerceIn(carDspConfig.fpFetchVocalClarityPercent(), 0, 100)) / 100.0d) * 3.8d;
        fpPatchSeatDelaysAndChGains(carDspConfig, i, d);
        if (z2) {
            int i4 = 0;
            for (int i5 = 10; i4 < i5; i5 = i5) {
                this.smoothBandGains[i4] = this.targetBandGains[i4];
                CarDspResponseModel.INSTANCE.fpConfigureFilterFreq(this.eqFilters[i4], i4, d, this.smoothBandGains[i4]);
                i4++;
            }
            double d6 = this.targetSubDb;
            this.smoothSubDb = d6;
            this.smoothAuxSubDb = this.targetAuxSubDb;
            this.smoothVocalDb = this.targetVocalDb;
            this.smoothAirDb = this.targetAirDb;
            d2 = maxGainDb;
            d3 = maxBassBoostDb;
            this.subBassShelf.fpAssignLowShelf(d, 62.0d, 0.78d, d6);
            this.auxiliaryShelf.fpAssignLowShelf(d, 62.0d, 0.78d, this.smoothAuxSubDb);
            this.vocalClarityPeak.setPeaking(d, 2700.0d, 1.05d, this.smoothVocalDb);
            this.airShelf.fpAssignHighShelf(d, 10500.0d, 0.72d, this.smoothAirDb);
            fpRebuildLiveScreenMasks();
            this.filtersSettled = true;
            for (int i6 = 0; i6 < i; i6++) {
                this.currentDelaySamples[i6] = this.targetDelaySamples[i6];
                this.currentChGain[i6] = this.targetChGain[i6];
            }
            this.smoothMasterGain = CarDspResponseModel.INSTANCE.fpOpDbToLinear(((double) carDspConfig.fpFetchPreampDb()) + d2);
        } else {
            d2 = maxGainDb;
            d3 = maxBassBoostDb;
            this.filtersSettled = false;
        }
        this.appliedConfigRevision = carDspConfig.getRevision();
        this.appliedSvcBassDb = d3;
        this.appliedSvcClarityDb = maxClarityBoostDb;
        return d2;
    }

    private final boolean fpOpUnpackSubBlock(byte[] bArr, int i, int i2, int i3, int i4, double d, double d2, boolean z) {
        boolean z2;
        int i5 = i3 * CENTER_CHANNEL_INDEX;
        double d3 = this.smoothMasterGain;
        double d4 = this.gainSlew;
        double dCoerceAtLeast = this.wetMix;
        double d5 = this.mixStep;
        double d6 = this.meterInPeak;
        boolean z3 = z || dCoerceAtLeast < 0.9999d || d2 < 0.9999d;
        int i6 = 0;
        boolean z4 = false;
        while (i6 < i2) {
            d3 += (d - d3) * d4;
            if (dCoerceAtLeast == d2) {
                z2 = true;
            } else if (d2 > dCoerceAtLeast) {
                z2 = true;
                dCoerceAtLeast = RangesKt.coerceAtMost(dCoerceAtLeast + d5, 1.0d);
            } else {
                z2 = true;
                dCoerceAtLeast = RangesKt.coerceAtLeast(dCoerceAtLeast - d5, 0.0d);
            }
            this.wetMixBuf[i6] = dCoerceAtLeast;
            if (dCoerceAtLeast < 0.9999d) {
                z4 = z2;
            }
            int i7 = i + (i6 * i5);
            int i8 = i5;
            int i9 = 0;
            while (i9 < i4) {
                int i10 = i7 + (i9 * CENTER_CHANNEL_INDEX);
                int i11 = i9;
                int i12 = (bArr[i10 + 1] << 8) | (bArr[i10] & 255);
                double d7 = d3;
                double d8 = ((double) i12) * INV_PCM16;
                double dAbs = Math.abs(d8);
                if (dAbs > d6) {
                    d6 = dAbs;
                }
                if (z3) {
                    this.dryBuf[i11][i6] = d8;
                }
                this.chBuf[i11][i6] = d8 * d7;
                i9 = i11 + 1;
                d3 = d7;
            }
            i6++;
            i5 = i8;
        }
        this.smoothMasterGain = d3;
        this.wetMix = dCoerceAtLeast;
        this.meterInPeak = d6;
        return z4;
    }

    private final void fpCommitBiquadBankSubBlock(CarDspConfig carDspConfig, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i3 = i2;
        int i4 = this.activeEqCount;
        int i5 = 0;
        boolean z5 = true;
        boolean z6 = this.subShelfActive || (z && this.auxShelfActive);
        boolean z7 = this.vocalPeakActive;
        boolean z8 = this.airShelfActive;
        if (z) {
            this.bassRouting.process(this.chBuf, i, i3, this.eqFilters);
            double[] dArr = this.chBuf[LFE_CHANNEL_INDEX];
            if (this.auxShelfActive) {
                this.auxiliaryShelf.processBlock(LFE_CHANNEL_INDEX, dArr, i3);
            }
            if (this.eqFilters[0].getIsIdentity() && this.eqFilters[1].getIsIdentity() && this.eqFilters[CENTER_CHANNEL_INDEX].getIsIdentity()) {
                z5 = false;
            }
            if (carDspConfig.getPreset() != CarDspPreset.FLAT && (z5 || i4 > 0 || z6 || z2)) {
                this.lfeSubsonicHp.processBlock(LFE_CHANNEL_INDEX, dArr, i3);
            }
        }
        if (i4 != 0 || z6 || z7 || z8) {
            if (i == CENTER_CHANNEL_INDEX) {
                fpOpRunMainBiquadsPair(0, 1, i2, i4, z6, z7, z8);
                return;
            }
            if (i == 6) {
                boolean z9 = z6;
                fpOpRunMainBiquadsQuad(0, 1, CENTER_CHANNEL_INDEX, 4, i2, i4, z9, z7, z8);
                fpOpRunMainBiquadsSingle(5, i2, i4, z9, z7, z8);
                return;
            }
            if (i == 8) {
                boolean z10 = z6;
                fpOpRunMainBiquadsQuad(0, 1, CENTER_CHANNEL_INDEX, 4, i2, i4, z10, z7, z8);
                fpOpRunMainBiquadsPair(5, 6, i2, i4, z10, z7, z8);
                fpOpRunMainBiquadsSingle(DYN_PAIR_COUNT, i2, i4, z10, z7, z8);
                return;
            }
            if (i == 12) {
                boolean z11 = z6;
                fpOpRunMainBiquadsQuad(0, 1, CENTER_CHANNEL_INDEX, 4, i2, i4, z11, z7, z8);
                fpOpRunMainBiquadsQuad(5, 6, DYN_PAIR_COUNT, 8, i2, i4, z11, z7, z8);
                fpOpRunMainBiquadsPair(9, 10, i2, i4, z11, z7, z8);
                fpOpRunMainBiquadsSingle(11, i2, i4, z11, z7, z8);
                return;
            }
            while (i5 < i) {
                if (z && i5 == LFE_CHANNEL_INDEX) {
                    z3 = z6;
                    z4 = z8;
                } else {
                    z3 = z6;
                    z4 = z8;
                    fpOpRunMainBiquadsSingle(i5, i3, i4, z3, z7, z4);
                }
                i5++;
                i3 = i2;
                z8 = z4;
                z6 = z3;
            }
        }
    }

    private final MultiChannelBiquad fpOpShelfFor(int i) {
        return (this.currentChannels < 6 || i < CENTER_CHANNEL_INDEX) ? this.subBassShelf : this.auxiliaryShelf;
    }

    private final void fpOpRunMainBiquadsQuad(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3) {
        double[][] dArr = this.chBuf;
        double[] dArr2 = dArr[i];
        double[] dArr3 = dArr[i2];
        double[] dArr4 = dArr[i3];
        double[] dArr5 = dArr[i4];
        for (int i7 = 0; i7 < i6; i7++) {
            this.eqFilters[this.activeEqIndices[i7]].fpOpProcessQuadBlock(i, dArr2, i2, dArr3, i3, dArr4, i4, dArr5, i5);
        }
        if (z) {
            fpOpShelfFor(i).fpOpProcessPairBlock(i, dArr2, i2, dArr3, i5);
            fpOpShelfFor(i3).fpOpProcessPairBlock(i3, dArr4, i4, dArr5, i5);
            dArr5 = dArr5;
        }
        if (z2) {
            this.vocalClarityPeak.fpOpProcessQuadBlock(i, dArr2, i2, dArr3, i3, dArr4, i4, dArr5, i5);
        }
        if (z3) {
            this.airShelf.fpOpProcessQuadBlock(i, dArr2, i2, dArr3, i3, dArr4, i4, dArr5, i5);
        }
    }

    private final void fpOpRunMainBiquadsPair(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        double[][] dArr = this.chBuf;
        double[] dArr2 = dArr[i];
        double[] dArr3 = dArr[i2];
        int i5 = 0;
        while (i5 < i4) {
            int i6 = i;
            int i7 = i2;
            int i8 = i3;
            this.eqFilters[this.activeEqIndices[i5]].fpOpProcessPairBlock(i6, dArr2, i7, dArr3, i8);
            i5++;
            i = i6;
            i2 = i7;
            i3 = i8;
        }
        int i9 = i2;
        int i10 = i3;
        int i11 = i;
        if (z) {
            fpOpShelfFor(i11).fpOpProcessPairBlock(i11, dArr2, i9, dArr3, i10);
        }
        if (z2) {
            this.vocalClarityPeak.fpOpProcessPairBlock(i11, dArr2, i9, dArr3, i10);
        }
        if (z3) {
            this.airShelf.fpOpProcessPairBlock(i11, dArr2, i9, dArr3, i10);
        }
    }

    private final void fpOpRunMainBiquadsSingle(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        double[] dArr = this.chBuf[i];
        for (int i4 = 0; i4 < i3; i4++) {
            this.eqFilters[this.activeEqIndices[i4]].processBlock(i, dArr, i2);
        }
        if (z) {
            fpOpShelfFor(i).processBlock(i, dArr, i2);
        }
        if (z2) {
            this.vocalClarityPeak.processBlock(i, dArr, i2);
        }
        if (z3) {
            this.airShelf.processBlock(i, dArr, i2);
        }
    }

    private final void fpCommitSubBassAndGuardSubBlock(int i, int i2, boolean z, boolean z2, double d, boolean z3) {
        double[] dArr;
        double d2;
        int i3;
        double d3 = this.subLpAlpha;
        double d4 = this.subHpAlpha;
        double d5 = this.subEnvAlpha;
        double d6 = this.subDcAlpha;
        double d7 = this.subOutLpAlpha;
        double d8 = this.bassGuardAlpha;
        int i4 = 0;
        while (i4 < i) {
            double d9 = d3;
            double[] dArr2 = this.chBuf[i4];
            double mix = 1.0d - (i4 < CENTER_CHANNEL_INDEX ? this.bassRouting.getMix() * 0.5d : this.bassRouting.getMix());
            if (!z2 || mix <= 0.0d || (z && i4 == CENTER_CHANNEL_INDEX)) {
                dArr = dArr2;
                d2 = d4;
            } else {
                double d10 = this.subHarmonicLp[i4];
                double d11 = this.subHarmonicHp[i4];
                double dAbs = this.subHarmFundEnv[i4];
                double d12 = this.subHarmDc[i4];
                double dFastTanh$ext_car_dsp_eq = this.subHarmOutLp[i4];
                int i5 = 0;
                while (i5 < i2) {
                    double d13 = dArr2[i5];
                    d10 += (d13 - d10) * d9;
                    d11 += (d10 - d11) * d4;
                    double dCoerceIn = RangesKt.coerceIn(d10 - d11, -1.0d, 1.0d);
                    dAbs += (Math.abs(dCoerceIn) - dAbs) * d5;
                    double d14 = dCoerceIn * dCoerceIn;
                    d12 += (d14 - d12) * d6;
                    double[] dArr3 = dArr2;
                    int i6 = i5;
                    dFastTanh$ext_car_dsp_eq += ((((d14 - d12) * 1.45d) + ((INSTANCE.fastTanh$ext_car_dsp_eq(dCoerceIn * 2.0d) - (dCoerceIn * 0.85d)) * 0.35d)) - dFastTanh$ext_car_dsp_eq) * d7;
                    dArr3[i6] = d13 + (dFastTanh$ext_car_dsp_eq * d * (dAbs / (dAbs + 0.015d)) * mix);
                    i5 = i6 + 1;
                    dArr2 = dArr3;
                    d4 = d4;
                }
                dArr = dArr2;
                d2 = d4;
                this.subHarmonicLp[i4] = d10;
                this.subHarmonicHp[i4] = d11;
                this.subHarmFundEnv[i4] = dAbs;
                this.subHarmDc[i4] = d12;
                this.subHarmOutLp[i4] = dFastTanh$ext_car_dsp_eq;
            }
            if (z3) {
                double d15 = this.bassGuardLp[i4];
                int i7 = 0;
                while (i7 < i2) {
                    double d16 = dArr[i7];
                    d15 += (d16 - d15) * d8;
                    double dAbs2 = Math.abs(d15);
                    if (dAbs2 > BASS_GUARD_KNEE) {
                        i3 = i7;
                        dArr[i3] = ((d15 >= 0.0d ? 1.0d : -1.0d) * ((INSTANCE.fastTanh$ext_car_dsp_eq((dAbs2 - BASS_GUARD_KNEE) / BASS_GUARD_HEADROOM) * BASS_GUARD_HEADROOM) + BASS_GUARD_KNEE)) + (d16 - d15);
                    } else {
                        i3 = i7;
                    }
                    i7 = i3 + 1;
                    i2 = i2;
                }
                this.bassGuardLp[i4] = d15;
            }
            i4++;
            d3 = d9;
            d4 = d2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    private final void fpCommitPairedDynamicsSubBlock(CarDspPreset carDspPreset, int i, int i2, boolean z, double d) throws NoWhenBranchMatchedException {
        double d2;
        double d3;
        int i3;
        double d4;
        double d5 = 0.0d;
        switch (WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()]) {
            case 1:
                d2 = 1.0d;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case CENTER_CHANNEL_INDEX /* 2 */:
                d3 = 0.85d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case LFE_CHANNEL_INDEX /* 3 */:
                d3 = 0.82d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case 4:
                d3 = 0.78d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case 5:
                d3 = 0.68d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case 6:
                d3 = 0.45d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case DYN_PAIR_COUNT /* 7 */:
                d3 = 0.42d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case 8:
                d3 = 0.2d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case 9:
            case CarDspBands.COUNT /* 10 */:
                d2 = 0.0d;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            case 11:
                d3 = 0.5d;
                d2 = d3;
                i3 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
                if (i3 != 5) {
                    d5 = 0.14d;
                } else {
                    if (i3 != 8) {
                        if (i3 != 9) {
                            d4 = 1.0d;
                        }
                        if (i == 1) {
                            fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                            return;
                        }
                        fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                        if (i >= LFE_CHANNEL_INDEX) {
                            fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                        }
                        if (i >= 4) {
                            fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                        }
                        if (i >= 6) {
                            fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                        } else if (i == 5) {
                            fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                        }
                        if (i >= 8) {
                            fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                        } else if (i == DYN_PAIR_COUNT) {
                            fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                        }
                        if (i >= 10) {
                            fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                        } else if (i == 9) {
                            fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                        }
                        if (i >= 12) {
                            fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                            return;
                        } else {
                            if (i == 11) {
                                fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                                return;
                            }
                            return;
                        }
                    }
                    d5 = 0.25d;
                }
                d4 = d5;
                if (i == 1) {
                    fpOpProcessDynSingle(0, 0, i2, false, d, d2, d4);
                    return;
                }
                fpOpProcessDynPair(0, 0, 1, i2, d, d2, d4);
                if (i >= LFE_CHANNEL_INDEX) {
                    fpOpProcessDynSingle(1, CENTER_CHANNEL_INDEX, i2, false, d, d2, d4);
                }
                if (i >= 4) {
                    fpOpProcessDynSingle(CENTER_CHANNEL_INDEX, LFE_CHANNEL_INDEX, i2, z, d, d2, d4);
                }
                if (i >= 6) {
                    fpOpProcessDynPair(LFE_CHANNEL_INDEX, 4, 5, i2, d, d2, d4);
                } else if (i == 5) {
                    fpOpProcessDynSingle(LFE_CHANNEL_INDEX, 4, i2, false, d, d2, d4);
                }
                if (i >= 8) {
                    fpOpProcessDynPair(4, 6, DYN_PAIR_COUNT, i2, d, d2, d4);
                } else if (i == DYN_PAIR_COUNT) {
                    fpOpProcessDynSingle(4, 6, i2, false, d, d2, d4);
                }
                if (i >= 10) {
                    fpOpProcessDynPair(5, 8, 9, i2, d, d2, d4);
                } else if (i == 9) {
                    fpOpProcessDynSingle(5, 8, i2, false, d, d2, d4);
                }
                if (i >= 12) {
                    fpOpProcessDynPair(6, 10, 11, i2, d, d2, d4);
                    return;
                } else {
                    if (i == 11) {
                        fpOpProcessDynSingle(6, 10, i2, false, d, d2, d4);
                        return;
                    }
                    return;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01e9  */
    private final void fpOpProcessDynPair(int i, int i2, int i3, int i4, double d, double d2, double d3) {
        double d4;
        double mix = this.bassRouting.getMix();
        if (i2 == 0) {
            mix *= 0.6d;
        }
        double[][] dArr = this.chBuf;
        double[] dArr2 = dArr[i2];
        double[] dArr3 = dArr[i3];
        double d5 = this.dynLowAlpha;
        double d6 = this.dynMidAlpha;
        double d7 = this.dynLowFastAtk;
        double d8 = this.dynLowFastRel;
        double d9 = this.dynLowSlowAtk;
        double d10 = mix;
        double d11 = this.dynLowSlowRel;
        double d12 = this.dynMidFastAtk;
        double d13 = this.dynMidFastRel;
        double d14 = this.dynMidSlowAtk;
        double d15 = this.dynMidSlowRel;
        double d16 = this.dynHighFastAtk;
        double d17 = this.dynHighFastRel;
        double d18 = this.dynHighSlowAtk;
        double d19 = this.dynHighSlowRel;
        double d20 = (0.65d * d2) + 0.85d;
        double d21 = 1.65d * d2;
        double d22 = 1.3d * d2;
        double[] dArr4 = this.dynLpLow;
        double d23 = dArr4[i2];
        double[] dArr5 = this.dynLpMid;
        double d24 = dArr5[i2];
        double d25 = dArr4[i3];
        double d26 = dArr5[i3];
        double d27 = this.pairEnvLowFast[i];
        double d28 = this.pairEnvLowSlow[i];
        double d29 = this.pairEnvMidFast[i];
        double d30 = this.pairEnvMidSlow[i];
        double d31 = this.pairEnvHighFast[i];
        int i5 = 0;
        double d32 = this.pairEnvHighSlow[i];
        double d33 = d31;
        double d34 = d30;
        double d35 = d29;
        double d36 = d28;
        double d37 = d27;
        double d38 = d25;
        double d39 = d24;
        double d40 = d23;
        double d41 = d26;
        while (i5 < i4) {
            double d42 = dArr2[i5];
            d40 += (d42 - d40) * d5;
            double d43 = d42 - d40;
            d39 += (d43 - d39) * d6;
            double d44 = d43 - d39;
            double d45 = dArr3[i5];
            d38 += (d45 - d38) * d5;
            double d46 = d45 - d38;
            d41 += (d46 - d41) * d6;
            double d47 = d46 - d41;
            int i6 = i5;
            double[] dArr6 = dArr3;
            double[] dArr7 = dArr2;
            double dMax = Math.max(Math.abs(d40), Math.abs(d38));
            d37 += (dMax > d37 ? d7 : d8) * (dMax - d37);
            d36 += (dMax > d36 ? d9 : d11) * (dMax - d36);
            double d48 = d37 > d36 ? d37 - d36 : 0.0d;
            double d49 = d36 / (d36 + 0.008d);
            double d50 = d36 * 6.25d;
            double d51 = 1.0d / ((d50 * d50) + 1.0d);
            double d52 = d5;
            double dMax2 = Math.max(Math.abs(d39), Math.abs(d41));
            d35 += (dMax2 > d35 ? d12 : d13) * (dMax2 - d35);
            d34 += (dMax2 > d34 ? d14 : d15) * (dMax2 - d34);
            double d53 = d34 / (d34 + 0.006d);
            double d54 = 5.555555555555555d * d34;
            double d55 = 1.0d / ((d54 * d54) + 1.0d);
            double d56 = d35 > d34 ? d35 - d34 : 0.0d;
            double dMax3 = Math.max(Math.abs(d44), Math.abs(d47));
            d33 += (dMax3 > d33 ? d16 : d17) * (dMax3 - d33);
            d32 += (dMax3 > d32 ? d18 : d19) * (dMax3 - d32);
            double d57 = d33 > d32 ? d33 - d32 : 0.0d;
            double d58 = d32 / (d32 + 0.005d);
            double d59 = 6.666666666666667d * d32;
            double d60 = 1.0d / ((d59 * d59) + 1.0d);
            double d61 = d32 > 0.26d ? 1.0d / ((((d32 - 0.26d) * 0.9d) * d) + 1.0d) : 1.0d;
            if (d3 > 0.001d) {
                double d62 = d36 + d34;
                if (d62 > 0.0015d) {
                    double dCoerceIn = RangesKt.coerceIn((0.18d - d62) * 6.25d, 0.0d, 1.0d);
                    d4 = d3 * dCoerceIn * dCoerceIn * d49;
                } else {
                    d4 = 0.0d;
                }
            } else {
                d4 = 0.0d;
            }
            double d63 = d57;
            double dCoerceAtMost = RangesKt.coerceAtMost((((d48 * d20) + (d49 * BASS_GUARD_HEADROOM * d51)) * d) + 1.0d + (0.35d * d4), 1.52d);
            double dCoerceAtMost2 = RangesKt.coerceAtMost((((0.56d * d53 * d55) + ((d21 * d56) / ((2.222222d * d34) + 1.0d))) * d) + 1.0d + (d4 * 0.12d), 1.62d);
            double dCoerceAtMost3 = RangesKt.coerceAtMost(((((0.42d * d58 * d60) + ((d22 * d63) / ((2.5d * d32) + 1.0d))) * d) + 1.0d) * d61, 1.56d);
            double d64 = dCoerceAtMost - ((dCoerceAtMost - 1.0d) * d10);
            dArr7[i6] = (d40 * d64) + (d39 * dCoerceAtMost2) + (d44 * dCoerceAtMost3);
            dArr6[i6] = (d64 * d38) + (dCoerceAtMost2 * d41) + (d47 * dCoerceAtMost3);
            i5 = i6 + 1;
            dArr2 = dArr7;
            dArr3 = dArr6;
            d5 = d52;
        }
        double[] dArr8 = this.dynLpLow;
        dArr8[i2] = d40;
        double[] dArr9 = this.dynLpMid;
        dArr9[i2] = d39;
        dArr8[i3] = d38;
        dArr9[i3] = d41;
        this.pairEnvLowFast[i] = d37;
        this.pairEnvLowSlow[i] = d36;
        this.pairEnvMidFast[i] = d35;
        this.pairEnvMidSlow[i] = d34;
        this.pairEnvHighFast[i] = d33;
        this.pairEnvHighSlow[i] = d32;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x023f  */
    private final void fpOpProcessDynSingle(int i, int i2, int i3, boolean z, double d, double d2, double d3) {
        double d4;
        double d5;
        int i4 = i3;
        double[] dArr = this.chBuf[i2];
        double d6 = this.dynLowAlpha;
        double d7 = this.dynMidAlpha;
        double d8 = this.dynLowFastAtk;
        double d9 = this.dynLowFastRel;
        double d10 = this.dynLowSlowAtk;
        double d11 = this.dynLowSlowRel;
        double d12 = (0.65d * d2) + 0.85d;
        double d13 = this.dynLpLow[i2];
        double d14 = this.dynLpMid[i2];
        double d15 = this.pairEnvLowFast[i];
        double d16 = this.pairEnvLowSlow[i];
        if (z) {
            int i5 = 0;
            while (i5 < i4) {
                double d17 = dArr[i5];
                d13 += (d17 - d13) * d6;
                double dAbs = Math.abs(d13);
                d15 += (dAbs > d15 ? d8 : d9) * (dAbs - d15);
                d16 += (dAbs > d16 ? d10 : d11) * (dAbs - d16);
                double d18 = d15 > d16 ? d15 - d16 : 0.0d;
                double d19 = d16 / (d16 + 0.008d);
                double d20 = d16 * 6.25d;
                double d21 = 1.0d / ((d20 * d20) + 1.0d);
                if (d3 <= 0.001d || d16 <= 0.0015d) {
                    d5 = 0.0d;
                } else {
                    double dCoerceIn = RangesKt.coerceIn((0.18d - d16) * 6.25d, 0.0d, 1.0d);
                    d5 = d3 * dCoerceIn * dCoerceIn * d19;
                }
                int i6 = i5;
                double dCoerceAtMost = RangesKt.coerceAtMost((((d18 * d12) + (d19 * BASS_GUARD_HEADROOM * d21)) * d) + 1.0d + (d5 * 0.35d), 1.52d);
                dArr[i6] = ((dCoerceAtMost - ((dCoerceAtMost - 1.0d) * this.bassRouting.getMix())) * d13) + (d17 - d13);
                i5 = i6 + 1;
            }
            this.dynLpLow[i2] = d13;
            this.pairEnvLowFast[i] = d15;
            this.pairEnvLowSlow[i] = d16;
            return;
        }
        double d22 = this.dynMidFastAtk;
        double d23 = this.dynMidFastRel;
        double d24 = this.dynMidSlowAtk;
        double d25 = this.dynMidSlowRel;
        double d26 = this.dynHighFastAtk;
        double d27 = this.dynHighFastRel;
        double d28 = this.dynHighSlowAtk;
        double d29 = this.dynHighSlowRel;
        double d30 = 1.65d * d2;
        double d31 = 1.3d * d2;
        double d32 = this.pairEnvMidFast[i];
        double d33 = this.pairEnvMidSlow[i];
        double d34 = this.pairEnvHighFast[i];
        double d35 = this.pairEnvHighSlow[i];
        int i7 = 0;
        while (i7 < i4) {
            double d36 = dArr[i7];
            d13 += (d36 - d13) * d6;
            double d37 = d36 - d13;
            d14 += (d37 - d14) * d7;
            double d38 = d37 - d14;
            double dAbs2 = Math.abs(d13);
            d15 += (dAbs2 > d15 ? d8 : d9) * (dAbs2 - d15);
            d16 += (dAbs2 > d16 ? d10 : d11) * (dAbs2 - d16);
            double d39 = d15 > d16 ? d15 - d16 : 0.0d;
            double d40 = d16 / (d16 + 0.008d);
            double d41 = d16 * 6.25d;
            double d42 = 1.0d / ((d41 * d41) + 1.0d);
            double dAbs3 = Math.abs(d14);
            d32 += (dAbs3 > d32 ? d22 : d23) * (dAbs3 - d32);
            d33 += (dAbs3 > d33 ? d24 : d25) * (dAbs3 - d33);
            double d43 = d32 > d33 ? d32 - d33 : 0.0d;
            double d44 = d33 / (d33 + 0.006d);
            double d45 = 5.555555555555555d * d33;
            double d46 = 1.0d / ((d45 * d45) + 1.0d);
            double dAbs4 = Math.abs(d38);
            d34 += (dAbs4 > d34 ? d26 : d27) * (dAbs4 - d34);
            d35 += (dAbs4 > d35 ? d28 : d29) * (dAbs4 - d35);
            double d47 = d34 > d35 ? d34 - d35 : 0.0d;
            double d48 = d35 / (d35 + 0.005d);
            double d49 = 6.666666666666667d * d35;
            double d50 = 1.0d / ((d49 * d49) + 1.0d);
            double d51 = d35 > 0.26d ? 1.0d / ((((d35 - 0.26d) * 0.9d) * d) + 1.0d) : 1.0d;
            if (d3 > 0.001d) {
                double d52 = d16 + d33;
                if (d52 > 0.0015d) {
                    double dCoerceIn2 = RangesKt.coerceIn((0.18d - d52) * 6.25d, 0.0d, 1.0d);
                    d4 = d3 * dCoerceIn2 * dCoerceIn2 * d40;
                } else {
                    d4 = 0.0d;
                }
            } else {
                d4 = 0.0d;
            }
            double dCoerceAtMost2 = RangesKt.coerceAtMost((((d39 * d12) + (d40 * BASS_GUARD_HEADROOM * d42)) * d) + 1.0d + (d4 * 0.35d), 1.52d);
            dArr[i7] = ((dCoerceAtMost2 - ((dCoerceAtMost2 - 1.0d) * this.bassRouting.getMix())) * d13) + (RangesKt.coerceAtMost((((d44 * 0.56d * d46) + ((d43 * d30) / ((2.222222d * d33) + 1.0d))) * d) + 1.0d + (d4 * 0.12d), 1.62d) * d14) + (d38 * RangesKt.coerceAtMost(((((d48 * 0.42d * d50) + ((d47 * d31) / ((2.5d * d35) + 1.0d))) * d) + 1.0d) * d51, 1.56d));
            i7++;
            i4 = i3;
            d22 = d22;
            d29 = d29;
        }
        this.dynLpLow[i2] = d13;
        this.dynLpMid[i2] = d14;
        this.pairEnvLowFast[i] = d15;
        this.pairEnvLowSlow[i] = d16;
        this.pairEnvMidFast[i] = d32;
        this.pairEnvMidSlow[i] = d33;
        this.pairEnvHighFast[i] = d34;
        this.pairEnvHighSlow[i] = d35;
    }

    private final void fpCommitExciterSubBlock(int i, int i2, boolean z, double d) {
        int i3;
        double d2;
        double d3;
        double d4 = this.excLpAlpha;
        double d5 = this.excHpAlpha;
        double d6 = this.excDcAlpha;
        double d7 = this.excOutLpAlpha;
        double d8 = this.excOutHpAlpha;
        double d9 = this.excSibLpAlpha;
        double d10 = this.excSibHpAlpha;
        double d11 = this.excSibAtk;
        double d12 = this.excSibRel;
        int i4 = 0;
        while (i4 < i) {
            if (z && i4 == LFE_CHANNEL_INDEX) {
                i3 = i4;
                d2 = d5;
                d3 = d6;
            } else {
                double[] dArr = this.chBuf[i4];
                double d13 = this.excLp[i4];
                double d14 = this.excHp[i4];
                double d15 = this.excDc[i4];
                double d16 = this.excPrevDriven[i4];
                double d17 = this.excPrevHarm[i4];
                double d18 = this.excOutLp[i4];
                double d19 = this.excOutHp1[i4];
                double d20 = this.excOutHp2[i4];
                double d21 = this.excSibLp[i4];
                double d22 = this.excSibHp[i4];
                double d23 = this.excSibEnv[i4];
                i3 = i4;
                int i5 = 0;
                while (i5 < i2) {
                    double d24 = dArr[i5];
                    d21 += (d24 - d21) * d9;
                    d22 += (d21 - d22) * d10;
                    double dAbs = Math.abs(d21 - d22);
                    d23 += (dAbs > d23 ? d11 : d12) * (dAbs - d23);
                    double d25 = 1.0d;
                    if (d23 > 0.13d) {
                        d25 = 1.0d / (((d23 - 0.13d) * 8.0d) + 1.0d);
                    }
                    d13 += (d24 - d13) * d4;
                    d14 += (d13 - d14) * d5;
                    int i6 = i5;
                    double dCoerceIn = RangesKt.coerceIn(d13 - d14, -0.85d, 0.85d) * 2.6d;
                    double d26 = d5;
                    double d27 = (d16 + dCoerceIn) * 0.5d;
                    double d28 = d6;
                    Companion companion = INSTANCE;
                    double dFpOpBoundedTanh = ((d27 * d27) * 0.8d) - ((companion.fpOpBoundedTanh(d27) - d27) * 0.14d);
                    double dFpOpBoundedTanh2 = ((dCoerceIn * dCoerceIn) * 0.8d) - ((companion.fpOpBoundedTanh(dCoerceIn) - dCoerceIn) * 0.14d);
                    double d29 = ((d17 * 0.25d) + (dFpOpBoundedTanh * 0.5d) + (0.25d * dFpOpBoundedTanh2)) * EXCITER_OS_COMPENSATION;
                    d15 += (d29 - d15) * d28;
                    d18 += ((d29 - d15) - d18) * d7;
                    d19 += (d18 - d19) * d8;
                    double d30 = d18 - d19;
                    d20 += (d30 - d20) * d8;
                    dArr[i6] = d24 + ((d30 - d20) * d * d25);
                    d16 = dCoerceIn;
                    d17 = dFpOpBoundedTanh2;
                    i5 = i6 + 1;
                    d5 = d26;
                    d6 = d28;
                }
                d2 = d5;
                d3 = d6;
                this.excLp[i3] = d13;
                this.excHp[i3] = d14;
                this.excDc[i3] = d15;
                this.excPrevDriven[i3] = d16;
                this.excPrevHarm[i3] = d17;
                this.excOutLp[i3] = d18;
                this.excOutHp1[i3] = d19;
                this.excOutHp2[i3] = d20;
                this.excSibLp[i3] = d21;
                this.excSibHp[i3] = d22;
                this.excSibEnv[i3] = d23;
            }
            i4 = i3 + 1;
            d5 = d2;
            d6 = d3;
        }
    }

    private final void fpCommitTubeWarmthSubBlock(int i, int i2, boolean z, double d) {
        double d2;
        double d3;
        double d4 = this.tubeLpAlpha;
        double d5 = this.tubeHpAlpha;
        double d6 = this.tubeDcAlpha;
        double d7 = this.tubeEnvAtk;
        double d8 = this.tubeEnvRel;
        double d9 = this.tubeXfmrLpAlpha;
        int i3 = 0;
        while (i3 < i) {
            if (z && i3 == LFE_CHANNEL_INDEX) {
                d2 = d4;
                d3 = d5;
            } else {
                double[] dArr = this.chBuf[i3];
                d2 = d4;
                double d10 = this.tubeLp[i3];
                double d11 = this.tubeHp[i3];
                double d12 = this.tubeDc[i3];
                double d13 = this.tubePrevBand[i3];
                double d14 = this.tubePrevTri[i3];
                double d15 = this.tubeEnv[i3];
                double d16 = this.tubeXfmrLp[i3];
                double d17 = this.tubeXfmrDc[i3];
                int i4 = 0;
                while (i4 < i2) {
                    double d18 = dArr[i4];
                    d10 += (d18 - d10) * d2;
                    d11 += (d10 - d11) * d5;
                    double dCoerceIn = RangesKt.coerceIn(d10 - d11, -0.9d, 0.9d);
                    double dAbs = Math.abs(dCoerceIn);
                    d15 += (dAbs > d15 ? d7 : d8) * (dAbs - d15);
                    double d19 = ((d15 / (d15 + 0.14d)) * 0.45d) + BASS_GUARD_KNEE;
                    double d20 = (d13 + dCoerceIn) * 0.5d;
                    Companion companion = INSTANCE;
                    int i5 = i4;
                    double dFpOpBoundedTanh = (d20 * d20 * d19) + ((companion.fpOpBoundedTanh(d20 * 1.55d) - d20) * BASS_GUARD_HEADROOM);
                    double dFpOpBoundedTanh2 = (dCoerceIn * dCoerceIn * d19) + ((companion.fpOpBoundedTanh(dCoerceIn * 1.55d) - dCoerceIn) * BASS_GUARD_HEADROOM);
                    double d21 = (d14 * 0.25d) + (dFpOpBoundedTanh * 0.5d) + (0.25d * dFpOpBoundedTanh2);
                    d12 += (d21 - d12) * d6;
                    d16 += (d18 - d16) * d9;
                    double d22 = d16 * d16;
                    d17 += (d22 - d17) * d6;
                    dArr[i5] = d18 + (((d21 - d12) + ((((d22 - d17) * 0.42d) + ((companion.fastTanh$ext_car_dsp_eq(d16 * 1.75d) - d16) * 0.3d)) * 0.48d)) * d);
                    i4 = i5 + 1;
                    d13 = dCoerceIn;
                    d14 = dFpOpBoundedTanh2;
                    d5 = d5;
                }
                d3 = d5;
                this.tubeLp[i3] = d10;
                this.tubeHp[i3] = d11;
                this.tubeDc[i3] = d12;
                this.tubePrevBand[i3] = d13;
                this.tubePrevTri[i3] = d14;
                this.tubeEnv[i3] = d15;
                this.tubeXfmrLp[i3] = d16;
                this.tubeXfmrDc[i3] = d17;
            }
            i3++;
            d4 = d2;
            d5 = d3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x012d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e7  */
    private final void fpCommitHallReverbSubBlock(CarDspPreset carDspPreset, int i, int i2, double d) {
        double d2;
        double d3;
        char c;
        double d4;
        double d5;
        double d6;
        double d7;
        double[][] dArr;
        double[] dArr2;
        double[] dArr3;
        double[] dArr4;
        double[] dArr5;
        double[] dArr6;
        double[] dArr7;
        double[] dArr8;
        double[] dArr9;
        double[] dArr10;
        double[] dArr11;
        double[] dArr12;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        double dFpScanHallModulated;
        int i10;
        double[] dArr13;
        int i11;
        double[] dArr14;
        int i12;
        double[] dArr15;
        double d17;
        double dFpScanHallModulated2;
        double dFpScanHallModulated3;
        double d18;
        double d19;
        double d20;
        double d21;
        double d22;
        int i13;
        double d23;
        double d24;
        double d25 = this.srDouble;
        boolean z = i >= 6;
        boolean z2 = i >= 12;
        double dCoerceIn = RangesKt.coerceIn((d * 0.34d) + 0.5d, 0.5d, 0.84d);
        double d26 = d * 0.65d;
        double d27 = 1.0d - (0.14d * d);
        double d28 = this.hallInHpAlpha;
        int i14 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
        if (i14 == CENTER_CHANNEL_INDEX) {
            d2 = 6200.0d;
        } else if (i14 != 6) {
            d2 = (i14 == 8 || i14 == 9) ? 3200.0d : 4500.0d;
        } else {
            d2 = 4600.0d;
        }
        double dCoerceIn2 = RangesKt.coerceIn(1.0d - Math.exp((d2 * (-6.283185307179586d)) / d25), 0.05d, 0.72d);
        int i15 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
        if (i15 == CENTER_CHANNEL_INDEX) {
            d3 = 0.46d;
        } else if (i15 != 6) {
            d3 = (i15 == 8 || i15 == 9) ? 0.32d : 0.34d;
        } else {
            d3 = 0.52d;
        }
        if (z) {
            c = '\t';
            int i16 = WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()];
            if (i16 == CENTER_CHANNEL_INDEX) {
                d4 = 0.3d;
            } else if (i16 == 6) {
                d4 = 0.34d;
            } else if (i16 != DYN_PAIR_COUNT) {
                d4 = 0.22d;
            }
            if (carDspPreset == CarDspPreset.CONCERT_HALL) {
                d5 = 0.72d;
            } else {
                d5 = 0.6d;
            }
            double d29 = d5 * d26;
            double d30 = 0.92d * d29;
            d6 = d26 * 0.65d;
            d7 = 0.48d * d26;
            dArr = this.chBuf;
            dArr2 = dArr[0];
            dArr3 = dArr[1];
            if (d4 > 0.0d) {
                dArr4 = dArr[CENTER_CHANNEL_INDEX];
            } else {
                dArr4 = null;
            }
            if (z) {
                dArr5 = dArr[4];
            } else {
                dArr5 = null;
            }
            if (z) {
                dArr6 = dArr[5];
            } else {
                dArr6 = null;
            }
            if (i >= 8) {
                dArr7 = dArr[6];
            } else {
                dArr7 = null;
            }
            if (i >= 8) {
                dArr8 = dArr[DYN_PAIR_COUNT];
            } else {
                dArr8 = null;
            }
            if (z2) {
                dArr9 = dArr[8];
            } else {
                dArr9 = null;
            }
            if (z2) {
                dArr10 = dArr[c];
            } else {
                dArr10 = null;
            }
            if (z2) {
                dArr11 = dArr[10];
            } else {
                dArr11 = null;
            }
            double[] dArr16 = z2 ? dArr[11] : null;
            dArr12 = dArr8;
            double d31 = this.hallInHpL;
            double d32 = this.hallInHpR;
            double d33 = this.hallDamp0;
            double d34 = this.hallDamp1;
            double d35 = this.hallDamp2;
            double d36 = this.hallDamp3;
            int i17 = this.hallErWritePos;
            int i18 = this.hallWritePos;
            d8 = this.hallLfoCos0;
            d9 = this.hallLfoSin0;
            d10 = this.hallLfoCos1;
            d11 = this.hallLfoSin1;
            d12 = this.hallLfoCosStep0;
            d13 = this.hallLfoSinStep0;
            d14 = this.hallLfoCosStep1;
            d15 = this.hallLfoSinStep1;
            d16 = this.hallLfoDepthSamples;
            i3 = this.hallTap0;
            i4 = this.hallTap1;
            i5 = this.hallTap2;
            i6 = this.hallTap3;
            i7 = this.hallErTap1;
            i8 = this.hallErTap2;
            i9 = this.hallErTap3;
            dFpScanHallModulated = d36;
            i10 = i17;
            double[] dArr17 = dArr10;
            dArr13 = dArr4;
            i11 = i18;
            dArr14 = dArr6;
            i12 = 0;
            dArr15 = dArr9;
            d17 = d33;
            dFpScanHallModulated2 = d34;
            dFpScanHallModulated3 = d35;
            d18 = d31;
            d19 = d32;
            while (i12 < i2) {
                double d37 = dArr2[i12];
                double d38 = dArr3[i12];
                if (dArr13 != null) {
                    d20 = dArr13[i12] * d4;
                } else {
                    d20 = 0.0d;
                }
                double d39 = d37 + d20;
                double d40 = d38 + d20;
                double d41 = d18 + ((d39 - d18) * d28);
                double d42 = d19 + ((d40 - d19) * d28);
                double d43 = d39 - d41;
                double d44 = d40 - d42;
                double[] dArr18 = this.hallErBufL;
                dArr18[i10] = d43;
                double[] dArr19 = this.hallErBufR;
                dArr19[i10] = d44;
                int i19 = (i10 - i7) & 4095;
                double d45 = dArr19[i19] * 0.42d;
                int i20 = (i10 - i8) & 4095;
                double d46 = d45 + (dArr18[i20] * 0.3d);
                int i21 = (i10 - i9) & 4095;
                d21 = d46 - (dArr19[i21] * 0.22d);
                d22 = ((dArr18[i19] * 0.42d) + (dArr19[i20] * 0.3d)) - (dArr18[i21] * 0.22d);
                int i22 = (i10 + 1) & 4095;
                double d47 = (d8 * d12) - (d9 * d13);
                d9 = (d9 * d12) + (d8 * d13);
                double d48 = (d10 * d14) - (d11 * d15);
                d11 = (d11 * d14) + (d10 * d15);
                double d49 = d9 * d16;
                double d50 = d11 * d16;
                double d51 = dFpScanHallModulated2;
                double dFpScanHallModulated4 = fpScanHallModulated(this.hallLine0, i11, ((double) i3) + d49);
                i13 = i12;
                int i23 = i3;
                d17 += dCoerceIn2 * (dFpScanHallModulated4 - d17);
                dFpScanHallModulated2 = d51 + ((fpScanHallModulated(this.hallLine1, i11, ((double) i4) - d49) - d51) * dCoerceIn2);
                dFpScanHallModulated3 += (fpScanHallModulated(this.hallLine2, i11, ((double) i5) + d50) - dFpScanHallModulated3) * dCoerceIn2;
                dFpScanHallModulated += (fpScanHallModulated(this.hallLine3, i11, ((double) i6) - d50) - dFpScanHallModulated) * dCoerceIn2;
                double d52 = d17 + dFpScanHallModulated2;
                double d53 = (d52 + dFpScanHallModulated3 + dFpScanHallModulated) * 0.5d;
                int i24 = i5;
                this.hallLine0[i11] = (d43 * 0.6d) + ((d53 - d17) * dCoerceIn);
                int i25 = i6;
                this.hallLine1[i11] = ((-d44) * 0.6d) + ((d53 - dFpScanHallModulated2) * dCoerceIn);
                this.hallLine2[i11] = ((d43 + d44) * 0.45d) + ((d53 - dFpScanHallModulated3) * dCoerceIn);
                this.hallLine3[i11] = ((d43 - d44) * 0.45d) + ((d53 - dFpScanHallModulated) * dCoerceIn);
                i11 = (i11 + 1) & HALL_RING_MASK;
                double d54 = d17 - dFpScanHallModulated2;
                dArr2[i13] = (d37 * d27) + (((((d54 + dFpScanHallModulated3) - dFpScanHallModulated) * 0.5d) + (d21 * d3)) * d26);
                dArr3[i13] = (d38 * d27) + (((((d52 - dFpScanHallModulated3) - dFpScanHallModulated) * 0.5d) + (d22 * d3)) * d26);
                if (dArr5 != null && dArr14 != null) {
                    double d55 = -d17;
                    double d56 = d3 * 0.65d;
                    d23 = ((((d55 + dFpScanHallModulated2) + dFpScanHallModulated3) - dFpScanHallModulated) * 0.5d) + (d22 * d56);
                    d24 = (((d55 - dFpScanHallModulated2) + dFpScanHallModulated3 + dFpScanHallModulated) * 0.5d) + (d56 * d21);
                    dArr5[i13] = (dArr5[i13] * d27) + (d23 * d6);
                    dArr14[i13] = (dArr14[i13] * d27) + (d24 * d6);
                    if (dArr7 != null && dArr12 != null) {
                        dArr7[i13] = dArr7[i13] + (d23 * d7);
                        dArr12[i13] = dArr12[i13] + (d24 * d7);
                    }
                }
                if (dArr15 == null && dArr17 != null && dArr11 != null && dArr16 != null) {
                    double d57 = 0.55d * d3;
                    double d58 = (((d54 - dFpScanHallModulated3) + dFpScanHallModulated) * 0.5d) + (d21 * d57);
                    double d59 = ((((-d17) - dFpScanHallModulated2) + dFpScanHallModulated3 + dFpScanHallModulated) * 0.5d) + (d22 * d57);
                    dArr15[i13] = dArr15[i13] + (d58 * d29);
                    dArr17[i13] = dArr17[i13] + (d59 * d29);
                    dArr11[i13] = dArr11[i13] + (d59 * d30);
                    dArr16[i13] = dArr16[i13] + (d58 * d30);
                }
                i12 = i13 + 1;
                d10 = d48;
                d19 = d42;
                d18 = d41;
                i5 = i24;
                i6 = i25;
                i3 = i23;
                d8 = d47;
                i10 = i22;
            }
            double d60 = 1.5d - (((d8 * d8) + (d9 * d9)) * 0.5d);
            double d61 = 1.5d - (((d10 * d10) + (d11 * d11)) * 0.5d);
            this.hallLfoCos0 = d8 * d60;
            this.hallLfoSin0 = d60 * d9;
            this.hallLfoCos1 = d10 * d61;
            this.hallLfoSin1 = d11 * d61;
            this.hallInHpL = d18;
            this.hallInHpR = d19;
            this.hallDamp0 = d17;
            this.hallDamp1 = dFpScanHallModulated2;
            this.hallDamp2 = dFpScanHallModulated3;
            this.hallDamp3 = dFpScanHallModulated;
            this.hallErWritePos = i10;
            this.hallWritePos = i11;
        }
        c = '\t';
        d4 = 0.0d;
        if (carDspPreset == CarDspPreset.CONCERT_HALL) {
            d5 = 0.72d;
        } else {
            d5 = 0.6d;
        }
        double d210 = d5 * d26;
        double d310 = 0.92d * d210;
        d6 = d26 * 0.65d;
        d7 = 0.48d * d26;
        dArr = this.chBuf;
        dArr2 = dArr[0];
        dArr3 = dArr[1];
        if (d4 > 0.0d) {
            dArr4 = dArr[CENTER_CHANNEL_INDEX];
        } else {
            dArr4 = null;
        }
        if (z) {
            dArr5 = dArr[4];
        } else {
            dArr5 = null;
        }
        if (z) {
            dArr6 = dArr[5];
        } else {
            dArr6 = null;
        }
        if (i >= 8) {
            dArr7 = dArr[6];
        } else {
            dArr7 = null;
        }
        if (i >= 8) {
            dArr8 = dArr[DYN_PAIR_COUNT];
        } else {
            dArr8 = null;
        }
        if (z2) {
            dArr9 = dArr[8];
        } else {
            dArr9 = null;
        }
        if (z2) {
            dArr10 = dArr[c];
        } else {
            dArr10 = null;
        }
        if (z2) {
            dArr11 = dArr[10];
        } else {
            dArr11 = null;
        }
        if (z2) {
        }
        dArr12 = dArr8;
        double d311 = this.hallInHpL;
        double d312 = this.hallInHpR;
        double d313 = this.hallDamp0;
        double d314 = this.hallDamp1;
        double d315 = this.hallDamp2;
        double d316 = this.hallDamp3;
        int i110 = this.hallErWritePos;
        int i111 = this.hallWritePos;
        d8 = this.hallLfoCos0;
        d9 = this.hallLfoSin0;
        d10 = this.hallLfoCos1;
        d11 = this.hallLfoSin1;
        d12 = this.hallLfoCosStep0;
        d13 = this.hallLfoSinStep0;
        d14 = this.hallLfoCosStep1;
        d15 = this.hallLfoSinStep1;
        d16 = this.hallLfoDepthSamples;
        i3 = this.hallTap0;
        i4 = this.hallTap1;
        i5 = this.hallTap2;
        i6 = this.hallTap3;
        i7 = this.hallErTap1;
        i8 = this.hallErTap2;
        i9 = this.hallErTap3;
        dFpScanHallModulated = d316;
        i10 = i110;
        double[] dArr110 = dArr10;
        dArr13 = dArr4;
        i11 = i111;
        dArr14 = dArr6;
        i12 = 0;
        dArr15 = dArr9;
        d17 = d313;
        dFpScanHallModulated2 = d314;
        dFpScanHallModulated3 = d315;
        d18 = d311;
        d19 = d312;
        while (i12 < i2) {
            double d317 = dArr2[i12];
            double d318 = dArr3[i12];
            if (dArr13 != null) {
                d20 = dArr13[i12] * d4;
            } else {
                d20 = 0.0d;
            }
            double d319 = d317 + d20;
            double d410 = d318 + d20;
            double d411 = d18 + ((d319 - d18) * d28);
            double d412 = d19 + ((d410 - d19) * d28);
            double d413 = d319 - d411;
            double d414 = d410 - d412;
            double[] dArr111 = this.hallErBufL;
            dArr111[i10] = d413;
            double[] dArr112 = this.hallErBufR;
            dArr112[i10] = d414;
            int i112 = (i10 - i7) & 4095;
            double d415 = dArr112[i112] * 0.42d;
            int i26 = (i10 - i8) & 4095;
            double d416 = d415 + (dArr111[i26] * 0.3d);
            int i27 = (i10 - i9) & 4095;
            d21 = d416 - (dArr112[i27] * 0.22d);
            d22 = ((dArr111[i112] * 0.42d) + (dArr112[i26] * 0.3d)) - (dArr111[i27] * 0.22d);
            int i28 = (i10 + 1) & 4095;
            double d417 = (d8 * d12) - (d9 * d13);
            d9 = (d9 * d12) + (d8 * d13);
            double d418 = (d10 * d14) - (d11 * d15);
            d11 = (d11 * d14) + (d10 * d15);
            double d419 = d9 * d16;
            double d510 = d11 * d16;
            double d511 = dFpScanHallModulated2;
            double dFpScanHallModulated5 = fpScanHallModulated(this.hallLine0, i11, ((double) i3) + d419);
            i13 = i12;
            int i29 = i3;
            d17 += dCoerceIn2 * (dFpScanHallModulated5 - d17);
            dFpScanHallModulated2 = d511 + ((fpScanHallModulated(this.hallLine1, i11, ((double) i4) - d419) - d511) * dCoerceIn2);
            dFpScanHallModulated3 += (fpScanHallModulated(this.hallLine2, i11, ((double) i5) + d510) - dFpScanHallModulated3) * dCoerceIn2;
            dFpScanHallModulated += (fpScanHallModulated(this.hallLine3, i11, ((double) i6) - d510) - dFpScanHallModulated) * dCoerceIn2;
            double d512 = d17 + dFpScanHallModulated2;
            double d513 = (d512 + dFpScanHallModulated3 + dFpScanHallModulated) * 0.5d;
            int i210 = i5;
            this.hallLine0[i11] = (d413 * 0.6d) + ((d513 - d17) * dCoerceIn);
            int i211 = i6;
            this.hallLine1[i11] = ((-d414) * 0.6d) + ((d513 - dFpScanHallModulated2) * dCoerceIn);
            this.hallLine2[i11] = ((d413 + d414) * 0.45d) + ((d513 - dFpScanHallModulated3) * dCoerceIn);
            this.hallLine3[i11] = ((d413 - d414) * 0.45d) + ((d513 - dFpScanHallModulated) * dCoerceIn);
            i11 = (i11 + 1) & HALL_RING_MASK;
            double d514 = d17 - dFpScanHallModulated2;
            dArr2[i13] = (d317 * d27) + (((((d514 + dFpScanHallModulated3) - dFpScanHallModulated) * 0.5d) + (d21 * d3)) * d26);
            dArr3[i13] = (d318 * d27) + (((((d512 - dFpScanHallModulated3) - dFpScanHallModulated) * 0.5d) + (d22 * d3)) * d26);
            if (dArr5 != null) {
                double d515 = -d17;
                double d516 = d3 * 0.65d;
                d23 = ((((d515 + dFpScanHallModulated2) + dFpScanHallModulated3) - dFpScanHallModulated) * 0.5d) + (d22 * d516);
                d24 = (((d515 - dFpScanHallModulated2) + dFpScanHallModulated3 + dFpScanHallModulated) * 0.5d) + (d516 * d21);
                dArr5[i13] = (dArr5[i13] * d27) + (d23 * d6);
                dArr14[i13] = (dArr14[i13] * d27) + (d24 * d6);
                if (dArr7 != null) {
                    dArr7[i13] = dArr7[i13] + (d23 * d7);
                    dArr12[i13] = dArr12[i13] + (d24 * d7);
                }
            }
            if (dArr15 == null) {
            }
            i12 = i13 + 1;
            d10 = d418;
            d19 = d412;
            d18 = d411;
            i5 = i210;
            i6 = i211;
            i3 = i29;
            d8 = d417;
            i10 = i28;
        }
        double d62 = 1.5d - (((d8 * d8) + (d9 * d9)) * 0.5d);
        double d63 = 1.5d - (((d10 * d10) + (d11 * d11)) * 0.5d);
        this.hallLfoCos0 = d8 * d62;
        this.hallLfoSin0 = d62 * d9;
        this.hallLfoCos1 = d10 * d63;
        this.hallLfoSin1 = d11 * d63;
        this.hallInHpL = d18;
        this.hallInHpR = d19;
        this.hallDamp0 = d17;
        this.hallDamp1 = dFpScanHallModulated2;
        this.hallDamp2 = dFpScanHallModulated3;
        this.hallDamp3 = dFpScanHallModulated;
        this.hallErWritePos = i10;
        this.hallWritePos = i11;
    }

    private final void fpCommitSpanAndStage3DSubBlock(int i, int i2, double d, double d2) {
        int i3;
        double[] dArr;
        double[] dArr2;
        double[][] dArr3 = this.chBuf;
        double[] dArr4 = dArr3[0];
        double[] dArr5 = dArr3[1];
        if (Math.abs(d - 1.0d) > 0.005d) {
            double d3 = this.msLpAlpha;
            double d4 = this.msLowL;
            double d5 = this.msLowR;
            for (int i4 = 0; i4 < i2; i4++) {
                double d6 = dArr4[i4];
                double d7 = dArr5[i4];
                d4 += (d6 - d4) * d3;
                d5 += (d7 - d5) * d3;
                double d8 = d6 - d4;
                double d9 = d7 - d5;
                double d10 = (d8 + d9) * 0.5d;
                double d11 = (d8 - d9) * 0.5d * d;
                dArr4[i4] = d4 + d10 + d11;
                dArr5[i4] = (d5 + d10) - d11;
            }
            this.msLowL = d4;
            this.msLowR = d5;
        }
        if (d2 > 0.002d) {
            double d12 = this.stage3dLpAlpha;
            double d13 = this.stage3dHpAlpha;
            double d14 = this.stage3dApCoeff;
            double d15 = this.stage3dLp;
            double d16 = this.stage3dHp1;
            double d17 = this.stage3dHp2;
            double d18 = this.stage3dX1;
            double d19 = this.stage3dY1;
            if (i >= 6) {
                dArr = this.chBuf[4];
                i3 = 6;
            } else {
                i3 = 6;
                dArr = null;
            }
            double[] dArr6 = i >= i3 ? this.chBuf[5] : null;
            int i5 = i3;
            int i6 = 8;
            if (i >= 8) {
                dArr2 = this.chBuf[i5];
                i6 = 8;
            } else {
                dArr2 = null;
            }
            double[] dArr7 = i >= i6 ? this.chBuf[DYN_PAIR_COUNT] : null;
            double[] dArr8 = dArr6;
            double d20 = d18;
            double d21 = d16;
            double d22 = d17;
            double d23 = d15;
            double d24 = d19;
            int i7 = 0;
            while (i7 < i2) {
                double d25 = dArr4[i7];
                d23 += (((d25 + dArr5[i7]) * 0.5d) - d23) * d12;
                d21 += (d23 - d21) * d13;
                double d26 = d23 - d21;
                d22 += (d26 - d22) * d13;
                double d27 = d26 - d22;
                d24 = ((d27 - d24) * d14) + d20;
                double d28 = d24 * d2;
                dArr4[i7] = d25 + d28;
                dArr5[i7] = dArr5[i7] - d28;
                if (dArr != null && dArr8 != null) {
                    double d29 = 0.35d * d28;
                    dArr[i7] = dArr[i7] - d29;
                    dArr8[i7] = dArr8[i7] + d29;
                    if (dArr2 != null && dArr7 != null) {
                        double d30 = d28 * 0.42d;
                        dArr2[i7] = dArr2[i7] + d30;
                        dArr7[i7] = dArr7[i7] - d30;
                    }
                }
                i7++;
                d20 = d27;
            }
            this.stage3dLp = d23;
            this.stage3dHp1 = d21;
            this.stage3dHp2 = d22;
            this.stage3dX1 = d20;
            this.stage3dY1 = d24;
        }
    }

    private final void fpCommitWaitAndGainSubBlock(int i, int i2) {
        double d;
        double d2;
        int i3;
        int i4 = i;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            double d3 = 0.001d;
            double d4 = 1.0d;
            if (this.currentDelaySamples[i6] > 0.001d || this.targetDelaySamples[i6] > 0.001d || Math.abs(this.currentChGain[i6] - 1.0d) > 2.0E-4d || Math.abs(this.targetChGain[i6] - 1.0d) > 2.0E-4d) {
                int i7 = this.delayWritePos;
                double d5 = this.gainSlew;
                int i8 = 0;
                while (i8 < i4) {
                    double[] dArr = this.chBuf[i8];
                    double[] dArr2 = this.delayRing[i8];
                    double d6 = this.currentDelaySamples[i8];
                    double d7 = this.targetDelaySamples[i8];
                    double d8 = this.currentChGain[i8];
                    double d9 = this.targetChGain[i8];
                    if (d6 > d3 || d7 > d3) {
                        d = d4;
                        if (Math.abs(d6 - d7) <= 1.0E-6d && d6 >= 0.5d) {
                            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.floor(d6 - 0.5d), i5);
                            d2 = d3;
                            double d10 = d6 - ((double) iCoerceAtLeast);
                            double d11 = (d - d10) / (d10 + d);
                            double d12 = this.delayApX1[i8];
                            double d13 = this.delayApY1[i8];
                            int i9 = Math.abs(d8 - d9) <= 1.0E-4d ? 1 : i5;
                            int i10 = i7;
                            while (i5 < i2) {
                                dArr2[i10] = dArr[i5];
                                double d14 = dArr2[(i10 - iCoerceAtLeast) & 4095];
                                d13 = ((d14 - d13) * d11) + d12;
                                int i11 = (i10 + 1) & 4095;
                                if (i9 != 0) {
                                    dArr[i5] = d13 * d9;
                                } else {
                                    d8 += (d9 - d8) * d5;
                                    dArr[i5] = d13 * d8;
                                }
                                i5++;
                                i10 = i11;
                                d12 = d14;
                            }
                            this.delayApX1[i8] = d12;
                            this.delayApY1[i8] = d13;
                            double[] dArr3 = this.currentChGain;
                            if (i9 == 0) {
                                d9 = d8;
                            }
                            dArr3[i8] = d9;
                        } else {
                            d2 = d3;
                            double d15 = this.delayApX1[i8];
                            double d16 = this.delayApY1[i8];
                            int i12 = i7;
                            int i13 = 0;
                            while (i13 < i2) {
                                double d17 = dArr[i13];
                                dArr2[i12] = d17;
                                d6 = Math.abs(d7 - d6) <= 0.003d ? d7 : d7 > d6 ? d6 + 0.003d : d6 - 0.003d;
                                if (d6 <= d2) {
                                    i3 = i12;
                                    d15 = d17;
                                } else {
                                    if (d6 >= 0.5d) {
                                        i13 = i13;
                                        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) Math.floor(d6 - 0.5d), 0);
                                        int i14 = i12;
                                        double d18 = d6 - ((double) iCoerceAtLeast2);
                                        double d19 = dArr2[(i14 - iCoerceAtLeast2) & 4095];
                                        double d20 = (((d - d18) / (d18 + d)) * (d19 - d16)) + d15;
                                        d15 = d19;
                                        i3 = i14;
                                        d16 = d20;
                                    } else {
                                        i3 = i12;
                                        double d21 = ((double) i3) - d6;
                                        int iFloor = (int) Math.floor(d21);
                                        double d22 = dArr2[iFloor & 4095];
                                        d15 = d22 + ((dArr2[(iFloor + 1) & 4095] - d22) * (d21 - ((double) iFloor)));
                                    }
                                    d8 += (d9 - d8) * d5;
                                    dArr[i13] = d16 * d8;
                                    i12 = (i3 + 1) & 4095;
                                    i13++;
                                    i2 = i2;
                                }
                                d16 = d15;
                                d8 += (d9 - d8) * d5;
                                dArr[i13] = d16 * d8;
                                i12 = (i3 + 1) & 4095;
                                i13++;
                                i2 = i2;
                            }
                            this.currentDelaySamples[i8] = d6;
                            this.delayApX1[i8] = d15;
                            this.delayApY1[i8] = d16;
                            this.currentChGain[i8] = d8;
                        }
                    } else {
                        int i15 = Math.abs(d8 - d9) <= 1.0E-4d ? 1 : i5;
                        int i16 = (i15 == 0 || Math.abs(d9 - d4) > 1.0E-4d) ? i5 : 1;
                        double d23 = 0.0d;
                        d = d4;
                        int i17 = i7;
                        for (int i18 = i5; i18 < i2; i18++) {
                            d23 = dArr[i18];
                            dArr2[i17] = d23;
                            i17 = (i17 + 1) & 4095;
                            if (i16 == 0) {
                                if (i15 == 0) {
                                    d8 += (d9 - d8) * d5;
                                }
                                dArr[i18] = d23 * d8;
                            }
                        }
                        this.delayApX1[i8] = d23;
                        this.delayApY1[i8] = d23;
                        double[] dArr4 = this.currentChGain;
                        if (i15 == 0) {
                            d9 = d8;
                        }
                        dArr4[i8] = d9;
                        d2 = d3;
                    }
                    i8++;
                    i4 = i;
                    d4 = d;
                    d3 = d2;
                    i5 = 0;
                }
                this.delayWritePos = (i7 + i2) & 4095;
                return;
            }
        }
    }

    private final void fpCommitLimitAndPackSubBlock(byte[] bArr, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        long j;
        double d;
        double dCoerceIn;
        double d2;
        double d3;
        double dCoerceIn2;
        int i5;
        int iCoerceIn;
        int i6;
        int i7;
        int i8;
        double[] dArr;
        int i9 = i3 * CENTER_CHANNEL_INDEX;
        int i10 = this.lookaheadSamples;
        double d4 = this.limAttackAlpha;
        double d5 = this.limFastRelAlpha;
        double d6 = this.limSlowAtkAlpha;
        double d7 = this.limSlowRelAlpha;
        double d8 = this.lfeLimRelAlpha;
        int i11 = this.limWritePos;
        long j2 = this.limSampleSeq;
        int i12 = this.limDequeHead;
        int i13 = this.limDequeTail;
        int i14 = this.lfeLimDequeHead;
        int i15 = this.lfeLimDequeTail;
        double d9 = this.smoothLimGainFast;
        double d10 = this.smoothLimGainSlow;
        double d11 = this.smoothLfeLimGain;
        double d12 = this.meterOutPeak;
        double d13 = this.meterMinLimGain;
        long j3 = this.ditherSeed;
        long j4 = j2;
        int i16 = i14;
        int i17 = i15;
        int i18 = 0;
        int i19 = i11;
        int i20 = i12;
        int i21 = i13;
        double d14 = d9;
        double d15 = d10;
        while (i18 < i2) {
            int i22 = i18;
            double d16 = 0.0d;
            double d17 = 0.0d;
            for (int i23 = 0; i23 < i4; i23++) {
                double d18 = this.chBuf[i23][i22];
                this.limDelayRing[i23][i19] = d18;
                this.dryDelayRing[i23][i19] = this.dryBuf[i23][i22];
                double dAbs = Math.abs(d18);
                if (z && i23 == LFE_CHANNEL_INDEX) {
                    d17 = dAbs;
                } else if (dAbs > d16) {
                    d16 = dAbs;
                }
            }
            long j5 = 1 + j4;
            while (true) {
                j = j5;
                if (i21 == i20) {
                    break;
                }
                double[] dArr2 = this.limDequeVal;
                int i24 = (i21 - 1) & LOOKAHEAD_RING_MASK;
                if (dArr2[i24] > d16) {
                    break;
                }
                i21 = i24;
                j5 = j;
            }
            this.limDequeIdx[i21] = j4;
            this.limDequeVal[i21] = d16;
            int i25 = (i21 + 1) & LOOKAHEAD_RING_MASK;
            while (i20 != i25 && j4 - this.limDequeIdx[i20] >= i10) {
                i20 = (i20 + 1) & LOOKAHEAD_RING_MASK;
            }
            double d19 = this.limDequeVal[i20];
            if (d19 > LIMITER_THRESHOLD) {
                d = 0.88d;
                dCoerceIn = RangesKt.coerceIn(((INSTANCE.fastTanh$ext_car_dsp_eq((d19 - LIMITER_THRESHOLD) / LIMITER_HEADROOM) * LIMITER_HEADROOM) + LIMITER_THRESHOLD) / d19, 0.02d, 1.0d);
            } else {
                d = 0.88d;
                dCoerceIn = 1.0d;
            }
            d14 += (dCoerceIn - d14) * (dCoerceIn < d14 ? d4 : d5);
            d15 += (dCoerceIn - d15) * (dCoerceIn < d15 ? d6 : d7);
            double d20 = d14 < d15 ? d14 : d15;
            if (z) {
                do {
                    if (i17 == i16) {
                        i6 = i17;
                        break;
                    } else {
                        dArr = this.lfeLimDequeVal;
                        i6 = i17;
                        i17 = (i6 - 1) & LOOKAHEAD_RING_MASK;
                    }
                } while (dArr[i17] <= d17);
                this.lfeLimDequeIdx[i6] = j4;
                this.lfeLimDequeVal[i6] = d17;
                int i26 = (i6 + 1) & LOOKAHEAD_RING_MASK;
                while (true) {
                    if (i16 == i26) {
                        i7 = i16;
                        i8 = i26;
                        break;
                    }
                    i7 = i16;
                    i8 = i26;
                    if (j4 - this.lfeLimDequeIdx[i16] < i10) {
                        break;
                    }
                    i16 = (i7 + 1) & LOOKAHEAD_RING_MASK;
                    i26 = i8;
                }
                double d21 = this.lfeLimDequeVal[i7];
                double dCoerceIn3 = d21 > d ? RangesKt.coerceIn(((INSTANCE.fastTanh$ext_car_dsp_eq((d21 - d) / LIMITER_HEADROOM) * LIMITER_HEADROOM) + d) / d21, 0.02d, 1.0d) : 1.0d;
                d3 = d11 + ((dCoerceIn3 - d11) * (dCoerceIn3 < d11 ? d4 : d8));
                i17 = i8;
                d2 = d3;
                i16 = i7;
            } else {
                i10 = i10;
                d2 = d11;
                d3 = 1.0d;
            }
            double d22 = (!z || d3 >= d20) ? d20 : d3;
            if (d22 < d13) {
                d13 = d22;
            }
            int i27 = (i19 - i10) & LOOKAHEAD_RING_MASK;
            i19 = (i19 + 1) & LOOKAHEAD_RING_MASK;
            double d23 = z2 ? this.wetMixBuf[i22] : 1.0d;
            int i28 = i + (i22 * i9);
            double d24 = d2;
            int i29 = 0;
            double d25 = 0.0d;
            while (i29 < i4) {
                double dFastTanh$ext_car_dsp_eq = this.limDelayRing[i29][i27] * ((z && i29 == LFE_CHANNEL_INDEX) ? d3 : d20);
                double dAbs2 = Math.abs(dFastTanh$ext_car_dsp_eq);
                if (dAbs2 > SAFETY_CEILING) {
                    dFastTanh$ext_car_dsp_eq = (dFastTanh$ext_car_dsp_eq >= 0.0d ? 1.0d : -1.0d) * ((INSTANCE.fastTanh$ext_car_dsp_eq((dAbs2 - SAFETY_CEILING) / 0.015000000000000013d) * 0.015000000000000013d) + SAFETY_CEILING);
                }
                double d26 = dFastTanh$ext_car_dsp_eq;
                if (d23 < 0.9999d) {
                    dCoerceIn2 = RangesKt.coerceIn((this.dryDelayRing[i29][i27] * (1.0d - d23)) + (d26 * d23), -1.0d, 1.0d);
                } else {
                    dCoerceIn2 = RangesKt.coerceIn(d26, -1.0d, 1.0d);
                }
                double dAbs3 = Math.abs(dCoerceIn2);
                if (dAbs3 > d12) {
                    d12 = dAbs3;
                }
                if (z3 && i29 < CENTER_CHANNEL_INDEX) {
                    d25 += dCoerceIn2;
                }
                double d27 = this.ditherErr[i29];
                if (dAbs3 < 1.0E-7d && Math.abs(d27) < 1.0E-4d) {
                    this.ditherErr[i29] = 0.0d;
                    i5 = i29;
                    iCoerceIn = 0;
                } else {
                    long j6 = j3 ^ (j3 << 13);
                    long j7 = j6 ^ (j6 >>> 7);
                    j3 = j7 ^ (j7 << 17);
                    i5 = i29;
                    double d28 = 32767.0d * dCoerceIn2;
                    iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(((((double) ((((int) (j3 >>> 48)) + (((int) (j3 >>> 32)) & 65535)) - 65536)) * INV_65536) + d28) - (d27 * 0.5d)), -32768, 32767);
                    this.ditherErr[i5] = RangesKt.coerceIn(((double) iCoerceIn) - d28, -2.0d, 2.0d);
                }
                int i30 = (i5 * CENTER_CHANNEL_INDEX) + i28;
                bArr[i30] = (byte) (iCoerceIn & LOOKAHEAD_RING_MASK);
                bArr[i30 + 1] = (byte) ((iCoerceIn >> 8) & LOOKAHEAD_RING_MASK);
                i29 = i5 + 1;
                i16 = i16;
                i27 = i27;
            }
            int i31 = i16;
            if (z3) {
                double[] dArr3 = this.monoOutBuf;
                if (i4 >= CENTER_CHANNEL_INDEX) {
                    d25 *= 0.5d;
                }
                dArr3[i22] = d25;
            }
            i18 = i22 + 1;
            i16 = i31;
            i10 = i10;
            j4 = j;
            i21 = i25;
            d11 = d24;
        }
        this.limWritePos = i19;
        this.limSampleSeq = j4;
        this.limDequeHead = i20;
        this.limDequeTail = i21;
        this.lfeLimDequeHead = i16;
        this.lfeLimDequeTail = i17;
        this.smoothLimGainFast = d14;
        this.smoothLimGainSlow = d15;
        this.smoothLfeLimGain = d11;
        this.meterOutPeak = d12;
        this.meterMinLimGain = d13;
        this.ditherSeed = j3;
    }

    private final void fpOpPackUnlimitedSubBlock(byte[] bArr, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        int i5;
        double dCoerceIn;
        int iCoerceIn;
        int i6 = CENTER_CHANNEL_INDEX;
        int i7 = i3 * CENTER_CHANNEL_INDEX;
        double d = this.meterOutPeak;
        long j = this.ditherSeed;
        int i8 = 0;
        while (i8 < i2) {
            double d2 = z ? this.wetMixBuf[i8] : 1.0d;
            int i9 = i + (i8 * i7);
            double d3 = 0.0d;
            int i10 = 0;
            while (i10 < i4) {
                double d4 = this.chBuf[i10][i8];
                if (d2 < 0.9999d) {
                    dCoerceIn = RangesKt.coerceIn((this.dryBuf[i10][i8] * (1.0d - d2)) + (d4 * d2), -1.0d, 1.0d);
                } else {
                    dCoerceIn = RangesKt.coerceIn(d4, -1.0d, 1.0d);
                }
                double dAbs = Math.abs(dCoerceIn);
                if (dAbs > d) {
                    d = dAbs;
                }
                if (z2 && i10 < i6) {
                    d3 += dCoerceIn;
                }
                double d5 = this.ditherErr[i10];
                if (dAbs < 1.0E-7d && Math.abs(d5) < 1.0E-4d) {
                    this.ditherErr[i10] = 0.0d;
                    iCoerceIn = 0;
                } else {
                    long j2 = j ^ (j << 13);
                    long j3 = j2 ^ (j2 >>> 7);
                    j = j3 ^ (j3 << 17);
                    double d6 = dCoerceIn * 32767.0d;
                    iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(((((double) ((((int) (j >>> 48)) + (((int) (j >>> 32)) & 65535)) - 65536)) * INV_65536) + d6) - (d5 * 0.5d)), -32768, 32767);
                    this.ditherErr[i10] = RangesKt.coerceIn(((double) iCoerceIn) - d6, -2.0d, 2.0d);
                }
                int i11 = (i10 * CENTER_CHANNEL_INDEX) + i9;
                bArr[i11] = (byte) (iCoerceIn & LOOKAHEAD_RING_MASK);
                bArr[i11 + 1] = (byte) ((iCoerceIn >> 8) & LOOKAHEAD_RING_MASK);
                i10++;
                i7 = i7;
                d = d;
                i6 = CENTER_CHANNEL_INDEX;
            }
            int i12 = i7;
            if (z2) {
                double[] dArr = this.monoOutBuf;
                i5 = CENTER_CHANNEL_INDEX;
                if (i4 >= CENTER_CHANNEL_INDEX) {
                    d3 *= 0.5d;
                }
                dArr[i8] = d3;
            } else {
                i5 = CENTER_CHANNEL_INDEX;
            }
            i8++;
            i6 = i5;
            i7 = i12;
        }
        this.meterOutPeak = d;
        this.ditherSeed = j;
    }

    private final void fpOpCommitMeterSubBlock(int i, double d, boolean z) {
        CarDspLiveTelemetry carDspLiveTelemetry = this.telemetry;
        if (carDspLiveTelemetry == null) {
            return;
        }
        if (z) {
            int i2 = this.fftWritePos;
            for (int i3 = 0; i3 < i; i3++) {
                this.fftRing[i2] = this.monoOutBuf[i3];
                i2 = (i2 + 1) & FFT_MASK;
            }
            this.fftWritePos = i2;
        }
        int i4 = this.meterSamples + i;
        this.meterSamples = i4;
        if (i4 >= METER_HOP_SAMPLES) {
            if (z) {
                fpDeriveOctaveSpectrum(carDspLiveTelemetry);
            }
            carDspLiveTelemetry.fpAssignInPeakDb(CarDspResponseModel.INSTANCE.fpOpLinearToDb(this.meterInPeak));
            carDspLiveTelemetry.fpAssignOutPeakDb(CarDspResponseModel.INSTANCE.fpOpLinearToDb(this.meterOutPeak));
            carDspLiveTelemetry.fpAssignLimiterGainReductionDb(this.meterMinLimGain < 0.999d ? -RangesKt.coerceAtMost(CarDspResponseModel.INSTANCE.fpOpLinearToDb(this.meterMinLimGain), 0.0f) : 0.0f);
            carDspLiveTelemetry.fpAssignSampleFreqHz(this.currentSampleRate);
            carDspLiveTelemetry.fpAssignLiveChannels(this.currentChannels);
            carDspLiveTelemetry.fpAssignLiveSvcBoostDb((float) d);
            carDspLiveTelemetry.fpAssignBassGuardLive(this.bassRouting.getEnabled());
            carDspLiveTelemetry.fpAssignCut58Db(this.bassDynamics.fpFetchReduction58() * ((float) this.bassRouting.getMix()));
            carDspLiveTelemetry.fpAssignCut115Db(this.bassDynamics.fpFetchReduction115() * ((float) this.bassRouting.getMix()));
            carDspLiveTelemetry.fpAssignFinalLiveMs(System.currentTimeMillis());
            this.meterSamples = 0;
            this.meterInPeak = 0.0d;
            this.meterOutPeak = 0.0d;
            this.meterMinLimGain = 1.0d;
        }
    }

    private final void fpOpStepSmoothedFilters(double d, int i) {
        int i2;
        double d2 = d;
        double dCoerceIn = RangesKt.coerceIn(1.0d - Math.exp((-i) / (0.015d * d2)), 0.08d, 0.85d);
        double mix = this.bassRouting.getMix();
        int i3 = 0;
        boolean z = this.currentChannels >= 6 && this.bassRouting.step(d2, dCoerceIn);
        if (mix > 0.0d && this.bassRouting.getMix() == 0.0d) {
            this.bassDynamics.reset();
        }
        if (mix < 1.0d && this.bassRouting.getMix() == 1.0d) {
            int i4 = this.currentChannels;
            for (int i5 = CENTER_CHANNEL_INDEX; i5 < i4; i5++) {
                this.subHarmonicLp[i5] = 0.0d;
                this.subHarmonicHp[i5] = 0.0d;
                this.subHarmFundEnv[i5] = 0.0d;
                this.subHarmDc[i5] = 0.0d;
                this.subHarmOutLp[i5] = 0.0d;
            }
        }
        boolean z2 = z;
        boolean z3 = false;
        while (i3 < 10) {
            double d3 = this.targetBandGains[i3] - this.smoothBandGains[i3];
            if (Math.abs(d3) > 0.01d) {
                double d4 = Math.abs(d3) < 0.05d ? this.targetBandGains[i3] : this.smoothBandGains[i3] + (d3 * dCoerceIn);
                this.smoothBandGains[i3] = d4;
                i2 = i3;
                CarDspResponseModel.INSTANCE.fpConfigureFilterFreq(this.eqFilters[i3], i2, d2, d4);
                if (Math.abs(this.targetBandGains[i2] - d4) > 0.01d) {
                    z3 = true;
                    z2 = true;
                } else {
                    z3 = true;
                }
            } else {
                i2 = i3;
            }
            i3 = i2 + 1;
            d2 = d;
        }
        double d5 = this.targetSubDb - this.smoothSubDb;
        if (Math.abs(d5) > 0.01d) {
            double d6 = Math.abs(d5) < 0.05d ? this.targetSubDb : this.smoothSubDb + (d5 * dCoerceIn);
            this.smoothSubDb = d6;
            this.subBassShelf.fpAssignLowShelf(d, 62.0d, 0.78d, d6);
            if (Math.abs(this.targetSubDb - this.smoothSubDb) > 0.01d) {
                z3 = true;
                z2 = true;
            } else {
                z3 = true;
            }
        }
        double d7 = this.targetAuxSubDb - this.smoothAuxSubDb;
        if (Math.abs(d7) > 0.01d) {
            double d8 = Math.abs(d7) < 0.05d ? this.targetAuxSubDb : this.smoothAuxSubDb + (d7 * dCoerceIn);
            this.smoothAuxSubDb = d8;
            this.auxiliaryShelf.fpAssignLowShelf(d, 62.0d, 0.78d, d8);
            if (Math.abs(this.targetAuxSubDb - this.smoothAuxSubDb) > 0.01d) {
                z3 = true;
                z2 = true;
            } else {
                z3 = true;
            }
        }
        double d9 = this.targetVocalDb - this.smoothVocalDb;
        if (Math.abs(d9) > 0.01d) {
            double d10 = Math.abs(d9) < 0.05d ? this.targetVocalDb : this.smoothVocalDb + (d9 * dCoerceIn);
            this.smoothVocalDb = d10;
            this.vocalClarityPeak.setPeaking(d, 2700.0d, 1.05d, d10);
            if (Math.abs(this.targetVocalDb - this.smoothVocalDb) > 0.01d) {
                z3 = true;
                z2 = true;
            } else {
                z3 = true;
            }
        }
        double d11 = this.targetAirDb - this.smoothAirDb;
        if (Math.abs(d11) > 0.01d) {
            double d12 = Math.abs(d11) < 0.05d ? this.targetAirDb : this.smoothAirDb + (d11 * dCoerceIn);
            this.smoothAirDb = d12;
            this.airShelf.fpAssignHighShelf(d, 10500.0d, 0.72d, d12);
            if (Math.abs(this.targetAirDb - this.smoothAirDb) > 0.01d) {
                z3 = true;
                z2 = true;
            } else {
                z3 = true;
            }
        }
        if (z3) {
            fpRebuildLiveScreenMasks();
        }
        this.filtersSettled = !z2;
    }

    private final void fpRebuildLiveScreenMasks() {
        int i = 0;
        for (int i2 = this.currentChannels >= 6 ? LFE_CHANNEL_INDEX : 0; i2 < 10; i2++) {
            if (!this.eqFilters[i2].getIsIdentity()) {
                this.activeEqIndices[i] = i2;
                i++;
            }
        }
        this.activeEqCount = i;
        this.subShelfActive = !this.subBassShelf.getIsIdentity();
        this.auxShelfActive = !this.auxiliaryShelf.getIsIdentity();
        this.vocalPeakActive = !this.vocalClarityPeak.getIsIdentity();
        this.airShelfActive = !this.airShelf.getIsIdentity();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpPatchSeatDelaysAndChGains(CarDspConfig carDspConfig, int i, double d) throws NoWhenBranchMatchedException {
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int[] iArr2;
        double dCoerceIn = RangesKt.coerceIn((((double) RangesKt.coerceIn(carDspConfig.fpFetchDriverWaitMs(), 0.0f, 3.5f)) * d) / 1000.0d, 0.0d, 3072.0d);
        ArraysKt.fill$default(this.targetDelaySamples, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.targetChGain, 1.0d, 0, 0, 6, (Object) null);
        int i7 = WhenMappings.$EnumSwitchMapping$1[carDspConfig.fpFetchSeatProfile().ordinal()];
        int i8 = 11;
        if (i7 != 1) {
            i3 = 5;
            i4 = 0;
            i2 = 1;
            i5 = 10;
            i6 = DYN_PAIR_COUNT;
            if (i7 == CENTER_CHANNEL_INDEX) {
                c = LFE_CHANNEL_INDEX;
                i8 = 11;
                if (i >= CENTER_CHANNEL_INDEX) {
                    this.targetDelaySamples[0] = dCoerceIn;
                    double[] dArr = this.targetChGain;
                    dArr[0] = dArr[0] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(-1.2d);
                    double[] dArr2 = this.targetChGain;
                    dArr2[1] = dArr2[1] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.2d);
                }
                if (i >= 6) {
                    double[] dArr3 = this.targetDelaySamples;
                    dArr3[CENTER_CHANNEL_INDEX] = 0.55d * dCoerceIn;
                    dArr3[4] = 0.72d * dCoerceIn;
                    double[] dArr4 = this.targetChGain;
                    dArr4[4] = dArr4[4] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(-0.8d);
                    double[] dArr5 = this.targetChGain;
                    dArr5[5] = dArr5[5] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                }
                if (i >= 8) {
                    this.targetDelaySamples[6] = 0.85d * dCoerceIn;
                    double[] dArr6 = this.targetChGain;
                    dArr6[6] = dArr6[6] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(-0.8d);
                    double[] dArr7 = this.targetChGain;
                    dArr7[DYN_PAIR_COUNT] = dArr7[DYN_PAIR_COUNT] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                }
                if (i >= 12) {
                    double[] dArr8 = this.targetDelaySamples;
                    dArr8[8] = 0.9d * dCoerceIn;
                    dArr8[10] = dCoerceIn * 0.65d;
                }
            } else if (i7 == LFE_CHANNEL_INDEX) {
                c = LFE_CHANNEL_INDEX;
                if (i >= CENTER_CHANNEL_INDEX) {
                    this.targetDelaySamples[1] = dCoerceIn;
                    double[] dArr9 = this.targetChGain;
                    dArr9[1] = dArr9[1] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(-1.2d);
                    double[] dArr10 = this.targetChGain;
                    dArr10[0] = dArr10[0] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.2d);
                }
                if (i >= 6) {
                    double[] dArr11 = this.targetDelaySamples;
                    dArr11[CENTER_CHANNEL_INDEX] = 0.55d * dCoerceIn;
                    dArr11[5] = 0.72d * dCoerceIn;
                    double[] dArr12 = this.targetChGain;
                    dArr12[5] = dArr12[5] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(-0.8d);
                    double[] dArr13 = this.targetChGain;
                    dArr13[4] = dArr13[4] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                }
                if (i >= 8) {
                    this.targetDelaySamples[DYN_PAIR_COUNT] = 0.85d * dCoerceIn;
                    double[] dArr14 = this.targetChGain;
                    dArr14[DYN_PAIR_COUNT] = dArr14[DYN_PAIR_COUNT] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(-0.8d);
                    double[] dArr15 = this.targetChGain;
                    dArr15[6] = dArr15[6] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                }
                if (i >= 12) {
                    double[] dArr16 = this.targetDelaySamples;
                    dArr16[9] = 0.9d * dCoerceIn;
                    dArr16[i8] = dCoerceIn * 0.65d;
                }
            } else {
                if (i7 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (i >= 6) {
                    double dFpOpDbToLinear = CarDspResponseModel.INSTANCE.fpOpDbToLinear(-3.5d);
                    double dFpOpDbToLinear2 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.2d);
                    double[] dArr17 = this.targetChGain;
                    dArr17[0] = dArr17[0] * dFpOpDbToLinear;
                    dArr17[1] = dArr17[1] * dFpOpDbToLinear;
                    dArr17[CENTER_CHANNEL_INDEX] = dArr17[CENTER_CHANNEL_INDEX] * dFpOpDbToLinear;
                    c = LFE_CHANNEL_INDEX;
                    double[] dArr18 = this.targetDelaySamples;
                    double d2 = 0.85d * dCoerceIn;
                    dArr18[4] = d2;
                    dArr18[5] = d2;
                    dArr17[4] = dArr17[4] * dFpOpDbToLinear2;
                    dArr17[5] = dArr17[5] * dFpOpDbToLinear2;
                    if (i >= 8) {
                        double d3 = 0.55d * dCoerceIn;
                        dArr18[6] = d3;
                        dArr18[DYN_PAIR_COUNT] = d3;
                        dArr17[6] = dArr17[6] * dFpOpDbToLinear2;
                        dArr17[DYN_PAIR_COUNT] = dArr17[DYN_PAIR_COUNT] * dFpOpDbToLinear2;
                    }
                    if (i >= 12) {
                        dArr17[8] = dArr17[8] * dFpOpDbToLinear;
                        dArr17[9] = dArr17[9] * dFpOpDbToLinear;
                        double d4 = dCoerceIn * 0.75d;
                        dArr18[10] = d4;
                        dArr18[11] = d4;
                        dArr17[10] = dArr17[10] * dFpOpDbToLinear2;
                        dArr17[11] = dArr17[11] * dFpOpDbToLinear2;
                    }
                } else {
                    c = LFE_CHANNEL_INDEX;
                }
                i8 = 11;
            }
        } else {
            i2 = 1;
            c = LFE_CHANNEL_INDEX;
            i8 = 11;
            i3 = 5;
            i4 = 0;
            i5 = 10;
            i6 = DYN_PAIR_COUNT;
        }
        int iCoerceIn = RangesKt.coerceIn(carDspConfig.fpFetchBalance(), -10, i5);
        if (iCoerceIn != 0) {
            double dFpOpDbToLinear3 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(((double) (-Math.abs(iCoerceIn))) * 1.1d);
            if (iCoerceIn < 0) {
                int i9 = i3;
                iArr2 = new int[i9];
                iArr2[i4] = i2;
                iArr2[i2] = i9;
                iArr2[CENTER_CHANNEL_INDEX] = i6;
                iArr2[c] = 9;
                iArr2[4] = i8;
            } else {
                iArr2 = new int[i3];
                iArr2[i4] = i4;
                iArr2[i2] = 4;
                iArr2[CENTER_CHANNEL_INDEX] = 6;
                iArr2[c] = 8;
                iArr2[4] = 10;
            }
            int length = iArr2.length;
            for (int i10 = i4; i10 < length; i10++) {
                int i11 = iArr2[i10];
                if (i11 < i) {
                    double[] dArr19 = this.targetChGain;
                    dArr19[i11] = dArr19[i11] * dFpOpDbToLinear3;
                }
            }
        }
        int iCoerceIn2 = RangesKt.coerceIn(carDspConfig.fpFetchFader(), -10, 10);
        if (iCoerceIn2 != 0 && i >= 6) {
            double dFpOpDbToLinear4 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(((double) (-Math.abs(iCoerceIn2))) * 1.1d);
            if (iCoerceIn2 > 0) {
                iArr = new int[6];
                iArr[i4] = 4;
                iArr[i2] = 5;
                iArr[CENTER_CHANNEL_INDEX] = 6;
                iArr[c] = i6;
                iArr[4] = 10;
                iArr[5] = i8;
            } else {
                iArr = new int[5];
                iArr[i4] = i4;
                iArr[i2] = i2;
                iArr[CENTER_CHANNEL_INDEX] = CENTER_CHANNEL_INDEX;
                iArr[c] = 8;
                iArr[4] = 9;
            }
            int length2 = iArr.length;
            for (int i12 = i4; i12 < length2; i12++) {
                int i13 = iArr[i12];
                if (i13 < i) {
                    double[] dArr20 = this.targetChGain;
                    dArr20[i13] = dArr20[i13] * dFpOpDbToLinear4;
                }
            }
        }
        if (i >= 6) {
            fpCommitTuneSpatialProfile(this.activeProfile, i, d, carDspConfig.fpFetchLfeStackGuardEnabled());
        }
    }

    private final void fpCommitTuneSpatialProfile(CarDspPreset carDspPreset, int i, double d, boolean z) {
        int iMin = Math.min(i, 8);
        switch (WhenMappings.$EnumSwitchMapping$0[carDspPreset.ordinal()]) {
            case 1:
                double[] dArr = this.targetChGain;
                dArr[CENTER_CHANNEL_INDEX] = dArr[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.5d);
                double[] dArr2 = this.targetChGain;
                dArr2[LFE_CHANNEL_INDEX] = dArr2[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(z ? 1.2d : 3.2d);
                double dFpOpDbToLinear = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.6d);
                double d2 = 0.0045d * d;
                for (int i2 = 4; i2 < iMin; i2++) {
                    double[] dArr3 = this.targetChGain;
                    dArr3[i2] = dArr3[i2] * dFpOpDbToLinear;
                    double[] dArr4 = this.targetDelaySamples;
                    dArr4[i2] = RangesKt.coerceIn(dArr4[i2] + d2, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear2 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(2.0d);
                    double d3 = d * 0.0055d;
                    for (int i3 = 8; i3 < i; i3++) {
                        double[] dArr5 = this.targetChGain;
                        dArr5[i3] = dArr5[i3] * dFpOpDbToLinear2;
                        double[] dArr6 = this.targetDelaySamples;
                        dArr6[i3] = RangesKt.coerceIn(dArr6[i3] + d3, 0.0d, 3072.0d);
                    }
                }
                break;
            case CENTER_CHANNEL_INDEX /* 2 */:
                double[] dArr7 = this.targetChGain;
                dArr7[CENTER_CHANNEL_INDEX] = dArr7[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                if (!z) {
                    double[] dArr8 = this.targetChGain;
                    dArr8[LFE_CHANNEL_INDEX] = dArr8[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.8d);
                }
                double dFpOpDbToLinear3 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.8d);
                double d4 = 0.006d * d;
                for (int i4 = 4; i4 < iMin; i4++) {
                    double[] dArr9 = this.targetChGain;
                    dArr9[i4] = dArr9[i4] * dFpOpDbToLinear3;
                    double[] dArr10 = this.targetDelaySamples;
                    dArr10[i4] = RangesKt.coerceIn(dArr10[i4] + d4, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear4 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(2.6d);
                    double d5 = 0.0075d * d;
                    for (int i5 = 8; i5 < i; i5++) {
                        double[] dArr11 = this.targetChGain;
                        dArr11[i5] = dArr11[i5] * dFpOpDbToLinear4;
                        double[] dArr12 = this.targetDelaySamples;
                        dArr12[i5] = RangesKt.coerceIn(dArr12[i5] + d5, 0.0d, 3072.0d);
                    }
                }
                break;
            case LFE_CHANNEL_INDEX /* 3 */:
                double[] dArr13 = this.targetChGain;
                dArr13[CENTER_CHANNEL_INDEX] = dArr13[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                double[] dArr14 = this.targetChGain;
                dArr14[LFE_CHANNEL_INDEX] = dArr14[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(z ? 1.4d : 3.5d);
                double dFpOpDbToLinear5 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.0d);
                double d6 = 0.0035d * d;
                for (int i6 = 4; i6 < iMin; i6++) {
                    double[] dArr15 = this.targetChGain;
                    dArr15[i6] = dArr15[i6] * dFpOpDbToLinear5;
                    double[] dArr16 = this.targetDelaySamples;
                    dArr16[i6] = RangesKt.coerceIn(dArr16[i6] + d6, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear6 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.6d);
                    double d7 = d * 0.0045d;
                    for (int i7 = 8; i7 < i; i7++) {
                        double[] dArr17 = this.targetChGain;
                        dArr17[i7] = dArr17[i7] * dFpOpDbToLinear6;
                        double[] dArr18 = this.targetDelaySamples;
                        dArr18[i7] = RangesKt.coerceIn(dArr18[i7] + d7, 0.0d, 3072.0d);
                    }
                }
                break;
            case 4:
                double[] dArr19 = this.targetChGain;
                dArr19[CENTER_CHANNEL_INDEX] = dArr19[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.0d);
                double dFpOpDbToLinear7 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(-1.8d);
                for (int i8 = 4; i8 < iMin; i8++) {
                    double[] dArr20 = this.targetChGain;
                    dArr20[i8] = dArr20[i8] * dFpOpDbToLinear7;
                }
                if (i >= 12) {
                    double dFpOpDbToLinear8 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(-1.5d);
                    for (int i9 = 8; i9 < i; i9++) {
                        double[] dArr21 = this.targetChGain;
                        dArr21[i9] = dArr21[i9] * dFpOpDbToLinear8;
                    }
                }
                break;
            case 5:
                double[] dArr22 = this.targetChGain;
                dArr22[CENTER_CHANNEL_INDEX] = dArr22[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                if (!z) {
                    double[] dArr23 = this.targetChGain;
                    dArr23[LFE_CHANNEL_INDEX] = dArr23[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.5d);
                }
                double dFpOpDbToLinear9 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.6d);
                double d8 = 0.003d * d;
                for (int i10 = 4; i10 < iMin; i10++) {
                    double[] dArr24 = this.targetChGain;
                    dArr24[i10] = dArr24[i10] * dFpOpDbToLinear9;
                    double[] dArr25 = this.targetDelaySamples;
                    dArr25[i10] = RangesKt.coerceIn(dArr25[i10] + d8, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear10 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.4d);
                    double dFpOpDbToLinear11 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.0d);
                    double d9 = 0.0045d * d;
                    double d10 = d * 0.0055d;
                    int i11 = 8;
                    while (true) {
                        if (i11 >= 10) {
                            for (int i12 = 10; i12 < 12; i12++) {
                                double[] dArr26 = this.targetChGain;
                                dArr26[i12] = dArr26[i12] * dFpOpDbToLinear11;
                                double[] dArr27 = this.targetDelaySamples;
                                dArr27[i12] = RangesKt.coerceIn(dArr27[i12] + d10, 0.0d, 3072.0d);
                            }
                        } else {
                            double[] dArr28 = this.targetChGain;
                            dArr28[i11] = dArr28[i11] * dFpOpDbToLinear10;
                            double[] dArr29 = this.targetDelaySamples;
                            dArr29[i11] = RangesKt.coerceIn(dArr29[i11] + d9, 0.0d, 3072.0d);
                            i11++;
                        }
                    }
                }
                break;
            case 6:
                double[] dArr30 = this.targetChGain;
                dArr30[CENTER_CHANNEL_INDEX] = dArr30[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.6d);
                if (!z) {
                    double[] dArr31 = this.targetChGain;
                    dArr31[LFE_CHANNEL_INDEX] = dArr31[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.0d);
                }
                double dFpOpDbToLinear12 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.6d);
                double d11 = 0.008d * d;
                for (int i13 = 4; i13 < iMin; i13++) {
                    double[] dArr32 = this.targetChGain;
                    dArr32[i13] = dArr32[i13] * dFpOpDbToLinear12;
                    double[] dArr33 = this.targetDelaySamples;
                    dArr33[i13] = RangesKt.coerceIn(dArr33[i13] + d11, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear13 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(3.2d);
                    double d12 = 0.011d * d;
                    for (int i14 = 8; i14 < i; i14++) {
                        double[] dArr34 = this.targetChGain;
                        dArr34[i14] = dArr34[i14] * dFpOpDbToLinear13;
                        double[] dArr35 = this.targetDelaySamples;
                        dArr35[i14] = RangesKt.coerceIn(dArr35[i14] + d12, 0.0d, 3072.0d);
                    }
                }
                break;
            case DYN_PAIR_COUNT /* 7 */:
                double[] dArr36 = this.targetChGain;
                dArr36[CENTER_CHANNEL_INDEX] = dArr36[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(2.5d);
                if (!z) {
                    double[] dArr37 = this.targetChGain;
                    dArr37[LFE_CHANNEL_INDEX] = dArr37[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.5d);
                }
                double dFpOpDbToLinear14 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(-2.0d);
                for (int i15 = 4; i15 < i; i15++) {
                    double[] dArr38 = this.targetChGain;
                    dArr38[i15] = dArr38[i15] * dFpOpDbToLinear14;
                }
                break;
            case 8:
                double[] dArr39 = this.targetChGain;
                dArr39[CENTER_CHANNEL_INDEX] = dArr39[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.2d);
                if (!z) {
                    double[] dArr40 = this.targetChGain;
                    dArr40[LFE_CHANNEL_INDEX] = dArr40[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.2d);
                }
                double dFpOpDbToLinear15 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(-0.8d);
                double d13 = d * 0.005d;
                for (int i16 = 4; i16 < iMin; i16++) {
                    double[] dArr41 = this.targetChGain;
                    dArr41[i16] = dArr41[i16] * dFpOpDbToLinear15;
                    double[] dArr42 = this.targetDelaySamples;
                    dArr42[i16] = RangesKt.coerceIn(dArr42[i16] + d13, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear16 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                    double d14 = 0.0065d * d;
                    for (int i17 = 8; i17 < i; i17++) {
                        double[] dArr43 = this.targetChGain;
                        dArr43[i17] = dArr43[i17] * dFpOpDbToLinear16;
                        double[] dArr44 = this.targetDelaySamples;
                        dArr44[i17] = RangesKt.coerceIn(dArr44[i17] + d14, 0.0d, 3072.0d);
                    }
                }
                break;
            case 9:
                double[] dArr45 = this.targetChGain;
                dArr45[CENTER_CHANNEL_INDEX] = dArr45[CENTER_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.0d);
                if (!z) {
                    double[] dArr46 = this.targetChGain;
                    dArr46[LFE_CHANNEL_INDEX] = dArr46[LFE_CHANNEL_INDEX] * CarDspResponseModel.INSTANCE.fpOpDbToLinear(1.6d);
                }
                double dFpOpDbToLinear17 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(-0.6d);
                double d15 = 0.004d * d;
                for (int i18 = 4; i18 < iMin; i18++) {
                    double[] dArr47 = this.targetChGain;
                    dArr47[i18] = dArr47[i18] * dFpOpDbToLinear17;
                    double[] dArr48 = this.targetDelaySamples;
                    dArr48[i18] = RangesKt.coerceIn(dArr48[i18] + d15, 0.0d, 3072.0d);
                }
                if (i >= 12) {
                    double dFpOpDbToLinear18 = CarDspResponseModel.INSTANCE.fpOpDbToLinear(0.8d);
                    double d16 = d * 0.005d;
                    for (int i19 = 8; i19 < i; i19++) {
                        double[] dArr49 = this.targetChGain;
                        dArr49[i19] = dArr49[i19] * dFpOpDbToLinear18;
                        double[] dArr50 = this.targetDelaySamples;
                        dArr50[i19] = RangesKt.coerceIn(dArr50[i19] + d16, 0.0d, 3072.0d);
                    }
                }
                break;
        }
    }

    private final void fpTrackBypassTelemetry(byte[] bArr, int i, int i2, int i3, boolean z) {
        CarDspLiveTelemetry carDspLiveTelemetry = this.telemetry;
        if (carDspLiveTelemetry == null) {
            return;
        }
        int i4 = i3 * CENTER_CHANNEL_INDEX;
        int i5 = this.fftWritePos;
        double d = this.meterInPeak;
        int i6 = i5;
        int i7 = i;
        for (int i8 = 0; i8 < i2; i8++) {
            double d2 = ((double) ((bArr[i7] & 255) | (bArr[i7 + 1] << 8))) * INV_PCM16;
            double dAbs = Math.abs(d2);
            if (i3 >= CENTER_CHANNEL_INDEX) {
                double d3 = ((double) ((bArr[i7 + LFE_CHANNEL_INDEX] << 8) | (bArr[i7 + CENTER_CHANNEL_INDEX] & 255))) * INV_PCM16;
                d2 = (d2 + d3) * 0.5d;
                dAbs = Math.max(dAbs, Math.abs(d3));
            }
            if (dAbs > d) {
                d = dAbs;
            }
            if (z) {
                d = d;
                this.fftRing[i6] = d2;
                i6 = (i6 + 1) & FFT_MASK;
            } else {
                d = d;
            }
            i7 += i4;
        }
        double d4 = d;
        this.fftWritePos = i6;
        this.meterInPeak = d4;
        this.meterOutPeak = d4;
        int i9 = this.meterSamples + i2;
        this.meterSamples = i9;
        if (i9 >= METER_HOP_SAMPLES) {
            if (z) {
                fpDeriveOctaveSpectrum(carDspLiveTelemetry);
            }
            carDspLiveTelemetry.fpAssignInPeakDb(CarDspResponseModel.INSTANCE.fpOpLinearToDb(this.meterInPeak));
            carDspLiveTelemetry.fpAssignOutPeakDb(CarDspResponseModel.INSTANCE.fpOpLinearToDb(this.meterOutPeak));
            carDspLiveTelemetry.fpAssignLimiterGainReductionDb(0.0f);
            carDspLiveTelemetry.fpAssignSampleFreqHz(this.currentSampleRate);
            carDspLiveTelemetry.fpAssignLiveChannels(this.currentChannels);
            carDspLiveTelemetry.fpAssignLiveSvcBoostDb(0.0f);
            carDspLiveTelemetry.fpAssignFinalLiveMs(System.currentTimeMillis());
            this.meterSamples = 0;
            this.meterInPeak = 0.0d;
            this.meterOutPeak = 0.0d;
            this.meterMinLimGain = 1.0d;
        }
    }

    private final void fpRecomputeSampleFreqDerived(int i) {
        double d = i;
        this.srDouble = d;
        this.bassDynamics = new BassDynamics(d);
        double d2 = d / 2048.0d;
        for (int i2 = 0; i2 < 10; i2++) {
            double d3 = CarDspBands.INSTANCE.fpFetchHz()[i2];
            double d4 = SQRT2;
            int iCoerceIn = RangesKt.coerceIn((int) Math.floor((d3 / d4) / d2), 1, 1023);
            int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt((d3 * d4) / d2), iCoerceIn, 1023);
            this.bandBinStart[i2] = iCoerceIn;
            this.bandBinEnd[i2] = iCoerceIn2;
        }
        ArraysKt.fill$default(this.fftRing, 0.0d, 0, 0, 6, (Object) null);
        this.fftWritePos = 0;
        this.meterSamples = 0;
        double d5 = CROSSFADE_SECONDS * d;
        this.mixStep = 1.0d / RangesKt.coerceAtLeast(d5, 32.0d);
        double d6 = (-1.0d) / d5;
        this.gainSlew = 1.0d - Math.exp(d6);
        this.subLpAlpha = RangesKt.coerceIn(659.7344572538566d / d, 0.001d, 0.35d);
        this.subHpAlpha = RangesKt.coerceIn(219.9114857512855d / d, 5.0E-4d, 0.2d);
        double d7 = (-1.0d) / (0.025d * d);
        this.subEnvAlpha = 1.0d - Math.exp(d7);
        this.subDcAlpha = RangesKt.coerceIn(150.79644737231007d / d, 5.0E-4d, 0.15d);
        this.subOutLpAlpha = RangesKt.coerceIn(1256.6370614359173d / d, 0.002d, 0.45d);
        this.bassGuardAlpha = RangesKt.coerceIn(1005.3096491487338d / d, 0.002d, 0.45d);
        this.dynLowAlpha = 1.0d - Math.exp((-1130.9733552923256d) / d);
        this.dynMidAlpha = 1.0d - Math.exp((-17592.91886010284d) / d);
        this.dynLowFastAtk = 1.0d - Math.exp((-1.0d) / (0.003d * d));
        this.dynLowFastRel = 1.0d - Math.exp((-1.0d) / (0.045d * d));
        double d8 = (-1.0d) / (0.028d * d);
        this.dynLowSlowAtk = 1.0d - Math.exp(d8);
        this.dynLowSlowRel = 1.0d - Math.exp((-1.0d) / (0.16d * d));
        this.dynMidFastAtk = 1.0d - Math.exp((-1.0d) / (0.0025d * d));
        this.dynMidFastRel = 1.0d - Math.exp((-1.0d) / (0.035d * d));
        this.dynMidSlowAtk = 1.0d - Math.exp((-1.0d) / (0.022d * d));
        this.dynMidSlowRel = 1.0d - Math.exp((-1.0d) / (0.115d * d));
        double d9 = (-1.0d) / (0.002d * d);
        this.dynHighFastAtk = 1.0d - Math.exp(d9);
        this.dynHighFastRel = 1.0d - Math.exp(d8);
        double d10 = (-1.0d) / (0.018d * d);
        this.dynHighSlowAtk = 1.0d - Math.exp(d10);
        double d11 = (-1.0d) / (0.09d * d);
        this.dynHighSlowRel = 1.0d - Math.exp(d11);
        this.excLpAlpha = 1.0d - Math.exp((-38955.748904513435d) / d);
        this.excHpAlpha = 1.0d - Math.exp((-15079.644737231007d) / d);
        this.excDcAlpha = 1.0d - Math.exp((-376.99111843077515d) / d);
        this.excOutLpAlpha = 1.0d - Math.exp((RangesKt.coerceAtMost(15500.0d, 0.36d * d) * (-6.283185307179586d)) / d);
        this.excOutHpAlpha = 1.0d - Math.exp((-30159.289474462013d) / d);
        this.excSibLpAlpha = 1.0d - Math.exp((-53407.07511102648d) / d);
        this.excSibHpAlpha = 1.0d - Math.exp((-34557.51918948772d) / d);
        this.excSibAtk = 1.0d - Math.exp(d9);
        this.excSibRel = 1.0d - Math.exp(d7);
        this.tubeLpAlpha = 1.0d - Math.exp((-20106.192982974677d) / d);
        this.tubeHpAlpha = 1.0d - Math.exp((-565.4866776461628d) / d);
        this.tubeDcAlpha = 1.0d - Math.exp((-175.92918860102841d) / d);
        this.tubeEnvAtk = 1.0d - Math.exp(d6);
        this.tubeEnvRel = 1.0d - Math.exp(d11);
        this.tubeXfmrLpAlpha = 1.0d - Math.exp((-1005.3096491487338d) / d);
        this.msLpAlpha = RangesKt.coerceIn(753.9822368615503d / d, 0.001d, 0.45d);
        this.stage3dLpAlpha = 1.0d - Math.exp((-47123.8898038469d) / d);
        this.stage3dHpAlpha = 1.0d - Math.exp((-2010.6192982974676d) / d);
        this.hallInHpAlpha = RangesKt.coerceIn(879.645943005142d / d, 0.002d, 0.35d);
        int iCoerceIn3 = RangesKt.coerceIn(MathKt.roundToInt(d * 0.0015d), 16, 248);
        this.lookaheadSamples = iCoerceIn3;
        this.limAttackAlpha = 1.0d - Math.exp((-1.0d) / RangesKt.coerceAtLeast(((double) iCoerceIn3) * 0.32d, 4.0d));
        this.limFastRelAlpha = 1.0d - Math.exp(d6);
        this.limSlowAtkAlpha = 1.0d - Math.exp(d10);
        this.limSlowRelAlpha = 1.0d - Math.exp((-1.0d) / (d * 0.085d));
        this.lfeLimRelAlpha = 1.0d - Math.exp((-1.0d) / (d * 0.055d));
        this.hallErTap1 = RangesKt.coerceIn(MathKt.roundToInt(d * 0.0113d), 32, 4088);
        this.hallErTap2 = RangesKt.coerceIn(MathKt.roundToInt(0.0177d * d), 64, 4088);
        this.hallErTap3 = RangesKt.coerceIn(MathKt.roundToInt(0.0231d * d), 96, 4088);
        this.hallTap0 = RangesKt.coerceIn(MathKt.roundToInt(0.0297d * d), 64, 8160);
        this.hallTap1 = RangesKt.coerceIn(MathKt.roundToInt(0.0371d * d), 96, 8160);
        this.hallTap2 = RangesKt.coerceIn(MathKt.roundToInt(0.0439d * d), COEFF_BLOCK_FRAMES, 8160);
        this.hallTap3 = RangesKt.coerceIn(MathKt.roundToInt(0.0533d * d), 160, 8160);
        this.hallLfoDepthSamples = RangesKt.coerceIn(d * 2.8E-4d, 2.0d, 24.0d);
        double d12 = 2.701769682087222d / d;
        double d13 = 4.209734155810323d / d;
        this.hallLfoCosStep0 = Math.cos(d12);
        this.hallLfoSinStep0 = Math.sin(d12);
        this.hallLfoCosStep1 = Math.cos(d13);
        this.hallLfoSinStep1 = Math.sin(d13);
        double dTan = Math.tan(3612.831551628262d / d);
        this.stage3dApCoeff = RangesKt.coerceIn((dTan - 1.0d) / (dTan + 1.0d), -0.96d, 0.96d);
        MultiChannelBiquad.setHighPass$default(this.lfeSubsonicHp, d, 25.0d, 0.0d, 4, null);
    }

    private final double fpScanHallModulated(double[] dArr, int i, double d) {
        double d2 = ((double) (i + HALL_RING_SIZE)) - d;
        int i2 = (int) d2;
        double d3 = d2 - ((double) i2);
        double d4 = dArr[i2 & HALL_RING_MASK];
        return d4 + ((dArr[(i2 + 1) & HALL_RING_MASK] - d4) * d3);
    }

    private final void fpDeriveOctaveSpectrum(CarDspLiveTelemetry carDspLiveTelemetry) {
        float f;
        float f2;
        int i = this.fftWritePos;
        for (int i2 = 0; i2 < FFT_SIZE; i2++) {
            this.fftRe[i2] = this.fftRing[i] * FFT_WINDOW[i2];
            this.fftIm[i2] = 0.0d;
            i = (i + 1) & FFT_MASK;
        }
        for (int i3 = 0; i3 < FFT_SIZE; i3++) {
            int i4 = FFT_BIT_REV[i3];
            if (i3 < i4) {
                double[] dArr = this.fftRe;
                double d = dArr[i3];
                dArr[i3] = dArr[i4];
                dArr[i4] = d;
            }
        }
        for (int i5 = CENTER_CHANNEL_INDEX; i5 <= FFT_SIZE; i5 <<= 1) {
            int i6 = i5 >> 1;
            int i7 = FFT_SIZE / i5;
            for (int i8 = 0; i8 < FFT_SIZE; i8 += i5) {
                int i9 = 0;
                for (int i10 = 0; i10 < i6; i10++) {
                    double d2 = FFT_COS[i9];
                    double d3 = FFT_SIN[i9];
                    double[] dArr2 = this.fftRe;
                    int i11 = i8 + i10;
                    double d4 = dArr2[i11];
                    double[] dArr3 = this.fftIm;
                    double d5 = dArr3[i11];
                    int i12 = i11 + i6;
                    double d6 = dArr2[i12];
                    double d7 = dArr3[i12];
                    double d8 = (d6 * d2) - (d7 * d3);
                    double d9 = (d6 * d3) + (d7 * d2);
                    dArr2[i11] = d4 + d8;
                    dArr3[i11] = d5 + d9;
                    dArr2[i12] = d4 - d8;
                    dArr3[i12] = d5 - d9;
                    i9 += i7;
                }
            }
        }
        for (int i13 = 0; i13 < 10; i13++) {
            int i14 = this.bandBinStart[i13];
            int i15 = this.bandBinEnd[i13];
            double d10 = 0.0d;
            if (i14 <= i15) {
                while (true) {
                    double d11 = this.fftRe[i14];
                    double d12 = this.fftIm[i14];
                    d10 += (d11 * d11) + (d12 * d12);
                    if (i14 == i15) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            double dSqrt = Math.sqrt(RangesKt.coerceAtLeast(d10, 1.0E-18d)) * FFT_PARSEVAL_SCALE;
            float fCoerceIn = RangesKt.coerceIn((((dSqrt <= 1.0E-5d ? -100.0f : (float) (Math.log10(dSqrt) * 20.0d)) + (i13 * 1.15f)) + 62.0f) / 44.0f, 0.0f, 1.0f);
            float[] fArr = this.meterSmooth;
            float f3 = fArr[i13];
            if (fCoerceIn > f3) {
                f = f3 * 0.24f;
                f2 = fCoerceIn * 0.76f;
            } else {
                f = f3 * 0.76f;
                f2 = fCoerceIn * 0.24f;
            }
            fArr[i13] = f + f2;
            carDspLiveTelemetry.getBandLevels()[i13] = this.meterSmooth[i13];
        }
    }

    private final void fpRewindLimiterPhase() {
        for (double[] dArr : this.limDelayRing) {
            ArraysKt.fill$default(dArr, 0.0d, 0, 0, 6, (Object) null);
        }
        for (double[] dArr2 : this.dryDelayRing) {
            ArraysKt.fill$default(dArr2, 0.0d, 0, 0, 6, (Object) null);
        }
        this.limDequeHead = 0;
        this.limDequeTail = 0;
        this.lfeLimDequeHead = 0;
        this.lfeLimDequeTail = 0;
        this.limWritePos = 0;
        this.limSampleSeq = 0L;
        this.smoothLimGainFast = 1.0d;
        this.smoothLimGainSlow = 1.0d;
        this.smoothLfeLimGain = 1.0d;
    }

    private final void fpPurgeSoundHistory() {
        this.bassDynamics.reset();
        this.bassRouting.clearHistory();
        for (MultiChannelBiquad multiChannelBiquad : this.eqFilters) {
            multiChannelBiquad.reset();
        }
        this.subBassShelf.reset();
        this.auxiliaryShelf.reset();
        this.vocalClarityPeak.reset();
        this.airShelf.reset();
        this.lfeSubsonicHp.reset();
        ArraysKt.fill$default(this.subHarmonicLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.subHarmonicHp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.subHarmFundEnv, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.subHarmDc, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.subHarmOutLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.bassGuardLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.dynLpLow, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.dynLpMid, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.pairEnvLowFast, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.pairEnvLowSlow, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.pairEnvMidFast, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.pairEnvMidSlow, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.pairEnvHighFast, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.pairEnvHighSlow, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excHp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excDc, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excPrevDriven, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excPrevHarm, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excOutLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excOutHp1, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excOutHp2, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excSibLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excSibHp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.excSibEnv, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubeLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubeHp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubeDc, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubePrevBand, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubePrevTri, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubeEnv, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubeXfmrLp, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.tubeXfmrDc, 0.0d, 0, 0, 6, (Object) null);
        this.msLowL = 0.0d;
        this.msLowR = 0.0d;
        this.stage3dLp = 0.0d;
        this.stage3dHp1 = 0.0d;
        this.stage3dHp2 = 0.0d;
        this.stage3dX1 = 0.0d;
        this.stage3dY1 = 0.0d;
        ArraysKt.fill$default(this.hallErBufL, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.hallErBufR, 0.0d, 0, 0, 6, (Object) null);
        this.hallErWritePos = 0;
        ArraysKt.fill$default(this.hallLine0, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.hallLine1, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.hallLine2, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.hallLine3, 0.0d, 0, 0, 6, (Object) null);
        this.hallWritePos = 0;
        this.hallInHpL = 0.0d;
        this.hallInHpR = 0.0d;
        this.hallDamp0 = 0.0d;
        this.hallDamp1 = 0.0d;
        this.hallDamp2 = 0.0d;
        this.hallDamp3 = 0.0d;
        this.hallLfoCos0 = 1.0d;
        this.hallLfoSin0 = 0.0d;
        this.hallLfoCos1 = 1.0d;
        this.hallLfoSin1 = 0.0d;
        ArraysKt.fill$default(this.ditherErr, 0.0d, 0, 0, 6, (Object) null);
        for (double[] dArr : this.delayRing) {
            ArraysKt.fill$default(dArr, 0.0d, 0, 0, 6, (Object) null);
        }
        this.delayWritePos = 0;
        ArraysKt.fill$default(this.delayApX1, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.delayApY1, 0.0d, 0, 0, 6, (Object) null);
        fpRewindLimiterPhase();
    }

    public void reset() {
        fpPurgeSoundHistory();
        this.bassRouting.fpRewindMix();
        ArraysKt.fill$default(this.currentDelaySamples, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.targetDelaySamples, 0.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.currentChGain, 1.0d, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.targetChGain, 1.0d, 0, 0, 6, (Object) null);
        this.initialized = false;
        this.wetMix = 1.0d;
        this.wasFullyBypassed = false;
        this.appliedConfigRevision = -1;
        this.filtersSettled = true;
        ArraysKt.fill$default(this.fftRing, 0.0d, 0, 0, 6, (Object) null);
        this.fftWritePos = 0;
        ArraysKt.fill$default(this.meterSmooth, 0.0f, 0, 0, 6, (Object) null);
        this.meterSamples = 0;
        this.meterInPeak = 0.0d;
        this.meterOutPeak = 0.0d;
        this.meterMinLimGain = 1.0d;
    }

    public void close() {
        reset();
    }

    /* JADX INFO: compiled from: CarDspEngine.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0002\b#J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0015\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0000¢\u0006\u0002\b-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspEngine$Companion;", "", "<init>", "()V", "INV_PCM16", "", "INV_65536", "CENTER_CHANNEL_INDEX", "", "LFE_CHANNEL_INDEX", "DYN_PAIR_COUNT", "COEFF_BLOCK_FRAMES", "CROSSFADE_SECONDS", "DELAY_RING_SIZE", "DELAY_RING_MASK", "MAX_DELAY_SAMPLES", "HALL_ER_RING_SIZE", "HALL_ER_RING_MASK", "HALL_RING_SIZE", "HALL_RING_MASK", "LOOKAHEAD_RING_SIZE", "LOOKAHEAD_RING_MASK", "LIMITER_THRESHOLD", "LIMITER_HEADROOM", "SAFETY_CEILING", "BASS_GUARD_KNEE", "BASS_GUARD_HEADROOM", "EXCITER_OS_COMPENSATION", "FFT_SIZE", "FFT_MASK", "METER_HOP_SAMPLES", "SQRT2", "FFT_PARSEVAL_SCALE", "fastTanh", "x", "fastTanh$ext_car_dsp_eq", "boundedTanh", "FFT_WINDOW", "", "FFT_BIT_REV", "", "FFT_COS", "FFT_SIN", "computeSvcSpeedFactor", "speedKmh", "computeSvcSpeedFactor$ext_car_dsp_eq", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {CarDspEngine.CENTER_CHANNEL_INDEX, CarDspEngine.CENTER_CHANNEL_INDEX, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double fpOpBoundedTanh(double d) {
            double d2 = d * d;
            return (d * (((105.0d + d2) * d2) + 945.0d)) / ((d2 * ((15.0d * d2) + 420.0d)) + 945.0d);
        }

        private Companion() {
        }

        public final double fastTanh$ext_car_dsp_eq(double x) {
            if (x >= 3.65d) {
                return 1.0d;
            }
            if (x <= -3.65d) {
                return -1.0d;
            }
            return fpOpBoundedTanh(x);
        }

        public final double computeSvcSpeedFactor$ext_car_dsp_eq(double speedKmh) {
            if (speedKmh <= 40.0d) {
                return 0.0d;
            }
            double dCoerceIn = RangesKt.coerceIn((speedKmh - 40.0d) / 80.0d, 0.0d, 1.0d);
            return dCoerceIn * dCoerceIn * (3.0d - (dCoerceIn * 2.0d));
        }
    }

    static {
        double d = FFT_SIZE;
        FFT_PARSEVAL_SCALE = 1.0d / (Math.sqrt(0.09375d) * d);
        double[] dArr = new double[FFT_SIZE];
        for (int i = 0; i < FFT_SIZE; i++) {
            dArr[i] = (1.0d - Math.cos((((double) i) * 6.283185307179586d) / ((double) FFT_MASK))) * 0.5d;
        }
        FFT_WINDOW = dArr;
        int[] iArr = new int[FFT_SIZE];
        for (int i2 = 0; i2 < FFT_SIZE; i2++) {
            int i3 = 0;
            int i4 = i2;
            for (int i5 = 0; i5 < 11; i5++) {
                i3 = (i3 << 1) | (i4 & 1);
                i4 >>>= 1;
            }
            iArr[i2] = i3;
        }
        FFT_BIT_REV = iArr;
        double[] dArr2 = new double[METER_HOP_SAMPLES];
        for (int i6 = 0; i6 < METER_HOP_SAMPLES; i6++) {
            dArr2[i6] = Math.cos((((double) i6) * 6.283185307179586d) / d);
        }
        FFT_COS = dArr2;
        double[] dArr3 = new double[METER_HOP_SAMPLES];
        for (int i7 = 0; i7 < METER_HOP_SAMPLES; i7++) {
            dArr3[i7] = -Math.sin((((double) i7) * 6.283185307179586d) / d);
        }
        FFT_SIN = dArr3;
    }
}
