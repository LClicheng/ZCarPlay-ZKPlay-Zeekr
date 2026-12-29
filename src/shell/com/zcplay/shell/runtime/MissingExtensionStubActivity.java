package com.zcplay.shell.runtime;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShellProxyComponents.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/runtime/MissingExtensionStubActivity;", "Landroid/app/Activity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MissingExtensionStubActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toast.makeText(this, "该扩展插件尚未安装，请在扩展中心购买并启用", 0).show();
        finish();
    }
}
