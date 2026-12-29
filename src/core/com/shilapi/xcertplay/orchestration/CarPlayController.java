package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'*\u0004Ó\u0001Û\u0001\u0018\u0000 ¸\u00032\u00020\u0001:\u000e²\u0003³\u0003´\u0003µ\u0003¶\u0003·\u0003¸\u0003B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\n\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u001a\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020,2\b\b\u0002\u00100\u001a\u000201H\u0002J\b\u0010s\u001a\u0004\u0018\u00010tJ\u0006\u0010u\u001a\u00020vJ\u0006\u0010w\u001a\u00020.J\u0006\u0010x\u001a\u000201J\u0017\u0010y\u001a\u0004\u0018\u00010r2\b\u0010z\u001a\u0004\u0018\u00010&¢\u0006\u0002\u0010{J(\u0010\u0090\u0001\u001a\u00020.2\u0007\u0010\u0091\u0001\u001a\u0002012\u0016\u0010\u0092\u0001\u001a\u0011\u0012\u0004\u0012\u00020?\u0012\u0006\u0012\u0004\u0018\u00010B0\u0093\u0001J\t\u0010×\u0001\u001a\u0004\u0018\u00010eJ\u001d\u0010Ø\u0001\u001a\u0018\u0012\u0004\u0012\u00020e\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0004\u0012\u00020&\u0018\u00010Ù\u0001J#\u0010Ý\u0001\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011J\u0007\u0010Þ\u0001\u001a\u00020.J\t\u0010ß\u0001\u001a\u0004\u0018\u00010BJ\u0007\u0010à\u0001\u001a\u00020.J\u0007\u0010á\u0001\u001a\u00020\u0013J\u0007\u0010â\u0001\u001a\u00020\u0013J\u0007\u0010ã\u0001\u001a\u00020\u0013J\u0018\u0010ê\u0001\u001a\u00020.2\u000f\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030ç\u00010æ\u0001J\u001a\u0010ì\u0001\u001a\u00020.2\u000f\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030ç\u00010æ\u0001H\u0002J-\u0010í\u0001\u001a\u00020.2\u0011\u0010î\u0001\u001a\f\u0012\u0005\u0012\u00030ç\u0001\u0018\u00010æ\u00012\u000f\u0010ï\u0001\u001a\n\u0012\u0005\u0012\u00030ç\u00010æ\u0001H\u0002J\u0010\u0010ð\u0001\u001a\u00020.2\u0007\u0010ñ\u0001\u001a\u00020&J\u001c\u0010ò\u0001\u001a\u00020.2\b\u0010ó\u0001\u001a\u00030ô\u00012\t\b\u0002\u0010õ\u0001\u001a\u00020.J\u0010\u0010ö\u0001\u001a\u00020\u00132\u0007\u0010÷\u0001\u001a\u00020.J\u0015\u0010ø\u0001\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0018\u00010iJ\t\u0010ù\u0001\u001a\u0004\u0018\u00010BJ\u0007\u0010ú\u0001\u001a\u00020.J\u0010\u0010û\u0001\u001a\u00020.2\u0007\u0010ü\u0001\u001a\u00020.J\u0007\u0010ý\u0001\u001a\u00020.J\u0007\u0010þ\u0001\u001a\u00020.J\u0007\u0010ÿ\u0001\u001a\u00020.J\u0012\u0010\u0080\u0002\u001a\u00020.2\u0007\u0010ñ\u0001\u001a\u00020&H\u0002J\u0010\u0010\u0086\u0002\u001a\u00020.2\u0007\u0010ñ\u0001\u001a\u00020&J\u0010\u0010\u0087\u0002\u001a\u00020.2\u0007\u0010ñ\u0001\u001a\u00020&J\t\u0010\u0088\u0002\u001a\u00020\u0013H\u0016J%\u0010\u0089\u0002\u001a\u00020\u00132\u0007\u0010\u008a\u0002\u001a\u00020?2\u0013\u0010\u008b\u0002\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00130\u0011J\u0012\u0010\u008c\u0002\u001a\u00020\u00132\u0007\u0010\u008d\u0002\u001a\u00020eH\u0002J\u0012\u0010\u008e\u0002\u001a\u00020\u00132\u0007\u0010\u008f\u0002\u001a\u00020.H\u0002J\u000f\u0010\u0090\u0002\u001a\u00020.2\u0006\u00100\u001a\u000201J\u001c\u0010\u0091\u0002\u001a\u00020\u00132\u0007\u0010\u0092\u0002\u001a\u00020?2\b\u0010\u0093\u0002\u001a\u00030\u0094\u0002H\u0002J?\u0010\u0095\u0002\u001a\u00020\u00132\r\u0010\u0096\u0002\u001a\b\u0012\u0004\u0012\u00020.0\u00152\u000f\b\u0002\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020.0\u00152\u0016\b\u0002\u0010\u0098\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u0099\u0002\u0012\u0004\u0012\u00020\u00130\u0011J\u0012\u0010\u009a\u0002\u001a\u00020\u00132\u0007\u0010\u009b\u0002\u001a\u00020rH\u0002J\t\u0010\u009c\u0002\u001a\u00020\u0013H\u0002J\u0013\u0010\u009d\u0002\u001a\u00020\u00132\b\u0010\u009e\u0002\u001a\u00030\u009f\u0002H\u0002J\t\u0010 \u0002\u001a\u00020\u0013H\u0002J\u0012\u0010¡\u0002\u001a\u00020\u00132\u0007\u0010¢\u0002\u001a\u00020]H\u0002J\u0012\u0010£\u0002\u001a\u00020\u00132\u0007\u0010¢\u0002\u001a\u00020]H\u0002J\t\u0010¤\u0002\u001a\u00020\u0013H\u0002J\u0012\u0010¥\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u0013\u0010§\u0002\u001a\u00020\u00132\b\u0010¨\u0002\u001a\u00030©\u0002H\u0002J\u0012\u0010ª\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u0012\u0010«\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u001c\u0010®\u0002\u001a\u00030¯\u00022\u0007\u0010\u001f\u001a\u00030°\u00022\u0007\u0010±\u0002\u001a\u00020&H\u0002J-\u0010²\u0002\u001a\u00020&2\u0007\u0010\u001f\u001a\u00030°\u00022\u0007\u0010±\u0002\u001a\u00020&2\u0007\u0010³\u0002\u001a\u00020&2\u0007\u0010´\u0002\u001a\u00020&H\u0002J4\u0010µ\u0002\u001a\u00030¶\u00022\b\u0010·\u0002\u001a\u00030¶\u00022\u0007\u0010\u001f\u001a\u00030°\u00022\u0015\u0010¸\u0002\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0005\u0012\u00030¯\u00020\u0093\u0001H\u0002J\t\u0010¹\u0002\u001a\u00020\u0013H\u0002J\t\u0010º\u0002\u001a\u00020\u0013H\u0002J\u001c\u0010»\u0002\u001a\u00020\u00132\u000b\b\u0002\u0010¼\u0002\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0003\u0010½\u0002J\t\u0010¾\u0002\u001a\u00020\u0013H\u0002J\u0012\u0010¿\u0002\u001a\u00020\u00132\u0007\u0010À\u0002\u001a\u00020&H\u0002J\u0013\u0010Á\u0002\u001a\u00020.2\b\u0010Â\u0002\u001a\u00030Ã\u0002H\u0002J\u001c\u0010Ä\u0002\u001a\u00020\r2\u0007\u0010À\u0002\u001a\u00020&2\b\u0010Å\u0002\u001a\u00030\u009f\u0001H\u0002J\u0012\u0010Æ\u0002\u001a\u00020\u00132\u0007\u0010À\u0002\u001a\u00020&H\u0002J\t\u0010Ç\u0002\u001a\u00020\u0013H\u0002J\u0012\u0010È\u0002\u001a\u00020.2\u0007\u0010À\u0002\u001a\u00020&H\u0002J\u0012\u0010É\u0002\u001a\u00020\u00132\u0007\u0010À\u0002\u001a\u00020&H\u0002J\u0012\u0010Ê\u0002\u001a\u00020\u00132\u0007\u0010À\u0002\u001a\u00020&H\u0002J\u0013\u0010Ë\u0002\u001a\u0002012\b\u0010Ì\u0002\u001a\u00030Í\u0002H\u0002J\t\u0010Î\u0002\u001a\u00020\u0013H\u0002J\t\u0010Ï\u0002\u001a\u00020\u0013H\u0002J\t\u0010Ð\u0002\u001a\u00020\u0013H\u0002J\t\u0010Ñ\u0002\u001a\u00020\u0013H\u0002J\u0012\u0010Ò\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u001d\u0010Ó\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020Q2\t\b\u0002\u0010Ô\u0002\u001a\u00020.H\u0002J\u0012\u0010Õ\u0002\u001a\u00020?2\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u0012\u0010Ö\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u0013\u0010×\u0002\u001a\u00020\u00132\b\u0010¨\u0002\u001a\u00030Ø\u0002H\u0002J\u001d\u0010Ù\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020Q2\t\b\u0002\u0010Ú\u0002\u001a\u00020.H\u0002J(\u0010Û\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020Q2\t\b\u0002\u0010Ü\u0002\u001a\u00020.2\t\b\u0002\u0010Ý\u0002\u001a\u00020.H\u0002J\u0012\u0010Þ\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u001b\u0010Þ\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020Q2\u0007\u0010ß\u0002\u001a\u000201H\u0002J\u0012\u0010à\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u0012\u0010á\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J \u0010â\u0002\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020[2\r\u0010ã\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002J\u0012\u0010ä\u0002\u001a\u00020\u00132\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u0013\u0010å\u0002\u001a\u00030æ\u00022\u0007\u0010¦\u0002\u001a\u00020QH\u0002J\u001d\u0010ç\u0002\u001a\u00020\u00132\b\u0010è\u0002\u001a\u00030é\u00022\b\u0010ê\u0002\u001a\u00030æ\u0002H\u0002J\u0013\u0010ë\u0002\u001a\u00020\u00132\b\u0010ê\u0002\u001a\u00030æ\u0002H\u0002J\u0013\u0010ì\u0002\u001a\u00020\u00162\b\u0010·\u0002\u001a\u00030í\u0002H\u0002J\u0015\u0010î\u0002\u001a\u0004\u0018\u00010?2\b\u0010ï\u0002\u001a\u00030ð\u0002H\u0002J\u0012\u0010ñ\u0002\u001a\u00020.2\u0007\u0010ò\u0002\u001a\u00020?H\u0002J\u001d\u0010ó\u0002\u001a\u00020\u00132\u0007\u0010\u008d\u0002\u001a\u00020e2\t\u0010ô\u0002\u001a\u0004\u0018\u00010BH\u0002J#\u0010õ\u0002\u001a\u0011\u0012\u0005\u0012\u00030³\u0001\u0012\u0004\u0012\u00020?\u0018\u00010i2\t\u0010ô\u0002\u001a\u0004\u0018\u00010BH\u0002J\u0016\u0010ö\u0002\u001a\u0004\u0018\u00010?2\t\u0010÷\u0002\u001a\u0004\u0018\u00010BH\u0002J\u0013\u0010ø\u0002\u001a\u00030ù\u00022\u0007\u0010À\u0002\u001a\u00020&H\u0002J\u0012\u0010ú\u0002\u001a\u00020.2\u0007\u0010À\u0002\u001a\u00020&H\u0002J\u0013\u0010û\u0002\u001a\u00020\u00132\b\u0010ü\u0002\u001a\u00030ý\u0002H\u0002J\u0012\u0010þ\u0002\u001a\u00030³\u00012\u0006\u0010/\u001a\u00020,H\u0002J\u0013\u0010ÿ\u0002\u001a\u00020\u00132\b\u0010\u0092\u0002\u001a\u00030\u009d\u0001H\u0002J\u001f\u0010\u0080\u0003\u001a\u0005\u0018\u00010\u0081\u00032\b\u0010\u0092\u0002\u001a\u00030\u009d\u00012\u0007\u0010\u0082\u0003\u001a\u00020?H\u0002J\u001c\u0010\u0083\u0003\u001a\u00020\u00132\b\u0010\u0084\u0003\u001a\u00030¯\u00012\u0007\u0010\u0085\u0003\u001a\u00020?H\u0002J\u001c\u0010\u0086\u0003\u001a\u00020\u00132\b\u0010¦\u0002\u001a\u00030³\u00012\u0007\u0010\u0087\u0003\u001a\u00020?H\u0002J*\u0010\u0088\u0003\u001a\u00020\u00132\f\b\u0002\u0010\u0089\u0003\u001a\u0005\u0018\u00010¾\u00012\u000b\b\u0002\u0010À\u0002\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0003\u0010\u008a\u0003J\u0013\u0010\u008b\u0003\u001a\u00020.2\b\u0010¦\u0002\u001a\u00030³\u0001H\u0002J\u0019\u0010\u008c\u0003\u001a\n\u0012\u0005\u0012\u00030³\u00010\u008d\u00032\u0006\u0010/\u001a\u00020,H\u0002J?\u0010\u008c\u0003\u001a\n\u0012\u0005\u0012\u00030³\u00010\u008d\u0003\"\n\b\u0000\u0010\u008e\u0003*\u00030\u008f\u00032\u0006\u0010/\u001a\u00020,2\u0007\u0010\u0090\u0003\u001a\u00020&2\u000f\u0010\u0091\u0003\u001a\n\u0012\u0005\u0012\u0003H\u008e\u00030\u0092\u0003H\u0002J\u0011\u0010\u0093\u0003\u001a\u00020?2\u0006\u0010/\u001a\u00020,H\u0002J\u0012\u0010\u0094\u0003\u001a\u00020\u00132\u0007\u0010À\u0002\u001a\u00020&H\u0002J&\u0010\u0095\u0003\u001a\n\u0012\u0005\u0012\u00030¦\u00010æ\u00012\b\u0010\u0096\u0003\u001a\u00030ù\u00022\t\b\u0002\u0010\u0097\u0003\u001a\u00020.H\u0002J\u0013\u0010\u0098\u0003\u001a\u00020?2\b\u0010\u0085\u0003\u001a\u00030¦\u0001H\u0002J!\u0010\u0099\u0003\u001a\u00020\u00132\u0007\u0010\u009a\u0003\u001a\u00020?2\r\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002J\t\u0010\u009b\u0003\u001a\u000201H\u0002J\u001d\u0010\u009c\u0003\u001a\u00020.2\b\u0010ê\u0002\u001a\u00030æ\u00022\b\u0010\u009d\u0003\u001a\u00030\u0085\u0001H\u0002J\u000e\u0010\u009e\u0003\u001a\u00020?*\u00030\u0085\u0001H\u0002J\f\u0010\u009f\u0003\u001a\u0005\u0018\u00010¾\u0001H\u0002J\t\u0010 \u0003\u001a\u00020\u0013H\u0002J\t\u0010¡\u0003\u001a\u00020\u0013H\u0002J\t\u0010¢\u0003\u001a\u00020\u0013H\u0002J\t\u0010£\u0003\u001a\u00020\u0013H\u0002J\t\u0010¤\u0003\u001a\u00020*H\u0002J\t\u0010¥\u0003\u001a\u00020.H\u0002J&\u0010¦\u0003\u001a\u00020\u00132\b\u0010ï\u0002\u001a\u00030ð\u00022\u000b\b\u0002\u0010À\u0002\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0003\u0010§\u0003J\u0012\u0010¨\u0003\u001a\u00020\u00132\u0007\u0010\u0092\u0001\u001a\u00020?H\u0002J\u0012\u0010©\u0003\u001a\u00020\u00132\u0007\u0010\u0092\u0001\u001a\u00020?H\u0002J\u0013\u0010ª\u0003\u001a\u00020?2\b\u0010ï\u0002\u001a\u00030ð\u0002H\u0002J\u0012\u0010«\u0003\u001a\u0002012\u0007\u0010¬\u0003\u001a\u000201H\u0002J\u001c\u0010¨\u0003\u001a\u00020\u00132\u0007\u0010\u0092\u0001\u001a\u00020?2\b\u0010ï\u0002\u001a\u00030ð\u0002H\u0002J\u0013\u0010\u00ad\u0003\u001a\u00020?2\b\u0010ï\u0002\u001a\u00030ð\u0002H\u0002J%\u0010®\u0003\u001a\u00020\u00132\u0007\u0010¯\u0003\u001a\u00020\u00122\u000b\b\u0002\u0010À\u0002\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0003\u0010°\u0003J\r\u0010±\u0003\u001a\u00020?*\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\n $*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020?0LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020?0LX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020R0PX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0010\u0010W\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010h\u001a\u0010\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020&\u0018\u00010iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010k\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020&0i\u0012\u0004\u0012\u00020.\u0018\u00010iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020oX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010q\u001a\u0004\u0018\u00010rX\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010|\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R,\u0010\u0081\u0001\u001a\u0010\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0082\u0001\u0010~\"\u0006\b\u0083\u0001\u0010\u0080\u0001R2\u0010\u0084\u0001\u001a\u0017\u0012\u0004\u0012\u00020&\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0004\u0012\u00020\u0013\u0018\u00010PX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010T\"\u0005\b\u0087\u0001\u0010VR\"\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0012\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009d\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010£\u0001\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0005\n\u0003\u0010¤\u0001R\u0012\u0010¥\u0001\u001a\u0005\u0018\u00010¦\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¨\u0001\u001a\u0005\u0018\u00010©\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010ª\u0001\u001a\u00030«\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010®\u0001\u001a\u0005\u0018\u00010¯\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010°\u0001\u001a\u0005\u0018\u00010±\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010²\u0001\u001a\u0005\u0018\u00010³\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010´\u0001\u001a\u0005\u0018\u00010µ\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010¶\u0001\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010¸\u0001\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¹\u0001\u001a\u0005\u0018\u00010º\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010½\u0001\u001a\u0005\u0018\u00010¾\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¿\u0001\u001a\u0005\u0018\u00010À\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020e0È\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010É\u0001\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010Ì\u0001\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010Í\u0001\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010Î\u0001\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0005\n\u0003\u0010¤\u0001R\u0010\u0010Ï\u0001\u001a\u00030Ð\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Ñ\u0001\u001a\u00030Ð\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010Ò\u0001\u001a\u00030Ó\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010Ô\u0001R\u0012\u0010Õ\u0001\u001a\u0005\u0018\u00010Ö\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010Ú\u0001\u001a\u00030Û\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010Ü\u0001R\u000f\u0010ä\u0001\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010å\u0001\u001a\f\u0012\u0005\u0012\u00030ç\u0001\u0018\u00010æ\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010è\u0001\u001a\u0005\u0018\u00010é\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\u0081\u0002\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020.\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0082\u0002\u0010~\"\u0006\b\u0083\u0002\u0010\u0080\u0001R\u0010\u0010\u0084\u0002\u001a\u00030\u0085\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020&0æ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0002\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000¨\u0006¹\u0003"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "config", "Lcom/shilapi/xcertplay/orchestration/CarPlayRuntimeConfig;", "airPlayConfig", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "listener", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "media", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "reportStatus", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "loadPairRecord", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "savePairRecord", "clearPairRecord", "locationProvider", "Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "vehicleStatusProvider", "Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;", "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/orchestration/CarPlayRuntimeConfig;Lcom/shilapi/xcertplay/airplay/AirPlayConfig;Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Lcom/shilapi/xcertplay/airplay/PairingStore;Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;)V", "transport", "Lcom/shilapi/xcertplay/orchestration/CarPlayTransport;", "getTransport", "()Lcom/shilapi/xcertplay/orchestration/CarPlayTransport;", "appContext", "kotlin.jvm.PlatformType", "diagnosticAttempt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnosticRun", "Ljava/util/concurrent/atomic/AtomicInteger;", "usbManager", "Landroid/hardware/usb/UsbManager;", "currentBluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "awaitBluetoothEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "adapter", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "iphoneHost", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost;", "getIphoneHost", "()Lcom/shilapi/xcertplay/transport/IphoneUsbHost;", "iphoneHost$delegate", "Lkotlin/Lazy;", "executor", "Ljava/util/concurrent/ExecutorService;", "touchExecutor", "tunnelExecutor", "mainHandler", "Landroid/os/Handler;", "hostId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "systemBuid", "lifecycleLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uiListener", "uiStatusReporter", "permissionGrant", "Ljava/util/concurrent/atomic/AtomicBoolean;", "availabilityPollGeneration", "permissionPollGeneration", "reenumerationAttempts", "wiredDeviceName", "usbAdbGrantAttempts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pendingUsbAdbGrants", "adbUsbGrantUnavailable", "usbAdbGranter", "Lkotlin/Function2;", "Landroid/hardware/usb/UsbDevice;", "Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Result;", "getUsbAdbGranter$shared", "()Lkotlin/jvm/functions/Function2;", "setUsbAdbGranter$shared", "(Lkotlin/jvm/functions/Function2;)V", "lastReportedStatus", "mfiResetLogged", "closed", "phase", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$Phase;", "ch341Host", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost;", "mfiSession", "Lcom/shilapi/xcertplay/orchestration/MfiSession;", "mux", "Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;", "csm", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "activeSession", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "requestedDashboardUrl", "clusterUiLock", "clusterUiStream", "Lkotlin/Pair;", "clusterUiShown", "clusterUiVisibility", "dashboardMapOutputVisible", "dashboardMapEpoch", "playbackStatus", "Lcom/shilapi/xcertplay/media/CarPlayPlaybackStatus;", "albumReplayLock", "initialArtworkReplay", "Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;", "locationReportingSnapshot", "Lcom/shilapi/xcertplay/transport/LocationReportingSnapshot;", "nowPlayingSnapshot", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "isNowPlayingStaleElapsed", "nowPlayingElapsedCount", "matchingArtworkSnapshot", "id", "(Ljava/lang/Integer;)Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;", "playbackListener", "getPlaybackListener", "()Lkotlin/jvm/functions/Function1;", "setPlaybackListener", "(Lkotlin/jvm/functions/Function1;)V", "nowPlayingListener", "getNowPlayingListener", "setNowPlayingListener", "artworkListener", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getArtworkListener", "setArtworkListener", "videoListener", "Lcom/shilapi/xcertplay/orchestration/CarPlayVideoListener;", "getVideoListener", "()Lcom/shilapi/xcertplay/orchestration/CarPlayVideoListener;", "setVideoListener", "(Lcom/shilapi/xcertplay/orchestration/CarPlayVideoListener;)V", "videoGate", "Lcom/shilapi/xcertplay/orchestration/VideoInCarGate;", "sendVideoMessage", "streamId", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hotspot", "Lcom/shilapi/xcertplay/network/WirelessHotspotManager;", "wifiScanPause", "Lcom/shilapi/xcertplay/network/WifiScanPause;", "bonjour", "Lcom/shilapi/xcertplay/network/CarPlayBonjour;", "wirelessResourceLock", "wirelessFailureReported", "instantBluetoothLink", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$InstantBluetoothLink;", "firstTcpWatchdog", "Lcom/shilapi/xcertplay/orchestration/FirstTcpWatchdog;", "wiredStartWatchdog", "Lcom/shilapi/xcertplay/orchestration/WiredStartWatchdog;", "wiredSessionActive", "wiredStartSentAtNanos", "Ljava/lang/Long;", "wirelessPublishedAddress", "Ljava/net/InetAddress;", "wirelessAlternateAddress", "wirelessAddressRecovery", "Lcom/shilapi/xcertplay/network/HotspotAddressRecovery;", "startupTimer", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "wirelessDiagnostics", "Lcom/shilapi/xcertplay/network/WirelessStartupDiagnostics;", "bluetoothSocket", "Landroid/bluetooth/BluetoothSocket;", "bluetoothStream", "Lcom/shilapi/xcertplay/transport/BluetoothRfcommDuplexStream;", "wirelessBluetoothTarget", "Landroid/bluetooth/BluetoothDevice;", "bluetoothMediaHandoff", "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff;", "wiredPeerDeviceName", "wiredBluetoothHandoffRequested", "wirelessTunnelChannel", "wirelessRuntimeIdentification", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "wirelessAirPlayEndpoint", "Lcom/shilapi/xcertplay/transport/Iap2WirelessCarPlayEndpoint;", "vpnService", "Lcom/shilapi/xcertplay/network/CarPlayVpnService;", "wiredAirPlayServer", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer;", "vpnBound", "wirelessHandoffRequested", "wirelessTunnelReady", "wirelessActiveReported", "wirelessHandoffFellBack", "wirelessGeneration", "wirelessConnectionProof", "Lcom/shilapi/xcertplay/orchestration/WirelessConnectionProof;", "permissionCloseable", "attachCloseable", "ch341PermissionCloseable", "lastCh341Listing", "lastIphoneListing", "iphoneWaitStartedAt", "vpnLatch", "Ljava/util/concurrent/CountDownLatch;", "teardownComplete", "serviceConnection", "com/shilapi/xcertplay/orchestration/CarPlayController$serviceConnection$1", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$serviceConnection$1;", "currentCornerMask", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$SessionCornerMask;", "activeAirPlaySession", "activeIphoneCornerMask", "Lkotlin/Triple;", "sessionListener", "com/shilapi/xcertplay/orchestration/CarPlayController$sessionListener$1", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$sessionListener$1;", "attachUi", "isClosed", "activeAirPlaySessionToken", "hasActiveAirPlayAttachment", "start", "reconnectMfi", "reconnectIphone", "touchLock", "lastTouch", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "pendingMove", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$PendingMove;", "sendTouch", "contacts", "allContactsDown", "sameActiveTouchIds", "previous", "current", "showViewArea", "index", "sendKnob", "state", "Lcom/shilapi/xcertplay/airplay/AirPlayKnobState;", "momentary", "setDashboardMapOutputVisible", "visible", "configuredClusterSize", "dashboardMapRoute", "dashboardMapStreaming", "zoomDashboardMap", "zoomIn", "requestSiri", "answerCall", "endCall", "sendTelephony", "mediaButtonRouter", "getMediaButtonRouter", "setMediaButtonRouter", "seekHold", "Lcom/shilapi/xcertplay/orchestration/CarPlayMediaSeekHold;", "sendMediaButton", "sendMediaButtonToPhone", "close", "showDashboardContent", "url", "onComplete", "restoreDashboardContent", "session", "applyClusterUi", "shown", "awaitClosed", "onRouteFrame", "link", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "refreshInitialNowPlaying", "stillNeeded", "beforeSend", "onFinished", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$InitialAlbumRefreshResult;", "onArtworkTransfer", "transfer", "startMfi", "openLocalMfi", "directory", "Ljava/io/File;", "openRemoteMfi", "checkCh341Mfi", "host", "reportCh341Missing", "openLinuxMfi", "requestCh341Permission", "device", "onCh341Permission", "result", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult;", "pollCh341Permission", "openCh341", "mfiCandidateAddresses", "maxMfiCertificateBytes", "probeMfiCandidate", "Lcom/shilapi/xcertplay/orchestration/CarPlayController$MfiCandidateProbe;", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "address7Bit", "readMfiRegister", "register", "length", "preferCertificateBearingAddress", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticationClient;", "client", "probes", "waitForMfi", "startPhone", "startWireless", "expectedGeneration", "(Ljava/lang/Integer;)V", "restartWireless", "runWireless", "generation", "startWirelessTunnelControl", "stream", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "wirelessSessionListener", "watchdog", "onWirelessTunnelReady", "maybeCompleteWirelessHandoff", "keepBluetoothControlAlive", "armWirelessHandoffWatchdog", "handleWirelessHandoffTimeout", "btSuspendDelayMs", "prefs", "Landroid/content/SharedPreferences;", "closeBluetoothBootstrapTransport", "startIphone", "checkIphoneAvailability", "reportIphoneMissing", "requestIphonePermission", "doRequestIphonePermission", "allowAdbFallback", "usbAdbGrantKey", "attemptIphoneUsbAdbGrant", "onIphonePermission", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult;", "pollIphonePermission", "afterMissingUiAdbFailure", "beginReenumeration", "fallbackAfterRejection", "alreadyInCarPlayMode", "watchReenumeration", "waitMillis", "onIphoneAttached", "awaitDefaultGrantThenRequestIphonePermission", "scheduleAvailabilityPoll", "check", "openDataPaths", "openNcm", "Lcom/shilapi/xcertplay/transport/NcmUsbBridge;", "runStack", "usbSession", "Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "ncm", "scheduleWiredLinkProbe", "pairNewRecord", "Lcom/shilapi/xcertplay/transport/LockdownPairingClient;", "rejectedPairRecordError", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isBluetoothHandoffCommand", "type", "startWiredBluetoothHandoff", "deviceIdParam", "resolveWiredBluetoothTarget", "normalizeBluetoothMac", "raw", "startWirelessHotspot", "Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", "isStaleWirelessRun", "pauseWifiScans", "backend", "Lcom/shilapi/xcertplay/network/WirelessHotspotBackend;", "selectWirelessBluetoothDevice", "watchForUnrealBluetooth", "unrealBluetoothFailure", "Lcom/shilapi/xcertplay/network/WirelessStartupException;", "trigger", "connectBluetoothSocket", "socket", "address", "logBluetoothConnectionSnapshot", "point", "closeWirelessStack", "service", "(Lcom/shilapi/xcertplay/network/CarPlayVpnService;Ljava/lang/Integer;)V", "isBluetoothDeviceConnected", "connectedBluetoothDevices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "T", "Landroid/bluetooth/BluetoothProfile;", "profile", "profileClass", "Ljava/lang/Class;", "accessoryBluetoothMac", "flipWirelessAddressFamily", "hotspotCandidates", "info", "fallbackToSnapshot", "hostAddressText", "closeBestEffort", "name", "controlLoopTimeoutMillis", "attachWiredNetwork", "hostMac", "macString", "awaitVpnService", "bindVpn", "unbindVpn", "closeReceivers", "closeMfiSession", "requireUsbManager", "hasRequiredUsbService", "fail", "(Ljava/lang/Throwable;Ljava/lang/Integer;)V", "debugLog", "connectionDiagnostic", "diagnosticFailureClass", "elapsedMillis", "startedNanos", "describeThrowable", "onStatus", "status", "(Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;Ljava/lang/Integer;)V", "debugLogMessage", "Phase", "SessionCornerMask", "PendingMove", "InitialAlbumRefreshResult", "MfiCandidateProbe", "InstantBluetoothLink", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayController implements java.io.Closeable {
    private static final java.lang.String ADAPTER_ADDRESS_PLACEHOLDER = "02:00:00:00:00:00";
    public static final long CARPLAY_MODE_REENUMERATION_WAIT_MILLIS = 250;
    public static final java.lang.String CONNECTION_DIAGNOSTIC_PREFIX = "CONNECTION_DIAGNOSTIC";
    private static final long CONTROL_LOOP_TIMEOUT_MILLIS = 300000;
    private static final long DEVICE_AVAILABILITY_POLL_INTERVAL_MILLIS = 200;
    private static final long EXECUTOR_CLOSE_TIMEOUT_MILLIS = 2000;
    private static final java.lang.String HOTSPOT_FAMILY_PREFERENCE_KEY = "hotspot_address_family";
    private static final long HOTSPOT_START_TIMEOUT_MILLIS = 60000;
    private static final java.lang.String IAP2_IPHONE_UUID = "00000000-deca-fade-deca-deafdecacafe";
    private static final long IPHONE_NOT_LISTED_AFTER_MILLIS = 20000;
    private static final long LOCATION_CONTROL_LOOP_TIMEOUT_MILLIS = 86400000;
    private static final int MAXIMUM_REENUMERATION_ATTEMPTS = 2;
    private static final long PAIR_TIMEOUT_MILLIS = 300000;
    private static final long PERMISSION_POLL_INTERVAL_MILLIS = 50;
    private static final long PERMISSION_POLL_TIMEOUT_MILLIS = 120000;
    private static final int PROFILE_A2DP_SINK = 11;
    private static final int PROFILE_HEADSET_CLIENT = 16;
    public static final long REENUMERATION_WAIT_MILLIS = 10000;
    private static final long RFCOMM_CONNECT_TIMEOUT_MILLIS = 15000;
    private static final java.lang.String START_SESSION_PROGRESS = "iap2 tx=0x4301";
    private static final long SYSTEM_DEFAULT_GRANT_POLL_MILLIS = 25;
    public static final long SYSTEM_DEFAULT_GRANT_WAIT_MILLIS = 250;
    private static final int TELEPHONY_DROP = 3;
    private static final int TELEPHONY_HOOK_SWITCH = 1;
    private static final java.lang.String TRACE_LOG_TAG = "DiPlayTrace";
    private static final long VPN_CONNECT_TIMEOUT_MILLIS = 10000;
    private static final long WIFI_P2P_START_TIMEOUT_MILLIS = 20000;
    private static final long WIRELESS_HANDOFF_TIMEOUT_MILLIS = 45000;
    private static final java.lang.String WIRELESS_PREFS = "diplay_wireless";
    private volatile com.shilapi.xcertplay.airplay.AirPlaySession activeSession;
    private boolean adbUsbGrantUnavailable;
    private final com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig;
    private final java.lang.Object albumReplayLock;
    private final android.content.Context appContext;
    private volatile kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super byte[], kotlin.Unit> artworkListener;
    private java.io.Closeable attachCloseable;
    private final java.util.concurrent.atomic.AtomicInteger availabilityPollGeneration;
    private com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff bluetoothMediaHandoff;
    private volatile android.bluetooth.BluetoothSocket bluetoothSocket;
    private volatile com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothStream;
    private volatile com.shilapi.xcertplay.network.CarPlayBonjour bonjour;
    private volatile com.shilapi.xcertplay.transport.Ch341UsbHost ch341Host;
    private java.io.Closeable ch341PermissionCloseable;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> clearPairRecord;
    private volatile boolean closed;
    private final java.lang.Object clusterUiLock;
    private boolean clusterUiShown;
    private kotlin.Pair<com.shilapi.xcertplay.airplay.AirPlaySession, java.lang.Integer> clusterUiStream;
    private volatile kotlin.Pair<kotlin.Pair<com.shilapi.xcertplay.airplay.AirPlaySession, java.lang.Integer>, java.lang.Boolean> clusterUiVisibility;
    private final com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig config;
    private volatile com.shilapi.xcertplay.iap2.session.Iap2Session csm;
    private volatile com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask currentCornerMask;
    private final java.util.concurrent.atomic.AtomicInteger dashboardMapEpoch;
    private volatile boolean dashboardMapOutputVisible;
    private final int diagnosticAttempt;
    private final java.util.concurrent.atomic.AtomicInteger diagnosticRun;
    private final java.util.concurrent.ExecutorService executor;
    private volatile com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog;
    private final java.lang.String hostId;
    private volatile com.shilapi.xcertplay.network.WirelessHotspotManager hotspot;
    private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
    private com.shilapi.xcertplay.transport.Iap2ArtworkTransfer initialArtworkReplay;
    private volatile com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink instantBluetoothLink;

    /* JADX INFO: renamed from: iphoneHost$delegate, reason: from kotlin metadata */
    private final kotlin.Lazy iphoneHost;
    private java.lang.Long iphoneWaitStartedAt;
    private java.lang.String lastCh341Listing;
    private java.lang.String lastIphoneListing;
    private com.shilapi.xcertplay.orchestration.CarPlayStatus lastReportedStatus;
    private java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> lastTouch;
    private final java.lang.Object lifecycleLock;
    private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.transport.LockdownPairRecord> loadPairRecord;
    private final com.shilapi.xcertplay.transport.Iap2LocationProvider locationProvider;
    private final android.os.Handler mainHandler;
    private final int maxMfiCertificateBytes;
    private final com.shilapi.xcertplay.airplay.AirPlayMediaHandler media;
    private volatile kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> mediaButtonRouter;
    private final java.util.List<java.lang.Integer> mfiCandidateAddresses;
    private boolean mfiResetLogged;
    private volatile com.shilapi.xcertplay.orchestration.MfiSession mfiSession;
    private volatile com.shilapi.xcertplay.transport.Iap2UsbMuxHost mux;
    private volatile kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.CarPlayNowPlaying, kotlin.Unit> nowPlayingListener;
    private final com.shilapi.xcertplay.airplay.PairingStore pairings;
    private com.shilapi.xcertplay.orchestration.CarPlayController.PendingMove pendingMove;
    private final java.util.Set<java.lang.String> pendingUsbAdbGrants;
    private java.io.Closeable permissionCloseable;
    private final java.util.concurrent.atomic.AtomicBoolean permissionGrant;
    private int permissionPollGeneration;
    private volatile com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase;
    private volatile kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> playbackListener;
    private final com.shilapi.xcertplay.media.CarPlayPlaybackStatus playbackStatus;
    private int reenumerationAttempts;
    private volatile java.lang.String requestedDashboardUrl;
    private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.LockdownPairRecord, kotlin.Unit> savePairRecord;
    private final com.shilapi.xcertplay.orchestration.CarPlayMediaSeekHold seekHold;
    private final com.shilapi.xcertplay.orchestration.CarPlayController$serviceConnection$1 serviceConnection;
    private final com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1 sessionListener;
    private final java.util.concurrent.ScheduledThreadPoolExecutor startupTimer;
    private final java.lang.String systemBuid;
    private final java.util.concurrent.CountDownLatch teardownComplete;
    private final java.util.concurrent.ExecutorService touchExecutor;
    private final java.lang.Object touchLock;
    private final java.util.concurrent.ExecutorService tunnelExecutor;
    private volatile com.shilapi.xcertplay.airplay.AirPlaySessionListener uiListener;
    private volatile kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayStatus, kotlin.Unit> uiStatusReporter;
    private final java.util.Set<java.lang.String> usbAdbGrantAttempts;
    private volatile kotlin.jvm.functions.Function2<? super android.content.Context, ? super android.hardware.usb.UsbDevice, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result> usbAdbGranter;
    private final android.hardware.usb.UsbManager usbManager;
    private final com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider;
    private volatile com.shilapi.xcertplay.orchestration.VideoInCarGate videoGate;
    private volatile com.shilapi.xcertplay.orchestration.CarPlayVideoListener videoListener;
    private volatile boolean vpnBound;
    private java.util.concurrent.CountDownLatch vpnLatch;
    private volatile com.shilapi.xcertplay.network.CarPlayVpnService vpnService;
    private volatile com.shilapi.xcertplay.network.WifiScanPause wifiScanPause;
    private volatile com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredAirPlayServer;
    private final java.util.concurrent.atomic.AtomicBoolean wiredBluetoothHandoffRequested;
    private volatile java.lang.String wiredDeviceName;
    private volatile java.lang.String wiredPeerDeviceName;
    private volatile boolean wiredSessionActive;
    private volatile java.lang.Long wiredStartSentAtNanos;
    private volatile com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog;
    private final java.util.concurrent.atomic.AtomicBoolean wirelessActiveReported;
    private volatile com.shilapi.xcertplay.network.HotspotAddressRecovery wirelessAddressRecovery;
    private volatile com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint wirelessAirPlayEndpoint;
    private volatile java.net.InetAddress wirelessAlternateAddress;
    private volatile android.bluetooth.BluetoothDevice wirelessBluetoothTarget;
    private final com.shilapi.xcertplay.orchestration.WirelessConnectionProof<com.shilapi.xcertplay.airplay.AirPlaySession> wirelessConnectionProof;
    private volatile com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessDiagnostics;
    private final java.util.concurrent.atomic.AtomicBoolean wirelessFailureReported;
    private final java.util.concurrent.atomic.AtomicInteger wirelessGeneration;
    private final java.util.concurrent.atomic.AtomicBoolean wirelessHandoffFellBack;
    private final java.util.concurrent.atomic.AtomicBoolean wirelessHandoffRequested;
    private volatile java.net.InetAddress wirelessPublishedAddress;
    private final java.lang.Object wirelessResourceLock;
    private volatile com.shilapi.xcertplay.transport.Iap2IdentificationConfig wirelessRuntimeIdentification;
    private volatile com.shilapi.xcertplay.iap2.session.Iap2Session wirelessTunnelChannel;
    private final java.util.concurrent.atomic.AtomicBoolean wirelessTunnelReady;
    private static final java.util.concurrent.atomic.AtomicInteger diagnosticAttempts = new java.util.concurrent.atomic.AtomicInteger();
    private static final java.util.concurrent.atomic.AtomicBoolean processAdbUsbGrantUnavailable = new java.util.concurrent.atomic.AtomicBoolean(false);
    private static final kotlin.text.Regex BLUETOOTH_ADDRESS = new kotlin.text.Regex("^[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}$");

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController$InitialAlbumRefreshResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "SENT", "FAILED", "CLOSED", "INACTIVE_SESSION", "CANCELLED", "CHANNEL_UNAVAILABLE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum InitialAlbumRefreshResult {
        SENT,
        FAILED,
        CLOSED,
        INACTIVE_SESSION,
        CANCELLED,
        CHANNEL_UNAVAILABLE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController$Phase;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "IDLE", "MFI", "WIRELESS", "IPHONE", "REENUMERATION", "DATAPATHS", "CONTROL", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    enum Phase {
        IDLE,
        MFI,
        WIRELESS,
        IPHONE,
        REENUMERATION,
        DATAPATHS,
        CONTROL;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.orchestration.CarPlayController.Phase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.MfiTarget.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.MfiTarget.LOCAL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.MfiTarget.USB_CH341.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.MfiTarget.I2C.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.MfiTarget.REMOTE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.shilapi.xcertplay.transport.Iap2WirelessControlTerminal.values().length];
            try {
                iArr2[com.shilapi.xcertplay.transport.Iap2WirelessControlTerminal.CHANNEL_CLOSED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.shilapi.xcertplay.transport.Iap2WirelessControlTerminal.TIMED_OUT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[com.shilapi.xcertplay.orchestration.WiredConfigurationAction.values().length];
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WiredConfigurationAction.USE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WiredConfigurationAction.USE_WITHOUT_APPLE_ETHERNET.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WiredConfigurationAction.REQUEST_TRANSITION.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WiredConfigurationAction.REJECT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[com.shilapi.xcertplay.orchestration.CarPlayController.Phase.values().length];
            try {
                iArr4[com.shilapi.xcertplay.orchestration.CarPlayController.Phase.REENUMERATION.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr4[com.shilapi.xcertplay.orchestration.CarPlayController.Phase.IPHONE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.values().length];
            try {
                iArr5[com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.TIMED_OUT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                iArr5[com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.CHANNEL_CLOSED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[com.shilapi.xcertplay.network.CarHotspotTethering.Result.values().length];
            try {
                iArr6[com.shilapi.xcertplay.network.CarHotspotTethering.Result.TIMED_OUT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                iArr6[com.shilapi.xcertplay.network.CarHotspotTethering.Result.FAILED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.values().length];
            try {
                iArr7[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.WIFI_P2P.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
            try {
                iArr7[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.LOCAL_ONLY_HOTSPOT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused18) {
            }
            try {
                iArr7[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.EXISTING_WIFI.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused19) {
            }
            try {
                iArr7[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean refreshInitialNowPlaying$lambda$72() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v31, types: [com.shilapi.xcertplay.orchestration.CarPlayController$serviceConnection$1] */
    public CarPlayController(android.content.Context context, com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig carPlayRuntimeConfig, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayStatus, kotlin.Unit> function1, kotlin.jvm.functions.Function0<com.shilapi.xcertplay.transport.LockdownPairRecord> function0, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.LockdownPairRecord, kotlin.Unit> function2, kotlin.jvm.functions.Function0<kotlin.Unit> function3, com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayRuntimeConfig, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "airPlayConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySessionListener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayMediaHandler, "media");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "reportStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "loadPairRecord");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "savePairRecord");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "clearPairRecord");
        this.config = carPlayRuntimeConfig;
        this.airPlayConfig = airPlayConfig;
        this.identity = airPlayIdentity;
        this.pairings = pairingStore;
        this.media = airPlayMediaHandler;
        this.loadPairRecord = function0;
        this.savePairRecord = function2;
        this.clearPairRecord = function3;
        this.locationProvider = iap2LocationProvider;
        this.vehicleStatusProvider = vehicleStatusProvider;
        if (carPlayRuntimeConfig.getLocationReportingEnabled() && iap2LocationProvider == null) {
            throw new java.lang.IllegalArgumentException("A location provider is required when location reporting is enabled".toString());
        }
        com.shilapi.xcertplay.network.WifiScanPause.Companion companion = com.shilapi.xcertplay.network.WifiScanPause.INSTANCE;
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.fpRecoverIfNeeded(applicationContext);
        com.shilapi.xcertplay.hud.NavigationOutputs navigationOutputs = com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE;
        android.content.Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        navigationOutputs.start(applicationContext2);
        com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE.fpAssignDashStreamControl(new com.shilapi.xcertplay.orchestration.CarPlayController.AnonymousClass5(this));
        this.appContext = context.getApplicationContext();
        this.diagnosticAttempt = diagnosticAttempts.incrementAndGet();
        this.diagnosticRun = new java.util.concurrent.atomic.AtomicInteger();
        this.usbManager = (android.hardware.usb.UsbManager) context.getSystemService(android.hardware.usb.UsbManager.class);
        this.iphoneHost = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda14
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.CarPlayController.iphoneHost_delegate$lambda$6(this.f$0);
            }
        });
        java.util.concurrent.ExecutorService executorServiceNewSingleThreadExecutor = java.util.concurrent.Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = executorServiceNewSingleThreadExecutor;
        java.util.concurrent.ExecutorService executorServiceNewSingleThreadExecutor2 = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda15
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.touchExecutor$lambda$10(this.f$0, runnable);
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.touchExecutor = executorServiceNewSingleThreadExecutor2;
        java.util.concurrent.ExecutorService executorServiceNewSingleThreadExecutor3 = java.util.concurrent.Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor3, "newSingleThreadExecutor(...)");
        this.tunnelExecutor = executorServiceNewSingleThreadExecutor3;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.util.Locale locale = java.util.Locale.US;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "US");
        java.lang.String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.hostId = upperCase;
        java.lang.String string2 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        java.util.Locale locale2 = java.util.Locale.US;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "US");
        java.lang.String upperCase2 = string2.toUpperCase(locale2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        this.systemBuid = upperCase2;
        this.lifecycleLock = new java.lang.Object();
        this.uiListener = airPlaySessionListener;
        this.uiStatusReporter = function1;
        this.permissionGrant = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.availabilityPollGeneration = new java.util.concurrent.atomic.AtomicInteger(0);
        this.usbAdbGrantAttempts = new java.util.LinkedHashSet();
        this.pendingUsbAdbGrants = new java.util.LinkedHashSet();
        this.usbAdbGranter = new com.shilapi.xcertplay.orchestration.CarPlayController$usbAdbGranter$1(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE);
        this.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.IDLE;
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfigFpFetchDash = airPlayConfig.fpFetchDash();
        this.requestedDashboardUrl = airPlayDisplayConfigFpFetchDash != null ? airPlayDisplayConfigFpFetchDash.fpFetchInitialUri() : null;
        this.clusterUiLock = new java.lang.Object();
        this.clusterUiShown = true;
        this.dashboardMapEpoch = new java.util.concurrent.atomic.AtomicInteger();
        this.playbackStatus = new com.shilapi.xcertplay.media.CarPlayPlaybackStatus();
        this.albumReplayLock = new java.lang.Object();
        this.wirelessResourceLock = new java.lang.Object();
        this.wirelessFailureReported = new java.util.concurrent.atomic.AtomicBoolean(false);
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(1, new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda16
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.startupTimer$lambda$17(runnable);
            }
        });
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        this.startupTimer = scheduledThreadPoolExecutor;
        this.wiredBluetoothHandoffRequested = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.wirelessHandoffRequested = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.wirelessTunnelReady = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.wirelessActiveReported = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.wirelessHandoffFellBack = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.wirelessGeneration = new java.util.concurrent.atomic.AtomicInteger(0);
        this.wirelessConnectionProof = new com.shilapi.xcertplay.orchestration.WirelessConnectionProof<>();
        this.vpnLatch = new java.util.concurrent.CountDownLatch(1);
        this.teardownComplete = new java.util.concurrent.CountDownLatch(1);
        this.serviceConnection = new android.content.ServiceConnection() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$serviceConnection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(android.content.ComponentName name, android.os.IBinder binder) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(binder, "binder");
                this.this$0.vpnService = ((com.shilapi.xcertplay.network.CarPlayVpnService.LocalBinder) binder).getThis$0();
                this.this$0.vpnLatch.countDown();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(android.content.ComponentName name) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
                this.this$0.vpnService = null;
                com.shilapi.xcertplay.orchestration.CarPlayController.fail$default(this.this$0, new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("CarPlay VPN service disconnected", null, 2, null), null, 2, null);
            }
        };
        this.sessionListener = new com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1(this);
        this.touchLock = new java.lang.Object();
        this.seekHold = new com.shilapi.xcertplay.orchestration.CarPlayMediaSeekHold();
        this.mfiCandidateAddresses = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{16, 17});
        this.maxMfiCertificateBytes = 1280;
    }

    public /* synthetic */ CarPlayController(android.content.Context context, com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig carPlayRuntimeConfig, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function0 function3, com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, carPlayRuntimeConfig, airPlayConfig, airPlayIdentity, pairingStore, airPlaySessionListener, airPlayMediaHandler, function1, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController.1
            public final java.lang.Void invoke() {
                return null;
            }
        } : function0, (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda55
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.CarPlayController._init_$lambda$0((com.shilapi.xcertplay.transport.LockdownPairRecord) obj);
            }
        } : function2, (i & 1024) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda56
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function3, (i & 2048) != 0 ? null : iap2LocationProvider, (i & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? null : vehicleStatusProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lockdownPairRecord, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.CarPlayController$5, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {
        AnonymousClass5(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "applyClusterUi", "applyClusterUi(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke(((java.lang.Boolean) obj).booleanValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).applyClusterUi(z);
        }
    }

    public final com.shilapi.xcertplay.orchestration.CarPlayTransport fpFetchLink() {
        return this.config.getTransport();
    }

    private final android.bluetooth.BluetoothAdapter fpActiveBtShim() {
        java.lang.Object obj;
        java.lang.Object obj2;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
            android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) this.appContext.getSystemService(android.bluetooth.BluetoothManager.class);
            obj = kotlin.Result.constructor-impl(bluetoothManager != null ? bluetoothManager.getAdapter() : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.bluetooth.BluetoothAdapter bluetoothAdapter = (android.bluetooth.BluetoothAdapter) obj;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2 = this;
            obj2 = kotlin.Result.constructor-impl(android.bluetooth.BluetoothAdapter.getDefaultAdapter());
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        return (android.bluetooth.BluetoothAdapter) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
    }

    static /* synthetic */ boolean awaitBluetoothEnabled$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, android.bluetooth.BluetoothAdapter bluetoothAdapter, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 3000;
        }
        return carPlayController.fpAwaitBtEnabled(bluetoothAdapter, j);
    }

    private final boolean fpAwaitBtEnabled(android.bluetooth.BluetoothAdapter bluetoothAdapter, long j) {
        java.lang.Object obj;
        if (bluetoothAdapter.isEnabled()) {
            return true;
        }
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() + j;
        while (android.os.SystemClock.elapsedRealtime() < jElapsedRealtime) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
                obj = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(bluetoothAdapter.getState()));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            java.lang.Integer num = (java.lang.Integer) obj;
            if ((num == null || num.intValue() != 12) && !bluetoothAdapter.isEnabled()) {
                if (num == null || num.intValue() != 11) {
                    break;
                }
                android.os.SystemClock.sleep(100L);
            } else {
                return true;
            }
        }
        return bluetoothAdapter.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.shilapi.xcertplay.transport.IphoneUsbHost fpFetchHandsetPeer() {
        return (com.shilapi.xcertplay.transport.IphoneUsbHost) this.iphoneHost.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.transport.IphoneUsbHost iphoneHost_delegate$lambda$6(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) throws java.io.IOException {
        com.shilapi.xcertplay.transport.IphoneUsbMatcher iphoneUsbMatcherFpOpAppleVendor;
        android.content.Context context = carPlayController.appContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
        android.hardware.usb.UsbManager usbManagerFpRequireBusMgr = carPlayController.fpRequireBusMgr();
        if (!carPlayController.config.fpFetchHandsetDevices().isEmpty()) {
            iphoneUsbMatcherFpOpAppleVendor = new com.shilapi.xcertplay.transport.IphoneUsbMatcher(carPlayController.config.fpFetchHandsetDevices());
        } else {
            iphoneUsbMatcherFpOpAppleVendor = com.shilapi.xcertplay.transport.IphoneUsbMatcher.INSTANCE.fpOpAppleVendor();
        }
        return new com.shilapi.xcertplay.transport.IphoneUsbHost(context, usbManagerFpRequireBusMgr, iphoneUsbMatcherFpOpAppleVendor, null, new com.shilapi.xcertplay.orchestration.CarPlayController$iphoneHost$2$1(carPlayController), 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread touchExecutor$lambda$10(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.touchExecutor$lambda$10$lambda$8(this.f$0, runnable);
            }
        }, "carplay-touch");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void touchExecutor$lambda$10$lambda$8(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.Runnable runnable) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            android.os.Process.setThreadPriority(-8);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        runnable.run();
    }

    public final kotlin.jvm.functions.Function2<android.content.Context, android.hardware.usb.UsbDevice, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result> getUsbAdbGranter$shared() {
        return this.usbAdbGranter;
    }

    public final void setUsbAdbGranter$shared(kotlin.jvm.functions.Function2<? super android.content.Context, ? super android.hardware.usb.UsbDevice, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.usbAdbGranter = function2;
    }

    public final com.shilapi.xcertplay.transport.LocationReportingSnapshot fpGeoReportingSnapshot() {
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.locationProvider;
        if (iap2LocationProvider != null) {
            return iap2LocationProvider.reportingSnapshot();
        }
        return null;
    }

    public final com.shilapi.xcertplay.media.CarPlayNowPlaying fpOpNowPlayingSnapshot() {
        com.shilapi.xcertplay.media.CarPlayNowPlaying nowPlaying;
        synchronized (this.playbackStatus) {
            nowPlaying = this.playbackStatus.getNowPlaying();
        }
        return nowPlaying;
    }

    public final boolean fpVerifyNowPlayingStaleElapsed() {
        boolean z;
        synchronized (this.playbackStatus) {
            z = !this.playbackStatus.fpFetchHoldsFreshElapsedForActiveMetadata();
        }
        return z;
    }

    public final long fpNowPlayingElapsedTally() {
        long elapsedUpdateCount;
        synchronized (this.playbackStatus) {
            elapsedUpdateCount = this.playbackStatus.getElapsedUpdateCount();
        }
        return elapsedUpdateCount;
    }

    public final com.shilapi.xcertplay.transport.Iap2ArtworkTransfer fpOpMatchingArtworkSnapshot(java.lang.Integer num) {
        com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer;
        synchronized (this.albumReplayLock) {
            iap2ArtworkTransfer = this.initialArtworkReplay;
            if (iap2ArtworkTransfer == null || num == null || iap2ArtworkTransfer.getId() != num.intValue()) {
                iap2ArtworkTransfer = null;
            }
        }
        return iap2ArtworkTransfer;
    }

    public final void fpAssignPlaybackSink(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        this.playbackListener = function1;
    }

    public final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> fpFetchPlaybackSink() {
        return this.playbackListener;
    }

    public final void fpAssignNowPlayingSink(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.CarPlayNowPlaying, kotlin.Unit> function1) {
        this.nowPlayingListener = function1;
    }

    public final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.media.CarPlayNowPlaying, kotlin.Unit> fpFetchNowPlayingSink() {
        return this.nowPlayingListener;
    }

    public final void fpAssignArtworkSink(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super byte[], kotlin.Unit> function2) {
        this.artworkListener = function2;
    }

    public final kotlin.jvm.functions.Function2<java.lang.Integer, byte[], kotlin.Unit> fpFetchArtworkSink() {
        return this.artworkListener;
    }

    public final void fpAssignVisualSink(com.shilapi.xcertplay.orchestration.CarPlayVideoListener carPlayVideoListener) {
        this.videoListener = carPlayVideoListener;
    }

    /* JADX INFO: renamed from: fpFetchVisualSink, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.CarPlayVideoListener getVideoListener() {
        return this.videoListener;
    }

    public final boolean fpTransmitVisualPacket(long j, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "message");
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this.activeSession;
        if (airPlaySession != null) {
            return airPlaySession.fpTransmitPeerControlPacket(j, map);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread startupTimer$lambda$17(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-first-tcp-timeout");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController$SessionCornerMask;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "png", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;[BI)V", "getSession", "()Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "getPng", "()[B", "getWidth", "()I", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class SessionCornerMask {
        private final byte[] png;
        private final com.shilapi.xcertplay.airplay.AirPlaySession session;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask copy$default(com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask sessionCornerMask, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, byte[] bArr, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                airPlaySession = sessionCornerMask.session;
            }
            if ((i2 & 2) != 0) {
                bArr = sessionCornerMask.png;
            }
            if ((i2 & 4) != 0) {
                i = sessionCornerMask.width;
            }
            return sessionCornerMask.copy(airPlaySession, bArr, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlaySession getSession() {
            return this.session;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getPng() {
            return this.png;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask copy(com.shilapi.xcertplay.airplay.AirPlaySession session, byte[] png, int width) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(png, "png");
            return new com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask(session, png, width);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask)) {
                return false;
            }
            com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask sessionCornerMask = (com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.session, sessionCornerMask.session) && kotlin.jvm.internal.Intrinsics.areEqual(this.png, sessionCornerMask.png) && this.width == sessionCornerMask.width;
        }

        public int hashCode() {
            return (((this.session.hashCode() * 31) + java.util.Arrays.hashCode(this.png)) * 31) + java.lang.Integer.hashCode(this.width);
        }

        public java.lang.String toString() {
            return "SessionCornerMask(session=" + this.session + ", png=" + java.util.Arrays.toString(this.png) + ", width=" + this.width + ")";
        }

        public SessionCornerMask(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, byte[] bArr, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "png");
            this.session = airPlaySession;
            this.png = bArr;
            this.width = i;
        }

        public final byte[] fpFetchPng() {
            return this.png;
        }

        public final com.shilapi.xcertplay.airplay.AirPlaySession getSession() {
            return this.session;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    public final com.shilapi.xcertplay.airplay.AirPlaySession fpLiveAirStreamSess() {
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this.activeSession;
        if (airPlaySession == null || this.closed || airPlaySession.isClosed$shared()) {
            return null;
        }
        return airPlaySession;
    }

    public final kotlin.Triple<com.shilapi.xcertplay.airplay.AirPlaySession, byte[], java.lang.Integer> fpLiveHandsetCornerMask() {
        com.shilapi.xcertplay.orchestration.CarPlayController.SessionCornerMask sessionCornerMask = this.currentCornerMask;
        if (sessionCornerMask == null || this.closed || this.activeSession != sessionCornerMask.getSession() || sessionCornerMask.getSession().isClosed$shared()) {
            return null;
        }
        com.shilapi.xcertplay.airplay.AirPlaySession session = sessionCornerMask.getSession();
        byte[] bArrFpFetchPng = sessionCornerMask.fpFetchPng();
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrFpFetchPng, bArrFpFetchPng.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new kotlin.Triple<>(session, bArrCopyOf, java.lang.Integer.valueOf(sessionCornerMask.getWidth()));
    }

    public final void fpMountUi(final com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayStatus, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySessionListener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "reportStatus");
        this.uiListener = airPlaySessionListener;
        this.uiStatusReporter = function1;
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.attachUi$lambda$20(this.f$0, airPlaySessionListener, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachUi$lambda$20(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, kotlin.jvm.functions.Function1 function1) {
        com.shilapi.xcertplay.orchestration.CarPlayStatus carPlayStatus;
        if (carPlayController.uiListener != airPlaySessionListener || (carPlayStatus = carPlayController.lastReportedStatus) == null) {
            return;
        }
        function1.invoke(carPlayStatus);
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final java.lang.Object activeAirPlaySessionToken() {
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        java.lang.Object objMainScreenSessionToken$shared;
        if (this.closed || (airPlaySession = this.activeSession) == null || (objMainScreenSessionToken$shared = airPlaySession.mainScreenSessionToken$shared()) == null || this.closed || this.activeSession != airPlaySession || airPlaySession.mainScreenSessionToken$shared() != objMainScreenSessionToken$shared) {
            return null;
        }
        return objMainScreenSessionToken$shared;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e  */
    public final boolean fpHoldsLiveAirStreamAttachment() {
        boolean z;
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer;
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                z = false;
            } else {
                com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService = this.vpnService;
                z = true;
                if ((carPlayVpnService == null || !carPlayVpnService.isAttached()) && ((wiredLwipAirPlayServer = this.wiredAirPlayServer) == null || !wiredLwipAirPlayServer.isAttached())) {
                    z = false;
                }
            }
        }
        return z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void start() throws kotlin.NoWhenBranchMatchedException {
        synchronized (this) {
            if (this.closed) {
                return;
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            connectionDiagnostic("start transport=" + this.config.getTransport());
            if (fpHoldsRequiredBusSvc()) {
                final com.shilapi.xcertplay.orchestration.CarPlayVideoListener carPlayVideoListener = this.videoListener;
                if (carPlayVideoListener != null) {
                    com.shilapi.xcertplay.orchestration.VideoInCarGate videoInCarGate = new com.shilapi.xcertplay.orchestration.VideoInCarGate(new com.shilapi.xcertplay.orchestration.CarPlayController$start$2$1(carPlayVideoListener), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda108
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.start$lambda$27$lambda$24(this.f$0, carPlayVideoListener, ((java.lang.Boolean) obj).booleanValue());
                        }
                    }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda109
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.start$lambda$27$lambda$25(this.f$0, (java.lang.Boolean) obj);
                        }
                    });
                    videoInCarGate.start();
                    this.videoGate = videoInCarGate;
                }
                if (this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED) {
                    this.permissionCloseable = fpFetchHandsetPeer().fpEnrollGrantReceiver(new com.shilapi.xcertplay.orchestration.CarPlayController.C00033(this));
                    this.attachCloseable = fpFetchHandsetPeer().fpEnrollMountReceiver(new com.shilapi.xcertplay.orchestration.CarPlayController.AnonymousClass4(this));
                }
                fpLaunchMfi();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$27$lambda$24(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.orchestration.CarPlayVideoListener carPlayVideoListener, boolean z) {
        com.shilapi.xcertplay.airplay.VideoPlaybackDelivery videoPlaybackAllowed$shared;
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = carPlayController.activeSession;
        if (airPlaySession == null || (videoPlaybackAllowed$shared = airPlaySession.setVideoPlaybackAllowed$shared(z)) == null) {
            videoPlaybackAllowed$shared = com.shilapi.xcertplay.airplay.VideoPlaybackDelivery.QUEUED;
        }
        carPlayController.debugLog("video in car allowed=" + z + " delivery=" + videoPlaybackAllowed$shared);
        carPlayVideoListener.onVideoAllowedChanged(z);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit start$lambda$27$lambda$25(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.Boolean bool) throws kotlin.NoWhenBranchMatchedException {
        java.lang.String str;
        if (kotlin.jvm.internal.Intrinsics.areEqual(bool, true)) {
            str = "P";
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
            str = "not-P";
        } else {
            if (bool != null) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            str = "unknown";
        }
        carPlayController.debugLog("video in car gear=".concat(str));
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.CarPlayController$start$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00033 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult, kotlin.Unit> {
        C00033(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "onIphonePermission", "onIphonePermission(Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws kotlin.NoWhenBranchMatchedException {
            invoke((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult) obj);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult permissionResult) throws kotlin.NoWhenBranchMatchedException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permissionResult, "p0");
            ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).onIphonePermission(permissionResult);
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.CarPlayController$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.hardware.usb.UsbDevice, kotlin.Unit> {
        AnonymousClass4(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "onIphoneAttached", "onIphoneAttached(Landroid/hardware/usb/UsbDevice;)V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((android.hardware.usb.UsbDevice) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(android.hardware.usb.UsbDevice usbDevice) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "p0");
            ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).onIphoneAttached(usbDevice);
        }
    }

    public final void fpOpReconnectMfi() {
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                return;
            }
            fpShutMfiSess();
            fpLaunchMfi();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void fpReconnectHandset() {
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                return;
            }
            if (this.mfiSession == null) {
                fpLaunchMfi();
            } else if (this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS) {
                fpRestartRadio();
            } else {
                fpLaunchHandset();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController$PendingMove;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "contacts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;Ljava/util/List;)V", "getSession", "()Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "getContacts", "()Ljava/util/List;", "setContacts", "(Ljava/util/List;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class PendingMove {
        private java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> contacts;
        private final com.shilapi.xcertplay.airplay.AirPlaySession session;

        public PendingMove(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "contacts");
            this.session = airPlaySession;
            this.contacts = list;
        }

        public final void fpAssignContacts(java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.contacts = list;
        }

        public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> fpFetchContacts() {
            return this.contacts;
        }

        public final com.shilapi.xcertplay.airplay.AirPlaySession getSession() {
            return this.session;
        }
    }

    public final boolean fpTransmitTap(final java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list) {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "contacts");
        if (this.closed || (airPlaySession = this.activeSession) == null) {
            return false;
        }
        try {
            synchronized (this.touchLock) {
                boolean z = !list.isEmpty() && fpEveryContactsDown(list) && fpSameLiveTapIds(this.lastTouch, list);
                this.lastTouch = list;
                com.shilapi.xcertplay.orchestration.CarPlayController.PendingMove pendingMove = this.pendingMove;
                if (z && pendingMove != null && pendingMove.getSession() == airPlaySession) {
                    pendingMove.fpAssignContacts(list);
                    return true;
                }
                if (!z) {
                    this.pendingMove = null;
                    this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda24
                        @Override // java.lang.Runnable
                        public final void run() {
                            airPlaySession.fpTransmitTap(list);
                        }
                    });
                } else {
                    final com.shilapi.xcertplay.orchestration.CarPlayController.PendingMove pendingMove2 = new com.shilapi.xcertplay.orchestration.CarPlayController.PendingMove(airPlaySession, list);
                    this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda25
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.orchestration.CarPlayController.sendTouch$lambda$33$lambda$32(this.f$0, airPlaySession, pendingMove2);
                        }
                    });
                    this.pendingMove = pendingMove2;
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                return true;
            }
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendTouch$lambda$33$lambda$32(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.orchestration.CarPlayController.PendingMove pendingMove) {
        java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> listFpFetchContacts;
        synchronized (carPlayController.touchLock) {
            if (carPlayController.pendingMove == pendingMove) {
                carPlayController.pendingMove = null;
            }
            listFpFetchContacts = pendingMove.fpFetchContacts();
        }
        airPlaySession.fpTransmitTap(listFpFetchContacts);
    }

    private final boolean fpEveryContactsDown(java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!list.get(i).fpFetchDown()) {
                return false;
            }
        }
        return true;
    }

    private final boolean fpSameLiveTapIds(java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list, java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list2) {
        if (list == null) {
            return false;
        }
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            int id = list2.get(i).getId();
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact = list.get(i2);
                if (airPlayContact.fpFetchDown() && airPlayContact.getId() == id) {
                }
            }
            return false;
        }
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact2 = list.get(i3);
            if (airPlayContact2.fpFetchDown()) {
                int size4 = list2.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    if (list2.get(i4).getId() != airPlayContact2.getId()) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean fpPresentWidgetArea(final int i) {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        final java.lang.Object objMainScreenSessionToken$shared;
        if (this.closed || (airPlaySession = this.activeSession) == null || (objMainScreenSessionToken$shared = airPlaySession.mainScreenSessionToken$shared()) == null) {
            return false;
        }
        try {
            this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda45
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.showViewArea$lambda$34(this.f$0, airPlaySession, objMainScreenSessionToken$shared, i);
                }
            });
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showViewArea$lambda$34(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.Object obj, int i) {
        if (!carPlayController.closed && carPlayController.activeSession == airPlaySession && airPlaySession.mainScreenSessionToken$shared() == obj) {
            carPlayController.debugLog("View area " + i + " sent=" + airPlaySession.fpPresentWidgetArea(i));
        }
    }

    public static /* synthetic */ boolean sendKnob$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlayKnobState airPlayKnobState, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return carPlayController.sendKnob(airPlayKnobState, z);
    }

    public final boolean sendKnob(final com.shilapi.xcertplay.airplay.AirPlayKnobState state, final boolean momentary) {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        final java.lang.Object objMainScreenSessionToken$shared;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        if (!this.closed && (airPlaySession = this.activeSession) != null && (objMainScreenSessionToken$shared = airPlaySession.mainScreenSessionToken$shared()) != null && !this.closed && this.activeSession == airPlaySession) {
            try {
                this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda57
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.orchestration.CarPlayController.sendKnob$lambda$35(this.f$0, airPlaySession, objMainScreenSessionToken$shared, state, momentary);
                    }
                });
                return true;
            } catch (java.lang.Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendKnob$lambda$35(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.Object obj, com.shilapi.xcertplay.airplay.AirPlayKnobState airPlayKnobState, boolean z) {
        if (!carPlayController.closed && carPlayController.activeSession == airPlaySession && airPlaySession.mainScreenSessionToken$shared() == obj) {
            airPlaySession.sendKnob(airPlayKnobState, z);
        }
    }

    public final void fpAssignDashboardAtlasOutVisible(boolean z) {
        boolean z2 = z && !this.closed;
        if (this.dashboardMapOutputVisible == z2) {
            return;
        }
        this.dashboardMapOutputVisible = z2;
        this.dashboardMapEpoch.incrementAndGet();
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpConfiguredDashDim() {
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfigFpFetchDash = this.airPlayConfig.fpFetchDash();
        if (airPlayDisplayConfigFpFetchDash != null) {
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(airPlayDisplayConfigFpFetchDash.fpFetchSpanPixels()), java.lang.Integer.valueOf(airPlayDisplayConfigFpFetchDash.fpFetchTallPixels()));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    public final java.lang.Object dashboardMapRoute() {
        kotlin.Triple<java.lang.Integer, java.lang.String, java.lang.Object> tripleClusterContentRoute$shared;
        boolean zBooleanValue;
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this.activeSession;
        if (airPlaySession == null || (tripleClusterContentRoute$shared = airPlaySession.clusterContentRoute$shared()) == null) {
            return null;
        }
        int iIntValue = ((java.lang.Number) tripleClusterContentRoute$shared.getFirst()).intValue();
        kotlin.Pair pair = kotlin.TuplesKt.to(airPlaySession, java.lang.Integer.valueOf(iIntValue));
        kotlin.Pair<kotlin.Pair<com.shilapi.xcertplay.airplay.AirPlaySession, java.lang.Integer>, java.lang.Boolean> pair2 = this.clusterUiVisibility;
        if (pair2 == null) {
            zBooleanValue = true;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(pair2.getFirst(), pair)) {
                pair2 = null;
            }
            if (pair2 != null) {
                zBooleanValue = ((java.lang.Boolean) pair2.getSecond()).booleanValue();
            } else {
                zBooleanValue = true;
            }
        }
        if (com.shilapi.xcertplay.orchestration.DashboardMapEligibility.INSTANCE.permits((java.lang.String) tripleClusterContentRoute$shared.getSecond(), this.dashboardMapOutputVisible, iIntValue, zBooleanValue, this.closed)) {
            return new kotlin.Triple(airPlaySession, java.lang.Integer.valueOf(iIntValue), kotlin.TuplesKt.to(java.lang.Integer.valueOf(this.dashboardMapEpoch.get()), tripleClusterContentRoute$shared.getThird()));
        }
        return null;
    }

    public final boolean fpDashboardAtlasStreaming() {
        return dashboardMapRoute() != null;
    }

    public final boolean zoomDashboardMap(final boolean zoomIn) {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        final java.lang.Object objDashboardMapRoute = dashboardMapRoute();
        if (objDashboardMapRoute == null || (airPlaySession = this.activeSession) == null) {
            return false;
        }
        try {
            this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.zoomDashboardMap$lambda$38(this.f$0, airPlaySession, objDashboardMapRoute, zoomIn);
                }
            });
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zoomDashboardMap$lambda$38(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.Object obj, boolean z) {
        if (carPlayController.activeSession == airPlaySession && kotlin.jvm.internal.Intrinsics.areEqual(carPlayController.dashboardMapRoute(), obj)) {
            airPlaySession.changeMapZoomLevel(z);
        }
    }

    public final boolean requestSiri() {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        if (this.closed || (airPlaySession = this.activeSession) == null) {
            return false;
        }
        try {
            this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda43
                @Override // java.lang.Runnable
                public final void run() {
                    airPlaySession.fpCallSiri();
                }
            });
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public final boolean answerCall() {
        return fpTransmitTelephony(1);
    }

    public final boolean endCall() {
        return fpTransmitTelephony(3);
    }

    private final boolean fpTransmitTelephony(final int i) {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        if (this.closed || (airPlaySession = this.activeSession) == null) {
            return false;
        }
        try {
            this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda39
                @Override // java.lang.Runnable
                public final void run() {
                    airPlaySession.fpTransmitTelephony(i);
                }
            });
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public final void fpAssignMediaCtrlRouter(kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function1) {
        this.mediaButtonRouter = function1;
    }

    public final kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> fpFetchMediaCtrlRouter() {
        return this.mediaButtonRouter;
    }

    public final boolean sendMediaButton(int index) {
        kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function1 = this.mediaButtonRouter;
        return function1 != null ? ((java.lang.Boolean) function1.invoke(java.lang.Integer.valueOf(index))).booleanValue() : sendMediaButtonToPhone(index);
    }

    public final boolean sendMediaButtonToPhone(final int index) {
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        if (this.closed || (airPlaySession = this.activeSession) == null) {
            return false;
        }
        try {
            this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda74
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.sendMediaButtonToPhone$lambda$48(this.f$0, airPlaySession, index);
                }
            });
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0097, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00ae, please report this as an issue */
    public static final void sendMediaButtonToPhone$lambda$48(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i) {
        final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2;
        final int i2;
        java.lang.Throwable th;
        java.lang.Object obj;
        java.lang.Throwable th2;
        kotlin.Unit unit;
        java.lang.Object obj2;
        if (carPlayController.closed || carPlayController.activeSession != airPlaySession) {
            carPlayController.seekHold.reset();
            carPlayController.connectionDiagnostic("media control cancelled index=" + i + " reason=session-changed");
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            try {
                if (i == 0) {
                    carPlayController2 = carPlayController;
                    i2 = i;
                    if (carPlayController2.seekHold.release(new com.shilapi.xcertplay.orchestration.CarPlayController$sendMediaButtonToPhone$1$1$2(airPlaySession))) {
                        carPlayController2.connectionDiagnostic("media seek released reason=explicit");
                    }
                    unit = kotlin.Unit.INSTANCE;
                } else if (i == 7 || i == 8) {
                    final long jOnPress = carPlayController.seekHold.onPress(i, new com.shilapi.xcertplay.orchestration.CarPlayController$sendMediaButtonToPhone$1$1$token$1(airPlaySession));
                    try {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        carPlayController2 = carPlayController;
                        i2 = i;
                        try {
                            obj2 = kotlin.Result.constructor-impl(carPlayController.startupTimer.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda63
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.shilapi.xcertplay.orchestration.CarPlayController.sendMediaButtonToPhone$lambda$48$lambda$45$lambda$44$lambda$43(this.f$0, airPlaySession, jOnPress, i2);
                                }
                            }, com.shilapi.xcertplay.orchestration.CarPlayMediaSeekHold.LEASE_MILLIS, java.util.concurrent.TimeUnit.MILLISECONDS));
                        } catch (java.lang.Throwable th3) {
                            th = th3;
                            java.lang.Throwable th4 = th;
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                        }
                    } catch (java.lang.Throwable th5) {
                        th = th5;
                        carPlayController2 = carPlayController;
                        i2 = i;
                    }
                    unit = kotlin.Result.box-impl(obj2);
                } else {
                    try {
                        carPlayController.seekHold.reset();
                        airPlaySession.fpTransmitMedia(i);
                        unit = kotlin.Unit.INSTANCE;
                        carPlayController2 = carPlayController;
                        i2 = i;
                    } catch (java.lang.Throwable th6) {
                        th = th6;
                        carPlayController2 = carPlayController;
                        i2 = i;
                        kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                        obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                }
                obj = kotlin.Result.constructor-impl(unit);
            } catch (java.lang.Throwable th7) {
                th = th7;
                th = th;
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                if (kotlin.Result.isSuccess-impl(obj)) {
                    carPlayController2.connectionDiagnostic("media control written index=" + i2);
                }
                th2 = kotlin.Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    carPlayController2.connectionDiagnostic("media control write-failed index=" + i2 + " error=" + th2.getClass().getSimpleName());
                }
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
            carPlayController2 = carPlayController;
            i2 = i;
        }
        if (kotlin.Result.isSuccess-impl(obj)) {
            carPlayController2.connectionDiagnostic("media control written index=" + i2);
        }
        th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            carPlayController2.connectionDiagnostic("media control write-failed index=" + i2 + " error=" + th2.getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMediaButtonToPhone$lambda$48$lambda$45$lambda$44$lambda$43(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, final long j, final int i) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            carPlayController.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.sendMediaButtonToPhone$lambda$48$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41(this.f$0, airPlaySession, j, i);
                }
            });
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMediaButtonToPhone$lambda$48$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, long j, int i) {
        if (!carPlayController.closed && carPlayController.activeSession == airPlaySession && carPlayController.seekHold.expire(j, new com.shilapi.xcertplay.orchestration.CarPlayController$sendMediaButtonToPhone$1$1$1$1$1$1$1(airPlaySession))) {
            carPlayController.connectionDiagnostic("media seek released index=" + i + " reason=lease-expired");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.wirelessResourceLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.wirelessGeneration.incrementAndGet();
            this.dashboardMapOutputVisible = false;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            this.seekHold.reset();
            com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog = this.firstTcpWatchdog;
            if (firstTcpWatchdog != null) {
                firstTcpWatchdog.terminate();
            }
            com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog = this.wiredStartWatchdog;
            if (wiredStartWatchdog != null) {
                wiredStartWatchdog.terminate();
            }
            com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE;
            android.content.Context context = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
            bluetoothRadioPause.resume(context, this, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda27
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$50(this.f$0, (java.lang.String) obj);
                }
            });
            this.startupTimer.shutdownNow();
            com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager = this.hotspot;
            com.shilapi.xcertplay.network.ManualHotspotManager manualHotspotManager = wirelessHotspotManager instanceof com.shilapi.xcertplay.network.ManualHotspotManager ? (com.shilapi.xcertplay.network.ManualHotspotManager) wirelessHotspotManager : null;
            if (manualHotspotManager != null) {
                manualHotspotManager.close();
            }
            final long jNanoTime = java.lang.System.nanoTime();
            connectionDiagnostic("teardown begin transport=" + this.config.getTransport());
            com.shilapi.xcertplay.orchestration.VideoInCarGate videoInCarGate = this.videoGate;
            if (videoInCarGate != null) {
                videoInCarGate.close();
            }
            com.shilapi.xcertplay.hud.NavigationOutputs.endNow$default(com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE, false, 1, null);
            com.shilapi.xcertplay.glance.CarPlayGlance.INSTANCE.fpAssignConnected(false);
            com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE.fpPurgeDashStreamControl(new com.shilapi.xcertplay.orchestration.CarPlayController.AnonymousClass3(this));
            fpShutReceivers();
            this.availabilityPollGeneration.incrementAndGet();
            this.permissionPollGeneration++;
            this.touchExecutor.shutdownNow();
            this.tunnelExecutor.shutdownNow();
            final com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService = this.vpnService;
            final com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer = this.wiredAirPlayServer;
            this.wiredAirPlayServer = null;
            fpUnwireVpn();
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60(this.f$0, jNanoTime, carPlayVpnService, wiredLwipAirPlayServer);
                }
            }, "xcertplay-controller-teardown");
            thread.setDaemon(true);
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$50(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.debugLog(str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.CarPlayController$close$3, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {
        AnonymousClass3(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "applyClusterUi", "applyClusterUi(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke(((java.lang.Boolean) obj).booleanValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).applyClusterUi(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$60(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, long j, final com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService, final com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer) {
        boolean zAwaitTermination = false;
        try {
            if (carPlayController.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS) {
                carPlayController.fpShutBestEffort("wireless stack", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda47
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$51(this.f$0, carPlayVpnService);
                    }
                });
                carPlayController.fpShutBestEffort("Wi-Fi scan pause", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda48
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$52(this.f$0);
                    }
                });
                carPlayController.wifiScanPause = null;
                carPlayController.fpShutBestEffort("USBMUX", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda49
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$53(this.f$0);
                    }
                });
                carPlayController.mux = null;
            } else {
                synchronized (carPlayController.wirelessResourceLock) {
                    com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff = carPlayController.bluetoothMediaHandoff;
                    if (carPlayBluetoothMediaHandoff != null) {
                        carPlayBluetoothMediaHandoff.close();
                    }
                    carPlayController.bluetoothMediaHandoff = null;
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                carPlayController.fpShutBestEffort("lwIP/NCM", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda50
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$55(wiredLwipAirPlayServer);
                    }
                });
                carPlayController.fpShutBestEffort("CSM", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda51
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$56(this.f$0);
                    }
                });
                carPlayController.csm = null;
                carPlayController.fpShutBestEffort("USBMUX", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda52
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$57(this.f$0);
                    }
                });
                carPlayController.mux = null;
            }
            carPlayController.fpShutBestEffort("MFi", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda53
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$58(this.f$0);
                }
            });
            carPlayController.mfiSession = null;
            carPlayController.wirelessRuntimeIdentification = null;
            carPlayController.wirelessAirPlayEndpoint = null;
            carPlayController.fpShutBestEffort("location provider", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda54
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.close$lambda$60$lambda$59(this.f$0);
                }
            });
            carPlayController.executor.shutdownNow();
            try {
                zAwaitTermination = carPlayController.executor.awaitTermination(2000L, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.InterruptedException unused) {
                java.lang.Thread.currentThread().interrupt();
            }
            carPlayController.connectionDiagnostic("teardown end elapsedMs=" + carPlayController.fpElapsedMs(j) + " executorTerminated=" + zAwaitTermination);
            carPlayController.teardownComplete.countDown();
        } catch (java.lang.Throwable th) {
            carPlayController.executor.shutdownNow();
            try {
                zAwaitTermination = carPlayController.executor.awaitTermination(2000L, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.InterruptedException unused2) {
                java.lang.Thread.currentThread().interrupt();
            }
            carPlayController.connectionDiagnostic("teardown end elapsedMs=" + carPlayController.fpElapsedMs(j) + " executorTerminated=" + zAwaitTermination);
            carPlayController.teardownComplete.countDown();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$51(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService) {
        closeWirelessStack$default(carPlayController, carPlayVpnService, null, 2, null);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$52(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.network.WifiScanPause wifiScanPause = carPlayController.wifiScanPause;
        if (wifiScanPause != null) {
            wifiScanPause.close();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$53(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost = carPlayController.mux;
        if (iap2UsbMuxHost != null) {
            iap2UsbMuxHost.close();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$55(com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer) {
        if (wiredLwipAirPlayServer != null) {
            wiredLwipAirPlayServer.detach();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$56(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session = carPlayController.csm;
        if (iap2Session != null) {
            iap2Session.close();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$57(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost = carPlayController.mux;
        if (iap2UsbMuxHost != null) {
            iap2UsbMuxHost.close();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$58(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) throws java.io.IOException {
        com.shilapi.xcertplay.orchestration.MfiSession mfiSession = carPlayController.mfiSession;
        if (mfiSession != null) {
            mfiSession.close();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit close$lambda$60$lambda$59(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = carPlayController.locationProvider;
        if (iap2LocationProvider != null) {
            iap2LocationProvider.close();
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void fpPresentDashboardContent(final java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onComplete");
        final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this.activeSession;
        final int iFpFetchDashStream = airPlaySession != null ? airPlaySession.getClusterStream() : 0;
        if (this.closed || airPlaySession == null || iFpFetchDashStream <= 0) {
            function1.invoke(false);
            return;
        }
        try {
            function2 = function1;
            try {
                this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda72
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.orchestration.CarPlayController.showDashboardContent$lambda$63(this.f$0, function2, airPlaySession, iFpFetchDashStream, str);
                    }
                });
            } catch (java.util.concurrent.RejectedExecutionException unused) {
                function2.invoke(false);
            }
        } catch (java.util.concurrent.RejectedExecutionException unused2) {
            function2 = function1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDashboardContent$lambda$63(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.lang.String str) {
        boolean z;
        synchronized (carPlayController.clusterUiLock) {
            z = false;
            if (!carPlayController.closed && carPlayController.activeSession == airPlaySession && airPlaySession.getClusterStream() == i) {
                if (airPlaySession.fpAssignDashUri(str, carPlayController.clusterUiShown || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayController.clusterUiStream, kotlin.TuplesKt.to(airPlaySession, java.lang.Integer.valueOf(i)))) && !carPlayController.closed && carPlayController.activeSession == airPlaySession && airPlaySession.getClusterStream() == i) {
                    z = true;
                }
                if (z) {
                    carPlayController.requestedDashboardUrl = str;
                    carPlayController.dashboardMapEpoch.incrementAndGet();
                }
                carPlayController.debugLog("Dashboard content: " + str + " sent=" + z);
            }
        }
        function1.invoke(java.lang.Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpRecoverDashboardContent(final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        try {
            this.touchExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda111
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.restoreDashboardContent$lambda$65(this.f$0, airPlaySession);
                }
            });
        } catch (java.util.concurrent.RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreDashboardContent$lambda$65(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        java.lang.String str;
        synchronized (carPlayController.clusterUiLock) {
            if (!carPlayController.closed && carPlayController.activeSession == airPlaySession && (str = carPlayController.requestedDashboardUrl) != null) {
                int iFpFetchDashStream = airPlaySession.getClusterStream();
                if (airPlaySession.restoreClusterUrl$shared(str, carPlayController.clusterUiShown || !kotlin.jvm.internal.Intrinsics.areEqual(carPlayController.clusterUiStream, kotlin.TuplesKt.to(airPlaySession, java.lang.Integer.valueOf(iFpFetchDashStream)))) && !carPlayController.closed && carPlayController.activeSession == airPlaySession && airPlaySession.getClusterStream() == iFpFetchDashStream && iFpFetchDashStream > 0) {
                    carPlayController.dashboardMapEpoch.incrementAndGet();
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyClusterUi(boolean shown) {
        synchronized (this.clusterUiLock) {
            com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this.activeSession;
            if (airPlaySession != null) {
                java.lang.Integer numValueOf = java.lang.Integer.valueOf(airPlaySession.getClusterStream());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    numValueOf.intValue();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.clusterUiStream, kotlin.TuplesKt.to(airPlaySession, numValueOf))) {
                        this.clusterUiStream = kotlin.TuplesKt.to(airPlaySession, numValueOf);
                        this.clusterUiShown = true;
                        this.clusterUiVisibility = kotlin.TuplesKt.to(kotlin.TuplesKt.to(airPlaySession, numValueOf), true);
                    }
                    if ((shown != this.clusterUiShown || (shown && airPlaySession.fpDashUri() == null)) && airPlaySession.fpAssignDashUiShown(shown)) {
                        this.clusterUiShown = shown;
                        this.clusterUiVisibility = kotlin.TuplesKt.to(kotlin.TuplesKt.to(airPlaySession, numValueOf), java.lang.Boolean.valueOf(shown));
                        this.dashboardMapEpoch.incrementAndGet();
                        debugLog("Cluster map: ".concat(shown ? "showUI, the cluster shows the map" : "stopUI, the cluster hides the map"));
                    }
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final boolean fpOpAwaitClosed(long j) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must not be negative".toString());
        }
        try {
            return this.teardownComplete.await(j, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
            return false;
        }
    }

    private final void fpOnCourseSlice(java.lang.String str, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.Pair pair;
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1;
        com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE.onFrame(iap2Frame);
        com.shilapi.xcertplay.glance.CarPlayGlance.INSTANCE.onFrame(iap2Frame);
        synchronized (this.playbackStatus) {
            boolean playing = this.playbackStatus.getPlaying();
            com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingFpAcceptPatch = this.playbackStatus.fpAcceptPatch(iap2Frame);
            if (carPlayNowPlayingFpAcceptPatch != null) {
                pair = kotlin.TuplesKt.to(carPlayNowPlayingFpAcceptPatch, java.lang.Boolean.valueOf(carPlayNowPlayingFpAcceptPatch.getPlaying() != playing));
            } else {
                pair = null;
            }
        }
        if (pair != null) {
            com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying = (com.shilapi.xcertplay.media.CarPlayNowPlaying) pair.component1();
            boolean zBooleanValue = ((java.lang.Boolean) pair.component2()).booleanValue();
            kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.CarPlayNowPlaying, kotlin.Unit> function2 = this.nowPlayingListener;
            if (function2 != null) {
                function2.invoke(carPlayNowPlaying);
            }
            if (!zBooleanValue || (function1 = this.playbackListener) == null) {
                return;
            }
            function1.invoke(java.lang.Boolean.valueOf(carPlayNowPlaying.getPlaying()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshInitialNowPlaying$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda19
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.CarPlayController.refreshInitialNowPlaying$lambda$72());
                }
            };
        }
        if ((i & 4) != 0) {
            function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda20
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.refreshInitialNowPlaying$lambda$73((com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult) obj2);
                }
            };
        }
        carPlayController.fpSyncInitialNowPlaying(function0, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit refreshInitialNowPlaying$lambda$73(com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult initialAlbumRefreshResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initialAlbumRefreshResult, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void fpSyncInitialNowPlaying(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "stillNeeded");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "beforeSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onFinished");
        com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult initialAlbumRefreshResult = com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.CANCELLED;
        try {
            try {
                if (this.closed) {
                    function2.invoke(com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.CLOSED);
                    return;
                }
                if (this.activeSession == null) {
                    function2.invoke(com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.INACTIVE_SESSION);
                    return;
                }
                if (!((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    function2.invoke(initialAlbumRefreshResult);
                    return;
                }
                com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session = this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS ? this.wirelessTunnelChannel : this.csm;
                if (iap2Session == null) {
                    com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult initialAlbumRefreshResult2 = com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.CHANNEL_UNAVAILABLE;
                    debugLog("album recovery skipped channel=unavailable");
                    function2.invoke(initialAlbumRefreshResult2);
                } else {
                    if (this.closed) {
                        function2.invoke(com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.CLOSED);
                        return;
                    }
                    if (((java.lang.Boolean) function0.invoke()).booleanValue() && ((java.lang.Boolean) function1.invoke()).booleanValue()) {
                        com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult initialAlbumRefreshResult3 = com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.FAILED;
                        iap2Session.send(com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.INSTANCE.fpLaunchNowPlayingUpdates(), 250L);
                        initialAlbumRefreshResult = com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.SENT;
                        debugLog("album recovery subscription sent");
                        function2.invoke(initialAlbumRefreshResult);
                        return;
                    }
                    function2.invoke(initialAlbumRefreshResult);
                }
            } catch (java.lang.Exception e) {
                debugLog("album recovery subscription failed type=" + e.getClass().getSimpleName());
            }
        } catch (java.lang.Throwable th) {
            function2.invoke(initialAlbumRefreshResult);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onArtworkTransfer(com.shilapi.xcertplay.transport.Iap2ArtworkTransfer transfer) {
        if (this.closed) {
            return;
        }
        synchronized (this.albumReplayLock) {
            boolean z = transfer.getBytes().length <= 1048576;
            java.lang.Boolean.valueOf(z).getClass();
            this.initialArtworkReplay = z ? transfer : null;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        java.lang.String string = java.lang.Integer.toString(transfer.getId(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        debugLog("iap2 artwork transfer id=0x" + string + " bytes=" + transfer.getBytes().length);
        kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super byte[], kotlin.Unit> function2 = this.artworkListener;
        if (function2 != null) {
            function2.invoke(java.lang.Integer.valueOf(transfer.getId()), transfer.getBytes());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpLaunchMfi() throws kotlin.NoWhenBranchMatchedException {
        if (fpHoldsRequiredBusSvc()) {
            this.availabilityPollGeneration.incrementAndGet();
            this.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI;
            onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringMfi.INSTANCE, null, 2, null);
            java.io.File file = new java.io.File(this.appContext.getNoBackupFilesDir(), com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.DIRECTORY);
            int i = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$0[this.config.getMfiTarget().ordinal()];
            if (i == 1) {
                fpEnterNativeMfi(file);
                return;
            }
            if (i == 2) {
                debugLog("mfi discovery backend=CH341 devices=" + this.config.fpFetchCh341Devices());
                com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost = this.ch341Host;
                if (ch341UsbHost == null) {
                    android.content.Context context = this.appContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
                    com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost2 = new com.shilapi.xcertplay.transport.Ch341UsbHost(context, fpRequireBusMgr(), new com.shilapi.xcertplay.transport.Ch341DeviceMatcher(this.config.fpFetchCh341Devices()), null, 8, null);
                    this.ch341Host = ch341UsbHost2;
                    this.ch341PermissionCloseable = ch341UsbHost2.fpEnrollGrantReceiver(new com.shilapi.xcertplay.orchestration.CarPlayController$startMfi$host$1$1(this));
                    ch341UsbHost = ch341UsbHost2;
                }
                fpAuditCh341Mfi(ch341UsbHost);
                return;
            }
            if (i == 3) {
                debugLog("mfi discovery backend=Linux I2C path=" + this.config.getLinuxI2cPath());
                fpEnterLinuxMfi();
                return;
            }
            if (i != 4) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            java.lang.String remoteMfiServer = this.config.getRemoteMfiServer();
            if (remoteMfiServer == null) {
                remoteMfiServer = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            debugLog("mfi discovery backend=Remote server=" + remoteMfiServer);
            fpEnterPeerMfi();
        }
    }

    private final void fpEnterNativeMfi(final java.io.File file) {
        debugLog("mfi discovery backend=LocalOffline remoteFallback=disabled");
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.openLocalMfi$lambda$79(file, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openLocalMfi$lambda$79(java.io.File file, final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        try {
            final java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
            com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient localMfiAuthenticationClientLoad = com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.INSTANCE.load(file, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda17
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.openLocalMfi$lambda$79$lambda$78(this.f$0, atomicInteger, ((java.lang.Integer) obj).intValue());
                }
            });
            if (!carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI) {
                carPlayController.mfiSession = new com.shilapi.xcertplay.orchestration.MfiSession(localMfiAuthenticationClientLoad, null);
                carPlayController.debugLog("mfi local offline ready protocolMajor=" + localMfiAuthenticationClientLoad.protocolMajor() + " certificateBytes=" + com.shilapi.xcertplay.mfi.MfiAuthenticator.readCertificate$default(localMfiAuthenticationClientLoad, 0, 1, null).length);
                onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady.INSTANCE, null, 2, null);
                carPlayController.fpLaunchHandsetCore();
            }
        } catch (java.lang.Throwable th) {
            fail$default(carPlayController, th, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openLocalMfi$lambda$79$lambda$78(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.util.concurrent.atomic.AtomicInteger atomicInteger, int i) {
        carPlayController.debugLog("mfi local signature count=" + atomicInteger.incrementAndGet() + " digestBytes=" + i);
        return kotlin.Unit.INSTANCE;
    }

    private final void fpEnterPeerMfi() {
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.openRemoteMfi$lambda$80(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openRemoteMfi$lambda$80(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        try {
            java.lang.String remoteMfiServer = carPlayController.config.getRemoteMfiServer();
            if (remoteMfiServer != null) {
                com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient remoteMfiAuthenticationClient = new com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient(remoteMfiServer, carPlayController.config.getRemoteMfiToken(), 0, 0, 0, 28, null);
                remoteMfiAuthenticationClient.reset();
                int iProtocolMajor = remoteMfiAuthenticationClient.protocolMajor();
                if (!carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI) {
                    carPlayController.mfiSession = new com.shilapi.xcertplay.orchestration.MfiSession(remoteMfiAuthenticationClient, null);
                    carPlayController.debugLog("mfi remote service ready server=" + carPlayController.config.getRemoteMfiServer() + " protocolMajor=" + iProtocolMajor);
                    onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady.INSTANCE, null, 2, null);
                    carPlayController.fpLaunchHandsetCore();
                    return;
                }
                return;
            }
            throw new java.lang.IllegalStateException("Required value was null.".toString());
        } catch (java.lang.Throwable th) {
            fail$default(carPlayController, th, null, 2, null);
        }
    }

    private final void fpAuditCh341Mfi(com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost) {
        if (this.closed || this.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI) {
            return;
        }
        android.hardware.usb.UsbDevice usbDevice = (android.hardware.usb.UsbDevice) kotlin.collections.CollectionsKt.firstOrNull(ch341UsbHost.fpOpDiscover());
        if (usbDevice == null) {
            fpDigestCh341Missing(ch341UsbHost);
            fpAwaitForMfi();
            return;
        }
        debugLog("mfi CH341 listed " + com.shilapi.xcertplay.transport.Ch341UsbHost.INSTANCE.describe(usbDevice));
        this.availabilityPollGeneration.incrementAndGet();
        fpReqCh341Grant(usbDevice);
    }

    private final void fpDigestCh341Missing(com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
            obj = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.joinToString$default(ch341UsbHost.fpOpListedDevices(), ", ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
            obj = "unavailable";
        }
        java.lang.String str = (java.lang.String) obj;
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, this.lastCh341Listing)) {
            return;
        }
        this.lastCh341Listing = str;
        debugLog("mfi CH341 not listed by Android; USB devices=[" + str + "]");
    }

    private final void fpEnterLinuxMfi() {
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda37
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.openLinuxMfi$lambda$83(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openLinuxMfi$lambda$83(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        try {
            com.shilapi.xcertplay.transport.LinuxI2cTransport.Companion companion = com.shilapi.xcertplay.transport.LinuxI2cTransport.INSTANCE;
            java.lang.String linuxI2cPath = carPlayController.config.getLinuxI2cPath();
            kotlin.jvm.internal.Intrinsics.checkNotNull(linuxI2cPath);
            com.shilapi.xcertplay.transport.LinuxI2cTransport linuxI2cTransportOpen = companion.open(linuxI2cPath);
            try {
                carPlayController.mfiSession = new com.shilapi.xcertplay.orchestration.MfiSession(com.shilapi.xcertplay.orchestration.MfiRuntime.INSTANCE.scan(linuxI2cTransportOpen), linuxI2cTransportOpen);
                carPlayController.debugLog("mfi Linux I2C coprocessor ready path=" + carPlayController.config.getLinuxI2cPath());
                onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady.INSTANCE, null, 2, null);
                carPlayController.fpLaunchHandsetCore();
            } catch (java.lang.Throwable th) {
                linuxI2cTransportOpen.close();
                throw th;
            }
        } catch (com.shilapi.xcertplay.orchestration.MfiCoprocessorNotFoundException e) {
            carPlayController.debugLog("mfi Linux discovery failed: " + e.getMessage());
            carPlayController.fpAwaitForMfi();
        } catch (java.lang.Throwable th2) {
            fail$default(carPlayController, th2, null, 2, null);
        }
    }

    private final void fpReqCh341Grant(android.hardware.usb.UsbDevice usbDevice) {
        try {
            com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost = this.ch341Host;
            kotlin.jvm.internal.Intrinsics.checkNotNull(ch341UsbHost);
            com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest permissionRequestRequestPermission = ch341UsbHost.requestPermission(usbDevice);
            if (permissionRequestRequestPermission instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted) {
                this.permissionGrant.set(false);
                onCh341Permission(new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted(((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted) permissionRequestRequestPermission).getDevice()));
            } else {
                if (!(permissionRequestRequestPermission instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                this.permissionGrant.set(false);
                onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingMfiPermission.INSTANCE, null, 2, null);
                fpSampleCh341Grant(usbDevice);
            }
        } catch (java.lang.Throwable th) {
            fail$default(this, th, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onCh341Permission(com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult result) throws kotlin.NoWhenBranchMatchedException {
        if (this.closed || this.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI) {
            return;
        }
        if (result instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted) {
            if (this.permissionGrant.compareAndSet(false, true)) {
                this.permissionPollGeneration++;
                fpEnterCh341(((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted) result).getDevice());
                return;
            }
            return;
        }
        if (!(result instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        this.permissionGrant.set(true);
        onStatus$default(this, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed("CH341 USB permission was denied", false, null, null, 14, null), null, 2, null);
    }

    private final void fpSampleCh341Grant(final android.hardware.usb.UsbDevice usbDevice) {
        final int i = this.permissionPollGeneration + 1;
        this.permissionPollGeneration = i;
        final long jNanoTime = java.lang.System.nanoTime() + 120000000000L;
        this.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$pollCh341Permission$check$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public void run() throws kotlin.NoWhenBranchMatchedException {
                if (!this.this$0.closed && this.this$0.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI && i == this.this$0.permissionPollGeneration) {
                    if (this.this$0.fpRequireBusMgr().hasPermission(usbDevice)) {
                        this.this$0.onCh341Permission(new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted(usbDevice));
                    } else {
                        if (java.lang.System.nanoTime() >= jNanoTime) {
                            if (this.this$0.permissionGrant.compareAndSet(false, true)) {
                                com.shilapi.xcertplay.orchestration.CarPlayController.onStatus$default(this.this$0, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed("MFi USB permission was not granted; reconnect the CH341 to retry", false, null, null, 14, null), null, 2, null);
                                return;
                            }
                            return;
                        }
                        this.this$0.mainHandler.postDelayed(this, 50L);
                    }
                }
            }
        }, 50L);
    }

    private final void fpEnterCh341(android.hardware.usb.UsbDevice usbDevice) {
        com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost = this.ch341Host;
        kotlin.jvm.internal.Intrinsics.checkNotNull(ch341UsbHost);
        ch341UsbHost.fpEnterAsync(usbDevice, this.executor, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda13
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.openCh341$lambda$86(this.f$0, (com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit openCh341$lambda$86(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult openResult) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(openResult, "result");
        if (openResult instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected) {
            com.shilapi.xcertplay.transport.Ch341UsbSession session = ((com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected) openResult).getSession();
            if (carPlayController.closed || carPlayController.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI) {
                session.close();
                return kotlin.Unit.INSTANCE;
            }
            try {
                com.shilapi.xcertplay.transport.Ch341I2cTransport ch341I2cTransport = new com.shilapi.xcertplay.transport.Ch341I2cTransport(session, null, 0, 6, null);
                java.lang.Integer ch341MfiResetGpio = carPlayController.config.getCh341MfiResetGpio();
                if (ch341MfiResetGpio != null) {
                    int iIntValue = ch341MfiResetGpio.intValue();
                    com.shilapi.xcertplay.transport.Ch341I2cTransport.pulseActiveLowReset$default(ch341I2cTransport, iIntValue, 0L, false, 6, null);
                    if (!carPlayController.mfiResetLogged) {
                        carPlayController.mfiResetLogged = true;
                        carPlayController.debugLog("mfi reset pulse gpio=D" + iIntValue + " mode=low/high-z");
                    }
                }
                com.shilapi.xcertplay.mfi.MfiAuthenticationClient mfiAuthenticationClientScan = com.shilapi.xcertplay.orchestration.MfiRuntime.INSTANCE.scan(ch341I2cTransport);
                java.util.List<java.lang.Integer> list = carPlayController.mfiCandidateAddresses;
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                for (java.lang.Object obj : list) {
                    linkedHashMap.put(obj, carPlayController.fpOpProbeMfiCandidate(ch341I2cTransport, ((java.lang.Number) obj).intValue()));
                }
                java.util.LinkedHashMap linkedHashMap2 = linkedHashMap;
                for (java.util.Map.Entry<java.lang.Integer, com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe> entry : linkedHashMap2.entrySet()) {
                    int iIntValue2 = entry.getKey().intValue();
                    com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe value = entry.getValue();
                    java.lang.String string = java.lang.Integer.toString(iIntValue2, kotlin.text.CharsKt.checkRadix(16));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    carPlayController.debugLog("mfi probe address=0x" + string + " " + value.describe());
                }
                com.shilapi.xcertplay.mfi.MfiAuthenticationClient mfiAuthenticationClientFpPreferCertificateBearingAddr = carPlayController.fpPreferCertificateBearingAddr(mfiAuthenticationClientScan, ch341I2cTransport, linkedHashMap2);
                java.lang.String string2 = java.lang.Integer.toString(mfiAuthenticationClientFpPreferCertificateBearingAddr.getAddress7Bit(), kotlin.text.CharsKt.checkRadix(16));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                carPlayController.debugLog("mfi coprocessor address=0x" + string2 + " protocolMajor=" + mfiAuthenticationClientFpPreferCertificateBearingAddr.protocolMajor());
                carPlayController.mfiSession = new com.shilapi.xcertplay.orchestration.MfiSession(mfiAuthenticationClientFpPreferCertificateBearingAddr, session);
                carPlayController.debugLog("mfi CH341 session ready");
                onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady.INSTANCE, null, 2, null);
                carPlayController.fpLaunchHandsetCore();
            } catch (com.shilapi.xcertplay.orchestration.MfiCoprocessorNotFoundException e) {
                carPlayController.debugLog("mfi CH341 discovery failed: " + e.getMessage());
                java.lang.String message = e.getMessage();
                if (message == null) {
                    message = "MFi discovery failed";
                }
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", message);
                session.close();
                carPlayController.fpAwaitForMfi();
            } catch (java.lang.Throwable th) {
                session.close();
                fail$default(carPlayController, th, null, 2, null);
            }
        } else {
            if (!(openResult instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed failed = (com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed) openResult;
            if (failed.getError() instanceof com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable) {
                carPlayController.fpAwaitForMfi();
            } else {
                fail$default(carPlayController, failed.getError(), null, 2, null);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0019\u001a\u00020\tJ\u0017\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003JV\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController$MfiCandidateProbe;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceVersion", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firmwareVersion", "protocolMajor", "accessoryCertificateLength", "appleCertificateLength", "failure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getDeviceVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFirmwareVersion", "getProtocolMajor", "getAccessoryCertificateLength", "getAppleCertificateLength", "getFailure", "()Ljava/lang/String;", "hasAccessoryCertificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getHasAccessoryCertificate", "()Z", "describe", "hex", "value", "(Ljava/lang/Integer;)Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/shilapi/xcertplay/orchestration/CarPlayController$MfiCandidateProbe;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class MfiCandidateProbe {
        private final java.lang.Integer accessoryCertificateLength;
        private final java.lang.Integer appleCertificateLength;
        private final java.lang.Integer deviceVersion;
        private final java.lang.String failure;
        private final java.lang.Integer firmwareVersion;
        private final java.lang.Integer protocolMajor;

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe copy$default(com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe mfiCandidateProbe, java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3, java.lang.Integer num4, java.lang.Integer num5, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                num = mfiCandidateProbe.deviceVersion;
            }
            if ((i & 2) != 0) {
                num2 = mfiCandidateProbe.firmwareVersion;
            }
            if ((i & 4) != 0) {
                num3 = mfiCandidateProbe.protocolMajor;
            }
            if ((i & 8) != 0) {
                num4 = mfiCandidateProbe.accessoryCertificateLength;
            }
            if ((i & 16) != 0) {
                num5 = mfiCandidateProbe.appleCertificateLength;
            }
            if ((i & 32) != 0) {
                str = mfiCandidateProbe.failure;
            }
            java.lang.Integer num6 = num5;
            java.lang.String str2 = str;
            return mfiCandidateProbe.copy(num, num2, num3, num4, num6, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Integer getDeviceVersion() {
            return this.deviceVersion;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.Integer getFirmwareVersion() {
            return this.firmwareVersion;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Integer getProtocolMajor() {
            return this.protocolMajor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.Integer getAccessoryCertificateLength() {
            return this.accessoryCertificateLength;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.Integer getAppleCertificateLength() {
            return this.appleCertificateLength;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getFailure() {
            return this.failure;
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe copy(java.lang.Integer deviceVersion, java.lang.Integer firmwareVersion, java.lang.Integer protocolMajor, java.lang.Integer accessoryCertificateLength, java.lang.Integer appleCertificateLength, java.lang.String failure) {
            return new com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe(deviceVersion, firmwareVersion, protocolMajor, accessoryCertificateLength, appleCertificateLength, failure);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe)) {
                return false;
            }
            com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe mfiCandidateProbe = (com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.deviceVersion, mfiCandidateProbe.deviceVersion) && kotlin.jvm.internal.Intrinsics.areEqual(this.firmwareVersion, mfiCandidateProbe.firmwareVersion) && kotlin.jvm.internal.Intrinsics.areEqual(this.protocolMajor, mfiCandidateProbe.protocolMajor) && kotlin.jvm.internal.Intrinsics.areEqual(this.accessoryCertificateLength, mfiCandidateProbe.accessoryCertificateLength) && kotlin.jvm.internal.Intrinsics.areEqual(this.appleCertificateLength, mfiCandidateProbe.appleCertificateLength) && kotlin.jvm.internal.Intrinsics.areEqual(this.failure, mfiCandidateProbe.failure);
        }

        public int hashCode() {
            java.lang.Integer num = this.deviceVersion;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            java.lang.Integer num2 = this.firmwareVersion;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            java.lang.Integer num3 = this.protocolMajor;
            int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
            java.lang.Integer num4 = this.accessoryCertificateLength;
            int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
            java.lang.Integer num5 = this.appleCertificateLength;
            int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
            java.lang.String str = this.failure;
            return iHashCode5 + (str != null ? str.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "MfiCandidateProbe(deviceVersion=" + this.deviceVersion + ", firmwareVersion=" + this.firmwareVersion + ", protocolMajor=" + this.protocolMajor + ", accessoryCertificateLength=" + this.accessoryCertificateLength + ", appleCertificateLength=" + this.appleCertificateLength + ", failure=" + this.failure + ")";
        }

        public MfiCandidateProbe(java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3, java.lang.Integer num4, java.lang.Integer num5, java.lang.String str) {
            this.deviceVersion = num;
            this.firmwareVersion = num2;
            this.protocolMajor = num3;
            this.accessoryCertificateLength = num4;
            this.appleCertificateLength = num5;
            this.failure = str;
        }

        public final java.lang.Integer fpFetchNodeRev() {
            return this.deviceVersion;
        }

        public final java.lang.Integer fpFetchFirmwareRev() {
            return this.firmwareVersion;
        }

        public final java.lang.Integer fpFetchProtocolMajor() {
            return this.protocolMajor;
        }

        public final java.lang.Integer fpFetchAccessoryCertificateLength() {
            return this.accessoryCertificateLength;
        }

        public final java.lang.Integer fpFetchAppleCertificateLength() {
            return this.appleCertificateLength;
        }

        public final java.lang.String fpFetchFailure() {
            return this.failure;
        }

        public final boolean fpFetchHoldsAccessoryCertificate() {
            java.lang.Integer num = this.accessoryCertificateLength;
            int iIntValue = num != null ? num.intValue() : 0;
            return 1 <= iIntValue && iIntValue < 1281;
        }

        public final java.lang.String describe() {
            java.lang.String str = this.failure;
            if (str != null) {
                return str;
            }
            return "deviceVersion=" + hex(this.deviceVersion) + " firmwareVersion=" + hex(this.firmwareVersion) + " protocolMajor=" + hex(this.protocolMajor) + " accessoryCertificateLength=" + this.accessoryCertificateLength + " appleCertificateLength=" + this.appleCertificateLength;
        }

        private final java.lang.String hex(java.lang.Integer value) {
            if (value == null) {
                return "?";
            }
            java.lang.String string = java.lang.Integer.toString(value.intValue(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "0x" + kotlin.text.StringsKt.padStart(string, 2, '0');
        }
    }

    private final com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe fpOpProbeMfiCandidate(com.shilapi.xcertplay.transport.I2cTransport i2cTransport, int i) {
        try {
            return new com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe(java.lang.Integer.valueOf(fpScanMfiEnroll(i2cTransport, i, 0, 1)), java.lang.Integer.valueOf(fpScanMfiEnroll(i2cTransport, i, 1, 1)), java.lang.Integer.valueOf(fpScanMfiEnroll(i2cTransport, i, 2, 1)), java.lang.Integer.valueOf(fpScanMfiEnroll(i2cTransport, i, 48, 2)), java.lang.Integer.valueOf(fpScanMfiEnroll(i2cTransport, i, 80, 2)), null);
        } catch (java.lang.Throwable th) {
            return new com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe(null, null, null, null, null, "failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
        }
    }

    private final int fpScanMfiEnroll(com.shilapi.xcertplay.transport.I2cTransport i2cTransport, int i, int i2, int i3) throws com.shilapi.xcertplay.transport.I2cTransportException {
        i2cTransport.transaction(i, new byte[]{(byte) i2}, 0);
        int i4 = 0;
        for (byte b : i2cTransport.transaction(i, new byte[0], i3)) {
            i4 = (i4 << 8) | (b & 255);
        }
        return i4;
    }

    private final com.shilapi.xcertplay.mfi.MfiAuthenticationClient fpPreferCertificateBearingAddr(com.shilapi.xcertplay.mfi.MfiAuthenticationClient mfiAuthenticationClient, com.shilapi.xcertplay.transport.I2cTransport i2cTransport, java.util.Map<java.lang.Integer, com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe> map) {
        java.lang.Object next;
        com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe mfiCandidateProbe = map.get(java.lang.Integer.valueOf(mfiAuthenticationClient.getAddress7Bit()));
        if (mfiCandidateProbe != null && mfiCandidateProbe.fpFetchHoldsAccessoryCertificate()) {
            return mfiAuthenticationClient;
        }
        java.util.Iterator<T> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            java.util.Map.Entry entry = (java.util.Map.Entry) next;
            int iIntValue = ((java.lang.Number) entry.getKey()).intValue();
            com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe mfiCandidateProbe2 = (com.shilapi.xcertplay.orchestration.CarPlayController.MfiCandidateProbe) entry.getValue();
            if (iIntValue != mfiAuthenticationClient.getAddress7Bit() && mfiCandidateProbe2.fpFetchHoldsAccessoryCertificate()) {
                break;
            }
        }
        java.util.Map.Entry entry2 = (java.util.Map.Entry) next;
        if (entry2 == null) {
            return mfiAuthenticationClient;
        }
        java.lang.String string = java.lang.Integer.toString(mfiAuthenticationClient.getAddress7Bit(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String string2 = java.lang.Integer.toString(((java.lang.Number) entry2.getKey()).intValue(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        debugLog("mfi address override: 0x" + string + " has no accessory certificate; using 0x" + string2);
        return new com.shilapi.xcertplay.mfi.MfiAuthenticationClient(i2cTransport, ((java.lang.Number) entry2.getKey()).intValue());
    }

    private final void fpAwaitForMfi() {
        if (this.closed || this.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI) {
            return;
        }
        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForMfi.INSTANCE, null, 2, null);
        fpQueueAvailabilitySample(com.shilapi.xcertplay.orchestration.CarPlayController.Phase.MFI, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda38
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.CarPlayController.waitForMfi$lambda$88(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit waitForMfi$lambda$88(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$0[carPlayController.config.getMfiTarget().ordinal()];
        if (i != 1) {
            if (i == 2) {
                com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost = carPlayController.ch341Host;
                if (ch341UsbHost != null) {
                    carPlayController.fpAuditCh341Mfi(ch341UsbHost);
                }
            } else if (i == 3) {
                carPlayController.fpEnterLinuxMfi();
            } else if (i != 4) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void fpLaunchHandsetCore() {
        if (this.config.getLocationReportingEnabled()) {
            boolean z = false;
            try {
                com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider = this.locationProvider;
                if (iap2LocationProvider != null && iap2LocationProvider.start()) {
                    z = true;
                }
            } catch (java.lang.Throwable th) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not prewarm the Android location provider", th);
            }
            debugLog("location provider prewarmed=" + z);
        }
        if (this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS) {
            startWireless$default(this, null, 1, null);
        } else {
            fpLaunchHandset();
        }
    }

    static /* synthetic */ void startWireless$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        carPlayController.fpLaunchRadio(num);
    }

    private final void fpLaunchRadio(java.lang.Integer num) {
        synchronized (this.wirelessResourceLock) {
            if (!this.closed) {
                if (num != null) {
                    if (num.intValue() != this.wirelessGeneration.get()) {
                    }
                }
                this.wirelessFailureReported.set(false);
                this.diagnosticRun.incrementAndGet();
                this.availabilityPollGeneration.incrementAndGet();
                this.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS;
                this.wirelessHandoffRequested.set(false);
                this.wirelessTunnelReady.set(false);
                this.wirelessActiveReported.set(false);
                this.wirelessHandoffFellBack.set(false);
                final int iIncrementAndGet = this.wirelessGeneration.incrementAndGet();
                onStatus(com.shilapi.xcertplay.orchestration.CarPlayStatus.StartingHotspot.INSTANCE, java.lang.Integer.valueOf(iIncrementAndGet));
                this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() throws com.shilapi.xcertplay.network.WirelessStartupException {
                        this.f$0.fpRunRadio(iIncrementAndGet);
                    }
                });
            }
        }
    }

    private final void fpRestartRadio() {
        final int iIncrementAndGet;
        synchronized (this.wirelessResourceLock) {
            com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog = this.firstTcpWatchdog;
            if (firstTcpWatchdog != null) {
                firstTcpWatchdog.terminate();
            }
            iIncrementAndGet = this.wirelessGeneration.incrementAndGet();
        }
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda64
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.restartWireless$lambda$92(this.f$0, iIncrementAndGet);
            }
        }, "xcertplay-wireless-restart");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restartWireless$lambda$92(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        closeWirelessStack$default(carPlayController, null, java.lang.Integer.valueOf(i), 1, null);
        carPlayController.fpLaunchRadio(java.lang.Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:416:0x0acb  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c A[Catch: all -> 0x0a82, TryCatch #20 {all -> 0x0a82, blocks: (B:3:0x000c, B:5:0x002b, B:7:0x0031, B:10:0x003b, B:12:0x0063, B:14:0x0069, B:16:0x0073, B:18:0x0079, B:19:0x007c, B:24:0x008a, B:26:0x0094, B:28:0x00a7, B:31:0x00b3, B:33:0x011d, B:36:0x0124, B:37:0x012b, B:38:0x012c, B:39:0x012e, B:42:0x0135, B:45:0x0145, B:46:0x0146, B:48:0x014a, B:50:0x0153, B:53:0x015d, B:54:0x0164, B:55:0x0165, B:57:0x016f, B:64:0x0182, B:67:0x0192, B:73:0x01a1, B:77:0x01a8, B:81:0x01b7, B:83:0x01c9, B:63:0x017c), top: B:456:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v6, types: [com.shilapi.xcertplay.network.CarPlayBonjour] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.shilapi.xcertplay.network.CarPlayBonjour] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r21v6, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.shilapi.xcertplay.orchestration.CarPlayController] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [com.shilapi.xcertplay.orchestration.CarPlayController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.shilapi.xcertplay.network.WirelessHotspotInfo] */
    /* JADX WARN: Type inference failed for: r6v8 */
    public final void fpRunRadio(final int i) throws com.shilapi.xcertplay.network.WirelessStartupException {
        final ?? FpLaunchRadioAp;
        com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupExceptionFpUnrealBtFailure;
        com.shilapi.xcertplay.mfi.MfiAuthenticator client;
        java.lang.String string;
        ?? r18;
        java.lang.Throwable th;
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.String strSubstringBefore$default;
        final ?? atomicReference = i;
        try {
            debugLog("wireless bring-up generation=" + atomicReference + " starting");
            closeWirelessStack$default(this, null, java.lang.Integer.valueOf((int) atomicReference), 1, null);
            if (!this.closed && this.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && atomicReference == this.wirelessGeneration.get()) {
                final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity = new com.shilapi.xcertplay.airplay.AirPlayListenerIdentity(atomicReference);
                final com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog = new com.shilapi.xcertplay.orchestration.FirstTcpWatchdog(airPlayListenerIdentity, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda75
                    public final java.lang.Object invoke(java.lang.Object obj3, java.lang.Object obj4) {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$96(this.f$0, ((java.lang.Long) obj3).longValue(), (kotlin.jvm.functions.Function0) obj4);
                    }
                }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda82
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$99(this.f$0, atomicReference);
                    }
                }, null, 0L, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda83
                    public final java.lang.Object invoke(java.lang.Object obj3) {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$100(this.f$0, atomicReference, airPlayListenerIdentity, (java.lang.String) obj3);
                    }
                }, 24, null);
                this.firstTcpWatchdog = firstTcpWatchdog;
                com.shilapi.xcertplay.orchestration.MfiSession mfiSession = this.mfiSession;
                try {
                    if (mfiSession == null || (client = mfiSession.getClient()) == null) {
                        throw new java.io.IOException("MFi coprocessor client is unavailable");
                    }
                    android.bluetooth.BluetoothAdapter bluetoothAdapterFpActiveBtShim = fpActiveBtShim();
                    if (bluetoothAdapterFpActiveBtShim != null && bluetoothAdapterFpActiveBtShim.getState() == 11) {
                        fpAwaitBtEnabled(bluetoothAdapterFpActiveBtShim, 3000L);
                    }
                    android.bluetooth.BluetoothAdapter bluetoothAdapterFpActiveBtShim2 = fpActiveBtShim();
                    com.shilapi.xcertplay.transport.BluetoothRadioCheck bluetoothRadioCheck = com.shilapi.xcertplay.transport.BluetoothRadioCheck.INSTANCE;
                    boolean z = bluetoothAdapterFpActiveBtShim2 != null;
                    java.lang.Integer numValueOf = bluetoothAdapterFpActiveBtShim2 != null ? java.lang.Integer.valueOf(bluetoothAdapterFpActiveBtShim2.getState()) : null;
                    com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE;
                    android.content.Context context = this.appContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
                    java.lang.String strFpBlockerForPhase = bluetoothRadioCheck.fpBlockerForPhase(z, numValueOf, bluetoothRadioPause.fpVerifySuspendedByUs(context));
                    if (strFpBlockerForPhase != null) {
                        throw com.shilapi.xcertplay.transport.BluetoothRadioCheck.INSTANCE.failure(strFpBlockerForPhase);
                    }
                    FpLaunchRadioAp = fpLaunchRadioAp(i);
                    if (!fpVerifyStaleRadioRun(i)) {
                        fpHoldWlanScans(FpLaunchRadioAp.getBackend());
                        final com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager = this.hotspot;
                        this.wirelessConnectionProof.begin(atomicReference, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda84
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$102(this.f$0, atomicReference, wirelessHotspotManager);
                            }
                        });
                        java.lang.String strFpDecodeFamily = com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE.fpDecodeFamily(this.appContext.getSharedPreferences(WIRELESS_PREFS, 0).getString(HOTSPOT_FAMILY_PREFERENCE_KEY, null));
                        com.shilapi.xcertplay.network.HotspotAddressRecovery hotspotAddressRecovery = new com.shilapi.xcertplay.network.HotspotAddressRecovery(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda85
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$103(this.f$0, FpLaunchRadioAp);
                            }
                        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda86
                            public final java.lang.Object invoke() {
                                return java.lang.Boolean.valueOf(this.f$0.fpVerifyStaleRadioRun(atomicReference));
                            }
                        }, com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$addressRecovery$3.INSTANCE, null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda87
                            public final java.lang.Object invoke(java.lang.Object obj3) {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$105(this.f$0, atomicReference, (java.lang.String) obj3);
                            }
                        }, 8, null);
                        java.util.List<? extends java.net.InetAddress> listAwaitCandidates$default = com.shilapi.xcertplay.network.HotspotAddressRecovery.awaitCandidates$default(hotspotAddressRecovery, hotspotCandidates$default(this, FpLaunchRadioAp, false, 2, null), strFpDecodeFamily, 0L, 4, null);
                        java.lang.String str = strFpDecodeFamily;
                        java.net.InetAddress inetAddressSelect = com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE.select(listAwaitCandidates$default, str);
                        if (inetAddressSelect == null && (inetAddressSelect = FpLaunchRadioAp.getHostAddress()) == null) {
                            throw new java.io.IOException("Wireless hotspot did not provide a usable host address");
                        }
                        synchronized (this.wirelessResourceLock) {
                            if (fpVerifyStaleRadioRun(i)) {
                                return;
                            }
                            this.wirelessPublishedAddress = inetAddressSelect;
                            this.wirelessAlternateAddress = com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE.fpOpAlternateFamilyCandidate(listAwaitCandidates$default, inetAddressSelect);
                            this.wirelessAddressRecovery = hotspotAddressRecovery;
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            if ((inetAddressSelect instanceof java.net.Inet6Address) && (!((java.net.Inet6Address) inetAddressSelect).isLinkLocalAddress() || ((java.net.Inet6Address) inetAddressSelect).getScopeId() == 0)) {
                                throw new java.io.IOException("Wireless hotspot link-local IPv6 address is not scoped");
                            }
                            java.lang.String strFpPeerAddrCopy = fpPeerAddrCopy(inetAddressSelect);
                            java.lang.String bssid = FpLaunchRadioAp.getBssid();
                            if (bssid != null) {
                                if (kotlin.text.StringsKt.equals(bssid, ADAPTER_ADDRESS_PLACEHOLDER, true)) {
                                    bssid = null;
                                }
                                if (bssid == null) {
                                    bssid = this.airPlayConfig.getDeviceId();
                                }
                            } else {
                                bssid = this.airPlayConfig.getDeviceId();
                            }
                            java.lang.String label = FpLaunchRadioAp.getBackend().getLabel();
                            java.lang.String interfaceName = FpLaunchRadioAp.getInterfaceName();
                            if (interfaceName == null) {
                                interfaceName = "unknown";
                            }
                            java.lang.String str2 = inetAddressSelect instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
                            if (str == null) {
                                str = "default";
                            }
                            boolean z2 = this.wirelessAlternateAddress != null;
                            java.lang.String str3 = kotlin.jvm.internal.Intrinsics.areEqual(bssid, FpLaunchRadioAp.getBssid()) ? "interface" : "saved";
                            java.lang.String str4 = bssid;
                            java.lang.String bandLabel = FpLaunchRadioAp.getBandLabel();
                            java.net.InetAddress inetAddress = inetAddressSelect;
                            int channel = FpLaunchRadioAp.getChannel();
                            java.lang.Integer frequencyMHz = FpLaunchRadioAp.getFrequencyMHz();
                            if (frequencyMHz == null || (string = frequencyMHz.toString()) == null) {
                                string = "unknown";
                            }
                            try {
                                debugLog("wireless hotspot backend=" + label + " iface=" + interfaceName + " family=" + str2 + " preference=" + str + " alternate=" + z2 + " identitySource=" + str3 + " host=" + strFpPeerAddrCopy + " band=" + bandLabel + " channel=" + channel + " frequency=" + string + "MHz");
                                atomicReference = new java.util.concurrent.atomic.AtomicReference(null);
                                final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics wirelessReceiveDiagnostics = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics(FpLaunchRadioAp.getInterfaceName(), null, null, 6, null);
                                try {
                                    com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics = new com.shilapi.xcertplay.network.WirelessStartupDiagnostics(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda88
                                        public final java.lang.Object invoke() {
                                            return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$108(FpLaunchRadioAp, wirelessHotspotManager, atomicReference, wirelessReceiveDiagnostics);
                                        }
                                    }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda89
                                        public final java.lang.Object invoke(java.lang.Object obj3) {
                                            return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$109(this.f$0, i, (java.lang.String) obj3);
                                        }
                                    }, 0L, null, 12, null);
                                    this.wirelessDiagnostics = wirelessStartupDiagnostics;
                                    onStatus$default(this, new com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady(FpLaunchRadioAp.getSsid(), FpLaunchRadioAp.getBandLabel(), FpLaunchRadioAp.getChannel(), str4, strFpPeerAddrCopy, FpLaunchRadioAp.getBackend().getLabel()), null, 2, null);
                                    onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForPairedIphone.INSTANCE, null, 2, null);
                                    android.bluetooth.BluetoothAdapter bluetoothAdapterFpActiveBtShim3 = fpActiveBtShim();
                                    if (bluetoothAdapterFpActiveBtShim3 == null) {
                                        throw com.shilapi.xcertplay.transport.BluetoothRadioCheck.INSTANCE.failure(com.shilapi.xcertplay.transport.BluetoothRadioCheck.NO_ADAPTER);
                                    }
                                    com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause2 = com.shilapi.xcertplay.hud.BluetoothRadioPause.INSTANCE;
                                    android.content.Context context2 = this.appContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "appContext");
                                    boolean zResumeAndWait$default = com.shilapi.xcertplay.hud.BluetoothRadioPause.resumeAndWait$default(bluetoothRadioPause2, context2, bluetoothAdapterFpActiveBtShim3, 0L, 4, null);
                                    if (bluetoothAdapterFpActiveBtShim3.getState() == 11) {
                                        fpAwaitBtEnabled(bluetoothAdapterFpActiveBtShim3, 3000L);
                                    }
                                    if (!bluetoothAdapterFpActiveBtShim3.isEnabled()) {
                                        throw new java.io.IOException(com.shilapi.xcertplay.transport.BluetoothRadioCheck.RADIO_OFF);
                                    }
                                    if (!zResumeAndWait$default) {
                                        throw new java.io.IOException("Bluetooth recovery did not complete before the handshake");
                                    }
                                    android.bluetooth.BluetoothDevice bluetoothDeviceFpSelectRadioBtNode = fpSelectRadioBtNode(bluetoothAdapterFpActiveBtShim3);
                                    synchronized (this.wirelessResourceLock) {
                                        if (fpVerifyStaleRadioRun(i)) {
                                            return;
                                        }
                                        this.wirelessBluetoothTarget = bluetoothDeviceFpSelectRadioBtNode;
                                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                        java.lang.String strFpAccessoryBtMac = fpAccessoryBtMac(bluetoothAdapterFpActiveBtShim3);
                                        java.lang.String name = bluetoothDeviceFpSelectRadioBtNode.getName();
                                        if (name == null) {
                                            name = "unknown";
                                        }
                                        debugLog("wireless selected Bluetooth target name=" + name + " address=" + bluetoothDeviceFpSelectRadioBtNode.getAddress() + " localBt=" + strFpAccessoryBtMac);
                                        com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfigCopy$default = com.shilapi.xcertplay.airplay.AirPlayConfig.copy$default(this.airPlayConfig, null, str4, strFpAccessoryBtMac, null, null, null, false, 0, 0, false, false, false, false, null, null, null, null, false, false, false, false, null, null, null, null, 33554425, null);
                                        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.AttachingNetwork.INSTANCE, null, 2, null);
                                        com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnServiceFpAwaitVpnSvc = fpAwaitVpnSvc();
                                        if (carPlayVpnServiceFpAwaitVpnSvc == null) {
                                            throw new java.io.IOException("Could not bind the CarPlay AirPlay service");
                                        }
                                        synchronized (this.wirelessResourceLock) {
                                            if (fpVerifyStaleRadioRun(i)) {
                                                return;
                                            }
                                            if (wirelessHotspotManager != null) {
                                                wirelessHotspotManager.validateReady();
                                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                            }
                                            com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity = this.identity;
                                            com.shilapi.xcertplay.airplay.PairingStore pairingStore = this.pairings;
                                            com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListenerFpRadioSessSink = fpRadioSessSink(i, firstTcpWatchdog);
                                            com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listener = firstTcpWatchdog.getListener();
                                            com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler = this.media;
                                            java.util.List<java.net.InetAddress> hostAddresses = FpLaunchRadioAp.getHostAddresses();
                                            java.util.ArrayList arrayList = new java.util.ArrayList();
                                            ?? r1 = atomicReference;
                                            for (java.lang.Object obj3 : hostAddresses) {
                                                ?? r21 = r1;
                                                com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager2 = wirelessHotspotManager;
                                                com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics2 = wirelessStartupDiagnostics;
                                                java.net.InetAddress inetAddress2 = inetAddress;
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual((java.net.InetAddress) obj3, inetAddress2)) {
                                                    arrayList.add(obj3);
                                                }
                                                inetAddress = inetAddress2;
                                                r1 = r21;
                                                wirelessHotspotManager = wirelessHotspotManager2;
                                                wirelessStartupDiagnostics = wirelessStartupDiagnostics2;
                                            }
                                            final ?? r22 = r1;
                                            final com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager3 = wirelessHotspotManager;
                                            final com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics3 = wirelessStartupDiagnostics;
                                            java.net.InetAddress inetAddress3 = inetAddress;
                                            com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult attachResultFpMountRadio = carPlayVpnServiceFpAwaitVpnSvc.fpMountRadio(inetAddress3, airPlayConfigCopy$default, airPlayIdentity, pairingStore, client, airPlaySessionListenerFpRadioSessSink, airPlayMediaHandler, arrayList, listener);
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(attachResultFpMountRadio, com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Started.INSTANCE)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(attachResultFpMountRadio, com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.AlreadyStarted.INSTANCE)) {
                                                    throw new java.io.IOException("Wireless AirPlay transport is already attached");
                                                }
                                                if (!(attachResultFpMountRadio instanceof com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed)) {
                                                    throw new kotlin.NoWhenBranchMatchedException();
                                                }
                                                debugLog("wireless AirPlay listener attach failed detail=" + carPlayVpnServiceFpAwaitVpnSvc.getLastAttachFailure());
                                                throw new java.io.IOException(((com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed) attachResultFpMountRadio).getMessage());
                                            }
                                            kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                            java.lang.Integer numFpBoundEp = carPlayVpnServiceFpAwaitVpnSvc.fpBoundEp();
                                            int iIntValue = numFpBoundEp != null ? numFpBoundEp.intValue() : airPlayConfigCopy$default.getPort();
                                            com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfigCopy$default2 = com.shilapi.xcertplay.airplay.AirPlayConfig.copy$default(airPlayConfigCopy$default, null, null, null, null, null, null, false, iIntValue, 0, false, false, false, false, null, null, null, null, false, false, false, false, null, null, null, null, 33554303, null);
                                            debugLog("wireless AirPlay listener attached bind=" + strFpPeerAddrCopy + " port=" + iIntValue + (iIntValue != this.airPlayConfig.getPort() ? " (preferred " + this.airPlayConfig.getPort() + " in use)" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO));
                                            if (!fpVerifyStaleRadioRun(i)) {
                                                android.content.Context context3 = this.appContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "appContext");
                                                com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity2 = this.identity;
                                                java.lang.String hostAddress = inetAddress3.getHostAddress();
                                                kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda90
                                                    public final java.lang.Object invoke(java.lang.Object obj4) {
                                                        return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$113(this.f$0, (com.shilapi.xcertplay.network.CarPlayBonjourEvent) obj4);
                                                    }
                                                };
                                                java.util.List<java.net.InetAddress> hostAddresses2 = FpLaunchRadioAp.getHostAddresses();
                                                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                                                for (java.lang.Object obj4 : hostAddresses2) {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual((java.net.InetAddress) obj4, inetAddress3)) {
                                                        arrayList2.add(obj4);
                                                    }
                                                }
                                                atomicReference = 1;
                                                atomicReference = new com.shilapi.xcertplay.network.CarPlayBonjour(context3, airPlayConfigCopy$default2, airPlayIdentity2, hostAddress, true, function1, arrayList2);
                                                synchronized (this.wirelessResourceLock) {
                                                    if (fpVerifyStaleRadioRun(i)) {
                                                        return;
                                                    }
                                                    this.bonjour = atomicReference;
                                                    if (wirelessHotspotManager3 != null) {
                                                        wirelessHotspotManager3.validateReady();
                                                        kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                                                    }
                                                    final java.util.concurrent.atomic.AtomicReference atomicReference2 = new java.util.concurrent.atomic.AtomicReference(null);
                                                    try {
                                                        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda76
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$117(atomicReference, this, i, r22, wirelessStartupDiagnostics3, FpLaunchRadioAp, atomicReference2);
                                                            }
                                                        };
                                                        FpLaunchRadioAp = this;
                                                        try {
                                                            java.lang.Thread thread = new java.lang.Thread(runnable, "carplay-bonjour-start");
                                                            thread.setDaemon(true);
                                                            thread.start();
                                                            try {
                                                                try {
                                                                    if (fpVerifyStaleRadioRun(i)) {
                                                                        try {
                                                                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                                                                            atomicReference.close();
                                                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                        } catch (java.lang.Throwable th2) {
                                                                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                                                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                                                                        }
                                                                        try {
                                                                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                                                            thread.join(2000L);
                                                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                            return;
                                                                        } catch (java.lang.Throwable th3) {
                                                                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                                                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                                                                            return;
                                                                        }
                                                                    }
                                                                    onStatus$default(FpLaunchRadioAp, com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingBluetooth.INSTANCE, null, 2, null);
                                                                    FpLaunchRadioAp.debugLog("wireless RFCOMM connecting address=" + bluetoothDeviceFpSelectRadioBtNode.getAddress() + " uuid=00000000-deca-fade-deca-deafdecacafe");
                                                                    try {
                                                                        synchronized (FpLaunchRadioAp.wirelessResourceLock) {
                                                                            if (fpVerifyStaleRadioRun(i)) {
                                                                                try {
                                                                                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                                                                                    atomicReference.close();
                                                                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                } catch (java.lang.Throwable th4) {
                                                                                    kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                                                                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                                                                                }
                                                                                return;
                                                                            }
                                                                            android.bluetooth.BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDeviceFpSelectRadioBtNode.createRfcommSocketToServiceRecord(java.util.UUID.fromString("00000000-deca-fade-deca-deafdecacafe"));
                                                                            FpLaunchRadioAp.bluetoothSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bluetoothSocketCreateRfcommSocketToServiceRecord, "synchronized(...)");
                                                                            FpLaunchRadioAp.fpTraceBtConnSnapshot(bluetoothDeviceFpSelectRadioBtNode, "before-connect");
                                                                            long jNanoTime = java.lang.System.nanoTime();
                                                                            try {
                                                                                java.lang.String address = bluetoothDeviceFpSelectRadioBtNode.getAddress();
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
                                                                                FpLaunchRadioAp.fpAttachBtPipe(bluetoothSocketCreateRfcommSocketToServiceRecord, address);
                                                                                try {
                                                                                    long jFpElapsedMs = FpLaunchRadioAp.fpElapsedMs(jNanoTime);
                                                                                    try {
                                                                                        kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                                                                                        obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(bluetoothSocketCreateRfcommSocketToServiceRecord.isConnected()));
                                                                                    } catch (java.lang.Throwable th5) {
                                                                                        kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                                                                                        obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
                                                                                    }
                                                                                    if (kotlin.Result.isFailure-impl(obj)) {
                                                                                        obj = null;
                                                                                    }
                                                                                    java.lang.Object obj5 = (java.lang.Boolean) obj;
                                                                                    if (obj5 == null) {
                                                                                        obj5 = "unknown";
                                                                                    }
                                                                                    FpLaunchRadioAp.connectionDiagnostic("Bluetooth connect completed elapsedMs=" + jFpElapsedMs + " socketReportedConnected=" + obj5);
                                                                                    try {
                                                                                        FpLaunchRadioAp.debugLog("wireless RFCOMM connected address=" + bluetoothDeviceFpSelectRadioBtNode.getAddress());
                                                                                        FpLaunchRadioAp.fpTraceBtConnSnapshot(bluetoothDeviceFpSelectRadioBtNode, "after-connect");
                                                                                        fpJoinBonjourStart(thread);
                                                                                        java.lang.Throwable th6 = (java.lang.Throwable) atomicReference2.get();
                                                                                        if (th6 != null) {
                                                                                            throw th6;
                                                                                        }
                                                                                        if (fpVerifyStaleRadioRun(i)) {
                                                                                            return;
                                                                                        }
                                                                                        java.lang.Object obj6 = FpLaunchRadioAp.wirelessResourceLock;
                                                                                        synchronized (obj6) {
                                                                                            try {
                                                                                                if (!fpVerifyStaleRadioRun(i)) {
                                                                                                    obj2 = obj6;
                                                                                                    try {
                                                                                                        com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream = new com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream(bluetoothSocketCreateRfcommSocketToServiceRecord, new com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$stream$1$1(FpLaunchRadioAp));
                                                                                                        FpLaunchRadioAp.bluetoothStream = bluetoothRfcommDuplexStream;
                                                                                                        try {
                                                                                                            if (FpLaunchRadioAp.bluetoothSocket == bluetoothSocketCreateRfcommSocketToServiceRecord) {
                                                                                                                FpLaunchRadioAp.bluetoothSocket = null;
                                                                                                            }
                                                                                                            if (com.shilapi.xcertplay.transport.BluetoothLinkCheck.INSTANCE.fpOpLooksUnreal(jFpElapsedMs, 0L)) {
                                                                                                                int i2 = i;
                                                                                                                com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink instantBluetoothLink = new com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink(i2, bluetoothDeviceFpSelectRadioBtNode, bluetoothRfcommDuplexStream, jFpElapsedMs);
                                                                                                                FpLaunchRadioAp.instantBluetoothLink = instantBluetoothLink;
                                                                                                                FpLaunchRadioAp.fpMonitorForUnrealBt(instantBluetoothLink);
                                                                                                                atomicReference = i2;
                                                                                                            } else {
                                                                                                                atomicReference = i;
                                                                                                            }
                                                                                                            com.shilapi.xcertplay.iap2.session.Iap2Session iap2SessionFpEnterRadio = com.shilapi.xcertplay.iap2.session.Iap2Session.INSTANCE.fpEnterRadio(bluetoothRfcommDuplexStream, "wireless-rfcomm", new com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$channel$1(FpLaunchRadioAp), new com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$channel$2(FpLaunchRadioAp));
                                                                                                            synchronized (FpLaunchRadioAp.wirelessResourceLock) {
                                                                                                                if (fpVerifyStaleRadioRun(i)) {
                                                                                                                    iap2SessionFpEnterRadio.close();
                                                                                                                } else {
                                                                                                                    FpLaunchRadioAp.csm = iap2SessionFpEnterRadio;
                                                                                                                    kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
                                                                                                                    FpLaunchRadioAp.debugLog("wireless iAP2 CSM channel opened over RFCOMM");
                                                                                                                    if (!fpVerifyStaleRadioRun(i)) {
                                                                                                                        com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification = new com.shilapi.xcertplay.transport.Iap2WirelessIdentification(strFpAccessoryBtMac, FpLaunchRadioAp.getSsid());
                                                                                                                        com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfigFpForRadioLink = com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.fpForRadioLink(FpLaunchRadioAp.config.getIdentification(), com.shilapi.xcertplay.transport.Iap2WirelessLinkRole.BLUETOOTH_BOOTSTRAP, iap2WirelessIdentification);
                                                                                                                        com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfigFpForRadioLink2 = com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.fpForRadioLink(FpLaunchRadioAp.config.getIdentification(), com.shilapi.xcertplay.transport.Iap2WirelessLinkRole.RUNTIME_TUNNEL, iap2WirelessIdentification);
                                                                                                                        java.lang.String ssid = FpLaunchRadioAp.getSsid();
                                                                                                                        java.lang.String passphrase = FpLaunchRadioAp.getPassphrase();
                                                                                                                        int channel2 = FpLaunchRadioAp.getChannel();
                                                                                                                        com.shilapi.xcertplay.transport.Iap2WirelessSecurity security = FpLaunchRadioAp.getSecurity();
                                                                                                                        java.util.List listDistinct = kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOf(inetAddress3), FpLaunchRadioAp.getHostAddresses()));
                                                                                                                        java.util.ArrayList arrayList3 = new java.util.ArrayList();
                                                                                                                        for (java.lang.Object obj7 : listDistinct) {
                                                                                                                            if (obj7 instanceof java.net.Inet4Address) {
                                                                                                                                arrayList3.add(obj7);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        java.util.ArrayList arrayList4 = arrayList3;
                                                                                                                        java.util.ArrayList arrayList5 = new java.util.ArrayList();
                                                                                                                        for (java.lang.Object obj8 : listDistinct) {
                                                                                                                            if (!(((java.net.InetAddress) obj8) instanceof java.net.Inet4Address)) {
                                                                                                                                arrayList5.add(obj8);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        java.util.List listPlus = kotlin.collections.CollectionsKt.plus(arrayList4, arrayList5);
                                                                                                                        java.util.ArrayList arrayList6 = new java.util.ArrayList();
                                                                                                                        java.util.Iterator it = listPlus.iterator();
                                                                                                                        while (it.hasNext()) {
                                                                                                                            java.lang.String hostAddress2 = ((java.net.InetAddress) it.next()).getHostAddress();
                                                                                                                            if (hostAddress2 == null || (strSubstringBefore$default = kotlin.text.StringsKt.substringBefore$default(hostAddress2, '%', (java.lang.String) null, 2, (java.lang.Object) null)) == null || kotlin.text.StringsKt.isBlank(strSubstringBefore$default)) {
                                                                                                                                strSubstringBefore$default = null;
                                                                                                                            }
                                                                                                                            if (strSubstringBefore$default != null) {
                                                                                                                                arrayList6.add(strSubstringBefore$default);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        java.util.List listDistinct2 = kotlin.collections.CollectionsKt.distinct(arrayList6);
                                                                                                                        if (listDistinct2.isEmpty()) {
                                                                                                                            listDistinct2 = kotlin.collections.CollectionsKt.listOf(strFpPeerAddrCopy);
                                                                                                                        }
                                                                                                                        com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint iap2WirelessCarPlayEndpoint = new com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint(ssid, passphrase, channel2, security, listDistinct2, iIntValue, str4, FpLaunchRadioAp.identity.getPublicKeyHex(), FpLaunchRadioAp.airPlayConfig.fpFetchOriginRev(), FpLaunchRadioAp.getAccessPointBssid());
                                                                                                                        FpLaunchRadioAp.wirelessRuntimeIdentification = iap2IdentificationConfigFpForRadioLink2;
                                                                                                                        FpLaunchRadioAp.wirelessAirPlayEndpoint = iap2WirelessCarPlayEndpoint;
                                                                                                                        FpLaunchRadioAp.debugLog("wireless endpoint addressCount=" + iap2WirelessCarPlayEndpoint.fpFetchIpAddresses().size() + " family=" + (inetAddress3 instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4) + " port=" + iap2WirelessCarPlayEndpoint.getAirPlayPort() + " channel=" + iap2WirelessCarPlayEndpoint.getChannel() + " security=" + iap2WirelessCarPlayEndpoint.getSecurity());
                                                                                                                        FpLaunchRadioAp.media.setIapTunnelHandler(new com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$16(FpLaunchRadioAp));
                                                                                                                        onStatus$default(FpLaunchRadioAp, com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningWireless.INSTANCE, null, 2, null);
                                                                                                                        FpLaunchRadioAp.debugLog("wireless Bluetooth iAP2 bootstrap starting location=false vehicleStatus=false");
                                                                                                                        if (wirelessHotspotManager3 != null) {
                                                                                                                            wirelessHotspotManager3.validateReady();
                                                                                                                            kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
                                                                                                                        }
                                                                                                                        com.shilapi.xcertplay.transport.Iap2WirelessControlResult iap2WirelessControlResultRun = new com.shilapi.xcertplay.transport.Iap2WirelessControlClient(iap2SessionFpEnterRadio, new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient(client, false ? 1 : 0, 2, null)).run(iap2IdentificationConfigFpForRadioLink, iap2WirelessCarPlayEndpoint, (56 & 4) != 0 ? 60000L : FpLaunchRadioAp.fpControlLoopDeadlineMs(), (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? null : null, (56 & 32) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda0
                                                                                                                            public final java.lang.Object invoke() {
                                                                                                                                return kotlin.Unit.INSTANCE;
                                                                                                                            }
                                                                                                                        } : null, (56 & 64) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda1
                                                                                                                            public final java.lang.Object invoke() {
                                                                                                                                return kotlin.Unit.INSTANCE;
                                                                                                                            }
                                                                                                                        } : new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda77
                                                                                                                            public final java.lang.Object invoke() {
                                                                                                                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$137(wirelessHotspotManager3);
                                                                                                                            }
                                                                                                                        }, (56 & 128) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda2
                                                                                                                            public final java.lang.Object invoke(java.lang.Object obj9) {
                                                                                                                                return com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$2((com.shilapi.xcertplay.transport.Iap2StartSessionSent) obj9);
                                                                                                                            }
                                                                                                                        } : new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda78
                                                                                                                            public final java.lang.Object invoke(java.lang.Object obj9) {
                                                                                                                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$138(firstTcpWatchdog, (com.shilapi.xcertplay.transport.Iap2StartSessionSent) obj9);
                                                                                                                            }
                                                                                                                        }, (56 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda3
                                                                                                                            public final java.lang.Object invoke(java.lang.Object obj9) {
                                                                                                                                return com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$3((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj9);
                                                                                                                            }
                                                                                                                        } : new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda79
                                                                                                                            public final java.lang.Object invoke(java.lang.Object obj9) {
                                                                                                                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$139(this.f$0, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj9);
                                                                                                                            }
                                                                                                                        }, (56 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda4
                                                                                                                            public final java.lang.Object invoke() {
                                                                                                                                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$4());
                                                                                                                            }
                                                                                                                        } : new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda80
                                                                                                                            public final java.lang.Object invoke() {
                                                                                                                                return java.lang.Boolean.valueOf(this.f$0.fpKeepBtControlAlive(atomicReference));
                                                                                                                            }
                                                                                                                        }, (56 & 1024) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda5
                                                                                                                            public final java.lang.Object invoke(java.lang.Object obj9) {
                                                                                                                                return com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$5((java.lang.String) obj9);
                                                                                                                            }
                                                                                                                        } : new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda81
                                                                                                                            public final java.lang.Object invoke(java.lang.Object obj9) {
                                                                                                                                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$141(wirelessStartupDiagnostics3, FpLaunchRadioAp, (java.lang.String) obj9);
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (!fpVerifyStaleRadioRun(i)) {
                                                                                                                            int i3 = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$1[iap2WirelessControlResultRun.getTerminal().ordinal()];
                                                                                                                            if (i3 == 1) {
                                                                                                                                FpLaunchRadioAp.debugLog("wireless RFCOMM EOF: iap2State=" + iap2WirelessControlResultRun.getStage() + " wirelessCarPlayAvailable=" + iap2WirelessControlResultRun.fpFetchRadioAutoStreamAvailableSeen() + " transportIdentifier=" + iap2WirelessControlResultRun.fpFetchLinkAlertSeen() + " carPlayStartSessions=" + iap2WirelessControlResultRun.fpFetchAutoStreamLaunchSessionsSent() + " postTransportConfigs=" + iap2WirelessControlResultRun.fpFetchEnqueueLinkWiFiConfigurationsSent() + " handoffRequested=" + FpLaunchRadioAp.wirelessHandoffRequested.get() + " tunnelReady=" + FpLaunchRadioAp.wirelessTunnelReady.get() + " wirelessActive=" + FpLaunchRadioAp.wirelessActiveReported.get());
                                                                                                                                if (!FpLaunchRadioAp.wirelessActiveReported.get()) {
                                                                                                                                    if (!com.shilapi.xcertplay.orchestration.CarPlayControllerKt.fpVerifyRadioHandoffInProgress(FpLaunchRadioAp.wirelessHandoffRequested.get(), FpLaunchRadioAp.wirelessTunnelChannel != null, FpLaunchRadioAp.activeSession != null)) {
                                                                                                                                        throw new java.io.IOException("Wireless CarPlay control channel closed before tunnel iAP2 ready");
                                                                                                                                    }
                                                                                                                                    FpLaunchRadioAp.debugLog("wireless Bluetooth bootstrap closed during handoff; keeping the Wi-Fi AirPlay tunnel alive");
                                                                                                                                }
                                                                                                                                kotlin.Unit unit8 = kotlin.Unit.INSTANCE;
                                                                                                                            } else {
                                                                                                                                if (i3 != 2) {
                                                                                                                                    throw new kotlin.NoWhenBranchMatchedException();
                                                                                                                                }
                                                                                                                                if (!FpLaunchRadioAp.wirelessActiveReported.get()) {
                                                                                                                                    onStatus$default(FpLaunchRadioAp, com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded.INSTANCE, null, 2, null);
                                                                                                                                }
                                                                                                                                kotlin.Unit unit9 = kotlin.Unit.INSTANCE;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            return;
                                                                                                        } catch (java.lang.Throwable th7) {
                                                                                                            th = th7;
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (java.lang.Throwable th8) {
                                                                                                        try {
                                                                                                            if (FpLaunchRadioAp.bluetoothSocket == bluetoothSocketCreateRfcommSocketToServiceRecord) {
                                                                                                                FpLaunchRadioAp.bluetoothSocket = null;
                                                                                                            }
                                                                                                            throw th8;
                                                                                                        } catch (java.lang.Throwable th9) {
                                                                                                            th = th9;
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } catch (java.lang.Throwable th10) {
                                                                                                th = th10;
                                                                                                obj2 = obj6;
                                                                                            }
                                                                                        }
                                                                                        return;
                                                                                    } catch (java.lang.Throwable th11) {
                                                                                        th = th11;
                                                                                        atomicReference = i;
                                                                                        th = th;
                                                                                        atomicReference = atomicReference;
                                                                                        r18 = atomicReference;
                                                                                        kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                                                                                        r18.close();
                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                        kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                                                                                        thread.join(2000L);
                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                        throw th;
                                                                                    }
                                                                                } catch (java.lang.Throwable th12) {
                                                                                    th = th12;
                                                                                    FpLaunchRadioAp.connectionDiagnostic("Bluetooth connect failed elapsedMs=" + FpLaunchRadioAp.fpElapsedMs(jNanoTime) + " failureClass=" + FpLaunchRadioAp.fpDiagFailureClass(th));
                                                                                    FpLaunchRadioAp.fpTraceBtConnSnapshot(bluetoothDeviceFpSelectRadioBtNode, "after-failure");
                                                                                    throw th;
                                                                                }
                                                                            } catch (java.lang.Throwable th13) {
                                                                                th = th13;
                                                                            }
                                                                        }
                                                                    } catch (java.lang.Throwable th14) {
                                                                        th = th14;
                                                                        th = th;
                                                                        atomicReference = atomicReference;
                                                                        r18 = atomicReference;
                                                                        kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                                                                        r18.close();
                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                        kotlin.Result.Companion companion12 = kotlin.Result.Companion;
                                                                        thread.join(2000L);
                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                        throw th;
                                                                    }
                                                                } catch (java.lang.Throwable th15) {
                                                                    th = th15;
                                                                    r18 = atomicReference;
                                                                    atomicReference = i;
                                                                }
                                                            } catch (java.lang.Throwable th16) {
                                                                th = th16;
                                                            }
                                                            atomicReference = i;
                                                            th = th;
                                                            atomicReference = atomicReference;
                                                            r18 = atomicReference;
                                                            try {
                                                                kotlin.Result.Companion companion13 = kotlin.Result.Companion;
                                                                r18.close();
                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                            } catch (java.lang.Throwable th17) {
                                                                kotlin.Result.Companion companion14 = kotlin.Result.Companion;
                                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th17));
                                                            }
                                                            try {
                                                                kotlin.Result.Companion companion15 = kotlin.Result.Companion;
                                                                thread.join(2000L);
                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                throw th;
                                                            } catch (java.lang.Throwable th18) {
                                                                kotlin.Result.Companion companion16 = kotlin.Result.Companion;
                                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th18));
                                                                throw th;
                                                            }
                                                        } catch (java.lang.Throwable th19) {
                                                            th = th19;
                                                            atomicReference = i;
                                                        }
                                                    } catch (java.lang.Throwable th20) {
                                                        th = th20;
                                                        FpLaunchRadioAp = this;
                                                        atomicReference = i;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (java.lang.Throwable th21) {
                                    th = th21;
                                    FpLaunchRadioAp = this;
                                    atomicReference = i;
                                }
                            } catch (java.lang.Throwable th22) {
                                th = th22;
                                atomicReference = i;
                                FpLaunchRadioAp = this;
                            }
                        }
                    }
                } catch (java.lang.Throwable th23) {
                    th = th23;
                }
                if (fpVerifyStaleRadioRun(i)) {
                    return;
                }
                if (FpLaunchRadioAp.wirelessActiveReported.get() && !(th instanceof java.lang.Error)) {
                    FpLaunchRadioAp.debugLog("wireless RFCOMM control ended after tunnel handoff: " + th.getMessage());
                    return;
                }
                FpLaunchRadioAp.debugLog("wireless bring-up failed", th);
                if (th instanceof java.lang.Error) {
                    throw th;
                }
                com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink instantBluetoothLink2 = FpLaunchRadioAp.instantBluetoothLink;
                if (instantBluetoothLink2 == null) {
                    wirelessStartupExceptionFpUnrealBtFailure = null;
                } else {
                    if (instantBluetoothLink2.getGeneration() != atomicReference) {
                        instantBluetoothLink2 = null;
                    }
                    if (instantBluetoothLink2 != null) {
                        wirelessStartupExceptionFpUnrealBtFailure = FpLaunchRadioAp.fpUnrealBtFailure(instantBluetoothLink2, "failure");
                    } else {
                        wirelessStartupExceptionFpUnrealBtFailure = null;
                    }
                }
                if (wirelessStartupExceptionFpUnrealBtFailure != null) {
                    th = wirelessStartupExceptionFpUnrealBtFailure;
                }
                FpLaunchRadioAp.fail(th, java.lang.Integer.valueOf((int) atomicReference));
                closeWirelessStack$default(FpLaunchRadioAp, null, java.lang.Integer.valueOf((int) atomicReference), 1, null);
            }
        } catch (java.lang.Throwable th24) {
            th = th24;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.jvm.functions.Function0 runWireless$lambda$96(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, long j, final kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "action");
        final java.util.concurrent.ScheduledFuture<?> scheduledFutureSchedule = carPlayController.startupTimer.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        }, j, java.util.concurrent.TimeUnit.MILLISECONDS);
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda36
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$96$lambda$95(scheduledFutureSchedule);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$96$lambda$95(java.util.concurrent.ScheduledFuture scheduledFuture) {
        scheduledFuture.cancel(false);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$99(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final int i) {
        if (!carPlayController.closed && i == carPlayController.wirelessGeneration.get()) {
            carPlayController.fpFlipRadioAddrFamily(i);
            carPlayController.fail(new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.FIRST_TCP_TIMEOUT, "No AirPlay TCP after CarPlay StartSession", null, 4, null), java.lang.Integer.valueOf(i));
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda40
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.runWireless$lambda$99$lambda$97(this.f$0, i);
                }
            }, "diplay-startup-cleanup");
            thread.setDaemon(true);
            thread.start();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runWireless$lambda$99$lambda$97(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        closeWirelessStack$default(carPlayController, null, java.lang.Integer.valueOf(i), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$100(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.debugLog("wireless startup generation=" + i + " listener=" + airPlayListenerIdentity.getId() + " " + str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$102(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
        if (!carPlayController.fpVerifyStaleRadioRun(i) && wirelessHotspotManager != null) {
            wirelessHotspotManager.onCarPlayConfirmed();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.List runWireless$lambda$103(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfo) {
        return carPlayController.fpApCandidates(wirelessHotspotInfo, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$105(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        if (!carPlayController.fpVerifyStaleRadioRun(i)) {
            carPlayController.debugLog(str);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String runWireless$lambda$108(com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfo, com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager, java.util.concurrent.atomic.AtomicReference atomicReference, com.shilapi.xcertplay.network.WirelessReceiveDiagnostics wirelessReceiveDiagnostics) {
        java.lang.String strConnectionDiagnosticSnapshot;
        java.lang.String strFpDiagSnapshot;
        java.lang.String strSnapshot = com.shilapi.xcertplay.network.WirelessInterfaceDiagnostics.INSTANCE.snapshot(wirelessHotspotInfo.getInterfaceName());
        if (wirelessHotspotManager == null || (strConnectionDiagnosticSnapshot = wirelessHotspotManager.connectionDiagnosticSnapshot()) == null) {
            strConnectionDiagnosticSnapshot = "association=unknown";
        }
        com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour = (com.shilapi.xcertplay.network.CarPlayBonjour) atomicReference.get();
        if (carPlayBonjour == null || (strFpDiagSnapshot = carPlayBonjour.fpDiagSnapshot()) == null) {
            strFpDiagSnapshot = "bonjour=not_started";
        }
        return strSnapshot + " " + strConnectionDiagnosticSnapshot + " " + strFpDiagSnapshot + "\n" + wirelessReceiveDiagnostics.snapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$109(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        if (!carPlayController.fpVerifyStaleRadioRun(i)) {
            carPlayController.debugLog(str);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit runWireless$lambda$113(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.network.CarPlayBonjourEvent carPlayBonjourEvent) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayBonjourEvent, "event");
        carPlayController.debugLog("wireless bonjour: " + com.shilapi.xcertplay.network.CarPlayBonjourKt.diagnosticSummary(carPlayBonjourEvent));
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runWireless$lambda$117(com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, java.util.concurrent.atomic.AtomicReference atomicReference, com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics, com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfo, java.util.concurrent.atomic.AtomicReference atomicReference2) {
        try {
            carPlayBonjour.start();
            if (carPlayController.fpVerifyStaleRadioRun(i)) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    carPlayBonjour.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    return;
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    return;
                }
            }
            atomicReference.set(carPlayBonjour);
            wirelessStartupDiagnostics.start();
            java.lang.String interfaceName = wirelessHotspotInfo.getInterfaceName();
            if (interfaceName == null) {
                interfaceName = "unknown";
            }
            carPlayController.debugLog("wireless Bonjour services started mode=interface iface=" + interfaceName);
        } catch (java.lang.Throwable th2) {
            atomicReference2.set(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$137(com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
        if (wirelessHotspotManager != null) {
            wirelessHotspotManager.validateReady();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$138(com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog, com.shilapi.xcertplay.transport.Iap2StartSessionSent iap2StartSessionSent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2StartSessionSent, com.shilapi.xcertplay.AppLocale.ITALIAN);
        firstTcpWatchdog.fpLaunchSessSent(iap2StartSessionSent.fpFetchSentAtNanos());
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$139(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.fpOnCourseSlice("BT", iap2Frame);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runWireless$lambda$141(com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        wirelessStartupDiagnostics.fpOpControlProgress(str);
        carPlayController.debugLog(str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean startWirelessTunnelControl(com.shilapi.xcertplay.transport.BlockingDuplexByteStream stream) {
        final com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint iap2WirelessCarPlayEndpoint;
        final com.shilapi.xcertplay.mfi.MfiAuthenticator client;
        final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController;
        if (this.closed || this.config.getTransport() != com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS) {
            return false;
        }
        final com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig = this.wirelessRuntimeIdentification;
        if (iap2IdentificationConfig == null || (iap2WirelessCarPlayEndpoint = this.wirelessAirPlayEndpoint) == null) {
            return false;
        }
        com.shilapi.xcertplay.orchestration.MfiSession mfiSession = this.mfiSession;
        if (mfiSession == null || (client = mfiSession.getClient()) == null) {
            return false;
        }
        debugLog("wireless type-130 tunnel data stream accepted");
        try {
            final com.shilapi.xcertplay.iap2.session.Iap2Session iap2SessionFpEnterTunnel = com.shilapi.xcertplay.iap2.session.Iap2Session.INSTANCE.fpEnterTunnel(stream, "wireless-tunnel", new com.shilapi.xcertplay.orchestration.CarPlayController$startWirelessTunnelControl$channel$1(this), new com.shilapi.xcertplay.orchestration.CarPlayController$startWirelessTunnelControl$channel$2(this));
            this.wirelessTunnelChannel = iap2SessionFpEnterTunnel;
            final int i = this.wirelessGeneration.get();
            debugLog("wireless iAP2 runtime tunnel control starting location=" + iap2IdentificationConfig.fpFetchGeoInformationEnabled() + " vehicleStatus=" + iap2IdentificationConfig.fpFetchCarStateEnabled());
            try {
                carPlayController = this;
                try {
                    this.tunnelExecutor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda101
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessTunnelControl$lambda$148(iap2SessionFpEnterTunnel, client, iap2IdentificationConfig, iap2WirelessCarPlayEndpoint, carPlayController, i);
                        }
                    });
                    return true;
                } catch (java.lang.Throwable th) {
                    th = th;
                    java.lang.Throwable th2 = th;
                    if (carPlayController.wirelessTunnelChannel == iap2SessionFpEnterTunnel) {
                        carPlayController.wirelessTunnelChannel = null;
                    }
                    fpShutBestEffort("tunneled iAP2 link", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda102
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessTunnelControl$lambda$149(iap2SessionFpEnterTunnel);
                        }
                    });
                    debugLog("iAP2 tunnel executor rejected the link", th2);
                    return false;
                }
            } catch (java.lang.Throwable th3) {
                th = th3;
                carPlayController = this;
            }
        } catch (java.lang.Throwable th4) {
            debugLog("Could not open the tunneled iAP2 link", th4);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWirelessTunnelControl$lambda$148(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint iap2WirelessCarPlayEndpoint, final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final int i) {
        try {
            com.shilapi.xcertplay.transport.Iap2WirelessControlClient iap2WirelessControlClient = new com.shilapi.xcertplay.transport.Iap2WirelessControlClient(iap2Session, new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient(mfiAuthenticator, 0, 2, null));
            iap2WirelessControlClient.setRuntimeTunnel$shared(true);
            com.shilapi.xcertplay.transport.Iap2WirelessControlResult iap2WirelessControlResultRun = iap2WirelessControlClient.run(iap2IdentificationConfig, iap2WirelessCarPlayEndpoint, (56 & 4) != 0 ? 60000L : Long.MAX_VALUE, (56 & 8) != 0 ? null : carPlayController.locationProvider, (56 & 16) != 0 ? null : carPlayController.vehicleStatusProvider, (56 & 32) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return kotlin.Unit.INSTANCE;
                }
            } : new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda9
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessTunnelControl$lambda$148$lambda$145(this.f$0, i);
                }
            }, (56 & 64) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return kotlin.Unit.INSTANCE;
                }
            } : null, (56 & 128) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj9) {
                    return com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$2((com.shilapi.xcertplay.transport.Iap2StartSessionSent) obj9);
                }
            } : null, (56 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda3
                public final java.lang.Object invoke(java.lang.Object obj9) {
                    return com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$3((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj9);
                }
            } : new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda10
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessTunnelControl$lambda$148$lambda$146(this.f$0, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                }
            }, (56 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda4
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$4());
                }
            } : null, (56 & 1024) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$$ExternalSyntheticLambda5
                public final java.lang.Object invoke(java.lang.Object obj9) {
                    return com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$lambda$5((java.lang.String) obj9);
                }
            } : new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda11
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessTunnelControl$lambda$148$lambda$147(this.f$0, (java.lang.String) obj);
                }
            });
            if (!carPlayController.closed && i == carPlayController.wirelessGeneration.get()) {
                int i2 = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$1[iap2WirelessControlResultRun.getTerminal().ordinal()];
                if (i2 == 1) {
                    onStatus$default(carPlayController, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed("Wireless iAP2 tunnel closed", false, null, null, 14, null), null, 2, null);
                } else {
                    if (i2 != 2) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                    onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded.INSTANCE, null, 2, null);
                }
                if (carPlayController.wirelessTunnelChannel == iap2Session) {
                    carPlayController.wirelessTunnelChannel = null;
                    return;
                }
                return;
            }
            if (carPlayController.wirelessTunnelChannel == iap2Session) {
                carPlayController.wirelessTunnelChannel = null;
            }
        } catch (java.lang.Throwable th) {
            try {
                if (!carPlayController.closed && i == carPlayController.wirelessGeneration.get()) {
                    carPlayController.debugLog("tunneled iAP2 control failed", th);
                    java.lang.String message = th.getMessage();
                    if (message == null) {
                        message = th.getClass().getSimpleName();
                    }
                    java.lang.String str = message;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(str);
                    onStatus$default(carPlayController, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed(str, false, null, null, 14, null), null, 2, null);
                }
            } finally {
                if (carPlayController.wirelessTunnelChannel == iap2Session) {
                    carPlayController.wirelessTunnelChannel = null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessTunnelControl$lambda$148$lambda$145(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        carPlayController.fpOnRadioTunnelPrimed(i);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessTunnelControl$lambda$148$lambda$146(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.fpOnCourseSlice("Wi-Fi", iap2Frame);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessTunnelControl$lambda$148$lambda$147(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        carPlayController.debugLog("iAP tunnel " + str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessTunnelControl$lambda$149(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session) {
        iap2Session.close();
        return kotlin.Unit.INSTANCE;
    }

    private final com.shilapi.xcertplay.airplay.AirPlaySessionListener fpRadioSessSink(final int i, final com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog) {
        return new com.shilapi.xcertplay.airplay.AirPlaySessionListener() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$wirelessSessionListener$1
            private final /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayController$sessionListener$1 $$delegate_0;
            private com.shilapi.xcertplay.airplay.AirPlaySession reportedFrameSession;

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public boolean getWantsTrace() {
                return this.$$delegate_0.getWantsTrace();
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onCommand(com.shilapi.xcertplay.airplay.AirPlaySession session, java.lang.String type, java.util.Map<java.lang.String, ? extends java.lang.Object> params) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
                this.$$delegate_0.onCommand(session, type, params);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onCornerMask(com.shilapi.xcertplay.airplay.AirPlaySession session, byte[] png, int displayWidth) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(png, "png");
                this.$$delegate_0.onCornerMask(session, png, displayWidth);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onDeviceInfo(com.shilapi.xcertplay.airplay.AirPlaySession session, com.shilapi.xcertplay.airplay.AirPlayDeviceInfo info) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
                this.$$delegate_0.onDeviceInfo(session, info);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onHostUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                this.$$delegate_0.onHostUiRequested(session);
            }

            {
                this.$$delegate_0 = this.this$0.sessionListener;
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onTcpAccepted(com.shilapi.xcertplay.airplay.AirPlayTcpAccepted event) {
                com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
                if (this.this$0.fpVerifyStaleRadioRun(i) || !firstTcpWatchdog.accepted(event) || (wirelessStartupDiagnostics = this.this$0.wirelessDiagnostics) == null) {
                    return;
                }
                wirelessStartupDiagnostics.fpConnAccepted();
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onTransportError(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                if (this.this$0.fpVerifyStaleRadioRun(i)) {
                    return;
                }
                firstTcpWatchdog.terminate();
                this.this$0.sessionListener.onTransportError(message);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onSessionActive(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                if (this.this$0.fpVerifyStaleRadioRun(i) || !firstTcpWatchdog.fpSessEstablished()) {
                    return;
                }
                com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics = this.this$0.wirelessDiagnostics;
                if (wirelessStartupDiagnostics != null) {
                    wirelessStartupDiagnostics.sessionActive();
                    wirelessStartupDiagnostics.close();
                }
                this.this$0.wirelessConnectionProof.fpOpActivate(i, session);
                this.this$0.sessionListener.onSessionActive(session);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onSessionEnded(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                if (this.this$0.fpVerifyStaleRadioRun(i)) {
                    return;
                }
                this.this$0.wirelessConnectionProof.end(i, session);
                this.this$0.sessionListener.onSessionEnded(session);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onVideoFrameRendered(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                boolean z;
                com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                if (!this.this$0.fpVerifyStaleRadioRun(i) && this.this$0.activeSession == session && firstTcpWatchdog.fpSessEstablished()) {
                    this.this$0.wirelessConnectionProof.fpOpRendered(i, session);
                    synchronized (this) {
                        if (this.reportedFrameSession == session) {
                            z = false;
                        } else {
                            this.reportedFrameSession = session;
                            z = true;
                        }
                    }
                    if (!z || (airPlaySessionListener = this.this$0.uiListener) == null) {
                        return;
                    }
                    airPlaySessionListener.onVideoFrameRendered(session);
                }
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onDebugLog(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                if (!this.this$0.fpVerifyStaleRadioRun(i) || kotlin.text.StringsKt.startsWith$default(message, "Media probe summary:", false, 2, (java.lang.Object) null)) {
                    this.this$0.sessionListener.onDebugLog(message);
                }
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onRemoteControlMessage(com.shilapi.xcertplay.airplay.AirPlaySession session, long streamId, java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                this.this$0.sessionListener.onRemoteControlMessage(session, streamId, message);
            }

            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
            public void onVideoPlaybackUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                this.this$0.sessionListener.onVideoPlaybackUiRequested(session);
            }
        };
    }

    private final void fpOnRadioTunnelPrimed(int i) {
        synchronized (this.wirelessResourceLock) {
            if (!this.closed && this.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && i == this.wirelessGeneration.get() && !this.wirelessFailureReported.get()) {
                this.wirelessTunnelReady.set(true);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                this.wirelessConnectionProof.fpOpAuthenticated(i);
                debugLog("wireless iAP2 tunnel ready; handoffRequested=" + this.wirelessHandoffRequested.get());
                fpMaybeCompleteRadioHandoff();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpMaybeCompleteRadioHandoff() {
        synchronized (this.wirelessResourceLock) {
            if (!this.closed && this.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && !this.wirelessFailureReported.get() && this.wirelessHandoffRequested.get() && this.wirelessTunnelReady.get()) {
                boolean zCompareAndSet = this.wirelessActiveReported.compareAndSet(false, true);
                boolean zCompareAndSet2 = this.wirelessHandoffFellBack.compareAndSet(true, false);
                if (zCompareAndSet || zCompareAndSet2) {
                    final int i = this.wirelessGeneration.get();
                    java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda110
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.orchestration.CarPlayController.maybeCompleteWirelessHandoff$lambda$156(this.f$0, i);
                        }
                    }, "xcertplay-wireless-handoff");
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeCompleteWirelessHandoff$lambda$156(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final int i) {
        synchronized (carPlayController.wirelessResourceLock) {
            if (!carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && i == carPlayController.wirelessGeneration.get() && !carPlayController.wirelessFailureReported.get() && carPlayController.wirelessTunnelReady.get()) {
                carPlayController.debugLog("wireless handoff ready; closing Bluetooth bootstrap transport");
                carPlayController.fpShutBtBootstrapLink();
                if (carPlayController.airPlayConfig.fpFetchSuspendSoundOut()) {
                    carPlayController.debugLog("wireless CarPlay Bluetooth handoff skipped: car Bluetooth audio enabled");
                } else {
                    android.bluetooth.BluetoothDevice bluetoothDevice = carPlayController.wirelessBluetoothTarget;
                    if (bluetoothDevice != null) {
                        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff = carPlayController.bluetoothMediaHandoff;
                        if (carPlayBluetoothMediaHandoff != null) {
                            carPlayBluetoothMediaHandoff.close();
                        }
                        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion companion = com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.INSTANCE;
                        android.content.Context context = carPlayController.appContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
                        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoffCreate$default = com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion.create$default(companion, context, bluetoothDevice, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda99
                            public final java.lang.Object invoke() {
                                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.CarPlayController.maybeCompleteWirelessHandoff$lambda$156$lambda$155$lambda$154$lambda$152(this.f$0, i));
                            }
                        }, new com.shilapi.xcertplay.orchestration.CarPlayController$maybeCompleteWirelessHandoff$1$1$1$2(carPlayController), null, 16, null);
                        carPlayBluetoothMediaHandoffCreate$default.start();
                        carPlayController.bluetoothMediaHandoff = carPlayBluetoothMediaHandoffCreate$default;
                    }
                }
                carPlayController.onStatus(com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActive.INSTANCE, java.lang.Integer.valueOf(i));
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean maybeCompleteWirelessHandoff$lambda$156$lambda$155$lambda$154$lambda$152(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        return !carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && carPlayController.activeSession != null && i == carPlayController.wirelessGeneration.get() && carPlayController.wirelessTunnelReady.get() && carPlayController.wirelessActiveReported.get() && !carPlayController.wirelessFailureReported.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpKeepBtControlAlive(int i) {
        boolean z;
        synchronized (this.wirelessResourceLock) {
            z = !this.closed && this.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && i == this.wirelessGeneration.get() && !this.wirelessFailureReported.get() && this.activeSession != null && this.wirelessConnectionProof.fpHoldsRenderedSlice(i);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpArmRadioHandoffWatchdog(final int i) {
        this.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda98
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.armWirelessHandoffWatchdog$lambda$161(this.f$0, i);
            }
        }, 45000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void armWirelessHandoffWatchdog$lambda$161(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final int i) {
        if (!carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && i == carPlayController.wirelessGeneration.get() && carPlayController.wirelessHandoffRequested.get() && !carPlayController.wirelessActiveReported.get()) {
            carPlayController.debugLog("wireless handoff timed out waiting for tunnel iAP2 readiness");
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda41
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpProcessRadioHandoffDeadline(i);
                }
            }, "xcertplay-wireless-handoff-timeout");
            thread.setDaemon(true);
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpProcessRadioHandoffDeadline(int i) {
        synchronized (this.wirelessResourceLock) {
            if (!this.closed && this.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS && i == this.wirelessGeneration.get() && !this.wirelessFailureReported.get() && this.wirelessHandoffRequested.get() && !this.wirelessActiveReported.get() && !this.wirelessTunnelReady.get()) {
                if (this.activeSession != null && this.wirelessConnectionProof.fpHoldsRenderedSlice(i)) {
                    if (this.wirelessActiveReported.compareAndSet(false, true)) {
                        this.wirelessHandoffFellBack.set(true);
                        debugLog("wireless handoff fallback after rendered video; tunnel iAP2 unavailable; preserving AirPlay and keeping the Bluetooth bootstrap for iAP2 control");
                        onStatus(com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActiveFallback.INSTANCE, java.lang.Integer.valueOf(i));
                    }
                } else {
                    closeWirelessStack$default(this, null, java.lang.Integer.valueOf(i), 1, null);
                    fail(new java.io.IOException("Wireless CarPlay handoff timed out waiting for tunnel iAP2"), java.lang.Integer.valueOf(i));
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long fpBtSuspendWaitMs(android.content.SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("bt_suspend_delay_seconds", 10);
        if (i == 5) {
            return 5000L;
        }
        if (i != 15) {
            return i != 30 ? 10000L : 30000L;
        }
        return 15000L;
    }

    private final void fpShutBtBootstrapLink() {
        final com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session = this.csm;
        this.csm = null;
        if (iap2Session != null) {
            fpShutBestEffort("wireless CSM", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda5
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.closeBluetoothBootstrapTransport$lambda$163(iap2Session);
                }
            });
        }
        final com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream = this.bluetoothStream;
        this.bluetoothStream = null;
        if (bluetoothRfcommDuplexStream != null) {
            fpShutBestEffort("wireless RFCOMM stream", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda6
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.closeBluetoothBootstrapTransport$lambda$164(bluetoothRfcommDuplexStream);
                }
            });
        }
        final android.bluetooth.BluetoothSocket bluetoothSocket = this.bluetoothSocket;
        this.bluetoothSocket = null;
        if (bluetoothSocket != null) {
            fpShutBestEffort("wireless Bluetooth socket", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda7
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.closeBluetoothBootstrapTransport$lambda$165(bluetoothSocket);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeBluetoothBootstrapTransport$lambda$163(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session) {
        iap2Session.close();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeBluetoothBootstrapTransport$lambda$164(com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream) throws java.io.IOException {
        bluetoothRfcommDuplexStream.close();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeBluetoothBootstrapTransport$lambda$165(android.bluetooth.BluetoothSocket bluetoothSocket) throws java.io.IOException {
        bluetoothSocket.close();
        return kotlin.Unit.INSTANCE;
    }

    private final void fpLaunchHandset() {
        this.diagnosticRun.incrementAndGet();
        this.availabilityPollGeneration.incrementAndGet();
        this.permissionPollGeneration++;
        this.usbAdbGrantAttempts.clear();
        this.pendingUsbAdbGrants.clear();
        this.adbUsbGrantUnavailable = processAdbUsbGrantUnavailable.get();
        this.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.IPHONE;
        this.reenumerationAttempts = 0;
        this.iphoneWaitStartedAt = null;
        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringIphone.INSTANCE, null, 2, null);
        checkIphoneAvailability();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIphoneAvailability() {
        java.lang.Object obj;
        long jLongValue;
        com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed iphoneNotListed;
        if (this.closed || this.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.IPHONE) {
            return;
        }
        android.hardware.usb.UsbDevice usbDevice = (android.hardware.usb.UsbDevice) kotlin.collections.CollectionsKt.firstOrNull(fpFetchHandsetPeer().fpOpDiscover());
        if (usbDevice == null) {
            fpDigestHandsetMissing();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            java.lang.Long l = this.iphoneWaitStartedAt;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                this.iphoneWaitStartedAt = java.lang.Long.valueOf(jElapsedRealtime);
                jLongValue = jElapsedRealtime;
            }
            if (jElapsedRealtime - jLongValue < com.shilapi.xcertplay.CarPlayHostActivity.DIRECT_VIDEO_PARK_MILLIS) {
                iphoneNotListed = com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForIphone.INSTANCE;
            } else {
                iphoneNotListed = new com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed(fpFetchHandsetPeer().fpListsNonHubNode());
            }
            onStatus$default(this, iphoneNotListed, null, 2, null);
            fpQueueAvailabilitySample(com.shilapi.xcertplay.orchestration.CarPlayController.Phase.IPHONE, new com.shilapi.xcertplay.orchestration.CarPlayController.C00021(this));
            return;
        }
        this.lastIphoneListing = null;
        java.lang.String string = java.lang.Integer.toString(usbDevice.getVendorId(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String string2 = java.lang.Integer.toString(usbDevice.getProductId(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        debugLog("wired iPhone discovered vid=0x" + string + " pid=0x" + string2);
        this.availabilityPollGeneration.incrementAndGet();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(fpRequireBusMgr().hasPermission(usbDevice)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((java.lang.Boolean) obj).booleanValue()) {
            fpReqHandsetGrant(usbDevice);
        } else {
            fpAwaitBaseGrantThenReqHandsetGrant(usbDevice);
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.CarPlayController$checkIphoneAvailability$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00021 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
        C00021(java.lang.Object obj) {
            super(0, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "checkIphoneAvailability", "checkIphoneAvailability()V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m697invoke();
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m697invoke() {
            ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).checkIphoneAvailability();
        }
    }

    private final void fpDigestHandsetMissing() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
            obj = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.joinToString$default(fpFetchHandsetPeer().fpOpListedDevices(), ", ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
            obj = "unavailable";
        }
        java.lang.String str = (java.lang.String) obj;
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, this.lastIphoneListing)) {
            return;
        }
        this.lastIphoneListing = str;
        debugLog("wired iPhone not listed by Android; USB devices=[" + str + "]");
    }

    private final void fpReqHandsetGrant(final android.hardware.usb.UsbDevice usbDevice) {
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda113
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.doRequestIphonePermission$default(this.f$0, usbDevice, false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void doRequestIphonePermission$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, android.hardware.usb.UsbDevice usbDevice, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        carPlayController.fpDoReqHandsetGrant(usbDevice, z);
    }

    private final void fpDoReqHandsetGrant(android.hardware.usb.UsbDevice usbDevice, boolean z) {
        if (this.closed || this.pendingUsbAdbGrants.contains(fpBusDbgGrantTok(usbDevice))) {
            return;
        }
        try {
            if (fpRequireBusMgr().hasPermission(usbDevice)) {
                com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE.clearInFlightPermission$shared(fpRequireBusMgr(), usbDevice.getDeviceName());
                debugLog("wired iPhone USB permission already granted");
                this.permissionGrant.set(false);
                onIphonePermission(new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted(usbDevice));
                return;
            }
            if (z && android.os.Build.VERSION.SDK_INT >= 29 && !this.adbUsbGrantUnavailable && com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.supported$default(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE, 0, 1, null)) {
                this.permissionGrant.set(false);
                this.permissionPollGeneration++;
                fpAttemptHandsetBusDbgGrant(usbDevice);
                return;
            }
            com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest permissionRequestRequestPermission = fpFetchHandsetPeer().requestPermission(usbDevice, z);
            if (permissionRequestRequestPermission instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted) {
                debugLog("wired iPhone USB permission already granted");
                this.permissionGrant.set(false);
                onIphonePermission(new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted(((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted) permissionRequestRequestPermission).getDevice()));
                return;
            }
            if (permissionRequestRequestPermission instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested) {
                debugLog("wired iPhone USB permission requested afterMissingUiAdbFailure=" + ((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested) permissionRequestRequestPermission).fpFetchAfterMissingUiDbgFailure());
                this.permissionGrant.set(false);
                onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingIphonePermission.INSTANCE, null, 2, null);
                fpSampleHandsetGrant(usbDevice, ((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested) permissionRequestRequestPermission).fpFetchAfterMissingUiDbgFailure());
                return;
            }
            if (!(permissionRequestRequestPermission instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            debugLog("wired iPhone USB permission route=ADB; system permission UI unavailable");
            this.permissionGrant.set(false);
            this.permissionPollGeneration++;
            onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingIphonePermission.INSTANCE, null, 2, null);
            fpAttemptHandsetBusDbgGrant(((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired) permissionRequestRequestPermission).getDevice());
        } catch (java.lang.Throwable th) {
            fail$default(this, th, null, 2, null);
        }
    }

    private final java.lang.String fpBusDbgGrantTok(android.hardware.usb.UsbDevice usbDevice) {
        return this.phase + ":" + this.reenumerationAttempts + ":" + usbDevice.getDeviceName() + ":" + usbDevice.getDeviceId();
    }

    private final void fpAttemptHandsetBusDbgGrant(final android.hardware.usb.UsbDevice usbDevice) {
        final java.lang.String strFpBusDbgGrantTok = fpBusDbgGrantTok(usbDevice);
        if (!this.usbAdbGrantAttempts.add(strFpBusDbgGrantTok)) {
            fpDoReqHandsetGrant(usbDevice, false);
            return;
        }
        this.pendingUsbAdbGrants.add(strFpBusDbgGrantTok);
        final com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase = this.phase;
        final int i = this.permissionPollGeneration;
        connectionDiagnostic("USB permission ADB grant starting phase=" + this.phase + " reenumerationAttempts=" + this.reenumerationAttempts);
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda44
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.attemptIphoneUsbAdbGrant$lambda$174(this.f$0, usbDevice, phase, i, strFpBusDbgGrantTok);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attemptIphoneUsbAdbGrant$lambda$174(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final android.hardware.usb.UsbDevice usbDevice, final com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase, final int i, final java.lang.String str) {
        java.lang.Object result;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super android.hardware.usb.UsbDevice, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result> function2 = carPlayController.usbAdbGranter;
            android.content.Context context = carPlayController.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
            result = kotlin.Result.constructor-impl((com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result) function2.invoke(context, usbDevice));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            result = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.exceptionOrNull-impl(result) != null) {
            result = new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
        }
        final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result result2 = (com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result) result;
        carPlayController.connectionDiagnostic("USB permission ADB grant result=" + result2.getCode() + " attached=" + result2.fpFetchAttached() + " granted=" + result2.fpFetchGranted());
        carPlayController.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda46
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.attemptIphoneUsbAdbGrant$lambda$174$lambda$173(this.f$0, phase, i, str, result2, usbDevice);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attemptIphoneUsbAdbGrant$lambda$174$lambda$173(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase, int i, java.lang.String str, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result result, android.hardware.usb.UsbDevice usbDevice) {
        if (!carPlayController.closed && carPlayController.phase == phase && carPlayController.permissionPollGeneration == i) {
            carPlayController.pendingUsbAdbGrants.remove(str);
            if (result.getCode() == com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ADB_UNAVAILABLE || result.getCode() == com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED || result.getCode() == com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.UNSUPPORTED) {
                carPlayController.adbUsbGrantUnavailable = true;
                if (result.getCode() == com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.UNSUPPORTED) {
                    processAdbUsbGrantUnavailable.set(true);
                }
            }
            try {
                if (carPlayController.fpRequireBusMgr().hasPermission(usbDevice)) {
                    com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE.clearInFlightPermission$shared(carPlayController.fpRequireBusMgr(), usbDevice.getDeviceName());
                    carPlayController.onIphonePermission(new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted(usbDevice));
                } else {
                    carPlayController.fpDoReqHandsetGrant(usbDevice, false);
                }
            } catch (java.lang.Throwable th) {
                fail$default(carPlayController, th, null, 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onIphonePermission(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult result) throws kotlin.NoWhenBranchMatchedException {
        if (result instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted) {
            if (this.permissionGrant.compareAndSet(false, true)) {
                debugLog("wired iPhone USB permission granted");
                this.permissionPollGeneration++;
                int i = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$3[this.phase.ordinal()];
                if (i == 1 || i == 2) {
                    com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted granted = (com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted) result;
                    android.hardware.usb.UsbConfiguration usbConfigurationFind = com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE.find(granted.getDevice());
                    boolean z = usbConfigurationFind != null && com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE.fpVerifyAutoStreamProfile(usbConfigurationFind);
                    com.shilapi.xcertplay.orchestration.WiredSessionMemory wiredSessionMemory = com.shilapi.xcertplay.orchestration.WiredSessionMemory.INSTANCE;
                    java.lang.String deviceName = granted.getDevice().getDeviceName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                    boolean zFpOpStartedOn = wiredSessionMemory.fpOpStartedOn(deviceName);
                    com.shilapi.xcertplay.orchestration.WiredConfigurationAction wiredConfigurationActionChoose = com.shilapi.xcertplay.orchestration.WiredConfigurationAction.INSTANCE.choose(usbConfigurationFind != null, z, this.reenumerationAttempts, 2, zFpOpStartedOn);
                    boolean z2 = usbConfigurationFind != null;
                    java.lang.Object objValueOf = usbConfigurationFind != null ? java.lang.Integer.valueOf(usbConfigurationFind.getId()) : "none";
                    int i2 = this.reenumerationAttempts;
                    java.lang.String str = (zFpOpStartedOn && z) ? "previousSessionOnThisEnumeration=true " : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    connectionDiagnostic("USB configuration ready=" + z2 + " configurationId=" + objValueOf + " reenumerationAttempts=" + i2 + " " + str + "action=" + wiredConfigurationActionChoose.getDiagnostic());
                    int i3 = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$2[wiredConfigurationActionChoose.ordinal()];
                    if (i3 == 1 || i3 == 2) {
                        fpEnterPayloadPaths(granted.getDevice());
                        return;
                    }
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        }
                        fail$default(this, new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("iPhone did not expose a complete CarPlay USB configuration"), null, 2, null);
                        return;
                    } else {
                        if (zFpOpStartedOn) {
                            com.shilapi.xcertplay.orchestration.WiredSessionMemory.INSTANCE.clear$shared();
                        }
                        fpOpBeginReenumeration(granted.getDevice(), com.shilapi.xcertplay.orchestration.WiredConfigurationAction.INSTANCE.fpDegradeAfterRejection(usbConfigurationFind != null, z, zFpOpStartedOn), z);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (!(result instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        this.permissionGrant.set(true);
        onStatus$default(this, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed("iPhone USB permission was denied", false, null, null, 14, null), null, 2, null);
    }

    static /* synthetic */ void pollIphonePermission$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, android.hardware.usb.UsbDevice usbDevice, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        carPlayController.fpSampleHandsetGrant(usbDevice, z);
    }

    private final void fpSampleHandsetGrant(final android.hardware.usb.UsbDevice usbDevice, final boolean z) {
        final int i = this.permissionPollGeneration + 1;
        this.permissionPollGeneration = i;
        final long jNanoTime = java.lang.System.nanoTime() + 120000000000L;
        this.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$pollIphonePermission$check$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public void run() throws kotlin.NoWhenBranchMatchedException {
                java.lang.String str;
                if (this.this$0.closed || i != this.this$0.permissionPollGeneration) {
                    return;
                }
                try {
                    if (this.this$0.fpRequireBusMgr().hasPermission(usbDevice)) {
                        com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE.clearInFlightPermission$shared(this.this$0.fpRequireBusMgr(), usbDevice.getDeviceName());
                        this.this$0.onIphonePermission(new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted(usbDevice));
                        return;
                    }
                    if (java.lang.System.nanoTime() >= jNanoTime) {
                        com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE.clearInFlightPermission$shared(this.this$0.fpRequireBusMgr(), usbDevice.getDeviceName());
                        if (this.this$0.permissionGrant.compareAndSet(false, true)) {
                            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
                            if (z) {
                                str = "The head unit's standard USB authorization page is unavailable, and neither approved ADB nor its system permission request granted iPhone access";
                            } else {
                                str = "iPhone USB permission was not granted; tap Reconnect iPhone to retry";
                            }
                            com.shilapi.xcertplay.orchestration.CarPlayController.onStatus$default(carPlayController, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed(str, false, null, null, 14, null), null, 2, null);
                            return;
                        }
                        return;
                    }
                    this.this$0.mainHandler.postDelayed(this, 50L);
                } catch (java.lang.Throwable th) {
                    com.shilapi.xcertplay.orchestration.CarPlayController.fail$default(this.this$0, th, null, 2, null);
                }
            }
        }, 50L);
    }

    static /* synthetic */ void beginReenumeration$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, android.hardware.usb.UsbDevice usbDevice, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        carPlayController.fpOpBeginReenumeration(usbDevice, z, z2);
    }

    private final void fpOpBeginReenumeration(final android.hardware.usb.UsbDevice usbDevice, final boolean z, boolean z2) {
        this.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.REENUMERATION;
        int i = this.reenumerationAttempts + 1;
        this.reenumerationAttempts = i;
        connectionDiagnostic("USB transition requested count=" + i);
        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.SelectingConfiguration.INSTANCE, null, 2, null);
        final long j = z2 ? 250L : 10000L;
        fpFetchHandsetPeer().fpReqAutoStreamReenumerationAsync(usbDevice, this.executor, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda73
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.beginReenumeration$lambda$178(this.f$0, z, usbDevice, j, (com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit beginReenumeration$lambda$178(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, boolean z, final android.hardware.usb.UsbDevice usbDevice, final long j, com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult transitionResult) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transitionResult, "transition");
        if (kotlin.jvm.internal.Intrinsics.areEqual(transitionResult, com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.ReenumerationRequested.INSTANCE)) {
            onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForReenumeration.INSTANCE, null, 2, null);
            carPlayController.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda30
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpMonitorReenumerationCore(usbDevice, j);
                }
            });
        } else {
            if (!(transitionResult instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            if (z) {
                carPlayController.connectionDiagnostic("USB transition rejected; using the configuration the iPhone offers error=" + ((com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed) transitionResult).getError().getMessage());
                carPlayController.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda31
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.orchestration.CarPlayController.beginReenumeration$lambda$178$lambda$177(this.f$0, usbDevice);
                    }
                });
            } else {
                fail$default(carPlayController, ((com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed) transitionResult).getError(), null, 2, null);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginReenumeration$lambda$178$lambda$177(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, android.hardware.usb.UsbDevice usbDevice) {
        if (carPlayController.closed || carPlayController.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.REENUMERATION) {
            return;
        }
        carPlayController.fpEnterPayloadPaths(usbDevice);
    }

    private final void fpMonitorReenumeration(android.hardware.usb.UsbDevice usbDevice) {
        fpMonitorReenumerationCore(usbDevice, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpMonitorReenumerationCore(final android.hardware.usb.UsbDevice usbDevice, final long j) {
        final int i = this.reenumerationAttempts;
        final int i2 = this.availabilityPollGeneration.get();
        this.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.watchReenumeration$lambda$180(this.f$0, i, i2, j, usbDevice);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void watchReenumeration$lambda$180(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, int i2, long j, android.hardware.usb.UsbDevice usbDevice) {
        java.lang.Object next;
        if (!carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.REENUMERATION && i == carPlayController.reenumerationAttempts && i2 == carPlayController.availabilityPollGeneration.get()) {
            java.util.Iterator<T> it = carPlayController.fpFetchHandsetPeer().fpOpDiscover().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((android.hardware.usb.UsbDevice) next).getDeviceName(), usbDevice.getDeviceName()));
            android.hardware.usb.UsbDevice usbDevice2 = (android.hardware.usb.UsbDevice) next;
            if (usbDevice2 == null) {
                return;
            }
            carPlayController.connectionDiagnostic("USB transition unanswered after " + j + "ms count=" + i + "; checking the iPhone again");
            carPlayController.fpReqHandsetGrant(usbDevice2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onIphoneAttached(android.hardware.usb.UsbDevice device) {
        int i = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$3[this.phase.ordinal()];
        if (i == 1 || i == 2) {
            this.availabilityPollGeneration.incrementAndGet();
            fpAwaitBaseGrantThenReqHandsetGrant(device);
        }
    }

    private final void fpAwaitBaseGrantThenReqHandsetGrant(final android.hardware.usb.UsbDevice usbDevice) {
        final com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase = this.phase;
        final int i = this.availabilityPollGeneration.get();
        final long jUptimeMillis = android.os.SystemClock.uptimeMillis() + 250;
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$awaitDefaultGrantThenRequestIphonePermission$check$1
            @Override // java.lang.Runnable
            public void run() {
                java.lang.Object obj;
                if (!this.this$0.closed && this.this$0.phase == phase && i == this.this$0.availabilityPollGeneration.get()) {
                    com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this.this$0;
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.Companion;
                        com.shilapi.xcertplay.orchestration.CarPlayController$awaitDefaultGrantThenRequestIphonePermission$check$1 carPlayController$awaitDefaultGrantThenRequestIphonePermission$check$1 = this;
                        obj = kotlin.Result.constructor-impl(carPlayController.fpRequireBusMgr());
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    if (kotlin.Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    android.hardware.usb.UsbManager usbManager = (android.hardware.usb.UsbManager) obj;
                    if (usbManager != null && !usbManager.hasPermission(usbDevice) && android.os.SystemClock.uptimeMillis() < jUptimeMillis) {
                        java.util.List<android.hardware.usb.UsbDevice> listFpOpDiscover = this.this$0.fpFetchHandsetPeer().fpOpDiscover();
                        android.hardware.usb.UsbDevice usbDevice2 = usbDevice;
                        if ((listFpOpDiscover instanceof java.util.Collection) && listFpOpDiscover.isEmpty()) {
                            return;
                        }
                        java.util.Iterator<T> it = listFpOpDiscover.iterator();
                        while (it.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((android.hardware.usb.UsbDevice) it.next()).getDeviceName(), usbDevice2.getDeviceName())) {
                                this.this$0.mainHandler.postDelayed(this, 25L);
                                return;
                            }
                        }
                        return;
                    }
                    com.shilapi.xcertplay.orchestration.CarPlayController.doRequestIphonePermission$default(this.this$0, usbDevice, false, 2, null);
                }
            }
        });
    }

    private final void fpQueueAvailabilitySample(final com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        final int i = this.availabilityPollGeneration.get();
        this.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.scheduleAvailabilityPoll$lambda$181(this.f$0, phase, i, function0);
            }
        }, DEVICE_AVAILABILITY_POLL_INTERVAL_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleAvailabilityPoll$lambda$181(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.orchestration.CarPlayController.Phase phase, int i, kotlin.jvm.functions.Function0 function0) {
        if (!carPlayController.closed && carPlayController.phase == phase && i == carPlayController.availabilityPollGeneration.get()) {
            function0.invoke();
        }
    }

    private final void fpEnterPayloadPaths(final android.hardware.usb.UsbDevice usbDevice) {
        this.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.DATAPATHS;
        this.wiredDeviceName = usbDevice.getDeviceName();
        debugLog("wired opening iPhone USB data paths");
        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.SelectingConfiguration.INSTANCE, null, 2, null);
        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.OpeningDataPaths.INSTANCE, null, 2, null);
        fpFetchHandsetPeer().fpEnterIap2BusSessAsync(usbDevice, this.executor, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda18
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.openDataPaths$lambda$182(this.f$0, usbDevice, (com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit openDataPaths$lambda$182(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, android.hardware.usb.UsbDevice usbDevice, com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult iap2SessionResult) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2SessionResult, "result");
        if (iap2SessionResult instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) {
            try {
                carPlayController.fpOpRunStack(((com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) iap2SessionResult).getSession(), carPlayController.fpEnterNcm(usbDevice));
            } catch (java.lang.Throwable th) {
                ((com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) iap2SessionResult).getSession().close();
                fail$default(carPlayController, th, null, 2, null);
            }
        } else {
            if (!(iap2SessionResult instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            fail$default(carPlayController, ((com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed) iap2SessionResult).getError(), null, 2, null);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005d  */
    private final com.shilapi.xcertplay.transport.NcmUsbBridge fpEnterNcm(android.hardware.usb.UsbDevice usbDevice) throws com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        java.lang.String str;
        android.hardware.usb.UsbConfiguration usbConfigurationFind = com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE.find(usbDevice);
        if (usbConfigurationFind == null) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("iPhone exposes no CarPlay configuration for NCM");
        }
        com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction ncmFunctionFind = com.shilapi.xcertplay.transport.NcmFunctionDiscovery.INSTANCE.find(usbConfigurationFind);
        if (ncmFunctionFind == null) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("iPhone configuration does not expose an NCM function");
        }
        int id = usbConfigurationFind.getId();
        int id2 = ncmFunctionFind.getControl().getId();
        int alternateSetting = ncmFunctionFind.getControl().getAlternateSetting();
        int id3 = ncmFunctionFind.getData().getId();
        int alternateSetting2 = ncmFunctionFind.getData().getAlternateSetting();
        android.hardware.usb.UsbEndpoint usbEndpointFpFetchStateIn = ncmFunctionFind.fpFetchStateIn();
        if (usbEndpointFpFetchStateIn != null) {
            java.lang.String string = java.lang.Integer.toString(usbEndpointFpFetchStateIn.getAddress(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = "0x" + string;
            if (str == null) {
                str = "none";
            }
        } else {
            str = "none";
        }
        java.lang.String string2 = java.lang.Integer.toString(ncmFunctionFind.fpFetchBulkIn().getAddress(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        java.lang.String string3 = java.lang.Integer.toString(ncmFunctionFind.fpFetchBulkOut().getAddress(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        debugLog("ncm config=" + id + " control=" + id2 + "/" + alternateSetting + " data=" + id3 + "/" + alternateSetting2 + " status=" + str + " in=0x" + string2 + " out=0x" + string3);
        android.hardware.usb.UsbDeviceConnection usbDeviceConnectionOpenDevice = fpRequireBusMgr().openDevice(usbDevice);
        if (usbDeviceConnectionOpenDevice == null) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Could not open the iPhone NCM connection", null, 2, null);
        }
        return com.shilapi.xcertplay.transport.NcmUsbBridge.INSTANCE.open(usbDeviceConnectionOpenDevice, ncmFunctionFind, new com.shilapi.xcertplay.orchestration.CarPlayController$openNcm$2(this), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda103
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.CarPlayController.openNcm$lambda$184(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openNcm$lambda$184(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer;
        if (!carPlayController.closed && carPlayController.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.CONTROL && !carPlayController.wiredSessionActive && (wiredLwipAirPlayServer = carPlayController.wiredAirPlayServer) != null) {
            wiredLwipAirPlayServer.fpOpAnnounceNeighbor();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x02a1 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:95:0x02a6 A[DONT_GENERATE] */
    private final void fpOpRunStack(com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, final com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge) {
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer;
        final com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStreamOpen;
        com.shilapi.xcertplay.mfi.MfiAuthenticator client;
        com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog;
        com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded failed;
        com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog2;
        java.lang.Integer numFpBoundEp;
        final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
        carPlayController.phase = com.shilapi.xcertplay.orchestration.CarPlayController.Phase.CONTROL;
        int i = 2;
        kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = true;
        try {
            if (carPlayController.closed) {
                com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog3 = carPlayController.wiredStartWatchdog;
                if (wiredStartWatchdog3 != null) {
                    wiredStartWatchdog3.terminate();
                }
                ncmUsbBridge.close();
                return;
            }
            com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHostOpen$default = com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion.open$default(com.shilapi.xcertplay.transport.Iap2UsbMuxHost.INSTANCE, iap2UsbSession, 0L, new com.shilapi.xcertplay.orchestration.CarPlayController$runStack$mux$1(carPlayController), 2, null);
            carPlayController.mux = iap2UsbMuxHostOpen$default;
            carPlayController.debugLog("wired USBMUX host opened");
            onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.Pairing.INSTANCE, null, 2, null);
            com.shilapi.xcertplay.transport.LockdownPairingClient lockdownPairingClient = new com.shilapi.xcertplay.transport.LockdownPairingClient(iap2UsbMuxHostOpen$default);
            com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord = (com.shilapi.xcertplay.transport.LockdownPairRecord) carPlayController.loadPairRecord.invoke();
            final com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecordFpPairNewCapture = lockdownPairRecord == null ? carPlayController.fpPairNewCapture(lockdownPairingClient) : lockdownPairRecord;
            carPlayController.debugLog(lockdownPairRecord != null ? "wired using saved Lockdown pair record" : "wired created a new Lockdown pair record");
            onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingControl.INSTANCE, null, 2, null);
            final com.shilapi.xcertplay.transport.LockdownCarKitClient lockdownCarKitClient = new com.shilapi.xcertplay.transport.LockdownCarKitClient(iap2UsbMuxHostOpen$default);
            try {
                blockingDuplexByteStreamOpen = lockdownCarKitClient.open(lockdownPairRecordFpPairNewCapture, carPlayController.config.getLabel());
            } catch (java.lang.Throwable th) {
                java.lang.String strFpRejectedPairCaptureFault = carPlayController.fpRejectedPairCaptureFault(th);
                if (lockdownPairRecord == null || strFpRejectedPairCaptureFault == null) {
                    throw th;
                }
                carPlayController.debugLog("saved Lockdown pair record rejected by Lockdown error=" + strFpRejectedPairCaptureFault + "; clearing and pairing again");
                carPlayController.clearPairRecord.invoke();
                lockdownPairRecordFpPairNewCapture = carPlayController.fpPairNewCapture(lockdownPairingClient);
                blockingDuplexByteStreamOpen = lockdownCarKitClient.open(lockdownPairRecordFpPairNewCapture, carPlayController.config.getLabel());
            }
            carPlayController.debugLog("wired com.apple.carkit.service stream opened");
            if (com.shilapi.xcertplay.DiagnosticLog.isLoggable(TRACE_LOG_TAG, 2)) {
                java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda91
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$186(lockdownCarKitClient, lockdownPairRecordFpPairNewCapture, carPlayController);
                    }
                }, "carplay-lab-phone-diagnostics");
                thread.setDaemon(true);
                thread.start();
            }
            com.shilapi.xcertplay.iap2.session.Iap2Session iap2SessionOpen = com.shilapi.xcertplay.iap2.session.Iap2Session.INSTANCE.open(new com.shilapi.xcertplay.transport.BlockingDuplexByteStream() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$runStack$tracedCarkit$1
                private final com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics io;

                {
                    this.io = new com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics(new com.shilapi.xcertplay.orchestration.CarPlayController$runStack$tracedCarkit$1$io$1(this.this$0), null, 2, null);
                }

                @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
                public void send(byte[] data) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
                    long jNanoTime = java.lang.System.nanoTime();
                    com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result result = com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.FAILED;
                    try {
                        if (data.length <= 16384) {
                            blockingDuplexByteStreamOpen.send(data);
                        } else {
                            int i2 = 0;
                            int progressionLastElement = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(0, data.length - 1, 16384);
                            if (progressionLastElement >= 0) {
                                while (true) {
                                    int i3 = i2 + 16384;
                                    blockingDuplexByteStreamOpen.send(kotlin.collections.ArraysKt.copyOfRange(data, i2, java.lang.Math.min(i3, data.length)));
                                    if (i2 == progressionLastElement) {
                                        break;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                            }
                        }
                        this.io.record(com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.WRITE, com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.COMPLETED, this.this$0.fpElapsedMs(jNanoTime));
                    } catch (java.lang.Throwable th2) {
                        this.io.record(com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.WRITE, result, this.this$0.fpElapsedMs(jNanoTime));
                        throw th2;
                    }
                }

                @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
                public byte[] recv(int maxBytes, long timeoutMillis) {
                    com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result result;
                    long jNanoTime = java.lang.System.nanoTime();
                    com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result result2 = com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.FAILED;
                    try {
                        byte[] bArrRecv = blockingDuplexByteStreamOpen.recv(maxBytes, timeoutMillis);
                        if (bArrRecv == null) {
                            result = com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.TIMED_OUT;
                        } else {
                            result = bArrRecv.length == 0 ? com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.ENDED : com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Result.COMPLETED;
                        }
                        this.io.record(com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.READ, result, this.this$0.fpElapsedMs(jNanoTime));
                        return bArrRecv;
                    } catch (java.lang.Throwable th2) {
                        this.io.record(com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.Operation.READ, result2, this.this$0.fpElapsedMs(jNanoTime));
                        throw th2;
                    }
                }

                @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    try {
                        blockingDuplexByteStreamOpen.close();
                    } finally {
                        this.io.finish();
                    }
                }
            }, "wired", new com.shilapi.xcertplay.orchestration.CarPlayController$runStack$csm$1(carPlayController), new com.shilapi.xcertplay.orchestration.CarPlayController$runStack$csm$2(carPlayController));
            carPlayController.csm = iap2SessionOpen;
            carPlayController.debugLog("wired iAP2 CSM channel opened");
            byte[] bArrFpFetchPeerMac = ncmUsbBridge.fpFetchPeerMac();
            if (bArrFpFetchPeerMac == null) {
                bArrFpFetchPeerMac = carPlayController.config.getHostMac();
            }
            carPlayController.debugLog("ncm using hostMac=" + carPlayController.fpOpMacString(bArrFpFetchPeerMac));
            if (!carPlayController.fpMountCableNet(ncmUsbBridge, bArrFpFetchPeerMac)) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Could not attach the lwIP/NCM AirPlay transport", null, 2, null);
            }
            int i2 = 0;
            try {
                carPlayController.debugLog("wired lwIP/NCM AirPlay transport attached");
                if (carPlayController.closed) {
                    com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer2 = carPlayController.wiredAirPlayServer;
                    if (wiredLwipAirPlayServer2 != null) {
                        wiredLwipAirPlayServer2.detach();
                    }
                    wiredStartWatchdog2 = carPlayController.wiredStartWatchdog;
                    if (wiredStartWatchdog2 == null) {
                        return;
                    }
                } else {
                    com.shilapi.xcertplay.orchestration.MfiSession mfiSession = carPlayController.mfiSession;
                    if (mfiSession == null || (client = mfiSession.getClient()) == null) {
                        throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("MFi coprocessor client is unavailable", null, 2, null);
                    }
                    java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(carPlayController.config.getLinkLocal());
                    com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer3 = carPlayController.wiredAirPlayServer;
                    final com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint = new com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint(listListOf, (wiredLwipAirPlayServer3 == null || (numFpBoundEp = wiredLwipAirPlayServer3.fpBoundEp()) == null) ? carPlayController.airPlayConfig.getPort() : numFpBoundEp.intValue(), carPlayController.identity.getPublicKeyHex(), carPlayController.airPlayConfig.fpFetchOriginRev(), carPlayController.fpOpMacString(bArrFpFetchPeerMac));
                    onStatus$default(carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningControl.INSTANCE, null, 2, null);
                    carPlayController.wiredSessionActive = false;
                    carPlayController.wiredStartSentAtNanos = null;
                    final kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
                    final kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
                    final kotlin.jvm.internal.Ref.ObjectRef objectRef2 = new kotlin.jvm.internal.Ref.ObjectRef();
                    objectRef2.element = new com.shilapi.xcertplay.orchestration.WiredStartWatchdog(new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda92
                        public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$191(this.f$0, ((java.lang.Long) obj).longValue(), (kotlin.jvm.functions.Function0) obj2);
                        }
                    }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda93
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$193(this.f$0, objectRef2, ncmUsbBridge, iap2WiredCarPlayEndpoint);
                        }
                    }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda94
                        public final java.lang.Object invoke() {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$194(ncmUsbBridge, carPlayController, iap2WiredCarPlayEndpoint, intRef, objectRef));
                        }
                    }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda95
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$195(this.f$0, ncmUsbBridge, iap2WiredCarPlayEndpoint);
                        }
                    }, 0L, 16, null);
                    if (objectRef2.element == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("startWatchdog");
                        wiredStartWatchdog = null;
                    } else {
                        wiredStartWatchdog = (com.shilapi.xcertplay.orchestration.WiredStartWatchdog) objectRef2.element;
                    }
                    carPlayController.wiredStartWatchdog = wiredStartWatchdog;
                    carPlayController.debugLog("wired iAP2 runtime control starting location=" + carPlayController.config.getIdentification().fpFetchGeoInformationEnabled() + " vehicleStatus=" + carPlayController.config.getIdentification().fpFetchCarStateEnabled());
                    try {
                        try {
                            int i3 = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$4[new com.shilapi.xcertplay.transport.Iap2WiredControlClient(iap2SessionOpen, new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient(client, i2, i, defaultConstructorMarker)).run(carPlayController.config.getIdentification(), iap2WiredCarPlayEndpoint, carPlayController.config.getAvailableCurrentMilliAmps(), carPlayController.fpControlLoopDeadlineMs(), carPlayController.locationProvider, carPlayController.vehicleStatusProvider, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda96
                                public final java.lang.Object invoke(java.lang.Object obj) {
                                    return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$196(this.f$0, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                                }
                            }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda97
                                public final java.lang.Object invoke(java.lang.Object obj) {
                                    return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$198(intRef, objectRef, objectRef2, carPlayController, ncmUsbBridge, (java.lang.String) obj);
                                }
                            }, new com.shilapi.xcertplay.orchestration.CarPlayController$runStack$result$3(ncmUsbBridge, this, iap2WiredCarPlayEndpoint, intRef, objectRef)).getTerminal().ordinal()];
                            if (i3 == 1) {
                                failed = com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded.INSTANCE;
                            } else {
                                if (i3 != 2) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                }
                                failed = new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed("CarPlay control channel closed", false, null, null, 14, null);
                            }
                            onStatus$default(this, failed, null, 2, null);
                            wiredStartWatchdog2 = this.wiredStartWatchdog;
                            if (wiredStartWatchdog2 == null) {
                                return;
                            }
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            carPlayController = this;
                            z = false;
                            carPlayController.debugLog("wired bring-up failed", th);
                            if (!z) {
                                wiredLwipAirPlayServer.detach();
                            }
                            fail$default(carPlayController, th, null, 2, null);
                        }
                    } catch (java.lang.Throwable th3) {
                        th = th3;
                        carPlayController = carPlayController;
                    }
                }
                wiredStartWatchdog2.terminate();
                return;
            } catch (java.lang.Throwable th4) {
                th = th4;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
        }
        try {
            carPlayController.debugLog("wired bring-up failed", th);
            if (!z && (wiredLwipAirPlayServer = carPlayController.wiredAirPlayServer) != null) {
                wiredLwipAirPlayServer.detach();
            }
            fail$default(carPlayController, th, null, 2, null);
        } finally {
            com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog4 = carPlayController.wiredStartWatchdog;
            if (wiredStartWatchdog4 != null) {
                wiredStartWatchdog4.terminate();
            }
            if (z) {
                ncmUsbBridge.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runStack$lambda$186(com.shilapi.xcertplay.transport.LockdownCarKitClient lockdownCarKitClient, com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        try {
            com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStreamFpEnterSvc = lockdownCarKitClient.fpEnterSvc(lockdownPairRecord, carPlayController.config.getLabel(), "com.apple.syslog_relay");
            com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream = blockingDuplexByteStreamFpEnterSvc;
            try {
                long jNanoTime = java.lang.System.nanoTime() + 120000000000L;
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                kotlin.text.Regex regex = new kotlin.text.Regex(" (accessoryd|ACCCarPlayService|iap2d|CarPlay)([\\[(])", kotlin.text.RegexOption.IGNORE_CASE);
                while (!carPlayController.closed && java.lang.System.nanoTime() < jNanoTime) {
                    byte[] bArrRecv = blockingDuplexByteStreamFpEnterSvc.recv(com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES, 1000L);
                    if (bArrRecv != null) {
                        if (bArrRecv.length == 0) {
                            break;
                        }
                        sb.append(kotlin.text.StringsKt.replace$default(new java.lang.String(bArrRecv, kotlin.text.Charsets.UTF_8), (char) 0, '\n', false, 4, (java.lang.Object) null));
                        while (true) {
                            int iIndexOf = sb.indexOf("\n");
                            if (iIndexOf < 0) {
                                break;
                            }
                            java.lang.String strSubstring = sb.substring(0, iIndexOf);
                            sb.delete(0, iIndexOf + 1);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(strSubstring);
                            if (regex.containsMatchIn(strSubstring)) {
                                carPlayController.debugLog("PHONE " + kotlin.text.StringsKt.take(strSubstring, 2000));
                            }
                        }
                        if (sb.length() > 65536) {
                            kotlin.text.StringsKt.clear(sb);
                        }
                    }
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.io.CloseableKt.closeFinally(blockingDuplexByteStream, (java.lang.Throwable) null);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(blockingDuplexByteStream, th);
                    throw th2;
                }
            }
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain runStack$startAgain(com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint, kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Long> objectRef) {
        java.lang.Long linkOpenedAtNanos = ncmUsbBridge.getLinkOpenedAtNanos();
        com.shilapi.xcertplay.orchestration.WiredStartAgain wiredStartAgain = com.shilapi.xcertplay.orchestration.WiredStartAgain.INSTANCE;
        long jNanoTime = java.lang.System.nanoTime();
        java.lang.Long l = carPlayController.wiredStartSentAtNanos;
        return wiredStartAgain.decide(jNanoTime, l != null ? l.longValue() : java.lang.System.nanoTime(), linkOpenedAtNanos, carPlayController.wiredSessionActive, linkOpenedAtNanos != null && ncmUsbBridge.fpConnAttemptSince(iap2WiredCarPlayEndpoint.getAirPlayPort(), linkOpenedAtNanos.longValue()), intRef.element, (java.lang.Long) objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.jvm.functions.Function0 runStack$lambda$191(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, long j, final kotlin.jvm.functions.Function0 function0) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "action");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(carPlayController.startupTimer.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda106
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }, j, java.util.concurrent.TimeUnit.MILLISECONDS));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        final java.util.concurrent.ScheduledFuture scheduledFuture = (java.util.concurrent.ScheduledFuture) obj;
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda107
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$lambda$191$lambda$190(scheduledFuture);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runStack$lambda$191$lambda$190(java.util.concurrent.ScheduledFuture scheduledFuture) {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runStack$lambda$193(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, kotlin.jvm.internal.Ref.ObjectRef objectRef, com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint) {
        com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog;
        java.lang.Long lValueOf;
        if (!carPlayController.closed) {
            com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog2 = carPlayController.wiredStartWatchdog;
            if (objectRef.element == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("startWatchdog");
                wiredStartWatchdog = null;
            } else {
                wiredStartWatchdog = (com.shilapi.xcertplay.orchestration.WiredStartWatchdog) objectRef.element;
            }
            if (wiredStartWatchdog2 == wiredStartWatchdog) {
                java.lang.Long l = carPlayController.wiredStartSentAtNanos;
                if (l != null) {
                    lValueOf = java.lang.Long.valueOf(java.util.concurrent.TimeUnit.NANOSECONDS.toSeconds(java.lang.System.nanoTime() - l.longValue()));
                } else {
                    lValueOf = null;
                }
                carPlayController.debugLog("wired start: no AirPlay session " + lValueOf + " s after carplay-start-session; NCM " + ncmUsbBridge.fpTrafficBrief(java.lang.Integer.valueOf(iap2WiredCarPlayEndpoint.getAirPlayPort())));
                fail$default(carPlayController, new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("The iPhone did not open CarPlay over USB in time", null, 2, null), null, 2, null);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runStack$lambda$194(com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint, kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.ObjectRef objectRef) {
        return runStack$startAgain(ncmUsbBridge, carPlayController, iap2WiredCarPlayEndpoint, intRef, objectRef) != com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.DONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runStack$lambda$195(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint) {
        carPlayController.debugLog("wired start: no AirPlay session 30 s after carplay-start-session; holding the limit until 45 s for the second request; NCM " + ncmUsbBridge.fpTrafficBrief(java.lang.Integer.valueOf(iap2WiredCarPlayEndpoint.getAirPlayPort())));
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runStack$lambda$196(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.fpOnCourseSlice("USB", iap2Frame);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit runStack$lambda$198(kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.ObjectRef objectRef, kotlin.jvm.internal.Ref.ObjectRef objectRef2, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog = null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.transport.Iap2WiredControlClient.START_SESSION_AGAIN_PROGRESS)) {
            intRef.element++;
            objectRef.element = java.lang.Long.valueOf(java.lang.System.nanoTime());
            if (objectRef2.element == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("startWatchdog");
            } else {
                wiredStartWatchdog = (com.shilapi.xcertplay.orchestration.WiredStartWatchdog) objectRef2.element;
            }
            wiredStartWatchdog.fpLaunchSessSentAgain();
            carPlayController.fpQueueCableLinkProbe(ncmUsbBridge);
        } else if (kotlin.text.StringsKt.startsWith$default(str, START_SESSION_PROGRESS, false, 2, (java.lang.Object) null)) {
            if (carPlayController.wiredStartSentAtNanos == null) {
                carPlayController.wiredStartSentAtNanos = java.lang.Long.valueOf(java.lang.System.nanoTime());
            }
            ncmUsbBridge.fpSignalSessStarting();
            java.lang.String str2 = carPlayController.wiredDeviceName;
            if (str2 != null) {
                com.shilapi.xcertplay.orchestration.WiredSessionMemory.INSTANCE.started(str2);
            }
            if (objectRef2.element == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("startWatchdog");
            } else {
                wiredStartWatchdog = (com.shilapi.xcertplay.orchestration.WiredStartWatchdog) objectRef2.element;
            }
            wiredStartWatchdog.fpLaunchSessSent();
            carPlayController.fpQueueCableLinkProbe(ncmUsbBridge);
        }
        carPlayController.debugLog("wired " + str);
        return kotlin.Unit.INSTANCE;
    }

    private final void fpQueueCableLinkProbe(final com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge) {
        long[] jArr = {50, 150, 300, 500, 800, 1100, 1400, com.shilapi.xcertplay.CarPlayMediaBridge.PAUSE_ACK_TIMEOUT_MILLIS, 2200, 2600, 3000, 3400, 3800, 4200, 4600, 5000, 5400, 5800, 6200, 6600, 7000, 7400, 7800, 8200, 8600, 9000, 9400, 9800, 10200, 10600, 11000, 11400, 11800, 12200, 12600, 13000, 13400, 13800, 14200, 14600, 15000, 15500, 16000};
        for (int i = 0; i < 43; i++) {
            long j = jArr[i];
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
                kotlin.Result.constructor-impl(this.startupTimer.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda112
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.orchestration.CarPlayController.scheduleWiredLinkProbe$lambda$200$lambda$199(this.f$0, ncmUsbBridge);
                    }
                }, j, java.util.concurrent.TimeUnit.MILLISECONDS));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleWiredLinkProbe$lambda$200$lambda$199(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge) {
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer;
        if (carPlayController.closed || carPlayController.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.CONTROL || carPlayController.wiredSessionActive || ncmUsbBridge.getLinkOpenedAtNanos() != null || (wiredLwipAirPlayServer = carPlayController.wiredAirPlayServer) == null) {
            return;
        }
        wiredLwipAirPlayServer.fpOpAnnounceNeighbor();
    }

    private final com.shilapi.xcertplay.transport.LockdownPairRecord fpPairNewCapture(com.shilapi.xcertplay.transport.LockdownPairingClient lockdownPairingClient) {
        com.shilapi.xcertplay.transport.LockdownPairRecord pairRecord = lockdownPairingClient.pair(this.config.getLabel(), this.hostId, this.systemBuid, 300000L, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda100
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(this.f$0.closed);
            }
        }).getPairRecord();
        this.savePairRecord.invoke(pairRecord);
        return pairRecord;
    }

    private final java.lang.String fpRejectedPairCaptureFault(java.lang.Throwable th) {
        while (th != null) {
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            java.lang.String str = message;
            if (kotlin.text.StringsKt.contains(str, "InvalidPairRecord", true)) {
                return "InvalidPairRecord";
            }
            if (kotlin.text.StringsKt.contains(str, "InvalidHostID", true)) {
                return "InvalidHostID";
            }
            th = th.getCause();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpVerifyBtHandoffCommand(java.lang.String str) {
        return kotlin.text.StringsKt.equals(str, "disableBluetooth", true) || kotlin.text.StringsKt.equals(str, "disable-bluetooth", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpLaunchCableBtHandoff(final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, final java.lang.Object obj) {
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.startWiredBluetoothHandoff$lambda$207(this.f$0, airPlaySession, obj);
            }
        }, "xcertplay-wired-bt-handoff");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWiredBluetoothHandoff$lambda$207(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.Object obj) {
        java.lang.Object obj2;
        if (carPlayController.closed || carPlayController.activeSession != airPlaySession || airPlaySession.isClosed$shared()) {
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= 31 && carPlayController.appContext.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
            carPlayController.debugLog("wired CarPlay Bluetooth handoff skipped: BLUETOOTH_CONNECT not granted");
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(carPlayController.fpLocateCableBtDest(obj));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj2);
        if (th2 != null) {
            carPlayController.debugLog("wired CarPlay Bluetooth target lookup failed: " + th2.getClass().getSimpleName());
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        kotlin.Pair pair = (kotlin.Pair) obj2;
        if (pair == null) {
            carPlayController.debugLog("wired CarPlay Bluetooth handoff skipped: no matching paired Bluetooth device");
            return;
        }
        android.bluetooth.BluetoothDevice bluetoothDevice = (android.bluetooth.BluetoothDevice) pair.component1();
        carPlayController.debugLog("wired CarPlay Bluetooth handoff target matched via " + ((java.lang.String) pair.component2()));
        synchronized (carPlayController.wirelessResourceLock) {
            if (!carPlayController.closed && carPlayController.activeSession == airPlaySession && !airPlaySession.isClosed$shared()) {
                com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff = carPlayController.bluetoothMediaHandoff;
                if (carPlayBluetoothMediaHandoff != null) {
                    carPlayBluetoothMediaHandoff.close();
                }
                com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion companion3 = com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.INSTANCE;
                android.content.Context context = carPlayController.appContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
                com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoffCreate = companion3.create(context, bluetoothDevice, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda23
                    public final java.lang.Object invoke() {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.CarPlayController.startWiredBluetoothHandoff$lambda$207$lambda$206$lambda$204(this.f$0, airPlaySession));
                    }
                }, new com.shilapi.xcertplay.orchestration.CarPlayController$startWiredBluetoothHandoff$1$1$2(carPlayController), "on wired disableBluetooth");
                carPlayBluetoothMediaHandoffCreate.start();
                carPlayController.bluetoothMediaHandoff = carPlayBluetoothMediaHandoffCreate;
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startWiredBluetoothHandoff$lambda$207$lambda$206$lambda$204(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        return (carPlayController.closed || carPlayController.activeSession != airPlaySession || airPlaySession.isClosed$shared()) ? false : true;
    }

    private final kotlin.Pair<android.bluetooth.BluetoothDevice, java.lang.String> fpLocateCableBtDest(java.lang.Object obj) throws java.io.IOException {
        android.bluetooth.BluetoothAdapter defaultAdapter;
        java.lang.Object obj2;
        java.util.Iterator it;
        java.lang.Object obj3;
        boolean z;
        java.lang.Object obj4;
        java.lang.Object next;
        android.bluetooth.BluetoothDevice bluetoothDevice;
        java.lang.Object next2;
        java.lang.Object next3;
        java.lang.Object next4;
        android.bluetooth.BluetoothDevice bluetoothDevice2;
        android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) this.appContext.getSystemService(android.bluetooth.BluetoothManager.class);
        if (((bluetoothManager == null || (defaultAdapter = bluetoothManager.getAdapter()) == null) && (defaultAdapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter()) == null) || !defaultAdapter.isEnabled()) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
            java.util.Set<android.bluetooth.BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
            if (bondedDevices == null) {
                bondedDevices = kotlin.collections.SetsKt.emptySet();
            }
            obj2 = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.toList(bondedDevices));
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                java.lang.Object next5 = it.next();
                java.lang.String name = ((android.bluetooth.BluetoothDevice) next5).getName();
                if (name != null && kotlin.text.StringsKt.contains(name, "iPhone", true)) {
                    if (!z) {
                        z = true;
                        obj3 = next5;
                    }
                }
                obj3 = null;
                break;
            }
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = listEmptyList;
        }
        java.util.List list = (java.util.List) obj2;
        java.lang.String strFpCanonBtMac = fpCanonBtMac(obj);
        boolean z2 = false;
        if (strFpCanonBtMac != null) {
            java.util.List list2 = list;
            java.util.Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (!kotlin.text.StringsKt.equals(((android.bluetooth.BluetoothDevice) next3).getAddress(), strFpCanonBtMac, true));
            android.bluetooth.BluetoothDevice bluetoothDevice3 = (android.bluetooth.BluetoothDevice) next3;
            if (bluetoothDevice3 != null) {
                return kotlin.TuplesKt.to(bluetoothDevice3, "deviceID-exact");
            }
            java.lang.String strSubstring = strFpCanonBtMac.substring(0, 15);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj5 : list2) {
                java.lang.String address = ((android.bluetooth.BluetoothDevice) obj5).getAddress();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
                if (kotlin.text.StringsKt.startsWith(address, strSubstring, true)) {
                    arrayList.add(obj5);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.Iterator it3 = arrayList2.iterator();
            do {
                if (!it3.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it3.next();
                bluetoothDevice2 = (android.bluetooth.BluetoothDevice) next4;
                kotlin.jvm.internal.Intrinsics.checkNotNull(bluetoothDevice2);
            } while (!fpVerifyBtNodeConnected(bluetoothDevice2));
            android.bluetooth.BluetoothDevice bluetoothDevice4 = (android.bluetooth.BluetoothDevice) next4;
            if (bluetoothDevice4 != null) {
                return kotlin.TuplesKt.to(bluetoothDevice4, "deviceID-prefix-connected");
            }
            android.bluetooth.BluetoothDevice bluetoothDevice5 = (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.singleOrNull(arrayList2);
            if (bluetoothDevice5 != null) {
                return kotlin.TuplesKt.to(bluetoothDevice5, "deviceID-prefix");
            }
        }
        java.lang.String wirelessBluetoothDeviceAddress = this.config.getWirelessBluetoothDeviceAddress();
        if (wirelessBluetoothDeviceAddress != null) {
            java.util.Iterator it4 = list.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (!kotlin.text.StringsKt.equals(((android.bluetooth.BluetoothDevice) next2).getAddress(), wirelessBluetoothDeviceAddress, true));
            android.bluetooth.BluetoothDevice bluetoothDevice6 = (android.bluetooth.BluetoothDevice) next2;
            if (bluetoothDevice6 != null) {
                return kotlin.TuplesKt.to(bluetoothDevice6, "saved-wireless-address");
            }
        }
        java.lang.String str = this.wiredPeerDeviceName;
        if (str != null) {
            if (kotlin.text.StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                java.util.ArrayList arrayList3 = new java.util.ArrayList();
                for (java.lang.Object obj6 : list) {
                    if (kotlin.text.StringsKt.equals(((android.bluetooth.BluetoothDevice) obj6).getName(), str, true)) {
                        arrayList3.add(obj6);
                    }
                }
                java.util.ArrayList arrayList4 = arrayList3;
                java.util.Iterator it5 = arrayList4.iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    bluetoothDevice = (android.bluetooth.BluetoothDevice) next;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(bluetoothDevice);
                } while (!fpVerifyBtNodeConnected(bluetoothDevice));
                android.bluetooth.BluetoothDevice bluetoothDevice7 = (android.bluetooth.BluetoothDevice) next;
                if (bluetoothDevice7 != null) {
                    return kotlin.TuplesKt.to(bluetoothDevice7, "peer-name-connected");
                }
                android.bluetooth.BluetoothDevice bluetoothDevice8 = (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.singleOrNull(arrayList4);
                if (bluetoothDevice8 != null) {
                    return kotlin.TuplesKt.to(bluetoothDevice8, "peer-name");
                }
            }
        }
        java.util.List list3 = list;
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        for (java.lang.Object obj7 : list3) {
            android.bluetooth.BluetoothDevice bluetoothDevice9 = (android.bluetooth.BluetoothDevice) obj7;
            kotlin.jvm.internal.Intrinsics.checkNotNull(bluetoothDevice9);
            if (fpVerifyBtNodeConnected(bluetoothDevice9)) {
                arrayList5.add(obj7);
            }
        }
        java.util.ArrayList arrayList6 = arrayList5;
        it = arrayList6.iterator();
        obj3 = null;
        z = false;
        android.bluetooth.BluetoothDevice bluetoothDevice10 = (android.bluetooth.BluetoothDevice) obj3;
        if (bluetoothDevice10 != null) {
            return kotlin.TuplesKt.to(bluetoothDevice10, "connected-iphone");
        }
        android.bluetooth.BluetoothDevice bluetoothDevice11 = (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.singleOrNull(arrayList6);
        if (bluetoothDevice11 != null) {
            return kotlin.TuplesKt.to(bluetoothDevice11, "single-connected-device");
        }
        java.util.Iterator it6 = list3.iterator();
        java.lang.Object obj8 = null;
        while (true) {
            if (!it6.hasNext()) {
                if (!z2) {
                    break;
                }
                break;
            }
            java.lang.Object next6 = it6.next();
            java.lang.String name2 = ((android.bluetooth.BluetoothDevice) next6).getName();
            if (name2 != null && kotlin.text.StringsKt.contains(name2, "iPhone", true)) {
                if (!z2) {
                    z2 = true;
                    obj8 = next6;
                }
            }
            obj8 = null;
            break;
        }
        android.bluetooth.BluetoothDevice bluetoothDevice12 = (android.bluetooth.BluetoothDevice) obj8;
        if (bluetoothDevice12 != null) {
            return kotlin.TuplesKt.to(bluetoothDevice12, "single-bonded-iphone");
        }
        if (strFpCanonBtMac == null || !android.bluetooth.BluetoothAdapter.checkBluetoothAddress(strFpCanonBtMac)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2 = this;
            obj4 = kotlin.Result.constructor-impl(kotlin.TuplesKt.to(defaultAdapter.getRemoteDevice(strFpCanonBtMac), "deviceID-remote"));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        return (kotlin.Pair) (kotlin.Result.isFailure-impl(obj4) ? null : obj4);
    }

    private final java.lang.String fpCanonBtMac(java.lang.Object obj) throws java.io.IOException {
        java.lang.String strJoinToString$default;
        if (!(obj instanceof java.lang.String)) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (bArr.length == 6) {
                    strJoinToString$default = kotlin.collections.ArraysKt.joinToString$default(bArr, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda104
                        public final java.lang.Object invoke(java.lang.Object obj2) {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.normalizeBluetoothMac$lambda$232(((java.lang.Byte) obj2).byteValue());
                        }
                    }, 30, (java.lang.Object) null);
                }
            }
            return null;
        }
        strJoinToString$default = kotlin.text.StringsKt.trim((java.lang.String) obj).toString();
        java.lang.String str = strJoinToString$default;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (kotlin.text.CharsKt.digitToIntOrNull(cCharAt, 16) != null) {
                sb.append(cCharAt);
            }
        }
        final java.lang.String string = sb.toString();
        if (string.length() != 12) {
            return null;
        }
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.ranges.RangesKt.step(kotlin.ranges.RangesKt.until(0, 12), 2), ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda105
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.normalizeBluetoothMac$lambda$234(string, ((java.lang.Integer) obj2).intValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence normalizeBluetoothMac$lambda$232(byte b) {
        java.lang.String str = java.lang.String.format("%02X", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence normalizeBluetoothMac$lambda$234(java.lang.String str, int i) {
        java.lang.String strSubstring = str.substring(i, i + 2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        java.util.Locale locale = java.util.Locale.US;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "US");
        java.lang.String upperCase = strSubstring.toUpperCase(locale);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x0081  */
    private final com.shilapi.xcertplay.network.WirelessHotspotInfo fpLaunchRadioAp(final int i) throws java.lang.Exception {
        boolean zAreEqual;
        com.shilapi.xcertplay.network.WifiP2pGroupManager wifiP2pGroupManager;
        long jCoerceAtLeast;
        com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupException;
        boolean z;
        com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause;
        long jNanoTime = java.lang.System.nanoTime() + 15000000000L;
        com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode = this.config.getWirelessHotspotMode();
        com.shilapi.xcertplay.network.CarHotspotSettings carHotspotSettings = com.shilapi.xcertplay.network.CarHotspotSettings.INSTANCE;
        android.content.Context context = this.appContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
        if (carHotspotSettings.fpShouldActivate(context, this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS, wirelessHotspotMode)) {
            com.shilapi.xcertplay.network.CarHotspotTethering carHotspotTethering = com.shilapi.xcertplay.network.CarHotspotTethering.INSTANCE;
            android.content.Context context2 = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "appContext");
            com.shilapi.xcertplay.network.CarHotspotTethering.Result resultEnable = carHotspotTethering.enable(context2, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda66
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessHotspot$lambda$235(this.f$0, i));
                }
            }, kotlin.ranges.RangesKt.coerceAtLeast((jNanoTime - java.lang.System.nanoTime()) / ((long) 1000000), 1L), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda67
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessHotspot$lambda$236(this.f$0, i, (java.lang.String) obj);
                }
            });
            if (resultEnable == com.shilapi.xcertplay.network.CarHotspotTethering.Result.UNSUPPORTED) {
                com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus = com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE;
                android.content.Context context3 = this.appContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "appContext");
                if (carHotspotStatus.isEnabled(context3) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (resultEnable != com.shilapi.xcertplay.network.CarHotspotTethering.Result.READY && !z) {
                com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure = (resultEnable == com.shilapi.xcertplay.network.CarHotspotTethering.Result.TIMED_OUT || resultEnable == com.shilapi.xcertplay.network.CarHotspotTethering.Result.FAILED) ? com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY : com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION;
                java.lang.String str = resultEnable.getDiagnostic() + ". Open the car hotspot settings and connect again.";
                int i2 = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$5[resultEnable.ordinal()];
                if (i2 != 1) {
                    connectionFailureCause = i2 != 2 ? null : com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_START_FAILED;
                } else {
                    connectionFailureCause = com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_START_TIMED_OUT;
                }
                throw new com.shilapi.xcertplay.network.WirelessStartupException(wirelessStartupFailure, str, connectionFailureCause);
            }
        }
        if (wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL) {
            com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus2 = com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE;
            android.content.Context context4 = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context4, "appContext");
            java.lang.Boolean boolIsEnabled = carHotspotStatus2.isEnabled(context4);
            com.shilapi.xcertplay.network.CarHotspotSettings carHotspotSettings2 = com.shilapi.xcertplay.network.CarHotspotSettings.INSTANCE;
            android.content.Context context5 = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context5, "appContext");
            if (carHotspotSettings2.fpOpReportedOff(context5, boolIsEnabled)) {
                throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, "The car hotspot is off. Turn it on in the car settings and connect again.", com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_OFF);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(boolIsEnabled, false)) {
                debugLog("car hotspot: Android reports it off; connecting anyway, as the driver chose");
            }
            zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(boolIsEnabled, false);
        } else {
            zAreEqual = false;
        }
        int i3 = com.shilapi.xcertplay.orchestration.CarPlayController.WhenMappings.$EnumSwitchMapping$6[wirelessHotspotMode.ordinal()];
        if (i3 == 1) {
            android.content.Context context6 = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context6, "appContext");
            wifiP2pGroupManager = new com.shilapi.xcertplay.network.WifiP2pGroupManager(context6, new com.shilapi.xcertplay.orchestration.CarPlayController$startWirelessHotspot$manager$1(this), this.config.getWifiP2pPreferredChannel());
        } else if (i3 != 2) {
            if (i3 == 3) {
                android.content.Context context7 = this.appContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context7, "appContext");
                wifiP2pGroupManager = new com.shilapi.xcertplay.network.ExistingWifiManager(context7, this.config.getExistingWifiSsid(), this.config.getExistingWifiPassphrase(), new com.shilapi.xcertplay.orchestration.CarPlayController$startWirelessHotspot$manager$3(this), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda68
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessHotspot$lambda$237(this.f$0, i);
                    }
                }, this.config.getExistingWifiInterface());
            } else {
                if (i3 != 4) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                android.content.Context context8 = this.appContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context8, "appContext");
                java.lang.String manualHotspotSsid = this.config.getManualHotspotSsid();
                if (manualHotspotSsid == null) {
                    throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, "Manual hotspot SSID is not configured", null, 4, null);
                }
                java.lang.String manualHotspotPassphrase = this.config.getManualHotspotPassphrase();
                if (manualHotspotPassphrase == null) {
                    manualHotspotPassphrase = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                wifiP2pGroupManager = new com.shilapi.xcertplay.network.ManualHotspotManager(context8, manualHotspotSsid, manualHotspotPassphrase, this.config.getManualHotspotBand(), this.config.getManualHotspotChannel(), this.config.getManualHotspotSecurity(), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda69
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessHotspot$lambda$238(this.f$0, i, (java.lang.String) obj);
                    }
                }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda70
                    public final java.lang.Object invoke() {
                        return java.lang.Boolean.valueOf(this.f$0.fpVerifyStaleRadioRun(i));
                    }
                }, this.config.getManualHotspotInterface());
            }
        } else {
            if (android.os.Build.VERSION.SDK_INT < 26) {
                throw new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, "Android " + android.os.Build.VERSION.RELEASE + " has no local-only hotspot. Choose Car hotspot or Wi-Fi Direct.", null, 4, null);
            }
            android.content.Context context9 = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context9, "appContext");
            wifiP2pGroupManager = new com.shilapi.xcertplay.network.LocalOnlyHotspotManager(context9, new com.shilapi.xcertplay.orchestration.CarPlayController$startWirelessHotspot$manager$2(this));
        }
        final com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager = wifiP2pGroupManager;
        synchronized (this.wirelessResourceLock) {
            if (fpVerifyStaleRadioRun(i)) {
                wirelessHotspotManager.close();
                throw new java.io.InterruptedIOException("Hotspot startup cancelled");
            }
            this.hotspot = wirelessHotspotManager;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        if (wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.WIFI_P2P) {
            jCoerceAtLeast = com.shilapi.xcertplay.CarPlayHostActivity.DIRECT_VIDEO_PARK_MILLIS;
        } else {
            jCoerceAtLeast = wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL ? kotlin.ranges.RangesKt.coerceAtLeast((jNanoTime - java.lang.System.nanoTime()) / ((long) 1000000), 1L) : 60000L;
        }
        try {
            return wirelessHotspotManager.start(jCoerceAtLeast);
        } catch (java.lang.Exception e) {
            if (this.hotspot == wirelessHotspotManager) {
                wirelessStartupException = null;
                this.hotspot = null;
            } else {
                wirelessStartupException = null;
            }
            fpShutBestEffort(wirelessHotspotMode.name(), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda71
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayController.startWirelessHotspot$lambda$241(wirelessHotspotManager);
                }
            });
            if (fpVerifyStaleRadioRun(i)) {
                throw e;
            }
            if (zAreEqual) {
                com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupException2 = e instanceof com.shilapi.xcertplay.network.WirelessStartupException ? (com.shilapi.xcertplay.network.WirelessStartupException) e : wirelessStartupException;
                if ((wirelessStartupException2 != null ? wirelessStartupException2.getReason() : wirelessStartupException) == com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY) {
                    com.shilapi.xcertplay.network.CarHotspotSettings carHotspotSettings3 = com.shilapi.xcertplay.network.CarHotspotSettings.INSTANCE;
                    android.content.Context context10 = this.appContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context10, "appContext");
                    com.shilapi.xcertplay.network.CarHotspotStatus carHotspotStatus3 = com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE;
                    android.content.Context context11 = this.appContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context11, "appContext");
                    if (carHotspotSettings3.fpApNeverCameUp(context10, carHotspotStatus3.isEnabled(context11))) {
                        debugLog("car hotspot: Android still reports it off and no hotspot came up; the off warning is back");
                    }
                }
            }
            java.lang.String strName = wirelessHotspotMode.name();
            java.lang.String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new java.io.IOException("Could not establish " + strName + " hotspot: " + message, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startWirelessHotspot$lambda$235(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        if (carPlayController.fpVerifyStaleRadioRun(i)) {
            return true;
        }
        com.shilapi.xcertplay.network.CarHotspotSettings carHotspotSettings = com.shilapi.xcertplay.network.CarHotspotSettings.INSTANCE;
        android.content.Context context = carPlayController.appContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return !carHotspotSettings.enabled(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessHotspot$lambda$236(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.debugLog("generation=" + i + " atNs=" + java.lang.System.nanoTime() + " " + str + "; awaiting hotspot interface");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessHotspot$lambda$237(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        if (!carPlayController.fpVerifyStaleRadioRun(i)) {
            carPlayController.fpRestartRadio();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessHotspot$lambda$238(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        carPlayController.debugLog("generation=" + i + " " + str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startWirelessHotspot$lambda$241(com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
        wirelessHotspotManager.close();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpVerifyStaleRadioRun(int i) {
        return this.closed || this.phase != com.shilapi.xcertplay.orchestration.CarPlayController.Phase.WIRELESS || i != this.wirelessGeneration.get() || this.wirelessFailureReported.get();
    }

    private final void fpHoldWlanScans(com.shilapi.xcertplay.network.WirelessHotspotBackend wirelessHotspotBackend) {
        synchronized (this.wirelessResourceLock) {
            if (!this.closed && com.shilapi.xcertplay.network.WifiScanPause.Companion.eligible$default(com.shilapi.xcertplay.network.WifiScanPause.INSTANCE, wirelessHotspotBackend, 0, 2, null)) {
                if (!this.appContext.getSharedPreferences("xcertplay_airplay", 0).getBoolean(com.shilapi.xcertplay.AirPlayPersistence.KEY_WIFI_DIRECT_SCAN_PAUSE, true)) {
                    if (this.wifiScanPause == null) {
                        debugLog("Wi-Fi scan pause off in Settings; the car keeps searching and joining networks");
                    }
                } else {
                    com.shilapi.xcertplay.network.WifiScanPause wifiScanPause = this.wifiScanPause;
                    if (wifiScanPause == null) {
                        android.content.Context context = this.appContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
                        com.shilapi.xcertplay.network.WifiScanPause wifiScanPause2 = new com.shilapi.xcertplay.network.WifiScanPause(context, new com.shilapi.xcertplay.orchestration.CarPlayController$pauseWifiScans$1$1(this), null, 4, null);
                        this.wifiScanPause = wifiScanPause2;
                        wifiScanPause = wifiScanPause2;
                    }
                    wifiScanPause.pause();
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final android.bluetooth.BluetoothDevice fpSelectRadioBtNode(android.bluetooth.BluetoothAdapter bluetoothAdapter) throws com.shilapi.xcertplay.orchestration.ConnectionFailureException {
        java.lang.Object next;
        java.util.Set<android.bluetooth.BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
        if (bondedDevices == null) {
            bondedDevices = kotlin.collections.SetsKt.emptySet();
        }
        java.lang.String wirelessBluetoothDeviceAddress = this.config.getWirelessBluetoothDeviceAddress();
        if (wirelessBluetoothDeviceAddress == null) {
            java.util.Set<android.bluetooth.BluetoothDevice> set = bondedDevices;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : set) {
                java.lang.String name = ((android.bluetooth.BluetoothDevice) obj).getName();
                if (name != null && kotlin.text.StringsKt.contains(name, "iPhone", true)) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.ArrayList arrayList3 = arrayList2;
            java.util.ArrayList arrayList4 = new java.util.ArrayList();
            for (java.lang.Object obj2 : arrayList3) {
                if (fpVerifyBtNodeConnected((android.bluetooth.BluetoothDevice) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            java.util.ArrayList arrayList5 = arrayList4;
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "wireless Bluetooth bondedIPhones=" + arrayList2.size() + " directlyConnected=" + arrayList5.size());
            if (arrayList5.isEmpty()) {
                java.util.Set<android.bluetooth.BluetoothDevice> setFpConnectedBtDevices = fpConnectedBtDevices(bluetoothAdapter);
                java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
                java.util.Iterator<T> it = setFpConnectedBtDevices.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((android.bluetooth.BluetoothDevice) it.next()).getAddress());
                }
                java.util.LinkedHashSet linkedHashSet2 = linkedHashSet;
                java.util.ArrayList arrayList6 = new java.util.ArrayList();
                for (java.lang.Object obj3 : arrayList3) {
                    if (linkedHashSet2.contains(((android.bluetooth.BluetoothDevice) obj3).getAddress())) {
                        arrayList6.add(obj3);
                    }
                }
                arrayList5 = arrayList6;
            }
            if (arrayList5.size() == 1) {
                java.lang.Object objSingle = kotlin.collections.CollectionsKt.single(arrayList5);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(objSingle, "single(...)");
                return (android.bluetooth.BluetoothDevice) objSingle;
            }
            if (arrayList5.size() > 1) {
                throw new com.shilapi.xcertplay.orchestration.ConnectionFailureException(com.shilapi.xcertplay.orchestration.ConnectionFailureCause.IPHONE_NOT_CHOSEN, "Multiple connected iPhones found: " + kotlin.collections.CollectionsKt.joinToString$default(arrayList5, (java.lang.CharSequence) null, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda65
                    public final java.lang.Object invoke(java.lang.Object obj4) {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.selectWirelessBluetoothDevice$lambda$250((android.bluetooth.BluetoothDevice) obj4);
                    }
                }, 31, (java.lang.Object) null), null, 4, null);
            }
            if (arrayList2.size() == 1) {
                java.lang.Object objSingle2 = kotlin.collections.CollectionsKt.single(arrayList2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(objSingle2, "single(...)");
                return (android.bluetooth.BluetoothDevice) objSingle2;
            }
            if (arrayList2.size() > 1) {
                throw new com.shilapi.xcertplay.orchestration.ConnectionFailureException(com.shilapi.xcertplay.orchestration.ConnectionFailureCause.IPHONE_NOT_CHOSEN, "Multiple bonded iPhones found and none is currently connected; connect one iPhone and retry", null, 4, null);
            }
            if (bondedDevices.size() != 1) {
                throw new com.shilapi.xcertplay.orchestration.ConnectionFailureException(bondedDevices.isEmpty() ? com.shilapi.xcertplay.orchestration.ConnectionFailureCause.NO_PAIRED_IPHONE : com.shilapi.xcertplay.orchestration.ConnectionFailureCause.IPHONE_NOT_CHOSEN, "No unambiguous bonded iPhone found; pair one iPhone and retry", null, 4, null);
            }
            java.lang.Object objSingle3 = kotlin.collections.CollectionsKt.single(set);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(objSingle3, "single(...)");
            return (android.bluetooth.BluetoothDevice) objSingle3;
        }
        java.util.Iterator<T> it2 = bondedDevices.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!kotlin.text.StringsKt.equals(((android.bluetooth.BluetoothDevice) next).getAddress(), wirelessBluetoothDeviceAddress, true));
        android.bluetooth.BluetoothDevice bluetoothDevice = (android.bluetooth.BluetoothDevice) next;
        if (bluetoothDevice != null) {
            return bluetoothDevice;
        }
        throw new com.shilapi.xcertplay.orchestration.ConnectionFailureException(com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CHOSEN_IPHONE_NOT_PAIRED, "The selected iPhone is no longer paired. Choose it again in ZCarPlay.", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence selectWirelessBluetoothDevice$lambda$250(android.bluetooth.BluetoothDevice bluetoothDevice) {
        java.lang.String name = bluetoothDevice.getName();
        if (name == null) {
            name = "iPhone";
        }
        return name + " (" + bluetoothDevice.getAddress() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayController.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayController$InstantBluetoothLink;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", "Landroid/bluetooth/BluetoothDevice;", "stream", "Lcom/shilapi/xcertplay/transport/BluetoothRfcommDuplexStream;", "connectMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILandroid/bluetooth/BluetoothDevice;Lcom/shilapi/xcertplay/transport/BluetoothRfcommDuplexStream;J)V", "getGeneration", "()I", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "getStream", "()Lcom/shilapi/xcertplay/transport/BluetoothRfcommDuplexStream;", "getConnectMillis", "()J", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class InstantBluetoothLink {
        private final long connectMillis;
        private final android.bluetooth.BluetoothDevice device;
        private final int generation;
        private final com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream stream;

        public InstantBluetoothLink(int i, android.bluetooth.BluetoothDevice bluetoothDevice, com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothDevice, "device");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothRfcommDuplexStream, "stream");
            this.generation = i;
            this.device = bluetoothDevice;
            this.stream = bluetoothRfcommDuplexStream;
            this.connectMillis = j;
        }

        public final int getGeneration() {
            return this.generation;
        }

        public final android.bluetooth.BluetoothDevice getDevice() {
            return this.device;
        }

        public final com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream getStream() {
            return this.stream;
        }

        /* JADX INFO: renamed from: fpFetchAttachMs, reason: from getter */
        public final long getConnectMillis() {
            return this.connectMillis;
        }
    }

    private final void fpMonitorForUnrealBt(final com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink instantBluetoothLink) {
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.watchForUnrealBluetooth$lambda$251(this.f$0, instantBluetoothLink);
            }
        }, "diplay-bluetooth-link-check");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void watchForUnrealBluetooth$lambda$251(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink instantBluetoothLink) {
        com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupExceptionFpUnrealBtFailure;
        try {
            java.lang.Thread.sleep(com.shilapi.xcertplay.transport.BluetoothLinkCheck.SILENCE_MILLIS);
            if (carPlayController.fpVerifyStaleRadioRun(instantBluetoothLink.getGeneration()) || (wirelessStartupExceptionFpUnrealBtFailure = carPlayController.fpUnrealBtFailure(instantBluetoothLink, "silence")) == null || carPlayController.fpVerifyStaleRadioRun(instantBluetoothLink.getGeneration())) {
                return;
            }
            carPlayController.fail(wirelessStartupExceptionFpUnrealBtFailure, java.lang.Integer.valueOf(instantBluetoothLink.getGeneration()));
            closeWirelessStack$default(carPlayController, null, java.lang.Integer.valueOf(instantBluetoothLink.getGeneration()), 1, null);
        } catch (java.lang.InterruptedException unused) {
        }
    }

    private final com.shilapi.xcertplay.network.WirelessStartupException fpUnrealBtFailure(com.shilapi.xcertplay.orchestration.CarPlayController.InstantBluetoothLink instantBluetoothLink, java.lang.String str) {
        java.lang.Object obj;
        long jFpFetchBytesReceived = instantBluetoothLink.getStream().fpFetchBytesReceived();
        if (!com.shilapi.xcertplay.transport.BluetoothLinkCheck.INSTANCE.fpOpLooksUnreal(instantBluetoothLink.getConnectMillis(), jFpFetchBytesReceived)) {
            return null;
        }
        long jNanoTime = java.lang.System.nanoTime();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
            android.bluetooth.BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = instantBluetoothLink.getDevice().createRfcommSocketToServiceRecord(java.util.UUID.randomUUID());
            try {
                android.bluetooth.BluetoothSocket bluetoothSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
                kotlin.jvm.internal.Intrinsics.checkNotNull(bluetoothSocket);
                java.lang.String address = instantBluetoothLink.getDevice().getAddress();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
                fpAttachBtPipe(bluetoothSocket, address);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.io.CloseableKt.closeFinally(bluetoothSocketCreateRfcommSocketToServiceRecord, (java.lang.Throwable) null);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(bluetoothSocketCreateRfcommSocketToServiceRecord, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        long jFpElapsedMs = fpElapsedMs(jNanoTime);
        boolean zFpOpControlProvesUnreal = com.shilapi.xcertplay.transport.BluetoothLinkCheck.INSTANCE.fpOpControlProvesUnreal(kotlin.Result.isSuccess-impl(obj), jFpElapsedMs);
        connectionDiagnostic("Bluetooth link check trigger=" + str + " connectMs=" + instantBluetoothLink.getConnectMillis() + " receivedBytes=" + jFpFetchBytesReceived + " controlConnect=" + (kotlin.Result.isSuccess-impl(obj) ? "succeeded" : "failed") + " controlMs=" + jFpElapsedMs + " unreal=" + zFpOpControlProvesUnreal);
        if (!zFpOpControlProvesUnreal) {
            return null;
        }
        return new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.BLUETOOTH_UNUSABLE, "Android Bluetooth on this head unit reports connections that are not real: a connection to a service no phone offers also succeeded in " + jFpElapsedMs + "ms", null, 4, null);
    }

    private final void fpAttachBtPipe(final android.bluetooth.BluetoothSocket bluetoothSocket, java.lang.String str) throws java.io.IOException {
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.connectBluetoothSocket$lambda$255(bluetoothSocket, atomicReference, countDownLatch);
            }
        }, "wireless-rfcomm-connect");
        thread.setDaemon(true);
        thread.start();
        try {
            if (!countDownLatch.await(15000L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                debugLog("wireless RFCOMM connect timed out after 15000ms address=" + str);
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
                    bluetoothSocket.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                throw new java.io.IOException("Timed out after 15000ms connecting RFCOMM to " + str);
            }
            java.lang.Throwable th2 = (java.lang.Throwable) atomicReference.get();
            if (th2 == null) {
                return;
            }
            if (com.shilapi.xcertplay.transport.BluetoothLinkCheck.INSTANCE.fpPipeSvcMissing(th2)) {
                connectionDiagnostic("Bluetooth socket manager missing failureClass=" + th2.getClass().getSimpleName());
            }
            throw com.shilapi.xcertplay.transport.BluetoothLinkCheck.INSTANCE.fpAttachFailure(th2, str);
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                bluetoothSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            throw new java.io.IOException("Interrupted while connecting RFCOMM to " + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectBluetoothSocket$lambda$255(android.bluetooth.BluetoothSocket bluetoothSocket, java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch) {
        try {
            bluetoothSocket.connect();
            countDownLatch.countDown();
        } catch (java.lang.Throwable th) {
            try {
                atomicReference.set(th);
            } finally {
                countDownLatch.countDown();
            }
        }
    }

    private final void fpTraceBtConnSnapshot(android.bluetooth.BluetoothDevice bluetoothDevice, java.lang.String str) {
        java.lang.String str2;
        java.lang.Object obj;
        try {
            if (android.os.Build.VERSION.SDK_INT >= 31 && this.appContext.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
                connectionDiagnostic("Bluetooth snapshot point=" + str + " unavailable reason=connect-permission");
                return;
            }
            int bondState = bluetoothDevice.getBondState();
            switch (bondState) {
                case 10:
                    str2 = "NONE";
                    break;
                case 11:
                    str2 = "BONDING";
                    break;
                case 12:
                    str2 = "BONDED";
                    break;
                default:
                    str2 = "UNKNOWN";
                    break;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = this;
                obj = kotlin.Result.constructor-impl(bluetoothDevice.getUuids());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            android.os.ParcelUuid[] parcelUuidArr = (android.os.ParcelUuid[]) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            java.util.UUID uuidFromString = java.util.UUID.fromString("00000000-deca-fade-deca-deafdecacafe");
            android.bluetooth.BluetoothAdapter bluetoothAdapterFpActiveBtShim = fpActiveBtShim();
            java.lang.Boolean boolValueOf = bluetoothAdapterFpActiveBtShim != null ? java.lang.Boolean.valueOf(bluetoothAdapterFpActiveBtShim.isEnabled()) : null;
            boolean z = kotlin.Result.isSuccess-impl(obj);
            java.lang.Object objValueOf = "unknown";
            java.lang.Object objValueOf2 = parcelUuidArr != null ? java.lang.Integer.valueOf(parcelUuidArr.length) : "unknown";
            if (parcelUuidArr != null) {
                boolean z2 = false;
                for (android.os.ParcelUuid parcelUuid : parcelUuidArr) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(parcelUuid.getUuid(), uuidFromString)) {
                        z2 = true;
                        objValueOf = java.lang.Boolean.valueOf(z2);
                    }
                }
                objValueOf = java.lang.Boolean.valueOf(z2);
            }
            connectionDiagnostic("Bluetooth snapshot point=" + str + " enabled=" + boolValueOf + " bondState=" + bondState + " bondName=" + str2 + " cachedServicesReadable=" + z + " cachedServiceCount=" + objValueOf2 + " cachedIap2Service=" + objValueOf);
        } catch (java.lang.RuntimeException e) {
            connectionDiagnostic("Bluetooth snapshot point=" + str + " unavailable failureClass=" + fpDiagFailureClass(e));
        }
    }

    static /* synthetic */ void closeWirelessStack$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            carPlayVpnService = carPlayController.vpnService;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        carPlayController.fpShutRadioStack(carPlayVpnService, num);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0029 A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0011 A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:5:0x0005, B:33:0x00a1, B:7:0x0011, B:9:0x0016, B:11:0x001c, B:13:0x0020, B:14:0x0023, B:16:0x0029, B:17:0x002c, B:19:0x003c, B:20:0x0046, B:22:0x004d, B:23:0x0050, B:25:0x005a, B:26:0x0064, B:28:0x006a, B:29:0x0074, B:32:0x0097), top: B:39:0x0005 }] */
    private final void fpShutRadioStack(final com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService, java.lang.Integer num) {
        com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog;
        final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listener;
        com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog2;
        com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics;
        final com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session;
        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff;
        final com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour;
        final com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager;
        synchronized (this.wirelessResourceLock) {
            if (num != null) {
                if (num.intValue() == this.wirelessGeneration.get()) {
                    firstTcpWatchdog = this.firstTcpWatchdog;
                    if (firstTcpWatchdog != null) {
                        listener = firstTcpWatchdog.getListener();
                    } else {
                        listener = null;
                    }
                    firstTcpWatchdog2 = this.firstTcpWatchdog;
                    if (firstTcpWatchdog2 != null) {
                        firstTcpWatchdog2.terminate();
                    }
                    wirelessStartupDiagnostics = this.wirelessDiagnostics;
                    this.wirelessDiagnostics = null;
                    if (wirelessStartupDiagnostics != null) {
                        wirelessStartupDiagnostics.close();
                    }
                    this.wirelessConnectionProof.clear();
                    this.media.setIapTunnelHandler(null);
                    iap2Session = this.wirelessTunnelChannel;
                    this.wirelessTunnelChannel = null;
                    if (iap2Session != null) {
                        fpShutBestEffort("tunneled iAP2 link", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda58
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$261(iap2Session);
                            }
                        });
                    }
                    fpShutBtBootstrapLink();
                    carPlayBluetoothMediaHandoff = this.bluetoothMediaHandoff;
                    if (carPlayBluetoothMediaHandoff != null) {
                        carPlayBluetoothMediaHandoff.close();
                    }
                    this.bluetoothMediaHandoff = null;
                    this.wirelessBluetoothTarget = null;
                    carPlayBonjour = this.bonjour;
                    this.bonjour = null;
                    if (carPlayBonjour != null) {
                        fpShutBestEffort("Bonjour", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda59
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$262(carPlayBonjour);
                            }
                        });
                    }
                    wirelessHotspotManager = this.hotspot;
                    this.hotspot = null;
                    if (wirelessHotspotManager != null) {
                        fpShutBestEffort("wireless hotspot", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda60
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$263(wirelessHotspotManager);
                            }
                        });
                    }
                    this.wirelessRuntimeIdentification = null;
                    this.wirelessAirPlayEndpoint = null;
                    this.wirelessPublishedAddress = null;
                    this.wirelessAlternateAddress = null;
                    this.wirelessAddressRecovery = null;
                    this.wirelessHandoffRequested.set(false);
                    this.wirelessTunnelReady.set(false);
                    this.wirelessActiveReported.set(false);
                    this.wirelessHandoffFellBack.set(false);
                    if (carPlayVpnService != null && listener != null) {
                        fpShutBestEffort("AirPlay service", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda61
                            public final java.lang.Object invoke() {
                                return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$264(carPlayVpnService, listener);
                            }
                        });
                    }
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            } else {
                firstTcpWatchdog = this.firstTcpWatchdog;
                if (firstTcpWatchdog != null) {
                    listener = firstTcpWatchdog.getListener();
                } else {
                    listener = null;
                }
                firstTcpWatchdog2 = this.firstTcpWatchdog;
                if (firstTcpWatchdog2 != null) {
                    firstTcpWatchdog2.terminate();
                }
                wirelessStartupDiagnostics = this.wirelessDiagnostics;
                this.wirelessDiagnostics = null;
                if (wirelessStartupDiagnostics != null) {
                    wirelessStartupDiagnostics.close();
                }
                this.wirelessConnectionProof.clear();
                this.media.setIapTunnelHandler(null);
                iap2Session = this.wirelessTunnelChannel;
                this.wirelessTunnelChannel = null;
                if (iap2Session != null) {
                    fpShutBestEffort("tunneled iAP2 link", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda58
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$261(iap2Session);
                        }
                    });
                }
                fpShutBtBootstrapLink();
                carPlayBluetoothMediaHandoff = this.bluetoothMediaHandoff;
                if (carPlayBluetoothMediaHandoff != null) {
                    carPlayBluetoothMediaHandoff.close();
                }
                this.bluetoothMediaHandoff = null;
                this.wirelessBluetoothTarget = null;
                carPlayBonjour = this.bonjour;
                this.bonjour = null;
                if (carPlayBonjour != null) {
                    fpShutBestEffort("Bonjour", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda59
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$262(carPlayBonjour);
                        }
                    });
                }
                wirelessHotspotManager = this.hotspot;
                this.hotspot = null;
                if (wirelessHotspotManager != null) {
                    fpShutBestEffort("wireless hotspot", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda60
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$263(wirelessHotspotManager);
                        }
                    });
                }
                this.wirelessRuntimeIdentification = null;
                this.wirelessAirPlayEndpoint = null;
                this.wirelessPublishedAddress = null;
                this.wirelessAlternateAddress = null;
                this.wirelessAddressRecovery = null;
                this.wirelessHandoffRequested.set(false);
                this.wirelessTunnelReady.set(false);
                this.wirelessActiveReported.set(false);
                this.wirelessHandoffFellBack.set(false);
                if (carPlayVpnService != null) {
                    fpShutBestEffort("AirPlay service", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda61
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.orchestration.CarPlayController.closeWirelessStack$lambda$265$lambda$264(carPlayVpnService, listener);
                        }
                    });
                }
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeWirelessStack$lambda$265$lambda$261(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session) {
        iap2Session.close();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeWirelessStack$lambda$265$lambda$262(com.shilapi.xcertplay.network.CarPlayBonjour carPlayBonjour) {
        carPlayBonjour.close();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeWirelessStack$lambda$265$lambda$263(com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
        wirelessHotspotManager.close();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit closeWirelessStack$lambda$265$lambda$264(com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity) {
        carPlayVpnService.fpUnmountRadio(airPlayListenerIdentity);
        return kotlin.Unit.INSTANCE;
    }

    private final boolean fpVerifyBtNodeConnected(android.bluetooth.BluetoothDevice bluetoothDevice) {
        try {
            java.lang.Object objInvoke = android.bluetooth.BluetoothDevice.class.getMethod("isConnected", null).invoke(bluetoothDevice, null);
            return kotlin.jvm.internal.Intrinsics.areEqual(objInvoke instanceof java.lang.Boolean ? (java.lang.Boolean) objInvoke : null, true);
        } catch (java.lang.ReflectiveOperationException unused) {
            return false;
        } catch (java.lang.RuntimeException e) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not read Bluetooth connection state", e);
            return false;
        }
    }

    private final java.util.Set<android.bluetooth.BluetoothDevice> fpConnectedBtDevices(android.bluetooth.BluetoothAdapter bluetoothAdapter) {
        java.util.Set setCreateSetBuilder = kotlin.collections.SetsKt.createSetBuilder();
        setCreateSetBuilder.addAll(fpConnectedBtDevicesCore(bluetoothAdapter, 1, android.bluetooth.BluetoothHeadset.class));
        setCreateSetBuilder.addAll(fpConnectedBtDevicesCore(bluetoothAdapter, 2, android.bluetooth.BluetoothA2dp.class));
        int[] iArr = {11, 16};
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            try {
                if (bluetoothAdapter.getProfileConnectionState(i2) == 2) {
                    setCreateSetBuilder.addAll(fpConnectedBtDevicesCore(bluetoothAdapter, i2, android.bluetooth.BluetoothProfile.class));
                }
            } catch (java.lang.SecurityException e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not read Bluetooth profile " + i2 + " state", e);
            }
        }
        return kotlin.collections.SetsKt.build(setCreateSetBuilder);
    }

    private final <T extends android.bluetooth.BluetoothProfile> java.util.Set<android.bluetooth.BluetoothDevice> fpConnectedBtDevicesCore(final android.bluetooth.BluetoothAdapter bluetoothAdapter, int i, final java.lang.Class<T> cls) {
        java.util.Set<android.bluetooth.BluetoothDevice> set;
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        final java.util.Set setSynchronizedSet = java.util.Collections.synchronizedSet(new java.util.LinkedHashSet());
        if (!bluetoothAdapter.getProfileProxy(this.appContext, new android.bluetooth.BluetoothProfile.ServiceListener() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$connectedBluetoothDevices$listener$1
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int profileId, android.bluetooth.BluetoothProfile proxy) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
                try {
                    if (cls.isInstance(proxy)) {
                        java.util.Set<android.bluetooth.BluetoothDevice> set2 = setSynchronizedSet;
                        java.util.List<android.bluetooth.BluetoothDevice> connectedDevices = proxy.getConnectedDevices();
                        if (connectedDevices == null) {
                            connectedDevices = kotlin.collections.CollectionsKt.emptyList();
                        }
                        set2.addAll(connectedDevices);
                    }
                } catch (java.lang.SecurityException e) {
                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not read connected Bluetooth devices", e);
                } finally {
                    bluetoothAdapter.closeProfileProxy(profileId, proxy);
                    countDownLatch.countDown();
                }
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int profileId) {
                countDownLatch.countDown();
            }
        }, i)) {
            return kotlin.collections.SetsKt.emptySet();
        }
        if (!countDownLatch.await(3L, java.util.concurrent.TimeUnit.SECONDS)) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Timed out reading Bluetooth profile " + i);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(setSynchronizedSet);
        synchronized (setSynchronizedSet) {
            set = kotlin.collections.CollectionsKt.toSet(setSynchronizedSet);
        }
        return set;
    }

    private final java.lang.String fpAccessoryBtMac(android.bluetooth.BluetoothAdapter bluetoothAdapter) {
        java.lang.String address;
        java.lang.String string;
        java.lang.Object obj = null;
        try {
            address = bluetoothAdapter.getAddress();
        } catch (java.lang.SecurityException unused) {
            address = null;
        }
        try {
            string = android.provider.Settings.Secure.getString(this.appContext.getContentResolver(), "bluetooth_address");
        } catch (java.lang.SecurityException unused2) {
            string = null;
        }
        for (java.lang.Object obj2 : kotlin.collections.CollectionsKt.listOfNotNull(new java.lang.String[]{address, string})) {
            java.lang.String str = (java.lang.String) obj2;
            if (BLUETOOTH_ADDRESS.matches(str) && !kotlin.text.StringsKt.equals(str, ADAPTER_ADDRESS_PLACEHOLDER, true)) {
                obj = obj2;
                break;
            }
        }
        java.lang.String str2 = (java.lang.String) obj;
        return str2 == null ? this.airPlayConfig.fpFetchBtMac() : str2;
    }

    private final void fpFlipRadioAddrFamily(int i) {
        com.shilapi.xcertplay.network.HotspotAddressRecovery hotspotAddressRecovery;
        synchronized (this.wirelessResourceLock) {
            if (!fpVerifyStaleRadioRun(i)) {
                java.net.InetAddress inetAddress = this.wirelessPublishedAddress;
                java.lang.String str = null;
                java.lang.String strFpUpcomingFamily = (inetAddress == null || (hotspotAddressRecovery = this.wirelessAddressRecovery) == null) ? null : hotspotAddressRecovery.fpUpcomingFamily(inetAddress);
                if (inetAddress != null) {
                    str = inetAddress instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
                }
                if (!fpVerifyStaleRadioRun(i)) {
                    if (strFpUpcomingFamily == null || str == null) {
                        if (str == null) {
                            str = "none";
                        }
                        debugLog("wireless address family flip skipped published=" + str + " alternate=" + (strFpUpcomingFamily != null));
                    } else {
                        this.appContext.getSharedPreferences(WIRELESS_PREFS, 0).edit().putString(HOTSPOT_FAMILY_PREFERENCE_KEY, strFpUpcomingFamily).apply();
                        debugLog("wireless address family flip published=" + str + " next=" + strFpUpcomingFamily);
                    }
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    static /* synthetic */ java.util.List hotspotCandidates$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfo, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return carPlayController.fpApCandidates(wirelessHotspotInfo, z);
    }

    private final java.util.List<java.net.InetAddress> fpApCandidates(com.shilapi.xcertplay.network.WirelessHotspotInfo wirelessHotspotInfo, boolean z) {
        java.util.ArrayList arrayListEmptyList;
        java.util.Enumeration<java.net.InetAddress> inetAddresses;
        java.lang.String interfaceName = wirelessHotspotInfo.getInterfaceName();
        if (interfaceName == null) {
            return wirelessHotspotInfo.getHostAddresses();
        }
        try {
            java.net.NetworkInterface byName = java.net.NetworkInterface.getByName(interfaceName);
            if (byName == null || (inetAddresses = byName.getInetAddresses()) == null) {
                arrayListEmptyList = null;
            } else {
                java.util.ArrayList list = java.util.Collections.list(inetAddresses);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                arrayListEmptyList = list;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = kotlin.collections.CollectionsKt.emptyList();
            }
        } catch (java.lang.Exception e) {
            debugLog("wireless interface scan failed iface=" + interfaceName + " error=" + e.getClass().getSimpleName());
            arrayListEmptyList = kotlin.collections.CollectionsKt.emptyList();
        }
        return (arrayListEmptyList.isEmpty() && z) ? wirelessHotspotInfo.getHostAddresses() : arrayListEmptyList;
    }

    private final java.lang.String fpPeerAddrCopy(java.net.InetAddress inetAddress) throws java.io.IOException {
        java.lang.String hostAddress = inetAddress.getHostAddress();
        java.lang.String strSubstringBefore$default = hostAddress != null ? kotlin.text.StringsKt.substringBefore$default(hostAddress, '%', (java.lang.String) null, 2, (java.lang.Object) null) : null;
        java.lang.String str = strSubstringBefore$default;
        if (str == null || kotlin.text.StringsKt.isBlank(str)) {
            throw new java.io.IOException("LocalOnlyHotspot host address is unavailable");
        }
        return strSubstringBefore$default;
    }

    private final void fpShutBestEffort(java.lang.String str, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        long jNanoTime = java.lang.System.nanoTime();
        try {
            function0.invoke();
            connectionDiagnostic("teardown resource=" + str + " completed=true elapsedMs=" + fpElapsedMs(jNanoTime));
        } catch (java.lang.Throwable th) {
            try {
                debugLog(str + " teardown failed", th);
            } finally {
                connectionDiagnostic("teardown resource=" + str + " completed=false elapsedMs=" + fpElapsedMs(jNanoTime));
            }
        }
    }

    private final long fpControlLoopDeadlineMs() {
        if (this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED) {
            return Long.MAX_VALUE;
        }
        return this.config.getLocationReportingEnabled() ? 86400000L : 300000L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean fpMountCableNet(com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, byte[] bArr) throws kotlin.NoWhenBranchMatchedException {
        onStatus$default(this, com.shilapi.xcertplay.orchestration.CarPlayStatus.AttachingNetwork.INSTANCE, null, 2, null);
        synchronized (this.lifecycleLock) {
            if (this.closed) {
                ncmUsbBridge.close();
                return false;
            }
            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer = this.wiredAirPlayServer;
            if (wiredLwipAirPlayServer != null) {
                wiredLwipAirPlayServer.detach();
            }
            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer2 = new com.shilapi.xcertplay.network.WiredLwipAirPlayServer();
            this.wiredAirPlayServer = wiredLwipAirPlayServer2;
            debugLog("wired attaching user-space lwIP/NCM transport");
            try {
                java.lang.String linkLocal = this.config.getLinkLocal();
                com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig = this.airPlayConfig;
                com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity = this.identity;
                com.shilapi.xcertplay.airplay.PairingStore pairingStore = this.pairings;
                com.shilapi.xcertplay.orchestration.MfiSession mfiSession = this.mfiSession;
                com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult attachResultAttach = wiredLwipAirPlayServer2.attach(ncmUsbBridge, linkLocal, bArr, airPlayConfig, airPlayIdentity, pairingStore, mfiSession != null ? mfiSession.getClient() : null, this.sessionListener, this.media);
                if (kotlin.jvm.internal.Intrinsics.areEqual(attachResultAttach, com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Started.INSTANCE)) {
                    debugLog("wired lwIP/NCM transport attach result=started port=" + wiredLwipAirPlayServer2.fpBoundEp());
                    return true;
                }
                if (!(attachResultAttach instanceof com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed failed = (com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed) attachResultAttach;
                debugLog("wired lwIP/NCM transport attach result=failed " + failed.getMessage() + " detail=" + wiredLwipAirPlayServer2.getLastAttachFailure());
                ncmUsbBridge.close();
                onStatus$default(this, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed(failed.getMessage(), false, null, null, 14, null), null, 2, null);
                return false;
            } catch (java.lang.Throwable th) {
                ncmUsbBridge.close();
                java.lang.String message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
                java.lang.String str = message;
                kotlin.jvm.internal.Intrinsics.checkNotNull(str);
                onStatus$default(this, new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed(str, false, null, null, 14, null), null, 2, null);
                return false;
            }
        }
    }

    private final java.lang.String fpOpMacString(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda29
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.CarPlayController.macString$lambda$274(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence macString$lambda$274(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final com.shilapi.xcertplay.network.CarPlayVpnService fpAwaitVpnSvc() {
        com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService = this.vpnService;
        if (carPlayVpnService != null) {
            return carPlayVpnService;
        }
        fpWireVpn();
        try {
            if (this.vpnLatch.await(10000L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                return this.vpnService;
            }
            return null;
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
            return null;
        }
    }

    private final void fpWireVpn() {
        if (this.vpnBound) {
            return;
        }
        this.vpnBound = true;
        try {
            if (this.appContext.bindService(new android.content.Intent(this.appContext, (java.lang.Class<?>) com.shilapi.xcertplay.network.CarPlayVpnService.class), this.serviceConnection, 1)) {
                return;
            }
            this.vpnBound = false;
            this.vpnLatch.countDown();
        } catch (java.lang.Throwable unused) {
            this.vpnBound = false;
            this.vpnLatch.countDown();
        }
    }

    private final void fpUnwireVpn() {
        if (this.vpnBound) {
            this.vpnBound = false;
            try {
                this.appContext.unbindService(this.serviceConnection);
            } catch (java.lang.Exception unused) {
            }
            this.vpnService = null;
        }
    }

    private final void fpShutReceivers() {
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOfNotNull(new java.io.Closeable[]{this.permissionCloseable, this.attachCloseable, this.ch341PermissionCloseable}).iterator();
        while (it.hasNext()) {
            try {
                ((java.io.Closeable) it.next()).close();
            } catch (java.lang.Exception unused) {
            }
        }
        this.permissionCloseable = null;
        this.attachCloseable = null;
        this.ch341PermissionCloseable = null;
    }

    private final void fpShutMfiSess() {
        final com.shilapi.xcertplay.orchestration.MfiSession mfiSession = this.mfiSession;
        this.mfiSession = null;
        if (mfiSession != null) {
            this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda42
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayController.closeMfiSession$lambda$277(mfiSession);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeMfiSession$lambda$277(com.shilapi.xcertplay.orchestration.MfiSession mfiSession) {
        try {
            mfiSession.close();
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final android.hardware.usb.UsbManager fpRequireBusMgr() throws java.io.IOException {
        android.hardware.usb.UsbManager usbManager = this.usbManager;
        if (usbManager != null) {
            return usbManager;
        }
        throw new java.io.IOException("USB service is unavailable on this device");
    }

    private final boolean fpHoldsRequiredBusSvc() {
        if (this.usbManager != null) {
            return true;
        }
        if (this.config.getTransport() != com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED && this.config.getMfiTarget() != com.shilapi.xcertplay.orchestration.MfiTarget.USB_CH341) {
            return true;
        }
        fail$default(this, new java.io.IOException("USB service is unavailable on this device"), null, 2, null);
        return false;
    }

    static /* synthetic */ void fail$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.Throwable th, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        carPlayController.fail(th, num);
    }

    private final void fail(java.lang.Throwable error, java.lang.Integer generation) {
        com.shilapi.xcertplay.orchestration.ConnectionFailureCause knownCause;
        synchronized (this.wirelessResourceLock) {
            if (!this.closed) {
                if (generation != null) {
                    if (generation.intValue() != this.wirelessGeneration.get()) {
                    }
                }
                boolean z = true;
                boolean z2 = this.config.getTransport() == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS;
                if (z2) {
                    if (!this.wirelessFailureReported.compareAndSet(false, true)) {
                        return;
                    }
                    com.shilapi.xcertplay.orchestration.FirstTcpWatchdog firstTcpWatchdog = this.firstTcpWatchdog;
                    if (firstTcpWatchdog != null) {
                        firstTcpWatchdog.terminate();
                    }
                }
                java.util.List list = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.generateSequence(error, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.orchestration.CarPlayController.fail$lambda$281$lambda$278((java.lang.Throwable) obj);
                    }
                }));
                java.lang.String message = error.getMessage();
                if (message == null) {
                    message = error.getClass().getSimpleName();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(message);
                java.util.List list2 = list;
                if (!(list2 instanceof java.util.Collection) || !list2.isEmpty()) {
                    java.util.Iterator it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!(((java.lang.Throwable) it.next()) instanceof com.shilapi.xcertplay.network.P2pResetRequiredException));
                } else {
                    z = false;
                    break;
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.Object obj : list) {
                    if (obj instanceof com.shilapi.xcertplay.network.WirelessStartupException) {
                        arrayList.add(obj);
                    }
                }
                com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupException = (com.shilapi.xcertplay.network.WirelessStartupException) kotlin.collections.CollectionsKt.firstOrNull(arrayList);
                com.shilapi.xcertplay.network.WirelessStartupFailure reason = wirelessStartupException != null ? wirelessStartupException.getReason() : null;
                java.util.Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        knownCause = null;
                        break;
                    }
                    java.lang.Throwable th = (java.lang.Throwable) it2.next();
                    com.shilapi.xcertplay.orchestration.ConnectionFailureException connectionFailureException = th instanceof com.shilapi.xcertplay.orchestration.ConnectionFailureException ? (com.shilapi.xcertplay.orchestration.ConnectionFailureException) th : null;
                    if (connectionFailureException == null || (knownCause = connectionFailureException.getReason()) == null) {
                        com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupException2 = th instanceof com.shilapi.xcertplay.network.WirelessStartupException ? (com.shilapi.xcertplay.network.WirelessStartupException) th : null;
                        knownCause = wirelessStartupException2 != null ? wirelessStartupException2.getKnownCause() : null;
                    }
                } while (knownCause == null);
                onStatus(new com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed(message, z, reason, knownCause), z2 ? java.lang.Integer.valueOf(this.wirelessGeneration.get()) : null);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable fail$lambda$281$lambda$278(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return th.getCause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void debugLog(java.lang.String message) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", message);
            try {
                com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.uiListener;
                if (airPlaySessionListener != null) {
                    airPlaySessionListener.onDebugLog(message);
                }
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "debug log callback failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectionDiagnostic(java.lang.String message) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            try {
                java.lang.String strName = this.phase == com.shilapi.xcertplay.orchestration.CarPlayController.Phase.IPHONE ? "USB_DISCOVERY" : this.phase.name();
                debugLog("CONNECTION_DIAGNOSTIC attempt=" + this.diagnosticAttempt + " run=" + this.diagnosticRun.get() + " phase=" + strName + " " + message);
            } catch (java.lang.Exception unused) {
            }
        }
    }

    private final java.lang.String fpDiagFailureClass(java.lang.Throwable th) {
        java.lang.String simpleName = th.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new kotlin.text.Regex("[^A-Za-z0-9_$]").replace(kotlin.text.StringsKt.take(simpleName, 80), "?");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long fpElapsedMs(long j) {
        return kotlin.ranges.RangesKt.coerceAtLeast((java.lang.System.nanoTime() - j) / 1000000, 0L);
    }

    private final void debugLog(java.lang.String message, java.lang.Throwable error) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", message, error);
            try {
                com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = this.uiListener;
                if (airPlaySessionListener != null) {
                    airPlaySessionListener.onDebugLog(message + ": " + fpOpDescribeThrowable(error));
                }
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "debug log callback failed", e);
            }
        }
    }

    private final java.lang.String fpOpDescribeThrowable(java.lang.Throwable th) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; th != null && i < 5; i++) {
            if (i > 0) {
                sb.append(" <- ");
            }
            sb.append(th.getClass().getSimpleName());
            java.lang.String message = th.getMessage();
            if (message != null) {
                sb.append(": ");
                sb.append(message);
            }
            java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            java.lang.StackTraceElement stackTraceElement = (java.lang.StackTraceElement) kotlin.collections.ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                sb.append(" @ ");
                java.lang.String className = stackTraceElement.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                sb.append(kotlin.text.StringsKt.substringAfterLast$default(className, '.', (java.lang.String) null, 2, (java.lang.Object) null));
                sb.append('.');
                sb.append(stackTraceElement.getMethodName());
                sb.append('(');
                sb.append(stackTraceElement.getFileName());
                sb.append(':');
                sb.append(stackTraceElement.getLineNumber());
                sb.append(')');
            }
            th = th.getCause();
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    static /* synthetic */ void onStatus$default(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.orchestration.CarPlayStatus carPlayStatus, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        carPlayController.onStatus(carPlayStatus, num);
    }

    private final void onStatus(final com.shilapi.xcertplay.orchestration.CarPlayStatus status, final java.lang.Integer generation) {
        if (this.closed) {
            return;
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayController$$ExternalSyntheticLambda62
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayController.onStatus$lambda$284(this.f$0, generation, status);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatus$lambda$284(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.Integer num, com.shilapi.xcertplay.orchestration.CarPlayStatus carPlayStatus) {
        if (carPlayController.closed) {
            return;
        }
        if (num != null) {
            if (num.intValue() != carPlayController.wirelessGeneration.get()) {
                return;
            }
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, carPlayController.lastReportedStatus)) {
            return;
        }
        carPlayController.lastReportedStatus = carPlayStatus;
        carPlayController.connectionDiagnostic("stage=" + carPlayStatus.getClass().getSimpleName());
        com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener = carPlayController.uiListener;
        if (airPlaySessionListener != null) {
            airPlaySessionListener.onDebugLog(carPlayController.fpDebugTracePacket(carPlayStatus));
        }
        kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayStatus, kotlin.Unit> function1 = carPlayController.uiStatusReporter;
        if (function1 != null) {
            function1.invoke(carPlayStatus);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final java.lang.String fpDebugTracePacket(com.shilapi.xcertplay.orchestration.CarPlayStatus carPlayStatus) throws kotlin.NoWhenBranchMatchedException {
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringMfi.INSTANCE)) {
            return "STEP mfi/start: preparing the configured MFi authentication provider";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForMfi.INSTANCE)) {
            return "STEP mfi/wait: MFi coprocessor not present; polling";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingMfiPermission.INSTANCE)) {
            return "STEP mfi/permission: requesting CH341 USB access";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.MfiReady.INSTANCE)) {
            return "STEP mfi/ready: MFi authentication provider is ready";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.StartingHotspot.INSTANCE)) {
            return "STEP wifi/ap: starting the wireless CarPlay access point";
        }
        if (carPlayStatus instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady) {
            com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady hotspotReady = (com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady) carPlayStatus;
            return "STEP wifi/ap-ready: backend=" + hotspotReady.fpFetchBackend() + " ssid=" + hotspotReady.getSsid() + " band=" + hotspotReady.getBand() + " channel=" + hotspotReady.getChannel() + " bssid=" + hotspotReady.getBssid() + " address=" + hotspotReady.getAddress();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForPairedIphone.INSTANCE)) {
            return "STEP bt/select: waiting for a paired or connected iPhone";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingBluetooth.INSTANCE)) {
            return "STEP bt/rfcomm: connecting to the iPhone iAP2 RFCOMM service";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningWireless.INSTANCE)) {
            return "STEP iap2/wireless: Bluetooth control loop running";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActive.INSTANCE)) {
            return "STEP handoff/complete: tunnel iAP2 ready; Bluetooth bootstrap released";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.WirelessActiveFallback.INSTANCE)) {
            return "STEP handoff/fallback: rendered video preserved; tunnel iAP2 unavailable; Bluetooth bootstrap preserved";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.DiscoveringIphone.INSTANCE)) {
            return "STEP usb/discover: searching for an iPhone USB device";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForIphone.INSTANCE)) {
            return "STEP usb/wait: iPhone USB device not present; polling";
        }
        if (carPlayStatus instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed) {
            return "STEP usb/wait: wired iPhone not listed after 20 s; other USB devices=" + ((com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed) carPlayStatus).fpFetchNonHubNodeListed();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.RequestingIphonePermission.INSTANCE)) {
            return "STEP usb/permission: requesting USB access to the iPhone";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.WaitingForReenumeration.INSTANCE)) {
            return "STEP usb/reenum: waiting for the CarPlay USB configuration";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.SelectingConfiguration.INSTANCE)) {
            return "STEP usb/config: selecting the iPhone CarPlay configuration";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.OpeningDataPaths.INSTANCE)) {
            return "STEP usb/data: opening iAP2 and NCM USB data paths";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.Pairing.INSTANCE)) {
            return "STEP lockdown/pair: loading or creating the pairing record";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.ConnectingControl.INSTANCE)) {
            return "STEP lockdown/carkit: opening com.apple.carkit.service";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.AttachingNetwork.INSTANCE)) {
            return "STEP network/attach: attaching the AirPlay network transport";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.RunningControl.INSTANCE)) {
            return "STEP iap2/wired: wired iAP2 control loop running";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayStatus, com.shilapi.xcertplay.orchestration.CarPlayStatus.ControlEnded.INSTANCE)) {
            return "STEP control/end: the control window ended";
        }
        if (!(carPlayStatus instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "ERROR " + ((com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed) carPlayStatus).getMessage();
    }

    private static void fpJoinBonjourStart(java.lang.Thread thread) throws java.lang.InterruptedException {
        if (thread == null) {
            return;
        }
        thread.join(6000L);
        if (thread.isAlive()) {
            thread.interrupt();
            com.shilapi.xcertplay.DiagnosticLog.w("DiPlayRadio", "carplay-bonjour-start join timed out after 6000ms");
        }
    }
}
