package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlaySession.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 ò\u00012\u00020\u0001:\u0004ñ\u0001ò\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010*\u001a\u00020+H\u0002J\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001J\u0018\u0010\u008a\u0001\u001a\u00020+2\u0007\u0010\u008b\u0001\u001a\u00020KH\u0000¢\u0006\u0003\b\u008c\u0001J\u000f\u0010\u008d\u0001\u001a\u00020+H\u0000¢\u0006\u0003\b\u008e\u0001J\u0018\u0010\u008f\u0001\u001a\u00020+2\u0007\u0010\u008b\u0001\u001a\u00020KH\u0000¢\u0006\u0003\b\u0090\u0001J\u0007\u0010\u0091\u0001\u001a\u00020+J\t\u0010\u0092\u0001\u001a\u00020+H\u0016J\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\"H\u0000¢\u0006\u0003\b\u0094\u0001J\u0010\u0010\u0095\u0001\u001a\u00020\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u0019J\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010KJ&\u0010\u009d\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010K\u0012\u0004\u0012\u00020\"\u0018\u00010\u009e\u0001H\u0000¢\u0006\u0003\b\u009f\u0001J\u0019\u0010 \u0001\u001a\u00020\u00192\u0007\u0010¡\u0001\u001a\u00020K2\u0007\u0010¢\u0001\u001a\u00020\u0019J!\u0010£\u0001\u001a\u00020\u00192\u0007\u0010¡\u0001\u001a\u00020K2\u0007\u0010¢\u0001\u001a\u00020\u0019H\u0000¢\u0006\u0003\b¤\u0001J\u001c\u0010¥\u0001\u001a\u00020\u00192\b\u0010¦\u0001\u001a\u00030\u009a\u00012\u0007\u0010¡\u0001\u001a\u00020KH\u0002J\t\u0010§\u0001\u001a\u00020+H\u0002J\t\u0010¨\u0001\u001a\u00020+H\u0002J\t\u0010©\u0001\u001a\u00020+H\u0002J\u0010\u0010ª\u0001\u001a\u00020\u00192\u0007\u0010«\u0001\u001a\u00020\u0019J\u0010\u0010¬\u0001\u001a\u00020\u00192\u0007\u0010\u00ad\u0001\u001a\u00020\u001cJ\u001f\u0010®\u0001\u001a\u00020\u00192\u0016\u0010¯\u0001\u001a\u0011\u0012\u0004\u0012\u00020K\u0012\u0006\u0012\u0004\u0018\u00010\"0°\u0001J)\u0010±\u0001\u001a\u00020\u00192\b\u0010²\u0001\u001a\u00030³\u00012\u0016\u0010\u008b\u0001\u001a\u0011\u0012\u0004\u0012\u00020K\u0012\u0006\u0012\u0004\u0018\u00010\"0°\u0001J\u0019\u0010´\u0001\u001a\u00030µ\u00012\u0007\u0010¶\u0001\u001a\u00020\u0019H\u0000¢\u0006\u0003\b·\u0001J,\u0010¹\u0001\u001a\u00020\u00192\u0016\u0010¯\u0001\u001a\u0011\u0012\u0004\u0012\u00020K\u0012\u0006\u0012\u0004\u0018\u00010\"0°\u00012\t\b\u0002\u0010º\u0001\u001a\u00020KH\u0002J&\u0010»\u0001\u001a\u00020\u00192\u0007\u0010¼\u0001\u001a\u00020E2\u0007\u0010½\u0001\u001a\u00020K2\t\b\u0002\u0010º\u0001\u001a\u00020KH\u0002J\u0017\u0010¾\u0001\u001a\u00020\u00192\u000e\u0010¿\u0001\u001a\t\u0012\u0005\u0012\u00030À\u00010-J\u0012\u0010Á\u0001\u001a\u00020\u00192\u0007\u0010Â\u0001\u001a\u00020EH\u0002J\u001c\u0010Ã\u0001\u001a\u00020+2\b\u0010Ä\u0001\u001a\u00030Å\u00012\t\b\u0002\u0010Æ\u0001\u001a\u00020\u0019J\u0010\u0010Ç\u0001\u001a\u00020\u00192\u0007\u0010È\u0001\u001a\u00020\u0019J\u0010\u0010É\u0001\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020\u001cJ\u0010\u0010Ê\u0001\u001a\u00020\u00192\u0007\u0010\u00ad\u0001\u001a\u00020\u001cJ\u0010\u0010Ë\u0001\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020\u001cJ\u0007\u0010Ì\u0001\u001a\u00020+J\u001c\u0010Í\u0001\u001a\u00020\u00192\u0007\u0010Î\u0001\u001a\u00020E2\n\b\u0002\u0010Ï\u0001\u001a\u00030³\u0001J\u0010\u0010Ð\u0001\u001a\u00020\u00192\u0007\u0010Ñ\u0001\u001a\u00020\u0019J\t\u0010Ò\u0001\u001a\u00020\u0019H\u0002J\u001b\u0010Ó\u0001\u001a\u00020\u00192\u0007\u0010Ô\u0001\u001a\u00020\u001c2\u0007\u0010Â\u0001\u001a\u00020EH\u0002J\t\u0010Õ\u0001\u001a\u00020+H\u0002J\u0014\u0010Ö\u0001\u001a\u00030×\u00012\b\u0010Ø\u0001\u001a\u00030Ù\u0001H\u0002J\t\u0010Ú\u0001\u001a\u00020+H\u0002J\u001d\u0010Û\u0001\u001a\u00020+2\u0007\u0010\u008b\u0001\u001a\u00020K2\t\b\u0002\u0010Ü\u0001\u001a\u00020\u0019H\u0002J\u001a\u0010Ý\u0001\u001a\u00020+2\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020K0Þ\u0001H\u0082\bJ\u0014\u0010ß\u0001\u001a\u00030×\u00012\b\u0010Ø\u0001\u001a\u00030Ù\u0001H\u0002J\u001e\u0010à\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0-2\u000b\u0010á\u0001\u001a\u0006\u0012\u0002\b\u00030-H\u0002J\u0014\u0010â\u0001\u001a\u00030×\u00012\b\u0010Ø\u0001\u001a\u00030Ù\u0001H\u0002J\u0014\u0010ã\u0001\u001a\u00030×\u00012\b\u0010Ø\u0001\u001a\u00030Ù\u0001H\u0002J\u0012\u0010ä\u0001\u001a\u00020+2\u0007\u0010å\u0001\u001a\u00020EH\u0002J\u0012\u0010æ\u0001\u001a\u00020\u001c2\u0007\u0010ç\u0001\u001a\u00020\u001cH\u0002J\t\u0010è\u0001\u001a\u00020\u001cH\u0002J\u0011\u0010é\u0001\u001a\u00020+2\u0006\u0010\u0002\u001a\u00020qH\u0002J\t\u0010ê\u0001\u001a\u00020\u001cH\u0002J\t\u0010ë\u0001\u001a\u00020+H\u0002J\u0012\u0010ì\u0001\u001a\u00020+2\u0007\u0010í\u0001\u001a\u00020dH\u0002J\u0011\u0010î\u0001\u001a\u00020+2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\"\u0010ï\u0001\u001a\u00020+2\u0007\u0010ð\u0001\u001a\u00020K2\u000e\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020+0Þ\u0001H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010&@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c0-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001c0-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u0010/R\u0014\u00106\u001a\u000207X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0014\u0010:\u001a\u00020;X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020EX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010J\u001a\u00020KX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0012\u0012\u0004\u0012\u00020\u001c0Qj\b\u0012\u0004\u0012\u00020\u001c`RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u001e\u0010U\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u000e\u0010X\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010[\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u000e\u0010^\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010`\u001a\u00020\u00198@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010]R\u000e\u0010b\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010h\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010iR\u000e\u0010j\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020mX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020oX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010p\u001a\u0004\u0018\u00010qX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010r\u001a\u0004\u0018\u00010sX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020s0vX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010w\u001a\u00020K¢\u0006\b\n\u0000\u001a\u0004\bx\u0010MR\u0013\u0010y\u001a\u0004\u0018\u00010z¢\u0006\b\n\u0000\u001a\u0004\b{\u0010|R\u0010\u0010}\u001a\u0004\u0018\u00010zX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010~\u001a\u0004\u0018\u00010z8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010|R\u0015\u0010\u0080\u0001\u001a\u0004\u0018\u00010K8F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010MR\u0015\u0010\u0082\u0001\u001a\u0004\u0018\u00010E8F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010GR\u0013\u0010\u0084\u0001\u001a\u00020\u00198F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010]R\u0010\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010¸\u0001\u001a\u0004\u0018\u00010EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ó\u0001"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "Ljava/io/Closeable;", "socket", "Ljava/net/Socket;", "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "mfi", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "listener", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "media", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "(Ljava/net/Socket;Lcom/shilapi/xcertplay/airplay/AirPlayConfig;Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Lcom/shilapi/xcertplay/airplay/PairingStore;Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)V", "getNetworkStack", "()Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "configuredProbe", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;", "probeChecked", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mainBufferedNegotiated", "getAnchorLogs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "speechState", "Lcom/shilapi/xcertplay/airplay/CarPlaySpeechState;", "getSpeechState$shared", "()Lcom/shilapi/xcertplay/airplay/CarPlaySpeechState;", "probeLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "probeTimer", "Ljava/util/Timer;", "value", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeReport;", "mediaFormatProbeReport", "getMediaFormatProbeReport$shared", "()Lcom/shilapi/xcertplay/airplay/MediaFormatProbeReport;", "activateMediaProbe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bufferedAudioFormats", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getBufferedAudioFormats$shared", "()Ljava/util/List;", "multichannelAacFormats", "getMultichannelAacFormats$shared", "dolbyAudioFormats", "getDolbyAudioFormats$shared", "apacAudioFormats", "getApacAudioFormats$shared", "pairSetup", "Lcom/shilapi/xcertplay/airplay/PairSetup;", "getPairSetup$shared", "()Lcom/shilapi/xcertplay/airplay/PairSetup;", "pairVerify", "Lcom/shilapi/xcertplay/airplay/PairVerify;", "getPairVerify$shared", "()Lcom/shilapi/xcertplay/airplay/PairVerify;", "cipher", "Lcom/shilapi/xcertplay/airplay/ControlCipher;", "getCipher$shared", "()Lcom/shilapi/xcertplay/airplay/ControlCipher;", "setCipher$shared", "(Lcom/shilapi/xcertplay/airplay/ControlCipher;)V", "encBuf", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getEncBuf$shared", "()[B", "setEncBuf$shared", "([B)V", "deviceBtMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDeviceBtMac$shared", "()Ljava/lang/String;", "setDeviceBtMac$shared", "(Ljava/lang/String;)V", "activeStreams", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "getActiveStreams$shared", "()Ljava/util/LinkedHashSet;", "clusterStream", "getClusterStream", "()I", "clusterStreamSetups", "mainScreenToken", "mainFrameRendered", "hasRenderedMainFrame", "getHasRenderedMainFrame", "()Z", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isClosed", "isClosed$shared", "notified", "eventServer", "Ljava/net/ServerSocket;", "eventSocket", "eventCipher", "eventCseq", "pendingNightMode", "Ljava/lang/Boolean;", "firstTouchSendLogged", "touchSendFailureLogged", "touchSlots", "Lcom/shilapi/xcertplay/airplay/AirPlayTouchSlots;", "ntp", "Lcom/shilapi/xcertplay/airplay/NtpClock;", "keepAliveSocket", "Ljava/net/DatagramSocket;", "keepAliveThread", "Ljava/lang/Thread;", "eventWriteLock", "eventThreads", "Ljava/util/concurrent/CopyOnWriteArrayList;", "host", "getHost", "localAddress", "Ljava/net/InetAddress;", "getLocalAddress", "()Ljava/net/InetAddress;", "peerAddress", "remoteAddress", "getRemoteAddress$shared", "controllerId", "getControllerId", "sharedSecret", "getSharedSecret", "videoInCar", "getVideoInCar", "videoPlaybackAvailability", "Lcom/shilapi/xcertplay/airplay/VideoPlaybackAvailability;", "syncedNtp", "Ljava/math/BigInteger;", "logDebug", "message", "logDebug$shared", "videoFrameRendered", "videoFrameRendered$shared", "logTrace", "logTrace$shared", "start", "close", "mainScreenSessionToken", "mainScreenSessionToken$shared", "setClusterUiShown", "shown", "clusterContentLock", "clusterCommandLock", "clusterContent", "Lcom/shilapi/xcertplay/airplay/AirPlaySession$ClusterContent;", "requestedClusterUrl", "clusterUrl", "clusterContentRoute", "Lkotlin/Triple;", "clusterContentRoute$shared", "setClusterUrl", "url", "send", "restoreClusterUrl", "restoreClusterUrl$shared", "showClusterUrl", "content", "beginClusterContent", "clearClusterContent", "reapplyClusterContent", "changeMapZoomLevel", "zoomIn", "showViewArea", "index", "sendCommand", "command", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sendRemoteControlMessage", "streamId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setVideoPlaybackAllowed", "Lcom/shilapi/xcertplay/airplay/VideoPlaybackDelivery;", "allowed", "setVideoPlaybackAllowed$shared", "touchBplistScratch", "sendCommandLocked", "extraHeaders", "sendCommandBodyLocked", "body", "typeForLog", "sendTouch", "contacts", "Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "sendTouchHidReport", "report", "sendKnob", "state", "Lcom/shilapi/xcertplay/airplay/AirPlayKnobState;", "momentary", "sendKnobSelect", "down", "sendMedia", "sendMediaReport", "sendTelephony", "invokeSiri", "sendIapMessage", "data", "timeoutMillis", "setNightMode", "night", "sendPendingNightModeLocked", "sendHidReport", "uid", "runControl", "handle", "Lcom/shilapi/xcertplay/airplay/RtspMessage$Response;", "request", "Lcom/shilapi/xcertplay/airplay/RtspMessage$Request;", "notifySetupResponseSent", "debugLog", "uiVisible", "trace", "Lkotlin/Function0;", "handleSetup", "handleStreams", "streams", "handleCommand", "handleTeardown", "notifyCornerMask", "png", "openTiming", "peerPort", "openKeepAlive", "runKeepAlive", "openEvent", "teardown", "acceptEvent", "server", "runEventRead", "spawnEvent", "name", "ClusterContent", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlaySession implements java.io.Closeable {

    @java.lang.Deprecated
    public static final long EVENT_READY_POLL_MILLIS = 25;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;

    @java.lang.Deprecated
    public static final java.lang.String OCTET_CONTENT_TYPE = "application/octet-stream";

    @java.lang.Deprecated
    public static final java.lang.String PAIRING_CONTENT_TYPE = "application/pairing+tlv8";

    @java.lang.Deprecated
    public static final java.lang.String PLIST_CONTENT_TYPE = "application/x-apple-binary-plist";

    @java.lang.Deprecated
    public static final int READ_CHUNK_BYTES = 16384;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_ALT_AUDIO = 101;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_ALT_SCREEN = 111;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_DATA = 130;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_MAIN_AUDIO = 100;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_MAIN_BUFFERED_AUDIO = 103;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_MAIN_HIGH_AUDIO = 102;

    @java.lang.Deprecated
    public static final int STREAM_TYPE_MAIN_SCREEN = 110;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";
    private static final byte[] TOUCH_HID_BPLIST_TEMPLATE;

    @java.lang.Deprecated
    public static final int TOUCH_HID_REPORT_BYTES = 12;
    private static final int TOUCH_HID_REPORT_OFFSET;

    @java.lang.Deprecated
    public static final int ZOOM_DIRECTION_IN = 0;

    @java.lang.Deprecated
    public static final int ZOOM_DIRECTION_OUT = 1;
    private final java.util.LinkedHashSet<java.lang.Integer> activeStreams;
    private com.shilapi.xcertplay.airplay.ControlCipher cipher;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final java.lang.Object clusterCommandLock;
    private volatile com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent;
    private final java.lang.Object clusterContentLock;
    private volatile int clusterStream;
    private int clusterStreamSetups;
    private com.shilapi.xcertplay.airplay.AirPlayConfig config;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbe configuredProbe;
    private java.lang.String deviceBtMac;
    private byte[] encBuf;
    private com.shilapi.xcertplay.airplay.ControlCipher eventCipher;
    private int eventCseq;
    private java.net.ServerSocket eventServer;
    private java.net.Socket eventSocket;
    private final java.util.concurrent.CopyOnWriteArrayList<java.lang.Thread> eventThreads;
    private final java.lang.Object eventWriteLock;
    private final java.util.concurrent.atomic.AtomicBoolean firstTouchSendLogged;
    private int getAnchorLogs;
    private final java.lang.String host;
    private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
    private java.net.DatagramSocket keepAliveSocket;
    private java.lang.Thread keepAliveThread;
    private final com.shilapi.xcertplay.airplay.AirPlaySessionListener listener;
    private final java.net.InetAddress localAddress;
    private boolean mainBufferedNegotiated;
    private volatile boolean mainFrameRendered;
    private volatile java.lang.Object mainScreenToken;
    private final com.shilapi.xcertplay.airplay.AirPlayMediaHandler media;
    private com.shilapi.xcertplay.airplay.MediaFormatProbeReport mediaFormatProbeReport;
    private final com.shilapi.xcertplay.mfi.MfiAuthenticator mfi;
    private final com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack;
    private final java.util.concurrent.atomic.AtomicBoolean notified;
    private final com.shilapi.xcertplay.airplay.NtpClock ntp;
    private final com.shilapi.xcertplay.airplay.PairSetup pairSetup;
    private final com.shilapi.xcertplay.airplay.PairVerify pairVerify;
    private final com.shilapi.xcertplay.airplay.PairingStore pairings;
    private final java.net.InetAddress peerAddress;
    private java.lang.Boolean pendingNightMode;
    private boolean probeChecked;
    private final java.lang.Object probeLock;
    private java.util.Timer probeTimer;
    private java.lang.String requestedClusterUrl;
    private final java.net.Socket socket;
    private final com.shilapi.xcertplay.airplay.CarPlaySpeechState speechState;
    private final byte[] touchBplistScratch;
    private final java.util.concurrent.atomic.AtomicBoolean touchSendFailureLogged;
    private final com.shilapi.xcertplay.airplay.AirPlayTouchSlots touchSlots;
    private final com.shilapi.xcertplay.airplay.VideoPlaybackAvailability videoPlaybackAvailability;
    private static final com.shilapi.xcertplay.airplay.AirPlaySession.Companion Companion = new com.shilapi.xcertplay.airplay.AirPlaySession.Companion(false ? 1 : 0);
    private static final java.util.Set<java.lang.String> BUFFERED_AUDIO_METHODS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"SETRATE", "SETRATEANCHORTIME", "GETANCHOR", "FLUSHBUFFERED", "SETMAGICCOOKIE"});

    public AirPlaySession(java.net.Socket socket, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
        java.lang.String hostAddress;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySessionListener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayMediaHandler, "media");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayNetworkStack, "networkStack");
        this.socket = socket;
        this.identity = airPlayIdentity;
        this.pairings = pairingStore;
        this.mfi = mfiAuthenticator;
        this.listener = airPlaySessionListener;
        this.media = airPlayMediaHandler;
        this.networkStack = airPlayNetworkStack;
        byte[] bArrCopyOf = null;
        this.configuredProbe = airPlayConfig.fpFetchSuspendSoundOut() ? null : airPlayConfig.fpFetchMediaShapeProbe();
        this.config = com.shilapi.xcertplay.airplay.AirPlayConfig.copy$default(airPlayConfig, null, null, null, null, null, null, false, 0, 0, false, false, false, false, null, null, null, null, false, false, false, false, null, null, null, null, 16777215, null);
        this.speechState = new com.shilapi.xcertplay.airplay.CarPlaySpeechState(null, 1, null);
        this.probeLock = new java.lang.Object();
        this.pairSetup = new com.shilapi.xcertplay.airplay.PairSetup(airPlayIdentity, pairingStore);
        this.pairVerify = new com.shilapi.xcertplay.airplay.PairVerify(airPlayIdentity, pairingStore);
        this.encBuf = new byte[0];
        java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.deviceBtMac = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.activeStreams = new java.util.LinkedHashSet<>();
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.notified = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.firstTouchSendLogged = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.touchSendFailureLogged = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.touchSlots = new com.shilapi.xcertplay.airplay.AirPlayTouchSlots(2);
        this.ntp = new com.shilapi.xcertplay.airplay.NtpClock(airPlayNetworkStack);
        this.eventWriteLock = new java.lang.Object();
        this.eventThreads = new java.util.concurrent.CopyOnWriteArrayList<>();
        java.net.InetAddress inetAddress = socket.getInetAddress();
        if (inetAddress != null && (hostAddress = inetAddress.getHostAddress()) != null) {
            str = hostAddress;
        }
        this.host = str;
        this.localAddress = socket.getLocalAddress();
        this.peerAddress = socket.getInetAddress();
        this.videoPlaybackAvailability = new com.shilapi.xcertplay.airplay.VideoPlaybackAvailability(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.airplay.AirPlaySession.videoPlaybackAvailability$lambda$4(this.f$0, ((java.lang.Boolean) obj).booleanValue()));
            }
        });
        this.clusterContentLock = new java.lang.Object();
        this.clusterCommandLock = new java.lang.Object();
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfigFpFetchDash = airPlayConfig.fpFetchDash();
        this.requestedClusterUrl = airPlayDisplayConfigFpFetchDash != null ? airPlayDisplayConfigFpFetchDash.fpFetchInitialUri() : null;
        byte[] bArr = TOUCH_HID_BPLIST_TEMPLATE;
        if (bArr != null) {
            bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        }
        this.touchBplistScratch = bArrCopyOf;
    }

    public /* synthetic */ AirPlaySession(java.net.Socket socket, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(socket, airPlayConfig, airPlayIdentity, pairingStore, mfiAuthenticator, airPlaySessionListener, airPlayMediaHandler, (i & 128) != 0 ? com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys() : airPlayNetworkStack);
    }

    public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack getNetworkStack() {
        return this.networkStack;
    }

    /* JADX INFO: renamed from: getSpeechState$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.CarPlaySpeechState getSpeechState() {
        return this.speechState;
    }

    /* JADX INFO: renamed from: getMediaFormatProbeReport$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.MediaFormatProbeReport getMediaFormatProbeReport() {
        return this.mediaFormatProbeReport;
    }

    private final void fpOpActivateMediaProbe() {
        synchronized (this.probeLock) {
            if (!this.probeChecked && !this.closed.get()) {
                this.probeChecked = true;
                com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe = this.configuredProbe;
                if (mediaFormatProbe != null) {
                    com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe2 = mediaFormatProbe.claim$shared() ? mediaFormatProbe : null;
                    if (mediaFormatProbe2 != null) {
                        this.config = com.shilapi.xcertplay.airplay.AirPlayConfig.copy$default(this.config, null, null, null, null, null, null, false, 0, 0, false, false, false, false, null, null, null, null, false, false, false, false, null, null, null, mediaFormatProbe2, 16777215, null);
                        this.mediaFormatProbeReport = new com.shilapi.xcertplay.airplay.MediaFormatProbeReport(mediaFormatProbe2, new com.shilapi.xcertplay.airplay.AirPlaySession$activateMediaProbe$1$1(this), null, 4, null);
                        int index = mediaFormatProbe2.getIndex();
                        java.lang.String declaration$shared = mediaFormatProbe2.getDeclaration$shared();
                        long mask$shared = mediaFormatProbe2.getMask$shared();
                        java.lang.String string = java.lang.Long.toString(mediaFormatProbe2.getMask$shared(), kotlin.text.CharsKt.checkRadix(16));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        debugLog$default(this, "Media probe offer: candidate=" + index + " declaration=" + declaration$shared + " mask=" + mask$shared + " maskHex=0x" + string + " extended=" + mediaFormatProbe2.getOfferedIndices$shared() + " durationMs=90000 stream=" + mediaFormatProbe2.getStreamType() + " single-candidate=" + (mediaFormatProbe2.getOfferedIndices$shared().size() == 1) + "; no codec inferred", false, 2, null);
                        if (mediaFormatProbe2.getPcmProfile$shared()) {
                            int index2 = mediaFormatProbe2.getIndex();
                            com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layoutFromIndex = com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(mediaFormatProbe2.getIndex());
                            kotlin.jvm.internal.Intrinsics.checkNotNull(layoutFromIndex);
                            java.lang.String label = layoutFromIndex.getLabel();
                            com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layoutFromIndex2 = com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(mediaFormatProbe2.getIndex());
                            kotlin.jvm.internal.Intrinsics.checkNotNull(layoutFromIndex2);
                            int channels = layoutFromIndex2.getChannels();
                            int streamType = mediaFormatProbe2.getStreamType();
                            java.lang.String string2 = java.lang.Long.toString(mediaFormatProbe2.getMask$shared(), kotlin.text.CharsKt.checkRadix(16));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            logDebug$shared("LPCM probe offer: index=" + index2 + " layout=" + label + " inputChannels=" + channels + " stream=" + streamType + " bootstrap=0x" + string2 + " extended=" + mediaFormatProbe2.getOfferedIndices$shared() + " stereoFallback=" + mediaFormatProbe2.getIncludeLegacyBit() + " mediaOnly=true; sender-selection-unverified");
                        }
                        java.util.Timer timer = new java.util.Timer("airplay-media-probe", true);
                        timer.schedule(new java.util.TimerTask() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$activateMediaProbe$1$2$1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                com.shilapi.xcertplay.airplay.MediaFormatProbeReport mediaFormatProbeReport = this.this$0.getMediaFormatProbeReport();
                                if (mediaFormatProbeReport != null) {
                                    mediaFormatProbeReport.finish("time-limit");
                                }
                                this.this$0.close();
                            }
                        }, com.shilapi.xcertplay.airplay.MediaFormatProbe.DURATION_MILLIS);
                        this.probeTimer = timer;
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
    }

    public final java.util.List<java.lang.Integer> getBufferedAudioFormats$shared() {
        return com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchSessBufferedSoundFormats(this.config);
    }

    public final java.util.List<java.lang.Integer> getMultichannelAacFormats$shared() {
        return this.config.fpFetchSuspendSoundOut() ? kotlin.collections.CollectionsKt.emptyList() : com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fpOpMultichannelIndices(this.config.getMultichannelAacChannels());
    }

    public final java.util.List<java.lang.Integer> getDolbyAudioFormats$shared() {
        return com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchSessAtmosSoundFormats(this.config);
    }

    public final java.util.List<java.lang.Integer> getApacAudioFormats$shared() {
        return com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchSessApacSoundFormats(this.config);
    }

    /* JADX INFO: renamed from: getPairSetup$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.PairSetup getPairSetup() {
        return this.pairSetup;
    }

    /* JADX INFO: renamed from: getPairVerify$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.PairVerify getPairVerify() {
        return this.pairVerify;
    }

    /* JADX INFO: renamed from: getCipher$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.ControlCipher getCipher() {
        return this.cipher;
    }

    public final void setCipher$shared(com.shilapi.xcertplay.airplay.ControlCipher controlCipher) {
        this.cipher = controlCipher;
    }

    /* JADX INFO: renamed from: getEncBuf$shared, reason: from getter */
    public final byte[] getEncBuf() {
        return this.encBuf;
    }

    public final void setEncBuf$shared(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.encBuf = bArr;
    }

    /* JADX INFO: renamed from: getDeviceBtMac$shared, reason: from getter */
    public final java.lang.String getDeviceBtMac() {
        return this.deviceBtMac;
    }

    public final void setDeviceBtMac$shared(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceBtMac = str;
    }

    public final java.util.LinkedHashSet<java.lang.Integer> getActiveStreams$shared() {
        return this.activeStreams;
    }

    /* JADX INFO: renamed from: fpFetchDashStream, reason: from getter */
    public final int getClusterStream() {
        return this.clusterStream;
    }

    public final boolean fpFetchHoldsRenderedMainSlice() {
        return this.mainFrameRendered && !this.closed.get();
    }

    public final boolean isClosed$shared() {
        return this.closed.get();
    }

    public final java.lang.String getHost() {
        return this.host;
    }

    public final java.net.InetAddress getLocalAddress() {
        return this.localAddress;
    }

    public final java.net.InetAddress getRemoteAddress$shared() {
        java.net.SocketAddress remoteSocketAddress = this.socket.getRemoteSocketAddress();
        java.net.InetSocketAddress inetSocketAddress = remoteSocketAddress instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) remoteSocketAddress : null;
        if (inetSocketAddress != null) {
            return inetSocketAddress.getAddress();
        }
        return null;
    }

    public final java.lang.String fpFetchCtlUid() {
        return this.pairVerify.getControllerId();
    }

    public final byte[] getSharedSecret() {
        byte[] sharedSecret = this.pairVerify.getSharedSecret();
        if (sharedSecret == null) {
            return null;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(sharedSecret, sharedSecret.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final boolean fpFetchVisualInAuto() {
        return this.config.fpFetchVisualInAuto();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean videoPlaybackAvailability$lambda$4(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, boolean z) {
        return airPlaySession.sendCommand(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "setVideoPlaybackAllowed"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("videoPlaybackAllowed", java.lang.Boolean.valueOf(z))}))}));
    }

    public final java.math.BigInteger fpOpSyncedNtp() {
        return this.ntp.fpOpSyncedNtp();
    }

    public final void logDebug$shared(java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        debugLog$default(this, message, false, 2, null);
    }

    public final void videoFrameRendered$shared() {
        if (this.closed.get()) {
            return;
        }
        this.mainFrameRendered = true;
        this.listener.onVideoFrameRendered(this);
    }

    public final void start() {
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                this.f$0.fpOpRunControl();
            }
        }, "airplay-control");
        thread.setDaemon(true);
        thread.start();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            synchronized (this.probeLock) {
                java.util.Timer timer = this.probeTimer;
                if (timer != null) {
                    timer.cancel();
                }
                com.shilapi.xcertplay.airplay.MediaFormatProbeReport mediaFormatProbeReport = this.mediaFormatProbeReport;
                if (mediaFormatProbeReport != null) {
                    mediaFormatProbeReport.finish("session-closed");
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            }
            this.mainScreenToken = null;
            fpPurgeDashContent();
            com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.socket);
            try {
                this.media.onSessionClosed(this);
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "airplay media stream teardown failed", e);
            }
            fpOpTeardown();
            if (this.notified.compareAndSet(false, true)) {
                this.listener.onSessionEnded(this);
            }
        }
    }

    public final java.lang.Object mainScreenSessionToken$shared() {
        if (this.closed.get()) {
            return null;
        }
        return this.mainScreenToken;
    }

    public final boolean fpAssignDashUiShown(boolean z) {
        com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent;
        synchronized (this.clusterCommandLock) {
            if (!this.closed.get() && this.clusterStream > 0) {
                synchronized (this.clusterContentLock) {
                    clusterContent = this.clusterContent;
                }
                if (clusterContent == null) {
                    return false;
                }
                if (!z) {
                    boolean zSendCommand = sendCommand(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "stopUI"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("uuid", com.shilapi.xcertplay.airplay.AirPlayInfoPlist.ALT_UUID)))}));
                    synchronized (this.clusterContentLock) {
                        com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent2 = this.clusterContent;
                        if (clusterContent2 == null) {
                            return false;
                        }
                        if (!this.closed.get() && clusterContent2.getStream() == clusterContent.getStream()) {
                            if (zSendCommand) {
                                this.clusterContent = com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent.copy$default(clusterContent2, 0, null, null, false, null, 23, null);
                            }
                            return zSendCommand;
                        }
                        if (zSendCommand) {
                            this.clusterContent = com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent.copy$default(clusterContent2, 0, null, null, false, new java.lang.Object(), 3, null);
                        }
                        return false;
                    }
                }
                java.lang.String strFpFetchRequested = clusterContent.fpFetchRequested();
                if (strFpFetchRequested == null) {
                    return false;
                }
                return fpPresentDashUri(clusterContent, strFpFetchRequested);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: AirPlaySession.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0001HÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlaySession$ClusterContent;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requested", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "displayed", "shown", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/Object;)V", "getStream", "()I", "getRequested", "()Ljava/lang/String;", "getDisplayed", "getShown", "()Z", "getToken", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ClusterContent {
        private final java.lang.String displayed;
        private final java.lang.String requested;
        private final boolean shown;
        private final int stream;
        private final java.lang.Object token;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent copy$default(com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent, int i, java.lang.String str, java.lang.String str2, boolean z, java.lang.Object obj, int i2, java.lang.Object obj2) {
            if ((i2 & 1) != 0) {
                i = clusterContent.stream;
            }
            if ((i2 & 2) != 0) {
                str = clusterContent.requested;
            }
            if ((i2 & 4) != 0) {
                str2 = clusterContent.displayed;
            }
            if ((i2 & 8) != 0) {
                z = clusterContent.shown;
            }
            if ((i2 & 16) != 0) {
                obj = clusterContent.token;
            }
            java.lang.Object obj3 = obj;
            java.lang.String str3 = str2;
            return clusterContent.copy(i, str, str3, z, obj3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStream() {
            return this.stream;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getRequested() {
            return this.requested;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getDisplayed() {
            return this.displayed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShown() {
            return this.shown;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.Object getToken() {
            return this.token;
        }

        public final com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent copy(int stream, java.lang.String requested, java.lang.String displayed, boolean shown, java.lang.Object token) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
            return new com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent(stream, requested, displayed, shown, token);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent = (com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent) other;
            return this.stream == clusterContent.stream && kotlin.jvm.internal.Intrinsics.areEqual(this.requested, clusterContent.requested) && kotlin.jvm.internal.Intrinsics.areEqual(this.displayed, clusterContent.displayed) && this.shown == clusterContent.shown && kotlin.jvm.internal.Intrinsics.areEqual(this.token, clusterContent.token);
        }

        public int hashCode() {
            int iHashCode = java.lang.Integer.hashCode(this.stream) * 31;
            java.lang.String str = this.requested;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            java.lang.String str2 = this.displayed;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(this.shown)) * 31) + this.token.hashCode();
        }

        public java.lang.String toString() {
            return "ClusterContent(stream=" + this.stream + ", requested=" + this.requested + ", displayed=" + this.displayed + ", shown=" + this.shown + ", token=" + this.token + ")";
        }

        public ClusterContent(int i, java.lang.String str, java.lang.String str2, boolean z, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "token");
            this.stream = i;
            this.requested = str;
            this.displayed = str2;
            this.shown = z;
            this.token = obj;
        }

        public final java.lang.String fpFetchDisplayed() {
            return this.displayed;
        }

        public final java.lang.String fpFetchRequested() {
            return this.requested;
        }

        public final int getStream() {
            return this.stream;
        }

        public /* synthetic */ ClusterContent(int i, java.lang.String str, java.lang.String str2, boolean z, java.lang.Object obj, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? new java.lang.Object() : obj);
        }

        public final boolean fpFetchShown() {
            return this.shown;
        }

        public final java.lang.Object getToken() {
            return this.token;
        }
    }

    public final java.lang.String fpDashUri() {
        kotlin.Triple<java.lang.Integer, java.lang.String, java.lang.Object> tripleClusterContentRoute$shared = clusterContentRoute$shared();
        if (tripleClusterContentRoute$shared != null) {
            return (java.lang.String) tripleClusterContentRoute$shared.getSecond();
        }
        return null;
    }

    public final kotlin.Triple<java.lang.Integer, java.lang.String, java.lang.Object> clusterContentRoute$shared() {
        com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent = this.clusterContent;
        if (clusterContent == null || this.closed.get() || clusterContent.getStream() != this.clusterStream) {
            return null;
        }
        return new kotlin.Triple<>(java.lang.Integer.valueOf(clusterContent.getStream()), clusterContent.fpFetchDisplayed(), clusterContent.getToken());
    }

    public final boolean fpAssignDashUri(java.lang.String str, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "url");
        synchronized (this.clusterCommandLock) {
            synchronized (this.clusterContentLock) {
                com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent = this.clusterContent;
                if (clusterContent == null) {
                    return false;
                }
                if (!this.closed.get() && clusterContent.getStream() == this.clusterStream && this.config.fpFetchDash() != null) {
                    this.requestedClusterUrl = str;
                    com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContentCopy$default = com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent.copy$default(clusterContent, 0, str, null, false, null, 29, null);
                    this.clusterContent = clusterContentCopy$default;
                    return !z ? true : fpPresentDashUri(clusterContentCopy$default, str);
                }
                return false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    public final boolean restoreClusterUrl$shared(java.lang.String url, boolean send) {
        java.lang.String str;
        com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContentCopy$default;
        boolean zFpPresentDashUri;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        synchronized (this.clusterCommandLock) {
            synchronized (this.clusterContentLock) {
                if (!this.closed.get() && this.config.fpFetchDash() != null) {
                    this.requestedClusterUrl = url;
                    com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent = this.clusterContent;
                    if (clusterContent != null) {
                        str = url;
                        clusterContentCopy$default = com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent.copy$default(clusterContent, 0, str, null, false, null, 29, null);
                        if (clusterContentCopy$default != null) {
                            this.clusterContent = clusterContentCopy$default;
                        }
                        if (clusterContentCopy$default == null && send && (!clusterContentCopy$default.fpFetchShown() || !kotlin.jvm.internal.Intrinsics.areEqual(clusterContentCopy$default.fpFetchDisplayed(), str))) {
                            zFpPresentDashUri = fpPresentDashUri(clusterContentCopy$default, str);
                        } else {
                            zFpPresentDashUri = true;
                        }
                        return zFpPresentDashUri;
                    }
                    str = url;
                    clusterContentCopy$default = null;
                    if (clusterContentCopy$default == null) {
                        zFpPresentDashUri = true;
                    } else {
                        zFpPresentDashUri = true;
                    }
                    return zFpPresentDashUri;
                }
                return false;
            }
        }
    }

    private final boolean fpPresentDashUri(com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent, java.lang.String str) {
        if (this.closed.get() || this.clusterStream != clusterContent.getStream()) {
            return false;
        }
        boolean zSendCommand = sendCommand(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "showUI"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("uuid", com.shilapi.xcertplay.airplay.AirPlayInfoPlist.ALT_UUID), kotlin.TuplesKt.to("url", str)}))}));
        boolean z = zSendCommand && this.clusterStream == clusterContent.getStream() && !this.closed.get() && sendCommand(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "forceKeyFrame"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("uuid", com.shilapi.xcertplay.airplay.AirPlayInfoPlist.ALT_UUID)))}));
        synchronized (this.clusterContentLock) {
            com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent2 = this.clusterContent;
            if (clusterContent2 == null) {
                return false;
            }
            if (!this.closed.get() && clusterContent2.getStream() == clusterContent.getStream() && this.clusterStream == clusterContent.getStream()) {
                if (zSendCommand) {
                    this.clusterContent = com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent.copy$default(clusterContent2, 0, null, z ? str : null, true, new java.lang.Object(), 3, null);
                }
                return z;
            }
            if (zSendCommand) {
                this.clusterContent = com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent.copy$default(clusterContent2, 0, null, null, false, new java.lang.Object(), 11, null);
            }
            return false;
        }
    }

    private final void fpBeginDashContent() {
        synchronized (this.clusterContentLock) {
            int i = this.clusterStreamSetups + 1;
            this.clusterStreamSetups = i;
            com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfigFpFetchDash = this.config.fpFetchDash();
            this.clusterContent = new com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent(i, this.requestedClusterUrl, airPlayDisplayConfigFpFetchDash != null ? airPlayDisplayConfigFpFetchDash.fpFetchInitialUri() : null, false, null, 24, null);
            this.clusterStream = i;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpPurgeDashContent() {
        synchronized (this.clusterContentLock) {
            this.clusterStream = 0;
            this.clusterContent = null;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpReapplyDashContent() {
        synchronized (this.clusterCommandLock) {
            com.shilapi.xcertplay.airplay.AirPlaySession.ClusterContent clusterContent = this.clusterContent;
            if (clusterContent == null) {
                return;
            }
            java.lang.String strFpFetchRequested = clusterContent.fpFetchRequested();
            if (strFpFetchRequested == null) {
                return;
            }
            if (clusterContent.fpFetchShown() && !kotlin.jvm.internal.Intrinsics.areEqual(strFpFetchRequested, clusterContent.fpFetchDisplayed())) {
                fpPresentDashUri(clusterContent, strFpFetchRequested);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final boolean changeMapZoomLevel(boolean zoomIn) {
        return this.clusterStream > 0 && sendCommand(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "changeMapZoomLevel"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("uuid", com.shilapi.xcertplay.airplay.AirPlayInfoPlist.ALT_UUID), kotlin.TuplesKt.to("zoomDirection", java.lang.Integer.valueOf(!zoomIn ? 1 : 0))}))}));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean fpPresentWidgetArea(int i) {
        com.shilapi.xcertplay.airplay.AirPlayInfoPlist airPlayInfoPlist = com.shilapi.xcertplay.airplay.AirPlayInfoPlist.INSTANCE;
        java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> listFpFetchWidgetAreas = this.config.getMain().fpFetchWidgetAreas();
        return sendCommand(airPlayInfoPlist.fpWidgetAreaCommand(i, listFpFetchWidgetAreas != null ? listFpFetchWidgetAreas.size() : 1));
    }

    public final boolean sendCommand(java.util.Map<java.lang.String, ? extends java.lang.Object> command) {
        boolean zSendCommandLocked$default;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        synchronized (this.eventWriteLock) {
            zSendCommandLocked$default = sendCommandLocked$default(this, command, null, 2, null);
        }
        return zSendCommandLocked$default;
    }

    public final boolean fpTransmitPeerControlPacket(long j, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        boolean zFpTransmitCommandLocked;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "message");
        synchronized (this.eventWriteLock) {
            zFpTransmitCommandLocked = fpTransmitCommandLocked(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("data", com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(map))}))}), "X-Apple-StreamID: " + j + "\r\n");
        }
        return zFpTransmitCommandLocked;
    }

    public final com.shilapi.xcertplay.airplay.VideoPlaybackDelivery setVideoPlaybackAllowed$shared(boolean allowed) {
        return this.videoPlaybackAvailability.fpAssignDesired(allowed);
    }

    static /* synthetic */ boolean sendCommandLocked$default(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.util.Map map, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return airPlaySession.fpTransmitCommandLocked(map, str);
    }

    private final boolean fpTransmitCommandLocked(java.util.Map<java.lang.String, ? extends java.lang.Object> map, java.lang.String str) {
        return fpTransmitCommandBodyLocked(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(map), java.lang.String.valueOf(map.get("type")), str);
    }

    static /* synthetic */ boolean sendCommandBodyLocked$default(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, byte[] bArr, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return airPlaySession.fpTransmitCommandBodyLocked(bArr, str, str2);
    }

    private final boolean fpTransmitCommandBodyLocked(byte[] bArr, java.lang.String str, java.lang.String str2) {
        com.shilapi.xcertplay.airplay.ControlCipher controlCipher;
        java.net.Socket socket = this.eventSocket;
        if (socket == null || (controlCipher = this.eventCipher) == null) {
            return false;
        }
        int i = this.eventCseq + 1;
        this.eventCseq = i;
        java.lang.String str3 = "POST /command RTSP/1.0\r\n" + str2 + "Content-Type: application/x-apple-binary-plist\r\nContent-Length: " + bArr.length + "\r\nCSeq: " + i + "\r\n\r\n";
        if (this.listener.getWantsTrace()) {
            try {
                this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay event tx headers=" + str3 + " bodyHex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(bArr))));
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
            }
        }
        try {
            int length = str3.length();
            byte[] bArr2 = new byte[bArr.length + length];
            for (int i2 = 0; i2 < length; i2++) {
                bArr2[i2] = (byte) str3.charAt(i2);
            }
            kotlin.collections.ArraysKt.copyInto$default(bArr, bArr2, length, 0, 0, 12, (java.lang.Object) null);
            byte[] bArrEncrypt = controlCipher.encrypt(bArr2);
            java.io.OutputStream outputStream = socket.getOutputStream();
            outputStream.write(bArrEncrypt);
            outputStream.flush();
            return true;
        } catch (java.lang.Exception e2) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "airplay event command failed type=" + str, e2);
            close();
            return false;
        }
    }

    public final boolean fpTransmitTap(java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "contacts");
        java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> listAssign = this.touchSlots.assign(list);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listAssign, 10));
        for (com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact : listAssign) {
            arrayList.add(com.shilapi.xcertplay.airplay.AirPlayContact.copy$default(airPlayContact, 0, airPlayContact.getX() * ((double) this.config.getMain().fpFetchSpanPixels()), airPlayContact.getY() * ((double) this.config.getMain().fpFetchTallPixels()), false, 9, null));
        }
        java.util.ArrayList arrayList2 = arrayList;
        byte[] bArrFpTapDigest = com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpTapDigest(arrayList2);
        long jNanoTime = java.lang.System.nanoTime();
        boolean zFpTransmitTapHidDigest = fpTransmitTapHidDigest(bArrFpTapDigest);
        if (zFpTransmitTapHidDigest) {
            com.shilapi.xcertplay.media.TouchLatencyProbe.INSTANCE.onTouchSent(jNanoTime, java.lang.System.nanoTime() - jNanoTime);
        }
        if (zFpTransmitTapHidDigest && this.firstTouchSendLogged.compareAndSet(false, true)) {
            com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact2 = (com.shilapi.xcertplay.airplay.AirPlayContact) kotlin.collections.CollectionsKt.firstOrNull(arrayList2);
            int size = arrayList2.size();
            java.lang.Double dValueOf = airPlayContact2 != null ? java.lang.Double.valueOf(airPlayContact2.getX()) : null;
            java.lang.Double dValueOf2 = airPlayContact2 != null ? java.lang.Double.valueOf(airPlayContact2.getY()) : null;
            java.lang.Boolean boolValueOf = airPlayContact2 != null ? java.lang.Boolean.valueOf(airPlayContact2.fpFetchDown()) : null;
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "airplay touch report sent contacts=" + size + " first=(" + dValueOf + "," + dValueOf2 + ",down=" + boolValueOf + ") report=" + com.shilapi.xcertplay.airplay.BytesKt.toHexString(bArrFpTapDigest));
            return zFpTransmitTapHidDigest;
        }
        if (!zFpTransmitTapHidDigest && this.touchSendFailureLogged.compareAndSet(false, true)) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "airplay touch dropped: event channel is not ready");
        }
        return zFpTransmitTapHidDigest;
    }

    private final boolean fpTransmitTapHidDigest(byte[] bArr) throws java.lang.Throwable {
        byte[] bArr2 = this.touchBplistScratch;
        int i = TOUCH_HID_REPORT_OFFSET;
        if (bArr2 != null && i >= 0 && bArr.length == 12) {
            synchronized (this.eventWriteLock) {
                try {
                    kotlin.collections.ArraysKt.copyInto$default(bArr, bArr2, i, 0, 0, 12, (java.lang.Object) null);
                    try {
                        return sendCommandBodyLocked$default(this, bArr2, "hidSendReport", null, 4, null);
                    } catch (java.lang.Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (java.lang.Throwable th2) {
                    th = th2;
                }
            }
        } else {
            return fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.TOUCH_HID_UID, bArr);
        }
    }

    public static /* synthetic */ void sendKnob$default(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.AirPlayKnobState airPlayKnobState, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        airPlaySession.sendKnob(airPlayKnobState, z);
    }

    public final void sendKnob(com.shilapi.xcertplay.airplay.AirPlayKnobState state, boolean momentary) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.KNOB_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpKnobDigest(state));
        if (momentary) {
            fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.KNOB_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpKnobDigest(new com.shilapi.xcertplay.airplay.AirPlayKnobState(false, false, false, 0, 0, 0, 63, null)));
        }
    }

    public final boolean fpTransmitKnobSelect(boolean z) {
        return fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.KNOB_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpKnobDigest(new com.shilapi.xcertplay.airplay.AirPlayKnobState(z, false, false, 0, 0, 0, 62, null)));
    }

    public final void fpTransmitMedia(int i) {
        fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.MEDIA_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpMediaDigest(i));
        fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.MEDIA_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpMediaDigest(0));
    }

    public final boolean sendMediaReport(int index) {
        return fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.MEDIA_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpMediaDigest(index));
    }

    public final void fpTransmitTelephony(int i) {
        fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.TELEPHONY_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpTelephonyDigest(i));
        fpTransmitHidDigest(com.shilapi.xcertplay.airplay.AirPlayHid.TELEPHONY_HID_UID, com.shilapi.xcertplay.airplay.AirPlayHid.INSTANCE.fpTelephonyDigest(0));
    }

    public final void fpCallSiri() {
        this.speechState.fpOpSiriRequested();
        sendCommand(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "requestSiri"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("siriAction", 2)}))}));
        sendCommand(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "requestSiri"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("siriAction", 3)}))}));
    }

    public static /* synthetic */ boolean sendIapMessage$default(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, byte[] bArr, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return airPlaySession.fpTransmitIapPacket(bArr, j);
    }

    public final boolean fpTransmitIapPacket(byte[] bArr, long j) {
        java.lang.Boolean boolValueOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "data");
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must not be negative".toString());
        }
        java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "iAPSendMessage"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("data", bArr)}))});
        if (j == 0) {
            return sendCommand(linkedHashMapLinkedMapOf);
        }
        long jNanoTime = java.lang.System.nanoTime() + (j * 1000000);
        while (true) {
            synchronized (this.eventWriteLock) {
                boolValueOf = null;
                if (this.eventSocket != null && this.eventCipher != null) {
                    boolValueOf = java.lang.Boolean.valueOf(sendCommandLocked$default(this, linkedHashMapLinkedMapOf, null, 2, null));
                }
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            if (this.closed.get()) {
                return false;
            }
            long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
            if (jNanoTime2 <= 0) {
                return false;
            }
            try {
                java.lang.Thread.sleep(kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.min(25L, (jNanoTime2 + 999999) / 1000000), 1L));
            } catch (java.lang.InterruptedException unused) {
                java.lang.Thread.currentThread().interrupt();
                return false;
            }
        }
    }

    public final boolean setNightMode(boolean night) {
        boolean zFpTransmitQueuedDarkProfileLocked;
        synchronized (this.eventWriteLock) {
            this.pendingNightMode = java.lang.Boolean.valueOf(night);
            zFpTransmitQueuedDarkProfileLocked = fpTransmitQueuedDarkProfileLocked();
        }
        return zFpTransmitQueuedDarkProfileLocked;
    }

    private final boolean fpTransmitQueuedDarkProfileLocked() {
        java.lang.Boolean bool = this.pendingNightMode;
        if (bool == null) {
            return true;
        }
        bool.booleanValue();
        boolean zSendCommandLocked$default = sendCommandLocked$default(this, kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "setNightMode"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("nightMode", bool)}))}), null, 2, null);
        if (zSendCommandLocked$default) {
            this.pendingNightMode = null;
        }
        return zSendCommandLocked$default;
    }

    private final boolean fpTransmitHidDigest(int i, byte[] bArr) {
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return sendCommand(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "hidSendReport"), kotlin.TuplesKt.to("uuid", string), kotlin.TuplesKt.to("hidReport", bArr)}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:137:0x03bf A[Catch: all -> 0x0402, TryCatch #2 {all -> 0x0402, blocks: (B:135:0x03b9, B:137:0x03bf, B:138:0x03c7, B:140:0x03e0), top: B:148:0x03b9 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03e0 A[Catch: all -> 0x0402, TRY_LEAVE, TryCatch #2 {all -> 0x0402, blocks: (B:135:0x03b9, B:137:0x03bf, B:138:0x03c7, B:140:0x03e0), top: B:148:0x03b9 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x0244 A[Catch: all -> 0x0361, Exception -> 0x0365, TryCatch #0 {all -> 0x0361, blocks: (B:61:0x01b8, B:75:0x01f5, B:79:0x023e, B:81:0x0244, B:83:0x024b, B:85:0x0272, B:87:0x0278, B:89:0x027f, B:90:0x02a1, B:92:0x02af, B:96:0x02df, B:98:0x02e3, B:102:0x02eb, B:104:0x02f2, B:106:0x02fa, B:95:0x02da, B:78:0x01fb, B:72:0x01eb, B:116:0x033c), top: B:146:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0249  */
    /* JADX WARN: Code duplicated, block: B:85:0x0272 A[Catch: all -> 0x0361, Exception -> 0x0365, TryCatch #0 {all -> 0x0361, blocks: (B:61:0x01b8, B:75:0x01f5, B:79:0x023e, B:81:0x0244, B:83:0x024b, B:85:0x0272, B:87:0x0278, B:89:0x027f, B:90:0x02a1, B:92:0x02af, B:96:0x02df, B:98:0x02e3, B:102:0x02eb, B:104:0x02f2, B:106:0x02fa, B:95:0x02da, B:78:0x01fb, B:72:0x01eb, B:116:0x033c), top: B:146:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0278 A[Catch: all -> 0x0361, Exception -> 0x0365, TryCatch #0 {all -> 0x0361, blocks: (B:61:0x01b8, B:75:0x01f5, B:79:0x023e, B:81:0x0244, B:83:0x024b, B:85:0x0272, B:87:0x0278, B:89:0x027f, B:90:0x02a1, B:92:0x02af, B:96:0x02df, B:98:0x02e3, B:102:0x02eb, B:104:0x02f2, B:106:0x02fa, B:95:0x02da, B:78:0x01fb, B:72:0x01eb, B:116:0x033c), top: B:146:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x027d  */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x03e0, please report this as an issue */
    public final void fpOpRunControl() throws java.lang.Throwable {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        java.lang.StringBuilder sb;
        java.util.LinkedHashSet<java.lang.Integer> linkedHashSet;
        java.lang.String message;
        java.lang.String str4;
        java.lang.String str5;
        boolean z;
        com.shilapi.xcertplay.airplay.RtspMessage.Response response;
        java.lang.Integer status;
        int iIntValue;
        byte[] bArrFpComposeResp;
        com.shilapi.xcertplay.airplay.ControlCipher controlCipher;
        byte[] bArrEncrypt;
        java.lang.Integer status2;
        int iIntValue2;
        java.lang.String str6 = "airplay ";
        java.lang.String str7 = " activeStreams=";
        java.lang.String str8 = "airplay control closing reason=";
        com.shilapi.xcertplay.network.TcpLiveness.INSTANCE.configure(this.socket, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.AirPlaySession.runControl$lambda$29(this.f$0, (java.lang.String) obj);
            }
        });
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(this.socket.getInputStream());
        java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(this.socket.getOutputStream());
        byte[] bArr = new byte[0];
        byte[] bArr2 = new byte[16384];
        java.lang.String str9 = "session closed";
        while (!this.closed.get()) {
            try {
                try {
                    int i = bufferedInputStream.read(bArr2);
                    if (i < 0) {
                        str9 = "peer EOF";
                    } else {
                        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr2, i);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        com.shilapi.xcertplay.airplay.ControlCipher controlCipher2 = this.cipher;
                        if (controlCipher2 != null) {
                            try {
                                try {
                                    byte[] bArrPlus = kotlin.collections.ArraysKt.plus(this.encBuf, bArrCopyOf);
                                    this.encBuf = bArrPlus;
                                    try {
                                        com.shilapi.xcertplay.airplay.ControlCipher.Decrypted decryptedDecrypt = controlCipher2.decrypt(bArrPlus);
                                        this.encBuf = decryptedDecrypt.fpFetchRest();
                                        bArrCopyOf = decryptedDecrypt.getData();
                                    } catch (java.lang.Exception e) {
                                        java.lang.String message2 = e.getMessage();
                                        if (message2 == null) {
                                            message2 = e.getClass().getSimpleName();
                                        }
                                        str9 = "control decrypt failed: " + message2;
                                        com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", str6 + str9 + " encrypted=" + this.encBuf.length, e);
                                        break;
                                        linkedHashSet = this.activeStreams;
                                        sb = new java.lang.StringBuilder(str8);
                                        sb.append(str9);
                                        str = str7;
                                        sb.append(str);
                                        sb.append(linkedHashSet);
                                        debugLog$default(this, sb.toString(), false, 2, null);
                                        close();
                                    }
                                } catch (java.lang.Exception e2) {
                                    e = e2;
                                    str3 = str6;
                                    str = str7;
                                    str2 = str8;
                                    try {
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        }
                                        str9 = "control I/O failed: " + message;
                                        if (!this.closed.get()) {
                                            com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", str3 + str9, e);
                                        }
                                        linkedHashSet = this.activeStreams;
                                        sb = new java.lang.StringBuilder(str2);
                                        sb.append(str9);
                                        sb.append(str);
                                        sb.append(linkedHashSet);
                                        debugLog$default(this, sb.toString(), false, 2, null);
                                        close();
                                    } catch (java.lang.Throwable th) {
                                        th = th;
                                        debugLog$default(this, str2 + str9 + str + this.activeStreams, false, 2, null);
                                        close();
                                        throw th;
                                    }
                                }
                            } catch (java.lang.Throwable th2) {
                                th = th2;
                                str = str7;
                                str2 = str8;
                                debugLog$default(this, str2 + str9 + str + this.activeStreams, false, 2, null);
                                close();
                                throw th;
                            }
                        }
                        com.shilapi.xcertplay.airplay.RtspMessage.Parsed parsedFpDecodeMessages = com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE.fpDecodeMessages(kotlin.collections.ArraysKt.plus(bArr, bArrCopyOf));
                        byte[] bArrFpFetchRest = parsedFpDecodeMessages.fpFetchRest();
                        java.util.Iterator<com.shilapi.xcertplay.airplay.RtspMessage.Request> it = parsedFpDecodeMessages.getMessages().iterator();
                        while (it.hasNext()) {
                            com.shilapi.xcertplay.airplay.RtspMessage.Request next = it.next();
                            java.io.BufferedInputStream bufferedInputStream2 = bufferedInputStream;
                            java.lang.String str10 = next.getHeaders().get("cseq");
                            if (str10 == null) {
                                str10 = "-";
                            }
                            java.lang.String str11 = str10;
                            byte[] bArr3 = bArrFpFetchRest;
                            java.lang.String lowerCase = next.getPath().toLowerCase(java.util.Locale.ROOT);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            byte[] bArr4 = bArr2;
                            java.lang.String str12 = str9;
                            java.util.Iterator<com.shilapi.xcertplay.airplay.RtspMessage.Request> it2 = it;
                            try {
                                try {
                                    if (kotlin.text.StringsKt.endsWith$default(lowerCase, "/feedback", false, 2, (java.lang.Object) null)) {
                                        z = false;
                                    } else {
                                        try {
                                            try {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(next.getMethod(), "POST") && kotlin.text.StringsKt.endsWith$default(lowerCase, "/command", false, 2, (java.lang.Object) null)) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                            } catch (java.lang.Throwable th3) {
                                                th = th3;
                                                str = str7;
                                                str2 = str8;
                                                str9 = str12;
                                                debugLog$default(this, str2 + str9 + str + this.activeStreams, false, 2, null);
                                                close();
                                                throw th;
                                            }
                                        } catch (java.lang.Exception e3) {
                                            e = e3;
                                            str3 = str6;
                                            str = str7;
                                            str2 = str8;
                                            str9 = str12;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                            str9 = "control I/O failed: " + message;
                                            if (!this.closed.get()) {
                                                com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", str3 + str9, e);
                                            }
                                            linkedHashSet = this.activeStreams;
                                            sb = new java.lang.StringBuilder(str2);
                                            sb.append(str9);
                                            sb.append(str);
                                            sb.append(linkedHashSet);
                                            debugLog$default(this, sb.toString(), false, 2, null);
                                            close();
                                        }
                                    }
                                    java.lang.String method = next.getMethod();
                                    java.lang.String path = next.getPath();
                                    int length = next.getBody().length;
                                    java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                                    str3 = str6;
                                    try {
                                        sb2.append("airplay rx ");
                                        sb2.append(method);
                                        sb2.append(" ");
                                        sb2.append(path);
                                        sb2.append(" cseq=");
                                        sb2.append(str11);
                                        sb2.append(" body=");
                                        sb2.append(length);
                                        debugLog(sb2.toString(), z);
                                        if (z) {
                                            try {
                                                debugLog(com.shilapi.xcertplay.airplay.AirPlayControlDiagnostics.INSTANCE.request(next.getMethod(), next.getPath(), next.getBody().length), false);
                                            } catch (java.lang.Exception e4) {
                                                e = e4;
                                                str = str7;
                                                str2 = str8;
                                                str9 = str12;
                                                message = e.getMessage();
                                                if (message == null) {
                                                    message = e.getClass().getSimpleName();
                                                }
                                                str9 = "control I/O failed: " + message;
                                                if (!this.closed.get()) {
                                                    com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", str3 + str9, e);
                                                }
                                                linkedHashSet = this.activeStreams;
                                                sb = new java.lang.StringBuilder(str2);
                                                sb.append(str9);
                                                sb.append(str);
                                                sb.append(linkedHashSet);
                                                debugLog$default(this, sb.toString(), false, 2, null);
                                                close();
                                            }
                                        }
                                        if (this.listener.getWantsTrace()) {
                                            try {
                                                com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.listener;
                                                java.util.Map<java.lang.String, java.lang.String> headers = next.getHeaders();
                                                java.lang.String strFpOpToHex = com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(next.getBody());
                                                str4 = str7;
                                                try {
                                                    java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
                                                    str5 = str8;
                                                    try {
                                                        try {
                                                            sb3.append("airplay control rx headers=");
                                                            sb3.append(headers);
                                                            sb3.append(" bodyHex=");
                                                            sb3.append(strFpOpToHex);
                                                            airPlaySessionListener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) sb3.toString()));
                                                        } catch (java.lang.Throwable th4) {
                                                            th = th4;
                                                            str9 = str12;
                                                            str = str4;
                                                            str2 = str5;
                                                            debugLog$default(this, str2 + str9 + str + this.activeStreams, false, 2, null);
                                                            close();
                                                            throw th;
                                                        }
                                                    } catch (java.lang.Exception e5) {
                                                        e = e5;
                                                        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
                                                    }
                                                } catch (java.lang.Exception e6) {
                                                    e = e6;
                                                    str5 = str8;
                                                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
                                                    response = handle(next);
                                                    status = response.getStatus();
                                                    if (status != null) {
                                                        iIntValue = status.intValue();
                                                    } else {
                                                        iIntValue = 200;
                                                    }
                                                    debugLog("airplay tx status=" + iIntValue + " cseq=" + str11 + " body=" + response.getBody().length, z);
                                                    if (z) {
                                                        status2 = response.getStatus();
                                                        if (status2 != null) {
                                                            iIntValue2 = status2.intValue();
                                                        } else {
                                                            iIntValue2 = 200;
                                                        }
                                                        debugLog("airplay control response status=" + iIntValue2 + " contentBytes=" + response.getBody().length, false);
                                                    }
                                                    bArrFpComposeResp = com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE.fpComposeResp(next, response);
                                                    if (this.listener.getWantsTrace()) {
                                                        try {
                                                            this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay control tx wireHex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(bArrFpComposeResp))));
                                                        } catch (java.lang.Exception e7) {
                                                            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e7);
                                                        }
                                                    }
                                                    controlCipher = this.cipher;
                                                    if (controlCipher != null) {
                                                        bArrFpComposeResp = bArrEncrypt;
                                                    }
                                                    bufferedOutputStream.write(bArrFpComposeResp);
                                                    if (this.cipher != null) {
                                                    }
                                                    bufferedInputStream = bufferedInputStream2;
                                                    bArrFpFetchRest = bArr3;
                                                    bArr2 = bArr4;
                                                    str9 = str12;
                                                    it = it2;
                                                    str6 = str3;
                                                    str7 = str4;
                                                    str8 = str5;
                                                } catch (java.lang.Throwable th5) {
                                                    th = th5;
                                                    str5 = str8;
                                                    str9 = str12;
                                                    str = str4;
                                                    str2 = str5;
                                                    debugLog$default(this, str2 + str9 + str + this.activeStreams, false, 2, null);
                                                    close();
                                                    throw th;
                                                }
                                            } catch (java.lang.Exception e8) {
                                                e = e8;
                                                str4 = str7;
                                            }
                                        } else {
                                            str4 = str7;
                                            str5 = str8;
                                        }
                                        try {
                                            response = handle(next);
                                        } catch (java.lang.Exception e9) {
                                            com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "airplay handler failed " + next.getMethod() + " " + next.getPath() + " cseq=" + str11, e9);
                                            response = new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, java.lang.Integer.valueOf(com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP), null, null, null, 29, null);
                                        }
                                        try {
                                            status = response.getStatus();
                                            if (status != null) {
                                                iIntValue = status.intValue();
                                            } else {
                                                iIntValue = 200;
                                            }
                                            debugLog("airplay tx status=" + iIntValue + " cseq=" + str11 + " body=" + response.getBody().length, z);
                                            if (z) {
                                                status2 = response.getStatus();
                                                if (status2 != null) {
                                                    iIntValue2 = status2.intValue();
                                                } else {
                                                    iIntValue2 = 200;
                                                }
                                                debugLog("airplay control response status=" + iIntValue2 + " contentBytes=" + response.getBody().length, false);
                                            }
                                            bArrFpComposeResp = com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE.fpComposeResp(next, response);
                                            if (this.listener.getWantsTrace()) {
                                                this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay control tx wireHex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(bArrFpComposeResp))));
                                            }
                                            controlCipher = this.cipher;
                                            if (controlCipher != null && (bArrEncrypt = controlCipher.encrypt(bArrFpComposeResp)) != null) {
                                                bArrFpComposeResp = bArrEncrypt;
                                            }
                                            bufferedOutputStream.write(bArrFpComposeResp);
                                            if (this.cipher != null && this.pairVerify.getKeys() != null) {
                                                com.shilapi.xcertplay.airplay.PairVerify.ControlKeys keys = this.pairVerify.getKeys();
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(keys);
                                                this.cipher = new com.shilapi.xcertplay.airplay.ControlCipher(keys.fpFetchScanTok(), keys.fpFetchEmitTok());
                                                debugLog$default(this, "airplay control encryption enabled", false, 2, null);
                                            }
                                            bufferedInputStream = bufferedInputStream2;
                                            bArrFpFetchRest = bArr3;
                                            bArr2 = bArr4;
                                            str9 = str12;
                                            it = it2;
                                            str6 = str3;
                                            str7 = str4;
                                            str8 = str5;
                                        } catch (java.lang.Exception e10) {
                                            e = e10;
                                            str9 = str12;
                                            str = str4;
                                            str2 = str5;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                            str9 = "control I/O failed: " + message;
                                            if (!this.closed.get()) {
                                                com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", str3 + str9, e);
                                            }
                                            linkedHashSet = this.activeStreams;
                                            sb = new java.lang.StringBuilder(str2);
                                            sb.append(str9);
                                            sb.append(str);
                                            sb.append(linkedHashSet);
                                            debugLog$default(this, sb.toString(), false, 2, null);
                                            close();
                                        }
                                    } catch (java.lang.Exception e11) {
                                        e = e11;
                                        str4 = str7;
                                        str5 = str8;
                                        str9 = str12;
                                        str = str4;
                                        str2 = str5;
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        }
                                        str9 = "control I/O failed: " + message;
                                        if (!this.closed.get()) {
                                            com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", str3 + str9, e);
                                        }
                                        linkedHashSet = this.activeStreams;
                                        sb = new java.lang.StringBuilder(str2);
                                        sb.append(str9);
                                        sb.append(str);
                                        sb.append(linkedHashSet);
                                        debugLog$default(this, sb.toString(), false, 2, null);
                                        close();
                                    }
                                } catch (java.lang.Exception e12) {
                                    e = e12;
                                    str3 = str6;
                                }
                            } catch (java.lang.Throwable th6) {
                                th = th6;
                                str4 = str7;
                            }
                        }
                        java.lang.String str13 = str6;
                        java.lang.String str14 = str7;
                        java.lang.String str15 = str8;
                        java.io.BufferedInputStream bufferedInputStream3 = bufferedInputStream;
                        byte[] bArr5 = bArrFpFetchRest;
                        byte[] bArr6 = bArr2;
                        java.lang.String str16 = str9;
                        bufferedOutputStream.flush();
                        fpSignalSetupRespSent();
                        bufferedInputStream = bufferedInputStream3;
                        bArr = bArr5;
                        bArr2 = bArr6;
                        str9 = str16;
                        str6 = str13;
                        str7 = str14;
                        str8 = str15;
                    }
                    break;
                } catch (java.lang.Exception e13) {
                    e = e13;
                    str3 = str6;
                    str4 = str7;
                    str5 = str8;
                } catch (java.lang.Throwable th7) {
                    th = th7;
                    str4 = str7;
                    str5 = str8;
                }
            } catch (java.lang.Exception e14) {
                e = e14;
                str3 = str6;
                str = str7;
                str2 = str8;
            } catch (java.lang.Throwable th8) {
                th = th8;
                str = str7;
                str2 = str8;
            }
        }
        linkedHashSet = this.activeStreams;
        sb = new java.lang.StringBuilder(str8);
        sb.append(str9);
        str = str7;
        sb.append(str);
        sb.append(linkedHashSet);
        debugLog$default(this, sb.toString(), false, 2, null);
        close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runControl$lambda$29(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        debugLog$default(airPlaySession, str, false, 2, null);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x013e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final com.shilapi.xcertplay.airplay.RtspMessage.Response handle(com.shilapi.xcertplay.airplay.RtspMessage.Request request) {
        int i;
        java.lang.String strValueOf;
        java.lang.Object obj;
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapEmptyMap;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.String method = request.getMethod();
        switch (method.hashCode()) {
            case -1881579439:
                if (method.equals("RECORD")) {
                    this.listener.onSessionActive(this);
                    return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null);
                }
                break;
            case -880847356:
                if (method.equals("TEARDOWN")) {
                    return handleTeardown(request);
                }
                break;
            case 71242700:
                if (method.equals("SET_PARAMETER")) {
                    if (this.config.getMain().fpFetchUseHandsetCornerMask() && request.getBody().length <= 589824) {
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this;
                            obj3 = kotlin.Result.constructor-impl(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(request.getBody()));
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                        if (kotlin.Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        byte[] bArrFindIphoneCornerMask$default = com.shilapi.xcertplay.airplay.AirPlaySessionKt.findIphoneCornerMask$default(obj3, 0, 2, null);
                        if (bArrFindIphoneCornerMask$default != null) {
                            fpSignalCornerMask(bArrFindIphoneCornerMask$default);
                        }
                        break;
                    }
                    return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null);
                }
                break;
            case 78791261:
                if (method.equals("SETUP")) {
                    return handleSetup(request);
                }
                break;
        }
        if (com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchBufferedSoundOutEnabled(this.config) && BUFFERED_AUDIO_METHODS.contains(request.getMethod())) {
            if (request.getBody().length == 0 && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GETANCHOR")) {
                mapEmptyMap = kotlin.collections.MapsKt.emptyMap();
            } else {
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession2 = this;
                    obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.airplay.AirPlaySessionKt.asMap(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(request.getBody())));
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                mapEmptyMap = (java.util.Map) obj;
                if (mapEmptyMap == null) {
                    return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 400, null, null, null, 29, null);
                }
            }
            java.util.Map<java.lang.String, java.lang.Object> mapOnBufferedAudioControl = this.media.onBufferedAudioControl(this, request.getMethod(), mapEmptyMap);
            if (kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GETANCHOR")) {
                int i2 = this.getAnchorLogs;
                this.getAnchorLogs = i2 + 1;
                if (i2 < 4) {
                    java.lang.String method2 = request.getMethod();
                    if (mapOnBufferedAudioControl == null) {
                        obj2 = "ok";
                    } else {
                        obj2 = mapOnBufferedAudioControl;
                    }
                    debugLog$default(this, "airplay " + method2 + " " + mapEmptyMap + " -> " + obj2, false, 2, null);
                }
            } else {
                java.lang.String method3 = request.getMethod();
                if (mapOnBufferedAudioControl == null) {
                    obj2 = "ok";
                } else {
                    obj2 = mapOnBufferedAudioControl;
                }
                debugLog$default(this, "airplay " + method3 + " " + mapEmptyMap + " -> " + obj2, false, 2, null);
            }
            return mapOnBufferedAudioControl == null ? new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null) : new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PLIST_CONTENT_TYPE)), com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(mapOnBufferedAudioControl), 7, null);
        }
        java.lang.String lowerCase = request.getPath().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (kotlin.text.StringsKt.endsWith$default(lowerCase, "/pair-setup", false, 2, (java.lang.Object) null)) {
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PAIRING_CONTENT_TYPE)), this.pairSetup.handle(request.getBody()), 7, null);
        }
        if (kotlin.text.StringsKt.endsWith$default(lowerCase, "/pair-verify", false, 2, (java.lang.Object) null)) {
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PAIRING_CONTENT_TYPE)), this.pairVerify.handle(request.getBody()), 7, null);
        }
        if (kotlin.text.StringsKt.endsWith$default(lowerCase, "/auth-setup", false, 2, (java.lang.Object) null)) {
            com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator = this.mfi;
            byte[] bArrHandle = mfiAuthenticator != null ? com.shilapi.xcertplay.airplay.MfiSapAuthSetup.INSTANCE.handle(request.getBody(), mfiAuthenticator) : null;
            return bArrHandle == null ? new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 400, null, null, null, 29, null) : new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", OCTET_CONTENT_TYPE)), bArrHandle, 7, null);
        }
        if (!kotlin.text.StringsKt.endsWith$default(lowerCase, "/info", false, 2, (java.lang.Object) null)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST")) {
                i = 2;
                if (kotlin.text.StringsKt.endsWith$default(lowerCase, "/command", false, 2, (java.lang.Object) null)) {
                    return fpProcessCommand(request);
                }
            } else {
                i = 2;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST") && kotlin.text.StringsKt.endsWith$default(lowerCase, "/feedback", false, i, (java.lang.Object) null)) {
                java.util.Map<java.lang.String, java.lang.Object> mapOnFeedback = this.media.onFeedback(this);
                return mapOnFeedback == null ? new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null) : new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PLIST_CONTENT_TYPE)), com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(mapOnFeedback), 7, null);
            }
            debugLog$default(this, "airplay unhandled method=" + request.getMethod() + " path=" + request.getPath() + " body=" + request.getBody().length, false, 2, null);
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null);
        }
        com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe = this.configuredProbe;
        if (mediaFormatProbe == null || !mediaFormatProbe.getCompatibleProfile$shared() || this.mainBufferedNegotiated) {
            fpOpActivateMediaProbe();
        }
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapBuild = com.shilapi.xcertplay.airplay.AirPlayInfoPlist.INSTANCE.build(this.config);
        boolean z = (getDolbyAudioFormats$shared().isEmpty() && getApacAudioFormats$shared().isEmpty()) ? false : true;
        debugLog$default(this, "Dolby offer: enabled=" + z + " apacIndices=" + getApacAudioFormats$shared() + " extendedIndices=" + getDolbyAudioFormats$shared() + " mainBuffered=" + com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchBufferedSoundOutEnabled(this.config) + " audioDisabled=" + this.config.fpFetchSuspendSoundOut() + " bufferedIndices=" + getBufferedAudioFormats$shared() + " extendedAacAdvertised=" + getBufferedAudioFormats$shared().contains(23) + " aacBootstrap=" + (!this.config.fpFetchSuspendSoundOut()) + "; no-playback-confirmation", false, 2, null);
        if (com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchBufferedSoundOutEnabled(this.config) || this.config.fpFetchMediaShapeProbe() != null) {
            java.util.Iterator<T> it = com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics.INSTANCE.offer(mapBuild).iterator();
            while (it.hasNext()) {
                debugLog$default(this, (java.lang.String) it.next(), false, 2, null);
            }
        }
        if (!(request.getBody().length == 0)) {
            try {
                strValueOf = java.lang.String.valueOf(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(request.getBody()));
            } catch (java.lang.Exception unused) {
                strValueOf = "<unparseable " + request.getBody().length + " bytes>";
            }
            debugLog$default(this, "airplay /info request=" + strValueOf, false, 2, null);
        }
        java.lang.Object obj4 = mapBuild.get("features");
        java.lang.Object obj5 = mapBuild.get("audioFormats");
        java.util.List list = obj5 instanceof java.util.List ? (java.util.List) obj5 : null;
        int size = list != null ? list.size() : 0;
        java.lang.Object obj6 = mapBuild.get("audioLatencies");
        java.util.List list2 = obj6 instanceof java.util.List ? (java.util.List) obj6 : null;
        com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "airplay /info features=" + obj4 + " audioFormats=" + size + " audioLatencies=" + (list2 != null ? list2.size() : 0));
        debugLog$default(this, "airplay /info videoInCar=" + this.config.fpFetchVisualInAuto() + " videoPlaybackAllowed=" + (this.config.fpFetchVisualInAuto() ? java.lang.Boolean.valueOf(com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.getAllowed()) : "not-offered"), false, 2, null);
        java.lang.Object obj7 = mapBuild.get("displays");
        java.lang.StringBuilder sb = new java.lang.StringBuilder("airplay /info displays=");
        sb.append(obj7);
        debugLog$default(this, sb.toString(), false, 2, null);
        return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PLIST_CONTENT_TYPE)), com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(mapBuild), 7, null);
    }

    private final void fpSignalSetupRespSent() {
        try {
            this.media.onSetupResponseSent(this);
        } catch (java.lang.Exception e) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "airplay SETUP response callback failed", e);
        }
        fpReapplyDashContent();
    }

    static /* synthetic */ void debugLog$default(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        airPlaySession.debugLog(str, z);
    }

    private final void debugLog(java.lang.String message, boolean uiVisible) {
        com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", message);
        if (uiVisible) {
            try {
                this.listener.onDebugLog(message);
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "debug log callback failed", e);
            }
        }
    }

    private final void trace(kotlin.jvm.functions.Function0<java.lang.String> message) {
        if (this.listener.getWantsTrace()) {
            try {
                this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + message.invoke());
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:58:0x01fd  */
    private final com.shilapi.xcertplay.airplay.RtspMessage.Response handleSetup(com.shilapi.xcertplay.airplay.RtspMessage.Request request) throws kotlin.NoWhenBranchMatchedException {
        java.lang.Object objValueOf;
        try {
            java.util.Map mapAsMap = com.shilapi.xcertplay.airplay.AirPlaySessionKt.asMap(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(request.getBody()));
            if (mapAsMap == null) {
                return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 400, null, null, null, 29, null);
            }
            debugLog$default(this, "airplay SETUP keys=" + kotlin.collections.CollectionsKt.sorted(mapAsMap.keySet()), false, 2, null);
            java.lang.Object obj = mapAsMap.get("streams");
            java.util.List<?> list = obj instanceof java.util.List ? (java.util.List) obj : null;
            if (list != null) {
                java.util.List<java.lang.Object> listFpProcessStreams = fpProcessStreams(list);
                debugLog$default(this, "airplay SETUP response streams=" + listFpProcessStreams, false, 2, null);
                byte[] bArrEncode = com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("streams", listFpProcessStreams)}));
                if (this.listener.getWantsTrace()) {
                    try {
                        this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay SETUP response bplistHex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(bArrEncode))));
                    } catch (java.lang.Exception e) {
                        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
                    }
                }
                return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PLIST_CONTENT_TYPE)), bArrEncode, 7, null);
            }
            java.lang.String strString = com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("name"));
            java.lang.String strString2 = com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("deviceID"));
            java.lang.String lowerCase = com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("macAddress")).toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            java.lang.String strString3 = com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("model"));
            debugLog$default(this, com.shilapi.xcertplay.airplay.AirPlayPeerDiagnostics.INSTANCE.summary(strString3, com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("osVersion")), com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("sourceVersion"))), false, 2, null);
            java.lang.String str = strString2;
            if (str.length() > 0) {
                this.deviceBtMac = strString2;
            }
            if (strString.length() > 0 || str.length() > 0 || lowerCase.length() > 0) {
                this.listener.onDeviceInfo(this, new com.shilapi.xcertplay.airplay.AirPlayDeviceInfo(strString, strString2, lowerCase, strString3));
            }
            java.lang.Long lM473long = com.shilapi.xcertplay.airplay.AirPlaySessionKt.m473long(mapAsMap.get("timingPort"));
            int iFpEnterTiming = fpEnterTiming(lM473long != null ? (int) lM473long.longValue() : 0);
            int iFpEnterEvt = fpEnterEvt();
            java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("timingPort", java.lang.Integer.valueOf(iFpEnterTiming)), kotlin.TuplesKt.to("eventPort", java.lang.Integer.valueOf(iFpEnterEvt))});
            if (kotlin.jvm.internal.Intrinsics.areEqual(mapAsMap.get("keepAliveLowPower"), true) || kotlin.jvm.internal.Intrinsics.areEqual(mapAsMap.get("keepAliveLowPower"), 1L)) {
                objValueOf = java.lang.Integer.valueOf(fpEnterKeepAlive());
                linkedHashMapLinkedMapOf.put("keepAlivePort", objValueOf);
            } else {
                objValueOf = null;
            }
            if (objValueOf == null) {
                objValueOf = "none";
            }
            debugLog$default(this, "airplay SETUP session ports timingPort=" + iFpEnterTiming + " eventPort=" + iFpEnterEvt + " keepAlivePort=" + objValueOf, false, 2, null);
            com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe = this.configuredProbe;
            if (mediaFormatProbe == null || !mediaFormatProbe.getRealtime$shared()) {
                java.lang.Object obj2 = mapAsMap.get("features");
                java.util.List list2 = obj2 instanceof java.util.List ? (java.util.List) obj2 : null;
                if (list2 != null && list2.contains(com.shilapi.xcertplay.airplay.AirPlaySessionKt.MAIN_BUFFERED_FEATURE)) {
                    fpOpActivateMediaProbe();
                }
            } else {
                fpOpActivateMediaProbe();
            }
            com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig = this.config;
            java.lang.Object obj3 = mapAsMap.get("features");
            java.util.List<java.lang.String> listFpOpSetupEnabledFeatures = com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpSetupEnabledFeatures(airPlayConfig, obj3 instanceof java.util.List ? (java.util.List) obj3 : null);
            this.mainBufferedNegotiated = listFpOpSetupEnabledFeatures.contains(com.shilapi.xcertplay.airplay.AirPlaySessionKt.MAIN_BUFFERED_FEATURE);
            boolean zFpFetchBufferedSoundOutEnabled = com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchBufferedSoundOutEnabled(this.config);
            boolean z = (com.shilapi.xcertplay.airplay.AirPlayInfoPlist.INSTANCE.features(this.config) & com.shilapi.xcertplay.airplay.AirPlayInfoPlist.FEATURE_BUFFERED_AUDIO) != 0;
            java.lang.Object obj4 = mapAsMap.get("features");
            java.util.List list3 = obj4 instanceof java.util.List ? (java.util.List) obj4 : null;
            boolean z2 = list3 != null && list3.contains(com.shilapi.xcertplay.airplay.AirPlaySessionKt.MAIN_BUFFERED_FEATURE);
            debugLog$default(this, "Buffered negotiation: enabled=" + zFpFetchBufferedSoundOutEnabled + " bit40=" + z + " peerProposed=" + z2 + " negotiated=" + listFpOpSetupEnabledFeatures.contains(com.shilapi.xcertplay.airplay.AirPlaySessionKt.MAIN_BUFFERED_FEATURE) + "; packetFormatAPAP-selected-in-stream-SETUP", false, 2, null);
            boolean zContains = listFpOpSetupEnabledFeatures.contains(com.shilapi.xcertplay.airplay.VideoInCar.FEATURE);
            com.shilapi.xcertplay.airplay.VideoPlaybackDelivery featureEnabled = this.videoPlaybackAvailability.setFeatureEnabled(zContains);
            java.lang.StringBuilder sb = new java.lang.StringBuilder("airplay video playback negotiated=");
            sb.append(zContains);
            sb.append(" availability=");
            sb.append(featureEnabled);
            debugLog$default(this, sb.toString(), false, 2, null);
            linkedHashMapLinkedMapOf.put("enabledFeatures", listFpOpSetupEnabledFeatures);
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, null, null, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Content-Type", PLIST_CONTENT_TYPE)), com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(linkedHashMapLinkedMapOf), 7, null);
        } catch (java.lang.Exception e2) {
            com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "airplay SETUP plist decode failed body=" + request.getBody().length, e2);
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 400, null, null, null, 29, null);
        }
    }

    private final java.util.List<java.lang.Object> fpProcessStreams(java.util.List<?> list) {
        java.lang.Long lM473long;
        byte[] bArrFindIphoneCornerMask$default;
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.Object obj4;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            java.util.Map<java.lang.String, ? extends java.lang.Object> mapAsMap = com.shilapi.xcertplay.airplay.AirPlaySessionKt.asMap(it.next());
            if (mapAsMap != null && (lM473long = com.shilapi.xcertplay.airplay.AirPlaySessionKt.m473long(mapAsMap.get("type"))) != null) {
                int iLongValue = (int) lM473long.longValue();
                debugLog$default(this, "airplay SETUP stream type=" + iLongValue + " payload=" + mapAsMap, false, 2, null);
                if (iLongValue == 110 || iLongValue == 111) {
                    java.lang.Integer numOnScreen = this.media.onScreen(this, iLongValue, mapAsMap);
                    debugLog$default(this, "airplay screen stream type=" + iLongValue + " dataPort=" + (numOnScreen == null ? "rejected" : numOnScreen), false, 2, null);
                    if (numOnScreen != null) {
                        if (iLongValue == 110 && this.config.getMain().fpFetchUseHandsetCornerMask() && (bArrFindIphoneCornerMask$default = com.shilapi.xcertplay.airplay.AirPlaySessionKt.findIphoneCornerMask$default(mapAsMap, 0, 2, null)) != null) {
                            fpSignalCornerMask(bArrFindIphoneCornerMask$default);
                        }
                        this.activeStreams.add(java.lang.Integer.valueOf(iLongValue));
                        if (iLongValue == 111) {
                            fpBeginDashContent();
                        } else {
                            this.mainScreenToken = new java.lang.Object();
                        }
                        arrayList.add(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", java.lang.Integer.valueOf(iLongValue)), kotlin.TuplesKt.to("dataPort", numOnScreen)}));
                    }
                } else {
                    java.lang.Object obj5 = "none";
                    if (iLongValue != 130) {
                        switch (iLongValue) {
                            case 100:
                            case 101:
                            case 102:
                                com.shilapi.xcertplay.airplay.MediaFormatProbeReport mediaFormatProbeReport = this.mediaFormatProbeReport;
                                if (mediaFormatProbeReport != null) {
                                    mediaFormatProbeReport.fallback(iLongValue, mapAsMap.get("audioType"));
                                }
                                java.util.Map<java.lang.String, java.lang.Object> mapOnAudio = this.media.onAudio(this, iLongValue, mapAsMap);
                                boolean z = mapOnAudio != null;
                                if (mapOnAudio == null || (obj = mapOnAudio.get("dataPort")) == null) {
                                    obj = "none";
                                }
                                if (mapOnAudio != null && (obj2 = mapOnAudio.get("controlPort")) != null) {
                                    obj5 = obj2;
                                }
                                debugLog$default(this, "airplay audio stream type=" + iLongValue + " accepted=" + z + " dataPort=" + obj + " controlPort=" + obj5, false, 2, null);
                                if (mapOnAudio != null) {
                                    this.activeStreams.add(java.lang.Integer.valueOf(iLongValue));
                                    arrayList.add(mapOnAudio);
                                }
                                break;
                            case 103:
                                java.util.Iterator<T> it2 = com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics.INSTANCE.setup(mapAsMap).iterator();
                                while (it2.hasNext()) {
                                    debugLog$default(this, (java.lang.String) it2.next(), false, 2, null);
                                }
                                java.util.Map<java.lang.String, java.lang.Object> mapOnBufferedAudio = com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchBufferedSoundOutEnabled(this.config) ? this.media.onBufferedAudio(this, mapAsMap) : null;
                                boolean z2 = mapOnBufferedAudio != null;
                                if (mapOnBufferedAudio != null && (obj3 = mapOnBufferedAudio.get("dataPort")) != null) {
                                    obj5 = obj3;
                                }
                                debugLog$default(this, "airplay buffered audio stream accepted=" + z2 + " dataPort=" + obj5, false, 2, null);
                                if (mapOnBufferedAudio != null) {
                                    this.activeStreams.add(java.lang.Integer.valueOf(iLongValue));
                                    arrayList.add(mapOnBufferedAudio);
                                }
                                break;
                            default:
                                debugLog$default(this, "airplay unsupported stream type=" + iLongValue, false, 2, null);
                                break;
                        }
                    } else {
                        java.util.Map<java.lang.String, java.lang.Object> mapOnDataStream = this.media.onDataStream(this, mapAsMap);
                        boolean z3 = mapOnDataStream != null;
                        if (mapOnDataStream != null && (obj4 = mapOnDataStream.get("dataPort")) != null) {
                            obj5 = obj4;
                        }
                        debugLog$default(this, "airplay data stream type=" + iLongValue + " accepted=" + z3 + " dataPort=" + obj5, false, 2, null);
                        if (mapOnDataStream != null) {
                            this.activeStreams.add(java.lang.Integer.valueOf(iLongValue));
                            arrayList.add(mapOnDataStream);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final com.shilapi.xcertplay.airplay.RtspMessage.Response fpProcessCommand(com.shilapi.xcertplay.airplay.RtspMessage.Request request) {
        java.util.Map mapEmptyMap;
        java.lang.Object obj;
        try {
            mapEmptyMap = com.shilapi.xcertplay.airplay.AirPlaySessionKt.asMap(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(request.getBody()));
            if (mapEmptyMap == null) {
                mapEmptyMap = kotlin.collections.MapsKt.emptyMap();
            }
        } catch (java.lang.Exception unused) {
            mapEmptyMap = kotlin.collections.MapsKt.emptyMap();
        }
        java.lang.String strString = com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapEmptyMap.get("type"));
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapAsMap = com.shilapi.xcertplay.airplay.AirPlaySessionKt.asMap(mapEmptyMap.get("params"));
        if (mapAsMap == null) {
            mapAsMap = kotlin.collections.MapsKt.emptyMap();
        }
        debugLog$default(this, "airplay command type=" + strString + " keys=" + kotlin.collections.CollectionsKt.sorted(mapAsMap.keySet()), false, 2, null);
        java.lang.String str = request.getHeaders().get("x-apple-streamid");
        java.lang.Long longOrNull = str != null ? kotlin.text.StringsKt.toLongOrNull(str) : null;
        java.lang.Object obj2 = mapAsMap.get("data");
        byte[] bArr = obj2 instanceof byte[] ? (byte[]) obj2 : null;
        if (longOrNull != null && bArr != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this;
                obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.airplay.AirPlaySessionKt.asMap(com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(bArr)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.util.Map<java.lang.String, ? extends java.lang.Object> map = (java.util.Map) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            if (map != null) {
                this.listener.onRemoteControlMessage(this, longOrNull.longValue(), map);
            }
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strString, "duckAudio") || kotlin.jvm.internal.Intrinsics.areEqual(strString, "unduckAudio")) {
            java.lang.Object obj3 = mapAsMap.get("volume");
            java.lang.Number number = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
            java.lang.Object obj4 = mapAsMap.get("duration");
            debugLog$default(this, "airplay duck type=" + strString + " requestedGain=" + number + " duration=" + (obj4 instanceof java.lang.Number ? (java.lang.Number) obj4 : null), false, 2, null);
        }
        int iHashCode = strString.hashCode();
        if (iHashCode != -1810956643) {
            if (iHashCode != -1742517212) {
                if (iHashCode == -85456540 && strString.equals("modesChanged")) {
                    this.speechState.observe(mapAsMap);
                }
            } else if (strString.equals("unduckAudio")) {
                this.media.onAudioDuck(this, false);
            }
        } else if (strString.equals("duckAudio")) {
            this.media.onAudioDuck(this, true);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strString, "requestUI") && kotlin.jvm.internal.Intrinsics.areEqual(com.shilapi.xcertplay.airplay.AirPlaySessionKt.string(mapAsMap.get("url")), com.shilapi.xcertplay.airplay.VideoInCar.UI_URL)) {
            this.listener.onVideoPlaybackUiRequested(this);
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(strString, "requestUI")) {
            this.listener.onHostUiRequested(this);
        }
        this.listener.onCommand(this, strString, mapAsMap);
        return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null);
    }

    private final com.shilapi.xcertplay.airplay.RtspMessage.Response handleTeardown(com.shilapi.xcertplay.airplay.RtspMessage.Request request) {
        java.lang.Object objDecode;
        try {
            objDecode = com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.decode(request.getBody());
        } catch (java.lang.Exception unused) {
            objDecode = null;
        }
        java.util.List<java.lang.Integer> listFpOpTeardownStreamTypes = com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpTeardownStreamTypes(objDecode);
        java.lang.Object obj = listFpOpTeardownStreamTypes == null ? "all" : listFpOpTeardownStreamTypes;
        debugLog$default(this, "airplay TEARDOWN types=" + obj + " activeBefore=" + this.activeStreams + " requestBytes=" + request.getBody().length, false, 2, null);
        if (this.listener.getWantsTrace()) {
            try {
                this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay TEARDOWN raw" + request.getBody().length + "Hex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(request.getBody()))));
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
            }
        }
        if (listFpOpTeardownStreamTypes == null || listFpOpTeardownStreamTypes.contains(110)) {
            this.mainScreenToken = null;
        }
        if (listFpOpTeardownStreamTypes == null || listFpOpTeardownStreamTypes.contains(111)) {
            fpPurgeDashContent();
        }
        if (listFpOpTeardownStreamTypes == null) {
            java.util.Iterator it = kotlin.collections.CollectionsKt.toList(this.activeStreams).iterator();
            while (it.hasNext()) {
                this.media.onTeardown(this, ((java.lang.Number) it.next()).intValue());
            }
            this.activeStreams.clear();
        } else {
            java.util.Iterator<T> it2 = listFpOpTeardownStreamTypes.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((java.lang.Number) it2.next()).intValue();
                if (this.activeStreams.remove(java.lang.Integer.valueOf(iIntValue))) {
                    this.media.onTeardown(this, iIntValue);
                }
            }
        }
        if (!this.activeStreams.contains(111)) {
            fpPurgeDashContent();
        }
        return new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null);
    }

    private final void fpSignalCornerMask(byte[] bArr) {
        int length = bArr.length;
        if (45 > length || length >= 524289) {
            return;
        }
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.listener;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        airPlaySessionListener.onCornerMask(this, bArrCopyOf, this.config.getMain().fpFetchSpanPixels());
    }

    private final int fpEnterTiming(int i) {
        java.net.InetAddress inetAddress;
        int iListen = this.ntp.listen();
        if (i > 0 && (inetAddress = this.peerAddress) != null) {
            this.ntp.start(inetAddress, i);
        }
        return iListen;
    }

    private final int fpEnterKeepAlive() {
        final java.net.DatagramSocket datagramSocketOpenDatagramSocket = this.networkStack.openDatagramSocket(java.net.InetAddress.getByName("::"), 0);
        this.keepAliveSocket = datagramSocketOpenDatagramSocket;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpRunKeepAlive(datagramSocketOpenDatagramSocket);
            }
        }, "airplay-keepalive");
        thread.setDaemon(true);
        thread.start();
        this.keepAliveThread = thread;
        return datagramSocketOpenDatagramSocket.getLocalPort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunKeepAlive(java.net.DatagramSocket datagramSocket) {
        byte[] bArr = new byte[com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE];
        while (!this.closed.get()) {
            try {
                datagramSocket.receive(new java.net.DatagramPacket(bArr, com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE));
            } catch (java.lang.Exception unused) {
                if (this.closed.get()) {
                    return;
                }
            }
        }
    }

    private final int fpEnterEvt() {
        final java.net.ServerSocket serverSocketOpenServerSocket = this.networkStack.openServerSocket(java.net.InetAddress.getByName("::"), 0, 50);
        this.eventServer = serverSocketOpenServerSocket;
        fpSpawnEvt("airplay-event-accept", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.airplay.AirPlaySession.openEvent$lambda$47(this.f$0, serverSocketOpenServerSocket);
            }
        });
        return serverSocketOpenServerSocket.getLocalPort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openEvent$lambda$47(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.net.ServerSocket serverSocket) {
        airPlaySession.fpAcceptEvt(serverSocket);
        return kotlin.Unit.INSTANCE;
    }

    private final void fpOpTeardown() {
        this.videoPlaybackAvailability.fpAssignEvtPrimed(false);
        this.videoPlaybackAvailability.setFeatureEnabled(false);
        this.ntp.close();
        com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.keepAliveSocket);
        this.keepAliveSocket = null;
        java.lang.Thread thread = this.keepAliveThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.keepAliveThread = null;
        com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.eventServer);
        this.eventServer = null;
        com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.eventSocket);
        this.eventSocket = null;
        this.eventCipher = null;
        java.util.Iterator<T> it = this.eventThreads.iterator();
        while (it.hasNext()) {
            ((java.lang.Thread) it.next()).interrupt();
        }
        this.eventThreads.clear();
    }

    private final void fpAcceptEvt(java.net.ServerSocket serverSocket) {
        try {
            java.net.InetAddress inetAddress = this.peerAddress;
            if (inetAddress == null) {
                throw new java.io.IOException("control peer unknown");
            }
            java.net.Socket socketFpOpAcceptFrom = com.shilapi.xcertplay.airplay.AirPlayTcpAcceptedKt.fpOpAcceptFrom(serverSocket, inetAddress, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.airplay.AirPlaySession.acceptEvent$lambda$49(this.f$0, (java.net.InetAddress) obj);
                }
            });
            socketFpOpAcceptFrom.setSoLinger(true, 0);
            socketFpOpAcceptFrom.setTcpNoDelay(true);
            debugLog$default(this, "airplay event connection accepted from " + socketFpOpAcceptFrom.getRemoteSocketAddress() + " noDelay=" + socketFpOpAcceptFrom.getTcpNoDelay(), false, 2, null);
            this.eventSocket = socketFpOpAcceptFrom;
            byte[] sharedSecret = this.pairVerify.getSharedSecret();
            if (sharedSecret == null) {
                com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "airplay event rejected: pair-verify shared secret unavailable");
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(socketFpOpAcceptFrom);
                close();
                return;
            }
            this.eventCipher = new com.shilapi.xcertplay.airplay.ControlCipher(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpHkdfSha512(sharedSecret, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes("Events-Salt"), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes("Events-Read-Encryption-Key"), 32), com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpHkdfSha512(sharedSecret, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes("Events-Salt"), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes("Events-Write-Encryption-Key"), 32));
            synchronized (this.eventWriteLock) {
                fpTransmitQueuedDarkProfileLocked();
            }
            debugLog$default(this, "airplay video event ready availability=" + this.videoPlaybackAvailability.fpAssignEvtPrimed(true), false, 2, null);
            fpReapplyDashContent();
            fpRunEvtScan(socketFpOpAcceptFrom);
        } catch (java.lang.Exception e) {
            if (this.closed.get()) {
                return;
            }
            com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "airplay event accept failed", e);
            close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit acceptEvent$lambda$49(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.net.InetAddress inetAddress) {
        debugLog$default(airPlaySession, "airplay event rejected sender outside the control session", false, 2, null);
        return kotlin.Unit.INSTANCE;
    }

    private final void fpRunEvtScan(java.net.Socket socket) {
        int i;
        com.shilapi.xcertplay.airplay.ControlCipher controlCipher;
        int i2 = 2;
        boolean z = false;
        java.lang.Object obj = null;
        try {
            try {
                java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(socket.getInputStream());
                java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(socket.getOutputStream());
                byte[] bArr = new byte[0];
                byte[] bArrFpFetchRest = new byte[0];
                byte[] bArr2 = new byte[16384];
                while (!this.closed.get() && (i = bufferedInputStream.read(bArr2)) >= 0 && (controlCipher = this.eventCipher) != null) {
                    byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr2, i);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    byte[] bArrPlus = kotlin.collections.ArraysKt.plus(bArr, bArrCopyOf);
                    try {
                        com.shilapi.xcertplay.airplay.ControlCipher.Decrypted decryptedDecrypt = controlCipher.decrypt(bArrPlus);
                        byte[] bArrFpFetchRest2 = decryptedDecrypt.fpFetchRest();
                        com.shilapi.xcertplay.airplay.RtspMessage.Parsed parsedFpDecodeMessages = com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE.fpDecodeMessages(kotlin.collections.ArraysKt.plus(bArrFpFetchRest, decryptedDecrypt.getData()));
                        bArrFpFetchRest = parsedFpDecodeMessages.fpFetchRest();
                        for (com.shilapi.xcertplay.airplay.RtspMessage.Request request : parsedFpDecodeMessages.getMessages()) {
                            if (!kotlin.text.StringsKt.startsWith$default(request.getMethod(), "RTSP/", z, i2, obj) && !kotlin.text.StringsKt.startsWith$default(request.getMethod(), "HTTP/", z, i2, obj)) {
                                java.lang.String method = request.getMethod();
                                java.lang.String path = request.getPath();
                                java.lang.String str = request.getHeaders().get("cseq");
                                if (str == null) {
                                    str = "-";
                                }
                                debugLog$default(this, "airplay event rx " + method + " " + path + " cseq=" + str + " body=" + request.getBody().length, false, 2, null);
                                byte[] bArrFpComposeResp = com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE.fpComposeResp(request, new com.shilapi.xcertplay.airplay.RtspMessage.Response(null, 200, null, null, null, 29, null));
                                if (this.listener.getWantsTrace()) {
                                    try {
                                        this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay event rx headers=" + request.getHeaders() + " bodyHex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(request.getBody()))));
                                    } catch (java.lang.Exception e) {
                                        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
                                    }
                                }
                                if (this.listener.getWantsTrace()) {
                                    try {
                                        this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) ("airplay event tx wireHex=" + com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpOpToHex(bArrFpComposeResp))));
                                    } catch (java.lang.Exception e2) {
                                        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e2);
                                    }
                                }
                                synchronized (this.eventWriteLock) {
                                    bufferedOutputStream.write(controlCipher.encrypt(bArrFpComposeResp));
                                    bufferedOutputStream.flush();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                }
                                i2 = 2;
                                z = false;
                                obj = null;
                            }
                        }
                        bArr = bArrFpFetchRest2;
                    } catch (java.lang.Exception e3) {
                        com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "airplay event decrypt failed encrypted=" + bArrPlus.length, e3);
                    }
                }
                debugLog$default(this, "airplay event connection closed", false, 2, null);
                this.videoPlaybackAvailability.fpAssignEvtPrimed(false);
                if (this.eventSocket == socket) {
                    this.eventSocket = null;
                }
                this.eventCipher = null;
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(socket);
                if (this.closed.get()) {
                    return;
                }
            } catch (java.lang.Exception e4) {
                if (!this.closed.get()) {
                    com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "airplay event read failed", e4);
                }
                debugLog$default(this, "airplay event connection closed", false, 2, null);
                this.videoPlaybackAvailability.fpAssignEvtPrimed(false);
                if (this.eventSocket == socket) {
                    this.eventSocket = null;
                }
                this.eventCipher = null;
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(socket);
                if (this.closed.get()) {
                    return;
                }
            }
            close();
        } catch (java.lang.Throwable th) {
            debugLog$default(this, "airplay event connection closed", false, 2, null);
            this.videoPlaybackAvailability.fpAssignEvtPrimed(false);
            if (this.eventSocket == socket) {
                this.eventSocket = null;
            }
            this.eventCipher = null;
            com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(socket);
            if (!this.closed.get()) {
                close();
            }
            throw th;
        }
    }

    private final void fpSpawnEvt(java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.AirPlaySession$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        }, str);
        thread.setDaemon(true);
        this.eventThreads.add(thread);
        thread.start();
    }

    /* JADX INFO: compiled from: AirPlaySession.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlaySession$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PLIST_CONTENT_TYPE", "PAIRING_CONTENT_TYPE", "OCTET_CONTENT_TYPE", "STREAM_TYPE_MAIN_SCREEN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STREAM_TYPE_ALT_SCREEN", "STREAM_TYPE_MAIN_AUDIO", "STREAM_TYPE_ALT_AUDIO", "STREAM_TYPE_MAIN_HIGH_AUDIO", "STREAM_TYPE_DATA", "STREAM_TYPE_MAIN_BUFFERED_AUDIO", "BUFFERED_AUDIO_METHODS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "READ_CHUNK_BYTES", "ZOOM_DIRECTION_IN", "ZOOM_DIRECTION_OUT", "EVENT_READY_POLL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NANOS_PER_MILLISECOND", "TOUCH_HID_REPORT_BYTES", "TOUCH_HID_BPLIST_TEMPLATE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TOUCH_HID_REPORT_OFFSET", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static {
        int i;
        int length;
        byte[] bArr = {17, 34, 51, 68, 85, 102, 119, 24, 41, 58, 75, 92};
        byte[] bArr2 = {109, 126, 31, 32, 49, 66, 83, 100, 117, 22, 39, 56};
        java.lang.String string = java.lang.Integer.toString(com.shilapi.xcertplay.airplay.AirPlayHid.TOUCH_HID_UID, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bArrEncode = com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "hidSendReport"), kotlin.TuplesKt.to("uuid", string), kotlin.TuplesKt.to("hidReport", bArr)}));
        byte[] bArrEncode2 = com.shilapi.xcertplay.airplay.BplistCodec.INSTANCE.encode(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "hidSendReport"), kotlin.TuplesKt.to("uuid", string), kotlin.TuplesKt.to("hidReport", bArr2)}));
        if (bArrEncode.length == bArrEncode2.length && (length = bArrEncode.length - 12) >= 0) {
            i = 0;
            while (true) {
                int i2 = 0;
                boolean z = true;
                boolean z2 = true;
                while (i2 < 12) {
                    int i3 = i + i2;
                    if (bArrEncode[i3] != bArr[i2]) {
                        z = z;
                        z = false;
                    }
                    z = z;
                    z2 = z2;
                    if (bArrEncode2[i3] != bArr2[i2]) {
                        z2 = false;
                    }
                    if (!z || !z2) {
                        break;
                    }
                    i2++;
                    z = z;
                    z2 = z2;
                }
                if (z && z2) {
                    byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrEncode, bArrEncode.length);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    kotlin.collections.ArraysKt.copyInto$default(bArr2, bArrCopyOf, i, 0, 0, 12, (java.lang.Object) null);
                    if (!java.util.Arrays.equals(bArrCopyOf, bArrEncode2)) {
                        break;
                    } else {
                        break;
                    }
                }
                if (i == length) {
                    i = -1;
                    break;
                }
                i++;
            }
        } else {
            i = -1;
            break;
        }
        TOUCH_HID_BPLIST_TEMPLATE = i >= 0 ? bArrEncode : null;
        TOUCH_HID_REPORT_OFFSET = i;
    }

    public final void logTrace$shared(java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        if (this.listener.getWantsTrace()) {
            try {
                this.listener.onDebugLog(com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX + ((java.lang.Object) message));
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "trace log callback failed", e);
            }
        }
    }
}
