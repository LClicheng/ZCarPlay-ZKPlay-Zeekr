package com.zcplay.plugin.sdk;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/** 编译期桩：对应宿主 0.5.3 的 PluginSettingsItem 与 ActionItem。 */
public abstract class PluginSettingsItem {
    public static final class ActionItem extends PluginSettingsItem {
        private final String extensionId;
        private final String key;
        private final String title;
        private final String summary;
        private final String badgeText;
        private final boolean enabled;
        private final int order;
        private final Function1<? super Context, Unit> onClick;

        public ActionItem(
                String extensionId,
                String key,
                String title,
                String summary,
                String badgeText,
                boolean enabled,
                int order,
                Function1<? super Context, Unit> onClick) {
            this.extensionId = extensionId;
            this.key = key;
            this.title = title;
            this.summary = summary;
            this.badgeText = badgeText;
            this.enabled = enabled;
            this.order = order;
            this.onClick = onClick;
        }

        public String getExtensionId() {
            return extensionId;
        }

        public String getKey() {
            return key;
        }

        public String getTitle() {
            return title;
        }

        public String getSummary() {
            return summary;
        }

        public final String getBadgeText() {
            return badgeText;
        }

        public final boolean getEnabled() {
            return enabled;
        }

        public int getOrder() {
            return order;
        }

        public final Function1<? super Context, Unit> getOnClick() {
            return onClick;
        }
    }
}
