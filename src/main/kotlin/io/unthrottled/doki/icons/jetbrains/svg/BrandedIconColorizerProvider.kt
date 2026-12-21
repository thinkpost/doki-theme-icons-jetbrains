package io.unthrottled.doki.icons.jetbrains.svg

import com.intellij.ui.svg.SvgAttributePatcher
import io.unthrottled.doki.icons.jetbrains.shared.toLongArray
import io.unthrottled.doki.icons.jetbrains.themes.DokiTheme

/**
 * Re-colors select third-party plugin brand icons with the current
 * theme's accent color, keeping their original shape intact.
 */
class BrandedIconColorizerProvider(private val dokiTheme: DokiTheme) : PatcherProvider {
  companion object {
    private val BRANDED_ICON_SUFFIXES =
      listOf(
        // Qoder CN
        "qodercn_logo_13.svg",
        "qodercn_logo_13_dark.svg",
        "qodercn_logo_16.svg",
        "qodercn_logo_16_dark.svg",
        "qodercn_logo_20.svg",
        "qodercn_logo_20_dark.svg",
        "qodercn_statusbar_disabled.svg",
        "qodercn_statusbar_nologged.svg",
        "qodercn_statusbar_nologged_dark.svg",
        // Tencent Cloud CodeBuddy
        "copilot_tools_window.svg",
        "copilot_tools_window_dark.svg",
        "copilot_tools_window@20x20.svg",
        "copilot_tools_window@20x20_dark.svg",
        // Laravel Idea
        "toolwindow.svg",
        "toolwindow_dark.svg",
        // Kilo Code
        "icons/kilo.svg",
        "icons/kilo_dark.svg",
        "icons/kilo@20x20.svg",
        "icons/kilo@20x20_dark.svg",
        // JetBrains Air (agent threads & chat tool windows)
        "icons/air.svg",
        "icons/air_dark.svg",
        "icons/air@20x20.svg",
        "icons/air@20x20_dark.svg",
        "icons/chatToolWindowOpened.svg",
        "icons/chatToolWindowOpened_dark.svg",
        "icons/chatToolWindowClosed.svg",
        "icons/chatToolWindowClosed_dark.svg",
      )
  }

  override fun attributeForPath(path: String): SvgAttributePatcher? =
    if (BRANDED_ICON_SUFFIXES.any { path.endsWith(it) }) {
      BrandedIconColorizer(dokiTheme)
    } else {
      null
    }

  private val digest =
    toLongArray(
      ("branded" + dokiTheme.id + dokiTheme.version + BRANDED_ICON_SUFFIXES.joinToString("|"))
        .toByteArray(Charsets.UTF_8),
    )

  override fun digest(): LongArray = digest
}

class BrandedIconColorizer(private val dokiTheme: DokiTheme) : Patcher {
  private val themedIconColor =
    dokiTheme.colors["iconAccent"] ?: dokiTheme.colors["accentColor"] ?: "#1ecd86"

  override fun patchColors(attributes: MutableMap<String, String>) {
    patchColorAttribute(attributes, "fill")
    patchColorAttribute(attributes, "stop-color")
    patchColorAttribute(attributes, "stroke")
  }

  private fun patchColorAttribute(attributes: MutableMap<String, String>, attrName: String) {
    val color = attributes[attrName] ?: return
    if (!color.startsWith("#")) return

    val alphaHex =
      when (color.length) {
        5 -> color.substring(4, 5) + color.substring(4, 5) // #rgba
        9 -> color.substring(7, 9) // #rrggbbaa
        else -> ""
      }
    attributes[attrName] = themedIconColor + alphaHex
  }
}
