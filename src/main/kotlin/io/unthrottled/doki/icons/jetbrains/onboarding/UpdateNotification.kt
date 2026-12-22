package io.unthrottled.doki.icons.jetbrains.onboarding

import com.intellij.notification.Notification
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationListener
import com.intellij.notification.NotificationType
import com.intellij.notification.impl.NotificationsManagerImpl
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.popup.Balloon
import com.intellij.openapi.util.Disposer
import com.intellij.ui.BalloonLayoutData
import icons.DokiThemeIconz.PLUGIN_ICON
import io.unthrottled.doki.icons.jetbrains.Constants.PLUGIN_NAME
import io.unthrottled.doki.icons.jetbrains.tools.BalloonTools.fetchBalloonParameters
import org.intellij.lang.annotations.Language
import java.awt.Rectangle
import javax.swing.RootPaneContainer
import javax.swing.SwingUtilities

@Suppress("MaxLineLength")
@Language("HTML")
private fun buildUpdateMessage(): String =
  """
  What's New?<br>
  <ul>
    <li>All monochrome icons are now two-tone artwork in a consistent blue &amp; white style.</li>
    <li>Third-party plugin icons (Qoder, CodeBuddy, Laravel, Kilo Code, Air) keep their original shapes as two-tone icons.</li>
    <li>Fixed the Qoder CN status bar icon rendering oversized.</li>
  </ul>
  更新内容<br>
  <ul>
    <li>全部单色图标重制为蓝白双色风格。</li>
    <li>第三方插件图标（Qoder、CodeBuddy、Laravel、Kilo Code、Air）保留原始形状并呈现双色效果。</li>
    <li>修复 Qoder CN 状态栏图标显示过大的问题。</li>
  </ul>
  更新內容<br>
  <ul>
    <li>全部單色圖示重製為藍白雙色風格。</li>
    <li>第三方外掛圖示（Qoder、CodeBuddy、Laravel、Kilo Code、Air）保留原始形狀並呈現雙色效果。</li>
    <li>修復 Qoder CN 狀態列圖示顯示過大的問題。</li>
  </ul>
  <br>See the <a href="https://github.com/thinkpost/doki-theme-icons-jetbrains#documentation">documentation</a> for features, usages, and configurations.
  <br>The <a href="https://github.com/thinkpost/doki-theme-icons-jetbrains/blob/main/CHANGELOG.md">changelog</a> is available for more details.
  <br><br>
  Thanks for downloading! / 感谢下载！/ 感謝下載！
  </div>
  """.trimIndent()

object UpdateNotification {
  private const val UPDATE_CHANNEL_NAME = "$PLUGIN_NAME Updates"
  private val notificationGroup =
    NotificationGroupManager.getInstance()
      .getNotificationGroup(UPDATE_CHANNEL_NAME)

  fun display(
    project: Project,
    newVersion: String,
  ) {
    val updateNotification =
      notificationGroup.createNotification(
        buildUpdateMessage(),
        NotificationType.INFORMATION,
      )
        .setTitle("$PLUGIN_NAME updated to v$newVersion")
        .setIcon(PLUGIN_ICON)
        .setListener(NotificationListener.UrlOpeningListener(false))

    showNotification(project, updateNotification)
  }

  fun sendMessage(
    title: String,
    message: String,
    project: Project? = null,
  ) {
    showRegularNotification(
      title,
      message,
      project = project,
      listener = defaultListener,
    )
  }

  private val defaultListener = NotificationListener.UrlOpeningListener(false)

  private fun showRegularNotification(
    title: String = "",
    content: String,
    project: Project? = null,
    listener: NotificationListener? = defaultListener,
  ) {
    notificationGroup.createNotification(
      content,
      NotificationType.INFORMATION,
    ).setIcon(PLUGIN_ICON)
      .setTitle(title)
      .setListener(listener ?: defaultListener)
      .notify(project)
  }

  private fun showNotification(
    project: Project,
    updateNotification: Notification,
  ) {
    try {
      val (ideFrame, notificationPosition) = fetchBalloonParameters(project)
      val balloon =
        NotificationsManagerImpl.createBalloon(
          ideFrame,
          updateNotification,
          false,
          false,
          BalloonLayoutData.fullContent(),
          Disposer.newDisposable(),
        )
      val window = SwingUtilities.getWindowAncestor(ideFrame.component)
      val layeredPane = (window as? RootPaneContainer)?.layeredPane
      if (layeredPane != null && layeredPane.width > 0 && layeredPane.height > 0) {
        val balloonSize = balloon.preferredSize
        val x = ((layeredPane.width - balloonSize.width) / 2).coerceAtLeast(0)
        val y = ((layeredPane.height - balloonSize.height) / 2).coerceAtLeast(0)
        balloon.setBounds(Rectangle(x, y, balloonSize.width, balloonSize.height))
        balloon.show(layeredPane)
      } else {
        balloon.show(notificationPosition, Balloon.Position.atLeft)
      }
    } catch (e: Throwable) {
      updateNotification.notify(project)
    }
  }
}
